package com.bun.miitmdid;

import android.content.Context;
import com.bun.miitmdid.interfaces.IIdConfig;
import com.igexin.assist.util.AssistUtils;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class b implements IIdConfig {

    /* renamed from: a, reason: collision with root package name */
    public static String f3752a = "";
    public a b = new a();

    public class a {

        /* renamed from: a, reason: collision with root package name */
        public z f3753a;

        public a() {
        }
    }

    public static native b a(Context context);

    public static boolean a(b bVar, JSONObject jSONObject) {
        if (jSONObject == null || bVar == null) {
            return false;
        }
        JSONObject optJSONObject = jSONObject.optJSONObject(AssistUtils.BRAND_VIVO);
        z zVar = new z();
        if (optJSONObject != null) {
            String optString = optJSONObject.optString("appid");
            zVar.f3783a = optString;
            f3752a = optString;
            bVar.b.f3753a = zVar;
        }
        return bVar.b.f3753a != null;
    }

    @Override // com.bun.miitmdid.interfaces.IIdConfig
    public native String getVivoAppID();
}
