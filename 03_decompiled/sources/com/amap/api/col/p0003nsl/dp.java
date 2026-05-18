package com.amap.api.col.p0003nsl;

import android.graphics.Bitmap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class dp {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f2541a = false;
    private static boolean b = false;
    private static boolean c = false;
    private boolean d = false;
    private int e = 0;
    private int f = 20;

    public static void a(boolean z) {
        f2541a = z;
    }

    public static void b(boolean z) {
        b = z;
    }

    public static void c(boolean z) {
        c = z;
    }

    public static void g() {
        nv.c(new Exception("BlackScreen"), "PureScreenCheckTool", "uploadInfo");
    }

    public final boolean d() {
        return this.d;
    }

    public final void e() {
        this.e++;
    }

    public final boolean f() {
        return this.e >= this.f;
    }

    public static boolean a() {
        return f2541a;
    }

    public static boolean b() {
        return b;
    }

    public static boolean c() {
        return c;
    }

    public final boolean a(Bitmap bitmap) {
        if (bitmap != null) {
            try {
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                int i = -1;
                for (int i2 = (int) (width / 4.0f); i2 < (width * 3) / 4.0f; i2++) {
                    for (int i3 = (int) (height / 4.0f); i3 < (height * 3) / 4.0f; i3++) {
                        int pixel = bitmap.getPixel(i2, i3);
                        if (i == -1) {
                            i = pixel;
                        }
                        if (pixel != i) {
                            return false;
                        }
                        if (pixel != -16777216) {
                            return false;
                        }
                    }
                }
            } finally {
                try {
                } finally {
                }
            }
        }
        return true;
    }
}
