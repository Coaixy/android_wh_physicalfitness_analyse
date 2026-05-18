package com.zjwh.android_wh_physicalfitness.mvi.me.viewmode;

import com.igexin.push.g.q;
import com.zjwh.android_wh_physicalfitness.baiduFace.enetiy.FaceResultBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u008a@"}, d2 = {"<anonymous>", "", q.f, "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult;", "Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/FaceResultBean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.FaceViewModel$uploadFaceImage$2", f = "FaceViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class FaceViewModel$uploadFaceImage$2 extends SuspendLambda implements Function2<HttpResult<? extends FaceResultBean>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $onSuccess;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ FaceViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaceViewModel$uploadFaceImage$2(FaceViewModel faceViewModel, Function0<Unit> function0, Continuation<? super FaceViewModel$uploadFaceImage$2> continuation) {
        super(2, continuation);
        this.this$0 = faceViewModel;
        this.$onSuccess = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        FaceViewModel$uploadFaceImage$2 faceViewModel$uploadFaceImage$2 = new FaceViewModel$uploadFaceImage$2(this.this$0, this.$onSuccess, continuation);
        faceViewModel$uploadFaceImage$2.L$0 = obj;
        return faceViewModel$uploadFaceImage$2;
    }

    @Nullable
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull HttpResult<FaceResultBean> httpResult, @Nullable Continuation<? super Unit> continuation) {
        return ((FaceViewModel$uploadFaceImage$2) create(httpResult, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        HttpResult httpResult = (HttpResult) this.L$0;
        if (httpResult instanceof HttpResult.Success) {
            this.this$0.getFaceState().setValue(Boxing.boxInt(4));
            this.$onSuccess.invoke();
        } else if (httpResult instanceof HttpResult.Error) {
            this.this$0.getFaceState().setValue(Boxing.boxInt(3));
            this.$onSuccess.invoke();
        } else {
            boolean z = httpResult instanceof HttpResult.Loading;
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(HttpResult<? extends FaceResultBean> httpResult, Continuation<? super Unit> continuation) {
        return invoke2((HttpResult<FaceResultBean>) httpResult, continuation);
    }
}
