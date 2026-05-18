package com.zjwh.android_wh_physicalfitness.net;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.zjwh.android_wh_physicalfitness.entity.GetDrawChanceBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/BasicBean;", "Lcom/zjwh/android_wh_physicalfitness/entity/GetDrawChanceBean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.net.CommonApiManager$getSaveSportRecord$2", f = "CommonApiManager.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_PARAM_SEND_OUTLET_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_TIMESCALE_ENABLE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CommonApiManager$getSaveSportRecord$2 extends SuspendLambda implements Function1<Continuation<? super BasicBean<GetDrawChanceBean>>, Object> {
    final /* synthetic */ RequestBody $params;
    final /* synthetic */ int $sportType;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonApiManager$getSaveSportRecord$2(int i, RequestBody requestBody, Continuation<? super CommonApiManager$getSaveSportRecord$2> continuation) {
        super(1, continuation);
        this.$sportType = i;
        this.$params = requestBody;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
        return new CommonApiManager$getSaveSportRecord$2(this.$sportType, this.$params, continuation);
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
        if (this.$sportType == 5) {
            CommonServer commonServer = CommonServerManager.INSTANCE.getCommonServer();
            RequestBody requestBody = this.$params;
            this.label = 1;
            obj = commonServer.getSaveRecord(requestBody, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            return (BasicBean) obj;
        }
        CommonServer commonServer2 = CommonServerManager.INSTANCE.getCommonServer();
        RequestBody requestBody2 = this.$params;
        this.label = 2;
        obj = commonServer2.getSaveSportRecord(requestBody2, this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        return (BasicBean) obj;
    }

    @Override // kotlin.jvm.functions.Function1
    @Nullable
    public final Object invoke(@Nullable Continuation<? super BasicBean<GetDrawChanceBean>> continuation) {
        return ((CommonApiManager$getSaveSportRecord$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
