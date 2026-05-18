package com.kwad.components.core.webview.jshandler;

import android.content.Context;
import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.offline.api.BuildConfig;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.bt;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class ah implements com.kwad.sdk.core.webview.c.a {

    @KsJson
    public static final class a extends com.kwad.sdk.core.response.a.a {
        public String MJ;
        public int RB;
        public int RC;
        public String SDKVersion;
        public int SDKVersionCode;
        public String TP;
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
        public String model;
        public String sdkApiVersion;
        public int sdkApiVersionCode;
        public int sdkType;

        public static a yt() {
            a aVar = new a();
            aVar.SDKVersion = BuildConfig.VERSION_NAME;
            aVar.SDKVersionCode = BuildConfig.VERSION_CODE;
            aVar.sdkApiVersion = ((com.kwad.sdk.service.a.f) ServiceProvider.get(com.kwad.sdk.service.a.f.class)).getApiVersion();
            aVar.sdkApiVersionCode = ((com.kwad.sdk.service.a.f) ServiceProvider.get(com.kwad.sdk.service.a.f.class)).getApiVersionCode();
            aVar.sdkType = 1;
            Context context = ((com.kwad.sdk.service.a.f) ServiceProvider.get(com.kwad.sdk.service.a.f.class)).getContext();
            aVar.appVersion = com.kwad.sdk.utils.n.cY(context);
            aVar.appName = ((com.kwad.sdk.service.a.f) ServiceProvider.get(com.kwad.sdk.service.a.f.class)).getAppName();
            aVar.appId = ((com.kwad.sdk.service.a.f) ServiceProvider.get(com.kwad.sdk.service.a.f.class)).getAppId();
            aVar.apP = String.valueOf(com.kwad.sdk.utils.aq.dA(context));
            aVar.apQ = bt.WL();
            aVar.model = bt.WB();
            aVar.MJ = bt.WD();
            aVar.apR = 1;
            aVar.apS = bt.getOsVersion();
            aVar.apT = bt.WO();
            aVar.apU = bt.getLanguage();
            aVar.TP = bt.getLocale();
            aVar.RC = bt.getScreenWidth(context);
            aVar.RB = bt.getScreenHeight(context);
            aVar.apV = com.kwad.sdk.c.a.a.getStatusBarHeight(context);
            aVar.apW = com.kwad.sdk.c.a.a.a(context, 50.0f);
            return aVar;
        }
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void a(String str, @NonNull com.kwad.sdk.core.webview.c.c cVar) {
        cVar.b(a.yt());
    }

    @Override // com.kwad.sdk.core.webview.c.a
    @NonNull
    public final String getKey() {
        return "getKsPlayableDeviceInfo";
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void onDestroy() {
    }
}
