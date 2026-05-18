package com.opos.mobad.k.b;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import com.opos.mobad.ad.d.l;
import com.opos.mobad.ad.d.q;
import com.opos.mobad.cmn.func.b.h;
import com.opos.mobad.model.data.AdItemData;
import com.opos.mobad.model.data.AppPrivacyData;
import com.opos.mobad.model.data.MaterialData;
import com.opos.mobad.model.data.MaterialFileData;
import com.umeng.socialize.bean.HandlerRequestCode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a implements com.opos.mobad.ad.d.d {

    /* renamed from: a, reason: collision with root package name */
    protected Context f8407a;
    private com.opos.mobad.k.c b;
    private AdItemData c;
    private MaterialData d;
    private List<com.opos.mobad.ad.d.e> e = null;
    private List<com.opos.mobad.ad.d.e> f = null;
    private long g = SystemClock.elapsedRealtime();
    private boolean h = false;
    private boolean i = false;
    private boolean j = false;
    private l k;

    /* renamed from: com.opos.mobad.k.b.a$a, reason: collision with other inner class name */
    public static class C0944a implements l {

        /* renamed from: a, reason: collision with root package name */
        private AppPrivacyData f8408a;

        public C0944a(AppPrivacyData appPrivacyData) {
            this.f8408a = appPrivacyData;
        }

        @Override // com.opos.mobad.ad.d.b
        public String a() {
            AppPrivacyData appPrivacyData = this.f8408a;
            if (appPrivacyData == null) {
                return null;
            }
            return appPrivacyData.d;
        }

        @Override // com.opos.mobad.ad.d.b
        public String b() {
            AppPrivacyData appPrivacyData = this.f8408a;
            if (appPrivacyData == null) {
                return null;
            }
            return appPrivacyData.c;
        }

        @Override // com.opos.mobad.ad.d.b
        public String c() {
            AppPrivacyData appPrivacyData = this.f8408a;
            if (appPrivacyData == null) {
                return null;
            }
            return appPrivacyData.e;
        }

        @Override // com.opos.mobad.ad.d.l
        public String d() {
            AppPrivacyData appPrivacyData = this.f8408a;
            if (appPrivacyData == null) {
                return null;
            }
            return appPrivacyData.b;
        }

        @Override // com.opos.mobad.ad.d.l
        public String e() {
            AppPrivacyData appPrivacyData = this.f8408a;
            if (appPrivacyData == null) {
                return null;
            }
            return appPrivacyData.f8519a;
        }

        @Override // com.opos.mobad.ad.d.l
        public String f() {
            AppPrivacyData appPrivacyData = this.f8408a;
            if (appPrivacyData == null) {
                return null;
            }
            return appPrivacyData.f;
        }
    }

    public a(Context context, com.opos.mobad.k.c cVar, AdItemData adItemData) {
        this.f8407a = context;
        this.b = cVar;
        this.c = adItemData;
        this.d = adItemData.i().get(0);
        if (this.c.T() != null) {
            this.k = new C0944a(this.c.T());
        }
    }

    private int m() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        com.opos.cmn.an.f.a.b("NativeAdDataImpl", "mReqAdTime=" + this.g + ",mHasAdShow=" + this.h + ",nowTime=" + elapsedRealtime + ",getShowInterval=" + this.c.r());
        int i = this.h ? 10200 : elapsedRealtime - this.g > ((long) (this.c.r() * 60000)) ? HandlerRequestCode.HONOR_REQUEST_CODE : 0;
        com.opos.cmn.an.f.a.b("NativeAdDataImpl", "getAdShowStatus =" + i);
        return i;
    }

    private int n() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        com.opos.cmn.an.f.a.b("NativeAdDataImpl", "mReqAdTime=" + this.g + ",mHasAdShow=" + this.h + ",mHasAdClick=" + this.i + ",nowTime=" + elapsedRealtime + ",getClickInterval=" + this.c.s());
        int i = !this.h ? 10202 : this.i ? 10203 : elapsedRealtime - this.g > ((long) (this.c.s() * 60000)) ? 10204 : 0;
        com.opos.cmn.an.f.a.b("NativeAdDataImpl", "getAdClickStatus =" + i);
        return i;
    }

    @Override // com.opos.mobad.ad.d.d
    public String a() {
        return this.d.f();
    }

    @Override // com.opos.mobad.ad.d.d
    public String b() {
        return this.d.g();
    }

    @Override // com.opos.mobad.ad.d.d
    public List<com.opos.mobad.ad.d.e> c() {
        List<MaterialData> i;
        List<MaterialFileData> h;
        if (this.e == null && (i = this.c.i()) != null && i.size() > 0) {
            for (MaterialData materialData : i) {
                if (materialData != null && (h = materialData.h()) != null && h.size() > 0) {
                    this.e = new ArrayList();
                    for (MaterialFileData materialFileData : h) {
                        if (materialFileData != null) {
                            this.e.add(new b(materialFileData));
                        }
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("getIconFiles =");
        List<com.opos.mobad.ad.d.e> list = this.e;
        sb.append(list != null ? Integer.valueOf(list.size()) : com.igexin.push.core.b.m);
        com.opos.cmn.an.f.a.b("NativeAdDataImpl", sb.toString());
        return this.e;
    }

    @Override // com.opos.mobad.ad.d.d
    public List<com.opos.mobad.ad.d.e> d() {
        List<MaterialData> i;
        List<MaterialFileData> e;
        if (this.f == null && (i = this.c.i()) != null && i.size() > 0) {
            for (MaterialData materialData : i) {
                if (materialData != null && (e = materialData.e()) != null && e.size() > 0) {
                    this.f = new ArrayList();
                    for (MaterialFileData materialFileData : e) {
                        if (materialFileData != null) {
                            this.f.add(new b(materialFileData));
                        }
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("getImgFiles =");
        List<com.opos.mobad.ad.d.e> list = this.f;
        sb.append(list != null ? Integer.valueOf(list.size()) : com.igexin.push.core.b.m);
        com.opos.cmn.an.f.a.b("NativeAdDataImpl", sb.toString());
        return this.f;
    }

    @Override // com.opos.mobad.ad.d.d
    public int e() {
        int Z = this.d.Z();
        if (Z == 1 || Z == 2) {
            return 6;
        }
        if (Z != 3 && Z != 4 && Z != 5) {
            if (Z == 20 || Z == 21) {
                return 7;
            }
            if (Z == 30 || Z == 31) {
                return 8;
            }
            if (Z != 34) {
                if (Z == 51) {
                    return 5;
                }
                if (Z == 61) {
                    return 11;
                }
                if (Z != 63) {
                    return Z != 71 ? 0 : 3;
                }
                return 4;
            }
        }
        return 2;
    }

    @Override // com.opos.mobad.ad.d.d
    public int f() {
        return this.d.d();
    }

    @Override // com.opos.mobad.ad.d.d
    public com.opos.mobad.ad.d.e g() {
        MaterialFileData l = this.c.l();
        b bVar = l != null ? new b(l) : null;
        StringBuilder sb = new StringBuilder();
        sb.append("getLogoFile=");
        sb.append(bVar != null ? bVar : com.igexin.push.core.b.m);
        com.opos.cmn.an.f.a.b("NativeAdDataImpl", sb.toString());
        return bVar;
    }

    @Override // com.opos.mobad.ad.d.d
    public boolean h() {
        boolean z = m() == 0;
        com.opos.cmn.an.f.a.b("NativeAdDataImpl", "isAdValid=" + z);
        return z;
    }

    @Override // com.opos.mobad.ad.d.d
    public String i() {
        return this.c.p();
    }

    @Override // com.opos.mobad.ad.d.d
    public String j() {
        String a2 = h.a(this.f8407a, this.c, false);
        com.opos.cmn.an.f.a.b("NativeAdDataImpl", "getClickBnText=" + a2);
        return a2;
    }

    @Override // com.opos.mobad.ad.d.d
    public boolean k() {
        MaterialData materialData;
        boolean z = false;
        if (!this.b.d()) {
            try {
                AdItemData adItemData = this.c;
                if (adItemData != null && (materialData = this.d) != null) {
                    z = this.b.a(adItemData, materialData);
                }
            } catch (Exception e) {
                com.opos.cmn.an.f.a.a("NativeAdDataImpl", "", (Throwable) e);
            }
        }
        com.opos.cmn.an.f.a.b("NativeAdDataImpl", "launchApp=" + z);
        return z;
    }

    @Override // com.opos.mobad.ad.d.d
    public l l() {
        return this.k;
    }

    private String a(int i) {
        switch (i) {
            case 10200:
                return "ad repeat exposure.";
            case HandlerRequestCode.HONOR_REQUEST_CODE /* 10201 */:
                return "ad exposure expired.";
            case 10202:
                return "ad hasn't exposed.";
            case 10203:
                return "ad repeat click.";
            case 10204:
                return "ad click expired.";
            default:
                return "";
        }
    }

    @Override // com.opos.mobad.ad.d.d
    public synchronized void b(View view) {
        try {
            if (!this.b.d()) {
                int n = n();
                if (n == 0) {
                    this.i = true;
                    this.b.a(this.c, true, null, com.opos.mobad.cmn.func.b.a.CLICK_BT, view, this.j);
                } else {
                    this.b.a(this.c, false, null, com.opos.mobad.cmn.func.b.a.CLICK_BT, view, this.j);
                    this.b.b().a(new q(n, a(n)), this);
                }
                if (!this.j) {
                    this.j = true;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.opos.mobad.ad.d.d
    public synchronized void a(View view) {
        try {
            if (!this.b.d()) {
                int m = m();
                if (m == 0) {
                    this.b.b(this.c);
                    this.b.a(view, this.c, true, (Map<String, String>) null);
                    this.h = true;
                } else {
                    this.b.a(view, this.c, false, (Map<String, String>) null);
                    this.b.b().a(new q(m, a(m)), this);
                }
                this.b.a(this.c);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.opos.mobad.ad.d.d
    public boolean a(String str) {
        MaterialData materialData;
        boolean z = false;
        if (!this.b.d()) {
            try {
                if (!com.opos.cmn.an.d.a.a(str) && this.c != null && (materialData = this.d) != null) {
                    z = str.equals(materialData.i());
                    com.opos.cmn.an.f.a.b("NativeAdDataImpl", "isCurrentApp downloadPkgName=" + this.d.i());
                }
            } catch (Exception e) {
                com.opos.cmn.an.f.a.a("NativeAdDataImpl", "", (Throwable) e);
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("isCurrentApp pkgName=");
        if (str == null) {
            str = com.igexin.push.core.b.m;
        }
        sb.append(str);
        sb.append(",result=");
        sb.append(z);
        com.opos.cmn.an.f.a.b("NativeAdDataImpl", sb.toString());
        return z;
    }
}
