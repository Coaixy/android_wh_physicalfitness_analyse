package com.byazt.tmb;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, 433})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class jz {
    public String eb;
    public String ix;
    public String k;
    public String l;
    public ArrayList<gh> re;
    public int st;

    public jz(JSONObject jSONObject) {
        JSONObject optJSONObject;
        this.st = 0;
        this.l = "再看一个获取";
        this.k = "更多奖励";
        this.re = new ArrayList<>();
        if (jSONObject == null || (optJSONObject = jSONObject.optJSONObject("play_again")) == null) {
            return;
        }
        this.st = optJSONObject.optInt("again_type", 0);
        this.l = optJSONObject.optString("entrance_prefix", "再看一个获取");
        this.k = optJSONObject.optString("entrance_suffix", "更多奖励");
        this.ix = optJSONObject.optString("pre_sessions");
        this.eb = optJSONObject.optString("play_again_rit");
        JSONArray optJSONArray = optJSONObject.optJSONArray("again_dialog_config");
        if (optJSONArray != null) {
            this.re = new ArrayList<>();
            for (int i = 0; i < optJSONArray.length(); i++) {
                JSONObject optJSONObject2 = optJSONArray.optJSONObject(i);
                if (optJSONObject2 != null) {
                    this.re.add(new gh(optJSONObject2));
                }
            }
        }
    }

    public static ArrayList<gh> eb(zw zwVar) {
        jz re = re(zwVar);
        return re != null ? re.re : new ArrayList<>();
    }

    public static boolean ix(zw zwVar) {
        jz re = re(zwVar);
        if (re == null) {
            return false;
        }
        int i = re.st;
        return (i == 1 || i == 3) && st(zwVar);
    }

    public static String k(zw zwVar) {
        jz re = re(zwVar);
        if (re == null) {
            return null;
        }
        return re.eb;
    }

    public static String l(zw zwVar) {
        jz re = re(zwVar);
        if (re == null) {
            return null;
        }
        return re.ix;
    }

    private static jz re(zw zwVar) {
        if (zwVar == null) {
            return null;
        }
        return zwVar.io();
    }

    public void st(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("again_type", this.st);
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
        try {
            jSONObject2.put("entrance_prefix", this.l);
        } catch (JSONException e2) {
            com.byazt.hd.ax.st(e2);
        }
        try {
            jSONObject2.put("entrance_suffix", this.k);
        } catch (JSONException e3) {
            com.byazt.hd.ax.st(e3);
        }
        try {
            jSONObject2.put("pre_sessions", this.ix);
        } catch (JSONException e4) {
            com.byazt.hd.ax.st(e4);
        }
        try {
            jSONObject2.put("play_again_rit", this.eb);
        } catch (JSONException e5) {
            com.byazt.hd.ax.st(e5);
        }
        try {
            JSONArray jSONArray = new JSONArray();
            ArrayList<gh> arrayList = this.re;
            if (arrayList != null && arrayList.size() != 0) {
                Iterator<gh> it = this.re.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().st());
                }
            }
            jSONObject2.put("again_dialog_config", jSONArray);
            try {
                jSONObject.put("play_again", jSONObject2);
            } catch (JSONException e6) {
                com.byazt.hd.ax.st(e6);
            }
        } catch (JSONException e7) {
            throw new RuntimeException(e7);
        }
    }

    public static String ix(String str) {
        return str + "custom_again";
    }

    public static boolean st(zw zwVar) {
        jz re = re(zwVar);
        if (re == null || ja.st(zwVar)) {
            return false;
        }
        int i = re.st;
        return (i == 1 || i == 2 || i == 3) && !TextUtils.isEmpty(re.ix);
    }

    public static String st(String str) {
        return str + "again";
    }

    public static String st(zw zwVar, String str, String str2) {
        jz re = re(zwVar);
        if (re == null) {
            if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
                return "再看一个获取更多奖励";
            }
            return "再看一个获取" + str2 + str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(TextUtils.isEmpty(re.l) ? "再看一个获取" : re.l);
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            sb.append(TextUtils.isEmpty(re.k) ? "更多奖励" : re.k);
        } else {
            sb.append(str2);
            sb.append(str);
        }
        return sb.toString();
    }
}
