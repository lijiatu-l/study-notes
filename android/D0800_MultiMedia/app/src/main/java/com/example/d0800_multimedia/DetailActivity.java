package com.example.d0800_multimedia;

import android.graphics.drawable.AnimationDrawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.RotateAnimation;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.VideoView;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    private View titleArea;
    private View lyricsScroll;
    private View stage;
    private TextView tvGreenBox;
    private ImageView ivFrame;
    private VideoView videoView;
    private ImageButton btnControl;

    private MediaPlayer mediaPlayer;
    private AnimationDrawable frameAnim;
    private String type;
    private boolean playing = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        titleArea = findViewById(R.id.title_area);
        lyricsScroll = findViewById(R.id.lyrics_scroll);
        stage = findViewById(R.id.stage);
        tvGreenBox = findViewById(R.id.tv_green_box);
        ivFrame = findViewById(R.id.iv_frame);
        videoView = findViewById(R.id.video_view);
        btnControl = findViewById(R.id.btn_control);

        type = getIntent().getStringExtra("MEDIA_TYPE");
        if (type == null) {
            finish();
            return;
        }

        switch (type) {
            case "audio":
                showAudio();
                break;
            case "video":
                showVideo();
                break;
            case "frame":
                showFrameAnimation();
                break;
            case "translate":
            case "scale":
            case "rotate":
            case "alpha":
            case "combine":
                showTweenAnimation(type);
                break;
            default:
                finish();
        }
    }

    /** 音频页：歌词 + 播放/暂停按钮 */
    private void showAudio() {
        titleArea.setVisibility(View.VISIBLE);
        lyricsScroll.setVisibility(View.VISIBLE);
        btnControl.setVisibility(View.VISIBLE);
        setControlIcon(false);

        mediaPlayer = MediaPlayer.create(this, R.raw.audio);
        if (mediaPlayer == null) {
            btnControl.setEnabled(false);
            return;
        }
        mediaPlayer.setOnCompletionListener(mp -> setControlIcon(false));
        btnControl.setOnClickListener(v -> {
            if (playing) {
                mediaPlayer.pause();
                setControlIcon(false);
            } else {
                mediaPlayer.start();
                setControlIcon(true);
            }
        });
    }

    /** 视频页：自动播放，按钮控制暂停/继续 */
    private void showVideo() {
        showStage();
        videoView.setVisibility(View.VISIBLE);
        btnControl.setVisibility(View.VISIBLE);
        setControlIcon(true);

        Uri uri = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.android_demo);
        videoView.setVideoURI(uri);
        videoView.setOnPreparedListener(mp -> {
            mp.setLooping(true);
            videoView.start();
        });
        btnControl.setOnClickListener(v -> {
            if (playing) {
                videoView.pause();
                setControlIcon(false);
            } else {
                videoView.start();
                setControlIcon(true);
            }
        });
    }

    /** 逐帧动画页：img01~img06 连播 */
    private void showFrameAnimation() {
        showStage();
        ivFrame.setVisibility(View.VISIBLE);
        btnControl.setVisibility(View.VISIBLE);
        setControlIcon(true);

        ivFrame.setImageResource(R.drawable.frame_anim);
        frameAnim = (AnimationDrawable) ivFrame.getDrawable();
        ivFrame.post(() -> frameAnim.start());

        btnControl.setOnClickListener(v -> {
            if (playing) {
                frameAnim.stop();
                setControlIcon(false);
            } else {
                frameAnim.start();
                setControlIcon(true);
            }
        });
    }

    /** 补间动画页：绿色方块 android11 */
    private void showTweenAnimation(String type) {
        showStage();
        tvGreenBox.setVisibility(View.VISIBLE);

        Animation anim = createAnimation(type);
        anim.setDuration(1200);
        anim.setRepeatCount(Animation.INFINITE);
        anim.setRepeatMode("rotate".equals(type) ? Animation.RESTART : Animation.REVERSE);
        tvGreenBox.startAnimation(anim);
    }

    private Animation createAnimation(String type) {
        switch (type) {
            case "translate":
                return new TranslateAnimation(0, 180, 0, 0);
            case "scale":
                return new ScaleAnimation(1f, 1.5f, 1f, 1.5f,
                        Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.5f);
            case "rotate":
                return new RotateAnimation(0, 360,
                        Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.5f);
            case "alpha":
                return new AlphaAnimation(1.0f, 0.2f);
            case "combine":
                AnimationSet set = new AnimationSet(true);
                RotateAnimation rotate = new RotateAnimation(0, 360,
                        Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.5f);
                ScaleAnimation scale = new ScaleAnimation(1f, 1.4f, 1f, 1.4f,
                        Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.5f);
                set.addAnimation(rotate);
                set.addAnimation(scale);
                return set;
            default:
                return new AlphaAnimation(1f, 1f);
        }
    }

    private void showStage() {
        titleArea.setVisibility(View.GONE);
        lyricsScroll.setVisibility(View.GONE);
        stage.setVisibility(View.VISIBLE);
    }

    private void setControlIcon(boolean isPlaying) {
        playing = isPlaying;
        btnControl.setImageResource(isPlaying ? R.drawable.ic_pause_blue : R.drawable.ic_play_blue);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
        if (videoView != null) {
            videoView.stopPlayback();
        }
        if (frameAnim != null) {
            frameAnim.stop();
        }
        if (tvGreenBox != null) {
            tvGreenBox.clearAnimation();
        }
    }
}
