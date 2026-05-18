package com.zjwh.android_wh_physicalfitness.view.dialog;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.view.dialog.SportPrizeListDialog$onViewCreated$1", f = "SportPrizeListDialog.kt", i = {0, 1}, l = {99, 100}, m = "invokeSuspend", n = {"i", "i"}, s = {"I$0", "I$0"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SportPrizeListDialog$onViewCreated$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int label;
    final /* synthetic */ SportPrizeListDialog this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportPrizeListDialog$onViewCreated$1(SportPrizeListDialog sportPrizeListDialog, Continuation<? super SportPrizeListDialog$onViewCreated$1> continuation) {
        super(2, continuation);
        this.this$0 = sportPrizeListDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new SportPrizeListDialog$onViewCreated$1(this.this$0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0048 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0046 -> B:6:0x0049). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = -1
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L23
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L15
            int r1 = r7.I$0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L49
        L15:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1d:
            int r1 = r7.I$0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L3c
        L23:
            kotlin.ResultKt.throwOnFailure(r8)
            com.zjwh.android_wh_physicalfitness.view.dialog.SportPrizeListDialog r8 = r7.this$0
            int r8 = com.zjwh.android_wh_physicalfitness.view.dialog.SportPrizeListDialog.access$getDOWN_TIME$p(r8)
        L2c:
            if (r2 >= r8) goto L4c
            com.zjwh.android_wh_physicalfitness.view.dialog.SportPrizeListDialog r1 = r7.this$0
            r7.I$0 = r8
            r7.label = r4
            java.lang.Object r1 = com.zjwh.android_wh_physicalfitness.view.dialog.SportPrizeListDialog.access$updateSecond(r1, r8, r7)
            if (r1 != r0) goto L3b
            return r0
        L3b:
            r1 = r8
        L3c:
            r7.I$0 = r1
            r7.label = r3
            r5 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r8 = kotlinx.coroutines.DelayKt.delay(r5, r7)
            if (r8 != r0) goto L49
            return r0
        L49:
            int r8 = r1 + (-1)
            goto L2c
        L4c:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.view.dialog.SportPrizeListDialog$onViewCreated$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((SportPrizeListDialog$onViewCreated$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
