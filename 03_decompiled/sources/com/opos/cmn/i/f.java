package com.opos.cmn.i;

import android.content.Context;
import android.text.TextUtils;
import java.util.UUID;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private static String f7500a = "getCryptByKey";
    private static String b;

    public static final String a() {
        return UUID.randomUUID().toString();
    }

    private static final String b() {
        String a2 = m.a("sys.serialnumber");
        return TextUtils.isEmpty(a2) ? m.a("ril.serialnumber") : a2;
    }

    private static final String c() {
        return m.a("gsm.serial");
    }

    private static final String d() {
        return m.a("vendor.gsm.serial");
    }

    public static final String a(Context context) {
        if (!TextUtils.isEmpty(b)) {
            return b;
        }
        try {
            String c = c();
            if (TextUtils.isEmpty(c)) {
                c = d();
            }
            if (TextUtils.isEmpty(c)) {
                c = b();
            }
            if (TextUtils.isEmpty(c)) {
                return "";
            }
            b = c;
            return c;
        } catch (Exception e) {
            com.opos.cmn.an.f.a.b("", "", e);
            return "";
        }
    }
}
