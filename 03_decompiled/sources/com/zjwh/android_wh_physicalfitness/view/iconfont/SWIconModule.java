package com.zjwh.android_wh_physicalfitness.view.iconfont;

import android.content.Context;
import android.graphics.Typeface;
import com.joanzapata.iconify.Icon;
import com.joanzapata.iconify.IconFontDescriptor;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class SWIconModule implements IconFontDescriptor {
    private final String TTF_FILE = "fonts/swicon.ttf";
    private Typeface typeface = null;

    @Override // com.joanzapata.iconify.IconFontDescriptor
    public Icon[] characters() {
        return SWIcon.values();
    }

    public Typeface getTypeface(Context context) {
        if (this.typeface == null) {
            try {
                this.typeface = Typeface.createFromAsset(context.getAssets(), "fonts/swicon.ttf");
            } catch (Exception unused) {
                return null;
            }
        }
        return this.typeface;
    }

    @Override // com.joanzapata.iconify.IconFontDescriptor
    public String ttfFileName() {
        return "fonts/swicon.ttf";
    }
}
