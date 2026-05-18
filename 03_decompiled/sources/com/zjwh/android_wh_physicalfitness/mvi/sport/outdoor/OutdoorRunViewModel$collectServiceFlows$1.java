package com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor;

import com.zjwh.android_wh_physicalfitness.mvi.sport.helper.PluginServiceHelper;
import com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.RunEvent;
import com.zjwh.android_wh_physicalfitness.utils.MyRunningGoalStore;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.music.VoiceAction;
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
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.OutdoorRunViewModel$collectServiceFlows$1", f = "OutdoorRunViewModel.kt", i = {}, l = {205}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class OutdoorRunViewModel$collectServiceFlows$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ OutdoorRunViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OutdoorRunViewModel$collectServiceFlows$1(OutdoorRunViewModel outdoorRunViewModel, Continuation<? super OutdoorRunViewModel$collectServiceFlows$1> continuation) {
        super(2, continuation);
        this.this$0 = outdoorRunViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new OutdoorRunViewModel$collectServiceFlows$1(this.this$0, continuation);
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
            StateFlow<Double> distance = pluginServiceHelper.getDistance();
            if (distance == null) {
                return Unit.INSTANCE;
            }
            final OutdoorRunViewModel outdoorRunViewModel = this.this$0;
            FlowCollector<? super Double> flowCollector = new FlowCollector() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.OutdoorRunViewModel$collectServiceFlows$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit(((Number) obj2).doubleValue(), (Continuation<? super Unit>) continuation);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Nullable
                public final Object emit(double d, @NotNull Continuation<? super Unit> continuation) {
                    Triple computeGoalDisplay;
                    Pair throttlePaceGoalDisplay;
                    long j;
                    double d2;
                    MutableStateFlow mutableStateFlow;
                    int i2;
                    RunUiState copy;
                    int i3;
                    OutdoorRunViewModel.this.mTotalDis = d;
                    double convertKmDouble = Utils.convertKmDouble(d);
                    computeGoalDisplay = OutdoorRunViewModel.this.computeGoalDisplay();
                    int intValue = ((Number) computeGoalDisplay.component1()).intValue();
                    throttlePaceGoalDisplay = OutdoorRunViewModel.this.throttlePaceGoalDisplay((String) computeGoalDisplay.component2(), (String) computeGoalDisplay.component3());
                    String str = (String) throttlePaceGoalDisplay.component1();
                    String str2 = (String) throttlePaceGoalDisplay.component2();
                    MyRunningGoalStore myRunningGoalStore = MyRunningGoalStore.INSTANCE;
                    MyRunningGoalStore.RunType runType = MyRunningGoalStore.RunType.OUTDOOR;
                    j = OutdoorRunViewModel.this.mTotalTime;
                    d2 = OutdoorRunViewModel.this.totalConsumptionKcal;
                    String computeRemainingDisplay = myRunningGoalStore.computeRemainingDisplay(runType, d, j, (int) d2);
                    mutableStateFlow = OutdoorRunViewModel.this._uiState;
                    while (true) {
                        Object value = mutableStateFlow.getValue();
                        String convertDouble3 = Utils.convertDouble3(convertKmDouble);
                        Intrinsics.checkNotNullExpressionValue(convertDouble3, "convertDouble3(...)");
                        i2 = intValue;
                        copy = r12.copy((r38 & 1) != 0 ? r12.distance : convertDouble3, (r38 & 2) != 0 ? r12.time : null, (r38 & 4) != 0 ? r12.pace : null, (r38 & 8) != 0 ? r12.avgStep : 0L, (r38 & 16) != 0 ? r12.paceState : 0, (r38 & 32) != 0 ? r12.stepState : 0, (r38 & 64) != 0 ? r12.gpsLevel : 0, (r38 & 128) != 0 ? r12.pauseRemaining : null, (r38 & 256) != 0 ? r12.isRunning : false, (r38 & 512) != 0 ? r12.isPaused : false, (r38 & 1024) != 0 ? r12.isFinished : false, (r38 & 2048) != 0 ? r12.startPoint : null, (r38 & 4096) != 0 ? r12.myLocation : null, (r38 & 8192) != 0 ? r12.inArea : false, (r38 & 16384) != 0 ? r12.goalProgressPercent : i2, (r38 & 32768) != 0 ? r12.goalAvgPaceStr : str, (r38 & 65536) != 0 ? r12.goalFastestPaceStr : str2, (r38 & 131072) != 0 ? r12.goalRemainingStr : computeRemainingDisplay, (r38 & 262144) != 0 ? ((RunUiState) value).consumptionKcal : 0);
                        if (mutableStateFlow.compareAndSet(value, copy)) {
                            break;
                        }
                        intValue = i2;
                    }
                    int i4 = (int) (d / 1000);
                    i3 = OutdoorRunViewModel.this.lastVoiceKm;
                    if (i4 > i3 && 1 <= i4 && i4 < 11) {
                        OutdoorRunViewModel.this.lastVoiceKm = i4;
                        OutdoorRunViewModel.this.sendEvent(new RunEvent.Voice(new VoiceAction.MilestoneKm(i4)));
                    }
                    OutdoorRunViewModel.this.checkGoalVoice(i2, d);
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (distance.collect(flowCollector, this) == coroutine_suspended) {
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
        return ((OutdoorRunViewModel$collectServiceFlows$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
