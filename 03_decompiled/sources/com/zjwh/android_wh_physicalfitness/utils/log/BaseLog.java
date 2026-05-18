package com.zjwh.android_wh_physicalfitness.utils.log;

import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class BaseLog implements Constant {
    public static boolean isEmpty(String line) {
        return TextUtils.isEmpty(line) || line.equals("\n") || line.equals("\t") || TextUtils.isEmpty(line.trim());
    }

    public static void printDefault(int type, String tag, String msg) {
        if (type == 5) {
            android.util.Log.e(tag, msg);
        } else {
            if (type != 6) {
                return;
            }
            android.util.Log.wtf(tag, msg);
        }
    }

    public static void printLine(String tag, boolean isTop) {
    }
}
