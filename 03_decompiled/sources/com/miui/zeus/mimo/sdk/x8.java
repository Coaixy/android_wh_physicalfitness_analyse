package com.miui.zeus.mimo.sdk;

import com.google.common.base.Ascii;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class x8 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public String f6990a;
    public String b;

    public x8() {
        this.f6990a = ijiami_1011.s.s.s.d(new byte[]{50, 94, 74, 89, Ascii.DC4, 80, 3, 9, 87, 115, 86, 19, 1, 94, 76, 100, Ascii.SYN, 95, 15, 4, 80, 92, 82}, "f686c1");
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Throwable th) {
            m.b(this.f6990a, String.format(ijiami_1011.s.s.s.d(new byte[]{60, 83, 71, Ascii.SYN, Ascii.EM, 99, 9, Ascii.ETB, 93, 71, 86, 4, 10, 83, 113, 4, 65, 80, 9, 17, 96, 69, 89, 8, 7, 84, 94, 0, Ascii.DC4, 90, 4, Ascii.SYN, 65, 81, 80, 3, 92, Ascii.SYN, Ascii.ETB, Ascii.SYN}, "f62e47"), this.b), th);
        }
    }

    public x8(String str, String str2) {
        this(str, str2, false);
    }

    public x8(String str, String str2, boolean z) {
        this.f6990a = b.a(str);
        this.b = b.a(str2);
    }
}
