package com.byazt.fw;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.byazt.fo.ix;
import com.byazt.hd.ab;
import com.byazt.k.l;
import com.byazt.lx.ax;
import com.byazt.lx.e;
import com.byazt.lx.sl;
import com.byazt.us.ek;
import com.byazt.us.lg;
import com.bykv.vk.component.ttvideo.ILiveListener;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.bykv.vk.component.ttvideo.ILiveSettingBundle;
import com.bykv.vk.component.ttvideo.INetworkClient;
import com.bykv.vk.component.ttvideo.LiveConfigKey;
import com.bykv.vk.component.ttvideo.VideoLiveManager;
import com.bykv.vk.component.ttvideo.log.LiveError;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUEUE_MAX_FULL, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st implements lg, ab.st {
    public SurfaceHolder dw;
    public int eb;
    public SurfaceTexture gi;
    public long iy;
    public int k;
    public final Context l;
    public volatile boolean mi;
    public long p;
    public ab re;
    public ILivePlayer st;
    public boolean ut;
    public boolean vr;
    public JSONObject y;
    public volatile ek z;
    public final List<WeakReference<lg.st>> ix = Collections.synchronizedList(new ArrayList());
    public AtomicBoolean dm = new AtomicBoolean(false);
    public AtomicBoolean lg = new AtomicBoolean(false);
    public volatile boolean m = false;
    public volatile boolean v = false;
    public volatile boolean sl = false;
    public volatile boolean t = false;
    public volatile boolean ax = false;
    public volatile boolean ek = false;
    public volatile boolean e = true;
    public long f = 0;
    public long q = 0;
    public final int g = 0;
    public int jf = 0;
    public long i = 0;
    public long x = 0;
    public volatile boolean c = false;
    public volatile int qj = 200;
    public long ab = 0;
    public final ArrayList<Runnable> wy = new ArrayList<>();
    public final Runnable mp = new Runnable() { // from class: com.byazt.fw.st.1
        @Override // java.lang.Runnable
        public void run() {
            long currentPosition = st.this.getCurrentPosition();
            st.this.x += st.this.qj;
            if (st.this.getVideoDuration() > 0 && st.this.ab != currentPosition) {
                if (ix.k()) {
                    l.st("TTLiveVideoPlayer", "run: lastCur = " + st.this.ab + "  currentPosition=" + currentPosition);
                }
                st stVar = st.this;
                stVar.st(currentPosition, stVar.getVideoDuration());
            }
            st.this.ab = currentPosition;
            if (st.this.getCurrentPosition() >= st.this.p) {
                st.this.t = true;
                st.this.release();
                for (WeakReference weakReference : st.this.ix) {
                    if (weakReference != null && weakReference.get() != null) {
                        ((lg.st) weakReference.get()).onCompletion(st.this);
                    }
                }
            }
            if (st.this.t) {
                st stVar2 = st.this;
                stVar2.st(stVar2.getVideoDuration(), st.this.getVideoDuration());
            } else if (st.this.re != null) {
                st.this.re.postDelayed(this, st.this.qj);
            }
        }
    };
    public final ILiveListener by = new ILiveListener() { // from class: com.byazt.fw.st.7
        public boolean ix = false;

        @Override // com.bykv.vk.component.ttvideo.ILiveListener
        public void onAbrSwitch(String str) {
        }

        @Override // com.bykv.vk.component.ttvideo.ILiveListener
        public void onAudioRenderStall(int i) {
        }

        @Override // com.bykv.vk.component.ttvideo.ILiveListener
        public void onCacheFileCompletion() {
        }

        @Override // com.bykv.vk.component.ttvideo.ILiveListener
        public void onCompletion() {
            if (st.this.re == null) {
                return;
            }
            st.this.re.removeCallbacks(st.this.mp);
            for (WeakReference weakReference : st.this.ix) {
                if (weakReference != null && weakReference.get() != null) {
                    ((lg.st) weakReference.get()).onBufferStart(st.this, -1, -1, -1);
                }
            }
        }

        @Override // com.bykv.vk.component.ttvideo.ILiveListener
        public void onError(LiveError liveError) {
            if (liveError != null) {
                if (this.ix) {
                    return;
                }
                this.ix = true;
                com.byazt.o.l lVar = new com.byazt.o.l(liveError.code, 0, liveError.getInfoJSON());
                for (WeakReference weakReference : st.this.ix) {
                    if (weakReference != null && weakReference.get() != null) {
                        ((lg.st) weakReference.get()).onError(st.this, lVar);
                    }
                }
            }
            st.this.e = true;
        }

        @Override // com.bykv.vk.component.ttvideo.ILiveListener
        public void onFirstFrame(boolean z) {
            if (st.this.re == null) {
                return;
            }
            st.this.c = true;
            st.this.re.removeCallbacks(st.this.mp);
            if (st.this.p > 0) {
                st.this.re.postDelayed(st.this.mp, st.this.qj);
            }
            st.this.e = false;
            if (!z) {
                l.ix("TTLiveVideoPlayer", "onFirstFrame-> not first frame , isFirstFrame=".concat(String.valueOf(z)));
                for (WeakReference weakReference : st.this.ix) {
                    if (weakReference != null && weakReference.get() != null) {
                        ((lg.st) weakReference.get()).onBufferEnd(st.this, -1);
                    }
                }
                return;
            }
            st.this.f = System.currentTimeMillis() - st.this.iy;
            for (WeakReference weakReference2 : st.this.ix) {
                if (weakReference2 != null && weakReference2.get() != null) {
                    lg.st stVar = (lg.st) weakReference2.get();
                    st stVar2 = st.this;
                    stVar.onRenderStart(stVar2, stVar2.f);
                }
            }
        }

        @Override // com.bykv.vk.component.ttvideo.ILiveListener
        public void onMonitorLog(JSONObject jSONObject, String str) {
            for (WeakReference weakReference : st.this.ix) {
                if (weakReference != null && weakReference.get() != null) {
                    ((lg.st) weakReference.get()).onMonitorLog(st.this, jSONObject, str);
                }
            }
        }

        @Override // com.bykv.vk.component.ttvideo.ILiveListener
        public void onPrepared() {
            l.st("TTLiveVideoPlayer", "onPrepared.....");
            st.this.ax = true;
            for (WeakReference weakReference : st.this.ix) {
                if (weakReference != null && weakReference.get() != null) {
                    ((lg.st) weakReference.get()).onPrepared(st.this);
                }
            }
        }

        @Override // com.bykv.vk.component.ttvideo.ILiveListener
        public void onReportALog(int i, String str) {
        }

        @Override // com.bykv.vk.component.ttvideo.ILiveListener
        public void onResolutionDegrade(String str) {
        }

        @Override // com.bykv.vk.component.ttvideo.ILiveListener
        public void onSeiUpdate(String str) {
        }

        @Override // com.bykv.vk.component.ttvideo.ILiveListener
        public void onStallEnd() {
            if (st.this.re == null) {
                return;
            }
            if (st.this.p > 0) {
                st.this.re.postDelayed(st.this.mp, st.this.qj);
            }
            st.this.q += System.currentTimeMillis() - st.this.i;
            for (WeakReference weakReference : st.this.ix) {
                if (weakReference != null && weakReference.get() != null) {
                    ((lg.st) weakReference.get()).onBufferEnd(st.this, -1);
                }
            }
        }

        @Override // com.bykv.vk.component.ttvideo.ILiveListener
        public void onStallStart() {
            if (st.this.re == null) {
                return;
            }
            st.iy(st.this);
            st.this.i = System.currentTimeMillis();
            st.this.re.removeCallbacks(st.this.mp);
            for (WeakReference weakReference : st.this.ix) {
                if (weakReference != null && weakReference.get() != null) {
                    ((lg.st) weakReference.get()).onBufferStart(st.this, -1, -1, -1);
                }
            }
        }

        @Override // com.bykv.vk.component.ttvideo.ILiveListener
        public void onVideoRenderStall(int i) {
        }

        @Override // com.bykv.vk.component.ttvideo.ILiveListener
        public void onVideoSizeChanged(int i, int i2) {
            st.this.k = i;
            st.this.eb = i2;
            for (WeakReference weakReference : st.this.ix) {
                if (weakReference != null && weakReference.get() != null) {
                    ((lg.st) weakReference.get()).onVideoSizeChanged(st.this, i, i2);
                }
            }
        }
    };

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUEUE_MAX_FULL, 230})
    /* renamed from: com.byazt.fw.st$st, reason: collision with other inner class name */
    public static class C0158st implements INetworkClient {
        public final sl st;

        public C0158st() {
            sl.st ix = ix.l().ix();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            this.st = ix.st(10L, timeUnit).ix(10L, timeUnit).l(10L, timeUnit).st();
        }

        @Override // com.bykv.vk.component.ttvideo.INetworkClient
        public INetworkClient.Result doPost(String str, String str2) {
            return null;
        }

        @Override // com.bykv.vk.component.ttvideo.INetworkClient
        public INetworkClient.Result doRequest(String str, String str2) {
            String str3;
            String str4;
            String str5 = null;
            String str6 = null;
            JSONObject jSONObject = null;
            try {
                try {
                    e ix = this.st.st(new ax.st().st(str).ix("host", str2).ix()).ix();
                    if (ix.k()) {
                        str4 = ix.re().ix();
                        try {
                            str6 = ix.mi().toString();
                            jSONObject = new JSONObject(str4);
                        } catch (JSONException e) {
                            e = e;
                            String str7 = str6;
                            str5 = str4;
                            str3 = str7;
                            return INetworkClient.Result.newBuilder().setBody(str5).setHeader(str3).setException(e).build();
                        }
                    } else {
                        str4 = null;
                    }
                    return INetworkClient.Result.newBuilder().setResponse(jSONObject).setBody(str4).build();
                } catch (JSONException e2) {
                    e = e2;
                    str3 = null;
                }
            } catch (IOException e3) {
                return INetworkClient.Result.newBuilder().setException(e3).build();
            } catch (Exception e4) {
                return INetworkClient.Result.newBuilder().setException(e4).build();
            }
        }
    }

    public st(Context context, boolean z, long j, JSONObject jSONObject, Looper looper) {
        this.re = null;
        this.mi = false;
        this.p = 0L;
        this.l = context;
        this.y = jSONObject;
        this.p = j > 0 ? j * 1000 : -1L;
        if (looper != null) {
            this.re = new ab(looper, this);
            this.mi = true;
        } else if (this.re == null) {
            this.re = com.byazt.uf.st.st().st(this, "tt-live-video-player");
        }
        st(z);
    }

    public static /* synthetic */ int iy(st stVar) {
        int i = stVar.jf;
        stVar.jf = i + 1;
        return i;
    }

    @Override // com.byazt.us.lg
    public void addIVideoPlayerCallback(lg.st stVar) {
        if (stVar == null) {
            return;
        }
        for (WeakReference<lg.st> weakReference : this.ix) {
            if (weakReference != null && weakReference.get() == stVar) {
                return;
            }
        }
        this.ix.add(new WeakReference<>(stVar));
    }

    @Override // com.byazt.us.lg
    public int getBufferCount() {
        return this.jf;
    }

    @Override // com.byazt.us.lg
    public String getCodec() {
        return "";
    }

    @Override // com.byazt.us.lg
    public long getCurrentPosition() {
        return this.x;
    }

    @Override // com.byazt.us.lg
    public SurfaceHolder getSurfaceHolder() {
        return this.dw;
    }

    @Override // com.byazt.us.lg
    public SurfaceTexture getSurfaceTexture() {
        return this.gi;
    }

    @Override // com.byazt.us.lg
    public long getTotalBufferTime() {
        return this.q;
    }

    @Override // com.byazt.us.lg
    public int getUpdateProgressInterval() {
        return this.qj;
    }

    @Override // com.byazt.us.lg
    public long getVideoDuration() {
        return this.p;
    }

    @Override // com.byazt.us.lg
    public int getVideoHeight() {
        return this.eb;
    }

    @Override // com.byazt.us.lg
    public int getVideoWidth() {
        return this.k;
    }

    @Override // com.byazt.us.lg
    public boolean isCompleted() {
        l.ix("TTLiveVideoPlayer", "TTLiveVideoPlayer...isCompleted......isComplete....=" + this.t);
        return this.t;
    }

    @Override // com.byazt.us.lg
    public boolean isFirstFrameSuccess() {
        return this.c;
    }

    @Override // com.byazt.us.lg
    public boolean isLooping() {
        l.st("TTLiveVideoPlayer", "isLooping: live is invalid ");
        return false;
    }

    @Override // com.byazt.us.lg
    public boolean isPaused() {
        return this.e;
    }

    @Override // com.byazt.us.lg
    public boolean isPlaying() {
        ILivePlayer iLivePlayer = this.st;
        if (iLivePlayer == null) {
            return false;
        }
        try {
            return iLivePlayer.isPlaying();
        } catch (Throwable th) {
            l.st("TTLiveVideoPlayer", "isPlaying: catch exception:", th);
            return false;
        }
    }

    @Override // com.byazt.us.lg
    public boolean isPrepared() {
        return this.ax;
    }

    @Override // com.byazt.us.lg
    public boolean isReleased() {
        return this.v;
    }

    @Override // com.byazt.us.lg
    public boolean isStarted() {
        return this.ek;
    }

    @Override // com.byazt.us.lg
    public void pause() {
        l.ix("TTLiveVideoPlayer", "TTLiveVideoPlayer...pause......pause....currentPosition=" + getCurrentPosition());
        ab abVar = this.re;
        if (abVar != null) {
            abVar.removeCallbacks(this.mp);
            abVar.sendEmptyMessage(101);
        }
    }

    @Override // com.byazt.us.lg
    public void play() {
        ab abVar = this.re;
        if (abVar != null) {
            abVar.post(new Runnable() { // from class: com.byazt.fw.st.5
                @Override // java.lang.Runnable
                public void run() {
                    if (st.this.st == null || st.this.isPlaying()) {
                        return;
                    }
                    try {
                        st.this.st.play();
                        st stVar = st.this;
                        stVar.setQuietPlay(stVar.ut);
                        for (WeakReference weakReference : st.this.ix) {
                            if (weakReference != null && weakReference.get() != null) {
                                ((lg.st) weakReference.get()).onResume(st.this);
                            }
                        }
                    } catch (Throwable th) {
                        l.st("TTLiveVideoPlayer", "play: catch exception", th);
                    }
                    st.this.e = false;
                }
            });
        }
    }

    @Override // com.byazt.us.lg
    public void release() {
        ab abVar = this.re;
        if (abVar != null) {
            abVar.removeCallbacks(this.mp);
            abVar.sendEmptyMessage(103);
            l();
        }
        l.ix("TTLiveVideoPlayer", "TTLiveVideoPlayer...release......release....");
    }

    @Override // com.byazt.us.lg
    public void removeIVideoPlayerCallback(lg.st stVar) {
        if (stVar == null) {
            return;
        }
        Iterator<WeakReference<lg.st>> it = this.ix.iterator();
        while (it.hasNext()) {
            WeakReference<lg.st> next = it.next();
            if (next != null && next.get() == stVar) {
                it.remove();
            }
        }
    }

    @Override // com.byazt.us.lg
    public void reset() {
        k();
        ab abVar = this.re;
        l.ix("TTLiveVideoPlayer", "TTLiveVideoPlayer...reset......reset....");
        if (abVar != null) {
            abVar.removeCallbacks(this.mp);
            abVar.sendEmptyMessage(102);
        }
    }

    @Override // com.byazt.us.lg
    public void restart() {
        this.jf = 0;
        this.q = 0L;
        this.i = 0L;
        start(true, 0L, false);
    }

    @Override // com.byazt.us.lg
    public void seekTo(long j) {
    }

    @Override // com.byazt.us.lg
    public void setDataSource(ek ekVar) {
        if (ekVar == null) {
            return;
        }
        this.z = ekVar;
        l.st("TTLiveVideoPlayer", "setDataSource: model = " + ekVar.getUrl());
        ab abVar = this.re;
        if (abVar != null) {
            abVar.sendEmptyMessage(107);
        }
    }

    @Override // com.byazt.us.lg
    public void setDisplay(SurfaceHolder surfaceHolder) {
        this.dw = surfaceHolder;
        l.ix("TTLiveVideoPlayer", "TTLiveVideoPlayer...SurfaceHolder......".concat(String.valueOf(surfaceHolder)));
        ab abVar = this.re;
        if (abVar != null) {
            abVar.obtainMessage(110, surfaceHolder).sendToTarget();
        }
    }

    @Override // com.byazt.us.lg
    public void setLoop(boolean z) {
        l.st("TTLiveVideoPlayer", "setLoop: live is invalid ");
    }

    @Override // com.byazt.us.lg
    public void setPlaySpeedRatio(float f) {
    }

    @Override // com.byazt.us.lg
    public void setQuietPlay(boolean z) {
        this.ut = z;
        if (this.st != null) {
            l.ix("TTLiveVideoPlayer", "TTLiveVideoPlayer...setQuietPlay......isMute=".concat(String.valueOf(z)));
            try {
                this.st.setMute(Boolean.valueOf(z));
            } catch (Throwable th) {
                l.st("TTLiveVideoPlayer", "setMute: catch exception:", th);
            }
        }
    }

    @Override // com.byazt.us.lg
    public void setSeekMode(int i) {
    }

    @Override // com.byazt.us.lg
    public void setSurface(SurfaceTexture surfaceTexture) {
        this.gi = surfaceTexture;
        ab abVar = this.re;
        if (abVar != null) {
            abVar.obtainMessage(111, surfaceTexture).sendToTarget();
        }
        l.ix("TTLiveVideoPlayer", "setSurface...surface=");
    }

    @Override // com.byazt.us.lg
    public void setSurfaceValid(boolean z) {
        this.sl = z;
    }

    @Override // com.byazt.us.lg
    public void setUpdateProgressInterval(int i) {
        this.qj = i;
    }

    @Override // com.byazt.us.lg
    public void start(boolean z, final long j, final boolean z2) {
        ab abVar;
        if (this.lg.get() && this.m && this.st != null) {
            this.x = j;
            this.iy = System.currentTimeMillis();
            setQuietPlay(z2);
            ab abVar2 = this.re;
            if (abVar2 != null) {
                abVar2.sendEmptyMessage(100);
            }
            com.byazt.hd.ax.ix("TTLiveVideoPlayer", "TTLiveVideoPlayer...play......");
        } else {
            st(new Runnable() { // from class: com.byazt.fw.st.3
                @Override // java.lang.Runnable
                public void run() {
                    st.this.x = j;
                    st.this.iy = System.currentTimeMillis();
                    st.this.setQuietPlay(z2);
                    if (st.this.re != null) {
                        st.this.re.sendEmptyMessage(100);
                    }
                }
            });
        }
        this.dm.set(true);
        if (!this.lg.get() || (abVar = this.re) == null) {
            return;
        }
        abVar.post(new Runnable() { // from class: com.byazt.fw.st.4
            @Override // java.lang.Runnable
            public void run() {
                st.this.st();
            }
        });
    }

    @Override // com.byazt.us.lg
    public void stop() {
        l.ix("TTLiveVideoPlayer", "TTLiveVideoPlayer...stop......stop....currentPosition=" + getCurrentPosition());
        ab abVar = this.re;
        if (abVar != null) {
            abVar.removeCallbacks(this.mp);
            abVar.sendEmptyMessage(105);
        }
    }

    private void k() {
        this.m = false;
        this.t = false;
        this.ax = false;
        this.ek = false;
        this.e = true;
    }

    private void l() {
        ab abVar = this.re;
        if (abVar == null || abVar.getLooper() == null) {
            return;
        }
        this.re.post(new Runnable() { // from class: com.byazt.fw.st.6
            @Override // java.lang.Runnable
            public void run() {
                if (st.this.re == null || st.this.re.getLooper() == null) {
                    return;
                }
                try {
                    st.this.gi = null;
                    st.this.dw = null;
                    if (st.this.mi) {
                        st.this.re.removeCallbacksAndMessages(null);
                    } else {
                        com.byazt.uf.st.st().st(st.this.re);
                    }
                    st.this.re = null;
                } catch (Throwable unused) {
                }
            }
        });
    }

    private synchronized void ix() {
        try {
            if (this.vr) {
                return;
            }
            this.vr = true;
            Iterator it = new ArrayList(this.wy).iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            this.wy.clear();
            this.vr = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(long j, long j2) {
        for (WeakReference<lg.st> weakReference : this.ix) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().onPlayPositionUpdate(this, j, j2);
            }
        }
    }

    private void st(final boolean z) {
        ab abVar = this.re;
        if (abVar != null) {
            abVar.post(new Runnable() { // from class: com.byazt.fw.st.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        ILiveSettingBundle iLiveSettingBundle = new ILiveSettingBundle() { // from class: com.byazt.fw.st.2.1
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
                            /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
                            /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Integer] */
                            @Override // com.bykv.vk.component.ttvideo.ILiveSettingBundle
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public <T> T getSettingsValueForKey(java.lang.String r2, T r3) {
                                /*
                                    r1 = this;
                                    r2.hashCode()
                                    java.lang.String r0 = "live_enable_close_play_retry"
                                    boolean r0 = r2.equals(r0)
                                    if (r0 != 0) goto L14
                                    java.lang.String r0 = "live_sdk_cancel_sdk_dns_fail_retry"
                                    boolean r2 = r2.equals(r0)
                                    if (r2 != 0) goto L23
                                    goto L30
                                L14:
                                    java.lang.Class r2 = r3.getClass()
                                    java.lang.Class<java.lang.Integer> r0 = java.lang.Integer.class
                                    if (r2 != r0) goto L23
                                    java.lang.String r2 = "1"
                                    java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                                    goto L24
                                L23:
                                    r2 = r3
                                L24:
                                    java.lang.Class r3 = r3.getClass()
                                    java.lang.Class<java.lang.Boolean> r0 = java.lang.Boolean.class
                                    if (r3 != r0) goto L2f
                                    java.lang.Boolean r3 = java.lang.Boolean.TRUE
                                    goto L30
                                L2f:
                                    r3 = r2
                                L30:
                                    return r3
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.byazt.fw.st.AnonymousClass2.AnonymousClass1.getSettingsValueForKey(java.lang.String, java.lang.Object):java.lang.Object");
                            }
                        };
                        st stVar = st.this;
                        stVar.st = VideoLiveManager.newBuilder(stVar.l).setProjectKey("pangle_ad_live").setNetworkClient(new C0158st()).setForceHttpDns(false).setForceTTNetHttpDns(false).setSettingsBundle(iLiveSettingBundle).setPlayerType(1).setListener(st.this.by).build();
                        st.this.st.setIntOption(69, z ? 1 : 0);
                        st.this.st.setStringOption(72, com.byazt.nt.ix.st(st.this.l, null).getAbsolutePath() + "/pangle_live/");
                    } catch (Exception e) {
                        l.l("TTLiveVideoPlayer", e.getMessage());
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void st() {
        ArrayList<Runnable> arrayList = this.wy;
        if (arrayList != null && !arrayList.isEmpty()) {
            ix();
        }
    }

    private synchronized void st(Runnable runnable) {
        this.wy.add(runnable);
    }

    @Override // com.byazt.hd.ab.st
    public void st(Message message) {
        try {
            switch (message.what) {
                case 100:
                    play();
                    this.ek = true;
                    return;
                case 101:
                    ILivePlayer iLivePlayer = this.st;
                    if (iLivePlayer != null) {
                        try {
                            iLivePlayer.stop();
                            for (WeakReference<lg.st> weakReference : this.ix) {
                                if (weakReference != null && weakReference.get() != null) {
                                    weakReference.get().onPause(this);
                                }
                            }
                        } catch (Throwable th) {
                            l.st("TTLiveVideoPlayer", "pause: catch exception:", th);
                        }
                        this.e = true;
                        return;
                    }
                    return;
                case 102:
                    ILivePlayer iLivePlayer2 = this.st;
                    if (iLivePlayer2 != null) {
                        try {
                            iLivePlayer2.reset();
                        } catch (Throwable th2) {
                            l.st("TTLiveVideoPlayer", "reset: catch exception:", th2);
                        }
                        this.e = true;
                        return;
                    }
                    return;
                case 103:
                    ILivePlayer iLivePlayer3 = this.st;
                    if (iLivePlayer3 != null) {
                        try {
                            iLivePlayer3.release();
                        } catch (Throwable th3) {
                            l.st("TTLiveVideoPlayer", "release: catch exception:", th3);
                        }
                        this.v = true;
                        this.e = true;
                        return;
                    }
                    return;
                case 104:
                case 106:
                case 108:
                case 109:
                default:
                    return;
                case 105:
                    ILivePlayer iLivePlayer4 = this.st;
                    if (iLivePlayer4 != null) {
                        try {
                            iLivePlayer4.stop();
                        } catch (Throwable th4) {
                            l.st("TTLiveVideoPlayer", "stop: catch exception:", th4);
                        }
                        this.e = true;
                        return;
                    }
                    return;
                case 107:
                    if (this.st == null || this.z == null) {
                        return;
                    }
                    String url = this.z.getUrl();
                    st(url);
                    this.st.setStreamInfo(url);
                    this.m = true;
                    l.st("TTLiveVideoPlayer", "set Datasource:" + this.m);
                    this.jf = 0;
                    return;
                case 110:
                    ILivePlayer iLivePlayer5 = this.st;
                    if (iLivePlayer5 != null) {
                        SurfaceHolder surfaceHolder = (SurfaceHolder) message.obj;
                        iLivePlayer5.setSurfaceHolder(surfaceHolder);
                        this.st.setSurface(surfaceHolder.getSurface());
                        this.lg.set(true);
                        if (this.dm.get()) {
                            st();
                            return;
                        }
                        return;
                    }
                    return;
                case 111:
                    ILivePlayer iLivePlayer6 = this.st;
                    if (iLivePlayer6 != null) {
                        iLivePlayer6.setSurface(new Surface(this.gi));
                        this.lg.set(true);
                        if (this.dm.get()) {
                            st();
                            return;
                        }
                        return;
                    }
                    return;
            }
        } catch (Exception e) {
            e.getMessage();
        }
        e.getMessage();
    }

    private void st(String str) {
        String str2 = LiveConfigKey.LOW;
        try {
            JSONObject jSONObject = this.y;
            if (jSONObject == null) {
                return;
            }
            l.st("TTLiveVideoPlayer", "live ".concat(String.valueOf(jSONObject)));
            int optInt = jSONObject.optInt("enable");
            String optString = jSONObject.optString("appids");
            if (optInt == 1 && !TextUtils.isEmpty(optString)) {
                JSONObject jSONObject2 = new JSONObject(str);
                JSONObject optJSONObject = jSONObject2.optJSONObject("common");
                JSONObject optJSONObject2 = jSONObject2.optJSONObject("data");
                if (optJSONObject != null && optJSONObject2 != null) {
                    String optString2 = optJSONObject.optString("app_id");
                    l.st("TTLiveVideoPlayer", "api ".concat(String.valueOf(optString2)));
                    if (optString.contains(optString2)) {
                        if (optJSONObject2.optJSONObject(LiveConfigKey.UHD) != null) {
                            str2 = LiveConfigKey.UHD;
                        } else if (optJSONObject2.optJSONObject(LiveConfigKey.HIGH) != null) {
                            str2 = LiveConfigKey.HIGH;
                        } else if (optJSONObject2.optJSONObject(LiveConfigKey.STANDARD) != null) {
                            str2 = LiveConfigKey.STANDARD;
                        } else if (optJSONObject2.optJSONObject(LiveConfigKey.LOW) == null) {
                            str2 = null;
                        }
                        if (TextUtils.isEmpty(str2)) {
                            return;
                        }
                        l.st("TTLiveVideoPlayer", "update reso:".concat(String.valueOf(str2)));
                        this.st.setStringOption(43, str2);
                    }
                }
            }
        } catch (Exception e) {
            l.st("TTLiveVideoPlayer", "updateStream: catch exception:", e.getMessage());
        }
    }
}
