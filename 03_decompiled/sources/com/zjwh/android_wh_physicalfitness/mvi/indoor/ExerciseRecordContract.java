package com.zjwh.android_wh_physicalfitness.mvi.indoor;

import android.content.Context;
import com.alipay.sdk.widget.d;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.common.IBasePresenter;
import com.zjwh.android_wh_physicalfitness.entity.UploadFormatEntity;
import com.zjwh.android_wh_physicalfitness.entity.homepage.SemesterInfo;
import com.zjwh.android_wh_physicalfitness.entity.sport.ExerciseRecordBean;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRecordContract;", "", "()V", "ExerciseRecordCallback", "IModel", "IPresenter", "IView", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExerciseRecordContract {

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0016\u0010\u0007\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&¨\u0006\u000b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRecordContract$ExerciseRecordCallback;", "", "onError", "", "error", "", "onFinish", "onSuccess", "list", "", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/ExerciseRecordBean;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface ExerciseRecordCallback {
        void onError(@NotNull String error);

        void onFinish();

        void onSuccess(@NotNull List<ExerciseRecordBean> list);
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J\u0019\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRecordContract$IModel;", "", "distinctData", "", "list", "", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/ExerciseRecordBean;", "getLocalRecord", "isAll", "", br.f.L, "Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRecordContract$ExerciseRecordCallback;", "getSportRecord", "Lcom/zjwh/android_wh_physicalfitness/entity/UploadFormatEntity;", "timestamp", "", "(Ljava/lang/Long;)Lcom/zjwh/android_wh_physicalfitness/entity/UploadFormatEntity;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface IModel {
        void distinctData(@NotNull List<ExerciseRecordBean> list);

        void getLocalRecord(boolean isAll, @NotNull ExerciseRecordCallback callback);

        @Nullable
        UploadFormatEntity getSportRecord(@Nullable Long timestamp);
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u001c\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\rH&J\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H&¢\u0006\u0002\u0010\u0012J\b\u0010\u0013\u001a\u00020\u000bH&J\b\u0010\u0014\u001a\u00020\u000bH&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0018H&¨\u0006\u0019"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRecordContract$IPresenter;", "Lcom/zjwh/android_wh_physicalfitness/common/IBasePresenter;", "addSemesterData", "", "clickSingleSemester", "bean", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/SemesterInfo;", "context", "Landroid/content/Context;", "getData", "needLoading", "", "getSemesterList", "", "getSportRecord", "Lcom/zjwh/android_wh_physicalfitness/entity/UploadFormatEntity;", "timestamp", "", "(Ljava/lang/Long;)Lcom/zjwh/android_wh_physicalfitness/entity/UploadFormatEntity;", "isFirstPage", "isHasMore", "refreshData", "setRequestType", "requestType", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface IPresenter extends IBasePresenter {
        void addSemesterData();

        void clickSingleSemester(@Nullable SemesterInfo bean, @Nullable Context context);

        void getData(boolean needLoading);

        @Nullable
        List<SemesterInfo> getSemesterList();

        @Nullable
        UploadFormatEntity getSportRecord(@Nullable Long timestamp);

        boolean isFirstPage();

        boolean isHasMore();

        void refreshData(boolean needLoading);

        void setRequestType(int requestType);
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u001a\u0010\u0005\u001a\u00020\u00032\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000bH&J\u0016\u0010\u000e\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0007H&J\b\u0010\u0010\u001a\u00020\u0003H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H&J\b\u0010\u0014\u001a\u00020\u0003H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H&¨\u0006\u0016"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRecordContract$IView;", "", "clickSingleSemester", "", "dismissLoading", "refreshDrawerData", "list", "", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/SemesterInfo;", "removeMoreItem", "hasMore", "", "setRefresh", d.n, "showData", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/ExerciseRecordBean;", "showEmpty", "showFirstError", "error", "", "showLoading", "showMoreError", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface IView {
        void clickSingleSemester();

        void dismissLoading();

        void refreshDrawerData(@Nullable List<? extends SemesterInfo> list);

        void removeMoreItem(boolean hasMore);

        void setRefresh(boolean refresh);

        void showData(@NotNull List<ExerciseRecordBean> list);

        void showEmpty();

        void showFirstError(@NotNull String error);

        void showLoading();

        void showMoreError(@NotNull String error);
    }
}
