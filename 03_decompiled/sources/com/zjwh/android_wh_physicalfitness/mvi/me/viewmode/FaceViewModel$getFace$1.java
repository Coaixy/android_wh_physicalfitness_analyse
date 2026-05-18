package com.zjwh.android_wh_physicalfitness.mvi.me.viewmode;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.zjwh.android_wh_physicalfitness.baiduFace.BaiDuHttpUtil;
import com.zjwh.android_wh_physicalfitness.baiduFace.enetiy.BodyDetect;
import com.zjwh.android_wh_physicalfitness.baiduFace.enetiy.FaceEntity;
import com.zjwh.android_wh_physicalfitness.net.CommonServerManager;
import com.zjwh.android_wh_physicalfitness.net.DiscoveryServer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/FaceEntity;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.FaceViewModel$getFace$1", f = "FaceViewModel.kt", i = {0}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_DROP_FRAME, 97}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class FaceViewModel$getFace$1 extends SuspendLambda implements Function2<FlowCollector<? super FaceEntity>, Continuation<? super Unit>, Object> {
    final /* synthetic */ BodyDetect $baiduBody;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ FaceViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaceViewModel$getFace$1(FaceViewModel faceViewModel, BodyDetect bodyDetect, Continuation<? super FaceViewModel$getFace$1> continuation) {
        super(2, continuation);
        this.this$0 = faceViewModel;
        this.$baiduBody = bodyDetect;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        FaceViewModel$getFace$1 faceViewModel$getFace$1 = new FaceViewModel$getFace$1(this.this$0, this.$baiduBody, continuation);
        faceViewModel$getFace$1.L$0 = obj;
        return faceViewModel$getFace$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        FlowCollector flowCollector;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            flowCollector = (FlowCollector) this.L$0;
            DiscoveryServer discoveryServer = CommonServerManager.INSTANCE.getDiscoveryServer();
            String str = BaiDuHttpUtil.BAI_DU_FACE_URL + this.this$0.getBaiDuToken();
            BodyDetect bodyDetect = this.$baiduBody;
            this.L$0 = flowCollector;
            this.label = 1;
            obj = discoveryServer.getDetect(str, bodyDetect, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            flowCollector = (FlowCollector) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        this.L$0 = null;
        this.label = 2;
        if (flowCollector.emit((FaceEntity) obj, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull FlowCollector<? super FaceEntity> flowCollector, @Nullable Continuation<? super Unit> continuation) {
        return ((FaceViewModel$getFace$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
