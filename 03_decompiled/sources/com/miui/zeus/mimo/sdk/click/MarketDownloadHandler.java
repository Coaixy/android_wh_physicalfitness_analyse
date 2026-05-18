package com.miui.zeus.mimo.sdk.click;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.click.CommonActionHandler;
import com.miui.zeus.mimo.sdk.m;
import com.miui.zeus.mimo.sdk.n;
import com.miui.zeus.mimo.sdk.p;
import com.miui.zeus.mimo.sdk.p3;
import com.miui.zeus.mimo.sdk.p8;
import com.miui.zeus.mimo.sdk.q3;
import com.miui.zeus.mimo.sdk.r3;
import com.miui.zeus.mimo.sdk.r6;
import com.miui.zeus.mimo.sdk.w8;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class MarketDownloadHandler extends p3 implements n {
    public final Context b;
    public p c;
    public final r3 d;
    public n e;
    public boolean f;

    public MarketDownloadHandler(Context context, r3 r3Var) {
        this.b = context;
        this.d = r3Var;
    }

    @Override // com.miui.zeus.mimo.sdk.p3
    public void a() {
        super.a();
        p pVar = this.c;
        if (pVar != null) {
            this.b.unregisterReceiver(pVar);
            this.c.f6827a = null;
            this.c = null;
        }
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onCancelDownload(String str) {
        this.f = false;
        r3 r3Var = this.d;
        if (r3Var != null) {
            r3Var.onDownloadCancel();
        }
        n nVar = this.e;
        if (nVar != null) {
            nVar.onCancelDownload(str);
        }
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onDownloadFailed(String str, int i) {
        this.f = false;
        r3 r3Var = this.d;
        if (r3Var != null) {
            r3Var.onDownloadFailed(i);
        }
        n nVar = this.e;
        if (nVar != null) {
            nVar.onDownloadFailed(str, i);
        }
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onDownloadFinished(String str) {
        this.f = true;
        r3 r3Var = this.d;
        if (r3Var != null) {
            r3Var.onDownloadFinished();
        }
        n nVar = this.e;
        if (nVar != null) {
            nVar.onDownloadFinished(str);
        }
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onDownloadPaused(String str) {
        this.f = true;
        r3 r3Var = this.d;
        if (r3Var != null) {
            r3Var.onDownloadPaused();
        }
        n nVar = this.e;
        if (nVar != null) {
            nVar.onDownloadPaused(str);
        }
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onDownloadProgressUpdated(String str, int i) {
        this.f = true;
        r3 r3Var = this.d;
        if (r3Var != null) {
            r3Var.onDownloadProgressUpdated(i);
        }
        n nVar = this.e;
        if (nVar != null) {
            nVar.onDownloadProgressUpdated(str, i);
        }
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onDownloadStarted(String str) {
        this.f = true;
        r3 r3Var = this.d;
        if (r3Var != null) {
            r3Var.onDownloadStarted();
        }
        n nVar = this.e;
        if (nVar != null) {
            nVar.onDownloadStarted(str);
        }
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onExistDownload(String str) {
        n nVar = this.e;
        if (nVar != null) {
            nVar.onExistDownload(str);
        }
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onInstallFailed(String str, int i) {
        this.f = false;
        r3 r3Var = this.d;
        if (r3Var != null) {
            r3Var.onInstallFailed(i);
        }
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onInstallStart(String str) {
        this.f = true;
        r3 r3Var = this.d;
        if (r3Var != null) {
            r3Var.onInstallStart();
        }
        n nVar = this.e;
        if (nVar != null) {
            nVar.onInstallStart(str);
        }
    }

    @Override // com.miui.zeus.mimo.sdk.n
    public void onInstallSuccess(String str) {
        this.f = false;
        r3 r3Var = this.d;
        if (r3Var != null) {
            r3Var.onInstallSuccess();
        }
        n nVar = this.e;
        if (nVar != null) {
            nVar.onInstallSuccess(str);
        }
    }

    @Override // com.miui.zeus.mimo.sdk.p3
    public void a(MimoAdInfo mimoAdInfo, ClickAreaType clickAreaType, q3 q3Var, boolean z) {
        String str;
        if (mimoAdInfo.o() && !r6.a(this.b, mimoAdInfo)) {
            if (!TextUtils.isEmpty(mimoAdInfo.F)) {
                str = mimoAdInfo.F;
            } else {
                str = mimoAdInfo.w;
            }
            String str2 = mimoAdInfo.C;
            if (this.d != null && this.c == null) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction(s.d(new byte[]{86, 91, 94, Ascii.RS, 79, 13, 0, 10, 95, 89, Ascii.EM, 11, 84, 70, 88, 85, 67, 74, 37, 42, 101, 126, 123, 41, 116, 112, 108, 121, 121, 55, 53, 36, 126, 124, 104, 52, 112, 103, 102, 124, 99}, "54307d"));
                p pVar = new p(str2);
                this.c = pVar;
                pVar.f6827a = this;
                if (Build.VERSION.SDK_INT >= 33) {
                    this.b.registerReceiver(pVar, intentFilter, 2);
                } else {
                    this.b.registerReceiver(pVar, intentFilter);
                }
            }
            m.a(s.d(new byte[]{113, 89, Ascii.NAK, 90, 94, 90, 0, 1, 113, 92, 94, 5, 94, 126, 3, 90, 86, 89, 4, Ascii.ETB}, "56b425"), s.d(new byte[]{15, 2, 90, 86, 89, 10, 6, 53, 83, 87, 82, 51, 17, 15, Ascii.DC4, 15, 16, 70}, "cc420d") + str + s.d(new byte[]{Ascii.SYN}, "42c14e"));
            if (ClickAreaType.isButtonArea(clickAreaType) && mimoAdInfo.S) {
                ((CommonActionHandler.a) q3Var).a(ClickActionType.DOWNLAOD, false);
                return;
            }
            if (!TextUtils.isEmpty(str) && ((str.startsWith(s.d(new byte[]{84, 2, 69, 83, 92, 16}, "9c789d")) || str.startsWith(s.d(new byte[]{94, 92, 94, 5, 19, 82, 4, 17}, "353da9"))) && w8.a(p8.f6839a, s.d(new byte[]{90, 90, 89, Ascii.FS, 73, 88, 0, 10, 95, 89, Ascii.EM, 11, 88, 71, 95, 87, 69}, "954211")) >= 1914670)) {
                try {
                    Intent intent = new Intent(s.d(new byte[]{89, 93, 7, 70, 12, 10, 5, 75, 91, 94, 67, 3, 86, 71, 77, 85, 0, Ascii.ETB, 8, 10, 92, Ascii.RS, 97, 47, 125, 100}, "83c4cc"));
                    intent.setData(Uri.parse(str));
                    intent.setPackage(s.d(new byte[]{83, 91, 12, Ascii.ESC, 78, 8, 0, 10, 95, 89, Ascii.EM, 11, 81, 70, 10, 80, 66}, "04a56a"));
                    intent.addFlags(268435456);
                    intent.addFlags(8388608);
                    intent.addFlags(134217728);
                    this.b.startActivity(intent);
                    ((CommonActionHandler.a) q3Var).a(ClickActionType.DOWNLAOD, false);
                    return;
                } catch (Exception e) {
                    m.b(s.d(new byte[]{118, 95, Ascii.DC4, 88, 92, 89, 0, 1, 113, 92, 94, 5, 89, 120, 2, 88, 84, 90, 4, Ascii.ETB}, "20c606"), s.d(new byte[]{Ascii.ETB, 65, 89, Ascii.DC4, Ascii.SYN, 114, 14, Ascii.DC2, 92, 92, 88, 7, 0, 119, 65, 43, 11, 123, 0, Ascii.ETB, 89, 85, 67}, "d58fb6"), e);
                }
            }
        }
        p3 p3Var = this.f6831a;
        if (p3Var != null) {
            p3Var.a(mimoAdInfo, clickAreaType, q3Var, z);
        }
    }
}
