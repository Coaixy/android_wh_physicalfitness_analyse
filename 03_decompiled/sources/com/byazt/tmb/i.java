package com.byazt.tmb;

import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.igexin.sdk.PushConsts;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, 171})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class i {
    public Map<String, st> st = new HashMap();

    @com.byazt.od.st(st = {0, 1, 167, MediaPlayer.MEDIA_PLAYER_OPTION_AV_NO_SYNC_THRESHOLD})
    public static class st {
        public String ix;
        public String k;
        public String l;
        public int st;

        public st(JSONObject jSONObject) {
            try {
                this.st = jSONObject.optInt("type");
                this.ix = jSONObject.optString("url");
                this.l = jSONObject.optString(PushConsts.KEY_SERVICE_PIT);
                this.k = jSONObject.optString("ecom_live_params");
            } catch (Exception e) {
                com.byazt.hd.ax.st(e);
            }
        }

        public boolean ix() {
            return 3 == this.st ? !TextUtils.isEmpty(this.k) : !TextUtils.isEmpty(this.ix);
        }

        public JSONObject st() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("type", this.st);
                jSONObject.put("url", this.ix);
                jSONObject.put(PushConsts.KEY_SERVICE_PIT, this.l);
                jSONObject.put("ecom_live_params", this.k);
                return jSONObject;
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public i(JSONObject jSONObject) {
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject("sub_convert_link");
            if (optJSONObject != null) {
                Iterator<String> keys = optJSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    st stVar = new st(optJSONObject.optJSONObject(next));
                    if (stVar.ix()) {
                        this.st.put(next, stVar);
                    }
                }
            }
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
        }
    }

    public static String eb(zw zwVar, String str) {
        st stVar;
        i st2 = st(zwVar);
        return (st2 == null || (stVar = st2.st.get(str)) == null) ? "" : stVar.k;
    }

    public static int ix(zw zwVar, String str) {
        st stVar;
        i st2 = st(zwVar);
        if (st2 == null || (stVar = st2.st.get(str)) == null) {
            return 0;
        }
        return stVar.st;
    }

    public static String k(zw zwVar, String str) {
        st stVar;
        i st2 = st(zwVar);
        return (st2 == null || (stVar = st2.st.get(str)) == null) ? "" : stVar.l;
    }

    public static String l(zw zwVar, String str) {
        st stVar;
        i st2 = st(zwVar);
        return (st2 == null || (stVar = st2.st.get(str)) == null) ? "" : stVar.ix;
    }

    public void st(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry<String, st> entry : this.st.entrySet()) {
                jSONObject2.put(entry.getKey(), entry.getValue().st());
            }
            jSONObject.put("sub_convert_link", jSONObject2);
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
        }
    }

    private static i st(zw zwVar) {
        if (zwVar == null) {
            return null;
        }
        return zwVar.gf();
    }

    public static boolean st(zw zwVar, String str) {
        i st2 = st(zwVar);
        return (st2 == null || !st2.st.containsKey(str) || TextUtils.isEmpty(l(zwVar, str))) ? false : true;
    }
}
