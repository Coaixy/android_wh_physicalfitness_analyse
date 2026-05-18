package com.zjwh.android_wh_physicalfitness.mvi.ai;

import com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiSportReportViewModel;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.rundata.AiSportRecordDatabase;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.ai.AiSportReportActivity$setOnDeleteClickListener$1$1$onConfirm$1$1", f = "AiSportReportActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AiSportReportActivity$setOnDeleteClickListener$1$1$onConfirm$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $sportId;
    int label;
    final /* synthetic */ AiSportReportActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiSportReportActivity$setOnDeleteClickListener$1$1$onConfirm$1$1(AiSportReportActivity aiSportReportActivity, long j, Continuation<? super AiSportReportActivity$setOnDeleteClickListener$1$1$onConfirm$1$1> continuation) {
        super(2, continuation);
        this.this$0 = aiSportReportActivity;
        this.$sportId = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AiSportReportActivity$setOnDeleteClickListener$1$1$onConfirm$1$1(this.this$0, this.$sportId, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        AiSportReportViewModel aiSportReportViewModel;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        AiSportRecordDatabase.INSTANCE.getDatabase(this.this$0).sportRecordDao().delete(UserManager.getInstance().getUId(), this.$sportId);
        aiSportReportViewModel = this.this$0.viewModel;
        long j = this.$sportId;
        final AiSportReportActivity aiSportReportActivity = this.this$0;
        aiSportReportViewModel.delete(j, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.ai.AiSportReportActivity$setOnDeleteClickListener$1$1$onConfirm$1$1.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AiSportReportActivity.this.finish();
            }
        });
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((AiSportReportActivity$setOnDeleteClickListener$1$1$onConfirm$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
