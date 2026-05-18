package com.byazt.ok;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.byazt.hd.ab;
import com.byazt.hd.ax;
import com.byazt.k.l;
import com.byazt.us.ek;
import com.byazt.us.lg;
import com.bykv.vk.component.ttvideo.SeekCompletionListener;
import com.bykv.vk.component.ttvideo.TTVideoEngine;
import com.bykv.vk.component.ttvideo.VideoEngineSimpleCallback;
import com.bykv.vk.component.ttvideo.log.VideoEventEngineUploader;
import com.bykv.vk.component.ttvideo.player.TTPlayerClient;
import com.bykv.vk.component.ttvideo.playerwrapper.MediaPlayerWrapper;
import com.bykv.vk.component.ttvideo.utils.Error;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 856, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements lg, ab.st {
    public static volatile boolean st = false;
    public boolean ab;
    public int g;
    public SurfaceHolder i;
    public TTVideoEngine ix;
    public SurfaceTexture jf;
    public long m;
    public int q;
    public volatile ab x;
    public boolean l = false;
    public boolean k = false;
    public boolean eb = false;
    public boolean re = false;
    public boolean mi = false;
    public boolean dm = false;
    public boolean lg = false;
    public long v = 0;
    public long sl = 0;
    public long t = 0;
    public int ax = 0;
    public int ek = 0;
    public boolean e = false;
    public AtomicBoolean iy = new AtomicBoolean(false);
    public AtomicBoolean f = new AtomicBoolean(false);
    public final List<WeakReference<lg.st>> p = Collections.synchronizedList(new ArrayList());
    public volatile boolean c = false;
    public volatile int dw = 200;
    public long gi = 0;
    public Runnable qj = new Runnable() { // from class: com.byazt.ok.ix.1
        @Override // java.lang.Runnable
        public void run() {
            long currentPosition = ix.this.getCurrentPosition();
            if (ix.this.getVideoDuration() > 0) {
                if (ix.this.gi != currentPosition) {
                    if (com.byazt.fo.ix.k()) {
                        l.st("CSJ_VIDEO_TTVideo", "run: lastCur = ", Long.valueOf(ix.this.gi), "  curPosition=", Long.valueOf(currentPosition));
                    }
                    ix ixVar = ix.this;
                    ixVar.st(currentPosition, ixVar.getVideoDuration());
                }
                ix.this.gi = currentPosition;
            }
            if (ix.this.re) {
                ix ixVar2 = ix.this;
                ixVar2.st(ixVar2.getVideoDuration(), ix.this.getVideoDuration());
            } else if (ix.this.x != null) {
                ix.this.x.postDelayed(this, ix.this.dw);
            }
        }
    };
    public final ArrayList<Runnable> z = new ArrayList<>();

    public ix(Context context, String str) {
        st(context, "vd_".concat(String.valueOf(str)), (Looper) null);
    }

    @Override // com.byazt.us.lg
    public void addIVideoPlayerCallback(lg.st stVar) {
        if (stVar == null) {
            return;
        }
        for (WeakReference<lg.st> weakReference : this.p) {
            if (weakReference != null && weakReference.get() == stVar) {
                return;
            }
        }
        this.p.add(new WeakReference<>(stVar));
    }

    @Override // com.byazt.us.lg
    public int getBufferCount() {
        return this.ek;
    }

    @Override // com.byazt.us.lg
    public String getCodec() {
        return "";
    }

    @Override // com.byazt.us.lg
    public long getCurrentPosition() {
        try {
            return this.ix.getCurrentPlaybackTime();
        } catch (Throwable th) {
            l.ix(th.getMessage());
            return 0L;
        }
    }

    @Override // com.byazt.us.lg
    public SurfaceHolder getSurfaceHolder() {
        return this.i;
    }

    @Override // com.byazt.us.lg
    public SurfaceTexture getSurfaceTexture() {
        return this.jf;
    }

    @Override // com.byazt.us.lg
    public long getTotalBufferTime() {
        if (this.ek == 0) {
            return 0L;
        }
        if (this.sl == 0 && this.t != 0) {
            this.sl = System.currentTimeMillis() - this.t;
        }
        return this.sl;
    }

    @Override // com.byazt.us.lg
    public int getUpdateProgressInterval() {
        return this.dw;
    }

    @Override // com.byazt.us.lg
    public long getVideoDuration() {
        return this.ix.getDuration();
    }

    @Override // com.byazt.us.lg
    public int getVideoHeight() {
        l.st("CSJ_VIDEO_TTVideo", "getVideoHeight: ");
        return this.g;
    }

    @Override // com.byazt.us.lg
    public int getVideoWidth() {
        l.st("CSJ_VIDEO_TTVideo", "getVideoWidth: ");
        return this.q;
    }

    @Override // com.byazt.us.lg
    public boolean isCompleted() {
        return this.re;
    }

    @Override // com.byazt.us.lg
    public boolean isFirstFrameSuccess() {
        return this.e;
    }

    @Override // com.byazt.us.lg
    public boolean isLooping() {
        return this.ix.isLooping();
    }

    @Override // com.byazt.us.lg
    public boolean isPaused() {
        return this.ix.getPlaybackState() == 2;
    }

    @Override // com.byazt.us.lg
    public boolean isPlaying() {
        return this.ix.getPlaybackState() == 1;
    }

    @Override // com.byazt.us.lg
    public boolean isPrepared() {
        return this.mi;
    }

    @Override // com.byazt.us.lg
    public boolean isReleased() {
        return this.eb;
    }

    @Override // com.byazt.us.lg
    public boolean isStarted() {
        return this.dm;
    }

    @Override // com.byazt.us.lg
    public void pause() {
        l.st("CSJ_VIDEO_TTVideo", "pause: ");
        ab abVar = this.x;
        if (abVar != null) {
            abVar.removeMessages(100);
            abVar.sendEmptyMessage(101);
        }
    }

    @Override // com.byazt.us.lg
    public void play() {
        l.st("CSJ_VIDEO_TTVideo", "play: ");
        ab abVar = this.x;
        if (abVar != null) {
            abVar.postDelayed(this.qj, this.dw);
            abVar.post(new Runnable() { // from class: com.byazt.ok.ix.8
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (ix.this.ix != null) {
                            ix.this.ix.play();
                            for (WeakReference weakReference : ix.this.p) {
                                if (weakReference != null && weakReference.get() != null) {
                                    ((lg.st) weakReference.get()).onResume(ix.this);
                                }
                            }
                        }
                    } catch (Throwable th) {
                        l.st("CSJ_VIDEO_TTVideo", "play: catch exception:", th);
                    }
                }
            });
        }
    }

    @Override // com.byazt.us.lg
    public void release() {
        eb();
        ab abVar = this.x;
        if (abVar != null) {
            abVar.removeCallbacksAndMessages(null);
            abVar.sendEmptyMessage(103);
            if (abVar.getLooper() != null) {
                abVar.post(new Runnable() { // from class: com.byazt.ok.ix.11
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (!ix.this.c) {
                                com.byazt.uf.st.st().st(ix.this.x);
                            }
                            ix.this.x = null;
                        } catch (Throwable th) {
                            l.ix("CSJ_VIDEO_TTVideo", "release error:", th);
                        }
                    }
                });
            }
        }
    }

    @Override // com.byazt.us.lg
    public void removeIVideoPlayerCallback(lg.st stVar) {
        if (stVar == null) {
            return;
        }
        Iterator<WeakReference<lg.st>> it = this.p.iterator();
        while (it.hasNext()) {
            WeakReference<lg.st> next = it.next();
            if (next != null && next.get() == stVar) {
                it.remove();
            }
        }
    }

    @Override // com.byazt.us.lg
    public void reset() {
        ix(new Runnable() { // from class: com.byazt.ok.ix.9
            @Override // java.lang.Runnable
            public void run() {
                if (ix.this.x != null) {
                    ix.this.x.sendEmptyMessage(102);
                }
            }
        });
    }

    @Override // com.byazt.us.lg
    public void restart() {
        TTVideoEngine tTVideoEngine = this.ix;
        boolean isMute = tTVideoEngine != null ? tTVideoEngine.isMute() : false;
        this.ek = 0;
        this.sl = 0L;
        this.t = 0L;
        this.re = false;
        start(true, 0L, isMute);
    }

    @Override // com.byazt.us.lg
    public void seekTo(long j) {
        l.st("CSJ_VIDEO_TTVideo", "seekTo: ");
        if (this.k) {
            this.ix.seekTo((int) j, new SeekCompletionListener() { // from class: com.byazt.ok.ix.10
                @Override // com.bykv.vk.component.ttvideo.SeekCompletionListener
                public void onCompletion(boolean z) {
                    for (WeakReference weakReference : ix.this.p) {
                        if (weakReference != null && weakReference.get() != null) {
                            ((lg.st) weakReference.get()).onSeekCompletion(ix.this, z);
                        }
                    }
                }
            });
        }
    }

    @Override // com.byazt.us.lg
    public void setDataSource(ek ekVar) {
        this.ix.setDirectUrlUseDataLoader(ekVar.getUrl(), ekVar.getFileNameKey(), (String) null, ekVar.getCacheParentDir());
        this.l = true;
        this.ek = 0;
        l.st("CSJ_VIDEO_TTVideo", "TTVideoPlayer setDirectUrlUseDataLoader:  url =", ekVar.getUrl(), " isH265=", Boolean.valueOf(ekVar.isH265()), " presize=", Integer.valueOf(ekVar.getPreloadSize()), " path=", ekVar.getCacheParentDir(), " fileName =", ekVar.getFileNameKey());
    }

    @Override // com.byazt.us.lg
    public void setDisplay(final SurfaceHolder surfaceHolder) {
        l.st("CSJ_VIDEO_TTVideo", "setDisplay:  SurfaceView");
        setSurfaceValid(true);
        this.i = surfaceHolder;
        ix(new Runnable() { // from class: com.byazt.ok.ix.4
            @Override // java.lang.Runnable
            public void run() {
                if (ix.this.x != null) {
                    ix.this.x.obtainMessage(110, surfaceHolder).sendToTarget();
                }
            }
        });
    }

    @Override // com.byazt.us.lg
    public void setLoop(boolean z) {
        this.ix.setLooping(z);
    }

    @Override // com.byazt.us.lg
    public void setPlaySpeedRatio(float f) {
    }

    @Override // com.byazt.us.lg
    public void setQuietPlay(boolean z) {
        l.st("CSJ_VIDEO_TTVideo", "setIsMute: ");
        this.ix.setIsMute(z);
    }

    @Override // com.byazt.us.lg
    public void setSeekMode(int i) {
    }

    @Override // com.byazt.us.lg
    public void setSurface(final SurfaceTexture surfaceTexture) {
        setSurfaceValid(true);
        this.jf = surfaceTexture;
        ix(new Runnable() { // from class: com.byazt.ok.ix.5
            @Override // java.lang.Runnable
            public void run() {
                if (ix.this.x != null) {
                    ix.this.x.obtainMessage(111, surfaceTexture).sendToTarget();
                }
            }
        });
    }

    @Override // com.byazt.us.lg
    public void setSurfaceValid(boolean z) {
        this.lg = z;
    }

    @Override // com.byazt.us.lg
    public void setUpdateProgressInterval(int i) {
        this.dw = i;
    }

    @Override // com.byazt.us.lg
    public void start(boolean z, long j, boolean z2) {
        l.st("CSJ_VIDEO_TTVideo", "start: firstSeek:" + j + " first:" + z + " quiet:" + z2);
        if (this.x != null) {
            this.x.postDelayed(this.qj, this.dw);
        }
        this.m = System.currentTimeMillis();
        this.ix.setStartTime((int) j);
        this.ix.setIsMute(z2);
        if (this.f.get() && this.l) {
            ix();
        } else {
            l.st("CSJ_VIDEO_TTVideo", "seekTo: ", "Can not exec play, please exec setDataSource && setSurface before seek");
            st(new Runnable() { // from class: com.byazt.ok.ix.6
                @Override // java.lang.Runnable
                public void run() {
                    ix.this.ix();
                }
            });
        }
        l.st("CSJ_VIDEO_TTVideo", "start:end");
        this.iy.set(true);
        if (!this.f.get() || this.x == null) {
            return;
        }
        this.x.post(new Runnable() { // from class: com.byazt.ok.ix.7
            @Override // java.lang.Runnable
            public void run() {
                ix.this.k();
            }
        });
    }

    @Override // com.byazt.us.lg
    public void stop() {
        l.st("CSJ_VIDEO_TTVideo", "stop: ");
        if (this.x != null) {
            this.x.sendEmptyMessage(105);
        }
    }

    private void eb() {
        ArrayList<Runnable> arrayList = this.z;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        this.z.clear();
    }

    private void mi() {
        this.l = false;
        this.k = false;
        this.re = false;
        this.mi = false;
        this.dm = false;
    }

    private void re() {
        this.ix.setVideoEngineSimpleCallback(new VideoEngineSimpleCallback() { // from class: com.byazt.ok.ix.2
            @Override // com.bykv.vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.vk.component.ttvideo.VideoEngineCallback
            public void onBufferEnd(int i) {
                if (ix.this.ax == i) {
                    ix.this.sl += System.currentTimeMillis() - ix.this.t;
                }
                l.st("CSJ_VIDEO_TTVideo", "onBufferEnd: code =", Integer.valueOf(i));
                for (WeakReference weakReference : ix.this.p) {
                    if (weakReference != null && weakReference.get() != null) {
                        ((lg.st) weakReference.get()).onBufferEnd(ix.this, i);
                    }
                }
            }

            @Override // com.bykv.vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.vk.component.ttvideo.VideoEngineCallback
            public void onBufferStart(int i, int i2, int i3) {
                ix.this.ax = i;
                ix.this.ek++;
                ix.this.t = System.currentTimeMillis();
                l.st("CSJ_VIDEO_TTVideo", "onBufferStart: reason =", Integer.valueOf(i), "  afterFirstFrame =", Integer.valueOf(i2), "  action=", Integer.valueOf(i3));
                for (WeakReference weakReference : ix.this.p) {
                    if (weakReference != null && weakReference.get() != null) {
                        ((lg.st) weakReference.get()).onBufferStart(ix.this, i, i2, i3);
                    }
                }
            }

            @Override // com.bykv.vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.vk.component.ttvideo.VideoEngineCallback
            public void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
                l.st("CSJ_VIDEO_TTVideo", "onBufferingUpdate: percent =", Integer.valueOf(i));
                for (WeakReference weakReference : ix.this.p) {
                    if (weakReference != null && weakReference.get() != null) {
                        ((lg.st) weakReference.get()).onBufferingUpdate(ix.this, i);
                    }
                }
            }

            @Override // com.bykv.vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.vk.component.ttvideo.VideoEngineCallback
            public void onCompletion(TTVideoEngine tTVideoEngine) {
                l.st("CSJ_VIDEO_TTVideo", "onCompletion: ");
                ix.this.re = true;
                if (ix.this.x != null) {
                    ix.this.x.removeCallbacks(ix.this.qj);
                }
                for (WeakReference weakReference : ix.this.p) {
                    if (weakReference != null && weakReference.get() != null) {
                        ((lg.st) weakReference.get()).onCompletion(ix.this);
                    }
                }
            }

            @Override // com.bykv.vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.vk.component.ttvideo.VideoEngineCallback
            public void onError(Error error) {
                l.st("CSJ_VIDEO_TTVideo", "onError: ");
                com.byazt.o.l lVar = new com.byazt.o.l(error.getCode(), error.getInternalCode());
                for (WeakReference weakReference : ix.this.p) {
                    if (weakReference != null && weakReference.get() != null) {
                        ((lg.st) weakReference.get()).onError(ix.this, lVar);
                    }
                }
            }

            @Override // com.bykv.vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.vk.component.ttvideo.VideoEngineCallback
            public void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
                l.st("CSJ_VIDEO_TTVideo", "onLoadStateChanged: loadState =", Integer.valueOf(i));
            }

            @Override // com.bykv.vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.vk.component.ttvideo.VideoEngineCallback
            public void onMDLHitCache(String str, long j) {
                l.st("CSJ_VIDEO_TTVideo", "onMDLHitCache: MDLPlayTaskKey =", str, " hitCacheSize = ", Long.valueOf(j));
            }

            @Override // com.bykv.vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.vk.component.ttvideo.VideoEngineCallback
            public void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
                l.st("CSJ_VIDEO_TTVideo", "onPlaybackStateChanged: playbackState =", Integer.valueOf(i));
            }

            @Override // com.bykv.vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.vk.component.ttvideo.VideoEngineCallback
            public void onPrepare(TTVideoEngine tTVideoEngine) {
                l.st("CSJ_VIDEO_TTVideo", "onPrepare: ");
            }

            @Override // com.bykv.vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.vk.component.ttvideo.VideoEngineCallback
            public void onPrepared(TTVideoEngine tTVideoEngine) {
                l.st("CSJ_VIDEO_TTVideo", "onPrepared: ");
                ix.this.mi = true;
                for (WeakReference weakReference : ix.this.p) {
                    if (weakReference != null && weakReference.get() != null) {
                        ((lg.st) weakReference.get()).onPrepared(ix.this);
                    }
                }
            }

            @Override // com.bykv.vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.vk.component.ttvideo.VideoEngineCallback
            public void onRenderSeekComplete(int i) {
                l.st("CSJ_VIDEO_TTVideo", "onRenderSeekComplete: isSeekInCached = ", Integer.valueOf(i));
            }

            @Override // com.bykv.vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.vk.component.ttvideo.VideoEngineCallback
            public void onRenderStart(TTVideoEngine tTVideoEngine) {
                l.st("CSJ_VIDEO_TTVideo", "onRenderStart: ");
                ix.this.v = System.currentTimeMillis() - ix.this.m;
                for (WeakReference weakReference : ix.this.p) {
                    if (weakReference != null && weakReference.get() != null) {
                        lg.st stVar = (lg.st) weakReference.get();
                        ix ixVar = ix.this;
                        stVar.onRenderStart(ixVar, ixVar.v);
                    }
                }
                ix.this.e = true;
            }

            @Override // com.bykv.vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.vk.component.ttvideo.VideoEngineCallback
            public void onRetry(int i) {
                l.st("CSJ_VIDEO_TTVideo", "onRetry: playType = ", Integer.valueOf(i));
            }

            @Override // com.bykv.vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.vk.component.ttvideo.VideoEngineCallback
            public void onUseMDLCacheEnd() {
                l.st("CSJ_VIDEO_TTVideo", "onUseMDLCacheEnd: ");
            }

            @Override // com.bykv.vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.vk.component.ttvideo.VideoEngineCallback
            public void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
                l.st("CSJ_VIDEO_TTVideo", "onVideoSizeChanged: width = ", Integer.valueOf(i), " height = ", Integer.valueOf(i2));
                ix.this.q = i;
                ix.this.g = i2;
                for (WeakReference weakReference : ix.this.p) {
                    if (weakReference != null && weakReference.get() != null) {
                        ((lg.st) weakReference.get()).onVideoSizeChanged(ix.this, i, i2);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        ArrayList<Runnable> arrayList = this.z;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix() {
        this.dm = true;
        this.k = true;
        if (this.x != null) {
            this.x.sendEmptyMessage(100);
        }
    }

    private void l() {
        if (this.ab) {
            return;
        }
        this.ab = true;
        Iterator it = new ArrayList(this.z).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.z.clear();
        this.ab = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(long j, long j2) {
        for (WeakReference<lg.st> weakReference : this.p) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().onPlayPositionUpdate(this, j, j2);
            }
        }
    }

    private void ix(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (!this.eb) {
            runnable.run();
        } else {
            st(runnable);
        }
    }

    private void st(Context context, String str, Looper looper) {
        this.ix = st.st(context);
        if (looper != null) {
            this.x = new ab(looper, this);
            this.c = true;
        } else if (this.x == null) {
            this.x = com.byazt.uf.st.st().st(this, "csj_".concat(String.valueOf(str)));
        }
        re();
    }

    private synchronized void st(Runnable runnable) {
        this.z.add(runnable);
    }

    @Override // com.byazt.hd.ab.st
    public void st(Message message) {
        int i = message.what;
        try {
            if (i == 105) {
                TTVideoEngine tTVideoEngine = this.ix;
                if (tTVideoEngine != null) {
                    tTVideoEngine.stop();
                    return;
                }
                return;
            }
            if (i == 110) {
                TTVideoEngine tTVideoEngine2 = this.ix;
                if (tTVideoEngine2 != null) {
                    tTVideoEngine2.setSurfaceHolder((SurfaceHolder) message.obj);
                    this.f.set(true);
                    if (this.iy.get()) {
                        k();
                        return;
                    }
                    return;
                }
                return;
            }
            if (i != 111) {
                switch (i) {
                    case 100:
                        TTVideoEngine tTVideoEngine3 = this.ix;
                        if (tTVideoEngine3 != null) {
                            tTVideoEngine3.play();
                            break;
                        }
                        break;
                    case 101:
                        if (this.ix != null && this.x != null) {
                            this.ix.pause();
                            for (WeakReference<lg.st> weakReference : this.p) {
                                if (weakReference != null && weakReference.get() != null) {
                                    weakReference.get().onPause(this);
                                }
                            }
                            this.x.removeCallbacks(this.qj);
                            break;
                        }
                        break;
                    case 102:
                        mi();
                        break;
                    case 103:
                        TTVideoEngine tTVideoEngine4 = this.ix;
                        if (tTVideoEngine4 != null) {
                            tTVideoEngine4.release();
                        }
                        this.eb = true;
                        for (WeakReference<lg.st> weakReference2 : this.p) {
                            if (weakReference2 != null && weakReference2.get() != null) {
                                weakReference2.get().onRelease(this);
                            }
                        }
                        break;
                }
                return;
            }
            if (this.ix != null) {
                SurfaceTexture surfaceTexture = (SurfaceTexture) message.obj;
                l.st("CSJ_VIDEO_TTVideo", "setSurface: TextureView ");
                this.ix.setSurface(new Surface(surfaceTexture));
                this.f.set(true);
                if (this.iy.get()) {
                    k();
                }
            }
        } catch (Exception e) {
            ax.st(e);
        }
    }

    public static boolean st() {
        return st;
    }

    public static void st(Context context, String str, int i, String[] strArr, long[] jArr, boolean z) {
        boolean z2;
        try {
            TTPlayerClient.create(new MediaPlayerWrapper(), com.byazt.fo.ix.getContext()).release();
            st.st(context, str, i, strArr, jArr, new VideoEventEngineUploader() { // from class: com.byazt.ok.ix.3
                @Override // com.bykv.vk.component.ttvideo.log.VideoEventEngineUploader
                public void onEvent(String str2, JSONObject jSONObject) {
                    ((com.byazt.ze.lg) com.byazt.zx.l.st("event")).onAppLogMiscEvent(str2, jSONObject);
                }
            });
            st.st(z);
            z2 = true;
        } catch (Throwable unused) {
            z2 = false;
        }
        st = z2;
    }
}
