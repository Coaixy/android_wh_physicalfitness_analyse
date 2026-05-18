package com.byazt.sq;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.byazt.ax.ek;
import com.byazt.hd.ab;
import com.byazt.hd.ax;
import com.byazt.hd.e;
import com.byazt.hd.gi;
import com.byazt.hd.i;
import com.byazt.hv.dm;
import com.byazt.hv.jf;
import com.byazt.hv.vr;
import com.byazt.hv.z;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.ka.TTProgressBar;
import com.byazt.nf.v;
import com.byazt.qkd.iy;
import com.byazt.r.ix;
import com.byazt.r.l;
import com.byazt.sq.NativeVideoTsView;
import com.byazt.sts.LayoutVideoDetail;
import com.byazt.tmb.ez;
import com.byazt.tmb.oy;
import com.byazt.tmb.zw;
import com.byazt.tz.TTViewStub;
import com.byazt.uj.t;
import com.byazt.us.lg;
import com.byazt.wy.st;
import com.byazt.ya.LottieAnimationView;
import com.byazt.zf.UpieVideoView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.android.metrics.LiveMetrics;
import com.google.android.exoplayer2.source.rtsp.RtspMediaSource;
import java.lang.ref.WeakReference;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 509, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k extends com.byazt.swv.st {
    public int an;
    public WeakReference<l.ix> by;
    public int ds;
    public WeakReference<st> gu;
    public long ja;
    public final boolean mp;
    public Map<String, Object> nh;
    public int oj;
    public long px;
    public ViewGroup qj;
    public int rt;
    public boolean ut;
    public boolean vr;
    public l.st wy;
    public String y;
    public WeakReference<l.k> zw;
    public long z = 0;
    public long ab = 0;
    public boolean j = false;
    public boolean yq = false;
    public boolean uh = true;
    public volatile boolean tp = false;
    public int jz = 0;
    public boolean b = false;

    /* renamed from: a, reason: collision with root package name */
    public boolean f3807a = true;
    public lg.st s = new lg.st() { // from class: com.byazt.sq.k.1
        @Override // com.byazt.us.lg.st
        public void onBufferEnd(lg lgVar, int i) {
            k.this.st.post(new Runnable() { // from class: com.byazt.sq.k.1.8
                @Override // java.lang.Runnable
                public void run() {
                    if (k.this.eb != null) {
                        k.this.eb.ix();
                    }
                    k.this.st.removeCallbacks(k.this.gi);
                    k.this.b = false;
                }
            });
        }

        @Override // com.byazt.us.lg.st
        public void onBufferStart(lg lgVar, int i, int i2, int i3) {
            k.this.st.post(new Runnable() { // from class: com.byazt.sq.k.1.7
                @Override // java.lang.Runnable
                public void run() {
                    if (k.this.eb != null) {
                        k.this.eb.p();
                        k.this.st.postDelayed(k.this.gi, RtspMediaSource.DEFAULT_TIMEOUT_MS);
                        k.this.b = true;
                    }
                }
            });
        }

        @Override // com.byazt.us.lg.st
        public void onBufferingUpdate(lg lgVar, int i) {
        }

        @Override // com.byazt.us.lg.st
        public void onCompletion(lg lgVar) {
            k.this.st.post(new Runnable() { // from class: com.byazt.sq.k.1.1
                @Override // java.lang.Runnable
                public void run() {
                    k.this.oj();
                }
            });
            k.this.st(4);
            k.this.ix(4);
        }

        @Override // com.byazt.us.lg.st
        public void onError(lg lgVar, final com.byazt.us.eb ebVar) {
            k.this.st.post(new Runnable() { // from class: com.byazt.sq.k.1.4
                /* JADX WARN: Removed duplicated region for block: B:22:0x00d6  */
                /* JADX WARN: Removed duplicated region for block: B:25:0x00eb  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void run() {
                    /*
                        Method dump skipped, instructions count: 326
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.byazt.sq.k.AnonymousClass1.AnonymousClass4.run():void");
                }
            });
            k.this.st(ebVar.getCode(), ebVar.getMsg());
        }

        @Override // com.byazt.us.lg.st
        public void onMonitorLog(lg lgVar, JSONObject jSONObject, String str) {
            if (dm.iy().rt()) {
                jSONObject.optString("start");
                jSONObject.optString("sdk_dns_analysis_end");
                jSONObject.optString("player_dns_analysis_end");
                jSONObject.optString("tcp_connect_end");
                jSONObject.optString("tcp_first_package_end");
                jSONObject.optString("first_video_package_end");
                jSONObject.optString("first_frame_video_decode_end");
                jSONObject.optString("first_frame_render_end");
                jSONObject.optLong("first_frame_render_end");
                jSONObject.optLong("start");
            }
            com.byazt.zc.k.st((Context) k.this.lg.get(), k.this.re, k.this.y, "pangle_live_sdk_monitor", jSONObject);
        }

        @Override // com.byazt.us.lg.st
        public void onPause(lg lgVar) {
        }

        @Override // com.byazt.us.lg.st
        public void onPlayPositionUpdate(lg lgVar, final long j, final long j2) {
            if (Math.abs(j - k.this.mi) < 50) {
                return;
            }
            k.this.st.post(new Runnable() { // from class: com.byazt.sq.k.1.9
                @Override // java.lang.Runnable
                public void run() {
                    if (k.this.p != null) {
                        k.this.p.st(j, j2);
                    }
                    k.this.st(j, j2);
                    k.this.ix(j, j2);
                }
            });
        }

        @Override // com.byazt.us.lg.st
        public void onPrepared(lg lgVar) {
            if (com.byazt.sqp.st.st(k.this.re)) {
                k.this.re.ix(lgVar.getCodec());
            }
            if (!k.this.mp || v.st(k.this.re)) {
                k.this.an();
            }
            k.this.st.post(new Runnable() { // from class: com.byazt.sq.k.1.3
                @Override // java.lang.Runnable
                public void run() {
                    if (k.this.zw != null && k.this.zw.get() != null) {
                        ((l.k) k.this.zw.get()).p_();
                    }
                    if (k.this.eb != null && (!k.this.nh() || !jf.ix().er())) {
                        k.this.eb.ix();
                    }
                    k.this.st.removeCallbacks(k.this.gi);
                }
            });
        }

        @Override // com.byazt.us.lg.st
        public void onRelease(lg lgVar) {
            k.this.au();
        }

        @Override // com.byazt.us.lg.st
        public void onRenderStart(lg lgVar, long j) {
            k.this.st.post(new Runnable() { // from class: com.byazt.sq.k.1.2
                @Override // java.lang.Runnable
                public void run() {
                    if (k.this.eb != null) {
                        if (k.this.nh() && jf.ix().er()) {
                            k.this.eb.gi();
                        } else {
                            k.this.eb.ix();
                        }
                        k.this.st.removeCallbacks(k.this.gi);
                        k.this.b = false;
                    }
                    if (k.this.gu != null && k.this.gu.get() != null) {
                        ((st) k.this.gu.get()).C_();
                    }
                    k.this.st.removeCallbacks(k.this.gi);
                }
            });
            k.this.an();
            k.this.ja = System.currentTimeMillis();
            k.this.d();
        }

        @Override // com.byazt.us.lg.st
        public void onResume(lg lgVar) {
        }

        @Override // com.byazt.us.lg.st
        public void onSeekCompletion(lg lgVar, boolean z) {
            k.this.st.post(new Runnable() { // from class: com.byazt.sq.k.1.5
                @Override // java.lang.Runnable
                public void run() {
                    if (k.this.eb != null) {
                        k.this.eb.ix();
                    }
                }
            });
        }

        @Override // com.byazt.us.lg.st
        public void onVideoSizeChanged(lg lgVar, final int i, final int i2) {
            k.this.st.post(new Runnable() { // from class: com.byazt.sq.k.1.6
                @Override // java.lang.Runnable
                public void run() {
                    k.this.ix(i, i2);
                }
            });
        }
    };
    public int sp = 0;
    public Runnable gi = new Runnable() { // from class: com.byazt.sq.k.4
        @Override // java.lang.Runnable
        public void run() {
            if (k.this.eb != null) {
                k.this.eb.st(k.this.re, k.this.lg, false);
                k.this.eb.ix();
                k.this.l(true);
                ax.k("NativeVideoController", "出错后展示结果页、、、、、、、showAdCard");
            }
        }
    };
    public final gi.st au = new gi.st() { // from class: com.byazt.sq.k.6
        @Override // com.byazt.hd.gi.st
        public void st(Context context, Intent intent, boolean z, int i) {
            k.this.l(context, i);
        }
    };
    public boolean d = false;

    @com.byazt.od.st(st = {0, 1, 509, MediaPlayer.MEDIA_PLAYER_OPTION_ROTATION})
    /* renamed from: com.byazt.sq.k$9, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass9 {
        public static final /* synthetic */ int[] st;

        static {
            int[] iArr = new int[ek.st.values().length];
            st = iArr;
            try {
                iArr[ek.st.PAUSE_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                st[ek.st.RELEASE_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                st[ek.st.START_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public interface st {
        void C_();

        void lg();

        void st(int i);
    }

    public k(Context context, ViewGroup viewGroup, zw zwVar, String str, boolean z, boolean z2, boolean z3) {
        this.y = "embeded_ad";
        this.vr = false;
        this.ut = true;
        this.rt = 0;
        this.oj = 0;
        this.ds = 1;
        this.ds = e.l(context);
        st(z);
        this.y = str;
        try {
            this.rt = viewGroup.getWidth();
            this.oj = viewGroup.getHeight();
        } catch (Throwable unused) {
        }
        this.qj = viewGroup;
        this.lg = new WeakReference<>(context);
        this.re = zwVar;
        st(context);
        this.mp = true;
        this.vr = z2;
        this.ut = z3;
    }

    @Override // com.byazt.swv.st, com.byazt.r.l
    public boolean eb() {
        return false;
    }

    @Override // com.byazt.swv.st
    public boolean gi() {
        return true;
    }

    @Override // com.byazt.swv.st, com.byazt.r.l
    public boolean k() {
        return false;
    }

    @Override // com.byazt.r.l
    public boolean l() {
        return false;
    }

    private boolean a() {
        return this.sl && dm.iy().px() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void an() {
        if (!this.jf.st(2) || jz()) {
            iy.st stVar = new iy.st();
            if (nh()) {
                this.uh = true;
            }
            stVar.ix(this.uh);
            stVar.l(ax());
            this.jf.l(2);
            com.byazt.qv.k.st(this.eb, stVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void au() {
        re reVar;
        if (!this.tp || (reVar = this.eb) == null || reVar.l() == null) {
            return;
        }
        this.tp = false;
        this.eb.l().post(new Runnable() { // from class: com.byazt.sq.k.5
            @Override // java.lang.Runnable
            public void run() {
                if (k.this.i == null) {
                    return;
                }
                k.this.i.setCid(k.this.re.yj());
                k.this.i.setWidth(k.this.rt);
                k.this.i.setHeight(k.this.oj);
                k.this.i.setPlayTrackUrls(null);
                k.this.i.setLogExtra(k.this.re.oe());
                k.this.i.setCurrent(0L);
                k.this.i.setQuiet(k.this.q());
                k.this.i.setCacheParentDir(k.this.i.getCacheParentDir());
                k kVar = k.this;
                kVar.st(kVar.i);
                k.this.l(false);
            }
        });
    }

    private boolean b() {
        return this.sp > 0 && v.st(this.re);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (com.byazt.sqp.st.st(this.re) && !TextUtils.isEmpty(this.y)) {
            boolean st2 = this.jf.st(1024);
            long longValue = this.jf.ix(1).longValue();
            if (st2) {
                return;
            }
            this.jf.l(1024);
            if (this.y.equals("embeded_ad")) {
                com.byazt.zc.k.st(this.re, "embeded_ad", System.currentTimeMillis() - longValue, com.byazt.qv.k.st(this.eb));
            } else if (this.y.equals("draw_ad")) {
                com.byazt.zc.k.st(this.re, "draw_ad", System.currentTimeMillis() - longValue, com.byazt.qv.k.st(this.eb));
            }
        }
    }

    private void ds() {
        re reVar = this.eb;
        if (reVar != null) {
            reVar.k(0);
            this.eb.st(false, false);
            this.eb.l(false);
            this.eb.eb();
            this.eb.mi();
        }
    }

    private void ja() {
        com.byazt.o.re reVar;
        ax.st("NativeVideoController", "resumeVideo:  mIsSurfaceValid = ", Boolean.valueOf(this.m));
        lg lgVar = this.k;
        if (lgVar != null) {
            if (lgVar.isPaused() && !a()) {
                if (this.m || (((reVar = this.i) != null && reVar.isAudio()) || com.byazt.agh.st.ix(this.re))) {
                    y();
                } else {
                    ix(this.dw);
                }
                ax.st("NativeVideoController", "resumeVideo: isPaused = true , mIsSurfaceValid = ", Boolean.valueOf(this.m));
            } else if (a()) {
                this.mi = dm.iy().px();
                dm.iy().st(-1L);
                this.k.seekTo(this.mi);
                this.k.play();
            } else {
                this.k.start(false, this.mi, this.iy);
            }
        }
        if (this.jf.st(2)) {
            iy.st stVar = new iy.st();
            stVar.st(v());
            stVar.l(ax());
            stVar.ix(sl());
            ix(f(), stVar);
        }
    }

    private boolean jz() {
        return this.sp > 0 && uh.l(this.re);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean k(int i, int i2) {
        boolean z = i == -1010 || i == -1007 || i == -1004 || i == -110 || i == 100 || i == 200 || i == 60008;
        if (i2 == 1 || i2 == 700 || i2 == 800) {
            return true;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean nh() {
        return TextUtils.equals(this.y, "splash_ad") || TextUtils.equals(this.y, "cache_splash_ad");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oj() {
        re reVar;
        this.sp++;
        if (qj() && (reVar = this.eb) != null) {
            reVar.ix();
            l.st stVar = this.wy;
            if (stVar != null) {
                stVar.st(this.ab, com.byazt.b.st.st(this.mi, this.e));
            }
            this.ab = System.currentTimeMillis() - this.z;
            this.eb.eb(true);
            boolean st2 = com.byazt.sqp.st.st(this.re);
            int sp = this.re.sp();
            boolean z = sp <= 0;
            boolean z2 = !z && this.sp >= sp;
            boolean l = uh.l(this.re);
            if (!l || z2 || st2) {
                this.eb.st(this.re, this.lg, true);
            }
            if (!this.jf.st(64) || jz() || b()) {
                this.jf.l(64);
                long j = this.e;
                ix(j, j);
                long j2 = this.e;
                this.mi = j2;
                this.dm = j2;
                iy.st stVar2 = new iy.st();
                stVar2.st(v());
                stVar2.l(ax());
                stVar2.ix(sl());
                stVar2.re(t());
                com.byazt.qv.k.k(this.eb, stVar2);
            }
            if (!this.sl && this.g) {
                eb(this.eb, null);
            }
            this.q = true;
            if (st2) {
                return;
            }
            if (l && (z || this.sp < sp)) {
                c();
                return;
            }
            boolean z3 = ax() / 1000 < 10;
            if (v.st(this.re) && z3 && this.sp < 2) {
                c();
            }
        }
    }

    private void px() {
        if (qj()) {
            lg(!this.g);
            if (this.lg.get() instanceof Activity) {
                re reVar = this.eb;
                if (reVar != null) {
                    reVar.ix(this.qj);
                    this.eb.l(false);
                }
                eb(1);
                WeakReference<l.ix> weakReference = this.by;
                l.ix ixVar = weakReference != null ? weakReference.get() : null;
                if (ixVar != null) {
                    ixVar.st(this.g);
                }
            }
        }
    }

    private boolean rt() {
        lg kVar;
        zw zwVar = this.re;
        if (com.byazt.agh.st.ix(zwVar)) {
            com.byazt.u.ix p = p();
            if (p == null) {
                if (this.s != null) {
                    StringBuilder sb = new StringBuilder("创建lottie播放器时，iRenderView为null, mediaLayout is null: ");
                    sb.append(this.eb == null);
                    this.s.onError(null, new com.byazt.o.l(60008, 10005, sb.toString()));
                }
                ax.k("tag_video_play", "[video] invoke NativeVideoController#playVideo error: iRenderView为null");
                return false;
            }
            int v = uh.v(this.re);
            this.c = st("ad");
            this.k = new com.byazt.zf.st(p, com.byazt.agh.st.lg(zwVar), new com.byazt.h.k(String.valueOf(v), this.c), ez.f(zwVar), st("assist"));
        } else if (com.byazt.agh.st.l(zwVar)) {
            com.byazt.u.ix p2 = p();
            if (p2 == null) {
                if (this.s != null) {
                    StringBuilder sb2 = new StringBuilder("创建Upie播放器时，iRenderView为null, mediaLayout is null: ");
                    sb2.append(this.eb == null);
                    this.s.onError(null, new com.byazt.o.l(60008, 10005, sb2.toString()));
                }
                ax.k("tag_video_play", "[video] invoke NativeVideoController#playVideo error: iRenderView为null");
                return false;
            }
            int v2 = uh.v(this.re);
            if (z.eb() && this.i.getPlayerType() == 1) {
                kVar = com.byazt.hi.ix.st().createTTVideoPlayer(jf.getContext(), String.valueOf(v2));
            } else {
                this.c = st("ad");
                kVar = new com.byazt.h.k(String.valueOf(v2), this.c);
            }
            this.k = new com.byazt.zf.ix(kVar, com.byazt.agh.st.lg(zwVar), st("assist"), p2);
        } else {
            int v3 = uh.v(this.re);
            if (com.byazt.sqp.st.st(this.re)) {
                this.k = com.byazt.hi.ix.st().createTTLiveVideoPlayer(jf.getContext(), gi(), (long) ez.mi(this.re), jf.ix().el(), null);
            } else if (z.eb() && this.i.getPlayerType() == 1) {
                this.k = com.byazt.hi.ix.st().createTTVideoPlayer(jf.getContext(), String.valueOf(v3));
            } else {
                this.c = st("ad");
                this.k = new com.byazt.h.k(String.valueOf(v3), this.c);
            }
        }
        return true;
    }

    private boolean s() {
        oy oa;
        if (!nh()) {
            return false;
        }
        zw zwVar = this.re;
        return zwVar == null || (oa = zwVar.oa()) == null || oa.st() != 0;
    }

    private boolean sp() {
        zw zwVar = this.re;
        return zwVar != null && zwVar.o() == 1 && "draw_ad".equals(this.y) && this.qj != null;
    }

    public void c() {
        if (e.l(jf.getContext()) == 0) {
            return;
        }
        re reVar = this.eb;
        if (reVar != null) {
            reVar.st();
        }
        l(false);
        if (this.k != null) {
            this.jf.st();
            yq();
            this.k.restart();
            an();
        }
    }

    @Override // com.byazt.r.l
    public void dm() {
        re reVar = this.eb;
        if (reVar != null) {
            reVar.st();
        }
        re reVar2 = this.eb;
        if (reVar2 != null) {
            reVar2.x();
        }
        ja();
    }

    @Override // com.byazt.r.l
    public int ek() {
        return com.byazt.b.st.st(this.dm, this.e);
    }

    public void gu() {
        if (this.d) {
            this.d = false;
            try {
                gi.st(this.au);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.byazt.r.l
    public boolean i() {
        return this.b;
    }

    @Override // com.byazt.r.l
    public boolean jf() {
        return this.uh;
    }

    @Override // com.byazt.r.l
    public void lg() {
        st(true, 3);
    }

    @Override // com.byazt.r.l
    public void m() {
        ix(ax() == 0 ? -2 : -1);
        lg lgVar = this.k;
        if (lgVar != null) {
            lgVar.release();
            this.k = null;
        }
        zw zwVar = this.re;
        int sp = zwVar == null ? 2 : zwVar.sp();
        boolean z = sp > 0 && this.sp == sp;
        if (!uh.l(this.re) || z) {
            try {
                this.eb.st(this.re, this.lg, true);
            } catch (Exception e) {
                ax.k("NativeVideoController", e.getMessage());
            }
        }
        ab abVar = this.st;
        if (abVar != null) {
            abVar.removeCallbacksAndMessages(null);
        }
        List<Runnable> list = this.v;
        if (list != null) {
            list.clear();
        }
        gu();
    }

    @Override // com.byazt.r.l
    public void mi() {
        lg lgVar = this.k;
        if (lgVar != null) {
            lgVar.pause();
        }
    }

    public com.byazt.u.ix p() {
        re reVar;
        WeakReference<Context> weakReference = this.lg;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        if ((this.lg.get().getResources().getConfiguration().orientation == 1 || com.byazt.agh.st.st(this.re)) && (reVar = this.eb) != null) {
            return reVar.iy();
        }
        return null;
    }

    @Override // com.byazt.r.l
    public void re() {
        lg lgVar = this.k;
        if (lgVar != null) {
            lgVar.pause();
        }
        if ((!this.jf.st(64) || jz()) && this.jf.st(2)) {
            iy.st stVar = new iy.st();
            stVar.st(v());
            stVar.l(ax());
            stVar.ix(sl());
            st(this.eb, stVar);
        }
    }

    @Override // com.byazt.swv.st, com.byazt.r.l
    public long sl() {
        if (iy() == null) {
            return 0L;
        }
        return iy().getTotalBufferTime();
    }

    @Override // com.byazt.r.l
    public int t() {
        if (iy() == null) {
            return 0;
        }
        return iy().getBufferCount();
    }

    public boolean tp() {
        lg lgVar = this.k;
        return lgVar != null && lgVar.isPlaying();
    }

    @Override // com.byazt.swv.st
    public Map<String, Object> uh() {
        return this.nh;
    }

    public boolean x() {
        lg lgVar = this.k;
        return lgVar == null || lgVar.isCompleted();
    }

    @Override // com.byazt.swv.st
    public void yq() {
        if (this.lg == null) {
            return;
        }
        this.x = com.byazt.qv.k.st();
        com.byazt.o.ix ixVar = this.c;
        if (ixVar != null) {
            ixVar.ix(this.x);
        }
        this.jf.l(1);
        com.byazt.qv.k.st(this.re, this.eb, this.i, this.uh, this.x);
    }

    public void zw() {
        if (this.d || !this.f3807a) {
            return;
        }
        this.d = true;
        gi.st(this.au, jf.getContext().getApplicationContext());
    }

    private void l(com.byazt.o.re reVar) {
        if (reVar == null) {
            ix("model is null");
            return;
        }
        if (this.k != null) {
            zw zwVar = this.re;
            if (zwVar != null) {
                reVar.setCodeId(String.valueOf(uh.sl(zwVar)));
            }
            reVar.setScene(0);
            this.k.setDataSource(reVar);
        }
        this.z = System.currentTimeMillis();
        if (!TextUtils.isEmpty(reVar.getUrl())) {
            re reVar2 = this.eb;
            if (reVar2 != null) {
                reVar2.eb(8);
                this.eb.eb(0);
            }
            boolean l = uh.l(this.re);
            re reVar3 = this.eb;
            boolean ix = reVar3 != null ? vr.ix(reVar3.st, 50, 9) : true;
            Runnable runnable = new Runnable() { // from class: com.byazt.sq.k.3
                @Override // java.lang.Runnable
                public void run() {
                    k.this.jf.st();
                    k.this.yq();
                    k.this.z = System.currentTimeMillis();
                    if (k.this.eb != null) {
                        k.this.eb.k(0);
                    }
                    k.this.k.start(true, k.this.mi, k.this.iy);
                }
            };
            if (l && !ix) {
                ix(runnable);
                dm(true);
                WeakReference<st> weakReference = this.gu;
                if (weakReference != null && weakReference.get() != null) {
                    this.gu.get().lg();
                }
            } else {
                st(runnable);
            }
        } else {
            ix("url is null");
        }
        if (this.sl) {
            zw();
        }
    }

    public void eb(int i) {
        if (qj()) {
            boolean z = i == 0 || i == 8;
            Context context = this.lg.get();
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                try {
                    activity.setRequestedOrientation(i);
                } catch (Throwable unused) {
                }
                if (!z) {
                    activity.getWindow().setFlags(1024, 1024);
                } else {
                    activity.getWindow().clearFlags(1024);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean mi(int i) {
        zw zwVar;
        int l = e.l(jf.getContext());
        if (l == 0) {
            re();
            this.ek = true;
            re reVar = this.eb;
            if (reVar != null) {
                reVar.st(this.re, this.lg, false);
            }
        }
        if (l != 4 && l != 0) {
            re reVar2 = this.eb;
            if (reVar2 != null) {
                reVar2.st();
            }
            re();
            this.ek = true;
            this.j = false;
            re reVar3 = this.eb;
            if (reVar3 != null && (zwVar = this.re) != null) {
                return reVar3.st(i, ez.ek(zwVar), this.ut);
            }
        } else if (l == 4) {
            this.ek = false;
            re reVar4 = this.eb;
            if (reVar4 != null) {
                reVar4.g();
            }
        }
        return true;
    }

    public void ix(zw zwVar) {
        this.re = zwVar;
    }

    public void k(int i) {
        this.an = i;
    }

    private View ix(Context context) {
        Resources resources = context.getResources();
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setId(2114387714);
        relativeLayout.setBackgroundColor(-16777216);
        RelativeLayout relativeLayout2 = new RelativeLayout(context);
        ViewGroup.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        relativeLayout2.setId(2114387900);
        relativeLayout2.setBackgroundColor(0);
        relativeLayout2.setGravity(17);
        relativeLayout2.setLayoutParams(layoutParams);
        relativeLayout.addView(relativeLayout2);
        ImageView imageView = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        imageView.setId(2114387651);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setLayoutParams(layoutParams2);
        relativeLayout2.addView(imageView);
        TTProgressBar tTProgressBar = new TTProgressBar(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 60.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 60.0f, resources.getDisplayMetrics()));
        tTProgressBar.setId(2114387631);
        layoutParams3.addRule(13, -1);
        tTProgressBar.setLayoutParams(layoutParams3);
        tTProgressBar.setIndeterminateDrawable(i.l(context, "tt_video_loading_progress_bar"));
        relativeLayout2.addView(tTProgressBar);
        View ix = new com.byazt.sts.k().ix(context);
        ix.setId(2114387688);
        ix.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        relativeLayout.addView(ix);
        ImageView imageView2 = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        imageView2.setId(2114387626);
        layoutParams4.addRule(13, -1);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        i.st(context, "tt_play_movebar_textpage", imageView2);
        imageView2.setVisibility(8);
        imageView2.setLayoutParams(layoutParams4);
        relativeLayout.addView(imageView2);
        TTProgressBar tTProgressBar2 = new TTProgressBar(context, null, i.mi(context, "tt_Widget_ProgressBar_Horizontal"));
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 1.5f, resources.getDisplayMetrics()));
        tTProgressBar2.setMax(100);
        tTProgressBar2.setId(2114387653);
        tTProgressBar2.setBackgroundColor(0);
        tTProgressBar2.setIndeterminateDrawable(null);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#A5FFFFFF"));
        float l = tp.l(context, 1.0f);
        gradientDrawable.setCornerRadius(l);
        int l2 = tp.l(context, 2.0f);
        gradientDrawable.setSize(-1, l2);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(Color.parseColor("#FFFFFFFF"));
        gradientDrawable2.setCornerRadius(l);
        gradientDrawable2.setSize(-1, l2);
        ClipDrawable clipDrawable = new ClipDrawable(gradientDrawable2, 3, 1);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setColor(Color.parseColor("#FFF85959"));
        gradientDrawable3.setCornerRadius(l);
        gradientDrawable3.setSize(-1, l2);
        tTProgressBar2.setProgressDrawable(new LayerDrawable(new Drawable[]{gradientDrawable, clipDrawable, new ClipDrawable(gradientDrawable3, 3, 1)}));
        tTProgressBar2.setVisibility(8);
        layoutParams5.addRule(12, -1);
        tTProgressBar2.setLayoutParams(layoutParams5);
        relativeLayout.addView(tTProgressBar2);
        View tTViewStub = new TTViewStub(context, new com.byazt.sts.re());
        ViewGroup.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, -1);
        tTViewStub.setId(2114387744);
        tTViewStub.setLayoutParams(layoutParams6);
        relativeLayout.addView(tTViewStub);
        View tTViewStub2 = new TTViewStub(context, new com.byazt.sts.ix());
        ViewGroup.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, -1);
        tTViewStub2.setId(2114387666);
        tTViewStub2.setLayoutParams(layoutParams7);
        relativeLayout.addView(tTViewStub2);
        View tTViewStub3 = new TTViewStub(context, new com.byazt.sts.mi());
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams8.addRule(13, -1);
        tTViewStub3.setId(2114387828);
        tTViewStub3.setLayoutParams(layoutParams8);
        relativeLayout.addView(tTViewStub3);
        return relativeLayout;
    }

    @Override // com.byazt.r.st
    public void k(com.byazt.r.ix ixVar, View view) {
        if (this.g) {
            lg(false);
            re reVar = this.eb;
            if (reVar != null) {
                reVar.ix(this.qj);
            }
            eb(1);
            return;
        }
        st(1);
        st(true, 3);
    }

    @Override // com.byazt.r.st
    public void eb(com.byazt.r.ix ixVar, View view) {
        st(ixVar, view, false);
    }

    public void re(boolean z) {
        re reVar = this.eb;
        if (reVar != null) {
            reVar.st();
        }
        re reVar2 = this.eb;
        if (reVar2 != null && z) {
            reVar2.x();
        }
        ja();
    }

    public void st(com.byazt.ai.st stVar) {
        re reVar = this.eb;
        if (reVar != null) {
            reVar.st(stVar);
        }
    }

    @Override // com.byazt.r.l
    public void eb(boolean z) {
        this.f3807a = z;
    }

    @Override // com.byazt.r.l
    public void k(boolean z) {
        this.uh = z;
    }

    public void st(final NativeVideoTsView.st stVar) {
        re reVar;
        if (!this.sl || (reVar = this.eb) == null) {
            return;
        }
        reVar.st(new NativeVideoTsView.st() { // from class: com.byazt.sq.k.2
            @Override // com.byazt.sq.NativeVideoTsView.st
            public void st(View view, int i) {
                NativeVideoTsView.st stVar2 = stVar;
                if (stVar2 != null) {
                    stVar2.st(view, i);
                }
            }
        });
    }

    public void st(t tVar) {
        re reVar;
        if (!this.sl || (reVar = this.eb) == null) {
            return;
        }
        reVar.st(tVar);
    }

    private boolean re(int i) {
        re reVar = this.eb;
        return reVar != null && reVar.l(i);
    }

    public void st(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return;
        }
        this.rt = i;
        this.oj = i2;
    }

    @SuppressLint({"InflateParams"})
    private void st(Context context) {
        EnumSet<ix.st> noneOf = EnumSet.noneOf(ix.st.class);
        noneOf.add(ix.st.hideCloseBtn);
        noneOf.add(ix.st.hideBackBtn);
        try {
            re st2 = st(context, noneOf);
            this.eb = st2;
            if (st2 != null) {
                st2.st((com.byazt.r.st) this);
                this.eb.st((st.InterfaceC0307st) this);
            }
        } catch (Throwable th) {
            ax.k("NativeVideoController", th.getMessage());
        }
    }

    public re st(Context context, EnumSet<ix.st> enumSet) {
        View layoutVideoDetail;
        if (this.sl) {
            layoutVideoDetail = ix(context);
        } else {
            layoutVideoDetail = new LayoutVideoDetail(context);
        }
        View view = layoutVideoDetail;
        if (view == null) {
            return null;
        }
        if (this.sl) {
            return new re(context, view, true, enumSet, this.re, this, ut(), null);
        }
        return new eb(context, view, true, enumSet, this.re, this, false);
    }

    private boolean l(int i, int i2) {
        return i < i2 && sp();
    }

    @Override // com.byazt.r.st
    public void l(com.byazt.r.ix ixVar, View view) {
        re reVar = this.eb;
        if (reVar != null) {
            reVar.lg();
        }
        st(1);
        st(true, 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(Context context, int i) {
        ix(context, i);
        if (i == 4) {
            this.ek = false;
        }
    }

    @Override // com.byazt.r.l
    public void st(l.k kVar) {
        this.zw = new WeakReference<>(kVar);
    }

    @Override // com.byazt.r.l
    public boolean st(com.byazt.o.re reVar) {
        reVar.getUrl();
        if (TextUtils.isEmpty(reVar.getUrl())) {
            ix("url is null");
            ax.k("tag_video_play", "[video] play video stop , because no video info");
            return false;
        }
        this.i = reVar;
        this.iy = reVar.isQuiet();
        this.mi = reVar.getCurrent();
        if (reVar.getCurrent() > 0) {
            long current = reVar.getCurrent();
            this.mi = current;
            long j = this.dm;
            if (j > current) {
                current = j;
            }
            this.dm = current;
        }
        re reVar2 = this.eb;
        if (reVar2 != null) {
            reVar2.st();
            if (this.sp == 0) {
                this.eb.mi();
            }
            this.eb.l(reVar.getWidth(), reVar.getHeight());
            this.eb.l(this.qj);
            this.eb.st(reVar.getWidth(), reVar.getHeight());
        }
        try {
            if (this.k == null) {
                if (!rt()) {
                    ix("create video error");
                    return false;
                }
                this.k.addIVideoPlayerCallback(this.s);
            }
            dw();
            this.ab = 0L;
            l(reVar);
            return true;
        } catch (Throwable th) {
            ix(th.getMessage());
            ax.k("tag_video_play", "[video] invoke NativeVideoController#playVideo cause exception :" + th.toString());
            return false;
        }
    }

    public k(Context context, ViewGroup viewGroup, zw zwVar, String str, boolean z, boolean z2) {
        this.y = "embeded_ad";
        this.vr = false;
        this.ut = true;
        this.rt = 0;
        this.oj = 0;
        this.ds = 1;
        this.ds = e.l(context);
        try {
            this.rt = viewGroup.getWidth();
            this.oj = viewGroup.getHeight();
        } catch (Throwable unused) {
        }
        this.qj = viewGroup;
        this.y = str;
        this.lg = new WeakReference<>(context);
        this.re = zwVar;
        st(context);
        this.mp = true;
        this.vr = z;
        this.ut = z2;
    }

    @Override // com.byazt.r.l
    public void st(l.ix ixVar) {
        this.by = new WeakReference<>(ixVar);
    }

    @Override // com.byazt.r.l
    public void st(l.st stVar) {
        this.wy = stVar;
    }

    @Override // com.byazt.r.l
    public void st(Map<String, Object> map) {
        lg lgVar = this.k;
        if (lgVar != null) {
            lgVar.pause();
        }
        if ((!this.jf.st(64) || jz()) && this.jf.st(2)) {
            iy.st stVar = new iy.st();
            stVar.st(v());
            stVar.l(ax());
            stVar.ix(sl());
            if (map != null) {
                stVar.st(map);
            }
            st(this.eb, stVar);
        }
    }

    @Override // com.byazt.r.l
    public void st(long j) {
        this.mi = j;
        long j2 = this.dm;
        if (j2 > j) {
            j = j2;
        }
        this.dm = j;
        re reVar = this.eb;
        if (reVar != null) {
            reVar.st();
        }
        lg lgVar = this.k;
        if (lgVar != null) {
            lgVar.start(true, this.mi, this.iy);
        }
    }

    @Override // com.byazt.r.l
    public void st(boolean z, int i) {
        if (this.sl) {
            st(1);
        }
        long ax = ax();
        if ((!this.jf.st(64) || jz()) && this.jf.st(1) && ax > 0) {
            if (z) {
                iy.st stVar = new iy.st();
                stVar.st(v());
                stVar.l(ax);
                stVar.ix(sl());
                stVar.eb(i);
                stVar.re(t());
                this.jf.l(32);
                com.byazt.qv.k.st(this.eb, stVar, this.nh, !this.jf.st(2) ? 1 : 0);
            } else {
                iy.st stVar2 = new iy.st();
                stVar2.st(v());
                stVar2.l(ax);
                stVar2.ix(sl());
                st(this.eb, stVar2);
            }
        }
        m();
    }

    @Override // com.byazt.r.l
    public void ix(Map<String, Object> map) {
        this.nh = map;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0089 A[Catch: all -> 0x00ec, TryCatch #0 {all -> 0x00ec, blocks: (B:2:0x0000, B:4:0x0004, B:6:0x000a, B:8:0x0010, B:10:0x0014, B:16:0x0020, B:17:0x002a, B:31:0x007c, B:34:0x0083, B:36:0x0089, B:38:0x008d, B:40:0x009f, B:41:0x00b8, B:43:0x00be, B:45:0x00c6, B:47:0x00d3, B:48:0x00da, B:50:0x00a5, B:52:0x00a9, B:53:0x00af, B:55:0x00b3, B:60:0x004d, B:61:0x005e, B:63:0x0064, B:68:0x00e2, B:70:0x00e6, B:71:0x00e9), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008d A[Catch: all -> 0x00ec, TryCatch #0 {all -> 0x00ec, blocks: (B:2:0x0000, B:4:0x0004, B:6:0x000a, B:8:0x0010, B:10:0x0014, B:16:0x0020, B:17:0x002a, B:31:0x007c, B:34:0x0083, B:36:0x0089, B:38:0x008d, B:40:0x009f, B:41:0x00b8, B:43:0x00be, B:45:0x00c6, B:47:0x00d3, B:48:0x00da, B:50:0x00a5, B:52:0x00a9, B:53:0x00af, B:55:0x00b3, B:60:0x004d, B:61:0x005e, B:63:0x0064, B:68:0x00e2, B:70:0x00e6, B:71:0x00e9), top: B:1:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void ix(int r9, int r10) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.sq.k.ix(int, int):void");
    }

    private void st(float f, float f2, float f3, float f4) {
        boolean z;
        if (jf.ix().v()) {
            WeakReference<st> weakReference = this.gu;
            View view = null;
            st stVar = weakReference != null ? weakReference.get() : null;
            if (stVar instanceof NativeVideoTsView) {
                NativeVideoTsView nativeVideoTsView = (NativeVideoTsView) stVar;
                z = nativeVideoTsView.m();
                Object parent = nativeVideoTsView.getParent();
                if (parent instanceof View) {
                    view = (View) parent;
                }
            } else {
                z = true;
            }
            View view2 = view;
            if (z) {
                com.byazt.vl.ax.st().st(this.re, f, f2, f3, f4, view2);
            }
        }
    }

    private void st(int i, int i2, int i3, int i4) {
        Matrix matrix;
        if (i3 == 0 || i4 == 0) {
            return;
        }
        float f = i3;
        float f2 = i;
        float f3 = f / f2;
        float f4 = i4;
        float f5 = i2;
        float f6 = f4 / f5;
        try {
            Object p = p();
            if (p instanceof TextureView) {
                matrix = ((TextureView) p).getMatrix();
            } else if (p instanceof UpieVideoView) {
                matrix = ((UpieVideoView) p).getMatrix();
            } else {
                matrix = p instanceof SurfaceView ? ((SurfaceView) p).getMatrix() : null;
            }
            float max = Math.max(f3, f6);
            if (matrix == null) {
                matrix = new Matrix();
            } else {
                matrix.reset();
            }
            matrix.preTranslate((i3 - i) / 2, (i4 - i2) / 2);
            matrix.preScale(f2 / f, f5 / f4);
            matrix.postScale(max, max, i3 / 2, i4 / 2);
            if (p instanceof TextureView) {
                ((TextureView) p).setTransform(matrix);
                ((TextureView) p).postInvalidate();
                return;
            }
            if (p instanceof UpieVideoView) {
                LottieAnimationView st2 = st((View) p);
                if (st2 != null) {
                    st2.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    return;
                }
                return;
            }
            if (p instanceof SurfaceView) {
                if (Build.VERSION.SDK_INT >= 29) {
                    ((SurfaceView) p).setAnimationMatrix(matrix);
                }
                ((SurfaceView) p).postInvalidate();
            }
        } catch (Exception unused) {
        }
    }

    private boolean ix(int i, int i2, int i3, int i4) {
        return (i3 > i4 && !l(i, i2)) || i3 <= 0;
    }

    @Override // com.byazt.r.st
    public void ix(com.byazt.r.ix ixVar, int i) {
        re reVar = this.eb;
        if (reVar != null) {
            reVar.re();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(long j, long j2) {
        this.mi = j;
        this.e = j2;
        re reVar = this.eb;
        if (reVar != null) {
            reVar.st(j, j2);
            this.eb.ix(com.byazt.b.st.st(j, j2));
        }
        try {
            l.st stVar = this.wy;
            if (stVar != null) {
                stVar.st(j, j2);
            }
        } catch (Throwable th) {
            ax.l("NativeVideoController", "onProgressUpdate error: ", th);
        }
    }

    private LottieAnimationView st(View view) {
        LottieAnimationView st2;
        if (view instanceof LottieAnimationView) {
            return (LottieAnimationView) view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof LottieAnimationView) {
                return (LottieAnimationView) childAt;
            }
            if ((childAt instanceof ViewGroup) && (st2 = st(childAt)) != null) {
                return st2;
            }
        }
        return null;
    }

    @Override // com.byazt.r.st
    public void ix(com.byazt.r.ix ixVar, View view) {
        ix(ixVar, view, false, false);
    }

    public void ix(com.byazt.r.ix ixVar, View view, boolean z, boolean z2) {
        if (qj()) {
            lg(!this.g);
            if (this.lg.get() instanceof Activity) {
                if (this.g) {
                    eb(z ? 8 : 0);
                    re reVar = this.eb;
                    if (reVar != null) {
                        reVar.st(this.qj);
                        this.eb.l(false);
                    }
                } else {
                    eb(1);
                    re reVar2 = this.eb;
                    if (reVar2 != null) {
                        reVar2.ix(this.qj);
                        this.eb.l(false);
                    }
                }
                WeakReference<l.ix> weakReference = this.by;
                l.ix ixVar2 = weakReference != null ? weakReference.get() : null;
                if (ixVar2 != null) {
                    ixVar2.st(this.g);
                }
            }
        }
    }

    @Override // com.byazt.r.st
    public void st(com.byazt.r.ix ixVar, View view) {
        if (this.k == null || !qj()) {
            return;
        }
        if (this.k.isPlaying()) {
            re();
            re reVar = this.eb;
            if (reVar != null) {
                reVar.ix(true, false);
                this.eb.re();
                return;
            }
            return;
        }
        if (!this.k.isPaused()) {
            re reVar2 = this.eb;
            if (reVar2 != null) {
                reVar2.l(this.qj);
            }
            st(this.mi);
            re reVar3 = this.eb;
            if (reVar3 != null) {
                reVar3.ix(false, false);
                return;
            }
            return;
        }
        re(false);
        re reVar4 = this.eb;
        if (reVar4 != null) {
            reVar4.ix(false, false);
        }
    }

    private void ix(Context context, int i) {
        if (!qj() || context == null || this.ds == i) {
            return;
        }
        this.ds = i;
        if (i != 4 && i != 0) {
            this.j = false;
        }
        if (!this.j && !g() && this.vr) {
            com.byazt.hd.lg.ix().post(new Runnable() { // from class: com.byazt.sq.k.7
                @Override // java.lang.Runnable
                public void run() {
                    k.this.mi(2);
                }
            });
        }
        WeakReference<st> weakReference = this.gu;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.gu.get().st(this.ds);
    }

    @Override // com.byazt.r.st
    public void st(com.byazt.r.ix ixVar, int i) {
        if (this.k == null) {
            return;
        }
        st(this.px, re(i));
    }

    @Override // com.byazt.r.l
    public void ix(com.byazt.o.re reVar) {
        this.i = reVar;
    }

    @Override // com.byazt.r.l
    public void ix() {
        if (this.k != null) {
            l(false);
            this.k.restart();
        }
    }

    @Override // com.byazt.r.st
    public void st(com.byazt.r.ix ixVar, int i, boolean z) {
        if (qj()) {
            long j = (long) (((i * r0) * 1.0f) / 100.0f);
            if (this.e > 0) {
                this.px = (int) j;
            } else {
                this.px = 0L;
            }
            re reVar = this.eb;
            if (reVar != null) {
                reVar.st(this.px);
            }
        }
    }

    @Override // com.byazt.r.st
    public void st(com.byazt.r.ix ixVar, View view, boolean z, boolean z2) {
        if (this.sl) {
            re();
        }
        if (this.eb == null) {
            return;
        }
        if (z && !this.sl && !x()) {
            this.eb.ix(!tp(), false);
            this.eb.st(z2, true, false);
        }
        lg lgVar = this.k;
        if (lgVar != null && lgVar.isPlaying()) {
            this.eb.re();
            this.eb.eb();
        } else {
            this.eb.re();
        }
    }

    public void st(com.byazt.r.ix ixVar, View view, boolean z) {
        px();
    }

    @Override // com.byazt.r.st
    public void st() {
        if (e.l(jf.getContext()) == 0) {
            return;
        }
        this.tp = true;
        if (this.k == null) {
            m();
            au();
        } else {
            m();
        }
    }

    private void st(long j, boolean z) {
        if (this.k == null) {
            return;
        }
        if (z) {
            ds();
        }
        this.k.seekTo(j);
    }

    @Override // com.byazt.sq.ix
    public void st(ek.st stVar, String str) {
        int i = AnonymousClass9.st[stVar.ordinal()];
        if (i == 1) {
            re();
            return;
        }
        if (i == 2) {
            st(true, 3);
        } else {
            if (i != 3) {
                return;
            }
            dm();
            this.ek = false;
            this.j = true;
        }
    }

    public void st(Context context, int i) {
        ix(context, i);
        if (i == 4) {
            this.ek = false;
            com.byazt.hd.lg.ix().post(new Runnable() { // from class: com.byazt.sq.k.8
                @Override // java.lang.Runnable
                public void run() {
                    k.this.dm();
                }
            });
        }
    }

    public void st(st stVar) {
        this.gu = new WeakReference<>(stVar);
    }

    @Override // com.byazt.r.l
    public void st(int i) {
        if (com.byazt.sqp.st.st(this.re)) {
            if (this.ja <= 0) {
                this.ja = System.currentTimeMillis();
            }
            long currentTimeMillis = System.currentTimeMillis() - this.ja;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("close_reason", Integer.valueOf(i));
                jSONObject.putOpt("buffer_count", Integer.valueOf(t()));
                jSONObject.putOpt("buffer_time", Long.valueOf(sl()));
            } catch (Exception e) {
                ax.st(e);
            }
            if (!this.jf.st(512)) {
                this.jf.l(512);
                if (this.y.equals("embeded_ad")) {
                    com.byazt.zc.k.st(this.re, "embeded_ad", currentTimeMillis, jSONObject, com.byazt.qv.k.st(this.eb));
                } else if (this.y.equals("draw_ad")) {
                    com.byazt.zc.k.st(this.re, "draw_ad", currentTimeMillis, jSONObject, com.byazt.qv.k.st(this.eb));
                }
            }
            if (com.byazt.sqp.st.st(this.re)) {
                if (com.byazt.qd.ix.st().st(this.re)) {
                    com.byazt.qd.ix.st().st(LiveMetrics.EVENT_LIVESDK_LIVE_WINDOW_DURATION_V2, this.re, currentTimeMillis);
                } else {
                    com.byazt.sqp.st.st(LiveMetrics.EVENT_LIVESDK_LIVE_WINDOW_DURATION_V2, this.re, currentTimeMillis);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(int i, String str) {
        if (com.byazt.sqp.st.st(this.re)) {
            if (this.y.equals("embeded_ad")) {
                com.byazt.zc.k.st(this.re, "embeded_ad", i, str, com.byazt.qv.k.st(this.eb));
            } else if (this.y.equals("draw_ad")) {
                com.byazt.zc.k.st(this.re, "draw_ad", i, str, com.byazt.qv.k.st(this.eb));
            }
        }
    }
}
