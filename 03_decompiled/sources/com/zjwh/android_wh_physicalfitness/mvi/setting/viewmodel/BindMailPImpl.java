package com.zjwh.android_wh_physicalfitness.mvi.setting.viewmodel;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.ViewModelKt;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BasePImpl;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.setting.viewmodel.BindMailContract;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0016B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0002\u0010\u0005J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0018\u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u0010\u001a\u00020\u0007H\u0016J\u0012\u0010\u0011\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0013H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/setting/viewmodel/BindMailPImpl;", "Lcom/zjwh/android_wh_physicalfitness/common/BasePImpl;", "Lcom/zjwh/android_wh_physicalfitness/mvi/setting/viewmodel/BindMailContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/mvi/setting/viewmodel/BindMailContract$IPresenter;", "view", "(Lcom/zjwh/android_wh_physicalfitness/mvi/setting/viewmodel/BindMailContract$IView;)V", "mStatus", "", "bindMail", "", "context", "Landroid/content/Context;", "mail", "", "code", "getMailCode", "getStatus", "initExtra", "bundle", "Landroid/os/Bundle;", "onSaveInstanceState", "outState", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class BindMailPImpl extends BasePImpl<BindMailContract.IView> implements BindMailContract.IPresenter {

    @NotNull
    public static final String EXTRA_STATUS = "extra_status";
    public static final int REQUEST_CODE = 1000;
    private int mStatus;

    /* JADX WARN: Multi-variable type inference failed */
    public BindMailPImpl(@NotNull BindMailContract.IView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.mStatus = -1;
        this.mView = view;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.setting.viewmodel.BindMailContract.IPresenter
    public void bindMail(@NotNull Context context, @NotNull final String mail, @NotNull String code) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mail, "mail");
        Intrinsics.checkNotNullParameter(code, "code");
        BindMailContract.IView iView = (BindMailContract.IView) this.mView;
        if (iView != null) {
            String string = context.getString(R.string.txt_loading);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            iView.showLoadingDialog(string);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("email", mail);
        jSONObject.put("code", code);
        CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        FlowKt.launchIn(commonApiManager.bindMailAccount(jSONObject2, new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.setting.viewmodel.BindMailPImpl$bindMail$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code2, @Nullable String message, @Nullable String data) {
                Object obj;
                obj = ((BasePImpl) this).mView;
                BindMailContract.IView iView2 = (BindMailContract.IView) obj;
                if (iView2 != null) {
                    if (message == null) {
                        message = "";
                    }
                    iView2.onCodeFailed(message);
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                Object obj;
                obj = ((BasePImpl) this).mView;
                BindMailContract.IView iView2 = (BindMailContract.IView) obj;
                if (iView2 != null) {
                    iView2.dismissLoadingDialog();
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
                Object obj;
                UserInfo userInfo = UserManager.getInstance().getUserInfo();
                userInfo.setActivateEmail(true);
                userInfo.setEmail(mail);
                UserManager.getInstance().setUserInfo(userInfo);
                obj = ((BasePImpl) this).mView;
                BindMailContract.IView iView2 = (BindMailContract.IView) obj;
                if (iView2 != null) {
                    iView2.bindMailSuccess();
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.setting.viewmodel.BindMailContract.IPresenter
    public void getMailCode(@NotNull Context context, @NotNull final String mail) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mail, "mail");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("email", mail);
        CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        FlowKt.launchIn(commonApiManager.getMailCode(jSONObject2, new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.setting.viewmodel.BindMailPImpl$getMailCode$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                Object obj;
                obj = ((BasePImpl) this).mView;
                BindMailContract.IView iView = (BindMailContract.IView) obj;
                if (iView != null) {
                    if (message == null) {
                        message = "";
                    }
                    iView.onCodeFailed(message);
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
                Object obj;
                UserInfo userInfo = UserManager.getInstance().getUserInfo();
                userInfo.setEmail(mail);
                UserManager.getInstance().setUserInfo(userInfo);
                obj = ((BasePImpl) this).mView;
                BindMailContract.IView iView = (BindMailContract.IView) obj;
                if (iView != null) {
                    iView.onCodeSuccess();
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.setting.viewmodel.BindMailContract.IPresenter
    /* renamed from: getStatus, reason: from getter */
    public int getMStatus() {
        return this.mStatus;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.setting.viewmodel.BindMailContract.IPresenter
    public void initExtra(@Nullable Bundle bundle) {
        if (bundle != null) {
            this.mStatus = bundle.getInt(EXTRA_STATUS, -1);
            return;
        }
        BindMailContract.IView iView = (BindMailContract.IView) this.mView;
        if (iView != null) {
            iView.showExtraError();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.setting.viewmodel.BindMailContract.IPresenter
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putInt(EXTRA_STATUS, this.mStatus);
    }
}
