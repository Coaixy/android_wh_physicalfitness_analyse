package com.zjwh.android_wh_physicalfitness.net;

import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
import com.zjwh.android_wh_physicalfitness.utils.BaseCode64;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/BasicBean;", "Lcom/zjwh/android_wh_physicalfitness/entity/database/UserInfo;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.net.DiscoveryApiManager$requestDeviceOperate$1", f = "DiscoveryApiManager.kt", i = {}, l = {150, 153, 156, 159}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class DiscoveryApiManager$requestDeviceOperate$1 extends SuspendLambda implements Function1<Continuation<? super BasicBean<UserInfo>>, Object> {
    final /* synthetic */ String $code;
    final /* synthetic */ HttpResult.Error $errorCode;
    final /* synthetic */ String $password;
    final /* synthetic */ String $userName;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryApiManager$requestDeviceOperate$1(HttpResult.Error error, String str, String str2, String str3, Continuation<? super DiscoveryApiManager$requestDeviceOperate$1> continuation) {
        super(1, continuation);
        this.$errorCode = error;
        this.$code = str;
        this.$userName = str2;
        this.$password = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
        return new DiscoveryApiManager$requestDeviceOperate$1(this.$errorCode, this.$code, this.$userName, this.$password, continuation);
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
            if (i == 3) {
                ResultKt.throwOnFailure(obj);
                return (BasicBean) obj;
            }
            if (i != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return (BasicBean) obj;
        }
        ResultKt.throwOnFailure(obj);
        HttpResult.Error error = this.$errorCode;
        String valueOf = (error != null ? error.getDate() : null) != null ? String.valueOf(this.$errorCode.getDate()) : "";
        RequestBody.Companion companion = RequestBody.INSTANCE;
        String loginInfo = Utils.getLoginInfo(1, valueOf, this.$code);
        Intrinsics.checkNotNullExpressionValue(loginInfo, "getLoginInfo(...)");
        RequestBody create = companion.create(loginInfo, MediaType.INSTANCE.get("application/json;charset=utf-8"));
        String encode = BaseCode64.encode(this.$userName + ":" + this.$password);
        StringBuilder sb = new StringBuilder();
        sb.append("Basic ");
        sb.append(encode);
        String sb2 = sb.toString();
        HttpResult.Error error2 = this.$errorCode;
        Integer boxInt = error2 != null ? Boxing.boxInt(error2.getErrorCode()) : null;
        if (boxInt != null && boxInt.intValue() == 18001) {
            DiscoveryServer discoveryServer = CommonServerManager.INSTANCE.getDiscoveryServer();
            this.label = 1;
            obj = discoveryServer.getBindingDevice(create, sb2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            return (BasicBean) obj;
        }
        if (boxInt != null && boxInt.intValue() == 18002) {
            DiscoveryServer discoveryServer2 = CommonServerManager.INSTANCE.getDiscoveryServer();
            this.label = 2;
            obj = discoveryServer2.getLoginSwitchApply(create, sb2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            return (BasicBean) obj;
        }
        if (boxInt != null && boxInt.intValue() == 18003) {
            DiscoveryServer discoveryServer3 = CommonServerManager.INSTANCE.getDiscoveryServer();
            this.label = 3;
            obj = discoveryServer3.getLoginSwitchConfirm(create, sb2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            return (BasicBean) obj;
        }
        DiscoveryServer discoveryServer4 = CommonServerManager.INSTANCE.getDiscoveryServer();
        this.label = 4;
        obj = discoveryServer4.getBindingDevice(create, sb2, this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        return (BasicBean) obj;
    }

    @Override // kotlin.jvm.functions.Function1
    @Nullable
    public final Object invoke(@Nullable Continuation<? super BasicBean<UserInfo>> continuation) {
        return ((DiscoveryApiManager$requestDeviceOperate$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
