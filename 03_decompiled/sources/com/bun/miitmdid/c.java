package com.bun.miitmdid;

import com.igexin.assist.util.AssistUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public enum c {
    UNSUPPORT(-1, "unsupport"),
    HUAWEI(0, "HUAWEI"),
    XIAOMI(1, "Xiaomi"),
    VIVO(2, AssistUtils.BRAND_VIVO),
    OPPO(3, AssistUtils.BRAND_OPPO),
    MOTO(4, "motorola"),
    LENOVO(5, "lenovo"),
    ASUS(6, "asus"),
    SAMSUNG(7, "samsung"),
    MEIZU(8, AssistUtils.BRAND_MZ),
    NUBIA(10, "nubia"),
    ZTE(11, "ZTE"),
    ONEPLUS(12, "OnePlus"),
    BLACKSHARK(13, "blackshark"),
    FREEMEOS(30, "freemeos"),
    PRIZE(32, "prize"),
    REALME(33, "realme"),
    HONOR(34, AssistUtils.BRAND_HON),
    COOLPAD(35, "coolpad"),
    EEBBK(36, "EEBBK"),
    CHUANGLIAN(37, "ChuangLian"),
    CHINATELECOM(38, "ChinaTelecom"),
    OS360(39, "360UI");

    public int y;
    public String z;

    c(int i, String str) {
        this.y = i;
        this.z = str;
    }

    public static native c a(String str);

    public static native c valueOf(String str);

    public static native c[] values();
}
