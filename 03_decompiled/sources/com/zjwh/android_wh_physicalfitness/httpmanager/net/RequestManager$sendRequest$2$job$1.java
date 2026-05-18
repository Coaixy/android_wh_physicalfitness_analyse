package com.zjwh.android_wh_physicalfitness.httpmanager.net;

import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.google.gson.JsonSyntaxException;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.smtt.sdk.TbsListener;
import com.zjwh.android_wh_physicalfitness.httpmanager.CommonLiveBus;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.httpmanager.net.RequestManager$sendRequest$2$job$1", f = "RequestManager.kt", i = {}, l = {TbsListener.ErrorCode.DOWNLOAD_RETRYTIMES302_EXCEED}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class RequestManager$sendRequest$2$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ProducerScope<HttpResult<? extends T>> $$this$callbackFlow;
    final /* synthetic */ int $errorCode;
    final /* synthetic */ int $requestId;
    final /* synthetic */ Function1<Continuation<? super BasicBean<T>>, Object> $requestServer;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RequestManager$sendRequest$2$job$1(ProducerScope<? super HttpResult<? extends T>> producerScope, Function1<? super Continuation<? super BasicBean<T>>, ? extends Object> function1, int i, int i2, Continuation<? super RequestManager$sendRequest$2$job$1> continuation) {
        super(2, continuation);
        this.$$this$callbackFlow = producerScope;
        this.$requestServer = function1;
        this.$errorCode = i;
        this.$requestId = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RequestManager$sendRequest$2$job$1(this.$$this$callbackFlow, this.$requestServer, this.$errorCode, this.$requestId, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        SendChannel sendChannel;
        HttpResult.Loading loading;
        ConcurrentHashMap concurrentHashMap;
        ConcurrentHashMap concurrentHashMap2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.$$this$callbackFlow.mo14trySendJP2dKIU(new HttpResult.Loading(true));
                    Function1<Continuation<? super BasicBean<T>>, Object> function1 = this.$requestServer;
                    this.label = 1;
                    obj = function1.invoke(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                BasicBean basicBean = (BasicBean) obj;
                int errorCode = basicBean.getErrorCode();
                if (errorCode == this.$errorCode) {
                    this.$$this$callbackFlow.mo14trySendJP2dKIU(new HttpResult.Success(basicBean.getData(), basicBean));
                } else if (errorCode == 10006) {
                    CommonLiveBus.INSTANCE.getShowPhoneTip().postValue(Boxing.boxBoolean(true));
                    this.$$this$callbackFlow.mo14trySendJP2dKIU(new HttpResult.Success(basicBean.getData(), basicBean));
                } else if (errorCode == 11019) {
                    this.$$this$callbackFlow.mo14trySendJP2dKIU(new HttpResult.Success(basicBean.getData(), basicBean));
                } else {
                    this.$$this$callbackFlow.mo14trySendJP2dKIU(new HttpResult.Error(new Exception(basicBean.getErrorMsg()), basicBean.getErrorMsg(), basicBean.getErrorCode()));
                }
                sendChannel = this.$$this$callbackFlow;
                loading = new HttpResult.Loading(false);
            } catch (JsonSyntaxException e) {
                e.printStackTrace();
                Log.e("日志", this.$requestServer.toString());
                this.$$this$callbackFlow.mo14trySendJP2dKIU(new HttpResult.Error(new Exception("json解析失败"), "json解析失败", QbSdk.EXTENSION_INIT_FAILURE));
                sendChannel = this.$$this$callbackFlow;
                loading = new HttpResult.Loading(false);
            } catch (ApiException e2) {
                e2.getError().toString();
                this.$$this$callbackFlow.mo14trySendJP2dKIU(new HttpResult.Error(new Exception(e2.getError().getErrorMsg()), e2.getError().getErrorMsg(), e2.getError().getErrorCode()));
                sendChannel = this.$$this$callbackFlow;
                loading = new HttpResult.Loading(false);
            }
            sendChannel.mo14trySendJP2dKIU(loading);
            SendChannel.DefaultImpls.close$default(this.$$this$callbackFlow, null, 1, null);
            concurrentHashMap2 = RequestManager.jobMap;
            concurrentHashMap2.remove(Boxing.boxInt(this.$requestId));
            return Unit.INSTANCE;
        } catch (Throwable th) {
            this.$$this$callbackFlow.mo14trySendJP2dKIU(new HttpResult.Loading(false));
            SendChannel.DefaultImpls.close$default(this.$$this$callbackFlow, null, 1, null);
            concurrentHashMap = RequestManager.jobMap;
            concurrentHashMap.remove(Boxing.boxInt(this.$requestId));
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((RequestManager$sendRequest$2$job$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
