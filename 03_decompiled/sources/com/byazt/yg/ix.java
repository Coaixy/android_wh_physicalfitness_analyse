package com.byazt.yg;

import java.util.Calendar;
import java.util.TimeZone;

@com.byazt.od.st(st = {0, 1, 1293, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static boolean ix() {
        return Calendar.getInstance().get(11) >= 18;
    }

    public static boolean l() {
        int i = Calendar.getInstance().get(11);
        return i >= 6 && i < 18;
    }

    public static boolean st() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(TimeZone.getTimeZone("Asia/Shanghai"));
        int i = calendar.get(7);
        return i == 1 || i == 7;
    }
}
