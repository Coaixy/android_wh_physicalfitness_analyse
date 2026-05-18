package com.zjwh.android_wh_physicalfitness.mvi.login;

import android.text.TextUtils;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.netease.nis.util.EnvHelper;
import com.umeng.analytics.pro.aw;
import com.zjwh.android_wh_physicalfitness.config.MyKey;
import com.zjwh.android_wh_physicalfitness.config.SpKey;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.entity.thirdlogin.BindInfoBean;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.utils.SPUtils;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\"\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u001c0 J\u000e\u0010!\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u0005J\u000e\u0010#\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\u0005J\u000e\u0010%\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020\u0005R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\t8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u000bR\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\t8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u000b¨\u0006'"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/login/BindPhoneViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "_code", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "_password", "_userName", "code", "Lkotlinx/coroutines/flow/StateFlow;", "getCode", "()Lkotlinx/coroutines/flow/StateFlow;", "isUserBind", "", "()Z", "setUserBind", "(Z)V", "mBindInfoBean", "Lcom/zjwh/android_wh_physicalfitness/entity/thirdlogin/BindInfoBean;", "getMBindInfoBean", "()Lcom/zjwh/android_wh_physicalfitness/entity/thirdlogin/BindInfoBean;", "setMBindInfoBean", "(Lcom/zjwh/android_wh_physicalfitness/entity/thirdlogin/BindInfoBean;)V", "password", "getPassword", "userName", "getUserName", "login", "", aw.m, "Lcom/zjwh/android_wh_physicalfitness/entity/database/UserInfo;", "loginSuccess", "Lkotlin/Function1;", "updateCode", "newCode", "updatePassword", "newPassWord", "updateUserName", "newUserName", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class BindPhoneViewModel extends ViewModel {
    private boolean isUserBind;

    @Nullable
    private BindInfoBean mBindInfoBean;

    @NotNull
    private final MutableStateFlow<String> _userName = StateFlowKt.MutableStateFlow("");

    @NotNull
    private final MutableStateFlow<String> _password = StateFlowKt.MutableStateFlow("");

    @NotNull
    private final MutableStateFlow<String> _code = StateFlowKt.MutableStateFlow("");

    @NotNull
    public final StateFlow<String> getCode() {
        return this._code;
    }

    @Nullable
    public final BindInfoBean getMBindInfoBean() {
        return this.mBindInfoBean;
    }

    @NotNull
    public final StateFlow<String> getPassword() {
        return this._password;
    }

    @NotNull
    public final StateFlow<String> getUserName() {
        return this._userName;
    }

    /* renamed from: isUserBind, reason: from getter */
    public final boolean getIsUserBind() {
        return this.isUserBind;
    }

    public final void login(@NotNull UserInfo user, @NotNull Function1<? super Boolean, Unit> loginSuccess) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(loginSuccess, "loginSuccess");
        if (UserManager.getInstance().getUserInfo() != null) {
            user.setPsw(UserManager.getInstance().getUserInfo().getPsw());
        }
        if (TextUtils.isEmpty(user.getToken())) {
            Utils.errDataCollection(20001, "");
        }
        SPUtils.setParam(MyKey.HTTP_TOKEN, user.getToken());
        SPUtils.setParam(MyKey.HTTP_UID, Integer.valueOf(user.getUid()));
        UserManager.getInstance().setUserInfo(user);
        CommonApiManager.INSTANCE.getEmitSenseData(new Function2<String, Integer, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.login.BindPhoneViewModel$login$1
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
                    FlowKt.launchIn(CommonApiManager.getKeepReceipt$default(commonApiManager, str, 1, 0, null, i, 12, null), ViewModelKt.getViewModelScope(BindPhoneViewModel.this));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        });
        EnvHelper.setUserInfo(String.valueOf(user.getUid()), "", "");
        UserManager.getInstance().removeUserById(0);
        SPUtils.removeParam(SpKey.SP_KEY_RUN_CAMPUS);
        SPUtils.removeParam(SpKey.SP_KEY_RUN_UNID);
        loginSuccess.invoke(Boolean.valueOf(user.isRegisted()));
    }

    public final void setMBindInfoBean(@Nullable BindInfoBean bindInfoBean) {
        this.mBindInfoBean = bindInfoBean;
    }

    public final void setUserBind(boolean z) {
        this.isUserBind = z;
    }

    public final void updateCode(@NotNull String newCode) {
        Intrinsics.checkNotNullParameter(newCode, "newCode");
        this._code.setValue(newCode);
    }

    public final void updatePassword(@NotNull String newPassWord) {
        Intrinsics.checkNotNullParameter(newPassWord, "newPassWord");
        this._password.setValue(newPassWord);
    }

    public final void updateUserName(@NotNull String newUserName) {
        Intrinsics.checkNotNullParameter(newUserName, "newUserName");
        this._userName.setValue(newUserName);
    }
}
