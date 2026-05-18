package com.kwad.sdk.liteapi.report;

import android.os.Build;
import com.kwad.sdk.liteapi.LiteApiLogger;
import com.kwad.sdk.liteapi.LiteOAIDHelper;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class b {
    public String MI;
    public String MJ;
    public String MK;
    public String aQm;
    public String aWl;
    public int apR;
    public int apT;
    public String apU;

    public static b Ry() {
        b bVar = new b();
        try {
            bVar.aQm = LiteOAIDHelper.obtainCurrent();
            bVar.apT = Build.VERSION.SDK_INT;
            bVar.MK = Build.VERSION.RELEASE;
            bVar.apR = 1;
            bVar.apU = Locale.getDefault().getLanguage();
            bVar.aWl = Build.MANUFACTURER;
            bVar.MI = Build.MODEL;
            bVar.MJ = Build.BRAND;
        } catch (Throwable unused) {
        }
        return bVar;
    }

    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt(com.hihonor.adsdk.base.g.j.e.a.hnadsw, this.aQm);
        } catch (JSONException e) {
            LiteApiLogger.printStackTrace(e);
        }
        return jSONObject;
    }
}
