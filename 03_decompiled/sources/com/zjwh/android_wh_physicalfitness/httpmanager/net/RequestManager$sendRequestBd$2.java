package com.zjwh.android_wh_physicalfitness.httpmanager.net;

import androidx.exifinterface.media.ExifInterface;
import com.igexin.push.g.q;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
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

/* JADX INFO: Add missing generic type declarations: [T] */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, q.f, "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.httpmanager.net.RequestManager$sendRequestBd$2", f = "RequestManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class RequestManager$sendRequestBd$2<T> extends SuspendLambda implements Function2<HttpResult<? extends T>, Continuation<? super Unit>, Object> {
    final /* synthetic */ HttpCallback<T> $listener;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequestManager$sendRequestBd$2(HttpCallback<T> httpCallback, Continuation<? super RequestManager$sendRequestBd$2> continuation) {
        super(2, continuation);
        this.$listener = httpCallback;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        RequestManager$sendRequestBd$2 requestManager$sendRequestBd$2 = new RequestManager$sendRequestBd$2(this.$listener, continuation);
        requestManager$sendRequestBd$2.L$0 = obj;
        return requestManager$sendRequestBd$2;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull HttpResult<? extends T> httpResult, @Nullable Continuation<? super Unit> continuation) {
        return ((RequestManager$sendRequestBd$2) create(httpResult, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        HttpCallback<T> httpCallback;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        HttpResult httpResult = (HttpResult) this.L$0;
        if (httpResult instanceof HttpResult.Success) {
            HttpCallback<T> httpCallback2 = this.$listener;
            if (httpCallback2 != 0) {
                httpCallback2.onSuccess(((HttpResult.Success) httpResult).getResult());
            }
        } else if (httpResult instanceof HttpResult.Error) {
            HttpCallback<T> httpCallback3 = this.$listener;
            if (httpCallback3 != null) {
                HttpResult.Error error = (HttpResult.Error) httpResult;
                httpCallback3.onError(error.getErrorCode(), error.getException().getMessage(), error.getDate());
            }
        } else if ((httpResult instanceof HttpResult.Loading) && !((HttpResult.Loading) httpResult).isLoading() && (httpCallback = this.$listener) != null) {
            httpCallback.onFinished();
        }
        return Unit.INSTANCE;
    }
}
