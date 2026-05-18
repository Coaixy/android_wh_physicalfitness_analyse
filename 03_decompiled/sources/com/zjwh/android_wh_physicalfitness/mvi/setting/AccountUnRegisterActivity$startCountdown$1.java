package com.zjwh.android_wh_physicalfitness.mvi.setting;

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
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.setting.AccountUnRegisterActivity$startCountdown$1", f = "AccountUnRegisterActivity.kt", i = {}, l = {165}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AccountUnRegisterActivity$startCountdown$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AccountUnRegisterActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountUnRegisterActivity$startCountdown$1(AccountUnRegisterActivity accountUnRegisterActivity, Continuation<? super AccountUnRegisterActivity$startCountdown$1> continuation) {
        super(2, continuation);
        this.this$0 = accountUnRegisterActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AccountUnRegisterActivity$startCountdown$1(this.this$0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x006a -> B:5:0x006d). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r7)
            goto L6d
        Lf:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L17:
            kotlin.ResultKt.throwOnFailure(r7)
        L1a:
            com.zjwh.android_wh_physicalfitness.mvi.setting.AccountUnRegisterActivity r7 = r6.this$0
            int r7 = com.zjwh.android_wh_physicalfitness.mvi.setting.AccountUnRegisterActivity.access$getCountdownSeconds$p(r7)
            r1 = 0
            if (r7 <= 0) goto L79
            com.zjwh.android_wh_physicalfitness.mvi.setting.AccountUnRegisterActivity r7 = r6.this$0
            boolean r7 = com.zjwh.android_wh_physicalfitness.mvi.setting.AccountUnRegisterActivity.access$isCountdownRunning$p(r7)
            if (r7 == 0) goto L79
            com.zjwh.android_wh_physicalfitness.mvi.setting.AccountUnRegisterActivity r7 = r6.this$0
            com.zjwh.android_wh_physicalfitness.databinding.ActivityAccountUnregisterBinding r7 = com.zjwh.android_wh_physicalfitness.mvi.setting.AccountUnRegisterActivity.access$getBinding(r7)
            com.zjwh.android_wh_physicalfitness.view.LeapInputField r7 = r7.etCode
            com.zjwh.android_wh_physicalfitness.mvi.setting.AccountUnRegisterActivity r3 = r6.this$0
            int r3 = com.zjwh.android_wh_physicalfitness.mvi.setting.AccountUnRegisterActivity.access$getCountdownSeconds$p(r3)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "重新获取("
            r4.append(r5)
            r4.append(r3)
            java.lang.String r3 = "s)"
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            com.zjwh.android_wh_physicalfitness.mvi.setting.AccountUnRegisterActivity r4 = r6.this$0
            android.content.res.Resources r4 = r4.getResources()
            int r5 = com.zjwh.android_wh_physicalfitness.R.color.text_color_999
            int r1 = r4.getColor(r5, r1)
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r1)
            r7.setRightText(r3, r1)
            r6.label = r2
            r3 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r3, r6)
            if (r7 != r0) goto L6d
            return r0
        L6d:
            com.zjwh.android_wh_physicalfitness.mvi.setting.AccountUnRegisterActivity r7 = r6.this$0
            int r1 = com.zjwh.android_wh_physicalfitness.mvi.setting.AccountUnRegisterActivity.access$getCountdownSeconds$p(r7)
            int r1 = r1 + (-1)
            com.zjwh.android_wh_physicalfitness.mvi.setting.AccountUnRegisterActivity.access$setCountdownSeconds$p(r7, r1)
            goto L1a
        L79:
            com.zjwh.android_wh_physicalfitness.mvi.setting.AccountUnRegisterActivity r7 = r6.this$0
            boolean r7 = com.zjwh.android_wh_physicalfitness.mvi.setting.AccountUnRegisterActivity.access$isCountdownRunning$p(r7)
            if (r7 == 0) goto Lba
            com.zjwh.android_wh_physicalfitness.mvi.setting.AccountUnRegisterActivity r7 = r6.this$0
            r0 = 0
            com.zjwh.android_wh_physicalfitness.mvi.setting.AccountUnRegisterActivity.access$setCountdownRunning$p(r7, r0)
            com.zjwh.android_wh_physicalfitness.mvi.setting.AccountUnRegisterActivity r7 = r6.this$0
            com.zjwh.android_wh_physicalfitness.databinding.ActivityAccountUnregisterBinding r7 = com.zjwh.android_wh_physicalfitness.mvi.setting.AccountUnRegisterActivity.access$getBinding(r7)
            com.zjwh.android_wh_physicalfitness.view.LeapInputField r7 = r7.etCode
            android.widget.TextView r7 = r7.getRightText()
            r7.setEnabled(r2)
            com.zjwh.android_wh_physicalfitness.mvi.setting.AccountUnRegisterActivity r7 = r6.this$0
            com.zjwh.android_wh_physicalfitness.databinding.ActivityAccountUnregisterBinding r7 = com.zjwh.android_wh_physicalfitness.mvi.setting.AccountUnRegisterActivity.access$getBinding(r7)
            com.zjwh.android_wh_physicalfitness.view.LeapInputField r7 = r7.etCode
            com.zjwh.android_wh_physicalfitness.mvi.setting.AccountUnRegisterActivity r0 = r6.this$0
            android.content.res.Resources r0 = r0.getResources()
            int r2 = com.zjwh.android_wh_physicalfitness.R.color.color_primary
            int r0 = r0.getColor(r2, r1)
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            java.lang.String r1 = "获取验证码"
            r7.setRightText(r1, r0)
            com.zjwh.android_wh_physicalfitness.mvi.setting.AccountUnRegisterActivity r7 = r6.this$0
            r0 = 180(0xb4, float:2.52E-43)
            com.zjwh.android_wh_physicalfitness.mvi.setting.AccountUnRegisterActivity.access$setCountdownSeconds$p(r7, r0)
        Lba:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.setting.AccountUnRegisterActivity$startCountdown$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((AccountUnRegisterActivity$startCountdown$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
