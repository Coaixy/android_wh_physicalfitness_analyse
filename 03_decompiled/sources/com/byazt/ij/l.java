package com.byazt.ij;

import android.content.Context;
import android.os.Vibrator;
import android.text.TextUtils;
import com.byazt.tmb.wy;
import com.byazt.tmb.zw;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1280, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    private static boolean eb(Context context) {
        Vibrator l = l(context);
        return l != null && l.hasVibrator();
    }

    public static void ix(Context context) {
        Vibrator l = l(context);
        if (l != null) {
            l.cancel();
        }
    }

    private static boolean k(Context context) {
        return context.getPackageManager().checkPermission("android.permission.VIBRATE", context.getPackageName()) == 0;
    }

    public static Vibrator l(Context context) {
        try {
            return (Vibrator) context.getSystemService("vibrator");
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean st(Context context) {
        return k(context) && eb(context);
    }

    public static void st(Context context, wy wyVar) {
        new st(context, wyVar).ix();
    }

    public static void st(JSONObject jSONObject, Context context, zw zwVar) {
        wy st;
        if (jSONObject == null || context == null) {
            return;
        }
        String optString = jSONObject.optString("id");
        JSONArray optJSONArray = jSONObject.optJSONArray("pattern");
        if (optJSONArray != null && optJSONArray.length() > 0) {
            st(context, new wy(optString, optJSONArray));
        } else {
            if (TextUtils.isEmpty(optString) || zwVar == null || (st = zwVar.st(optString)) == null) {
                return;
            }
            st(context, st);
        }
    }
}
