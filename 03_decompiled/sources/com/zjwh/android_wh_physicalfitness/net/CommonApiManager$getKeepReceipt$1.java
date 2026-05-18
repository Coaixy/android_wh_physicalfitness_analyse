package com.zjwh.android_wh_physicalfitness.net;

import com.huawei.hms.ads.jsb.constant.Constant;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import java.util.HashMap;
import java.util.Map;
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
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/BasicBean;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.net.CommonApiManager$getKeepReceipt$1", f = "CommonApiManager.kt", i = {}, l = {175}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CommonApiManager$getKeepReceipt$1 extends SuspendLambda implements Function1<Continuation<? super BasicBean<String>>, Object> {
    final /* synthetic */ int $errorCode;
    final /* synthetic */ String $geeToken;
    final /* synthetic */ int $interactive;
    final /* synthetic */ int $rrid;
    final /* synthetic */ String $uuid;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonApiManager$getKeepReceipt$1(String str, int i, int i2, int i3, String str2, Continuation<? super CommonApiManager$getKeepReceipt$1> continuation) {
        super(1, continuation);
        this.$geeToken = str;
        this.$interactive = i;
        this.$errorCode = i2;
        this.$rrid = i3;
        this.$uuid = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
        return new CommonApiManager$getKeepReceipt$1(this.$geeToken, this.$interactive, this.$errorCode, this.$rrid, this.$uuid, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            HashMap hashMapOf = MapsKt.hashMapOf(TuplesKt.to("geeToken", this.$geeToken), TuplesKt.to("interactive", Boxing.boxInt(this.$interactive)), TuplesKt.to("errorCode", Boxing.boxInt(this.$errorCode)));
            int i2 = this.$rrid;
            if (i2 != -1) {
                hashMapOf.put("rrid", Boxing.boxInt(i2));
            }
            String str = this.$uuid;
            if (str != null) {
                hashMapOf.put(Constant.MAP_KEY_UUID, str);
            }
            CommonServer commonServer = CommonServerManager.INSTANCE.getCommonServer();
            RequestBody covertRequestBody = AppExtendKt.covertRequestBody((Map<?, ?>) hashMapOf);
            this.label = 1;
            obj = commonServer.getKeepKnowVerify("https://partner.iydsj.com/api/v620/datacollection/geetest/deviceVerify", covertRequestBody, this);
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
    public final Object invoke(@Nullable Continuation<? super BasicBean<String>> continuation) {
        return ((CommonApiManager$getKeepReceipt$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
