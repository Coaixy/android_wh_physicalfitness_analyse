package com.byazt.lf;

import android.text.TextUtils;
import com.byazt.pw.BaseConstants;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.igexin.assist.util.AssistUtils;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 1401, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public static Boolean st;

    private static boolean st() {
        if (st == null) {
            try {
                Class.forName("com.bytedance.sdk.openadsdk.TTAdConstant$RitScenes");
                st = Boolean.TRUE;
            } catch (Throwable unused) {
                st = Boolean.FALSE;
            }
        }
        return st.booleanValue();
    }

    public static String st(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            return "game_more_kllkrtunities".equalsIgnoreCase(str) ? st(str) : str;
        }
        if (st()) {
            try {
                if (obj instanceof TTAdConstant.RitScenes) {
                    return ((TTAdConstant.RitScenes) obj).getScenesName();
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    private static String st(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.contains("KLLK")) {
            return str.replace("KLLK", BaseConstants.ROM_OPPO_UPPER_CONSTANT);
        }
        return str.contains("kllk") ? str.replace("kllk", AssistUtils.BRAND_OPPO) : "";
    }
}
