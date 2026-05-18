package com.kwad.sdk.core.config.item;

import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class q extends b<String> {
    private static volatile String[] aQr;

    public q(String str, String str2) {
        super(str, str2);
        aQr = null;
    }

    public static boolean ak(long j) {
        if (aQr == null) {
            return false;
        }
        for (String str : aQr) {
            if (str != null && String.valueOf(j).equals(str.trim())) {
                return true;
            }
        }
        return false;
    }

    private static void ej(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        aQr = str.split(",");
    }

    @Override // com.kwad.sdk.core.config.item.b
    public final void a(@NonNull SharedPreferences sharedPreferences) {
        String string = sharedPreferences.getString(getKey(), KW());
        setValue(string);
        ej(string);
    }

    @Override // com.kwad.sdk.core.config.item.b
    public final void b(@NonNull SharedPreferences.Editor editor) {
        editor.putString(getKey(), getValue());
    }

    @Override // com.kwad.sdk.core.config.item.b
    public final void l(JSONObject jSONObject) {
        if (jSONObject == null) {
            setValue(KW());
            return;
        }
        String optString = jSONObject.optString(getKey(), KW());
        setValue(optString);
        ej(optString);
    }
}
