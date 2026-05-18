package com.jd.ad.sdk.jad_n_an;

import android.view.View;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_n_ly implements View.OnClickListener {
    public final /* synthetic */ jad_n_er jad_n_an;

    public jad_n_ly(jad_n_er jad_n_erVar) {
        this.jad_n_an = jad_n_erVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        jad_n_er.jad_n_an(this.jad_n_an, view, true);
    }
}
