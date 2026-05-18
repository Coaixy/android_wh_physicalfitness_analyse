package com.tianmu.c.r.b.b;

import android.content.res.AssetFileDescriptor;
import android.view.Surface;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    protected InterfaceC1104a f10809a;

    /* renamed from: com.tianmu.c.r.b.b.a$a, reason: collision with other inner class name */
    public interface InterfaceC1104a {
        void a();

        void a(int i, int i2);

        void b();

        void b(int i, int i2);

        void e();
    }

    public abstract int a();

    public abstract void a(float f);

    public abstract void a(float f, float f2);

    public abstract void a(long j);

    public abstract void a(AssetFileDescriptor assetFileDescriptor);

    public abstract void a(Surface surface);

    public void a(InterfaceC1104a interfaceC1104a) {
        this.f10809a = interfaceC1104a;
    }

    public abstract void a(String str, Map<String, String> map);

    public abstract void a(boolean z);

    public abstract long b();

    public abstract long c();

    public abstract float d();

    public abstract long e();

    public abstract void f();

    public abstract boolean g();

    public abstract void h();

    public abstract void i();

    public abstract void j();

    public abstract void k();

    public abstract void l();

    public abstract void m();
}
