package com.yfanads.android.utils;

import android.text.TextUtils;
import com.yfanads.android.core.f;
import java.util.GregorianCalendar;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class YFTimeUtils {
    private static final String TAG = "YFTimeUtils";

    private YFTimeUtils() {
    }

    public static boolean isEquals(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            long parseLong = Long.parseLong(str);
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            gregorianCalendar.setTimeInMillis(parseLong);
            GregorianCalendar gregorianCalendar2 = new GregorianCalendar();
            gregorianCalendar2.setTimeInMillis(System.currentTimeMillis());
            return gregorianCalendar.get(i) == gregorianCalendar2.get(i);
        } catch (Exception e) {
            f.a(e, new StringBuilder("YFTimeUtils isEqualsDay = "));
            return false;
        }
    }

    public static boolean isEqualsHour(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return System.currentTimeMillis() - Long.parseLong(str) <= 3600000;
        } catch (Exception e) {
            f.a(e, new StringBuilder("YFTimeUtils isEqualsDay = "));
            return false;
        }
    }
}
