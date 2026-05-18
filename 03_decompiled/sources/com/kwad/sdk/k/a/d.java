package com.kwad.sdk.k.a;

import android.content.Context;
import android.provider.Settings;
import androidx.annotation.Nullable;
import com.kwad.sdk.utils.ac;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d extends com.kwad.sdk.core.response.a.a implements com.kwad.sdk.core.b {
    public int bly = 0;
    public int blz = 0;
    public int blA = 0;
    public int blB = 0;
    public int blC = 0;
    public int blD = 0;
    public int blE = 0;

    public d(Context context) {
        if (context != null) {
            try {
                cn(Settings.Secure.getInt(context.getContentResolver(), "adb_enabled", 0) > 0);
            } catch (Throwable unused) {
            }
        }
    }

    private void a(d dVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        dVar.bly = jSONObject.optInt(CacheDataUtils.DEVICE_KEY_ROOT);
        dVar.blz = jSONObject.optInt("isXPosed");
        dVar.blA = jSONObject.optInt("isFrameworkHooked");
        dVar.blB = jSONObject.optInt("isVirtual");
        dVar.blC = jSONObject.optInt("isAdbEnabled");
        dVar.blD = jSONObject.optInt("isEmulator");
        dVar.blE = jSONObject.optInt("isGroupControl");
        super.afterParseJson(jSONObject);
    }

    private static JSONObject b(d dVar, JSONObject jSONObject) {
        ac.putValue(jSONObject, CacheDataUtils.DEVICE_KEY_ROOT, dVar.bly);
        ac.putValue(jSONObject, "isXPosed", dVar.blz);
        ac.putValue(jSONObject, "isFrameworkHooked", dVar.blA);
        ac.putValue(jSONObject, "isVirtual", dVar.blB);
        ac.putValue(jSONObject, "isAdbEnabled", dVar.blC);
        ac.putValue(jSONObject, "isEmulator", dVar.blD);
        ac.putValue(jSONObject, "isGroupControl", dVar.blE);
        return jSONObject;
    }

    private void cn(boolean z) {
        this.blC = cq(z);
    }

    private static int cq(boolean z) {
        return z ? 1 : 2;
    }

    public final void ck(boolean z) {
        this.bly = cq(z);
    }

    public final void cl(boolean z) {
        this.blz = cq(z);
    }

    public final void cm(boolean z) {
        this.blA = cq(z);
    }

    public final void co(boolean z) {
        this.blD = cq(z);
    }

    public final void cp(boolean z) {
        this.blE = cq(z);
    }

    @Override // com.kwad.sdk.core.response.a.a, com.kwad.sdk.core.b
    public final void parseJson(@Nullable JSONObject jSONObject) {
        a(this, jSONObject);
        afterParseJson(jSONObject);
    }

    @Override // com.kwad.sdk.core.response.a.a, com.kwad.sdk.core.b
    public final JSONObject toJson() {
        JSONObject b = b(this, new JSONObject());
        afterToJson(b);
        return b;
    }
}
