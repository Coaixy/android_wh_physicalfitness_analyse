package com.yfanads.android.oaid.impl;

import android.app.KeyguardManager;
import android.content.Context;
import com.yfanads.android.utils.YFLog;
import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class c implements com.yfanads.android.oaid.ifs.b {

    /* renamed from: a, reason: collision with root package name */
    public final Context f12544a;
    public final KeyguardManager b;

    public c(Context context) {
        this.f12544a = context;
        this.b = (KeyguardManager) context.getSystemService("keyguard");
    }

    @Override // com.yfanads.android.oaid.ifs.b
    public final boolean a() {
        KeyguardManager keyguardManager;
        if (this.f12544a == null || (keyguardManager = this.b) == null) {
            return false;
        }
        try {
            Object invoke = keyguardManager.getClass().getDeclaredMethod("isSupported", null).invoke(this.b, null);
            Objects.requireNonNull(invoke);
            return ((Boolean) invoke).booleanValue();
        } catch (Exception e) {
            YFLog.debug("supported " + e.getMessage());
            return false;
        }
    }

    @Override // com.yfanads.android.oaid.ifs.b
    public final void a(com.yfanads.android.oaid.ifs.a aVar) {
        if (this.f12544a != null) {
            KeyguardManager keyguardManager = this.b;
            if (keyguardManager == null) {
                aVar.onOAIDGetFail(new com.yfanads.android.oaid.a("KeyguardManager not found"));
                return;
            }
            try {
                Object invoke = keyguardManager.getClass().getDeclaredMethod("obtainOaid", null).invoke(this.b, null);
                if (invoke != null) {
                    String obj = invoke.toString();
                    YFLog.debug("OAID obtain success: " + obj);
                    aVar.onOAIDGetSuccess(obj);
                    return;
                }
                throw new com.yfanads.android.oaid.a("OAID obtain failed");
            } catch (Exception e) {
                YFLog.debug("" + e.getMessage());
            }
        }
    }
}
