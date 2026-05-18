package com.kwad.components.core.webview.jsPublicBridge.a;

import android.content.Context;
import android.net.ConnectivityManager;
import android.telephony.TelephonyManager;
import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kuaishou.weapon.p0.g;
import com.kwad.sdk.core.config.e;
import com.kwad.sdk.core.d.c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.a.f;
import com.kwad.sdk.utils.SystemUtil;
import com.kwad.sdk.utils.aq;
import com.kwad.sdk.utils.n;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a implements com.kwad.sdk.core.webview.c.a {

    @KsJson
    /* renamed from: com.kwad.components.core.webview.jsPublicBridge.a.a$a, reason: collision with other inner class name */
    public static final class C0740a extends com.kwad.sdk.core.response.a.a {
        public String aoA;
        public String aoB;
        public int aow;
        public int aox;
        public int aoy;
        public String aoz;
        public String appVersion;
        public int netType;

        private static int yl() {
            if (!SystemUtil.b(ServiceProvider.getContext(), g.b)) {
                return -1;
            }
            try {
                Context context = ServiceProvider.getContext();
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (connectivityManager == null) {
                    return -1;
                }
                boolean isDataEnabled = telephonyManager.isDataEnabled();
                boolean isWifiConnected = aq.isWifiConnected(context);
                if (isDataEnabled && isWifiConnected) {
                    return 3;
                }
                if (isDataEnabled) {
                    return 1;
                }
                return isWifiConnected ? 2 : -1;
            } catch (Exception e) {
                c.printStackTraceOnly(e);
                return -1;
            }
        }

        public static C0740a yp() {
            C0740a c0740a = new C0740a();
            c0740a.aow = 6;
            c0740a.aox = 2;
            c0740a.aoy = 2;
            c0740a.appVersion = n.cY(((f) ServiceProvider.get(f.class)).getContext());
            c0740a.netType = yl();
            c0740a.aoz = e.KU();
            c0740a.aoA = "KSAdChinaMobile.ksadGetPhoneNumber";
            c0740a.aoB = "KSAdChinaMobile.ksadGetOperJudge";
            return c0740a;
        }
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void a(String str, @NonNull com.kwad.sdk.core.webview.c.c cVar) {
        cVar.b(C0740a.yp());
    }

    @Override // com.kwad.sdk.core.webview.c.a
    @NonNull
    public final String getKey() {
        return "ksadUnionGetPlatformInfo";
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void onDestroy() {
    }
}
