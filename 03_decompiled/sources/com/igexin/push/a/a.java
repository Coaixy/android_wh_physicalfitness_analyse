package com.igexin.push.a;

import android.app.Activity;
import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static volatile a f5994a;

    public static a a() {
        if (f5994a == null) {
            synchronized (a.class) {
                try {
                    if (f5994a == null) {
                        f5994a = new a();
                    }
                } finally {
                }
            }
        }
        return f5994a;
    }

    public static b a(Activity activity) {
        String stringExtra = activity.getIntent().getStringExtra("action");
        if (TextUtils.isEmpty(stringExtra)) {
            activity.finish();
            return null;
        }
        stringExtra.hashCode();
        if (stringExtra.equals(com.igexin.push.core.b.r)) {
            return new g();
        }
        if (stringExtra.equals("com.igexin.action.notification.click")) {
            return new f();
        }
        activity.finish();
        return null;
    }
}
