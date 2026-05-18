package com.kwad.components.ad.reward.widget.actionbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.e.d.a;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.widget.d;
import com.kwad.sdk.widget.h;
import com.kwad.sdk.wrapper.m;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class ActionBarH5 extends FrameLayout implements d {
    private TextView Ft;
    private a Fu;
    private View Fv;
    private TextView gK;
    private AdTemplate mAdTemplate;

    public interface a {
        void P(boolean z);
    }

    public ActionBarH5(Context context) {
        super(context);
        B(context);
    }

    private void B(Context context) {
        m.inflate(context, R.layout.ksad_video_actionbar_h5, this);
        this.Ft = (TextView) findViewById(R.id.ksad_h5_ad_desc);
        this.gK = (TextView) findViewById(R.id.ksad_h5_open_btn);
        this.Fv = findViewById(R.id.ksad_download_bar_cover);
    }

    private void d(View view, final boolean z) {
        com.kwad.components.core.e.d.a.a(new a.C0705a(view.getContext()).aF(this.mAdTemplate).aD(view == this.Fv ? 1 : 2).a(new a.b() { // from class: com.kwad.components.ad.reward.widget.actionbar.ActionBarH5.1
            @Override // com.kwad.components.core.e.d.a.b
            public final void onAdClicked() {
                if (ActionBarH5.this.Fu != null) {
                    ActionBarH5.this.Fu.P(z);
                }
            }
        }));
    }

    @Override // com.kwad.sdk.widget.d
    public final void b(View view) {
        if (com.kwad.sdk.core.response.b.d.eB(this.mAdTemplate)) {
            d(view, false);
        }
    }

    public final void a(@NonNull AdTemplate adTemplate, a aVar) {
        this.mAdTemplate = adTemplate;
        this.Fu = aVar;
        AdInfo eM = e.eM(adTemplate);
        this.Ft.setText(com.kwad.sdk.core.response.b.a.ay(eM));
        this.gK.setText(com.kwad.sdk.core.response.b.a.aI(eM));
        setClickable(true);
        this.Fv.setClickable(true);
        new h(this.Fv, this);
        new h(this, this);
    }

    public ActionBarH5(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        B(context);
    }

    public ActionBarH5(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        B(context);
    }

    @Override // com.kwad.sdk.widget.d
    public final void a(View view) {
        d(view, true);
    }
}
