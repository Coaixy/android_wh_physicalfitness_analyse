package com.zjwh.android_wh_physicalfitness.view.dialog;

import com.zjwh.android_wh_physicalfitness.databinding.DialogSportPrizeListBinding;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.view.dialog.SportPrizeListDialog$updateSecond$2", f = "SportPrizeListDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SportPrizeListDialog$updateSecond$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $second;
    int label;
    final /* synthetic */ SportPrizeListDialog this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportPrizeListDialog$updateSecond$2(int i, SportPrizeListDialog sportPrizeListDialog, Continuation<? super SportPrizeListDialog$updateSecond$2> continuation) {
        super(2, continuation);
        this.$second = i;
        this.this$0 = sportPrizeListDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new SportPrizeListDialog$updateSecond$2(this.$second, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        DialogSportPrizeListBinding dialogSportPrizeListBinding;
        DialogSportPrizeListBinding dialogSportPrizeListBinding2;
        DialogSportPrizeListBinding dialogSportPrizeListBinding3;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        DialogSportPrizeListBinding dialogSportPrizeListBinding4 = null;
        if (this.$second == 0) {
            dialogSportPrizeListBinding2 = this.this$0.binding;
            if (dialogSportPrizeListBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogSportPrizeListBinding2 = null;
            }
            dialogSportPrizeListBinding2.tvAction.setVisibility(8);
            dialogSportPrizeListBinding3 = this.this$0.binding;
            if (dialogSportPrizeListBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                dialogSportPrizeListBinding4 = dialogSportPrizeListBinding3;
            }
            dialogSportPrizeListBinding4.ivClose.setVisibility(0);
        } else {
            dialogSportPrizeListBinding = this.this$0.binding;
            if (dialogSportPrizeListBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                dialogSportPrizeListBinding4 = dialogSportPrizeListBinding;
            }
            dialogSportPrizeListBinding4.tvAction.setText(this.$second + "s");
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((SportPrizeListDialog$updateSecond$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
