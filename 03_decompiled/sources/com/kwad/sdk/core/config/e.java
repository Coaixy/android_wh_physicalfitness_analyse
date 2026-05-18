package com.kwad.sdk.core.config;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.ksad.annotation.invoker.ForInvoker;
import com.kwad.sdk.components.DevelopMangerComponents;
import com.kwad.sdk.core.config.item.f;
import com.kwad.sdk.core.config.item.g;
import com.kwad.sdk.core.config.item.l;
import com.kwad.sdk.core.config.item.p;
import com.kwad.sdk.core.config.item.s;
import com.kwad.sdk.core.response.model.SdkConfigData;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.ai;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.br;
import com.kwad.sdk.utils.i;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e {
    private static volatile SdkConfigData aQi;
    private static final AtomicBoolean aQh = new AtomicBoolean(false);
    private static final Object mLock = new Object();

    public static boolean Du() {
        return c.aOE.getValue().booleanValue();
    }

    public static boolean FE() {
        return c.aNp.getValue().intValue() == 1;
    }

    public static boolean FG() {
        return c.aNq.getValue().intValue() == 1;
    }

    public static boolean FH() {
        return c.aNo.getValue().intValue() == 1;
    }

    public static String FI() {
        return c.aNC.getImei();
    }

    public static String FJ() {
        return c.aNC.getOaid();
    }

    public static List<String> FK() {
        return c.aMV.getValue();
    }

    public static boolean FL() {
        return c.aNO.getValue().intValue() == 1;
    }

    public static boolean FM() {
        return c.aNP.getValue().booleanValue();
    }

    public static boolean FN() {
        return c.aNR.getValue().intValue() == 1;
    }

    public static boolean FP() {
        return c.aOo.getValue().booleanValue();
    }

    public static boolean FQ() {
        return c.aOp.getValue().booleanValue();
    }

    public static int FR() {
        if (aQi != null) {
            return aQi.goodIdcThresholdMs;
        }
        return 200;
    }

    public static int FS() {
        return c.aOr.getValue().intValue();
    }

    public static double FT() {
        return c.aNZ.getValue().floatValue();
    }

    public static boolean FU() {
        return c.aOM.getValue().booleanValue();
    }

    public static boolean FY() {
        return c.aPc.getValue().booleanValue();
    }

    @Deprecated
    public static int FZ() {
        return c.aMK.getValue().intValue();
    }

    public static int Fq() {
        return c.aMn.getValue().intValue();
    }

    public static boolean Fr() {
        return false;
    }

    public static boolean Fs() {
        com.kwad.sdk.components.d.f(DevelopMangerComponents.class);
        return c.aMs.getValue().intValue() == 1;
    }

    public static boolean Ga() {
        return c.aPg.Lb();
    }

    public static boolean Gh() {
        return c.aPz.getValue().booleanValue();
    }

    public static int Gi() {
        return c.aPA.getValue().intValue();
    }

    public static boolean Gj() {
        int intValue = c.aPB.getValue().intValue();
        return intValue == 2 || intValue == 3;
    }

    public static int Gk() {
        return c.aPU.getValue().intValue();
    }

    public static int Gl() {
        return c.aPW.getValue().intValue();
    }

    public static boolean Gr() {
        return c.aPr.Lb();
    }

    public static int JA() {
        return c.aNh.getValue().intValue();
    }

    public static int JB() {
        return c.aNi.getValue().intValue();
    }

    public static long JC() {
        return c.aNj.getValue().intValue() * 60000;
    }

    public static boolean JD() {
        return c.aNs.getValue().intValue() == 1;
    }

    public static boolean JE() {
        return c.aNt.getValue().intValue() == 1;
    }

    public static int JF() {
        return c.aNA.getValue().intValue();
    }

    public static boolean JG() {
        return c.aNB.getValue().booleanValue();
    }

    public static boolean JH() {
        return com.kwad.sdk.core.h.a.Oo();
    }

    public static boolean JI() {
        return a(c.aNH);
    }

    public static boolean JJ() {
        return !c.aNI.getValue().booleanValue();
    }

    public static boolean JK() {
        return a(c.aNG);
    }

    public static boolean JL() {
        return c.aNK.getValue().intValue() == 1;
    }

    public static int JM() {
        return c.aNL.getValue().intValue();
    }

    @NonNull
    public static SdkConfigData JN() {
        if (aQi != null) {
            return aQi;
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            com.kwad.sdk.core.d.c.d("SdkConfigManager", "getSdkConfigData is ui thread");
            aQi = JO();
        } else {
            synchronized (mLock) {
                try {
                    if (aQi == null) {
                        return JO();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return aQi;
    }

    private static SdkConfigData JO() {
        aQi = new SdkConfigData();
        String dv = ai.dv(ServiceProvider.TU());
        if (TextUtils.isEmpty(dv)) {
            com.kwad.sdk.core.d.c.d("SdkConfigManager", "configCache is empty");
        } else {
            try {
                aQi.parseJson(new JSONObject(dv));
            } catch (Exception e) {
                com.kwad.sdk.core.d.c.printStackTrace(e);
            }
        }
        return aQi;
    }

    public static boolean JP() {
        return c.aMH.getValue().intValue() == 1;
    }

    public static boolean JQ() {
        return c.aMI.getValue().intValue() == 1;
    }

    public static boolean JR() {
        return c.aML.getValue().booleanValue();
    }

    public static boolean JS() {
        return c.aOn.getValue().intValue() == 1;
    }

    public static int JT() {
        return c.aMJ.getValue().intValue();
    }

    public static int JU() {
        return c.aNT.getValue().intValue();
    }

    public static int JV() {
        return c.aNS.getValue().intValue();
    }

    public static boolean JW() {
        return c.aNU.getValue().intValue() == 1;
    }

    public static boolean JX() {
        return c.aNV.getValue().booleanValue();
    }

    public static float JY() {
        float floatValue = c.aNW.getValue().floatValue();
        if (floatValue <= 0.0f || floatValue > 1.0f) {
            return 0.3f;
        }
        return floatValue;
    }

    public static float JZ() {
        return c.aNY.getValue().floatValue();
    }

    public static boolean Jf() {
        return c.aMx.getValue().intValue() == 1;
    }

    public static int Jg() {
        return c.aMy.getValue().intValue();
    }

    public static int Jh() {
        return c.aMz.getValue().intValue();
    }

    public static boolean Ji() {
        return c.aMB.getValue().intValue() > 0;
    }

    public static boolean Jj() {
        return c.aMz.getValue().intValue() == 2;
    }

    public static int Jk() {
        return c.aMA.getValue().intValue();
    }

    public static boolean Jl() {
        return c.aMF.getValue().intValue() > 0;
    }

    public static boolean Jm() {
        return c.aMG.getValue().intValue() == 1;
    }

    public static int Jn() {
        return c.aMF.getValue().intValue();
    }

    @ForInvoker(methodId = "initConfigList")
    private static void Jo() {
        com.kwad.components.ad.e.a.init();
        com.kwad.components.ad.feed.a.a.init();
        com.kwad.components.ad.fullscreen.a.a.init();
        com.kwad.components.ad.interstitial.b.a.init();
        com.kwad.components.ad.reward.a.a.init();
        com.kwad.components.ad.splashscreen.b.a.init();
    }

    public static List<String> Jp() {
        return c.aMX.getValue();
    }

    @NonNull
    public static List<String> Jq() {
        return c.aMW.getValue();
    }

    public static int Jr() {
        return c.aOy.getValue().intValue();
    }

    public static int Js() {
        return c.aOz.getValue().intValue();
    }

    public static String Jt() {
        return c.aMR.getValue();
    }

    public static String Ju() {
        return c.aMS.getValue();
    }

    public static boolean Jv() {
        return c.aMt.getValue().intValue() == 1;
    }

    public static int Jw() {
        return c.aMu.getValue().intValue();
    }

    public static boolean Jx() {
        return c.aMv.getValue().intValue() == 1;
    }

    public static int Jy() {
        return c.aMw.getValue().intValue();
    }

    public static int Jz() {
        return c.aNg.getValue().intValue();
    }

    public static int KA() {
        return c.aPw.getValue().intValue();
    }

    public static long KB() {
        return c.aMD.getValue().longValue();
    }

    public static long KC() {
        return c.aME.getValue().longValue();
    }

    public static boolean KD() {
        return c.aMl.getValue().booleanValue();
    }

    public static Long KE() {
        return c.aMm.getValue();
    }

    public static boolean KF() {
        int intValue = c.aPB.getValue().intValue();
        return intValue == 1 || intValue == 3;
    }

    public static long KG() {
        return c.aPC.getValue().longValue();
    }

    public static String KH() {
        return c.aPF.getValue();
    }

    public static String KI() {
        return c.aPQ.getValue();
    }

    public static String KJ() {
        return c.aPR.getValue();
    }

    public static boolean KK() {
        return c.aPS.Lb();
    }

    public static String KL() {
        return c.aPV.getValue();
    }

    public static String KM() {
        return c.aPK.getValue();
    }

    public static String KN() {
        return c.aPL.getValue();
    }

    public static boolean KO() {
        return c.aPJ.getValue().booleanValue();
    }

    public static String KP() {
        return c.aPM.getValue();
    }

    public static int KQ() {
        return c.aPX.getValue().intValue();
    }

    public static String KR() {
        return c.aPY.getValue();
    }

    public static String KS() {
        return c.aPZ.getValue();
    }

    public static List<String> KT() {
        return c.aQa.getValue();
    }

    public static String KU() {
        return c.aQb.getValue();
    }

    public static Set<String> KV() {
        HashSet hashSet = new HashSet();
        hashSet.add("android.widget.View");
        hashSet.add("android.webkit.View");
        hashSet.add("android.app.View");
        return hashSet;
    }

    public static float Ka() {
        return c.aNX.getValue().floatValue();
    }

    public static boolean Kb() {
        return c.aOa.getValue().booleanValue();
    }

    public static boolean Kc() {
        return c.aOe.getValue().booleanValue();
    }

    public static boolean Kd() {
        return c.aOf.getValue().intValue() > 0;
    }

    public static boolean Ke() {
        return c.aOm.getValue().intValue() == 1;
    }

    public static long Kf() {
        return c.aOk.getValue().longValue();
    }

    public static boolean Kg() {
        return c.aOq.Lb();
    }

    public static com.kwad.sdk.core.network.idc.a.b Kh() {
        return c.aOs.getValue();
    }

    public static int Ki() {
        return c.aOt.getValue().intValue();
    }

    public static long Kj() {
        return c.aOu.getValue().longValue();
    }

    public static int Kk() {
        return c.aOv.getValue().intValue();
    }

    public static boolean Kl() {
        return c.aOw.getValue().floatValue() == 1.0f;
    }

    public static boolean Km() {
        return c.aOx.Lb();
    }

    public static boolean Kn() {
        return c.aOA.Lb();
    }

    public static String Ko() {
        return c.aOB.getValue();
    }

    public static String Kp() {
        return c.aOC.getValue();
    }

    public static String Kq() {
        return c.aOD.getValue();
    }

    public static boolean Kr() {
        return c.aOF.getValue().booleanValue();
    }

    public static int Ks() {
        return c.aOG.getValue().intValue();
    }

    public static int Kt() {
        return c.aOI.getValue().intValue();
    }

    public static boolean Ku() {
        return c.aOO.getValue().booleanValue();
    }

    public static int Kv() {
        return c.aOP.getValue().intValue();
    }

    public static boolean Kw() {
        return c.aPo.Lb();
    }

    public static boolean Kx() {
        return c.aPq.Lb();
    }

    public static boolean Ky() {
        return c.aPv.getValue().booleanValue();
    }

    public static int Kz() {
        return c.aPx.getValue().intValue();
    }

    public static String Q(String str, String str2) {
        if (br.isNullString(str)) {
            return str2;
        }
        JSONObject abConfig = JN().getAbConfig();
        if (abConfig != null && abConfig.has(str)) {
            return abConfig.optString(str);
        }
        JSONObject appConfig = JN().getAppConfig();
        if (appConfig != null && appConfig.has(str)) {
            return appConfig.optString(str);
        }
        JSONObject adxConfig = JN().getAdxConfig();
        return (adxConfig == null || !adxConfig.has(str)) ? str2 : adxConfig.optString(str);
    }

    public static JSONObject a(f fVar) {
        JSONObject jSONObject = (JSONObject) b(fVar);
        return jSONObject != null ? jSONObject : fVar.KW();
    }

    public static boolean al(long j) {
        return (j & c.aMM.getValue().longValue()) != 0;
    }

    public static <T> T b(@NonNull com.kwad.sdk.core.config.item.b<T> bVar) {
        if (!isLoaded()) {
            final Context TU = ServiceProvider.TU();
            b.a(TU, bVar);
            i.execute(new bi() { // from class: com.kwad.sdk.core.config.e.1
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    e.bM(TU);
                }
            });
        }
        T value = bVar.getValue();
        return value != null ? value : bVar.KW();
    }

    @WorkerThread
    public static synchronized void bM(Context context) {
        synchronized (e.class) {
            AtomicBoolean atomicBoolean = aQh;
            if (atomicBoolean.get()) {
                return;
            }
            com.kwad.sdk.core.d.c.d("SdkConfigManager", "loadCache");
            c.init();
            Jo();
            b.bL(context);
            JN();
            atomicBoolean.set(true);
        }
    }

    public static int cO(String str) {
        return c.aPu.ei(str);
    }

    public static int cP(String str) {
        Integer value = c.aNd.getValue(str);
        if (value != null) {
            return value.intValue();
        }
        return 0;
    }

    public static boolean enableInflaterOptimize() {
        return c.aQc.getValue().booleanValue();
    }

    public static boolean f(String str, boolean z) {
        if (br.isNullString(str)) {
            return z;
        }
        JSONObject abConfig = JN().getAbConfig();
        if (abConfig != null && abConfig.has(str)) {
            return abConfig.optBoolean(str);
        }
        JSONObject appConfig = JN().getAppConfig();
        if (appConfig != null && appConfig.has(str)) {
            return appConfig.optBoolean(str);
        }
        JSONObject adxConfig = JN().getAdxConfig();
        return (adxConfig == null || !adxConfig.has(str)) ? z : adxConfig.optBoolean(str);
    }

    public static String getLogObiwanData() {
        return c.aOj.getValue();
    }

    public static int getTKErrorDetailCount() {
        return c.aPp.getValue().intValue();
    }

    @NonNull
    public static List<String> getTKPreloadMemCacheTemplates() {
        return c.aPl.getValue();
    }

    public static String getUserAgent() {
        return c.aNQ.getValue();
    }

    public static boolean hJ() {
        return c.aOd.getValue().booleanValue();
    }

    public static boolean isLoaded() {
        return aQh.get();
    }

    public static JSONObject a(com.kwad.sdk.core.config.item.e eVar) {
        JSONObject jSONObject = (JSONObject) b(eVar);
        return jSONObject != null ? jSONObject : eVar.KW();
    }

    public static int a(l lVar) {
        Integer num = (Integer) b((com.kwad.sdk.core.config.item.b) lVar);
        if (num == null) {
            num = lVar.KW();
        }
        return num.intValue();
    }

    public static boolean b(l lVar) {
        Integer num = (Integer) b((com.kwad.sdk.core.config.item.b) lVar);
        return num != null ? num.intValue() > 0 : lVar.KW().intValue() > 0;
    }

    public static long a(p pVar) {
        Long l = (Long) b(pVar);
        if (l == null) {
            l = pVar.KW();
        }
        return l.longValue();
    }

    public static double a(g gVar) {
        Double d = (Double) b(gVar);
        if (d == null) {
            d = gVar.KW();
        }
        return d.doubleValue();
    }

    public static void f(@NonNull SdkConfigData sdkConfigData) {
        synchronized (mLock) {
            aQi = sdkConfigData;
        }
    }

    public static boolean a(com.kwad.sdk.core.config.item.d dVar) {
        Boolean bool = (Boolean) b(dVar);
        if (bool == null) {
            bool = dVar.KW();
        }
        return bool.booleanValue();
    }

    public static String a(s sVar) {
        String str = (String) b(sVar);
        return str != null ? str : sVar.KW();
    }
}
