package com.byazt.an;

import android.view.View;
import com.byazt.ew.ViewPager;

@com.byazt.od.st(st = {0, 1, 53, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st implements ViewPager.eb {
    @Override // com.byazt.ew.ViewPager.eb
    public void st(View view, float f) {
        view.setPivotX(f < 0.0f ? view.getWidth() : 0.0f);
        view.setPivotY(view.getHeight() * 0.5f);
        view.setRotationY(f * 90.0f);
    }
}
