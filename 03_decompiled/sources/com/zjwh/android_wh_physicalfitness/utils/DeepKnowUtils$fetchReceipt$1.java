package com.zjwh.android_wh_physicalfitness.utils;

import com.geetest.core.GeeGuard;
import com.geetest.core.GeeGuardReceipt;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.utils.DeepKnowUtils$fetchReceipt$1", f = "DeepKnowUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class DeepKnowUtils$fetchReceipt$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ JSONObject $jsonObject;
    final /* synthetic */ Function2<String, Integer, Unit> $onCompletion;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DeepKnowUtils$fetchReceipt$1(JSONObject jSONObject, Function2<? super String, ? super Integer, Unit> function2, Continuation<? super DeepKnowUtils$fetchReceipt$1> continuation) {
        super(2, continuation);
        this.$jsonObject = jSONObject;
        this.$onCompletion = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new DeepKnowUtils$fetchReceipt$1(this.$jsonObject, this.$onCompletion, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        JSONObject jSONObject = this.$jsonObject;
        GeeGuardReceipt fetchReceipt = GeeGuard.fetchReceipt(MyApplication.INSTANCE.getMInstance().getApplicationContext(), jSONObject != null ? jSONObject.toString() : null);
        if (fetchReceipt != null) {
            this.$onCompletion.invoke(fetchReceipt.geeToken, Boxing.boxInt(200));
        } else {
            this.$onCompletion.invoke("", Boxing.boxInt(-999));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((DeepKnowUtils$fetchReceipt$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
