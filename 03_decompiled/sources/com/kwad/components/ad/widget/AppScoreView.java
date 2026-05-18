package com.kwad.components.ad.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.kwad.sdk.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class AppScoreView extends LinearLayout {
    private ImageView Nq;
    private ImageView Nr;

    public AppScoreView(Context context) {
        this(context, null);
    }

    private void initView() {
        View.inflate(getContext(), R.layout.ksad_app_score, this);
        this.Nq = (ImageView) findViewById(R.id.ksad_score_fourth);
        this.Nr = (ImageView) findViewById(R.id.ksad_score_fifth);
    }

    public void setScore(float f) {
        double d = f;
        if (d > 4.5d) {
            this.Nq.setImageResource(R.drawable.ksad_star_checked);
            this.Nr.setImageResource(R.drawable.ksad_star_checked);
            return;
        }
        if (d > 4.0d) {
            this.Nq.setImageResource(R.drawable.ksad_star_checked);
            this.Nr.setImageResource(R.drawable.ksad_star_half);
            return;
        }
        if (d > 3.5d) {
            this.Nq.setImageResource(R.drawable.ksad_star_checked);
            this.Nr.setImageResource(R.drawable.ksad_star_unchecked);
        } else if (d > 3.0d) {
            this.Nq.setImageResource(R.drawable.ksad_star_half);
            this.Nr.setImageResource(R.drawable.ksad_star_unchecked);
        } else if (d == 3.0d) {
            this.Nq.setImageResource(R.drawable.ksad_star_unchecked);
            this.Nr.setImageResource(R.drawable.ksad_star_unchecked);
        }
    }

    public AppScoreView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppScoreView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }
}
