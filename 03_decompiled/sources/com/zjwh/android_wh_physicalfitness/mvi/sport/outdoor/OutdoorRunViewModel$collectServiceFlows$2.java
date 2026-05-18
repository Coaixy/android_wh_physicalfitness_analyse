package com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor;

import com.tencent.smtt.sdk.TbsListener;
import com.zjwh.android_wh_physicalfitness.mvi.sport.helper.PluginServiceHelper;
import com.zjwh.android_wh_physicalfitness.utils.MyRunningGoalStore;
import com.zjwh.android_wh_physicalfitness.utils.RunConsumptionUtil;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.OutdoorRunViewModel$collectServiceFlows$2", f = "OutdoorRunViewModel.kt", i = {}, l = {TbsListener.ErrorCode.DECOUPLE_TPATCH_FAIL}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class OutdoorRunViewModel$collectServiceFlows$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ OutdoorRunViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OutdoorRunViewModel$collectServiceFlows$2(OutdoorRunViewModel outdoorRunViewModel, Continuation<? super OutdoorRunViewModel$collectServiceFlows$2> continuation) {
        super(2, continuation);
        this.this$0 = outdoorRunViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new OutdoorRunViewModel$collectServiceFlows$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        PluginServiceHelper pluginServiceHelper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            pluginServiceHelper = this.this$0.serviceHelper;
            StateFlow<Long> time = pluginServiceHelper.getTime();
            if (time == null) {
                return Unit.INSTANCE;
            }
            final OutdoorRunViewModel outdoorRunViewModel = this.this$0;
            FlowCollector<? super Long> flowCollector = new FlowCollector() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.OutdoorRunViewModel$collectServiceFlows$2.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit(((Number) obj2).longValue(), (Continuation<? super Unit>) continuation);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Nullable
                public final Object emit(long j, @NotNull Continuation<? super Unit> continuation) {
                    long j2;
                    Triple computeGoalDisplay;
                    Pair throttlePaceGoalDisplay;
                    double d;
                    double d2;
                    MutableStateFlow mutableStateFlow;
                    Object value;
                    double d3;
                    RunUiState copy;
                    double d4;
                    double d5;
                    long j3;
                    double d6;
                    long j4;
                    long j5;
                    double d7;
                    OutdoorRunViewModel.this.mTotalTime = j;
                    while (true) {
                        j2 = OutdoorRunViewModel.this.lastConsumptionTime;
                        long j6 = 10;
                        if (j < j2 + j6) {
                            break;
                        }
                        OutdoorRunViewModel outdoorRunViewModel2 = OutdoorRunViewModel.this;
                        d5 = outdoorRunViewModel2.totalConsumptionKcal;
                        j3 = OutdoorRunViewModel.this.mTotalTime;
                        d6 = OutdoorRunViewModel.this.mTotalDis;
                        outdoorRunViewModel2.totalConsumptionKcal = d5 + RunConsumptionUtil.instantKcalForSegment(j3, d6, 10);
                        j4 = OutdoorRunViewModel.this.lastConsumptionTime;
                        OutdoorRunViewModel outdoorRunViewModel3 = OutdoorRunViewModel.this;
                        j5 = outdoorRunViewModel3.lastConsumptionTime;
                        outdoorRunViewModel3.lastConsumptionTime = j5 + j6;
                        OutdoorRunViewModel outdoorRunViewModel4 = OutdoorRunViewModel.this;
                        d7 = outdoorRunViewModel4.totalConsumptionKcal;
                        outdoorRunViewModel4.saveConsumptionSegment(j4, (int) d7);
                    }
                    computeGoalDisplay = OutdoorRunViewModel.this.computeGoalDisplay();
                    int intValue = ((Number) computeGoalDisplay.component1()).intValue();
                    throttlePaceGoalDisplay = OutdoorRunViewModel.this.throttlePaceGoalDisplay((String) computeGoalDisplay.component2(), (String) computeGoalDisplay.component3());
                    String str = (String) throttlePaceGoalDisplay.component1();
                    String str2 = (String) throttlePaceGoalDisplay.component2();
                    MyRunningGoalStore myRunningGoalStore = MyRunningGoalStore.INSTANCE;
                    MyRunningGoalStore.RunType runType = MyRunningGoalStore.RunType.OUTDOOR;
                    d = OutdoorRunViewModel.this.mTotalDis;
                    d2 = OutdoorRunViewModel.this.totalConsumptionKcal;
                    String computeRemainingDisplay = myRunningGoalStore.computeRemainingDisplay(runType, d, j, (int) d2);
                    mutableStateFlow = OutdoorRunViewModel.this._uiState;
                    OutdoorRunViewModel outdoorRunViewModel5 = OutdoorRunViewModel.this;
                    do {
                        value = mutableStateFlow.getValue();
                        String formatTime = Utils.formatTime(j);
                        Intrinsics.checkNotNullExpressionValue(formatTime, "formatTime(...)");
                        d3 = outdoorRunViewModel5.totalConsumptionKcal;
                        copy = r10.copy((r38 & 1) != 0 ? r10.distance : null, (r38 & 2) != 0 ? r10.time : formatTime, (r38 & 4) != 0 ? r10.pace : null, (r38 & 8) != 0 ? r10.avgStep : 0L, (r38 & 16) != 0 ? r10.paceState : 0, (r38 & 32) != 0 ? r10.stepState : 0, (r38 & 64) != 0 ? r10.gpsLevel : 0, (r38 & 128) != 0 ? r10.pauseRemaining : null, (r38 & 256) != 0 ? r10.isRunning : false, (r38 & 512) != 0 ? r10.isPaused : false, (r38 & 1024) != 0 ? r10.isFinished : false, (r38 & 2048) != 0 ? r10.startPoint : null, (r38 & 4096) != 0 ? r10.myLocation : null, (r38 & 8192) != 0 ? r10.inArea : false, (r38 & 16384) != 0 ? r10.goalProgressPercent : intValue, (r38 & 32768) != 0 ? r10.goalAvgPaceStr : str, (r38 & 65536) != 0 ? r10.goalFastestPaceStr : str2, (r38 & 131072) != 0 ? r10.goalRemainingStr : computeRemainingDisplay, (r38 & 262144) != 0 ? ((RunUiState) value).consumptionKcal : (int) d3);
                    } while (!mutableStateFlow.compareAndSet(value, copy));
                    if (j % 5 == 0) {
                        OutdoorRunViewModel.this.updateNotification();
                    }
                    OutdoorRunViewModel outdoorRunViewModel6 = OutdoorRunViewModel.this;
                    d4 = outdoorRunViewModel6.totalConsumptionKcal;
                    outdoorRunViewModel6.checkCaloriesVoice((int) d4);
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (time.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((OutdoorRunViewModel$collectServiceFlows$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
