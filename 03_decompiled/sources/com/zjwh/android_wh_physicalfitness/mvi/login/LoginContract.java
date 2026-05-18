package com.zjwh.android_wh_physicalfitness.mvi.login;

import androidx.annotation.StringRes;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0018\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u001a\u0010\u0005\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\n2\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\tH&J\b\u0010\r\u001a\u00020\u0003H&J\u0012\u0010\u000e\u001a\u00020\u00032\b\b\u0001\u0010\u000f\u001a\u00020\u0007H&J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\nH&J$\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0014\u001a\u00020\u0007H&J\u001c\u0010\u0010\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\nH&¨\u0006\u0015"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/login/LoginContract;", "", "applySuccess", "", "dismissLoadingDialog", "loginFailed", "message", "", "isSwitch", "", "", "loginSuccess", "isRegister", "setLoginTrue", "showLoadingDialog", "text", "showLoginError", "error", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult$Error;", "title", "positive", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface LoginContract {
    void applySuccess();

    void dismissLoadingDialog();

    void loginFailed(int message, boolean isSwitch);

    void loginFailed(@Nullable String message, boolean isSwitch);

    void loginSuccess(boolean isRegister);

    void setLoginTrue();

    void showLoadingDialog(@StringRes int text);

    void showLoadingDialog(@Nullable String text);

    void showLoginError(@Nullable HttpResult.Error error, @Nullable String title, int positive);

    void showLoginError(@Nullable String title, @Nullable String message);
}
