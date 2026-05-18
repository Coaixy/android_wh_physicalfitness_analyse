package com.zx.a.I8b7;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.zx.module.annotation.Java2C;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import org.json.JSONArray;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class f2 {
    @Java2C.Method2C
    public static native String a(String str) throws NoSuchAlgorithmException, InvalidKeyException;

    public static JSONArray a() {
        Bundle b;
        JSONArray jSONArray = new JSONArray();
        try {
            b = b(x3.f12732a);
        } catch (PackageManager.NameNotFoundException e) {
            c3.a(e);
        }
        if (b == null) {
            return jSONArray;
        }
        for (String str : b.keySet()) {
            if (str.startsWith("ZX_APPID_")) {
                String string = b.getString(str);
                if (!TextUtils.isEmpty(string)) {
                    jSONArray.put(string);
                }
            }
        }
        return jSONArray;
    }

    public static Bundle b(Context context) throws PackageManager.NameNotFoundException {
        if (x3.L == null) {
            PackageManager d = j4.d(context.getApplicationContext());
            if (TextUtils.isEmpty(x3.g)) {
                x3.g = context.getPackageName();
            }
            x3.L = d.getApplicationInfo(x3.g, 128).metaData;
        }
        return x3.L;
    }

    @Java2C.Method2C
    private static native String b();

    public static void c(Context context) {
        try {
            x3.e = b(context).getString("ZX_CHANNEL_ID");
            c3.a("initChannelId: , channelId = '" + x3.e + "'");
        } catch (Exception e) {
            c3.a(e);
        }
    }

    public static String a(Context context) throws Exception {
        String str;
        if (!TextUtils.isEmpty(x3.f)) {
            return x3.f.trim();
        }
        if (context != null) {
            try {
                str = b(context).getString("ZX_APPID");
            } catch (Exception e) {
                c3.a(e);
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                if (x3.e == null) {
                    c(context);
                }
                if (!TextUtils.isEmpty(x3.e)) {
                    if (TextUtils.isEmpty(x3.g)) {
                        x3.g = context.getPackageName();
                    }
                    str = a(x3.g);
                } else {
                    throw new IllegalStateException("ZX_APPID not found");
                }
            }
            return str.trim();
        }
        throw new RuntimeException("context not provided, cannot be null");
    }
}
