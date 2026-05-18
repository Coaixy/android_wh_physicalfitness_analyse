package com.acse.ottn;

import android.content.Context;
import android.content.Intent;
import java.io.ObjectStreamException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class y2 {

    /* renamed from: a, reason: collision with root package name */
    public static y2 f2275a;

    public static y2 a() {
        if (f2275a == null) {
            synchronized (y2.class) {
                try {
                    if (f2275a == null) {
                        f2275a = new y2();
                    }
                } finally {
                }
            }
        }
        return f2275a;
    }

    public final Object b() throws ObjectStreamException {
        return f2275a;
    }

    public void a(Context context) {
        n3.a().a("oaid_permission", Boolean.TRUE);
        context.startActivity(new Intent("android.settings.SETTINGS"));
    }
}
