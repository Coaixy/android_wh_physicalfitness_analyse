package com.amap.api.navi.view.statusbar;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.amap.api.col.p0003nsl.hx;
import com.amap.api.col.p0003nsl.ib;
import com.amap.api.col.p0003nsl.ip;
import com.amap.api.col.p0003nsl.iq;
import com.amap.api.navi.R;
import com.amap.api.navi.view.nightmode.NightMode;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class StatusBarBatteryProgressView extends View implements NightMode {
    boolean isNight;
    private boolean mChargingBool;
    private boolean mNavigationBool;
    private Paint mPaint;
    private int mPercent;
    private RectF mRect;
    private int mRectRadius;
    private Resources mResources;
    private int mViewHeight;
    private int mViewWidth;

    /* renamed from: com.amap.api.navi.view.statusbar.StatusBarBatteryProgressView$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3272a;

        static {
            int[] iArr = new int[ip.values().length];
            f3272a = iArr;
            try {
                iArr[ip.CUTOUT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3272a[ip.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public StatusBarBatteryProgressView(Context context) {
        this(context, null);
    }

    private int getProgressColor(int i, boolean z, boolean z2) {
        return z ? this.mResources.getColor(R.color.c_11) : i <= 20 ? this.mResources.getColor(R.color.c_29) : z2 ? this.mResources.getColor(R.color.c_13) : this.mResources.getColor(R.color.c_16);
    }

    private void initView(Context context) {
        this.mResources = ib.b(context);
        this.mRect = new RectF();
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
        this.mPaint.setStyle(Paint.Style.FILL);
        int[] iArr = AnonymousClass1.f3272a;
        getContext();
        if (iArr[iq.a().ordinal()] != 1) {
            this.mRectRadius = hx.a(context, 1);
        } else if (hx.d(getContext()) != 2) {
            this.mRectRadius = hx.a(context, 2);
        } else {
            this.mRectRadius = hx.a(context, 1);
        }
    }

    private void requestDraw(boolean z) {
        if (this.mPercent == -1) {
            this.mPercent = 0;
        }
        this.mPaint.setColor(getProgressColor(this.mPercent, this.mChargingBool, z));
        int[] iArr = AnonymousClass1.f3272a;
        getContext();
        if (iArr[iq.a().ordinal()] != 1) {
            RectF rectF = this.mRect;
            int i = this.mViewWidth;
            rectF.left = i - ((int) ((this.mPercent / 100.0d) * i));
        } else if (hx.d(getContext()) != 2) {
            this.mRect.right = (int) ((this.mPercent / 100.0d) * this.mViewWidth);
        } else {
            RectF rectF2 = this.mRect;
            int i2 = this.mViewWidth;
            rectF2.left = i2 - ((int) ((this.mPercent / 100.0d) * i2));
        }
        invalidate();
    }

    public void initWidthHeight(int i) {
        int[] iArr = AnonymousClass1.f3272a;
        getContext();
        if (iArr[iq.a().ordinal()] != 1) {
            this.mViewWidth = (this.mResources.getDimensionPixelSize(R.dimen.status_bar_battery_width) - this.mResources.getDimensionPixelSize(R.dimen.status_bar_battery_progress_margin_left)) - this.mResources.getDimensionPixelSize(R.dimen.status_bar_battery_progress_margin_right);
            this.mViewHeight = this.mResources.getDimensionPixelSize(R.dimen.status_bar_battery_progress_height);
        } else if (i != 2) {
            this.mViewWidth = (this.mResources.getDimensionPixelSize(R.dimen.status_bar_battery_cutout_width) - this.mResources.getDimensionPixelSize(R.dimen.status_bar_battery_progress_cutout_margin_left)) - this.mResources.getDimensionPixelSize(R.dimen.status_bar_battery_progress_cutout_margin_right);
            this.mViewHeight = this.mResources.getDimensionPixelSize(R.dimen.status_bar_battery_cutout_progress_height);
        } else {
            this.mViewWidth = (this.mResources.getDimensionPixelSize(R.dimen.status_bar_battery_width) - this.mResources.getDimensionPixelSize(R.dimen.status_bar_battery_progress_margin_left)) - this.mResources.getDimensionPixelSize(R.dimen.status_bar_battery_progress_margin_right);
            this.mViewHeight = this.mResources.getDimensionPixelSize(R.dimen.status_bar_battery_progress_height);
        }
        RectF rectF = this.mRect;
        if (rectF == null) {
            this.mRect = new RectF(0.0f, 0.0f, this.mViewWidth, this.mViewHeight);
        } else {
            rectF.set(0.0f, 0.0f, this.mViewWidth, this.mViewHeight);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.mRect;
        if (rectF.right == 0.0f || rectF.bottom == 0.0f) {
            return;
        }
        int i = this.mRectRadius;
        canvas.drawRoundRect(rectF, i, i, this.mPaint);
    }

    @Override // com.amap.api.navi.view.nightmode.NightMode
    public void processNightMode(boolean z) {
        this.isNight = z;
        requestDraw(z);
    }

    public void setNavigationBool(boolean z) {
        this.mNavigationBool = z;
    }

    public void setProgress(int i, boolean z, boolean z2) {
        if (i > 100) {
            i = 100;
        } else if (i < 0) {
            i = 0;
        }
        int i2 = this.mPercent;
        if (i2 == -1 || z2 || i2 != i || this.mChargingBool != z) {
            this.mPercent = i;
            this.mChargingBool = z;
            requestDraw(this.mNavigationBool ? this.isNight : false);
        }
    }

    public StatusBarBatteryProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public StatusBarBatteryProgressView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mPaint = null;
        this.mPercent = -1;
        this.mChargingBool = false;
        this.mRectRadius = 0;
        this.mViewWidth = 0;
        this.mViewHeight = 0;
        this.mRect = null;
        this.mNavigationBool = true;
        this.isNight = false;
        initView(context);
    }
}
