package com.tianmu.c.m.a.g;

import android.app.KeyguardManager;
import android.content.Context;
import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c implements com.tianmu.c.m.a.c {

    /* renamed from: a, reason: collision with root package name */
    private final Context f10709a;
    private final KeyguardManager b;

    public c(Context context) {
        this.f10709a = context;
        this.b = (KeyguardManager) context.getSystemService("keyguard");
    }

    @Override // com.tianmu.c.m.a.c
    public void a(com.tianmu.c.m.a.b bVar) {
        if (this.f10709a == null || bVar == null) {
            return;
        }
        KeyguardManager keyguardManager = this.b;
        if (keyguardManager == null) {
            bVar.a(new com.tianmu.c.m.a.d("KeyguardManager not found"));
            return;
        }
        try {
            Object invoke = keyguardManager.getClass().getDeclaredMethod("obtainOaid", null).invoke(this.b, null);
            if (invoke == null) {
                throw new com.tianmu.c.m.a.d("OAID obtain failed");
            }
            String obj = invoke.toString();
            com.tianmu.c.m.a.e.a("OAID obtain success: " + obj);
            bVar.a(obj);
        } catch (Exception e) {
            com.tianmu.c.m.a.e.a(e);
        }
    }

    @Override // com.tianmu.c.m.a.c
    public boolean a() {
        KeyguardManager keyguardManager;
        if (this.f10709a == null || (keyguardManager = this.b) == null) {
            return false;
        }
        try {
            Object invoke = keyguardManager.getClass().getDeclaredMethod("isSupported", null).invoke(this.b, null);
            Objects.requireNonNull(invoke);
            return ((Boolean) invoke).booleanValue();
        } catch (Exception e) {
            com.tianmu.c.m.a.e.a(e);
            return false;
        }
    }
}
