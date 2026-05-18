package com.zjwh.android_wh_physicalfitness.utils;

import androidx.collection.ArrayMap;
import com.huawei.hms.framework.common.ContainerUtils;
import com.tencent.open.SocialOperation;
import com.zjwh.sw.sport.SportJniUtils;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class SignCode {
    private static String createLinkString(Map<String, Object> params) {
        ArrayList arrayList = new ArrayList(params.keySet());
        Collections.sort(arrayList);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arrayList.size(); i++) {
            String str = (String) arrayList.get(i);
            Object obj = params.get(str);
            if (i == arrayList.size() - 1) {
                sb.append(str);
                sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
                sb.append(obj);
            } else {
                sb.append(str);
                sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
                sb.append(obj);
                sb.append("&");
            }
        }
        return sb.toString();
    }

    private static String getMD5(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            char[] charArray = str.toCharArray();
            byte[] bArr = new byte[charArray.length];
            for (int i = 0; i < charArray.length; i++) {
                bArr[i] = (byte) charArray[i];
            }
            try {
                byte[] digest = messageDigest.digest(str.getBytes("UTF-8"));
                StringBuilder sb = new StringBuilder();
                for (byte b : digest) {
                    int i2 = b & 255;
                    if (i2 < 16) {
                        sb.append("0");
                    }
                    sb.append(Integer.toHexString(i2));
                }
                return sb.toString();
            } catch (UnsupportedEncodingException e) {
                throw new RuntimeException(e);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static String getPreSign(Map<String, Object> Params) {
        return createLinkString(paraFilter(Params));
    }

    public static String getPreSignStr(Map<String, Object> Params, String salt) {
        return createLinkString(paraFilter(Params), salt);
    }

    public static String getSign(Map<String, Object> Params) {
        return getSign(Params, SportJniUtils.getSecretKey(5));
    }

    public static String getSign2(Map<String, Object> Params) {
        return getPreSignStr(Params, SportJniUtils.getSecretKey(5));
    }

    private static Map<String, Object> paraFilter(Map<String, Object> sArray) {
        ArrayMap arrayMap = new ArrayMap();
        if (sArray != null && sArray.size() > 0) {
            for (String str : sArray.keySet()) {
                Object obj = sArray.get(str);
                if (obj != null && !str.equalsIgnoreCase(SocialOperation.GAME_SIGNATURE)) {
                    arrayMap.put(str, obj);
                }
            }
        }
        return arrayMap;
    }

    public static String getSign(Map<String, Object> Params, String salt) {
        String createLinkString = createLinkString(paraFilter(Params), salt);
        StringBuilder sb = new StringBuilder();
        sb.append("getSign66666java: ");
        sb.append(getMD5(createLinkString));
        return getMD5(createLinkString);
    }

    public static String getSign(String content, String salt) {
        return getMD5(content + salt);
    }

    private static String createLinkString(Map<String, Object> params, String salt) {
        ArrayList arrayList = new ArrayList(params.keySet());
        Collections.sort(arrayList, new Comparator<String>() { // from class: com.zjwh.android_wh_physicalfitness.utils.SignCode.1
            @Override // java.util.Comparator
            public int compare(String o1, String o2) {
                return o1.compareToIgnoreCase(o2);
            }
        });
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arrayList.size(); i++) {
            String str = (String) arrayList.get(i);
            Object obj = params.get(str);
            if (i == arrayList.size() - 1) {
                sb.append(str);
                sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
                sb.append(obj);
            } else {
                sb.append(str);
                sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
                sb.append(obj);
                sb.append("&");
            }
        }
        return sb.toString() + salt;
    }
}
