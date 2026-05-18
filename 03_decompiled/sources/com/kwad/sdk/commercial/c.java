package com.kwad.sdk.commercial;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.huawei.hms.framework.common.BundleUtil;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.kwad.components.offline.api.BuildConfig;
import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.commercial.model.HybridLoadMsg;
import com.kwad.sdk.commercial.model.WebViewCommercialMsg;
import com.kwad.sdk.commercial.model.WebViewLoadMsg;
import com.kwad.sdk.core.network.j;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.a.h;
import com.kwad.sdk.utils.ac;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.bz;
import com.kwad.sdk.utils.i;
import com.kwai.adclient.kscommerciallogger.model.BusinessType;
import com.kwai.adclient.kscommerciallogger.model.c;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c {
    private static float aIJ = -1.0f;
    private static float aIK = -1.0f;
    private static float aIL = -1.0f;
    private static float aIM = -1.0f;
    private static float aIN = -1.0f;
    private static float aIO = -1.0f;
    private static final AtomicBoolean aIP = new AtomicBoolean();
    private static final AtomicBoolean aIQ = new AtomicBoolean();
    private static boolean aIR;
    private static volatile boolean aIS;
    private static List<d> aIT;
    private static a aIU;
    private static Map<String, com.kwad.sdk.commercial.c.c> aIV;
    private static Map<String, com.kwad.sdk.commercial.a> aIW;

    public interface a {
        @WorkerThread
        boolean GT();

        @WorkerThread
        boolean GU();

        @WorkerThread
        JSONObject GV();

        @WorkerThread
        JSONObject GW();

        String GX();

        @WorkerThread
        void j(String str, String str2, boolean z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void Ie() {
        try {
            aIV = new HashMap();
            JSONObject GV = aIU.GV();
            if (GV == null) {
                return;
            }
            Iterator<String> keys = GV.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                JSONObject optJSONObject = GV.optJSONObject(next);
                if (optJSONObject != null) {
                    a(next, optJSONObject.optJSONArray("ratio"));
                    b(next, optJSONObject.optJSONArray("ratioApmRL"));
                }
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void If() {
        try {
            aIW = new HashMap();
            JSONObject GW = aIU.GW();
            if (GW == null) {
                return;
            }
            Iterator<String> keys = GW.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                JSONObject optJSONObject = GW.optJSONObject(next);
                if (optJSONObject != null) {
                    com.kwad.sdk.commercial.a aVar = new com.kwad.sdk.commercial.a();
                    aVar.parseJson(optJSONObject);
                    aIW.put(next, aVar);
                }
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static synchronized void a(final a aVar, final boolean z) {
        synchronized (c.class) {
            if (aIR) {
                return;
            }
            aIR = true;
            aIU = aVar;
            i.execute(new bi() { // from class: com.kwad.sdk.commercial.c.1
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    try {
                        c.b(a.this, z);
                        c.Ie();
                        c.If();
                        c.aIP.set(true);
                        c.oS();
                    } catch (Throwable th) {
                        c.aIQ.set(true);
                        ServiceProvider.reportSdkCaughtException(th);
                    }
                }
            });
        }
    }

    private static void b(String str, JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() == 0) {
                    return;
                }
                for (int i = 0; i < jSONArray.length(); i++) {
                    Object obj = jSONArray.get(i);
                    if (obj instanceof String) {
                        com.kwad.sdk.commercial.c.c cVar = new com.kwad.sdk.commercial.c.c();
                        String a2 = a(cVar, (String) obj);
                        com.kwad.sdk.commercial.c.c cVar2 = aIV.get(a2);
                        if (cVar2 != null) {
                            cVar2.aJC = true;
                            cVar2.aJy = Double.parseDouble(str);
                        } else {
                            cVar.aJC = true;
                            cVar.aJy = Double.parseDouble(str);
                            aIV.put(a2, cVar);
                        }
                    }
                }
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
            }
        }
    }

    public static synchronized void d(d dVar) {
        synchronized (c.class) {
            try {
                if (com.kwad.framework.a.a.oF.booleanValue()) {
                    if (dVar.category.equals(ILoggerReporter.Category.ERROR_LOG)) {
                        com.kwad.sdk.core.d.c.e("KCLogReporter", "reportItem: " + dVar);
                    } else {
                        com.kwad.sdk.core.d.c.d("KCLogReporter", "reportItem: " + dVar);
                    }
                }
                if (aIP.get()) {
                    b(dVar);
                } else {
                    if (!aIQ.get()) {
                        c(dVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void e(boolean z, com.kwad.sdk.commercial.c.a aVar) {
        try {
            d(d.Ij().dm(ILoggerReporter.Category.APM_LOG).g(0.01d).P(z ? "ad_sdk_reward_callback_load" : "ad_sdk_fullscreen_callback_load", "callback_type").b(z ? BusinessType.AD_REWARD : BusinessType.AD_FULLSCREEN).A(aVar).a(com.kwai.adclient.kscommerciallogger.model.a.btr));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void f(com.kwad.sdk.commercial.c.a aVar) {
        try {
            d(d.Ij().dm(ILoggerReporter.Category.APM_LOG).g(0.01d).P("ad_sdk_reward_check_result", "check_type").b(BusinessType.AD_REWARD).A(aVar).a(new com.kwai.adclient.kscommerciallogger.model.b("RESULT_CHECK_REWARD")));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void g(com.kwad.sdk.commercial.c.a aVar) {
        try {
            d(d.Ij().dm(ILoggerReporter.Category.APM_LOG).g(0.5d).P("ad_sdk_webview_track", "scene_id").b(BusinessType.AD_WEBVIEW).A(aVar).a(com.kwai.adclient.kscommerciallogger.model.a.btr));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void h(com.kwad.sdk.commercial.c.a aVar) {
        try {
            d(d.Ij().dm(ILoggerReporter.Category.ERROR_LOG).g(0.01d).P("ad_sdk_reward_performance", "reward_type").b(BusinessType.AD_REWARD).A(aVar).a(com.kwai.adclient.kscommerciallogger.model.d.btT));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void i(com.kwad.sdk.commercial.c.a aVar) {
        try {
            d(d.Ij().dm(ILoggerReporter.Category.APM_LOG).g(0.01d).P("ad_sdk_reward_performance", "page_status").b(BusinessType.AD_REWARD).A(aVar).a(com.kwai.adclient.kscommerciallogger.model.d.btT));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void j(final com.kwad.sdk.commercial.c.a aVar) {
        if (((h) ServiceProvider.get(h.class)).Gj()) {
            i.schedule(new bi() { // from class: com.kwad.sdk.commercial.c.4
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    c.d(d.Ij().dm(ILoggerReporter.Category.APM_LOG).g(0.1d).P("ad_sdk_splash_load", "status").b(BusinessType.AD_SPLASH).A(com.kwad.sdk.commercial.c.a.this).a(com.kwai.adclient.kscommerciallogger.model.a.btr));
                }
            }, 10L, TimeUnit.SECONDS);
            return;
        }
        try {
            d(d.Ij().dm(ILoggerReporter.Category.APM_LOG).g(0.1d).P("ad_sdk_splash_load", "status").b(BusinessType.AD_SPLASH).A(aVar).a(com.kwai.adclient.kscommerciallogger.model.a.btr));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void k(final com.kwad.sdk.commercial.c.a aVar) {
        if (((h) ServiceProvider.get(h.class)).Gj()) {
            i.schedule(new bi() { // from class: com.kwad.sdk.commercial.c.5
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    c.d(d.Ij().dm(ILoggerReporter.Category.APM_LOG).g(0.1d).P("ad_sdk_splash_preload", "status").b(BusinessType.AD_SPLASH).A(com.kwad.sdk.commercial.c.a.this).a(com.kwai.adclient.kscommerciallogger.model.a.btr));
                }
            }, 10L, TimeUnit.SECONDS);
            return;
        }
        try {
            d(d.Ij().dm(ILoggerReporter.Category.APM_LOG).g(0.1d).P("ad_sdk_splash_preload", "status").b(BusinessType.AD_SPLASH).A(aVar).a(com.kwai.adclient.kscommerciallogger.model.a.btr));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void l(final com.kwad.sdk.commercial.c.a aVar) {
        if (((h) ServiceProvider.get(h.class)).Gj()) {
            i.schedule(new bi() { // from class: com.kwad.sdk.commercial.c.7
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    c.d(d.Ij().dm(ILoggerReporter.Category.APM_LOG).g(0.01d).P("ad_sdk_splash_cache", "cache").b(BusinessType.AD_SPLASH).A(com.kwad.sdk.commercial.c.a.this).a(com.kwai.adclient.kscommerciallogger.model.a.btq));
                }
            }, 10L, TimeUnit.SECONDS);
            return;
        }
        try {
            d(d.Ij().dm(ILoggerReporter.Category.APM_LOG).g(0.01d).P("ad_sdk_splash_cache", "cache").b(BusinessType.AD_SPLASH).A(aVar).a(com.kwai.adclient.kscommerciallogger.model.a.btq));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void m(final com.kwad.sdk.commercial.c.a aVar) {
        if (((h) ServiceProvider.get(h.class)).Gj()) {
            i.schedule(new bi() { // from class: com.kwad.sdk.commercial.c.8
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    c.d(d.Ij().dm(ILoggerReporter.Category.APM_LOG).g(0.01d).P("ad_sdk_splash_show", "status").b(BusinessType.AD_SPLASH).A(com.kwad.sdk.commercial.c.a.this).a(com.kwai.adclient.kscommerciallogger.model.a.btr));
                }
            }, 10L, TimeUnit.SECONDS);
            return;
        }
        try {
            d(d.Ij().dm(ILoggerReporter.Category.APM_LOG).g(0.01d).P("ad_sdk_splash_show", "status").b(BusinessType.AD_SPLASH).A(aVar).a(com.kwai.adclient.kscommerciallogger.model.a.btr));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void n(final com.kwad.sdk.commercial.c.a aVar) {
        if (((h) ServiceProvider.get(h.class)).Gj()) {
            i.schedule(new bi() { // from class: com.kwad.sdk.commercial.c.9
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    c.d(d.Ij().dm(ILoggerReporter.Category.ERROR_LOG).g(1.0d).P("ad_sdk_splash_monitor_view_error", "status").b(BusinessType.AD_SPLASH).A(com.kwad.sdk.commercial.c.a.this).a(com.kwai.adclient.kscommerciallogger.model.a.btr));
                }
            }, 10L, TimeUnit.SECONDS);
            return;
        }
        try {
            d(d.Ij().dm(ILoggerReporter.Category.ERROR_LOG).g(1.0d).P("ad_sdk_splash_monitor_view_error", "status").b(BusinessType.AD_SPLASH).A(aVar).a(com.kwai.adclient.kscommerciallogger.model.a.btr));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void o(final com.kwad.sdk.commercial.c.a aVar) {
        if (((h) ServiceProvider.get(h.class)).Gj()) {
            i.schedule(new bi() { // from class: com.kwad.sdk.commercial.c.10
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    c.d(d.Ij().dm(ILoggerReporter.Category.ERROR_LOG).g(1.0d).P("ad_sdk_splash_monitor_template_data_error", "status").b(BusinessType.AD_SPLASH).A(com.kwad.sdk.commercial.c.a.this).a(com.kwai.adclient.kscommerciallogger.model.a.btr));
                }
            }, 10L, TimeUnit.SECONDS);
            return;
        }
        try {
            d(d.Ij().dm(ILoggerReporter.Category.ERROR_LOG).g(1.0d).P("ad_sdk_splash_monitor_template_data_error", "status").b(BusinessType.AD_SPLASH).A(aVar).a(com.kwai.adclient.kscommerciallogger.model.a.btr));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void oS() {
        synchronized (c.class) {
            try {
                List<d> list = aIT;
                if (list == null) {
                    return;
                }
                Iterator<d> it = list.iterator();
                while (it.hasNext()) {
                    b(it.next());
                }
                aIT.clear();
                aIT = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void p(final com.kwad.sdk.commercial.c.a aVar) {
        if (((h) ServiceProvider.get(h.class)).Gj()) {
            i.schedule(new bi() { // from class: com.kwad.sdk.commercial.c.2
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    c.d(d.Ij().dm(ILoggerReporter.Category.ERROR_LOG).g(1.0d).P("ad_sdk_splash_monitor_errorcode_error", "status").b(BusinessType.AD_SPLASH).A(com.kwad.sdk.commercial.c.a.this).a(com.kwai.adclient.kscommerciallogger.model.a.btr));
                }
            }, 10L, TimeUnit.SECONDS);
            return;
        }
        try {
            d(d.Ij().dm(ILoggerReporter.Category.ERROR_LOG).g(1.0d).P("ad_sdk_splash_monitor_errorcode_error", "status").b(BusinessType.AD_SPLASH).A(aVar).a(com.kwai.adclient.kscommerciallogger.model.a.btr));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void q(com.kwad.sdk.commercial.c.a aVar) {
        try {
            d(d.Ij().dm(ILoggerReporter.Category.APM_LOG).g(0.01d).P("ad_sdk_block_info", "block").a(com.kwai.adclient.kscommerciallogger.model.b.btK).A(aVar));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void r(com.kwad.sdk.commercial.c.a aVar) {
        try {
            d(d.Ij().dm(ILoggerReporter.Category.APM_LOG).g(0.01d).P("ad_image_load_perf", "image_perf").A(aVar).a(com.kwai.adclient.kscommerciallogger.model.d.btT));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void s(com.kwad.sdk.commercial.c.a aVar) {
        try {
            d(d.Ij().dm(ILoggerReporter.Category.APM_LOG).g(1.0d).P("ad_thread_monitor", "thread_perf").A(aVar).a(com.kwai.adclient.kscommerciallogger.model.d.btT));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void t(com.kwad.sdk.commercial.c.a aVar) {
        try {
            d(d.Ij().dm(ILoggerReporter.Category.APM_LOG).g(0.001d).P("ad_video_load_perf", "video_load_perf").dn("ad_video_load_perf").A(aVar).a(com.kwai.adclient.kscommerciallogger.model.d.btT));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void u(com.kwad.sdk.commercial.c.a aVar) {
        try {
            d(d.Ij().dm(ILoggerReporter.Category.APM_LOG).g(0.001d).P("ad_video_load_failed", "video_load_failed").dn("ad_video_load_failed").A(aVar).a(com.kwai.adclient.kscommerciallogger.model.d.btT));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void v(com.kwad.sdk.commercial.c.a aVar) {
        try {
            d(d.Ij().dm(ILoggerReporter.Category.APM_LOG).g(1.0d).P("ad_sdk_aggregation_monitor", "ranger").dn("ad_sdk_aggregation_monitor").A(aVar).a(com.kwai.adclient.kscommerciallogger.model.d.btT));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void w(com.kwad.sdk.commercial.c.a aVar) {
        try {
            d(d.Ij().dm(ILoggerReporter.Category.APM_LOG).g(0.01d).P("ad_wayne_player_vse_monitor", "status").A(aVar).a(com.kwai.adclient.kscommerciallogger.model.d.btT));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void x(com.kwad.sdk.commercial.c.a aVar) {
        try {
            d(d.Ij().dm(ILoggerReporter.Category.APM_LOG).g(0.01d).P("ad_sdk_installer_info", "status").A(aVar).a(com.kwai.adclient.kscommerciallogger.model.d.btT));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void y(com.kwad.sdk.commercial.c.a aVar) {
        try {
            d(d.Ij().dm(ILoggerReporter.Category.APM_LOG).g(0.01d).P("ad_sdk_uaid_data_performance", "status").A(aVar).a(com.kwai.adclient.kscommerciallogger.model.a.btr));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void z(com.kwad.sdk.commercial.c.a aVar) {
        try {
            d(d.Ij().dm(ILoggerReporter.Category.APM_LOG).g(0.01d).P("ad_sdk_bid_token", "status").A(aVar).a(com.kwai.adclient.kscommerciallogger.model.d.btT));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    private static void c(d dVar) {
        if (aIT == null) {
            aIT = new CopyOnWriteArrayList();
        }
        if (aIT.size() < ((h) ServiceProvider.get(h.class)).Gl()) {
            aIT.add(dVar);
        }
    }

    public static void c(boolean z, com.kwad.sdk.commercial.c.a aVar) {
        String str;
        if (z) {
            str = "ad_sdk_reward_page_show";
        } else {
            str = "ad_sdk_fullscreen_page_show";
        }
        try {
            d(d.Ij().dm(ILoggerReporter.Category.APM_LOG).g(0.01d).P(str, "page_status").b(z ? BusinessType.AD_REWARD : BusinessType.AD_FULLSCREEN).A(aVar).a(com.kwai.adclient.kscommerciallogger.model.a.bth));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    private static void a(String str, JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() == 0) {
                    return;
                }
                for (int i = 0; i < jSONArray.length(); i++) {
                    Object obj = jSONArray.get(i);
                    if (obj instanceof String) {
                        com.kwad.sdk.commercial.c.c cVar = new com.kwad.sdk.commercial.c.c();
                        String a2 = a(cVar, (String) obj);
                        com.kwad.sdk.commercial.c.c cVar2 = aIV.get(a2);
                        if (cVar2 != null) {
                            cVar2.aJB = true;
                            cVar2.aJk = Double.parseDouble(str);
                        } else {
                            cVar.aJB = true;
                            cVar.aJk = Double.parseDouble(str);
                            aIV.put(a2, cVar);
                        }
                    }
                }
            } catch (JSONException e) {
                ServiceProvider.reportSdkCaughtException(e);
            }
        }
    }

    public static void f(boolean z, com.kwad.sdk.commercial.c.a aVar) {
        String str;
        if (z) {
            str = "ad_sdk_reward_play_error";
        } else {
            str = "ad_sdk_fullscreen_play_error";
        }
        try {
            d(d.Ij().dm(ILoggerReporter.Category.ERROR_LOG).g(1.0d).P(str, "reward_type").b(z ? BusinessType.AD_REWARD : BusinessType.AD_FULLSCREEN).A(aVar).a(com.kwai.adclient.kscommerciallogger.model.b.btK));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void g(final boolean z, final com.kwad.sdk.commercial.c.a aVar) {
        if (((h) ServiceProvider.get(h.class)).Gj()) {
            i.schedule(new bi() { // from class: com.kwad.sdk.commercial.c.6
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    c.d(d.Ij().dm(ILoggerReporter.Category.APM_LOG).g(z ? 1.0d : 0.01d).P("ad_sdk_splash_single_cache", "status").b(BusinessType.AD_SPLASH).A(aVar).a(com.kwai.adclient.kscommerciallogger.model.a.btq));
                }
            }, 10L, TimeUnit.SECONDS);
            return;
        }
        try {
            d(d.Ij().dm(ILoggerReporter.Category.APM_LOG).g(z ? 1.0d : 0.01d).P("ad_sdk_splash_single_cache", "status").b(BusinessType.AD_SPLASH).A(aVar).a(com.kwai.adclient.kscommerciallogger.model.a.btq));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void h(JSONObject jSONObject) {
        String str;
        try {
            int optInt = jSONObject.optInt("load_status");
            if (optInt != 3 && optInt != 4 && optInt != 7) {
                str = ILoggerReporter.Category.APM_LOG;
                d(d.Ij().dm(str).g(1.0d).h(0.1d).i(0.001d).P("ad_sdk_dynamic_update", "load_status").a(com.kwai.adclient.kscommerciallogger.model.a.btr).i(jSONObject));
            }
            str = ILoggerReporter.Category.ERROR_LOG;
            d(d.Ij().dm(str).g(1.0d).h(0.1d).i(0.001d).P("ad_sdk_dynamic_update", "load_status").a(com.kwai.adclient.kscommerciallogger.model.a.btr).i(jSONObject));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void d(boolean z, com.kwad.sdk.commercial.c.a aVar) {
        String str;
        if (z) {
            str = "ad_sdk_reward_callback_interaction";
        } else {
            str = "ad_sdk_fullscreen_callback_interaction";
        }
        try {
            d(d.Ij().dm(ILoggerReporter.Category.APM_LOG).g(0.01d).P(str, "callback_type").b(z ? BusinessType.AD_REWARD : BusinessType.AD_FULLSCREEN).A(aVar).a(com.kwai.adclient.kscommerciallogger.model.a.btr));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    private static void b(d dVar) {
        c.a Yd;
        if (aIS) {
            com.kwad.sdk.commercial.c.b a2 = a(dVar);
            if (aIJ == -1.0f) {
                aIJ = new Random().nextFloat();
            }
            if (aIM == -1.0f) {
                aIM = new Random().nextFloat();
            }
            if (aIU.GU() || !a(a2)) {
                try {
                    if (ILoggerReporter.Category.ERROR_LOG.equals(a(dVar.category, dVar))) {
                        Yd = c.a.Yc();
                    } else {
                        Yd = c.a.Yd();
                    }
                    com.kwai.adclient.kscommerciallogger.a.XT().a(Yd.c(dVar.aJe).b(dVar.aJf).iD(TextUtils.isEmpty(dVar.tag) ? dVar.eventId : dVar.tag).b(dVar.aJg).iE(dVar.eventId).B(a(dVar.msg, a2)).Ye());
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        }
    }

    public static void c(String str, com.kwai.adclient.kscommerciallogger.model.d dVar, com.kwad.sdk.commercial.c.a aVar) {
        try {
            d(d.Ij().dm(str).g(0.001d).P("ad_sdk_local_warmup", "warm_up").b(BusinessType.OTHER).A(aVar).a(dVar));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    private static String a(com.kwad.sdk.commercial.c.b bVar, String str) {
        try {
            int lastIndexOf = str.lastIndexOf(95);
            int length = str.length() - 1;
            if (str.charAt(length) >= '0' && str.charAt(length) <= '9' && lastIndexOf != -1) {
                bVar.aJz = str.substring(lastIndexOf + 1);
                return str.substring(0, lastIndexOf);
            }
        } catch (Throwable unused) {
        }
        return str;
    }

    public static void d(com.kwad.sdk.commercial.c.a aVar, boolean z) {
        try {
            d(d.Ij().dm(ILoggerReporter.Category.APM_LOG).g(0.01d).P("ad_media_configuration_switch", "device_os_id").A(aVar).a(com.kwai.adclient.kscommerciallogger.model.d.btT));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @NonNull
    private static com.kwad.sdk.commercial.c.b a(d dVar) {
        double d;
        double d2;
        com.kwad.sdk.commercial.c.c cVar;
        com.kwad.sdk.commercial.c.c cVar2;
        com.kwad.sdk.commercial.c.b bVar = new com.kwad.sdk.commercial.c.b();
        try {
            Boolean bool = com.kwad.framework.a.a.oF;
            if (bool.booleanValue()) {
                bVar.aJk = dVar.aJc;
            } else {
                bVar.aJk = dVar.aJb;
            }
            bVar.aJy = dVar.aJd;
            if (!aIV.containsKey(dVar.eventId) || (cVar2 = aIV.get(dVar.eventId)) == null) {
                d = -1.0d;
                d2 = -1.0d;
            } else {
                d = cVar2.aJB ? cVar2.aJk : -1.0d;
                d2 = cVar2.aJC ? cVar2.aJy : -1.0d;
                if (!TextUtils.isEmpty(cVar2.aJz)) {
                    bVar.aJz = cVar2.aJz;
                }
            }
            if (TextUtils.isEmpty(dVar.primaryKey) && bool.booleanValue()) {
                throw new Exception("primaryKey为空");
            }
            String str = dVar.eventId;
            if (!TextUtils.isEmpty(dVar.primaryKey)) {
                String str2 = dVar.msg.has(dVar.primaryKey) ? str + BundleUtil.UNDERLINE_TAG + dVar.msg.opt(dVar.primaryKey) : str + BundleUtil.UNDERLINE_TAG + dVar.primaryKey;
                if (aIV.containsKey(str2) && (cVar = aIV.get(str2)) != null) {
                    if (cVar.aJB) {
                        d = cVar.aJk;
                    }
                    if (cVar.aJC) {
                        d2 = cVar.aJy;
                    }
                    if (!TextUtils.isEmpty(cVar.aJz)) {
                        bVar.aJz = cVar.aJz;
                    }
                }
            }
            Map<String, com.kwad.sdk.commercial.a> map = aIW;
            if (map != null && map.containsKey(dVar.eventId)) {
                com.kwad.sdk.core.d.c.d("KCLRefineReport", "命中精细化采样配置 " + dVar.eventId);
                com.kwad.sdk.commercial.a aVar = aIW.get(dVar.eventId);
                if (aVar != null && aVar.aIH > 0.0d) {
                    String str3 = aVar.minVersion;
                    bVar.aJz = str3;
                    if (bz.aD(BuildConfig.VERSION_NAME, str3)) {
                        d = aVar.aIH;
                    }
                    com.kwad.sdk.core.d.c.d("KCLRefineReport", "默认采样率： " + aVar.aIH + "  minVersion: " + aVar.minVersion);
                    List<f> list = aVar.aII;
                    if (list != null) {
                        for (f fVar : list) {
                            if (fVar != null && fVar.e(dVar)) {
                                d = fVar.aJk;
                                d2 = fVar.aJl;
                                bVar.aJz = fVar.minVersion;
                                bVar.aJA = bz.aD(fVar.maxVersion, "0") ? fVar.maxVersion : null;
                                bVar.aJm = fVar.aJm;
                                com.kwad.sdk.core.d.c.d("KCLRefineReport", "命中精细化采样规则: for msg " + dVar.msg + " minVersion: " + fVar.minVersion + " maxVersion: " + fVar.maxVersion + " deviceMode: " + fVar.aJm + " ratio: " + fVar.aJk + " convert: " + fVar.aJl);
                            }
                        }
                    }
                    d2 = -1.0d;
                }
            }
            if (d != -1.0d) {
                bVar.aJk = d;
            }
            if (d2 != -1.0d) {
                bVar.aJy = d2;
            } else {
                bVar.aJy = ((h) ServiceProvider.get(h.class)).FT();
            }
            dVar.aJb = bVar.aJk;
            dVar.aJd = bVar.aJy;
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
        return bVar;
    }

    public static void c(com.kwad.sdk.commercial.c.a aVar, boolean z) {
        try {
            d(d.Ij().dm(ILoggerReporter.Category.ERROR_LOG).g(z ? 1.0d : 1.0E-4d).P("ad_sdk_disk_monitor", "reward_type").A(aVar).a(com.kwai.adclient.kscommerciallogger.model.b.btM));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(final a aVar, boolean z) {
        boolean GT = aVar.GT();
        aIS = GT;
        if (GT) {
            JSONObject jSONObject = new JSONObject();
            ac.putValue(jSONObject, "publish_type", 0);
            ac.putValue(jSONObject, "plug_sdk", z ? 1 : 0);
            com.kwai.adclient.kscommerciallogger.a XT = com.kwai.adclient.kscommerciallogger.a.XT();
            b bVar = new b();
            com.kwai.adclient.kscommerciallogger.a.b bVar2 = new com.kwai.adclient.kscommerciallogger.a.b() { // from class: com.kwad.sdk.commercial.c.3
                private void O(String str, String str2) {
                    a.this.j(str, str2, false);
                }

                @Override // com.kwai.adclient.kscommerciallogger.a.b
                public final void N(@NonNull String str, @NonNull String str2) {
                    O(str, str2);
                }
            };
            Boolean bool = com.kwad.framework.a.a.oF;
            XT.a(bVar, bVar2, jSONObject, bool.booleanValue(), bool.booleanValue());
            com.kwad.sdk.commercial.g.a.Ir().dA(aVar.GX());
        }
    }

    public static void b(boolean z, com.kwad.sdk.commercial.c.a aVar) {
        String str;
        if (z) {
            str = "ad_sdk_reward_download_error";
        } else {
            str = "ad_sdk_fullscreen_download_error";
        }
        try {
            d(d.Ij().dm(ILoggerReporter.Category.ERROR_LOG).g(1.0d).P(str, "download_type").b(z ? BusinessType.AD_REWARD : BusinessType.AD_FULLSCREEN).A(aVar).a(com.kwai.adclient.kscommerciallogger.model.b.btE));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void b(String str, com.kwad.sdk.commercial.c.a aVar) {
        try {
            d(d.Ij().dm(ILoggerReporter.Category.ERROR_LOG).g(1.0d).P(str, "status").b(BusinessType.OTHER).A(aVar).a(com.kwai.adclient.kscommerciallogger.model.b.btM));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void b(String str, HybridLoadMsg hybridLoadMsg) {
        try {
            d(d.Ij().dm(str).g(ILoggerReporter.Category.ERROR_LOG.equals(str) ? 1.0d : 0.001d).P("union_web_cache_load_event", CommonConstant.ReqAccessTokenParam.STATE_LABEL).b(BusinessType.WEB_CACHE).A(hybridLoadMsg).a(com.kwai.adclient.kscommerciallogger.model.d.btT));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void b(j jVar) {
        try {
            d(d.Ij().dm(ILoggerReporter.Category.APM_LOG).g(1.0E-5d).P("ad_perf_monitor_net_success", "network_monitor").A(jVar).a(com.kwai.adclient.kscommerciallogger.model.d.btT));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    private static boolean a(com.kwad.sdk.commercial.c.b bVar) {
        if (!bz.aD(BuildConfig.VERSION_NAME, bVar.aJz)) {
            return false;
        }
        if (aIL == -1.0f) {
            aIL = new Random().nextFloat();
        }
        if (aIO == -1.0f) {
            aIO = new Random().nextFloat();
        }
        aIN = new Random().nextFloat();
        float nextFloat = new Random().nextFloat();
        aIK = nextFloat;
        if (bVar.aJm != 0) {
            aIJ = aIL;
            aIM = aIN;
        } else {
            aIJ = nextFloat;
            aIM = aIN;
        }
        com.kwad.sdk.core.d.c.d("KCLRefineReport", " 随机数采样率： " + aIK + " 设备随机采样率：" + aIL + " 随机离线转实时采样率： " + aIN + " 设备随机离线转实时采样率： " + aIO + " 当前采用的采样率： " + aIJ + " 采用离线转实时采样率： " + aIM + " 客户端埋点采样率： " + bVar.aJk);
        return ((double) aIJ) > bVar.aJk;
    }

    public static void b(com.kwad.sdk.core.network.i iVar) {
        try {
            d(d.Ij().dm(ILoggerReporter.Category.APM_LOG).g(0.1d).P("ad_perf_monitor_net_error", "network_monitor").A(iVar).a(com.kwai.adclient.kscommerciallogger.model.d.btT));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    private static String a(String str, d dVar) {
        return (!str.equals(ILoggerReporter.Category.APM_LOG) || ((double) aIM) >= dVar.aJd) ? str : ILoggerReporter.Category.ERROR_LOG;
    }

    public static void b(@NonNull com.kwad.sdk.utils.b.a aVar) {
        try {
            d(d.Ij().dm(ILoggerReporter.Category.APM_LOG).g(0.01d).P("ad_union_kv_fail_rate", "kv").A(aVar).a(com.kwai.adclient.kscommerciallogger.model.d.btT));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void a(String str, com.kwai.adclient.kscommerciallogger.model.d dVar, com.kwad.sdk.commercial.c.a aVar) {
        String str2;
        try {
            if (ILoggerReporter.Category.ERROR_LOG.equals(str)) {
                str2 = "ad_sdk_init_error_performance";
            } else {
                str2 = "ad_sdk_init_performance";
            }
            d(d.Ij().dm(str).g(0.001d).P(str2, "init_status").b(BusinessType.AD_SDK_INIT).A(aVar).a(dVar));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void b(String str, com.kwai.adclient.kscommerciallogger.model.d dVar, com.kwad.sdk.commercial.c.a aVar) {
        try {
            d(d.Ij().dm(str).g(0.001d).P("ad_sdk_resource_warmup", "warm_up").b(BusinessType.OTHER).A(aVar).a(dVar));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void a(boolean z, com.kwad.sdk.commercial.c.a aVar, com.kwai.adclient.kscommerciallogger.model.d dVar) {
        String str;
        if (z) {
            str = "ad_sdk_reward_load";
        } else {
            str = "ad_sdk_fullscreen_load";
        }
        try {
            d(d.Ij().dm(ILoggerReporter.Category.APM_LOG).g(0.01d).P(str, "load_status").b(z ? BusinessType.AD_REWARD : BusinessType.AD_FULLSCREEN).A(aVar).a(dVar));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void b(boolean z, com.kwad.sdk.commercial.c.a aVar, com.kwai.adclient.kscommerciallogger.model.d dVar) {
        String str;
        if (z) {
            str = "ad_sdk_innerec_error";
        } else {
            str = "ad_sdk_innerec_performance";
        }
        try {
            d(d.Ij().dm(z ? ILoggerReporter.Category.ERROR_LOG : ILoggerReporter.Category.APM_LOG).g(z ? 1.0d : 0.01d).P(str, "status").b(BusinessType.OTHER).A(aVar).a(dVar));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void a(boolean z, String str, com.kwad.sdk.commercial.c.a aVar) {
        try {
            d(d.Ij().dm(ILoggerReporter.Category.ERROR_LOG).g(1.0d).P(str, "reward_type").b(z ? BusinessType.AD_REWARD : BusinessType.AD_FULLSCREEN).A(aVar).a(com.kwai.adclient.kscommerciallogger.model.b.btK));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void a(String str, HybridLoadMsg hybridLoadMsg) {
        try {
            d(d.Ij().dm(str).g(1.0E-4d).P("union_web_cache_download_event", CommonConstant.ReqAccessTokenParam.STATE_LABEL).b(BusinessType.WEB_CACHE).A(hybridLoadMsg).a(com.kwai.adclient.kscommerciallogger.model.d.btT));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void a(String str, WebViewLoadMsg webViewLoadMsg) {
        try {
            d(d.Ij().dm(str).g(1.0d).P("union_webview_load_event", CommonConstant.ReqAccessTokenParam.STATE_LABEL).A(webViewLoadMsg).a(com.kwai.adclient.kscommerciallogger.model.d.btT));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void a(String str, WebViewCommercialMsg webViewCommercialMsg) {
        try {
            double d = webViewCommercialMsg.rate;
            if (d >= 0.0d) {
                ac.putValue(webViewCommercialMsg.msg, "ratio", d);
            }
            if (TextUtils.isEmpty(webViewCommercialMsg.primaryKey)) {
                webViewCommercialMsg.primaryKey = "web_log";
            }
            d(d.Ij().dm(str).g(webViewCommercialMsg.rate).P(webViewCommercialMsg.eventId, webViewCommercialMsg.primaryKey).b(webViewCommercialMsg.biz).a(webViewCommercialMsg.subBiz).i(webViewCommercialMsg.msg).a(com.kwai.adclient.kscommerciallogger.model.d.btT));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    private static JSONObject a(JSONObject jSONObject, com.kwad.sdk.commercial.c.b bVar) {
        try {
            ac.putValue(jSONObject, "ratio", bVar.aJk);
            double d = bVar.aJk;
            if (d > 0.0d) {
                ac.putValue(jSONObject, "ratio_count", a(1.0d, d, 0));
            }
            ac.putValue(jSONObject, "debug_mode", com.kwad.framework.a.a.oF.booleanValue() ? 1 : 0);
            ac.putValue(jSONObject, "convert_ratio", bVar.aJy);
            double d2 = bVar.aJy;
            if (d2 > 0.0d) {
                ac.putValue(jSONObject, "convert_ratio_count", a(1.0d, d2, 0));
            }
            return jSONObject;
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTrace(e);
            return jSONObject;
        }
    }

    private static double a(double d, double d2, int i) {
        return new BigDecimal(Double.toString(1.0d)).divide(new BigDecimal(Double.toString(d2)), 0, RoundingMode.HALF_UP).doubleValue();
    }
}
