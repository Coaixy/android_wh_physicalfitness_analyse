package com.byazt.ft;

import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.openalliance.ad.constant.dd;
import com.tencent.smtt.sdk.TbsListener;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 971, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb {
    public static final Map<String, Integer> st;
    public re eb;
    public String ix;
    public String k;
    public String l;
    public String mi;
    public re re;

    static {
        HashMap hashMap = new HashMap();
        st = hashMap;
        hashMap.put("root", 8);
        hashMap.put("footer", 6);
        hashMap.put("empty", 6);
        hashMap.put("title", 0);
        hashMap.put(MediaFormat.KEY_SUBTITLE, 0);
        hashMap.put("source", 0);
        hashMap.put("score-count", 0);
        hashMap.put("text_star", 0);
        hashMap.put("text", 0);
        hashMap.put("tag-group", 17);
        hashMap.put("app-version", 0);
        hashMap.put("development-name", 0);
        hashMap.put("privacy-detail", 23);
        hashMap.put("image", 1);
        hashMap.put("image-wide", 1);
        hashMap.put("image-square", 1);
        hashMap.put("image-long", 1);
        hashMap.put("image-splash", 1);
        hashMap.put("image-cover", 1);
        hashMap.put("app-icon", 1);
        hashMap.put("icon-download", 1);
        hashMap.put("logoad", 4);
        hashMap.put("logounion", 5);
        hashMap.put("logo-union", 9);
        hashMap.put("dislike", 3);
        hashMap.put("close", 3);
        hashMap.put("close-fill", 3);
        hashMap.put("webview-close", 22);
        hashMap.put("feedback-dislike", 12);
        hashMap.put(a.hnadsk, 2);
        hashMap.put("downloadWithIcon", 2);
        hashMap.put("downloadButton", 2);
        hashMap.put("fillButton", 2);
        hashMap.put("laceButton", 2);
        hashMap.put("cardButton", 2);
        hashMap.put("colourMixtureButton", 2);
        hashMap.put("arrowButton", 1);
        hashMap.put("download-progress-button", 2);
        hashMap.put("vessel", 6);
        hashMap.put("image-group", 6);
        hashMap.put("custom-component-vessel", 6);
        hashMap.put("carousel", 24);
        hashMap.put("carousel-vessel", 26);
        hashMap.put("leisure-interact", 25);
        hashMap.put("video-hd", 7);
        hashMap.put("video", 7);
        hashMap.put("video-vd", 7);
        hashMap.put("video-sq", 7);
        hashMap.put("muted", 10);
        hashMap.put("star", 11);
        hashMap.put("skip-countdowns", 19);
        hashMap.put("skip-with-countdowns-skip-btn", 21);
        hashMap.put("skip-with-countdowns-video-countdown", 13);
        hashMap.put("skip-with-countdowns-skip-countdown", 20);
        hashMap.put("skip-with-time", 14);
        hashMap.put("skip-with-time-countdown", 13);
        hashMap.put("skip-with-time-skip-btn", 15);
        hashMap.put(dd.F, 27);
        hashMap.put("timedown", 13);
        hashMap.put("icon", 16);
        hashMap.put("scoreCountWithIcon", 6);
        hashMap.put("split-line", 18);
        hashMap.put("creative-playable-bait", 0);
        hashMap.put("score-count-type-2", 0);
        hashMap.put("lottie", 28);
        hashMap.put("image-flip-slide", 29);
    }

    public re eb() {
        return this.eb;
    }

    public String getType() {
        return this.ix;
    }

    public String ix() {
        return this.l;
    }

    public void k(String str) {
        this.mi = str;
    }

    public String l() {
        return this.k;
    }

    public re mi() {
        return this.re;
    }

    public int re() {
        return this.eb.uj();
    }

    public int st() {
        if (TextUtils.isEmpty(this.ix)) {
            return 0;
        }
        if (this.ix.equals("logo")) {
            String str = this.ix + this.l;
            this.ix = str;
            if (str.contains("logoad")) {
                return 4;
            }
            if (this.ix.contains("logounion")) {
                return 5;
            }
        }
        Map<String, Integer> map = st;
        if (map.get(this.ix) != null) {
            return map.get(this.ix).intValue();
        }
        return -1;
    }

    public String toString() {
        return "DynamicLayoutBrick{type='" + this.ix + "', data='" + this.l + "', value=" + this.eb + ", themeValue=" + this.re + ", dataExtraInfo='" + this.mi + "'}";
    }

    public void ix(String str) {
        this.l = str;
    }

    public String k() {
        return this.mi;
    }

    public void l(String str) {
        this.k = str;
    }

    public void ix(re reVar) {
        this.re = reVar;
    }

    public void st(String str) {
        this.ix = str;
    }

    public void st(re reVar) {
        this.eb = reVar;
    }
}
