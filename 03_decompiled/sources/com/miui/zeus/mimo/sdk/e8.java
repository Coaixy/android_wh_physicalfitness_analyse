package com.miui.zeus.mimo.sdk;

import android.view.View;
import com.miui.zeus.mimo.sdk.view.component.SixElementsView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class e8 implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SixElementsView f6693a;

    public e8(SixElementsView sixElementsView) {
        this.f6693a = sixElementsView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SixElementsView sixElementsView = this.f6693a;
        SixElementsView.e eVar = sixElementsView.i;
        if (eVar != null) {
            eVar.a(sixElementsView.e);
        }
    }
}
