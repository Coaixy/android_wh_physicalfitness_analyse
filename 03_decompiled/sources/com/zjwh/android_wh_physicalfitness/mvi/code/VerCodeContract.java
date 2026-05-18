package com.zjwh.android_wh_physicalfitness.mvi.code;

import android.content.Context;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.common.IBasePresenter;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.xutils.common.Callback;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/code/VerCodeContract;", "", "()V", "CodeCallback", "IModel", "IPresenter", "IView", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class VerCodeContract {

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/code/VerCodeContract$CodeCallback;", "", "onFailed", "", "message", "", "onSuccess", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface CodeCallback {
        void onFailed(@NotNull String message);

        void onSuccess();
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH&¨\u0006\r"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/code/VerCodeContract$IModel;", "", "requestVerCode", "Lorg/xutils/common/Callback$Cancelable;", "context", "Landroid/content/Context;", "phoneNum", "", "type", "", Constant.MAP_KEY_UUID, br.f.L, "Lcom/zjwh/android_wh_physicalfitness/mvi/code/VerCodeContract$CodeCallback;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface IModel {
        @NotNull
        Callback.Cancelable requestVerCode(@NotNull Context context, @NotNull String phoneNum, int type, @NotNull String uuid, @NotNull CodeCallback callback);
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J \u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/code/VerCodeContract$IPresenter;", "Lcom/zjwh/android_wh_physicalfitness/common/IBasePresenter;", "dismissGt3", "", "onConfigurationChanged", "requestVerCode", "context", "Landroid/content/Context;", "phoneNum", "", "type", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface IPresenter extends IBasePresenter {
        void dismissGt3();

        void onConfigurationChanged();

        void requestVerCode(@NotNull Context context, @NotNull String phoneNum, int type);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/code/VerCodeContract$IView;", "", "onCodeFailed", "", "message", "", "onCodeSuccess", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface IView {
        void onCodeFailed(@NotNull String message);

        void onCodeSuccess();
    }
}
