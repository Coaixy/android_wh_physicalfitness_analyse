package com.byazt.ft;

import com.byazt.hd.ax;
import com.fasterxml.jackson.core.JsonPointer;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.hms.ads.ClickAreaSource;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.text.Typography;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 971, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class re {

    /* renamed from: a, reason: collision with root package name */
    public String f3788a;
    public int aa;
    public String ab;
    public boolean an;
    public int au;
    public String ax;
    public int b;
    public int by;
    public boolean c;
    public boolean ca;
    public String ce;
    public boolean co;
    public int d;
    public float dm;
    public boolean ds;
    public String dv;
    public int dw;
    public String e;
    public boolean eb;
    public int eg;
    public String ek;
    public int el;
    public String er;
    public double eu;
    public int ez;
    public String f;
    public boolean fi;
    public long fq = -1;
    public String g;
    public int gh;
    public int gi;
    public int gu;
    public int gv;
    public String h;
    public String hb;
    public JSONObject hu;
    public String i;
    public int id;
    public float ix;
    public String iy;
    public int j;
    public boolean ja;
    public String jf;
    public List<st> jn;
    public boolean jz;
    public float k;
    public float l;
    public float lg;
    public int lk;
    public float m;
    public float mi;
    public int mj;
    public String mp;
    public int n;
    public int nb;
    public boolean nh;
    public List<String> nx;
    public int o;
    public boolean oc;
    public boolean od;
    public int oj;
    public int or;
    public String ow;
    public int oy;
    public String p;
    public int pr;
    public JSONObject px;
    public String q;
    public double qj;
    public JSONObject qk;
    public String qm;
    public float re;
    public boolean rh;
    public boolean rt;
    public boolean s;
    public String sj;
    public double sl;
    public String sp;
    public float st;
    public String t;
    public int tf;
    public int tp;
    public int u;
    public int uh;
    public int uj;
    public boolean ut;
    public double v;
    public String vr;
    public int vu;
    public String vz;
    public int w;
    public JSONObject wd;
    public boolean wg;
    public int ws;
    public String wy;
    public String x;
    public int xb;
    public String y;
    public boolean yi;
    public int yq;
    public boolean yx;
    public double z;
    public int zh;
    public String zr;
    public double zw;

    private void qj(String str) {
        this.ce = str;
    }

    public static re st(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        re reVar = new re();
        reVar.ix(jSONObject.optString("adType", "embeded"));
        reVar.ek(jSONObject.optString("clickArea", ClickAreaSource.CREATIVE));
        reVar.e(jSONObject.optString("clickTigger", "click"));
        reVar.l(jSONObject.optString(TtmlNode.ATTR_TTS_FONT_FAMILY, "PingFangSC"));
        reVar.k(jSONObject.optString(TtmlNode.ATTR_TTS_TEXT_ALIGN, TtmlNode.LEFT));
        reVar.eb(jSONObject.optString("color", "#999999"));
        reVar.re(jSONObject.optString("bgColor", "transparent"));
        reVar.mi(jSONObject.optString("bgImgUrl", ""));
        reVar.qj(jSONObject.optString("bgImgData", ""));
        reVar.dm(jSONObject.optString("borderColor", "#000000"));
        reVar.lg(jSONObject.optString("borderStyle", "solid"));
        reVar.m(jSONObject.optString("heightMode", "auto"));
        reVar.v(jSONObject.optString("widthMode", "fixed"));
        reVar.sl(jSONObject.optString("interactText", ""));
        reVar.l(jSONObject.optBoolean("isShowBgControl", false));
        reVar.t(jSONObject.optString("interactBgColor", ""));
        JSONObject optJSONObject = jSONObject.optJSONObject("interactPosition");
        if (optJSONObject != null) {
            reVar.mi(optJSONObject.optInt("translateY", 0));
            reVar.dm(optJSONObject.optInt("translateX", 0));
            reVar.k(optJSONObject.optDouble("scaleX", 0.0d));
            reVar.eb(optJSONObject.optDouble("scaleY", 0.0d));
        }
        reVar.ax(jSONObject.optString("interactType", ""));
        reVar.eb(jSONObject.optInt("interactSlideDirection", -1));
        reVar.iy(jSONObject.optString("justifyHorizontal", "space-around"));
        reVar.f(jSONObject.optString("justifyVertical", "flex-start"));
        reVar.ix(jSONObject.optDouble("timingStart"));
        reVar.l(jSONObject.optDouble("timingEnd"));
        reVar.k((float) jSONObject.optDouble("width", 0.0d));
        reVar.l((float) jSONObject.optDouble("height", 0.0d));
        reVar.st((float) jSONObject.optDouble("borderRadius", 0.0d));
        reVar.ix((float) jSONObject.optDouble("borderSize", 0.0d));
        reVar.ix(jSONObject.optBoolean("interactValidate", false));
        reVar.lg((float) jSONObject.optDouble(TtmlNode.ATTR_TTS_FONT_SIZE, 0.0d));
        reVar.eb((float) jSONObject.optDouble("paddingBottom", 0.0d));
        reVar.re((float) jSONObject.optDouble("paddingLeft", 0.0d));
        reVar.mi((float) jSONObject.optDouble("paddingRight", 0.0d));
        reVar.dm((float) jSONObject.optDouble("paddingTop", 0.0d));
        reVar.k(jSONObject.optBoolean("lineFeed", false));
        reVar.lg(jSONObject.optInt("lineCount", 0));
        reVar.re(jSONObject.optDouble("lineHeight", 1.2d));
        reVar.ax(jSONObject.optInt("letterSpacing", 0));
        reVar.eb(jSONObject.optBoolean("isDataFixed", false));
        reVar.ek(jSONObject.optInt(TtmlNode.ATTR_TTS_FONT_WEIGHT));
        reVar.re(jSONObject.optBoolean("lineLimit"));
        reVar.e(jSONObject.optInt("position"));
        reVar.q(jSONObject.optString("align"));
        reVar.mi(jSONObject.optBoolean("useLeft"));
        reVar.dm(jSONObject.optBoolean("useRight"));
        reVar.lg(jSONObject.optBoolean("useTop"));
        reVar.m(jSONObject.optBoolean("useBottom"));
        reVar.g(jSONObject.optString("data"));
        reVar.ix(jSONObject.optJSONObject("i18n"));
        reVar.sl(jSONObject.optInt("marginLeft"));
        reVar.t(jSONObject.optInt("marginRight"));
        reVar.m(jSONObject.optInt("marginTop"));
        reVar.v(jSONObject.optInt("marginBottom"));
        reVar.iy(jSONObject.optInt("tagMaxCount"));
        reVar.v(jSONObject.optBoolean("allowTextFlow"));
        reVar.f(jSONObject.optInt("textFlowType"));
        reVar.q(jSONObject.optInt("textFlowDuration"));
        reVar.g(jSONObject.optInt(TtmlNode.LEFT));
        reVar.jf(jSONObject.optInt("right"));
        reVar.i(jSONObject.optInt(Constant.MAP_KEY_TOP));
        reVar.p(jSONObject.optInt("bottom"));
        reVar.jf(jSONObject.optString("alignItems", "flex-start"));
        reVar.i(jSONObject.optString(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, ""));
        reVar.st(jSONObject.optBoolean("loop", false));
        reVar.x(jSONObject.optInt("zIndex"));
        reVar.z(jSONObject.optInt("interactVisibleTime"));
        reVar.c(jSONObject.optInt("interactHiddenTime"));
        reVar.t(jSONObject.optBoolean("interactEnableMask"));
        reVar.ax(jSONObject.optBoolean("interactWontHide"));
        reVar.st(jSONObject.optString("bgGradient"));
        reVar.wy(jSONObject.optInt("areaType"));
        reVar.mp(jSONObject.optInt("interactSlideThreshold", 0));
        reVar.ut(jSONObject.optInt("interactBottomDistance", com.byazt.xf.k.st() ? 0 : 120));
        reVar.f(jSONObject.optBoolean("openPlayableLandingPage", false));
        reVar.l(jSONObject.optJSONObject("video"));
        reVar.k(jSONObject.optJSONObject("image"));
        reVar.y(jSONObject.optInt("borderShadowExtent"));
        reVar.ek(jSONObject.optBoolean("bgGauseBlur"));
        reVar.vr(jSONObject.optInt("bgGauseBlurRadius"));
        reVar.e(jSONObject.optBoolean("showTimeProgress", false));
        reVar.iy(jSONObject.optBoolean("showPlayButton", false));
        reVar.st(jSONObject.optDouble("bgColorCg", 0.0d));
        reVar.re(jSONObject.optInt("bgMaterialCenterCalcColor", 0));
        reVar.ix(jSONObject.optInt("borderTopLeftRadius", 0));
        reVar.st(jSONObject.optInt("borderTopRightRadius", 0));
        reVar.k(jSONObject.optInt("borderBottomLeftRadius", 0));
        reVar.l(jSONObject.optInt("borderBottomRightRadius", 0));
        reVar.eb(jSONObject.optJSONObject("interactI18n"));
        reVar.x(jSONObject.optString("imageObjectFit"));
        reVar.c(jSONObject.optString("interactTitle"));
        reVar.ab(jSONObject.optInt("interactTextPositionTop"));
        reVar.p(jSONObject.optString("imageLottieTosPath"));
        reVar.sl(jSONObject.optBoolean("animationsLoop"));
        reVar.dw(jSONObject.optInt("lottieAppNameMaxLength"));
        reVar.qj(jSONObject.optInt("lottieAdDescMaxLength"));
        reVar.gi(jSONObject.optInt("lottieAdTitleMaxLength"));
        reVar.gi(jSONObject.optString("imageFlipSlideType"));
        reVar.q(jSONObject.optBoolean("isClickEventIntercept"));
        if (jSONObject.has("filterColor")) {
            ArrayList arrayList = new ArrayList();
            JSONArray optJSONArray = jSONObject.optJSONArray("filterColor");
            if (optJSONArray != null) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    arrayList.add(optJSONArray.optString(i));
                }
                reVar.ix(arrayList);
            }
        }
        try {
            JSONArray optJSONArray2 = jSONObject.optJSONArray("animations");
            if (optJSONArray2 != null) {
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                    JSONObject jSONObject2 = optJSONArray2.getJSONObject(i2);
                    st stVar = new st();
                    stVar.l(jSONObject2.optString("animationType"));
                    stVar.st(jSONObject2.optDouble("animationDuration"));
                    stVar.ix(jSONObject2.optDouble("animationScaleX"));
                    stVar.l(jSONObject2.optDouble("animationScaleY"));
                    stVar.k(jSONObject2.optString("animationTimeFunction"));
                    stVar.k(jSONObject2.optDouble("animationDelay"));
                    stVar.re(jSONObject2.optInt("animationIterationCount"));
                    stVar.eb(jSONObject2.optString("animationDirection"));
                    stVar.eb(jSONObject2.optDouble("animationInterval"));
                    stVar.st(jSONObject2.optInt("animationBorderWidth"));
                    stVar.st(jSONObject2.optLong("key"));
                    stVar.ix(jSONObject2.optInt("animationEffectWidth"));
                    stVar.l(jSONObject2.optInt("animationSwing", 1));
                    stVar.k(jSONObject2.optInt("animationTranslateX"));
                    stVar.eb(jSONObject2.optInt("animationTranslateY"));
                    stVar.ix(jSONObject2.optString("animationRippleBackgroundColor"));
                    stVar.st(jSONObject2.optString("animationScaleDirection"));
                    stVar.mi(jSONObject2.optInt("animationFadeStart"));
                    stVar.dm(jSONObject2.optInt("animationFadeEnd"));
                    stVar.re(jSONObject2.optString("animationFillMode"));
                    stVar.lg(jSONObject2.optInt("animationBounceHeight"));
                    if (reVar.q() > 0.0d) {
                        stVar.k(stVar.ax() + reVar.q());
                    }
                    arrayList2.add(stVar);
                }
                reVar.st(arrayList2);
            }
            if (jSONObject.has("triggerSlideMinDistance")) {
                reVar.dw(jSONObject.optString("triggerSlideDirection", "0"));
                reVar.st(jSONObject.optLong("triggerSlideMinDistance", 0L));
            }
        } catch (Exception e) {
            ax.st(e);
        }
        return reVar;
    }

    public double a() {
        return this.zw;
    }

    public String aa() {
        return this.sp;
    }

    public String ab() {
        return this.x;
    }

    public boolean an() {
        return this.rt;
    }

    public boolean au() {
        return this.ja;
    }

    public float ax() {
        return this.re;
    }

    public int b() {
        return this.tp;
    }

    public String by() {
        return this.ab;
    }

    public String c() {
        return this.ce;
    }

    public boolean ca() {
        return this.fi;
    }

    public List<String> ce() {
        return this.nx;
    }

    public boolean co() {
        return this.yx;
    }

    public boolean d() {
        return this.nh;
    }

    public double dm() {
        return this.eu;
    }

    public boolean ds() {
        return this.an;
    }

    public List<st> dv() {
        return this.jn;
    }

    public String dw() {
        return this.q;
    }

    public float e() {
        return this.dm;
    }

    public int eb() {
        return this.or;
    }

    public int eg() {
        return this.id;
    }

    public float ek() {
        return this.mi;
    }

    public String el() {
        return this.h;
    }

    public String er() {
        return this.ow;
    }

    public int eu() {
        return this.gh;
    }

    public String ez() {
        return this.vz;
    }

    public float f() {
        return this.m;
    }

    public JSONObject fi() {
        return this.hu;
    }

    public String fq() {
        return ("flip".equals(this.hb) || "slide".equals(this.hb)) ? this.hb : "slide";
    }

    public double g() {
        return this.sl;
    }

    public int gh() {
        return this.oy;
    }

    public String gi() {
        return this.jf;
    }

    public int gu() {
        return this.by;
    }

    public void gv() {
        st(this, this.hu);
    }

    public boolean h() {
        return this.co;
    }

    public boolean hb() {
        return this.oc;
    }

    public String hu() {
        return this.zr;
    }

    public String i() {
        return this.e;
    }

    public int id() {
        return this.vu;
    }

    public int ix() {
        return this.ws;
    }

    public float iy() {
        return this.lg;
    }

    public String j() {
        return this.wy;
    }

    public int ja() {
        return this.gu;
    }

    public String jf() {
        return this.ek;
    }

    public String jn() {
        return this.qm;
    }

    public int jz() {
        return this.uh;
    }

    public int k() {
        return this.lk;
    }

    public int l() {
        return this.mj;
    }

    public int lg() {
        return this.eg;
    }

    public int lk() {
        return this.el;
    }

    public String m() {
        return this.sj;
    }

    public int mi() {
        return this.nb;
    }

    public boolean mj() {
        return this.ca;
    }

    public int mp() {
        return this.dw;
    }

    public JSONObject n() {
        return this.px;
    }

    public int nb() {
        return this.u;
    }

    public int nh() {
        return this.oj;
    }

    public boolean o() {
        return this.s;
    }

    public int od() {
        List<st> list = this.jn;
        if (list == null) {
            return 0;
        }
        for (st stVar : list) {
            if ("translate".equals(stVar.lg()) && stVar.mi() < 0) {
                return -stVar.mi();
            }
        }
        return 0;
    }

    public int oj() {
        return this.yq;
    }

    public boolean or() {
        return this.rh;
    }

    public long ow() {
        return this.fq;
    }

    public boolean oy() {
        return this.ds;
    }

    public String p() {
        return this.iy;
    }

    public String pr() {
        return this.er;
    }

    public String px() {
        return this.f3788a;
    }

    public double q() {
        return this.v;
    }

    public int qk() {
        return this.ez;
    }

    public int qm() {
        return this.d;
    }

    public JSONObject re() {
        return this.qk;
    }

    public int rh() {
        return this.pr;
    }

    public int rt() {
        return this.j;
    }

    public boolean s() {
        return this.jz;
    }

    public float sl() {
        return this.ix;
    }

    public int sp() {
        return this.b;
    }

    public boolean t() {
        return this.eb;
    }

    public int tf() {
        return this.au;
    }

    public String tp() {
        return this.vr;
    }

    public int u() {
        return this.zh;
    }

    public String uh() {
        return this.y;
    }

    public int uj() {
        return this.tf;
    }

    public double ut() {
        return this.z;
    }

    public float v() {
        return this.st;
    }

    public double vr() {
        return this.qj;
    }

    public int vu() {
        return this.n;
    }

    public int vz() {
        return this.o;
    }

    public int w() {
        return this.uj;
    }

    public boolean wd() {
        return this.od;
    }

    public int wg() {
        return this.aa;
    }

    public int ws() {
        return this.w;
    }

    public boolean wy() {
        return this.c;
    }

    public String x() {
        return this.f;
    }

    public void xb() {
        st(this, this.wd);
    }

    public int y() {
        return this.gi;
    }

    public int yi() {
        return this.xb;
    }

    public String yq() {
        return this.mp;
    }

    public String yx() {
        return this.dv;
    }

    public String z() {
        return this.p;
    }

    public int zh() {
        return this.gv;
    }

    public boolean zr() {
        return this.yi;
    }

    public boolean zw() {
        return this.ut;
    }

    public void ab(int i) {
        this.u = i;
    }

    public void ax(String str) {
        this.ab = str;
    }

    public void c(int i) {
        this.uj = i;
    }

    public void dm(float f) {
        this.lg = f;
    }

    public void dw(int i) {
        this.pr = i;
    }

    public void e(String str) {
        this.mp = str;
    }

    public void eb(int i) {
        this.nb = i;
    }

    public void ek(String str) {
        this.wy = str;
    }

    public void f(String str) {
        this.vr = str;
    }

    public void g(String str) {
        this.sp = str;
    }

    public void gi(int i) {
        this.xb = i;
    }

    public void i(int i) {
        this.tf = i;
    }

    public void ix(int i) {
        this.mj = i;
    }

    public void iy(String str) {
        this.y = str;
    }

    public void jf(int i) {
        this.n = i;
    }

    public void k(int i) {
        this.or = i;
    }

    public void l(int i) {
        this.lk = i;
    }

    public void lg(float f) {
        this.m = f;
    }

    public void m(String str) {
        this.jf = str;
    }

    public void mi(float f) {
        this.dm = f;
    }

    public void mp(int i) {
        this.id = i;
    }

    public void p(int i) {
        this.oy = i;
    }

    public void q(String str) {
        this.f3788a = str;
    }

    public String qj() {
        return this.i;
    }

    public void re(int i) {
        this.eg = i;
    }

    public void sl(String str) {
        this.p = str;
    }

    public void t(String str) {
        this.x = str;
    }

    public void ut(int i) {
        this.zh = i;
    }

    public void v(String str) {
        this.i = str;
    }

    public void vr(int i) {
        this.el = i;
    }

    public void wy(int i) {
        this.ez = i;
    }

    public void x(int i) {
        this.vu = i;
    }

    public void y(int i) {
        this.w = i;
    }

    public void z(int i) {
        this.gh = i;
    }

    public void ax(int i) {
        this.gu = i;
    }

    public void c(String str) {
        this.er = str;
    }

    public void dm(String str) {
        this.q = str;
    }

    public void dw(String str) {
        this.ow = str;
    }

    public void e(int i) {
        this.b = i;
    }

    public void eb(float f) {
        this.re = f;
    }

    public void ek(int i) {
        this.oj = i;
    }

    public void f(int i) {
        this.d = i;
    }

    public void g(int i) {
        this.aa = i;
    }

    public void gi(String str) {
        this.hb = str;
    }

    public void i(String str) {
        this.vz = str;
    }

    public void ix(float f) {
        this.ix = f;
    }

    public void iy(int i) {
        this.au = i;
    }

    public void jf(String str) {
        this.qm = str;
    }

    public void k(float f) {
        this.k = f;
    }

    public void l(float f) {
        this.l = f;
    }

    public void lg(String str) {
        this.g = str;
    }

    public void m(int i) {
        this.j = i;
    }

    public void mi(String str) {
        this.f = str;
    }

    public void p(String str) {
        this.h = str;
    }

    public void q(int i) {
        this.o = i;
    }

    public void qj(int i) {
        this.gv = i;
    }

    public void re(float f) {
        this.mi = f;
    }

    public void sl(int i) {
        this.uh = i;
    }

    public void t(int i) {
        this.tp = i;
    }

    public void v(int i) {
        this.yq = i;
    }

    public void x(String str) {
        this.zr = str;
    }

    public void ax(boolean z) {
        this.od = z;
    }

    public void dm(int i) {
        this.gi = i;
    }

    public void e(boolean z) {
        this.rh = z;
    }

    public void eb(String str) {
        this.e = str;
    }

    public void ek(boolean z) {
        this.ca = z;
    }

    public void f(boolean z) {
        this.co = z;
    }

    public void ix(boolean z) {
        this.eb = z;
    }

    public void iy(boolean z) {
        this.yi = z;
    }

    public void k(String str) {
        this.ek = str;
    }

    public void l(double d) {
        this.sl = d;
    }

    public void lg(int i) {
        this.by = i;
    }

    public void m(boolean z) {
        this.s = z;
    }

    public void mi(int i) {
        this.dw = i;
    }

    public void q(boolean z) {
        this.oc = z;
    }

    public void re(String str) {
        this.iy = str;
    }

    public void sl(boolean z) {
        this.fi = z;
    }

    public void t(boolean z) {
        this.yx = z;
    }

    public void v(boolean z) {
        this.ds = z;
    }

    public void dm(boolean z) {
        this.an = z;
    }

    public void eb(double d) {
        this.z = d;
    }

    public void ix(double d) {
        this.v = d;
    }

    public void k(double d) {
        this.qj = d;
    }

    public void l(String str) {
        this.ax = str;
    }

    public void lg(boolean z) {
        this.nh = z;
    }

    public void mi(boolean z) {
        this.ja = z;
    }

    public void re(double d) {
        this.zw = d;
    }

    public void eb(boolean z) {
        this.rt = z;
    }

    public void ix(String str) {
        this.t = str;
    }

    public void k(boolean z) {
        this.ut = z;
    }

    public void l(boolean z) {
        this.c = z;
    }

    public void re(boolean z) {
        this.jz = z;
    }

    public void eb(JSONObject jSONObject) {
        this.qk = jSONObject;
    }

    public void ix(JSONObject jSONObject) {
        this.px = jSONObject;
    }

    public void k(JSONObject jSONObject) {
        this.hu = jSONObject;
    }

    public void l(JSONObject jSONObject) {
        this.wd = jSONObject;
    }

    public void ix(List<String> list) {
        this.nx = list;
    }

    public boolean st() {
        return this.wg;
    }

    public void st(boolean z) {
        this.wg = z;
    }

    public void st(int i) {
        this.ws = i;
    }

    public void st(double d) {
        this.eu = d;
    }

    public void st(String str) {
        this.sj = str;
    }

    public void st(float f) {
        this.st = f;
    }

    public void st(List<st> list) {
        this.jn = list;
    }

    public void st(long j) {
        this.fq = j;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void st(re reVar, JSONObject jSONObject) {
        if (reVar == null || jSONObject == null) {
            return;
        }
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            next.hashCode();
            char c = 65535;
            switch (next.hashCode()) {
                case -2067713583:
                    if (next.equals("isShowBgControl")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1965619659:
                    if (next.equals("clickArea")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1912831834:
                    if (next.equals("triggerSlideDirection")) {
                        c = 2;
                        break;
                    }
                    break;
                case -1885934767:
                    if (next.equals("bgImgUrl")) {
                        c = 3;
                        break;
                    }
                    break;
                case -1822062213:
                    if (next.equals("lineCount")) {
                        c = 4;
                        break;
                    }
                    break;
                case -1821293778:
                    if (next.equals("openPlayableLandingPage")) {
                        c = 5;
                        break;
                    }
                    break;
                case -1813937113:
                    if (next.equals("lineLimit")) {
                        c = 6;
                        break;
                    }
                    break;
                case -1578250488:
                    if (next.equals("interactBgColor")) {
                        c = 7;
                        break;
                    }
                    break;
                case -1501175880:
                    if (next.equals("paddingLeft")) {
                        c = '\b';
                        break;
                    }
                    break;
                case -1422965251:
                    if (next.equals("adType")) {
                        c = '\t';
                        break;
                    }
                    break;
                case -1383228885:
                    if (next.equals("bottom")) {
                        c = '\n';
                        break;
                    }
                    break;
                case -1224696685:
                    if (next.equals(TtmlNode.ATTR_TTS_FONT_FAMILY)) {
                        c = 11;
                        break;
                    }
                    break;
                case -1221029593:
                    if (next.equals("height")) {
                        c = '\f';
                        break;
                    }
                    break;
                case -1065511464:
                    if (next.equals(TtmlNode.ATTR_TTS_TEXT_ALIGN)) {
                        c = '\r';
                        break;
                    }
                    break;
                case -1063257157:
                    if (next.equals("alignItems")) {
                        c = 14;
                        break;
                    }
                    break;
                case -1046708884:
                    if (next.equals("interactValidate")) {
                        c = 15;
                        break;
                    }
                    break;
                case -1044792121:
                    if (next.equals("marginTop")) {
                        c = 16;
                        break;
                    }
                    break;
                case -1019884910:
                    if (next.equals("useBottom")) {
                        c = 17;
                        break;
                    }
                    break;
                case -1005195314:
                    if (next.equals("triggerSlideMinDistance")) {
                        c = 18;
                        break;
                    }
                    break;
                case -962590849:
                    if (next.equals(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION)) {
                        c = 19;
                        break;
                    }
                    break;
                case -912366651:
                    if (next.equals("tagMaxCount")) {
                        c = 20;
                        break;
                    }
                    break;
                case -848877971:
                    if (next.equals("interactHiddenTime")) {
                        c = 21;
                        break;
                    }
                    break;
                case -836058546:
                    if (next.equals("useTop")) {
                        c = 22;
                        break;
                    }
                    break;
                case -734428249:
                    if (next.equals(TtmlNode.ATTR_TTS_FONT_WEIGHT)) {
                        c = 23;
                        break;
                    }
                    break;
                case -731417480:
                    if (next.equals("zIndex")) {
                        c = 24;
                        break;
                    }
                    break;
                case -709393864:
                    if (next.equals("timingStart")) {
                        c = 25;
                        break;
                    }
                    break;
                case -515807685:
                    if (next.equals("lineHeight")) {
                        c = 26;
                        break;
                    }
                    break;
                case -321658193:
                    if (next.equals("textFlowDuration")) {
                        c = 27;
                        break;
                    }
                    break;
                case -295409451:
                    if (next.equals("useRight")) {
                        c = 28;
                        break;
                    }
                    break;
                case -289173127:
                    if (next.equals("marginBottom")) {
                        c = 29;
                        break;
                    }
                    break;
                case -204859874:
                    if (next.equals("bgColor")) {
                        c = 30;
                        break;
                    }
                    break;
                case -191748762:
                    if (next.equals("isClickEventIntercept")) {
                        c = 31;
                        break;
                    }
                    break;
                case -148259282:
                    if (next.equals("useLeft")) {
                        c = ' ';
                        break;
                    }
                    break;
                case -51738487:
                    if (next.equals("widthMode")) {
                        c = '!';
                        break;
                    }
                    break;
                case 115029:
                    if (next.equals(Constant.MAP_KEY_TOP)) {
                        c = '\"';
                        break;
                    }
                    break;
                case 3076010:
                    if (next.equals("data")) {
                        c = '#';
                        break;
                    }
                    break;
                case 3317767:
                    if (next.equals(TtmlNode.LEFT)) {
                        c = Typography.dollar;
                        break;
                    }
                    break;
                case 3327652:
                    if (next.equals("loop")) {
                        c = '%';
                        break;
                    }
                    break;
                case 90130308:
                    if (next.equals("paddingTop")) {
                        c = Typography.amp;
                        break;
                    }
                    break;
                case 92903173:
                    if (next.equals("align")) {
                        c = '\'';
                        break;
                    }
                    break;
                case 94842723:
                    if (next.equals("color")) {
                        c = '(';
                        break;
                    }
                    break;
                case 108511772:
                    if (next.equals("right")) {
                        c = ')';
                        break;
                    }
                    break;
                case 113126854:
                    if (next.equals("width")) {
                        c = '*';
                        break;
                    }
                    break;
                case 164611121:
                    if (next.equals("timingEnd")) {
                        c = '+';
                        break;
                    }
                    break;
                case 202355100:
                    if (next.equals("paddingBottom")) {
                        c = ',';
                        break;
                    }
                    break;
                case 247204452:
                    if (next.equals("allowTextFlow")) {
                        c = '-';
                        break;
                    }
                    break;
                case 302841174:
                    if (next.equals("interactWontHide")) {
                        c = '.';
                        break;
                    }
                    break;
                case 365601008:
                    if (next.equals(TtmlNode.ATTR_TTS_FONT_SIZE)) {
                        c = JsonPointer.SEPARATOR;
                        break;
                    }
                    break;
                case 428975654:
                    if (next.equals("justifyVertical")) {
                        c = '0';
                        break;
                    }
                    break;
                case 439444041:
                    if (next.equals("interactVisibleTime")) {
                        c = '1';
                        break;
                    }
                    break;
                case 713848971:
                    if (next.equals("paddingRight")) {
                        c = '2';
                        break;
                    }
                    break;
                case 722830999:
                    if (next.equals("borderColor")) {
                        c = '3';
                        break;
                    }
                    break;
                case 737768677:
                    if (next.equals("borderStyle")) {
                        c = '4';
                        break;
                    }
                    break;
                case 747804969:
                    if (next.equals("position")) {
                        c = '5';
                        break;
                    }
                    break;
                case 791643104:
                    if (next.equals("isDataFixed")) {
                        c = '6';
                        break;
                    }
                    break;
                case 975087886:
                    if (next.equals("marginRight")) {
                        c = '7';
                        break;
                    }
                    break;
                case 1110826708:
                    if (next.equals("justifyHorizontal")) {
                        c = '8';
                        break;
                    }
                    break;
                case 1122368895:
                    if (next.equals("interactPosition")) {
                        c = '9';
                        break;
                    }
                    break;
                case 1188229042:
                    if (next.equals("lineFeed")) {
                        c = ':';
                        break;
                    }
                    break;
                case 1332036739:
                    if (next.equals("interactText")) {
                        c = ';';
                        break;
                    }
                    break;
                case 1332055696:
                    if (next.equals("interactType")) {
                        c = Typography.less;
                        break;
                    }
                    break;
                case 1349188574:
                    if (next.equals("borderRadius")) {
                        c = '=';
                        break;
                    }
                    break;
                case 1360828714:
                    if (next.equals("clickTigger")) {
                        c = Typography.greater;
                        break;
                    }
                    break;
                case 1490178922:
                    if (next.equals("heightMode")) {
                        c = '?';
                        break;
                    }
                    break;
                case 1761274325:
                    if (next.equals("textFlowType")) {
                        c = '@';
                        break;
                    }
                    break;
                case 1824903757:
                    if (next.equals("borderSize")) {
                        c = 'A';
                        break;
                    }
                    break;
                case 1970934485:
                    if (next.equals("marginLeft")) {
                        c = 'B';
                        break;
                    }
                    break;
                case 2111078717:
                    if (next.equals("letterSpacing")) {
                        c = 'C';
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    reVar.l(jSONObject.optBoolean(next, false));
                    break;
                case 1:
                    reVar.ek(jSONObject.optString(next));
                    break;
                case 2:
                    reVar.dw(jSONObject.optString(next));
                    break;
                case 3:
                    reVar.mi(jSONObject.optString(next));
                    break;
                case 4:
                    reVar.lg(jSONObject.optInt(next));
                    break;
                case 5:
                    reVar.f(jSONObject.optBoolean(next));
                    break;
                case 6:
                    reVar.re(jSONObject.optBoolean(next));
                    break;
                case 7:
                    reVar.t(jSONObject.optString(next));
                    break;
                case '\b':
                    reVar.re((float) jSONObject.optDouble(next));
                    break;
                case '\t':
                    reVar.ix(jSONObject.optString(next));
                    break;
                case '\n':
                    reVar.p(jSONObject.optInt(next));
                    break;
                case 11:
                    reVar.l(jSONObject.optString(next));
                    break;
                case '\f':
                    reVar.l((float) jSONObject.optDouble(next));
                    break;
                case '\r':
                    reVar.k(jSONObject.optString(next));
                    break;
                case 14:
                    reVar.jf(jSONObject.optString(next));
                    break;
                case 15:
                    reVar.ix(jSONObject.optBoolean(next));
                    break;
                case 16:
                    reVar.m(jSONObject.optInt(next));
                    break;
                case 17:
                    reVar.m(jSONObject.optBoolean(next));
                    break;
                case 18:
                    reVar.st(jSONObject.optLong(next));
                    break;
                case 19:
                    reVar.i(jSONObject.optString(next));
                    break;
                case 20:
                    reVar.iy(jSONObject.optInt(next));
                    break;
                case 21:
                    reVar.c(jSONObject.optInt(next));
                    break;
                case 22:
                    reVar.lg(jSONObject.optBoolean(next));
                    break;
                case 23:
                    reVar.ek(jSONObject.optInt(next));
                    break;
                case 24:
                    reVar.x(jSONObject.optInt(next));
                    break;
                case 25:
                    reVar.ix(jSONObject.optDouble(next));
                    break;
                case 26:
                    reVar.re(jSONObject.optDouble(next));
                    break;
                case 27:
                    reVar.q(jSONObject.optInt(next));
                    break;
                case 28:
                    reVar.dm(jSONObject.optBoolean(next));
                    break;
                case 29:
                    reVar.v(jSONObject.optInt(next));
                    break;
                case 30:
                    reVar.re(jSONObject.optString(next));
                    break;
                case 31:
                    reVar.ax(jSONObject.optBoolean(next));
                    break;
                case ' ':
                    reVar.mi(jSONObject.optBoolean(next));
                    break;
                case '!':
                    reVar.v(jSONObject.optString(next));
                    break;
                case '\"':
                    reVar.i(jSONObject.optInt(next));
                    break;
                case '#':
                    reVar.g(jSONObject.optString(next));
                    break;
                case '$':
                    reVar.g(jSONObject.optInt(next));
                    break;
                case '%':
                    reVar.st(jSONObject.optBoolean(next));
                    break;
                case '&':
                    reVar.dm((float) jSONObject.optDouble(next));
                    break;
                case '\'':
                    reVar.q(jSONObject.optString(next));
                    break;
                case '(':
                    reVar.eb(jSONObject.optString(next));
                    break;
                case ')':
                    reVar.jf(jSONObject.optInt(next));
                    break;
                case '*':
                    reVar.k((float) jSONObject.optDouble(next));
                    break;
                case '+':
                    reVar.l(jSONObject.optDouble(next));
                    break;
                case ',':
                    reVar.eb((float) jSONObject.optDouble(next));
                    break;
                case '-':
                    reVar.v(jSONObject.optBoolean(next));
                    break;
                case '.':
                    reVar.ax(jSONObject.optBoolean(next));
                    break;
                case '/':
                    reVar.lg((float) jSONObject.optDouble(next));
                    break;
                case '0':
                    reVar.f(jSONObject.optString(next));
                    break;
                case '1':
                    reVar.z(jSONObject.optInt(next));
                    break;
                case '2':
                    reVar.mi((float) jSONObject.optDouble(next));
                    break;
                case '3':
                    reVar.dm(jSONObject.optString(next));
                    break;
                case '4':
                    reVar.lg(jSONObject.optString(next));
                    break;
                case '5':
                    reVar.e(jSONObject.optInt(next));
                    break;
                case '6':
                    reVar.eb(jSONObject.optBoolean(next));
                    break;
                case '7':
                    reVar.t(jSONObject.optInt(next));
                    break;
                case '8':
                    reVar.iy(jSONObject.optString(next));
                    break;
                case '9':
                    JSONObject optJSONObject = jSONObject.optJSONObject(next);
                    if (optJSONObject == null) {
                        break;
                    } else {
                        reVar.mi(optJSONObject.optInt("translateY", 0));
                        reVar.dm(optJSONObject.optInt("translateX", 0));
                        reVar.k(optJSONObject.optDouble("scaleX", 0.0d));
                        reVar.eb(optJSONObject.optDouble("scaleY", 0.0d));
                        break;
                    }
                case ':':
                    reVar.k(jSONObject.optBoolean(next));
                    break;
                case ';':
                    reVar.sl(jSONObject.optString(next));
                    break;
                case '<':
                    reVar.ax(jSONObject.optString(next));
                    break;
                case '=':
                    reVar.st((float) jSONObject.optDouble(next));
                    break;
                case '>':
                    reVar.e(jSONObject.optString(next));
                    break;
                case '?':
                    reVar.m(jSONObject.optString(next));
                    break;
                case '@':
                    reVar.f(jSONObject.optInt(next));
                    break;
                case 'A':
                    reVar.ix((float) jSONObject.optDouble(next));
                    break;
                case 'B':
                    reVar.sl(jSONObject.optInt(next));
                    break;
                case 'C':
                    reVar.ax(jSONObject.optInt(next));
                    break;
            }
        }
    }
}
