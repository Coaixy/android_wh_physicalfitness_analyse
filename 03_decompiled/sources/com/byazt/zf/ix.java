package com.byazt.zf;

import android.graphics.SurfaceTexture;
import android.text.TextUtils;
import android.view.SurfaceHolder;
import com.byazt.hd.ax;
import com.byazt.lra.ix;
import com.byazt.o.l;
import com.byazt.us.eb;
import com.byazt.us.ek;
import com.byazt.us.lg;
import com.byazt.ya.LottieAnimationView;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 318, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements lg {
    public final int ix;
    public boolean k;
    public final int l;
    public final lg lg;
    public long re;
    public LottieAnimationView sl;
    public final com.byazt.u.ix v;
    public final String st = "UpieVideoPlayer";
    public int eb = 0;
    public volatile boolean mi = false;
    public volatile boolean dm = false;
    public final Map<lg.st, lg.st> m = new ConcurrentHashMap();

    public ix(lg lgVar, com.byazt.lra.st stVar, com.byazt.o.ix ixVar, com.byazt.u.ix ixVar2) {
        this.lg = lgVar;
        this.ix = stVar.k();
        this.l = stVar.eb();
        this.v = ixVar2;
        if (ixVar2 instanceof UpieVideoView) {
            LottieAnimationView lottieAnimationView = ((UpieVideoView) ixVar2).getLottieAnimationView();
            this.sl = lottieAnimationView;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVideoStats(ixVar);
            }
        }
        st(stVar.st());
    }

    public static /* synthetic */ int st(ix ixVar) {
        int i = ixVar.eb;
        ixVar.eb = i + 1;
        return i;
    }

    @Override // com.byazt.us.lg
    public void addIVideoPlayerCallback(final lg.st stVar) {
        if (stVar == null) {
            return;
        }
        lg.st stVar2 = new lg.st() { // from class: com.byazt.zf.ix.5
            @Override // com.byazt.us.lg.st
            public void onBufferEnd(lg lgVar, int i) {
                stVar.onBufferEnd(ix.this, i);
            }

            @Override // com.byazt.us.lg.st
            public void onBufferStart(lg lgVar, int i, int i2, int i3) {
                stVar.onBufferStart(ix.this, i, i2, i3);
            }

            @Override // com.byazt.us.lg.st
            public void onBufferingUpdate(lg lgVar, int i) {
                stVar.onBufferingUpdate(ix.this, i);
            }

            @Override // com.byazt.us.lg.st
            public void onCompletion(lg lgVar) {
                stVar.onCompletion(ix.this);
            }

            @Override // com.byazt.us.lg.st
            public void onError(lg lgVar, eb ebVar) {
                ix.this.st(ebVar);
            }

            @Override // com.byazt.us.lg.st
            public void onMonitorLog(lg lgVar, JSONObject jSONObject, String str) {
                stVar.onMonitorLog(ix.this, jSONObject, str);
            }

            @Override // com.byazt.us.lg.st
            public void onPause(lg lgVar) {
                stVar.onPause(ix.this);
            }

            @Override // com.byazt.us.lg.st
            public void onPlayPositionUpdate(lg lgVar, long j, long j2) {
                stVar.onPlayPositionUpdate(ix.this, j, j2);
            }

            @Override // com.byazt.us.lg.st
            public void onPrepared(lg lgVar) {
                com.byazt.sc.ix.st(new Runnable() { // from class: com.byazt.zf.ix.5.2
                    @Override // java.lang.Runnable
                    public void run() {
                        ix.this.dm = true;
                        if (!ix.this.mi) {
                            ix.this.lg.pause();
                        }
                        AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                        stVar.onPrepared(ix.this);
                        ix.this.st();
                    }
                });
            }

            @Override // com.byazt.us.lg.st
            public void onRelease(lg lgVar) {
                stVar.onRelease(ix.this);
            }

            @Override // com.byazt.us.lg.st
            public void onRenderStart(lg lgVar, final long j) {
                com.byazt.sc.ix.st(new Runnable() { // from class: com.byazt.zf.ix.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                        stVar.onRenderStart(ix.this, j);
                    }
                });
            }

            @Override // com.byazt.us.lg.st
            public void onResume(lg lgVar) {
                stVar.onResume(ix.this);
            }

            @Override // com.byazt.us.lg.st
            public void onSeekCompletion(lg lgVar, boolean z) {
                stVar.onSeekCompletion(ix.this, z);
            }

            @Override // com.byazt.us.lg.st
            public void onVideoSizeChanged(lg lgVar, int i, int i2) {
                lg.st stVar3 = stVar;
                ix ixVar = ix.this;
                stVar3.onVideoSizeChanged(ixVar, ixVar.ix, ix.this.l);
            }
        };
        this.m.put(stVar, stVar2);
        this.lg.addIVideoPlayerCallback(stVar2);
    }

    @Override // com.byazt.us.lg
    public int getBufferCount() {
        return this.lg.getBufferCount();
    }

    @Override // com.byazt.us.lg
    public String getCodec() {
        return "";
    }

    @Override // com.byazt.us.lg
    public long getCurrentPosition() {
        return this.lg.getCurrentPosition();
    }

    @Override // com.byazt.us.lg
    public SurfaceHolder getSurfaceHolder() {
        return this.lg.getSurfaceHolder();
    }

    @Override // com.byazt.us.lg
    public SurfaceTexture getSurfaceTexture() {
        return this.lg.getSurfaceTexture();
    }

    @Override // com.byazt.us.lg
    public long getTotalBufferTime() {
        return this.lg.getTotalBufferTime();
    }

    @Override // com.byazt.us.lg
    public int getUpdateProgressInterval() {
        return this.lg.getUpdateProgressInterval();
    }

    @Override // com.byazt.us.lg
    public long getVideoDuration() {
        return this.lg.getVideoDuration();
    }

    @Override // com.byazt.us.lg
    public int getVideoHeight() {
        return this.l;
    }

    @Override // com.byazt.us.lg
    public int getVideoWidth() {
        return this.ix;
    }

    @Override // com.byazt.us.lg
    public boolean isCompleted() {
        boolean z = !this.k && this.lg.isCompleted();
        ax.st("UpieVideoPlayer", "--==--isCompleted: " + z + ",      errorInvoked: " + this.k);
        return z;
    }

    @Override // com.byazt.us.lg
    public boolean isFirstFrameSuccess() {
        return this.lg.isFirstFrameSuccess();
    }

    @Override // com.byazt.us.lg
    public boolean isLooping() {
        return this.lg.isLooping();
    }

    @Override // com.byazt.us.lg
    public boolean isPaused() {
        boolean z = !this.k && this.lg.isPaused();
        ax.st("UpieVideoPlayer", "--==--isPaused: " + z + ",      errorInvoked: " + this.k);
        return z;
    }

    @Override // com.byazt.us.lg
    public boolean isPlaying() {
        boolean z = !this.k && this.lg.isPlaying();
        ax.st("UpieVideoPlayer", "--==--isPlaying: " + z + ",      errorInvoked: " + this.k);
        return z;
    }

    @Override // com.byazt.us.lg
    public boolean isPrepared() {
        boolean z = !this.k && this.lg.isPrepared();
        ax.st("UpieVideoPlayer", "--==--isPrepared: " + z + ",     errorInvoked: " + this.k);
        return z;
    }

    @Override // com.byazt.us.lg
    public boolean isReleased() {
        boolean z = !this.k && this.lg.isReleased();
        ax.st("UpieVideoPlayer", "--==--isReleased: " + z + ",      errorInvoked: " + this.k);
        return z;
    }

    @Override // com.byazt.us.lg
    public boolean isStarted() {
        boolean z = !this.k && this.lg.isStarted();
        ax.st("UpieVideoPlayer", "--==--isStarted: " + z + ",      errorInvoked: " + this.k);
        return z;
    }

    @Override // com.byazt.us.lg
    public void pause() {
        ax.st("UpieVideoPlayer", "--==--pause");
        this.lg.pause();
        LottieAnimationView lottieAnimationView = this.sl;
        if (lottieAnimationView != null) {
            lottieAnimationView.mi();
        }
        com.byazt.u.ix ixVar = this.v;
        if (ixVar instanceof UpieVideoView) {
            ((UpieVideoView) ixVar).ix();
        }
    }

    @Override // com.byazt.us.lg
    public void play() {
        ax.st("UpieVideoPlayer", "--==--play");
        this.lg.play();
        LottieAnimationView lottieAnimationView = this.sl;
        if (lottieAnimationView != null) {
            lottieAnimationView.ix();
        }
        com.byazt.u.ix ixVar = this.v;
        if (ixVar instanceof UpieVideoView) {
            ((UpieVideoView) ixVar).st();
        }
    }

    @Override // com.byazt.us.lg
    public void release() {
        ax.st("UpieVideoPlayer", "--==--release");
        this.lg.release();
        LottieAnimationView lottieAnimationView = this.sl;
        if (lottieAnimationView != null) {
            lottieAnimationView.re();
        }
        com.byazt.u.ix ixVar = this.v;
        if (ixVar instanceof UpieVideoView) {
            ((UpieVideoView) ixVar).ix();
        }
    }

    @Override // com.byazt.us.lg
    public void removeIVideoPlayerCallback(lg.st stVar) {
        lg.st remove = this.m.remove(stVar);
        if (remove != null) {
            this.lg.removeIVideoPlayerCallback(remove);
        }
    }

    @Override // com.byazt.us.lg
    public void reset() {
        ax.st("UpieVideoPlayer", "--==--reset");
        this.lg.reset();
        LottieAnimationView lottieAnimationView = this.sl;
        if (lottieAnimationView != null) {
            lottieAnimationView.mi();
            this.sl.setProgress(0.0f);
        }
        com.byazt.u.ix ixVar = this.v;
        if (ixVar instanceof UpieVideoView) {
            ((UpieVideoView) ixVar).ix();
        }
    }

    @Override // com.byazt.us.lg
    public void restart() {
        ax.st("UpieVideoPlayer", "--==--restart");
        this.lg.restart();
        LottieAnimationView lottieAnimationView = this.sl;
        if (lottieAnimationView != null) {
            lottieAnimationView.re();
            this.sl.setProgress(0.0f);
            this.sl.st();
        }
        com.byazt.u.ix ixVar = this.v;
        if (ixVar instanceof UpieVideoView) {
            ((UpieVideoView) ixVar).st();
        }
    }

    @Override // com.byazt.us.lg
    public void seekTo(long j) {
        ax.st("UpieVideoPlayer", "--==--seekTo: ".concat(String.valueOf(j)));
        this.lg.seekTo(j);
        st(j);
    }

    @Override // com.byazt.us.lg
    public void setDataSource(ek ekVar) {
        ax.st("UpieVideoPlayer", "--==--setDataSource: ".concat(String.valueOf(ekVar)));
        this.lg.setDataSource(ekVar);
    }

    @Override // com.byazt.us.lg
    public void setDisplay(SurfaceHolder surfaceHolder) {
        this.lg.setDisplay(surfaceHolder);
    }

    @Override // com.byazt.us.lg
    public void setLoop(boolean z) {
        this.lg.setLoop(z);
    }

    @Override // com.byazt.us.lg
    public void setPlaySpeedRatio(float f) {
        this.lg.setPlaySpeedRatio(f);
        LottieAnimationView lottieAnimationView = this.sl;
        if (lottieAnimationView != null) {
            lottieAnimationView.setSpeed(f);
        }
    }

    @Override // com.byazt.us.lg
    public void setQuietPlay(boolean z) {
        ax.st("UpieVideoPlayer", "--==--isMute: ".concat(String.valueOf(z)));
        this.lg.setQuietPlay(z);
    }

    @Override // com.byazt.us.lg
    public void setSeekMode(int i) {
        ax.st("UpieVideoPlayer", "--==--setSeekMode: ".concat(String.valueOf(i)));
        this.lg.setSeekMode(i);
    }

    @Override // com.byazt.us.lg
    public void setSurface(SurfaceTexture surfaceTexture) {
        this.lg.setSurface(surfaceTexture);
    }

    @Override // com.byazt.us.lg
    public void setSurfaceValid(boolean z) {
        this.lg.setSurfaceValid(z);
    }

    @Override // com.byazt.us.lg
    public void setUpdateProgressInterval(int i) {
        this.lg.setUpdateProgressInterval(i);
    }

    @Override // com.byazt.us.lg
    public void start(boolean z, long j, boolean z2) {
        ax.st("UpieVideoPlayer", "--==--start: " + z + ", " + j + ", " + z2);
        this.lg.start(z, j, z2);
        this.re = j;
        com.byazt.u.ix ixVar = this.v;
        if (ixVar instanceof UpieVideoView) {
            ((UpieVideoView) ixVar).st();
        }
    }

    @Override // com.byazt.us.lg
    public void stop() {
        ax.st("UpieVideoPlayer", "--==--stop");
        this.lg.stop();
        LottieAnimationView lottieAnimationView = this.sl;
        if (lottieAnimationView != null) {
            lottieAnimationView.mi();
        }
        com.byazt.u.ix ixVar = this.v;
        if (ixVar instanceof UpieVideoView) {
            ((UpieVideoView) ixVar).ix();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(final String str) {
        if (TextUtils.isEmpty(str)) {
            st(new l(60008, 10000, "lottieJsonUrl为空"));
        } else {
            com.byazt.sc.ix.l(new Runnable() { // from class: com.byazt.zf.ix.1
                @Override // java.lang.Runnable
                public void run() {
                    String st = com.byazt.lra.ix.st().st(str);
                    if (TextUtils.isEmpty(st)) {
                        com.byazt.lra.ix.st().st(str, new ix.st<String>() { // from class: com.byazt.zf.ix.1.1
                            @Override // com.byazt.lra.ix.st
                            public void st(String str2) {
                                ax.st("UpieVideoPlayer", "--==-- lottie load jsonStr ok");
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                ix.this.st(str2, str);
                            }

                            @Override // com.byazt.lra.ix.st
                            public void st(int i, String str2) {
                                ax.st("UpieVideoPlayer", "--==-- lottie jsonStr load fail: " + i + ", " + str2);
                                if (i == 10006) {
                                    ix.this.st(new l(60008, i, str2));
                                    return;
                                }
                                ix.st(ix.this);
                                if (ix.this.eb <= 3) {
                                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                    ix.this.st(str);
                                } else {
                                    ix.this.st(new l(60008, i, str2));
                                }
                            }
                        });
                    } else {
                        ax.st("UpieVideoPlayer", "--==-- lottie use cache ok");
                        ix.this.st(st, str);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(final eb ebVar) {
        com.byazt.sc.ix.ix(new Runnable() { // from class: com.byazt.zf.ix.2
            @Override // java.lang.Runnable
            public void run() {
                if (ix.this.k) {
                    return;
                }
                ix.this.k = true;
                ax.st("UpieVideoPlayer", "--==--play err, code: " + ebVar.getCode() + ", extra: " + ebVar.getExtraCode() + ", msg: " + ebVar.getMsg());
                Iterator it = ix.this.m.entrySet().iterator();
                while (it.hasNext()) {
                    ((lg.st) ((Map.Entry) it.next()).getKey()).onError(ix.this, ebVar);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(final String str, final String str2) {
        com.byazt.sc.ix.st(new Runnable() { // from class: com.byazt.zf.ix.3
            @Override // java.lang.Runnable
            public void run() {
                ix.this.mi = true;
                if (ix.this.sl != null) {
                    ix.this.sl.st(str, str2);
                }
                ix.this.st();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st() {
        com.byazt.sc.ix.ix(new Runnable() { // from class: com.byazt.zf.ix.4
            @Override // java.lang.Runnable
            public void run() {
                if (ix.this.dm && ix.this.mi) {
                    ix.this.lg.play();
                    if (ix.this.sl != null) {
                        ix.this.sl.st();
                        if (ix.this.re > 0) {
                            ix ixVar = ix.this;
                            ixVar.st(ixVar.re);
                        }
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(long j) {
        LottieAnimationView lottieAnimationView = this.sl;
        if (lottieAnimationView != null) {
            long duration = lottieAnimationView.getDuration();
            if (duration <= 0) {
                duration = getVideoDuration();
            }
            if (duration > 0) {
                this.sl.setProgress((j % duration) / duration);
            }
        }
    }
}
