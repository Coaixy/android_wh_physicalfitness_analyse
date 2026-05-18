package com.byazt.qw;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.byazt.dn.re;
import com.byazt.hd.x;
import com.byazt.hv.jf;
import com.byazt.iv.by;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.pvb.e;
import com.byazt.pvb.ek;
import com.byazt.pvb.f;
import com.byazt.pvb.g;
import com.byazt.pvb.lg;
import com.byazt.qe.dm;
import com.byazt.qe.lg;
import com.byazt.qe.t;
import com.byazt.tmb.a;
import com.byazt.tmb.m;
import com.byazt.tmb.x;
import com.byazt.tmb.zw;
import com.byazt.ty.ax;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.hihonor.adsdk.base.c;
import com.huawei.openalliance.ad.constant.br;
import com.huawei.openalliance.ad.constant.dd;
import com.tencent.smtt.sdk.TbsListener;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 650, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb implements f, g, com.byazt.ez.k, com.byazt.ty.k<View> {
    public WeakReference<ViewGroup> ax;
    public UGTimerContainer dm;
    public com.byazt.lr.l e;
    public JSONObject eb;
    public com.byazt.lr.l ek;
    public com.byazt.ut.st g;
    public String i;
    public Context ix;
    public dm iy;
    public List<com.byazt.lr.l<View>> jf;
    public JSONObject k;
    public com.byazt.lr.l<View> l;
    public com.byazt.ty.dm lg;
    public lg m;
    public ix mi;
    public String p;
    public x q;
    public zw re;
    public ek st;
    public ax v;
    public boolean x;
    public List<com.byazt.pvb.dm> sl = new ArrayList();
    public m t = new m();
    public AtomicBoolean f = new AtomicBoolean(false);

    public eb(Context context, zw zwVar, ix ixVar, ViewGroup viewGroup) {
        JSONObject optJSONObject;
        this.x = false;
        this.ix = context;
        this.st = new ek(context);
        this.re = zwVar;
        this.mi = ixVar;
        this.dm = new UGTimerContainer(context);
        this.ax = new WeakReference<>(viewGroup);
        JSONObject st = st();
        this.k = st;
        if (zwVar != null && st != null && (optJSONObject = st.optJSONObject("event_template")) != null) {
            this.x = true;
            com.byazt.we.ix.INSTANCE.st(optJSONObject);
        }
        if (com.byazt.agh.st.k(zwVar)) {
            st(new com.byazt.pvb.dm() { // from class: com.byazt.qw.eb.1
                @Override // com.byazt.pvb.dm
                public void ix(lg.st stVar) {
                    com.byazt.agh.st.st(false, stVar);
                }

                @Override // com.byazt.pvb.dm
                public void st(lg.st stVar) {
                    com.byazt.agh.st.st(true, stVar);
                }
            });
        }
        this.st.st(new com.byazt.pvb.dm() { // from class: com.byazt.qw.eb.2
            @Override // com.byazt.pvb.dm
            public void ix(lg.st stVar) {
                Iterator<com.byazt.pvb.dm> it = eb.this.sl.iterator();
                while (it.hasNext()) {
                    it.next().ix(stVar);
                }
            }

            @Override // com.byazt.pvb.dm
            public void st(lg.st stVar) {
                Iterator<com.byazt.pvb.dm> it = eb.this.sl.iterator();
                while (it.hasNext()) {
                    it.next().st(stVar);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int ax() {
        zw zwVar = this.re;
        if (zwVar != null) {
            return zwVar.dm();
        }
        return 0;
    }

    public List<com.byazt.lr.l<View>> dm() {
        return this.jf;
    }

    public com.byazt.lr.l eb() {
        com.byazt.lr.l<View> lVar = this.l;
        if (lVar == null) {
            return null;
        }
        return lVar.eb("VideoPlaceholder");
    }

    public void ix() {
        List<com.byazt.lr.l<View>> list = this.jf;
        if (list == null || list.size() == 0) {
            return;
        }
        Iterator<com.byazt.lr.l<View>> it = this.jf.iterator();
        while (it.hasNext()) {
            it.next().zw();
        }
    }

    public float[] k() {
        com.byazt.lr.l<View> lVar = this.l;
        if (lVar == null) {
            return null;
        }
        com.byazt.lr.l<View> eb = lVar.eb("InteractContainerView");
        if (eb instanceof t) {
            return ((t) eb).sp();
        }
        return null;
    }

    @Override // com.byazt.ty.k
    public int l() {
        return a.ix(this.re);
    }

    public boolean lg() {
        return this.x;
    }

    public JSONObject m() {
        return this.mi.y();
    }

    @Override // com.byazt.ty.k
    public View mi() {
        return this.dm;
    }

    public com.byazt.lr.l re() {
        com.byazt.lr.l<View> lVar = this.l;
        if (lVar == null) {
            return null;
        }
        return lVar.eb("PlayableComponent");
    }

    @Override // com.byazt.ez.k
    public void setSoundMute(boolean z) {
        com.byazt.lr.l<View> k;
        com.byazt.lr.l<View> lVar = this.l;
        if (lVar == null || (k = lVar.k("mute_image")) == null) {
            return;
        }
        if (z) {
            if (!TextUtils.isEmpty(this.i)) {
                ((com.byazt.me.ix) k).sl(this.i);
            }
        } else if (!TextUtils.isEmpty(this.p)) {
            ((com.byazt.me.ix) k).sl(this.p);
        }
        k.ix();
    }

    public void sl() {
        com.byazt.lr.l<View> k;
        com.byazt.lr.l<View> lVar = this.l;
        if (lVar == null || (k = lVar.k("corver_container")) == null || k.lg() == null) {
            return;
        }
        k.lg().setVisibility(0);
    }

    @Override // com.byazt.pvb.f
    public void st(com.byazt.lr.l lVar, String str, re.st stVar) {
    }

    public void t() {
        com.byazt.lr.l<View> k;
        com.byazt.lr.l<View> lVar = this.l;
        if (lVar == null || (k = lVar.k("corver_container")) == null || k.lg() == null) {
            return;
        }
        k.lg().setVisibility(8);
    }

    public void v() {
        this.f.set(false);
        x xVar = this.q;
        if (xVar != null) {
            xVar.ix(ax());
        }
        com.byazt.ut.st stVar = this.g;
        if (stVar != null) {
            stVar.ix();
        }
        List<com.byazt.pvb.dm> list = this.sl;
        if (list != null) {
            list.clear();
        }
    }

    private void l(e eVar) {
        JSONObject l;
        if (eVar == null || (l = eVar.l()) == null) {
            return;
        }
        com.byazt.vl.ax.st().st(this.re, l.optString("uttieUrl"), l.optLong("duration"));
    }

    public void ix(com.byazt.ty.mi miVar) {
        this.st.st((f) this);
        this.st.st((g) this);
        this.l = this.st.st(this.k);
        this.mi.vr().ix();
        this.mi.vr().l();
        this.st.ix(this.eb);
    }

    public void st(com.byazt.ty.dm dmVar) {
        this.lg = dmVar;
    }

    public void st(com.byazt.qe.lg lgVar) {
        this.m = lgVar;
    }

    private boolean k(e eVar) {
        JSONObject l;
        return eVar != null && eVar.ix() == 1 && (l = eVar.l()) != null && l.optBoolean("lottieEvent", false);
    }

    private void l(final e eVar, final f.ix ixVar, final f.st stVar) {
        if (this.q == null) {
            x xVar = new x(jf.getContext(), 2, this.mi.lg());
            this.q = xVar;
            xVar.st(this.re.cz());
            this.q.l(this.re.fc());
            this.q.ix(this.re.ph());
            this.q.st(this.re.vg());
            this.q.re(this.re.wd());
            this.q.eb(this.re.eu());
            this.q.ix(this.re.bh());
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        final float[] fArr = {0.0f};
        this.q.st(new x.st() { // from class: com.byazt.qw.eb.3
            @Override // com.byazt.hd.x.st
            public void st(int i) {
                if (i != 2) {
                    return;
                }
                eb ebVar = eb.this;
                ebVar.q.ix(ebVar.ax());
                fArr[0] = 0.0f;
                View lg = ((com.byazt.lr.l) ixVar).lg();
                if (lg != null) {
                    lg.getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: com.byazt.qw.eb.3.1
                        @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
                        public void onWindowFocusChanged(boolean z) {
                            if (z) {
                                eb ebVar2 = eb.this;
                                ebVar2.q.st(ebVar2.ax());
                            } else {
                                eb ebVar3 = eb.this;
                                ebVar3.q.ix(ebVar3.ax());
                                fArr[0] = 0.0f;
                            }
                        }
                    });
                }
                AtomicBoolean atomicBoolean2 = atomicBoolean;
                if (atomicBoolean2 != null) {
                    atomicBoolean2.set(true);
                }
                eb.this.st(eVar, ixVar, stVar, 2, false);
            }
        });
        this.q.st(new x.ix() { // from class: com.byazt.qw.eb.4
            public float st = 0.0f;
            public float ix = 0.0f;
            public float l = 0.0f;
            public float k = 0.0f;
            public float eb = 0.0f;
            public float re = 0.0f;
            public long mi = System.currentTimeMillis();

            @Override // com.byazt.hd.x.ix
            public void st(float f, float f2, float f3) {
                JSONObject l;
                View lg;
                boolean z;
                float f4;
                float f5;
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - this.mi < 100) {
                    return;
                }
                this.mi = currentTimeMillis;
                e eVar2 = eVar;
                if (eVar2 == null || (l = eVar2.l()) == null) {
                    return;
                }
                double optDouble = l.optDouble("rotateZ", -1.0d);
                if (optDouble == -1.0d) {
                    return;
                }
                f.ix ixVar2 = ixVar;
                if ((ixVar2 instanceof com.byazt.lr.l) && (lg = ((com.byazt.lr.l) ixVar2).lg()) != null && lg.isShown()) {
                    float abs = Math.abs(f);
                    float abs2 = Math.abs(f2);
                    float abs3 = Math.abs(f3);
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    if (atomicBoolean2 != null && atomicBoolean2.get()) {
                        if (f != 0.0f && f2 != 0.0f && f3 != 0.0f) {
                            atomicBoolean.set(false);
                        }
                        this.st = abs;
                        this.ix = abs2;
                        this.l = abs3;
                        this.k = f;
                        this.eb = f2;
                        this.re = f3;
                        return;
                    }
                    float max = Math.max(Math.abs(abs - this.st), Math.max(Math.abs(abs2 - this.ix), Math.abs(abs3 - this.l)));
                    int ph = eb.this.re.ph();
                    if (ph <= 0) {
                        ph = 50;
                    }
                    if (Math.abs(abs - this.st) == max) {
                        f4 = f >= this.k ? max : -max;
                        z = true;
                    } else {
                        z = false;
                        f4 = 0.0f;
                    }
                    if (Math.abs(abs2 - this.ix) == max) {
                        f4 = f2 >= this.eb ? max : -max;
                        z = true;
                    }
                    if (Math.abs(abs3 - this.l) == max) {
                        if (f3 < this.re) {
                            max = -max;
                        }
                        f4 = max;
                    }
                    if (eb.this.re.wd() == 0) {
                        f5 = (float) Math.ceil((f4 * 180.0f) / optDouble);
                    } else {
                        double degrees = Math.toDegrees(f4);
                        float ceil = (float) Math.ceil(degrees / optDouble);
                        if (z && Math.abs(degrees) < ph - 8) {
                            return;
                        } else {
                            f5 = z ? -Math.abs(ceil) : ceil;
                        }
                    }
                    if (Math.abs(f5 - fArr[0]) < 1.3d) {
                        return;
                    }
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(lg, "rotation", fArr[0], f5);
                    ofFloat.setInterpolator(new LinearInterpolator());
                    ofFloat.setDuration(100L);
                    ofFloat.start();
                    fArr[0] = f5;
                }
            }
        });
        this.q.st(ax());
    }

    private void st(com.byazt.lr.l<View> lVar, List<com.byazt.lr.l<View>> list) {
        if (lVar instanceof com.byazt.lr.st) {
            if (lVar.st(4)) {
                list.add(lVar);
            }
            List<com.byazt.lr.l<View>> mi = ((com.byazt.lr.st) lVar).mi();
            if (mi == null || mi.size() == 0) {
                return;
            }
            Iterator<com.byazt.lr.l<View>> it = mi.iterator();
            while (it.hasNext()) {
                st(it.next(), list);
            }
            return;
        }
        if (lVar == null || !lVar.st(4)) {
            return;
        }
        list.add(lVar);
    }

    private void k(final e eVar, final f.ix ixVar, final f.st stVar) {
        WeakReference<ViewGroup> weakReference = this.ax;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        by.st(this.ax, new com.byazt.rv.l() { // from class: com.byazt.qw.eb.5
            @Override // com.byazt.rv.l
            public void st() {
                WeakReference<ViewGroup> weakReference2 = eb.this.ax;
                if (weakReference2 == null || weakReference2.get() == null || !by.st(eb.this.ax.get())) {
                    return;
                }
                eb.this.st(eVar, ixVar, stVar, 1, false);
            }
        });
    }

    private void ix(e eVar) {
        JSONObject l;
        if (eVar == null || (l = eVar.l()) == null) {
            return;
        }
        com.byazt.vl.ax.st().ix(this.re, l.optString("uttieUrl"));
    }

    private void ix(e eVar, f.ix ixVar, f.st stVar) {
        JSONObject l = eVar.l();
        if (l == null) {
            return;
        }
        String optString = l.optString("type", null);
        if (TextUtils.isEmpty(optString)) {
            return;
        }
        optString.hashCode();
        if (optString.equals("clickEvent")) {
            st(eVar, ixVar, stVar, 0, true);
            return;
        }
        if (optString.equals("close")) {
            com.byazt.qe.lg lgVar = this.m;
            if (lgVar != null) {
                lgVar.st();
            }
            com.byazt.vl.ax.st().l(this.re, l.optString("uttieUrl"));
        }
    }

    @Override // com.byazt.ty.k
    public void st(com.byazt.ty.mi miVar) {
        this.mi.vr().st();
        this.k = st();
        JSONObject m = m();
        this.eb = m;
        if (this.k != null && m != null) {
            ix(miVar);
            if (this.l != null) {
                l lVar = new l();
                this.v = lVar;
                lVar.st(true);
                this.v.st(l());
                com.byazt.lr.l eb = eb();
                this.ek = eb;
                if (eb != null && (eb instanceof com.byazt.dv.st)) {
                    ((l) this.v).st((FrameLayout) eb.lg());
                }
                com.byazt.lr.l re = re();
                this.e = re;
                if (re != null && (re instanceof com.byazt.svo.st)) {
                    ((l) this.v).ix((FrameLayout) re.lg());
                }
                ax axVar = this.v;
                if (axVar instanceof l) {
                    ((l) axVar).st(this.g);
                }
                this.dm.setTimerHolder(this.g);
                int y = this.l.y();
                int vr = this.l.vr();
                ArrayList arrayList = new ArrayList();
                this.jf = arrayList;
                st(this.l, arrayList);
                View lg = this.l.lg();
                ViewGroup viewGroup = (ViewGroup) lg.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(lg);
                }
                this.dm.addView(this.l.lg(), new FrameLayout.LayoutParams(y, vr));
                float wy = this.mi.wy();
                float mp = this.mi.mp();
                float l = tp.l(this.ix, wy);
                float l2 = tp.l(this.ix, mp);
                int k = tp.k(this.ix);
                int lg2 = (int) (tp.lg(this.ix) + tp.v(this.ix));
                float f = k;
                if (l > f) {
                    l = f;
                }
                float f2 = lg2;
                if (l2 > f2) {
                    l2 = f2;
                }
                if (mp <= 0.0f) {
                    this.dm.setLayoutParams(new FrameLayout.LayoutParams((int) l, -2));
                } else {
                    this.dm.setLayoutParams(new FrameLayout.LayoutParams((int) l, (int) l2));
                }
                if (mp <= 0.0f) {
                    this.dm.measure(View.MeasureSpec.makeMeasureSpec((int) l, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
                    int k2 = tp.k(this.ix, this.dm.getMeasuredWidth());
                    int k3 = tp.k(this.ix, this.dm.getMeasuredHeight());
                    this.v.st(k2);
                    this.v.ix(k3);
                } else {
                    this.v.st(tp.k(this.ix, l));
                    this.v.ix(tp.k(this.ix, l2));
                }
                if (this.f.get()) {
                    miVar.st(MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME, (String) null);
                    return;
                } else {
                    miVar.st(this.dm, this.v);
                    return;
                }
            }
            miVar.st(138, (String) null);
            return;
        }
        miVar.st(MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START, (String) null);
    }

    private void l(JSONObject jSONObject) {
        JSONObject optJSONObject;
        if (jSONObject == null || (optJSONObject = jSONObject.optJSONObject("params")) == null) {
            return;
        }
        com.byazt.ij.l.st(optJSONObject, this.ix, this.re);
    }

    private void ix(JSONObject jSONObject) {
        com.byazt.lr.l<View> lVar;
        com.byazt.lr.l k;
        if (jSONObject == null) {
            return;
        }
        String st = com.byazt.zt.ix.st(jSONObject.optString("type"), m());
        String st2 = com.byazt.zt.ix.st(jSONObject.optString("nodeId"), m());
        if (TextUtils.isEmpty(st2) || (lVar = this.l) == null || (k = lVar.ix(lVar).k(st2)) == null) {
            return;
        }
        if (TextUtils.equals(st, "onDismiss")) {
            k.ix(8);
        } else if (TextUtils.equals(st, "onShow")) {
            k.ix(0);
        } else if (TextUtils.equals(st, "haptic")) {
            l(jSONObject);
        }
    }

    public JSONObject st() {
        return this.mi.eb();
    }

    public void st(boolean z) {
        this.f.set(z);
    }

    @Override // com.byazt.pvb.f
    public void st(e eVar, f.ix ixVar, f.st stVar) {
        if (eVar == null) {
            return;
        }
        if (eVar.ix() == 18) {
            l(eVar, ixVar, stVar);
        } else if (eVar.ix() == 3) {
            k(eVar, ixVar, stVar);
        } else if (eVar.ix() == 9) {
            ix(eVar.l());
        } else if (eVar.ix() == 10) {
            st(eVar.l());
        } else if (eVar.ix() == 21) {
            ix(eVar);
        } else if (eVar.ix() == 19) {
            ix(eVar, ixVar, stVar);
            l(eVar);
        } else if (eVar.ix() == 20) {
            ix(eVar, ixVar, stVar);
        } else if (k(eVar)) {
            ix(eVar, ixVar, stVar);
        } else if (eVar.ix() == 22) {
            st(eVar);
        } else {
            st(eVar, ixVar, stVar, 0, false);
        }
        if (eVar.l() != null) {
            String optString = eVar.l().optString("next");
            try {
                if (TextUtils.isEmpty(optString)) {
                    return;
                }
                e eVar2 = new e();
                eVar2.st(1);
                eVar2.st(new JSONObject(optString));
                eVar2.st(this.l);
                st(eVar2, (f.ix) null, (f.st) null);
            } catch (JSONException unused) {
            }
        }
    }

    private void st(e eVar) {
        JSONObject l;
        if (eVar == null || (l = eVar.l()) == null) {
            return;
        }
        String optString = l.optString("type");
        String optString2 = l.optString("uchain");
        JSONObject optJSONObject = l.optJSONObject("params");
        JSONObject jSONObject = new JSONObject();
        if (optJSONObject != null) {
            Iterator<String> keys = optJSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                try {
                    jSONObject.put(next, com.byazt.zt.ix.st(optJSONObject.optString(next), m()));
                } catch (Throwable unused) {
                }
            }
        }
        if ("true".equals(optString2)) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            hashMap2.put("material_meta", this.re);
            HashMap hashMap3 = new HashMap();
            hashMap3.put("ugen_event_params", jSONObject);
            String ix = uh.ix(this.re);
            uh.z();
            com.byazt.cg.st.st(this.re, hashMap, optString, hashMap2, ix, hashMap3);
        }
    }

    private void st(JSONObject jSONObject) {
        com.byazt.lr.l<View> lVar;
        com.byazt.lr.l k;
        if (jSONObject == null) {
            return;
        }
        String st = com.byazt.zt.ix.st(jSONObject.optString("type"), m());
        String st2 = com.byazt.zt.ix.st(jSONObject.optString("nodeId"), m());
        if (TextUtils.isEmpty(st2) || (lVar = this.l) == null || (k = lVar.ix(lVar).k(st2)) == null) {
            return;
        }
        if (TextUtils.equals(st, "onShow")) {
            k.ix(0);
        } else if (TextUtils.equals(st, "onDismiss")) {
            k.ix(8);
        } else if (TextUtils.equals(st, "haptic")) {
            l(jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(e eVar, f.ix ixVar, f.st stVar, int i, boolean z) {
        com.byazt.lr.l st;
        int i2;
        int i3;
        String str;
        int i4;
        JSONObject y;
        CharSequence text;
        if (eVar == null || (st = eVar.st()) == null) {
            return;
        }
        JSONObject l = eVar.l();
        String st2 = com.byazt.zt.ix.st(l.optString("nodeId"), m());
        String st3 = com.byazt.zt.ix.st(l.optString("type"), m());
        if (TextUtils.equals(st3, "clickEvent")) {
            str = l.optString("subConvertLinkTag");
            i3 = l.optInt("dpaPosition", -1);
            i4 = 2;
        } else {
            if (TextUtils.equals(st3, "muteVideo")) {
                this.i = l.optString("muteSrc");
                this.p = l.optString("unmuteSrc");
                i2 = 5;
            } else if (TextUtils.equals(st3, "dislike")) {
                i2 = 3;
            } else if (TextUtils.equals(st3, dd.F)) {
                i2 = 6;
            } else if (TextUtils.equals(st3, "openPolicy")) {
                i2 = 7;
            } else if (TextUtils.equals(st3, "openAppPolicy")) {
                i2 = 9;
            } else if (TextUtils.equals(st3, "openAppPermission")) {
                i2 = 10;
            } else if (TextUtils.equals(st3, "close")) {
                i3 = -1;
                str = "";
                i4 = 8;
            } else if (TextUtils.equals(st3, "openAppFunctionDesc")) {
                i2 = 12;
            } else if (TextUtils.equals(st3, "videoControl") || TextUtils.equals(st3, "pauseVideo")) {
                i2 = 4;
            } else if (TextUtils.equals(st3, "openCommonUrl")) {
                i2 = 13;
            } else {
                if (TextUtils.equals(st3, "onDismiss")) {
                    com.byazt.lr.l k = eVar.st().ix(eVar.st()).k(st2);
                    if (k != null) {
                        k.ix(8);
                        return;
                    }
                    return;
                }
                if (TextUtils.equals(st3, "onShow")) {
                    com.byazt.lr.l k2 = eVar.st().ix(eVar.st()).k(st2);
                    if (k2 != null) {
                        k2.ix(0);
                        return;
                    }
                    return;
                }
                if (TextUtils.equals(st3, "haptic")) {
                    l(eVar.l());
                    return;
                }
                if (TextUtils.equals(st3, "closeWidget")) {
                    this.iy.eb();
                    return;
                } else if (TextUtils.equals(st3, br.b.C)) {
                    st.ix(8);
                    return;
                } else {
                    i3 = -1;
                    str = "";
                    i4 = 0;
                }
            }
            i3 = -1;
            i4 = i2;
            str = "";
        }
        x.st eb = new x.st().k(this.t.iy()).l(this.t.f()).ix(this.t.q()).st(this.t.g()).st(st.wy()).ix(this.t.ek()).st(this.t.e()).eb(str).eb(i3);
        JSONObject jSONObject = new JSONObject();
        if (i > 0) {
            try {
                jSONObject.put("convertActionType", i);
            } catch (Throwable unused) {
            }
        }
        View lg = st.lg();
        try {
            if ((lg instanceof TextView) && (text = ((TextView) lg).getText()) != null && text.toString().contains(c.g1.hnadsa)) {
                jSONObject.put("is_compliant_download", true);
            }
        } catch (JSONException unused2) {
        }
        try {
            if (this.re != null && this.x && l.optBoolean("uchain", false)) {
                jSONObject.put("uchain_event_name", st3);
            }
        } catch (JSONException unused3) {
        }
        try {
            ix ixVar2 = this.mi;
            if (ixVar2 != null && (y = ixVar2.y()) != null) {
                jSONObject.put("ugen_id", y.optString("ugen_id"));
            }
        } catch (JSONException unused4) {
        }
        try {
            String st4 = com.byazt.zt.ix.st(l.optString("webUrl"), m());
            String st5 = com.byazt.zt.ix.st(l.optString("webTitle"), m());
            jSONObject.put("openCommonWebUrl", st4);
            jSONObject.put("openCommonWebTitle", st5);
        } catch (JSONException unused5) {
        }
        if (z) {
            try {
                jSONObject.put("isLottieInternalClick", true);
            } catch (JSONException unused6) {
            }
        }
        eb.st(jSONObject);
        com.byazt.tmb.x st6 = eb.st();
        com.byazt.ty.dm dmVar = this.lg;
        if (dmVar != null) {
            dmVar.st(lg, i4, st6, -1);
        }
        if (ixVar == null || eVar.k() == null) {
            return;
        }
        ixVar.st(eVar.k());
    }

    public void st(dm dmVar) {
        this.iy = dmVar;
    }

    public void st(long j, long j2) {
        com.byazt.lr.l lVar = this.ek;
        if (lVar instanceof com.byazt.dv.st) {
            ((com.byazt.dv.st) lVar).st(j, j2);
        }
    }

    @Override // com.byazt.ez.k
    public void st(CharSequence charSequence, int i, int i2, boolean z) {
        com.byazt.lr.l<View> lVar = this.l;
        if (lVar == null) {
            return;
        }
        com.byazt.lr.l<View> k = lVar.k("count_down_skip_container");
        if (k != null && k.lg() != null) {
            k.lg().setVisibility(0);
        }
        com.byazt.lr.l<View> k2 = this.l.k("count_down");
        com.byazt.lr.l<View> k3 = this.l.k(dd.F);
        if ((k2 instanceof com.byazt.nlq.ix) && (k3 instanceof com.byazt.nlq.ix)) {
            if (i2 != 0) {
                ((com.byazt.nlq.ix) k2).v(((Object) charSequence) + "s ");
                return;
            }
            if (!TextUtils.equals(charSequence, "0") && !z) {
                ((com.byazt.nlq.ix) k2).v(((Object) charSequence) + "s ");
                com.byazt.nlq.ix ixVar = (com.byazt.nlq.ix) k3;
                ixVar.v("| 跳过");
                ixVar.lg().setVisibility(0);
                return;
            }
            ((com.byazt.nlq.ix) k2).lg().setVisibility(8);
            ((com.byazt.nlq.ix) k3).v("跳过");
        }
    }

    @Override // com.byazt.pvb.g
    public void st(com.byazt.lr.l lVar, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                return;
            }
            this.t.l(motionEvent.getRawX());
            this.t.k(motionEvent.getRawY());
            this.t.ix(System.currentTimeMillis());
            return;
        }
        this.t.eb((int) motionEvent.getRawX());
        this.t.re((int) motionEvent.getRawY());
        this.t.st(motionEvent.getRawX());
        this.t.ix(motionEvent.getRawY());
        this.t.st(System.currentTimeMillis());
        this.t.ix(motionEvent.getToolType(0));
        this.t.l(motionEvent.getDeviceId());
        this.t.k(motionEvent.getSource());
    }

    public void st(com.byazt.pvb.dm dmVar) {
        this.sl.add(dmVar);
    }
}
