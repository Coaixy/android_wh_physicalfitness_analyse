package com.byazt.oqj;

import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1557, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public static long dm = 10485760;
    public static long eb = 50;
    public static volatile String ix = "";
    public static long k = 512000;
    public static volatile String l = "";
    public static final JSONObject lg = new JSONObject();
    public static long mi = 31457280;
    public static long re = 5242880;
    public static volatile String st = "";

    public static void st(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        st = str;
    }
}
