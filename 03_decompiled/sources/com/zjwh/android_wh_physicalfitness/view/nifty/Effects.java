package com.zjwh.android_wh_physicalfitness.view.nifty;

import com.zjwh.android_wh_physicalfitness.view.nifty.effects.BaseEffect;
import com.zjwh.android_wh_physicalfitness.view.nifty.effects.Flip;
import com.zjwh.android_wh_physicalfitness.view.nifty.effects.Jelly;
import com.zjwh.android_wh_physicalfitness.view.nifty.effects.Scale;
import com.zjwh.android_wh_physicalfitness.view.nifty.effects.SlideIn;
import com.zjwh.android_wh_physicalfitness.view.nifty.effects.SlideOnTop;
import com.zjwh.android_wh_physicalfitness.view.nifty.effects.Standard;
import com.zjwh.android_wh_physicalfitness.view.nifty.effects.ThumbSlider;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public enum Effects {
    standard(Standard.class),
    slideOnTop(SlideOnTop.class),
    flip(Flip.class),
    slideIn(SlideIn.class),
    jelly(Jelly.class),
    thumbSlider(ThumbSlider.class),
    scale(Scale.class);

    private Class<? extends BaseEffect> effectsClazz;

    Effects(Class mclass) {
        this.effectsClazz = mclass;
    }

    public BaseEffect getAnimator() {
        try {
            return this.effectsClazz.newInstance();
        } catch (ClassCastException unused) {
            throw new Error("Can not init animatorClazz instance");
        } catch (IllegalAccessException unused2) {
            throw new Error("Can not init animatorClazz instance");
        } catch (InstantiationException unused3) {
            throw new Error("Can not init animatorClazz instance");
        }
    }
}
