package com.zjwh.android_wh_physicalfitness.mvi.run.mode;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import com.zjwh.android_wh_physicalfitness.entity.GetDrawChanceBean;
import com.zjwh.android_wh_physicalfitness.entity.PrizeListBean;
import com.zjwh.android_wh_physicalfitness.entity.homepage.ActivityBean;
import com.zjwh.android_wh_physicalfitness.entity.sport.AnalysisStateBean;
import com.zjwh.android_wh_physicalfitness.entity.sport.CompleteConditionBean;
import com.zjwh.android_wh_physicalfitness.entity.sport.RunCompleteInfoBean;
import com.zjwh.android_wh_physicalfitness.entity.sport.RunHistoryDetailBean;
import com.zjwh.sw.map.entity.LineBean;
import com.zjwh.sw.map.entity.SWFixedPoint;
import com.zjwh.sw.map.entity.SWLatLng;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class RunHistoryDetailContract {

    public interface IPresenter {
        void drawPointAndLine();

        void editSportMoodImg(String imgPath);

        void getActivityConfig(int sportType);

        int getAppealStatus();

        GetDrawChanceBean getDrawChanceBean();

        int getFaceTime();

        List<AnalysisStateBean> getInvalidSection();

        boolean getIsCheckStatus();

        boolean getIsRunFaceCheck();

        int getRRID();

        RunHistoryDetailBean getRunHistoryDetailBean();

        boolean hasUploadRecord();

        void initExtra(Bundle bundle);

        void loadSportRecord();

        boolean needShowRunCompleteDialog();

        void onConfigurationChanged();

        void onSaveInstanceState(Bundle outState);

        void requestAd();

        void requestRunCompleteDialogInfo();

        void requestSportRecord();

        void setAppealSuccess(String statusInfo);

        void uploadRecord();
    }

    public interface IView {
        void adDisLike();

        void addLine(List<LineBean> list);

        void dismissLoadingDialog();

        void drawGeoFence(List<SWLatLng> list);

        Activity getActivity();

        void initAdLayout();

        void setActivityConfig(ActivityBean activityBean, int sportType);

        void setBottomViewStatus(boolean showAppealView, boolean showShareSportMoodView, boolean showUploadView, int status, int isCheat);

        void setEndPoint(SWLatLng latLng);

        void setFivePoint(List<SWFixedPoint> list, int sportType, int policy);

        void setMapCenter(List<SWLatLng> points, String mStepsPerTenSec, String mSpeedPerTenSec, String mSegmentJson, boolean isUncompress, String mRunFaceCheck, String altitudeJson, String lapsJson, String paceJson, String trailLocationsJson);

        void setStartPoint(SWLatLng latLng);

        void showAdLayout(View expressAdView);

        void showData(double totalDis, double speed, long totalTime, long startTime, long stopTime, String address, String status, int backgroundRes, String statusInfo, List<SWLatLng> list, List<CompleteConditionBean> reasonList, String leftDrawableRes, int unValidQueueCount, int avgStep, boolean showUnCompleteReason, List<PrizeListBean> prizeList, boolean isUpload, int sportType, String homeAirdropImage, String badgeId, String badgeURL, String stateIcon, int calorie, int totalAscent, int avgPower, int totalSteps);

        void showExtraError();

        void showHandleNetworkTime();

        void showLoadingDialog(String text);

        void showRunCompleteDialog(RunCompleteInfoBean bean);

        void showUploadError(int title, int message);

        void showUploading();

        void uploadRecordFail();

        void uploadSuccess();
    }
}
