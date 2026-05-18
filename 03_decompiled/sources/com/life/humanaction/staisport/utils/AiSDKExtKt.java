package com.life.humanaction.staisport.utils;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.Image;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicYuvToRGB;
import android.renderscript.Type;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.CycleInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.ProgressBar;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.kuaishou.weapon.p0.t;
import com.life.humanaction.staisport.utils.AiSDKExtKt;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Ä\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\u0010\u0004\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012\u001a\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016\u001a\u0010\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0014H\u0000\u001a:\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00140\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00140\u001d2\u0006\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u0014\u001aJ\u0010\"\u001a\b\u0012\u0004\u0012\u0002H$0#\"\u0004\b\u0000\u0010$2\u0010\b\u0002\u0010%\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010&2\u001c\u0010'\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H$0)\u0012\u0006\u0012\u0004\u0018\u00010*0(ø\u0001\u0000¢\u0006\u0002\u0010+\u001a\u000e\u0010,\u001a\u00020\u001b2\u0006\u0010-\u001a\u00020.\u001a\u000e\u0010/\u001a\u00020\u00122\u0006\u00100\u001a\u00020\u0007\u001a\u0010\u00101\u001a\u00020\u000e2\u0006\u00102\u001a\u000203H\u0002\u001a\u001e\u00104\u001a\u00020\u00122\u0006\u00105\u001a\u00020\u00142\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000207\u001a\u000e\u00109\u001a\u00020\u00122\u0006\u0010:\u001a\u00020;\u001a\u0010\u0010<\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0014H\u0000\u001a\u0018\u0010=\u001a\u00020\u00102\u0006\u00102\u001a\u0002032\u0006\u0010>\u001a\u00020?H\u0002\u001a\u001c\u0010@\u001a\u00020\u001b*\u00020.2\u0006\u0010A\u001a\u00020\u00142\u0006\u0010B\u001a\u00020\u0014H\u0000\u001a\u001a\u0010C\u001a\u00020\u001b*\u00020D2\u0006\u0010E\u001a\u00020\u00122\u0006\u00100\u001a\u00020\u0007\u001a/\u0010F\u001a\u00020G\"\u0004\b\u0000\u0010$*\b\u0012\u0004\u0012\u0002H$0#2\u0017\u0010H\u001a\u0013\u0012\u0004\u0012\u0002H$\u0012\u0004\u0012\u00020\u001b0(¢\u0006\u0002\bI\u001a\f\u0010J\u001a\u00020\u0007*\u00020KH\u0000\u001a\n\u0010L\u001a\u00020\u0010*\u00020\u0010\u001a\u0012\u0010L\u001a\u00020\u0010*\u00020\u00102\u0006\u0010M\u001a\u00020\u0014\u001a\u0014\u0010N\u001a\u00020\u001b*\u00020O2\u0006\u0010P\u001a\u00020\u0007H\u0000\u001a\u001a\u0010Q\u001a\u00020\u0010*\u00020\u00102\u0006\u0010R\u001a\u00020\u00072\u0006\u0010S\u001a\u00020\u0007\u001a0\u0010T\u001a\u00020\u001b*\u00020.2\u0006\u0010U\u001a\u00020\u00142\u0006\u0010V\u001a\u00020\u00142\b\b\u0002\u0010W\u001a\u00020X2\b\b\u0002\u0010Y\u001a\u00020ZH\u0000\u001a\u001c\u0010[\u001a\n \\*\u0004\u0018\u00010\u00100\u0010*\u0002032\u0006\u0010>\u001a\u00020?H\u0000\u001a$\u0010[\u001a\u00020\u0010*\u00020\u000e2\u0006\u0010>\u001a\u00020?2\u0006\u0010]\u001a\u00020\u00072\u0006\u0010^\u001a\u00020\u0007H\u0000\u001a\n\u0010_\u001a\u00020\u000e*\u00020`\u001a\u0012\u0010a\u001a\u00020\u0007*\u00020\u00072\u0006\u0010>\u001a\u00020?\u001a\f\u0010b\u001a\u00020\u001b*\u00020.H\u0000\"\u001b\u0010\u0000\u001a\u00020\u00018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003\"\u0018\u0010\u0006\u001a\u00020\u0007*\u00020\b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n\"\u0018\u0010\u000b\u001a\u00020\u0007*\u00020\b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006c"}, d2 = {"MMSS", "Ljava/text/SimpleDateFormat;", "getMMSS", "()Ljava/text/SimpleDateFormat;", "MMSS$delegate", "Lkotlin/Lazy;", t.q, "", "", "getDp", "(Ljava/lang/Number;)I", "sp", "getSp", "bmpToByteArray", "", "bmp", "Landroid/graphics/Bitmap;", "needRecycle", "", "calAngle", "", "vect1", "", "vect2", "dip2px", "dpValue", "filter", "", "unfilterData", "Ljava/util/ArrayList;", "filterData", "weight1", "weight2", "weight3", "flowEx", "Lkotlinx/coroutines/flow/Flow;", ExifInterface.GPS_DIRECTION_TRUE, "errorListener", "Lkotlin/Function0;", "service", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/flow/Flow;", "hapticFeedback", "view", "Landroid/view/View;", "heightScaleWidth", "rotation", "image2byteArray", "image", "Landroid/media/Image;", "isBetween", "coordinates", "minValue", "", "maxValue", "isLandScape", "activity", "Landroid/app/Activity;", "sp2px", "yuv420ToBitmap1", "context", "Landroid/content/Context;", "alphaAnimate", "beforeAlpha", "afterAlpha", "angleBitmapProcessing", "Landroid/graphics/Matrix;", "isFrontCamera", "collectEx", "Lkotlinx/coroutines/Job;", "block", "Lkotlin/ExtensionFunctionType;", "log", "", "postScale", "scale", "processAnimate", "Landroid/widget/ProgressBar;", TtmlNode.ANNOTATION_POSITION_AFTER, "resizeImage", "maxWidth", "maxHeight", "scaleAnimate", "beforeScale", "afterScale", "duration", "", "interpolator", "Landroid/view/animation/Interpolator;", "toBitmap", "kotlin.jvm.PlatformType", "width", "height", "toByteArray", "Ljava/nio/ByteBuffer;", "toResourceColor", "translationAnimate", "STAIsport_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAiSDKExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiSDKExt.kt\ncom/life/humanaction/staisport/utils/AiSDKExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,360:1\n1#2:361\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class AiSDKExtKt {

    @NotNull
    private static final Lazy MMSS$delegate = LazyKt.lazy(new Function0<SimpleDateFormat>() { // from class: com.life.humanaction.staisport.utils.AiSDKExtKt$MMSS$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SimpleDateFormat invoke() {
            return new SimpleDateFormat(DateUtil.FORMAT_TYPE_MS, Locale.getDefault());
        }
    });

    public static final void alphaAnimate(@NotNull final View view, float f, float f2) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setAlpha(f);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o0OOO0OO
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AiSDKExtKt.alphaAnimate$lambda$0(view, valueAnimator);
            }
        });
        ofFloat.setInterpolator(new CycleInterpolator(1.0f));
        ofFloat.setDuration(300L);
        ofFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void alphaAnimate$lambda$0(View this_alphaAnimate, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(this_alphaAnimate, "$this_alphaAnimate");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this_alphaAnimate.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void angleBitmapProcessing(@NotNull Matrix matrix, boolean z, int i) {
        Intrinsics.checkNotNullParameter(matrix, "<this>");
        if (i == 0) {
            matrix.postRotate(z ? -90.0f : 90.0f);
            if (z) {
                matrix.postScale(-1.0f, 1.0f);
                return;
            }
            return;
        }
        if (i == 90) {
            if (z) {
                matrix.postScale(-1.0f, 1.0f);
            }
        } else {
            if (i != 180) {
                matrix.postRotate(z ? 90.0f : -90.0f);
                if (z) {
                    matrix.postScale(-1.0f, 1.0f);
                    return;
                }
                return;
            }
            matrix.postRotate(i);
            if (z) {
                matrix.postScale(-1.0f, 1.0f);
            }
        }
    }

    @NotNull
    public static final byte[] bmpToByteArray(@NotNull Bitmap bmp, boolean z) {
        Intrinsics.checkNotNullParameter(bmp, "bmp");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bmp.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        if (z) {
            bmp.recycle();
        }
        byte[] result = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        Intrinsics.checkNotNullExpressionValue(result, "result");
        return result;
    }

    public static final float calAngle(@NotNull float[] vect1, @NotNull float[] vect2) {
        Intrinsics.checkNotNullParameter(vect1, "vect1");
        Intrinsics.checkNotNullParameter(vect2, "vect2");
        float f = (vect2[0] * vect1[0]) + (vect2[1] * vect1[1]);
        double sqrt = Math.sqrt((r1 * r1) + (r6 * r6));
        float f2 = vect2[0];
        float f3 = vect2[1];
        return f / ((float) (sqrt * Math.sqrt((f2 * f2) + (f3 * f3))));
    }

    @NotNull
    public static final <T> Job collectEx(@NotNull Flow<? extends T> flow, @NotNull Function1<? super T, Unit> block) {
        Job launch$default;
        Intrinsics.checkNotNullParameter(flow, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        launch$default = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getIO(), null, new AiSDKExtKt$collectEx$1(flow, block, null), 2, null);
        return launch$default;
    }

    public static final int dip2px(float f) {
        return (int) TypedValue.applyDimension(1, f, Resources.getSystem().getDisplayMetrics());
    }

    public static final void filter(@NotNull ArrayList<Float> unfilterData, @NotNull ArrayList<Float> filterData, float f, float f2, float f3) {
        Intrinsics.checkNotNullParameter(unfilterData, "unfilterData");
        Intrinsics.checkNotNullParameter(filterData, "filterData");
        int size = unfilterData.size();
        Float f4 = unfilterData.get(size - 1);
        Intrinsics.checkNotNullExpressionValue(f4, "unfilterData[length - 1]");
        float floatValue = f * f4.floatValue();
        Float f5 = unfilterData.get(size - 2);
        Intrinsics.checkNotNullExpressionValue(f5, "unfilterData[length - 2]");
        float floatValue2 = floatValue + (f2 * f5.floatValue());
        Float f6 = unfilterData.get(size - 3);
        Intrinsics.checkNotNullExpressionValue(f6, "unfilterData[length - 3]");
        filterData.add(Float.valueOf((floatValue2 + (f3 * f6.floatValue())) / 3));
    }

    @NotNull
    public static final <T> Flow<T> flowEx(@Nullable Function0<Unit> function0, @NotNull Function1<? super Continuation<? super T>, ? extends Object> service) {
        Intrinsics.checkNotNullParameter(service, "service");
        return FlowKt.flow(new AiSDKExtKt$flowEx$1(service, null));
    }

    public static /* synthetic */ Flow flowEx$default(Function0 function0, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = null;
        }
        return flowEx(function0, function1);
    }

    public static final int getDp(@NotNull Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return dip2px(number.floatValue());
    }

    @NotNull
    public static final SimpleDateFormat getMMSS() {
        return (SimpleDateFormat) MMSS$delegate.getValue();
    }

    public static final int getSp(@NotNull Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return sp2px(number.floatValue());
    }

    public static final void hapticFeedback(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.performHapticFeedback(0, 2);
    }

    public static final boolean heightScaleWidth(int i) {
        return i == 90 || i == 180;
    }

    private static final byte[] image2byteArray(Image image) {
        if (image.getFormat() != 35) {
            throw new IllegalArgumentException("Invalid image format".toString());
        }
        int width = image.getWidth();
        int height = image.getHeight();
        Image.Plane plane = image.getPlanes()[0];
        Image.Plane plane2 = image.getPlanes()[1];
        Image.Plane plane3 = image.getPlanes()[2];
        ByteBuffer buffer = plane.getBuffer();
        ByteBuffer buffer2 = plane2.getBuffer();
        ByteBuffer buffer3 = plane3.getBuffer();
        byte[] bArr = new byte[(int) (width * height * 1.5f)];
        int rowStride = plane.getRowStride();
        int pixelStride = plane.getPixelStride();
        int i = 0;
        for (int i2 = 0; i2 < height; i2++) {
            int i3 = 0;
            while (i3 < width) {
                bArr[i] = buffer.get((i2 * rowStride) + (i3 * pixelStride));
                i3++;
                i++;
            }
        }
        int rowStride2 = plane2.getRowStride();
        int pixelStride2 = plane2.getPixelStride();
        int i4 = width / 2;
        int i5 = height / 2;
        for (int i6 = 0; i6 < i5; i6++) {
            for (int i7 = 0; i7 < i4; i7++) {
                int i8 = (i6 * rowStride2) + (i7 * pixelStride2);
                int i9 = i + 1;
                bArr[i] = buffer3.get(i8);
                i += 2;
                bArr[i9] = buffer2.get(i8);
            }
        }
        return bArr;
    }

    public static final boolean isBetween(float f, double d, double d2) {
        double d3 = f;
        return d <= d3 && d3 <= d2;
    }

    public static final boolean isLandScape(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return activity.getRequestedOrientation() == 0;
    }

    public static final int log(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return LogUtils.d("日志", str, new Object[0]);
    }

    @NotNull
    public static final Bitmap postScale(@NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        Matrix matrix = new Matrix();
        matrix.postScale(0.2f, 0.2f);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(this, 0, 0,…his.height, matrix, true)");
        return createBitmap;
    }

    public static final void processAnimate(@NotNull final ProgressBar progressBar, int i) {
        Intrinsics.checkNotNullParameter(progressBar, "<this>");
        progressBar.setVisibility(0);
        progressBar.setMax(10000);
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 1000);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o0OOO0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AiSDKExtKt.processAnimate$lambda$2(progressBar, valueAnimator);
            }
        });
        ofInt.setInterpolator(new LinearInterpolator());
        ofInt.setDuration(1000L);
        ofInt.start();
        progressBar.setTag(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void processAnimate$lambda$2(ProgressBar this_processAnimate, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(this_processAnimate, "$this_processAnimate");
        Object tag = this_processAnimate.getTag();
        if (tag == null) {
            tag = Integer.valueOf(this_processAnimate.getMax());
        }
        int intValue = ((Integer) tag).intValue();
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        this_processAnimate.setProgress(intValue - ((Integer) animatedValue).intValue());
    }

    @NotNull
    public static final Bitmap resizeImage(@NotNull Bitmap bitmap, int i, int i2) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(i / width, i2 / height);
        Bitmap resizedBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, false);
        Intrinsics.checkNotNullExpressionValue(resizedBitmap, "resizedBitmap");
        return resizedBitmap;
    }

    public static final void scaleAnimate(@NotNull View view, float f, float f2, long j, @NotNull Interpolator interpolator) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(interpolator, "interpolator");
        view.setScaleX(f);
        view.setScaleY(f);
        ViewPropertyAnimator scaleY = view.animate().scaleX(f2).scaleY(f2);
        scaleY.setInterpolator(interpolator);
        scaleY.setDuration(j);
        scaleY.start();
    }

    public static /* synthetic */ void scaleAnimate$default(View view, float f, float f2, long j, Interpolator interpolator, int i, Object obj) {
        if ((i & 4) != 0) {
            j = 300;
        }
        long j2 = j;
        if ((i & 8) != 0) {
            interpolator = new CycleInterpolator(1.0f);
        }
        scaleAnimate(view, f, f2, j2, interpolator);
    }

    public static final int sp2px(float f) {
        return (int) TypedValue.applyDimension(2, f, Resources.getSystem().getDisplayMetrics());
    }

    @NotNull
    public static final Bitmap toBitmap(@NotNull byte[] bArr, @NotNull Context context, int i, int i2) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        RenderScript create = RenderScript.create(context);
        ScriptIntrinsicYuvToRGB create2 = ScriptIntrinsicYuvToRGB.create(create, Element.U8_4(create));
        Type.Builder x = new Type.Builder(create, Element.U8(create)).setX(bArr.length);
        Intrinsics.checkNotNullExpressionValue(x, "Builder(rs, Element.U8(rs)).setX(size)");
        Allocation createTyped = Allocation.createTyped(create, x.create(), 1);
        Type.Builder y = new Type.Builder(create, Element.RGBA_8888(create)).setX(i).setY(i2);
        Intrinsics.checkNotNullExpressionValue(y, "Builder(rs, Element.RGBA…th)\n        .setY(height)");
        Allocation createTyped2 = Allocation.createTyped(create, y.create(), 1);
        createTyped.copyFrom(bArr);
        create2.setInput(createTyped);
        create2.forEach(createTyped2);
        Bitmap bitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        createTyped2.copyTo(bitmap);
        Intrinsics.checkNotNullExpressionValue(bitmap, "bitmap");
        return bitmap;
    }

    @NotNull
    public static final byte[] toByteArray(@NotNull ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "<this>");
        byteBuffer.rewind();
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return bArr;
    }

    public static final int toResourceColor(int i, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ContextCompat.getColor(context, i);
    }

    public static final void translationAnimate(@NotNull final View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o0OOOO00
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AiSDKExtKt.translationAnimate$lambda$1(view, valueAnimator);
            }
        });
        ofFloat.setDuration(300L);
        ofFloat.setInterpolator(new AccelerateInterpolator());
        ofFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void translationAnimate$lambda$1(View this_translationAnimate, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(this_translationAnimate, "$this_translationAnimate");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float floatValue = ((Float) animatedValue).floatValue();
        this_translationAnimate.setTranslationY(getDp(-40) * floatValue);
        this_translationAnimate.setAlpha(floatValue < 0.5f ? 1.0f : 1 - floatValue);
    }

    private static final Bitmap yuv420ToBitmap1(Image image, Context context) {
        RenderScript create = RenderScript.create(context);
        ScriptIntrinsicYuvToRGB create2 = ScriptIntrinsicYuvToRGB.create(create, Element.U8_4(create));
        byte[] image2byteArray = image2byteArray(image);
        Type.Builder x = new Type.Builder(create, Element.U8(create)).setX(image2byteArray.length);
        Intrinsics.checkNotNullExpressionValue(x, "Builder(rs, Element.U8(r…).setX(yuvByteArray.size)");
        Allocation createTyped = Allocation.createTyped(create, x.create(), 1);
        Type.Builder y = new Type.Builder(create, Element.RGBA_8888(create)).setX(image.getWidth()).setY(image.getHeight());
        Intrinsics.checkNotNullExpressionValue(y, "Builder(rs, Element.RGBA…      .setY(image.height)");
        Allocation createTyped2 = Allocation.createTyped(create, y.create(), 1);
        createTyped.copyFrom(image2byteArray);
        create2.setInput(createTyped);
        create2.forEach(createTyped2);
        Bitmap bitmap = Bitmap.createBitmap(image.getWidth(), image.getHeight(), Bitmap.Config.ARGB_8888);
        createTyped2.copyTo(bitmap);
        Intrinsics.checkNotNullExpressionValue(bitmap, "bitmap");
        return bitmap;
    }

    @NotNull
    public static final Bitmap postScale(@NotNull Bitmap bitmap, float f) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        Matrix matrix = new Matrix();
        matrix.postScale(f, f);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(this, 0, 0,…his.height, matrix, true)");
        return createBitmap;
    }

    public static final Bitmap toBitmap(@NotNull Image image, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(image, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        if (image.getFormat() == 256) {
            ByteBuffer buffer = image.getPlanes()[0].getBuffer();
            Intrinsics.checkNotNullExpressionValue(buffer, "planes[0].buffer");
            int capacity = buffer.capacity();
            byte[] bArr = new byte[capacity];
            buffer.get(bArr);
            return BitmapFactory.decodeByteArray(bArr, 0, capacity, null);
        }
        return yuv420ToBitmap1(image, context);
    }
}
