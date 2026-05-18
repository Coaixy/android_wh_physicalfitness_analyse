package com.zjwh.android_wh_physicalfitness.net;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.zjwh.android_wh_physicalfitness.entity.ai.SportUploadRecordEntity;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/BasicBean;", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/SportUploadRecordEntity;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.net.CommonApiManager$upLoadAiSportData$1", f = "CommonApiManager.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODE_SEI_ONCE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CommonApiManager$upLoadAiSportData$1 extends SuspendLambda implements Function1<Continuation<? super BasicBean<SportUploadRecordEntity>>, Object> {
    final /* synthetic */ String $consume;
    final /* synthetic */ String $score;
    final /* synthetic */ long $scoreDate;
    final /* synthetic */ String $speed;
    final /* synthetic */ int $sportId;
    final /* synthetic */ int $taskId;
    final /* synthetic */ long $timeConsume;
    final /* synthetic */ int $type;
    final /* synthetic */ String $uuid;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonApiManager$upLoadAiSportData$1(int i, int i2, String str, long j, String str2, String str3, long j2, String str4, int i3, Continuation<? super CommonApiManager$upLoadAiSportData$1> continuation) {
        super(1, continuation);
        this.$sportId = i;
        this.$type = i2;
        this.$score = str;
        this.$timeConsume = j;
        this.$speed = str2;
        this.$consume = str3;
        this.$scoreDate = j2;
        this.$uuid = str4;
        this.$taskId = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
        return new CommonApiManager$upLoadAiSportData$1(this.$sportId, this.$type, this.$score, this.$timeConsume, this.$speed, this.$consume, this.$scoreDate, this.$uuid, this.$taskId, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            HashMap hashMapOf = MapsKt.hashMapOf(TuplesKt.to("sportId", Boxing.boxInt(this.$sportId)), TuplesKt.to("type", Boxing.boxInt(this.$type)), TuplesKt.to("score", this.$score), TuplesKt.to("timeConsume", Boxing.boxLong(this.$timeConsume)), TuplesKt.to("speed", this.$speed), TuplesKt.to("consume", this.$consume), TuplesKt.to("scoreDate", Boxing.boxLong(this.$scoreDate)), TuplesKt.to(Constant.MAP_KEY_UUID, this.$uuid), TuplesKt.to("taskId", Boxing.boxInt(this.$taskId)));
            CommonServer commonServer = CommonServerManager.INSTANCE.getCommonServer();
            RequestBody covertRequestBody = AppExtendKt.covertRequestBody((Map<?, ?>) hashMapOf);
            this.label = 1;
            obj = commonServer.upLoadAiSportData(covertRequestBody, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }

    @Override // kotlin.jvm.functions.Function1
    @Nullable
    public final Object invoke(@Nullable Continuation<? super BasicBean<SportUploadRecordEntity>> continuation) {
        return ((CommonApiManager$upLoadAiSportData$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
