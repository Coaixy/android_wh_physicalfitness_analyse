package com.zjwh.android_wh_physicalfitness.view.progress;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.core.content.ContextCompat;
import com.alipay.sdk.widget.d;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.cdo.oaps.ad.OapsKey;
import com.huawei.hms.framework.common.BundleUtil;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.view.progress.RingStatisticsView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\bK\u0018\u0000  \u00012\u00020\u0001:\u0002 \u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0016\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\f2\u0006\u0010=\u001a\u00020\u0007J\"\u0010>\u001a\u00020;2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\f032\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u000703J*\u0010A\u001a\u00020;2\u0006\u0010B\u001a\u00020\f2\u0006\u0010C\u001a\u00020\f2\u0006\u0010=\u001a\u00020\u00072\n\b\u0002\u0010D\u001a\u0004\u0018\u00010\u0016J0\u0010E\u001a\u00020;2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\f032\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\f032\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u000703J\u0006\u0010H\u001a\u00020;J\u0018\u0010I\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010J\u001a\u00020\fH\u0002J\u0010\u0010K\u001a\u00020;2\u0006\u0010L\u001a\u00020MH\u0002J\u0010\u0010N\u001a\u00020;2\u0006\u0010L\u001a\u00020MH\u0002J\u0010\u0010O\u001a\u00020;2\u0006\u0010L\u001a\u00020MH\u0002J\u0010\u0010P\u001a\u00020;2\u0006\u0010L\u001a\u00020MH\u0002J\u0006\u0010Q\u001a\u00020;J\f\u0010R\u001a\b\u0012\u0004\u0012\u00020\u001603J\u0006\u0010S\u001a\u00020\u0007J\u0018\u0010T\u001a\u00020;2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010U\u001a\u00020VH\u0002J\u0006\u0010W\u001a\u00020$J\u000e\u0010X\u001a\u00020$2\u0006\u0010D\u001a\u00020\u0016J\b\u0010Y\u001a\u00020;H\u0002J\u001a\u0010Z\u001a\u00020;2\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0002J\u0010\u0010[\u001a\u00020;2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0006\u0010\\\u001a\u00020$J\b\u0010]\u001a\u00020;H\u0002J\b\u0010^\u001a\u00020;H\u0002J\b\u0010_\u001a\u00020;H\u0014J\u0010\u0010`\u001a\u00020;2\u0006\u0010L\u001a\u00020MH\u0014J\u0018\u0010a\u001a\u00020;2\u0006\u0010b\u001a\u00020\u00072\u0006\u0010c\u001a\u00020\u0007H\u0014J(\u0010d\u001a\u00020;2\u0006\u0010e\u001a\u00020\u00072\u0006\u0010f\u001a\u00020\u00072\u0006\u0010g\u001a\u00020\u00072\u0006\u0010h\u001a\u00020\u0007H\u0014J\u0006\u0010i\u001a\u00020;J\u000e\u0010j\u001a\u00020;2\u0006\u0010k\u001a\u00020\u0007J\u000e\u0010l\u001a\u00020$2\u0006\u0010D\u001a\u00020\u0016J\u0006\u0010m\u001a\u00020;J\u0006\u0010n\u001a\u00020;J\u0006\u0010o\u001a\u00020;J\u000e\u0010p\u001a\u00020;2\u0006\u0010q\u001a\u00020\nJ\u000e\u0010r\u001a\u00020;2\u0006\u0010s\u001a\u00020$J\u0010\u0010t\u001a\u00020;2\b\u0010u\u001a\u0004\u0018\u00010\u0010J\u0010\u0010v\u001a\u00020;2\b\u0010u\u001a\u0004\u0018\u00010\u0010J\u000e\u0010w\u001a\u00020;2\u0006\u0010=\u001a\u00020\u0007J\u000e\u0010x\u001a\u00020;2\u0006\u0010y\u001a\u00020\u0007J\u000e\u0010z\u001a\u00020;2\u0006\u0010{\u001a\u00020\fJ\u000e\u0010|\u001a\u00020;2\u0006\u0010}\u001a\u00020\fJ\u0010\u0010~\u001a\u00020;2\b\u0010\u007f\u001a\u0004\u0018\u00010\u0016J\u000f\u0010\u0080\u0001\u001a\u00020;2\u0006\u00109\u001a\u00020\fJ\u000f\u0010\u0081\u0001\u001a\u00020;2\u0006\u0010{\u001a\u00020\fJ\u000f\u0010\u0082\u0001\u001a\u00020;2\u0006\u0010\u0018\u001a\u00020\fJ\u0017\u0010\u0083\u0001\u001a\u00020;2\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010}\u001a\u00020\fJ\u001a\u0010\u0084\u0001\u001a\u00020;2\b\u0010\u007f\u001a\u0004\u0018\u00010\u00162\u0007\u0010\u0085\u0001\u001a\u00020\u0007J\u0010\u0010\u0086\u0001\u001a\u00020;2\u0007\u0010\u0087\u0001\u001a\u00020\u001bJ\u0010\u0010\u0088\u0001\u001a\u00020;2\u0007\u0010\u0087\u0001\u001a\u00020\u0007J\u0019\u0010\u0088\u0001\u001a\u00020;2\u0007\u0010\u0087\u0001\u001a\u00020\u001b2\u0007\u0010\u0089\u0001\u001a\u00020\u001eJ\u0010\u0010\u008a\u0001\u001a\u00020;2\u0007\u0010\u008b\u0001\u001a\u00020$J\u000f\u0010\u008c\u0001\u001a\u00020;2\u0006\u0010y\u001a\u00020\u0007J\u0010\u0010\u008d\u0001\u001a\u00020;2\u0007\u0010\u008e\u0001\u001a\u00020\fJ\u0010\u0010\u008f\u0001\u001a\u00020;2\u0007\u0010\u0090\u0001\u001a\u00020\fJ\u000f\u0010\u0091\u0001\u001a\u00020;2\u0006\u0010s\u001a\u00020$J\u0010\u0010\u0092\u0001\u001a\u00020;2\u0007\u0010\u0093\u0001\u001a\u00020$J\u0007\u0010\u0094\u0001\u001a\u00020;J\t\u0010\u0095\u0001\u001a\u00020;H\u0002J\t\u0010\u0096\u0001\u001a\u00020;H\u0002J\u0007\u0010\u0097\u0001\u001a\u00020;J\t\u0010\u0098\u0001\u001a\u00020;H\u0002J)\u0010\u0099\u0001\u001a\u00020;2\u0006\u0010k\u001a\u00020\u00072\u0006\u0010<\u001a\u00020\f2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u0007¢\u0006\u0003\u0010\u009a\u0001J5\u0010\u009b\u0001\u001a\u00020$2\u0006\u0010D\u001a\u00020\u00162\u0006\u0010B\u001a\u00020\f2\n\b\u0002\u0010C\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u0007¢\u0006\u0003\u0010\u009c\u0001J\u0011\u0010\u009d\u0001\u001a\u00020;2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eJ5\u0010\u009e\u0001\u001a\u00020;2\u0006\u0010k\u001a\u00020\u00072\u0006\u0010B\u001a\u00020\f2\n\b\u0002\u0010C\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u0007¢\u0006\u0003\u0010\u009f\u0001R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00102\u001a\b\u0012\u0004\u0012\u00020\u001603X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006¡\u0001"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/progress/RingStatisticsView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "animationDuration", "", "animationProgress", "", "animator", "Landroid/animation/ValueAnimator;", "avatarBitmap", "Landroid/graphics/Bitmap;", "avatarFrameBitmap", "avatarFramePaint", "Landroid/graphics/Paint;", "avatarFrameSize", "avatarFrameUrl", "", "avatarPaint", "avatarSize", "avatarUrl", "backgroundColors", "", "backgroundPaint", "currentValues", "", "defaultAvatarFrameResId", "defaultAvatarResId", "gapAngle", "height", "isAnimationEnabled", "", "isCounterClockwise", "isDataLoaded", "isSegmentProgressMode", "loadingAnimator", "loadingProgress", "mColors", "mPaint", "mPercent", "mRectF", "Landroid/graphics/RectF;", "mRingWidth", "maxValues", "radius", "segmentIds", "", "showLoadingAnimation", "targetCurrentValues", "targetPercent", "useCustomBackgroundStyle", "useImageFrame", "width", "addPercentSegment", "", "percent", "color", "addPercentSegments", "percentList", "colorList", "addSegmentProgressData", "currentValue", "maxValue", "segmentId", "addSegmentProgressDataList", "currentValuesList", "maxValuesList", "clearAllSegments", "dp2px", "dpValue", "drawAvatar", "canvas", "Landroid/graphics/Canvas;", "drawLoadingState", "drawPercentageSegments", "drawSegmentProgress", "finishAnimation", "getAllSegmentIds", "getSegmentCount", "handleArrayAttributes", "array", "Landroid/content/res/TypedArray;", "hasData", "hasSegment", "init", "initAttr", "initSize", "isLoading", "loadDefaultAvatar", "loadDefaultAvatarFrame", "onDetachedFromWindow", "onDraw", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onSizeChanged", IAdInterListener.AdReqParam.WIDTH, "h", "oldw", "oldh", d.n, "removeSegment", "index", "removeSegmentById", "resetBackgroundStyle", "resetToLoadingState", "restartAnimation", "setAnimationDuration", "duration", "setAnimationEnabled", "enabled", "setAvatarBitmap", "bitmap", "setAvatarFrameBitmap", "setAvatarFrameColor", "setAvatarFrameResource", "resId", "setAvatarFrameSize", OapsKey.KEY_SIZE, "setAvatarFrameSizeWithAutoAvatar", "frameSize", "setAvatarFrameUrl", "url", "setAvatarFrameWidth", "setAvatarSize", "setAvatarSizeWithAutoFrame", "setAvatarSizes", "setAvatarUrl", "defaultIcon", "setBackgroundColors", "colors", "setBackgroundStyle", "widths", "setCounterClockwise", "counterClockwise", "setDefaultAvatar", "setGapAngle", "angle", "setRingWidth", "ringWidth", "setSegmentProgressMode", "setUseImageFrame", "useImage", "startLoadingAnimation", "startPercentAnimation", "startSegmentProgressAnimation", "stopAnimation", "stopLoadingAnimation", "updatePercentSegment", "(IFLjava/lang/Integer;)V", "updateSegmentById", "(Ljava/lang/String;FLjava/lang/Float;Ljava/lang/Integer;)Z", "updateSegmentProgress", "updateSegmentProgressData", "(IFLjava/lang/Float;Ljava/lang/Integer;)V", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRingStatisticsView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RingStatisticsView.kt\ncom/zjwh/android_wh_physicalfitness/view/progress/RingStatisticsView\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1441:1\n11065#2:1442\n11400#2,3:1443\n11065#2:1446\n11400#2,3:1447\n11065#2:1450\n11400#2,3:1451\n1#3:1454\n1559#4:1455\n1590#4,4:1456\n*S KotlinDebug\n*F\n+ 1 RingStatisticsView.kt\ncom/zjwh/android_wh_physicalfitness/view/progress/RingStatisticsView\n*L\n208#1:1442\n208#1:1443,3\n223#1:1446\n223#1:1447,3\n237#1:1450\n237#1:1451,3\n1288#1:1455\n1288#1:1456,4\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RingStatisticsView extends View {
    private static final float AVATAR_RATIO = 0.7f;
    private static final float DEFAULT_GAP_ANGLE = 20.0f;
    private static final int DEFAULT_RINGWIDTH = 20;
    private static final long LOADING_ANIMATION_DURATION = 1500;
    private long animationDuration;
    private float animationProgress;

    @Nullable
    private ValueAnimator animator;

    @Nullable
    private Bitmap avatarBitmap;

    @Nullable
    private Bitmap avatarFrameBitmap;

    @NotNull
    private Paint avatarFramePaint;
    private float avatarFrameSize;

    @Nullable
    private String avatarFrameUrl;

    @NotNull
    private Paint avatarPaint;
    private float avatarSize;

    @Nullable
    private String avatarUrl;

    @NotNull
    private int[] backgroundColors;

    @NotNull
    private Paint backgroundPaint;

    @NotNull
    private float[] currentValues;
    private int defaultAvatarFrameResId;
    private int defaultAvatarResId;
    private float gapAngle;
    private int height;
    private boolean isAnimationEnabled;
    private boolean isCounterClockwise;
    private boolean isDataLoaded;
    private boolean isSegmentProgressMode;

    @Nullable
    private ValueAnimator loadingAnimator;
    private float loadingProgress;

    @NotNull
    private int[] mColors;
    private Paint mPaint;

    @NotNull
    private float[] mPercent;
    private RectF mRectF;
    private float mRingWidth;

    @NotNull
    private float[] maxValues;
    private int radius;

    @NotNull
    private List<String> segmentIds;
    private boolean showLoadingAnimation;

    @NotNull
    private float[] targetCurrentValues;

    @NotNull
    private float[] targetPercent;
    private boolean useCustomBackgroundStyle;
    private boolean useImageFrame;
    private int width;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RingStatisticsView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ void addSegmentProgressData$default(RingStatisticsView ringStatisticsView, float f, float f2, int i, String str, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            str = null;
        }
        ringStatisticsView.addSegmentProgressData(f, f2, i, str);
    }

    private final int dp2px(Context context, float dpValue) {
        return (int) ((dpValue * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private final void drawAvatar(Canvas canvas) {
        float width;
        float f;
        Bitmap bitmap;
        float f2 = this.width / 2.0f;
        float f3 = this.height / 2.0f;
        float f4 = this.avatarFrameSize;
        if (f4 > 0.0f) {
            width = f4 / 2.0f;
            float f5 = this.avatarSize;
            if (f5 > 0.0f) {
                f = f5 / 2.0f;
            }
            f = width * 0.7f;
        } else {
            float f6 = this.avatarSize;
            if (f6 > 0.0f) {
                f = f6 / 2.0f;
                width = f / 0.7f;
            } else {
                RectF rectF = this.mRectF;
                if (rectF == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRectF");
                    rectF = null;
                }
                width = ((rectF.width() / 2.0f) - this.mRingWidth) * 0.6f;
                f = width * 0.7f;
            }
        }
        Bitmap bitmap2 = this.avatarBitmap;
        if (bitmap2 != null) {
            Matrix matrix = new Matrix();
            float min = (f * 2.0f) / Math.min(bitmap2.getWidth(), bitmap2.getHeight());
            matrix.setScale(min, min);
            matrix.postTranslate(f2 - f, f3 - f);
            Path path = new Path();
            path.addCircle(f2, f3, f, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(path);
            canvas.drawBitmap(bitmap2, matrix, this.avatarPaint);
            canvas.restore();
        }
        if (!this.useImageFrame || (bitmap = this.avatarFrameBitmap) == null || bitmap == null) {
            return;
        }
        Matrix matrix2 = new Matrix();
        float min2 = (2.0f * width) / Math.min(bitmap.getWidth(), bitmap.getHeight());
        matrix2.setScale(min2, min2);
        matrix2.postTranslate(f2 - width, f3 - width);
        Path path2 = new Path();
        path2.addCircle(f2, f3, width, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(path2);
        canvas.drawBitmap(bitmap, matrix2, this.avatarPaint);
        canvas.restore();
    }

    private final void drawLoadingState(Canvas canvas) {
        RectF rectF;
        RectF rectF2;
        Paint paint;
        this.backgroundPaint.setColor(ContextCompat.getColor(getContext(), R.color.color_primary_weak));
        this.backgroundPaint.setStrokeWidth(this.mRingWidth);
        RectF rectF3 = this.mRectF;
        if (rectF3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRectF");
            rectF = null;
        } else {
            rectF = rectF3;
        }
        canvas.drawArc(rectF, 0.0f, 360.0f, false, this.backgroundPaint);
        if (this.loadingProgress > 0.0f) {
            Paint paint2 = this.mPaint;
            if (paint2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPaint");
                paint2 = null;
            }
            paint2.setColor(ContextCompat.getColor(getContext(), R.color.color_primary));
            Paint paint3 = this.mPaint;
            if (paint3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPaint");
                paint3 = null;
            }
            paint3.setStrokeWidth(this.mRingWidth);
            float f = this.loadingProgress * 360.0f;
            RectF rectF4 = this.mRectF;
            if (rectF4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRectF");
                rectF2 = null;
            } else {
                rectF2 = rectF4;
            }
            Paint paint4 = this.mPaint;
            if (paint4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPaint");
                paint = null;
            } else {
                paint = paint4;
            }
            canvas.drawArc(rectF2, -90.0f, f, false, paint);
        }
    }

    private final void drawPercentageSegments(Canvas canvas) {
        RectF rectF;
        Paint paint;
        float[] fArr = this.mPercent;
        if (fArr.length == 0) {
            return;
        }
        float length = 360.0f - (fArr.length > 1 ? this.gapAngle * fArr.length : 0.0f);
        float f = fArr.length > 1 ? (-90.0f) + (this.gapAngle / 2.0f) : -90.0f;
        Paint paint2 = this.mPaint;
        if (paint2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPaint");
            paint2 = null;
        }
        paint2.setStrokeWidth(this.mRingWidth);
        int length2 = this.mPercent.length;
        for (int i = 0; i < length2; i++) {
            Paint paint3 = this.mPaint;
            if (paint3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPaint");
                paint3 = null;
            }
            int[] iArr = this.mColors;
            paint3.setColor(iArr[i % iArr.length]);
            float f2 = length * this.mPercent[i];
            float f3 = f2 * this.animationProgress;
            if (f3 > 0.0f) {
                RectF rectF2 = this.mRectF;
                if (rectF2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRectF");
                    rectF = null;
                } else {
                    rectF = rectF2;
                }
                Paint paint4 = this.mPaint;
                if (paint4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPaint");
                    paint = null;
                } else {
                    paint = paint4;
                }
                canvas.drawArc(rectF, f, f3, false, paint);
            }
            f += f2 + this.gapAngle;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void drawSegmentProgress(android.graphics.Canvas r14) {
        /*
            Method dump skipped, instructions count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.view.progress.RingStatisticsView.drawSegmentProgress(android.graphics.Canvas):void");
    }

    private final void handleArrayAttributes(Context context, TypedArray array) {
        int resourceId = array.getResourceId(R.styleable.RingStatisticsView_rsv_ProgressColors, 0);
        if (resourceId != 0) {
            try {
                int[] intArray = context.getResources().getIntArray(resourceId);
                Intrinsics.checkNotNullExpressionValue(intArray, "getIntArray(...)");
                if (!(intArray.length == 0)) {
                    this.mColors = intArray;
                }
            } catch (Exception unused) {
            }
        }
        int resourceId2 = array.getResourceId(R.styleable.RingStatisticsView_rsv_PercentValues, 0);
        if (resourceId2 != 0) {
            try {
                String[] stringArray = context.getResources().getStringArray(resourceId2);
                Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
                if (!(stringArray.length == 0)) {
                    ArrayList arrayList = new ArrayList(stringArray.length);
                    for (String str : stringArray) {
                        Intrinsics.checkNotNull(str);
                        arrayList.add(Float.valueOf(Float.parseFloat(str)));
                    }
                    float[] floatArray = CollectionsKt.toFloatArray(arrayList);
                    this.mPercent = floatArray;
                    float[] copyOf = Arrays.copyOf(floatArray, floatArray.length);
                    Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
                    this.targetPercent = copyOf;
                }
            } catch (Exception unused2) {
            }
        }
        int resourceId3 = array.getResourceId(R.styleable.RingStatisticsView_rsv_CurrentValues, 0);
        if (resourceId3 != 0) {
            try {
                String[] stringArray2 = context.getResources().getStringArray(resourceId3);
                Intrinsics.checkNotNullExpressionValue(stringArray2, "getStringArray(...)");
                if (!(stringArray2.length == 0)) {
                    ArrayList arrayList2 = new ArrayList(stringArray2.length);
                    for (String str2 : stringArray2) {
                        Intrinsics.checkNotNull(str2);
                        arrayList2.add(Float.valueOf(Float.parseFloat(str2)));
                    }
                    float[] floatArray2 = CollectionsKt.toFloatArray(arrayList2);
                    this.currentValues = floatArray2;
                    float[] copyOf2 = Arrays.copyOf(floatArray2, floatArray2.length);
                    Intrinsics.checkNotNullExpressionValue(copyOf2, "copyOf(...)");
                    this.targetCurrentValues = copyOf2;
                }
            } catch (Exception unused3) {
            }
        }
        int resourceId4 = array.getResourceId(R.styleable.RingStatisticsView_rsv_MaxValues, 0);
        if (resourceId4 != 0) {
            try {
                String[] stringArray3 = context.getResources().getStringArray(resourceId4);
                Intrinsics.checkNotNullExpressionValue(stringArray3, "getStringArray(...)");
                if (!(stringArray3.length == 0)) {
                    ArrayList arrayList3 = new ArrayList(stringArray3.length);
                    for (String str3 : stringArray3) {
                        Intrinsics.checkNotNull(str3);
                        arrayList3.add(Float.valueOf(Float.parseFloat(str3)));
                    }
                    this.maxValues = CollectionsKt.toFloatArray(arrayList3);
                }
            } catch (Exception unused4) {
            }
        }
    }

    private final void init() {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setDither(true);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(this.mRingWidth);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        this.mPaint = paint;
        this.mRectF = new RectF();
        Paint paint2 = this.avatarFramePaint;
        paint2.setAntiAlias(true);
        paint2.setStyle(style);
        paint2.setStrokeWidth(4.0f);
        paint2.setColor(-1);
        Paint paint3 = this.avatarPaint;
        paint3.setAntiAlias(true);
        paint3.setFilterBitmap(true);
        Paint paint4 = this.backgroundPaint;
        paint4.setAntiAlias(true);
        paint4.setDither(true);
        paint4.setStyle(style);
        paint4.setStrokeWidth(this.mRingWidth);
        paint4.setStrokeCap(cap);
        paint4.setColor(Color.parseColor("#E5E5E5"));
        loadDefaultAvatar();
        loadDefaultAvatarFrame();
    }

    private final void initAttr(Context context, AttributeSet attrs) {
        if (attrs != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.RingStatisticsView);
            Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
            try {
                this.mRingWidth = obtainStyledAttributes.getDimension(R.styleable.RingStatisticsView_rsv_RingWidth, dp2px(context, 20.0f));
                this.gapAngle = obtainStyledAttributes.getFloat(R.styleable.RingStatisticsView_rsv_GapAngle, 20.0f);
                this.isSegmentProgressMode = obtainStyledAttributes.getBoolean(R.styleable.RingStatisticsView_rsv_SegmentProgressMode, true);
                this.isAnimationEnabled = obtainStyledAttributes.getBoolean(R.styleable.RingStatisticsView_rsv_AnimationEnabled, true);
                this.animationDuration = obtainStyledAttributes.getInteger(R.styleable.RingStatisticsView_rsv_AnimationDuration, 1500);
                this.defaultAvatarResId = obtainStyledAttributes.getResourceId(R.styleable.RingStatisticsView_rsv_DefaultAvatarRes, R.drawable.default_round_female);
                this.avatarSize = obtainStyledAttributes.getDimension(R.styleable.RingStatisticsView_rsv_AvatarSize, 0.0f);
                this.avatarFrameSize = obtainStyledAttributes.getDimension(R.styleable.RingStatisticsView_rsv_AvatarFrameSize, 0.0f);
                this.avatarFramePaint.setColor(obtainStyledAttributes.getColor(R.styleable.RingStatisticsView_rsv_AvatarFrameColor, -1));
                this.avatarFramePaint.setStrokeWidth(obtainStyledAttributes.getDimension(R.styleable.RingStatisticsView_rsv_AvatarFrameWidth, 4.0f));
                this.useImageFrame = obtainStyledAttributes.getBoolean(R.styleable.RingStatisticsView_rsv_UseImageFrame, false);
                this.backgroundPaint.setColor(obtainStyledAttributes.getColor(R.styleable.RingStatisticsView_rsv_BackgroundColor, Color.parseColor("#E5E5E5")));
                this.useCustomBackgroundStyle = obtainStyledAttributes.getBoolean(R.styleable.RingStatisticsView_rsv_UseCustomBackgroundStyle, false);
                handleArrayAttributes(context, obtainStyledAttributes);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
    }

    private final void initSize(Context context) {
        if (this.mRingWidth == 0.0f) {
            this.mRingWidth = dp2px(context, 20.0f);
        }
    }

    private final void loadDefaultAvatar() {
        if (this.defaultAvatarResId == 0 || this.avatarBitmap != null) {
            return;
        }
        try {
            this.avatarBitmap = BitmapFactory.decodeResource(getResources(), this.defaultAvatarResId);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final void loadDefaultAvatarFrame() {
        if (this.defaultAvatarFrameResId != 0 && this.avatarFrameBitmap == null && this.useImageFrame) {
            try {
                this.avatarFrameBitmap = BitmapFactory.decodeResource(getResources(), this.defaultAvatarFrameResId);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startLoadingAnimation$lambda$19$lambda$18(RingStatisticsView this$0, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.loadingProgress = ((Float) animatedValue).floatValue();
        this$0.invalidate();
    }

    private final void startPercentAnimation() {
        stopAnimation();
        float[] fArr = this.mPercent;
        final float[] copyOf = Arrays.copyOf(fArr, fArr.length);
        Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
        if (copyOf.length == 0 || copyOf.length != this.targetPercent.length) {
            int length = this.targetPercent.length;
            float[] fArr2 = new float[length];
            for (int i = 0; i < length; i++) {
                fArr2[i] = 0.0f;
            }
            this.mPercent = fArr2;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(this.animationDuration);
        ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: to0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                RingStatisticsView.startPercentAnimation$lambda$12$lambda$11(RingStatisticsView.this, copyOf, valueAnimator);
            }
        });
        ofFloat.start();
        this.animator = ofFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startPercentAnimation$lambda$12$lambda$11(RingStatisticsView this$0, float[] startPercent, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(startPercent, "$startPercent");
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.animationProgress = ((Float) animatedValue).floatValue();
        int length = this$0.mPercent.length;
        int i = 0;
        while (i < length) {
            float f = i < startPercent.length ? startPercent[i] : 0.0f;
            this$0.mPercent[i] = f + ((this$0.targetPercent[i] - f) * this$0.animationProgress);
            i++;
        }
        this$0.invalidate();
    }

    private final void startSegmentProgressAnimation() {
        stopAnimation();
        float[] fArr = this.currentValues;
        final float[] copyOf = Arrays.copyOf(fArr, fArr.length);
        Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
        if (copyOf.length == 0 || copyOf.length != this.targetCurrentValues.length) {
            int length = this.targetCurrentValues.length;
            float[] fArr2 = new float[length];
            for (int i = 0; i < length; i++) {
                fArr2[i] = 0.0f;
            }
            this.currentValues = fArr2;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(this.animationDuration);
        ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: so0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                RingStatisticsView.startSegmentProgressAnimation$lambda$14$lambda$13(RingStatisticsView.this, copyOf, valueAnimator);
            }
        });
        ofFloat.start();
        this.animator = ofFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startSegmentProgressAnimation$lambda$14$lambda$13(RingStatisticsView this$0, float[] startValues, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(startValues, "$startValues");
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.animationProgress = ((Float) animatedValue).floatValue();
        int length = this$0.currentValues.length;
        int i = 0;
        while (i < length) {
            float f = i < startValues.length ? startValues[i] : 0.0f;
            this$0.currentValues[i] = f + ((this$0.targetCurrentValues[i] - f) * this$0.animationProgress);
            i++;
        }
        this$0.invalidate();
    }

    private final void stopLoadingAnimation() {
        this.showLoadingAnimation = false;
        ValueAnimator valueAnimator = this.loadingAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.loadingAnimator = null;
    }

    public static /* synthetic */ void updatePercentSegment$default(RingStatisticsView ringStatisticsView, int i, float f, Integer num, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            num = null;
        }
        ringStatisticsView.updatePercentSegment(i, f, num);
    }

    public static /* synthetic */ boolean updateSegmentById$default(RingStatisticsView ringStatisticsView, String str, float f, Float f2, Integer num, int i, Object obj) {
        if ((i & 4) != 0) {
            f2 = null;
        }
        if ((i & 8) != 0) {
            num = null;
        }
        return ringStatisticsView.updateSegmentById(str, f, f2, num);
    }

    public static /* synthetic */ void updateSegmentProgressData$default(RingStatisticsView ringStatisticsView, int i, float f, Float f2, Integer num, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            f2 = null;
        }
        if ((i2 & 8) != 0) {
            num = null;
        }
        ringStatisticsView.updateSegmentProgressData(i, f, f2, num);
    }

    public final void addPercentSegment(float percent, int color) {
        List<Float> mutableList = ArraysKt.toMutableList(this.mPercent);
        List<Integer> mutableList2 = ArraysKt.toMutableList(this.mColors);
        mutableList.add(Float.valueOf(percent));
        mutableList2.add(Integer.valueOf(color));
        this.targetPercent = CollectionsKt.toFloatArray(mutableList);
        this.mColors = CollectionsKt.toIntArray(mutableList2);
        this.isSegmentProgressMode = false;
        stopLoadingAnimation();
        this.isDataLoaded = true;
        if (this.isAnimationEnabled) {
            startPercentAnimation();
            return;
        }
        float[] fArr = this.targetPercent;
        float[] copyOf = Arrays.copyOf(fArr, fArr.length);
        Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
        this.mPercent = copyOf;
        invalidate();
    }

    public final void addPercentSegments(@NotNull List<Float> percentList, @NotNull List<Integer> colorList) {
        Intrinsics.checkNotNullParameter(percentList, "percentList");
        Intrinsics.checkNotNullParameter(colorList, "colorList");
        if (percentList.size() != colorList.size()) {
            throw new IllegalArgumentException("percentList and colorList must have same size".toString());
        }
        List<Float> mutableList = ArraysKt.toMutableList(this.mPercent);
        List<Integer> mutableList2 = ArraysKt.toMutableList(this.mColors);
        mutableList.addAll(percentList);
        mutableList2.addAll(colorList);
        this.targetPercent = CollectionsKt.toFloatArray(mutableList);
        this.mColors = CollectionsKt.toIntArray(mutableList2);
        this.isSegmentProgressMode = false;
        stopLoadingAnimation();
        this.isDataLoaded = true;
        if (this.isAnimationEnabled) {
            startPercentAnimation();
            return;
        }
        float[] fArr = this.targetPercent;
        float[] copyOf = Arrays.copyOf(fArr, fArr.length);
        Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
        this.mPercent = copyOf;
        invalidate();
    }

    public final void addSegmentProgressData(float currentValue, float maxValue, int color, @Nullable String segmentId) {
        if (segmentId == null) {
            segmentId = "segment_" + System.currentTimeMillis() + BundleUtil.UNDERLINE_TAG + this.currentValues.length;
        }
        int indexOf = this.segmentIds.indexOf(segmentId);
        if (indexOf == -1) {
            float[] fArr = this.currentValues;
            if (fArr.length >= 3) {
                AppExtendKt.log("已达到最大分段数(3)，无法添加新分段");
                return;
            }
            List<Float> mutableList = ArraysKt.toMutableList(fArr);
            List<Float> mutableList2 = ArraysKt.toMutableList(this.maxValues);
            List<Integer> mutableList3 = ArraysKt.toMutableList(this.mColors);
            List<String> mutableList4 = CollectionsKt.toMutableList((Collection) this.segmentIds);
            mutableList.add(Float.valueOf(currentValue));
            mutableList2.add(Float.valueOf(maxValue));
            mutableList3.add(Integer.valueOf(color));
            mutableList4.add(segmentId);
            this.targetCurrentValues = CollectionsKt.toFloatArray(mutableList);
            this.maxValues = CollectionsKt.toFloatArray(mutableList2);
            this.mColors = CollectionsKt.toIntArray(mutableList3);
            this.segmentIds = mutableList4;
            this.isSegmentProgressMode = true;
            stopLoadingAnimation();
            this.isDataLoaded = true;
            float[] fArr2 = this.targetCurrentValues;
            float[] copyOf = Arrays.copyOf(fArr2, fArr2.length);
            Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
            this.currentValues = copyOf;
            this.animationProgress = 1.0f;
            invalidate();
            return;
        }
        AppExtendKt.log("段标识符 " + segmentId + " 已存在，更新数据：currentValue=" + currentValue + ", maxValue=" + maxValue);
        float[] fArr3 = this.currentValues;
        float[] copyOf2 = Arrays.copyOf(fArr3, fArr3.length);
        Intrinsics.checkNotNullExpressionValue(copyOf2, "copyOf(...)");
        float[] fArr4 = this.maxValues;
        float[] copyOf3 = Arrays.copyOf(fArr4, fArr4.length);
        Intrinsics.checkNotNullExpressionValue(copyOf3, "copyOf(...)");
        int[] iArr = this.mColors;
        int[] copyOf4 = Arrays.copyOf(iArr, iArr.length);
        Intrinsics.checkNotNullExpressionValue(copyOf4, "copyOf(...)");
        copyOf2[indexOf] = currentValue;
        copyOf3[indexOf] = maxValue;
        copyOf4[indexOf] = color;
        this.targetCurrentValues = copyOf2;
        this.currentValues = copyOf2;
        this.maxValues = copyOf3;
        this.mColors = copyOf4;
        this.animationProgress = 1.0f;
        invalidate();
    }

    public final void addSegmentProgressDataList(@NotNull List<Float> currentValuesList, @NotNull List<Float> maxValuesList, @NotNull List<Integer> colorList) {
        Intrinsics.checkNotNullParameter(currentValuesList, "currentValuesList");
        Intrinsics.checkNotNullParameter(maxValuesList, "maxValuesList");
        Intrinsics.checkNotNullParameter(colorList, "colorList");
        if (currentValuesList.size() != maxValuesList.size() || maxValuesList.size() != colorList.size()) {
            throw new IllegalArgumentException("all lists must have same size".toString());
        }
        List<Float> mutableList = ArraysKt.toMutableList(this.currentValues);
        List<Float> mutableList2 = ArraysKt.toMutableList(this.maxValues);
        List<Integer> mutableList3 = ArraysKt.toMutableList(this.mColors);
        List<String> mutableList4 = CollectionsKt.toMutableList((Collection) this.segmentIds);
        mutableList.addAll(currentValuesList);
        mutableList2.addAll(maxValuesList);
        mutableList3.addAll(colorList);
        List<Float> list = currentValuesList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ((Number) obj).floatValue();
            arrayList.add("segment_" + System.currentTimeMillis() + BundleUtil.UNDERLINE_TAG + i);
            i = i2;
        }
        mutableList4.addAll(arrayList);
        this.targetCurrentValues = CollectionsKt.toFloatArray(mutableList);
        this.maxValues = CollectionsKt.toFloatArray(mutableList2);
        this.mColors = CollectionsKt.toIntArray(mutableList3);
        this.segmentIds = mutableList4;
        this.isSegmentProgressMode = true;
        stopLoadingAnimation();
        this.isDataLoaded = true;
        if (this.isAnimationEnabled) {
            startSegmentProgressAnimation();
            return;
        }
        float[] fArr = this.targetCurrentValues;
        float[] copyOf = Arrays.copyOf(fArr, fArr.length);
        Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
        this.currentValues = copyOf;
        invalidate();
    }

    public final void clearAllSegments() {
        this.mPercent = new float[0];
        this.currentValues = new float[0];
        this.targetPercent = new float[0];
        this.targetCurrentValues = new float[0];
        this.mColors = new int[0];
        this.maxValues = new float[0];
        this.segmentIds = CollectionsKt.emptyList();
        this.backgroundColors = new int[0];
        this.useCustomBackgroundStyle = false;
        this.isDataLoaded = false;
        this.animationProgress = 1.0f;
        stopAnimation();
        stopLoadingAnimation();
        AppExtendKt.log("清除所有分段数据，视图已重置");
        invalidate();
    }

    public final void finishAnimation() {
        stopAnimation();
        this.animationProgress = 1.0f;
        boolean z = this.isSegmentProgressMode;
        if (z) {
            float[] fArr = this.targetCurrentValues;
            if (!(fArr.length == 0)) {
                float[] copyOf = Arrays.copyOf(fArr, fArr.length);
                Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
                this.currentValues = copyOf;
                invalidate();
            }
        }
        if (!z) {
            float[] fArr2 = this.targetPercent;
            if (!(fArr2.length == 0)) {
                float[] copyOf2 = Arrays.copyOf(fArr2, fArr2.length);
                Intrinsics.checkNotNullExpressionValue(copyOf2, "copyOf(...)");
                this.mPercent = copyOf2;
            }
        }
        invalidate();
    }

    @NotNull
    public final List<String> getAllSegmentIds() {
        return CollectionsKt.toList(this.segmentIds);
    }

    public final int getSegmentCount() {
        return this.isSegmentProgressMode ? this.currentValues.length : this.mPercent.length;
    }

    public final boolean hasData() {
        if (!this.isDataLoaded) {
            return false;
        }
        if (!(!(this.mPercent.length == 0))) {
            if (!(!(this.currentValues.length == 0))) {
                return false;
            }
        }
        return true;
    }

    public final boolean hasSegment(@NotNull String segmentId) {
        Intrinsics.checkNotNullParameter(segmentId, "segmentId");
        return this.segmentIds.contains(segmentId);
    }

    /* renamed from: isLoading, reason: from getter */
    public final boolean getShowLoadingAnimation() {
        return this.showLoadingAnimation;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopAnimation();
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (!this.isDataLoaded && this.showLoadingAnimation) {
            drawLoadingState(canvas);
        } else if (this.isSegmentProgressMode) {
            drawSegmentProgress(canvas);
        } else {
            drawPercentageSegments(canvas);
        }
        drawAvatar(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        int max = Math.max(View.MeasureSpec.getSize(widthMeasureSpec), View.MeasureSpec.getSize(heightMeasureSpec));
        setMeasuredDimension(max, max);
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        this.width = getWidth();
        this.height = getHeight();
        int paddingLeft = (this.width - getPaddingLeft()) - getPaddingRight();
        int paddingTop = (this.height - getPaddingTop()) - getPaddingBottom();
        float min = (Math.min(paddingLeft, paddingTop) - this.mRingWidth) / 2.0f;
        float paddingLeft2 = getPaddingLeft() + (paddingLeft / 2.0f);
        float paddingTop2 = getPaddingTop() + (paddingTop / 2.0f);
        RectF rectF = this.mRectF;
        Paint paint = null;
        if (rectF == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRectF");
            rectF = null;
        }
        rectF.set(paddingLeft2 - min, paddingTop2 - min, paddingLeft2 + min, paddingTop2 + min);
        this.radius = (int) (min - (this.mRingWidth / 2));
        Paint paint2 = this.mPaint;
        if (paint2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPaint");
        } else {
            paint = paint2;
        }
        paint.setStrokeWidth(this.mRingWidth);
        this.backgroundPaint.setStrokeWidth(this.mRingWidth);
    }

    public final void refresh() {
        postInvalidate();
    }

    public final void removeSegment(int index) {
        if (!this.isSegmentProgressMode) {
            if (index >= 0) {
                float[] fArr = this.targetPercent;
                if (index < fArr.length) {
                    List<Float> mutableList = ArraysKt.toMutableList(fArr);
                    List<Integer> mutableList2 = ArraysKt.toMutableList(this.mColors);
                    mutableList.remove(index);
                    mutableList2.remove(index);
                    this.targetPercent = CollectionsKt.toFloatArray(mutableList);
                    this.mColors = CollectionsKt.toIntArray(mutableList2);
                    if (this.isAnimationEnabled) {
                        startPercentAnimation();
                        return;
                    }
                    float[] fArr2 = this.targetPercent;
                    float[] copyOf = Arrays.copyOf(fArr2, fArr2.length);
                    Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
                    this.mPercent = copyOf;
                    invalidate();
                    return;
                }
                return;
            }
            return;
        }
        if (index >= 0) {
            float[] fArr3 = this.targetCurrentValues;
            if (index < fArr3.length) {
                List<Float> mutableList3 = ArraysKt.toMutableList(fArr3);
                List<Float> mutableList4 = ArraysKt.toMutableList(this.maxValues);
                List<Integer> mutableList5 = ArraysKt.toMutableList(this.mColors);
                List<String> mutableList6 = CollectionsKt.toMutableList((Collection) this.segmentIds);
                mutableList3.remove(index);
                mutableList4.remove(index);
                mutableList5.remove(index);
                mutableList6.remove(index);
                this.targetCurrentValues = CollectionsKt.toFloatArray(mutableList3);
                this.maxValues = CollectionsKt.toFloatArray(mutableList4);
                this.mColors = CollectionsKt.toIntArray(mutableList5);
                this.segmentIds = mutableList6;
                if (this.isAnimationEnabled) {
                    startSegmentProgressAnimation();
                    return;
                }
                float[] fArr4 = this.targetCurrentValues;
                float[] copyOf2 = Arrays.copyOf(fArr4, fArr4.length);
                Intrinsics.checkNotNullExpressionValue(copyOf2, "copyOf(...)");
                this.currentValues = copyOf2;
                invalidate();
            }
        }
    }

    public final boolean removeSegmentById(@NotNull String segmentId) {
        Intrinsics.checkNotNullParameter(segmentId, "segmentId");
        int indexOf = this.segmentIds.indexOf(segmentId);
        if (indexOf != -1) {
            removeSegment(indexOf);
            return true;
        }
        System.out.println((Object) ("段标识符 " + segmentId + " 不存在"));
        return false;
    }

    public final void resetBackgroundStyle() {
        this.useCustomBackgroundStyle = false;
        this.backgroundColors = new int[0];
        invalidate();
    }

    public final void resetToLoadingState() {
        this.mPercent = new float[0];
        this.currentValues = new float[0];
        this.targetPercent = new float[0];
        this.targetCurrentValues = new float[0];
        this.mColors = new int[0];
        this.maxValues = new float[0];
        this.segmentIds = CollectionsKt.emptyList();
        stopAnimation();
        stopLoadingAnimation();
        startLoadingAnimation();
    }

    public final void restartAnimation() {
        boolean z = this.isSegmentProgressMode;
        if (z) {
            if (!(this.targetCurrentValues.length == 0)) {
                startSegmentProgressAnimation();
                return;
            }
        }
        if (z) {
            return;
        }
        if (!(this.targetPercent.length == 0)) {
            startPercentAnimation();
        }
    }

    public final void setAnimationDuration(long duration) {
        this.animationDuration = duration;
    }

    public final void setAnimationEnabled(boolean enabled) {
        this.isAnimationEnabled = enabled;
    }

    public final void setAvatarBitmap(@Nullable Bitmap bitmap) {
        this.avatarBitmap = bitmap;
        invalidate();
    }

    public final void setAvatarFrameBitmap(@Nullable Bitmap bitmap) {
        this.avatarFrameBitmap = bitmap;
        this.useImageFrame = bitmap != null;
        invalidate();
    }

    public final void setAvatarFrameColor(int color) {
        this.useImageFrame = false;
        this.avatarFramePaint.setColor(color);
        invalidate();
    }

    public final void setAvatarFrameResource(int resId) {
        this.defaultAvatarFrameResId = resId;
        this.avatarFrameBitmap = BitmapFactory.decodeResource(getResources(), resId);
        this.useImageFrame = true;
        invalidate();
    }

    public final void setAvatarFrameSize(float size) {
        this.avatarFrameSize = size;
        invalidate();
    }

    public final void setAvatarFrameSizeWithAutoAvatar(float frameSize) {
        this.avatarFrameSize = frameSize;
        this.avatarSize = frameSize * 0.7f;
        invalidate();
    }

    public final void setAvatarFrameUrl(@Nullable String url) {
        this.avatarFrameUrl = url;
        if (url != null && url.length() != 0) {
            Glide.with(getContext()).asBitmap().load(url).into((RequestBuilder<Bitmap>) new CustomTarget<Bitmap>() { // from class: com.zjwh.android_wh_physicalfitness.view.progress.RingStatisticsView$setAvatarFrameUrl$1
                @Override // com.bumptech.glide.request.target.Target
                public void onLoadCleared(@Nullable Drawable placeholder) {
                    int i;
                    int i2;
                    i = RingStatisticsView.this.defaultAvatarFrameResId;
                    if (i == 0) {
                        RingStatisticsView.this.useImageFrame = false;
                        RingStatisticsView.this.invalidate();
                    } else {
                        RingStatisticsView ringStatisticsView = RingStatisticsView.this;
                        i2 = ringStatisticsView.defaultAvatarFrameResId;
                        ringStatisticsView.setAvatarFrameResource(i2);
                    }
                }

                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                    onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                }

                public void onResourceReady(@NotNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                    Intrinsics.checkNotNullParameter(resource, "resource");
                    RingStatisticsView.this.avatarFrameBitmap = resource;
                    RingStatisticsView.this.useImageFrame = true;
                    RingStatisticsView.this.invalidate();
                }
            });
            return;
        }
        int i = this.defaultAvatarFrameResId;
        if (i != 0) {
            setAvatarFrameResource(i);
        } else {
            this.useImageFrame = false;
            invalidate();
        }
    }

    public final void setAvatarFrameWidth(float width) {
        this.avatarFramePaint.setStrokeWidth(width);
        invalidate();
    }

    public final void setAvatarSize(float size) {
        this.avatarSize = size;
        invalidate();
    }

    public final void setAvatarSizeWithAutoFrame(float avatarSize) {
        this.avatarSize = avatarSize;
        this.avatarFrameSize = avatarSize / 0.7f;
        invalidate();
    }

    public final void setAvatarSizes(float avatarSize, float frameSize) {
        this.avatarSize = avatarSize;
        this.avatarFrameSize = frameSize;
        invalidate();
    }

    public final void setAvatarUrl(@Nullable String url, int defaultIcon) {
        this.avatarUrl = url;
        if (url == null || url.length() == 0) {
            setDefaultAvatar(defaultIcon);
        } else {
            Glide.with(getContext()).asBitmap().load(url).into((RequestBuilder<Bitmap>) new CustomTarget<Bitmap>() { // from class: com.zjwh.android_wh_physicalfitness.view.progress.RingStatisticsView$setAvatarUrl$1
                @Override // com.bumptech.glide.request.target.Target
                public void onLoadCleared(@Nullable Drawable placeholder) {
                    int i;
                    int i2;
                    i = RingStatisticsView.this.defaultAvatarResId;
                    if (i != 0) {
                        RingStatisticsView ringStatisticsView = RingStatisticsView.this;
                        i2 = ringStatisticsView.defaultAvatarResId;
                        ringStatisticsView.setDefaultAvatar(i2);
                    }
                }

                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                    onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                }

                public void onResourceReady(@NotNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                    Intrinsics.checkNotNullParameter(resource, "resource");
                    RingStatisticsView.this.avatarBitmap = resource;
                    RingStatisticsView.this.invalidate();
                }
            });
        }
    }

    public final void setBackgroundColors(@NotNull int[] colors) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        this.backgroundColors = colors;
        this.useCustomBackgroundStyle = true;
        invalidate();
    }

    public final void setBackgroundStyle(int colors) {
        List<Integer> mutableList = ArraysKt.toMutableList(this.backgroundColors);
        mutableList.add(Integer.valueOf(colors));
        this.backgroundColors = CollectionsKt.toIntArray(mutableList);
        this.useCustomBackgroundStyle = true;
        invalidate();
    }

    public final void setCounterClockwise(boolean counterClockwise) {
        this.isCounterClockwise = counterClockwise;
        invalidate();
    }

    public final void setDefaultAvatar(int resId) {
        this.defaultAvatarResId = resId;
        this.avatarBitmap = BitmapFactory.decodeResource(getResources(), resId);
        invalidate();
    }

    public final void setGapAngle(float angle) {
        this.gapAngle = angle;
        invalidate();
    }

    public final void setRingWidth(float ringWidth) {
        this.mRingWidth = ringWidth;
        Paint paint = this.mPaint;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPaint");
            paint = null;
        }
        paint.setStrokeWidth(this.mRingWidth);
        invalidate();
    }

    public final void setSegmentProgressMode(boolean enabled) {
        this.isSegmentProgressMode = enabled;
        invalidate();
    }

    public final void setUseImageFrame(boolean useImage) {
        this.useImageFrame = useImage;
        invalidate();
    }

    public final void startLoadingAnimation() {
        this.isDataLoaded = false;
        this.showLoadingAnimation = true;
        this.loadingProgress = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(1500L);
        ofFloat.setRepeatCount(-1);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: uo0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                RingStatisticsView.startLoadingAnimation$lambda$19$lambda$18(RingStatisticsView.this, valueAnimator);
            }
        });
        ofFloat.start();
        this.loadingAnimator = ofFloat;
    }

    public final void stopAnimation() {
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.animator = null;
    }

    public final void updatePercentSegment(int index, float percent, @Nullable Integer color) {
        if (index >= 0) {
            float[] fArr = this.targetPercent;
            if (index < fArr.length) {
                float[] copyOf = Arrays.copyOf(fArr, fArr.length);
                Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
                copyOf[index] = percent;
                if (color != null) {
                    int[] iArr = this.mColors;
                    if (index < iArr.length) {
                        int[] copyOf2 = Arrays.copyOf(iArr, iArr.length);
                        Intrinsics.checkNotNullExpressionValue(copyOf2, "copyOf(...)");
                        copyOf2[index] = color.intValue();
                        this.mColors = copyOf2;
                    }
                }
                this.targetPercent = copyOf;
                if (this.isAnimationEnabled) {
                    startPercentAnimation();
                    return;
                }
                float[] copyOf3 = Arrays.copyOf(copyOf, copyOf.length);
                Intrinsics.checkNotNullExpressionValue(copyOf3, "copyOf(...)");
                this.mPercent = copyOf3;
                invalidate();
            }
        }
    }

    public final boolean updateSegmentById(@NotNull String segmentId, float currentValue, @Nullable Float maxValue, @Nullable Integer color) {
        Intrinsics.checkNotNullParameter(segmentId, "segmentId");
        int indexOf = this.segmentIds.indexOf(segmentId);
        if (indexOf != -1) {
            updateSegmentProgressData(indexOf, currentValue, maxValue, color);
            return true;
        }
        System.out.println((Object) ("段标识符 " + segmentId + " 不存在"));
        return false;
    }

    public final void updateSegmentProgress(@Nullable float[] currentValues) {
        if (currentValues == null || !this.isSegmentProgressMode) {
            return;
        }
        if (currentValues.length != this.currentValues.length) {
            throw new IllegalArgumentException("length of currentValues must equals existing array size".toString());
        }
        this.targetCurrentValues = currentValues;
        if (this.isAnimationEnabled) {
            startSegmentProgressAnimation();
        } else {
            this.currentValues = currentValues;
            invalidate();
        }
    }

    public final void updateSegmentProgressData(int index, float currentValue, @Nullable Float maxValue, @Nullable Integer color) {
        if (index >= 0) {
            float[] fArr = this.targetCurrentValues;
            if (index < fArr.length) {
                float[] copyOf = Arrays.copyOf(fArr, fArr.length);
                Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
                copyOf[index] = currentValue;
                if (maxValue != null) {
                    float[] fArr2 = this.maxValues;
                    if (index < fArr2.length) {
                        float[] copyOf2 = Arrays.copyOf(fArr2, fArr2.length);
                        Intrinsics.checkNotNullExpressionValue(copyOf2, "copyOf(...)");
                        copyOf2[index] = maxValue.floatValue();
                        this.maxValues = copyOf2;
                    }
                }
                if (color != null) {
                    int[] iArr = this.mColors;
                    if (index < iArr.length) {
                        int[] copyOf3 = Arrays.copyOf(iArr, iArr.length);
                        Intrinsics.checkNotNullExpressionValue(copyOf3, "copyOf(...)");
                        copyOf3[index] = color.intValue();
                        this.mColors = copyOf3;
                    }
                }
                this.targetCurrentValues = copyOf;
                if (this.isAnimationEnabled) {
                    startSegmentProgressAnimation();
                    return;
                }
                float[] copyOf4 = Arrays.copyOf(copyOf, copyOf.length);
                Intrinsics.checkNotNullExpressionValue(copyOf4, "copyOf(...)");
                this.currentValues = copyOf4;
                invalidate();
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RingStatisticsView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ RingStatisticsView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RingStatisticsView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mPercent = new float[0];
        this.mColors = new int[0];
        this.gapAngle = 20.0f;
        this.showLoadingAnimation = true;
        this.avatarFramePaint = new Paint();
        this.avatarPaint = new Paint();
        this.defaultAvatarResId = R.drawable.default_round_female;
        this.isSegmentProgressMode = true;
        this.maxValues = new float[0];
        this.currentValues = new float[0];
        this.backgroundPaint = new Paint();
        this.segmentIds = CollectionsKt.emptyList();
        this.backgroundColors = new int[0];
        this.animationProgress = 1.0f;
        this.animationDuration = 1500L;
        this.isAnimationEnabled = true;
        this.targetPercent = new float[0];
        this.targetCurrentValues = new float[0];
        initAttr(context, attributeSet);
        initSize(context);
        init();
    }

    public final void setBackgroundStyle(@NotNull int[] colors, @NotNull float[] widths) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(widths, "widths");
        this.backgroundColors = colors;
        this.useCustomBackgroundStyle = true;
        invalidate();
    }
}
