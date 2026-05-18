package com.geetest.gtc4;

import android.content.Context;
import android.util.Pair;
import com.geetest.gtc4.GeeGuard;
import com.geetest.gtc4.GeeGuardConfiguration;
import com.kwad.components.offline.api.IOfflineCompo;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public abstract class r3 {
    public static GeeGuardReceipt a(Context context, String str, String str2) {
        if (context == null || str == null) {
            return null;
        }
        String data = Core.getData(context.getApplicationContext(), new GeeGuardConfiguration.Builder().setAppId(str).addSignature(str2).build());
        String string = context.getSharedPreferences("gt_core", 0).getString("gt_gid3", null);
        GeeGuardReceipt geeGuardReceipt = new GeeGuardReceipt();
        geeGuardReceipt.geeToken = data;
        geeGuardReceipt.geeID = string;
        geeGuardReceipt.appID = str;
        if (string != null && !string.isEmpty()) {
            String[] split = string.split("-");
            if (split.length == 4) {
                geeGuardReceipt.geeIDTimestamp = split[1];
            }
        }
        return geeGuardReceipt;
    }

    public static void a(Context context, String str, String str2, int i, String str3, GeeGuard.CallbackHandler callbackHandler) {
        Integer valueOf = Integer.valueOf(IOfflineCompo.Priority.HIGHEST);
        if (context == null) {
            p3.a("Context is null", new IllegalArgumentException("Context is null"));
            if (callbackHandler != null) {
                callbackHandler.onCompletion(valueOf, null);
                return;
            }
            return;
        }
        if (str == null) {
            p3.a("Empty App ID", new IllegalArgumentException("Empty App ID"));
            if (callbackHandler != null) {
                callbackHandler.onCompletion(valueOf, null);
                return;
            }
            return;
        }
        GeeGuardReceipt a2 = a(context, str, str2);
        if (a2 == null) {
            if (callbackHandler != null) {
                callbackHandler.onCompletion(valueOf, null);
                return;
            }
            return;
        }
        a6 a6Var = new a6();
        a6Var.f4429a.put("API-Version", "1");
        a6Var.f4429a.put("AppID", str);
        a6Var.f4429a.put("GeeID", a2.geeID);
        a6Var.f4429a.put("Client-Type", "1");
        a6Var.c = a2.geeToken;
        a6Var.b = str3;
        Pair a3 = b6.a(a6Var, i);
        if (((Integer) a3.first).intValue() != 200) {
            if (callbackHandler != null) {
                callbackHandler.onCompletion(-300, a2);
                return;
            }
            return;
        }
        a2.originalResponse = (String) a3.second;
        try {
            JSONObject jSONObject = new JSONObject((String) a3.second);
            if (jSONObject.getInt("code") == 0) {
                a2.respondedGeeToken = jSONObject.getJSONObject("data").getString("gee_token");
                if (callbackHandler != null) {
                    callbackHandler.onCompletion(200, a2);
                }
            } else if (callbackHandler != null) {
                callbackHandler.onCompletion(-501, a2);
            }
        } catch (JSONException e) {
            p3.a(String.valueOf(-15), e);
            if (callbackHandler != null) {
                callbackHandler.onCompletion(-500, a2);
            }
        }
    }
}
