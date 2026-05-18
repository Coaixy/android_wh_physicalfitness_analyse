package com.hihonor.hianalytics.process;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import com.hihonor.hianalytics.hnha.h;
import com.hihonor.hianalytics.hnha.j2;
import com.hihonor.hianalytics.hnha.p2;
import com.hihonor.hianalytics.module.config.HiAnalyticsAutoConfig;
import com.hihonor.hianalytics.module.exposure.ExposureInfo;
import com.hihonor.hianalytics.util.SystemUtils;
import com.hihonor.hianalytics.util.o;
import com.hihonor.hianalytics.util.r;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface HiAnalyticsInstance {

    public static final class Builder {
        private static final String TAG = "HiAnalyticsInstance_Builder";
        private String accountBrandId;
        private String appBrandId;
        private String appid;
        private String handsetManufacturer;
        private String hansetBrandId;
        private final Context mContext;
        private HiAnalyticsConfig operConf = null;
        private HiAnalyticsConfig maintConf = null;
        private HiAnalyticsConfig diffConf = null;
        private HiAnalyticsConfig preInstallConf = null;
        private HiAnalyticsAutoConfig autoConfig = null;

        public Builder(Context context) {
            this.mContext = context;
            SystemUtils.a(context);
        }

        private Builder setAutoConfig(HiAnalyticsAutoConfig hiAnalyticsAutoConfig) {
            this.autoConfig = hiAnalyticsAutoConfig;
            return this;
        }

        private void setParam(d dVar) {
            HiAnalyticsConfig hiAnalyticsConfig = this.operConf;
            dVar.c(hiAnalyticsConfig == null ? null : new HiAnalyticsConfig(hiAnalyticsConfig));
            HiAnalyticsConfig hiAnalyticsConfig2 = this.maintConf;
            dVar.b(hiAnalyticsConfig2 == null ? null : new HiAnalyticsConfig(hiAnalyticsConfig2));
            HiAnalyticsConfig hiAnalyticsConfig3 = this.diffConf;
            dVar.a(hiAnalyticsConfig3 == null ? null : new HiAnalyticsConfig(hiAnalyticsConfig3));
            HiAnalyticsConfig hiAnalyticsConfig4 = this.preInstallConf;
            dVar.d(hiAnalyticsConfig4 != null ? new HiAnalyticsConfig(hiAnalyticsConfig4) : null);
            dVar.b.d(this.appid);
            dVar.b.c(this.appBrandId);
            dVar.b.f(this.hansetBrandId);
            dVar.b.b(this.accountBrandId);
            dVar.b.e(this.handsetManufacturer);
            dVar.b.a(this.autoConfig);
        }

        public HiAnalyticsInstance create(String str) {
            StringBuilder sb;
            String str2;
            long a2 = r.a();
            if (this.mContext == null) {
                sb = new StringBuilder();
                str2 = "create instance context is null with tag=";
            } else if (str == null || !o.a("tag", str, "[a-zA-Z0-9][a-zA-Z0-9_]{0,255}")) {
                sb = new StringBuilder();
                str2 = "create check failed tag=";
            } else if (HiAnalyticsManager.getInitFlag(str)) {
                sb = new StringBuilder();
                str2 = "create already exists tag=";
            } else if (a.c().d(str)) {
                sb = new StringBuilder();
                str2 = "create not allowed here blackTag=";
            } else {
                if (a.c().e() - a.c().f() <= 200) {
                    d dVar = new d(str);
                    setParam(dVar);
                    long a3 = r.a() - a2;
                    d a4 = a.c().a(str, dVar);
                    if (a4 != null) {
                        dVar = a4;
                    }
                    long a5 = r.a();
                    p2.a().a(str);
                    j2.c(TAG, "create spendTime=(" + r.b(r.a() - a2) + "," + r.b(a3) + "," + r.b(r.a() - a5) + "),tag=" + str + ",context=" + this.mContext);
                    return dVar;
                }
                sb = new StringBuilder();
                str2 = "number exceeds the limit withTag=";
            }
            sb.append(str2);
            sb.append(str);
            j2.b(TAG, sb.toString());
            return null;
        }

        public HiAnalyticsInstance refresh(String str) {
            d g = h.g(str);
            if (g == null) {
                j2.a(TAG, "refresh withTag=" + str + " impl not exist");
                return create(str);
            }
            g.refresh(1, this.maintConf);
            g.refresh(0, this.operConf);
            g.refresh(3, this.diffConf);
            g.refresh(2, this.preInstallConf);
            g.b.d(this.appid);
            g.b.c(this.appBrandId);
            g.b.f(this.hansetBrandId);
            g.b.b(this.accountBrandId);
            g.b.e(this.handsetManufacturer);
            b.c(str);
            return g;
        }

        public Builder setAccountBrandId(String str) {
            if (o.b("accountBrandId", str, 256)) {
                j2.a(TAG, "setAccountBrandId accountBrandId=" + str);
            } else {
                j2.g(TAG, "setAccountBrandId overLenAccountBrandId=" + str);
                str = "";
            }
            this.accountBrandId = str;
            return this;
        }

        public Builder setAppBrandId(String str) {
            if (o.b("appBrandId", str, 256)) {
                j2.a(TAG, "setAppBrandId appBrandId=" + str);
            } else {
                j2.g(TAG, "setAppBrandId overLenAppBrandId=" + str);
                str = "";
            }
            this.appBrandId = str;
            return this;
        }

        public Builder setAppId(String str) {
            j2.a(TAG, "setAppid appid=" + SystemUtils.a(str));
            this.appid = o.a("appID", str, "[a-zA-Z0-9_][a-zA-Z0-9. _-]{0,255}", "");
            return this;
        }

        @Deprecated
        public Builder setDiffConf(HiAnalyticsConfig hiAnalyticsConfig) {
            this.diffConf = hiAnalyticsConfig;
            return this;
        }

        public Builder setHandsetManufacturer(String str) {
            if (o.b("handsetManufacturer", str, 256)) {
                j2.a(TAG, "setHandsetManufacturer handsetManufacturer=" + str);
            } else {
                j2.g(TAG, "setHandsetManufacturer overLenHandsetManufacturer=" + str);
                str = "";
            }
            this.handsetManufacturer = str;
            return this;
        }

        public Builder setHansetBrandId(String str) {
            if (o.b("hansetBrandId", str, 256)) {
                j2.a(TAG, "setHansetBrandId hansetBrandId=" + str);
            } else {
                j2.g(TAG, "setHansetBrandId overLenHansetBrandId=" + str);
                str = "";
            }
            this.hansetBrandId = str;
            return this;
        }

        public Builder setMaintConf(HiAnalyticsConfig hiAnalyticsConfig) {
            this.maintConf = hiAnalyticsConfig;
            return this;
        }

        public Builder setOperConf(HiAnalyticsConfig hiAnalyticsConfig) {
            this.operConf = hiAnalyticsConfig;
            return this;
        }

        @Deprecated
        public Builder setPreInstallConf(HiAnalyticsConfig hiAnalyticsConfig) {
            this.preInstallConf = hiAnalyticsConfig;
            return this;
        }
    }

    void addExposureView(@NonNull View view, @NonNull ExposureInfo exposureInfo);

    void clearData();

    boolean hasCachedData(int i);

    void newInstanceUUID();

    void onBackground(long j);

    void onEvent(int i, String str, LinkedHashMap<String, String> linkedHashMap);

    void onEvent(int i, String str, LinkedHashMap<String, String> linkedHashMap, LinkedHashMap<String, String> linkedHashMap2, LinkedHashMap<String, String> linkedHashMap3);

    @Deprecated
    void onEvent(Context context, String str, String str2);

    void onEvent(String str, LinkedHashMap<String, String> linkedHashMap);

    void onEventNew(int i, String str, LinkedHashMap<String, String> linkedHashMap);

    void onForeground(long j);

    void onFragmentPause(@NonNull Object obj);

    void onFragmentResume(@NonNull Object obj);

    void onPause(Context context);

    void onPause(Context context, LinkedHashMap<String, String> linkedHashMap);

    void onPause(String str, LinkedHashMap<String, String> linkedHashMap);

    @Deprecated
    void onReport(int i);

    @Deprecated
    void onReport(Context context, int i);

    @Deprecated
    void onReportNew(int i);

    void onResume(Context context);

    void onResume(Context context, LinkedHashMap<String, String> linkedHashMap);

    void onResume(String str, LinkedHashMap<String, String> linkedHashMap);

    void onStreamEvent(int i, String str, LinkedHashMap<String, String> linkedHashMap);

    void onStreamEvent(int i, String str, LinkedHashMap<String, String> linkedHashMap, LinkedHashMap<String, String> linkedHashMap2, LinkedHashMap<String, String> linkedHashMap3);

    void onViewClick(@NonNull View view, JSONObject jSONObject);

    void refresh(int i, HiAnalyticsConfig hiAnalyticsConfig);

    void removeExposureView(@NonNull View view);

    void removeExposureView(@NonNull View view, String str);

    void setAccountBrandId(String str);

    void setAppBrandId(String str);

    @Deprecated
    void setAppid(String str);

    void setCommonProp(int i, Map<String, String> map);

    void setExposureIdentifier(@NonNull View view, String str);

    void setHandsetManufacturer(String str);

    void setHansetBrandId(String str);

    void setHonorOAID(int i, String str);

    void setOAID(int i, String str);

    void setOAIDTrackingFlag(int i, boolean z);

    void setUpid(int i, String str);
}
