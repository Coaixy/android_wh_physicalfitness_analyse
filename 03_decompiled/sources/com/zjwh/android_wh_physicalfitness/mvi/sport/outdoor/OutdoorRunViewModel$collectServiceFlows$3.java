package com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor;

import com.zjwh.android_wh_physicalfitness.mvi.sport.helper.PluginServiceHelper;
import com.zjwh.android_wh_physicalfitness.service.SpeedData;
import com.zjwh.android_wh_physicalfitness.utils.MyRunningGoalStore;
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
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.OutdoorRunViewModel$collectServiceFlows$3", f = "OutdoorRunViewModel.kt", i = {}, l = {278}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class OutdoorRunViewModel$collectServiceFlows$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ OutdoorRunViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OutdoorRunViewModel$collectServiceFlows$3(OutdoorRunViewModel outdoorRunViewModel, Continuation<? super OutdoorRunViewModel$collectServiceFlows$3> continuation) {
        super(2, continuation);
        this.this$0 = outdoorRunViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new OutdoorRunViewModel$collectServiceFlows$3(this.this$0, continuation);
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
            StateFlow<SpeedData> speed = pluginServiceHelper.getSpeed();
            if (speed == null) {
                return Unit.INSTANCE;
            }
            final OutdoorRunViewModel outdoorRunViewModel = this.this$0;
            FlowCollector<? super SpeedData> flowCollector = new FlowCollector() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.OutdoorRunViewModel$collectServiceFlows$3.1
                /* JADX WARN: Multi-variable type inference failed */
                @Nullable
                public final Object emit(@NotNull SpeedData speedData, @NotNull Continuation<? super Unit> continuation) {
                    Triple computeGoalDisplay;
                    Pair throttlePaceGoalDisplay;
                    double d;
                    long j;
                    double d2;
                    MutableStateFlow mutableStateFlow;
                    MutableStateFlow mutableStateFlow2;
                    RunUiState copy;
                    double pace = speedData.getPace();
                    long avgStep = speedData.getAvgStep();
                    computeGoalDisplay = OutdoorRunViewModel.this.computeGoalDisplay();
                    int intValue = ((Number) computeGoalDisplay.component1()).intValue();
                    throttlePaceGoalDisplay = OutdoorRunViewModel.this.throttlePaceGoalDisplay((String) computeGoalDisplay.component2(), (String) computeGoalDisplay.component3());
                    String str = (String) throttlePaceGoalDisplay.component1();
                    String str2 = (String) throttlePaceGoalDisplay.component2();
                    MyRunningGoalStore myRunningGoalStore = MyRunningGoalStore.INSTANCE;
                    MyRunningGoalStore.RunType runType = MyRunningGoalStore.RunType.OUTDOOR;
                    d = OutdoorRunViewModel.this.mTotalDis;
                    j = OutdoorRunViewModel.this.mTotalTime;
                    d2 = OutdoorRunViewModel.this.totalConsumptionKcal;
                    String computeRemainingDisplay = myRunningGoalStore.computeRemainingDisplay(runType, d, j, (int) d2);
                    mutableStateFlow = OutdoorRunViewModel.this._uiState;
                    int paceState = ((RunUiState) mutableStateFlow.getValue()).getPaceState();
                    mutableStateFlow2 = OutdoorRunViewModel.this._uiState;
                    while (true) {
                        Object value = mutableStateFlow2.getValue();
                        RunUiState runUiState = (RunUiState) value;
                        String formatSpeed = pace < 250.0d ? Utils.formatSpeed(pace) : "0'00\"";
                        Intrinsics.checkNotNull(formatSpeed);
                        int i2 = paceState;
                        MutableStateFlow mutableStateFlow3 = mutableStateFlow2;
                        copy = runUiState.copy((r38 & 1) != 0 ? runUiState.distance : null, (r38 & 2) != 0 ? runUiState.time : null, (r38 & 4) != 0 ? runUiState.pace : formatSpeed, (r38 & 8) != 0 ? runUiState.avgStep : avgStep, (r38 & 16) != 0 ? runUiState.paceState : 0, (r38 & 32) != 0 ? runUiState.stepState : 0, (r38 & 64) != 0 ? runUiState.gpsLevel : 0, (r38 & 128) != 0 ? runUiState.pauseRemaining : null, (r38 & 256) != 0 ? runUiState.isRunning : false, (r38 & 512) != 0 ? runUiState.isPaused : false, (r38 & 1024) != 0 ? runUiState.isFinished : false, (r38 & 2048) != 0 ? runUiState.startPoint : null, (r38 & 4096) != 0 ? runUiState.myLocation : null, (r38 & 8192) != 0 ? runUiState.inArea : false, (r38 & 16384) != 0 ? runUiState.goalProgressPercent : intValue, (r38 & 32768) != 0 ? runUiState.goalAvgPaceStr : str, (r38 & 65536) != 0 ? runUiState.goalFastestPaceStr : str2, (r38 & 131072) != 0 ? runUiState.goalRemainingStr : computeRemainingDisplay, (r38 & 262144) != 0 ? runUiState.consumptionKcal : 0);
                        if (mutableStateFlow3.compareAndSet(value, copy)) {
                            OutdoorRunViewModel.this.checkPaceVoice(i2);
                            return Unit.INSTANCE;
                        }
                        mutableStateFlow2 = mutableStateFlow3;
                        paceState = i2;
                    }
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((SpeedData) obj2, (Continuation<? super Unit>) continuation);
                }
            };
            this.label = 1;
            if (speed.collect(flowCollector, this) == coroutine_suspended) {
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
        return ((OutdoorRunViewModel$collectServiceFlows$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
