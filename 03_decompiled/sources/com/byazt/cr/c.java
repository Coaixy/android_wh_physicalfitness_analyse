package com.byazt.cr;

import androidx.core.app.NotificationCompat;
import com.byazt.hv.mp;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 174, 169})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class c extends com.byazt.se.eb<JSONObject, JSONObject> {
    public com.byazt.hv.mp ix;
    public String st;

    public c(String str, com.byazt.hv.mp mpVar) {
        this.ix = mpVar;
        this.st = str;
    }

    public static void st(com.byazt.se.iy iyVar, com.byazt.hv.mp mpVar) {
        iyVar.st("appInfo", (com.byazt.se.eb<?, ?>) new c("appInfo", mpVar));
        iyVar.st("adInfo", (com.byazt.se.eb<?, ?>) new c("adInfo", mpVar));
        iyVar.st("getTemplateInfo", (com.byazt.se.eb<?, ?>) new c("getTemplateInfo", mpVar));
        iyVar.st("getTeMaiAds", (com.byazt.se.eb<?, ?>) new c("getTeMaiAds", mpVar));
        iyVar.st("isViewable", (com.byazt.se.eb<?, ?>) new c("isViewable", mpVar));
        iyVar.st("getScreenSize", (com.byazt.se.eb<?, ?>) new c("getScreenSize", mpVar));
        iyVar.st("getCloseButtonInfo", (com.byazt.se.eb<?, ?>) new c("getCloseButtonInfo", mpVar));
        iyVar.st("getVolume", (com.byazt.se.eb<?, ?>) new c("getVolume", mpVar));
        iyVar.st("sendReward", (com.byazt.se.eb<?, ?>) new c("sendReward", mpVar));
        iyVar.st("subscribe_app_ad", (com.byazt.se.eb<?, ?>) new c("subscribe_app_ad", mpVar));
        iyVar.st("download_app_ad", (com.byazt.se.eb<?, ?>) new c("download_app_ad", mpVar));
        iyVar.st("cancel_download_app_ad", (com.byazt.se.eb<?, ?>) new c("cancel_download_app_ad", mpVar));
        iyVar.st("unsubscribe_app_ad", (com.byazt.se.eb<?, ?>) new c("unsubscribe_app_ad", mpVar));
        iyVar.st("clickEvent", (com.byazt.se.eb<?, ?>) new c("clickEvent", mpVar));
        iyVar.st("renderDidFinish", (com.byazt.se.eb<?, ?>) new c("renderDidFinish", mpVar));
        iyVar.st("dynamicTrack", (com.byazt.se.eb<?, ?>) new c("dynamicTrack", mpVar));
        iyVar.st("skipVideo", (com.byazt.se.eb<?, ?>) new c("skipVideo", mpVar));
        iyVar.st("muteVideo", (com.byazt.se.eb<?, ?>) new c("muteVideo", mpVar));
        iyVar.st("changeVideoState", (com.byazt.se.eb<?, ?>) new c("changeVideoState", mpVar));
        iyVar.st("getCurrentVideoState", (com.byazt.se.eb<?, ?>) new c("getCurrentVideoState", mpVar));
        iyVar.st("send_temai_product_ids", (com.byazt.se.eb<?, ?>) new c("send_temai_product_ids", mpVar));
        iyVar.st("getMaterialMeta", (com.byazt.se.eb<?, ?>) new c("getMaterialMeta", mpVar));
        iyVar.st("endcard_load", (com.byazt.se.eb<?, ?>) new c("endcard_load", mpVar));
        iyVar.st("pauseWebView", (com.byazt.se.eb<?, ?>) new c("pauseWebView", mpVar));
        iyVar.st("pauseWebViewTimers", (com.byazt.se.eb<?, ?>) new c("pauseWebViewTimers", mpVar));
        iyVar.st("webview_time_track", (com.byazt.se.eb<?, ?>) new c("webview_time_track", mpVar));
        iyVar.st("adInfoStash", (com.byazt.se.eb<?, ?>) new c("adInfoStash", mpVar));
    }

    @Override // com.byazt.se.eb
    public JSONObject st(JSONObject jSONObject, com.byazt.se.re reVar) throws Exception {
        mp.st stVar = new mp.st();
        stVar.st = NotificationCompat.CATEGORY_CALL;
        stVar.l = this.st;
        stVar.k = jSONObject;
        return this.ix.st(stVar, 3);
    }
}
