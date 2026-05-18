package com.zjwh.android_wh_physicalfitness.net;

import com.huawei.hms.support.feature.result.CommonConstant;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.zjwh.android_wh_physicalfitness.config.Constant;
import com.zjwh.android_wh_physicalfitness.entity.PidAndTidEntity;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import com.zjwh.android_wh_physicalfitness.utils.DeviceInfo;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/BasicBean;", "Lcom/zjwh/android_wh_physicalfitness/entity/PidAndTidEntity;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.net.SystemApiManager$getPidAndTid$1", f = "SystemApiManager.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SystemApiManager$getPidAndTid$1 extends SuspendLambda implements Function1<Continuation<? super BasicBean<PidAndTidEntity>>, Object> {
    int label;

    public SystemApiManager$getPidAndTid$1(Continuation<? super SystemApiManager$getPidAndTid$1> continuation) {
        super(1, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
        return new SystemApiManager$getPidAndTid$1(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        List listOf;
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
        HashMap hashMapOf = MapsKt.hashMapOf(TuplesKt.to("interfaceVersion", "1.0"), TuplesKt.to("traceId", UUID.randomUUID().toString()), TuplesKt.to("secKey", "yd%*#sj741xy"), TuplesKt.to("timestamp", DateUtil.INSTANCE.getYYYYMMDDHHMMSSSSS().format(Boxing.boxLong(System.currentTimeMillis()))), TuplesKt.to("project", "ydsjxy"));
        String obj2 = hashMapOf.toString();
        Intrinsics.checkNotNullExpressionValue(obj2, "toString(...)");
        AppExtendKt.log(obj2);
        Collection values = MapsKt.toSortedMap(hashMapOf).values();
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
        String joinToString$default = CollectionsKt.joinToString$default(values, "", null, null, 0, null, null, 62, null);
        AppExtendKt.log(joinToString$default);
        try {
            String deviceName = DeviceInfo.getDeviceName();
            Intrinsics.checkNotNullExpressionValue(deviceName, "getDeviceName(...)");
            listOf = StringsKt.split$default((CharSequence) deviceName, new String[]{PPSLabelView.Code}, false, 0, 6, (Object) null);
        } catch (Exception unused) {
            listOf = CollectionsKt.listOf((Object[]) new String[]{"UnknownBrand", "UnknownModel"});
        }
        String str = (String) CollectionsKt.getOrNull(listOf, 0);
        String str2 = str != null ? str : "UnknownBrand";
        String joinToString$default2 = listOf.size() > 1 ? CollectionsKt.joinToString$default(listOf.subList(1, listOf.size()), PPSLabelView.Code, null, null, 0, null, null, 62, null) : "UnknownModel";
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("sign", AppExtendKt.toMD5(joinToString$default));
        jSONObject.put("appId", Constant.APP_ID);
        jSONObject.put(CommonConstant.KEY_OPEN_ID, UserManager.getInstance().getUId());
        jSONObject.put("brand", str2);
        jSONObject.put("deviceDetail", joinToString$default2);
        hashMapOf.remove("secKey");
        SystemServer systemServer = CommonServerManager.INSTANCE.getSystemServer();
        RequestBody.Companion companion = RequestBody.INSTANCE;
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        RequestBody create = companion.create(jSONObject2, MediaType.INSTANCE.get("application/json;charset=utf-8"));
        this.label = 1;
        Object pidAndTid = systemServer.getPidAndTid(hashMapOf, "http://114.55.134.44/ec-scene/api/getPidAndTid", create, this);
        return pidAndTid == coroutine_suspended ? coroutine_suspended : pidAndTid;
    }

    @Override // kotlin.jvm.functions.Function1
    @Nullable
    public final Object invoke(@Nullable Continuation<? super BasicBean<PidAndTidEntity>> continuation) {
        return ((SystemApiManager$getPidAndTid$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
