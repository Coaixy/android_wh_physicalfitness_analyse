package com.amap.api.navi.view.nightmode;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.amap.api.col.p0003nsl.ib;
import com.amap.api.col.p0003nsl.in;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class NightModeImageView extends ImageView implements NightMode {
    protected in<NightModeImageView> attrProcessor;

    public NightModeImageView(Context context) {
        super(context);
        init(context, null, 0);
    }

    private void init(Context context, AttributeSet attributeSet, int i) {
        this.attrProcessor = new in<>(context, attributeSet, i, this);
    }

    @Override // com.amap.api.navi.view.nightmode.NightMode
    public void processNightMode(boolean z) {
        this.attrProcessor.a(z);
    }

    public void setDayModeImage(Drawable drawable) {
        this.attrProcessor.a(drawable);
    }

    public void setDayNightModeImageResource(int i, int i2) {
        this.attrProcessor.a(ib.b(getContext()).getDrawable(i));
        this.attrProcessor.b(ib.b(getContext()).getDrawable(i2));
        this.attrProcessor.d();
    }

    public void setNightModeImage(Drawable drawable) {
        this.attrProcessor.b(drawable);
    }

    public NightModeImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context, attributeSet, 0);
    }

    public NightModeImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context, attributeSet, i);
    }
}
