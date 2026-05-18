package com.kwad.sdk.core.request.model;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.openalliance.ad.constant.ba;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.ac;
import com.kwad.sdk.utils.bu;
import com.kwad.sdk.utils.n;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a implements com.kwad.sdk.core.b {
    private static JSONObject aVZ;
    private String aWa;
    private String appId;
    private String name;
    private String packageName;
    private String version;
    private int versionCode;

    public static JSONObject Ni() {
        if (!m(aVZ)) {
            aVZ = Nj().toJson();
        }
        return aVZ;
    }

    public static a Nj() {
        a aVar = new a();
        try {
            aVar.appId = ServiceProvider.getSDKConfig().appId;
            aVar.name = ServiceProvider.getSDKConfig().appName;
            aVar.packageName = ServiceProvider.TU().getPackageName();
            aVar.version = n.cY(ServiceProvider.TU());
            aVar.versionCode = n.da(ServiceProvider.TU());
            aVar.aWa = com.kwad.sdk.utils.g.cM(ServiceProvider.TU());
            if (!TextUtils.isEmpty(bu.getAppId())) {
                aVar.appId = bu.getAppId();
            }
            if (!TextUtils.isEmpty(bu.getPackageName())) {
                aVar.packageName = bu.getPackageName();
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
        return aVar;
    }

    private static boolean m(@Nullable JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        String optString = jSONObject.optString("appId");
        String optString2 = jSONObject.optString("name");
        return !TextUtils.isEmpty(optString2) && !TextUtils.isEmpty(optString) && optString.equals(ServiceProvider.getSDKConfig().appId) && optString2.equals(ServiceProvider.getSDKConfig().appName);
    }

    @Override // com.kwad.sdk.core.b
    public final void parseJson(@Nullable JSONObject jSONObject) {
    }

    @Override // com.kwad.sdk.core.b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        ac.putValue(jSONObject, "appId", this.appId);
        ac.putValue(jSONObject, "name", this.name);
        ac.putValue(jSONObject, CommonConstant.ReqAccessTokenParam.PACKAGE_NAME, this.packageName);
        ac.putValue(jSONObject, "version", this.version);
        ac.putValue(jSONObject, ba.aX, this.versionCode);
        ac.putValue(jSONObject, "sha1", this.aWa);
        return jSONObject;
    }
}
