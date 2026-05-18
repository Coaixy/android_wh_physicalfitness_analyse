package com.miui.zeus.mimo.sdk;

import android.app.Dialog;
import android.view.View;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.track.info.AdEvent;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class t3 implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MimoAdInfo f6889a;
    public final /* synthetic */ v3 b;

    public t3(v3 v3Var, MimoAdInfo mimoAdInfo) {
        this.b = v3Var;
        this.f6889a = mimoAdInfo;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        b.a(AdEvent.CUSTOM_POPUP_WINDOW_CANCEL, this.f6889a, (i6) null, (f6) null);
        Dialog dialog = this.b.c;
        if (dialog != null) {
            dialog.dismiss();
            this.b.c = null;
        }
    }
}
