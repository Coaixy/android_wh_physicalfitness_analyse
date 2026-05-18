package com.zjwh.android_wh_physicalfitness.net;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.zjwh.android_wh_physicalfitness.entity.ai.SportRecordPageParent;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/BasicBean;", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/SportRecordPageParent;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.net.CommonApiManager$getAiSportRecorderList$1", f = "CommonApiManager.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_MAX_AV_POS_GAP}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CommonApiManager$getAiSportRecorderList$1 extends SuspendLambda implements Function1<Continuation<? super BasicBean<SportRecordPageParent>>, Object> {
    final /* synthetic */ int $pageNum;
    final /* synthetic */ int $pageSize;
    final /* synthetic */ int $sportId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonApiManager$getAiSportRecorderList$1(int i, int i2, int i3, Continuation<? super CommonApiManager$getAiSportRecorderList$1> continuation) {
        super(1, continuation);
        this.$sportId = i;
        this.$pageSize = i2;
        this.$pageNum = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
        return new CommonApiManager$getAiSportRecorderList$1(this.$sportId, this.$pageSize, this.$pageNum, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CommonServer commonServer = CommonServerManager.INSTANCE.getCommonServer();
            int i2 = this.$sportId;
            int i3 = this.$pageSize;
            int i4 = this.$pageNum;
            this.label = 1;
            obj = commonServer.getAiSportRecorderList(i2, i3, i4, this);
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
    public final Object invoke(@Nullable Continuation<? super BasicBean<SportRecordPageParent>> continuation) {
        return ((CommonApiManager$getAiSportRecorderList$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
