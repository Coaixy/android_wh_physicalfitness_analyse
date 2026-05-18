package com.zjwh.android_wh_physicalfitness.mvi.setting;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.lifecycle.ViewModelKt;
import com.gtups.sdk.core.ErrorCode;
import com.kuaishou.weapon.p0.bo;
import com.tencent.mm.opensdk.modelmsg.SendAuth;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.tencent.tauth.IUiListener;
import com.tencent.tauth.Tencent;
import com.tencent.tauth.UiError;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BasePImpl;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.entity.eventbus.WXLoginEvt;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.setting.AccountSettingContract;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.utils.ActivityStack;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.log.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002&'B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J \u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J\u0012\u0010\u0016\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0007J\b\u0010\u0019\u001a\u00020\u0010H\u0002J\b\u0010\u001a\u001a\u00020\u0010H\u0002J\u0010\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\"\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\b\u0010!\u001a\u00020\u0010H\u0016J\u0010\u0010\"\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0018\u0010#\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010$\u001a\u00020%H\u0002R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0018\u00010\fR\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/setting/AccountSettingPImpl;", "Lcom/zjwh/android_wh_physicalfitness/common/BasePImpl;", "Lcom/zjwh/android_wh_physicalfitness/mvi/setting/AccountSettingContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/mvi/setting/AccountSettingContract$IPresenter;", "view", "context", "Landroid/content/Context;", "(Lcom/zjwh/android_wh_physicalfitness/mvi/setting/AccountSettingContract$IView;Landroid/content/Context;)V", "mContext", "mTencent", "Lcom/tencent/tauth/Tencent;", "mTencentListener", "Lcom/zjwh/android_wh_physicalfitness/mvi/setting/AccountSettingPImpl$BaseUiListener;", "mWXApi", "Lcom/tencent/mm/opensdk/openapi/IWXAPI;", "bindThird", "", "thirdType", "", "code", "", "token", "getWXLoginCode", "evt", "Lcom/zjwh/android_wh_physicalfitness/entity/eventbus/WXLoginEvt;", "loginByQQ", "loginByWX", "loginThird", "onActivityResult", "requestCode", ErrorCode.RESULT_CODE, "data", "Landroid/content/Intent;", "onDestroy", "unBindThird", "updateData", "hasBind", "", "BaseUiListener", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AccountSettingPImpl extends BasePImpl<AccountSettingContract.IView> implements AccountSettingContract.IPresenter {
    public static final int THIRD_TYPE_MAIL = 4;
    public static final int THIRD_TYPE_QQ = 1;
    public static final int THIRD_TYPE_WX = 2;

    @NotNull
    private Context mContext;

    @Nullable
    private Tencent mTencent;

    @Nullable
    private BaseUiListener mTencentListener;

    @Nullable
    private IWXAPI mWXApi;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/setting/AccountSettingPImpl$BaseUiListener;", "Lcom/tencent/tauth/IUiListener;", "(Lcom/zjwh/android_wh_physicalfitness/mvi/setting/AccountSettingPImpl;)V", "onCancel", "", "onComplete", "o", "", "onError", "uiError", "Lcom/tencent/tauth/UiError;", "onWarning", bo.g, "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class BaseUiListener implements IUiListener {
        public BaseUiListener() {
        }

        @Override // com.tencent.tauth.IUiListener
        public void onCancel() {
            Log.d("AAA", "onCancel");
        }

        @Override // com.tencent.tauth.IUiListener
        public void onComplete(@NotNull Object o) {
            Intrinsics.checkNotNullParameter(o, "o");
            try {
                Log.d("AAA", "onComplete" + o);
                String optString = ((JSONObject) o).optString("openid");
                String string = ((JSONObject) o).getString("access_token");
                AccountSettingPImpl accountSettingPImpl = AccountSettingPImpl.this;
                Intrinsics.checkNotNull(optString);
                Intrinsics.checkNotNull(string);
                accountSettingPImpl.bindThird(1, optString, string);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }

        @Override // com.tencent.tauth.IUiListener
        public void onError(@NotNull UiError uiError) {
            Intrinsics.checkNotNullParameter(uiError, "uiError");
            Log.d("AAA", "onError" + uiError);
        }

        @Override // com.tencent.tauth.IUiListener
        public void onWarning(int p0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AccountSettingPImpl(@NotNull AccountSettingContract.IView view, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        this.mView = view;
        this.mContext = context;
        if (EventBus.getDefault().isRegistered(this)) {
            return;
        }
        EventBus.getDefault().register(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void bindThird(final int thirdType, String code, String token) {
        AccountSettingContract.IView iView = (AccountSettingContract.IView) this.mView;
        if (iView != null) {
            String string = this.mContext.getString(R.string.txt_loading);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            iView.showLoadingDialog(string);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("thirdType", thirdType);
        jSONObject.put("code", code);
        if (!TextUtils.isEmpty(token)) {
            jSONObject.put("token", token);
        }
        CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        FlowKt.launchIn(commonApiManager.bindThirdAccount(jSONObject2, new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.setting.AccountSettingPImpl$bindThird$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code2, @Nullable String message, @Nullable String data) {
                Object obj;
                obj = ((BasePImpl) AccountSettingPImpl.this).mView;
                AccountSettingContract.IView iView2 = (AccountSettingContract.IView) obj;
                if (iView2 != null) {
                    if (message == null) {
                        message = "";
                    }
                    iView2.operateError(message);
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                Object obj;
                obj = ((BasePImpl) AccountSettingPImpl.this).mView;
                AccountSettingContract.IView iView2 = (AccountSettingContract.IView) obj;
                if (iView2 != null) {
                    iView2.dismissLoadingDialog();
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
                Object obj;
                AccountSettingPImpl.this.updateData(thirdType, true);
                obj = ((BasePImpl) AccountSettingPImpl.this).mView;
                AccountSettingContract.IView iView2 = (AccountSettingContract.IView) obj;
                if (iView2 != null) {
                    iView2.bindSuccess();
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    private final void loginByQQ() {
        if (this.mTencent == null) {
            this.mTencent = Tencent.createInstance(this.mContext.getString(R.string.qq_app_id), this.mContext);
        }
        Tencent tencent = this.mTencent;
        Intrinsics.checkNotNull(tencent);
        if (!tencent.isQQInstalled(this.mContext)) {
            ToastUtil.show(R.string.umeng_socialize_text_qq_no_install);
            return;
        }
        if (this.mTencentListener == null) {
            this.mTencentListener = new BaseUiListener();
        }
        Tencent tencent2 = this.mTencent;
        Intrinsics.checkNotNull(tencent2);
        if (tencent2.isSessionValid()) {
            return;
        }
        Tencent tencent3 = this.mTencent;
        Intrinsics.checkNotNull(tencent3);
        Context context = this.mContext;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        tencent3.login((Activity) context, "get_user_info", this.mTencentListener);
    }

    private final void loginByWX() {
        if (this.mWXApi == null) {
            Context context = this.mContext;
            IWXAPI createWXAPI = WXAPIFactory.createWXAPI(context, context.getString(R.string.wechat_app_id));
            this.mWXApi = createWXAPI;
            if (createWXAPI != null) {
                createWXAPI.registerApp(this.mContext.getString(R.string.wechat_app_id));
            }
        }
        IWXAPI iwxapi = this.mWXApi;
        Intrinsics.checkNotNull(iwxapi);
        if (!iwxapi.isWXAppInstalled()) {
            ToastUtil.show(R.string.umeng_socialize_text_wechat_no_install);
            return;
        }
        SendAuth.Req req = new SendAuth.Req();
        req.scope = "snsapi_userinfo";
        req.state = "wechat_login";
        IWXAPI iwxapi2 = this.mWXApi;
        if (iwxapi2 != null) {
            iwxapi2.sendReq(req);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateData(int thirdType, boolean hasBind) {
        UserInfo userInfo = UserManager.getInstance().getUserInfo();
        if (thirdType == 1) {
            userInfo.setBindingQQ(hasBind);
        } else if (thirdType == 2) {
            userInfo.setBindingWechat(hasBind);
        } else if (thirdType == 4 && !hasBind) {
            userInfo.setEmail("");
            userInfo.setActivateEmail(false);
        }
        UserManager.getInstance().setUserInfo(userInfo);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void getWXLoginCode(@Nullable WXLoginEvt evt) {
        if (evt != null) {
            Log.d("AAA", "AccountSettingPImpl");
            Activity currentActivity = ActivityStack.INSTANCE.currentActivity();
            if (currentActivity == null || !(currentActivity instanceof AccountSettingActivity)) {
                return;
            }
            bindThird(2, evt.getCode(), "");
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.setting.AccountSettingContract.IPresenter
    public void loginThird(int thirdType) {
        if (thirdType == 1) {
            loginByQQ();
        } else {
            if (thirdType != 2) {
                return;
            }
            loginByWX();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.setting.AccountSettingContract.IPresenter
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (requestCode == 11101) {
            Tencent.onActivityResultData(requestCode, resultCode, data, this.mTencentListener);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BasePImpl, com.zjwh.android_wh_physicalfitness.common.IBasePresenter
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.setting.AccountSettingContract.IPresenter
    public void unBindThird(final int thirdType) {
        AccountSettingContract.IView iView = (AccountSettingContract.IView) this.mView;
        if (iView != null) {
            String string = this.mContext.getString(R.string.txt_loading);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            iView.showLoadingDialog(string);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("thirdType", thirdType);
        CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        FlowKt.launchIn(commonApiManager.unBindThird(jSONObject2, new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.setting.AccountSettingPImpl$unBindThird$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                Object obj;
                obj = ((BasePImpl) AccountSettingPImpl.this).mView;
                AccountSettingContract.IView iView2 = (AccountSettingContract.IView) obj;
                if (iView2 != null) {
                    if (message == null) {
                        message = "";
                    }
                    iView2.operateError(message);
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                Object obj;
                obj = ((BasePImpl) AccountSettingPImpl.this).mView;
                AccountSettingContract.IView iView2 = (AccountSettingContract.IView) obj;
                if (iView2 != null) {
                    iView2.dismissLoadingDialog();
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
                Object obj;
                AccountSettingPImpl.this.updateData(thirdType, false);
                obj = ((BasePImpl) AccountSettingPImpl.this).mView;
                AccountSettingContract.IView iView2 = (AccountSettingContract.IView) obj;
                if (iView2 != null) {
                    iView2.unBindSuccess();
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }
}
