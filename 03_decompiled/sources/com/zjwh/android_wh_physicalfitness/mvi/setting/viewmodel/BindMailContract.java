package com.zjwh.android_wh_physicalfitness.mvi.setting.viewmodel;

import android.content.Context;
import android.os.Bundle;
import com.zjwh.android_wh_physicalfitness.common.IBasePresenter;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0006"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/setting/viewmodel/BindMailContract;", "", "()V", "IPresenter", "IView", "NetCallback", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class BindMailContract {

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\n\u001a\u00020\u000bH&J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u000eH&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000eH&¨\u0006\u0011"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/setting/viewmodel/BindMailContract$IPresenter;", "Lcom/zjwh/android_wh_physicalfitness/common/IBasePresenter;", "bindMail", "", "context", "Landroid/content/Context;", "mail", "", "code", "getMailCode", "getStatus", "", "initExtra", "bundle", "Landroid/os/Bundle;", "onSaveInstanceState", "outState", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface IPresenter extends IBasePresenter {
        void bindMail(@NotNull Context context, @NotNull String mail, @NotNull String code);

        void getMailCode(@NotNull Context context, @NotNull String mail);

        int getStatus();

        void initExtra(@Nullable Bundle bundle);

        void onSaveInstanceState(@NotNull Bundle outState);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0007H&¨\u0006\r"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/setting/viewmodel/BindMailContract$IView;", "", "bindMailSuccess", "", "dismissLoadingDialog", "onBindError", "message", "", "onCodeFailed", "onCodeSuccess", "showExtraError", "showLoadingDialog", "text", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface IView {
        void bindMailSuccess();

        void dismissLoadingDialog();

        void onBindError(@NotNull String message);

        void onCodeFailed(@NotNull String message);

        void onCodeSuccess();

        void showExtraError();

        void showLoadingDialog(@NotNull String text);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&¨\u0006\b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/setting/viewmodel/BindMailContract$NetCallback;", "", "onError", "", "message", "", "onFinish", "onSuccess", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface NetCallback {
        void onError(@NotNull String message);

        void onFinish();

        void onSuccess();
    }
}
