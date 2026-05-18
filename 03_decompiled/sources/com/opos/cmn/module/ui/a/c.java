package com.opos.cmn.module.ui.a;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c extends f {
    private float c;

    public c(Context context, float f) {
        super(context);
        this.c = f;
    }

    @Override // com.opos.cmn.module.ui.a.f
    public void a(Canvas canvas, int i, int i2) {
        RectF rectF = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        float f = this.c;
        canvas.drawRoundRect(rectF, f, f, this.f7523a);
    }
}
