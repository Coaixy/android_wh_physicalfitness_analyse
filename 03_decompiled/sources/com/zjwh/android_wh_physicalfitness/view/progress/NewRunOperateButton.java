package com.zjwh.android_wh_physicalfitness.view.progress;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.core.internal.view.SupportMenu;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.zjwh.android_wh_physicalfitness.R;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b-\u0018\u0000 y2\u00020\u00012\u00020\u0002:\u0003yz{B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0010\u0010?\u001a\u00020\b2\u0006\u0010@\u001a\u00020\u000bH\u0002J\u0010\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020DH\u0016J\u0006\u0010E\u001a\u00020\u000bJ\u0006\u0010F\u001a\u00020\bJ\u0006\u0010G\u001a\u00020;J\u0006\u0010H\u001a\u00020\bJ\u0006\u0010I\u001a\u00020\u000bJ\u001a\u0010J\u001a\u00020B2\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\b\u0010K\u001a\u00020BH\u0002J\u0010\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020OH\u0002J\u0006\u0010P\u001a\u00020MJ\u0018\u0010Q\u001a\u00020\b2\u0006\u0010R\u001a\u00020\b2\u0006\u0010S\u001a\u00020\bH\u0002J0\u0010T\u001a\u00020B2\u0006\u0010U\u001a\u00020M2\u0006\u0010V\u001a\u00020\b2\u0006\u0010W\u001a\u00020\b2\u0006\u0010X\u001a\u00020\b2\u0006\u0010Y\u001a\u00020\bH\u0014J\u0018\u0010Z\u001a\u00020B2\u0006\u0010[\u001a\u00020\b2\u0006\u0010\\\u001a\u00020\bH\u0014J(\u0010]\u001a\u00020B2\u0006\u0010^\u001a\u00020\b2\u0006\u0010_\u001a\u00020\b2\u0006\u0010`\u001a\u00020\b2\u0006\u0010a\u001a\u00020\bH\u0014J\u001c\u0010b\u001a\u00020M2\b\u0010c\u001a\u0004\u0018\u00010\u00012\b\u0010N\u001a\u0004\u0018\u00010OH\u0016J\b\u0010d\u001a\u00020BH\u0002J\u000e\u0010e\u001a\u00020B2\u0006\u0010f\u001a\u00020\bJ\u0010\u0010g\u001a\u00020B2\b\u0010h\u001a\u0004\u0018\u00010\u0013J\u000e\u0010g\u001a\u00020B2\u0006\u0010i\u001a\u00020\bJ\u0006\u0010j\u001a\u00020BJ\u000e\u0010k\u001a\u00020B2\u0006\u0010l\u001a\u00020\u000bJ\u000e\u0010m\u001a\u00020B2\u0006\u0010n\u001a\u00020\bJ\u0010\u0010o\u001a\u00020B2\b\u0010p\u001a\u0004\u0018\u00010\u001bJ\u0010\u0010q\u001a\u00020B2\b\u0010r\u001a\u0004\u0018\u00010\u001dJ\u0010\u0010s\u001a\u00020B2\b\u0010t\u001a\u0004\u0018\u00010;J\u000e\u0010u\u001a\u00020B2\u0006\u0010v\u001a\u00020\bJ\u000e\u0010w\u001a\u00020B2\u0006\u0010x\u001a\u00020\u000bR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020;X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006|"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/progress/NewRunOperateButton;", "Landroid/view/View;", "Landroid/view/View$OnTouchListener;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "iconHeight", "", "mCenterX", "mCenterY", "mCircleColor", "mCirclePaint", "Landroid/graphics/Paint;", "mCurrentCount", "mExternalIcon", "Landroid/graphics/drawable/Drawable;", "mExternalIconResId", "mHandler", "Landroid/os/Handler;", "mHeight", "mMaxCount", "mOffsetMax", "mOnClickListener", "Lcom/zjwh/android_wh_physicalfitness/view/progress/NewRunOperateButton$OnClickListener;", "mOnProgressListener", "Lcom/zjwh/android_wh_physicalfitness/view/progress/NewRunOperateButton$OnProgressListener;", "mPaintMiddleIcon", "mPaintText", "mProgressResetRunnable", "Ljava/lang/Runnable;", "mProgressRunnable", "mRadiusBackground", "mRectBackground", "Landroid/graphics/RectF;", "mRectColor", "mRectFLock", "mRectFPauseLeft", "mRectFPauseRight", "mRectFStop", "mRectPath", "Landroid/graphics/Path;", "mRingBgColor", "mRingBgPatin", "mRingColor", "mRingPatin", "mRingRadius", "mRunnable", "mRunnable2", "mRunnable3", "mRunnable4", "mStatus", "mStrokeWidth", "mStyle", "mStyleMiddle", "mText", "", "mTextColor", "mTextSize", "mWidth", "dip2Px", "dip", MediationConstant.RIT_TYPE_DRAW, "", "canvas", "Landroid/graphics/Canvas;", "getMaxCount", "getMiddleStyle", "getText", "getTextColor", "getTextSize", "initAttrs", "initVariable", "isClickSelf", "", "event", "Landroid/view/MotionEvent;", "isLockStyle", "measureDimension", "defaultSize", "measureSpec", "onLayout", "changed", TtmlNode.LEFT, Constant.MAP_KEY_TOP, "right", "bottom", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onSizeChanged", IAdInterListener.AdReqParam.WIDTH, "h", "oldw", "oldh", "onTouch", "v", "reset", "setCircleColor", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "setExternalIcon", "drawable", "iconResId", "setLockStyle", "setMaxCount", "maxCount", "setMiddleStyle", "style", "setOnOperateClickListener", "onClickListener", "setOnOperateProgressListener", "onProgressListener", "setText", "text", "setTextColor", "textColor", "setTextSize", "textSize", "Companion", "OnClickListener", "OnProgressListener", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class NewRunOperateButton extends View implements View.OnTouchListener {
    private static final int RUN_STATUS_RUNNING = 1;
    private static final int RUN_STATUS_STOP = 2;
    private static final int STYLE_MIDDLE_LOCK = 4;
    private static final int STYLE_MIDDLE_PAUSE = 1;
    private static final int STYLE_MIDDLE_START = 2;
    private static final int STYLE_MIDDLE_STOP = 3;
    private static final int STYLE_MIDDLE_TEXT = 0;
    private static final int STYLE_NONE = 1;
    private static final int STYLE_PROGRESS = 0;
    private static final int STYLE_PROGRESS_STROKE = 2;
    private float iconHeight;
    private float mCenterX;
    private float mCenterY;
    private int mCircleColor;

    @Nullable
    private Paint mCirclePaint;
    private float mCurrentCount;

    @Nullable
    private Drawable mExternalIcon;
    private int mExternalIconResId;

    @NotNull
    private final Handler mHandler;
    private int mHeight;
    private float mMaxCount;
    private float mOffsetMax;

    @Nullable
    private OnClickListener mOnClickListener;

    @Nullable
    private OnProgressListener mOnProgressListener;

    @Nullable
    private Paint mPaintMiddleIcon;

    @Nullable
    private Paint mPaintText;

    @NotNull
    private final Runnable mProgressResetRunnable;

    @NotNull
    private final Runnable mProgressRunnable;
    private float mRadiusBackground;

    @NotNull
    private final RectF mRectBackground;
    private int mRectColor;

    @Nullable
    private RectF mRectFLock;

    @Nullable
    private RectF mRectFPauseLeft;

    @Nullable
    private RectF mRectFPauseRight;

    @Nullable
    private RectF mRectFStop;

    @NotNull
    private Path mRectPath;
    private int mRingBgColor;

    @Nullable
    private Paint mRingBgPatin;
    private int mRingColor;

    @Nullable
    private Paint mRingPatin;
    private float mRingRadius;

    @NotNull
    private final Runnable mRunnable;

    @NotNull
    private final Runnable mRunnable2;

    @NotNull
    private final Runnable mRunnable3;

    @NotNull
    private final Runnable mRunnable4;
    private int mStatus;
    private float mStrokeWidth;
    private int mStyle;
    private int mStyleMiddle;

    @NotNull
    private String mText;
    private int mTextColor;
    private float mTextSize;
    private int mWidth;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/progress/NewRunOperateButton$OnClickListener;", "", "onOperateClick", "", "view", "Landroid/view/View;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface OnClickListener {
        void onOperateClick(@Nullable View view);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/progress/NewRunOperateButton$OnProgressListener;", "", "onProgress", "", "view", "Lcom/zjwh/android_wh_physicalfitness/view/progress/NewRunOperateButton;", NotificationCompat.CATEGORY_PROGRESS, "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface OnProgressListener {
        void onProgress(@Nullable NewRunOperateButton view, float progress);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NewRunOperateButton(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final int dip2Px(float dip) {
        return (int) ((dip * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    private final void initAttrs(Context context, AttributeSet attrs) {
        if (attrs != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.RunOperateButton);
            Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
            this.mOffsetMax = obtainStyledAttributes.getDimension(R.styleable.RunOperateButton_offset, dip2Px(5.0f));
            this.mStrokeWidth = obtainStyledAttributes.getDimension(R.styleable.RunOperateButton_strokeCircleWidth, dip2Px(5.0f));
            String string = obtainStyledAttributes.getString(R.styleable.RunOperateButton_operateText);
            Intrinsics.checkNotNull(string);
            this.mText = string;
            this.mTextSize = obtainStyledAttributes.getDimension(R.styleable.RunOperateButton_operateTextSize, dip2Px(16.0f));
            this.mTextColor = obtainStyledAttributes.getColor(R.styleable.RunOperateButton_operateTextColor, -1);
            this.mCircleColor = obtainStyledAttributes.getColor(R.styleable.RunOperateButton_operateBackgroundColor, -16776961);
            this.mRingColor = obtainStyledAttributes.getColor(R.styleable.RunOperateButton_operateProgressColor, -16776961);
            this.mRectColor = obtainStyledAttributes.getColor(R.styleable.RunOperateButton_operateRectFColor, -1);
            this.mRingBgColor = obtainStyledAttributes.getColor(R.styleable.RunOperateButton_operateEmptyColor, -1);
            this.mStyle = obtainStyledAttributes.getInt(R.styleable.RunOperateButton_operateStyle, 1);
            this.mStyleMiddle = obtainStyledAttributes.getInt(R.styleable.RunOperateButton_operateMiddleStyle, 0);
            this.mMaxCount = obtainStyledAttributes.getInt(R.styleable.RunOperateButton_operateMaxProgress, 60);
            int resourceId = obtainStyledAttributes.getResourceId(R.styleable.RunOperateButton_operateExternalIcon, 0);
            this.mExternalIconResId = resourceId;
            if (resourceId != 0) {
                this.mExternalIcon = ContextCompat.getDrawable(context, resourceId);
            }
            obtainStyledAttributes.recycle();
        } else {
            this.mOffsetMax = dip2Px(5.0f);
            this.mStrokeWidth = dip2Px(5.0f);
            this.mTextSize = dip2Px(16.0f);
            this.mTextColor = -1;
            this.mCircleColor = ContextCompat.getColor(context, R.color.color_primary);
            this.mRingColor = ContextCompat.getColor(context, R.color.color_warning);
            this.mRingBgColor = ContextCompat.getColor(context, R.color.black);
            this.mMaxCount = 60.0f;
        }
        initVariable();
    }

    private final void initVariable() {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(this.mCircleColor);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.mCirclePaint = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(this.mRingColor);
        Paint.Style style2 = Paint.Style.STROKE;
        paint2.setStyle(style2);
        paint2.setStrokeWidth(this.mStrokeWidth);
        this.mRingPatin = paint2;
        Paint paint3 = new Paint();
        paint3.setAntiAlias(true);
        paint3.setColor(this.mRingBgColor);
        paint3.setStyle(style2);
        paint3.setStrokeWidth(this.mStrokeWidth);
        this.mRingBgPatin = paint3;
        Paint paint4 = new Paint();
        paint4.setColor(this.mTextColor);
        paint4.setTextSize(this.mTextSize);
        paint4.setAntiAlias(true);
        paint4.setStyle(style);
        this.mPaintText = paint4;
        Paint paint5 = new Paint();
        paint5.setAntiAlias(true);
        paint5.setColor(this.mRectColor);
        paint5.setStyle(style);
        this.mPaintMiddleIcon = paint5;
    }

    private final boolean isClickSelf(MotionEvent event) {
        return 0.0f <= event.getX() && ((float) (getRight() - getLeft())) >= event.getX() && 0.0f <= event.getY() && ((float) (getBottom() - getTop())) >= event.getY();
    }

    private final int measureDimension(int defaultSize, int measureSpec) {
        int mode = View.MeasureSpec.getMode(measureSpec);
        int size = View.MeasureSpec.getSize(measureSpec);
        return mode != Integer.MIN_VALUE ? mode != 1073741824 ? defaultSize : size : Math.min(defaultSize, size);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reset() {
        this.mStatus = 2;
        float f = this.mWidth / 2.0f;
        this.mCenterX = f;
        float f2 = this.mHeight / 2.0f;
        this.mCenterY = f2;
        int i = this.mStyle;
        if (i == 0) {
            this.mCurrentCount = 0.0f;
            float f3 = f - this.mOffsetMax;
            this.mRadiusBackground = f3;
            float f4 = f3 - (this.mStrokeWidth * 2);
            this.mRingRadius = f4;
            this.mRectBackground.set(f - f4, f2 - f4, f + f4, f4 + f2);
            this.mHandler.removeCallbacks(this.mProgressRunnable);
        } else if (i != 2) {
            float f5 = f - this.mOffsetMax;
            this.mRadiusBackground = f5;
            this.mRingRadius = f5 - this.mStrokeWidth;
            this.mHandler.removeCallbacks(this.mRunnable);
            this.mHandler.removeCallbacks(this.mRunnable2);
            this.mHandler.removeCallbacks(this.mRunnable3);
            this.mHandler.removeCallbacks(this.mRunnable4);
            this.mHandler.removeCallbacksAndMessages(null);
        } else {
            this.mCurrentCount = 0.0f;
            float f6 = f - this.mOffsetMax;
            this.mRadiusBackground = f6;
            float f7 = f6 - (this.mStrokeWidth * 2);
            this.mRingRadius = f7;
            this.mRectBackground.set(f - f7, f2 - f7, f + f7, f7 + f2);
            this.mHandler.removeCallbacks(this.mProgressRunnable);
        }
        postInvalidate();
    }

    @Override // android.view.View
    public void draw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.draw(canvas);
        float f = this.mCenterX;
        float f2 = this.mCenterY;
        float f3 = this.mRadiusBackground;
        Paint paint = this.mCirclePaint;
        Intrinsics.checkNotNull(paint);
        canvas.drawCircle(f, f2, f3, paint);
        int i = this.mStyle;
        if (i == 0 || i == 2) {
            float f4 = this.mCurrentCount / this.mMaxCount;
            float f5 = this.mCenterX;
            float f6 = this.mCenterY;
            float f7 = this.mRingRadius;
            Paint paint2 = this.mRingBgPatin;
            Intrinsics.checkNotNull(paint2);
            canvas.drawCircle(f5, f6, f7, paint2);
            Paint paint3 = this.mRingPatin;
            Intrinsics.checkNotNull(paint3);
            canvas.drawArc(this.mRectBackground, -90.0f, f4 * 360, false, paint3);
        }
        int i2 = this.mStyleMiddle;
        if (i2 != 0) {
            if (i2 == 1) {
                int dip2Px = dip2Px(1.0f);
                RectF rectF = this.mRectFPauseLeft;
                Intrinsics.checkNotNull(rectF);
                float f8 = dip2Px;
                Paint paint4 = this.mPaintMiddleIcon;
                Intrinsics.checkNotNull(paint4);
                canvas.drawRoundRect(rectF, f8, f8, paint4);
                RectF rectF2 = this.mRectFPauseRight;
                Intrinsics.checkNotNull(rectF2);
                Paint paint5 = this.mPaintMiddleIcon;
                Intrinsics.checkNotNull(paint5);
                canvas.drawRoundRect(rectF2, f8, f8, paint5);
            } else if (i2 == 2) {
                Path path = this.mRectPath;
                Paint paint6 = this.mPaintMiddleIcon;
                Intrinsics.checkNotNull(paint6);
                canvas.drawPath(path, paint6);
            } else if (i2 == 3) {
                float dip2Px2 = dip2Px(4.0f);
                RectF rectF3 = this.mRectFStop;
                Intrinsics.checkNotNull(rectF3);
                Paint paint7 = this.mPaintMiddleIcon;
                Intrinsics.checkNotNull(paint7);
                canvas.drawRoundRect(rectF3, dip2Px2, dip2Px2, paint7);
            } else if (i2 == 4) {
                float dip2Px3 = (this.mWidth / 2.0f) - dip2Px(12.0f);
                float dip2Px4 = (this.mHeight / 2.5f) - dip2Px(12.0f);
                float dip2Px5 = (this.mWidth / 2.0f) + dip2Px(12.0f);
                float dip2Px6 = (this.mHeight / 2.5f) + dip2Px(12.0f);
                Drawable drawable = this.mExternalIcon;
                if (drawable != null) {
                    if (drawable != null) {
                        RectF rectF4 = this.mRectFLock;
                        Intrinsics.checkNotNull(rectF4);
                        int i3 = (int) rectF4.left;
                        RectF rectF5 = this.mRectFLock;
                        Intrinsics.checkNotNull(rectF5);
                        int i4 = (int) rectF5.top;
                        RectF rectF6 = this.mRectFLock;
                        Intrinsics.checkNotNull(rectF6);
                        int i5 = (int) rectF6.right;
                        RectF rectF7 = this.mRectFLock;
                        Intrinsics.checkNotNull(rectF7);
                        drawable.setBounds(i3, i4, i5, (int) rectF7.bottom);
                    }
                    Drawable drawable2 = this.mExternalIcon;
                    if (drawable2 != null) {
                        drawable2.draw(canvas);
                    }
                } else {
                    Drawable drawable3 = ContextCompat.getDrawable(getContext(), R.drawable.run_unlock_icon);
                    if (drawable3 != null) {
                        drawable3.setBounds((int) dip2Px3, (int) dip2Px4, (int) dip2Px5, (int) dip2Px6);
                    }
                    if (drawable3 != null) {
                        drawable3.draw(canvas);
                    }
                }
            }
        } else if (!TextUtils.isEmpty(this.mText)) {
            Paint paint8 = this.mPaintText;
            Intrinsics.checkNotNull(paint8);
            Paint.FontMetrics fontMetrics = paint8.getFontMetrics();
            float f9 = fontMetrics.bottom;
            float f10 = f9 - fontMetrics.top;
            int i6 = this.mHeight;
            float f11 = i6;
            float f12 = i6 - f10;
            float f13 = 2;
            float f14 = (f11 - (f12 / f13)) - f9;
            String str = this.mText;
            float f15 = this.mCenterX;
            Paint paint9 = this.mPaintText;
            Intrinsics.checkNotNull(paint9);
            float measureText = f15 - (paint9.measureText(this.mText) / f13);
            Paint paint10 = this.mPaintText;
            Intrinsics.checkNotNull(paint10);
            canvas.drawText(str, measureText, f14, paint10);
        }
        if (this.mStyleMiddle != 0) {
            String str2 = this.mText;
            Paint paint11 = this.mPaintText;
            Intrinsics.checkNotNull(paint11);
            float measureText2 = paint11.measureText(str2, 0, str2.length());
            Paint paint12 = this.mPaintText;
            Intrinsics.checkNotNull(paint12);
            Intrinsics.checkNotNullExpressionValue(paint12.getFontMetrics(), "getFontMetrics(...)");
            float ceil = (int) Math.ceil(r3.descent - r3.ascent);
            float f16 = this.mCenterX - (measureText2 / 2);
            float dip2Px7 = ceil + this.iconHeight + dip2Px(5.0f);
            Paint paint13 = this.mPaintText;
            Intrinsics.checkNotNull(paint13);
            canvas.drawText(str2, f16, dip2Px7, paint13);
        }
    }

    /* renamed from: getMaxCount, reason: from getter */
    public final float getMMaxCount() {
        return this.mMaxCount;
    }

    /* renamed from: getMiddleStyle, reason: from getter */
    public final int getMStyleMiddle() {
        return this.mStyleMiddle;
    }

    @NotNull
    /* renamed from: getText, reason: from getter */
    public final String getMText() {
        return this.mText;
    }

    /* renamed from: getTextColor, reason: from getter */
    public final int getMTextColor() {
        return this.mTextColor;
    }

    /* renamed from: getTextSize, reason: from getter */
    public final float getMTextSize() {
        return this.mTextSize;
    }

    public final boolean isLockStyle() {
        return this.mStyleMiddle == 4;
    }

    @Override // android.view.View
    public void onLayout(boolean changed, int left, int top2, int right, int bottom) {
        super.onLayout(changed, left, top2, right, bottom);
        this.mWidth = getWidth();
        this.mHeight = getHeight();
        reset();
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        this.mWidth = measureDimension(dip2Px(100.0f), widthMeasureSpec);
        int measureDimension = measureDimension(dip2Px(100.0f), heightMeasureSpec);
        this.mHeight = measureDimension;
        setMeasuredDimension(this.mWidth, measureDimension);
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        int i = this.mStyleMiddle;
        if (i == 1) {
            float dip2Px = (this.mWidth / 2.0f) - dip2Px(10.0f);
            float dip2Px2 = (this.mHeight / 2.5f) - dip2Px(13.0f);
            float dip2Px3 = (this.mWidth / 2.0f) + dip2Px(10.0f);
            float dip2Px4 = (this.mHeight / 2.5f) + dip2Px(15.0f);
            this.mRectFPauseLeft = new RectF(dip2Px, dip2Px2, dip2Px(6.0f) + dip2Px, dip2Px4);
            this.mRectFPauseRight = new RectF(dip2Px3 - dip2Px(6.0f), dip2Px2, dip2Px3, dip2Px4);
            this.iconHeight = dip2Px4;
            return;
        }
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    return;
                }
                this.iconHeight = (this.mHeight / 2.5f) + dip2Px(12.0f);
                return;
            }
            int dip2Px5 = dip2Px(12.0f);
            int i2 = this.mWidth;
            float f = dip2Px5;
            int i3 = this.mHeight;
            float f2 = (i3 / 2.5f) + f;
            this.iconHeight = f2;
            this.mRectFStop = new RectF((i2 / 2.0f) - f, (i3 / 2.5f) - f, (i2 / 2.0f) + f, f2);
            return;
        }
        float dip2Px6 = (this.mWidth / 2.0f) - dip2Px(6.0f);
        this.mRectPath.reset();
        this.mRectPath.moveTo(dip2Px6, (this.mHeight / 2.5f) - dip2Px(9.0f));
        this.mRectPath.lineTo(dip2Px6, (this.mHeight / 2.5f) + dip2Px(9.0f));
        this.mRectPath.lineTo((this.mWidth / 2.0f) + dip2Px(12.0f), this.mHeight / 2.5f);
        this.mRectPath.close();
        Paint paint = this.mPaintMiddleIcon;
        if (paint != null) {
            paint.setStyle(Paint.Style.FILL_AND_STROKE);
        }
        Paint paint2 = this.mPaintMiddleIcon;
        if (paint2 != null) {
            paint2.setStrokeJoin(Paint.Join.ROUND);
        }
        Paint paint3 = this.mPaintMiddleIcon;
        if (paint3 != null) {
            paint3.setStrokeCap(Paint.Cap.ROUND);
        }
        Paint paint4 = this.mPaintMiddleIcon;
        if (paint4 != null) {
            paint4.setStrokeWidth(dip2Px(6.0f));
        }
        RectF rectF = new RectF();
        this.mRectPath.computeBounds(rectF, true);
        this.iconHeight = rectF.bottom;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(@Nullable View v, @Nullable MotionEvent event) {
        Intrinsics.checkNotNull(event);
        int action = event.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                int i = this.mStyle;
                if (i == 0) {
                    this.mHandler.removeCallbacks(this.mProgressRunnable);
                    this.mHandler.post(this.mProgressResetRunnable);
                } else if (i == 2) {
                    reset();
                } else {
                    this.mHandler.removeCallbacks(this.mRunnable);
                    float f = this.mRadiusBackground - this.mRingRadius;
                    if (isClickSelf(event)) {
                        this.mHandler.post(this.mRunnable2);
                    } else if (f == 25.0f) {
                        this.mHandler.post(this.mRunnable3);
                    } else {
                        this.mHandler.postDelayed(this.mRunnable3, (long) ((15 * (25 - f)) / 2));
                    }
                }
            }
        } else {
            if (this.mStatus == 1) {
                return false;
            }
            this.mHandler.post(this.mStyle == 1 ? this.mRunnable : this.mProgressRunnable);
        }
        return true;
    }

    public final void setCircleColor(int backgroundColor) {
        this.mCircleColor = backgroundColor;
    }

    public final void setExternalIcon(int iconResId) {
        this.mExternalIconResId = iconResId;
        this.mExternalIcon = iconResId != 0 ? ContextCompat.getDrawable(getContext(), iconResId) : null;
        postInvalidate();
    }

    public final void setLockStyle() {
        this.mStyleMiddle = 4;
        onSizeChanged(this.mWidth, this.mHeight, 0, 0);
        postInvalidate();
    }

    public final void setMaxCount(float maxCount) {
        this.mMaxCount = maxCount;
    }

    public final void setMiddleStyle(int style) {
        this.mStyleMiddle = style;
        onSizeChanged(this.mWidth, this.mHeight, 0, 0);
        postInvalidate();
    }

    public final void setOnOperateClickListener(@Nullable OnClickListener onClickListener) {
        this.mOnClickListener = onClickListener;
    }

    public final void setOnOperateProgressListener(@Nullable OnProgressListener onProgressListener) {
        this.mOnProgressListener = onProgressListener;
    }

    public final void setText(@Nullable String text) {
        Intrinsics.checkNotNull(text);
        this.mText = text;
    }

    public final void setTextColor(int textColor) {
        this.mTextColor = textColor;
    }

    public final void setTextSize(float textSize) {
        this.mTextSize = textSize;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NewRunOperateButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ NewRunOperateButton(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NewRunOperateButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mRectPath = new Path();
        this.mRectColor = -1;
        this.mCircleColor = -16776961;
        this.mRingColor = SupportMenu.CATEGORY_MASK;
        this.mRingBgColor = -1;
        this.mMaxCount = 60.0f;
        this.mText = "";
        this.mTextColor = SupportMenu.CATEGORY_MASK;
        this.mTextSize = 10.0f;
        this.mOffsetMax = 10.0f;
        this.mStyleMiddle = 2;
        this.mStatus = 2;
        this.mRectBackground = new RectF();
        this.mHandler = new Handler(Looper.getMainLooper());
        setOnTouchListener(this);
        initAttrs(context, attributeSet);
        this.mRunnable = new Runnable() { // from class: com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton$mRunnable$1
            @Override // java.lang.Runnable
            public void run() {
                float f;
                float f2;
                float f3;
                float f4;
                float f5;
                Handler handler;
                Handler handler2;
                NewRunOperateButton.this.mStatus = 1;
                NewRunOperateButton newRunOperateButton = NewRunOperateButton.this;
                f = newRunOperateButton.mRadiusBackground;
                newRunOperateButton.mRadiusBackground = f + 1.0f;
                NewRunOperateButton newRunOperateButton2 = NewRunOperateButton.this;
                f2 = newRunOperateButton2.mRingRadius;
                newRunOperateButton2.mRingRadius = f2 - 1.0f;
                f3 = NewRunOperateButton.this.mRadiusBackground;
                f4 = NewRunOperateButton.this.mRingRadius;
                float f6 = f3 - f4;
                f5 = NewRunOperateButton.this.mStrokeWidth;
                if (f6 < f5 * 2) {
                    handler2 = NewRunOperateButton.this.mHandler;
                    handler2.postDelayed(this, 15L);
                } else {
                    NewRunOperateButton.this.mStatus = 2;
                    handler = NewRunOperateButton.this.mHandler;
                    handler.removeCallbacks(this);
                }
                NewRunOperateButton.this.postInvalidate();
            }
        };
        this.mRunnable2 = new Runnable() { // from class: com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton$mRunnable2$1
            @Override // java.lang.Runnable
            public void run() {
                float f;
                float f2;
                float f3;
                float f4;
                float f5;
                float f6;
                Handler handler;
                Handler handler2;
                Runnable runnable;
                Handler handler3;
                NewRunOperateButton.this.mStatus = 1;
                NewRunOperateButton newRunOperateButton = NewRunOperateButton.this;
                f = newRunOperateButton.mRadiusBackground;
                newRunOperateButton.mRadiusBackground = f + 1.0f;
                NewRunOperateButton newRunOperateButton2 = NewRunOperateButton.this;
                f2 = newRunOperateButton2.mRingRadius;
                newRunOperateButton2.mRingRadius = f2 - 1.0f;
                f3 = NewRunOperateButton.this.mRadiusBackground;
                f4 = NewRunOperateButton.this.mRingRadius;
                float f7 = f3 - f4;
                f5 = NewRunOperateButton.this.mStrokeWidth;
                float f8 = f5 * 2;
                f6 = NewRunOperateButton.this.mOffsetMax;
                if (f7 < f8 + f6) {
                    handler3 = NewRunOperateButton.this.mHandler;
                    handler3.postDelayed(this, 8L);
                } else {
                    handler = NewRunOperateButton.this.mHandler;
                    handler.removeCallbacks(this);
                    handler2 = NewRunOperateButton.this.mHandler;
                    runnable = NewRunOperateButton.this.mRunnable4;
                    handler2.postDelayed(runnable, 8L);
                }
                NewRunOperateButton.this.postInvalidate();
            }
        };
        this.mRunnable3 = new Runnable() { // from class: com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton$mRunnable3$1
            @Override // java.lang.Runnable
            public void run() {
                float f;
                float f2;
                float f3;
                float f4;
                float f5;
                Handler handler;
                Handler handler2;
                NewRunOperateButton.this.mStatus = 1;
                NewRunOperateButton newRunOperateButton = NewRunOperateButton.this;
                f = newRunOperateButton.mRadiusBackground;
                newRunOperateButton.mRadiusBackground = f - 1.0f;
                NewRunOperateButton newRunOperateButton2 = NewRunOperateButton.this;
                f2 = newRunOperateButton2.mRingRadius;
                newRunOperateButton2.mRingRadius = f2 + 1.0f;
                f3 = NewRunOperateButton.this.mRadiusBackground;
                f4 = NewRunOperateButton.this.mRingRadius;
                float f6 = f3 - f4;
                f5 = NewRunOperateButton.this.mStrokeWidth;
                if (f6 > f5) {
                    handler2 = NewRunOperateButton.this.mHandler;
                    handler2.postDelayed(this, 15L);
                } else {
                    handler = NewRunOperateButton.this.mHandler;
                    handler.removeCallbacks(this);
                    NewRunOperateButton.this.mStatus = 2;
                }
                NewRunOperateButton.this.postInvalidate();
            }
        };
        this.mRunnable4 = new Runnable() { // from class: com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton$mRunnable4$1
            /* JADX WARN: Code restructure failed: missing block: B:9:0x0058, code lost:
            
                r0 = r3.this$0.mOnClickListener;
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void run() {
                /*
                    r3 = this;
                    com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton r0 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.this
                    r1 = 1
                    com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.access$setMStatus$p(r0, r1)
                    com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton r0 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.this
                    float r1 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.access$getMRadiusBackground$p(r0)
                    r2 = -1082130432(0xffffffffbf800000, float:-1.0)
                    float r1 = r1 + r2
                    com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.access$setMRadiusBackground$p(r0, r1)
                    com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton r0 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.this
                    float r1 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.access$getMRingRadius$p(r0)
                    r2 = 1065353216(0x3f800000, float:1.0)
                    float r1 = r1 + r2
                    com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.access$setMRingRadius$p(r0, r1)
                    com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton r0 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.this
                    float r0 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.access$getMRadiusBackground$p(r0)
                    com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton r1 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.this
                    float r1 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.access$getMRingRadius$p(r1)
                    float r0 = r0 - r1
                    com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton r1 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.this
                    float r1 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.access$getMStrokeWidth$p(r1)
                    int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                    if (r0 <= 0) goto L41
                    com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton r0 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.this
                    android.os.Handler r0 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.access$getMHandler$p(r0)
                    r1 = 8
                    r0.postDelayed(r3, r1)
                    goto L65
                L41:
                    com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton r0 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.this
                    android.os.Handler r0 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.access$getMHandler$p(r0)
                    r0.removeCallbacks(r3)
                    com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton r0 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.this
                    r1 = 2
                    com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.access$setMStatus$p(r0, r1)
                    com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton r0 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.this
                    com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton$OnClickListener r0 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.access$getMOnClickListener$p(r0)
                    if (r0 == 0) goto L65
                    com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton r0 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.this
                    com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton$OnClickListener r0 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.access$getMOnClickListener$p(r0)
                    if (r0 == 0) goto L65
                    com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton r1 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.this
                    r0.onOperateClick(r1)
                L65:
                    com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton r0 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.this
                    r0.postInvalidate()
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton$mRunnable4$1.run():void");
            }
        };
        this.mProgressRunnable = new Runnable() { // from class: com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton$mProgressRunnable$1
            /* JADX WARN: Code restructure failed: missing block: B:3:0x000e, code lost:
            
                r0 = r3.this$0.mOnProgressListener;
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void run() {
                /*
                    r3 = this;
                    com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton r0 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.this
                    r1 = 1
                    com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.access$setMStatus$p(r0, r1)
                    com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton r0 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.this
                    com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton$OnProgressListener r0 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.access$getMOnProgressListener$p(r0)
                    if (r0 == 0) goto L1f
                    com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton r0 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.this
                    com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton$OnProgressListener r0 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.access$getMOnProgressListener$p(r0)
                    if (r0 == 0) goto L1f
                    com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton r1 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.this
                    float r2 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.access$getMCurrentCount$p(r1)
                    r0.onProgress(r1, r2)
                L1f:
                    com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton r0 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.this
                    float r0 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.access$getMCurrentCount$p(r0)
                    com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton r1 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.this
                    float r1 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.access$getMMaxCount$p(r1)
                    int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                    if (r0 >= 0) goto L47
                    com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton r0 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.this
                    float r1 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.access$getMCurrentCount$p(r0)
                    r2 = 1065353216(0x3f800000, float:1.0)
                    float r1 = r1 + r2
                    com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.access$setMCurrentCount$p(r0, r1)
                    com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton r0 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.this
                    android.os.Handler r0 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.access$getMHandler$p(r0)
                    r1 = 15
                    r0.postDelayed(r3, r1)
                    goto L4d
                L47:
                    com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton r0 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.this
                    r1 = 2
                    com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.access$setMStatus$p(r0, r1)
                L4d:
                    com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton r0 = com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.this
                    r0.postInvalidate()
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton$mProgressRunnable$1.run():void");
            }
        };
        this.mProgressResetRunnable = new Runnable() { // from class: com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton$mProgressResetRunnable$1
            @Override // java.lang.Runnable
            public void run() {
                float f;
                float f2;
                float f3;
                float f4;
                float f5;
                float f6;
                float f7;
                float f8;
                float f9;
                float f10;
                float f11;
                RectF rectF;
                int i2;
                int i3;
                Handler handler;
                float f12;
                NewRunOperateButton.this.mStatus = 1;
                f = NewRunOperateButton.this.mCurrentCount;
                f2 = NewRunOperateButton.this.mMaxCount;
                if (f < f2) {
                    NewRunOperateButton newRunOperateButton = NewRunOperateButton.this;
                    f12 = newRunOperateButton.mCurrentCount;
                    newRunOperateButton.mCurrentCount = f12 - 1.0f;
                }
                f3 = NewRunOperateButton.this.mRadiusBackground;
                f4 = NewRunOperateButton.this.mRadiusBackground;
                if (f3 - f4 <= 0.0f) {
                    NewRunOperateButton.this.reset();
                    return;
                }
                NewRunOperateButton newRunOperateButton2 = NewRunOperateButton.this;
                f5 = newRunOperateButton2.mRadiusBackground;
                newRunOperateButton2.mRadiusBackground = f5 - 1.0f;
                NewRunOperateButton newRunOperateButton3 = NewRunOperateButton.this;
                f6 = newRunOperateButton3.mRadiusBackground;
                newRunOperateButton3.mRadiusBackground = f6 + 1.0f;
                NewRunOperateButton newRunOperateButton4 = NewRunOperateButton.this;
                f7 = newRunOperateButton4.mRingRadius;
                newRunOperateButton4.mRingRadius = f7 + 1.0f;
                f8 = NewRunOperateButton.this.mCenterX;
                f9 = NewRunOperateButton.this.mRadiusBackground;
                float f13 = f8 - f9;
                f10 = NewRunOperateButton.this.mCenterY;
                f11 = NewRunOperateButton.this.mRadiusBackground;
                float f14 = f10 - f11;
                rectF = NewRunOperateButton.this.mRectBackground;
                i2 = NewRunOperateButton.this.mWidth;
                i3 = NewRunOperateButton.this.mHeight;
                rectF.set(f13, f14, i2 - f13, i3 - f14);
                handler = NewRunOperateButton.this.mHandler;
                handler.postDelayed(this, 15L);
                NewRunOperateButton.this.postInvalidate();
            }
        };
    }

    public final void setExternalIcon(@Nullable Drawable drawable) {
        this.mExternalIcon = drawable;
        postInvalidate();
    }
}
