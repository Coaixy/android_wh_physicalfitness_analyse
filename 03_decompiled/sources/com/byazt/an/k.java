package com.byazt.an;

import android.text.TextUtils;
import android.view.View;
import com.byazt.ew.ViewPager;

@com.byazt.od.st(st = {0, 1, 53, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k implements ViewPager.eb {
    public String st;

    public void st(String str) {
        this.st = str;
    }

    @Override // com.byazt.ew.ViewPager.eb
    public void st(View view, float f) {
        if (f < -1.0f || f > 1.0f) {
            view.setAlpha(0.0f);
        } else {
            view.setAlpha(1.0f);
            view.setTranslationX(view.getWidth() * (-f));
            view.setTranslationY(view.getHeight() * f);
        }
        if (TextUtils.equals(this.st, "cube")) {
            float height = f < 0.0f ? view.getHeight() : 0.0f;
            view.setPivotX(view.getWidth() * 0.5f);
            view.setPivotY(height);
            view.setRotationX(f * (-90.0f));
        }
    }
}
