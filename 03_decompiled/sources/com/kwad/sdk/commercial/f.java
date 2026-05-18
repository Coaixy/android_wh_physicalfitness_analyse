package com.kwad.sdk.commercial;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.openalliance.ad.constant.x;
import com.kwad.components.offline.api.BuildConfig;
import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.ac;
import com.kwad.sdk.utils.bz;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class f extends com.kwad.sdk.core.response.a.a {
    public String aJh;
    public String aJi;
    public JSONObject aJj;
    public double aJk;
    public String maxVersion;
    public String minVersion;
    public String tag;
    public String type;
    public int category = -1;
    public double aJl = 0.0d;
    public int aJm = 1;

    /* renamed from: do, reason: not valid java name */
    private boolean m102do(String str) {
        if (str == null) {
            return false;
        }
        int i = this.category;
        if (i == 0) {
            return str.equals(ILoggerReporter.Category.APM_LOG);
        }
        if (i != 1) {
            return false;
        }
        return str.equals(ILoggerReporter.Category.ERROR_LOG);
    }

    private boolean f(d dVar) {
        if (dVar == null || dVar.msg == null) {
            return false;
        }
        JSONObject jSONObject = this.aJj;
        if (jSONObject == null) {
            return true;
        }
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            Object opt = dVar.msg.opt(next);
            if (opt == null || !opt.equals(this.aJj.opt(next))) {
                return false;
            }
        }
        return true;
    }

    public final boolean e(@Nullable d dVar) {
        if (dVar == null) {
            return false;
        }
        try {
            if (!m102do(dVar.category)) {
                com.kwad.sdk.core.d.c.d("KCLRefineReport", "isMatch category not match " + dVar.category + " to " + this.category);
                return false;
            }
            String str = this.minVersion;
            if (str != null && !str.isEmpty() && !bz.aD(BuildConfig.VERSION_NAME, this.minVersion)) {
                com.kwad.sdk.core.d.c.d("KCLRefineReport", "isMatch minVersion not match 5.1.20.1 to " + this.minVersion);
                return false;
            }
            String str2 = this.maxVersion;
            if (str2 != null && !str2.isEmpty() && bz.aD(BuildConfig.VERSION_NAME, this.maxVersion)) {
                com.kwad.sdk.core.d.c.d("KCLRefineReport", "isMatch maxVersion not match 5.1.20.1 to " + this.maxVersion);
                return false;
            }
            String str3 = this.tag;
            if (str3 != null && !str3.isEmpty() && !this.tag.equals(dVar.tag)) {
                com.kwad.sdk.core.d.c.d("KCLRefineReport", "isMatch tag not match " + dVar.tag + " to " + this.tag);
                return false;
            }
            String str4 = this.aJh;
            if (str4 != null && !str4.isEmpty() && !this.aJh.equals(dVar.aJe.value)) {
                com.kwad.sdk.core.d.c.d("KCLRefineReport", "isMatch biz not match " + dVar.aJe.value + " to " + this.aJh);
                return false;
            }
            String str5 = this.aJi;
            if (str5 != null && !str5.isEmpty() && !this.aJi.equals(dVar.aJf.value)) {
                com.kwad.sdk.core.d.c.d("KCLRefineReport", "isMatch subBiz not match " + dVar.aJf.value + " to " + this.aJi);
                return false;
            }
            String str6 = this.type;
            if (str6 != null && !str6.isEmpty()) {
                com.kwai.adclient.kscommerciallogger.model.d dVar2 = dVar.aJg;
                if (dVar2 == null) {
                    return false;
                }
                if (!this.type.equals(dVar2.getValue())) {
                    com.kwad.sdk.core.d.c.d("KCLRefineReport", "isMatch type not match " + dVar.aJg.getValue() + " to " + this.type);
                    return false;
                }
            }
            if (f(dVar)) {
                return true;
            }
            com.kwad.sdk.core.d.c.d("KCLRefineReport", "isMatchForMsg not match " + dVar.msg + " to " + this.aJj);
            return false;
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
            return false;
        }
    }

    @Override // com.kwad.sdk.core.response.a.a, com.kwad.sdk.core.b
    public final void parseJson(@Nullable JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.category = jSONObject.optInt(x.cy, 0);
        this.minVersion = jSONObject.optString("min_version");
        this.maxVersion = jSONObject.optString("max_version");
        this.tag = jSONObject.optString("tag");
        this.aJh = jSONObject.optString(com.alipay.sdk.app.statistic.b.b);
        this.aJi = jSONObject.optString("subBiz");
        this.type = jSONObject.optString("type");
        this.aJj = jSONObject.optJSONObject("custom_dimension");
        this.aJk = jSONObject.optDouble("ratio", 0.0d);
        this.aJl = jSONObject.optDouble("convert", 0.0d);
        this.aJm = jSONObject.optInt("device_mode", 1);
    }

    @Override // com.kwad.sdk.core.response.a.a, com.kwad.sdk.core.b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        ac.putValue(jSONObject, x.cy, this.category);
        ac.putValue(jSONObject, "min_version", this.minVersion);
        ac.putValue(jSONObject, "max_version", this.maxVersion);
        ac.putValue(jSONObject, "tag", this.tag);
        ac.putValue(jSONObject, com.alipay.sdk.app.statistic.b.b, this.aJh);
        ac.putValue(jSONObject, "subBiz", this.aJi);
        ac.putValue(jSONObject, "type", this.type);
        ac.putValue(jSONObject, "custom_dimension", this.aJj);
        ac.putValue(jSONObject, "ratio", this.aJk);
        ac.putValue(jSONObject, "convert", this.aJl);
        ac.putValue(jSONObject, "device_mode", this.aJm);
        return jSONObject;
    }

    @Override // com.kwad.sdk.core.response.a.a
    @NonNull
    public final String toString() {
        return "KCEventRatioRule{category=" + this.category + ", minVersion='" + this.minVersion + "', maxVersion='" + this.maxVersion + "', tag='" + this.tag + "', biz='" + this.aJh + "', subBiz='" + this.aJi + "', type='" + this.type + "', customDimension=" + this.aJj + ", ratio=" + this.aJk + ", convert=" + this.aJl + ", device_mode=" + this.aJm + '}';
    }
}
