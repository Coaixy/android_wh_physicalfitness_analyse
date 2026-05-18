package com.opos.mobad.k.b;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import com.opos.mobad.ad.d.h;
import com.opos.mobad.ad.d.k;
import com.opos.mobad.ad.d.t;
import com.opos.mobad.ad.i;
import com.opos.mobad.model.data.AdItemData;
import com.opos.mobad.model.data.AppPrivacyData;
import com.opos.mobad.model.data.MaterialData;
import com.opos.mobad.model.data.MaterialFileData;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c extends i.a implements h {

    /* renamed from: a, reason: collision with root package name */
    private AdItemData f8410a;
    private MaterialData b;
    private List<com.opos.mobad.ad.d.e> c = null;
    private List<com.opos.mobad.ad.d.e> d = null;
    private final long e = SystemClock.elapsedRealtime();
    private com.opos.mobad.b f;
    private d g;
    private com.opos.mobad.ad.d.b h;
    private String i;
    private com.opos.mobad.cmn.func.adhandler.a j;

    public static class a implements com.opos.mobad.ad.d.b {

        /* renamed from: a, reason: collision with root package name */
        private AppPrivacyData f8411a;

        public a(AppPrivacyData appPrivacyData) {
            this.f8411a = appPrivacyData;
        }

        @Override // com.opos.mobad.ad.d.b
        public String a() {
            AppPrivacyData appPrivacyData = this.f8411a;
            if (appPrivacyData == null) {
                return null;
            }
            return appPrivacyData.d;
        }

        @Override // com.opos.mobad.ad.d.b
        public String b() {
            AppPrivacyData appPrivacyData = this.f8411a;
            if (appPrivacyData == null) {
                return null;
            }
            return appPrivacyData.c;
        }

        @Override // com.opos.mobad.ad.d.b
        public String c() {
            AppPrivacyData appPrivacyData = this.f8411a;
            if (appPrivacyData == null) {
                return null;
            }
            return appPrivacyData.e;
        }
    }

    public c(com.opos.mobad.cmn.func.adhandler.a aVar, AdItemData adItemData, com.opos.mobad.b bVar, String str, com.opos.mobad.ad.privacy.b bVar2, String str2) {
        this.j = aVar;
        this.f8410a = adItemData;
        this.f = bVar.c();
        this.b = adItemData.i().get(0);
        this.g = new d(bVar, aVar, adItemData, str, bVar2);
        if (this.f8410a.T() != null) {
            this.h = new a(this.f8410a.T());
        }
        this.i = str2;
    }

    private int q() {
        int Z = this.b.Z();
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
                if (Z == 63) {
                    return 16;
                }
                if (Z == 71) {
                    return 3;
                }
                if (Z == 50) {
                    return 15;
                }
                if (Z == 51) {
                    return 5;
                }
                if (Z == 60) {
                    return 13;
                }
                if (Z != 61) {
                    return (Z == 80 || Z == 81) ? 14 : 0;
                }
                return 11;
            }
        }
        return 2;
    }

    private boolean r() {
        return (com.opos.mobad.c.b.a().z() & 4) == 0;
    }

    private boolean s() {
        return (com.opos.mobad.c.b.a().z() & 8) == 0;
    }

    private boolean t() {
        return (com.opos.mobad.c.b.a().z() & 16) == 0;
    }

    @Override // com.opos.mobad.ad.d.h
    public String a() {
        return this.b.f();
    }

    @Override // com.opos.mobad.ad.d.h
    public String b() {
        return this.b.g();
    }

    @Override // com.opos.mobad.ad.d.h
    public List<com.opos.mobad.ad.d.e> c() {
        List<MaterialData> i;
        List<MaterialFileData> h;
        if (this.c == null && (i = this.f8410a.i()) != null && i.size() > 0) {
            for (MaterialData materialData : i) {
                if (materialData != null && (h = materialData.h()) != null && h.size() > 0) {
                    this.c = new ArrayList();
                    for (MaterialFileData materialFileData : h) {
                        if (materialFileData != null) {
                            this.c.add(new b(materialFileData));
                        }
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("getIconFiles =");
        List<com.opos.mobad.ad.d.e> list = this.c;
        sb.append(list != null ? Integer.valueOf(list.size()) : com.igexin.push.core.b.m);
        com.opos.cmn.an.f.a.b("NativeAdvanceData", sb.toString());
        return this.c;
    }

    @Override // com.opos.mobad.ad.d.h
    public List<com.opos.mobad.ad.d.e> d() {
        List<MaterialData> i;
        List<MaterialFileData> e;
        if (this.d == null && (i = this.f8410a.i()) != null && i.size() > 0) {
            for (MaterialData materialData : i) {
                if (materialData != null && materialData.Z() != 60 && (e = materialData.e()) != null && e.size() > 0) {
                    this.d = new ArrayList();
                    for (MaterialFileData materialFileData : e) {
                        if (materialFileData != null) {
                            this.d.add(new b(materialFileData));
                        }
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("getImgFiles =");
        List<com.opos.mobad.ad.d.e> list = this.d;
        sb.append(list != null ? Integer.valueOf(list.size()) : com.igexin.push.core.b.m);
        com.opos.cmn.an.f.a.b("NativeAdvanceData", sb.toString());
        return this.d;
    }

    @Override // com.opos.mobad.ad.i.a, com.opos.mobad.ad.i
    public int e() {
        return this.f8410a.ab();
    }

    @Override // com.opos.mobad.ad.i.a, com.opos.mobad.ad.i
    public int f() {
        return this.f8410a.ac();
    }

    @Override // com.opos.mobad.ad.d.h
    public int g() {
        return q();
    }

    @Override // com.opos.mobad.ad.d.h
    public int h() {
        return (int) this.b.s();
    }

    @Override // com.opos.mobad.ad.d.h
    public com.opos.mobad.ad.d.e i() {
        MaterialFileData l = this.f8410a.l();
        b bVar = l != null ? new b(l) : null;
        StringBuilder sb = new StringBuilder();
        sb.append("getLogoFile=");
        sb.append(bVar != null ? bVar : com.igexin.push.core.b.m);
        com.opos.cmn.an.f.a.b("NativeAdvanceData", sb.toString());
        return bVar;
    }

    @Override // com.opos.mobad.ad.d.h
    public boolean j() {
        return SystemClock.elapsedRealtime() - this.e <= ((long) (this.f8410a.r() * 60000));
    }

    @Override // com.opos.mobad.ad.d.h
    public String k() {
        return this.f8410a.p();
    }

    @Override // com.opos.mobad.ad.d.h
    public String l() {
        String a2 = com.opos.mobad.cmn.func.b.h.a(this.f.b(), this.f8410a, false);
        com.opos.cmn.an.f.a.b("NativeAdvanceData", "getClickBnText=" + a2);
        return a2;
    }

    @Override // com.opos.mobad.ad.d.h
    public void m() {
        com.opos.cmn.an.f.a.b("NativeAdvanceData", "release");
        d dVar = this.g;
        if (dVar != null) {
            dVar.a();
            this.g = null;
        }
    }

    @Override // com.opos.mobad.ad.d.h
    public com.opos.mobad.ad.d.b n() {
        return this.h;
    }

    @Override // com.opos.mobad.ad.d.h
    public String o() {
        return this.i;
    }

    @Override // com.opos.mobad.ad.d.h
    public int p() {
        return this.f8410a.F();
    }

    @Override // com.opos.mobad.ad.d.h
    public void a(Context context, FrameLayout frameLayout, k kVar) {
        com.opos.cmn.an.f.a.b("NativeAdvanceData", "bindMediaView nativeMediaView: " + frameLayout + ",listener: " + kVar);
        d dVar = this.g;
        if (dVar != null) {
            dVar.a(frameLayout, kVar);
        }
    }

    @Override // com.opos.mobad.ad.i.a, com.opos.mobad.ad.i
    public void c(int i) {
        d dVar = this.g;
        if (dVar != null) {
            dVar.a(i);
        }
    }

    @Override // com.opos.mobad.ad.d.h
    public void a(Context context, FrameLayout frameLayout, t tVar, List<View> list, List<View> list2) {
        d dVar = this.g;
        if (dVar != null) {
            dVar.a(context, frameLayout, tVar, list, list2, r(), s(), t());
        }
    }

    @Override // com.opos.mobad.ad.d.h
    public void a(Context context, List<View> list, h.a aVar, List<View> list2, h.a aVar2) {
        d dVar = this.g;
        if (dVar == null) {
            return;
        }
        dVar.a(context, list, aVar, list2, aVar2);
    }

    @Override // com.opos.mobad.ad.d.h
    public void a(Context context, List<View> list, h.a aVar, List<View> list2, h.a aVar2, List<View> list3, h.a aVar3) {
        d dVar = this.g;
        if (dVar == null) {
            return;
        }
        dVar.a(context, list, aVar, list2, aVar2, list3, aVar3);
    }

    @Override // com.opos.mobad.ad.d.h
    public void a(com.opos.mobad.ad.d.i iVar) {
        d dVar = this.g;
        if (dVar != null) {
            dVar.a(iVar);
        }
    }

    @Override // com.opos.mobad.ad.d.h
    public boolean a(String str) {
        str.hashCode();
        switch (str) {
            case "nativePrivacyComponent":
                return !s();
            case "nativeAdButton":
                return !r();
            case "nativeCloseBtn":
                return !t();
            default:
                return true;
        }
    }
}
