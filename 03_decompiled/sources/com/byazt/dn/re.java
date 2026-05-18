package com.byazt.dn;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlinx.coroutines.DebugKt;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_PREFER_NEAREST_SAMPLE, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class re {
    public List<st> ix;
    public st st;

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_PREFER_NEAREST_SAMPLE, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_STATS_REPORT_INTERVAL})
    public static class st {
        public Map<String, String> eb;
        public String ix;
        public String k;
        public String l = "global";
        public Map<String, Object> re;
        public String st;

        public String eb() {
            return this.ix;
        }

        public String ix() {
            return this.k;
        }

        public String k() {
            return this.st;
        }

        public Map<String, String> l() {
            return this.eb;
        }

        public String st() {
            return this.l;
        }

        public String toString() {
            return "Action{scheme='" + this.l + "', name='" + this.k + "', params=" + this.eb + ", host='" + this.ix + "', origin='" + this.st + "', extra=" + this.re + '}';
        }

        public void ix(String str) {
            this.k = str;
        }

        public void k(String str) {
            this.ix = str;
        }

        public void l(String str) {
            this.st = str;
        }

        public void st(String str) {
            this.l = str;
        }

        public void st(Map<String, String> map) {
            this.eb = map;
        }
    }

    public List<st> ix() {
        return this.ix;
    }

    public st st() {
        return this.st;
    }

    public static re st(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null) {
            return null;
        }
        re reVar = new re();
        String optString = jSONObject.optString(DebugKt.DEBUG_PROPERTY_VALUE_ON);
        JSONArray optJSONArray = jSONObject.optJSONArray("handlers");
        reVar.st = sl.st(optString, jSONObject2);
        if (optJSONArray == null || optJSONArray.length() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < optJSONArray.length(); i++) {
            st st2 = sl.st(optJSONArray.optString(i), jSONObject2);
            if (st2 != null) {
                arrayList.add(st2);
            }
        }
        reVar.ix = arrayList;
        return reVar;
    }
}
