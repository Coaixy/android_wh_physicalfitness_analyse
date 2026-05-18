package com.byazt.ft;

import com.byazt.hd.ax;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 971, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k {
    public String ix;
    public String k;
    public String l;
    public List<st> st;

    @com.byazt.od.st(st = {0, 1, 971, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_SAVED_HOST_TIME})
    public static class st {
        public JSONObject ix;
        public int st;
    }

    public static k st(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        k kVar = new k();
        String optString = jSONObject.optString("custom_components");
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(optString);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    st stVar = new st();
                    stVar.st = optJSONObject.optInt("id");
                    stVar.ix = new JSONObject(optJSONObject.optString("componentLayout"));
                    arrayList.add(stVar);
                }
            }
        } catch (JSONException e) {
            ax.st(e);
        }
        kVar.st = arrayList;
        kVar.ix = jSONObject.optString("diff_data");
        kVar.l = jSONObject.optString("style_diff");
        kVar.k = jSONObject.optString("tag_diff");
        return kVar;
    }
}
