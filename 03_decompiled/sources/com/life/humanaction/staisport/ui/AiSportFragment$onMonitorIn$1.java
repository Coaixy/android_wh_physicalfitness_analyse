package com.life.humanaction.staisport.ui;

import com.life.humanaction.staisport.utils.audio.AudioHelp;
import com.life.humanaction.staisport.viewmodel.AiSportViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.life.humanaction.staisport.ui.AiSportFragment$onMonitorIn$1", f = "AiSportFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class AiSportFragment$onMonitorIn$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isMonitorIn;
    int label;
    final /* synthetic */ AiSportFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiSportFragment$onMonitorIn$1(boolean z, AiSportFragment aiSportFragment, Continuation<? super AiSportFragment$onMonitorIn$1> continuation) {
        super(2, continuation);
        this.$isMonitorIn = z;
        this.this$0 = aiSportFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AiSportFragment$onMonitorIn$1(this.$isMonitorIn, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        AudioHelp audioHelp;
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$isMonitorIn) {
            z = this.this$0.prepareSuccess;
            if (z) {
                this.this$0.resetFeedbackRemind(AiSportViewModel.FeedRemindType.KEEP_BODY);
                return Unit.INSTANCE;
            }
        }
        audioHelp = this.this$0.audioHelp;
        if (audioHelp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioHelp");
            audioHelp = null;
        }
        audioHelp.playPersonMiss();
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((AiSportFragment$onMonitorIn$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
