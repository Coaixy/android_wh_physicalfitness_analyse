package com.life.humanaction.staisport.sdk;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PointF;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.SystemClock;
import com.life.humanaction.staisport.algorithms.AlgorithmManager;
import com.life.humanaction.staisport.algorithms.FeedManager;
import com.life.humanaction.staisport.entity.CameraParams;
import com.life.humanaction.staisport.entity.FeedCallbackParams;
import com.life.humanaction.staisport.entity.MonitorFrameIn;
import com.life.humanaction.staisport.feed.primary.TwoLegsJumpingFeedbackPV;
import com.life.humanaction.staisport.sdk.AiSportTFLiteManger;
import com.life.humanaction.staisport.utils.AiSDKExtKt;
import com.life.humanaction.staisport.utils.AiSportUtils;
import com.life.humanaction.staisport.utils.AiTimer;
import com.life.humanaction.staisport.utils.FileUtils;
import com.life.humanaction.staisport.utils.STLine;
import com.life.humanaction.staisport.utils.STUtils;
import com.life.humanaction.staisport.utils.STmodelCreateConfig;
import com.life.humanaction.staisport.wigth.DrawView;
import com.sensetime.stmobile.model.STHumanAction;
import com.sensetime.stmobile.model.STMobileBodyInfo;
import com.sensetime.stmobile.model.STPoint;
import com.umeng.analytics.pro.bm;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005JZ\u00102\u001a\b\u0012\u0004\u0012\u00020(0'2\f\u00103\u001a\b\u0012\u0004\u0012\u00020(0'2\u0006\u00104\u001a\u00020\u00172\u0006\u00105\u001a\u00020\u00172\u0006\u00106\u001a\u00020\u00172\u0006\u00107\u001a\u00020\u00172\b\b\u0002\u00108\u001a\u00020\u000b2\b\b\u0002\u00109\u001a\u00020\u00172\b\b\u0002\u0010:\u001a\u00020\u0017H\u0016J\b\u0010;\u001a\u00020<H\u0002J@\u0010=\u001a\u00020<2\b\u0010>\u001a\u0004\u0018\u00010?2\u0006\u0010@\u001a\u00020\"2\f\u00103\u001a\b\u0012\u0004\u0012\u00020(0'2\u0006\u0010A\u001a\u00020B2\u0006\u00109\u001a\u00020\u00172\u0006\u00108\u001a\u00020\u000bH\u0016J\u000f\u0010C\u001a\u0004\u0018\u00010\u0019H&¢\u0006\u0002\u0010DJ\u0010\u0010\u001e\u001a\u00020<2\u0006\u0010\u001e\u001a\u00020\u000bH\u0016J\u0012\u0010E\u001a\u00020<2\b\u0010F\u001a\u0004\u0018\u00010GH&JF\u0010H\u001a\u00020<2\u0006\u0010I\u001a\u00020\u00172\b\u0010J\u001a\u0004\u0018\u00010G2\u0006\u0010K\u001a\u00020\u00172\"\u0010L\u001a\u001e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170Mj\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017`NH&J\u0010\u0010O\u001a\u00020<2\u0006\u0010P\u001a\u00020\u000bH&J\b\u0010Q\u001a\u00020<H&J\u0018\u0010R\u001a\u00020<2\u0006\u00101\u001a\u00020\u00172\u0006\u0010S\u001a\u00020\u0019H&J\b\u0010T\u001a\u00020<H\u0016J\b\u0010U\u001a\u00020<H\u0016J\u001e\u0010V\u001a\u00020<2\u0006\u0010W\u001a\u00020X2\u0006\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020\\R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020(0'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006]"}, d2 = {"Lcom/life/humanaction/staisport/sdk/TFLiteAnalyzeRoteData;", "", "()V", "builder", "Lcom/life/humanaction/staisport/sdk/AiSportTFLiteManger$Builder;", "(Lcom/life/humanaction/staisport/sdk/AiSportTFLiteManger$Builder;)V", "aiTimer", "Lcom/life/humanaction/staisport/utils/AiTimer;", "algorithm", "Lcom/life/humanaction/staisport/sdk/IAlgorithm;", "curIsLandscape", "", "curSportType", "Lcom/life/humanaction/staisport/sdk/AiSportEnum;", "drawView", "Lcom/life/humanaction/staisport/wigth/DrawView;", "feedCallbackParams", "Lcom/life/humanaction/staisport/entity/FeedCallbackParams;", "feedManager", "Lcom/life/humanaction/staisport/sdk/IFeedhm;", "imageAverage", "", "imageAverageCount", "", "inferenceStartTime", "", "invalidScoreCount", "isAlready", "isClear", "isFeedback", "isShowDrawView", "lastInferenceTime", "mIsCreateHumanActionHandleSucceeded", "mPaint", "Landroid/graphics/Paint;", "misAction", "", "misState", "objectInfos", "", "Landroid/graphics/PointF;", "objectInfos_copy", "objectInfos_error", "ready", "Lcom/life/humanaction/staisport/entity/MonitorFrameIn;", bm.ac, "Landroid/hardware/Sensor;", "sensorMamager", "Landroid/hardware/SensorManager;", "value", "adjustToScreenPointsMin", "points", "screenWidth", "screenHeight", "imageWidth", "imageHeight", "isLandSpace", "rotation", "cameraFacing", "alertBrightnessTooim", "", "drawPointsAndLines", "canvas", "Landroid/graphics/Canvas;", "paint", "visibles", "", "historyScore", "()Ljava/lang/Long;", "onAverage", "average", "", "onFeedBack", "code", "debugMsg", "typCode", "hashMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "onMonitorIn", "isMonitorIn", "onReady", "onRespond", "timestamp", "onTimerPause", "release", "setRoteData", "params", "Lcom/life/humanaction/staisport/entity/CameraParams;", "sportStatus", "Lcom/life/humanaction/staisport/sdk/SportLifecycle;", "context", "Landroid/content/Context;", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTFLiteAnalyzeRoteData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TFLiteAnalyzeRoteData.kt\ncom/life/humanaction/staisport/sdk/TFLiteAnalyzeRoteData\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,480:1\n13644#2,2:481\n3837#2:483\n4357#2,2:484\n3837#2:486\n4357#2,2:487\n13646#2:489\n1864#3,3:490\n1864#3,3:493\n*S KotlinDebug\n*F\n+ 1 TFLiteAnalyzeRoteData.kt\ncom/life/humanaction/staisport/sdk/TFLiteAnalyzeRoteData\n*L\n184#1:481,2\n193#1:483\n193#1:484,2\n196#1:486\n196#1:487,2\n184#1:489\n425#1:490,3\n433#1:493,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class TFLiteAnalyzeRoteData {

    @Nullable
    private AiTimer aiTimer;

    @Nullable
    private IAlgorithm algorithm;
    private boolean curIsLandscape;

    @Nullable
    private AiSportEnum curSportType;

    @Nullable
    private DrawView drawView;

    @Nullable
    private FeedCallbackParams feedCallbackParams;
    private IFeedhm feedManager;
    private double imageAverage;
    private int imageAverageCount;
    private long inferenceStartTime;
    private int invalidScoreCount;
    private volatile boolean isAlready;
    private boolean isClear;
    private boolean isFeedback;
    private boolean isShowDrawView;
    private long lastInferenceTime;
    private boolean mIsCreateHumanActionHandleSucceeded;

    @NotNull
    private final Paint mPaint;

    @NotNull
    private int[] misAction;
    private int misState;

    @NotNull
    private List<PointF> objectInfos;

    @NotNull
    private List<PointF> objectInfos_copy;

    @NotNull
    private List<PointF> objectInfos_error;

    @NotNull
    private MonitorFrameIn ready;

    @Nullable
    private Sensor sensor;

    @Nullable
    private SensorManager sensorMamager;
    private int value;

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.life.humanaction.staisport.sdk.TFLiteAnalyzeRoteData$1", f = "TFLiteAnalyzeRoteData.kt", i = {}, l = {107}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.life.humanaction.staisport.sdk.TFLiteAnalyzeRoteData$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super Boolean>, Continuation<? super Unit>, Object> {
        final /* synthetic */ AiSportTFLiteManger.Builder $builder;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ TFLiteAnalyzeRoteData this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AiSportTFLiteManger.Builder builder, TFLiteAnalyzeRoteData tFLiteAnalyzeRoteData, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$builder = builder;
            this.this$0 = tFLiteAnalyzeRoteData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$builder, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                STmodelCreateConfig sTmodelCreateConfig = STmodelCreateConfig.INSTANCE;
                int createInstanceFromAssetFile = sTmodelCreateConfig.getMSTMobileHumanActionNative().createInstanceFromAssetFile(null, STmodelCreateConfig.mHumanActionCreateConfig, this.$builder.getContext().getAssets());
                sTmodelCreateConfig.getMSTMobileHumanActionNative().addSubModelFromAssetFile(FileUtils.LARGE_BODY_MODEL_NAME, this.$builder.getContext().getAssets());
                this.this$0.mIsCreateHumanActionHandleSucceeded = createInstanceFromAssetFile == 0;
                Boolean boxBoolean = Boxing.boxBoolean(this.this$0.mIsCreateHumanActionHandleSucceeded);
                this.label = 1;
                if (flowCollector.emit(boxBoolean, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super Boolean> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SportLifecycle.values().length];
            try {
                iArr[SportLifecycle.PREPARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SportLifecycle.START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public TFLiteAnalyzeRoteData() {
        this.mPaint = new Paint();
        this.objectInfos = new ArrayList();
        this.objectInfos_copy = new ArrayList();
        this.objectInfos_error = new ArrayList();
        this.isClear = true;
        this.ready = new MonitorFrameIn(false, false, 3, null);
        this.isShowDrawView = true;
        this.isFeedback = true;
        this.misAction = new int[5];
    }

    public static /* synthetic */ List adjustToScreenPointsMin$default(TFLiteAnalyzeRoteData tFLiteAnalyzeRoteData, List list, int i, int i2, int i3, int i4, boolean z, int i5, int i6, int i7, Object obj) {
        if (obj == null) {
            return tFLiteAnalyzeRoteData.adjustToScreenPointsMin(list, i, i2, i3, i4, (i7 & 32) != 0 ? false : z, (i7 & 64) != 0 ? 0 : i5, (i7 & 128) != 0 ? 1 : i6);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: adjustToScreenPointsMin");
    }

    private final void alertBrightnessTooim() {
        if (this.imageAverage < 52.0d) {
            int i = this.imageAverageCount + 1;
            this.imageAverageCount = i;
            if (i > 50) {
                this.imageAverageCount = 50;
            }
        } else {
            int i2 = this.imageAverageCount - 1;
            this.imageAverageCount = i2;
            if (i2 <= 0) {
                this.imageAverageCount = 0;
            }
        }
        if (this.invalidScoreCount <= 0) {
            this.invalidScoreCount = 0;
        }
        if (this.invalidScoreCount >= 150) {
            this.invalidScoreCount = 150;
        }
        if (this.imageAverageCount < 50 || this.invalidScoreCount != 150) {
            onAverage(null);
        } else {
            onAverage("光线过暗，请到光线充足的地方运动");
        }
    }

    @NotNull
    public List<PointF> adjustToScreenPointsMin(@NotNull List<PointF> points, int screenWidth, int screenHeight, int imageWidth, int imageHeight, boolean isLandSpace, int rotation, int cameraFacing) {
        Intrinsics.checkNotNullParameter(points, "points");
        float f = screenHeight;
        float f2 = screenWidth;
        float f3 = imageHeight;
        float f4 = imageWidth;
        int i = 0;
        if (f / f2 >= f3 / f4) {
            float f5 = f / f3;
            int size = points.size();
            for (int i2 = 0; i2 < size; i2++) {
                float f6 = 2;
                points.get(i2).set((f2 / f6) - (((f4 / f6) - points.get(i2).x) * f5), points.get(i2).y * f5);
            }
        } else {
            float f7 = f2 / f4;
            int size2 = points.size();
            for (int i3 = 0; i3 < size2; i3++) {
                float f8 = 2;
                points.get(i3).set(points.get(i3).x * f7, (f / f8) - (((f3 / f8) - points.get(i3).y) * f7));
            }
        }
        if (cameraFacing == 0) {
            if (isLandSpace) {
                for (Object obj : points) {
                    int i4 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    if (i % 2 == 0 && i > 1) {
                        Collections.swap(points, i4, i);
                    }
                    i = i4;
                }
            }
        } else if (!isLandSpace) {
            int i5 = 0;
            for (Object obj2 : points) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (i5 % 2 == 0 && i5 > 1) {
                    Collections.swap(points, i5, i6);
                }
                i5 = i6;
            }
            int size3 = points.size();
            while (i < size3) {
                points.get(i).set(f2 - points.get(i).x, points.get(i).y);
                i++;
            }
        }
        return points;
    }

    public void drawPointsAndLines(@Nullable Canvas canvas, @NotNull Paint paint, @NotNull List<PointF> points, @NotNull float[] visibles, int rotation, boolean isLandSpace) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(points, "points");
        Intrinsics.checkNotNullParameter(visibles, "visibles");
        if (canvas == null || points.isEmpty()) {
            return;
        }
        float width = canvas.getWidth() >= 1080 ? (canvas.getWidth() * 10) / 1080 : 10;
        paint.setStrokeWidth(width);
        paint.setColor(Color.parseColor("#fc8332"));
        if (points.size() == 14 && points.size() == visibles.length) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new STLine(points.get(0), points.get(1), visibles[0], visibles[1]));
            arrayList.add(new STLine(points.get(2), points.get(4), visibles[2], visibles[4]));
            arrayList.add(new STLine(points.get(4), points.get(6), visibles[4], visibles[6]));
            arrayList.add(new STLine(points.get(3), points.get(5), visibles[3], visibles[5]));
            arrayList.add(new STLine(points.get(5), points.get(7), visibles[5], visibles[7]));
            arrayList.add(new STLine(points.get(8), points.get(9), visibles[8], visibles[9]));
            arrayList.add(new STLine(points.get(8), points.get(10), visibles[8], visibles[10]));
            arrayList.add(new STLine(points.get(10), points.get(12), visibles[10], visibles[12]));
            arrayList.add(new STLine(points.get(9), points.get(11), visibles[9], visibles[11]));
            arrayList.add(new STLine(points.get(11), points.get(13), visibles[11], visibles[13]));
            arrayList.add(new STLine(points.get(2), points.get(3), visibles[2], visibles[3]));
            arrayList.add(new STLine(points.get(2), points.get(8), visibles[2], visibles[8]));
            arrayList.add(new STLine(points.get(3), points.get(9), visibles[3], visibles[9]));
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((STLine) arrayList.get(i)).startPointVisiable > 0.4f && ((STLine) arrayList.get(i)).endPointVisiable > 0.4f) {
                    canvas.drawLine(((STLine) arrayList.get(i)).getStartPoint().x, ((STLine) arrayList.get(i)).getStartPoint().y, ((STLine) arrayList.get(i)).getEndPoint().x, ((STLine) arrayList.get(i)).getEndPoint().y, paint);
                }
            }
        }
        Paint paint2 = new Paint();
        paint2.setStrokeWidth(12.0f);
        paint2.setColor(Color.parseColor("#cd2626"));
        paint2.setStyle(Paint.Style.FILL);
        int size2 = points.size();
        for (int i2 = 0; i2 < size2; i2++) {
            PointF pointF = points.get(i2);
            paint.setColor(Color.parseColor("#24D0A2"));
            paint.setStrokeWidth(30.0f);
            paint.setStyle(Paint.Style.FILL_AND_STROKE);
            if (visibles[i2] > 0.4f) {
                canvas.drawCircle(pointF.x, pointF.y, width, paint);
            }
        }
        if (isLandSpace) {
            canvas.drawCircle(0.0f, 0.0f, width, paint2);
        } else {
            canvas.drawCircle(0.0f, 0.0f, width, paint2);
        }
    }

    @Nullable
    public abstract Long historyScore();

    public void isShowDrawView(boolean isShowDrawView) {
        this.isShowDrawView = isShowDrawView;
    }

    public abstract void onAverage(@Nullable String average);

    public abstract void onFeedBack(int code, @Nullable String debugMsg, int typCode, @NotNull HashMap<Integer, Integer> hashMap);

    public abstract void onMonitorIn(boolean isMonitorIn);

    public abstract void onReady();

    public abstract void onRespond(int value, long timestamp);

    public void onTimerPause() {
        AiTimer aiTimer = this.aiTimer;
        if (aiTimer != null) {
            Intrinsics.checkNotNull(aiTimer);
            aiTimer.pause();
        }
    }

    public void release() {
        STmodelCreateConfig sTmodelCreateConfig = STmodelCreateConfig.INSTANCE;
        sTmodelCreateConfig.getMSTMobileHumanActionNative().reset();
        sTmodelCreateConfig.getMSTMobileHumanActionNative().destroyInstance();
        AiTimer aiTimer = this.aiTimer;
        if (aiTimer != null) {
            Intrinsics.checkNotNull(aiTimer);
            aiTimer.stop();
            this.aiTimer = null;
        }
    }

    public final void setRoteData(@NotNull CameraParams params, @NotNull SportLifecycle sportStatus, @NotNull Context context) {
        String str;
        HashMap<Integer, Integer> hashMapOf;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(sportStatus, "sportStatus");
        Intrinsics.checkNotNullParameter(context, "context");
        if (sportStatus == SportLifecycle.INIT || !this.mIsCreateHumanActionHandleSucceeded) {
            return;
        }
        alertBrightnessTooim();
        this.lastInferenceTime = SystemClock.elapsedRealtimeNanos() - this.inferenceStartTime;
        STHumanAction humanActionDetect = STmodelCreateConfig.INSTANCE.getMSTMobileHumanActionNative().humanActionDetect(STUtils.getBGRFromBitmap(params.getBitmap()), 5, STmodelCreateConfig.mHumanActionDetectConfig, params.isLandSpace() ? 1 : 0, params.getCameraViewWidth(), params.getCameraViewHeight());
        float[] fArr = new float[2];
        if (humanActionDetect == null || humanActionDetect.bodyCount <= 0) {
            this.objectInfos_copy.clear();
            this.invalidScoreCount++;
            DrawView drawView = this.drawView;
            if (drawView != null) {
                drawView.restCanvas();
            }
        } else {
            this.objectInfos_copy.clear();
            STMobileBodyInfo[] sTMobileBodyInfoArr = humanActionDetect.bodys;
            Intrinsics.checkNotNullExpressionValue(sTMobileBodyInfoArr, "humanAction.bodys");
            int length = sTMobileBodyInfoArr.length;
            int i = 0;
            while (i < length) {
                STMobileBodyInfo sTMobileBodyInfo = sTMobileBodyInfoArr[i];
                STPoint[] sTPointArr = sTMobileBodyInfo.keyPoints;
                Intrinsics.checkNotNullExpressionValue(sTPointArr, "stMobileBodyInfo.keyPoints");
                ArrayList arrayList = new ArrayList();
                int length2 = sTPointArr.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    arrayList.add(new PointF(sTPointArr[i2].getX(), sTPointArr[i2].getY()));
                }
                float[] keyPointsScore = sTMobileBodyInfo.getKeyPointsScore();
                Intrinsics.checkNotNullExpressionValue(keyPointsScore, "stMobileBodyInfo.getKeyPointsScore()");
                int i3 = this.invalidScoreCount;
                ArrayList arrayList2 = new ArrayList();
                int length3 = keyPointsScore.length;
                int i4 = 0;
                while (i4 < length3) {
                    float f = keyPointsScore[i4];
                    float[] fArr2 = keyPointsScore;
                    if (f < 0.4d) {
                        arrayList2.add(Float.valueOf(f));
                    }
                    i4++;
                    keyPointsScore = fArr2;
                }
                float[] fArr3 = keyPointsScore;
                int size = i3 + arrayList2.size();
                this.invalidScoreCount = size;
                ArrayList arrayList3 = new ArrayList();
                int length4 = fArr3.length;
                int i5 = 0;
                while (i5 < length4) {
                    float f2 = fArr3[i5];
                    int i6 = i;
                    int i7 = length;
                    if (f2 > 0.4d) {
                        arrayList3.add(Float.valueOf(f2));
                    }
                    i5++;
                    length = i7;
                    i = i6;
                }
                int i8 = i;
                int i9 = length;
                this.invalidScoreCount = size - arrayList3.size();
                DrawView drawView2 = this.drawView;
                Intrinsics.checkNotNull(drawView2);
                int width = drawView2.getWidth();
                DrawView drawView3 = this.drawView;
                Intrinsics.checkNotNull(drawView3);
                int height = drawView3.getHeight();
                int cameraViewWidth = params.getCameraViewWidth();
                int cameraViewHeight = params.getCameraViewHeight();
                boolean isLandSpace = params.isLandSpace();
                int rotation = params.getRotation();
                Integer cameraFacing = params.getCameraFacing();
                Intrinsics.checkNotNull(cameraFacing);
                List<PointF> adjustToScreenPointsMin = adjustToScreenPointsMin(arrayList, width, height, cameraViewWidth, cameraViewHeight, isLandSpace, rotation, cameraFacing.intValue());
                this.objectInfos = adjustToScreenPointsMin;
                this.objectInfos_copy = adjustToScreenPointsMin;
                i = i8 + 1;
                fArr = fArr3;
                length = i9;
            }
        }
        int i10 = WhenMappings.$EnumSwitchMapping$0[sportStatus.ordinal()];
        if (i10 == 1) {
            if (this.objectInfos_copy.size() <= 0) {
                return;
            }
            IAlgorithm iAlgorithm = this.algorithm;
            Intrinsics.checkNotNull(iAlgorithm);
            List<PointF> list = this.objectInfos_copy;
            DrawView drawView4 = this.drawView;
            Intrinsics.checkNotNull(drawView4);
            int width2 = drawView4.getWidth();
            DrawView drawView5 = this.drawView;
            Intrinsics.checkNotNull(drawView5);
            this.ready = iAlgorithm.checkPoseReady(list, width2, drawView5.getHeight());
            if (!this.isAlready && this.ready.getFrameIn()) {
                this.isAlready = true;
                onReady();
            }
        } else if (i10 == 2) {
            if (this.objectInfos_copy.size() <= 0) {
                return;
            }
            IAlgorithm iAlgorithm2 = this.algorithm;
            Intrinsics.checkNotNull(iAlgorithm2);
            int counterNow = iAlgorithm2.counterNow(this.objectInfos_copy, (int) (this.lastInferenceTime / 1000000));
            if (counterNow == 1) {
                this.value++;
                this.objectInfos_error.clear();
                AiTimer aiTimer = this.aiTimer;
                if (aiTimer != null) {
                    Intrinsics.checkNotNull(aiTimer);
                    aiTimer.start();
                }
            } else {
                AiTimer aiTimer2 = this.aiTimer;
                if (aiTimer2 != null) {
                    Intrinsics.checkNotNull(aiTimer2);
                    aiTimer2.pause();
                }
            }
            IFeedhm iFeedhm = this.feedManager;
            IFeedhm iFeedhm2 = null;
            if (iFeedhm == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedManager");
                iFeedhm = null;
            }
            List<PointF> list2 = this.objectInfos_copy;
            IFeedhm iFeedhm3 = this.feedManager;
            if (iFeedhm3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedManager");
            } else {
                iFeedhm2 = iFeedhm3;
            }
            if (Intrinsics.areEqual(iFeedhm2, Reflection.getOrCreateKotlinClass(TwoLegsJumpingFeedbackPV.class))) {
                counterNow = params.getCameraViewWidth();
            }
            FeedCallbackParams counterNow2 = iFeedhm.counterNow(list2, counterNow, this.misState);
            this.feedCallbackParams = counterNow2;
            this.isClear = counterNow2 == null;
            MonitorFrameIn monitorFrameIn = this.ready;
            IAlgorithm iAlgorithm3 = this.algorithm;
            Intrinsics.checkNotNull(iAlgorithm3);
            monitorFrameIn.setMonitorIn(iAlgorithm3.isInScreen(this.objectInfos_copy));
            onMonitorIn(this.ready.getMonitorIn());
        }
        DrawView drawView6 = this.drawView;
        if (drawView6 != null && this.isShowDrawView) {
            Intrinsics.checkNotNull(drawView6);
            ArrayList<PointF> arrayList4 = (ArrayList) this.objectInfos_copy;
            FeedCallbackParams feedCallbackParams = this.feedCallbackParams;
            drawView6.addObjectRect(arrayList4, fArr, feedCallbackParams != null ? feedCallbackParams.getFeedCode() : 0);
        }
        FeedCallbackParams feedCallbackParams2 = this.feedCallbackParams;
        int resSound = feedCallbackParams2 != null ? feedCallbackParams2.getResSound() : 0;
        FeedCallbackParams feedCallbackParams3 = this.feedCallbackParams;
        if (feedCallbackParams3 == null || (str = feedCallbackParams3.getFeedMsg()) == null) {
            str = "";
        }
        FeedCallbackParams feedCallbackParams4 = this.feedCallbackParams;
        int feedCode = feedCallbackParams4 != null ? feedCallbackParams4.getFeedCode() : 0;
        FeedCallbackParams feedCallbackParams5 = this.feedCallbackParams;
        if (feedCallbackParams5 != null) {
            Intrinsics.checkNotNull(feedCallbackParams5);
            hashMapOf = feedCallbackParams5.getObjectInfoArray();
        } else {
            hashMapOf = MapsKt.hashMapOf(TuplesKt.to(99, 0));
        }
        onFeedBack(resSound, str, feedCode, hashMapOf);
        AiSDKExtKt.log("sportStatus " + sportStatus);
        if (sportStatus == SportLifecycle.START) {
            AiSDKExtKt.log("value " + this.value);
            AiTimer aiTimer3 = this.aiTimer;
            if (aiTimer3 == null) {
                onRespond(this.value + Integer.parseInt(String.valueOf(historyScore())), 0L);
                return;
            }
            Intrinsics.checkNotNull(aiTimer3);
            long timestamp = aiTimer3.getTimestamp();
            Long historyScore = historyScore();
            Intrinsics.checkNotNull(historyScore);
            onRespond(0, timestamp + historyScore.longValue());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TFLiteAnalyzeRoteData(@NotNull AiSportTFLiteManger.Builder builder) {
        this();
        Intrinsics.checkNotNullParameter(builder, "builder");
        IAlgorithm algorithm = new AlgorithmManager(builder.getAlgorithmType()).getAlgorithm(builder.getSportType());
        if (algorithm != null) {
            AiSDKExtKt.log(algorithm.toString());
            this.feedManager = new FeedManager(builder.getAlgorithmType()).getAlgorithm(builder.getSportType());
            AiSDKExtKt.collectEx(FlowKt.flow(new AnonymousClass1(builder, this, null)), new Function1<Boolean, Unit>() { // from class: com.life.humanaction.staisport.sdk.TFLiteAnalyzeRoteData.2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    invoke(bool.booleanValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(boolean z) {
                    TFLiteAnalyzeRoteData.this.mIsCreateHumanActionHandleSucceeded = z;
                }
            });
            this.mPaint.setColor(Color.parseColor("#24D0A2"));
            this.mPaint.setStrokeWidth(30);
            this.mPaint.setStyle(Paint.Style.FILL_AND_STROKE);
            this.mPaint.setAntiAlias(true);
            this.mPaint.setFilterBitmap(true);
            this.curSportType = builder.getSportType();
            this.curIsLandscape = builder.getIsLandscape();
            this.algorithm = algorithm;
            this.drawView = builder.getDrawView();
            this.isFeedback = builder.getIsFeedback();
            AiSportUtils aiSportUtils = AiSportUtils.INSTANCE;
            AiSportEnum aiSportEnum = this.curSportType;
            Intrinsics.checkNotNull(aiSportEnum);
            if (aiSportUtils.isOnlyTimerSport(aiSportEnum)) {
                this.aiTimer = new AiTimer();
            }
            SensorManager sensorManager = (SensorManager) builder.getContext().getSystemService(bm.ac);
            this.sensorMamager = sensorManager;
            this.sensor = sensorManager != null ? sensorManager.getDefaultSensor(5) : null;
            SensorManager sensorManager2 = this.sensorMamager;
            if (sensorManager2 != null) {
                sensorManager2.registerListener(new SensorEventListener() { // from class: com.life.humanaction.staisport.sdk.TFLiteAnalyzeRoteData.3
                    @Override // android.hardware.SensorEventListener
                    public void onAccuracyChanged(@Nullable Sensor sensor, int accuracy) {
                    }

                    @Override // android.hardware.SensorEventListener
                    public void onSensorChanged(@Nullable SensorEvent event) {
                        float[] fArr;
                        Number valueOf = (event == null || (fArr = event.values) == null) ? null : Float.valueOf(fArr[0]);
                        TFLiteAnalyzeRoteData tFLiteAnalyzeRoteData = TFLiteAnalyzeRoteData.this;
                        if (valueOf == null) {
                            valueOf = Double.valueOf(0.0d);
                        }
                        tFLiteAnalyzeRoteData.imageAverage = valueOf.doubleValue();
                    }
                }, this.sensor, 3);
                return;
            }
            return;
        }
        throw new RuntimeException("暂不支持此运动类型");
    }
}
