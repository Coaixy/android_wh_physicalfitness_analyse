package com.zjwh.android_wh_physicalfitness.net;

import com.huawei.hms.push.AttributionReporter;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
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

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0006\u0012\u0002\b\u00030\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/BasicBean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.net.DiscoveryApiManager$getSplashPv$1", f = "DiscoveryApiManager.kt", i = {}, l = {87}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class DiscoveryApiManager$getSplashPv$1 extends SuspendLambda implements Function1<Continuation<? super BasicBean<?>>, Object> {
    final /* synthetic */ UserInfo $userInfo;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryApiManager$getSplashPv$1(UserInfo userInfo, Continuation<? super DiscoveryApiManager$getSplashPv$1> continuation) {
        super(1, continuation);
        this.$userInfo = userInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
        return new DiscoveryApiManager$getSplashPv$1(this.$userInfo, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Pair pair = TuplesKt.to("deviceId", CacheDataUtils.getDeviceId());
            UserInfo userInfo = this.$userInfo;
            Pair pair2 = TuplesKt.to("uid", userInfo != null ? Boxing.boxInt(userInfo.getUid()) : "");
            UserInfo userInfo2 = this.$userInfo;
            Pair pair3 = TuplesKt.to("unid", userInfo2 != null ? Boxing.boxInt(userInfo2.getUnid()) : "");
            UserInfo userInfo3 = this.$userInfo;
            HashMap hashMapOf = MapsKt.hashMapOf(pair, pair2, pair3, TuplesKt.to(CommonConstant.KEY_GENDER, userInfo3 != null ? Boxing.boxInt(userInfo3.getSex()) : ""), TuplesKt.to(AttributionReporter.APP_VERSION, CacheDataUtils.getDeviceInfo().get(CacheDataUtils.DEVICE_KEY_VERSION_NAME)), TuplesKt.to("osType", Boxing.boxInt(0)));
            UserInfo userInfo4 = this.$userInfo;
            if (userInfo4 == null || userInfo4.isLogout()) {
                hashMapOf.put("caid", "");
            } else {
                UserInfo userInfo5 = this.$userInfo;
                hashMapOf.put("caid", userInfo5 != null ? Boxing.boxInt(userInfo5.getEnrollmentYear()) : "");
            }
            DiscoveryServer discoveryServer = CommonServerManager.INSTANCE.getDiscoveryServer();
            RequestBody covertRequestBody = AppExtendKt.covertRequestBody((Map<?, ?>) hashMapOf);
            this.label = 1;
            obj = discoveryServer.getSplashPv("https://datapoint.gxapp.iydsj.com/api/v76/startup/pv", covertRequestBody, this);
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
    public final Object invoke(@Nullable Continuation<? super BasicBean<?>> continuation) {
        return ((DiscoveryApiManager$getSplashPv$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
