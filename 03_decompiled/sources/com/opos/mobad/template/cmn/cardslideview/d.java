package com.opos.mobad.template.cmn.cardslideview;

import android.view.View;
import androidx.annotation.NonNull;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class d implements g {
    @Override // com.opos.mobad.template.cmn.cardslideview.g
    public void transformPage(@NonNull View view, float f, int i) {
        float height;
        if (i == 0) {
            if (f > 0.0f) {
                view.setPivotX(view.getWidth());
            } else {
                view.setPivotX(0.0f);
            }
            height = view.getHeight() / 2.0f;
        } else {
            if (f <= 0.0f) {
                view.setPivotX(view.getWidth() / 2.0f);
                view.setPivotY(0.0f);
                float min = 1.0f - (Math.min(Math.abs(f), 2.0f) / 2.0f);
                float f2 = (0.2f * min) + 0.8f;
                view.setScaleX(f2);
                view.setScaleY(f2);
                view.setAlpha((float) Math.pow(min, 0.8d));
            }
            view.setPivotX(view.getWidth() / 2.0f);
            height = view.getHeight();
        }
        view.setPivotY(height);
        float min2 = 1.0f - (Math.min(Math.abs(f), 2.0f) / 2.0f);
        float f22 = (0.2f * min2) + 0.8f;
        view.setScaleX(f22);
        view.setScaleY(f22);
        view.setAlpha((float) Math.pow(min2, 0.8d));
    }
}
