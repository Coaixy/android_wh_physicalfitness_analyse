package com.byazt.us;

import android.graphics.SurfaceTexture;
import android.view.SurfaceHolder;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface lg {

    public interface st {
        void onBufferEnd(lg lgVar, int i);

        void onBufferStart(lg lgVar, int i, int i2, int i3);

        void onBufferingUpdate(lg lgVar, int i);

        void onCompletion(lg lgVar);

        void onError(lg lgVar, eb ebVar);

        void onMonitorLog(lg lgVar, JSONObject jSONObject, String str);

        void onPause(lg lgVar);

        void onPlayPositionUpdate(lg lgVar, long j, long j2);

        void onPrepared(lg lgVar);

        void onRelease(lg lgVar);

        void onRenderStart(lg lgVar, long j);

        void onResume(lg lgVar);

        void onSeekCompletion(lg lgVar, boolean z);

        void onVideoSizeChanged(lg lgVar, int i, int i2);
    }

    void addIVideoPlayerCallback(st stVar);

    int getBufferCount();

    String getCodec();

    long getCurrentPosition();

    SurfaceHolder getSurfaceHolder();

    SurfaceTexture getSurfaceTexture();

    long getTotalBufferTime();

    int getUpdateProgressInterval();

    long getVideoDuration();

    int getVideoHeight();

    int getVideoWidth();

    boolean isCompleted();

    boolean isFirstFrameSuccess();

    boolean isLooping();

    boolean isPaused();

    boolean isPlaying();

    boolean isPrepared();

    boolean isReleased();

    boolean isStarted();

    void pause();

    void play();

    void release();

    void removeIVideoPlayerCallback(st stVar);

    void reset();

    void restart();

    void seekTo(long j);

    void setDataSource(ek ekVar);

    void setDisplay(SurfaceHolder surfaceHolder);

    void setLoop(boolean z);

    void setPlaySpeedRatio(float f);

    void setQuietPlay(boolean z);

    void setSeekMode(int i);

    void setSurface(SurfaceTexture surfaceTexture);

    void setSurfaceValid(boolean z);

    void setUpdateProgressInterval(int i);

    void start(boolean z, long j, boolean z2);

    void stop();
}
