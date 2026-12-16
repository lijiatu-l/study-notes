package com.example.shandongapp;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.MediaController;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.shandongapp.util.InsetsHelper;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;

/**
 * 视频播放页：使用 VideoView 播放 res/raw/demo.mp4。
 * 资源缺失或解码失败时显示占位提示，避免崩溃。
 * 播放状态与位置在 onSaveInstanceState 中保存，旋转后恢复。
 */
public class VideoActivity extends AppCompatActivity {
    private static final String KEY_POSITION = "video_position";
    private static final String KEY_WAS_PLAYING = "video_was_playing";

    private VideoView videoView;
    private View fallbackView;
    private MaterialButton playButton;
    private MaterialButton pauseButton;
    private int savedPosition;
    private boolean wasPlaying;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_video);
        InsetsHelper.applySystemBars(findViewById(R.id.root_video));

        MaterialToolbar toolbar = findViewById(R.id.video_toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        videoView = findViewById(R.id.video_view);
        fallbackView = findViewById(R.id.video_fallback);
        playButton = findViewById(R.id.btn_video_play);
        pauseButton = findViewById(R.id.btn_video_pause);
        TextView hint = findViewById(R.id.tv_video_hint);

        if (savedInstanceState != null) {
            savedPosition = savedInstanceState.getInt(KEY_POSITION, 0);
            wasPlaying = savedInstanceState.getBoolean(KEY_WAS_PLAYING, true);
        }

        MediaController controller = new MediaController(this);
        controller.setAnchorView(videoView);
        videoView.setMediaController(controller);

        // 本地演示视频的 android.resource URI。
        String uri = "android.resource://" + getPackageName() + "/" + R.raw.demo;
        videoView.setOnErrorListener((mp, what, extra) -> {
            // 返回 true 表示已处理，避免系统弹出崩溃对话框。
            showFallback();
            return true;
        });
        videoView.setOnPreparedListener(mp -> {
            fallbackView.setVisibility(View.GONE);
            if (savedPosition > 0) {
                videoView.seekTo(savedPosition);
            }
            if (wasPlaying) {
                videoView.start();
            }
            updateButtons();
        });
        videoView.setVideoURI(Uri.parse(uri));

        playButton.setOnClickListener(v -> {
            try {
                if (!videoView.isPlaying()) {
                    videoView.start();
                }
                updateButtons();
            } catch (Exception e) {
                showFallback();
            }
        });
        pauseButton.setOnClickListener(v -> {
            try {
                if (videoView.isPlaying()) {
                    videoView.pause();
                }
                updateButtons();
            } catch (Exception e) {
                showFallback();
            }
        });

        hint.setText(R.string.video_hint);
    }

    private void showFallback() {
        videoView.setVisibility(View.GONE);
        fallbackView.setVisibility(View.VISIBLE);
        playButton.setEnabled(false);
        pauseButton.setEnabled(false);
        Toast.makeText(this, R.string.video_load_failed, Toast.LENGTH_SHORT).show();
    }

    private void updateButtons() {
        boolean playing = false;
        try {
            playing = videoView.isPlaying();
        } catch (Exception ignore) {
        }
        playButton.setEnabled(!playing);
        pauseButton.setEnabled(playing);
    }

    @Override
    protected void onPause() {
        super.onPause();
        try {
            if (videoView.isPlaying()) {
                wasPlaying = true;
                videoView.pause();
            } else {
                wasPlaying = false;
            }
            savedPosition = videoView.getCurrentPosition();
        } catch (Exception ignore) {
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        try {
            if (wasPlaying && videoView.getDuration() > 0) {
                videoView.start();
            }
        } catch (Exception ignore) {
        }
        updateButtons();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        try {
            outState.putInt(KEY_POSITION, videoView.getCurrentPosition());
            outState.putBoolean(KEY_WAS_PLAYING, videoView.isPlaying());
        } catch (Exception ignore) {
        }
    }
}
