package com.jd.ad.sdk.jad_fq;

import com.acse.ottn.n4;
import com.igexin.assist.util.AssistUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class jad_kx {
    public static final String[] jad_an = {AssistUtils.BRAND_HW};
    public static final String[] jad_bo = {"xiaomi"};
    public static final String[] jad_cp = {AssistUtils.BRAND_OPPO};
    public static final String[] jad_dq = {"oneplus"};
    public static final String[] jad_er = {AssistUtils.BRAND_MZ};

    public static boolean jad_an() {
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            return n4.f2076a.equals(cls.getMethod("getOsBrand", null).invoke(cls, null));
        } catch (Exception unused) {
            return false;
        }
    }
}
