package com.kwad.components.ad.interstitial.aggregate;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.ad.interstitial.h.c;
import com.kwad.sdk.widget.f;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class TransViewPager extends f {
    private float lA;

    @SlideType
    private int lB;
    private Map<Integer, c> map;

    public TransViewPager(@NonNull Context context) {
        this(context, null);
    }

    private void a(View view, View view2, float f) {
        if (this.lB == 0 && f != 0.0f) {
            float f2 = this.lA;
            if (f2 != 0.0f) {
                if (f > f2) {
                    this.lB = 1;
                } else {
                    this.lB = 2;
                }
            }
        }
        if (this.lB == 1 && view2 != null) {
            if (f > 0.5d || f <= 0.0f) {
                view2.setTranslationX((1.0f - f) * 240.0f);
            } else {
                view2.setTranslationX(240.0f * f);
            }
        }
        if (this.lB == 2 && view != null) {
            if (f > 0.5d || f < 0.0f) {
                view.setTranslationX((1.0f - f) * (-240.0f));
            } else {
                view.setTranslationX((-240.0f) * f);
            }
        }
        this.lA = f;
        if (f == 0.0f) {
            this.lB = 0;
        }
    }

    public final c J(int i) {
        return this.map.get(Integer.valueOf(i));
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void onPageScrolled(int i, float f, int i2) {
        a(J(i), J(i + 1), f);
        super.onPageScrolled(i, f, i2);
    }

    public TransViewPager(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.map = new HashMap();
        this.lB = 0;
    }

    public final void a(int i, c cVar) {
        this.map.put(Integer.valueOf(i), cVar);
    }
}
