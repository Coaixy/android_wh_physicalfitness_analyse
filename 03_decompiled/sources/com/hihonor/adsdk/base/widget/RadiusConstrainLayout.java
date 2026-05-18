package com.hihonor.adsdk.base.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.hihonor.adsdk.base.j.k;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class RadiusConstrainLayout extends ConstraintLayout {
    private final k hnadsd;

    public RadiusConstrainLayout(@NonNull Context context) {
        super(context);
        this.hnadsd = new k();
        hnadsa(context, null, 0);
    }

    private void hnadsa(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this.hnadsd.hnadsa(this, context, attributeSet);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        this.hnadsd.hnadsa(this, canvas);
        super.dispatchDraw(canvas);
    }

    public void setLeftRadius(float f) {
        this.hnadsd.hnadsa(f);
    }

    public void setRadius(float f) {
        this.hnadsd.hnadsb(f);
    }

    public void setRightRadius(float f) {
        this.hnadsd.hnadsc(f);
    }

    public void setTopRadius(float f) {
        this.hnadsd.hnadsd(f);
    }

    public void setRadius(float[] fArr) {
        this.hnadsd.hnadsa(fArr);
    }

    public RadiusConstrainLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.hnadsd = new k();
        hnadsa(context, attributeSet, 0);
    }

    public RadiusConstrainLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.hnadsd = new k();
        hnadsa(context, attributeSet, i);
    }
}
