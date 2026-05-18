package com.zjwh.android_wh_physicalfitness.httpmanager.net;

import androidx.exifinterface.media.ExifInterface;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.zjwh.android_wh_physicalfitness.httpmanager.CommonLiveBus;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Add missing generic type declarations: [T] */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult;", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.httpmanager.net.RequestManager$sendRequestSync$1", f = "RequestManager.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SWITCH_CACHE_TIME}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class RequestManager$sendRequestSync$1<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super HttpResult<? extends T>>, Object> {
    final /* synthetic */ Function1<Continuation<? super BasicBean<T>>, Object> $requestServer;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RequestManager$sendRequestSync$1(Function1<? super Continuation<? super BasicBean<T>>, ? extends Object> function1, Continuation<? super RequestManager$sendRequestSync$1> continuation) {
        super(2, continuation);
        this.$requestServer = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RequestManager$sendRequestSync$1(this.$requestServer, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                RequestManager$sendRequestSync$1$data$1 requestManager$sendRequestSync$1$data$1 = new RequestManager$sendRequestSync$1$data$1(this.$requestServer, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, requestManager$sendRequestSync$1$data$1, this);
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
                return new HttpResult.Success(basicBean.getData(), basicBean);
            }
            if (errorCode != 10006) {
                return new HttpResult.Error(new Exception(basicBean.getErrorMsg()), basicBean.getErrorMsg(), basicBean.getErrorCode());
            }
            CommonLiveBus.INSTANCE.getShowPhoneTip().postValue(Boxing.boxBoolean(true));
            return new HttpResult.Success(basicBean.getData(), basicBean);
        } catch (ApiException e) {
            return new HttpResult.Error(new Exception(e.getError().getErrorMsg()), e.getError().getErrorMsg(), e.getError().getErrorCode());
        }
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super HttpResult<? extends T>> continuation) {
        return ((RequestManager$sendRequestSync$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
