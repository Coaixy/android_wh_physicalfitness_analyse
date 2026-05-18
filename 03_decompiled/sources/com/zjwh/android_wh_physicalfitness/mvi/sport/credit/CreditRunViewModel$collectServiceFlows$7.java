package com.zjwh.android_wh_physicalfitness.mvi.sport.credit;

import com.zjwh.android_wh_physicalfitness.mvi.sport.helper.PluginServiceHelper;
import com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.RunEvent;
import com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.RunUiState;
import com.zjwh.android_wh_physicalfitness.utils.music.VoiceAction;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.sport.credit.CreditRunViewModel$collectServiceFlows$7", f = "CreditRunViewModel.kt", i = {}, l = {289}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CreditRunViewModel$collectServiceFlows$7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ CreditRunViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreditRunViewModel$collectServiceFlows$7(CreditRunViewModel creditRunViewModel, Continuation<? super CreditRunViewModel$collectServiceFlows$7> continuation) {
        super(2, continuation);
        this.this$0 = creditRunViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new CreditRunViewModel$collectServiceFlows$7(this.this$0, continuation);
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
            Flow<Boolean> changeInAreaEvents = pluginServiceHelper.getChangeInAreaEvents();
            if (changeInAreaEvents != null) {
                final CreditRunViewModel creditRunViewModel = this.this$0;
                FlowCollector<? super Boolean> flowCollector = new FlowCollector() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.credit.CreditRunViewModel$collectServiceFlows$7.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Nullable
                    public final Object emit(boolean z, @NotNull Continuation<? super Unit> continuation) {
                        MutableStateFlow mutableStateFlow;
                        RunUiState copy;
                        mutableStateFlow = CreditRunViewModel.this._uiState;
                        while (true) {
                            Object value = mutableStateFlow.getValue();
                            MutableStateFlow mutableStateFlow2 = mutableStateFlow;
                            copy = r1.copy((r38 & 1) != 0 ? r1.distance : null, (r38 & 2) != 0 ? r1.time : null, (r38 & 4) != 0 ? r1.pace : null, (r38 & 8) != 0 ? r1.avgStep : 0L, (r38 & 16) != 0 ? r1.paceState : 0, (r38 & 32) != 0 ? r1.stepState : 0, (r38 & 64) != 0 ? r1.gpsLevel : 0, (r38 & 128) != 0 ? r1.pauseRemaining : null, (r38 & 256) != 0 ? r1.isRunning : false, (r38 & 512) != 0 ? r1.isPaused : false, (r38 & 1024) != 0 ? r1.isFinished : false, (r38 & 2048) != 0 ? r1.startPoint : null, (r38 & 4096) != 0 ? r1.myLocation : null, (r38 & 8192) != 0 ? r1.inArea : z, (r38 & 16384) != 0 ? r1.goalProgressPercent : 0, (r38 & 32768) != 0 ? r1.goalAvgPaceStr : null, (r38 & 65536) != 0 ? r1.goalFastestPaceStr : null, (r38 & 131072) != 0 ? r1.goalRemainingStr : null, (r38 & 262144) != 0 ? ((RunUiState) value).consumptionKcal : 0);
                            if (mutableStateFlow2.compareAndSet(value, copy)) {
                                break;
                            }
                            mutableStateFlow = mutableStateFlow2;
                        }
                        if (!z) {
                            CreditRunViewModel.this.sendEvent(new RunEvent.Voice(VoiceAction.RunOutArea.INSTANCE));
                        }
                        CreditRunViewModel.this.sendEvent(new RunEvent.ChangeInArea(z));
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (changeInAreaEvents.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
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
        return ((CreditRunViewModel$collectServiceFlows$7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
