package com.zjwh.android_wh_physicalfitness.mvi.me.viewmode;

import com.zjwh.android_wh_physicalfitness.baiduFace.BaiDuHttpUtil;
import com.zjwh.android_wh_physicalfitness.baiduFace.enetiy.BaiDuToken;
import com.zjwh.android_wh_physicalfitness.net.CommonServerManager;
import com.zjwh.android_wh_physicalfitness.net.DiscoveryServer;
import java.util.HashMap;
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

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/BaiDuToken;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.FaceViewModel$getToken$1", f = "FaceViewModel.kt", i = {}, l = {57, 56}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class FaceViewModel$getToken$1 extends SuspendLambda implements Function2<FlowCollector<? super BaiDuToken>, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;

    public FaceViewModel$getToken$1(Continuation<? super FaceViewModel$getToken$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        FaceViewModel$getToken$1 faceViewModel$getToken$1 = new FaceViewModel$getToken$1(continuation);
        faceViewModel$getToken$1.L$0 = obj;
        return faceViewModel$getToken$1;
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
            HashMap<String, String> token = BaiDuHttpUtil.INSTANCE.getToken("7aO67qYEKqhHIrHRbqLvcFVi", "FexWTfbGyjqUFeIRwc9fnjto3CSyAN0m");
            this.L$0 = flowCollector;
            this.label = 1;
            obj = discoveryServer.getToken("https://aip.baidubce.com/oauth/2.0/token", token, this);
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
        if (flowCollector.emit(obj, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull FlowCollector<? super BaiDuToken> flowCollector, @Nullable Continuation<? super Unit> continuation) {
        return ((FaceViewModel$getToken$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
