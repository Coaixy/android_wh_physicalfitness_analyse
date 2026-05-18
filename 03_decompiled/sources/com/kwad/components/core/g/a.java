package com.kwad.components.core.g;

import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.commercial.c;
import com.kwad.sdk.commercial.d;
import com.kwad.sdk.core.config.e;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.service.ServiceProvider;
import com.kwai.adclient.kscommerciallogger.model.BusinessType;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    public static int Rk;
    public static AtomicInteger Rl = new AtomicInteger(0);

    public static void a(final BusinessType businessType) {
        GlobalThreadPools.NY().execute(new Runnable() { // from class: com.kwad.components.core.g.a.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    String KI = e.KI();
                    if (KI == null) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject(KI);
                    boolean optBoolean = jSONObject.optBoolean("isCheatUser", false);
                    boolean optBoolean2 = jSONObject.optBoolean("enableAdClientCheaterReport", false);
                    a.Rk = jSONObject.optInt("maxCollectCount", 0);
                    if (optBoolean2 && a.Rl.incrementAndGet() <= a.Rk) {
                        c.d(d.Ij().dm(ILoggerReporter.Category.APM_LOG).g(1.0d).b(BusinessType.this).P("ad_sdk_feature_info_collect", "default_type").i(b.qH().aI(optBoolean).aK(a.Rk).toJson()));
                    }
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        });
    }
}
