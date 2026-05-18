package com.zjwh.android_wh_physicalfitness.utils;

import android.content.Context;
import com.geetest.core.GeeGuard;
import com.geetest.core.GeeGuardReceipt;
import com.kwad.components.offline.api.IOfflineCompo;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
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
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.utils.DeepKnowUtils$emitSenseData$2", f = "DeepKnowUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class DeepKnowUtils$emitSenseData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<String, Integer, Unit> $onCompletion;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DeepKnowUtils$emitSenseData$2(Function2<? super String, ? super Integer, Unit> function2, Continuation<? super DeepKnowUtils$emitSenseData$2> continuation) {
        super(2, continuation);
        this.$onCompletion = function2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(Function2 function2, Integer num, GeeGuardReceipt geeGuardReceipt) {
        if (num != null && num.intValue() == 200) {
            String str = geeGuardReceipt.respondedGeeToken;
            Intrinsics.checkNotNull(num);
            function2.invoke(str, num);
            return;
        }
        if (num != null && num.intValue() == -200) {
            function2.invoke("", Integer.valueOf(IOfflineCompo.Priority.HIGHEST));
            return;
        }
        if ((num != null && num.intValue() == -300) || ((num != null && num.intValue() == -500) || (num != null && num.intValue() == -501))) {
            String str2 = geeGuardReceipt.geeToken;
            Intrinsics.checkNotNull(num);
            function2.invoke(str2, num);
            return;
        }
        AppExtendKt.log("其他错误码 " + num + " message " + geeGuardReceipt.originalResponse);
        function2.invoke("", -999);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new DeepKnowUtils$emitSenseData$2(this.$onCompletion, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Context applicationContext = MyApplication.INSTANCE.getMInstance().getApplicationContext();
        final Function2<String, Integer, Unit> function2 = this.$onCompletion;
        GeeGuard.submitReceipt(applicationContext, null, new GeeGuard.CallbackHandler() { // from class: com.zjwh.android_wh_physicalfitness.utils.OooO0O0
            @Override // com.geetest.core.GeeGuard.CallbackHandler
            public final void onCompletion(Integer num, GeeGuardReceipt geeGuardReceipt) {
                DeepKnowUtils$emitSenseData$2.invokeSuspend$lambda$0(Function2.this, num, geeGuardReceipt);
            }
        });
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((DeepKnowUtils$emitSenseData$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
