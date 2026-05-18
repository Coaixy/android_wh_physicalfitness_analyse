package com.amap.api.navi.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.amap.api.col.p0003nsl.nv;
import com.amap.api.navi.AMapHudView;
import com.autonavi.amap.mapcore.tools.GlMapUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class AutoNaviHudMirrorImage extends RelativeLayout {
    private Bitmap hudMirrorBitmap;
    private Canvas hudMirrorCanvas;
    private Matrix hudMirrorMatrix;
    private Paint hudMirrorPaint;
    private AMapHudView mAMapHudView;
    public int mHeight;
    private boolean mIsMirror;
    public int mWidth;

    public AutoNaviHudMirrorImage(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mWidth = GlMapUtil.DEVICE_DISPLAY_DPI_XHIGH;
        this.mHeight = 800;
        this.mIsMirror = false;
        try {
            invalidate();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!this.mIsMirror) {
            canvas.drawColor(-16777216);
            super.dispatchDraw(canvas);
            return;
        }
        if (this.hudMirrorBitmap == null) {
            this.hudMirrorBitmap = Bitmap.createBitmap(this.mWidth, this.mHeight, Bitmap.Config.RGB_565);
        }
        if (this.hudMirrorCanvas == null) {
            this.hudMirrorCanvas = new Canvas(this.hudMirrorBitmap);
        }
        if (this.hudMirrorPaint == null) {
            this.hudMirrorPaint = new Paint();
        }
        if (this.hudMirrorMatrix == null) {
            this.hudMirrorMatrix = new Matrix();
        }
        this.hudMirrorPaint.setAntiAlias(true);
        this.hudMirrorCanvas.drawColor(-16777216);
        super.dispatchDraw(this.hudMirrorCanvas);
        this.hudMirrorMatrix.setScale(1.0f, -1.0f);
        this.hudMirrorMatrix.postTranslate(0.0f, this.mHeight);
        canvas.drawBitmap(this.hudMirrorBitmap, this.hudMirrorMatrix, this.hudMirrorPaint);
    }

    public boolean getMirrorState() {
        return this.mIsMirror;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        try {
            AMapHudView aMapHudView = this.mAMapHudView;
            if (aMapHudView == null) {
                return true;
            }
            aMapHudView.onTouchHudMirrorEvent(motionEvent);
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AutoNaviHudMirrorImage", "onTouchEvent(MotionEvent event)");
            return true;
        }
    }

    public void recycleMirrorBitmap() {
        try {
            Bitmap bitmap = this.hudMirrorBitmap;
            if (bitmap != null) {
                bitmap.recycle();
                this.hudMirrorBitmap = null;
            }
            this.hudMirrorCanvas = null;
            this.hudMirrorMatrix = null;
            this.hudMirrorPaint = null;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setAMapHudView(AMapHudView aMapHudView) {
        this.mAMapHudView = aMapHudView;
    }

    public void setMirrorState(boolean z) {
        this.mIsMirror = z;
    }
}
