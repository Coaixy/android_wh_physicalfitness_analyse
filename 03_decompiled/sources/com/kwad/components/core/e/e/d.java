package com.kwad.components.core.e.e;

import android.annotation.SuppressLint;
import android.view.View;
import android.widget.TextView;
import com.kwad.sdk.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d extends b implements View.OnClickListener {
    private TextView QZ;
    private TextView Ra;
    private TextView um;

    @Override // com.kwad.components.core.e.e.b, com.kwad.sdk.mvp.Presenter
    @SuppressLint({"SetTextI18n"})
    public final void at() {
        super.at();
        if (this.QY.QX.pC() == 1) {
            this.um.setText("即将打开" + com.kwad.sdk.core.response.b.a.cr(this.mAdInfo));
        } else if (this.QY.QX.pC() == 2) {
            this.um.setText("即将打开第三方页面");
        }
        com.kwad.sdk.c.a.a.a(this, this.QZ, this.Ra);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.QY.QX.ao(true);
        this.QY.QV.dismiss();
        if (view == this.QZ) {
            com.kwad.components.core.e.d.a.a(this.QY.QX);
            com.kwad.sdk.core.adlog.c.s(this.QY.QX.getAdTemplate(), 230);
        } else if (view == this.Ra) {
            com.kwad.sdk.core.adlog.c.s(this.QY.QX.getAdTemplate(), 231);
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.um = (TextView) findViewById(R.id.ksad_second_confirm_content_view);
        this.QZ = (TextView) findViewById(R.id.ksad_second_confirm_ensure);
        this.Ra = (TextView) findViewById(R.id.ksad_second_confirm_cancle);
    }
}
