package com.hihonor.hianalytics.process;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import com.hihonor.hianalytics.hnha.c1;
import com.hihonor.hianalytics.hnha.h;
import com.hihonor.hianalytics.hnha.j2;
import com.hihonor.hianalytics.hnha.k1;
import com.hihonor.hianalytics.hnha.n1;
import com.hihonor.hianalytics.hnha.p2;
import com.hihonor.hianalytics.hnha.z0;
import com.hihonor.hianalytics.module.ModuleConstants;
import com.hihonor.hianalytics.module.exposure.ExposureInfo;
import com.hihonor.hianalytics.util.SystemUtils;
import com.hihonor.hianalytics.util.o;
import com.hihonor.hianalytics.util.p;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class d implements HiAnalyticsInstance {

    /* renamed from: a, reason: collision with root package name */
    private final String f5152a;
    public final c1 b;

    public d(String str) {
        this.f5152a = str;
        this.b = new c1(str);
    }

    public void a(HiAnalyticsConfig hiAnalyticsConfig) {
        j2.a("HiAnalyticsInstanceImpl", "setDiffConf haTag=" + this.f5152a + ",diffConf=" + hiAnalyticsConfig);
        this.b.a(hiAnalyticsConfig == null ? null : hiAnalyticsConfig.cfgData);
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    public void addExposureView(@NonNull View view, @NonNull ExposureInfo exposureInfo) {
        com.hihonor.hianalytics.module.a.a(ModuleConstants.SUB_MODULE_AUTO, 201, view, exposureInfo);
    }

    public void b(HiAnalyticsConfig hiAnalyticsConfig) {
        j2.a("HiAnalyticsInstanceImpl", "setMaintConf haTag=" + this.f5152a + ",mainConf=" + hiAnalyticsConfig);
        this.b.b(hiAnalyticsConfig == null ? null : hiAnalyticsConfig.cfgData);
    }

    public void c(HiAnalyticsConfig hiAnalyticsConfig) {
        j2.a("HiAnalyticsInstanceImpl", "setOperConf haTag=" + this.f5152a + ",operConf=" + hiAnalyticsConfig);
        this.b.c(hiAnalyticsConfig == null ? null : hiAnalyticsConfig.cfgData);
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    public void clearData() {
        if (SystemUtils.a()) {
            j2.d("HiAnalyticsInstanceImpl", "clearData haTag=" + this.f5152a);
            b.a(this.f5152a);
            return;
        }
        j2.g("HiAnalyticsInstanceImpl", "clearData haTag=" + this.f5152a + " with userUnLock");
    }

    public void d(HiAnalyticsConfig hiAnalyticsConfig) {
        j2.a("HiAnalyticsInstanceImpl", "setPreInstallConf haTag=" + this.f5152a + ",preInstallConf=" + hiAnalyticsConfig);
        this.b.d(hiAnalyticsConfig == null ? null : hiAnalyticsConfig.cfgData);
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    public boolean hasCachedData(int i) {
        return p2.c().a(this.f5152a, i);
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    public void newInstanceUUID() {
        boolean g;
        int i;
        StringBuilder sb;
        String str;
        String a2 = p.a("global_v2", this.f5152a, "");
        if (TextUtils.isEmpty(a2)) {
            a2 = UUID.randomUUID().toString().replace("-", "");
            p.b("global_v2", this.f5152a, a2);
            g = this.b.g(a2);
            i = g ? 5 : 4;
            sb = new StringBuilder();
            sb.append("newInstanceUUID haTag==");
            sb.append(this.f5152a);
            sb.append(",isChange=");
            sb.append(g);
            str = ",newInstanceUUID=";
        } else {
            g = this.b.g(a2);
            i = g ? 5 : 4;
            sb = new StringBuilder();
            sb.append("newInstanceUUID haTag==");
            sb.append(this.f5152a);
            sb.append(",isChange=");
            sb.append(g);
            str = ",instanceUUID=";
        }
        sb.append(str);
        sb.append(SystemUtils.a(a2));
        j2.a(i, "HiAnalyticsInstanceImpl", sb.toString());
        if (g) {
            b.c(this.f5152a);
        }
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    public void onBackground(long j) {
        StringBuilder sb;
        String str;
        z0 i = this.b.i();
        if (i == null) {
            sb = new StringBuilder();
            sb.append("onBackground haTag=");
            sb.append(this.f5152a);
            str = " with No operConf";
        } else {
            if (i.r()) {
                j2.c("HiAnalyticsInstanceImpl", "onBackground haTag=" + this.f5152a + ",time=" + j);
                k1.a().a(this.f5152a, j);
                return;
            }
            sb = new StringBuilder();
            sb.append("onBackground haTag=");
            sb.append(this.f5152a);
            str = " with sessionSwitch not open";
        }
        sb.append(str);
        j2.g("HiAnalyticsInstanceImpl", sb.toString());
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    public void onEvent(int i, String str, LinkedHashMap<String, String> linkedHashMap) {
        p2.c().a(this.f5152a, i, str, linkedHashMap);
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    public void onEventNew(int i, String str, LinkedHashMap<String, String> linkedHashMap) {
        p2.c().a(this.f5152a, i, str, linkedHashMap);
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    public void onForeground(long j) {
        StringBuilder sb;
        String str;
        z0 i = this.b.i();
        if (i == null) {
            sb = new StringBuilder();
            sb.append("onForeground haTag=");
            sb.append(this.f5152a);
            str = " with No operConf";
        } else {
            if (i.r()) {
                j2.c("HiAnalyticsInstanceImpl", "onForeground haTag=" + this.f5152a + ",time=" + j);
                k1.a().b(this.f5152a, j);
                return;
            }
            sb = new StringBuilder();
            sb.append("onForeground haTag=");
            sb.append(this.f5152a);
            str = " with sessionSwitch not open";
        }
        sb.append(str);
        j2.g("HiAnalyticsInstanceImpl", sb.toString());
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    public void onFragmentPause(@NonNull Object obj) {
        com.hihonor.hianalytics.module.a.a(ModuleConstants.SUB_MODULE_AUTO, 2, obj);
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    public void onFragmentResume(@NonNull Object obj) {
        com.hihonor.hianalytics.module.a.a(ModuleConstants.SUB_MODULE_AUTO, 3, obj);
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    public void onPause(Context context) {
        if (!SystemUtils.a()) {
            j2.g("HiAnalyticsInstanceImpl", "onPause haTag=" + this.f5152a + " with userUnLock");
            return;
        }
        if (context == null) {
            j2.g("HiAnalyticsInstanceImpl", "onPause haTag=" + this.f5152a + " with null context");
            return;
        }
        if (a(0)) {
            j2.a("HiAnalyticsInstanceImpl", "onPause haTag=" + this.f5152a);
            n1.a().a(this.f5152a, context);
            return;
        }
        j2.g("HiAnalyticsInstanceImpl", "onPause haTag=" + this.f5152a + " with illegalOperUrl");
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    public void onReport(int i) {
        j2.a("HiAnalyticsInstanceImpl", "onReport haTag=" + this.f5152a + ",type=" + i);
        p2.c().a(this.f5152a, i, 2);
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    public void onReportNew(int i) {
        j2.a("HiAnalyticsInstanceImpl", "onReportNew haTag=" + this.f5152a + ",type=" + i);
        p2.c().a(this.f5152a, i, 2);
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    public void onResume(Context context) {
        if (!SystemUtils.a()) {
            j2.g("HiAnalyticsInstanceImpl", "onResume haTag=" + this.f5152a + " with userUnLock");
            return;
        }
        if (context == null) {
            j2.g("HiAnalyticsInstanceImpl", "onResume haTag=" + this.f5152a + " with null context");
            return;
        }
        if (a(0)) {
            j2.c("HiAnalyticsInstanceImpl", "onResume haTag=" + this.f5152a);
            n1.a().b(this.f5152a, context);
            return;
        }
        j2.g("HiAnalyticsInstanceImpl", "onResume haTag=" + this.f5152a + " with illegalOperUrl");
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    public void onStreamEvent(int i, String str, LinkedHashMap<String, String> linkedHashMap) {
        p2.c().b(this.f5152a, i, str, linkedHashMap);
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    public void onViewClick(@NonNull View view, JSONObject jSONObject) {
        com.hihonor.hianalytics.module.a.a(ModuleConstants.SUB_MODULE_AUTO, 101, view, jSONObject);
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    public void refresh(int i, HiAnalyticsConfig hiAnalyticsConfig) {
        HiAnalyticsConfig hiAnalyticsConfig2;
        if (hiAnalyticsConfig == null) {
            j2.g("HiAnalyticsInstanceImpl", "refresh haTag=" + this.f5152a + ",type=" + i + " with config null");
            hiAnalyticsConfig2 = null;
        } else {
            j2.a("HiAnalyticsInstanceImpl", "refresh haTag=" + this.f5152a + ",type=" + i + ",config=" + hiAnalyticsConfig);
            hiAnalyticsConfig2 = new HiAnalyticsConfig(hiAnalyticsConfig);
        }
        if (i == 0) {
            c(hiAnalyticsConfig2);
            k1.a().b(this.f5152a);
        } else if (i == 1) {
            b(hiAnalyticsConfig2);
        } else if (i == 2) {
            d(hiAnalyticsConfig2);
        } else if (i != 3) {
            j2.a("HiAnalyticsInstanceImpl", "refresh haTag=" + this.f5152a + ",illegalType=" + i);
        } else {
            a(hiAnalyticsConfig2);
        }
        b.a(this.f5152a, i);
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    public void removeExposureView(@NonNull View view) {
        com.hihonor.hianalytics.module.a.a(ModuleConstants.SUB_MODULE_AUTO, 202, view);
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    public void setAccountBrandId(String str) {
        if (o.b("accountBrandId", str, 256)) {
            j2.a("HiAnalyticsInstanceImpl", "setAccountBrandId haTag=" + this.f5152a + ",accountBrandId=" + str);
        } else {
            j2.g("HiAnalyticsInstanceImpl", "setAccountBrandId haTag=" + this.f5152a + ",overLenAccountBrandId=" + str);
            str = "";
        }
        h.l(this.f5152a, str);
        b.c(this.f5152a);
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    public void setAppBrandId(String str) {
        if (o.b("appBrandId", str, 256)) {
            j2.a("HiAnalyticsInstanceImpl", "setAppBrandId haTag=" + this.f5152a + ",appBrandId=" + str);
        } else {
            j2.g("HiAnalyticsInstanceImpl", "setAppBrandId haTag=" + this.f5152a + ",overLenAppBrandId=" + str);
            str = "";
        }
        h.m(this.f5152a, str);
        b.c(this.f5152a);
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    public void setAppid(String str) {
        j2.a("HiAnalyticsInstanceImpl", "setAppid haTag=" + this.f5152a + ",appid=" + str);
        h.n(this.f5152a, o.a("appID", str, "[a-zA-Z0-9_][a-zA-Z0-9. _-]{0,255}", ""));
        b.c(this.f5152a);
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    public void setCommonProp(int i, Map<String, String> map) {
        if (!o.c(map)) {
            j2.e("HiAnalyticsInstanceImpl", "setCommonProp haTag=" + this.f5152a + ",type=" + i + " with illegalMapValue");
            return;
        }
        JSONObject jSONObject = new JSONObject(map);
        z0 a2 = this.b.a(i);
        if (a2 == null) {
            j2.e("HiAnalyticsInstanceImpl", "setCommonProp haTag=" + this.f5152a + ",type=" + i + " with cfgData null");
            return;
        }
        j2.d("HiAnalyticsInstanceImpl", "setCommonProp haTag=" + this.f5152a + ",type=" + i);
        a2.f(String.valueOf(jSONObject));
        b.a(this.f5152a, i);
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    public void setExposureIdentifier(@NonNull View view, String str) {
        com.hihonor.hianalytics.module.a.a(ModuleConstants.SUB_MODULE_AUTO, 203, view, str);
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    public void setHandsetManufacturer(String str) {
        if (o.b("handsetManufacturer", str, 256)) {
            j2.a("HiAnalyticsInstanceImpl", "setHandsetManufacturer haTag=" + this.f5152a + ",handsetManufacturer=" + str);
        } else {
            j2.g("HiAnalyticsInstanceImpl", "setHandsetManufacturer haTag=" + this.f5152a + ",overLenHandsetManufacturer=" + str);
            str = "";
        }
        h.o(this.f5152a, str);
        b.c(this.f5152a);
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    public void setHansetBrandId(String str) {
        if (o.b("hansetBrandId", str, 256)) {
            j2.a("HiAnalyticsInstanceImpl", "setHansetBrandId haTag=" + this.f5152a + ",hansetBrandId=" + str);
        } else {
            j2.g("HiAnalyticsInstanceImpl", "setHansetBrandId haTag=" + this.f5152a + ",overLenHansetBrandId=" + str);
            str = "";
        }
        h.p(this.f5152a, str);
        b.c(this.f5152a);
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    public void setHonorOAID(int i, String str) {
        boolean d;
        z0 a2 = this.b.a(i);
        if (a2 == null) {
            j2.g("HiAnalyticsInstanceImpl", "setHonorOAID haTag=" + this.f5152a + ",type=" + i + ",oaid=" + SystemUtils.a(str) + " with config null");
            return;
        }
        if (o.b(com.hihonor.adsdk.base.g.j.e.a.hnadsw, str, 4096)) {
            d = a2.d(str);
            j2.a(d ? 5 : 4, "HiAnalyticsInstanceImpl", "setHonorOAID haTag=" + this.f5152a + ",type=" + i + ",isChange=" + d + ",oaid=" + SystemUtils.a(str));
        } else {
            d = a2.d("");
            j2.g("HiAnalyticsInstanceImpl", "setHonorOAID haTag=" + this.f5152a + ",type=" + i + ",isChange=" + d + ",overLenOaid=" + SystemUtils.a(str));
        }
        if (d) {
            b.a(this.f5152a, i);
        }
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    public void setOAID(int i, String str) {
        boolean g;
        z0 a2 = this.b.a(i);
        if (a2 == null) {
            j2.g("HiAnalyticsInstanceImpl", "setOAID haTag=" + this.f5152a + ",type=" + i + ",oaid=" + SystemUtils.a(str) + " with config null");
            return;
        }
        if (o.b(com.hihonor.adsdk.base.g.j.e.a.hnadsw, str, 4096)) {
            g = a2.g(str);
            j2.a(g ? 5 : 4, "HiAnalyticsInstanceImpl", "setOAID haTag=" + this.f5152a + ",type=" + i + ",isChange=" + g + ",oaid=" + SystemUtils.a(str));
        } else {
            g = a2.g("");
            j2.g("HiAnalyticsInstanceImpl", "setOAID haTag=" + this.f5152a + ",type=" + i + ",isChange=" + g + ",overLenOaid=" + SystemUtils.a(str));
        }
        if (g) {
            b.a(this.f5152a, i);
        }
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    public void setOAIDTrackingFlag(int i, boolean z) {
        z0 a2 = this.b.a(i);
        if (a2 == null) {
            j2.g("HiAnalyticsInstanceImpl", "setOAIDTrackingFlag haTag=" + this.f5152a + ",type=" + i + ",isOAIDTracking=" + z + " with config null");
            return;
        }
        boolean i2 = a2.i(z ? "true" : "false");
        j2.a(i2 ? 5 : 4, "HiAnalyticsInstanceImpl", "setOAIDTrackingFlag haTag=" + this.f5152a + ",type=" + i + ",isChange=" + i2 + ",isOAIDTracking=" + z);
        if (i2) {
            b.a(this.f5152a, i);
        }
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    public void setUpid(int i, String str) {
        boolean h;
        z0 a2 = this.b.a(i);
        if (a2 == null) {
            j2.g("HiAnalyticsInstanceImpl", "setUpid haTag=" + this.f5152a + ",type=" + i + ",upid=" + SystemUtils.a(str) + " with config null");
            return;
        }
        if (o.b("upid", str, 4096)) {
            h = a2.h(str);
            j2.a(h ? 5 : 4, "HiAnalyticsInstanceImpl", "setUpid haTag=" + this.f5152a + ",type=" + i + ",isChange=" + h + ",upid=" + SystemUtils.a(str));
        } else {
            h = a2.h("");
            j2.g("HiAnalyticsInstanceImpl", "setUpid haTag=" + this.f5152a + ",type=" + i + ",isChange=" + h + ",overLenUpid=" + SystemUtils.a(str));
        }
        if (h) {
            b.a(this.f5152a, i);
        }
    }

    private boolean a(int i) {
        return o.a(this.f5152a, i, this.b.a(i)) == 0;
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    public void onEvent(int i, String str, LinkedHashMap<String, String> linkedHashMap, LinkedHashMap<String, String> linkedHashMap2, LinkedHashMap<String, String> linkedHashMap3) {
        p2.c().a(this.f5152a, i, str, linkedHashMap, linkedHashMap2, linkedHashMap3);
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    public void onPause(Context context, LinkedHashMap<String, String> linkedHashMap) {
        if (!SystemUtils.a()) {
            j2.g("HiAnalyticsInstanceImpl", "onPause2 haTag=" + this.f5152a + " with userUnLock");
            return;
        }
        if (context == null) {
            j2.g("HiAnalyticsInstanceImpl", "onPause2 haTag=" + this.f5152a + " with null context");
            return;
        }
        if (!a(0)) {
            j2.g("HiAnalyticsInstanceImpl", "onPause2 haTag=" + this.f5152a + " with illegalOperUrl");
            return;
        }
        if (o.c(linkedHashMap)) {
            j2.c("HiAnalyticsInstanceImpl", "onPause2 haTag=" + this.f5152a);
        } else {
            j2.g("HiAnalyticsInstanceImpl", "onPause2 haTag=" + this.f5152a + " with illegalMapValue");
            linkedHashMap = null;
        }
        n1.a().a(this.f5152a, context, linkedHashMap);
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    @Deprecated
    public void onReport(Context context, int i) {
        j2.a("HiAnalyticsInstanceImpl", "onReport2 haTag=" + this.f5152a + ",type=" + i);
        p2.c().a(this.f5152a, i, 2);
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    public void onResume(Context context, LinkedHashMap<String, String> linkedHashMap) {
        if (!SystemUtils.a()) {
            j2.g("HiAnalyticsInstanceImpl", "onResume2 haTag=" + this.f5152a + " with userUnLock");
            return;
        }
        if (context == null) {
            j2.g("HiAnalyticsInstanceImpl", "onResume2 haTag=" + this.f5152a + " with null context");
            return;
        }
        if (!a(0)) {
            j2.g("HiAnalyticsInstanceImpl", "onResume2 haTag=" + this.f5152a + " with illegalOperUrl");
            return;
        }
        if (o.c(linkedHashMap)) {
            j2.c("HiAnalyticsInstanceImpl", "onResume2 haTag=" + this.f5152a);
        } else {
            j2.g("HiAnalyticsInstanceImpl", "onResume2 haTag=" + this.f5152a + " with illegalMapValue");
            linkedHashMap = null;
        }
        n1.a().b(this.f5152a, context, linkedHashMap);
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    public void onStreamEvent(int i, String str, LinkedHashMap<String, String> linkedHashMap, LinkedHashMap<String, String> linkedHashMap2, LinkedHashMap<String, String> linkedHashMap3) {
        p2.c().b(this.f5152a, i, str, linkedHashMap, linkedHashMap2, linkedHashMap3);
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    public void removeExposureView(@NonNull View view, String str) {
        com.hihonor.hianalytics.module.a.a(ModuleConstants.SUB_MODULE_AUTO, 202, view, str);
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    @Deprecated
    public void onEvent(Context context, String str, String str2) {
        p2.c().a(this.f5152a, str, str2);
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    public void onPause(String str, LinkedHashMap<String, String> linkedHashMap) {
        if (!SystemUtils.a()) {
            j2.g("HiAnalyticsInstanceImpl", "onPause3 haTag=" + this.f5152a + ",viewName=" + str + " with userUnLock");
            return;
        }
        if (!a(0)) {
            j2.g("HiAnalyticsInstanceImpl", "onPause3 haTag=" + this.f5152a + ",viewName=" + str + " with illegalOperUrl");
            return;
        }
        if (TextUtils.isEmpty(str) || !o.a("viewName", str, "[a-zA-Z_][a-zA-Z0-9. _-]{0,255}")) {
            j2.g("HiAnalyticsInstanceImpl", "onPause3 haTag=" + this.f5152a + ",illegalViewName=" + str);
            return;
        }
        if (o.c(linkedHashMap)) {
            j2.c("HiAnalyticsInstanceImpl", "onPause3 haTag=" + this.f5152a + ",viewName=" + str);
        } else {
            j2.g("HiAnalyticsInstanceImpl", "onPause3 haTag=" + this.f5152a + ",viewName=" + str + " with illegalMapValue");
            linkedHashMap = null;
        }
        n1.a().a(this.f5152a, str, linkedHashMap);
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    public void onResume(String str, LinkedHashMap<String, String> linkedHashMap) {
        if (!SystemUtils.a()) {
            j2.g("HiAnalyticsInstanceImpl", "onResume3 haTag=" + this.f5152a + ",viewName=" + str + " with userUnLock");
            return;
        }
        if (!a(0)) {
            j2.g("HiAnalyticsInstanceImpl", "onResume3 haTag=" + this.f5152a + ",viewName=" + str + " with illegalOperUrl");
            return;
        }
        if (TextUtils.isEmpty(str) || !o.a("viewName", str, "[a-zA-Z_][a-zA-Z0-9. _-]{0,255}")) {
            j2.g("HiAnalyticsInstanceImpl", "onResume3 haTag=" + this.f5152a + ",illegalViewName=" + str);
            return;
        }
        if (o.c(linkedHashMap)) {
            j2.c("HiAnalyticsInstanceImpl", "onResume3 haTag=" + this.f5152a + ",viewName=" + str);
        } else {
            j2.g("HiAnalyticsInstanceImpl", "onResume3 haTag=" + this.f5152a + ",viewName=" + str + " with illegalMapValue");
            linkedHashMap = null;
        }
        n1.a().b(this.f5152a, str, linkedHashMap);
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstance
    public void onEvent(String str, LinkedHashMap<String, String> linkedHashMap) {
        p2.c().a(this.f5152a, 0, str, linkedHashMap);
    }
}
