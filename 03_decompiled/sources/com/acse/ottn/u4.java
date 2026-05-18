package com.acse.ottn;

import android.os.Build;
import android.view.View;
import android.view.animation.Interpolator;
import com.acse.ottn.j;
import java.util.WeakHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class u4 {

    /* renamed from: a, reason: collision with root package name */
    public static final WeakHashMap<View, u4> f2241a = new WeakHashMap<>(0);

    public static u4 a(View view) {
        WeakHashMap<View, u4> weakHashMap = f2241a;
        u4 u4Var = weakHashMap.get(view);
        if (u4Var == null) {
            int intValue = Integer.valueOf(Build.VERSION.SDK).intValue();
            u4Var = intValue >= 14 ? new w4(view) : intValue >= 11 ? new v4(view) : new x4(view);
            weakHashMap.put(view, u4Var);
        }
        return u4Var;
    }

    public abstract u4 a(float f);

    public abstract u4 a(long j);

    public abstract u4 a(Interpolator interpolator);

    public abstract u4 a(j.a aVar);

    public abstract void a();

    public abstract long b();

    public abstract u4 b(float f);

    public abstract u4 b(long j);

    public abstract long c();

    public abstract u4 c(float f);

    public abstract u4 d(float f);

    public abstract void d();

    public abstract u4 e(float f);

    public abstract u4 f(float f);

    public abstract u4 g(float f);

    public abstract u4 h(float f);

    public abstract u4 i(float f);

    public abstract u4 j(float f);

    public abstract u4 k(float f);

    public abstract u4 l(float f);

    public abstract u4 m(float f);

    public abstract u4 n(float f);

    public abstract u4 o(float f);

    public abstract u4 p(float f);

    public abstract u4 q(float f);

    public abstract u4 r(float f);

    public abstract u4 s(float f);

    public abstract u4 t(float f);
}
