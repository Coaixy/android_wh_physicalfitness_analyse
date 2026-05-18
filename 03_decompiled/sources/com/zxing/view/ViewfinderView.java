package com.zxing.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import com.google.zxing.ResultPoint;
import com.qf.qrcode.R;
import com.zxing.camera.CameraManager;
import java.util.Collection;
import java.util.HashSet;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ViewfinderView extends View {
    private static final long ANIMATION_DELAY = 100;
    private static final int CORNER_WIDTH = 6;
    private static final int OPAQUE = 255;
    private static final int[] SCANNER_ALPHA = {0, 64, 128, 192, 255, 192, 128, 64};
    private static float density;
    private int ScreenRate;
    private int count;
    private final int frameColor;
    private final int laserColor;
    private Collection<ResultPoint> lastPossibleResultPoints;
    private int lineLeftRightOffset;
    private final int maskColor;
    private final Paint paint;
    private Collection<ResultPoint> possibleResultPoints;
    private Bitmap resultBitmap;
    private final int resultColor;
    private final int resultPointColor;
    private int scannerAlpha;

    public ViewfinderView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.count = 0;
        this.paint = new Paint();
        Resources resources = getResources();
        this.maskColor = resources.getColor(R.color.viewfinder_mask);
        this.resultColor = resources.getColor(R.color.result_view);
        this.frameColor = resources.getColor(R.color.viewfinder_frame);
        this.laserColor = resources.getColor(R.color.viewfinder_laser);
        this.resultPointColor = resources.getColor(R.color.possible_result_points);
        this.scannerAlpha = 0;
        this.possibleResultPoints = new HashSet(5);
        float f = context.getResources().getDisplayMetrics().density;
        density = f;
        this.ScreenRate = (int) (f * 20.0f);
        this.lineLeftRightOffset = dip2Px(8.0f);
    }

    private int dip2Px(float dip) {
        return (int) ((dip * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void addPossibleResultPoint(ResultPoint point) {
        this.possibleResultPoints.add(point);
    }

    public void drawResultBitmap(Bitmap barcode) {
        this.resultBitmap = barcode;
        invalidate();
    }

    public void drawViewfinder() {
        this.resultBitmap = null;
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Rect framingRect = CameraManager.get().getFramingRect();
        if (framingRect == null) {
            return;
        }
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        this.paint.setColor(this.resultBitmap != null ? this.resultColor : this.maskColor);
        float f = width;
        canvas.drawRect(0.0f, 0.0f, f, framingRect.top, this.paint);
        canvas.drawRect(0.0f, framingRect.top, framingRect.left, framingRect.bottom + 1, this.paint);
        canvas.drawRect(framingRect.right + 1, framingRect.top, f, framingRect.bottom + 1, this.paint);
        canvas.drawRect(0.0f, framingRect.bottom + 1, f, height, this.paint);
        if (this.resultBitmap != null) {
            this.paint.setAlpha(255);
            canvas.drawBitmap(this.resultBitmap, framingRect.left, framingRect.top, this.paint);
            return;
        }
        this.paint.setColor(this.frameColor);
        canvas.drawRect(framingRect.left, framingRect.top, framingRect.right + 1, r1 + 2, this.paint);
        canvas.drawRect(framingRect.left, framingRect.top + 2, r1 + 2, framingRect.bottom - 1, this.paint);
        int i = framingRect.right;
        canvas.drawRect(i - 1, framingRect.top, i + 1, framingRect.bottom - 1, this.paint);
        float f2 = framingRect.left;
        int i2 = framingRect.bottom;
        canvas.drawRect(f2, i2 - 1, framingRect.right + 1, i2 + 1, this.paint);
        this.paint.setColor(this.laserColor);
        int height2 = (this.count % framingRect.height()) + framingRect.top;
        int i3 = framingRect.left + 2;
        int i4 = this.lineLeftRightOffset;
        canvas.drawRect(i3 + i4, height2 - 1, (framingRect.right - 1) - i4, height2 + 2, this.paint);
        this.count += 4;
        invalidate();
        this.paint.setColor(this.laserColor);
        canvas.drawRect(framingRect.left, framingRect.top, r1 + this.ScreenRate, r3 + 6, this.paint);
        Path path = new Path();
        path.moveTo(framingRect.left + this.ScreenRate, framingRect.top);
        path.lineTo(framingRect.left + this.ScreenRate, framingRect.top + 6);
        path.lineTo(framingRect.left + this.ScreenRate + 6, framingRect.top);
        canvas.drawPath(path, this.paint);
        canvas.drawRect(framingRect.left, framingRect.top, r1 + 6, r3 + this.ScreenRate, this.paint);
        Path path2 = new Path();
        path2.moveTo(framingRect.left, framingRect.top + this.ScreenRate);
        path2.lineTo(framingRect.left + 6, framingRect.top + this.ScreenRate);
        path2.lineTo(framingRect.left, framingRect.top + this.ScreenRate + 6);
        canvas.drawPath(path2, this.paint);
        int i5 = framingRect.right;
        canvas.drawRect(i5 - this.ScreenRate, framingRect.top, i5, r3 + 6, this.paint);
        Path path3 = new Path();
        path3.moveTo(framingRect.right - this.ScreenRate, framingRect.top);
        path3.lineTo(framingRect.right - this.ScreenRate, framingRect.top + 6);
        path3.lineTo((framingRect.right - this.ScreenRate) - 6, framingRect.top);
        canvas.drawPath(path3, this.paint);
        int i6 = framingRect.right;
        canvas.drawRect(i6 - 6, framingRect.top, i6, r3 + this.ScreenRate, this.paint);
        Path path4 = new Path();
        path4.moveTo(framingRect.right, framingRect.top + this.ScreenRate);
        path4.lineTo(framingRect.right - 6, framingRect.top + this.ScreenRate);
        path4.lineTo(framingRect.right, framingRect.top + this.ScreenRate + 6);
        canvas.drawPath(path4, this.paint);
        canvas.drawRect(framingRect.left, r3 - 6, r1 + this.ScreenRate, framingRect.bottom, this.paint);
        Path path5 = new Path();
        path5.moveTo(framingRect.left + this.ScreenRate, framingRect.bottom);
        path5.lineTo(framingRect.left + this.ScreenRate, framingRect.bottom - 6);
        path5.lineTo(framingRect.left + this.ScreenRate + 6, framingRect.bottom);
        canvas.drawPath(path5, this.paint);
        canvas.drawRect(framingRect.left, r3 - this.ScreenRate, r1 + 6, framingRect.bottom, this.paint);
        Path path6 = new Path();
        path6.moveTo(framingRect.left, framingRect.bottom - this.ScreenRate);
        path6.lineTo(framingRect.left + 6, framingRect.bottom - this.ScreenRate);
        path6.lineTo(framingRect.left, (framingRect.bottom - this.ScreenRate) - 6);
        canvas.drawPath(path6, this.paint);
        int i7 = framingRect.right;
        canvas.drawRect(i7 - this.ScreenRate, r3 - 6, i7, framingRect.bottom, this.paint);
        Path path7 = new Path();
        path7.moveTo(framingRect.right - this.ScreenRate, framingRect.bottom);
        path7.lineTo(framingRect.right - this.ScreenRate, framingRect.bottom - 6);
        path7.lineTo((framingRect.right - this.ScreenRate) - 6, framingRect.bottom);
        canvas.drawPath(path7, this.paint);
        canvas.drawRect(r1 - 6, r3 - this.ScreenRate, framingRect.right, framingRect.bottom, this.paint);
        Path path8 = new Path();
        path8.moveTo(framingRect.right, framingRect.bottom - this.ScreenRate);
        path8.lineTo(framingRect.right - 6, framingRect.bottom - this.ScreenRate);
        path8.lineTo(framingRect.right, (framingRect.bottom - this.ScreenRate) - 6);
        canvas.drawPath(path8, this.paint);
        this.paint.setColor(getResources().getColor(R.color.grgray));
        this.paint.setTextSize(density * 12.0f);
        this.paint.setAlpha(200);
        this.paint.setTypeface(Typeface.create("System", 1));
        this.paint.getTextBounds("请将二维码放入框内，即可自动扫描", 0, 16, new Rect());
        int i8 = framingRect.right;
        int i9 = framingRect.left;
        canvas.drawText("请将二维码放入框内，即可自动扫描", (((i8 - i9) / 2) + i9) - (r1.width() / 2), framingRect.bottom + (density * 24.0f), this.paint);
        Collection<ResultPoint> collection = this.possibleResultPoints;
        Collection<ResultPoint> collection2 = this.lastPossibleResultPoints;
        if (collection.isEmpty()) {
            this.lastPossibleResultPoints = null;
        } else {
            this.possibleResultPoints = new HashSet(5);
            this.lastPossibleResultPoints = collection;
            this.paint.setAlpha(255);
            this.paint.setColor(this.resultPointColor);
            for (ResultPoint resultPoint : collection) {
                canvas.drawCircle(framingRect.left + resultPoint.getX(), framingRect.top + resultPoint.getY(), 6.0f, this.paint);
            }
        }
        if (collection2 != null) {
            this.paint.setAlpha(127);
            this.paint.setColor(this.resultPointColor);
            for (ResultPoint resultPoint2 : collection2) {
                canvas.drawCircle(framingRect.left + resultPoint2.getX(), framingRect.top + resultPoint2.getY(), 3.0f, this.paint);
            }
        }
        postInvalidateDelayed(100L, framingRect.left, framingRect.top, framingRect.right, framingRect.bottom);
    }
}
