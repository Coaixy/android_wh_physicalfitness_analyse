package com.byazt.ka;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.autonavi.base.amap.mapcore.tools.GLMapStaticValue;
import com.byazt.od.st;

@st(st = {0, 1, 160, GLMapStaticValue.AM_PARAMETERNAME_NIGHT})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class TTLoadingProgressBar extends LinearLayout {
    public ImageView ix;
    public View l;
    public View st;

    private int st(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public View getProgressBar() {
        return this.st;
    }

    public ImageView getProgressIcon() {
        return this.ix;
    }

    public void setProgress(int i) {
        if (this.ix.getVisibility() == 0 && i > 3) {
            ((LinearLayout.LayoutParams) this.ix.getLayoutParams()).leftMargin = st(this.st.getContext(), -7.0f);
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.st.getLayoutParams();
        float f = i / 100.0f;
        layoutParams.weight = f;
        this.st.setLayoutParams(layoutParams);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.l.getLayoutParams();
        layoutParams2.weight = 1.0f - f;
        this.l.setLayoutParams(layoutParams2);
        requestLayout();
    }
}
