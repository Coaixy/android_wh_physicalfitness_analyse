package com.opos.mobad.template.cmn;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.ImageView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class v extends ImageView {

    /* renamed from: a, reason: collision with root package name */
    private float f8858a;

    public v(Context context, float f) {
        super(context);
        this.f8858a = f;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        Path path = new Path();
        path.moveTo(this.f8858a, 0.0f);
        path.lineTo(width - this.f8858a, 0.0f);
        path.quadTo(width, 0.0f, width, this.f8858a);
        path.lineTo(width, height - this.f8858a);
        path.quadTo(width, height, width - this.f8858a, height);
        path.lineTo(this.f8858a, height);
        path.quadTo(0.0f, height, 0.0f, height - this.f8858a);
        path.lineTo(0.0f, this.f8858a);
        path.quadTo(0.0f, 0.0f, this.f8858a, 0.0f);
        canvas.clipPath(path);
        super.onDraw(canvas);
    }
}
