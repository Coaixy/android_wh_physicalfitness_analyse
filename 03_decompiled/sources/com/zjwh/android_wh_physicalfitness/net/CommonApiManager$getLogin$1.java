package com.zjwh.android_wh_physicalfitness.net;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean;
import com.zjwh.android_wh_physicalfitness.utils.BaseCode64;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/BasicBean;", "Lcom/zjwh/android_wh_physicalfitness/entity/database/UserInfo;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.net.CommonApiManager$getLogin$1", f = "CommonApiManager.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CommonApiManager$getLogin$1 extends SuspendLambda implements Function1<Continuation<? super BasicBean<UserInfo>>, Object> {
    final /* synthetic */ int $loginType;
    final /* synthetic */ String $password;
    final /* synthetic */ String $userName;
    final /* synthetic */ String $uuid;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonApiManager$getLogin$1(int i, String str, String str2, String str3, Continuation<? super CommonApiManager$getLogin$1> continuation) {
        super(1, continuation);
        this.$loginType = i;
        this.$uuid = str;
        this.$userName = str2;
        this.$password = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
        return new CommonApiManager$getLogin$1(this.$loginType, this.$uuid, this.$userName, this.$password, continuation);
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
        RequestBody.Companion companion = RequestBody.INSTANCE;
        String loginInfo = Utils.getLoginInfo(this.$loginType, this.$uuid, "");
        Intrinsics.checkNotNullExpressionValue(loginInfo, "getLoginInfo(...)");
        RequestBody create = companion.create(loginInfo, MediaType.INSTANCE.get("application/json;charset=utf-8"));
        String encode = BaseCode64.encode(this.$userName + ":" + this.$password);
        StringBuilder sb = new StringBuilder();
        sb.append("Basic ");
        sb.append(encode);
        String sb2 = sb.toString();
        if (UserManager.getInstance().getUserInfo() != null) {
            CommonServer commonServer = CommonServerManager.INSTANCE.getCommonServer();
            this.label = 1;
            obj = commonServer.getLogin(create, sb2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            return (BasicBean) obj;
        }
        CommonServer commonServer2 = CommonServerManager.INSTANCE.getCommonServer();
        this.label = 2;
        obj = commonServer2.getLogin(create, this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        return (BasicBean) obj;
    }

    @Override // kotlin.jvm.functions.Function1
    @Nullable
    public final Object invoke(@Nullable Continuation<? super BasicBean<UserInfo>> continuation) {
        return ((CommonApiManager$getLogin$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
