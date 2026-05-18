package com.cmic.tyrz_android_common.utils;

import com.obs.services.internal.Constants;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static final char[] f4036a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String a(String str, String str2) {
        String str3 = "";
        try {
            Mac mac = Mac.getInstance(Constants.HMAC_SHA256_ALGORITHM);
            mac.init(new SecretKeySpec(str2.getBytes("UTF-8"), Constants.HMAC_SHA256_ALGORITHM));
            str3 = q.a(mac.doFinal(str.getBytes("UTF-8")));
            RzLogUtils.d("Enc", str3);
            return str3;
        } catch (Exception e) {
            RzLogUtils.e("Enc", e.getMessage());
            return str3;
        }
    }
}
