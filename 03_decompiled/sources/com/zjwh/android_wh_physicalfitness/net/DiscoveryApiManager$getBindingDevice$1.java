package com.zjwh.android_wh_physicalfitness.net;

import com.tencent.smtt.sdk.TbsListener;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean;
import com.zjwh.android_wh_physicalfitness.utils.BaseCode64;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/BasicBean;", "Lcom/zjwh/android_wh_physicalfitness/entity/database/UserInfo;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.net.DiscoveryApiManager$getBindingDevice$1", f = "DiscoveryApiManager.kt", i = {}, l = {TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE, 175}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class DiscoveryApiManager$getBindingDevice$1 extends SuspendLambda implements Function1<Continuation<? super BasicBean<UserInfo>>, Object> {
    final /* synthetic */ String $body;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryApiManager$getBindingDevice$1(String str, Continuation<? super DiscoveryApiManager$getBindingDevice$1> continuation) {
        super(1, continuation);
        this.$body = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
        return new DiscoveryApiManager$getBindingDevice$1(this.$body, continuation);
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
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return (BasicBean) obj;
        }
        ResultKt.throwOnFailure(obj);
        UserInfo userInfo = UserManager.getInstance().getUserInfo();
        if (userInfo == null) {
            DiscoveryServer discoveryServer = CommonServerManager.INSTANCE.getDiscoveryServer();
            RequestBody create = RequestBody.INSTANCE.create(this.$body, MediaType.INSTANCE.get("application/json;charset=utf-8"));
            this.label = 2;
            obj = discoveryServer.getBindingDevice(create, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            return (BasicBean) obj;
        }
        String encode = BaseCode64.encode(userInfo.getUsername() + ":" + userInfo.getPsw());
        StringBuilder sb = new StringBuilder();
        sb.append("Basic ");
        sb.append(encode);
        String sb2 = sb.toString();
        DiscoveryServer discoveryServer2 = CommonServerManager.INSTANCE.getDiscoveryServer();
        RequestBody create2 = RequestBody.INSTANCE.create(this.$body, MediaType.INSTANCE.get("application/json;charset=utf-8"));
        this.label = 1;
        obj = discoveryServer2.getBindingDevice(create2, sb2, this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        return (BasicBean) obj;
    }

    @Override // kotlin.jvm.functions.Function1
    @Nullable
    public final Object invoke(@Nullable Continuation<? super BasicBean<UserInfo>> continuation) {
        return ((DiscoveryApiManager$getBindingDevice$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
