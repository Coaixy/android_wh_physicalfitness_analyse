package com.zjwh.android_wh_physicalfitness.mvi.me.viewmode;

import com.igexin.push.g.q;
import com.zjwh.android_wh_physicalfitness.baiduFace.enetiy.BaiDuToken;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@"}, d2 = {"<anonymous>", "", q.f, "Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/BaiDuToken;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.FaceViewModel$getToken$2", f = "FaceViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class FaceViewModel$getToken$2 extends SuspendLambda implements Function2<BaiDuToken, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ FaceViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaceViewModel$getToken$2(FaceViewModel faceViewModel, Continuation<? super FaceViewModel$getToken$2> continuation) {
        super(2, continuation);
        this.this$0 = faceViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        FaceViewModel$getToken$2 faceViewModel$getToken$2 = new FaceViewModel$getToken$2(this.this$0, continuation);
        faceViewModel$getToken$2.L$0 = obj;
        return faceViewModel$getToken$2;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@Nullable BaiDuToken baiDuToken, @Nullable Continuation<? super Unit> continuation) {
        return ((FaceViewModel$getToken$2) create(baiDuToken, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        BaiDuToken baiDuToken = (BaiDuToken) this.L$0;
        this.this$0.setBaiDuToken(baiDuToken != null ? baiDuToken.getAccess_token() : null);
        AppExtendKt.log("查看百度token " + (baiDuToken != null ? baiDuToken.getAccess_token() : null));
        return Unit.INSTANCE;
    }
}
