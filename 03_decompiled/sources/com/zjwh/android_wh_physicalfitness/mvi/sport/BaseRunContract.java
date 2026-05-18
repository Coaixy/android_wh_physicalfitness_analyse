package com.zjwh.android_wh_physicalfitness.mvi.sport;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.zjwh.android_wh_physicalfitness.entity.BlurDialogMsg;
import com.zjwh.android_wh_physicalfitness.entity.RunFaceCheckConfigDTO;
import com.zjwh.android_wh_physicalfitness.entity.database.FivePoint;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import com.zjwh.sw.map.entity.LineBean;
import com.zjwh.sw.map.entity.SWLatLng;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class BaseRunContract {

    public interface IPresenter {
        void addRunFaceCheckData(String imageUrl, boolean checkStatus, int failureReason, boolean serverCheckStatus, boolean isAlipayFaceVerify, String alipayUuid);

        void bindLocService();

        void changeLock(boolean lock);

        void changePause();

        BlurDialogMsg createTipDialog();

        void dismissTipShow();

        void finish();

        void finishSport(boolean needUpload);

        SWLatLng getCurLocation();

        boolean getFaceState();

        @Nullable
        RunFaceCheckConfigDTO getRunFaceCheckConfigDTO();

        int getSportType();

        void giveUpSportRecord();

        BroadcastReceiver initBroadcast();

        void initExtra(Bundle bundle);

        boolean initSportData();

        boolean isFinish();

        boolean isFivePointUnValid();

        boolean isFreeSportType();

        boolean isLock();

        boolean isPause();

        boolean isRunFace();

        boolean isShowSearchGps();

        boolean isSportComplete();

        boolean isSportTimeComplete();

        void onConfigurationChanged();

        void onDestroy();

        void onPause();

        void onResume();

        void onSaveInstanceState(Bundle outState);

        void onStop();

        void removeSportRecord();

        boolean reportUMeng(int type);

        void requestFeedback();

        void saveSportRecord();

        void setFaceCheckPause(boolean isFaceCheckPause);

        void setFaceState(boolean checkStatus);

        void setLocIsOpen();

        void setServiceValid();

        void setStartAndFivePoint();

        void unbindLocService();
    }

    public interface IView {
        void autoFinishSport(boolean needUpload);

        void bindLocService(Intent intent, ServiceConnection locationConn);

        void changeInArea(boolean inArea, boolean isManualPause);

        void checkGPS();

        void dismissLoadingDialog();

        void dismissTipDialog();

        void dismissUploadDialog();

        void drawLocus(LineBean lastLine, LineBean curLine);

        void finishRun();

        void hideKeepOnBtn();

        void runPause();

        void setAvgStep(long avgStep, int textColorId);

        void setConsumption(int kcal);

        void setDistance(String distance);

        void setFaceVisible(boolean isGone);

        void setFivePoint(List<FivePoint> fivePoint, SWLatLng startLocation);

        void setGps(int textRes, int imgRes);

        void setMapPopView(boolean isSequence);

        void setMyLocation(double lat, double lon, float direction);

        void setRunningGoalDisplay(@Nullable String titleLine, int progressPercent, @Nullable String avgPaceStr, @Nullable String fastestPaceStr, @Nullable String remainingStr);

        void setSpeed(String speed);

        void setSpeed(String speed, int textColorId);

        void setStartPoint(SWLatLng latLng);

        void setTime(String time);

        void showExtraError();

        void showHandleNetworkTime();

        void showLoadingDialog(String msg);

        void showPauseTimeTip(String message, boolean showDialog);

        void showSpaceTip(boolean isOpenSpace, boolean showRebootTip);

        MessageDialog.Builder showSubmitDialog(String title, String msg, View.OnClickListener onClickListener);

        void showTimeDown();

        void showTipDialog(String title, String message);

        void showUploadDialog(int style);

        void showWarning();

        void startFaceContract();

        void unbindLocService(ServiceConnection locationConn);

        void vibratorPhone(int repeat);

        void zoomTo(float zoom);
    }
}
