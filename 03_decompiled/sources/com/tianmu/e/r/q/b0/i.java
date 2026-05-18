package com.tianmu.e.r.q.b0;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    private final int f10919a;
    private final int b;
    private final Context c;
    private final int d;

    public static final class a {
        static final int i = 1;

        /* renamed from: a, reason: collision with root package name */
        final Context f10920a;
        ActivityManager b;
        c c;
        float d;
        float e = 2.0f;
        float f = 0.4f;
        float g = 0.33f;
        int h = 4194304;

        public a(Context context) {
            this.d = i;
            this.f10920a = context;
            this.b = (ActivityManager) context.getSystemService("activity");
            this.c = new b(context.getResources().getDisplayMetrics());
            if (i.a(this.b)) {
                this.d = 0.0f;
            }
        }

        public i a() {
            return new i(this);
        }
    }

    public static final class b implements c {

        /* renamed from: a, reason: collision with root package name */
        private final DisplayMetrics f10921a;

        public b(DisplayMetrics displayMetrics) {
            this.f10921a = displayMetrics;
        }

        @Override // com.tianmu.e.r.q.b0.i.c
        public int a() {
            return this.f10921a.heightPixels;
        }

        @Override // com.tianmu.e.r.q.b0.i.c
        public int b() {
            return this.f10921a.widthPixels;
        }
    }

    public interface c {
        int a();

        int b();
    }

    public i(a aVar) {
        this.c = aVar.f10920a;
        int i = a(aVar.b) ? aVar.h / 2 : aVar.h;
        this.d = i;
        int a2 = a(aVar.b, aVar.f, aVar.g);
        float b2 = aVar.c.b() * aVar.c.a() * 4;
        int round = Math.round(aVar.d * b2);
        int round2 = Math.round(b2 * aVar.e);
        int i2 = a2 - i;
        int i3 = round2 + round;
        if (i3 <= i2) {
            this.b = round2;
            this.f10919a = round;
        } else {
            float f = i2;
            float f2 = aVar.d;
            float f3 = aVar.e;
            float f4 = f / (f2 + f3);
            this.b = Math.round(f3 * f4);
            this.f10919a = Math.round(f4 * aVar.d);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Calculation complete, Calculated memory cache size: ");
            sb.append(a(this.b));
            sb.append(", pool size: ");
            sb.append(a(this.f10919a));
            sb.append(", byte array size: ");
            sb.append(a(i));
            sb.append(", memory class limited? ");
            sb.append(i3 > a2);
            sb.append(", max size: ");
            sb.append(a(a2));
            sb.append(", memoryClass: ");
            sb.append(aVar.b.getMemoryClass());
            sb.append(", isLowMemoryDevice: ");
            sb.append(a(aVar.b));
        }
    }

    public int a() {
        return this.d;
    }

    public int b() {
        return this.f10919a;
    }

    public int c() {
        return this.b;
    }

    private static int a(ActivityManager activityManager, float f, float f2) {
        float memoryClass = activityManager.getMemoryClass() * 1048576;
        if (a(activityManager)) {
            f = f2;
        }
        return Math.round(memoryClass * f);
    }

    private String a(int i) {
        return Formatter.formatFileSize(this.c, i);
    }

    @TargetApi(19)
    public static boolean a(ActivityManager activityManager) {
        return activityManager.isLowRamDevice();
    }
}
