package com.zjwh.android_wh_physicalfitness.mvi.login;

import com.igexin.push.g.q;
import com.umeng.analytics.MobclickAgent;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
import com.zjwh.android_wh_physicalfitness.utils.Regexp;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u008a@"}, d2 = {"<anonymous>", "", q.f, "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult;", "Lcom/zjwh/android_wh_physicalfitness/entity/database/UserInfo;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.login.LoginViewModel$getLoginCallback$1", f = "LoginViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class LoginViewModel$getLoginCallback$1 extends SuspendLambda implements Function2<HttpResult<? extends UserInfo>, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isApply;
    final /* synthetic */ Flow<HttpResult<UserInfo>> $this_getLoginCallback;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ LoginViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LoginViewModel$getLoginCallback$1(Flow<? extends HttpResult<? extends UserInfo>> flow, LoginViewModel loginViewModel, boolean z, Continuation<? super LoginViewModel$getLoginCallback$1> continuation) {
        super(2, continuation);
        this.$this_getLoginCallback = flow;
        this.this$0 = loginViewModel;
        this.$isApply = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        LoginViewModel$getLoginCallback$1 loginViewModel$getLoginCallback$1 = new LoginViewModel$getLoginCallback$1(this.$this_getLoginCallback, this.this$0, this.$isApply, continuation);
        loginViewModel$getLoginCallback$1.L$0 = obj;
        return loginViewModel$getLoginCallback$1;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull HttpResult<? extends UserInfo> httpResult, @Nullable Continuation<? super Unit> continuation) {
        return ((LoginViewModel$getLoginCallback$1) create(httpResult, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        LoginContract loginContract;
        LoginContract loginContract2;
        LoginContract loginContract3;
        LoginContract loginContract4;
        LoginContract loginContract5;
        LoginContract loginContract6;
        LoginContract loginContract7;
        LoginContract loginContract8;
        LoginContract loginContract9;
        LoginContract loginContract10;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        HttpResult httpResult = (HttpResult) this.L$0;
        if (httpResult instanceof HttpResult.Success) {
            HttpResult.Success success = (HttpResult.Success) httpResult;
            UserInfo userInfo = (UserInfo) success.getResult();
            if (userInfo != null) {
                this.this$0.loginSuccess(userInfo);
            } else {
                boolean z = this.$isApply;
                LoginViewModel loginViewModel = this.this$0;
                if (!z) {
                    MobclickAgent.reportError(MyApplication.INSTANCE.getMInstance(), "user is null and result -> " + success.getResult());
                    loginContract10 = loginViewModel.mView;
                    if (loginContract10 != null) {
                        loginContract10.loginFailed(R.string.msg_login_error, false);
                    }
                }
            }
        } else if (httpResult instanceof HttpResult.Error) {
            HttpResult.Error error = (HttpResult.Error) httpResult;
            int errorCode = error.getErrorCode();
            if (errorCode != 18010 && errorCode != 18011) {
                switch (errorCode) {
                    case LoginViewModel.LOGIN_ERROR_DEVICE_BIND /* 18001 */:
                        loginContract4 = this.this$0.mView;
                        if (loginContract4 != null) {
                            loginContract4.showLoginError(error, "绑定设备", R.string.sure);
                            break;
                        }
                        break;
                    case LoginViewModel.LOGIN_ERROR_DEVICE_APPLY /* 18002 */:
                        loginContract5 = this.this$0.mView;
                        if (loginContract5 != null) {
                            loginContract5.showLoginError(error, "申请切换", R.string.apply);
                            break;
                        }
                        break;
                    case LoginViewModel.LOGIN_ERROR_DEVICE_SWITCH /* 18003 */:
                        UserInfo userInfo2 = UserManager.getInstance().getUserInfo();
                        if (userInfo2 != null) {
                            if (!Regexp.isMobilePhone(userInfo2.getUsername())) {
                                loginContract6 = this.this$0.mView;
                                if (loginContract6 != null) {
                                    loginContract6.showLoginError("切换设备", "当前账号为学号，请用手机号码登录");
                                    break;
                                }
                            } else {
                                loginContract7 = this.this$0.mView;
                                if (loginContract7 != null) {
                                    loginContract7.showLoginError(error, "切换设备", R.string.sure);
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        loginContract8 = this.this$0.mView;
                        if (loginContract8 != null) {
                            loginContract8.dismissLoadingDialog();
                        }
                        loginContract9 = this.this$0.mView;
                        if (loginContract9 != null) {
                            loginContract9.loginFailed(error.getException().getMessage(), error.getErrorCode() == 10504);
                            break;
                        }
                        break;
                }
            } else {
                loginContract3 = this.this$0.mView;
                if (loginContract3 != null) {
                    loginContract3.showLoginError("申请切换设备", error.getException().getMessage());
                }
            }
        } else if ((httpResult instanceof HttpResult.Loading) && !((HttpResult.Loading) httpResult).isLoading()) {
            loginContract = this.this$0.mView;
            if (loginContract != null) {
                loginContract.dismissLoadingDialog();
            }
            loginContract2 = this.this$0.mView;
            if (loginContract2 != null) {
                loginContract2.loginFailed((String) null, false);
            }
        }
        return Unit.INSTANCE;
    }
}
