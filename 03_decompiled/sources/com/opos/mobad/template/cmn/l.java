package com.opos.mobad.template.cmn;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.widget.ImageView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class l extends ImageView {

    /* renamed from: a, reason: collision with root package name */
    private float f8850a;
    private float b;
    private Bitmap c;

    public l(Context context) {
        super(context);
        this.f8850a = 0.0f;
        this.b = 0.0f;
    }

    public void a(int i) {
        this.f8850a = i;
        invalidate();
    }

    public void b(int i) {
        this.b = i;
    }

    @Override // android.widget.ImageView, android.view.View
    @TargetApi(21)
    public void onDraw(Canvas canvas) {
        Bitmap createBitmap;
        Canvas canvas2;
        float f = this.f8850a;
        if (f <= 0.0f) {
            super.onDraw(canvas);
            return;
        }
        if (f * 2.0f >= getWidth() || this.f8850a * 2.0f >= getHeight()) {
            return;
        }
        Bitmap bitmap = this.c;
        if (bitmap != null && bitmap.getWidth() == getWidth() && this.c.getHeight() == getHeight()) {
            createBitmap = this.c;
            canvas2 = new Canvas(createBitmap);
            Paint paint = new Paint();
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            paint.setColor(0);
            canvas2.drawPaint(paint);
        } else {
            Bitmap bitmap2 = this.c;
            if (bitmap2 != null) {
                bitmap2.recycle();
                this.c = null;
            }
            createBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            this.c = createBitmap;
            canvas2 = new Canvas(createBitmap);
        }
        super.onDraw(canvas2);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
        float f2 = this.f8850a;
        float width = getWidth() - this.f8850a;
        float height = getHeight() - this.f8850a;
        float f3 = this.b;
        canvas.drawRoundRect(f2, f2, width, height, f3, f3, paint2);
    }
}
