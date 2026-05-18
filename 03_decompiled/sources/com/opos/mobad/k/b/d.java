package com.opos.mobad.k.b;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.opos.mobad.ad.d.h;
import com.opos.mobad.ad.d.i;
import com.opos.mobad.ad.d.k;
import com.opos.mobad.ad.d.t;
import com.opos.mobad.ad.privacy.ComplianceInfo;
import com.opos.mobad.cmn.func.adhandler.a;
import com.opos.mobad.cmn.func.b;
import com.opos.mobad.cmn.func.b.g;
import com.opos.mobad.d.e.a;
import com.opos.mobad.j.a.d;
import com.opos.mobad.model.data.AdItemData;
import com.opos.mobad.model.data.MaterialData;
import com.opos.mobad.model.data.MaterialFileData;
import com.opos.mobad.t.c;
import com.tencent.connect.common.Constants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class d {
    private com.opos.mobad.k.c.a.a A;
    private AdItemData B;
    private MaterialData C;
    private MaterialFileData D;
    private String E;
    private a.c F;
    private ComplianceInfo G;
    private com.opos.mobad.ad.privacy.b H;
    private int I;
    private boolean J;
    private com.opos.mobad.template.e.c.a K;
    private boolean L;

    /* renamed from: a, reason: collision with root package name */
    private com.opos.mobad.cmn.func.adhandler.a f8412a;
    private com.opos.mobad.b b;
    private boolean k;
    private com.opos.mobad.d.e.a p;
    private FrameLayout q;
    private FrameLayout r;
    private i y;
    private k z;
    private boolean c = false;
    private boolean d = false;
    private boolean e = false;
    private boolean f = false;
    private boolean g = false;
    private int h = 0;
    private String i = "";
    private boolean j = false;
    private boolean l = false;
    private int m = 0;
    private long n = 0;
    private long o = 0;
    private boolean s = false;
    private boolean t = false;
    private boolean u = false;
    private boolean v = false;
    private boolean w = false;
    private boolean x = false;
    private a.InterfaceC0932a M = new a.InterfaceC0932a() { // from class: com.opos.mobad.k.b.d.13
        @Override // com.opos.mobad.d.e.a.InterfaceC0932a
        public void a(boolean z) {
            i iVar;
            int i;
            d.this.s = z;
            if (!d.this.t) {
                d dVar = d.this;
                if (z) {
                    if (!dVar.x) {
                        com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "NativeAdvance view is visible");
                        d.this.t = true;
                        d.this.f8412a.b(d.this.B);
                        d.this.f8412a.a(d.this.B);
                        d.this.a(true);
                        d.this.h();
                        if (d.this.y != null) {
                            d.this.y.b();
                        }
                    } else if (d.this.y != null) {
                        com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "NativeAdvance view is visible but destroy");
                        iVar = d.this.y;
                        i = 10216;
                        iVar.a(i, "native advance exp failed.");
                    }
                } else if (dVar.y != null) {
                    com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "NativeAdvance view is invisible");
                    iVar = d.this.y;
                    i = 10212;
                    iVar.a(i, "native advance exp failed.");
                }
            }
            if (z && d.this.L) {
                d.this.K.c().setVisibility(0);
            }
        }
    };
    private a.c N = new a.c() { // from class: com.opos.mobad.k.b.d.14
        @Override // com.opos.mobad.d.e.a.c
        public void a(boolean z, boolean z2) {
            if (d.this.u || d.this.x) {
                return;
            }
            com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "NativeAdvance onViewVisibleWithoutFocus: isVisibleRect: " + z + "isAttachedToWindow: " + z2);
            d.this.u = true;
            HashMap hashMap = new HashMap();
            hashMap.put("isVisibleRect", String.valueOf(z));
            hashMap.put("isAttached", String.valueOf(z2));
            if (d.this.r != null) {
                com.opos.mobad.cmn.func.b.e.a(d.this.r, hashMap);
            }
            com.opos.mobad.cmn.func.b.e.b(d.this.b, d.this.r, d.this.E, d.this.B, d.this.C, true, d.this.I, hashMap);
        }
    };
    private com.opos.mobad.k.a.a O = new com.opos.mobad.k.a.a() { // from class: com.opos.mobad.k.b.d.2
        @Override // com.opos.mobad.k.a.a
        public void a(View view, AdItemData adItemData) {
            com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "video status onVideoPlayStart");
            d.this.d();
        }

        @Override // com.opos.mobad.k.a.a
        public void b(View view, AdItemData adItemData) {
            com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "video status onVideoPlayComplete");
            d.this.e();
        }

        @Override // com.opos.mobad.k.a.a
        public void c(View view, AdItemData adItemData, long j) {
            com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "video status onVideoPlayProgress :" + j);
            d dVar = d.this;
            dVar.a(j, dVar.o, d.this.f());
            d.this.n = j;
        }

        @Override // com.opos.mobad.k.a.a
        public void a(View view, AdItemData adItemData, long j) {
            d.this.h = 2;
            d.this.n = j;
            com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "video status onVideoPlayPause:" + j);
        }

        @Override // com.opos.mobad.k.a.a
        public void b(View view, AdItemData adItemData, long j) {
            d.this.h = 1;
            d.this.n = j;
            com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "video status onVideoPlayResume:" + j);
        }

        @Override // com.opos.mobad.k.a.a
        public void a(View view, int[] iArr, long j, com.opos.mobad.cmn.func.b.a aVar) {
            com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "onVideoClick ");
            if (!com.opos.mobad.k.f.a(d.this.B, aVar) || d.this.x || d.this.f8412a == null) {
                return;
            }
            HashMap hashMap = new HashMap();
            hashMap.put("nativeCoordinate", Arrays.toString(iArr));
            d.this.f8412a.a(d.this.B, !d.this.v, iArr, d.this.r, aVar, view, d.this.i, d.this.P, d.this.v, d.this.k ? Long.valueOf(d.this.n) : null, hashMap);
            d.this.b();
            if (d.this.v) {
                return;
            }
            if (d.this.y != null) {
                d.this.y.a(2);
            }
            d.this.v = true;
        }

        @Override // com.opos.mobad.k.a.a
        public void a(Map<String, String> map) {
            com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "video status onVideoPlayError");
            d.this.a(map);
        }
    };
    private c.a P = new c.a() { // from class: com.opos.mobad.k.b.d.3
        private void d() {
            d.this.n = 0L;
            d.this.h = -2;
            if (!d.this.g) {
                d.this.c = false;
                d.this.d = false;
                d.this.e = false;
                d.this.f = false;
            }
            if (d.this.A != null) {
                d.this.A.a(d.this.B);
            }
        }

        @Override // com.opos.mobad.t.c
        public void a() {
            com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "video status onWebViewVideoClose mCurrentState:" + d.this.h);
            if (!com.opos.cmn.an.h.c.a.e(d.this.b.b()) && !d.this.C.U()) {
                if (!com.opos.cmn.an.h.c.a.d(d.this.b.b()) || d.this.A == null) {
                    return;
                }
                d.this.A.a(d.this.B);
                return;
            }
            int i = d.this.h;
            if (i != -1) {
                if (i == 2) {
                    d dVar = d.this;
                    dVar.b(dVar.B, d.this.i);
                    return;
                } else if (i != 3 && i != 4) {
                    return;
                }
            }
            d();
        }

        @Override // com.opos.mobad.t.c
        public void b() {
            com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "video status onWebViewVideoStart ");
            d.this.d();
        }

        @Override // com.opos.mobad.t.c
        public void c() {
            com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "video status onWebViewVideoComplete ");
            d.this.e();
            d();
        }

        @Override // com.opos.mobad.t.c
        public void a(long j) {
            if (d.this.h != 1) {
                d.this.h = 1;
            }
            d.this.n = j;
            com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "video status onWebViewVideoProgress :" + j);
            d dVar = d.this;
            dVar.a(j, dVar.o, d.this.f());
        }

        @Override // com.opos.mobad.t.c
        public void b(long j) {
            com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "video status onWebViewVideoPause " + j);
            d.this.h = 2;
            d.this.n = j;
        }

        @Override // com.opos.mobad.t.c
        public void c(long j) {
            com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "video status onWebViewVideoUserPause ");
            d.this.h = 4;
            d.this.n = j;
        }

        @Override // com.opos.mobad.t.c
        public void a(Bundle bundle) {
            Map<String, String> a2 = com.opos.mobad.model.utils.c.a(bundle);
            com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "video status onWebViewVideoError :" + a2);
            d.this.a(a2);
        }
    };
    private a.InterfaceC0932a Q = new a.InterfaceC0932a() { // from class: com.opos.mobad.k.b.d.4
        @Override // com.opos.mobad.d.e.a.InterfaceC0932a
        public void a(boolean z) {
            com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "onViewVisibile isViewVisible:" + z + ",mCurrentState:" + d.this.h + ",url:" + d.this.i);
            d.this.j = z;
            if (!z) {
                d.this.b();
                if (d.this.h == -2) {
                    d.this.h = -3;
                    return;
                }
                return;
            }
            if (d.this.h == -2 || d.this.h == 4) {
                return;
            }
            if (com.opos.cmn.an.h.c.a.e(d.this.b.b()) || d.this.C.U()) {
                d.this.c();
            }
        }
    };
    private com.opos.mobad.template.e.c.b R = new com.opos.mobad.template.e.c.b() { // from class: com.opos.mobad.k.b.d.5
        @Override // com.opos.mobad.template.e.c.b
        public void a(int i, int[] iArr) {
        }

        @Override // com.opos.mobad.template.cmn.p
        public void b(View view, int[] iArr) {
        }

        @Override // com.opos.mobad.template.e.c.b
        public void a(View view, int[] iArr) {
        }

        @Override // com.opos.mobad.template.c
        public void b(int[] iArr) {
            com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "onShake");
            d.this.a((View) null, com.opos.mobad.cmn.func.b.a.SHAKE, (int[]) null, iArr);
        }

        @Override // com.opos.mobad.template.e.c.b
        public void a(int[] iArr) {
        }
    };

    /* renamed from: com.opos.mobad.k.b.d$6, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass6 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8423a;

        static {
            int[] iArr = new int[com.opos.mobad.template.e.a.values().length];
            f8423a = iArr;
            try {
                iArr[com.opos.mobad.template.e.a.SHAKE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public static class a implements b.a {

        /* renamed from: a, reason: collision with root package name */
        private h.a f8427a;

        public a(h.a aVar) {
            this.f8427a = aVar;
        }

        @Override // com.opos.mobad.cmn.func.b.a
        public void a() {
            h.a aVar = this.f8427a;
            if (aVar == null) {
                return;
            }
            aVar.a();
        }

        @Override // com.opos.mobad.cmn.func.b.a
        public void a(View view) {
            h.a aVar = this.f8427a;
            if (aVar == null) {
                return;
            }
            aVar.a(view);
        }
    }

    public d(com.opos.mobad.b bVar, com.opos.mobad.cmn.func.adhandler.a aVar, AdItemData adItemData, String str, com.opos.mobad.ad.privacy.b bVar2) {
        this.k = false;
        this.b = bVar;
        this.E = str;
        this.B = adItemData;
        MaterialData materialData = adItemData.i().get(0);
        this.C = materialData;
        this.k = com.opos.mobad.ui.c.f.a(materialData.Z());
        this.f8412a = aVar;
        this.p = new com.opos.mobad.d.e.a(this.b.b());
        this.q = new FrameLayout(this.b.b());
        a.c a2 = g.a(bVar.b(), this.p);
        this.F = a2;
        this.f8412a.a(a2);
        if (this.k) {
            this.D = g.a(adItemData);
            a(this.B);
        }
        if (this.B.T() != null) {
            this.G = com.opos.mobad.cmn.func.b.a(this.B);
        }
        this.H = bVar2;
        this.J = com.opos.cmn.an.h.d.a.d(this.b.b(), this.C.i());
    }

    private float a(long j, long j2) {
        if (0 != j) {
            return j2 / (j * 1.0f);
        }
        return 0.0f;
    }

    private long b(AdItemData adItemData) {
        if (adItemData == null) {
            return 0L;
        }
        try {
            return adItemData.i().get(0).s();
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("NativeAdvancePresenter", "", (Throwable) e);
            return 0L;
        }
    }

    private void g() {
        com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "onVideoPlayCompleteReport ");
        if (this.x) {
            return;
        }
        AdItemData adItemData = this.B;
        a(true, a("100", adItemData, b(adItemData)));
        e(b(this.B));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        try {
            if (this.C.l() == null || this.C.l().size() <= 0) {
                return;
            }
            com.opos.mobad.service.f.c.a(this.b.b(), this.C.l());
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("NativeAdvancePresenter", "", (Throwable) e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        int i;
        String str;
        int i2;
        String str2;
        com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "playVideo");
        if (this.B == null) {
            com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "empty adItemData");
            i2 = 10402;
            str2 = "no video to play.";
        } else if (com.opos.cmn.an.h.c.a.d(this.b.b())) {
            int t = this.B.t();
            if (t == 1 || t == 2) {
                if (TextUtils.isEmpty(this.D.a())) {
                    if (t == 1) {
                        i = 10401;
                        str = "no local cached video to play.";
                    } else {
                        if (t != 2) {
                            return;
                        }
                        i = 10400;
                        str = "no stream video to play.";
                    }
                    a(i, str);
                    return;
                }
                if (t == 1) {
                    if (TextUtils.isEmpty(this.i)) {
                        this.i = com.opos.cmn.d.d.a(this.b.b(), this.D.a(), this.D.b());
                    }
                    c(this.B, this.i);
                    return;
                } else {
                    if (t == 2) {
                        a(this.B, this.i);
                        return;
                    }
                    return;
                }
            }
            com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "error playMode");
            i2 = 10407;
            str2 = "暂时没有视频了，稍后再试试吧";
        } else {
            com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "not net");
            i2 = 10403;
            str2 = "no net,can't play video.";
        }
        a(i2, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        this.h = 1;
        this.m++;
        this.n = 0L;
        this.o = 0L;
        if (!this.g) {
            this.c = false;
            this.d = false;
            this.e = false;
            this.f = false;
        }
        if (!this.c) {
            b(f());
            this.c = true;
        }
        k kVar = this.z;
        if (kVar != null) {
            kVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        this.h = 3;
        this.n = b(this.B);
        if (!this.g) {
            this.g = true;
            g();
        }
        k kVar = this.z;
        if (kVar != null) {
            kVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f() {
        return this.m <= 1;
    }

    private void c(long j) {
        if (this.C.x() == null || this.C.x().size() <= 0) {
            return;
        }
        a(this.b.b(), this.C.x(), j);
    }

    private void d(long j) {
        if (this.C.y() == null || this.C.y().size() <= 0) {
            return;
        }
        a(this.b.b(), this.C.y(), j);
    }

    private void e(long j) {
        if (this.C.z() == null || this.C.z().size() <= 0) {
            return;
        }
        a(this.b.b(), this.C.z(), j);
    }

    public void b() {
        String str;
        com.opos.mobad.k.c.a.a aVar;
        com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "pauseVideo: mHasVideoStart = " + this.l);
        HashMap hashMap = new HashMap();
        if (!this.l || (aVar = this.A) == null) {
            str = "2";
        } else {
            aVar.b();
            this.l = false;
            str = "1";
        }
        hashMap.put("vStatus", str);
        com.opos.mobad.cmn.func.b.e.a(this.b, this.E, this.B, this.C, f(), hashMap);
    }

    private void b(long j) {
        if (this.C.w() == null || this.C.w().size() <= 0) {
            return;
        }
        a(this.b.b(), this.C.w(), j);
    }

    private com.opos.mobad.template.e.c.a a(Context context, com.opos.mobad.template.e.a aVar, boolean z, int i) {
        if (AnonymousClass6.f8423a[aVar.ordinal()] == 1) {
            if (i == 0) {
                return new com.opos.mobad.template.e.c.b.b(context, aVar, 0, z, null);
            }
            if (i == 1) {
                return new com.opos.mobad.template.e.c.d(context, aVar, 0, 0, z);
            }
        }
        return null;
    }

    private void b(Context context, List<View> list, h.a aVar, List<View> list2, h.a aVar2, List<View> list3, h.a aVar3) {
        if (this.G == null) {
            com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "bind to Compliance view but without complianceInfo");
        } else {
            com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "bind to Compliance view");
            com.opos.mobad.cmn.func.b.a(context, list, new a(aVar), list2, new a(aVar2), list3, new a(aVar3), this.H, this.G);
        }
    }

    private void c(AdItemData adItemData, String str) {
        com.opos.mobad.k.c.a.a aVar;
        if (adItemData == null || TextUtils.isEmpty(str) || (aVar = this.A) == null) {
            return;
        }
        aVar.a(adItemData, str);
        this.l = true;
    }

    private void c(boolean z, long j) {
        com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "onVideoPlayProgress75Report  currentPosition=" + j);
        if (this.x) {
            return;
        }
        a(z, a("75", this.B, j));
        d(j);
    }

    private Map<String, String> a(String str, AdItemData adItemData, long j) {
        HashMap hashMap = new HashMap();
        try {
            return (com.opos.cmn.an.d.a.a(str) || adItemData == null) ? hashMap : com.opos.mobad.cmn.func.b.e.a(str, j, b(adItemData));
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("NativeAdvancePresenter", "", (Throwable) e);
            return hashMap;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(AdItemData adItemData, String str) {
        com.opos.mobad.k.c.a.a aVar;
        if (adItemData == null || TextUtils.isEmpty(str) || (aVar = this.A) == null) {
            return;
        }
        aVar.b(adItemData, str);
        this.l = true;
    }

    private void b(boolean z) {
        com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "onVideoPlayStartReport isValid=" + z);
        try {
            if (this.x) {
                return;
            }
            a(z, a("0", this.B, 0L));
            a(0L);
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("NativeAdvancePresenter", "", (Throwable) e);
        }
    }

    public void a() {
        com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "release");
        this.y = null;
        this.z = null;
        com.opos.mobad.k.c.a.a aVar = this.A;
        if (aVar != null) {
            aVar.a();
            this.A = null;
        }
        a.c cVar = this.F;
        if (cVar != null) {
            cVar.a();
        }
        com.opos.mobad.ad.privacy.b bVar = this.H;
        if (bVar != null) {
            bVar.a();
        }
        com.opos.mobad.template.e.c.a aVar2 = this.K;
        if (aVar2 != null) {
            aVar2.f();
            this.K.j();
        }
        this.t = false;
        this.u = false;
        this.r = null;
        this.f8412a.b();
        this.x = true;
    }

    private void b(boolean z, long j) {
        com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "onVideoPlayProgress50Report  currentPosition=" + j);
        if (this.x) {
            return;
        }
        a(z, a("50", this.B, j));
        c(j);
    }

    public void a(int i) {
        this.I = i;
    }

    private void a(final int i, final String str) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("notifyOnAdFailed code=");
            sb.append(i);
            sb.append(",msg=");
            sb.append(str != null ? str : com.igexin.push.core.b.m);
            com.opos.cmn.an.f.a.b("NativeAdvancePresenter", sb.toString());
            com.opos.mobad.service.c.a(new Runnable() { // from class: com.opos.mobad.k.b.d.12
                @Override // java.lang.Runnable
                public void run() {
                    if (d.this.z != null) {
                        k kVar = d.this.z;
                        int i2 = i;
                        String str2 = str;
                        if (str2 == null) {
                            str2 = "";
                        }
                        kVar.a(i2, str2);
                    }
                }
            });
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("NativeAdvancePresenter", "", (Throwable) e);
        }
    }

    private void a(int i, String str, boolean z, Map<String, String> map) {
        com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "code=" + i);
        if (this.x) {
            return;
        }
        com.opos.mobad.cmn.func.b.e.a(this.b, this.E, this.B, this.C, z, "", com.opos.mobad.cmn.func.b.e.a(i, str, map));
    }

    private void a(long j) {
        if (this.C.v() == null || this.C.v().size() <= 0) {
            return;
        }
        a(this.b.b(), this.C.v(), j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j, long j2, boolean z) {
        try {
            long b = b(this.B);
            this.o = j;
            if (this.d || !a(b, j, j2, 0.25f)) {
                if (this.e || !a(b, j, j2, 0.5f)) {
                    if (!this.f && a(b, j, j2, 0.75f)) {
                        c(z, j);
                        this.f = true;
                    }
                } else {
                    b(z, j);
                    this.e = true;
                }
            } else {
                a(z, j);
                this.d = true;
            }
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("NativeAdvancePresenter", "", (Throwable) e);
        }
    }

    private void a(Context context, FrameLayout frameLayout) {
        if (frameLayout.getChildCount() > 0) {
            frameLayout.removeAllViews();
        }
        if (this.q.getParent() != null) {
            ((ViewGroup) this.q.getParent()).removeView(this.q);
        }
        frameLayout.addView(this.q, new FrameLayout.LayoutParams(-1, -1));
        if (this.A == null) {
            if (this.p.getParent() != null) {
                ((ViewGroup) this.p.getParent()).removeView(this.p);
            }
            this.q.addView(this.p, 0, 0);
            this.A = new com.opos.mobad.k.c.a.b(context, this.O, this.q);
        }
        this.A.a(this.B);
        this.p.a(this.Q);
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x0815  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x06d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(android.content.Context r19, android.widget.FrameLayout r20, com.opos.mobad.ad.d.t r21, java.util.List<android.view.View> r22, java.util.List<android.view.View> r23, boolean r24, boolean r25, boolean r26) {
        /*
            Method dump skipped, instructions count: 2230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.k.b.d.a(android.content.Context, android.widget.FrameLayout, com.opos.mobad.ad.d.t, java.util.List, java.util.List, boolean, boolean, boolean):void");
    }

    public void a(final Context context, FrameLayout frameLayout, List<View> list, List<View> list2) {
        com.opos.mobad.d.e.a aVar;
        if (context == null || frameLayout == null) {
            return;
        }
        this.r = frameLayout;
        com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "bind to view");
        int childCount = frameLayout.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                aVar = null;
                break;
            }
            View childAt = frameLayout.getChildAt(childCount);
            if (childAt instanceof com.opos.mobad.d.e.a) {
                aVar = (com.opos.mobad.d.e.a) childAt;
                com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "empty not null");
                break;
            }
            childCount--;
        }
        if (aVar == null) {
            aVar = new com.opos.mobad.d.e.a(context);
            frameLayout.addView(aVar, 0, 0);
            com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "empty is null, new one");
        }
        aVar.a(this.M);
        aVar.a(this.N, this.r);
        if (list != null && list.size() > 0) {
            for (View view : list) {
                com.opos.cmn.module.ui.a aVar2 = new com.opos.cmn.module.ui.a() { // from class: com.opos.mobad.k.b.d.1
                    @Override // com.opos.cmn.module.ui.a
                    public void a(View view2, int[] iArr) {
                        d dVar = d.this;
                        dVar.a(view2, com.opos.mobad.cmn.func.b.a.NON_CLICK_BT, com.opos.mobad.ui.c.d.a(context, dVar.r, view2, iArr), iArr);
                    }
                };
                com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "set listener " + view);
                if (view != null) {
                    view.setOnTouchListener(aVar2);
                    view.setOnClickListener(aVar2);
                }
            }
        }
        if (list2 == null || list2.size() <= 0) {
            return;
        }
        for (View view2 : list2) {
            com.opos.cmn.module.ui.a aVar3 = new com.opos.cmn.module.ui.a() { // from class: com.opos.mobad.k.b.d.7
                @Override // com.opos.cmn.module.ui.a
                public void a(View view3, int[] iArr) {
                    d dVar = d.this;
                    dVar.a(view3, com.opos.mobad.cmn.func.b.a.CLICK_BT, com.opos.mobad.ui.c.d.a(context, dVar.r, view3, iArr), iArr);
                }
            };
            com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "set buttonView listener " + view2);
            if (view2 != null) {
                view2.setOnTouchListener(aVar3);
                view2.setOnClickListener(aVar3);
            }
        }
    }

    private void a(final Context context, final RelativeLayout relativeLayout, final t tVar) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(20, -1);
        layoutParams.addRule(10, -1);
        layoutParams.setMargins(com.opos.cmn.an.h.f.a.a(context, tVar.q), com.opos.cmn.an.h.f.a.a(context, tVar.r), 0, 0);
        com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "start:" + tVar.q, "top:" + tVar.r);
        View c = this.K.c();
        relativeLayout.addView(c, layoutParams);
        this.K.a(this.R);
        Context b = this.b.b();
        com.opos.mobad.b bVar = this.b;
        AdItemData adItemData = this.B;
        MaterialData materialData = this.C;
        this.K.a(com.opos.mobad.template.e.b.a.a(com.opos.mobad.model.a.a(b, bVar, adItemData, materialData, this.J, materialData.b()).a()));
        com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "add interactiveComponent");
        c.post(new Runnable() { // from class: com.opos.mobad.k.b.d.10
            @Override // java.lang.Runnable
            public void run() {
                try {
                    View c2 = d.this.K.c();
                    int width = relativeLayout.getWidth() - c2.getWidth();
                    int height = relativeLayout.getHeight() - c2.getHeight();
                    RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) c2.getLayoutParams();
                    if (com.opos.cmn.an.h.f.a.a(context, tVar.q) > width) {
                        layoutParams2.leftMargin = width;
                        com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "startMargin update:" + width);
                    }
                    if (com.opos.cmn.an.h.f.a.a(context, tVar.r) > height) {
                        layoutParams2.topMargin = height;
                        com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "TopMargin update:" + height);
                    }
                    c2.setLayoutParams(layoutParams2);
                } catch (Exception e) {
                    com.opos.cmn.an.f.a.d("NativeAdvancePresenter", "update interactiveView error:", e);
                }
            }
        });
    }

    private void a(Context context, List<String> list, long j) {
        try {
            com.opos.mobad.service.f.c.a().a(list).a(j).a(this.b.b());
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("NativeAdvancePresenter", "", (Throwable) e);
        }
    }

    public void a(Context context, List<View> list, h.a aVar, List<View> list2, h.a aVar2) {
        if (context != null && list != null && list.size() > 0 && list2 != null && list2.size() > 0) {
            b(context, list, aVar, list2, aVar2, null, null);
            return;
        }
        com.opos.cmn.an.f.a.d("NativeAdvancePresenter", "bind to Compliance view but null params " + context + "," + list + "," + list2);
    }

    public void a(Context context, List<View> list, h.a aVar, List<View> list2, h.a aVar2, List<View> list3, h.a aVar3) {
        if (context != null && list != null && list.size() > 0 && list2 != null && list2.size() > 0 && list3 != null && list3.size() > 0) {
            b(context, list, aVar, list2, aVar2, list3, aVar3);
            return;
        }
        com.opos.cmn.an.f.a.d("NativeAdvancePresenter", "bind to Compliance view but null params " + context + "," + list + "," + list2 + "," + list3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(View view, com.opos.mobad.cmn.func.b.a aVar, int[] iArr, int[] iArr2) {
        i iVar;
        if (!this.s) {
            com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "click but not attach");
            i iVar2 = this.y;
            if (iVar2 != null) {
                iVar2.a(10202, "ad hasn't exposed.");
                return;
            }
            return;
        }
        if (!com.opos.mobad.k.f.a(this.B, aVar) || this.x) {
            return;
        }
        com.opos.mobad.cmn.func.b.a aVar2 = com.opos.mobad.cmn.func.b.a.CLICK_BT;
        boolean z = aVar == aVar2 ? this.v : this.w;
        HashMap hashMap = new HashMap();
        hashMap.put("nativeCoordinate", Arrays.toString(iArr2));
        this.f8412a.a(this.B, !z, iArr2, this.r, aVar, view, this.i, this.P, z, this.k ? Long.valueOf(this.n) : null, hashMap);
        b();
        if (!z && (iVar = this.y) != null) {
            iVar.a(aVar == aVar2 ? 1 : 2);
        }
        if (aVar == aVar2) {
            this.v = true;
        } else {
            this.w = true;
        }
    }

    public void a(FrameLayout frameLayout, k kVar) {
        com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "bindMediaView nativeMediaView: " + frameLayout + ",listener: " + kVar);
        if (!this.k) {
            com.opos.cmn.an.f.a.d("NativeAdvancePresenter", "native data is not video data");
            return;
        }
        if (kVar != null) {
            this.z = kVar;
        }
        if (frameLayout == null) {
            com.opos.cmn.an.f.a.c("NativeAdvancePresenter", "bindMediaView but bindMediaView is null");
            a(10210, "MediaView container is null");
        } else if (com.opos.mobad.k.f.a(this.r, frameLayout)) {
            a(this.b.b(), frameLayout);
        } else {
            com.opos.cmn.an.f.a.c("NativeAdvancePresenter", "bindMediaView but nativeMediaView is not contained");
            a(10211, "NativeAdvanceContainer is not contain MediaView");
        }
    }

    public void a(i iVar) {
        this.y = iVar;
    }

    private void a(AdItemData adItemData) {
        if (adItemData == null || 2 != adItemData.t() || this.D == null) {
            return;
        }
        com.opos.mobad.j.a.d.a(this.b.b(), this.D.a(), adItemData.V(), new d.a() { // from class: com.opos.mobad.k.b.d.11
            @Override // com.opos.mobad.j.a.d.a
            public void a(String str) {
                com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "ping success url =" + str);
                d.this.i = str;
                d dVar = d.this;
                dVar.a(dVar.B, d.this.i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AdItemData adItemData, String str) {
        if (TextUtils.isEmpty(str) || !this.j) {
            return;
        }
        c(adItemData, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Map<String, String> map) {
        this.h = -1;
        int a2 = com.opos.mobad.j.a.c.a(map);
        String b = com.opos.mobad.j.a.c.b(map);
        int b2 = com.opos.mobad.m.f.b(a2, com.opos.mobad.j.a.c.c(map));
        a(b2, b, f(), map);
        String a3 = com.opos.mobad.ad.a.a(b2);
        k kVar = this.z;
        if (kVar != null) {
            kVar.a(b2, a3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z) {
        try {
            HashMap hashMap = new HashMap();
            FrameLayout frameLayout = this.r;
            if (frameLayout != null) {
                com.opos.mobad.cmn.func.b.e.a(frameLayout, hashMap);
            }
            com.opos.mobad.cmn.func.b.e.a(this.b, this.r, this.E, this.B, this.C, z, this.I, hashMap);
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("NativeAdvancePresenter", "", (Throwable) e);
        }
    }

    private void a(boolean z, long j) {
        com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "onVideoPlayProgress25Report  currentPosition=" + j);
        if (this.x) {
            return;
        }
        a(z, a(Constants.VIA_REPORT_TYPE_CHAT_AUDIO, this.B, j));
        b(j);
    }

    private void a(boolean z, Map<String, String> map) {
        try {
            com.opos.mobad.cmn.func.b.e.a(this.b, this.E, this.B, this.C, z, map);
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("NativeAdvancePresenter", "", (Throwable) e);
        }
    }

    private boolean a(long j, long j2, long j3, float f) {
        boolean z = false;
        if (0 == j) {
            return false;
        }
        try {
            if (a(j, j3) >= f || a(j, j2) < f) {
                return false;
            }
            z = true;
            com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "getVideoPercent videoDuration =" + j + ",lastPostion=" + j3 + ",currentPosition" + j2);
            StringBuilder sb = new StringBuilder();
            sb.append("meetVideoPercent percent=");
            sb.append(f);
            sb.append(",result=");
            sb.append(true);
            com.opos.cmn.an.f.a.b("NativeAdvancePresenter", sb.toString());
            return true;
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("NativeAdvancePresenter", "", (Throwable) e);
            return z;
        }
    }

    public boolean a(Rect rect, Rect rect2) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if (rect != null && rect2 != null) {
            int i8 = rect.left;
            if (i8 >= 0 && (i = rect.right) >= 0 && (i2 = rect.top) >= 0 && (i3 = rect.bottom) >= 0 && (i4 = rect2.left) >= 0 && (i5 = rect2.right) >= 0 && (i6 = rect2.top) >= 0 && (i7 = rect2.bottom) >= 0) {
                return i8 <= i5 && i4 <= i && i2 <= i7 && i6 <= i3;
            }
            com.opos.cmn.an.f.a.b("NativeAdvancePresenter", "invalid rect");
        }
        return false;
    }
}
