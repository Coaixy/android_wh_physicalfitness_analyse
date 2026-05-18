package com.kwad.sdk.monitor;

import androidx.annotation.Nullable;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.commercial.c;
import com.kwad.sdk.commercial.d;
import com.kwad.sdk.core.config.e;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.ab;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.i;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    @KsJson
    public static class a extends com.kwad.sdk.commercial.c.a {
        public String bcN;
        public int bih;
        public String sdkVersion;
    }

    @KsJson
    /* renamed from: com.kwad.sdk.monitor.b$b, reason: collision with other inner class name */
    public static class C0811b extends com.kwad.sdk.commercial.c.a {
        public int bii;
        public String bij;
        public String bik;
        public String bil;
        public String bim;
        public String bin;
    }

    public static void Sn() {
        i.execute(new bi() { // from class: com.kwad.sdk.monitor.b.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                b.So();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void So() {
        a a2;
        JSONObject jSONObject = (JSONObject) e.JN().getAppConfigData(null, new com.kwad.sdk.g.b<JSONObject, JSONObject>() { // from class: com.kwad.sdk.monitor.b.2
            private static JSONObject p(JSONObject jSONObject2) {
                return jSONObject2.optJSONObject("sdkTTPerfMonitor");
            }

            @Override // com.kwad.sdk.g.b
            public final /* synthetic */ JSONObject apply(JSONObject jSONObject2) {
                return p(jSONObject2);
            }
        });
        if (jSONObject == null) {
            return;
        }
        C0811b c0811b = new C0811b();
        try {
            c0811b.parseJson(jSONObject);
            if (c0811b.bii == 1 && (a2 = a(ServiceProvider.getContext().getClassLoader(), c0811b)) != null) {
                c.d(d.Ij().dm(ILoggerReporter.Category.APM_LOG).g(0.01d).P("ad_sdk_tt_sdk_info", com.alipay.sdk.sys.a.h).A(a2).a(com.kwai.adclient.kscommerciallogger.model.a.btr));
            }
        } catch (Throwable unused) {
        }
    }

    @Nullable
    private static a a(ClassLoader classLoader, C0811b c0811b) {
        Class<?> a2 = ab.a(c0811b.bij, classLoader);
        if (a2 == null) {
            return null;
        }
        a aVar = new a();
        aVar.bih = ab.classExists(c0811b.bik) ? 1 : 0;
        Object callStaticMethod = ab.callStaticMethod(a2, c0811b.bil, new Object[0]);
        aVar.sdkVersion = (String) ab.callMethod(callStaticMethod, c0811b.bim, new Object[0]);
        aVar.bcN = (String) ab.callMethod(callStaticMethod, c0811b.bin, new Object[0]);
        return aVar;
    }
}
