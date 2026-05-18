package com.zjwh.android_wh_physicalfitness.mvi.sport.credit;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.zjwh.android_wh_physicalfitness.mvi.sport.helper.PluginServiceHelper;
import com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor.RunEvent;
import com.zjwh.android_wh_physicalfitness.service.PassFivePointEvent;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.sport.credit.CreditRunViewModel$collectServiceFlows$6", f = "CreditRunViewModel.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_GET_LOW_UI_FPS}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CreditRunViewModel$collectServiceFlows$6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ CreditRunViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreditRunViewModel$collectServiceFlows$6(CreditRunViewModel creditRunViewModel, Continuation<? super CreditRunViewModel$collectServiceFlows$6> continuation) {
        super(2, continuation);
        this.this$0 = creditRunViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new CreditRunViewModel$collectServiceFlows$6(this.this$0, continuation);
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
            Flow<PassFivePointEvent> passFivePointEvents = pluginServiceHelper.getPassFivePointEvents();
            if (passFivePointEvents != null) {
                final CreditRunViewModel creditRunViewModel = this.this$0;
                FlowCollector<? super PassFivePointEvent> flowCollector = new FlowCollector() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.credit.CreditRunViewModel$collectServiceFlows$6.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((PassFivePointEvent) obj2, (Continuation<? super Unit>) continuation);
                    }

                    @Nullable
                    public final Object emit(@NotNull PassFivePointEvent passFivePointEvent, @NotNull Continuation<? super Unit> continuation) {
                        int i2;
                        if (passFivePointEvent.isComplete()) {
                            CreditRunViewModel.this.mAssessPass = true;
                        } else {
                            CreditRunViewModel creditRunViewModel2 = CreditRunViewModel.this;
                            i2 = creditRunViewModel2.mPassCount;
                            creditRunViewModel2.mPassCount = i2 + 1;
                        }
                        CreditRunViewModel.this.sendEvent(new RunEvent.PassFivePoint(passFivePointEvent.getFivePointId(), passFivePointEvent.isComplete(), passFivePointEvent.getPassCount()));
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (passFivePointEvents.collect(flowCollector, this) == coroutine_suspended) {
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
        return ((CreditRunViewModel$collectServiceFlows$6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
