package com.zjwh.android_wh_physicalfitness.mvi.me.viewmode;

import com.google.gson.Gson;
import com.zjwh.android_wh_physicalfitness.baiduFace.enetiy.FaceResultBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean;
import com.zjwh.android_wh_physicalfitness.net.CommonServer;
import com.zjwh.android_wh_physicalfitness.net.CommonServerManager;
import java.util.HashMap;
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
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/BasicBean;", "Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/FaceResultBean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.FaceViewModel$uploadFaceImage$1", f = "FaceViewModel.kt", i = {}, l = {198}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class FaceViewModel$uploadFaceImage$1 extends SuspendLambda implements Function1<Continuation<? super BasicBean<FaceResultBean>>, Object> {
    final /* synthetic */ String $imageBase64;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaceViewModel$uploadFaceImage$1(String str, Continuation<? super FaceViewModel$uploadFaceImage$1> continuation) {
        super(1, continuation);
        this.$imageBase64 = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
        return new FaceViewModel$uploadFaceImage$1(this.$imageBase64, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            HashMap hashMapOf = MapsKt.hashMapOf(TuplesKt.to("baseFile", this.$imageBase64), TuplesKt.to("uploadSource", Boxing.boxInt(2)));
            RequestBody.Companion companion = RequestBody.INSTANCE;
            String json = new Gson().toJson(hashMapOf);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            RequestBody create = companion.create(json, MediaType.INSTANCE.get("application/json;charset=utf-8"));
            CommonServer commonServer = CommonServerManager.INSTANCE.getCommonServer();
            this.label = 1;
            obj = commonServer.uploadFaceImage(create, this);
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
    public final Object invoke(@Nullable Continuation<? super BasicBean<FaceResultBean>> continuation) {
        return ((FaceViewModel$uploadFaceImage$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
