package com.geetest.gtc4;

import android.app.KeyguardManager;
import android.content.Context;
import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class x1 implements x4 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f4539a;
    public final KeyguardManager b;

    public x1(Context context) {
        this.f4539a = context;
        this.b = (KeyguardManager) context.getSystemService("keyguard");
    }

    @Override // com.geetest.gtc4.x4
    public final boolean a() {
        KeyguardManager keyguardManager;
        if (this.f4539a == null || (keyguardManager = this.b) == null) {
            return false;
        }
        try {
            Object invoke = keyguardManager.getClass().getDeclaredMethod("isSupported", null).invoke(this.b, null);
            Objects.requireNonNull(invoke);
            return ((Boolean) invoke).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.geetest.gtc4.x4
    public final void a(i3 i3Var) {
        if (this.f4539a != null) {
            KeyguardManager keyguardManager = this.b;
            if (keyguardManager == null) {
                new e6("KeyguardManager not found");
                i3Var.b.countDown();
                return;
            }
            try {
                Object invoke = keyguardManager.getClass().getDeclaredMethod("obtainOaid", null).invoke(this.b, null);
                if (invoke != null) {
                    i3Var.f4468a.set(invoke.toString());
                    i3Var.b.countDown();
                    return;
                }
                throw new e6("OAID obtain failed");
            } catch (Exception unused) {
            }
        }
    }
}
