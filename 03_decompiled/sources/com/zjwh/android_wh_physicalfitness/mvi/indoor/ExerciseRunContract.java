package com.zjwh.android_wh_physicalfitness.mvi.indoor;

import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.view.View;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.zjwh.android_wh_physicalfitness.common.IBasePresenter;
import com.zjwh.android_wh_physicalfitness.entity.UploadFormatEntity;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRunContract;", "", "()V", "IPresenter", "IView", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExerciseRunContract {

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\n\u0010\b\u001a\u0004\u0018\u00010\tH&J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007H&J\b\u0010\r\u001a\u00020\u0003H&J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H&J\b\u0010\u0011\u001a\u00020\u0007H&J\b\u0010\u0012\u001a\u00020\u0007H&J\b\u0010\u0013\u001a\u00020\u0007H&J\b\u0010\u0014\u001a\u00020\u0007H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0010H&J\b\u0010\u0017\u001a\u00020\u0003H&J\b\u0010\u0018\u001a\u00020\u0003H&J\b\u0010\u0019\u001a\u00020\u0003H&J\b\u0010\u001a\u001a\u00020\u0003H&¨\u0006\u001b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRunContract$IPresenter;", "Lcom/zjwh/android_wh_physicalfitness/common/IBasePresenter;", "bindLocService", "", "changePause", "finishSport", "isForce", "", "getRunData", "Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunDataEntity;", "getSportRecord", "Lcom/zjwh/android_wh_physicalfitness/entity/UploadFormatEntity;", "isUpload", "giveUpSportRecord", "initExtra", "bundle", "Landroid/os/Bundle;", "initSportData", "isFinish", "isPause", "isReach", "onSaveInstanceState", "outState", "removeSportRecord", "setLocIsOpen", "setServiceValid", "unbindLocService", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface IPresenter extends IBasePresenter {
        void bindLocService();

        void changePause();

        void finishSport(boolean isForce);

        @Nullable
        RunDataEntity getRunData();

        @NotNull
        UploadFormatEntity getSportRecord(boolean isUpload);

        void giveUpSportRecord();

        void initExtra(@Nullable Bundle bundle);

        boolean initSportData();

        boolean isFinish();

        boolean isPause();

        boolean isReach();

        void onSaveInstanceState(@NotNull Bundle outState);

        void removeSportRecord();

        void setLocIsOpen();

        void setServiceValid();

        void unbindLocService();
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J \u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016H&J\b\u0010\u0017\u001a\u00020\u0003H&J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0013H&J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0013H&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0013H&J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0013H&J\b\u0010\u001c\u001a\u00020\u0003H&J\b\u0010\u001d\u001a\u00020\u0003H&J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\u001f\u001a\u00020\u0003H&J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\nH&¨\u0006\""}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRunContract$IView;", "", "bindLocService", "", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "locationConn", "Landroid/content/ServiceConnection;", "changeStep", "step", "", "changeTime", CrashHianalyticsData.TIME, "", "dismissLoadingDialog", "hideKeepOnBtn", "saveSportRecord", "showConfirmDialog", "title", "", "message", "onClickListener", "Landroid/view/View$OnClickListener;", "showExtraError", "showGiveUpTip", "showLoadingDialog", "showNotReachTip", "showPauseTimeTip", "showTimeDown", "showWarning", "unbindLocService", "uploadSuccess", "vibratorPhone", a.Q0, "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface IView {
        void bindLocService(@NotNull Intent intent, @NotNull ServiceConnection locationConn);

        void changeStep(int step);

        void changeTime(long time);

        void dismissLoadingDialog();

        void hideKeepOnBtn();

        void saveSportRecord();

        void showConfirmDialog(@NotNull String title, @NotNull String message, @NotNull View.OnClickListener onClickListener);

        void showExtraError();

        void showGiveUpTip(@NotNull String message);

        void showLoadingDialog(@NotNull String message);

        void showNotReachTip(@NotNull String message);

        void showPauseTimeTip(@NotNull String message);

        void showTimeDown();

        void showWarning();

        void unbindLocService(@NotNull ServiceConnection locationConn);

        void uploadSuccess();

        void vibratorPhone(int count);
    }
}
