package com.kwad.components.core.page.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import com.kwad.sdk.wrapper.m;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class TextProgressBar extends ProgressBar {
    private Drawable afA;
    private int afB;
    private Rect afC;
    private int[] afD;
    private int afE;
    private int afF;
    private boolean afG;

    @Nullable
    private String afs;
    private LinearGradient aft;
    private Matrix afu;
    private boolean afv;
    private boolean afw;
    private boolean afx;
    private int afy;
    private int afz;
    private Paint mPaint;
    private RectF mRectF;

    public TextProgressBar(Context context) {
        this(context, null);
    }

    private void setProgressText(int i) {
        this.afs = String.valueOf((int) (((i * 1.0f) / getMax()) * 100.0f)) + "%";
    }

    private void uU() {
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
        this.mPaint.setColor(-1);
        this.mPaint.setTextSize(com.kwad.sdk.c.a.a.a(getContext(), 12.0f));
        this.afB = com.kwad.sdk.c.a.a.a(getContext(), 2.0f);
        this.mRectF = new RectF();
        this.afE = -1;
        this.afF = -117146;
    }

    public final void e(String str, int i) {
        this.afs = str;
        this.afv = true;
        setProgress(i);
        invalidate();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public synchronized void onDraw(Canvas canvas) {
        int width;
        try {
            if (this.afw) {
                canvas.save();
                canvas.rotate(90.0f);
                canvas.translate(0.0f, -getWidth());
                super.onDraw(canvas);
                canvas.restore();
            } else {
                super.onDraw(canvas);
            }
            if (!TextUtils.isEmpty(this.afs)) {
                Paint paint = this.mPaint;
                String str = this.afs;
                paint.getTextBounds(str, 0, str.length(), this.afC);
            }
            int height = (getHeight() / 2) - this.afC.centerY();
            Drawable drawable = this.afA;
            if (drawable != null) {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = this.afA.getIntrinsicHeight();
                int width2 = (((getWidth() - this.afC.width()) - intrinsicWidth) - this.afB) / 2;
                int i = intrinsicWidth + width2;
                this.afA.setBounds(width2, (getHeight() - intrinsicHeight) / 2, i, (getHeight() + intrinsicHeight) / 2);
                this.afA.draw(canvas);
                width = i + this.afB;
            } else {
                width = (getWidth() / 2) - this.afC.centerX();
            }
            if (this.afD != null) {
                float progress = ((getProgress() * 1.0f) / getMax()) * getWidth();
                float f = width;
                if (progress >= f) {
                    if (this.aft == null) {
                        this.aft = new LinearGradient(f, 0.0f, width + this.afC.width(), 0.0f, this.afD, (float[]) null, Shader.TileMode.CLAMP);
                        Matrix matrix = new Matrix();
                        this.afu = matrix;
                        this.aft.setLocalMatrix(matrix);
                    }
                    this.mPaint.setShader(this.aft);
                    this.afu.setScale(((progress - f) * 1.0f) / this.afC.width(), 1.0f, f, 0.0f);
                    this.aft.setLocalMatrix(this.afu);
                } else {
                    this.mPaint.setShader(null);
                }
                canvas.drawText(this.afs, f, height, this.mPaint);
                return;
            }
            if (!isIndeterminate() && !this.afG) {
                this.mPaint.setColor(this.afE);
                String str2 = this.afs;
                if (str2 != null) {
                    canvas.drawText(str2, width, height, this.mPaint);
                }
                return;
            }
            float width3 = (getWidth() * getProgress()) / getMax();
            int save = canvas.save();
            this.mRectF.set(width3, 0.0f, getWidth(), getHeight());
            canvas.clipRect(this.mRectF);
            this.mPaint.setColor(this.afF);
            String str3 = this.afs;
            if (str3 != null) {
                canvas.drawText(str3, width, height, this.mPaint);
            }
            canvas.restoreToCount(save);
            int save2 = canvas.save();
            this.mRectF.set(0.0f, 0.0f, width3, getHeight());
            canvas.clipRect(this.mRectF);
            this.mPaint.setColor(this.afE);
            String str4 = this.afs;
            if (str4 != null) {
                canvas.drawText(str4, width, height, this.mPaint);
            }
            canvas.restoreToCount(save2);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public synchronized void onMeasure(int i, int i2) {
        try {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams != null && !TextUtils.isEmpty(this.afs)) {
                Rect rect = new Rect();
                Paint paint = this.mPaint;
                String str = this.afs;
                paint.getTextBounds(str, 0, str.length(), rect);
                if (layoutParams.width == -2) {
                    int width = rect.width() + this.afy + this.afz;
                    layoutParams.width = width;
                    i = View.MeasureSpec.makeMeasureSpec(width, 1073741824);
                }
                if (layoutParams.height == -2) {
                    int height = rect.height();
                    layoutParams.height = height;
                    i2 = View.MeasureSpec.makeMeasureSpec(height, 1073741824);
                }
            }
            if (!this.afw) {
                super.onMeasure(i, i2);
            } else {
                super.onMeasure(i2, i);
                setMeasuredDimension(getMeasuredHeight(), getMeasuredWidth());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        if (this.afw) {
            super.onSizeChanged(i2, i, i3, i4);
        } else {
            super.onSizeChanged(i, i2, i3, i4);
        }
    }

    public void setDrawableLeft(Drawable drawable) {
        this.afA = drawable;
    }

    public void setDrawablePadding(int i) {
        this.afB = i;
    }

    public void setHasProgress(boolean z) {
        this.afx = z;
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        this.afy = i;
        this.afz = i3;
    }

    @Override // android.widget.ProgressBar
    public void setProgress(int i) {
        if (this.afx) {
            super.setProgress(i);
        } else {
            super.setProgress(0);
        }
    }

    public void setTextColor(int i) {
        this.afG = false;
        this.afE = i;
        postInvalidate();
    }

    public void setTextDimen(float f) {
        this.mPaint.setTextSize(f);
    }

    public void setTextDimenSp(int i) {
        this.mPaint.setTextSize(TypedValue.applyDimension(2, i, getResources().getDisplayMetrics()));
    }

    public void setVertical(boolean z) {
        this.afw = z;
    }

    public TextProgressBar(Context context, AttributeSet attributeSet) {
        super(m.wrapContextIfNeed(context), attributeSet);
        this.afw = false;
        this.afx = true;
        this.afC = new Rect();
        uU();
    }

    public final void setTextColor(@ColorInt int i, @ColorInt int i2) {
        this.afG = true;
        this.afE = i;
        this.afF = i2;
        postInvalidate();
    }
}
