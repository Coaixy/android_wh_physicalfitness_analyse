package com.miui.zeus.mimo.sdk;

import android.view.View;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.j7;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class m7 implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j7 f6803a;

    public m7(j7 j7Var) {
        this.f6803a = j7Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        j7 j7Var = this.f6803a;
        j7.d dVar = j7Var.g;
        if (dVar != null) {
            dVar.a(ClickAreaType.TYPE_MOD, j7Var.mViewEventInfo);
        }
    }
}
