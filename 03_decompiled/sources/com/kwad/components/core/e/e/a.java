package com.kwad.components.core.e.e;

import android.app.DialogFragment;
import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import com.kwad.components.core.e.d.a;
import com.kwad.sdk.R;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.widget.KSFrameLayout;
import com.kwad.sdk.wrapper.m;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends KSFrameLayout {
    private final DialogFragment QV;
    private final View QW;
    private a.C0705a QX;

    public a(@NonNull Context context, DialogFragment dialogFragment, a.C0705a c0705a) {
        super(context);
        this.QV = dialogFragment;
        this.QX = c0705a;
        m.inflate(context, R.layout.ksad_seconed_confirm_dialog_layout, this);
        this.QW = findViewById(R.id.ksad_second_confirm_root_view);
    }

    private static Presenter bD() {
        Presenter presenter = new Presenter();
        presenter.a(new d());
        return presenter;
    }

    private c qv() {
        c cVar = new c();
        cVar.QV = this.QV;
        cVar.QX = this.QX;
        return cVar;
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    public final void ac() {
        super.ac();
        Presenter bD = bD();
        bD.O(this.QW);
        bD.q(qv());
    }
}
