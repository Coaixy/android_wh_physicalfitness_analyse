package com.zjwh.android_wh_physicalfitness.mvi.sport;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import androidx.core.content.ContextCompat;
import com.umeng.analytics.pro.f;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.config.Constant;
import com.zjwh.android_wh_physicalfitness.entity.database.FivePoint;
import com.zjwh.android_wh_physicalfitness.entity.sport.TargetItemBean;
import com.zjwh.android_wh_physicalfitness.mvi.run.CreditRunContract;
import com.zjwh.android_wh_physicalfitness.mvi.sport.RunRandomContract;
import com.zjwh.android_wh_physicalfitness.service.RunLocationService;
import com.zjwh.android_wh_physicalfitness.utils.DeepKnowUtils;
import com.zjwh.android_wh_physicalfitness.utils.MyRunningGoalStore;
import com.zjwh.android_wh_physicalfitness.utils.SportLogUtils;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.sport.SportRecordManager;
import com.zjwh.map.gaode.GaoDeUtils;
import com.zjwh.sw.map.entity.SWLatLng;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xutils.ex.DbException;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0016\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J<\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\u0013\u001a\u00020\rH\u0014J\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\rH\u0016J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0018\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016J\u000e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0016J\b\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020\u000fH\u0014J\b\u0010\"\u001a\u00020\rH\u0016J\b\u0010#\u001a\u00020\rH\u0016J\b\u0010$\u001a\u00020\rH\u0016J\b\u0010%\u001a\u00020\rH\u0016J\b\u0010&\u001a\u00020\rH\u0016J\b\u0010'\u001a\u00020\rH\u0016J\b\u0010(\u001a\u00020\rH\u0016J\u0010\u0010)\u001a\u00020\t2\u0006\u0010*\u001a\u00020\u000fH\u0016J\u0018\u0010+\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020\u001aH\u0016J\b\u0010.\u001a\u00020\tH\u0014J\u0010\u0010/\u001a\u00020\t2\u0006\u00100\u001a\u00020\u000fH\u0016¨\u00061"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/RunRandomPImpl;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/CreditRunPIml;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/RunRandomContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/mvi/run/CreditRunContract$IPresenter;", "view", "context", "Landroid/content/Context;", "(Lcom/zjwh/android_wh_physicalfitness/mvi/sport/RunRandomContract$IView;Landroid/content/Context;)V", "addRunFaceCheckData", "", "imageUrl", "", "checkStatus", "", "failureReason", "", "serverCheckStatus", "isAlipayFaceVerify", "alipayUuid", "drawOldLocus", "finishSport", "needUpload", "getCurLocation", "Lcom/zjwh/sw/map/entity/SWLatLng;", "getFivePoint", "latitude", "", "longitude", "getTargetData", "", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/TargetItemBean;", "getTipMsgAndSetStatus", "Landroid/text/SpannableString;", "getUnCompleteReason", "isFinish", "isFivePointUnValid", "isFreeSportType", "isLock", "isPause", "isShowSearchGps", "isSportComplete", "passFivePoint", "fivePointId", "passPointAndBackType", f.C, f.D, "showHandleNetworkTime", "stepChanged", "step", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class RunRandomPImpl extends CreditRunPIml<RunRandomContract.IView> implements CreditRunContract.IPresenter {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Object] */
    public RunRandomPImpl(@NotNull RunRandomContract.IView view, @NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        this.mView = new WeakReference(view).get();
        this.mServiceType = 1;
        this.mPolicy = 0;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.CreditRunPIml, com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void addRunFaceCheckData(@Nullable String imageUrl, boolean checkStatus, int failureReason, boolean serverCheckStatus, boolean isAlipayFaceVerify, @Nullable String alipayUuid) {
        super.addRunFaceCheckData(imageUrl, checkStatus, failureReason, serverCheckStatus, isAlipayFaceVerify, alipayUuid);
        finishSport(true);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.CreditRunPIml, com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl
    public boolean drawOldLocus() {
        if (super.drawOldLocus()) {
            try {
                if (this.mFivePoints == null) {
                    this.mFivePoints = SportRecordManager.getInstance().getFivePoint();
                }
                List<FivePoint> list = this.mFivePoints;
                Intrinsics.checkNotNull(list);
                int i = 0;
                for (FivePoint fivePoint : list) {
                    if (fivePoint.getIsPass()) {
                        if (fivePoint.getIsFixed() != 1) {
                            i++;
                        } else {
                            this.mAssesPass = true;
                        }
                    }
                }
                if (i >= 2) {
                    this.mPassEnough = true;
                }
                T t = this.mView;
                if (t != 0) {
                    Intrinsics.checkNotNull(t);
                    ((RunRandomContract.IView) t).setFivePoint(this.mFivePoints, this.mValidLatLng);
                }
                return true;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl, com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void finishSport(boolean needUpload) {
        super.finishSport(needUpload);
        T t = this.mView;
        if (t != 0) {
            Intrinsics.checkNotNull(t);
            ((RunRandomContract.IView) t).hideKeepOnBtn();
        }
        DeepKnowUtils.INSTANCE.emitSenseData(7, this.mUId, SportRecordManager.getInstance().getUUID());
        if (this.mOnUpload) {
            return;
        }
        this.isFinish = true;
        T t2 = this.mView;
        if (t2 != 0) {
            Intrinsics.checkNotNull(t2);
            ((RunRandomContract.IView) t2).vibratorPhone(1);
        }
        if (this.mTotalTime <= Constant.getMinRunTime()) {
            giveUpSportRecord();
            return;
        }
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
                Intrinsics.checkNotNull(runLocationService2);
                runLocationService2.setFinish();
                unbindLocService();
            }
            updateLastValidPoint();
            addEntity();
            if (needUpload) {
                saveSportRecord();
            }
            SportLogUtils.getInstanceLog().writeLogToSDCard("随机跑结束");
        } catch (DbException e) {
            e.printStackTrace();
            SportLogUtils.getInstanceLog().writeLogToSDCard("随机跑结束异常");
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    @Nullable
    public SWLatLng getCurLocation() {
        return this.curLocation;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.CreditRunContract.IPresenter
    public void getFivePoint(double latitude, double longitude) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.CreditRunPIml, com.zjwh.android_wh_physicalfitness.mvi.run.CreditRunContract.IPresenter
    @NotNull
    public List<TargetItemBean> getTargetData() {
        List<TargetItemBean> targetData = super.getTargetData();
        targetData.add(new TargetItemBean(R.drawable.ic_warning, "经过两个普通点和必经点"));
        return targetData;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.CreditRunContract.IPresenter
    @NotNull
    public SpannableString getTipMsgAndSetStatus() {
        String string;
        int i;
        if (getRunLocationService() != null) {
            RunLocationService runLocationService = getRunLocationService();
            Intrinsics.checkNotNull(runLocationService);
            runLocationService.analysisDataSync();
        }
        int i2 = 4;
        if (this.mTotalTime <= Constant.getMinRunTime()) {
            this.mStatus = 2;
            Context context = getMContext().get();
            Intrinsics.checkNotNull(context);
            string = context.getString(R.string.msg_finish_invalid);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            i = 8;
        } else if (this.mDisEnough && this.mPassEnough && this.mAssesPass && this.mTotalTime >= this.mSelMinRunTime) {
            this.mStatus = 1;
            Context context2 = getMContext().get();
            Intrinsics.checkNotNull(context2);
            string = context2.getString(R.string.msg_finish_complete);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            i2 = 0;
            i = 0;
        } else {
            if (!this.mAssesPass) {
                this.mStatus = 4;
                Context context3 = getMContext().get();
                Intrinsics.checkNotNull(context3);
                string = context3.getString(R.string.msg_finish_uncomplete_assess);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else if (!this.mPassEnough) {
                this.mStatus = 5;
                Context context4 = getMContext().get();
                Intrinsics.checkNotNull(context4);
                string = context4.getString(R.string.msg_finish_uncomplete_pass);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                i = 15;
            } else if (this.mTotalTime < this.mSelMinRunTime) {
                this.mStatus = 10;
                Context context5 = getMContext().get();
                Intrinsics.checkNotNull(context5);
                string = context5.getString(R.string.msg_finish_uncomplete_time);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                i = 9;
            } else {
                this.mStatus = 6;
                Context context6 = getMContext().get();
                Intrinsics.checkNotNull(context6);
                string = context6.getString(R.string.msg_finish_uncomplete_dis);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            i = 10;
        }
        SpannableString spannableString = new SpannableString(string + "上传后的数据我们将会存储，并提供给校方。");
        if (i2 > 0) {
            Context context7 = getMContext().get();
            Intrinsics.checkNotNull(context7);
            spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context7, R.color.color_warning)), i2, i, 34);
        }
        return spannableString;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.CreditRunPIml
    public int getUnCompleteReason() {
        int i = this.mStatus;
        if (i == 2 || i == 4) {
            return 2;
        }
        if (i == 5) {
            return 3;
        }
        if (i == 6) {
            return 1;
        }
        if (i != 9) {
            return i != 10 ? 0 : 10;
        }
        return 9;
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
        return false;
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
    public boolean isShowSearchGps() {
        return this.isShowSearchGps;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public boolean isSportComplete() {
        return this.mDisEnough && this.mPassEnough && this.mAssesPass && this.mTotalTime >= ((long) this.mSelMinRunTime);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl, com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void passFivePoint(int fivePointId) {
        boolean z;
        String str;
        DeepKnowUtils.INSTANCE.emitSenseData(6, this.mUId, SportRecordManager.getInstance().getUUID());
        if (this.mFivePoints == null) {
            this.mFivePoints = SportRecordManager.getInstance().getFivePoint();
        }
        List<FivePoint> list = this.mFivePoints;
        int i = 0;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            Iterator<FivePoint> it = list.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                FivePoint next = it.next();
                if (fivePointId == next.getId()) {
                    next.setIsPass(true);
                    if (next.getIsFixed() == 1) {
                        if (!this.mAssesPass) {
                            this.mAssesPass = true;
                        }
                        z = true;
                    } else {
                        z = false;
                    }
                    List<FivePoint> list2 = this.mFivePoints;
                    Intrinsics.checkNotNull(list2);
                    if (i2 <= list2.size() - 1) {
                        List<FivePoint> list3 = this.mFivePoints;
                        Intrinsics.checkNotNull(list3);
                        str = list3.get(i2).getPointName();
                    } else {
                        str = null;
                    }
                    T t = this.mView;
                    if (t != 0) {
                        Intrinsics.checkNotNull(t);
                        ((RunRandomContract.IView) t).updatePassIcon(i2, next.getIsFixed() == 1, str);
                    }
                } else {
                    i2++;
                }
            }
            List<FivePoint> list4 = this.mFivePoints;
            Intrinsics.checkNotNull(list4);
            for (FivePoint fivePoint : list4) {
                if (fivePoint.getIsPass() && fivePoint.getIsFixed() != 1) {
                    i++;
                }
            }
        } else {
            SportLogUtils.getInstanceLog().writeLogToSDCard("经过点位 五个点数据异常");
            z = false;
        }
        if (!this.mPassEnough && i >= 2) {
            this.mPassEnough = true;
        }
        T t2 = this.mView;
        if (t2 != 0) {
            Intrinsics.checkNotNull(t2);
            ((RunRandomContract.IView) t2).passPoint(z, i);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl
    public int passPointAndBackType(double lat, double lng) {
        try {
            List<FivePoint> list = this.mFivePoints;
            Intrinsics.checkNotNull(list);
            int size = list.size();
            for (int i = 0; i < size; i++) {
                List<FivePoint> list2 = this.mFivePoints;
                Intrinsics.checkNotNull(list2);
                FivePoint fivePoint = list2.get(i);
                if (!fivePoint.getIsPass()) {
                    SWLatLng sWLatLng = new SWLatLng(fivePoint.getGlat(), fivePoint.getGlon(), fivePoint.getLat(), fivePoint.getLon());
                    if (GaoDeUtils.getDistance(lat, lng, sWLatLng.getGLat(), sWLatLng.getGLon()) <= 25.0d) {
                        fivePoint.setIsPass(true);
                        this.mDbManager.saveOrUpdate(fivePoint);
                        passFivePoint(fivePoint.getId());
                        return fivePoint.getIsFixed() == 1 ? 2 : 1;
                    }
                }
            }
        } catch (DbException e) {
            e.printStackTrace();
            Utils.reportError("随机跑更新五个点出现异常");
        }
        return 0;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl
    public void showHandleNetworkTime() {
        RunRandomContract.IView iView = (RunRandomContract.IView) this.mView;
        if (iView != null) {
            iView.showHandleNetworkTime();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void stepChanged(int step) {
    }
}
