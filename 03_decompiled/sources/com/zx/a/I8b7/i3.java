package com.zx.a.I8b7;

import android.content.Context;
import android.os.Handler;
import com.zx.a.I8b7.i4;
import com.zx.a.I8b7.s3;
import com.zx.a.I8b7.v3;
import com.zx.module.annotation.Java2C;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class i3 {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f12661a = new AtomicBoolean(false);

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f12662a;

        public a(Context context) {
            this.f12662a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                x3.b(this.f12662a);
                try {
                    i3.a().a();
                } catch (Throwable unused) {
                }
            } catch (Throwable th) {
                r3.a(th, q3.a("ZXCore init failed: "));
                i3.f12661a.set(false);
            }
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public static final i3 f12663a = new i3();
    }

    public static s3 a() {
        Handler handler = v3.f12720a;
        v3 v3Var = v3.a.f12721a;
        if (v3Var.b()) {
            throw new RuntimeException("请先调用 ZXManager.checkPermission() 检查用户是否已授权");
        }
        if (!v3Var.a()) {
            throw new RuntimeException("用户未授权");
        }
        AtomicBoolean atomicBoolean = s3.e;
        return s3.e.f12709a;
    }

    public static final i3 b() {
        if (f12661a.get()) {
            return b.f12663a;
        }
        throw new IllegalStateException("ZXManager not init, should init firstly");
    }

    @Java2C.Method2C
    public native String a(String str, String str2) throws Throwable;

    public static void a(Context context) {
        try {
            if (f12661a.getAndSet(true)) {
                return;
            }
            i4.f.f12665a.f12664a.execute(new a(context));
        } catch (Throwable th) {
            f12661a.set(false);
            y.b("ZXManager.init failed:" + th);
        }
    }
}
