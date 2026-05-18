package com.byazt.lw;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import com.byazt.hv.jf;
import com.byazt.iv.vr;
import com.tencent.smtt.sdk.TbsListener;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DOWNLOAD_RETRYTIMES302_EXCEED, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public static void ix(String str) {
        l(str);
    }

    private static void l(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.byazt.yk.l st = vr.st("fsswiper_freq");
        try {
            String str2 = st.get(str, "");
            JSONObject jSONObject = TextUtils.isEmpty(str2) ? new JSONObject() : new JSONObject(str2);
            String st2 = st();
            int optInt = jSONObject.optInt(st2, 0);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(st2, optInt + 1);
            st.put(str, jSONObject2.toString());
        } catch (Exception unused) {
        }
    }

    public static boolean st(String str) {
        String str2;
        int hb;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            str2 = vr.st("fsswiper_freq").get(str, "");
        } catch (Exception unused) {
        }
        if (!TextUtils.isEmpty(str2) && (hb = jf.ix().hb()) > 0) {
            return new JSONObject(str2).optInt(st(), 0) >= hb;
        }
        return false;
    }

    @SuppressLint({"SimpleDateFormat"})
    private static String st() {
        try {
            return new SimpleDateFormat("yyyyMMdd").format(new Date(System.currentTimeMillis()));
        } catch (Exception unused) {
            return null;
        }
    }
}
