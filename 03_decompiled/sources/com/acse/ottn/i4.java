package com.acse.ottn;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class i4 {

    /* renamed from: a, reason: collision with root package name */
    public static i4 f2035a;

    public static i4 a() {
        if (f2035a == null) {
            synchronized (i4.class) {
                try {
                    if (f2035a == null) {
                        f2035a = new i4();
                    }
                } finally {
                }
            }
        }
        return f2035a;
    }

    public void a(Context context, String str) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", str);
        context.startActivity(Intent.createChooser(intent, str));
    }

    public static void a(Context context, Uri uri, String str) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("image/png");
        intent.putExtra("android.intent.extra.STREAM", uri);
        context.startActivity(Intent.createChooser(intent, str));
    }
}
