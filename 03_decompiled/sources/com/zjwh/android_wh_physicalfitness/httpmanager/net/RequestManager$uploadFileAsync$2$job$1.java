package com.zjwh.android_wh_physicalfitness.httpmanager.net;

import androidx.exifinterface.media.ExifInterface;
import com.zjwh.android_wh_physicalfitness.httpmanager.CommonLiveBus;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
import java.io.File;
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
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.httpmanager.net.RequestManager$uploadFileAsync$2$job$1", f = "RequestManager.kt", i = {}, l = {318}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class RequestManager$uploadFileAsync$2$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ProducerScope<HttpResult<? extends T>> $$this$callbackFlow;
    final /* synthetic */ File $file;
    final /* synthetic */ Function2<MultipartBody.Part, Continuation<? super BasicBean<T>>, Object> $requestServer;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RequestManager$uploadFileAsync$2$job$1(File file, Function2<? super MultipartBody.Part, ? super Continuation<? super BasicBean<T>>, ? extends Object> function2, ProducerScope<? super HttpResult<? extends T>> producerScope, Continuation<? super RequestManager$uploadFileAsync$2$job$1> continuation) {
        super(2, continuation);
        this.$file = file;
        this.$requestServer = function2;
        this.$$this$callbackFlow = producerScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RequestManager$uploadFileAsync$2$job$1(this.$file, this.$requestServer, this.$$this$callbackFlow, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        SendChannel sendChannel;
        HttpResult.Loading loading;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MultipartBody.Part createFormData = MultipartBody.Part.INSTANCE.createFormData("file", this.$file.getName(), RequestBody.INSTANCE.create(MediaType.INSTANCE.parse("multipart/form-data"), this.$file));
                    Function2<MultipartBody.Part, Continuation<? super BasicBean<T>>, Object> function2 = this.$requestServer;
                    this.label = 1;
                    obj = function2.invoke(createFormData, this);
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
                if (errorCode == 10000) {
                    this.$$this$callbackFlow.mo14trySendJP2dKIU(new HttpResult.Success(basicBean.getData(), basicBean));
                } else if (errorCode != 10006) {
                    this.$$this$callbackFlow.mo14trySendJP2dKIU(new HttpResult.Error(new Exception(basicBean.getErrorMsg()), basicBean.getErrorMsg(), basicBean.getErrorCode()));
                } else {
                    CommonLiveBus.INSTANCE.getShowPhoneTip().postValue(Boxing.boxBoolean(true));
                    this.$$this$callbackFlow.mo14trySendJP2dKIU(new HttpResult.Success(basicBean.getData(), basicBean));
                }
                sendChannel = this.$$this$callbackFlow;
                loading = new HttpResult.Loading(false);
            } catch (ApiException e) {
                e.getError().toString();
                this.$$this$callbackFlow.mo14trySendJP2dKIU(new HttpResult.Error(new Exception(e.getError().getErrorMsg()), e.getError().getErrorMsg(), e.getError().getErrorCode()));
                sendChannel = this.$$this$callbackFlow;
                loading = new HttpResult.Loading(false);
            }
            sendChannel.mo14trySendJP2dKIU(loading);
            SendChannel.DefaultImpls.close$default(this.$$this$callbackFlow, null, 1, null);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            this.$$this$callbackFlow.mo14trySendJP2dKIU(new HttpResult.Loading(false));
            SendChannel.DefaultImpls.close$default(this.$$this$callbackFlow, null, 1, null);
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((RequestManager$uploadFileAsync$2$job$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
