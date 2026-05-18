package com.kwad.components.ad.draw.view.playcard;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.e.d.a;
import com.kwad.components.core.t.x;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.n;
import com.kwad.sdk.wrapper.m;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class DrawCardH5 extends FrameLayout implements View.OnClickListener {
    private ValueAnimator gt;
    private a gv;
    private ImageView gw;
    private TextView gx;
    private TextView gy;
    private AdTemplate mAdTemplate;
    private Context mContext;
    private int mHeight;
    private KsLogoView mLogoView;

    public interface a {
        void ba();

        void bb();
    }

    public DrawCardH5(Context context) {
        super(context);
        B(context);
    }

    private void B(Context context) {
        this.mContext = context;
        m.inflate(context, R.layout.ksad_draw_card_h5, this);
        this.gw = (ImageView) findViewById(R.id.ksad_card_close);
        this.gx = (TextView) findViewById(R.id.ksad_card_ad_desc);
        this.gy = (TextView) findViewById(R.id.ksad_card_h5_open_btn);
        this.mLogoView = (KsLogoView) findViewById(R.id.ksad_draw_h5_logo);
    }

    private void bV() {
        d(this.mHeight, 0);
    }

    private void bl() {
        ValueAnimator valueAnimator = this.gt;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.gt.cancel();
        }
    }

    private void d(int i, int i2) {
        bl();
        ValueAnimator b = x.b(this, i, i2);
        this.gt = b;
        b.setInterpolator(new DecelerateInterpolator(2.0f));
        this.gt.setDuration(300L);
        this.gt.start();
    }

    public final void bT() {
        d(0, this.mHeight);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view != this.gw) {
            com.kwad.components.core.e.d.a.a(new a.C0705a(getContext()).aF(this.mAdTemplate).a(new a.b() { // from class: com.kwad.components.ad.draw.view.playcard.DrawCardH5.1
                @Override // com.kwad.components.core.e.d.a.b
                public final void onAdClicked() {
                    if (DrawCardH5.this.gv != null) {
                        DrawCardH5.this.gv.bb();
                    }
                }
            }));
            return;
        }
        bV();
        a aVar = this.gv;
        if (aVar != null) {
            aVar.ba();
        }
    }

    public final void release() {
        bl();
    }

    public final void a(@NonNull AdTemplate adTemplate, a aVar) {
        this.mAdTemplate = adTemplate;
        AdInfo eM = e.eM(adTemplate);
        this.gv = aVar;
        this.gx.setText(com.kwad.sdk.core.response.b.a.ay(eM));
        this.gy.setText(com.kwad.sdk.core.response.b.a.aI(eM));
        this.gw.setOnClickListener(this);
        this.gy.setOnClickListener(this);
        this.mLogoView.bh(adTemplate);
        setOnClickListener(this);
        this.gx.measure(View.MeasureSpec.makeMeasureSpec((n.getScreenWidth(this.mContext) - (com.kwad.sdk.c.a.a.a(this.mContext, 16.0f) * 2)) - (com.kwad.sdk.c.a.a.a(this.mContext, 10.0f) * 2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        this.mHeight = com.kwad.sdk.c.a.a.a(this.mContext, 100.0f) + this.gx.getMeasuredHeight();
    }

    public DrawCardH5(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        B(context);
    }

    public DrawCardH5(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        B(context);
    }
}
