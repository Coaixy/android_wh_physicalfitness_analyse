package com.byazt.swv;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.SurfaceHolder;
import com.byazt.hd.ab;
import com.byazt.hd.ax;
import com.byazt.hv.jf;
import com.byazt.iv.uh;
import com.byazt.nf.m;
import com.byazt.nf.v;
import com.byazt.o.eb;
import com.byazt.qkd.iy;
import com.byazt.qv.k;
import com.byazt.r.l;
import com.byazt.sq.ix;
import com.byazt.sq.re;
import com.byazt.tmb.zw;
import com.byazt.u.SSRenderTextureView;
import com.byazt.us.lg;
import com.byazt.us.mi;
import com.byazt.wy.st;
import com.byazt.zf.UpieVideoView;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 769, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st implements l, ab.st, st.InterfaceC0307st, ix {
    public com.byazt.o.ix c;
    public long e;
    public re eb;
    public com.byazt.o.re i;
    public SurfaceHolder ix;
    public lg k;
    public SurfaceTexture l;
    public WeakReference<Context> lg;
    public InterfaceC0278st p;
    public zw re;
    public List<Runnable> v;
    public volatile String x;
    public final ab st = new ab(Looper.getMainLooper(), this);
    public long mi = 0;
    public long dm = 0;
    public boolean m = false;
    public boolean sl = true;
    public long t = 0;
    public boolean ax = false;
    public boolean ek = false;
    public boolean iy = false;
    public volatile boolean f = false;
    public boolean q = false;
    public boolean g = false;
    public com.byazt.qv.st jf = new com.byazt.qv.st();
    public Runnable dw = new Runnable() { // from class: com.byazt.swv.st.1
        @Override // java.lang.Runnable
        public void run() {
            ax.st("BaseController", "resumeVideo: run ", Boolean.valueOf(st.this.m));
            st.this.y();
        }
    };
    public final AtomicBoolean gi = new AtomicBoolean(false);

    /* renamed from: com.byazt.swv.st$st, reason: collision with other inner class name */
    public interface InterfaceC0278st {
        void st(long j, long j2);
    }

    private boolean p() {
        re reVar = this.eb;
        if (reVar == null) {
            return false;
        }
        com.byazt.u.ix iy = reVar.iy();
        return (iy instanceof SSRenderTextureView) || (iy instanceof UpieVideoView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        Iterator it = new ArrayList(this.v).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.v.clear();
    }

    @Override // com.byazt.wy.st.InterfaceC0307st
    public boolean ab() {
        return false;
    }

    @Override // com.byazt.r.l
    public long ax() {
        lg lgVar = this.k;
        if (lgVar == null) {
            return 0L;
        }
        return lgVar.getVideoDuration();
    }

    public void by() {
        iy.st stVar = new iy.st();
        stVar.st(v());
        stVar.l(ax());
        stVar.ix(sl());
        stVar.re(t());
        com.byazt.o.re ix = k.ix(this.eb);
        if (ix != null) {
            ix.putExtra("EXTRA_PLAY_ACTION", uh());
        }
        k.k(this.eb, stVar);
    }

    public void dm(boolean z) {
        this.f = z;
    }

    public void dw() {
        if (this.k == null) {
            return;
        }
        if (p()) {
            SurfaceTexture surfaceTexture = this.l;
            if (surfaceTexture == null || surfaceTexture == this.k.getSurfaceTexture()) {
                return;
            }
            this.k.setSurface(this.l);
            return;
        }
        SurfaceHolder surfaceHolder = this.ix;
        if (surfaceHolder == null || surfaceHolder == this.k.getSurfaceHolder()) {
            return;
        }
        this.k.setDisplay(this.ix);
    }

    @Override // com.byazt.r.l
    public boolean e() {
        return this.ek;
    }

    @Override // com.byazt.r.l
    public boolean eb() {
        return false;
    }

    @Override // com.byazt.r.l
    public boolean g() {
        return this.q;
    }

    public boolean gi() {
        return true;
    }

    @Override // com.byazt.r.l
    public void ix(long j) {
        this.mi = j;
        long j2 = this.dm;
        if (j2 > j) {
            j = j2;
        }
        this.dm = j;
    }

    @Override // com.byazt.r.l
    public lg iy() {
        return this.k;
    }

    public void j() {
        iy.st stVar = new iy.st();
        stVar.st(v());
        stVar.l(ax());
        stVar.ix(sl());
        com.byazt.o.re ix = k.ix(this.eb);
        if (ix != null) {
            ix.putExtra("EXTRA_PLAY_ACTION", uh());
        }
        ix(f(), stVar);
    }

    @Override // com.byazt.r.l
    public boolean k() {
        return false;
    }

    @Override // com.byazt.r.l
    public void l(long j) {
        this.t = j;
    }

    public void lg(boolean z) {
        this.g = z;
    }

    public void m(boolean z) {
        iy.st stVar = new iy.st();
        stVar.ix(true);
        stVar.l(z);
        com.byazt.o.re ix = k.ix(this.eb);
        if (ix != null) {
            ix.putExtra("EXTRA_PLAY_START", uh());
        }
        l(this.eb, stVar);
    }

    @Override // com.byazt.wy.st.InterfaceC0307st
    public com.byazt.wy.st mp() {
        com.byazt.wy.st stVar = new com.byazt.wy.st();
        stVar.mi = this.mi;
        stVar.st = g();
        stVar.dm = q();
        stVar.k = jf();
        return stVar;
    }

    @Override // com.byazt.r.l
    public boolean q() {
        return this.iy;
    }

    public boolean qj() {
        WeakReference<Context> weakReference = this.lg;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    @Override // com.byazt.r.l
    public long sl() {
        if (iy() == null) {
            return 0L;
        }
        return iy().getTotalBufferTime();
    }

    @Override // com.byazt.hd.ab.st
    public void st(Message message) {
    }

    public Map<String, Object> uh() {
        return null;
    }

    public boolean ut() {
        return this.sl;
    }

    @Override // com.byazt.r.l
    public long v() {
        return this.mi;
    }

    @Override // com.byazt.r.l
    /* renamed from: vr, reason: merged with bridge method [inline-methods] */
    public re f() {
        return this.eb;
    }

    public void wy() {
        ax.st("BaseController", "execPendingActions: before ");
        List<Runnable> list = this.v;
        if (list == null || list.isEmpty() || this.f) {
            return;
        }
        ax.st("BaseController", "execPendingActions:  exec");
        com.byazt.hd.lg.ix().post(new Runnable() { // from class: com.byazt.swv.st.2
            @Override // java.lang.Runnable
            public void run() {
                st.this.x();
            }
        });
    }

    public void y() {
        this.st.postAtFrontOfQueue(new Runnable() { // from class: com.byazt.swv.st.3
            @Override // java.lang.Runnable
            public void run() {
                st stVar = st.this;
                if (stVar.k != null) {
                    ax.st("BaseController", "resumeVideo: execResumePlay", Boolean.valueOf(stVar.m));
                    st.this.k.play();
                }
            }
        });
    }

    public void yq() {
        if (this.i == null) {
            return;
        }
        this.x = k.st();
        com.byazt.o.ix ixVar = this.c;
        if (ixVar != null) {
            ixVar.ix(this.x);
        }
        this.jf.l(1);
        this.i.putExtra("EXTRA_PLAY_START", uh());
        k.st(this.re, (com.byazt.sy.st) this.eb, this.i, true, this.x);
    }

    public boolean z() {
        if ((!this.eb.t() || !this.m) && !v.st(this.re) && !com.byazt.agh.st.ix(this.re)) {
            ix("not exec pending");
            return false;
        }
        dm(false);
        wy();
        return true;
    }

    @Override // com.byazt.r.l
    public void k(long j) {
        this.e = j;
    }

    @Override // com.byazt.r.l
    public void l(boolean z) {
        this.q = z;
    }

    public void ix(Runnable runnable) {
        if (this.v == null) {
            this.v = new ArrayList();
        }
        this.v.add(runnable);
    }

    public void l(Map<String, Object> map) {
        iy.st stVar = new iy.st();
        stVar.st(v());
        stVar.l(ax());
        stVar.ix(sl());
        com.byazt.o.re ix = k.ix(this.eb);
        if (ix != null) {
            ix.putExtra("EXTRA_PLAY_ACTION", uh());
        }
        if (map != null) {
            stVar.st(map);
        }
        st(this.eb, stVar);
    }

    public com.byazt.o.ix st(String str) {
        zw zwVar;
        if (!jf.ix().q() || (zwVar = this.re) == null) {
            return null;
        }
        long cachedSize = m.st(zwVar.xe()).getCachedSize(this.i);
        int st = k.st(this.re, this.i, cachedSize);
        mi currentVideoInfo = this.i.getCurrentVideoInfo();
        double video_duration = currentVideoInfo != null ? currentVideoInfo.getVideo_duration() : -1.0d;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("video_source", str);
        } catch (JSONException unused) {
        }
        return new eb.st().st("video_life").st(uh.v(this.re)).k(uh.st(this.re, "")).l(this.re.kr()).ix(this.re.yj()).ix(this.re.xe()).l(st).st(cachedSize).st(video_duration).k(this.re.ik()).st(jSONObject).st();
    }

    @Override // com.byazt.r.st
    public void ix(com.byazt.r.ix ixVar, SurfaceTexture surfaceTexture) {
        this.m = false;
        ax.st("BaseController", "surfaceTextureDestroyed: ");
        lg lgVar = this.k;
        if (lgVar != null) {
            lgVar.setSurfaceValid(false);
        }
        this.l = null;
        wy();
    }

    public void l(com.byazt.sy.st stVar, iy.st stVar2) {
        this.jf.l(2);
        k.st(stVar, stVar2);
    }

    @Override // com.byazt.r.l
    public void ix(boolean z) {
        this.iy = z;
        lg lgVar = this.k;
        if (lgVar != null) {
            lgVar.setQuietPlay(z);
        }
    }

    public void l(int i) {
        lg lgVar = this.k;
        if (lgVar != null) {
            lgVar.setUpdateProgressInterval(i);
        }
    }

    public void ix(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("error", str);
        } catch (JSONException unused) {
        }
        com.byazt.vl.ax.st().st("video", jSONObject, (Throwable) null);
    }

    public void ix(int i) {
        if (this.jf.k(1)) {
            if (!this.sl) {
                i *= 10;
            }
            st(-900001, i, "only play start", (JSONArray) null);
        }
        JSONArray jSONArray = new JSONArray();
        if (this.jf.st(1)) {
            return;
        }
        String ix = uh.ix(this.re);
        JSONObject st = st(4, ix);
        if (st != null) {
            jSONArray.put(st);
        }
        JSONObject st2 = st(2, ix);
        if (st2 != null) {
            jSONArray.put(st2);
        }
        JSONObject st3 = st(8, ix);
        if (st3 != null) {
            jSONArray.put(st3);
        }
        JSONObject st4 = st(32, ix);
        if (st4 != null) {
            jSONArray.put(st4);
        }
        JSONObject st5 = st(64, ix);
        if (st5 != null) {
            jSONArray.put(st5);
        }
        JSONObject st6 = st(128, ix);
        if (st6 != null) {
            jSONArray.put(st6);
        }
        st(-900002, -701, "lack play start", jSONArray);
    }

    public static com.byazt.o.ix st(zw zwVar) {
        if (!jf.ix().q() || zwVar == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("video_source", "assist");
        } catch (JSONException unused) {
        }
        return new eb.st().st("video_life").st(uh.v(zwVar)).k(uh.st(zwVar, "")).l(zwVar.kr()).ix(zwVar.yj()).ix(zwVar.xe()).l(-1).st(-1L).st(-1.0d).k(zwVar.ik()).st(jSONObject).st();
    }

    public void ix(com.byazt.sy.st stVar, iy.st stVar2) {
        this.jf.l(8);
        k.ix(f(), stVar2);
    }

    public void st(Runnable runnable) {
        if (runnable == null || this.re == null) {
            return;
        }
        if ((!this.eb.t() || !this.m) && !v.st(this.re) && !com.byazt.agh.st.ix(this.re)) {
            ix(runnable);
        } else {
            runnable.run();
        }
    }

    @Override // com.byazt.r.st
    public void st(com.byazt.r.ix ixVar, SurfaceTexture surfaceTexture) {
        this.m = true;
        this.l = surfaceTexture;
        lg lgVar = this.k;
        if (lgVar != null) {
            lgVar.setSurface(surfaceTexture);
            this.k.setSurfaceValid(this.m);
        }
        ax.st("BaseController", "surfaceTextureCreated: ");
        wy();
    }

    @Override // com.byazt.r.l
    public void st(boolean z) {
        this.sl = z;
        re reVar = this.eb;
        if (reVar != null) {
            reVar.k(z);
        }
    }

    public void st(int i, int i2, String str, JSONArray jSONArray) {
        if (this.lg == null) {
            return;
        }
        iy.st stVar = new iy.st();
        stVar.ix(sl());
        stVar.l(ax());
        stVar.st(v());
        stVar.st(i);
        stVar.ix(i2);
        stVar.st(jSONArray);
        if (this.jf.st(256)) {
            return;
        }
        this.jf.l(256);
        k.st(f(), stVar, str, !this.jf.st(2) ? 1 : 0, this.jf.st(128));
    }

    private JSONObject st(int i, String str) {
        String str2;
        try {
            if (this.jf.st(128)) {
                str2 = "endcard_skip";
            } else if (this.jf.st(8)) {
                str2 = "feed_continue";
            } else if (this.jf.st(4)) {
                str2 = "feed_pause";
            } else if (this.jf.st(2)) {
                str2 = "feed_play";
            } else if (this.jf.st(64)) {
                str2 = "feed_over";
            } else {
                str2 = this.jf.st(32) ? "feed_break" : null;
            }
            if (!TextUtils.isEmpty(str2)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("tag", str);
                jSONObject.putOpt("label", str2);
                jSONObject.putOpt(CrashHianalyticsData.TIME, this.jf.ix(i));
                return jSONObject;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public void st(com.byazt.sy.st stVar, iy.st stVar2) {
        this.jf.l(4);
        k.st(this.eb, stVar2, !this.jf.st(2) ? 1 : 0);
    }

    public void st(InterfaceC0278st interfaceC0278st) {
        this.p = interfaceC0278st;
    }

    public void st(long j, long j2) {
        if (!this.gi.get() && jf.ix().ps() && (j * 1.0d) / j2 > 0.3d) {
            this.gi.set(true);
            com.byazt.ox.l.eb().st("videoPercent30", this.re);
        }
    }
}
