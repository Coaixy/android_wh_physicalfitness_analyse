package com.zjwh.android_wh_physicalfitness.mvi.indoor;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.ViewModelKt;
import com.zjwh.android_wh_physicalfitness.common.BasePImpl;
import com.zjwh.android_wh_physicalfitness.entity.VideoListBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.httpmanager.utils.okDownLoadFile.OkDownUtil;
import com.zjwh.android_wh_physicalfitness.httpmanager.utils.okDownLoadFile.OkDownUtilListener;
import com.zjwh.android_wh_physicalfitness.mvi.indoor.VideoListContract;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0002\u0010\u0005J(\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0016¨\u0006\u0012"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/VideoListPImpl;", "Lcom/zjwh/android_wh_physicalfitness/common/BasePImpl;", "Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/VideoListContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/VideoListContract$IPresenter;", "view", "(Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/VideoListContract$IView;)V", "downloadVideo", "", "activity", "Landroid/app/Activity;", "downloadUrl", "", "saveFilePath", "position", "", "getData", "weakReference", "Landroid/content/Context;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class VideoListPImpl extends BasePImpl<VideoListContract.IView> implements VideoListContract.IPresenter {
    /* JADX WARN: Multi-variable type inference failed */
    public VideoListPImpl(@NotNull VideoListContract.IView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.mView = view;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.VideoListContract.IPresenter
    public void downloadVideo(@NotNull Activity activity, @NotNull String downloadUrl, @NotNull final String saveFilePath, final int position) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        Intrinsics.checkNotNullParameter(saveFilePath, "saveFilePath");
        new OkDownUtil(activity, new OkDownUtilListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.indoor.VideoListPImpl$downloadVideo$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.utils.okDownLoadFile.OkDownUtilListener
            public void downComplete() {
                Object obj;
                obj = ((BasePImpl) VideoListPImpl.this).mView;
                VideoListContract.IView iView = (VideoListContract.IView) obj;
                if (iView != null) {
                    iView.downloadVideoSuccess(saveFilePath);
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.utils.okDownLoadFile.OkDownUtilListener
            public void fail() {
                Object obj;
                obj = ((BasePImpl) VideoListPImpl.this).mView;
                VideoListContract.IView iView = (VideoListContract.IView) obj;
                if (iView != null) {
                    iView.downloadVideoError();
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.utils.okDownLoadFile.OkDownUtilListener
            public void fileSizeListener(int size) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.utils.okDownLoadFile.OkDownUtilListener
            public void progress(int progress) {
                Object obj;
                obj = ((BasePImpl) VideoListPImpl.this).mView;
                VideoListContract.IView iView = (VideoListContract.IView) obj;
                if (iView != null) {
                    iView.showProgress(progress, position);
                }
            }
        }).downLoadFile(downloadUrl, new File(saveFilePath));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.VideoListContract.IPresenter
    public void getData(@NotNull Context weakReference) {
        Intrinsics.checkNotNullParameter(weakReference, "weakReference");
        FlowKt.launchIn(CommonApiManager.INSTANCE.getIndoorVideoList(new HttpCallback<List<? extends VideoListBean>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.indoor.VideoListPImpl$getData$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public /* bridge */ /* synthetic */ void onSuccess(List<? extends VideoListBean> list) {
                onSuccess2((List<VideoListBean>) list);
            }

            /* renamed from: onSuccess, reason: avoid collision after fix types in other method */
            public void onSuccess2(@Nullable List<VideoListBean> result) {
                Object obj;
                if (result == null || !(!result.isEmpty())) {
                    return;
                }
                obj = ((BasePImpl) VideoListPImpl.this).mView;
                VideoListContract.IView iView = (VideoListContract.IView) obj;
                if (iView != null) {
                    iView.showVideoList(result);
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }
}
