package com.zjwh.android_wh_physicalfitness.net;

import com.google.gson.Gson;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean;
import com.zjwh.android_wh_physicalfitness.statistics.ADTrackingModel;
import com.zjwh.android_wh_physicalfitness.utils.GsonUtil;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/BasicBean;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.net.DiscoveryApiManager$pvDataAd$1", f = "DiscoveryApiManager.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class DiscoveryApiManager$pvDataAd$1 extends SuspendLambda implements Function1<Continuation<? super BasicBean<String>>, Object> {
    final /* synthetic */ ADTrackingModel $uploadList;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryApiManager$pvDataAd$1(ADTrackingModel aDTrackingModel, Continuation<? super DiscoveryApiManager$pvDataAd$1> continuation) {
        super(1, continuation);
        this.$uploadList = aDTrackingModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
        return new DiscoveryApiManager$pvDataAd$1(this.$uploadList, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ADTrackingModel copy;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        Gson serializeNullsInstance = GsonUtil.getSerializeNullsInstance();
        copy = r4.copy((r32 & 1) != 0 ? r4.type : 0, (r32 & 2) != 0 ? r4.adPosition : null, (r32 & 4) != 0 ? r4.hasAd : 0, (r32 & 8) != 0 ? r4.createdTime : 0L, (r32 & 16) != 0 ? r4.startType : 0, (r32 & 32) != 0 ? r4.adId : null, (r32 & 64) != 0 ? r4.barrierState : null, (r32 & 128) != 0 ? r4.unid : UserManager.getInstance().getUnId(), (r32 & 256) != 0 ? r4.platformType : 0, (r32 & 512) != 0 ? r4.strategyId : 0L, (r32 & 1024) != 0 ? r4.crowdId : 0L, (r32 & 2048) != 0 ? this.$uploadList.matchSourceType : 0);
        String json = serializeNullsInstance.toJson(copy);
        DiscoveryServer discoveryServer = CommonServerManager.INSTANCE.getDiscoveryServer();
        RequestBody.Companion companion = RequestBody.INSTANCE;
        Intrinsics.checkNotNull(json);
        RequestBody create = companion.create(json, MediaType.INSTANCE.get("application/json;charset=utf-8"));
        this.label = 1;
        Object pvDataAd = discoveryServer.pvDataAd("https://datapoint.gxapp.iydsj.com/api/v70260/datacollection/ad/pv", create, this);
        return pvDataAd == coroutine_suspended ? coroutine_suspended : pvDataAd;
    }

    @Override // kotlin.jvm.functions.Function1
    @Nullable
    public final Object invoke(@Nullable Continuation<? super BasicBean<String>> continuation) {
        return ((DiscoveryApiManager$pvDataAd$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
