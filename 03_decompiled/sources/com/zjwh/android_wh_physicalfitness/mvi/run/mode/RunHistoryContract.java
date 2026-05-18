package com.zjwh.android_wh_physicalfitness.mvi.run.mode;

import android.content.Context;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.common.IBasePresenter;
import com.zjwh.android_wh_physicalfitness.entity.AllSemesterRunInfo;
import com.zjwh.android_wh_physicalfitness.entity.SingleSemesterRunInfo;
import com.zjwh.android_wh_physicalfitness.entity.UploadFormatEntity;
import com.zjwh.android_wh_physicalfitness.entity.homepage.SemesterInfo;
import com.zjwh.android_wh_physicalfitness.entity.sport.RunHistoryBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/RunHistoryContract;", "", "()V", "IPresenter", "IView", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunHistoryContract {

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\fH&J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eH&J2\u0010\u000f\u001a$\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0004\u0012\u00020\f\u0018\u00010\u00102\u0006\u0010\u0014\u001a\u00020\fH&J\b\u0010\u0015\u001a\u00020\fH&J\b\u0010\u0016\u001a\u00020\u0017H&J\b\u0010\u0018\u001a\u00020\u0013H&J\u0018\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\fH&J\b\u0010\u001f\u001a\u00020\u0013H&¨\u0006 "}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/RunHistoryContract$IPresenter;", "Lcom/zjwh/android_wh_physicalfitness/common/IBasePresenter;", "addSemesterData", "", "clickSingleSemester", "bean", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/SemesterInfo;", "context", "Landroid/content/Context;", "getFlag", "", "getPageNum", "", "getSemesterList", "", "getSportRecord", "Lkotlin/Triple;", "Lcom/zjwh/android_wh_physicalfitness/entity/UploadFormatEntity;", "Lkotlin/Pair;", "", "recordId", "getSportType", "getUuId", "", "isHasMore", "loadData", "needLoading", "refreshData", "requestHistoryList", "setRequestType", "requestType", "showMoreType", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface IPresenter extends IBasePresenter {
        void addSemesterData();

        void clickSingleSemester(@NotNull SemesterInfo bean, @NotNull Context context);

        long getFlag();

        int getPageNum();

        @NotNull
        List<SemesterInfo> getSemesterList();

        @Nullable
        Triple<UploadFormatEntity, Pair<Boolean, Boolean>, Integer> getSportRecord(int recordId);

        int getSportType();

        @NotNull
        String getUuId();

        boolean isHasMore();

        void loadData(boolean needLoading, @NotNull Context context);

        void refreshData(boolean needLoading, @NotNull Context context);

        void requestHistoryList(@NotNull Context context);

        void setRequestType(int requestType);

        boolean showMoreType();
    }

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\u0018\u0010\t\u001a\u00020\u00032\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0005H&J\u0012\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H&J\b\u0010\u0012\u001a\u00020\u0003H&J\u0012\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H&J\b\u0010\u0016\u001a\u00020\u0003H&J\b\u0010\u0017\u001a\u00020\u0003H&J \u0010\u0018\u001a\u00020\u00032\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u000b2\u0006\u0010\u001b\u001a\u00020\u0005H&J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001eH&J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0005H&¨\u0006!"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/RunHistoryContract$IView;", "", "changeHeadInfoState", "", "isShow", "", "clickSingleSemester", "dismissLoading", "expandBanner", "refreshDrawerData", "list", "", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/SemesterInfo;", "setRefresh", "isRefresh", "showAllHeadInfo", "allSemesterRunInfo", "Lcom/zjwh/android_wh_physicalfitness/entity/AllSemesterRunInfo;", "showEmpty", "showError", "error", "", "showLoadMoreFail", "showLoading", "showRunHistoryList", "temp", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/RunHistoryBean;", "hasMore", "showSingleHeadInfo", "singleSemesterRunInfo", "Lcom/zjwh/android_wh_physicalfitness/entity/SingleSemesterRunInfo;", "showVerticalLine", br.b.V, "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface IView {
        void changeHeadInfoState(boolean isShow);

        void clickSingleSemester();

        void dismissLoading();

        void expandBanner();

        void refreshDrawerData(@Nullable List<? extends SemesterInfo> list);

        void setRefresh(boolean isRefresh);

        void showAllHeadInfo(@Nullable AllSemesterRunInfo allSemesterRunInfo);

        void showEmpty();

        void showError(@Nullable String error);

        void showLoadMoreFail();

        void showLoading();

        void showRunHistoryList(@Nullable List<? extends RunHistoryBean> temp, boolean hasMore);

        void showSingleHeadInfo(@NotNull SingleSemesterRunInfo singleSemesterRunInfo);

        void showVerticalLine(boolean show);
    }
}
