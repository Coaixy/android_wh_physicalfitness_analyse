package com.byazt.au;

import android.text.TextUtils;
import com.byazt.hd.ax;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HW_ERR_REASON, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class lg {
    public String eb;
    public final String ix;
    public final String k;
    public final JSONObject l;
    public String re;
    public final Map<String, List<String>> st;

    public lg(String str, String str2, Map<String, List<String>> map, JSONObject jSONObject) {
        this.ix = str;
        this.k = str2;
        this.st = map;
        this.l = jSONObject;
    }

    public String ix() {
        return this.ix;
    }

    public String k() {
        return this.k;
    }

    public String l() {
        try {
            String optString = this.l.optString("expandParams");
            String str = "apppackage=" + this.eb + "|appsign=" + this.re;
            if (!TextUtils.isEmpty(optString)) {
                str = optString + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + str;
            }
            this.l.put("expandParams", str);
        } catch (Exception e) {
            ax.st(e);
        }
        JSONObject jSONObject = this.l;
        return jSONObject == null ? "" : jSONObject.toString();
    }

    public void st(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        List<String> list = this.st.get(str);
        if (list != null) {
            list.add(str2);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        this.st.put(str, arrayList);
    }

    public void ix(String str) {
        this.re = str;
    }

    public Map<String, List<String>> st() {
        return this.st;
    }

    public void st(String str) {
        this.eb = str;
    }
}
