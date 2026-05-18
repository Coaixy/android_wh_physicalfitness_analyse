package com.zjwh.android_wh_physicalfitness.mvi.register;

import android.text.TextUtils;
import androidx.lifecycle.ViewModel;
import com.zjwh.android_wh_physicalfitness.config.MyKey;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.utils.SPUtils;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J,\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001e2\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#J$\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u00052\b\u0010!\u001a\u0004\u0018\u00010\u0005H\u0002J\u000e\u0010'\u001a\u00020$2\u0006\u0010(\u001a\u00020\u0005J\u000e\u0010)\u001a\u00020$2\u0006\u0010*\u001a\u00020\u0005J\u000e\u0010+\u001a\u00020$2\u0006\u0010,\u001a\u00020\bJ\u000e\u0010-\u001a\u00020$2\u0006\u0010.\u001a\u00020\bJ&\u0010/\u001a\u00020$2\u001e\u00100\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u000bJ\u000e\u00101\u001a\u00020$2\u0006\u00102\u001a\u00020\u0005J\u000e\u00103\u001a\u00020$2\u0006\u0010*\u001a\u00020\u0005R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\n\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u000b0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00108F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u00108F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0012R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u00108F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012R/\u0010\u0017\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u000b0\u00108F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0012R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u00108F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0012R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00108F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0012¨\u00064"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/register/RegisterViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "_code", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "_codeErrorMessage", "_isCountdownRunning", "", "_isEnabled", "_netErrorMessage", "Lkotlin/Triple;", "", "_password", "_userName", "code", "Lkotlinx/coroutines/flow/StateFlow;", "getCode", "()Lkotlinx/coroutines/flow/StateFlow;", "codeErrorMessage", "getCodeErrorMessage", "isCountdownRunning", "isEnabled", "netErrorMessage", "getNetErrorMessage", "password", "getPassword", "userName", "getUserName", "getLoginCallback", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "Lcom/zjwh/android_wh_physicalfitness/entity/database/UserInfo;", "phoneNum", "psw", "onSuccess", "Lkotlin/Function0;", "", "setUserInfo", "userInfo", "updateCode", "newCode", "updateCodeError", "newUserName", "updateCountdownRunning", "newCountdownRunning", "updateEnabled", "newEnabled", "updateNetErrorMessage", "newMessage", "updatePassword", "newPassWord", "updateUserName", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RegisterViewModel extends ViewModel {

    @NotNull
    private final MutableStateFlow<Boolean> _isEnabled = StateFlowKt.MutableStateFlow(Boolean.TRUE);

    @NotNull
    private final MutableStateFlow<Boolean> _isCountdownRunning = StateFlowKt.MutableStateFlow(Boolean.FALSE);

    @NotNull
    private final MutableStateFlow<String> _codeErrorMessage = StateFlowKt.MutableStateFlow("");

    @NotNull
    private final MutableStateFlow<Triple<Integer, String, String>> _netErrorMessage = StateFlowKt.MutableStateFlow(null);

    @NotNull
    private final MutableStateFlow<String> _userName = StateFlowKt.MutableStateFlow("");

    @NotNull
    private final MutableStateFlow<String> _password = StateFlowKt.MutableStateFlow("");

    @NotNull
    private final MutableStateFlow<String> _code = StateFlowKt.MutableStateFlow("");

    /* JADX INFO: Access modifiers changed from: private */
    public final void setUserInfo(UserInfo userInfo, String phoneNum, String psw) {
        userInfo.setUsername(phoneNum);
        userInfo.setPsw(psw);
        userInfo.setLogout(true);
        UserManager.getInstance().setUserInfo(userInfo);
    }

    @NotNull
    public final StateFlow<String> getCode() {
        return this._code;
    }

    @NotNull
    public final StateFlow<String> getCodeErrorMessage() {
        return this._codeErrorMessage;
    }

    @NotNull
    public final HttpCallback<UserInfo> getLoginCallback(@NotNull final String phoneNum, @NotNull final String psw, @NotNull final Function0<Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(phoneNum, "phoneNum");
        Intrinsics.checkNotNullParameter(psw, "psw");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        return new HttpCallback<UserInfo>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.register.RegisterViewModel$getLoginCallback$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                MutableStateFlow mutableStateFlow;
                MutableStateFlow mutableStateFlow2;
                mutableStateFlow = RegisterViewModel.this._isEnabled;
                mutableStateFlow.setValue(Boolean.TRUE);
                if (code != 10111) {
                    mutableStateFlow2 = RegisterViewModel.this._netErrorMessage;
                    mutableStateFlow2.setValue(new Triple(Integer.valueOf(code), message, data));
                } else {
                    RegisterViewModel registerViewModel = RegisterViewModel.this;
                    if (message == null) {
                        message = "验证码错误";
                    }
                    registerViewModel.updateCodeError(message);
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                MutableStateFlow mutableStateFlow;
                mutableStateFlow = RegisterViewModel.this._isEnabled;
                mutableStateFlow.setValue(Boolean.TRUE);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable UserInfo result) {
                MutableStateFlow mutableStateFlow;
                if (result != null) {
                    if (TextUtils.isEmpty(result.getToken())) {
                        Utils.errDataCollection(20001, "");
                    }
                    SPUtils.setParam(MyKey.HTTP_TOKEN, result.getToken());
                    SPUtils.setParam(MyKey.HTTP_UID, Integer.valueOf(result.getUid()));
                    RegisterViewModel.this.setUserInfo(result, phoneNum, psw);
                    mutableStateFlow = RegisterViewModel.this._isEnabled;
                    mutableStateFlow.setValue(Boolean.TRUE);
                    onSuccess.invoke();
                }
            }
        };
    }

    @NotNull
    public final StateFlow<Triple<Integer, String, String>> getNetErrorMessage() {
        return this._netErrorMessage;
    }

    @NotNull
    public final StateFlow<String> getPassword() {
        return this._password;
    }

    @NotNull
    public final StateFlow<String> getUserName() {
        return this._userName;
    }

    @NotNull
    public final StateFlow<Boolean> isCountdownRunning() {
        return this._isCountdownRunning;
    }

    @NotNull
    public final StateFlow<Boolean> isEnabled() {
        return this._isEnabled;
    }

    public final void updateCode(@NotNull String newCode) {
        Intrinsics.checkNotNullParameter(newCode, "newCode");
        this._code.setValue(newCode);
    }

    public final void updateCodeError(@NotNull String newUserName) {
        Intrinsics.checkNotNullParameter(newUserName, "newUserName");
        this._codeErrorMessage.setValue(newUserName);
    }

    public final void updateCountdownRunning(boolean newCountdownRunning) {
        this._isCountdownRunning.setValue(Boolean.valueOf(newCountdownRunning));
    }

    public final void updateEnabled(boolean newEnabled) {
        this._isEnabled.setValue(Boolean.valueOf(newEnabled));
    }

    public final void updateNetErrorMessage(@Nullable Triple<Integer, String, String> newMessage) {
        this._netErrorMessage.setValue(newMessage);
        updateCodeError("");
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
