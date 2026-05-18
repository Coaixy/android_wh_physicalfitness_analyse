package com.miui.zeus.mimo.sdk;

import android.util.Log;
import com.google.common.base.Ascii;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class l9 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public String f6795a;
    public String b;

    public l9(String str, String str2) {
        this(str, str2, false);
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Throwable th) {
            Log.e(h9.a(this.f6795a), String.format(ijiami_1011.s.s.s.d(new byte[]{114, 114, 73, 109, 90, 67, 14, Ascii.DC2, 83, 82, 91, 3, 112, 87, 17, 94, 90, 69, 51, 16, 92, 94, 86, 4, 95, 83, 68, 84, 87, 66, Ascii.DC2, 4, 85, 85, 13, 70, Ascii.SYN, 69}, "36d921"), this.b), th);
        }
    }

    public l9(String str, String str2, boolean z) {
        this.f6795a = str == null ? "" : str;
        this.b = str2 == null ? "" : str2;
    }
}
