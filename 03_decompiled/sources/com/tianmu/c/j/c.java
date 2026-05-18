package com.tianmu.c.j;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.tianmu.TianmuSDK;
import com.tianmu.ad.bean.AppInfo;
import com.tianmu.ad.bean.Image;
import com.tianmu.ad.model.INativeAd;
import com.tianmu.biz.utils.c1;
import com.tianmu.biz.utils.f0;
import com.tianmu.biz.utils.f1;
import com.tianmu.biz.utils.y0;
import com.tianmu.c.g.i1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c implements INativeAd {
    protected String A;
    protected List<String> B;
    protected int C;
    protected String D;
    protected String E;
    protected long F;
    protected long G;
    protected int H;
    protected int I;
    protected int J;
    protected int K;
    private String L;
    private long M;
    private String N;
    private String O;
    private Map<String, String> P;
    private boolean Q;
    private boolean R;
    private boolean S;
    private String T;
    private e U;
    protected int b;
    protected String c;
    protected String d;
    protected Image e;
    protected List<Image> f;
    protected String g;
    protected String h;
    protected q i;
    protected r j;
    protected a l;
    protected boolean m;
    protected boolean n;
    protected boolean o;
    protected boolean p;
    protected int q;
    protected int r;
    protected int s;
    protected int t;
    protected String u;
    protected String v;
    protected String w;
    protected int x;
    protected int y;
    protected String z;
    private int V = 0;
    private boolean W = false;
    private boolean X = false;

    /* renamed from: a, reason: collision with root package name */
    protected String f10670a = f1.a();
    protected com.tianmu.c.q.b k = W();

    private HashMap<String, String> m0() {
        String str;
        String str2;
        HashMap<String, String> hashMap = new HashMap<>();
        if (X()) {
            hashMap.put("__TM_AZ_GROUP__", String.valueOf(m()));
            str = "__TM_AZ_INFO__";
            str2 = l();
        } else {
            str = "__TM_COMBINE_INFO__";
            str2 = this.T;
        }
        hashMap.put(str, str2);
        if (J() == 1 || J() == 2) {
            hashMap.put("__TM_CLICK_GROUP__", String.valueOf(p()));
        }
        return hashMap;
    }

    public List<String> A() {
        q qVar = this.i;
        if (qVar != null) {
            return qVar.h();
        }
        return null;
    }

    public List<String> B() {
        q qVar = this.i;
        if (qVar != null) {
            return qVar.i();
        }
        return null;
    }

    public int C() {
        return this.x;
    }

    public int D() {
        return this.y;
    }

    public String E() {
        return this.f10670a;
    }

    public String F() {
        return this.v;
    }

    public int G() {
        return this.q;
    }

    public List<String> H() {
        q qVar = this.i;
        if (qVar != null) {
            return qVar.j();
        }
        return null;
    }

    public int I() {
        return this.C;
    }

    public int J() {
        return this.V;
    }

    public int K() {
        e eVar = this.U;
        if (eVar != null) {
            return eVar.e();
        }
        return 0;
    }

    public String L() {
        a aVar = this.l;
        return (aVar == null || TextUtils.isEmpty(aVar.b())) ? "" : this.l.b();
    }

    public com.tianmu.c.q.b M() {
        return this.k;
    }

    public String N() {
        return !TextUtils.isEmpty(getDeepLinkUrl()) ? "点击前往查看更多" : a0() ? "点击下载查看更多" : "点击查看详情";
    }

    public double O() {
        if (!TextUtils.isEmpty(this.z)) {
            try {
                return Double.parseDouble(this.z);
            } catch (Exception unused) {
            }
        }
        return 0.0d;
    }

    public String P() {
        return !TextUtils.isEmpty(getDeepLinkUrl()) ? "点击前往第三方应用" : a0() ? "点击开始下载应用" : "点击前往查看详情";
    }

    public String Q() {
        return this.L;
    }

    public String R() {
        e eVar = this.U;
        return eVar != null ? eVar.g() : "";
    }

    public double S() {
        e eVar = this.U;
        if (eVar != null) {
            return eVar.h();
        }
        return 0.0d;
    }

    public r T() {
        return this.j;
    }

    public List<String> U() {
        q qVar = this.i;
        if (qVar != null) {
            return qVar.y();
        }
        return null;
    }

    public String V() {
        return this.u;
    }

    public com.tianmu.c.q.b W() {
        return new com.tianmu.c.q.b();
    }

    public boolean X() {
        return this.W;
    }

    public boolean Y() {
        return this.S;
    }

    public boolean Z() {
        e eVar = this.U;
        if (eVar != null) {
            return eVar.f();
        }
        return true;
    }

    public int a() {
        return this.r;
    }

    public boolean a0() {
        return a() == 3;
    }

    public String b() {
        return !TextUtils.isEmpty(getDeepLinkUrl()) ? "点击前往" : a0() ? "立即下载" : "查看详情";
    }

    public boolean b0() {
        return this.b == 1;
    }

    public Map<String, String> c() {
        return this.P;
    }

    public boolean c0() {
        return this.C >= 0;
    }

    public String d() {
        return this.O;
    }

    public boolean d0() {
        return false;
    }

    @Override // com.tianmu.ad.model.INativeAd
    public void destroy() {
        this.k = null;
        f0.a("TianmuInfoLog", "ad info release");
    }

    public String e() {
        return this.N;
    }

    public boolean e0() {
        return this.x == 2 && this.y == 22;
    }

    public String f() {
        if (!TextUtils.isEmpty(this.w) && this.w.length() > 0) {
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < this.w.length(); i3++) {
                i = Pattern.compile("[一-龥]").matcher(String.valueOf(this.w.charAt(i3))).find() ? i + 2 : i + 1;
                if (i > 10) {
                    break;
                }
                i2++;
            }
            if (i2 < this.w.length()) {
                return this.w.substring(0, i2);
            }
        }
        return this.w;
    }

    public boolean f0() {
        if (TextUtils.isEmpty(this.D)) {
            return this.R;
        }
        return false;
    }

    public h g() {
        return new h(this.A);
    }

    public boolean g0() {
        return this.Q;
    }

    @Override // com.tianmu.ad.model.INativeAd
    public String getAppIconUrl() {
        a aVar = this.l;
        if (aVar != null && !TextUtils.isEmpty(aVar.c())) {
            return this.l.c();
        }
        Image image = this.e;
        return image != null ? image.getUrl() : "";
    }

    @Override // com.tianmu.ad.model.INativeAd
    public String getAppName() {
        a aVar = this.l;
        return (aVar == null || TextUtils.isEmpty(aVar.d())) ? this.c : this.l.d();
    }

    @Override // com.tianmu.ad.model.INativeAd
    public String getDeepLinkUrl() {
        return this.g;
    }

    @Override // com.tianmu.ad.model.INativeAd
    public String getDesc() {
        return this.d;
    }

    @Override // com.tianmu.ad.model.INativeAd
    public int getHeight() {
        return this.K;
    }

    @Override // com.tianmu.ad.model.INativeAd
    public String getImageUrl() {
        Image image = this.e;
        if (image == null) {
            List<Image> list = this.f;
            if (list == null || list.isEmpty() || this.f.get(0) == null) {
                return "";
            }
            image = this.f.get(0);
        }
        return image.getUrl();
    }

    @Override // com.tianmu.ad.model.INativeAd
    public List<String> getImageUrlList() {
        List<Image> list = this.f;
        if (list == null || list.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Image image : this.f) {
            if (image != null && !TextUtils.isEmpty(image.getUrl())) {
                arrayList.add(image.getUrl());
            }
        }
        return arrayList;
    }

    @Override // com.tianmu.ad.model.INativeAd
    public String getLandingPageUrl() {
        return this.h;
    }

    @Override // com.tianmu.ad.model.INativeAd
    public String getTitle() {
        return this.c;
    }

    @Override // com.tianmu.ad.model.INativeAd
    public int getWidth() {
        return this.J;
    }

    public String h() {
        Context context;
        int i;
        if (TextUtils.isEmpty(this.w)) {
            context = TianmuSDK.getInstance().getContext();
            i = i1.j;
        } else {
            context = TianmuSDK.getInstance().getContext();
            i = i1.k;
        }
        return context.getString(i);
    }

    public boolean h0() {
        e eVar = this.U;
        if (eVar != null) {
            return eVar.j();
        }
        return false;
    }

    public AppInfo i() {
        a aVar = this.l;
        if (aVar != null) {
            return new AppInfo(aVar);
        }
        return null;
    }

    public void i0() {
        if (this.p) {
            return;
        }
        this.p = true;
        com.tianmu.c.p.n.b().a(k(), m0(), false);
    }

    @Override // com.tianmu.ad.model.INativeAd
    public boolean isVideo() {
        return false;
    }

    public a j() {
        return this.l;
    }

    public void j0() {
        if (this.m) {
            return;
        }
        this.m = true;
        com.tianmu.c.p.n.b().a(s(), m0(), false);
    }

    public List<String> k() {
        q qVar = this.i;
        if (qVar != null) {
            return qVar.a();
        }
        return null;
    }

    public void k0() {
        if (this.n) {
            return;
        }
        this.n = true;
        com.tianmu.c.p.n.b().a(r(), m0(), false);
    }

    public String l() {
        e eVar = this.U;
        return eVar != null ? eVar.b() : "";
    }

    public void l0() {
        if (this.o) {
            return;
        }
        this.o = true;
        com.tianmu.c.p.n.b().a(U(), m0(), false);
    }

    public int m() {
        e eVar = this.U;
        if (eVar != null) {
            return eVar.c();
        }
        return 0;
    }

    public int n() {
        return this.t;
    }

    public int o() {
        int a2;
        return (!com.tianmu.biz.utils.l.b() || (a2 = com.tianmu.biz.utils.l.a()) <= 0) ? this.s : a2;
    }

    @Override // com.tianmu.ad.model.INativeAd
    public String onlyGetAppIconUrl() {
        a aVar = this.l;
        return (aVar == null || TextUtils.isEmpty(aVar.c())) ? "" : this.l.c();
    }

    public int p() {
        e eVar = this.U;
        if (eVar != null) {
            return eVar.d();
        }
        return 0;
    }

    public List<String> q() {
        q qVar = this.i;
        if (qVar != null) {
            return qVar.b();
        }
        return null;
    }

    public List<String> r() {
        q qVar = this.i;
        if (qVar != null) {
            return qVar.c();
        }
        return null;
    }

    @Override // com.tianmu.ad.model.INativeAd
    public void readyTouch(View view) {
        com.tianmu.c.q.b bVar = this.k;
        if (bVar != null) {
            bVar.b(view);
        }
    }

    public List<String> s() {
        q qVar = this.i;
        if (qVar != null) {
            return qVar.d();
        }
        return null;
    }

    public List<String> t() {
        q qVar = this.i;
        if (qVar != null) {
            return qVar.e();
        }
        return null;
    }

    public List<String> u() {
        q qVar = this.i;
        if (qVar != null) {
            return qVar.f();
        }
        return null;
    }

    public List<String> v() {
        q qVar = this.i;
        if (qVar != null) {
            return qVar.g();
        }
        return null;
    }

    public List<String> w() {
        return this.B;
    }

    public long x() {
        return this.M;
    }

    public Image y() {
        Image image = this.e;
        if (image != null) {
            return image;
        }
        List<Image> list = this.f;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return this.f.get(0);
    }

    public List<Image> z() {
        return this.f;
    }

    public void a(double d) {
    }

    public void b(int i) {
        this.t = i;
    }

    public void c(int i) {
        this.s = i;
    }

    public void d(int i) {
        q qVar = this.i;
        if (qVar != null) {
            qVar.a(i);
        }
    }

    public void e(int i) {
        this.x = i;
    }

    public void f(int i) {
        this.y = i;
    }

    public void g(int i) {
        this.b = i;
    }

    public void h(int i) {
        this.q = i;
    }

    public void i(int i) {
        this.C = i;
    }

    public void j(int i) {
        this.V = i;
        com.tianmu.c.q.b bVar = this.k;
        if (bVar != null) {
            bVar.a(i);
        }
    }

    public void k(int i) {
        this.I = i;
    }

    public void l(int i) {
        this.H = i;
    }

    public void m(String str) {
        this.L = str;
    }

    public void n(String str) {
        this.D = str;
    }

    public void o(String str) {
        this.u = str;
    }

    public void a(int i) {
        this.r = i;
    }

    public void b(long j) {
        this.M = j;
    }

    public void c(long j) {
        this.G = j;
    }

    public void d(long j) {
        this.M = j - c1.a();
    }

    public void e(String str) {
    }

    public void f(String str) {
        this.T = str;
        com.tianmu.c.q.b bVar = this.k;
        if (bVar != null) {
            bVar.b(str);
        }
    }

    public void g(String str) {
        this.g = str;
    }

    public void h(String str) {
        this.d = str;
    }

    public void i(String str) {
        this.h = str;
    }

    public void j(String str) {
        this.v = str;
    }

    public void k(String str) {
        this.z = str;
    }

    public void l(String str) {
        this.c = str;
    }

    public void a(int i, int i2) {
        this.J = i;
        this.K = i2;
    }

    public void b(String str) {
        this.N = str;
    }

    public void c(String str) {
        this.w = str;
    }

    public void d(String str) {
        this.A = str;
    }

    public void a(int i, String str, String str2, String str3) {
        if (this.X) {
            return;
        }
        this.X = true;
        if (TextUtils.isEmpty(V())) {
            return;
        }
        com.tianmu.c.p.n.b().a(y0.a(V(), i, str, str2, str3), false);
    }

    public void b(List<Image> list) {
        this.f = list;
    }

    public void c(boolean z) {
        this.R = z;
    }

    public void d(boolean z) {
        this.Q = z;
    }

    public void a(long j) {
        this.F = j;
    }

    public void b(boolean z) {
        this.S = z;
    }

    public void a(View view) {
        com.tianmu.c.q.b bVar = this.k;
        if (bVar != null) {
            bVar.a(view);
        }
    }

    public void a(Image image) {
        this.e = image;
    }

    public void a(a aVar) {
        this.l = aVar;
    }

    public void a(e eVar) {
        this.U = eVar;
        com.tianmu.c.q.b bVar = this.k;
        if (bVar != null) {
            bVar.a(eVar);
        }
    }

    public void a(q qVar) {
        this.i = qVar;
    }

    public void a(r rVar) {
        this.j = rVar;
    }

    public void a(String str) {
        this.O = str;
    }

    public void a(List<String> list) {
        this.B = list;
    }

    public void a(Map<String, String> map) {
        this.P = map;
    }

    public void a(boolean z) {
        this.W = z;
        com.tianmu.c.q.b bVar = this.k;
        if (bVar != null) {
            bVar.a(z);
        }
    }
}
