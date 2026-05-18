package com.byazt.kb;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 267, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public static void delete(String str, com.byazt.yk.l lVar, boolean z) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            lVar.remove(st(str, true));
            if (z) {
                return;
            }
            lVar.remove(st(str, false));
        } catch (Exception unused) {
        }
    }

    private static String ix(String str, com.byazt.yk.l lVar) throws JSONException {
        String str2 = lVar.get(str, (String) null);
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str2);
        if (7421 < jSONObject.optInt("min_version")) {
            return null;
        }
        String optString = jSONObject.optString("data");
        if (TextUtils.isEmpty(optString)) {
            return null;
        }
        return optString;
    }

    public static String st(String str) {
        return str;
    }

    public static void st(String str, String str2, com.byazt.yk.l lVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("min_version", 7421);
            jSONObject.put("data", str2);
            lVar.put(st(str, true), jSONObject.toString());
        } catch (Exception unused) {
        }
    }

    public static String st(String str, com.byazt.yk.l lVar) {
        try {
            if (!TextUtils.isEmpty(str) && TextUtils.isEmpty(null)) {
                return ix(st(str, true), lVar);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    private static String st(String str, boolean z) {
        if (z) {
            return str + "_bst";
        }
        return str + "_pl";
    }
}
