package com.tianmu.c.b.d;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.NonNull;
import com.tianmu.TianmuSDK;
import com.tianmu.ad.NativeExpressAd;
import com.tianmu.ad.bean.NativeExpressAdInfo;
import com.tianmu.ad.model.ITianmuNativeVideoAd;
import com.tianmu.biz.bean.AdType;
import com.tianmu.biz.bean.VideoAutoPlayType;
import com.tianmu.biz.utils.z;
import com.tianmu.c.b.b.e;
import com.tianmu.c.b.d.f.a.a;
import com.tianmu.c.b.d.f.c.d;
import com.tianmu.c.b.d.f.c.h;
import com.tianmu.c.p.v;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b extends e<NativeExpressAd, NativeExpressAdInfo> {
    private com.tianmu.c.k.a p;
    private int q;
    private com.tianmu.c.b.d.f.b.a r;

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final b f10503a;

        public a(b bVar) {
            this.f10503a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f10503a.r != null) {
                this.f10503a.r.a();
            }
        }
    }

    public b(@NonNull NativeExpressAd nativeExpressAd, @NonNull NativeExpressAdInfo nativeExpressAdInfo, @NonNull Context context) {
        super(nativeExpressAd);
        setAdInfo(nativeExpressAdInfo);
        this.q = nativeExpressAdInfo.getVideoAutoPlayType();
        a(context);
    }

    private String getUserConfig() {
        try {
            return getAdInfo().getAdData().g().b();
        } catch (Exception unused) {
            return "TOP_PIC_FLOW";
        }
    }

    private void i() {
        com.tianmu.c.b.d.f.b.a aVar = this.r;
        if (aVar != null) {
            aVar.e();
        }
    }

    @Override // com.tianmu.c.b.b.e
    public void c() {
        new Handler(Looper.getMainLooper()).postDelayed(new a(this), 1000L);
    }

    @Override // com.tianmu.c.b.b.e
    public void f() {
        super.f();
        h();
        com.tianmu.c.b.d.f.b.a aVar = this.r;
        if (aVar != null) {
            aVar.c();
            this.r = null;
        }
    }

    @Override // com.tianmu.c.b.b.e
    public void g() {
        i();
        if (d()) {
            return;
        }
        this.p = TianmuSDK.getInstance().isFlutter() ? new com.tianmu.c.k.a(false, this) : new com.tianmu.c.k.a(this);
        this.p.a(this);
    }

    @Override // com.tianmu.c.b.b.e
    public View getClickView() {
        com.tianmu.c.b.d.f.b.a aVar = this.r;
        if (aVar != null) {
            return aVar.getNativeView();
        }
        return null;
    }

    public void h() {
        com.tianmu.c.k.a aVar = this.p;
        if (aVar != null) {
            aVar.c();
            this.p = null;
        }
    }

    @Override // com.tianmu.c.b.b.e, com.tianmu.c.b.c.a
    public void onVideoFinish(ITianmuNativeVideoAd iTianmuNativeVideoAd) {
        super.onVideoFinish(iTianmuNativeVideoAd);
        com.tianmu.c.b.d.f.b.a aVar = this.r;
        if (aVar != null) {
            aVar.g();
        }
    }

    @Override // com.tianmu.c.b.b.e, com.tianmu.c.b.c.a
    public void onVideoPause(ITianmuNativeVideoAd iTianmuNativeVideoAd) {
        super.onVideoPause(iTianmuNativeVideoAd);
        int i = this.q;
        if (i == VideoAutoPlayType.DEFAULT_PLAY ? VideoAutoPlayType.isNativeAutoPlayVideo() : i == VideoAutoPlayType.AUTO_PLAY) {
            com.tianmu.c.b.d.f.b.a aVar = this.r;
            if (aVar != null) {
                aVar.h();
                return;
            }
            return;
        }
        com.tianmu.c.b.d.f.b.a aVar2 = this.r;
        if (aVar2 != null) {
            aVar2.g();
        }
    }

    @Override // com.tianmu.c.b.b.e, com.tianmu.c.b.c.a
    public void onVideoStart(ITianmuNativeVideoAd iTianmuNativeVideoAd) {
        super.onVideoStart(iTianmuNativeVideoAd);
        com.tianmu.c.b.d.f.b.a aVar = this.r;
        if (aVar != null) {
            aVar.h();
        }
    }

    @Override // com.tianmu.c.b.b.e, com.tianmu.c.k.b
    public void onViewExpose() {
        super.onViewExpose();
        com.tianmu.c.b.d.f.b.a aVar = this.r;
        if (aVar != null) {
            aVar.b();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private void a(Context context) {
        double d;
        boolean z;
        int i;
        String str;
        String str2;
        boolean z2;
        int i2;
        char c;
        int i3;
        String str3;
        int i4;
        d dVar;
        int i5;
        String str4;
        int i6;
        int i7;
        int i8;
        String str5;
        int i9;
        int i10;
        int i11;
        int i12;
        d dVar2;
        b bVar = this;
        if (getAdInfo() == null || getAdInfo().getAdData() == null || getAdInfo().getAdData().e0()) {
            d = 0.0d;
            z = false;
            i = 0;
            str = "";
        } else {
            boolean h0 = getAdInfo().getAdData().h0();
            String R = getAdInfo().getAdData().R();
            int K = getAdInfo().getAdData().K();
            d = getAdInfo().getAdData().S();
            z = h0;
            str = R;
            i = K;
        }
        double d2 = d;
        if (bVar.r == null) {
            String userConfig = getUserConfig();
            new d(0);
            int a2 = z.a(16);
            int a3 = z.a(16);
            int a4 = z.a(16);
            int a5 = z.a(12);
            h hVar = new h();
            com.tianmu.c.b.d.f.c.b bVar2 = new com.tianmu.c.b.d.f.c.b();
            com.tianmu.c.b.d.f.c.c cVar = new com.tianmu.c.b.d.f.c.c();
            switch (userConfig.hashCode()) {
                case -2074819418:
                    if (userConfig.equals("HORIZON_PIC")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case -1875758650:
                    if (userConfig.equals("RIGHT_PIC_FLOW")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case -914096101:
                    if (userConfig.equals("LEFT_PIC_FLOW")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case -655669587:
                    if (userConfig.equals("TOP_PIC_FLOW")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 487567991:
                    if (userConfig.equals("BOTTOM_PIC_FLOW")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            String str6 = "#333333";
            if (c == 0) {
                int a6 = z.a(13);
                int a7 = z.a(14);
                int a8 = z.a(25);
                d dVar3 = new d(0, 0, 0, 0);
                int a9 = z.a(11);
                int a10 = z.a(15);
                int a11 = z.a(15);
                int a12 = z.a(15);
                hVar.a(2);
                cVar.a(1);
                i3 = a9;
                str3 = "#333333";
                a4 = a11;
                i4 = 0;
                dVar = dVar3;
                i5 = 3;
                str4 = "#B3B3B3";
                i6 = 14;
                i2 = i;
                i7 = a7;
                i8 = 14;
                str5 = userConfig;
                i9 = a8;
                str2 = "";
                i10 = a12;
                i11 = 18;
                z2 = z;
                i12 = a6;
                a2 = a10;
            } else if (c != 1) {
                if (c == 2 || c == 3) {
                    dVar2 = new d(z.a(10));
                    str6 = "#000000";
                    str2 = "";
                    i5 = 3;
                    i10 = a5;
                    i4 = 0;
                    z2 = z;
                    i11 = 14;
                    i6 = 12;
                    i8 = 12;
                    str5 = userConfig;
                    i9 = 0;
                    i12 = 0;
                    i3 = a3;
                    str4 = "#666666";
                    i2 = i;
                    i7 = 0;
                } else {
                    int a13 = z.a(14);
                    int a14 = z.a(25);
                    int a15 = z.a(10);
                    hVar.a(2);
                    cVar.a(1);
                    dVar2 = new d(0, 0, 0, 0);
                    i5 = 3;
                    i4 = a15;
                    i6 = 14;
                    str2 = "";
                    i10 = a5;
                    i11 = 18;
                    z2 = z;
                    str5 = userConfig;
                    i12 = 0;
                    i9 = a14;
                    i3 = a3;
                    str4 = "#B3B3B3";
                    i2 = i;
                    i7 = a13;
                    i8 = 14;
                }
                String str7 = str6;
                dVar = dVar2;
                str3 = str7;
            } else {
                i3 = 0;
                i5 = 1;
                str2 = "";
                str5 = userConfig;
                i4 = 0;
                i10 = 0;
                a2 = 0;
                i9 = 0;
                str4 = "#B3B3B3";
                i6 = 18;
                str3 = "#333333";
                i11 = 12;
                i8 = 12;
                dVar = new d(0);
                a4 = 0;
                z2 = z;
                i2 = i;
                i12 = 0;
                i7 = 0;
            }
            hVar.b(i11);
            hVar.a(str3);
            bVar2.b(i8);
            bVar2.a("#0091FF");
            cVar.b(i6);
            cVar.a(str4);
            bVar = this;
            bVar.r = com.tianmu.c.b.d.f.b.a.a(context, str5, new a.C1074a().a(new com.tianmu.c.b.d.f.c.e(a2, i3, a4, i10)).b(getAd().getAdSize().getWidth()).c(new d(0, 0, 0, 0)).d(new d(0, i4, 0, 0)).c(new d(0, i12, 0, 0)).b(new d(0, i7, i9, 0)).a(i5).a(dVar).c(3).a(cVar).a(hVar).a(bVar2).a(), getAdInfo(), bVar.o, z2);
        } else {
            str2 = "";
            z2 = z;
            i2 = i;
        }
        bVar.addView(v.a().a(getAd() == null ? str2 : getAd().getPosId(), getAdInfo() == null ? str2 : getAdInfo().getKey(), AdType.TYPE_FLOW, 1, bVar.r.getNativeView(), z2, i2, str, d2, bVar.r));
    }
}
