package com.byazt.pl;

import com.byazt.hd.ax;
import com.zjwh.android_wh_physicalfitness.config.PictureMimeType;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 265, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg {
    public static String ix(String str, String str2) {
        if (!com.byazt.xf.k.st()) {
            return st.st(str);
        }
        if (str.indexOf(46) < 0) {
            str = str + PictureMimeType.PNG;
        }
        return str2 + "static/images/" + str;
    }

    public static void st(String str, JSONObject jSONObject) {
        JSONObject qm = com.byazt.xf.ix.qm(str);
        if (qm == null) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        JSONObject optJSONObject = qm.optJSONObject("values");
        if (optJSONObject == null) {
            return;
        }
        st(optJSONObject, jSONObject);
    }

    public static JSONObject st(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject qm = com.byazt.xf.ix.qm(str);
        if (qm == null) {
            return null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        return st(jSONObject2, qm.optJSONObject("themeValues"), jSONObject);
    }

    private static void st(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        if (jSONObject == null) {
            return;
        }
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            if (!jSONObject2.has(next)) {
                try {
                    jSONObject2.put(next, jSONObject.opt(next));
                } catch (JSONException e) {
                    ax.st(e);
                }
            }
        }
    }

    public static JSONObject st(JSONObject... jSONObjectArr) {
        JSONObject jSONObject = new JSONObject();
        for (JSONObject jSONObject2 : jSONObjectArr) {
            if (jSONObject2 != null) {
                Iterator<String> keys = jSONObject2.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    try {
                        jSONObject.put(next, jSONObject2.opt(next));
                    } catch (JSONException e) {
                        ax.st(e);
                    }
                }
            }
        }
        return jSONObject;
    }

    public static String st(String str) {
        JSONObject optJSONObject;
        JSONObject qm = com.byazt.xf.ix.qm(str);
        if (qm == null || (optJSONObject = qm.optJSONObject("values")) == null) {
            return null;
        }
        return optJSONObject.optString("data");
    }

    public static String st(String str, String str2) {
        JSONObject optJSONObject;
        JSONObject qm = com.byazt.xf.ix.qm(str);
        if (qm == null || (optJSONObject = qm.optJSONObject("values")) == null) {
            return null;
        }
        return optJSONObject.optString(str2);
    }

    public static JSONObject st(JSONArray jSONArray) {
        JSONObject optJSONObject;
        if (jSONArray == null || jSONArray.length() <= 0 || (optJSONObject = jSONArray.optJSONObject(0)) == null) {
            return null;
        }
        return optJSONObject.optJSONObject("values");
    }
}
