package com.yfanads.android.utils;

import android.content.Context;
import android.os.Vibrator;
import android.text.TextUtils;
import com.igexin.push.g.s;
import com.yfanads.android.libs.net.NetCallBack;
import com.yfanads.android.libs.net.UrlConst;
import com.yfanads.android.libs.net.UrlHttpUtil;
import com.yfanads.android.libs.thirdpart.gson.GsonBuilder;
import com.yfanads.android.libs.utils.Util;
import com.yfanads.android.model.FeedCom;
import java.net.URLEncoder;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class RouterMgr<T> {
    private String encode(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return URLEncoder.encode(str, s.b);
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onUPSuccess(Context context) {
        if (context != null) {
            try {
                ((Vibrator) context.getSystemService("vibrator")).vibrate(200L);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void routerWebView(final Context context, T t, FeedCom feedCom) {
        try {
            if (t == null) {
                YFLog.warn("routerWebView source is null");
                return;
            }
            String json = new GsonBuilder().create().toJson(t);
            HashMap hashMap = new HashMap();
            hashMap.put(YFAdsConst.REPORT_DEV_ID, feedCom.devID);
            hashMap.put("appID", feedCom.appID);
            hashMap.put("adID", feedCom.adID);
            hashMap.put("reqID", feedCom.reqID);
            hashMap.put("source", encode(Util.encryptAES7ByShort(json, UrlConst.getKey())));
            UrlHttpUtil.postJson(UrlConst.getTraceUrl(), new GsonBuilder().create().toJson(hashMap), null, new NetCallBack.NetCallBackString(true, false) { // from class: com.yfanads.android.utils.RouterMgr.1
                @Override // com.yfanads.android.libs.net.NetCallBack
                /* renamed from: onFailure */
                public void lambda$onError$0(int i, String str) {
                }

                @Override // com.yfanads.android.libs.net.NetCallBack
                /* renamed from: onResponse, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void lambda$onSuccess$3(String str) {
                    RouterMgr.this.onUPSuccess(context);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
