package com.kwad.components.core.innerEc.live.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import androidx.recyclerview.widget.RecyclerView;
import com.kwad.sdk.R;
import java.util.Locale;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class e extends RecyclerView {
    private boolean Yi;
    private boolean Yj;
    private boolean Yk;
    private boolean Yl;

    public e(Context context) {
        this(context, null);
    }

    private void sQ() {
        if (Build.MANUFACTURER.toLowerCase(Locale.US).contains("meitu")) {
            return;
        }
        boolean z = true;
        setVerticalFadingEdgeEnabled(this.Yi || this.Yj);
        if (!this.Yk && !this.Yl) {
            z = false;
        }
        setHorizontalFadingEdgeEnabled(z);
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (this.Yj) {
            return super.getBottomFadingEdgeStrength();
        }
        return 0.0f;
    }

    @Override // android.view.View
    public float getLeftFadingEdgeStrength() {
        if (this.Yk) {
            return super.getLeftFadingEdgeStrength();
        }
        return 0.0f;
    }

    @Override // android.view.View
    public float getRightFadingEdgeStrength() {
        if (this.Yl) {
            return super.getRightFadingEdgeStrength();
        }
        return 0.0f;
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (this.Yi) {
            return super.getTopFadingEdgeStrength();
        }
        return 0.0f;
    }

    public void setEnableBottomFadingEdge(boolean z) {
        this.Yj = z;
    }

    public void setEnableLeftFadingEdge(boolean z) {
        this.Yk = z;
    }

    public void setEnableRightFadingEdge(boolean z) {
        this.Yl = z;
    }

    public void setEnableTopFadingEdge(boolean z) {
        this.Yi = z;
    }

    public e(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public e(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ksad_CustomFadeEdgeRecyclerView);
        this.Yi = obtainStyledAttributes.getBoolean(R.styleable.ksad_CustomFadeEdgeRecyclerView_ksad_cerv_enableTopFadingEdge, false);
        this.Yj = obtainStyledAttributes.getBoolean(R.styleable.ksad_CustomFadeEdgeRecyclerView_ksad_cerv_enableBottomFadingEdge, false);
        this.Yk = obtainStyledAttributes.getBoolean(R.styleable.ksad_CustomFadeEdgeRecyclerView_ksad_cerv_enableLeftFadingEdge, false);
        this.Yl = obtainStyledAttributes.getBoolean(R.styleable.ksad_CustomFadeEdgeRecyclerView_ksad_cerv_enableRightFadingEdge, false);
        obtainStyledAttributes.recycle();
        sQ();
    }

    public e(Context context, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) {
        super(context, null, 0);
        this.Yi = bool == null ? false : bool.booleanValue();
        this.Yj = bool2 == null ? false : bool2.booleanValue();
        this.Yk = bool3 == null ? false : bool3.booleanValue();
        this.Yl = bool4 != null ? bool4.booleanValue() : false;
        sQ();
    }
}
