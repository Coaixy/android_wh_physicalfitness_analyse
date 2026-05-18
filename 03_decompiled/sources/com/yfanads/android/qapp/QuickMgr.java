package com.yfanads.android.qapp;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class QuickMgr {
    private static String TAG = "QApp-Hap";
    private static String[] URIS;

    public static void install(Context context, String str, String[] strArr) {
        try {
            if (!TextUtils.isEmpty(str)) {
                TAG = str;
            }
            URIS = strArr;
            new QabRun().install(context, str, strArr);
        } catch (Exception e) {
            Log.e(TAG, "hook failed " + e.getMessage());
        }
    }

    public static boolean isBlocked(String str) {
        String[] strArr;
        try {
            strArr = URIS;
        } catch (Exception e) {
            Log.e(TAG, "hook isBlocked " + e.getMessage());
        }
        if (strArr != null && strArr.length != 0) {
            new StringBuilder("isBlocked uri: ").append(str);
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            for (String str2 : URIS) {
                if (matchRule(str, str2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("isBlocked quick-app rule: ");
                    sb.append(str2);
                    sb.append(", uri ");
                    sb.append(str);
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    private static boolean matchRule(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        return str.startsWith(str2);
    }
}
