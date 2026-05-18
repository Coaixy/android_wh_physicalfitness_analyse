package com.zjwh.android_wh_physicalfitness.net;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.igexin.oppo.BuildConfig;
import com.zjwh.android_wh_physicalfitness.entity.RandomConfigBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/BasicBean;", "Lcom/zjwh/android_wh_physicalfitness/entity/RandomConfigBean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.net.CommonApiManager$getRunPolicy$1", f = "CommonApiManager.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_DROP_AUDIO_COST_TIME, BuildConfig.VERSION_CODE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CommonApiManager$getRunPolicy$1 extends SuspendLambda implements Function1<Continuation<? super BasicBean<RandomConfigBean>>, Object> {
    final /* synthetic */ String $jsonObject;
    final /* synthetic */ int $runMode;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonApiManager$getRunPolicy$1(int i, String str, Continuation<? super CommonApiManager$getRunPolicy$1> continuation) {
        super(1, continuation);
        this.$runMode = i;
        this.$jsonObject = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
        return new CommonApiManager$getRunPolicy$1(this.$runMode, this.$jsonObject, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return (BasicBean) obj;
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return (BasicBean) obj;
        }
        ResultKt.throwOnFailure(obj);
        if (this.$runMode == 5) {
            CommonServer commonServer = CommonServerManager.INSTANCE.getCommonServer();
            RequestBody create = RequestBody.INSTANCE.create(this.$jsonObject, MediaType.INSTANCE.get("application/json;charset=utf-8"));
            this.label = 1;
            obj = commonServer.getIndoorRunPolicy(create, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            return (BasicBean) obj;
        }
        CommonServer commonServer2 = CommonServerManager.INSTANCE.getCommonServer();
        RequestBody create2 = RequestBody.INSTANCE.create(this.$jsonObject, MediaType.INSTANCE.get("application/json;charset=utf-8"));
        this.label = 2;
        obj = commonServer2.getRunPolicy(create2, this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        return (BasicBean) obj;
    }

    @Override // kotlin.jvm.functions.Function1
    @Nullable
    public final Object invoke(@Nullable Continuation<? super BasicBean<RandomConfigBean>> continuation) {
        return ((CommonApiManager$getRunPolicy$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
