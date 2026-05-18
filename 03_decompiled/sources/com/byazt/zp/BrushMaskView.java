package com.byazt.zp;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import com.byazt.hd.ax;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.component.sdk.annotation.RequiresApi;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 1418})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class BrushMaskView extends View {
    public static final String st = "BrushMaskView";
    public Paint dm;
    public Paint eb;
    public Paint ix;
    public Canvas k;
    public Bitmap l;
    public Paint mi;
    public BitmapDrawable re;

    private void st(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        try {
            Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            this.l = createBitmap;
            Canvas canvas = this.k;
            if (canvas == null) {
                this.k = new Canvas(this.l);
            } else {
                canvas.setBitmap(createBitmap);
            }
            this.k.drawRoundRect(new RectF(0.0f, 0.0f, i, i2), 120.0f, 120.0f, this.ix);
            if (this.re != null) {
                this.re.setBounds(new Rect(0, 0, i, i2));
                this.re.draw(this.k);
            }
        } catch (Exception e) {
            ax.k(st, e.getMessage());
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Bitmap bitmap = this.l;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.eb);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(st(i), st(i2));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        st(i, i2);
    }

    public void setEraserSize(float f) {
        this.mi.setStrokeWidth(f);
        this.dm.setStrokeWidth(f);
    }

    public void setMaskColor(int i) {
        this.ix.setColor(i);
    }

    @RequiresApi(api = 21)
    public void setWatermark(int i) {
        if (i == -1) {
            this.re = null;
        } else {
            this.re = new BitmapDrawable(BitmapFactory.decodeResource(getResources(), i));
        }
    }

    private int st(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == 1073741824) {
            return size;
        }
        if (mode == Integer.MIN_VALUE) {
            return Math.min(0, size);
        }
        return 0;
    }
}
