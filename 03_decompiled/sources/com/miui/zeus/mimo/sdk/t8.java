package com.miui.zeus.mimo.sdk;

import android.content.Intent;
import android.os.IInterface;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class t8 extends x8 {
    public final /* synthetic */ Intent c;
    public final /* synthetic */ r8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t8(r8 r8Var, String str, String str2, Intent intent) {
        super(str, str2);
        this.d = r8Var;
        this.c = intent;
    }

    @Override // com.miui.zeus.mimo.sdk.x8
    public void a() {
        r8 r8Var = this.d;
        r8Var.getClass();
        r8Var.c = null;
        r8 r8Var2 = this.d;
        S s = r8Var2.c;
        if (s != 0) {
            r8.a(r8Var2, (IInterface) s);
        } else {
            if (r8Var2.f6859a.bindService(this.c, r8Var2, 1)) {
                return;
            }
            this.d.getClass();
        }
    }
}
