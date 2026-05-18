package com.byazt.jx;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.byazt.ax.ek;
import com.byazt.h.k;
import com.byazt.hd.ax;
import com.byazt.hd.e;
import com.byazt.hd.gi;
import com.byazt.hv.dm;
import com.byazt.hv.jf;
import com.byazt.hv.z;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.nf.v;
import com.byazt.pw.BaseConstants;
import com.byazt.r.ix;
import com.byazt.r.l;
import com.byazt.sq.re;
import com.byazt.sts.LayoutVideoPlayLayoutForLive;
import com.byazt.tmb.a;
import com.byazt.tmb.ez;
import com.byazt.tmb.q;
import com.byazt.tmb.zw;
import com.byazt.us.eb;
import com.byazt.us.lg;
import com.byazt.us.mi;
import com.byazt.zc.st;
import com.byazt.zf.UpieVideoView;
import com.bytedance.android.metrics.LiveMetrics;
import java.lang.ref.WeakReference;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 989, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st extends com.byazt.swv.st {

    /* renamed from: a, reason: collision with root package name */
    public long f3795a;
    public long gi;
    public final String ja;
    public int nh;
    public final int oj;
    public int px;
    public ViewGroup qj;
    public WeakReference<l.ix> rt;
    public int s;
    public long sp;
    public l.st uh;
    public com.byazt.rv.st y;
    public InterfaceC0200st zw;
    public long z = 0;
    public boolean ab = false;
    public boolean wy = false;
    public Map<String, Object> mp = null;
    public final AtomicInteger ut = new AtomicInteger(0);
    public final AtomicInteger by = new AtomicInteger(0);
    public long j = 0;
    public long yq = 0;
    public final Runnable tp = new Runnable() { // from class: com.byazt.jx.st.1
        @Override // java.lang.Runnable
        public void run() {
            if (st.this.uh != null) {
                st.this.uh.st();
            }
            if (st.this.zw != null) {
                st.this.zw.ix();
            }
        }
    };
    public boolean gu = false;
    public boolean jz = false;
    public boolean b = true;
    public boolean an = false;
    public lg.st vr = new lg.st() { // from class: com.byazt.jx.st.2
        @Override // com.byazt.us.lg.st
        public void onBufferEnd(lg lgVar, int i) {
            ax.st("BaseVideoController", "IVideoPlayerCallback onBufferEnd: ");
            st.this.st.post(new Runnable() { // from class: com.byazt.jx.st.2.7
                @Override // java.lang.Runnable
                public void run() {
                    if (st.this.eb != null) {
                        st.this.eb(0);
                        st.this.eb.ix();
                        st.this.st.removeCallbacks(st.this.tp);
                        st.this.jz = false;
                    }
                }
            });
        }

        @Override // com.byazt.us.lg.st
        public void onBufferStart(lg lgVar, int i, int i2, int i3) {
            ax.st("BaseVideoController", "IVideoPlayerCallback onBufferStart: ");
            st.this.st.post(new Runnable() { // from class: com.byazt.jx.st.2.6
                @Override // java.lang.Runnable
                public void run() {
                    if (st.this.eb != null) {
                        st.this.eb(8);
                        st.this.eb.p();
                        st.this.gu();
                        st.this.jz = true;
                    }
                }
            });
        }

        @Override // com.byazt.us.lg.st
        public void onBufferingUpdate(lg lgVar, int i) {
            ax.st("BaseVideoController", "IVideoPlayerCallback onBufferingUpdate: ");
        }

        @Override // com.byazt.us.lg.st
        public void onCompletion(lg lgVar) {
            ax.st("BaseVideoController", "IVideoPlayerCallback onCompletion: ");
            st.this.st.post(new Runnable() { // from class: com.byazt.jx.st.2.1
                @Override // java.lang.Runnable
                public void run() {
                    st.this.re(false);
                }
            });
            st.this.st(4);
            st.this.ix(4);
        }

        @Override // com.byazt.us.lg.st
        public void onError(final lg lgVar, final eb ebVar) {
            if (ebVar == null) {
                return;
            }
            ax.st("BaseVideoController", "IVideoPlayerCallback video_pip_big_error onError: code:" + ebVar.getCode() + " msg:" + ebVar.getMsg());
            st.this.st.post(new Runnable() { // from class: com.byazt.jx.st.2.4
                @Override // java.lang.Runnable
                public void run() {
                    lg lgVar2;
                    lg lgVar3;
                    int st;
                    int code = ebVar.getCode();
                    if (code == 308 && (lgVar2 = st.this.k) != null && lgVar2 != (lgVar3 = lgVar) && (lgVar3 instanceof k) && ((st = ((k) lgVar3).st()) == 200 || st == 203)) {
                        ax.k("BaseVideoController", "ignore errorCode:" + code + " state:" + st);
                        return;
                    }
                    st.this.st(code, ebVar.getExtraCode(), ebVar.getMsg(), (JSONArray) null);
                    st.this.st.removeCallbacks(st.this.tp);
                    if (st.this.eb != null) {
                        st.this.eb(0);
                        st.this.eb.ix();
                    }
                    if (st.this.uh != null) {
                        st.this.uh.ix(st.this.yq, com.byazt.b.st.st(st.this.mi, st.this.gi));
                    }
                    if (st.this.zw != null) {
                        st.this.zw.st(code, ebVar.getMsg());
                    }
                }
            });
            st.this.st(ebVar.getCode(), ebVar.getMsg());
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
            com.byazt.zc.k.st((Context) st.this.lg.get(), st.this.re, st.this.ja, "pangle_live_sdk_monitor", jSONObject);
        }

        @Override // com.byazt.us.lg.st
        public void onPause(lg lgVar) {
        }

        @Override // com.byazt.us.lg.st
        public void onPlayPositionUpdate(final lg lgVar, final long j, final long j2) {
            if (Math.abs(j - st.this.mi) < 50) {
                return;
            }
            ax.st("BaseVideoController", "IVideoPlayerCallback onPlayPositionUpdate: current = ", Long.valueOf(j), "; duration=", Long.valueOf(j2));
            st.this.st.post(new Runnable() { // from class: com.byazt.jx.st.2.8
                @Override // java.lang.Runnable
                public void run() {
                    if (st.this.p != null) {
                        st.this.p.st(j, j2);
                    }
                    st.this.ix(j, j2);
                    st.this.st(j, j2);
                    if (st.this.re.rr() <= 0 || j2 <= st.this.re.rr() * 1000 || j < st.this.re.rr() * 1000 || st.this.ax) {
                        return;
                    }
                    st.this.ax = true;
                    lgVar.stop();
                    st.this.re(false);
                }
            });
        }

        @Override // com.byazt.us.lg.st
        public void onPrepared(lg lgVar) {
            ax.st("BaseVideoController", "IVideoPlayerCallback onPrepared: ");
            if (com.byazt.sqp.st.st(st.this.re)) {
                st.this.re.ix(lgVar.getCodec());
            }
            st.this.st.post(new Runnable() { // from class: com.byazt.jx.st.2.3
                @Override // java.lang.Runnable
                public void run() {
                    st.this.st.removeCallbacks(st.this.tp);
                    if (st.this.eb != null) {
                        st.this.eb(0);
                        st.this.eb.ix();
                    }
                }
            });
        }

        @Override // com.byazt.us.lg.st
        public void onRelease(lg lgVar) {
            ax.st("BaseVideoController", "IVideoPlayerCallback onRelease: ");
        }

        @Override // com.byazt.us.lg.st
        public void onRenderStart(lg lgVar, long j) {
            ax.st("BaseVideoController", "IVideoPlayerCallback onRenderStart: ");
            st.this.st.post(new Runnable() { // from class: com.byazt.jx.st.2.2
                @Override // java.lang.Runnable
                public void run() {
                    if (st.this.eb != null) {
                        st.this.eb(0);
                        st.this.eb.ix();
                        st.this.st.removeCallbacks(st.this.tp);
                        st.this.jz = false;
                    }
                }
            });
            st.this.st(j, false);
            st.this.f3795a = System.currentTimeMillis();
            st.this.a();
            if (st.this.zw != null) {
                st.this.zw.l();
            }
        }

        @Override // com.byazt.us.lg.st
        public void onResume(lg lgVar) {
        }

        @Override // com.byazt.us.lg.st
        public void onSeekCompletion(lg lgVar, boolean z) {
            ax.st("BaseVideoController", "IVideoPlayerCallback onSeekCompletion: ");
            st.this.st.post(new Runnable() { // from class: com.byazt.jx.st.2.5
                @Override // java.lang.Runnable
                public void run() {
                    st.this.st.removeCallbacks(st.this.tp);
                    if (st.this.eb != null) {
                        st.this.eb(0);
                        st.this.eb.ix();
                    }
                }
            });
        }

        @Override // com.byazt.us.lg.st
        public void onVideoSizeChanged(lg lgVar, int i, int i2) {
            ax.st("BaseVideoController", "IVideoPlayerCallback onVideoSizeChanged: ");
            st.this.nh = i;
            st.this.s = i2;
            st.this.ja();
        }
    };
    public final gi.st au = new gi.st() { // from class: com.byazt.jx.st.3
        @Override // com.byazt.hd.gi.st
        public void st(Context context, Intent intent, boolean z, int i) {
            st.this.st(context, i);
        }
    };
    public boolean ds = false;

    @com.byazt.od.st(st = {0, 1, 989, 514})
    /* renamed from: com.byazt.jx.st$8, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass8 {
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

    /* renamed from: com.byazt.jx.st$st, reason: collision with other inner class name */
    public interface InterfaceC0200st {
        void ix();

        void l();

        void st();

        void st(int i, String str);

        void st(long j, long j2);
    }

    public st(Context context, ViewGroup viewGroup, zw zwVar, com.byazt.rv.st stVar) {
        this.px = 1;
        this.px = e.l(context);
        this.qj = viewGroup;
        this.lg = new WeakReference<>(context);
        this.re = zwVar;
        this.y = stVar;
        st(context);
        this.oj = uh.sl(this.re);
        this.ja = uh.ix(this.re);
    }

    @Override // com.byazt.r.st
    public void eb(com.byazt.r.ix ixVar, View view) {
    }

    @Override // com.byazt.swv.st
    public boolean gi() {
        return true;
    }

    @Override // com.byazt.r.l
    public boolean jf() {
        return false;
    }

    @Override // com.byazt.r.l
    public void k(boolean z) {
    }

    public abstract int p();

    @Override // com.byazt.r.l
    public void st(l.k kVar) {
    }

    public boolean v_() {
        zw zwVar = this.re;
        return zwVar == null || zwVar.po() == 100.0f;
    }

    private void an() {
        if (!this.jf.st(64) || l() || k()) {
            this.jf.l(64);
            long j = this.gi;
            ix(j, j);
            long j2 = this.gi;
            this.mi = j2;
            this.dm = j2;
            by();
        }
    }

    private void nh() {
        InterfaceC0200st interfaceC0200st = this.zw;
        if (interfaceC0200st != null) {
            interfaceC0200st.st();
        }
    }

    private void px() {
        re reVar = this.eb;
        if (reVar != null) {
            reVar.k(0);
            this.eb.st(false, false);
            this.eb.l(false);
            this.eb.eb();
            eb(8);
            this.eb.mi();
        }
    }

    private boolean s() throws Throwable {
        zw zwVar;
        WeakReference<Context> weakReference = this.lg;
        return weakReference == null || weakReference.get() == null || sp() == null || this.k == null || (zwVar = this.re) == null || a.re(zwVar) != null || a.mi(this.re) != null || this.re.n() == 1;
    }

    private com.byazt.u.ix sp() {
        re reVar;
        WeakReference<Context> weakReference = this.lg;
        if (weakReference == null || weakReference.get() == null || (reVar = this.eb) == null) {
            return null;
        }
        return reVar.iy();
    }

    private boolean x() {
        lg kVar;
        zw zwVar = this.re;
        if (com.byazt.agh.st.ix(zwVar)) {
            com.byazt.u.ix sp = sp();
            if (sp == null) {
                if (this.vr != null) {
                    StringBuilder sb = new StringBuilder("创建lottie播放器时，iRenderView为null, mediaLayout is null: ");
                    sb.append(this.eb == null);
                    this.vr.onError(null, new com.byazt.o.l(60008, 10005, sb.toString()));
                }
                ax.k("BaseVideoController", "[video] invoke NativeVideoController#playVideo error: iRenderView为null");
                return false;
            }
            int v = uh.v(this.re);
            this.c = st("ad");
            this.k = new com.byazt.zf.st(sp, com.byazt.agh.st.lg(zwVar), new k(String.valueOf(v), this.c), ez.f(zwVar), st("assist"));
        } else if (com.byazt.agh.st.l(zwVar)) {
            com.byazt.u.ix sp2 = sp();
            if (sp2 == null) {
                if (this.vr != null) {
                    StringBuilder sb2 = new StringBuilder("创建Upie播放器时，iRenderView为null, mediaLayout is null: ");
                    sb2.append(this.eb == null);
                    this.vr.onError(null, new com.byazt.o.l(60008, 10005, sb2.toString()));
                }
                ax.k("BaseVideoController", "[video] invoke NativeVideoController#playVideo error: iRenderView为null");
                return false;
            }
            int v2 = uh.v(this.re);
            if (z.eb() && this.i.getPlayerType() == 1) {
                kVar = com.byazt.hi.ix.st().createTTVideoPlayer(jf.getContext(), String.valueOf(v2));
            } else {
                this.c = st("ad");
                kVar = new k(String.valueOf(v2), this.c);
            }
            this.k = new com.byazt.zf.ix(kVar, com.byazt.agh.st.lg(zwVar), st("assist"), sp2);
        } else {
            int v3 = uh.v(this.re);
            if (com.byazt.sqp.st.st(this.re)) {
                this.k = com.byazt.hi.ix.st().createTTLiveVideoPlayer(jf.getContext(), gi(), (long) ez.mi(this.re), jf.ix().el(), null);
            } else if (z.eb() && this.i.getPlayerType() == 1) {
                this.k = com.byazt.hi.ix.st().createTTVideoPlayer(jf.getContext(), String.valueOf(v3));
            } else {
                this.c = st("ad");
                this.k = new k(String.valueOf(v3), this.c);
            }
        }
        return true;
    }

    public void a() {
        if (com.byazt.sqp.st.st(this.re)) {
            int p = p();
            boolean st = this.jf.st(1024);
            long longValue = this.jf.ix(1).longValue();
            if (st) {
                return;
            }
            this.jf.l(1024);
            if (p == 1) {
                com.byazt.zc.k.st(this.re, "rewarded_video", System.currentTimeMillis() - longValue, com.byazt.qv.k.st(this.eb));
            } else if (p == 2) {
                com.byazt.zc.k.st(this.re, "fullscreen_interstitial_ad", System.currentTimeMillis() - longValue, com.byazt.qv.k.st(this.eb));
            }
        }
    }

    public boolean b() {
        lg lgVar = this.k;
        return lgVar != null && lgVar.isPlaying();
    }

    @Override // com.byazt.r.l
    public void dm() {
        com.byazt.o.re reVar;
        re reVar2 = this.eb;
        if (reVar2 != null) {
            reVar2.st();
            this.eb.g();
            this.eb.x();
        }
        ax.st("BaseVideoController", "resumeVideo:  mIsSurfaceValid = ", Boolean.valueOf(this.m));
        lg lgVar = this.k;
        if (lgVar != null) {
            if (lgVar.isPaused()) {
                if (this.m || (((reVar = this.i) != null && reVar.isAudio()) || com.byazt.agh.st.ix(this.re))) {
                    y();
                } else {
                    ix(this.dw);
                }
                ax.st("BaseVideoController", "resumeVideo: isPaused = true , mIsSurfaceValid = ", Boolean.valueOf(this.m));
            } else {
                this.k.start(false, this.mi, this.iy);
            }
        }
        if (!this.jf.st(64) || l() || k()) {
            if (this.jf.st(2) || v.st(this.re)) {
                j();
            }
        }
    }

    @Override // com.byazt.r.l
    public int ek() {
        return com.byazt.b.st.st(this.dm, this.gi);
    }

    public void gu() {
        int bq;
        int p = p();
        if (p != 2 && p != 1) {
            bq = 5;
            if (p != 5) {
                if (p == 3) {
                    bq = jf.ix().dm(String.valueOf(this.oj));
                }
                this.st.removeCallbacks(this.tp);
                this.st.postDelayed(this.tp, bq);
            }
        }
        bq = jf.ix().bq() * 1000;
        this.st.removeCallbacks(this.tp);
        this.st.postDelayed(this.tp, bq);
    }

    @Override // com.byazt.r.l
    public boolean i() {
        return this.jz;
    }

    public void ja() {
        this.st.post(new Runnable() { // from class: com.byazt.jx.st.7
            @Override // java.lang.Runnable
            public void run() {
                if (q.k(st.this.re) || !st.this.v_()) {
                    st stVar = st.this;
                    stVar.st(stVar.nh, st.this.s);
                    return;
                }
                if (com.byazt.sqp.st.st(st.this.re) && st.this.re.br() == 2 && st.this.v_()) {
                    return;
                }
                if (!st.this.v_()) {
                    st stVar2 = st.this;
                    stVar2.st(stVar2.nh, st.this.s);
                    return;
                }
                if (st.this.re != null && st.this.re.o() == 0) {
                    st stVar3 = st.this;
                    stVar3.k(stVar3.nh, st.this.s);
                } else if (st.this.re == null || st.this.re.o() != 2) {
                    st stVar4 = st.this;
                    stVar4.l(stVar4.nh, st.this.s);
                } else {
                    st stVar5 = st.this;
                    stVar5.ix(stVar5.nh, st.this.s);
                }
            }
        });
    }

    public boolean jz() {
        return this.k.isCompleted();
    }

    @Override // com.byazt.r.l
    public void lg() {
        lg lgVar = this.k;
        if (lgVar != null) {
            lgVar.release();
            this.k = null;
        }
        re reVar = this.eb;
        if (reVar != null) {
            reVar.lg();
        }
        this.st.removeCallbacks(this.tp);
        this.st.removeCallbacksAndMessages(null);
        this.uh = null;
        this.zw = null;
    }

    @Override // com.byazt.r.l
    public void m() {
        ix(-1);
        lg();
    }

    @Override // com.byazt.r.l
    public void mi() {
        lg lgVar = this.k;
        if (lgVar != null) {
            lgVar.pause();
        }
    }

    public boolean oj() {
        return this.an;
    }

    public void re(boolean z) {
        if (qj() && this.eb != null) {
            this.st.removeCallbacks(this.tp);
            eb(0);
            this.eb.ix();
            this.yq = System.currentTimeMillis() - this.j;
            this.eb.eb(true);
            if (uh.dm(this.re)) {
                this.eb.st(this.re, this.lg, true);
            } else {
                this.eb.dw();
            }
            an();
            l.st stVar = this.uh;
            if (stVar != null) {
                stVar.st(this.yq, com.byazt.b.st.st(this.mi, this.gi));
            }
            nh();
            this.q = true;
        }
    }

    public void rt() {
        if (!this.jf.st(64) || l() || k()) {
            if (this.jf.st(2) || v.st(this.re)) {
                j();
            }
        }
    }

    @Override // com.byazt.r.l
    public int t() {
        lg lgVar = this.k;
        if (lgVar == null) {
            return 0;
        }
        return lgVar.getBufferCount();
    }

    public void tp() {
        zw zwVar = this.re;
        if (zwVar != null) {
            new st.C0327st().ix("auto_replay").st(uh.ix(zwVar)).eb(this.re.yj()).k(this.re.oe()).st(new com.byazt.ao.st() { // from class: com.byazt.jx.st.4
                @Override // com.byazt.ao.st
                public void st(JSONObject jSONObject) throws JSONException {
                    mi currentVideoInfo;
                    JSONObject jSONObject2 = new JSONObject();
                    if (v.st(st.this.re)) {
                        jSONObject2.put("is_audio", 1);
                    }
                    if (st.this.i != null && (currentVideoInfo = st.this.i.getCurrentVideoInfo()) != null && currentVideoInfo.getStart() > 0.0d) {
                        jSONObject2.put("start", currentVideoInfo.getStart());
                    }
                    jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
                }
            });
        }
    }

    @Override // com.byazt.swv.st
    public Map<String, Object> uh() {
        HashMap hashMap = new HashMap();
        Map<String, Object> map = this.mp;
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                hashMap.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry<String, Object> entry2 : uh.st(this.z, this.re, iy()).entrySet()) {
            hashMap.put(entry2.getKey(), entry2.getValue());
        }
        return hashMap;
    }

    public int zw() {
        return v.st(this.re) ? this.by.get() : this.ut.get();
    }

    @Override // com.byazt.swv.st, com.byazt.r.l
    public boolean eb() {
        if (v.st(this.re)) {
            return ((double) this.by.get()) < ((double) ez.iy(this.re).mi());
        }
        return super.k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean mi(int i) {
        zw zwVar;
        int l = e.l(jf.getContext());
        if (l != 4 && l != 0) {
            re();
            this.ek = true;
            this.gu = false;
            re reVar = this.eb;
            if (reVar != null && (zwVar = this.re) != null) {
                return reVar.st(i, ez.ek(zwVar), true);
            }
        } else if (l == 4) {
            this.ek = false;
            re reVar2 = this.eb;
            if (reVar2 != null) {
                reVar2.g();
            }
        }
        return true;
    }

    @Override // com.byazt.swv.st, com.byazt.r.l
    public boolean k() {
        if (v.st(this.re)) {
            return ((double) this.by.get()) <= ((double) ez.iy(this.re).mi());
        }
        return super.k();
    }

    @Override // com.byazt.r.l
    public boolean l() {
        return this.ut.get() > 0;
    }

    private void l(com.byazt.o.re reVar) throws Exception {
        if (reVar == null) {
            ix("model is null");
            return;
        }
        this.i = reVar;
        if (this.k != null) {
            zw zwVar = this.re;
            if (zwVar != null) {
                reVar.setCodeId(String.valueOf(uh.sl(zwVar)));
            }
            reVar.setScene(1);
            this.k.setDataSource(reVar);
        }
        this.j = System.currentTimeMillis();
        if (!TextUtils.isEmpty(reVar.getUrl())) {
            this.eb.eb(8);
            this.eb.eb(0);
            st(new Runnable() { // from class: com.byazt.jx.st.5
                @Override // java.lang.Runnable
                public void run() {
                    if (st.this.k == null) {
                        st.this.ix("play video error proxy empty");
                        return;
                    }
                    if (st.this.jf.k(1)) {
                        st.this.ix("multi play_start");
                        return;
                    }
                    st.this.jf.st();
                    st.this.yq();
                    st.this.j = System.currentTimeMillis();
                    st.this.eb.k(0);
                    st.this.k.start(true, st.this.mi, st.this.iy);
                }
            });
            return;
        }
        ix("url is null");
    }

    @Override // com.byazt.r.l
    public void eb(boolean z) {
        this.b = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(int i, int i2) {
        zw zwVar;
        try {
            WeakReference<Context> weakReference = this.lg;
            if (weakReference != null && weakReference.get() != null && sp() != null && this.k != null && (zwVar = this.re) != null) {
                boolean z = zwVar.br() == 1;
                int[] ix = tp.ix(jf.getContext());
                st(ix[0], ix[1], i, i2, z);
            }
        } catch (Throwable unused) {
        }
    }

    public void eb(int i) {
        Object obj;
        if (this.lg == null || !com.byazt.sqp.st.st(this.re) || this.lg.get() == null || (obj = (Context) this.lg.get()) == null || !(obj instanceof com.byazt.pv.ix)) {
            return;
        }
        ((com.byazt.pv.ix) obj).st(i == 0);
    }

    @Override // com.byazt.r.l
    public void ix() {
        if (this.k != null) {
            if (!eb()) {
                this.ut.getAndAdd(1);
                tp();
            }
            this.by.getAndAdd(1);
            this.jf.st();
            yq();
            st(0L, true);
            l(false);
            this.k.restart();
        }
    }

    @SuppressLint({"InflateParams"})
    private void st(Context context) {
        EnumSet noneOf = EnumSet.noneOf(ix.st.class);
        noneOf.add(ix.st.hideCloseBtn);
        noneOf.add(ix.st.hideBackBtn);
        re reVar = new re(context.getApplicationContext(), new LayoutVideoPlayLayoutForLive(context), true, noneOf, this.re, this, this.y);
        this.eb = reVar;
        reVar.st((com.byazt.r.st) this);
    }

    public void k(int i) {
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

    @Override // com.byazt.r.l
    public void re() {
        lg lgVar = this.k;
        if (lgVar != null) {
            lgVar.pause();
        }
        if (!this.jf.st(64) || l() || k()) {
            if (this.jf.st(2) || v.st(this.re)) {
                l((Map<String, Object>) null);
            }
        }
    }

    public void st(long j, boolean z) {
        if (this.jf.st(2)) {
            return;
        }
        this.z = j;
        m(z);
        this.wy = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(int i, int i2) {
        try {
            ax.st("changeVideoSize", "changeVideoSize start.......mMaterialMeta.getAdSlot()=" + this.re.tf());
            if (s()) {
                return;
            }
            ax.st("changeVideoSize", "changeVideoSize start check condition complete ... go ..");
            int[] ix = tp.ix(jf.getContext());
            boolean z = false;
            boolean z2 = this.re.br() == 1;
            float f = ix[0];
            float f2 = ix[1];
            float f3 = i;
            float f4 = i2;
            if (z2) {
                if (f3 > f4) {
                    st(f, f2, f3, f4, true);
                    return;
                }
            } else if (f3 < f4) {
                st(f, f2, f3, f4, false);
                return;
            }
            float f5 = f3 / f4;
            float f6 = f / f2;
            if (z2) {
                if (f6 < 0.5625f && f5 == 0.5625f) {
                    f3 = (9.0f * f2) / 16.0f;
                    z = true;
                    f4 = f2;
                }
            } else if (f6 > 1.7777778f && f5 == 1.7777778f) {
                f4 = (9.0f * f) / 16.0f;
                z = true;
                f3 = f;
            }
            ax.st("changeVideoSize", "适配后宽高：videoHeight=" + f4 + ",videoWidth=" + f3);
            if (z) {
                f = f3;
                f2 = f4;
            } else {
                ax.st("changeVideoSize", " 屏幕比例和视频比例相同，以及其他情况都按照屏幕宽高播放，videoHeight=" + f2 + "，videoWidth=" + f);
            }
            int i3 = (int) f;
            int i4 = (int) f2;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i3, i4);
            layoutParams.addRule(13);
            Object sp = sp();
            if ((sp instanceof TextureView) || (sp instanceof UpieVideoView)) {
                if (sp instanceof TextureView) {
                    ((TextureView) sp).setLayoutParams(layoutParams);
                } else {
                    ((UpieVideoView) sp).setLayoutParams(layoutParams);
                }
                ViewGroup.LayoutParams layoutParams2 = this.qj.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = i4;
                    layoutParams2.width = i3;
                    this.qj.setLayoutParams(layoutParams2);
                }
            }
        } catch (Throwable th) {
            ax.l("changeVideoSize", "changeSize error", th);
        }
    }

    @Override // com.byazt.r.l
    public void ix(Map<String, Object> map) {
        this.mp = map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(int i, int i2) {
        try {
            WeakReference<Context> weakReference = this.lg;
            if (weakReference != null && weakReference.get() != null && sp() != null && this.k != null && this.re != null) {
                int[] ix = tp.ix(jf.getContext());
                boolean z = this.re.br() == 1;
                float f = ix[0];
                float f2 = ix[1];
                float f3 = i;
                float f4 = i2;
                if (z) {
                    if (f3 > f4) {
                        st(f, f2, f3, f4, true);
                        return;
                    }
                    f2 = (f4 * f) / f3;
                } else {
                    if (f3 < f4) {
                        st(f, f2, f3, f4, false);
                        return;
                    }
                    f = (f3 * f2) / f4;
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) f, (int) f2);
                layoutParams.addRule(13);
                if (this.qj != null) {
                    Object sp = sp();
                    if (sp instanceof TextureView) {
                        ((TextureView) sp).setLayoutParams(layoutParams);
                    } else if (sp instanceof UpieVideoView) {
                        ((UpieVideoView) sp).setLayoutParams(layoutParams);
                    }
                }
            }
        } catch (Throwable th) {
            ax.l("changeVideoSize", "changeVideoSizeByWidth error", th);
        }
    }

    private boolean re(int i) {
        return this.eb.l(i);
    }

    @Override // com.byazt.r.st
    public void k(com.byazt.r.ix ixVar, View view) {
        if (this.g) {
            lg(false);
            re reVar = this.eb;
            if (reVar != null) {
                reVar.ix(this.qj);
            }
            k(1);
            return;
        }
        st(1);
        st(true, 3);
    }

    @Override // com.byazt.r.l
    public boolean st(com.byazt.o.re reVar) {
        if (reVar == null) {
            ix("model is null");
            return false;
        }
        lg lgVar = this.k;
        if (lgVar != null && lgVar.isPaused()) {
            this.k.play();
            return true;
        }
        this.i = reVar;
        reVar.getUrl();
        if (TextUtils.isEmpty(reVar.getUrl())) {
            ax.k("BaseVideoController", "No video info");
            ix("url is null");
            return false;
        }
        this.ab = (reVar.getUrl().startsWith("http") || com.byazt.sqp.st.st(this.re)) ? false : true;
        this.iy = reVar.isQuiet();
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
            eb(8);
            this.eb.mi();
            this.eb.l(reVar.getWidth(), reVar.getHeight());
            this.eb.l(this.qj);
        }
        try {
            if (this.k == null) {
                if (!x()) {
                    ix("create video error");
                    return false;
                }
                this.k.addIVideoPlayerCallback(this.vr);
            }
            dw();
            this.yq = 0L;
            l(reVar);
            return true;
        } catch (Throwable th) {
            ix(th.getMessage());
            ax.k("BaseVideoController", "create video error:" + th.getMessage());
            return false;
        }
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
        this.gi = j2;
        this.eb.st(j, j2);
        int st = com.byazt.b.st.st(j, j2);
        if (!l() && !k()) {
            this.eb.ix(st);
        } else {
            this.eb.ix(100);
        }
        try {
            l.st stVar = this.uh;
            if (stVar != null) {
                stVar.st(j, j2);
            }
            InterfaceC0200st interfaceC0200st = this.zw;
            if (interfaceC0200st != null) {
                interfaceC0200st.st(j, j2);
            }
        } catch (Throwable th) {
            ax.l("BaseVideoController", "onProgressUpdate error: ", th);
        }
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

    @Override // com.byazt.r.st
    public void ix(com.byazt.r.ix ixVar, View view) {
        ix(ixVar, view, false, false);
    }

    @Override // com.byazt.r.l
    public void st(l.ix ixVar) {
        this.rt = new WeakReference<>(ixVar);
    }

    public void ix(com.byazt.r.ix ixVar, View view, boolean z, boolean z2) {
        if (qj()) {
            lg(!this.g);
            if (this.lg.get() instanceof Activity) {
                if (this.g) {
                    k(z ? 8 : 0);
                    re reVar = this.eb;
                    if (reVar != null) {
                        reVar.st(this.qj);
                        this.eb.l(false);
                    }
                } else {
                    k(1);
                    re reVar2 = this.eb;
                    if (reVar2 != null) {
                        reVar2.ix(this.qj);
                        this.eb.l(false);
                    }
                }
                WeakReference<l.ix> weakReference = this.rt;
                l.ix ixVar2 = weakReference != null ? weakReference.get() : null;
                if (ixVar2 != null) {
                    ixVar2.st(this.g);
                }
            }
        }
    }

    @Override // com.byazt.r.l
    public void st(l.st stVar) {
        this.uh = stVar;
    }

    @Override // com.byazt.r.l
    public void st(Map<String, Object> map) {
        lg lgVar = this.k;
        if (lgVar != null) {
            lgVar.pause();
        }
        if (!this.jf.st(64) || l() || k()) {
            if (this.jf.st(2) || v.st(this.re)) {
                l(map);
            }
        }
    }

    @Override // com.byazt.r.l
    public void st(long j) {
        this.mi = Math.max(j, iy().getCurrentPosition());
        this.dm = Math.max(this.dm, v());
        re reVar = this.eb;
        if (reVar != null) {
            reVar.st();
        }
        lg lgVar = this.k;
        if (lgVar != null) {
            lgVar.start(false, this.mi, this.iy);
            this.k.seekTo(this.mi);
        }
    }

    @Override // com.byazt.r.l
    public void st(boolean z, int i) {
        ix(i);
        lg();
    }

    private void ix(long j, boolean z) {
        if (this.k == null) {
            return;
        }
        if (z) {
            px();
        }
        this.k.seekTo(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(int i, int i2) {
        ViewGroup viewGroup;
        try {
            if (sp() != null && this.k != null && (viewGroup = this.qj) != null) {
                float f = i;
                float f2 = i2;
                float width = viewGroup.getWidth();
                float f3 = f / (width * 1.0f);
                float height = this.qj.getHeight();
                if (f3 <= f2 / (height * 1.0f)) {
                    width = f * (height / (f2 * 1.0f));
                } else {
                    height = f2 * (width / (f * 1.0f));
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) width, (int) height);
                layoutParams.addRule(13);
                Object sp = sp();
                if (sp instanceof TextureView) {
                    ((TextureView) sp).setLayoutParams(layoutParams);
                } else if (sp instanceof UpieVideoView) {
                    ((UpieVideoView) sp).setLayoutParams(layoutParams);
                }
            }
        } catch (Throwable th) {
            ax.l("changeVideoSize", "changeVideoSizeSupportInteraction error", th);
        }
    }

    @Override // com.byazt.r.l
    public void ix(com.byazt.o.re reVar) {
        this.i = reVar;
    }

    private void st(float f, float f2, float f3, float f4, boolean z) {
        RelativeLayout.LayoutParams layoutParams;
        if (f3 <= 0.0f || f4 <= 0.0f) {
            try {
                f3 = ez.k(this.re);
                f4 = ez.l(this.re);
            } catch (Throwable unused) {
                return;
            }
        }
        if (f4 > 0.0f && f3 > 0.0f) {
            if (z) {
                if (f3 < f4) {
                    return;
                }
                layoutParams = new RelativeLayout.LayoutParams((int) f, (int) ((f4 * f) / f3));
            } else if (f3 > f4) {
                return;
            } else {
                layoutParams = new RelativeLayout.LayoutParams((int) ((f3 * f2) / f4), (int) f2);
            }
            layoutParams.addRule(13);
            Object sp = sp();
            if (sp instanceof TextureView) {
                ((TextureView) sp).setLayoutParams(layoutParams);
            } else if (sp instanceof UpieVideoView) {
                ((UpieVideoView) sp).setLayoutParams(layoutParams);
            }
            this.an = true;
        }
    }

    @Override // com.byazt.r.st
    public void st(com.byazt.r.ix ixVar, View view) {
        if (this.k == null || !qj()) {
            return;
        }
        if (this.k.isPlaying()) {
            re();
            this.eb.ix(true, false);
            this.eb.re();
            return;
        }
        if (!this.k.isPaused()) {
            re reVar = this.eb;
            if (reVar != null) {
                reVar.l(this.qj);
            }
            st(this.mi);
            re reVar2 = this.eb;
            if (reVar2 != null) {
                reVar2.ix(false, false);
                return;
            }
            return;
        }
        dm();
        re reVar3 = this.eb;
        if (reVar3 != null) {
            reVar3.ix(false, false);
        }
    }

    @Override // com.byazt.r.st
    public void st(com.byazt.r.ix ixVar, int i) {
        if (this.k == null) {
            return;
        }
        ix(this.sp, re(i));
    }

    @Override // com.byazt.r.st
    public void st(com.byazt.r.ix ixVar, int i, boolean z) {
        if (qj()) {
            long j = (long) (((i * r0) * 1.0f) / 100.0f);
            if (this.gi > 0) {
                this.sp = (int) j;
            } else {
                this.sp = 0L;
            }
            re reVar = this.eb;
            if (reVar != null) {
                reVar.st(this.sp);
            }
        }
    }

    @Override // com.byazt.r.st
    public void st(com.byazt.r.ix ixVar, View view, boolean z, boolean z2) {
        if (this.sl) {
            re();
        }
        if (z && !this.sl && !jz()) {
            this.eb.ix(!b(), false);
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

    @Override // com.byazt.r.st
    public void st() {
        re reVar = this.eb;
        if (reVar != null) {
            reVar.eb();
            this.eb.st();
        }
        re reVar2 = this.eb;
        if (reVar2 != null) {
            reVar2.x();
        }
        st(-1L);
    }

    @Override // com.byazt.sq.ix
    public void st(ek.st stVar, String str) {
        int i = AnonymousClass8.st[stVar.ordinal()];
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
            this.gu = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(Context context, int i) {
        if (qj() && this.px != i) {
            if (!this.gu) {
                com.byazt.hd.lg.ix().post(new Runnable() { // from class: com.byazt.jx.st.6
                    @Override // java.lang.Runnable
                    public void run() {
                        st.this.mi(2);
                    }
                });
            }
            this.px = i;
        }
    }

    @Override // com.byazt.r.l
    public void st(int i) {
        if (com.byazt.sqp.st.st(this.re)) {
            int p = p();
            long currentTimeMillis = System.currentTimeMillis() - this.f3795a;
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
                if (p == 1) {
                    com.byazt.zc.k.st(this.re, "rewarded_video", currentTimeMillis, jSONObject, com.byazt.qv.k.st(this.eb));
                } else if (p == 2) {
                    com.byazt.zc.k.st(this.re, "fullscreen_interstitial_ad", currentTimeMillis, jSONObject, com.byazt.qv.k.st(this.eb));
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
            int p = p();
            if (p == 1) {
                com.byazt.zc.k.st(this.re, "rewarded_video", i, str, com.byazt.qv.k.st(this.eb));
            } else if (p == 2) {
                com.byazt.zc.k.st(this.re, "fullscreen_interstitial_ad", i, str, com.byazt.qv.k.st(this.eb));
            }
        }
    }

    public void st(InterfaceC0200st interfaceC0200st) {
        this.zw = interfaceC0200st;
    }
}
