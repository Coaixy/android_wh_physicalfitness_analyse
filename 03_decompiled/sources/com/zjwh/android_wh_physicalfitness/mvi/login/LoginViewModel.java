package com.zjwh.android_wh_physicalfitness.mvi.login;

import android.content.Context;
import android.text.TextUtils;
import androidx.collection.ArrayMap;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.netease.nis.util.EnvHelper;
import com.umeng.analytics.pro.aw;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.advertise.AdManager;
import com.zjwh.android_wh_physicalfitness.config.MyKey;
import com.zjwh.android_wh_physicalfitness.config.SpKey;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.entity.thirdlogin.BindInfoBean;
import com.zjwh.android_wh_physicalfitness.entity.thirdlogin.ThirdLoginBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.login.BindPhoneActivity;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.net.DiscoveryApiManager;
import com.zjwh.android_wh_physicalfitness.utils.ActivityStack;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.DataStoreUtils;
import com.zjwh.android_wh_physicalfitness.utils.OAidHelper;
import com.zjwh.android_wh_physicalfitness.utils.SPUtils;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.geetst.GeeTestHelper;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 22\u00020\u0001:\u00012B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0018J\u0010\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0004H\u0002J\u001c\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u001c2\u0006\u0010\u001d\u001a\u00020\nH\u0002J\u000e\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\nJ\u0010\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\"H\u0002J\u001a\u0010#\u001a\u00020\u00122\b\u0010$\u001a\u0004\u0018\u00010%2\b\u0010\u0015\u001a\u0004\u0018\u00010\nJ\u0018\u0010&\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010'\u001a\u0004\u0018\u00010(J\u0018\u0010)\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u001d\u001a\u0004\u0018\u00010\nJ\u000e\u0010*\u001a\u00020\u00122\u0006\u0010+\u001a\u00020\u0010J\u0006\u0010,\u001a\u00020\u0012J\"\u0010-\u001a\u00020.*\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\"000/2\u0006\u00101\u001a\u00020\u0004H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/login/LoginViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "mFlySdkSuccess", "", "getMFlySdkSuccess", "()Z", "setMFlySdkSuccess", "(Z)V", "mUserName", "", "getMUserName", "()Ljava/lang/String;", "setMUserName", "(Ljava/lang/String;)V", "mView", "Lcom/zjwh/android_wh_physicalfitness/mvi/login/LoginContract;", "authorizeLogin", "", "loginType", "", "code", "token", "context", "Landroid/content/Context;", "getAdItemOpen", "registed", "getGeeTestRequestMap", "", Constant.MAP_KEY_UUID, "getRegisterConfig", "source", "loginSuccess", aw.m, "Lcom/zjwh/android_wh_physicalfitness/entity/database/UserInfo;", "requestDeviceOperate", "error", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult$Error;", "requestGt4", "geeTestHelper", "Lcom/zjwh/android_wh_physicalfitness/utils/geetst/GeeTestHelper;", "requestLogin", "setLoginView", "view", "splashPv", "getLoginCallback", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/flow/Flow;", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult;", "isApply", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class LoginViewModel extends ViewModel {
    public static final int LOGINT_TYPE_AUTO = 0;
    public static final int LOGINT_TYPE_MANUAL = 1;
    public static final int LOGIN_ERROR_DEVICE_APPLIED = 18011;
    public static final int LOGIN_ERROR_DEVICE_APPLY = 18002;
    public static final int LOGIN_ERROR_DEVICE_BIND = 18001;
    public static final int LOGIN_ERROR_DEVICE_OUT = 18010;
    public static final int LOGIN_ERROR_DEVICE_SWITCH = 18003;
    public static final int LOGIN_ERROR_DEVICE_UUID_TIMEOUT = 10504;
    public static final int THIRD_TYPE_QQ = 1;
    public static final int THIRD_TYPE_WX = 2;
    private boolean mFlySdkSuccess;

    @NotNull
    private String mUserName = "";

    @Nullable
    private LoginContract mView;

    private final void getAdItemOpen(boolean registed) {
        AdManager.requestAdConfig$default(AdManager.INSTANCE, false, 1, null);
        UserInfo userInfo = UserManager.getInstance().getUserInfo();
        if (userInfo != null) {
            userInfo.setLogout(false);
            UserManager.getInstance().setUserInfo(userInfo);
        }
        LoginContract loginContract = this.mView;
        if (loginContract != null) {
            loginContract.loginSuccess(registed);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, String> getGeeTestRequestMap(String uuid) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("username", this.mUserName);
        arrayMap.put(Constant.MAP_KEY_UUID, uuid);
        arrayMap.put("osType", "0");
        return arrayMap;
    }

    private final Job getLoginCallback(Flow<? extends HttpResult<? extends UserInfo>> flow, boolean z) {
        return FlowKt.launchIn(FlowKt.onEach(flow, new LoginViewModel$getLoginCallback$1(flow, this, z, null)), ViewModelKt.getViewModelScope(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loginSuccess(UserInfo user) {
        if (UserManager.getInstance().getUserInfo() != null) {
            user.setPsw(UserManager.getInstance().getUserInfo().getPsw());
        }
        if (TextUtils.isEmpty(user.getToken())) {
            Utils.errDataCollection(20001, "");
        }
        SPUtils.setParam(MyKey.HTTP_TOKEN, user.getToken());
        SPUtils.setParam(MyKey.HTTP_UID, Integer.valueOf(user.getUid()));
        UserManager.getInstance().setUserInfo(user);
        CommonApiManager.INSTANCE.getEmitSenseData(new Function2<String, Integer, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.login.LoginViewModel$loginSuccess$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, Integer num) {
                invoke(str, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(@Nullable String str, int i) {
                try {
                    CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
                    if (str == null) {
                        str = "";
                    }
                    FlowKt.launchIn(CommonApiManager.getKeepReceipt$default(commonApiManager, str, 1, 0, null, i, 12, null), ViewModelKt.getViewModelScope(LoginViewModel.this));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        });
        EnvHelper.setUserInfo(String.valueOf(user.getUid()), "", "");
        UserManager.getInstance().removeUserById(0);
        SPUtils.removeParam(SpKey.SP_KEY_RUN_CAMPUS);
        SPUtils.removeParam(SpKey.SP_KEY_RUN_UNID);
        ActivityStack.INSTANCE.moveFirst(LoginActivity.class);
        getAdItemOpen(user.isRegisted());
    }

    public final void authorizeLogin(int loginType, @NotNull String code, @NotNull String token, @NotNull final Context context) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(context, "context");
        AppExtendKt.log("loginType " + loginType + " code " + code + " token " + token);
        LoginContract loginContract = this.mView;
        if (loginContract != null) {
            loginContract.showLoadingDialog(R.string.txt_loading);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("loginType", loginType);
        jSONObject.put("code", code);
        if (!TextUtils.isEmpty(token)) {
            jSONObject.put("token", token);
        }
        CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        FlowKt.launchIn(commonApiManager.bindLogin(jSONObject2, new HttpCallback<ThirdLoginBean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.login.LoginViewModel$authorizeLogin$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code2, @Nullable String message, @Nullable String data) {
                ToastUtil.INSTANCE.show(message);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                LoginContract loginContract2;
                loginContract2 = LoginViewModel.this.mView;
                if (loginContract2 != null) {
                    loginContract2.dismissLoadingDialog();
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable ThirdLoginBean result) {
                if (result != null) {
                    if (result.getUserInfo() != null) {
                        LoginViewModel loginViewModel = LoginViewModel.this;
                        UserInfo userInfo = result.getUserInfo();
                        Intrinsics.checkNotNull(userInfo);
                        loginViewModel.loginSuccess(userInfo);
                        return;
                    }
                    if (result.getBindingInfo() != null) {
                        BindPhoneActivity.Companion companion = BindPhoneActivity.INSTANCE;
                        Context context2 = context;
                        BindInfoBean bindingInfo = result.getBindingInfo();
                        Intrinsics.checkNotNull(bindingInfo);
                        BindPhoneActivity.Companion.startBindPhoneActivity$default(companion, context2, bindingInfo, false, 4, null);
                    }
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    public final boolean getMFlySdkSuccess() {
        return this.mFlySdkSuccess;
    }

    @NotNull
    public final String getMUserName() {
        return this.mUserName;
    }

    public final void getRegisterConfig(@NotNull String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        FlowKt.launchIn(CommonApiManager.INSTANCE.getRegisterConfig(source, new HttpCallback<Boolean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.login.LoginViewModel$getRegisterConfig$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable Boolean result) {
                if (result != null) {
                    DataStoreUtils.INSTANCE.putSyncData("isSkip", result);
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    public final void requestDeviceOperate(@Nullable HttpResult.Error error, @Nullable String code) {
        UserInfo userInfo = UserManager.getInstance().getUserInfo();
        if (userInfo == null) {
            return;
        }
        boolean z = false;
        if (error != null && error.getErrorCode() == 18002) {
            z = true;
        }
        DiscoveryApiManager discoveryApiManager = DiscoveryApiManager.INSTANCE;
        String username = userInfo.getUsername();
        Intrinsics.checkNotNullExpressionValue(username, "getUsername(...)");
        String psw = userInfo.getPsw();
        Intrinsics.checkNotNullExpressionValue(psw, "getPsw(...)");
        getLoginCallback(discoveryApiManager.requestDeviceOperate(error, code, username, psw), z);
    }

    public final void requestGt4(int loginType, @Nullable GeeTestHelper geeTestHelper) {
        String uuid = Utils.getUUID();
        CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
        Intrinsics.checkNotNull(uuid);
        FlowKt.launchIn(FlowKt.onEach(commonApiManager.getCodeDialog(uuid, this.mUserName, "", 2), new LoginViewModel$requestGt4$1(this, loginType, uuid, geeTestHelper, null)), ViewModelKt.getViewModelScope(this));
    }

    public final void requestLogin(int loginType, @Nullable String uuid) {
        UserInfo userInfo = UserManager.getInstance().getUserInfo();
        getLoginCallback(CommonApiManager.INSTANCE.getLogin(loginType, uuid, userInfo.getUsername(), userInfo.getPsw()), false);
    }

    public final void setLoginView(@NotNull LoginContract view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.mView = view;
    }

    public final void setMFlySdkSuccess(boolean z) {
        this.mFlySdkSuccess = z;
    }

    public final void setMUserName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mUserName = str;
    }

    public final void splashPv() {
        String str = (String) DataStoreUtils.INSTANCE.getSyncData(OAidHelper.DEVICE_KEY_DEVICE_ID, "");
        if (str.length() == 0) {
            return;
        }
        FlowKt.launchIn(FlowKt.onEach(DiscoveryApiManager.INSTANCE.getSplashPv(str, UserManager.getInstance().getUserInfo()), new LoginViewModel$splashPv$1(null)), ViewModelKt.getViewModelScope(this));
    }
}
