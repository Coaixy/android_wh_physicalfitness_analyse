package com.zjwh.android_wh_physicalfitness.mvi.run.mode;

import com.igexin.push.g.q;
import com.zjwh.android_wh_physicalfitness.entity.MachineDetailEntity;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u008a@"}, d2 = {"<anonymous>", "", q.f, "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult;", "Lcom/zjwh/android_wh_physicalfitness/entity/MachineDetailEntity;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiMachineViewModel$loadMachineDetail2$2", f = "AiMachineViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AiMachineViewModel$loadMachineDetail2$2 extends SuspendLambda implements Function2<HttpResult<? extends MachineDetailEntity>, Continuation<? super Unit>, Object> {
    final /* synthetic */ HttpCallback<MachineDetailEntity> $listener;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiMachineViewModel$loadMachineDetail2$2(HttpCallback<MachineDetailEntity> httpCallback, Continuation<? super AiMachineViewModel$loadMachineDetail2$2> continuation) {
        super(2, continuation);
        this.$listener = httpCallback;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        AiMachineViewModel$loadMachineDetail2$2 aiMachineViewModel$loadMachineDetail2$2 = new AiMachineViewModel$loadMachineDetail2$2(this.$listener, continuation);
        aiMachineViewModel$loadMachineDetail2$2.L$0 = obj;
        return aiMachineViewModel$loadMachineDetail2$2;
    }

    @Nullable
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull HttpResult<MachineDetailEntity> httpResult, @Nullable Continuation<? super Unit> continuation) {
        return ((AiMachineViewModel$loadMachineDetail2$2) create(httpResult, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        HttpCallback<MachineDetailEntity> httpCallback;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        HttpResult httpResult = (HttpResult) this.L$0;
        if (httpResult instanceof HttpResult.Success) {
            HttpCallback<MachineDetailEntity> httpCallback2 = this.$listener;
            if (httpCallback2 != 0) {
                httpCallback2.onSuccess(((HttpResult.Success) httpResult).getResult());
            }
        } else if (httpResult instanceof HttpResult.Error) {
            HttpCallback<MachineDetailEntity> httpCallback3 = this.$listener;
            if (httpCallback3 != null) {
                HttpResult.Error error = (HttpResult.Error) httpResult;
                httpCallback3.onError(error.getErrorCode(), error.getException().getMessage(), error.getDate());
            }
        } else if ((httpResult instanceof HttpResult.Loading) && !((HttpResult.Loading) httpResult).isLoading() && (httpCallback = this.$listener) != null) {
            httpCallback.onFinished();
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(HttpResult<? extends MachineDetailEntity> httpResult, Continuation<? super Unit> continuation) {
        return invoke2((HttpResult<MachineDetailEntity>) httpResult, continuation);
    }
}
