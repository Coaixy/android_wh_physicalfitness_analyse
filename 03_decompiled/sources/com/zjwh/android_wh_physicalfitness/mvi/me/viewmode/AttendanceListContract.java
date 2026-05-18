package com.zjwh.android_wh_physicalfitness.mvi.me.viewmode;

import com.zjwh.android_wh_physicalfitness.common.IBasePresenter;
import com.zjwh.android_wh_physicalfitness.entity.AttendanceListBean;
import com.zjwh.android_wh_physicalfitness.entity.homepage.SemesterInfo;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class AttendanceListContract {

    public interface IPresenter extends IBasePresenter {
        void changeSemester(SemesterInfo bean);

        void getList(int status, int sId);

        int getSId();

        int getStatus();

        void getTabData(int sId);

        void initSemesterData();

        void loadMore();
    }

    public interface IView {
        void changeTabView(int invalid, int total, String finished);

        void dismissLoadingDialog();

        void initSemesterView(List<SemesterInfo> semesterList);

        void notifySemesterView(List<SemesterInfo> semesterInfo);

        void removeMoreItem(boolean hasMore);

        void showAttendanceList(boolean isNew, List<AttendanceListBean> list);

        void showEmpty();

        void showFirstError(String error, int status, int sId);

        void showLoadingDialog();

        void showMoreError(String error, int status, int sId);

        void showMoreItem();
    }
}
