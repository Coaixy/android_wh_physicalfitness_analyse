package com.byazt.tmb;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_START_TIME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class wg {
    public String eb;
    public String ix;
    public String k;
    public String l;
    public String re;
    public String st;

    public wg(String str, String str2, String str3, String str4) {
        this.st = str3;
        this.ix = str2;
        this.k = str;
        this.l = str4;
    }

    public String ix() {
        return this.st;
    }

    public JSONObject l() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("tk", this.st).put("vd", this.k).put("cr", this.l).put(NotificationCompat.CATEGORY_ERROR, this.ix);
            if (!TextUtils.isEmpty(this.l) && this.l.equals("2")) {
                if (!TextUtils.isEmpty(this.eb)) {
                    jSONObject.put("i6", this.eb);
                }
                if (!TextUtils.isEmpty(this.re)) {
                    jSONObject.put("prov", this.re);
                }
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public void st(String str, String str2, String str3, String str4) {
        this.st = str3;
        this.ix = str2;
        this.k = str;
        this.l = str4;
    }

    public String toString() {
        JSONObject l = l();
        return l.length() > 0 ? l.toString() : "";
    }

    public void ix(String str) {
        this.re = str;
    }

    public String st() {
        return this.ix;
    }

    public void st(String str) {
        this.eb = str;
    }
}
