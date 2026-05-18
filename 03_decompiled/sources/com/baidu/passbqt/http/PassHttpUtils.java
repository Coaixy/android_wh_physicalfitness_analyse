package com.baidu.passbqt.http;

import android.util.Log;
import java.util.regex.Pattern;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class PassHttpUtils {
    private static final String b = "PassHttpUtils";
    private static final Pattern c = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    /* renamed from: a, reason: collision with root package name */
    public static boolean f3735a = false;

    public static void a(String str, String str2) {
        if (f3735a) {
            Log.e(str, str2);
        }
    }

    public static boolean b(String str) {
        return c.matcher(str).matches();
    }

    public static void a(String str) {
        a(b, str);
    }
}
