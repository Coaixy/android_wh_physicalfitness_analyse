package com.baidu.mobads.sdk.internal;

import android.text.TextUtils;
import com.alibaba.idst.nui.FileUtil;
import com.baidu.mobads.sdk.api.BiddingListener;
import com.baidu.mobads.sdk.api.SplashAd;
import java.util.LinkedHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    private static final String f3614a = "竞价参数格式错误，请检查参数是否为空";
    private static final String b = "ecpm格式错误，请检查是否满足以下条件：ecpm需大于0，单位：分，无小数点";
    private static final String c = "adn格式错误，请检查是否满足以下条件：整型，不支持小数，需在枚举值范围内";
    private static final String d = "ad_t格式错误，请检查是否满足以下条件：整型，不支持小数，需在枚举值范围内";
    private static final String e = "ad_time格式错误，请检查是否满足以下条件：秒级时间戳（10位数字）、无特殊符号";
    private static final String f = "bid_t格式错误，请检查是否满足以下条件：整型，不支持小数，需在枚举值范围内";
    private static final String g = "reason格式错误，请检查是否满足以下条件：整型，不支持小数，需在枚举值范围内";
    private static final String h = "is_s格式错误，请检查是否满足以下条件：整型，不支持小数，需在枚举值范围内";
    private static final String i = "is_c格式错误，请检查是否满足以下条件：整型，不支持小数，需在枚举值范围内";

    public static boolean a(boolean z, LinkedHashMap<String, Object> linkedHashMap, BiddingListener biddingListener) {
        if (linkedHashMap != null) {
            try {
                if (linkedHashMap.containsKey("ecpm")) {
                    String valueOf = String.valueOf(linkedHashMap.get("ecpm"));
                    if (!TextUtils.isEmpty(valueOf)) {
                        if (!valueOf.contains(FileUtil.FILE_EXTENSION_SEPARATOR)) {
                            if (Integer.parseInt(valueOf) <= 0) {
                            }
                        }
                        if (biddingListener != null) {
                            biddingListener.onBiddingResult(false, b, null);
                        }
                        return false;
                    }
                }
                if (linkedHashMap.containsKey(SplashAd.KEY_BIDFAIL_ADN)) {
                    String valueOf2 = String.valueOf(linkedHashMap.get(SplashAd.KEY_BIDFAIL_ADN));
                    if (!TextUtils.isEmpty(valueOf2) && (valueOf2.contains(FileUtil.FILE_EXTENSION_SEPARATOR) || Integer.parseInt(valueOf2) < 0)) {
                        if (biddingListener != null) {
                            biddingListener.onBiddingResult(false, c, null);
                        }
                        return false;
                    }
                }
                if (linkedHashMap.containsKey("ad_t")) {
                    String valueOf3 = String.valueOf(linkedHashMap.get("ad_t"));
                    if (TextUtils.isEmpty(valueOf3) && (valueOf3.contains(FileUtil.FILE_EXTENSION_SEPARATOR) || Integer.parseInt(valueOf3) < 0)) {
                        if (biddingListener != null) {
                            biddingListener.onBiddingResult(false, d, null);
                        }
                        return false;
                    }
                }
                if (linkedHashMap.containsKey("ad_time")) {
                    String valueOf4 = String.valueOf(linkedHashMap.get("ad_time"));
                    if (valueOf4.length() == 13) {
                        linkedHashMap.put("ad_time", valueOf4.substring(0, 10));
                    }
                    if (TextUtils.isEmpty(valueOf4) && (valueOf4.contains(FileUtil.FILE_EXTENSION_SEPARATOR) || Double.parseDouble(valueOf4) < 1.0E9d)) {
                        if (biddingListener != null) {
                            biddingListener.onBiddingResult(false, e, null);
                        }
                        return false;
                    }
                }
                if (linkedHashMap.containsKey("bid_t")) {
                    String valueOf5 = String.valueOf(linkedHashMap.get("bid_t"));
                    if (TextUtils.isEmpty(valueOf5) && (valueOf5.contains(FileUtil.FILE_EXTENSION_SEPARATOR) || Integer.parseInt(valueOf5) < 0)) {
                        if (biddingListener != null) {
                            biddingListener.onBiddingResult(false, f, null);
                        }
                        return false;
                    }
                }
                if (!z) {
                    if (linkedHashMap.containsKey("reason")) {
                        String valueOf6 = String.valueOf(linkedHashMap.get("reason"));
                        if (TextUtils.isEmpty(valueOf6) && (valueOf6.contains(FileUtil.FILE_EXTENSION_SEPARATOR) || Integer.parseInt(valueOf6) < 0)) {
                            if (biddingListener != null) {
                                biddingListener.onBiddingResult(false, g, null);
                            }
                            return false;
                        }
                    }
                    if (linkedHashMap.containsKey("is_s")) {
                        String valueOf7 = String.valueOf(linkedHashMap.get("is_s"));
                        if (TextUtils.isEmpty(valueOf7) && (valueOf7.contains(FileUtil.FILE_EXTENSION_SEPARATOR) || Integer.parseInt(valueOf7) < 0)) {
                            if (biddingListener != null) {
                                biddingListener.onBiddingResult(false, h, null);
                            }
                            return false;
                        }
                    }
                    if (linkedHashMap.containsKey("is_c")) {
                        String valueOf8 = String.valueOf(linkedHashMap.get("is_c"));
                        if (TextUtils.isEmpty(valueOf8) && (valueOf8.contains(FileUtil.FILE_EXTENSION_SEPARATOR) || Integer.parseInt(valueOf8) < 0)) {
                            if (biddingListener != null) {
                                biddingListener.onBiddingResult(false, i, null);
                            }
                            return false;
                        }
                    }
                }
            } catch (Throwable th) {
                if (biddingListener != null) {
                    biddingListener.onBiddingResult(false, f3614a, null);
                }
                th.printStackTrace();
                return false;
            }
        }
        if (biddingListener != null) {
            biddingListener.onBiddingResult(true, "success", null);
        }
        return true;
    }
}
