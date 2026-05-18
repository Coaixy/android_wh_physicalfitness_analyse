package com.zjwh.android_wh_physicalfitness.utils.geetst;

import com.igexin.push.g.q;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u008a@"}, d2 = {"<anonymous>", "", q.f, "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.utils.geetst.Gt4ApiHelper$requestGt4SecondVerify$2", f = "Gt4ApiHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class Gt4ApiHelper$requestGt4SecondVerify$2 extends SuspendLambda implements Function2<HttpResult<? extends String>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<String, Unit> $onSuccessListener;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Gt4ApiHelper$requestGt4SecondVerify$2(Function1<? super String, Unit> function1, Continuation<? super Gt4ApiHelper$requestGt4SecondVerify$2> continuation) {
        super(2, continuation);
        this.$onSuccessListener = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        Gt4ApiHelper$requestGt4SecondVerify$2 gt4ApiHelper$requestGt4SecondVerify$2 = new Gt4ApiHelper$requestGt4SecondVerify$2(this.$onSuccessListener, continuation);
        gt4ApiHelper$requestGt4SecondVerify$2.L$0 = obj;
        return gt4ApiHelper$requestGt4SecondVerify$2;
    }

    @Nullable
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull HttpResult<String> httpResult, @Nullable Continuation<? super Unit> continuation) {
        return ((Gt4ApiHelper$requestGt4SecondVerify$2) create(httpResult, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        HttpResult httpResult = (HttpResult) this.L$0;
        if (httpResult instanceof HttpResult.Success) {
            String str = (String) ((HttpResult.Success) httpResult).getResult();
            if (str != null) {
                this.$onSuccessListener.invoke(str);
            }
        } else if (httpResult instanceof HttpResult.Error) {
            this.$onSuccessListener.invoke(null);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(HttpResult<? extends String> httpResult, Continuation<? super Unit> continuation) {
        return invoke2((HttpResult<String>) httpResult, continuation);
    }
}
