package com.tencent.open.b;

import android.content.Context;
import android.text.TextUtils;
import android.view.WindowManager;
import java.util.Locale;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private static String f10030a;
    private static String b;

    public static String a(Context context) {
        if (!TextUtils.isEmpty(f10030a)) {
            return f10030a;
        }
        if (context == null) {
            return "";
        }
        f10030a = "";
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null) {
            f10030a = windowManager.getDefaultDisplay().getWidth() + "x" + windowManager.getDefaultDisplay().getHeight();
        }
        return f10030a;
    }

    public static String a() {
        return Locale.getDefault().getLanguage();
    }
}
