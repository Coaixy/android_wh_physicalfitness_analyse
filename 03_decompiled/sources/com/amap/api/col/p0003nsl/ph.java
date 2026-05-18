package com.amap.api.col.p0003nsl;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class ph {

    /* renamed from: a, reason: collision with root package name */
    private Context f3089a;
    private mr b;
    private String c;

    public ph(Context context, mr mrVar, String str) {
        this.f3089a = context.getApplicationContext();
        this.b = mrVar;
        this.c = str;
    }

    public final byte[] a() {
        return ms.a(a(this.f3089a, this.b, this.c));
    }

    private static String a(Context context, mr mrVar, String str) {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append("\"sdkversion\":\"");
            sb.append(mrVar.c());
            sb.append("\",\"product\":\"");
            sb.append(mrVar.a());
            sb.append("\",\"nt\":\"");
            sb.append(mj.c(context));
            sb.append("\",\"details\":");
            sb.append(str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return sb.toString();
    }
}
