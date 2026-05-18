package com.zjwh.android_wh_physicalfitness.mvi.splash;

import android.content.Intent;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.getui.gs.sdk.GsManager;
import com.igexin.push.g.q;
import com.netease.nis.util.EnvHelper;
import com.zjwh.android_wh_physicalfitness.advertise.AdManager;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import com.zjwh.android_wh_physicalfitness.config.SpKey;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.statistics.UMengHelper;
import com.zjwh.android_wh_physicalfitness.utils.SPUtils;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u008a@"}, d2 = {"<anonymous>", "", q.f, "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult;", "Lcom/zjwh/android_wh_physicalfitness/entity/database/UserInfo;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.splash.SplashActivity$requestUserInfo$1", f = "SplashActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SplashActivity$requestUserInfo$1 extends SuspendLambda implements Function2<HttpResult<? extends UserInfo>, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $alias;
    final /* synthetic */ boolean $isRegistered;
    final /* synthetic */ String $psw;
    final /* synthetic */ String $token;
    final /* synthetic */ String $userTag;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SplashActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplashActivity$requestUserInfo$1(boolean z, String str, String str2, String str3, String str4, SplashActivity splashActivity, Continuation<? super SplashActivity$requestUserInfo$1> continuation) {
        super(2, continuation);
        this.$isRegistered = z;
        this.$alias = str;
        this.$userTag = str2;
        this.$token = str3;
        this.$psw = str4;
        this.this$0 = splashActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        SplashActivity$requestUserInfo$1 splashActivity$requestUserInfo$1 = new SplashActivity$requestUserInfo$1(this.$isRegistered, this.$alias, this.$userTag, this.$token, this.$psw, this.this$0, continuation);
        splashActivity$requestUserInfo$1.L$0 = obj;
        return splashActivity$requestUserInfo$1;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull HttpResult<? extends UserInfo> httpResult, @Nullable Continuation<? super Unit> continuation) {
        return ((SplashActivity$requestUserInfo$1) create(httpResult, continuation)).invokeSuspend(Unit.INSTANCE);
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
            UserInfo userInfo = (UserInfo) ((HttpResult.Success) httpResult).getResult();
            if (userInfo != null) {
                boolean z = this.$isRegistered;
                String str = this.$alias;
                String str2 = this.$userTag;
                String str3 = this.$token;
                String str4 = this.$psw;
                userInfo.setRegisted(z);
                userInfo.setAlias(str);
                userInfo.setUserTag(str2);
                userInfo.setToken(str3);
                userInfo.setPsw(str4);
                UserManager.getInstance().setUserInfo(userInfo);
                GsManager.getInstance().setProfile(UMengHelper.getJsonObject("userid", String.valueOf(userInfo.getUid())));
                EnvHelper.setUserInfo("", String.valueOf(userInfo.getUid()), "");
            }
        } else if ((httpResult instanceof HttpResult.Loading) && !((HttpResult.Loading) httpResult).isLoading()) {
            AdManager.requestAdConfig$default(AdManager.INSTANCE, false, 1, null);
            SPUtils.removeParam(SpKey.RECEIVER_BROADCAST);
            LocalBroadcastManager.getInstance(MyApplication.INSTANCE.getMInstance()).sendBroadcast(new Intent(SpKey.ACTION_UPDATE_USER_INFO));
            CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
            final SplashActivity splashActivity = this.this$0;
            commonApiManager.getEmitSenseData(new Function2<String, Integer, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.splash.SplashActivity$requestUserInfo$1.2
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(String str5, Integer num) {
                    invoke(str5, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(@Nullable String str5, int i) {
                    try {
                        if (UserManager.getInstance().getUserInfo() != null) {
                            CommonApiManager commonApiManager2 = CommonApiManager.INSTANCE;
                            if (str5 == null) {
                                str5 = "";
                            }
                            FlowKt.launchIn(CommonApiManager.getKeepReceipt$default(commonApiManager2, str5, 2, 0, null, i, 12, null), LifecycleOwnerKt.getLifecycleScope(SplashActivity.this));
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }
}
