package com.zjwh.android_wh_physicalfitness.net;

import com.huawei.hms.ads.jsb.constant.Constant;
import com.huawei.openalliance.ad.constant.ai;
import com.zjwh.android_wh_physicalfitness.entity.response.PointAndPrize;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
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
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/BasicBean;", "Lcom/zjwh/android_wh_physicalfitness/entity/response/PointAndPrize;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.net.CommonApiManager$requestFivePoint$1", f = "CommonApiManager.kt", i = {}, l = {405, 414, ai.p}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CommonApiManager$requestFivePoint$1 extends SuspendLambda implements Function1<Continuation<? super BasicBean<PointAndPrize>>, Object> {
    final /* synthetic */ double $latitude;
    final /* synthetic */ double $longitude;
    final /* synthetic */ int $mDistance;
    final /* synthetic */ int $runAreaId;
    final /* synthetic */ String $runec;
    final /* synthetic */ int $type;
    final /* synthetic */ int $unid;
    final /* synthetic */ String $url;
    final /* synthetic */ String $uuid;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonApiManager$requestFivePoint$1(double d, double d2, int i, String str, String str2, int i2, String str3, int i3, int i4, Continuation<? super CommonApiManager$requestFivePoint$1> continuation) {
        super(1, continuation);
        this.$longitude = d;
        this.$latitude = d2;
        this.$unid = i;
        this.$uuid = str;
        this.$runec = str2;
        this.$runAreaId = i2;
        this.$url = str3;
        this.$type = i3;
        this.$mDistance = i4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
        return new CommonApiManager$requestFivePoint$1(this.$longitude, this.$latitude, this.$unid, this.$uuid, this.$runec, this.$runAreaId, this.$url, this.$type, this.$mDistance, continuation);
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
            if (i == 2) {
                ResultKt.throwOnFailure(obj);
                return (BasicBean) obj;
            }
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return (BasicBean) obj;
        }
        ResultKt.throwOnFailure(obj);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("longitude", this.$longitude);
        jSONObject.put("latitude", this.$latitude);
        jSONObject.put("selectedUnid", this.$unid);
        jSONObject.put(Constant.MAP_KEY_UUID, this.$uuid);
        jSONObject.put("runec", this.$runec);
        jSONObject.put("runAreaId", this.$runAreaId);
        jSONObject.put("sign", Utils.atlasSign(this.$url));
        int i2 = this.$type;
        if (i2 == 1) {
            CommonServer commonServer = CommonServerManager.INSTANCE.getCommonServer();
            int i3 = this.$mDistance;
            RequestBody.Companion companion = RequestBody.INSTANCE;
            String jSONObject2 = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
            RequestBody create = companion.create(jSONObject2, MediaType.INSTANCE.get("application/json;charset=utf-8"));
            this.label = 1;
            obj = commonServer.requestFivePoint(1, i3, create, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            return (BasicBean) obj;
        }
        if (i2 != 2) {
            CommonServer commonServer2 = CommonServerManager.INSTANCE.getCommonServer();
            RequestBody.Companion companion2 = RequestBody.INSTANCE;
            String jSONObject3 = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(jSONObject3, "toString(...)");
            RequestBody create2 = companion2.create(jSONObject3, MediaType.INSTANCE.get("application/json;charset=utf-8"));
            this.label = 3;
            obj = commonServer2.getFileEndPoint(create2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            return (BasicBean) obj;
        }
        CommonServer commonServer3 = CommonServerManager.INSTANCE.getCommonServer();
        int i4 = this.$mDistance;
        RequestBody.Companion companion3 = RequestBody.INSTANCE;
        String jSONObject4 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject4, "toString(...)");
        RequestBody create3 = companion3.create(jSONObject4, MediaType.INSTANCE.get("application/json;charset=utf-8"));
        this.label = 2;
        obj = commonServer3.requestFivePoint(1, i4, create3, this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        return (BasicBean) obj;
    }

    @Override // kotlin.jvm.functions.Function1
    @Nullable
    public final Object invoke(@Nullable Continuation<? super BasicBean<PointAndPrize>> continuation) {
        return ((CommonApiManager$requestFivePoint$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
