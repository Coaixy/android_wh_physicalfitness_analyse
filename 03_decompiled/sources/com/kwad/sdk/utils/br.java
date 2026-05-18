package com.kwad.sdk.utils;

import android.text.TextUtils;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class br {
    private static final SimpleDateFormat bpB;
    private static final SimpleDateFormat bpC;
    private static final SimpleDateFormat bpD;
    private static final SimpleDateFormat bpE;
    private static final SimpleDateFormat bpF;
    private static final SimpleDateFormat bpG;
    private static final SimpleDateFormat bpH;

    static {
        Locale locale = Locale.US;
        bpB = new SimpleDateFormat("MM/dd", locale);
        bpC = new SimpleDateFormat("yyyy/MM/dd", locale);
        bpD = new SimpleDateFormat(DateUtil.FORMAT_TYPE_MD, locale);
        bpE = new SimpleDateFormat(DateUtil.FORMAT_TYPE_N_Y_R, locale);
        bpF = new SimpleDateFormat(DateUtil.FORMAT_TYPE_HM, locale);
        bpG = new SimpleDateFormat("MM-dd", locale);
        bpH = new SimpleDateFormat("yyyy-MM-dd", locale);
    }

    /* renamed from: if, reason: not valid java name */
    public static boolean m108if(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.matches(".*\\.kpg.*");
    }

    public static boolean isEquals(String str, String str2) {
        return !TextUtils.isEmpty(str) && str.equals(str2);
    }

    public static boolean isNullString(String str) {
        return TextUtils.isEmpty(str) || com.igexin.push.core.b.m.equalsIgnoreCase(str);
    }
}
