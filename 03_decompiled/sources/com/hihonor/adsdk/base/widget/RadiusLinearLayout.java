package com.hihonor.adsdk.base.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.hihonor.adsdk.base.j.k;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class RadiusLinearLayout extends LinearLayout {
    private final k mRadiusHelper;

    public RadiusLinearLayout(@NonNull Context context) {
        super(context);
        this.mRadiusHelper = new k();
        init(context, null, 0);
    }

    private void init(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this.mRadiusHelper.hnadsa(this, context, attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        this.mRadiusHelper.hnadsa(this, canvas);
        super.dispatchDraw(canvas);
    }

    public void setLeftRadius(float f) {
        this.mRadiusHelper.hnadsa(f);
    }

    public void setRadius(float f) {
        this.mRadiusHelper.hnadsb(f);
    }

    public void setRightRadius(float f) {
        this.mRadiusHelper.hnadsc(f);
    }

    public void setTopRadius(float f) {
        this.mRadiusHelper.hnadsd(f);
    }

    public void setRadius(float[] fArr) {
        this.mRadiusHelper.hnadsa(fArr);
    }

    public RadiusLinearLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mRadiusHelper = new k();
        init(context, attributeSet, 0);
    }

    public RadiusLinearLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mRadiusHelper = new k();
        init(context, attributeSet, i);
    }
}
