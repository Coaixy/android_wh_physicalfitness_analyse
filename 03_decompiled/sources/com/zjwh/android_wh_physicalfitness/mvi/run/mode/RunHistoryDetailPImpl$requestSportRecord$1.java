package com.zjwh.android_wh_physicalfitness.mvi.run.mode;

import androidx.exifinterface.media.ExifInterface;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;
import com.zjwh.android_wh_physicalfitness.common.BasePImpl;
import com.zjwh.android_wh_physicalfitness.entity.sport.RunHistoryDetailBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
import com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl$requestSportRecord$1", f = "RunHistoryDetailPImpl.kt", i = {}, l = {1465}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nRunHistoryDetailPImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunHistoryDetailPImpl.kt\ncom/zjwh/android_wh_physicalfitness/mvi/run/mode/RunHistoryDetailPImpl$requestSportRecord$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,1607:1\n49#2:1608\n51#2:1612\n46#3:1609\n51#3:1611\n105#4:1610\n*S KotlinDebug\n*F\n+ 1 RunHistoryDetailPImpl.kt\ncom/zjwh/android_wh_physicalfitness/mvi/run/mode/RunHistoryDetailPImpl$requestSportRecord$1\n*L\n1415#1:1608\n1415#1:1612\n1415#1:1609\n1415#1:1611\n1415#1:1610\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunHistoryDetailPImpl$requestSportRecord$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ JSONObject $jsonObject;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RunHistoryDetailPImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RunHistoryDetailPImpl$requestSportRecord$1(JSONObject jSONObject, RunHistoryDetailPImpl runHistoryDetailPImpl, Continuation<? super RunHistoryDetailPImpl$requestSportRecord$1> continuation) {
        super(2, continuation);
        this.$jsonObject = jSONObject;
        this.this$0 = runHistoryDetailPImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        RunHistoryDetailPImpl$requestSportRecord$1 runHistoryDetailPImpl$requestSportRecord$1 = new RunHistoryDetailPImpl$requestSportRecord$1(this.$jsonObject, this.this$0, continuation);
        runHistoryDetailPImpl$requestSportRecord$1.L$0 = obj;
        return runHistoryDetailPImpl$requestSportRecord$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
            String jSONObject = this.$jsonObject.toString();
            Intrinsics.checkNotNullExpressionValue(jSONObject, "toString(...)");
            final Flow<HttpResult<RunHistoryDetailBean>> oneRecord = commonApiManager.getOneRecord(jSONObject);
            final RunHistoryDetailPImpl runHistoryDetailPImpl = this.this$0;
            Flow<HttpResult<? extends RunHistoryDetailBean>> flow = new Flow<HttpResult<? extends RunHistoryDetailBean>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl$requestSportRecord$1$invokeSuspend$$inlined$map$1

                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 RunHistoryDetailPImpl.kt\ncom/zjwh/android_wh_physicalfitness/mvi/run/mode/RunHistoryDetailPImpl$requestSportRecord$1\n*L\n1#1,218:1\n50#2:219\n1416#3,49:220\n*E\n"})
                /* renamed from: com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl$requestSportRecord$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                public static final class AnonymousClass2<T> implements FlowCollector {
                    final /* synthetic */ CoroutineScope $$this$launch$inlined;
                    final /* synthetic */ FlowCollector $this_unsafeFlow;
                    final /* synthetic */ RunHistoryDetailPImpl this$0;

                    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                    @DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl$requestSportRecord$1$invokeSuspend$$inlined$map$1$2", f = "RunHistoryDetailPImpl.kt", i = {0, 0, 0, 1}, l = {231, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_PROCESSOR_ADDR, TbsListener.ErrorCode.RENAME_EXCEPTION}, m = "emit", n = {"this", "data", "startTime", "data"}, s = {"L$0", "L$2", "L$3", "L$1"})
                    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,218:1\n*E\n"})
                    /* renamed from: com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl$requestSportRecord$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @Nullable
                        public final Object invokeSuspend(@NotNull Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(FlowCollector flowCollector, RunHistoryDetailPImpl runHistoryDetailPImpl, CoroutineScope coroutineScope) {
                        this.$this_unsafeFlow = flowCollector;
                        this.this$0 = runHistoryDetailPImpl;
                        this.$$this$launch$inlined = coroutineScope;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:21:0x01bf A[RETURN] */
                    /* JADX WARN: Removed duplicated region for block: B:25:0x00dc  */
                    /* JADX WARN: Removed duplicated region for block: B:36:0x016e  */
                    /* JADX WARN: Removed duplicated region for block: B:43:0x01a7  */
                    /* JADX WARN: Removed duplicated region for block: B:45:0x016b  */
                    /* JADX WARN: Removed duplicated region for block: B:46:0x0068  */
                    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    @org.jetbrains.annotations.Nullable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(java.lang.Object r18, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r19) {
                        /*
                            Method dump skipped, instructions count: 451
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl$requestSportRecord$1$invokeSuspend$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }

                @Override // kotlinx.coroutines.flow.Flow
                @Nullable
                public Object collect(@NotNull FlowCollector<? super HttpResult<? extends RunHistoryDetailBean>> flowCollector, @NotNull Continuation continuation) {
                    Object collect = Flow.this.collect(new AnonymousClass2(flowCollector, runHistoryDetailPImpl, coroutineScope), continuation);
                    return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
                }
            };
            final RunHistoryDetailPImpl runHistoryDetailPImpl2 = this.this$0;
            FlowCollector<? super HttpResult<? extends RunHistoryDetailBean>> flowCollector = new FlowCollector() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl$requestSportRecord$1.2
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((HttpResult<? extends RunHistoryDetailBean>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull HttpResult<? extends RunHistoryDetailBean> httpResult, @NotNull Continuation<? super Unit> continuation) {
                    Object obj2;
                    Object obj3;
                    int i2;
                    Object obj4;
                    if (httpResult instanceof HttpResult.Success) {
                        RunHistoryDetailPImpl.this.handleAndShowData();
                    } else if (httpResult instanceof HttpResult.Loading) {
                        if (!((HttpResult.Loading) httpResult).isLoading()) {
                            obj4 = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                            Intrinsics.checkNotNull(obj4);
                            ((RunHistoryDetailContract.IView) obj4).dismissLoadingDialog();
                        }
                    } else if (httpResult instanceof HttpResult.Error) {
                        obj2 = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                        if (obj2 == null) {
                            return Unit.INSTANCE;
                        }
                        obj3 = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                        Intrinsics.checkNotNull(obj3);
                        ((RunHistoryDetailContract.IView) obj3).dismissLoadingDialog();
                        i2 = RunHistoryDetailPImpl.this.mRrId;
                        if (i2 >= 0) {
                            RunHistoryDetailPImpl.this.loadLocalData();
                        } else {
                            ToastUtil.INSTANCE.show(((HttpResult.Error) httpResult).getException().getMessage());
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flow.collect(flowCollector, this) == coroutine_suspended) {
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
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((RunHistoryDetailPImpl$requestSportRecord$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
