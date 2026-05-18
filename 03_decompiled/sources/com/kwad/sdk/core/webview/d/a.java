package com.kwad.sdk.core.webview.d;

import android.content.Context;
import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.offline.api.BuildConfig;
import com.kwad.sdk.components.d;
import com.kwad.sdk.components.h;
import com.kwad.sdk.core.webview.c.c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.a.f;
import com.kwad.sdk.utils.ai;
import com.kwad.sdk.utils.aq;
import com.kwad.sdk.utils.bf;
import com.kwad.sdk.utils.bt;
import com.kwad.sdk.utils.n;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a implements com.kwad.sdk.core.webview.c.a {

    @KsJson
    /* renamed from: com.kwad.sdk.core.webview.d.a$a, reason: collision with other inner class name */
    public static final class C0798a extends com.kwad.sdk.core.response.a.a {
        public String MJ;
        public int RB;
        public int RC;
        public String SDKVersion;
        public int SDKVersionCode;
        public String TP;
        public String aQl;
        public String aQm;
        public String aVz;
        public String aWA;
        public String aWk;
        public String aWm;
        public String aWn;
        public String apP;
        public String apQ;
        public int apR;
        public String apS;
        public int apT;
        public String apU;
        public int apV;
        public int apW;
        public String appId;
        public String appName;
        public String appVersion;
        public String bcc;
        public String bcd;
        public boolean bce;
        public String bcf;
        public String model;
        public String sdkApiVersion;
        public int sdkApiVersionCode;
        public int sdkType;

        public static C0798a PB() {
            C0798a c0798a = new C0798a();
            c0798a.SDKVersion = BuildConfig.VERSION_NAME;
            c0798a.SDKVersionCode = BuildConfig.VERSION_CODE;
            c0798a.aVz = "6.2.2";
            c0798a.bcf = "1.3";
            c0798a.sdkApiVersion = ((f) ServiceProvider.get(f.class)).getApiVersion();
            c0798a.sdkApiVersionCode = ((f) ServiceProvider.get(f.class)).getApiVersionCode();
            c0798a.sdkType = 1;
            Context context = ((f) ServiceProvider.get(f.class)).getContext();
            c0798a.appVersion = n.cY(context);
            c0798a.appName = ((f) ServiceProvider.get(f.class)).getAppName();
            c0798a.appId = ((f) ServiceProvider.get(f.class)).getAppId();
            c0798a.bcc = "";
            c0798a.aWn = ai.getEGid();
            h hVar = (h) d.f(h.class);
            if (hVar != null) {
                c0798a.aWm = hVar.qC();
            }
            c0798a.apP = String.valueOf(aq.dA(context));
            c0798a.apQ = bt.WL();
            c0798a.model = bt.WB();
            c0798a.MJ = bt.WD();
            c0798a.apR = 1;
            c0798a.apS = bt.getOsVersion();
            c0798a.apT = bt.WO();
            c0798a.apU = bt.getLanguage();
            c0798a.TP = bt.getLocale();
            c0798a.bce = ((f) ServiceProvider.get(f.class)).Ft();
            c0798a.bcd = bf.getDeviceId();
            c0798a.RC = bt.getScreenWidth(context);
            c0798a.RB = bt.getScreenHeight(context);
            c0798a.aQl = bf.dN(context);
            c0798a.aQm = bf.getOaid();
            c0798a.aWk = bf.dO(context);
            c0798a.aWA = bf.dP(context);
            c0798a.apV = com.kwad.sdk.c.a.a.getStatusBarHeight(context);
            c0798a.apW = com.kwad.sdk.c.a.a.a(context, 50.0f);
            return c0798a;
        }
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void a(String str, @NonNull c cVar) {
        cVar.b(C0798a.PB());
    }

    @Override // com.kwad.sdk.core.webview.c.a
    @NonNull
    public final String getKey() {
        return "getDeviceInfo";
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void onDestroy() {
    }
}
