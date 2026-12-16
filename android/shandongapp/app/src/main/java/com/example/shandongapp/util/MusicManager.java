package com.example.shandongapp.util;

import android.content.Context;
import android.media.MediaPlayer;
import android.util.Log;

import com.example.shandongapp.R;

/**
 * 背景音乐管理器。
 * 使用 MediaPlayer 循环播放 res/raw/bgm.mp3，支持播放/暂停、按设置开关控制，并在销毁时释放资源。
 * 资源缺失或初始化异常时仅记录日志，不影响界面运行。
 */
public class MusicManager {
    private static final String TAG = "MusicManager";
    private static volatile MusicManager instance;

    private final Context appContext;
    private MediaPlayer player;

    private MusicManager(Context context) {
        appContext = context.getApplicationContext();
    }

    public static MusicManager getInstance(Context context) {
        if (instance == null) {
            synchronized (MusicManager.class) {
                if (instance == null) {
                    instance = new MusicManager(context);
                }
            }
        }
        return instance;
    }

    /** 依据设置开关尝试播放；若音乐关闭则暂停。 */
    public synchronized void start() {
        SessionManager session = new SessionManager(appContext);
        if (!session.isMusicEnabled()) {
            pause();
            return;
        }
        if (player == null) {
            try {
                // MediaPlayer.create 会自动 prepare；返回 null 表示资源不可用。
                player = MediaPlayer.create(appContext, R.raw.bgm);
                if (player == null) {
                    Log.w(TAG, "bgm.mp3 资源不可用，跳过背景音乐");
                    return;
                }
                player.setLooping(true);
                player.setVolume(0.55f, 0.55f);
                player.setOnErrorListener((mp, what, extra) -> {
                    Log.w(TAG, "MediaPlayer 错误: what=" + what + " extra=" + extra);
                    resetPlayer();
                    return true;
                });
            } catch (Exception e) {
                Log.w(TAG, "初始化 MediaPlayer 失败", e);
                resetPlayer();
                return;
            }
        }
        try {
            if (!player.isPlaying()) {
                player.start();
            }
        } catch (Exception e) {
            Log.w(TAG, "播放背景音乐失败", e);
            resetPlayer();
        }
    }

    public synchronized void pause() {
        if (player != null) {
            try {
                if (player.isPlaying()) {
                    player.pause();
                }
            } catch (Exception e) {
                Log.w(TAG, "暂停背景音乐失败", e);
            }
        }
    }

    /** 设置开关变化时调用，立即生效。 */
    public synchronized void toggle(boolean enabled) {
        if (enabled) {
            start();
        } else {
            pause();
        }
    }

    public synchronized void release() {
        resetPlayer();
    }

    private void resetPlayer() {
        if (player != null) {
            try {
                player.stop();
            } catch (Exception ignore) {
            }
            try {
                player.release();
            } catch (Exception ignore) {
            }
            player = null;
        }
    }
}
