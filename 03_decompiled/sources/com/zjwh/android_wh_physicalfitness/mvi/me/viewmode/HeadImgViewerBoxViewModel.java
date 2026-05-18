package com.zjwh.android_wh_physicalfitness.mvi.me.viewmode;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.mine.EventSimple;
import com.zjwh.android_wh_physicalfitness.entity.mine.ImgViewerBoxBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.net.DiscoveryApiManager;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u0014J\u001c\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u0014J0\u0010\u0016\u001a\u00020\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00100\u00172\u0014\u0010\u0019\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00100\u0017J2\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001c2\u0014\u0010\u0013\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00100\u00172\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u0014R \u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/HeadImgViewerBoxViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "borderImageUrl", "Landroidx/lifecycle/MutableLiveData;", "", "getBorderImageUrl", "()Landroidx/lifecycle/MutableLiveData;", "setBorderImageUrl", "(Landroidx/lifecycle/MutableLiveData;)V", "mImgPath", "getMImgPath", "()Ljava/lang/String;", "setMImgPath", "(Ljava/lang/String;)V", "addHeadImage", "", "componentsId", "", "onSuccess", "Lkotlin/Function0;", "deleteHeadImage", "getHeadImageList", "Lkotlin/Function1;", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/ImgViewerBoxBean;", "onError", "uploadFile", "imgFile", "Ljava/io/File;", "onFinished", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class HeadImgViewerBoxViewModel extends ViewModel {

    @NotNull
    private MutableLiveData<String> borderImageUrl = new MutableLiveData<>();

    @NotNull
    private String mImgPath = "";

    public final void addHeadImage(int componentsId, @NotNull final Function0<Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        FlowKt.launchIn(DiscoveryApiManager.INSTANCE.addHeadImage(componentsId, new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.HeadImgViewerBoxViewModel$addHeadImage$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                if (message != null) {
                    AppExtendKt.toast(message);
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
                onSuccess.invoke();
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    public final void deleteHeadImage(int componentsId, @NotNull final Function0<Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        FlowKt.launchIn(DiscoveryApiManager.INSTANCE.deleteHeadImage(componentsId, new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.HeadImgViewerBoxViewModel$deleteHeadImage$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                if (message != null) {
                    AppExtendKt.toast(message);
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
                onSuccess.invoke();
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    @NotNull
    public final MutableLiveData<String> getBorderImageUrl() {
        return this.borderImageUrl;
    }

    public final void getHeadImageList(@NotNull final Function1<? super ImgViewerBoxBean, Unit> onSuccess, @NotNull final Function1<? super String, Unit> onError) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        FlowKt.launchIn(DiscoveryApiManager.INSTANCE.getHeadImageList(new HttpCallback<ImgViewerBoxBean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.HeadImgViewerBoxViewModel$getHeadImageList$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                onError.invoke(message);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable ImgViewerBoxBean result) {
                if (result != null) {
                    onSuccess.invoke(result);
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    @NotNull
    public final String getMImgPath() {
        return this.mImgPath;
    }

    public final void setBorderImageUrl(@NotNull MutableLiveData<String> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.borderImageUrl = mutableLiveData;
    }

    public final void setMImgPath(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mImgPath = str;
    }

    public final void uploadFile(@NotNull File imgFile, @NotNull final Function1<? super String, Unit> onSuccess, @NotNull final Function0<Unit> onFinished) {
        Intrinsics.checkNotNullParameter(imgFile, "imgFile");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFinished, "onFinished");
        FlowKt.launchIn(CommonApiManager.INSTANCE.uploadHeadImg(imgFile, 1, new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.HeadImgViewerBoxViewModel$uploadFile$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                ToastUtil.showSuccessToast(message, false);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                onFinished.invoke();
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
                try {
                    ToastUtil.show(R.string.msg_head_upload_success);
                    onSuccess.invoke("");
                    EventBus.getDefault().post(new EventSimple(18, null));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }
}
