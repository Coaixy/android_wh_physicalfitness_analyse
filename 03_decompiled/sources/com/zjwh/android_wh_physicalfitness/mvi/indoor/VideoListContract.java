package com.zjwh.android_wh_physicalfitness.mvi.indoor;

import android.app.Activity;
import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.zjwh.android_wh_physicalfitness.common.IBasePresenter;
import com.zjwh.android_wh_physicalfitness.entity.VideoListBean;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/VideoListContract;", "", "()V", "IPresenter", "IView", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class VideoListContract {

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u000e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/VideoListContract$IPresenter;", "Lcom/zjwh/android_wh_physicalfitness/common/IBasePresenter;", "downloadVideo", "", "activity", "Landroid/app/Activity;", "downloadUrl", "", "saveFilePath", "position", "", "getData", "weakReference", "Landroid/content/Context;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface IPresenter extends IBasePresenter {
        void downloadVideo(@NotNull Activity activity, @NotNull String downloadUrl, @NotNull String saveFilePath, int position);

        void getData(@NotNull Context weakReference);
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH&J\u0016\u0010\f\u001a\u00020\u00032\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH&¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/VideoListContract$IView;", "", "downloadVideoError", "", "downloadVideoSuccess", "saveFilePath", "", "showError", "showProgress", NotificationCompat.CATEGORY_PROGRESS, "", "position", "showVideoList", "list", "", "Lcom/zjwh/android_wh_physicalfitness/entity/VideoListBean;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface IView {
        void downloadVideoError();

        void downloadVideoSuccess(@NotNull String saveFilePath);

        void showError();

        void showProgress(int progress, int position);

        void showVideoList(@NotNull List<VideoListBean> list);
    }
}
