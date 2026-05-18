package com.byazt.tmb;

import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.qq.e.ads.nativ.NativeUnifiedADAppInfoImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public float dm;
    public String eb;
    public String ix;
    public List<st> k;
    public String l;
    public String lg;
    public String m;
    public String mi;
    public String re;
    public String sl;
    public String st;
    public JSONObject t;
    public JSONArray v;

    @com.byazt.od.st(st = {0, 1, 167, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_SAVED_HOST_TIME})
    public static class st {
        public final String ix;
        public final String st;

        public st(JSONObject jSONObject) {
            this.st = jSONObject.optString("permission_name");
            this.ix = jSONObject.optString("permission_desc");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public JSONObject st() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("permission_desc", this.ix);
            } catch (JSONException e) {
                com.byazt.hd.ax.st(e);
            }
            try {
                jSONObject.put("permission_name", this.st);
            } catch (JSONException e2) {
                com.byazt.hd.ax.st(e2);
            }
            return jSONObject;
        }
    }

    public k(JSONObject jSONObject) {
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject("package");
            this.st = optJSONObject.optString("app_name");
            this.ix = optJSONObject.optString(NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME);
            this.l = optJSONObject.optString("developer_name");
            this.k = new ArrayList();
            JSONArray optJSONArray = optJSONObject.optJSONArray("permissions");
            if (optJSONArray != null) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    this.k.add(new st(optJSONArray.optJSONObject(i)));
                }
            }
            this.eb = optJSONObject.optString("policy_url");
            String optString = optJSONObject.optString("package");
            this.re = optString;
            if (TextUtils.isEmpty(optString)) {
                this.re = optJSONObject.optString("package_name");
            }
            this.mi = optJSONObject.optString("icon_url");
            this.lg = optJSONObject.optString("desc_url");
            this.m = optJSONObject.optString("reg_number");
            this.sl = optJSONObject.optString("reg_url");
            this.t = optJSONObject.optJSONObject("reg_info");
        } catch (Throwable unused) {
        }
    }

    public String dm() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("app_name", this.st);
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
        try {
            jSONObject.put("app_version", this.ix);
        } catch (JSONException e2) {
            com.byazt.hd.ax.st(e2);
        }
        try {
            jSONObject.put("developer_name", this.l);
        } catch (JSONException e3) {
            com.byazt.hd.ax.st(e3);
        }
        try {
            jSONObject.put("package_name", this.re);
        } catch (JSONException e4) {
            com.byazt.hd.ax.st(e4);
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<st> it = this.k.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().st());
        }
        try {
            jSONObject.put("permissions", jSONArray);
        } catch (JSONException e5) {
            com.byazt.hd.ax.st(e5);
        }
        try {
            jSONObject.put("privacy_policy_url", this.eb);
        } catch (JSONException e6) {
            com.byazt.hd.ax.st(e6);
        }
        try {
            jSONObject.put("score", this.dm);
        } catch (JSONException e7) {
            com.byazt.hd.ax.st(e7);
        }
        try {
            jSONObject.put("creative_tags", this.v);
        } catch (JSONException e8) {
            com.byazt.hd.ax.st(e8);
        }
        try {
            jSONObject.put("desc_url", this.lg);
        } catch (JSONException e9) {
            com.byazt.hd.ax.st(e9);
        }
        try {
            jSONObject.put("reg_number", this.m);
        } catch (JSONException e10) {
            com.byazt.hd.ax.st(e10);
        }
        try {
            jSONObject.put("icon_url", this.mi);
        } catch (JSONException e11) {
            com.byazt.hd.ax.st(e11);
        }
        try {
            jSONObject.put("reg_url", this.sl);
        } catch (JSONException e12) {
            com.byazt.hd.ax.st(e12);
        }
        try {
            jSONObject.put("reg_info", this.t);
        } catch (JSONException e13) {
            com.byazt.hd.ax.st(e13);
        }
        return jSONObject.toString();
    }

    public String eb() {
        return this.lg;
    }

    public String ix() {
        return this.ix;
    }

    public String k() {
        return this.mi;
    }

    public String l() {
        return this.l;
    }

    public boolean mi() {
        List<st> list;
        return (TextUtils.isEmpty(this.st) || TextUtils.isEmpty(this.ix) || TextUtils.isEmpty(l()) || (list = this.k) == null || list.size() == 0 || TextUtils.isEmpty(this.eb) || TextUtils.isEmpty(this.lg)) ? false : true;
    }

    public String re() {
        return this.sl;
    }

    public String st() {
        return this.st;
    }

    public void st(float f) {
        this.dm = f;
    }

    public void st(JSONArray jSONArray) {
        this.v = jSONArray;
    }
}
