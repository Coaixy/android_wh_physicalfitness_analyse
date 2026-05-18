package com.tianmu.b;

import android.content.Context;
import com.tianmu.apilib.api.b;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {
    private static volatile a b;

    /* renamed from: a, reason: collision with root package name */
    private b f10333a = new com.tianmu.apilib.api.a();

    private a() {
    }

    public static a a() {
        if (b == null) {
            synchronized (a.class) {
                try {
                    if (b == null) {
                        b = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public void a(String str, long j) {
        b bVar = this.f10333a;
        if (bVar != null) {
            bVar.a(str, j);
        }
    }

    public boolean a(Context context, String str, String str2) {
        boolean z;
        synchronized (this) {
            b bVar = this.f10333a;
            if (bVar != null) {
                z = bVar.a(context, str, str2);
            }
        }
        return z;
    }

    public boolean a(String str) {
        b bVar = this.f10333a;
        return bVar != null && bVar.a(str);
    }
}
