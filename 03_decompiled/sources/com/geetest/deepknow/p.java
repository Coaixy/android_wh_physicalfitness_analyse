package com.geetest.deepknow;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    private static String f4422a = "";

    public static void a(Context context) {
        if (TextUtils.isEmpty(f4422a)) {
            try {
                File externalFilesDir = context.getExternalFilesDir(null);
                if (externalFilesDir == null) {
                    externalFilesDir = context.getFilesDir();
                }
                f4422a = externalFilesDir.getAbsolutePath();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static boolean b() {
        return "mounted".equals(Environment.getExternalStorageState());
    }

    public static String a() {
        return f4422a;
    }
}
