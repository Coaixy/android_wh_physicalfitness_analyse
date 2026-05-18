package com.byazt.zf;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.alipay.sdk.util.f;
import com.byazt.hd.ax;
import com.byazt.lra.ix;
import com.byazt.o.l;
import com.byazt.o.re;
import com.byazt.us.eb;
import com.byazt.us.ek;
import com.byazt.us.lg;
import com.byazt.ya.LottieAnimationView;
import com.byazt.ya.g;
import com.byazt.ya.k;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 318, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements lg {
    public long ab;
    public final String ax;
    public ViewTreeObserverOnGlobalLayoutListenerC0330st by;
    public boolean c;
    public final com.byazt.o.ix dm;
    public boolean dw;
    public final lg e;
    public final int eb;
    public final JSONObject ek;
    public lg.st f;
    public boolean g;
    public boolean gi;
    public boolean i;
    public final String ix;
    public boolean iy;
    public boolean jf;
    public final int k;
    public final long l;
    public String lg;
    public LottieAnimationView m;
    public final Context mi;
    public boolean mp;
    public boolean p;
    public final com.byazt.u.ix re;
    public Bitmap v;
    public boolean x;
    public int z;
    public final String st = "TTLottieFakeVideoPlayer";
    public final Map<String, Bitmap> sl = new HashMap();
    public final Map<String, Integer> t = new HashMap();
    public final Set<lg.st> q = new HashSet();
    public volatile int qj = 200;
    public float wy = 1.0f;
    public int y = 0;
    public int vr = 0;
    public final Handler j = new Handler(Looper.getMainLooper());
    public final Runnable yq = new Runnable() { // from class: com.byazt.zf.st.4
        @Override // java.lang.Runnable
        public void run() {
            Iterator it = st.this.q.iterator();
            while (it.hasNext()) {
                ((lg.st) it.next()).onPlayPositionUpdate(st.this, r3.z, st.this.getVideoDuration());
            }
            ax.st("TTLottieFakeVideoPlayer", "--==--play curr: " + st.this.z);
            if (st.this.z < st.this.getVideoDuration()) {
                st.this.z += st.this.qj;
                st.this.j.postDelayed(st.this.yq, st.this.qj);
                return;
            }
            if (st.this.m != null) {
                st.this.m.re();
            }
            if (st.this.i && !st.this.x && st.this.e != null && st.this.e.isPlaying()) {
                st.this.e.pause();
            }
            st.this.jf = false;
            st.this.p = true;
            st.this.re();
            Iterator it2 = st.this.q.iterator();
            while (it2.hasNext()) {
                ((lg.st) it2.next()).onCompletion(st.this);
            }
        }
    };
    public long ut = SystemClock.elapsedRealtime();

    @com.byazt.od.st(st = {0, 1, 318, 230})
    /* renamed from: com.byazt.zf.st$st, reason: collision with other inner class name */
    public class ViewTreeObserverOnGlobalLayoutListenerC0330st implements ViewTreeObserver.OnGlobalLayoutListener {
        public final ViewGroup ix;
        public int l;

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            int width = this.ix.getWidth();
            int height = this.ix.getHeight();
            this.ix.removeAllViews();
            int i = this.l;
            this.l = i - 1;
            if (i < 0) {
                this.ix.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
            if (width <= 0 || height <= 0) {
                this.ix.addView(st.this.m);
            } else {
                this.ix.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                float f = st.this.k / st.this.eb;
                float f2 = width;
                float f3 = height;
                float f4 = f2 / f3;
                if (st.this.eb <= 0 || f < f4) {
                    width = (int) (f3 * f);
                } else {
                    height = (int) (f2 / f);
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(width, height);
                layoutParams.gravity = 17;
                this.ix.addView(st.this.m, layoutParams);
            }
            if (!st.this.g || st.this.m.eb()) {
                return;
            }
            st.this.m.st();
        }

        private ViewTreeObserverOnGlobalLayoutListenerC0330st(ViewGroup viewGroup) {
            this.l = 10;
            this.ix = viewGroup;
        }
    }

    public st(com.byazt.u.ix ixVar, com.byazt.lra.st stVar, lg lgVar, re reVar, com.byazt.o.ix ixVar2) {
        this.mi = ixVar.getView().getContext();
        this.re = ixVar;
        this.dm = ixVar2;
        this.l = stVar.re();
        this.k = stVar.k();
        this.eb = stVar.eb();
        String l = stVar.l();
        this.ax = l;
        String st = stVar.st();
        this.ix = st;
        String ix = stVar.ix();
        this.ek = stVar.mi();
        st(st);
        ix(l);
        this.e = lgVar;
        st(ix, reVar);
    }

    public static /* synthetic */ int c(st stVar) {
        int i = stVar.y;
        stVar.y = i + 1;
        return i;
    }

    public static /* synthetic */ int p(st stVar) {
        int i = stVar.vr;
        stVar.vr = i + 1;
        return i;
    }

    @Override // com.byazt.us.lg
    public void addIVideoPlayerCallback(lg.st stVar) {
        this.q.add(stVar);
    }

    @Override // com.byazt.us.lg
    public int getBufferCount() {
        ax.st("TTLottieFakeVideoPlayer", "--==--getBufferCount: 1");
        return 1;
    }

    @Override // com.byazt.us.lg
    public String getCodec() {
        return "";
    }

    @Override // com.byazt.us.lg
    public long getCurrentPosition() {
        ax.st("TTLottieFakeVideoPlayer", "--==--getCurrentPosition: " + this.z);
        return this.z;
    }

    @Override // com.byazt.us.lg
    public SurfaceHolder getSurfaceHolder() {
        return null;
    }

    @Override // com.byazt.us.lg
    public SurfaceTexture getSurfaceTexture() {
        return null;
    }

    @Override // com.byazt.us.lg
    public long getTotalBufferTime() {
        if (!this.i) {
            ax.st("TTLottieFakeVideoPlayer", "--==--is not prepared, getTotalBufferTime: 0");
            return 0L;
        }
        ax.st("TTLottieFakeVideoPlayer", "--==--getTotalBufferTime: " + this.ut);
        return this.ut;
    }

    @Override // com.byazt.us.lg
    public int getUpdateProgressInterval() {
        return this.qj;
    }

    @Override // com.byazt.us.lg
    public long getVideoDuration() {
        return this.l;
    }

    @Override // com.byazt.us.lg
    public int getVideoHeight() {
        ax.st("TTLottieFakeVideoPlayer", "--==--getVideoHeight: " + this.eb);
        return this.eb;
    }

    @Override // com.byazt.us.lg
    public int getVideoWidth() {
        ax.st("TTLottieFakeVideoPlayer", "--==--getVideoWidth: " + this.k);
        return this.k;
    }

    @Override // com.byazt.us.lg
    public boolean isCompleted() {
        ax.st("TTLottieFakeVideoPlayer", "--==--isCompleted: " + this.p);
        return this.p;
    }

    @Override // com.byazt.us.lg
    public boolean isFirstFrameSuccess() {
        ax.st("TTLottieFakeVideoPlayer", "--==--isFirstFrameSuccess: " + this.i);
        return this.i;
    }

    @Override // com.byazt.us.lg
    public boolean isLooping() {
        return this.c;
    }

    @Override // com.byazt.us.lg
    public boolean isPaused() {
        boolean z = (this.jf || this.p || this.x || !this.i) ? false : true;
        ax.st("TTLottieFakeVideoPlayer", "--==--isPaused: ".concat(String.valueOf(z)));
        return z;
    }

    @Override // com.byazt.us.lg
    public boolean isPlaying() {
        ax.st("TTLottieFakeVideoPlayer", "--==--isPlaying: " + this.jf);
        return this.jf;
    }

    @Override // com.byazt.us.lg
    public boolean isPrepared() {
        ax.st("TTLottieFakeVideoPlayer", "--==--isPrepared: " + this.i);
        return this.i;
    }

    @Override // com.byazt.us.lg
    public boolean isReleased() {
        ax.st("TTLottieFakeVideoPlayer", "--==--isReleased: " + this.x);
        return this.x;
    }

    @Override // com.byazt.us.lg
    public boolean isStarted() {
        ax.st("TTLottieFakeVideoPlayer", "--==--isStarted: " + this.g);
        return this.g;
    }

    @Override // com.byazt.us.lg
    public void pause() {
        dm();
        com.byazt.sc.ix.ix(new Runnable() { // from class: com.byazt.zf.st.6
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = st.this.q.iterator();
                while (it.hasNext()) {
                    ((lg.st) it.next()).onPause(st.this);
                }
            }
        });
    }

    @Override // com.byazt.us.lg
    public void play() {
        mi();
        if (this.z > 0) {
            com.byazt.sc.ix.ix(new Runnable() { // from class: com.byazt.zf.st.5
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it = st.this.q.iterator();
                    while (it.hasNext()) {
                        ((lg.st) it.next()).onResume(st.this);
                    }
                }
            });
        }
    }

    @Override // com.byazt.us.lg
    public void release() {
        ax.st("TTLottieFakeVideoPlayer", "--==--release");
        this.x = true;
        re();
        this.sl.clear();
        this.v = null;
        lg lgVar = this.e;
        if (lgVar != null) {
            if (this.i) {
                lgVar.stop();
            }
            this.e.release();
        }
        com.byazt.sc.ix.ix(new Runnable() { // from class: com.byazt.zf.st.7
            @Override // java.lang.Runnable
            public void run() {
                ViewGroup viewGroup = (ViewGroup) st.this.re.getView();
                if (viewGroup != null) {
                    viewGroup.getViewTreeObserver().removeOnGlobalLayoutListener(st.this.by);
                }
                Iterator it = st.this.q.iterator();
                while (it.hasNext()) {
                    ((lg.st) it.next()).onRelease(st.this);
                }
            }
        });
    }

    @Override // com.byazt.us.lg
    public void removeIVideoPlayerCallback(lg.st stVar) {
        this.q.remove(stVar);
    }

    @Override // com.byazt.us.lg
    public void reset() {
        lg lgVar;
        ax.st("TTLottieFakeVideoPlayer", "--==--reset");
        this.z = 0;
        re();
        LottieAnimationView lottieAnimationView = this.m;
        if (lottieAnimationView != null) {
            lottieAnimationView.re();
            this.m.setProgress(0.0f);
        }
        if (!this.i || this.x || (lgVar = this.e) == null) {
            return;
        }
        if (lgVar.isPlaying()) {
            this.e.pause();
        }
        this.e.seekTo(0L);
    }

    @Override // com.byazt.us.lg
    public void restart() {
        ax.st("TTLottieFakeVideoPlayer", "--==--reStart");
        re();
        this.z = 0;
        this.i = true;
        this.p = false;
        this.x = false;
        LottieAnimationView lottieAnimationView = this.m;
        if (lottieAnimationView != null) {
            lottieAnimationView.re();
            this.m.setProgress(0.0f);
        }
        play();
    }

    @Override // com.byazt.us.lg
    public void seekTo(long j) {
        ax.st("TTLottieFakeVideoPlayer", "--==--seekTo: ".concat(String.valueOf(j)));
        this.z = (int) j;
        LottieAnimationView lottieAnimationView = this.m;
        if (lottieAnimationView != null) {
            long duration = lottieAnimationView.getDuration();
            if (duration <= 0) {
                duration = getVideoDuration();
            }
            if (duration > 0) {
                this.m.setProgress((j % duration) / duration);
            }
        }
        lg lgVar = this.e;
        if (lgVar != null && lgVar.getVideoDuration() > 0) {
            this.e.seekTo((int) (j % this.e.getVideoDuration()));
        }
        st(true);
    }

    @Override // com.byazt.us.lg
    public void setDataSource(ek ekVar) {
        ax.st("TTLottieFakeVideoPlayer", "--==--setDataSource: ".concat(String.valueOf(ekVar)));
    }

    @Override // com.byazt.us.lg
    public void setDisplay(SurfaceHolder surfaceHolder) {
    }

    @Override // com.byazt.us.lg
    public void setLoop(boolean z) {
        ax.st("TTLottieFakeVideoPlayer", "--==--setLoop:".concat(String.valueOf(z)));
        this.c = z;
    }

    @Override // com.byazt.us.lg
    public void setPlaySpeedRatio(float f) {
        this.wy = f;
    }

    @Override // com.byazt.us.lg
    public void setQuietPlay(boolean z) {
        ax.st("TTLottieFakeVideoPlayer", "--==--setQuietPlay: ".concat(String.valueOf(z)));
        this.mp = z;
        lg lgVar = this.e;
        if (lgVar != null) {
            lgVar.setQuietPlay(z);
        }
    }

    @Override // com.byazt.us.lg
    public void setSeekMode(int i) {
        ax.st("TTLottieFakeVideoPlayer", "--==--setSeekMode: ".concat(String.valueOf(i)));
    }

    @Override // com.byazt.us.lg
    public void setSurface(SurfaceTexture surfaceTexture) {
    }

    @Override // com.byazt.us.lg
    public void setSurfaceValid(boolean z) {
    }

    @Override // com.byazt.us.lg
    public void setUpdateProgressInterval(int i) {
        this.qj = i;
    }

    @Override // com.byazt.us.lg
    public void start(boolean z, long j, boolean z2) {
        ax.st("TTLottieFakeVideoPlayer", "--==--start: " + z + ", " + j + ", " + z2);
        this.mp = z2;
        this.g = true;
        this.ab = j;
        this.e.start(z, j, z2);
        if (this.i) {
            this.e.setQuietPlay(z2);
            this.e.setLoop(true);
            if (j > 0) {
                st(j);
            } else {
                play();
            }
        }
    }

    @Override // com.byazt.us.lg
    public void stop() {
        lg lgVar;
        ax.st("TTLottieFakeVideoPlayer", "--==--stop");
        LottieAnimationView lottieAnimationView = this.m;
        if (lottieAnimationView != null) {
            lottieAnimationView.re();
            this.g = false;
        }
        if (this.i && !this.x && (lgVar = this.e) != null && lgVar.isPlaying()) {
            this.e.pause();
        }
        re();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dm() {
        lg lgVar;
        ax.st("TTLottieFakeVideoPlayer", "--==--pause");
        LottieAnimationView lottieAnimationView = this.m;
        if (lottieAnimationView != null && this.i && lottieAnimationView.eb()) {
            ax.st("TTLottieFakeVideoPlayer", "--==--pause --- enter");
            this.m.mi();
        }
        if (this.i && !this.x && (lgVar = this.e) != null && lgVar.isPlaying()) {
            ax.st("TTLottieFakeVideoPlayer", "--==--audio pause --- enter");
            this.e.pause();
        }
        this.jf = false;
        re();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mi() {
        lg lgVar;
        ax.st("TTLottieFakeVideoPlayer", "--==--play");
        LottieAnimationView lottieAnimationView = this.m;
        if (lottieAnimationView != null && this.i && !lottieAnimationView.eb()) {
            ax.st("TTLottieFakeVideoPlayer", "--==--play --- enter");
            if (this.z > 0) {
                this.m.ix();
            } else {
                this.m.st();
            }
        }
        if (this.i && !this.x && (lgVar = this.e) != null && !lgVar.isPlaying()) {
            ax.st("TTLottieFakeVideoPlayer", "--==--audio play --- enter");
            if (this.z > 0) {
                this.e.play();
            } else {
                this.e.seekTo(0L);
                this.e.play();
            }
        }
        this.jf = true;
        eb();
    }

    private void eb() {
        this.j.removeCallbacksAndMessages(null);
        this.j.post(this.yq);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        com.byazt.sc.ix.ix(new Runnable() { // from class: com.byazt.zf.st.15
            @Override // java.lang.Runnable
            public void run() {
                ax.st("TTLottieFakeVideoPlayer", "--==--audio buffering end");
                st.this.gi = false;
                if (st.this.isPaused()) {
                    st.this.mi();
                }
                Iterator it = st.this.q.iterator();
                while (it.hasNext()) {
                    ((lg.st) it.next()).onBufferEnd(st.this, -1);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void re() {
        this.j.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        com.byazt.sc.ix.ix(new Runnable() { // from class: com.byazt.zf.st.13
            @Override // java.lang.Runnable
            public void run() {
                if (!st.this.gi) {
                    ax.st("TTLottieFakeVideoPlayer", "--==--audio buffering start");
                    if (st.this.isPlaying()) {
                        st.this.dm();
                    }
                    Iterator it = st.this.q.iterator();
                    while (it.hasNext()) {
                        ((lg.st) it.next()).onBufferStart(st.this, -1, -1, -1);
                    }
                }
                st.this.gi = true;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix() {
        com.byazt.sc.ix.st(new Runnable() { // from class: com.byazt.zf.st.8
            @Override // java.lang.Runnable
            public void run() {
                if (st.this.v == null || st.this.lg == null || !st.this.iy || st.this.m != null) {
                    return;
                }
                st.this.m = new LottieAnimationView(st.this.mi);
                st.this.m.setVideoStats(st.this.dm);
                st.this.m.st(st.this.lg, st.this.ix);
                st.this.m.setRepeatCount(-1);
                st.this.m.setSpeed(st.this.wy);
                st.this.m.setTextDelegate(new g(st.this.m) { // from class: com.byazt.zf.st.8.1
                    @Override // com.byazt.ya.g
                    public String st(String str) {
                        return com.byazt.sc.st.st(str, st.this.ek != null ? st.this.ek : null);
                    }
                });
                st.this.m.setImageAssetDelegate(new k() { // from class: com.byazt.zf.st.8.2
                    @Override // com.byazt.ya.k
                    public Bitmap st(com.byazt.ya.lg lgVar) {
                        if (lgVar != null) {
                            String t = lgVar.t();
                            if (!TextUtils.isEmpty(t)) {
                                if (t.startsWith("${") && t.endsWith(f.d)) {
                                    t = com.byazt.sc.st.st(t, st.this.ek);
                                    if (TextUtils.isEmpty(t)) {
                                        return null;
                                    }
                                    if (!t.startsWith("http") || TextUtils.equals(t, st.this.ax)) {
                                        Bitmap bitmap = st.this.v;
                                        if (bitmap != null && (bitmap.getWidth() != lgVar.st() || bitmap.getHeight() != lgVar.ix())) {
                                            st.this.v = Bitmap.createScaledBitmap(bitmap, lgVar.st(), lgVar.ix(), false);
                                        }
                                        return st.this.v;
                                    }
                                }
                                Bitmap bitmap2 = (Bitmap) st.this.sl.get(t);
                                if (bitmap2 != null) {
                                    return bitmap2;
                                }
                                st.this.st(t, lgVar.st(), lgVar.ix());
                            }
                        }
                        return null;
                    }
                });
                st.this.st();
                st.this.i = true;
                ax.st("TTLottieFakeVideoPlayer", "--==--onPrepared");
                st.this.ut = SystemClock.elapsedRealtime() - st.this.ut;
                for (lg.st stVar : st.this.q) {
                    stVar.onPrepared(st.this);
                    st stVar2 = st.this;
                    stVar.onVideoSizeChanged(stVar2, stVar2.k, st.this.eb);
                }
                if (st.this.g) {
                    st.this.e.setQuietPlay(st.this.mp);
                    st.this.e.setLoop(true);
                    if (st.this.ab > 0) {
                        st stVar3 = st.this;
                        stVar3.st(stVar3.ab);
                    } else {
                        st.this.play();
                    }
                }
                for (lg.st stVar4 : st.this.q) {
                    st stVar5 = st.this;
                    stVar4.onRenderStart(stVar5, stVar5.ut);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(final String str) {
        if (TextUtils.isEmpty(str)) {
            st(new l(60008, 10002, "广告主图url为空"));
        } else {
            com.byazt.lra.ix.st().ix(str, new ix.st<Bitmap>() { // from class: com.byazt.zf.st.10
                @Override // com.byazt.lra.ix.st
                public void st(Bitmap bitmap) {
                    st.this.v = bitmap;
                    st.this.ix();
                }

                @Override // com.byazt.lra.ix.st
                public void st(int i, String str2) {
                    st.c(st.this);
                    if (st.this.y <= 3) {
                        st.this.ix(str);
                    } else {
                        st.this.st(new l(60008, 10003, "广告主图url加载失败"));
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st() {
        final ViewGroup viewGroup = (ViewGroup) this.re.getView();
        viewGroup.removeAllViews();
        viewGroup.addView(this.m);
        this.by = new ViewTreeObserverOnGlobalLayoutListenerC0330st(viewGroup);
        viewGroup.getViewTreeObserver().addOnGlobalLayoutListener(this.by);
        viewGroup.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.byazt.zf.st.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                ViewGroup viewGroup2 = viewGroup;
                if (viewGroup2 == view) {
                    viewGroup2.getViewTreeObserver().removeOnGlobalLayoutListener(st.this.by);
                    viewGroup.removeOnAttachStateChangeListener(this);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(final String str) {
        if (TextUtils.isEmpty(str)) {
            st(new l(60008, 10000, "lottieJsonUrl为空"));
        } else {
            com.byazt.sc.ix.l(new Runnable() { // from class: com.byazt.zf.st.9
                @Override // java.lang.Runnable
                public void run() {
                    String st = com.byazt.lra.ix.st().st(str);
                    if (TextUtils.isEmpty(st)) {
                        com.byazt.lra.ix.st().st(str, new ix.st<String>() { // from class: com.byazt.zf.st.9.1
                            @Override // com.byazt.lra.ix.st
                            public void st(String str2) {
                                ax.st("TTLottieFakeVideoPlayer", "--==-- lottie jsonStr ok");
                                st.this.lg = str2;
                                st.this.ix();
                            }

                            @Override // com.byazt.lra.ix.st
                            public void st(int i, String str2) {
                                ax.st("TTLottieFakeVideoPlayer", "--==-- lottie jsonStr load fail: " + i + ", " + str2);
                                if (i == 10006) {
                                    st.this.st(new l(60008, i, str2));
                                    return;
                                }
                                st.p(st.this);
                                if (st.this.vr <= 3) {
                                    AnonymousClass9 anonymousClass9 = AnonymousClass9.this;
                                    st.this.st(str);
                                } else {
                                    st.this.st(new l(60008, i, str2));
                                }
                            }
                        });
                    } else {
                        st.this.lg = st;
                        st.this.ix();
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(final String str, final int i, final int i2) {
        Integer num = this.t.get(str);
        if (num == null || num.intValue() != 1) {
            this.t.put(str, 1);
            com.byazt.lra.ix.st().st(this.mi, str, new ix.st<Bitmap>() { // from class: com.byazt.zf.st.11
                @Override // com.byazt.lra.ix.st
                public void st(Bitmap bitmap) {
                    if (bitmap != null) {
                        if (bitmap.getWidth() != i || bitmap.getHeight() != i2) {
                            bitmap = Bitmap.createScaledBitmap(bitmap, i, i2, false);
                        }
                        st.this.sl.put(str, bitmap);
                        com.byazt.sc.ix.st(new Runnable() { // from class: com.byazt.zf.st.11.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (st.this.m != null) {
                                    st.this.m.invalidate();
                                }
                            }
                        });
                    }
                }

                @Override // com.byazt.lra.ix.st
                public void st(int i3, String str2) {
                    st.this.t.put(str, 2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(final l lVar) {
        com.byazt.sc.ix.ix(new Runnable() { // from class: com.byazt.zf.st.12
            @Override // java.lang.Runnable
            public void run() {
                if (!st.this.dw) {
                    ax.st("TTLottieFakeVideoPlayer", "--==--play err, code: " + lVar.getCode() + ", extra: " + lVar.getExtraCode() + ", msg: " + lVar.getMsg());
                    Iterator it = st.this.q.iterator();
                    while (it.hasNext()) {
                        ((lg.st) it.next()).onError(st.this, lVar);
                    }
                }
                st.this.dw = true;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(final int i) {
        com.byazt.sc.ix.ix(new Runnable() { // from class: com.byazt.zf.st.14
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = st.this.q.iterator();
                while (it.hasNext()) {
                    ((lg.st) it.next()).onBufferingUpdate(st.this, i);
                }
            }
        });
    }

    private void st(final boolean z) {
        com.byazt.sc.ix.ix(new Runnable() { // from class: com.byazt.zf.st.2
            @Override // java.lang.Runnable
            public void run() {
                ax.st("TTLottieFakeVideoPlayer", "--==--seek completed");
                Iterator it = st.this.q.iterator();
                while (it.hasNext()) {
                    ((lg.st) it.next()).onSeekCompletion(st.this, z);
                }
            }
        });
    }

    private void st(String str, re reVar) {
        if (TextUtils.isEmpty(str)) {
            st(new l(60008, 10004, "lottie音频url为空"));
            return;
        }
        lg.st stVar = new lg.st() { // from class: com.byazt.zf.st.3
            @Override // com.byazt.us.lg.st
            public void onBufferEnd(lg lgVar, int i) {
                st.this.k();
            }

            @Override // com.byazt.us.lg.st
            public void onBufferStart(lg lgVar, int i, int i2, int i3) {
                st.this.l();
            }

            @Override // com.byazt.us.lg.st
            public void onBufferingUpdate(lg lgVar, int i) {
                st.this.st(i);
            }

            @Override // com.byazt.us.lg.st
            public void onCompletion(lg lgVar) {
            }

            @Override // com.byazt.us.lg.st
            public void onError(lg lgVar, eb ebVar) {
                int i;
                String str2;
                int i2;
                if (ebVar != null) {
                    i = ebVar.getCode();
                    i2 = ebVar.getExtraCode();
                    str2 = ebVar.getMsg();
                } else {
                    i = -1;
                    str2 = "";
                    i2 = -1;
                }
                st.this.st(new l(i, i2, "lottie音频播放失败:".concat(String.valueOf(str2))));
            }

            @Override // com.byazt.us.lg.st
            public void onMonitorLog(lg lgVar, JSONObject jSONObject, String str2) {
            }

            @Override // com.byazt.us.lg.st
            public void onPause(lg lgVar) {
            }

            @Override // com.byazt.us.lg.st
            public void onPlayPositionUpdate(lg lgVar, long j, long j2) {
            }

            @Override // com.byazt.us.lg.st
            public void onPrepared(lg lgVar) {
                st.this.iy = true;
                st.this.ix();
            }

            @Override // com.byazt.us.lg.st
            public void onRelease(lg lgVar) {
            }

            @Override // com.byazt.us.lg.st
            public void onRenderStart(lg lgVar, long j) {
            }

            @Override // com.byazt.us.lg.st
            public void onResume(lg lgVar) {
            }

            @Override // com.byazt.us.lg.st
            public void onSeekCompletion(lg lgVar, boolean z) {
            }

            @Override // com.byazt.us.lg.st
            public void onVideoSizeChanged(lg lgVar, int i, int i2) {
            }
        };
        this.f = stVar;
        this.e.addIVideoPlayerCallback(stVar);
        this.e.setDataSource(reVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(long j) {
        LottieAnimationView lottieAnimationView = this.m;
        if (lottieAnimationView != null) {
            lottieAnimationView.st();
        }
        seekTo(j);
        lg lgVar = this.e;
        if (lgVar != null) {
            lgVar.play();
        }
        this.jf = true;
        eb();
    }
}
