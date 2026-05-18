package com.amap.api.navi.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.PaintFlagsDrawFilter;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.amap.api.col.p0003nsl.ib;
import com.amap.api.navi.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class DirectionView extends ImageView {
    private int height;
    private Bitmap mDirectionBitmap;
    private int mLastAngle;
    private PaintFlagsDrawFilter mPaintFlagsDrawFilter;
    private int width;

    public DirectionView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        try {
            Bitmap decodeResource = BitmapFactory.decodeResource(ib.b(context), R.drawable.amap_navi_over_data_yaw_icon);
            this.mDirectionBitmap = decodeResource;
            setImageBitmap(decodeResource);
            this.mPaintFlagsDrawFilter = new PaintFlagsDrawFilter(0, 3);
            this.width = this.mDirectionBitmap.getWidth();
            this.height = this.mDirectionBitmap.getHeight();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public Bitmap getDirectionBitmap() {
        return this.mDirectionBitmap;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        try {
            getImageMatrix().setRotate(this.mLastAngle, this.width / 2.0f, this.height / 2.0f);
            canvas.setDrawFilter(this.mPaintFlagsDrawFilter);
            super.onDraw(canvas);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void recycleResource() {
        try {
            Bitmap bitmap = this.mDirectionBitmap;
            if (bitmap != null) {
                bitmap.recycle();
                this.mDirectionBitmap = null;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setDirectionBitmap(Bitmap bitmap) {
        this.mDirectionBitmap = bitmap;
        setImageBitmap(bitmap);
    }

    public void setRotate(float f) {
        try {
            int i = (int) f;
            if (this.mLastAngle == i) {
                return;
            }
            this.mLastAngle = i;
            invalidate();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public DirectionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DirectionView(Context context) {
        this(context, null);
    }
}
