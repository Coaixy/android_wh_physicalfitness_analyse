package com.kwad.components.core.video;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.VideoPlayerStatus;
import com.kwad.sdk.core.video.a.c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {
    private static boolean alR = false;
    private static final AtomicInteger alS = new AtomicInteger(0);
    private final String TAG;
    private volatile int UM;
    private final int Ua;
    private int alA;
    private com.kwad.sdk.core.video.a.c alT;
    private int alU;
    private long alV;
    private Runnable alW;
    private com.kwad.sdk.contentalliance.a.a.b alX;
    private int alY;
    private List<c.d> alZ;
    private int alz;
    private final AtomicBoolean ama;
    private boolean amb;
    private boolean amc;
    private boolean amd;
    private volatile List<l> ame;
    private volatile List<com.kwad.components.core.video.a.c> amf;
    private volatile List<c.e> amg;
    private final c.f amh;
    private c.e ami;
    private c.i amj;
    private c.b amk;
    private c.InterfaceC0795c aml;
    private c.d amm;
    private c.a amn;
    private Handler iS;
    private AdTemplate mAdTemplate;
    private Context mContext;
    private DetailVideoView mDetailVideoView;
    private float mSpeed;
    private long mStartTime;

    public interface a {
        @WorkerThread
        void onReleaseSuccess();
    }

    public b(@Nullable DetailVideoView detailVideoView) {
        this(detailVideoView, 0);
    }

    private void bP(int i) {
        for (com.kwad.components.core.video.a.c cVar : this.amf) {
            if (i == 0) {
                cVar.onStart();
            } else if (i == 1) {
                cVar.onReset();
            } else if (i == 2) {
                try {
                    cVar.onRelease();
                } catch (Exception e) {
                    com.kwad.sdk.core.d.c.printStackTrace(e);
                }
            }
        }
    }

    private void bf(final boolean z) {
        if (this.alT == null) {
            return;
        }
        com.kwad.sdk.core.d.c.i(this.TAG, "start prepareAsync");
        if (this.amb) {
            if (this.ama.compareAndSet(false, true)) {
                com.kwad.sdk.utils.i.execute(new bi() { // from class: com.kwad.components.core.video.b.10
                    @Override // com.kwad.sdk.utils.bi
                    public final void doTask() {
                        com.kwad.sdk.core.d.c.i(b.this.TAG, "prepareAsync now:" + b.getStateString(b.this.UM));
                        if (b.this.alT == null) {
                            return;
                        }
                        try {
                            synchronized (b.this.alT) {
                                b.this.bg(z);
                            }
                        } finally {
                            try {
                            } finally {
                            }
                        }
                        try {
                            synchronized (b.this.ama) {
                                b.this.ama.notifyAll();
                            }
                        } catch (Exception e) {
                            com.kwad.sdk.core.d.c.printStackTrace(e);
                        }
                    }
                });
                return;
            }
            return;
        }
        try {
            bg(z);
        } catch (Throwable th) {
            if (getMediaPlayerType() != 2) {
                int i = this.alY;
                this.alY = i + 1;
                if (i <= 4) {
                    xo();
                }
            }
            com.kwad.sdk.core.d.c.i(this.TAG, "prepareAsync Exception:" + getStateString(this.UM));
            com.kwad.sdk.core.d.c.printStackTrace(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bg(boolean z) {
        b(this.alX);
        boolean xI = z ? this.alT.xI() : this.alT.prepareAsync();
        com.kwad.sdk.core.d.c.i(this.TAG, "prepareAsync forcePrepare: " + z + ", result: " + xI);
    }

    public static String getStateString(int i) {
        switch (i) {
            case -1:
                return "STATE_ERROR";
            case 0:
                return "STATE_IDLE";
            case 1:
                return "STATE_PREPARING";
            case 2:
                return "STATE_PREPARED";
            case 3:
                return "STATE_STARTED";
            case 4:
                return "STATE_PLAYING";
            case 5:
                return "STATE_PAUSED";
            case 6:
                return "STATE_BUFFERING_PLAYING";
            case 7:
                return "STATE_BUFFERING_PAUSED";
            case 8:
                return "PLAYER_STATE_STOPPED";
            case 9:
                return "STATE_COMPLETED";
            default:
                return "STATE_UNKNOWN";
        }
    }

    private void reset() {
        com.kwad.sdk.core.d.c.i(this.TAG, "reset:" + getStateString(this.UM) + "->STATE_IDLE");
        bP(1);
        this.alT.reset();
        this.UM = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setKeepScreenOn(boolean z) {
        DetailVideoView detailVideoView = this.mDetailVideoView;
        if (detailVideoView != null) {
            detailVideoView.setKeepScreenOn(z);
        }
    }

    private void setPlayType(int i) {
        VideoPlayerStatus videoPlayerStatus;
        com.kwad.sdk.contentalliance.a.a.b bVar = this.alX;
        if (bVar == null || (videoPlayerStatus = bVar.videoPlayerStatus) == null) {
            return;
        }
        videoPlayerStatus.mVideoPlayerType = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xj() {
        long currentPosition = getCurrentPosition();
        long duration = getDuration();
        if (this.ame != null) {
            Iterator<l> it = this.ame.iterator();
            while (it.hasNext()) {
                it.next().onMediaPlayProgress(duration, currentPosition);
            }
        }
    }

    private void xm() {
        this.alT.a(this.amh);
        this.alT.b(this.ami);
        this.alT.a(this.amj);
        this.alT.a(this.amk);
        this.alT.a(this.aml);
        this.alT.c(this.amm);
        this.alT.a(this.amn);
    }

    private void xn() {
        com.kwad.sdk.core.video.a.c cVar = this.alT;
        if (cVar == null) {
            return;
        }
        cVar.a((c.InterfaceC0795c) null);
        this.alT.a((c.b) null);
        this.alT.b((c.e) null);
        this.alT.a((c.i) null);
        this.alT.c(null);
        this.alT.a((c.g) null);
        this.alT.a((c.a) null);
    }

    private void xp() {
        xq();
        if (this.alW == null) {
            this.alW = new bi() { // from class: com.kwad.components.core.video.b.3
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    b.this.xj();
                    if (b.this.alW != null) {
                        b.this.iS.postDelayed(b.this.alW, (long) (500.0f / b.this.mSpeed));
                    }
                }
            };
        }
        this.iS.post(this.alW);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xq() {
        Runnable runnable = this.alW;
        if (runnable != null) {
            this.iS.removeCallbacks(runnable);
            this.alW = null;
        }
    }

    private boolean xr() {
        if (this.amc && ((Boolean) com.kwad.sdk.core.config.e.b(com.kwad.sdk.core.config.c.aPD)).booleanValue()) {
            return true;
        }
        return ((Boolean) com.kwad.sdk.core.config.e.b(com.kwad.sdk.core.config.c.aPD)).booleanValue() && ((Boolean) com.kwad.sdk.core.config.e.b(com.kwad.sdk.core.config.c.aPE)).booleanValue();
    }

    public final void clear() {
        this.ame.clear();
        this.amf.clear();
    }

    public final void complete() {
        com.kwad.sdk.core.video.a.c cVar = this.alT;
        if (cVar != null) {
            cVar.pause();
            this.alT.seekTo(0L);
        }
        if (this.UM != 9) {
            this.UM = 9;
            onPlayStateChanged(this.UM);
            com.kwad.sdk.core.video.a.a.a.fq("videoFinishPlay");
        }
    }

    public final boolean getAlphaVideoValid() {
        com.kwad.sdk.core.video.a.c cVar = this.alT;
        if (cVar != null) {
            return cVar instanceof g;
        }
        return false;
    }

    public final int getBufferPercentage() {
        return this.alU;
    }

    public final String getCurrentPlayingUrl() {
        com.kwad.sdk.core.video.a.c cVar = this.alT;
        return cVar == null ? "" : cVar.getCurrentPlayingUrl();
    }

    public final long getCurrentPosition() {
        com.kwad.sdk.core.video.a.c cVar = this.alT;
        if (cVar != null) {
            return cVar.getCurrentPosition();
        }
        return 0L;
    }

    public final long getDuration() {
        com.kwad.sdk.core.video.a.c cVar = this.alT;
        if (cVar != null) {
            return cVar.getDuration();
        }
        return 0L;
    }

    public final int getMediaPlayerType() {
        com.kwad.sdk.core.video.a.c cVar = this.alT;
        if (cVar != null) {
            return cVar.getMediaPlayerType();
        }
        return 0;
    }

    public final long getPlayDuration() {
        com.kwad.sdk.core.video.a.c cVar = this.alT;
        if (cVar != null) {
            return cVar.getCurrentPosition();
        }
        return 0L;
    }

    public final int getVideoHeight() {
        com.kwad.sdk.core.video.a.c cVar = this.alT;
        if (cVar != null) {
            return cVar.getVideoHeight();
        }
        return 0;
    }

    public final int getVideoWidth() {
        com.kwad.sdk.core.video.a.c cVar = this.alT;
        if (cVar != null) {
            return cVar.getVideoWidth();
        }
        return 0;
    }

    public final boolean isPlaying() {
        com.kwad.sdk.core.video.a.c cVar = this.alT;
        if (cVar != null) {
            return cVar.isPlaying();
        }
        return false;
    }

    @Deprecated
    public final boolean isPrepared() {
        return this.UM == 2 || this.UM == 3 || this.UM == 5 || this.UM == 8 || this.UM == 9;
    }

    @Deprecated
    public final boolean isPreparing() {
        return this.UM == 1;
    }

    public final void onPlayStateChanged(final int i) {
        if (this.ame == null) {
            return;
        }
        by.runOnUiThread(new bi() { // from class: com.kwad.components.core.video.b.2
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                for (l lVar : b.this.ame) {
                    switch (i) {
                        case -1:
                            b.this.setKeepScreenOn(false);
                            b.this.xq();
                            lVar.onMediaPlayError(b.this.alz, b.this.alA);
                            break;
                        case 1:
                            lVar.onMediaPreparing();
                            break;
                        case 2:
                            lVar.onMediaPrepared();
                            break;
                        case 3:
                            b.this.setKeepScreenOn(true);
                            lVar.onMediaPlayStart();
                            break;
                        case 4:
                            b.this.setKeepScreenOn(true);
                            lVar.onMediaPlaying();
                            break;
                        case 5:
                            b.this.setKeepScreenOn(false);
                            lVar.onMediaPlayPaused();
                            break;
                        case 6:
                            lVar.onVideoPlayBufferingPlaying();
                            break;
                        case 7:
                            lVar.onVideoPlayBufferingPaused();
                            break;
                        case 9:
                            if (b.this.alT != null && !b.this.alT.isLooping()) {
                                b.this.setKeepScreenOn(false);
                                b.this.xq();
                            }
                            lVar.onMediaPlayCompleted();
                            break;
                    }
                }
            }
        });
    }

    public final boolean pause() {
        boolean z;
        com.kwad.sdk.core.d.c.i(this.TAG, "pause mCurrentState: " + getStateString(this.UM));
        if (this.UM == 4) {
            this.alT.pause();
            com.kwad.sdk.core.d.c.i(this.TAG, "pause STATE_PLAYING->STATE_PAUSED");
            this.UM = 5;
            onPlayStateChanged(this.UM);
            com.kwad.sdk.core.video.a.a.a.fq("videoPausePlay");
            z = true;
        } else {
            z = false;
        }
        if (this.UM == 6) {
            this.alT.pause();
            com.kwad.sdk.core.d.c.i(this.TAG, "pause STATE_BUFFERING_PLAYING->STATE_PAUSED");
            this.UM = 7;
            onPlayStateChanged(this.UM);
            z = true;
        }
        if (this.UM == 3) {
            this.alT.pause();
            com.kwad.sdk.core.d.c.i(this.TAG, "pause STATE_STARTED->STATE_PAUSED");
            this.UM = 5;
            onPlayStateChanged(this.UM);
            com.kwad.sdk.core.video.a.a.a.fq("videoPausePlay");
            z = true;
        }
        if (this.UM != 9 || !this.alT.isLooping()) {
            return z;
        }
        this.alT.pause();
        com.kwad.sdk.core.d.c.i(this.TAG, "pause " + getStateString(this.UM) + "->STATE_PAUSED");
        this.UM = 5;
        onPlayStateChanged(this.UM);
        return true;
    }

    public final void prepareAsync() {
        bf(false);
    }

    public final void release() {
        a((a) null);
    }

    public final void releaseAsync() {
        a((a) null, true);
    }

    public final void restart() {
        if (this.alT != null && this.UM == 9) {
            start();
        }
        setPlayType(3);
    }

    public final void resume() {
        try {
            if (this.alT == null) {
                com.kwad.sdk.core.d.c.e(this.TAG, "resume but mMediaPlayer is null");
                return;
            }
            com.kwad.sdk.core.d.c.i(this.TAG, "resume state: " + getStateString(this.UM));
            if (this.UM != 2 && this.UM != 3 && this.UM != 0) {
                if (this.UM == 5) {
                    this.alT.start();
                    com.kwad.sdk.core.d.c.i(this.TAG, "resume:" + getStateString(this.UM) + "->STATE_PLAYING");
                    this.UM = 4;
                    onPlayStateChanged(this.UM);
                    setPlayType(2);
                    com.kwad.sdk.core.video.a.a.a.fq("videoResumePlay");
                    return;
                }
                if (this.UM == 7) {
                    this.alT.start();
                    com.kwad.sdk.core.d.c.i(this.TAG, "resume:" + getStateString(this.UM) + "->STATE_BUFFERING_PLAYING");
                    this.UM = 6;
                    onPlayStateChanged(this.UM);
                    return;
                }
                if (this.UM == 9) {
                    start();
                    return;
                }
                if (this.UM != 1) {
                    com.kwad.sdk.core.d.c.w(this.TAG, "resume: " + getStateString(this.UM) + " 此时不能调用resume()方法.");
                    return;
                }
                return;
            }
            com.kwad.sdk.core.d.c.i(this.TAG, "resume:" + getStateString(this.UM) + "->start()");
            start();
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public final void seekTo(long j) {
        com.kwad.sdk.core.video.a.c cVar = this.alT;
        if (cVar != null) {
            cVar.seekTo(j);
        }
    }

    public final void setAudioEnabled(boolean z) {
        if (z) {
            setVolume(1.0f, 1.0f);
        } else {
            setVolume(0.0f, 0.0f);
        }
    }

    public final void setIsAlphaVideoPlayer(boolean z) {
        DetailVideoView detailVideoView = this.mDetailVideoView;
        if (detailVideoView != null) {
            detailVideoView.setIsAlphaVideoView(z);
        }
        this.amc = z;
    }

    public final void setRadius(float f, float f2, float f3, float f4) {
        this.mDetailVideoView.setRadius(f, f2, f3, f4);
    }

    public final void setSpeed(float f) {
        com.kwad.sdk.core.video.a.c cVar = this.alT;
        if (cVar == null) {
            return;
        }
        if (f > 0.0f) {
            this.mSpeed = f;
        }
        cVar.setSpeed(f);
    }

    public final void setSurface(Surface surface) {
        com.kwad.sdk.core.video.a.c cVar = this.alT;
        if (cVar != null) {
            cVar.setSurface(surface);
        }
    }

    public final void setTKPlayer() {
        this.amd = true;
    }

    public final void setVolume(float f, float f2) {
        com.kwad.sdk.core.video.a.c cVar = this.alT;
        if (cVar == null) {
            return;
        }
        try {
            cVar.setVolume(f, f2);
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(th);
        }
    }

    public final void start() {
        try {
            if (this.alT == null) {
                return;
            }
            com.kwad.sdk.core.d.c.i(this.TAG, "start state: " + getStateString(this.UM));
            bP(0);
            if (this.UM == 0) {
                com.kwad.sdk.core.d.c.i(this.TAG, "start still not prepared well forcePrepare");
                bf(true);
                return;
            }
            if (this.UM != 2 && this.UM != 9) {
                if (this.UM == 3) {
                    this.alT.start();
                    return;
                } else {
                    if (this.UM == 5) {
                        resume();
                        return;
                    }
                    return;
                }
            }
            this.mStartTime = System.currentTimeMillis();
            if (this.alV != 0) {
                this.alT.seekTo((int) r5);
            }
            this.alT.start();
            com.kwad.sdk.core.video.a.a.a.fq("videoStartPlay");
            com.kwad.sdk.core.d.c.i(this.TAG, "start:" + getStateString(this.UM) + "->STATE_STARTED");
            com.kwad.sdk.contentalliance.a.a.b bVar = this.alX;
            if (bVar != null && bVar.videoPlayerStatus != null) {
                if (this.UM == 2) {
                    if (this.alX.videoPlayerStatus.mVideoPlayerType == 0) {
                        setPlayType(1);
                    } else {
                        setPlayType(3);
                    }
                } else if (this.UM == 9) {
                    setPlayType(3);
                }
            }
            this.UM = 3;
            onPlayStateChanged(this.UM);
            xp();
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public final void stopAndPrepareAsync() {
        com.kwad.sdk.core.d.c.i(this.TAG, "stopAndPrepareAsync state: " + getStateString(this.UM));
        if (this.UM == 1 || this.UM == 2) {
            return;
        }
        if (this.UM == 3 || this.UM == 4 || this.UM == 5 || this.UM == 6 || this.UM == 7 || this.UM == 8 || this.UM == 9) {
            try {
                this.alT.stop();
                this.UM = 8;
                onPlayStateChanged(this.UM);
                prepareAsync();
                return;
            } catch (Exception unused) {
            }
        }
        release();
    }

    public final com.kwad.sdk.core.video.a.c xl() {
        return this.alT;
    }

    public final void xo() {
        if (this.alT == null) {
            com.kwad.sdk.core.d.c.w("resetAndPlay", "mMediaPlayer is null");
            return;
        }
        if (this.UM == 2 || this.UM == 3 || this.UM == 4 || this.UM == 5) {
            com.kwad.sdk.core.d.c.w("resetAndPlay", "can not resetAndPlay in state:");
            return;
        }
        reset();
        xn();
        xm();
        prepareAsync();
    }

    private b(@Nullable DetailVideoView detailVideoView, int i) {
        this.UM = 0;
        this.iS = new Handler(Looper.getMainLooper());
        this.mStartTime = 0L;
        this.alY = 0;
        this.alZ = new CopyOnWriteArrayList();
        this.ama = new AtomicBoolean(false);
        this.amb = false;
        this.amc = false;
        this.amd = false;
        this.mSpeed = 1.0f;
        this.ame = new CopyOnWriteArrayList();
        this.amf = new CopyOnWriteArrayList();
        this.amg = new CopyOnWriteArrayList();
        this.amh = new c.f() { // from class: com.kwad.components.core.video.b.1
            @Override // com.kwad.sdk.core.video.a.c.f
            public final void xs() {
                b.this.UM = 1;
                b bVar = b.this;
                bVar.onPlayStateChanged(bVar.UM);
            }
        };
        this.ami = new c.e() { // from class: com.kwad.components.core.video.b.4
            @Override // com.kwad.sdk.core.video.a.c.e
            public final void a(com.kwad.sdk.core.video.a.c cVar) {
                try {
                    com.kwad.sdk.core.d.c.i(b.this.TAG, "onPrepared:" + b.getStateString(b.this.UM) + "->STATE_PREPARED");
                    b.this.UM = 2;
                    b bVar = b.this;
                    bVar.onPlayStateChanged(bVar.UM);
                    Iterator it = b.this.amg.iterator();
                    while (it.hasNext()) {
                        ((c.e) it.next()).a(b.this.alT);
                    }
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        };
        this.amj = new c.i() { // from class: com.kwad.components.core.video.b.5
            @Override // com.kwad.sdk.core.video.a.c.i
            public final void m(int i2, int i3) {
                if (b.this.mDetailVideoView != null) {
                    b.this.mDetailVideoView.adaptVideoSize(i2, i3);
                }
                com.kwad.sdk.core.d.c.i(b.this.TAG, "onVideoSizeChanged ——> width：" + i2 + "， height：" + i3);
            }
        };
        this.amk = new c.b() { // from class: com.kwad.components.core.video.b.6
            @Override // com.kwad.sdk.core.video.a.c.b
            public final void tJ() {
                b.this.UM = 9;
                b bVar = b.this;
                bVar.onPlayStateChanged(bVar.UM);
                com.kwad.sdk.core.video.a.a.a.fq("videoFinishPlay");
            }
        };
        this.aml = new c.InterfaceC0795c() { // from class: com.kwad.components.core.video.b.7
            @Override // com.kwad.sdk.core.video.a.c.InterfaceC0795c
            public final boolean n(int i2, int i3) {
                if (i2 == -38) {
                    return true;
                }
                b.this.UM = -1;
                b.this.alz = i2;
                b.this.alA = i3;
                b bVar = b.this;
                bVar.onPlayStateChanged(bVar.UM);
                com.kwad.sdk.core.d.c.i(b.this.TAG, "onError ——> STATE_ERROR ———— what：" + i2 + ", extra: " + i3);
                return true;
            }
        };
        this.amm = new c.d() { // from class: com.kwad.components.core.video.b.8
            @Override // com.kwad.sdk.core.video.a.c.d
            public final boolean o(int i2, int i3) {
                if (i2 == 3) {
                    b.this.UM = 4;
                    b bVar = b.this;
                    bVar.onPlayStateChanged(bVar.UM);
                    com.kwad.sdk.core.d.c.i(b.this.TAG, "onInfo:" + b.getStateString(b.this.UM) + "->STATE_PLAYING, time: " + (System.currentTimeMillis() - b.this.mStartTime));
                } else if (i2 == 701) {
                    if (b.this.UM == 5 || b.this.UM == 7) {
                        b.this.UM = 7;
                        com.kwad.sdk.core.d.c.i(b.this.TAG, "onInfo ——> MEDIA_INFO_BUFFERING_START：STATE_BUFFERING_PAUSED");
                    } else {
                        b.this.UM = 6;
                        com.kwad.sdk.core.d.c.i(b.this.TAG, "onInfo ——> MEDIA_INFO_BUFFERING_START：STATE_BUFFERING_PLAYING");
                    }
                    b bVar2 = b.this;
                    bVar2.onPlayStateChanged(bVar2.UM);
                } else if (i2 == 702) {
                    if (b.this.UM == 6) {
                        b.this.UM = 4;
                        b bVar3 = b.this;
                        bVar3.onPlayStateChanged(bVar3.UM);
                        com.kwad.sdk.core.d.c.i(b.this.TAG, "onInfo ——> MEDIA_INFO_BUFFERING_END： STATE_PLAYING");
                    }
                    if (b.this.UM == 7) {
                        b.this.UM = 5;
                        b bVar4 = b.this;
                        bVar4.onPlayStateChanged(bVar4.UM);
                        com.kwad.sdk.core.d.c.i(b.this.TAG, "onInfo ——> MEDIA_INFO_BUFFERING_END： STATE_PAUSED");
                    }
                } else if (i2 != 10001) {
                    if (i2 == 801) {
                        com.kwad.sdk.core.d.c.i(b.this.TAG, "视频不能seekTo，为直播视频");
                    } else {
                        com.kwad.sdk.core.d.c.i(b.this.TAG, "onInfo ——> what：" + i2);
                    }
                }
                b bVar5 = b.this;
                bVar5.a(bVar5.alT, i2, i3);
                return true;
            }
        };
        this.amn = new c.a() { // from class: com.kwad.components.core.video.b.9
            @Override // com.kwad.sdk.core.video.a.c.a
            public final void bh(int i2) {
                b.this.alU = i2;
            }
        };
        this.mDetailVideoView = detailVideoView;
        if (detailVideoView != null) {
            this.mContext = detailVideoView.getContext().getApplicationContext();
        }
        this.Ua = 0;
        String str = "DetailMediaPlayerImpl[0]";
        this.TAG = str;
        com.kwad.sdk.core.d.c.i(str, "create DetailMediaPlayerImpl");
    }

    public final void c(l lVar) {
        this.ame.add(lVar);
    }

    public final void d(l lVar) {
        this.ame.remove(lVar);
    }

    public final void a(@NonNull com.kwad.sdk.contentalliance.a.a.b bVar, @NonNull DetailVideoView detailVideoView) {
        a(bVar, true, true, detailVideoView);
    }

    public final void b(c.d dVar) {
        if (dVar == null) {
            return;
        }
        this.alZ.remove(dVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0056 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(@androidx.annotation.NonNull com.kwad.sdk.contentalliance.a.a.b r6, boolean r7, boolean r8, @androidx.annotation.NonNull com.kwad.components.core.video.DetailVideoView r9) {
        /*
            r5 = this;
            java.lang.String r0 = r5.TAG
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "initMediaPlayer enablePreLoad:"
            r1.<init>(r2)
            r1.append(r7)
            java.lang.String r1 = r1.toString()
            com.kwad.sdk.core.d.c.i(r0, r1)
            if (r6 == 0) goto L8a
            if (r9 != 0) goto L19
            goto L8a
        L19:
            com.kwad.sdk.core.config.e.Fr()
            boolean r0 = r5.xr()
            r1 = 0
            if (r0 == 0) goto L42
            com.kwad.components.core.video.g r0 = new com.kwad.components.core.video.g     // Catch: java.lang.Throwable -> L3a
            com.kwad.sdk.core.response.model.AdTemplate r2 = r5.mAdTemplate     // Catch: java.lang.Throwable -> L3a
            r0.<init>(r6, r2)     // Catch: java.lang.Throwable -> L3a
            boolean r2 = com.kwad.components.core.video.g.isWaynePlayerReady()     // Catch: java.lang.Throwable -> L3a
            if (r2 == 0) goto L42
            java.lang.String r1 = r5.TAG     // Catch: java.lang.Throwable -> L38
            java.lang.String r2 = "constructPlayer KwaiWaynePlayer"
            com.kwad.sdk.core.d.c.i(r1, r2)     // Catch: java.lang.Throwable -> L38
            goto L41
        L38:
            r1 = move-exception
            goto L3e
        L3a:
            r0 = move-exception
            r4 = r1
            r1 = r0
            r0 = r4
        L3e:
            com.kwad.sdk.service.ServiceProvider.reportSdkCaughtException(r1)
        L41:
            r1 = r0
        L42:
            if (r1 != 0) goto L54
            android.content.Context r0 = r5.mContext
            boolean r1 = com.kwad.sdk.core.config.e.Fr()
            boolean r2 = com.kwad.sdk.core.config.e.Fs()
            int r3 = r5.Ua
            com.kwad.sdk.core.video.a.c r1 = com.kwad.sdk.core.video.a.e.a(r0, r7, r1, r2, r3)
        L54:
            if (r1 == 0) goto L83
            com.kwad.components.core.video.DetailVideoView r7 = r5.mDetailVideoView     // Catch: java.lang.Throwable -> L62
            if (r7 == 0) goto L64
            int r0 = r1.getMediaPlayerType()     // Catch: java.lang.Throwable -> L62
            r7.bQ(r0)     // Catch: java.lang.Throwable -> L62
            goto L64
        L62:
            r7 = move-exception
            goto L80
        L64:
            java.lang.String r7 = r5.TAG     // Catch: java.lang.Throwable -> L62
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L62
            java.lang.String r2 = "initMediaPlayer "
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L62
            java.lang.Class r2 = r1.getClass()     // Catch: java.lang.Throwable -> L62
            java.lang.String r2 = r2.getName()     // Catch: java.lang.Throwable -> L62
            r0.append(r2)     // Catch: java.lang.Throwable -> L62
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L62
            com.kwad.sdk.core.d.c.i(r7, r0)     // Catch: java.lang.Throwable -> L62
            goto L83
        L80:
            com.kwad.sdk.core.d.c.printStackTraceOnly(r7)
        L83:
            r7 = 0
            r1.setLooping(r7)
            r5.a(r6, r8, r9, r1)
        L8a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwad.components.core.video.b.a(com.kwad.sdk.contentalliance.a.a.b, boolean, boolean, com.kwad.components.core.video.DetailVideoView):void");
    }

    public final void b(@NonNull com.kwad.sdk.contentalliance.a.a.b bVar) {
        try {
            if (!TextUtils.isEmpty(bVar.videoUrl)) {
                com.kwad.sdk.core.d.c.d(this.TAG, "videoUrl=" + bVar.videoUrl);
                this.alT.b(bVar);
                return;
            }
            com.kwad.sdk.core.d.c.e(this.TAG, "videoUrl is null");
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTrace(e);
        }
    }

    private void a(@NonNull com.kwad.sdk.contentalliance.a.a.b bVar, boolean z, @NonNull DetailVideoView detailVideoView, @NonNull com.kwad.sdk.core.video.a.c cVar) {
        com.kwad.sdk.core.d.c.i(this.TAG, "initMediaPlayer " + this.alT);
        if (bVar == null || detailVideoView == null || cVar == null) {
            return;
        }
        if (this.mContext == null) {
            this.mContext = detailVideoView.getContext().getApplicationContext();
        }
        this.amb = z;
        this.alX = bVar;
        com.kwad.components.core.video.a.a a2 = com.kwad.components.core.video.a.d.a(bVar.adTemplate, this.mAdTemplate, bVar.videoUrl, cVar.getMediaPlayerType(), this.amd);
        c(a2);
        a(a2);
        DetailVideoView detailVideoView2 = this.mDetailVideoView;
        if (detailVideoView2 != detailVideoView) {
            com.kwad.sdk.core.d.c.i(this.TAG, "initMediaPlayer videoView changed");
            if (detailVideoView2 != null) {
                detailVideoView2.setMediaPlayer(null);
                detailVideoView.setKeepScreenOn(detailVideoView2.getKeepScreenOn());
                detailVideoView2.setKeepScreenOn(false);
            }
            this.mDetailVideoView = detailVideoView;
        }
        detailVideoView.setMediaPlayer(this);
        if (this.alT != cVar) {
            com.kwad.sdk.core.d.c.i(this.TAG, "initMediaPlayer mediaPlayer changed");
            com.kwad.sdk.core.video.a.c cVar2 = this.alT;
            if (cVar2 != null) {
                cVar.setLooping(cVar2.isLooping());
                xn();
                this.alT.release();
            }
            this.alT = cVar;
            reset();
            xm();
            cVar.setAudioStreamType(3);
        } else {
            com.kwad.sdk.core.d.c.i(this.TAG, "initMediaPlayer mediaPlayer not changed");
            reset();
            xn();
            xm();
        }
        this.alT.setSurface(detailVideoView.amx);
    }

    public b(@Nullable DetailVideoView detailVideoView, @NonNull AdTemplate adTemplate) {
        this(detailVideoView);
        this.mAdTemplate = adTemplate;
    }

    public final void start(long j) {
        this.alV = j;
        start();
    }

    public final void a(c.e eVar) {
        this.amg.add(eVar);
    }

    public final void a(c.d dVar) {
        if (dVar == null) {
            return;
        }
        this.alZ.add(dVar);
    }

    public final void a(com.kwad.sdk.core.video.a.c cVar, int i, int i2) {
        Iterator<c.d> it = this.alZ.iterator();
        while (it.hasNext()) {
            c.d next = it.next();
            if (next == null) {
                it.remove();
            } else {
                next.o(i, i2);
            }
        }
    }

    public final void a(final a aVar, boolean z) {
        if (this.alT == null) {
            return;
        }
        com.kwad.sdk.core.d.c.i(this.TAG, "release:" + getStateString(this.UM) + "->STATE_IDLE");
        setKeepScreenOn(false);
        this.iS.removeCallbacksAndMessages(null);
        xq();
        xn();
        this.mDetailVideoView = null;
        final com.kwad.sdk.core.video.a.c cVar = this.alT;
        if (cVar != null) {
            if (z) {
                com.kwad.sdk.utils.i.execute(new bi() { // from class: com.kwad.components.core.video.b.11
                    @Override // com.kwad.sdk.utils.bi
                    public final void doTask() {
                        b.this.a(cVar, aVar);
                    }
                });
            } else {
                a(cVar, aVar);
            }
            this.alT = null;
        }
        this.UM = 0;
        this.alY = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.kwad.sdk.core.video.a.c cVar, a aVar) {
        if (cVar == null) {
            return;
        }
        com.kwad.sdk.core.d.c.i(this.TAG, "releaseMediaPlayer:" + getStateString(this.UM) + "->STATE_IDLE");
        try {
            bP(2);
            cVar.release();
            if (aVar != null) {
                aVar.onReleaseSuccess();
            }
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTrace(th);
        }
    }

    public final void a(a aVar) {
        a(aVar, true);
    }

    private void a(com.kwad.components.core.video.a.c cVar) {
        this.amf.add(cVar);
    }

    public final void a(com.kwad.sdk.contentalliance.a.a.a aVar) {
        com.kwad.sdk.core.video.a.c cVar = this.alT;
        if (cVar instanceof com.kwad.sdk.core.video.a.d) {
            ((com.kwad.sdk.core.video.a.d) cVar).a(aVar);
        }
    }
}
