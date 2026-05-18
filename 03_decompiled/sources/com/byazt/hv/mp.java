package com.byazt.hv;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.util.SparseArray;
import android.view.View;
import android.webkit.JavascriptInterface;
import com.alipay.sdk.sys.a;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.byazt.ax.mi;
import com.byazt.cr.gu;
import com.byazt.cr.j;
import com.byazt.cr.rt;
import com.byazt.cr.yq;
import com.byazt.hd.ab;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.pw.BaseConstants;
import com.byazt.qc.SSWebView;
import com.byazt.rv.k;
import com.byazt.tmb.id;
import com.byazt.tmb.x;
import com.byazt.tmb.zw;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.AttributionReporter;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.openalliance.ad.constant.ba;
import com.huawei.openalliance.ad.constant.br;
import com.huawei.openalliance.ad.constant.dd;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 26, 77})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mp implements com.byazt.qz.ix, ab.st, com.byazt.ii.l {
    public static final Map<String, Boolean> l;
    public static volatile boolean s;

    /* renamed from: a, reason: collision with root package name */
    public List<JSONObject> f3790a;
    public HashMap<String, lg> ab;
    public WeakReference<com.byazt.aji.e> an;
    public String ax;
    public JSONObject b;
    public com.byazt.uq.st by;
    public JSONObject c;
    public String dm;
    public WeakReference<com.byazt.ww.re> ds;
    public WeakReference<com.byazt.ww.ix> dw;
    public SoftReference<com.byazt.ty.v> f;
    public JSONObject g;
    public WeakReference<com.byazt.ww.l> gi;
    public WeakReference<com.byazt.ww.st> i;
    public WeakReference<com.byazt.sfz.ix> ja;
    public WeakReference<com.byazt.ii.eb> jf;
    public com.byazt.gx.ix jz;
    public WeakReference<SSWebView> k;
    public WeakReference<View> lg;
    public String m;
    public com.byazt.ii.k mi;
    public WeakReference<com.byazt.qe.m> nh;
    public mi.st oj;
    public WeakReference<com.byazt.ww.eb> p;
    public AtomicBoolean px;
    public WeakReference<com.byazt.ww.mi> qj;
    public final WeakReference<Context> re;
    public String sl;
    public Map<String, Object> st;
    public zw t;
    public boolean tp;
    public String ut;
    public int v;
    public com.byazt.se.iy vr;
    public WeakReference<com.byazt.ih.st> x;
    public com.byazt.mh.st y;
    public boolean yq;
    public List<zw> z;
    public boolean ix = false;
    public boolean ek = false;
    public boolean e = true;
    public boolean iy = true;
    public final com.byazt.aji.sl q = new com.byazt.aji.sl();
    public boolean wy = false;
    public boolean mp = false;
    public boolean j = false;
    public boolean uh = false;
    public boolean zw = false;
    public boolean gu = false;
    public boolean rt = false;
    public byte sp = -1;
    public final Map<String, com.byazt.sv.l> au = new ConcurrentHashMap();
    public com.byazt.hd.ab eb = new com.byazt.hd.ab(Looper.getMainLooper(), this);

    @com.byazt.od.st(st = {0, 1, 26, 575})
    public static class st {
        public int eb;
        public String ix;
        public JSONObject k;
        public String l;
        public String st;
    }

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        l = concurrentHashMap;
        Boolean bool = Boolean.TRUE;
        concurrentHashMap.put("log_event", bool);
        concurrentHashMap.put("private", bool);
        concurrentHashMap.put("dispatch_message", bool);
        concurrentHashMap.put("custom_event", bool);
        concurrentHashMap.put("log_event_v3", bool);
        s = false;
    }

    public mp(Context context) {
        this.re = new WeakReference<>(context);
        uh.dm();
    }

    private boolean a() {
        zw zwVar = this.t;
        if (zwVar == null || zwVar.we() == null || com.byazt.iv.x.ix(this.t) || this.wy || this.t.we().optInt("parent_type") != 2) {
            return false;
        }
        int v = uh.v(this.t);
        if (v != 8 && v != 7) {
            return false;
        }
        this.wy = true;
        return true;
    }

    private boolean an() {
        return this.nh != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        Context context;
        List<zw> list = this.z;
        if (list == null || list.size() <= 0) {
            return;
        }
        this.ab = new HashMap<>();
        WeakReference<SSWebView> weakReference = this.k;
        SSWebView sSWebView = weakReference != null ? weakReference.get() : null;
        WeakReference<Context> weakReference2 = this.re;
        if (weakReference2 == null || (context = weakReference2.get()) == null) {
            return;
        }
        for (zw zwVar : this.z) {
            this.ab.put(zwVar.yj(), new lg(context, zwVar, sSWebView, this.ut));
        }
    }

    private void ek(JSONObject jSONObject) {
        WeakReference<com.byazt.ww.ix> weakReference = this.dw;
        if (weakReference == null || jSONObject == null || weakReference.get() == null) {
            return;
        }
        this.dw.get().st(jSONObject.optBoolean("isRenderSuc", false), jSONObject.optInt("code", -1), jSONObject.optString("msg", ""));
    }

    private void gu() {
        WeakReference<com.byazt.ww.mi> weakReference = this.qj;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.qj.get().st();
    }

    private boolean j() {
        return dm.iy().rt();
    }

    private void ja() {
        if (this.mi == null) {
            this.mi = com.byazt.ii.ix.st(this, this.t, this.zw);
        }
    }

    private void jz() {
        id xv;
        Context context;
        zw zwVar = this.t;
        if (zwVar != null && (xv = zwVar.xv()) != null && xv.ix() == 1 && xv.re() == 1) {
            ja();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("data", new JSONObject());
            } catch (Throwable unused) {
            }
            WeakReference<Context> weakReference = this.re;
            if (weakReference == null || (context = weakReference.get()) == null) {
                return;
            }
            this.mi.st(context, jSONObject, this.m, this.v, this.ek, true);
            st(jSONObject, false);
        }
    }

    private JSONObject oj() {
        return st(this.t, this.px);
    }

    private void rt() {
        WeakReference<com.byazt.ww.mi> weakReference = this.qj;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.qj.get().ix();
    }

    private JSONObject tp() {
        View view;
        SSWebView sSWebView;
        try {
            view = this.lg.get();
            sSWebView = this.k.get();
        } catch (Throwable unused) {
        }
        if (view == null || sSWebView == null) {
            com.byazt.hd.ax.k("TTAndroidObject", "setCloseButtonInfo error closeButton is null");
            return null;
        }
        int[] ix = tp.ix(view);
        int[] ix2 = tp.ix(sSWebView);
        if (ix != null && ix2 != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("x", tp.k(jf.getContext(), ix[0] - ix2[0]));
            jSONObject.put("y", tp.k(jf.getContext(), ix[1] - ix2[1]));
            jSONObject.put(IAdInterListener.AdReqParam.WIDTH, tp.k(jf.getContext(), view.getWidth()));
            jSONObject.put("h", tp.k(jf.getContext(), view.getHeight()));
            jSONObject.put("isExist", true);
            return jSONObject;
        }
        com.byazt.hd.ax.k("TTAndroidObject", "setCloseButtonInfo error position or webViewPosition is null");
        return null;
    }

    private com.byazt.pn.l uh() {
        WeakReference<SSWebView> weakReference = this.k;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    private void yq() {
        zw zwVar;
        WeakReference<SSWebView> weakReference = this.k;
        if (weakReference == null || weakReference.get() == null || (zwVar = this.t) == null) {
            return;
        }
        int cz = zwVar.cz();
        int fc = this.t.fc();
        int ph = this.t.ph();
        int eu = this.t.eu();
        int wd = this.t.wd();
        JSONObject vg = this.t.vg();
        JSONObject pj = this.t.pj();
        JSONObject bh = this.t.bh();
        this.k.get().setShakeValue(cz);
        this.k.get().setDeepShakeValue(fc);
        this.k.get().setWriggleValue(ph);
        this.k.get().setTwistConfig(vg);
        this.k.get().setShakeInteractConf(pj);
        this.k.get().setTwistInteractConf(bh);
        this.k.get().setCalculationMethod(eu);
        this.k.get().setCalculationTwistMethod(wd);
    }

    private static List<String> zw() {
        return Arrays.asList("appInfo", "adInfo", "getTemplateInfo", "getTeMaiAds");
    }

    public void ab() {
        com.byazt.ii.k kVar = this.mi;
        if (kVar != null) {
            kVar.ix();
        }
        this.uh = false;
    }

    @Override // com.byazt.qz.ix
    @JavascriptInterface
    public void adAnalysisData(String str) {
    }

    @Override // com.byazt.qz.ix
    @JavascriptInterface
    public String adInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject = t();
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    @Override // com.byazt.qz.ix
    @JavascriptInterface
    public String appInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            st(jSONObject, uh.v(this.t));
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    public void ax() {
        WeakReference<com.byazt.ww.l> weakReference = this.gi;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.gi.get().st();
    }

    public byte by() {
        return this.sp;
    }

    public void c() {
        zw zwVar = this.t;
        if (zwVar == null) {
            return;
        }
        com.byazt.iv.mi.ix(zwVar, this.re.get(), qj());
    }

    @Override // com.byazt.qz.ix
    @JavascriptInterface
    public void changeVideoState(final String str) {
        com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.hv.mp.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    mp.this.re(new JSONObject(str));
                } catch (Exception e) {
                    com.byazt.hd.ax.st(e);
                }
            }
        });
    }

    @Override // com.byazt.qz.ix
    @JavascriptInterface
    public void clickEvent(final String str) {
        com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.hv.mp.7
            @Override // java.lang.Runnable
            public void run() {
                try {
                    mp.this.lg(new JSONObject(str));
                } catch (Exception e) {
                    com.byazt.hd.ax.st(e);
                }
            }
        });
    }

    public void dm(boolean z) {
        this.rt = z;
    }

    public void dw() {
        zw zwVar = this.t;
        if (zwVar == null) {
            return;
        }
        com.byazt.iv.mi.l(zwVar, this.re.get(), qj());
    }

    @Override // com.byazt.qz.ix
    @JavascriptInterface
    public void dynamicTrack(String str) {
        try {
            v(new JSONObject(str));
        } catch (Exception unused) {
        }
    }

    public void e() {
        com.byazt.vl.ax.st().k(this.t, "stats_reward_full_deal_skip_video");
        this.q.re();
    }

    public int eb(boolean z) {
        if (!this.uh && com.byazt.tmb.vr.st(this.t) != 0 && z) {
            return 2;
        }
        if (this.yq) {
            return 1;
        }
        return this.tp ? com.byazt.tmb.vr.st(this.t) == 2 ? 2 : 1 : com.byazt.tmb.vr.st(this.t) == 0 ? 1 : 2;
    }

    public void f() {
        this.q.k();
    }

    public void g() {
        WeakReference<com.byazt.ih.st> weakReference = this.x;
        if (weakReference == null || weakReference.get() == null) {
            this.q.m();
        } else {
            this.x.get().st();
        }
    }

    public Context getContext() {
        return this.re.get();
    }

    @Override // com.byazt.qz.ix
    @JavascriptInterface
    public String getCurrentVideoState() {
        JSONObject jSONObject = new JSONObject();
        e(jSONObject);
        return jSONObject.toString();
    }

    @Override // com.byazt.qz.ix
    @JavascriptInterface
    public String getData(String str) {
        if (TextUtils.isEmpty(str)) {
            return this.g.toString();
        }
        try {
            JSONObject st2 = com.byazt.yj.ix.st(this.g, new JSONObject(str));
            return st2 == null ? this.g.toString() : st2.toString();
        } catch (Exception unused) {
            return this.g.toString();
        }
    }

    @Override // com.byazt.qz.ix
    @JavascriptInterface
    public String getTemplateInfo() {
        ix("getTemplateInfo", true);
        try {
            ek();
            ix("getTemplateInfo", false);
            return this.g.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public JSONObject gi() {
        JSONObject jSONObject = new JSONObject();
        zw zwVar = this.t;
        if (zwVar == null) {
            return jSONObject;
        }
        String h = zwVar.h();
        if (TextUtils.isEmpty(h)) {
            return jSONObject;
        }
        try {
            return new JSONObject(h);
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
            return jSONObject;
        }
    }

    public void i() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("material", st(this.z));
            ix("materialMeta", jSONObject);
        } catch (Exception unused) {
        }
    }

    @Override // com.byazt.qz.ix
    @JavascriptInterface
    public void initRenderFinish() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.byazt.hv.mp.9
            @Override // java.lang.Runnable
            public void run() {
                if (mp.this.by != null) {
                    com.byazt.uq.st unused = mp.this.by;
                }
            }
        });
    }

    public void iy() {
        this.q.mi();
    }

    public void jf() {
        st((JSONObject) null, new com.byazt.ww.k() { // from class: com.byazt.hv.mp.12
            @Override // com.byazt.ww.k
            public void st(boolean z, List<zw> list, boolean z2) {
                mp.this.z = list;
                mp.this.b();
                mp.this.i();
            }
        });
    }

    public boolean lg() {
        zw zwVar = this.t;
        return zwVar != null && zwVar.ja();
    }

    public WeakReference<com.byazt.ww.eb> m() {
        return this.p;
    }

    public boolean mi() {
        return this.gu;
    }

    public void mp() {
        WeakReference<com.byazt.ww.eb> weakReference = this.p;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.p.get().st();
    }

    @Override // com.byazt.qz.ix
    @JavascriptInterface
    public void muteVideo(final String str) {
        com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.hv.mp.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    mp.this.eb(new JSONObject(str));
                } catch (Exception e) {
                    com.byazt.hd.ax.st(e);
                }
            }
        });
    }

    public boolean p() {
        return this.j;
    }

    public void q() {
        this.q.eb();
    }

    public String qj() {
        return uh.st(this.v);
    }

    public com.byazt.se.iy re() {
        return this.vr;
    }

    @Override // com.byazt.qz.ix
    @JavascriptInterface
    public void renderDidFinish(String str) {
        try {
            m(new JSONObject(str));
        } catch (Exception unused) {
        }
    }

    @Override // com.byazt.qz.ix
    @JavascriptInterface
    public void requestPauseVideo(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.q.st(jSONObject.optInt(CrashHianalyticsData.TIME), jSONObject.optString("flag"));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("state_type", 2);
            jSONObject2.put("jsb_name", "requestPauseVideo");
            com.byazt.vl.ax.st().st(this.t, jSONObject2);
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
    }

    @Override // com.byazt.qz.ix
    @JavascriptInterface
    public void skipVideo() {
        com.byazt.vl.ax.st().k(this.t, "stats_reward_full_call_skip_video");
        com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.hv.mp.8
            @Override // java.lang.Runnable
            public void run() {
                mp.this.e();
            }
        });
    }

    public JSONObject sl() {
        return this.b;
    }

    public JSONObject t() throws Exception {
        return com.byazt.yj.ix.st(this.t, this.ax);
    }

    public void ut() {
        if (this.q.v() != null) {
            this.q.v().dm();
        }
    }

    public boolean v() {
        return this.ix;
    }

    public void vr() {
        WeakReference<com.byazt.ww.re> weakReference = this.ds;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.ds.get().st();
    }

    public void wy() {
        eb();
        com.byazt.ii.k kVar = this.mi;
        if (kVar != null) {
            kVar.l();
        }
        for (com.byazt.sv.l lVar : this.au.values()) {
            if (lVar != null) {
                lVar.l();
            }
        }
        this.au.clear();
        WeakReference<SSWebView> weakReference = this.k;
        if (weakReference != null) {
            weakReference.clear();
        }
        WeakReference<View> weakReference2 = this.lg;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        WeakReference<Context> weakReference3 = this.re;
        if (weakReference3 != null) {
            weakReference3.clear();
        }
        this.by = null;
        this.jz = null;
    }

    public boolean x() {
        zw zwVar = this.t;
        return zwVar != null && com.byazt.tmb.g.sl(zwVar) == 1;
    }

    public int y() {
        if (this.q.v() == null) {
            return 0;
        }
        return this.q.v().l();
    }

    public void z() {
        com.byazt.ii.k kVar = this.mi;
        if (kVar != null) {
            kVar.st();
        }
        if (a()) {
            jf();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f(JSONObject jSONObject) {
        return jSONObject.has("borderRadiusTopLeft") && jSONObject.has("borderRadiusBottomLeft") && jSONObject.has("borderRadiusTopRight") && jSONObject.has("borderRadiusBottomRight");
    }

    private int iy(JSONObject jSONObject) {
        if (jSONObject == null) {
            return -1;
        }
        return jSONObject.optInt("forceShowDownloadDialog", -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jf(JSONObject jSONObject) {
        com.byazt.pn.l uh = uh();
        if (uh != null) {
            com.byazt.hd.t.st(uh, "javascript:ToutiaoJSBridge._handleMessageFromToutiao(" + jSONObject.toString() + ")");
        }
    }

    private void q(JSONObject jSONObject) {
        WeakReference<com.byazt.ii.eb> weakReference;
        com.byazt.ii.eb ebVar;
        if (jSONObject == null || (weakReference = this.jf) == null || (ebVar = weakReference.get()) == null) {
            return;
        }
        try {
            JSONArray optJSONArray = jSONObject.optJSONArray("temaiProductIds");
            if (optJSONArray == null || optJSONArray.length() <= 0) {
                ebVar.st(false, null);
            } else {
                ebVar.st(true, optJSONArray);
            }
        } catch (Exception unused) {
            ebVar.st(false, null);
        }
    }

    public zw dm() {
        return this.t;
    }

    public boolean k() {
        WeakReference<SSWebView> weakReference = this.k;
        if (weakReference == null || weakReference.get() == null) {
            return false;
        }
        return this.k.get().H_();
    }

    public com.byazt.qe.m l() {
        WeakReference<com.byazt.qe.m> weakReference = this.nh;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public void lg(boolean z) {
        this.ix = z;
    }

    public void m(final JSONObject jSONObject) {
        com.byazt.mh.st stVar = this.y;
        if (stVar != null) {
            stVar.l(jSONObject);
        }
        com.byazt.id.mi.ix(new com.byazt.id.lg("renderDidFinish") { // from class: com.byazt.hv.mp.10
            @Override // java.lang.Runnable
            public void run() {
                int i;
                double d;
                double d2;
                boolean z;
                double d3;
                double d4;
                double d5;
                double d6;
                double d7;
                if (mp.this.f == null || mp.this.f.get() == null || jSONObject == null || mp.this.re == null) {
                    return;
                }
                com.byazt.ty.ax axVar = new com.byazt.ty.ax();
                axVar.st(1);
                try {
                    boolean optBoolean = jSONObject.optBoolean("isRenderSuc");
                    JSONObject optJSONObject = jSONObject.optJSONObject("AdSize");
                    if (optJSONObject != null) {
                        d = optJSONObject.optDouble("width");
                        d2 = optJSONObject.optDouble("height");
                    } else {
                        d = 0.0d;
                        d2 = 0.0d;
                    }
                    JSONObject optJSONObject2 = jSONObject.optJSONObject("videoInfo");
                    if (optJSONObject2 != null) {
                        float f = ((Context) mp.this.re.get()).getResources().getDisplayMetrics().density;
                        float f2 = Resources.getSystem().getDisplayMetrics().density;
                        double optDouble = optJSONObject2.optDouble("x");
                        z = optBoolean;
                        double optDouble2 = optJSONObject2.optDouble("y");
                        d4 = d2;
                        double optDouble3 = optJSONObject2.optDouble("width");
                        double optDouble4 = optJSONObject2.optDouble("height");
                        if (mp.this.f(optJSONObject2)) {
                            d3 = d;
                            double optDouble5 = optJSONObject2.optDouble("borderRadiusTopLeft");
                            d6 = optDouble4;
                            double optDouble6 = optJSONObject2.optDouble("borderRadiusTopRight");
                            d7 = optDouble3;
                            double optDouble7 = optJSONObject2.optDouble("borderRadiusBottomLeft");
                            d5 = optDouble2;
                            double optDouble8 = optJSONObject2.optDouble("borderRadiusBottomRight");
                            if (jf.ix().fm()) {
                                axVar.st(tp.ix(f, tp.st(f2, (float) optDouble5)));
                                axVar.ix(tp.ix(f, tp.st(f2, (float) optDouble6)));
                                axVar.l(tp.ix(f, tp.st(f2, (float) optDouble7)));
                                axVar.k(tp.ix(f, tp.st(f2, (float) optDouble8)));
                            } else {
                                axVar.st((float) optDouble5);
                                axVar.ix((float) optDouble6);
                                axVar.l((float) optDouble7);
                                axVar.k((float) optDouble8);
                            }
                        } else {
                            d5 = optDouble2;
                            d6 = optDouble4;
                            d3 = d;
                            d7 = optDouble3;
                        }
                        if (jf.ix().fm()) {
                            axVar.l(tp.ix(f, tp.st(f2, (float) optDouble)));
                            axVar.k(tp.ix(f, tp.st(f2, (float) d5)));
                            axVar.eb(tp.ix(f, tp.st(f2, (float) d7)));
                            axVar.re(tp.ix(f, tp.st(f2, (float) d6)));
                        } else {
                            axVar.l(optDouble);
                            axVar.k(d5);
                            axVar.eb(d7);
                            axVar.re(d6);
                        }
                    } else {
                        z = optBoolean;
                        d3 = d;
                        d4 = d2;
                    }
                } catch (Exception unused) {
                    i = 101;
                }
                try {
                    String optString = jSONObject.optString("msg", mi.st(101));
                    int optInt = jSONObject.optInt("code", 101);
                    axVar.st(z);
                    axVar.st(d3);
                    axVar.ix(d4);
                    axVar.st(optString);
                    axVar.ix(optInt);
                    ((com.byazt.ty.v) mp.this.f.get()).st(axVar);
                } catch (Exception unused2) {
                    i = 101;
                    axVar.ix(i);
                    axVar.st(mi.st(i));
                    ((com.byazt.ty.v) mp.this.f.get()).st(axVar);
                }
            }
        });
    }

    public void mi(boolean z) {
        this.gu = z;
    }

    public mp re(boolean z) {
        this.mp = z;
        return this;
    }

    public boolean sl(JSONObject jSONObject) {
        try {
            jSONObject.put("creatives", st(this.z));
        } catch (Exception unused) {
        }
        return true;
    }

    public JSONObject t(JSONObject jSONObject) {
        com.byazt.cy.ix tf;
        if (this.st != null) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                JSONObject jSONObject2 = new JSONObject();
                String optString = jSONObject.optString(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, null);
                if (optString != null) {
                    jSONObject2 = new JSONObject(optString);
                }
                if (z.dm()) {
                    try {
                        zw zwVar = this.t;
                        if (zwVar != null && (tf = zwVar.tf()) != null) {
                            String t = tf.t();
                            if (!TextUtils.isEmpty(t)) {
                                jSONObject2.putOpt("media_extra", t);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                for (Map.Entry<String, Object> entry : this.st.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
            } catch (Exception e) {
                com.byazt.hd.ax.l(e.toString());
            }
        }
        return jSONObject;
    }

    public void v(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            Uri parse = Uri.parse(jSONObject.optString("trackData"));
            if ("bytedance".equals(parse.getScheme().toLowerCase())) {
                com.byazt.iv.p.st(parse, this);
            }
        } catch (Exception unused) {
        }
    }

    private boolean e(JSONObject jSONObject) {
        if (this.q.v() != null && jSONObject != null) {
            double st2 = this.q.v().st();
            int ix = this.q.v().ix();
            try {
                jSONObject.put("currentTime", st2 / 1000.0d);
                jSONObject.put(CommonConstant.ReqAccessTokenParam.STATE_LABEL, ix);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public void ax(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.dm = jSONObject.optString(ba.D);
        this.m = jSONObject.optString("log_extra");
    }

    public void dm(JSONObject jSONObject) {
        double d;
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        double d7;
        String str;
        String str2;
        double d8;
        double d9;
        if (jSONObject == null) {
            return;
        }
        try {
            String optString = jSONObject.optString("adId");
            int optInt = jSONObject.optInt("areaType", 1);
            String optString2 = jSONObject.optString("subConvertLinkTag");
            int optInt2 = jSONObject.optInt("dpaPosition", -1);
            String optString3 = jSONObject.optString("clickAreaType");
            JSONObject optJSONObject = jSONObject.optJSONObject("clickInfo");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("is_compliant_download", jSONObject.optBoolean("is_compliant_download"));
            jSONObject2.put("convertActionType", jSONObject.optInt("convertActionType", Integer.MIN_VALUE));
            double d10 = -1.0d;
            if (optJSONObject != null) {
                double optDouble = optJSONObject.optDouble("down_x", -1.0d);
                double optDouble2 = optJSONObject.optDouble("down_y", -1.0d);
                double optDouble3 = optJSONObject.optDouble("up_x", -1.0d);
                double optDouble4 = optJSONObject.optDouble("up_y", -1.0d);
                double optDouble5 = optJSONObject.optDouble("down_time", -1.0d);
                double optDouble6 = optJSONObject.optDouble("up_time", -1.0d);
                double optDouble7 = optJSONObject.optDouble("button_x", -1.0d);
                double optDouble8 = optJSONObject.optDouble("button_y", -1.0d);
                double optDouble9 = optJSONObject.optDouble("button_width", -1.0d);
                d7 = optJSONObject.optDouble("button_height", -1.0d);
                str = optString;
                d10 = optDouble;
                d = optDouble2;
                d8 = optDouble3;
                d2 = optDouble5;
                d3 = optDouble6;
                d4 = optDouble7;
                d5 = optDouble8;
                d6 = optDouble9;
                str2 = optString2;
                d9 = optDouble4;
            } else {
                d = -1.0d;
                d2 = -1.0d;
                d3 = -1.0d;
                d4 = -1.0d;
                d5 = -1.0d;
                d6 = -1.0d;
                d7 = -1.0d;
                str = optString;
                str2 = optString2;
                d8 = -1.0d;
                d9 = -1.0d;
            }
            com.byazt.tmb.x st2 = new x.st().k((int) d10).l((int) d).ix((int) d8).st((int) d9).ix((long) d2).st((long) d3).st((int) d4).ix((int) d5).l((int) d6).k((int) d7).st(optString3).st(true).st(jSONObject2).st((SparseArray<k.st>) null).eb(str2).eb(optInt2).st();
            SoftReference<com.byazt.ty.v> softReference = this.f;
            if (softReference != null && softReference.get() != null) {
                this.f.get().ix(null, optInt, st2, mi(jSONObject));
            }
            st(str, optInt, st2);
        } catch (Exception unused) {
            SoftReference<com.byazt.ty.v> softReference2 = this.f;
            if (softReference2 == null || softReference2.get() == null) {
                return;
            }
            this.f.get().ix(null, -1, null, 0);
        }
    }

    public JSONObject ix() {
        WeakReference<com.byazt.qe.m> weakReference = this.nh;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.nh.get().getCreativeVideoViewInfo();
    }

    public void lg(JSONObject jSONObject) {
        mp mpVar;
        double d;
        double d2;
        double d3;
        double d4;
        double d5;
        String str;
        int i;
        String str2;
        String str3;
        String str4;
        int i2;
        double d6;
        double d7;
        double d8;
        double d9;
        SoftReference<com.byazt.ty.v> softReference;
        if (jSONObject == null) {
            return;
        }
        try {
            String optString = jSONObject.optString("adId");
            int optInt = jSONObject.optInt("areaType", 1);
            String optString2 = jSONObject.optString("clickAreaType");
            String optString3 = jSONObject.optString("clickAreaId");
            JSONObject optJSONObject = jSONObject.optJSONObject("clickInfo");
            String optString4 = jSONObject.optString("subConvertLinkTag");
            int optInt2 = jSONObject.optInt("dpaPosition", -1);
            JSONObject jSONObject2 = new JSONObject();
            com.byazt.tmb.iy.st(jSONObject.optString("clickScene"));
            jSONObject2.put("convertActionType", jSONObject.optInt("convertActionType", Integer.MIN_VALUE));
            jSONObject2.put("live_saas_param_interaction_type", jSONObject.optInt("live_saas_param_interaction_type", -1));
            jSONObject2.put("is_compliant_download", jSONObject.optBoolean("is_compliant_download"));
            double d10 = -1.0d;
            if (optJSONObject != null) {
                double optDouble = optJSONObject.optDouble("down_x", -1.0d);
                double optDouble2 = optJSONObject.optDouble("down_y", -1.0d);
                double optDouble3 = optJSONObject.optDouble("up_x", -1.0d);
                double optDouble4 = optJSONObject.optDouble("up_y", -1.0d);
                double optDouble5 = optJSONObject.optDouble("down_time", -1.0d);
                double optDouble6 = optJSONObject.optDouble("up_time", -1.0d);
                double optDouble7 = optJSONObject.optDouble("button_x", -1.0d);
                double optDouble8 = optJSONObject.optDouble("button_y", -1.0d);
                double optDouble9 = optJSONObject.optDouble("button_width", -1.0d);
                d5 = optJSONObject.optDouble("button_height", -1.0d);
                d10 = optDouble;
                d2 = optDouble2;
                d = optDouble5;
                d3 = optDouble8;
                d4 = optDouble9;
                str = optString;
                i = optInt;
                d6 = optDouble4;
                str2 = optString2;
                str3 = optString3;
                d7 = optDouble3;
                d8 = optDouble7;
                str4 = optString4;
                i2 = optInt2;
                d9 = optDouble6;
            } else {
                d = -1.0d;
                d2 = -1.0d;
                d3 = -1.0d;
                d4 = -1.0d;
                d5 = -1.0d;
                str = optString;
                i = optInt;
                str2 = optString2;
                str3 = optString3;
                str4 = optString4;
                i2 = optInt2;
                d6 = -1.0d;
                d7 = -1.0d;
                d8 = -1.0d;
                d9 = -1.0d;
            }
            try {
                com.byazt.tmb.x st2 = new x.st().k((float) d10).l((float) d2).ix((float) d7).st((float) d6).ix((long) d).st((long) d9).st((int) d8).ix((int) d3).l((int) d4).k((int) d5).st(str2).ix(str3).st(true).st((SparseArray<k.st>) null).st(jSONObject2).eb(str4).eb(i2).st();
                mpVar = this;
                int i3 = i;
                try {
                    if (!mpVar.st(str, i3, st2) && (softReference = mpVar.f) != null && softReference.get() != null) {
                        mpVar.f.get().st(null, i3, st2, iy(jSONObject));
                    } else {
                        jz();
                    }
                } catch (Exception unused) {
                    SoftReference<com.byazt.ty.v> softReference2 = mpVar.f;
                    if (softReference2 != null && softReference2.get() != null) {
                        mpVar.f.get().st(null, -1, null, -1);
                    } else {
                        jz();
                    }
                }
            } catch (Exception unused2) {
                mpVar = this;
            }
        } catch (Exception unused3) {
            mpVar = this;
        }
    }

    public int mi(JSONObject jSONObject) {
        if (jSONObject.optBoolean("interactShowDownloadDialog", false)) {
            this.t.l(true);
            return 2;
        }
        if (jSONObject.optInt("downloadDialogStatus") != 1) {
            return 0;
        }
        if (this.t.or().st() == 2) {
            this.t.l(true);
        }
        return 1;
    }

    public void re(JSONObject jSONObject) {
        if (this.q.v() == null || jSONObject == null) {
            return;
        }
        try {
            int optInt = jSONObject.optInt("stateType", -1);
            this.q.v().st(optInt);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("jsb_name", "changeVideoState");
            jSONObject2.put("state_type", optInt);
            com.byazt.vl.ax.st().st(this.t, jSONObject2);
        } catch (Exception unused) {
        }
    }

    private void g(final JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            jf(jSONObject);
        } else {
            q.re().post(new Runnable() { // from class: com.byazt.hv.mp.2
                @Override // java.lang.Runnable
                public void run() {
                    mp.this.jf(jSONObject);
                }
            });
        }
    }

    public void k(boolean z) {
        this.tp = z;
    }

    public void l(boolean z) {
        this.yq = z;
        this.uh = z;
    }

    public void sl(boolean z) {
        this.px = new AtomicBoolean(z);
    }

    public static void ix(boolean z) {
        s = z;
    }

    public mp k(String str) {
        this.m = str;
        return this;
    }

    public void m(boolean z) {
        this.j = z;
    }

    public static JSONArray st(List<zw> list) {
        JSONArray jSONArray = new JSONArray();
        if (list == null) {
            return jSONArray;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            jSONArray.put(list.get(i).cb());
        }
        return jSONArray;
    }

    public void eb() {
        com.byazt.se.iy iyVar = this.vr;
        if (iyVar == null) {
            return;
        }
        iyVar.st();
        this.vr = null;
    }

    public mp ix(SSWebView sSWebView) {
        this.k = new WeakReference<>(sSWebView);
        return this;
    }

    public mp k(JSONObject jSONObject) {
        this.g = jSONObject;
        return this;
    }

    public mp l(String str) {
        this.ax = str;
        return this;
    }

    public mp ix(String str) {
        this.dm = str;
        return this;
    }

    public void k(int i) {
        this.q.ix(i);
    }

    public mp l(int i) {
        this.v = i;
        return this;
    }

    public void v(boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("visibleState", !z ? 1 : 0);
        } catch (Exception e) {
            com.byazt.hd.ax.k("TTAndroidObject", e.getMessage());
        }
        eb("visibleStateChange", jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(String str, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__msg_type", br.f.L);
            jSONObject2.put("__callback_id", str);
            if (jSONObject != null) {
                jSONObject2.put("__params", jSONObject);
            }
            g(jSONObject2);
        } catch (Exception unused) {
        }
    }

    public JSONObject ek() {
        JSONObject jSONObject = this.g;
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (Exception unused) {
            }
        }
        if (this.t != null) {
            jSONObject.put(a.j, oj());
            jSONObject.put("extension", this.t.hp());
        }
        this.g = jSONObject;
        return jSONObject;
    }

    public mp ix(List<JSONObject> list) {
        this.f3790a = list;
        return this;
    }

    public mp l(List<zw> list) {
        this.z = list;
        return this;
    }

    public com.byazt.sv.l mi(String str) {
        return this.au.get(str);
    }

    public mp eb(String str) {
        this.sl = str;
        return this;
    }

    public mp ix(int i) {
        this.ek = true;
        return this;
    }

    public void l(JSONObject jSONObject) {
        com.byazt.mh.st stVar;
        if (jSONObject == null || (stVar = this.y) == null) {
            return;
        }
        stVar.k(jSONObject);
    }

    public void eb(JSONObject jSONObject) {
        if (this.q.v() == null || jSONObject == null) {
            return;
        }
        try {
            this.q.v().st(jSONObject.optBoolean(dd.C, false));
        } catch (Exception unused) {
        }
    }

    public void ix(JSONObject jSONObject) {
        this.b = jSONObject;
    }

    public boolean re(String str) {
        return TextUtils.isEmpty(str) || !"click_other".equals(str) || x();
    }

    public mp st(String str) {
        this.ut = str;
        return this;
    }

    public boolean ix(zw zwVar) {
        WeakReference<com.byazt.aji.e> weakReference;
        com.byazt.aji.e eVar;
        if (zwVar != null && (weakReference = this.an) != null && (eVar = weakReference.get()) != null) {
            eVar.ix(zwVar);
        }
        return false;
    }

    public void l(zw zwVar) {
        this.q.st(zwVar);
    }

    public mp st(boolean z) {
        this.zw = z;
        return this;
    }

    public void l(String str, JSONObject jSONObject) {
        try {
            com.byazt.se.iy iyVar = this.vr;
            if (iyVar != null) {
                iyVar.st(str, (String) jSONObject);
            }
        } catch (Throwable th) {
            com.byazt.hd.ax.l("TTAndroidObject", "sendJsMsg2020 error", th);
        }
    }

    public mp st(SSWebView sSWebView) {
        com.byazt.hd.ax.k("webviewpool", "===useJsb2 webView hashCode:" + sSWebView.hashCode());
        com.byazt.se.iy ix = com.byazt.se.iy.st(sSWebView).st(new com.byazt.sj.st()).st("ToutiaoJSBridge").st(new com.byazt.se.sl() { // from class: com.byazt.hv.mp.1
            @Override // com.byazt.se.sl
            public <T> T st(String str, Type type) {
                return null;
            }

            @Override // com.byazt.se.sl
            public <T> String st(T t) {
                return null;
            }
        }).st(j()).ix(true).st().ix();
        this.vr = ix;
        com.byazt.cr.c.st(ix, this);
        com.byazt.cr.re.st(this.vr, this);
        com.byazt.cr.dm.st(this.vr, this, this.t);
        com.byazt.cr.e.st(this.vr);
        com.byazt.cr.ab.st(this.vr, sSWebView);
        com.byazt.cr.lg.st(this.vr, this);
        com.byazt.cr.t.st(this.vr, this);
        com.byazt.cr.tp.st(this.vr, this);
        com.byazt.kd.k.st(this.vr, this);
        com.byazt.cr.p.st(this.vr, this);
        com.byazt.cr.g.st(this.vr, this);
        com.byazt.kd.l.st(this.vr, this);
        com.byazt.kd.st.st(this.vr, this);
        com.byazt.kd.eb.st(this.vr, this);
        com.byazt.kd.re.st(this.vr, this);
        com.byazt.kd.ix.st(this.vr, this);
        yq();
        com.byazt.cr.l.st(this.vr, this.k.get(), this.dm);
        com.byazt.cr.mp.st(this.vr, this.k.get(), this.dm);
        com.byazt.cr.ix.st(this.vr, this.k.get(), this.dm);
        com.byazt.cr.wy.st(this.vr, this.k.get(), this.dm);
        com.byazt.cr.mi.st(this.vr, this);
        com.byazt.cr.x.st(this.vr, this);
        com.byazt.cr.uh.st(this.vr, this);
        com.byazt.cr.f.st(this.vr, this);
        com.byazt.cr.iy.st(this.vr, this.t);
        com.byazt.cr.gi.st(this.vr, this.re.get(), this.t);
        com.byazt.cr.sl.st(this.vr, this.t, this.f3790a);
        yq.st(this.vr, this);
        com.byazt.cr.z.st(this.vr, this, this.ja);
        com.byazt.cr.ut.st(this.vr, this, this.ja);
        rt.st(this.vr, sSWebView, this);
        com.byazt.cr.v.st(this.vr, this.t, this);
        com.byazt.cr.ek.st(this.vr, this.t, this);
        gu.st(this.vr, this.oj);
        com.byazt.cr.zw.st(this.vr, this);
        com.byazt.cr.y.st(this.vr, this.jz);
        com.byazt.cr.vr.st(this.vr, this, this.t);
        com.byazt.cr.ax.st(this.vr, this.g);
        com.byazt.cr.m.st(this.vr, this.t, this);
        com.byazt.cr.st.st(this.vr, this.re.get());
        com.byazt.cr.by.st(this.vr, this.t);
        com.byazt.cr.k.st(this.vr, this);
        com.byazt.cr.qj.st(this.vr, this);
        com.byazt.cr.i.st(this.vr, this, this.re.get(), this.t);
        com.byazt.cr.eb.st(this.vr);
        com.byazt.cr.jf.st(this.vr);
        com.byazt.cr.dw.st(this.vr, this, this.t);
        j.st(this.vr, this);
        com.byazt.cr.q.st(this.vr, this.t);
        return this;
    }

    public void eb(int i) {
        this.q.eb(i);
    }

    public void re(int i) {
        this.q.l(i);
    }

    private void eb(String str, JSONObject jSONObject) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__msg_type", "event");
            jSONObject2.put("__event_id", str);
            if (jSONObject != null) {
                jSONObject2.put("__params", jSONObject);
            }
            g(jSONObject2);
        } catch (Exception unused) {
        }
    }

    private void ix(String str, boolean z) {
        if (this.y == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (z) {
            this.y.re(str);
        } else {
            this.y.mi(str);
        }
    }

    public void ix(final Uri uri) {
        long j;
        JSONObject jSONObject;
        zw zwVar;
        try {
            String host = uri.getHost();
            if (!"log_event".equals(host) && !"custom_event".equals(host) && !"log_event_v3".equals(host)) {
                if (!"private".equals(host) && !"dispatch_message".equals(host)) {
                    com.byazt.hd.ax.ix("TTAndroidObject", "handlrUir: not match schema host");
                    return;
                }
                com.byazt.hd.lg.ix().post(new Runnable() { // from class: com.byazt.hv.mp.3
                    @Override // java.lang.Runnable
                    public void run() {
                        mp.this.lg(uri.toString());
                    }
                });
                return;
            }
            String queryParameter = uri.getQueryParameter(com.huawei.openalliance.ad.constant.x.cy);
            String queryParameter2 = uri.getQueryParameter("tag");
            String queryParameter3 = uri.getQueryParameter("label");
            if (re(queryParameter3)) {
                if (com.byazt.tmb.ut.ix(this.t) && TextUtils.equals(queryParameter3, "track")) {
                    return;
                }
                long j2 = 0;
                try {
                    j = Long.parseLong(uri.getQueryParameter("value"));
                } catch (Exception unused) {
                    j = 0;
                }
                if (j == 0 && (zwVar = this.t) != null) {
                    try {
                        j = Long.parseLong(zwVar.yj());
                    } catch (Exception unused2) {
                    }
                }
                try {
                    j2 = Long.parseLong(uri.getQueryParameter("ext_value"));
                } catch (Exception unused3) {
                }
                long j3 = j2;
                JSONObject jSONObject2 = new JSONObject();
                String queryParameter4 = uri.getQueryParameter(BaseConstants.EVENT_LABEL_EXTRA);
                if (!TextUtils.isEmpty(queryParameter4)) {
                    try {
                        jSONObject2 = new JSONObject(queryParameter4);
                    } catch (Exception unused4) {
                    }
                }
                st(queryParameter3, jSONObject2);
                if ("click".equals(queryParameter3)) {
                    jSONObject = t(jSONObject2);
                    WeakReference<com.byazt.ww.eb> weakReference = this.p;
                    if (weakReference != null && weakReference.get() != null) {
                        this.p.get().ix();
                    }
                } else {
                    jSONObject = jSONObject2;
                }
                String st2 = st(queryParameter2, queryParameter3);
                if (TextUtils.isEmpty(st2)) {
                    st2 = queryParameter2;
                }
                String optString = jSONObject.optString("log_extra");
                if (this.t != null && queryParameter3.contains("sanfang") && TextUtils.isEmpty(optString)) {
                    jSONObject.putOpt("log_extra", this.t.oe());
                }
                com.byazt.zc.k.st(queryParameter, st2, queryParameter3, j, j3, jSONObject, this.sp);
            }
        } catch (Exception e) {
            com.byazt.hd.ax.ix("TTAndroidObject", "handleUri exception: ", e);
        }
    }

    private void dm(String str) {
        try {
            JSONArray jSONArray = new JSONArray(new String(Base64.decode(str, 2)));
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                st stVar = new st();
                try {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i);
                    if (optJSONObject != null) {
                        stVar.st = optJSONObject.optString("__msg_type", null);
                        stVar.ix = optJSONObject.optString("__callback_id", null);
                        stVar.l = optJSONObject.optString("func");
                        stVar.k = optJSONObject.optJSONObject("params");
                        stVar.eb = optJSONObject.optInt("JSSDK");
                    }
                } catch (Throwable unused) {
                }
                if (!TextUtils.isEmpty(stVar.st) && !TextUtils.isEmpty(stVar.l)) {
                    Message obtainMessage = this.eb.obtainMessage(11);
                    obtainMessage.obj = stVar;
                    this.eb.sendMessage(obtainMessage);
                }
            }
        } catch (Exception unused2) {
            if (com.byazt.hd.ax.st()) {
                com.byazt.hd.ax.ix("TTAndroidObject", "failed to parse jsbridge msg queue " + str);
                return;
            }
            com.byazt.hd.ax.ix("TTAndroidObject", "failed to parse jsbridge msg queue");
        }
    }

    @Override // com.byazt.ii.l
    public void ix(String str, JSONObject jSONObject) {
        j();
        eb(str, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lg(String str) {
        int indexOf;
        if (str != null && str.startsWith("bytedance://")) {
            try {
                if (str.equals("bytedance://dispatch_message/")) {
                    com.byazt.pn.l uh = uh();
                    if (uh != null) {
                        com.byazt.hd.t.st(uh, "javascript:ToutiaoJSBridge._fetchQueue()");
                        return;
                    }
                    return;
                }
                if (!str.startsWith("bytedance://private/setresult/") || (indexOf = str.indexOf(38, 30)) <= 0) {
                    return;
                }
                String substring = str.substring(30, indexOf);
                String substring2 = str.substring(indexOf + 1);
                if (!substring.equals("SCENE_FETCHQUEUE") || substring2.length() <= 0) {
                    return;
                }
                dm(substring2);
            } catch (Exception unused) {
            }
        }
    }

    public JSONObject st() {
        WeakReference<com.byazt.qe.m> weakReference = this.nh;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.nh.get().getContainerInfo();
    }

    public void st(SSWebView.ix ixVar) {
        WeakReference<SSWebView> weakReference = this.k;
        if (weakReference == null || weakReference.get() == null || ixVar == null) {
            return;
        }
        this.k.get().setOnShakeListener(ixVar);
    }

    public mp st(com.byazt.aji.e eVar) {
        this.an = new WeakReference<>(eVar);
        return this;
    }

    public mp st(com.byazt.sfz.ix ixVar) {
        this.ja = new WeakReference<>(ixVar);
        return this;
    }

    public mp st(com.byazt.qe.m mVar) {
        this.nh = new WeakReference<>(mVar);
        return this;
    }

    public void st(int i) {
        if (s) {
            com.byazt.hd.ax.ix("TTAndroidObject", "blocked Twist");
            return;
        }
        if (i != 1) {
            if (i == 2) {
                ix("twist_callback", (JSONObject) null);
            }
        } else {
            if (this.t != null && k()) {
                com.byazt.ewo.re.k = true;
            }
            ix("wobble_callback", (JSONObject) null);
        }
    }

    public mp st(com.byazt.mh.st stVar) {
        this.y = stVar;
        return this;
    }

    public mp st(View view) {
        this.lg = new WeakReference<>(view);
        return this;
    }

    public mp st(com.byazt.ww.ix ixVar) {
        this.dw = new WeakReference<>(ixVar);
        return this;
    }

    public mp st(com.byazt.ww.l lVar) {
        this.gi = new WeakReference<>(lVar);
        return this;
    }

    public mp st(com.byazt.ww.mi miVar) {
        this.qj = new WeakReference<>(miVar);
        return this;
    }

    public mp st(zw zwVar) {
        this.t = zwVar;
        return this;
    }

    public mp st(com.byazt.ty.v vVar) {
        this.f = new SoftReference<>(vVar);
        return this;
    }

    public mp st(com.byazt.aji.v vVar) {
        this.q.st(vVar);
        return this;
    }

    public mp st(com.byazt.ii.eb ebVar) {
        this.jf = new WeakReference<>(ebVar);
        return this;
    }

    public mp st(JSONObject jSONObject) {
        this.c = jSONObject;
        return this;
    }

    public mp st(Map<String, Object> map) {
        this.st = map;
        return this;
    }

    public mp st(com.byazt.ww.st stVar) {
        this.i = new WeakReference<>(stVar);
        return this;
    }

    public mp st(com.byazt.ww.eb ebVar) {
        this.p = new WeakReference<>(ebVar);
        return this;
    }

    public mp st(com.byazt.ih.st stVar) {
        this.x = new WeakReference<>(stVar);
        return this;
    }

    public void st(mi.st stVar) {
        this.oj = stVar;
    }

    public void st(com.byazt.gx.ix ixVar) {
        this.jz = ixVar;
    }

    public static void st(JSONObject jSONObject, int i) throws Exception {
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = zw().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        jSONObject.put("appName", com.byazt.pv.st.st());
        jSONObject.put("innerAppName", com.byazt.pv.st.re());
        jSONObject.put("aid", com.byazt.pv.st.ix());
        jSONObject.put("sdkEdition", com.byazt.pv.st.l());
        jSONObject.put("sdkApiVersion", com.byazt.pv.st.k());
        jSONObject.put(AttributionReporter.APP_VERSION, com.byazt.pv.st.eb());
        jSONObject.put("netType", com.byazt.pv.st.mi());
        jSONObject.put("supportList", jSONArray);
        jSONObject.put("deviceId", com.byazt.pv.st.dm());
        jSONObject.put(CacheDataUtils.DEVICE_KEY_OS_VERSION, Build.VERSION.SDK_INT);
        jSONObject.put("appId", dm.iy().i());
        if (com.byazt.tmb.a.st(i)) {
            jSONObject.put("themeStatus", dm.iy().ja());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x023b, code lost:
    
        if (r0 != null) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x023d, code lost:
    
        r4 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0269, code lost:
    
        if (r0 != null) goto L156;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject st(com.byazt.hv.mp.st r13, int r14) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 938
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.hv.mp.st(com.byazt.hv.mp$st, int):org.json.JSONObject");
    }

    public void st(float f) {
        if (this.q.v() == null) {
            return;
        }
        try {
            this.q.v().st(f);
        } catch (Exception unused) {
        }
    }

    public void st(float f, float f2, float f3, float f4, int i) {
        this.q.st(f, f2, f3, f4, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0051 A[Catch: Exception -> 0x00a2, TryCatch #0 {Exception -> 0x00a2, blocks: (B:6:0x000c, B:9:0x0026, B:11:0x002c, B:13:0x0032, B:16:0x0039, B:17:0x0043, B:19:0x0051, B:20:0x005f, B:22:0x007c, B:25:0x0084, B:27:0x008b, B:28:0x008f, B:32:0x0056, B:37:0x001e), top: B:5:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008b A[Catch: Exception -> 0x00a2, TryCatch #0 {Exception -> 0x00a2, blocks: (B:6:0x000c, B:9:0x0026, B:11:0x002c, B:13:0x0032, B:16:0x0039, B:17:0x0043, B:19:0x0051, B:20:0x005f, B:22:0x007c, B:25:0x0084, B:27:0x008b, B:28:0x008f, B:32:0x0056, B:37:0x001e), top: B:5:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0056 A[Catch: Exception -> 0x00a2, TryCatch #0 {Exception -> 0x00a2, blocks: (B:6:0x000c, B:9:0x0026, B:11:0x002c, B:13:0x0032, B:16:0x0039, B:17:0x0043, B:19:0x0051, B:20:0x005f, B:22:0x007c, B:25:0x0084, B:27:0x008b, B:28:0x008f, B:32:0x0056, B:37:0x001e), top: B:5:0x000c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject st(com.byazt.tmb.zw r8, java.util.concurrent.atomic.AtomicBoolean r9) {
        /*
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            com.byazt.kl.v r1 = com.byazt.hv.jf.ix()
            if (r1 != 0) goto Lc
            return r0
        Lc:
            int r1 = com.byazt.iv.uh.sl(r8)     // Catch: java.lang.Exception -> La2
            int r2 = com.byazt.iv.uh.v(r8)     // Catch: java.lang.Exception -> La2
            r3 = 1
            boolean r4 = com.byazt.tmb.y.ix(r3, r8, r3)     // Catch: java.lang.Exception -> La2
            r5 = 0
            if (r4 == 0) goto L1e
            r4 = r5
            goto L26
        L1e:
            com.byazt.kl.v r4 = com.byazt.hv.jf.ix()     // Catch: java.lang.Exception -> La2
            int r4 = r4.k(r1)     // Catch: java.lang.Exception -> La2
        L26:
            boolean r6 = com.byazt.tmb.y.ix(r5, r8, r3)     // Catch: java.lang.Exception -> La2
            if (r6 != 0) goto L42
            boolean r6 = com.byazt.tmb.z.st(r8)     // Catch: java.lang.Exception -> La2
            if (r6 == 0) goto L39
            int r6 = com.byazt.tmb.z.ix(r8)     // Catch: java.lang.Exception -> La2
            if (r6 <= 0) goto L39
            goto L42
        L39:
            com.byazt.kl.v r6 = com.byazt.hv.jf.ix()     // Catch: java.lang.Exception -> La2
            int r6 = r6.eb(r1)     // Catch: java.lang.Exception -> La2
            goto L43
        L42:
            r6 = r5
        L43:
            com.byazt.kl.v r7 = com.byazt.hv.jf.ix()     // Catch: java.lang.Exception -> La2
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch: java.lang.Exception -> La2
            boolean r1 = r7.eb(r1)     // Catch: java.lang.Exception -> La2
            if (r9 == 0) goto L56
            boolean r9 = r9.get()     // Catch: java.lang.Exception -> La2
            goto L5f
        L56:
            int r9 = r8.er()     // Catch: java.lang.Exception -> La2
            if (r9 != r3) goto L5e
            r9 = r3
            goto L5f
        L5e:
            r9 = r5
        L5f:
            java.lang.String r7 = "ad_slot_type"
            r0.put(r7, r2)     // Catch: java.lang.Exception -> La2
            java.lang.String r2 = "voice_control"
            r0.put(r2, r9)     // Catch: java.lang.Exception -> La2
            java.lang.String r9 = "rv_skip_time"
            r0.put(r9, r4)     // Catch: java.lang.Exception -> La2
            java.lang.String r9 = "fv_skip_show"
            r0.put(r9, r1)     // Catch: java.lang.Exception -> La2
            java.lang.String r9 = "iv_skip_time"
            r0.put(r9, r6)     // Catch: java.lang.Exception -> La2
            java.lang.String r9 = "show_dislike"
            if (r8 == 0) goto L83
            boolean r1 = r8.ye()     // Catch: java.lang.Exception -> La2
            if (r1 == 0) goto L83
            goto L84
        L83:
            r3 = r5
        L84:
            r0.put(r9, r3)     // Catch: java.lang.Exception -> La2
            java.lang.String r9 = "video_adaptation"
            if (r8 == 0) goto L8f
            int r5 = r8.o()     // Catch: java.lang.Exception -> La2
        L8f:
            r0.put(r9, r5)     // Catch: java.lang.Exception -> La2
            java.lang.String r8 = "h5_cache_resources_enable"
            boolean r9 = com.byazt.tmb.ab.st     // Catch: java.lang.Exception -> La2
            r0.put(r8, r9)     // Catch: java.lang.Exception -> La2
            java.lang.String r8 = "dark_mode_config"
            org.json.JSONObject r9 = com.byazt.tmb.a.st()     // Catch: java.lang.Exception -> La2
            r0.put(r8, r9)     // Catch: java.lang.Exception -> La2
        La2:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.hv.mp.st(com.byazt.tmb.zw, java.util.concurrent.atomic.AtomicBoolean):org.json.JSONObject");
    }

    private void st(final st stVar, final JSONObject jSONObject) {
        if (stVar == null) {
            return;
        }
        try {
            st(stVar.k, new com.byazt.ww.k() { // from class: com.byazt.hv.mp.11
                @Override // com.byazt.ww.k
                public void st(boolean z, List<zw> list, boolean z2) {
                    if (!z) {
                        mp.this.k(stVar.ix, jSONObject);
                        return;
                    }
                    try {
                        jSONObject.put("creatives", mp.st(list));
                        mp.this.k(stVar.ix, jSONObject);
                    } catch (Exception unused) {
                    }
                }
            });
        } catch (Exception unused) {
        }
    }

    private boolean st(String str, int i, com.byazt.tmb.x xVar) {
        HashMap<String, lg> hashMap;
        lg lgVar;
        if (TextUtils.isEmpty(str) || (hashMap = this.ab) == null || (lgVar = hashMap.get(str)) == null) {
            return false;
        }
        lgVar.st(i, xVar);
        return true;
    }

    public void st(JSONObject jSONObject, com.byazt.ww.k kVar) {
        com.byazt.xn.ix.st(this.t, jSONObject, kVar, (com.byazt.cy.ix) null);
    }

    public boolean st(Uri uri) {
        if (uri == null) {
            return false;
        }
        if ("bytedance".equals(uri.getScheme())) {
            return l.containsKey(uri.getHost());
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void st(int i, zw zwVar, int i2, int i3) {
        WeakReference<Context> weakReference = this.re;
        if (weakReference == null || zwVar == null || weakReference.get() == null) {
            return;
        }
        Context context = this.re.get();
        com.byazt.rv.st stVar = new com.byazt.rv.st(context, zwVar, this.ut, this.v);
        com.byazt.prg.st.st().st(zwVar.hashCode() + zwVar.kr()).put("live_saas_interaction_type", Integer.valueOf(i2));
        if (i == 0) {
            ((com.byazt.cbt.st) stVar.st(com.byazt.cbt.st.class)).ix(true);
        }
        final String yj = zwVar.yj();
        com.byazt.sv.l lVar = this.au.get(yj);
        if (lVar == null) {
            if (i3 == 1) {
                if (zwVar.hb() == 4) {
                    lVar = com.byazt.ln.dm.st(context, zwVar, this.ut);
                }
            } else {
                lVar = com.byazt.ln.dm.ix(context, zwVar, this.ut);
            }
            if (lVar != null) {
                lVar.st(new com.byazt.sv.st() { // from class: com.byazt.hv.mp.4
                    @Override // com.byazt.sv.st
                    public void ix(long j, long j2, String str, String str2) {
                        com.byazt.ii.st.ix(yj, j, j2);
                    }

                    @Override // com.byazt.sv.st
                    public void l(long j, long j2, String str, String str2) {
                        com.byazt.ii.st.l(yj, j, j2);
                    }

                    @Override // com.byazt.sv.st
                    public void st() {
                        com.byazt.ii.st.st(yj);
                    }

                    @Override // com.byazt.sv.st
                    public void st(long j, long j2, String str, String str2) {
                        com.byazt.ii.st.st(yj, j, j2);
                    }

                    @Override // com.byazt.sv.st
                    public void st(long j, String str, String str2) {
                        com.byazt.ii.st.ix(yj);
                    }

                    @Override // com.byazt.sv.st
                    public void st(String str, String str2) {
                        com.byazt.ii.st.l(yj);
                    }
                });
                st(yj, lVar);
            }
        }
        if (lVar != null) {
            ((com.byazt.sn.st) stVar.st(com.byazt.sn.st.class)).st(lVar);
        }
        stVar.st(null, new com.byazt.tmb.m());
        if (an()) {
            WeakReference<com.byazt.qe.m> weakReference2 = this.nh;
            if (weakReference2 == null || weakReference2.get() == null) {
                return;
            }
            this.nh.get().k();
            return;
        }
        if (context instanceof com.byazt.pv.ix) {
            ((com.byazt.pv.ix) context).st(1);
        }
    }

    public void st(String str, JSONObject jSONObject) {
        JSONArray jSONArray;
        String str2;
        String str3;
        String str4;
        String str5;
        JSONObject jSONObject2;
        String str6 = "click";
        String str7 = "";
        try {
            if (br.b.V.equals(str)) {
                jSONArray = jSONObject.optJSONArray("show_url");
                str6 = br.b.V;
            } else if ("click".equals(str)) {
                jSONArray = jSONObject.getJSONArray("click_url");
            } else {
                str6 = null;
                jSONArray = null;
            }
            if (jSONArray != null && jSONArray.length() != 0) {
                String l2 = f.l();
                if (TextUtils.isEmpty(l2)) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(jSONArray.getString(i));
                }
                String optString = jSONObject.optString("log_extra");
                try {
                    jSONObject2 = new JSONObject(optString);
                    str2 = jSONObject2.optString("ad_id");
                    try {
                        str3 = jSONObject2.optString("creative_id");
                    } catch (Throwable unused) {
                        str3 = "";
                        str4 = str3;
                        str5 = str4;
                        HashMap hashMap = new HashMap();
                        hashMap.put("aid", str2);
                        hashMap.put(ba.D, str3);
                        hashMap.put("req_id", str4);
                        hashMap.put("customer_id", str5);
                        com.byazt.vl.ix.st(l2, arrayList, true, hashMap, com.byazt.zc.k.st(optString, str2, str4, str7, str6));
                    }
                } catch (Throwable unused2) {
                    str2 = "";
                    str3 = str2;
                }
                try {
                    str4 = jSONObject2.optString("req_id");
                    try {
                        str5 = jSONObject2.optString("customer_id");
                        try {
                            str7 = uh.ix(jSONObject2.optInt("ad_slot_type"));
                        } catch (Throwable unused3) {
                        }
                    } catch (Throwable unused4) {
                        str5 = "";
                    }
                } catch (Throwable unused5) {
                    str4 = "";
                    str5 = str4;
                    HashMap hashMap2 = new HashMap();
                    hashMap2.put("aid", str2);
                    hashMap2.put(ba.D, str3);
                    hashMap2.put("req_id", str4);
                    hashMap2.put("customer_id", str5);
                    com.byazt.vl.ix.st(l2, arrayList, true, hashMap2, com.byazt.zc.k.st(optString, str2, str4, str7, str6));
                }
                HashMap hashMap22 = new HashMap();
                hashMap22.put("aid", str2);
                hashMap22.put(ba.D, str3);
                hashMap22.put("req_id", str4);
                hashMap22.put("customer_id", str5);
                com.byazt.vl.ix.st(l2, arrayList, true, hashMap22, com.byazt.zc.k.st(optString, str2, str4, str7, str6));
            }
        } catch (Throwable unused6) {
        }
    }

    public String st(String str, String str2) {
        return ((("landing_perf_stats".equals(str2) || "landing_perf_exception".equals(str2)) && com.huawei.openalliance.ad.constant.x.dh.equals(str)) || this.f != null || an()) ? str : uh.st(this.v);
    }

    @Override // com.byazt.hd.ab.st
    public void st(Message message) {
        if (message != null && message.what == 11) {
            Object obj = message.obj;
            if (obj instanceof st) {
                try {
                    st((st) obj, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    public void st(String str, boolean z) {
        com.byazt.ii.k kVar = this.mi;
        if (kVar != null) {
            kVar.st(str, z);
        }
    }

    public void st(String str, com.byazt.sv.l lVar) {
        this.au.put(str, lVar);
    }

    public void st(JSONObject jSONObject, boolean z) {
        WeakReference<Context> weakReference;
        if (this.mi == null || (weakReference = this.re) == null || weakReference.get() == null) {
            return;
        }
        this.mi.st(this.iy && this.e);
        this.mi.ix(z);
        this.mi.l(this.sp == 3);
        this.mi.st(this.re.get(), jSONObject, this.ut, this.m);
    }

    public void st(com.byazt.ww.re reVar) {
        this.ds = new WeakReference<>(reVar);
    }

    public void st(int i, int i2) {
        int l2 = tp.l(jf.getContext(), i);
        int l3 = tp.l(jf.getContext(), i2);
        WeakReference<com.byazt.qe.m> weakReference = this.nh;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.nh.get().st(Integer.MIN_VALUE, Integer.MIN_VALUE, l2, l3);
    }

    public void st(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8 = Integer.MIN_VALUE;
        if (i == Integer.MAX_VALUE || i2 == Integer.MAX_VALUE) {
            i5 = Integer.MIN_VALUE;
            i6 = Integer.MIN_VALUE;
        } else {
            i5 = tp.l(jf.getContext(), i);
            i6 = tp.l(jf.getContext(), i2);
        }
        if (i3 == Integer.MAX_VALUE || i4 == Integer.MAX_VALUE) {
            i7 = Integer.MIN_VALUE;
        } else {
            i8 = tp.l(jf.getContext(), i3);
            i7 = tp.l(jf.getContext(), i4);
        }
        WeakReference<com.byazt.qe.m> weakReference = this.nh;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.nh.get().st(i5, i6, i8, i7);
    }

    public void st(byte b) {
        this.sp = b;
    }
}
