package com.tianmu.biz.utils;

import com.tianmu.TianmuSDK;
import java.math.BigDecimal;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class l {
    public static int a() {
        return new BigDecimal(t0.a(TianmuSDK.getInstance().getContext(), "tianmu", "0")).multiply(new BigDecimal(100)).intValue();
    }

    public static boolean b() {
        return TianmuSDK.getInstance().getConfig() != null && TianmuSDK.getInstance().getConfig().isDebug();
    }
}
