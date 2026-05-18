package com.zjwh.android_wh_physicalfitness.mvi.login;

import android.content.Intent;
import android.content.res.Configuration;
import android.view.KeyEvent;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.gtups.sdk.core.ErrorCode;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.tauth.IUiListener;
import com.tencent.tauth.Tencent;
import com.tencent.tauth.UiError;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityLoginBinding;
import com.zjwh.android_wh_physicalfitness.entity.eventbus.WXLoginEvt;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
import com.zjwh.android_wh_physicalfitness.othe.VibratorManage;
import com.zjwh.android_wh_physicalfitness.utils.geetst.GeeTestHelper;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001QB\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020\nH\u0002J\b\u0010\"\u001a\u00020 H\u0002J\u0012\u0010#\u001a\u00020 2\b\u0010$\u001a\u0004\u0018\u00010%H\u0007J\u0010\u0010&\u001a\u00020 2\u0006\u0010'\u001a\u00020(H\u0002J\b\u0010)\u001a\u00020 H\u0014J\b\u0010*\u001a\u00020 H\u0002J\b\u0010+\u001a\u00020 H\u0014J\b\u0010,\u001a\u00020 H\u0002J\b\u0010-\u001a\u00020 H\u0002J\u0018\u0010.\u001a\u00020 2\u0006\u0010/\u001a\u00020(2\u0006\u00100\u001a\u00020\nH\u0016J\u001a\u0010.\u001a\u00020 2\b\u0010/\u001a\u0004\u0018\u0001012\u0006\u00100\u001a\u00020\nH\u0016J\u0010\u00102\u001a\u00020 2\u0006\u00103\u001a\u00020\nH\u0016J\"\u00104\u001a\u00020 2\u0006\u00105\u001a\u00020(2\u0006\u00106\u001a\u00020(2\b\u00107\u001a\u0004\u0018\u000108H\u0014J\u0010\u00109\u001a\u00020 2\u0006\u0010:\u001a\u00020;H\u0016J\b\u0010<\u001a\u00020 H\u0014J\u0018\u0010=\u001a\u00020\n2\u0006\u0010>\u001a\u00020(2\u0006\u0010?\u001a\u00020@H\u0016J\u0010\u0010A\u001a\u00020 2\u0006\u0010B\u001a\u00020\nH\u0002J\u0010\u0010C\u001a\u00020 2\u0006\u0010D\u001a\u00020\nH\u0002J\b\u0010E\u001a\u00020 H\u0016J\b\u0010F\u001a\u00020 H\u0002J\u0012\u0010G\u001a\u00020 2\b\u0010H\u001a\u0004\u0018\u00010IH\u0002J\u0010\u0010J\u001a\u00020 2\u0006\u0010K\u001a\u00020(H\u0016J\u0012\u0010J\u001a\u00020 2\b\u0010K\u001a\u0004\u0018\u000101H\u0016J$\u0010L\u001a\u00020 2\b\u0010H\u001a\u0004\u0018\u00010I2\b\u0010M\u001a\u0004\u0018\u0001012\u0006\u0010N\u001a\u00020(H\u0016J\u001c\u0010L\u001a\u00020 2\b\u0010M\u001a\u0004\u0018\u0001012\b\u0010/\u001a\u0004\u0018\u000101H\u0016J\u0010\u0010O\u001a\u00020 2\u0006\u0010P\u001a\u00020\nH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0018\u00010\u0010R\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001a\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001c\u0010\u001d¨\u0006R"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/login/LoginActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityLoginBinding;", "Lcom/zjwh/android_wh_physicalfitness/mvi/login/LoginContract;", "()V", "firstClickTime", "", "geeTestHelper", "Lcom/zjwh/android_wh_physicalfitness/utils/geetst/GeeTestHelper;", "isAgreeProtocol", "", "mCodeDialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "mTencent", "Lcom/tencent/tauth/Tencent;", "mTencentListener", "Lcom/zjwh/android_wh_physicalfitness/mvi/login/LoginActivity$BaseUiListener;", "mWXApi", "Lcom/tencent/mm/opensdk/openapi/IWXAPI;", "passwordHidden", "vibratorManage", "Lcom/zjwh/android_wh_physicalfitness/othe/VibratorManage;", "getVibratorManage", "()Lcom/zjwh/android_wh_physicalfitness/othe/VibratorManage;", "vibratorManage$delegate", "Lkotlin/Lazy;", "viewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/login/LoginViewModel;", "getViewModel", "()Lcom/zjwh/android_wh_physicalfitness/mvi/login/LoginViewModel;", "viewModel$delegate", "applySuccess", "", "checkInfo", "getLoginPre", "getWXLoginCode", "evt", "Lcom/zjwh/android_wh_physicalfitness/entity/eventbus/WXLoginEvt;", "goLogin", "loginType", "", a.c, "initUserInfoData", "initView", "loginByQQ", "loginByWX", "loginFailed", "message", "isSwitch", "", "loginSuccess", "isRegister", "onActivityResult", "requestCode", ErrorCode.RESULT_CODE, "data", "Landroid/content/Intent;", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onDestroy", "onKeyDown", "keyCode", "event", "Landroid/view/KeyEvent;", "setLoginButtonEnabled", "enabled", "setLoginButtonLoading", "loading", "setLoginTrue", "setupPrivacyAgreement", "showCodeDialog", "error", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult$Error;", "showLoadingDialog", "text", "showLoginError", "title", "positive", "togglePasswordVisibility", "isVisible", "BaseUiListener", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLoginActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/login/LoginActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n1#1,652:1\n75#2,13:653\n65#3,16:666\n93#3,3:682\n65#3,16:685\n93#3,3:701\n*S KotlinDebug\n*F\n+ 1 LoginActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/login/LoginActivity\n*L\n81#1:653,13\n160#1:666,16\n160#1:682,3\n163#1:685,16\n163#1:701,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class LoginActivity extends BaseActivity<ActivityLoginBinding> implements LoginContract {
    private long firstClickTime;
    private GeeTestHelper geeTestHelper;
    private boolean isAgreeProtocol;

    @Nullable
    private BaseDialog mCodeDialog;

    @Nullable
    private Tencent mTencent;

    @Nullable
    private BaseUiListener mTencentListener;

    @Nullable
    private IWXAPI mWXApi;
    private boolean passwordHidden;

    /* renamed from: vibratorManage$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy vibratorManage = LazyKt.lazy(new Function0<VibratorManage>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.login.LoginActivity$vibratorManage$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final VibratorManage invoke() {
            return new VibratorManage(LoginActivity.this);
        }
    });

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/login/LoginActivity$BaseUiListener;", "Lcom/tencent/tauth/IUiListener;", "(Lcom/zjwh/android_wh_physicalfitness/mvi/login/LoginActivity;)V", "onCancel", "", "onComplete", "o", "", "onError", "uiError", "Lcom/tencent/tauth/UiError;", "onWarning", "i", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class BaseUiListener implements IUiListener {
        public BaseUiListener() {
        }

        @Override // com.tencent.tauth.IUiListener
        public void onCancel() {
        }

        @Override // com.tencent.tauth.IUiListener
        public void onComplete(@NotNull Object o) {
            Intrinsics.checkNotNullParameter(o, "o");
            try {
                String optString = ((JSONObject) o).optString("openid");
                String string = ((JSONObject) o).getString("access_token");
                LoginViewModel viewModel = LoginActivity.this.getViewModel();
                Intrinsics.checkNotNull(optString);
                Intrinsics.checkNotNull(string);
                viewModel.authorizeLogin(1, optString, string, LoginActivity.this);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }

        @Override // com.tencent.tauth.IUiListener
        public void onError(@NotNull UiError uiError) {
            Intrinsics.checkNotNullParameter(uiError, "uiError");
        }

        @Override // com.tencent.tauth.IUiListener
        public void onWarning(int i) {
        }
    }

    public LoginActivity() {
        final Function0 function0 = null;
        this.viewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(LoginViewModel.class), new Function0<ViewModelStore>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.login.LoginActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                return ComponentActivity.this.getViewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.login.LoginActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelProvider.Factory invoke() {
                return ComponentActivity.this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.login.LoginActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function02 = Function0.this;
                return (function02 == null || (creationExtras = (CreationExtras) function02.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : creationExtras;
            }
        });
    }

    private final native boolean checkInfo();

    private final native void getLoginPre();

    /* JADX INFO: Access modifiers changed from: private */
    public final native VibratorManage getVibratorManage();

    /* JADX INFO: Access modifiers changed from: private */
    public final native LoginViewModel getViewModel();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void goLogin(int loginType);

    private final native void initUserInfoData();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void loginByQQ();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void loginByWX();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void loginFailed$lambda$2(LoginActivity loginActivity, boolean z, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void loginFailed$lambda$3(LoginActivity loginActivity, boolean z, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void setLoginButtonEnabled(boolean enabled);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void setLoginButtonLoading(boolean loading);

    private final native void setupPrivacyAgreement();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void showCodeDialog(HttpResult.Error error);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void togglePasswordVisibility(boolean isVisible);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.login.LoginContract
    public native void applySuccess();

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final native void getWXLoginCode(@Nullable WXLoginEvt evt);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.login.LoginContract
    public native void loginFailed(int message, boolean isSwitch);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.login.LoginContract
    public native void loginFailed(@Nullable String message, boolean isSwitch);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.login.LoginContract
    public native void loginSuccess(boolean isRegister);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public native void onActivityResult(int requestCode, int resultCode, @Nullable Intent data);

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public native void onConfigurationChanged(@NotNull Configuration newConfig);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onDestroy();

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public native boolean onKeyDown(int keyCode, @NotNull KeyEvent event);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.login.LoginContract
    public native void setLoginTrue();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.login.LoginContract
    public native void showLoadingDialog(int text);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.login.LoginContract
    public native void showLoadingDialog(@Nullable String text);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.login.LoginContract
    public native void showLoginError(@Nullable HttpResult.Error error, @Nullable String title, int positive);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.login.LoginContract
    public native void showLoginError(@Nullable String title, @Nullable String message);
}
