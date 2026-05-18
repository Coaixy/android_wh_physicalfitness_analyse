package com.kwad.components.core.innerEc.live.widget;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class o extends CharacterStyle {
    private int EY;
    private boolean aae;
    private float mRadius = 3.0f;
    private float aac = 0.0f;
    private float aad = 3.0f;

    public o(float f, float f2, float f3, int i) {
        this.EY = i;
    }

    public final void aO(boolean z) {
        this.aae = true;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        if (this.aae) {
            textPaint.setShadowLayer(this.mRadius, this.aac, this.aad, this.EY);
        }
    }
}
