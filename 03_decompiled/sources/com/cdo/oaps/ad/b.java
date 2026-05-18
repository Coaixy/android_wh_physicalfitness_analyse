package com.cdo.oaps.ad;

import android.text.TextUtils;
import com.cdo.oaps.ad.wrapper.BaseRespWrapper;
import com.cdo.oaps.ad.wrapper.SqlWrapper;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class b {
    public static String a(byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            return new BigInteger(1, messageDigest.digest()).toString(16);
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean a(Map map, byte[] bArr) {
        if (map == null || map.isEmpty() || bArr == null) {
            return false;
        }
        String dataMd5 = SqlWrapper.wrapper((Map<String, Object>) map).getDataMd5();
        if (!TextUtils.isEmpty(dataMd5) && dataMd5.equals(a(bArr))) {
            return true;
        }
        String dataMd52 = BaseRespWrapper.wrapper((Map<String, Object>) map).getDataMd5();
        return !TextUtils.isEmpty(dataMd52) && dataMd52.equals(a(bArr));
    }
}
