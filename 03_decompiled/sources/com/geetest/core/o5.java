package com.geetest.core;

import android.app.KeyguardManager;
import android.content.Context;
import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class o5 implements b5 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f4352a;
    public final KeyguardManager b;

    public o5(Context context) {
        this.f4352a = context;
        this.b = (KeyguardManager) context.getSystemService("keyguard");
    }

    @Override // com.geetest.core.b5
    public boolean a() {
        KeyguardManager keyguardManager;
        if (this.f4352a == null || (keyguardManager = this.b) == null) {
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

    @Override // com.geetest.core.b5
    public void a(a5 a5Var) {
        if (this.f4352a == null || a5Var == null) {
            return;
        }
        KeyguardManager keyguardManager = this.b;
        if (keyguardManager == null) {
            new c5("KeyguardManager not found");
            ((y4) a5Var).b.countDown();
            return;
        }
        try {
            Object invoke = keyguardManager.getClass().getDeclaredMethod("obtainOaid", null).invoke(this.b, null);
            if (invoke != null) {
                ((y4) a5Var).a(invoke.toString());
                return;
            }
            throw new c5("OAID obtain failed");
        } catch (Exception unused) {
        }
    }
}
