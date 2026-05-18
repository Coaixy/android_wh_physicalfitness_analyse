package com.miui.zeus.mimo.sdk.download;

import android.content.Context;
import android.view.View;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.jni.NativeUtils;
import com.miui.zeus.mimo.sdk.C1261r;
import com.miui.zeus.mimo.sdk.b;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.i4;
import com.miui.zeus.mimo.sdk.m;
import com.miui.zeus.mimo.sdk.n;
import com.miui.zeus.mimo.sdk.o;
import com.miui.zeus.mimo.sdk.o8;
import com.miui.zeus.mimo.sdk.p8;
import com.miui.zeus.mimo.sdk.r6;
import com.miui.zeus.mimo.sdk.t;
import com.miui.zeus.mimo.sdk.track.info.AdEvent;
import com.miui.zeus.mimo.sdk.u;
import com.miui.zeus.mimo.sdk.v;
import com.miui.zeus.mimo.sdk.w;
import com.miui.zeus.mimo.sdk.w8;
import com.miui.zeus.mimo.sdk.x;
import com.miui.zeus.mimo.sdk.y;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class AutoDownloadController implements n {

    /* renamed from: a, reason: collision with root package name */
    public final C1261r f6685a;
    public int b = 0;
    public String c;
    public n d;
    public MimoAdInfo e;
    public boolean f;
    public final int g;

    public AutoDownloadController(Context context) {
        this.f6685a = new C1261r(context);
        this.g = w8.a(context, s.d(new byte[]{6, 88, 95, 74, 73, 92, 0, 10, 95, 89, Ascii.EM, 11, 4, 69, 89, 1, 69}, "e72d15"));
    }

    public final String a(MimoAdInfo mimoAdInfo) {
        if (mimoAdInfo == null) {
            return null;
        }
        return this.g >= 40005380 ? mimoAdInfo.y : mimoAdInfo.x;
    }

    public final boolean b(MimoAdInfo mimoAdInfo) {
        return (b.g(mimoAdInfo.C) || com.miui.zeus.mimo.sdk.s.a().b(mimoAdInfo.C) == null) ? false : true;
    }

    public void c() {
        C1261r c1261r = this.f6685a;
        if (c1261r != null) {
            c1261r.a();
        }
    }

    public final void d() {
        if (this.e == null) {
            return;
        }
        String a2 = NativeUtils.a(this.c);
        if (!b.h(this.e.z)) {
            m.a(s.d(new byte[]{39, 89, 71, 88, 92, 11, 0, 1, 113, 95, 89, Ascii.DC2, 17, 89, 92, 90, 85, Ascii.SYN}, "c6060d"), s.d(new byte[]{68, 86, 68, 66, 15, 1, 37, 10, 69, 94, 91, 9, 87, 87, 117, 78, 47, 13, 44, 4, SignedBytes.MAX_POWER_OF_TWO, 91, 82, Ascii.DC2, Ascii.SYN, 65, 82, 68, Ascii.ETB, 9, 4, 39, 75, 118, 91, 9, 87, 71, 97, 6}, "6377bd"));
            com.miui.zeus.mimo.sdk.s a3 = com.miui.zeus.mimo.sdk.s.a();
            a3.getClass();
            com.miui.zeus.mimo.sdk.s.d = false;
            o8.i.execute(new w(a3, a2));
            return;
        }
        m.a(s.d(new byte[]{119, 92, 17, 94, 93, 90, 0, 1, 113, 95, 89, Ascii.DC2, 65, 92, 10, 92, 84, 71}, "33f015"), s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 1, Ascii.NAK, Ascii.ETB, 84, 85, 37, 10, 69, 94, 91, 9, 83, 0, 36, Ascii.ESC, 116, 89, 44, 4, SignedBytes.MAX_POWER_OF_TWO, 91, 82, Ascii.DC2, Ascii.DC2, Ascii.SYN, 3, 17, 76, 93, 4, 39, 75, 118, 91, 9, 83, 16, 48, 80}, "2dfb90"));
        com.miui.zeus.mimo.sdk.s a4 = com.miui.zeus.mimo.sdk.s.a();
        String str = this.e.z;
        a4.getClass();
        com.miui.zeus.mimo.sdk.s.d = false;
        o8.i.execute(new x(a4, a2, str));
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onCancelDownload(String str) {
        if (this.e == null || com.miui.zeus.mimo.sdk.s.a().b(this.e.C) == null) {
            return;
        }
        com.miui.zeus.mimo.sdk.s a2 = com.miui.zeus.mimo.sdk.s.a();
        a2.b.remove(this.e.C);
        this.f6685a.a();
        this.c = "";
        n nVar = this.d;
        if (nVar != null) {
            nVar.onCancelDownload(str);
        }
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onDownloadFailed(String str, int i) {
        if (this.e == null || com.miui.zeus.mimo.sdk.s.a().b(this.e.C) == null) {
            return;
        }
        com.miui.zeus.mimo.sdk.s a2 = com.miui.zeus.mimo.sdk.s.a();
        a2.b.remove(this.e.C);
        this.f6685a.a();
        this.c = "";
        this.b = i;
        p8.b.post(new i4(this));
        n nVar = this.d;
        if (nVar != null) {
            nVar.onDownloadFailed(str, i);
        }
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onDownloadFinished(String str) {
        n nVar;
        if (this.e == null || com.miui.zeus.mimo.sdk.s.a().b(this.e.C) == null || (nVar = this.d) == null) {
            return;
        }
        nVar.onDownloadFinished(str);
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onDownloadPaused(String str) {
        if (this.e == null || com.miui.zeus.mimo.sdk.s.a().b(this.e.C) == null) {
            return;
        }
        com.miui.zeus.mimo.sdk.s.a().a(this.e.C, 2);
        n nVar = this.d;
        if (nVar != null) {
            nVar.onDownloadPaused(str);
        }
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onDownloadProgressUpdated(String str, int i) {
        if (this.e == null || com.miui.zeus.mimo.sdk.s.a().b(this.e.C) == null) {
            return;
        }
        com.miui.zeus.mimo.sdk.s a2 = com.miui.zeus.mimo.sdk.s.a();
        String str2 = this.e.C;
        o oVar = a2.b.get(str2);
        if (oVar == null) {
            oVar = new o(3, i);
        } else {
            oVar.b = 3;
            oVar.f6816a = i;
        }
        a2.b.put(str2, oVar);
        n nVar = this.d;
        if (nVar != null) {
            nVar.onDownloadProgressUpdated(str, i);
        }
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onDownloadStarted(String str) {
        if (this.e == null || com.miui.zeus.mimo.sdk.s.a().b(this.e.C) == null) {
            return;
        }
        com.miui.zeus.mimo.sdk.s.a().a(this.e.C, 3);
        n nVar = this.d;
        if (nVar != null) {
            nVar.onDownloadStarted(str);
        }
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onExistDownload(String str) {
        if (this.e == null || com.miui.zeus.mimo.sdk.s.a().b(this.e.C) == null) {
            return;
        }
        if (b.g(this.c)) {
            this.c = a(this.e);
        }
        d();
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onInstallFailed(String str, int i) {
        if (this.e == null || com.miui.zeus.mimo.sdk.s.a().b(this.e.C) == null) {
            return;
        }
        com.miui.zeus.mimo.sdk.s a2 = com.miui.zeus.mimo.sdk.s.a();
        a2.b.remove(this.e.C);
        this.f6685a.a();
        this.c = "";
        n nVar = this.d;
        if (nVar != null) {
            nVar.onInstallFailed(str, i);
        }
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onInstallStart(String str) {
        n nVar;
        if (this.e == null || com.miui.zeus.mimo.sdk.s.a().b(this.e.C) == null || (nVar = this.d) == null) {
            return;
        }
        nVar.onInstallStart(str);
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onInstallSuccess(String str) {
        if (this.e == null || com.miui.zeus.mimo.sdk.s.a().b(this.e.C) == null) {
            return;
        }
        com.miui.zeus.mimo.sdk.s a2 = com.miui.zeus.mimo.sdk.s.a();
        a2.b.remove(this.e.C);
        this.f6685a.a();
        this.c = "";
        n nVar = this.d;
        if (nVar != null) {
            nVar.onInstallSuccess(str);
        }
    }

    public void a() {
        MimoAdInfo mimoAdInfo = this.e;
        if (mimoAdInfo == null) {
            return;
        }
        b.a(AdEvent.MIMO_SDK_DOWNLOAD_CANCEL, mimoAdInfo);
        if (b.g(this.c)) {
            this.c = a(this.e);
        }
        com.miui.zeus.mimo.sdk.s a2 = com.miui.zeus.mimo.sdk.s.a();
        String a3 = NativeUtils.a(this.c);
        a2.getClass();
        com.miui.zeus.mimo.sdk.s.d = true;
        o8.i.execute(new y(a2, a3));
        onCancelDownload(this.e.C);
    }

    public void b() {
        MimoAdInfo mimoAdInfo;
        if (this.f && b.h(this.c) && (mimoAdInfo = this.e) != null) {
            this.f6685a.a(mimoAdInfo.C, this);
        }
    }

    public boolean a(View view, MimoAdInfo mimoAdInfo, boolean z, n nVar) {
        boolean z2;
        boolean z3 = false;
        if (view != null && mimoAdInfo != null && mimoAdInfo.S0) {
            this.f = z;
            this.e = mimoAdInfo;
            this.d = nVar;
            if (this.b != -4) {
                if (b(mimoAdInfo) && (this.f || mimoAdInfo.S || b.h(this.c))) {
                    this.f6685a.a(mimoAdInfo.C, this);
                    o b = com.miui.zeus.mimo.sdk.s.a().b(mimoAdInfo.C);
                    int i = b.b;
                    if (3 == i) {
                        b.a(AdEvent.MIMO_SDK_DOWNLOAD_PAUSE, mimoAdInfo);
                        if (b.g(this.c)) {
                            this.c = a(this.e);
                        }
                        if (this.e != null) {
                            String a2 = NativeUtils.a(this.c);
                            if (b.h(this.e.z)) {
                                m.a(s.d(new byte[]{115, 90, 66, 95, 93, 10, 0, 1, 113, 95, 89, Ascii.DC2, 69, 90, 89, 93, 84, Ascii.ETB}, "75511e"), s.d(new byte[]{Ascii.DC2, 5, 76, 70, 84, 115, 14, Ascii.DC2, 92, 92, 88, 7, 6, 38, SignedBytes.MAX_POWER_OF_TWO, 120, 88, 122, 0, Ascii.ETB, 89, 85, 67, 70, Ascii.DC2, 5, 76, 70, 84, 117, Ascii.CAN, 35, 94, 95, 86, Ascii.DC2, 52, 86}, "bd9517"));
                                com.miui.zeus.mimo.sdk.s a3 = com.miui.zeus.mimo.sdk.s.a();
                                String str = this.e.z;
                                a3.getClass();
                                o8.i.execute(new v(a3, a2, str));
                            } else {
                                m.a(s.d(new byte[]{114, 95, 70, 89, 84, 89, 0, 1, 113, 95, 89, Ascii.DC2, 68, 95, 93, 91, 93, 68}, "601786"), s.d(new byte[]{65, 2, 67, Ascii.DC2, 81, 125, 14, Ascii.DC2, 92, 92, 88, 7, 85, 33, 79, 44, 93, 116, 0, Ascii.ETB, 89, 85, 67, 70, 65, 2, 67, Ascii.DC2, 81, 123, Ascii.CAN, 35, 94, 95, 86, Ascii.DC2, 103, 82}, "1c6a49"));
                                com.miui.zeus.mimo.sdk.s a4 = com.miui.zeus.mimo.sdk.s.a();
                                a4.getClass();
                                o8.i.execute(new u(a4, a2));
                            }
                        }
                        n nVar2 = this.d;
                        if (nVar2 != null) {
                            nVar2.onDownloadPaused(mimoAdInfo.C);
                        }
                        return false;
                    }
                    if (2 == i) {
                        b.a(AdEvent.MIMO_SDK_DOWNLOAD_CONTINUE, mimoAdInfo);
                        if (b.g(this.c)) {
                            this.c = a(this.e);
                        }
                        d();
                        n nVar3 = this.d;
                        if (nVar3 != null) {
                            nVar3.onDownloadProgressUpdated(mimoAdInfo.C, b.f6816a);
                        }
                        return false;
                    }
                }
                if ((!b(mimoAdInfo) || this.f) && !r6.a(p8.f6839a, mimoAdInfo)) {
                    this.f6685a.a(mimoAdInfo.C, this);
                    String a5 = a(mimoAdInfo);
                    this.c = a5;
                    if (b.g(a5)) {
                        z2 = false;
                    } else {
                        String a6 = NativeUtils.a(this.c);
                        if (b.h(mimoAdInfo.z)) {
                            m.a(s.d(new byte[]{112, 11, 71, 15, 13, 11, 0, 1, 113, 95, 89, Ascii.DC2, 70, 11, 92, 13, 4, Ascii.SYN}, "4d0aad"), s.d(new byte[]{84, 90, 66, 1, 81, 66, 37, 10, 69, 94, 91, 9, 81, 87, 114, Ascii.GS, Byte.MAX_VALUE, 95, 44, 4, SignedBytes.MAX_POWER_OF_TWO, 91, 82, Ascii.DC2, 16, 87, 95, 19, 92, 90, 14, 4, 86, 114, 78, 32, 92, 92, 81, 16, 100, 4}, "030d26"));
                            com.miui.zeus.mimo.sdk.s a7 = com.miui.zeus.mimo.sdk.s.a();
                            String str2 = mimoAdInfo.z;
                            a7.getClass();
                            com.miui.zeus.mimo.sdk.s.d = false;
                            o8.i.execute(new t(a7, a6, str2));
                        } else {
                            m.a(s.d(new byte[]{118, 93, SignedBytes.MAX_POWER_OF_TWO, 10, 90, 13, 0, 1, 113, 95, 89, Ascii.DC2, SignedBytes.MAX_POWER_OF_TWO, 93, 91, 8, 83, 16}, "227d6b"), s.d(new byte[]{93, 10, 75, 81, 5, 71, 37, 10, 69, 94, 91, 9, 88, 7, 123, 77, 43, 90, 44, 4, SignedBytes.MAX_POWER_OF_TWO, 91, 82, Ascii.DC2, Ascii.EM, 7, 86, 67, 8, 95, 14, 4, 86, 114, 78, 32, 85, 12, 88, SignedBytes.MAX_POWER_OF_TWO, 48, 2}, "9c94f3"));
                            com.miui.zeus.mimo.sdk.s.a().a(a6);
                        }
                        z2 = true;
                    }
                    m.a(s.d(new byte[]{38, 87, 68, 92, 15, 88, 0, 1, 112, 68, 89, 48, 11, 93, 68}, "b832c7"), s.d(new byte[]{93, 88, 94, 69, 88, 9, 0, 1, 97, 68, 86, Ascii.DC4, 77, 10, 13, 15}, "97024f") + z2);
                    if (z2) {
                        com.miui.zeus.mimo.sdk.s.a().a(this.e.C, 3);
                        n nVar4 = this.d;
                        if (nVar4 != null) {
                            nVar4.onDownloadStarted(mimoAdInfo.C);
                        }
                        mimoAdInfo = this.e;
                        z3 = true;
                    }
                }
                mimoAdInfo = this.e;
            }
            mimoAdInfo.S = z3;
        }
        return true;
    }
}
