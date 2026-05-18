package com.zjwh.android_wh_physicalfitness.mvi.sport;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelKt;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.config.Constant;
import com.zjwh.android_wh_physicalfitness.config.MyKey;
import com.zjwh.android_wh_physicalfitness.entity.GetDrawChanceBean;
import com.zjwh.android_wh_physicalfitness.entity.PointJsonEntity;
import com.zjwh.android_wh_physicalfitness.entity.RunFaceCheckConfigDTO;
import com.zjwh.android_wh_physicalfitness.entity.UploadFormatEntity;
import com.zjwh.android_wh_physicalfitness.entity.database.FivePoint;
import com.zjwh.android_wh_physicalfitness.entity.database.SportRecord;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity;
import com.zjwh.android_wh_physicalfitness.mvi.sport.RunFreeContract;
import com.zjwh.android_wh_physicalfitness.service.RunLocationService;
import com.zjwh.android_wh_physicalfitness.utils.DeepKnowUtils;
import com.zjwh.android_wh_physicalfitness.utils.GsonUtil;
import com.zjwh.android_wh_physicalfitness.utils.HttpUtil;
import com.zjwh.android_wh_physicalfitness.utils.MyRunningGoalStore;
import com.zjwh.android_wh_physicalfitness.utils.SportLogUtils;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.log.Log;
import com.zjwh.android_wh_physicalfitness.utils.sport.SportRecordManager;
import com.zjwh.sw.map.entity.SWLatLng;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xutils.ex.DbException;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003B\u0017\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0002J:\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0018\u001a\u00020\u0012H\u0014J\u0010\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0012H\u0016J\n\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\n\u0010\u001d\u001a\u0004\u0018\u00010\u0010H\u0014J\b\u0010\u001e\u001a\u00020\rH\u0014J\u0012\u0010\u001f\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\b\u0010\"\u001a\u00020\u0012H\u0016J\b\u0010#\u001a\u00020\u0012H\u0016J\b\u0010$\u001a\u00020\u0012H\u0016J\b\u0010%\u001a\u00020\u0012H\u0016J\b\u0010&\u001a\u00020\u0012H\u0016J\b\u0010'\u001a\u00020\u0012H\u0016J\b\u0010(\u001a\u00020\u0012H\u0016J\b\u0010)\u001a\u00020\u0012H\u0016J\b\u0010*\u001a\u00020\u0012H\u0016J\b\u0010+\u001a\u00020\rH\u0016J\b\u0010,\u001a\u00020\rH\u0014J\u0010\u0010-\u001a\u00020\r2\u0006\u0010.\u001a\u00020\u0012H\u0014J\u0018\u0010/\u001a\u00020\r2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u000203H\u0016J\u0010\u00104\u001a\u00020\r2\u0006\u00105\u001a\u00020\u0014H\u0016J\b\u00106\u001a\u00020\rH\u0014J\u0012\u00107\u001a\u00020\r2\b\u00108\u001a\u0004\u0018\u000109H\u0014R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006:"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/RunFreePImpl;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/BaseRunPImpl;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/RunFreeContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/RunFreeContract$IPresenter;", "view", "context", "Landroid/content/Context;", "(Lcom/zjwh/android_wh_physicalfitness/mvi/sport/RunFreeContract$IView;Landroid/content/Context;)V", "tipMsg", "Landroid/text/SpannableString;", "getTipMsg", "()Landroid/text/SpannableString;", "addEntity", "", "addRunFaceCheckData", "imageUrl", "", "checkStatus", "", "failureReason", "", "serverCheckStatus", "isAlipayFaceVerify", "alipayUuid", "drawOldLocus", "finishSport", "needUpload", "getCurLocation", "Lcom/zjwh/sw/map/entity/SWLatLng;", "getSportRecord", "gtCheckFailed", "initExtra", "bundle", "Landroid/os/Bundle;", "initSportData", "isFinish", "isFivePointUnValid", "isFreeSportType", "isLock", "isPause", "isRunFace", "isShowSearchGps", "isSportComplete", "setStartAndFivePoint", "showHandleNetworkTime", "showUploadFailed", "isNetworkDisConnected", "speedChanged", "speed", "", "avgStep", "", "stepChanged", "step", "uploadFailed", "uploadSuccess", "bean", "Lcom/zjwh/android_wh_physicalfitness/entity/GetDrawChanceBean;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunFreePImpl extends BaseRunPImpl<RunFreeContract.IView> implements RunFreeContract.IPresenter {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RunFreePImpl(@Nullable RunFreeContract.IView iView, @NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mView = iView;
        this.mSportType = 4;
        this.mServiceType = 3;
    }

    private final void addEntity() {
        String str;
        getUploadEntity();
        SportRecord sportRecord = SportRecordManager.getInstance().getSportRecord(this.mSportType, 0);
        Intrinsics.checkNotNullExpressionValue(sportRecord, "getSportRecord(...)");
        String json = GsonUtil.getInstance().toJson(new FivePoint[0]);
        Integer runAreaId = SportRecordManager.getInstance().getRunAreaId();
        String geoFencesJson = SportRecordManager.getInstance().getGeoFencesJson();
        Integer freedomElectronicFence = SportRecordManager.getInstance().getFreedomElectronicFence();
        PointJsonEntity pointJsonEntity = new PointJsonEntity(false, json, runAreaId, geoFencesJson, freedomElectronicFence != null && freedomElectronicFence.intValue() == 1);
        RunDataEntity runDataEntity = this.runDataEntity;
        Integer freedomElectronicFence2 = SportRecordManager.getInstance().getFreedomElectronicFence();
        if (freedomElectronicFence2 != null && freedomElectronicFence2.intValue() == 1) {
            str = GsonUtil.getInstance().toJson(pointJsonEntity);
            Intrinsics.checkNotNullExpressionValue(str, "toJson(...)");
        } else {
            str = "";
        }
        runDataEntity.setFixed_point_json(str);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new RunFreePImpl$addEntity$1(this, sportRecord, null), 2, null);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void addRunFaceCheckData(@NotNull String imageUrl, boolean checkStatus, int failureReason, boolean serverCheckStatus, boolean isAlipayFaceVerify, @Nullable String alipayUuid) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new RunFreePImpl$addRunFaceCheckData$1(this, imageUrl, checkStatus, failureReason, serverCheckStatus, isAlipayFaceVerify, alipayUuid, null), 2, null);
        if (this.checkStatus == 1) {
            if (checkStatus && this.faceCheckState) {
                this.checkStatus = 1;
            } else {
                this.checkStatus = 2;
            }
            SportRecordManager.getInstance().setFaceCheck(this.checkStatus);
        }
        finishSport(true);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl
    public boolean drawOldLocus() {
        if (!super.drawOldLocus()) {
            return false;
        }
        try {
            T t = this.mView;
            if (t == 0) {
                return true;
            }
            Intrinsics.checkNotNull(t);
            ((RunFreeContract.IView) t).setFivePoint(null, null);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl, com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void finishSport(boolean needUpload) {
        super.finishSport(needUpload);
        T t = this.mView;
        if (t != 0) {
            Intrinsics.checkNotNull(t);
            ((RunFreeContract.IView) t).hideKeepOnBtn();
        }
        if (this.mOnUpload) {
            SportLogUtils.getInstanceLog().writeLogToSDCard("自由跑结束异常");
            return;
        }
        DeepKnowUtils.INSTANCE.emitSenseData(7, this.mUId, SportRecordManager.getInstance().getUUID());
        this.isFinish = true;
        T t2 = this.mView;
        if (t2 != 0) {
            Intrinsics.checkNotNull(t2);
            ((RunFreeContract.IView) t2).vibratorPhone(1);
        }
        if (this.mTotalTime <= Constant.getMinRunTime() || this.mTotalDis < 100.0d) {
            giveUpSportRecord();
        } else {
            try {
                MyRunningGoalStore myRunningGoalStore = MyRunningGoalStore.INSTANCE;
                MyRunningGoalStore.RunType runTypeFromSportType = myRunningGoalStore.runTypeFromSportType(this.mSportType);
                if (runTypeFromSportType != null) {
                    myRunningGoalStore.clear(runTypeFromSportType);
                }
                RunLocationService runLocationService = getRunLocationService();
                if (runLocationService != null) {
                    runLocationService.setEndLeLapsData();
                }
                SportRecordManager.getInstance().updateStopTime();
                if (this.mIsLocOpen && !reportUMeng(30004)) {
                    RunLocationService runLocationService2 = getRunLocationService();
                    if (runLocationService2 != null) {
                        runLocationService2.setFinish();
                    }
                    unbindLocService();
                }
                updateLastValidPoint();
                addEntity();
                if (needUpload) {
                    saveSportRecord();
                }
            } catch (DbException e) {
                e.printStackTrace();
            }
        }
        SportLogUtils.getInstanceLog().writeLogToSDCard("自由跑结束");
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    @Nullable
    public SWLatLng getCurLocation() {
        return this.curLocation;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl
    @Nullable
    public String getSportRecord() throws Exception {
        UploadFormatEntity uploadEntity = getUploadEntity();
        uploadEntity.setStatus(Constant.getRecordNormal());
        uploadEntity.setFivePointJson("");
        uploadEntity.setUnauthorized(SportRecordManager.getInstance().getUnauthorized());
        uploadEntity.setThemeId(SportRecordManager.getInstance().getThemeId());
        this.runDataEntity.setSegment_json("");
        uploadEntity.setComplete(true);
        uploadEntity.setUnCompleteReason(0);
        uploadEntity.setFaceCheck(this.checkStatus);
        Log.d("日志", "自由跑---上传的数据---RunFreePImpl" + this.runDataEntity.getFixed_point_json());
        return HttpUtil.signRunRecord(uploadEntity, false);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.RunFreeContract.IPresenter
    @NotNull
    public SpannableString getTipMsg() {
        String string;
        int i = 4;
        int i2 = 8;
        if (this.mTotalTime <= Constant.getMinRunTime()) {
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            string = context.getString(R.string.msg_finish_invalid);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else if (this.mTotalDis < 100.0d) {
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2);
            string = context2.getString(R.string.msg_finish_invalid_dis);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            Context context3 = getContext();
            Intrinsics.checkNotNull(context3);
            string = context3.getString(R.string.msg_finish_complete);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            i = 0;
            i2 = 0;
        }
        SpannableString spannableString = new SpannableString(string + "上传后的数据我们将会存储，并提供给校方。");
        Context context4 = getContext();
        Intrinsics.checkNotNull(context4);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context4, R.color.color_warning)), i, i2, 34);
        return spannableString;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl
    public void gtCheckFailed() {
        T t = this.mView;
        if (t != 0) {
            Intrinsics.checkNotNull(t);
            ((RunFreeContract.IView) t).dismissLoadingDialog();
        }
        this.mOnUpload = false;
        T t2 = this.mView;
        if (t2 != 0) {
            Intrinsics.checkNotNull(t2);
            ((RunFreeContract.IView) t2).showUploadFailed(R.string.title_due_run_failure, R.string.msg_record_gt_check_exception, SportRecordManager.getInstance().getId());
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl, com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void initExtra(@Nullable Bundle bundle) {
        super.initExtra(bundle);
        if (bundle == null) {
            T t = this.mView;
            if (t != 0) {
                Intrinsics.checkNotNull(t);
                ((RunFreeContract.IView) t).showExtraError();
                return;
            }
            return;
        }
        if (bundle.containsKey(Constant.EXTRA_START_POINT)) {
            this.mStartPointStr = bundle.getString(Constant.EXTRA_START_POINT);
        }
        if (bundle.containsKey("distance")) {
            this.mSelDistance = bundle.getInt("distance", 0);
        }
        if (bundle.containsKey(MyKey.FACE_IMAGE_URL)) {
            this.imageUrL = bundle.getString(MyKey.FACE_IMAGE_URL);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public boolean initSportData() {
        T t;
        int init = SportRecordManager.getInstance().init(this.mSportType, 0, this.mUnId, this.mSelDistance, this.mSelMinRunTime, 0, "");
        if (init == 2 && (t = this.mView) != 0) {
            Intrinsics.checkNotNull(t);
            ((RunFreeContract.IView) t).showTimeDown();
        }
        this.mIsReStart = init == 1;
        return init != 3;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public boolean isFinish() {
        return this.isFinish;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public boolean isFivePointUnValid() {
        return this.isFivePointUnValid;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public boolean isFreeSportType() {
        return true;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public boolean isLock() {
        return this.isLock;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public boolean isPause() {
        return this.isPause;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public boolean isRunFace() {
        RunFaceCheckConfigDTO runFaceCheckConfigDTO = getRunFaceCheckConfigDTO();
        if (runFaceCheckConfigDTO == null) {
            return false;
        }
        List<Integer> type = runFaceCheckConfigDTO.getType();
        return runFaceCheckConfigDTO.getEnable() && (type != null && type.contains(3));
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public boolean isShowSearchGps() {
        return this.isShowSearchGps;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public boolean isSportComplete() {
        return this.mTotalTime >= ((long) Constant.getMinRunTime()) && this.mTotalDis >= 100.0d;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl, com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void setStartAndFivePoint() {
        super.setStartAndFivePoint();
        RunFaceCheckConfigDTO runFaceCheckConfigDTO = getRunFaceCheckConfigDTO();
        if (runFaceCheckConfigDTO != null) {
            List<Integer> type = runFaceCheckConfigDTO.getType();
            boolean z = false;
            if (type != null && type.contains(1)) {
                z = true;
            }
            if (runFaceCheckConfigDTO.getEnable() && z) {
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new RunFreePImpl$setStartAndFivePoint$1(this, null), 2, null);
                boolean z2 = this.faceCheckState;
                this.checkStatus = z2 ? 1 : 2;
                RunFreeContract.IView iView = (RunFreeContract.IView) this.mView;
                if (iView != null) {
                    iView.setFaceVisible(z2);
                }
            }
        }
        RunFreeContract.IView iView2 = (RunFreeContract.IView) this.mView;
        if (iView2 != null) {
            iView2.setFivePoint(null, null);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl
    public void showHandleNetworkTime() {
        T t = this.mView;
        if (t != 0) {
            Intrinsics.checkNotNull(t);
            ((RunFreeContract.IView) t).showHandleNetworkTime();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl
    public void showUploadFailed(boolean isNetworkDisConnected) {
        T t = this.mView;
        if (t != 0) {
            Intrinsics.checkNotNull(t);
            ((RunFreeContract.IView) t).showUploadFailed(isNetworkDisConnected ? R.string.title_run_network_failure : R.string.title_due_run_failure, isNetworkDisConnected ? R.string.msg_save_local : R.string.txt_upload_fail, SportRecordManager.getInstance().getId());
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl, com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void speedChanged(double speed, long avgStep) {
        T t;
        super.speedChanged(speed, avgStep);
        if (this.isPause || (t = this.mView) == 0) {
            return;
        }
        Intrinsics.checkNotNull(t);
        ((RunFreeContract.IView) t).setSpeed(speed < 250.0d ? Utils.formatSpeed(speed) : "00'00\"", 3);
        T t2 = this.mView;
        Intrinsics.checkNotNull(t2);
        ((RunFreeContract.IView) t2).setAvgStep(avgStep, 3);
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void stepChanged(int step) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl
    public void uploadFailed() {
        T t = this.mView;
        if (t != 0) {
            Intrinsics.checkNotNull(t);
            ((RunFreeContract.IView) t).dismissLoadingDialog();
        }
        this.mOnUpload = false;
        T t2 = this.mView;
        if (t2 != 0) {
            Intrinsics.checkNotNull(t2);
            ((RunFreeContract.IView) t2).showUploadFailed(R.string.title_due_run_failure, R.string.msg_record_exception, SportRecordManager.getInstance().getId());
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl
    public void uploadSuccess(@Nullable GetDrawChanceBean bean) {
        super.uploadSuccess(bean);
        T t = this.mView;
        if (t != 0) {
            Intrinsics.checkNotNull(t);
            ((RunFreeContract.IView) t).uploadSuccess(SportRecordManager.getInstance().getId(), bean, SportRecordManager.getInstance().getUUID());
        }
    }
}
