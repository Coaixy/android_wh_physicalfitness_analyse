package com.kwad.components.ad.interstitial.aggregate;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.ViewPager;
import com.kwad.components.ad.interstitial.h.c;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.wrapper.m;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class InterstitialAggregateManualTipsView extends LinearLayout implements View.OnClickListener {
    private TransViewPager li;
    private int lo;
    private ImageView lu;
    private ImageView lv;
    private ImageView lw;
    private int lx;
    private final ViewPager.OnPageChangeListener ly;
    private AdTemplate mAdTemplate;
    private final Context mContext;

    public InterstitialAggregateManualTipsView(Context context) {
        this(context, null);
    }

    private void dF() {
        int i = this.lx;
        if (i < this.lo - 1) {
            this.li.setCurrentItem(i + 1, true);
        }
    }

    private void initView() {
        m.inflate(this.mContext, R.layout.ksad_interstitial_aggregate_manual_tips, this);
        this.lu = (ImageView) findViewById(R.id.ksad_interstitial_aggregate_cut);
        this.lv = (ImageView) findViewById(R.id.ksad_interstitial_aggregate_refresh);
        ImageView imageView = (ImageView) findViewById(R.id.ksad_interstitial_aggregate_convert);
        this.lw = imageView;
        com.kwad.sdk.c.a.a.a(this, this.lu, this.lv, imageView);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        c J;
        if (view.equals(this.lu)) {
            dF();
            com.kwad.sdk.core.adlog.c.s(this.mAdTemplate, 162);
        } else if (view.equals(this.lv)) {
            dF();
            com.kwad.sdk.core.adlog.c.s(this.mAdTemplate, 36);
        } else {
            if (!view.equals(this.lw) || (J = this.li.J(this.lx)) == null) {
                return;
            }
            J.fe();
        }
    }

    public InterstitialAggregateManualTipsView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public InterstitialAggregateManualTipsView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.ly = new ViewPager.SimpleOnPageChangeListener() { // from class: com.kwad.components.ad.interstitial.aggregate.InterstitialAggregateManualTipsView.1
            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i2) {
                InterstitialAggregateManualTipsView.this.lx = i2;
                if (InterstitialAggregateManualTipsView.this.lx == InterstitialAggregateManualTipsView.this.lo - 1) {
                    InterstitialAggregateManualTipsView.this.lu.setAlpha(0.5f);
                    InterstitialAggregateManualTipsView.this.lv.setAlpha(0.5f);
                } else {
                    InterstitialAggregateManualTipsView.this.lu.setAlpha(1.0f);
                    InterstitialAggregateManualTipsView.this.lv.setAlpha(1.0f);
                }
            }
        };
        this.mContext = context;
        initView();
    }
}
