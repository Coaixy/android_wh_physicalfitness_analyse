package com.zjwh.android_wh_physicalfitness.httpmanager.net;

import androidx.exifinterface.media.ExifInterface;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Add missing generic type declarations: [T] */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00040\u0003H\u008a@"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.httpmanager.net.RequestManager$sendRequestBd$1", f = "RequestManager.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_INTERRUPT}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class RequestManager$sendRequestBd$1<T> extends SuspendLambda implements Function2<ProducerScope<? super HttpResult<? extends T>>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Continuation<? super BasicBean<T>>, Object> $requestServer;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RequestManager$sendRequestBd$1(Function1<? super Continuation<? super BasicBean<T>>, ? extends Object> function1, Continuation<? super RequestManager$sendRequestBd$1> continuation) {
        super(2, continuation);
        this.$requestServer = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        RequestManager$sendRequestBd$1 requestManager$sendRequestBd$1 = new RequestManager$sendRequestBd$1(this.$requestServer, continuation);
        requestManager$sendRequestBd$1.L$0 = obj;
        return requestManager$sendRequestBd$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        final Job launch$default;
        ConcurrentHashMap concurrentHashMap;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProducerScope producerScope = (ProducerScope) this.L$0;
            int hashCode = this.$requestServer.hashCode();
            launch$default = BuildersKt__Builders_commonKt.launch$default(producerScope, null, null, new RequestManager$sendRequestBd$1$job$1(producerScope, this.$requestServer, hashCode, null), 3, null);
            Integer boxInt = Boxing.boxInt(hashCode);
            concurrentHashMap = RequestManager.jobMap;
            concurrentHashMap.put(boxInt, launch$default);
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.httpmanager.net.RequestManager$sendRequestBd$1.1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    Job.DefaultImpls.cancel$default(Job.this, (CancellationException) null, 1, (Object) null);
                }
            };
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, function0, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull ProducerScope<? super HttpResult<? extends T>> producerScope, @Nullable Continuation<? super Unit> continuation) {
        return ((RequestManager$sendRequestBd$1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
