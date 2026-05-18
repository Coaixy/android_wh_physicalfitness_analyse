package com.byazt.nt;

import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 1028, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public static StringBuffer st = new StringBuffer();

    public static String ix() {
        StringBuffer stringBuffer = st;
        String stringBuffer2 = stringBuffer != null ? stringBuffer.toString() : "";
        st = null;
        return stringBuffer2;
    }

    public static void st(String str, String str2) {
        StringBuffer stringBuffer = st;
        if (stringBuffer == null || str2 == null) {
            return;
        }
        try {
            if (stringBuffer.length() > 204800) {
                return;
            }
            StringBuffer stringBuffer2 = st;
            stringBuffer2.append(System.currentTimeMillis());
            stringBuffer2.append(';');
            stringBuffer2.append(str);
            stringBuffer2.append(';');
            stringBuffer2.append(str2);
            stringBuffer2.append('\n');
        } catch (Exception unused) {
        }
    }

    public static void st() {
        st = null;
    }
}
