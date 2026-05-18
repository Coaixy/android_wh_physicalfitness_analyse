package com.zjwh.android_wh_physicalfitness.mvi.sport;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import androidx.core.content.ContextCompat;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.config.Constant;
import com.zjwh.android_wh_physicalfitness.entity.database.FivePoint;
import com.zjwh.android_wh_physicalfitness.entity.sport.TargetItemBean;
import com.zjwh.android_wh_physicalfitness.mvi.run.CreditRunContract;
import com.zjwh.android_wh_physicalfitness.mvi.sport.RunEndContract;
import com.zjwh.android_wh_physicalfitness.service.RunLocationService;
import com.zjwh.android_wh_physicalfitness.utils.DeepKnowUtils;
import com.zjwh.android_wh_physicalfitness.utils.MyRunningGoalStore;
import com.zjwh.android_wh_physicalfitness.utils.SportLogUtils;
import com.zjwh.android_wh_physicalfitness.utils.sport.SportRecordManager;
import com.zjwh.sw.map.entity.SWLatLng;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.xutils.ex.DbException;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\n\u001a\u00020\tH\u0014J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0014J\b\u0010\u001b\u001a\u00020\tH\u0016J\b\u0010\u001c\u001a\u00020\tH\u0016J\b\u0010\u001d\u001a\u00020\tH\u0016J\b\u0010\u001e\u001a\u00020\tH\u0016J\b\u0010\u001f\u001a\u00020\tH\u0016J\b\u0010 \u001a\u00020\tH\u0016J\b\u0010!\u001a\u00020\tH\u0016J\b\u0010\"\u001a\u00020\tH\u0016J\b\u0010#\u001a\u00020\tH\u0016J\b\u0010$\u001a\u00020\tH\u0016J\b\u0010%\u001a\u00020\fH\u0016J\b\u0010&\u001a\u00020\fH\u0014J\u0010\u0010'\u001a\u00020\f2\u0006\u0010(\u001a\u00020\u001aH\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/RunEndPImpl;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/CreditRunPIml;", "Lcom/zjwh/android_wh_physicalfitness/mvi/run/CreditRunContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/RunEndContract$IPresenter;", "view", "context", "Landroid/content/Context;", "(Lcom/zjwh/android_wh_physicalfitness/mvi/run/CreditRunContract$IView;Landroid/content/Context;)V", "mIsAroundEnd", "", "drawOldLocus", "finishSport", "", "needUpload", "getCurLocation", "Lcom/zjwh/sw/map/entity/SWLatLng;", "getFivePoint", "latitude", "", "longitude", "getTargetData", "", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/TargetItemBean;", "getTipMsgAndSetStatus", "Landroid/text/SpannableString;", "getUnCompleteReason", "", "hasStopTime", "isAroundEnd", "isDisEnough", "isFinish", "isFivePointUnValid", "isFreeSportType", "isLock", "isPause", "isShowSearchGps", "isSportComplete", "setEndPointNonPass", "showHandleNetworkTime", "stepChanged", "step", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunEndPImpl extends CreditRunPIml<CreditRunContract.IView> implements RunEndContract.IPresenter {
    private boolean mIsAroundEnd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Object] */
    public RunEndPImpl(@NotNull CreditRunContract.IView view, @NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        this.mView = new WeakReference(view).get();
        this.mServiceType = 5;
        this.mPolicy = 2;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.CreditRunPIml, com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl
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
            ((CreditRunContract.IView) t).setFivePoint(this.mFivePoints, this.mValidLatLng);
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
            ((CreditRunContract.IView) t).hideKeepOnBtn();
        }
        DeepKnowUtils.INSTANCE.emitSenseData(7, this.mUId, SportRecordManager.getInstance().getUUID());
        if (this.mOnUpload) {
            return;
        }
        this.isFinish = true;
        T t2 = this.mView;
        if (t2 != 0) {
            Intrinsics.checkNotNull(t2);
            ((CreditRunContract.IView) t2).vibratorPhone(1);
        }
        if (this.mIsAroundEnd && this.mDisEnough && this.mTotalTime >= this.mSelMinRunTime) {
            try {
                List<FivePoint> list = this.mFivePoints;
                if (list != null) {
                    Intrinsics.checkNotNull(list);
                    if (list.size() > 0) {
                        List<FivePoint> list2 = this.mFivePoints;
                        Intrinsics.checkNotNull(list2);
                        FivePoint fivePoint = list2.get(0);
                        fivePoint.setIsPass(true);
                        this.mDbManager.saveOrUpdate(fivePoint);
                    }
                }
            } catch (DbException e) {
                e.printStackTrace();
            }
        }
        try {
            if (this.mTotalTime > Constant.getMinRunTime()) {
                MyRunningGoalStore myRunningGoalStore = MyRunningGoalStore.INSTANCE;
                MyRunningGoalStore.RunType runTypeFromSportType = myRunningGoalStore.runTypeFromSportType(this.mSportType);
                if (runTypeFromSportType != null) {
                    myRunningGoalStore.clear(runTypeFromSportType);
                }
                SportRecordManager.getInstance().updateStopTime();
                if (this.mIsLocOpen && !reportUMeng(30004)) {
                    RunLocationService runLocationService = getRunLocationService();
                    Intrinsics.checkNotNull(runLocationService);
                    runLocationService.setFinish();
                    unbindLocService();
                }
                updateLastValidPoint();
                addEntity();
                if (needUpload) {
                    saveSportRecord();
                }
            } else {
                giveUpSportRecord();
            }
            SportLogUtils.getInstanceLog().writeLogToSDCard("终点跑结束");
        } catch (Exception e2) {
            e2.printStackTrace();
            SportLogUtils.getInstanceLog().writeLogToSDCard("终点跑结束异常");
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    @NotNull
    public SWLatLng getCurLocation() {
        SWLatLng sWLatLng = this.curLocation;
        Intrinsics.checkNotNull(sWLatLng);
        return sWLatLng;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.CreditRunContract.IPresenter
    public void getFivePoint(double latitude, double longitude) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.CreditRunPIml, com.zjwh.android_wh_physicalfitness.mvi.run.CreditRunContract.IPresenter
    @NotNull
    public List<TargetItemBean> getTargetData() {
        List<TargetItemBean> targetData = super.getTargetData();
        targetData.add(new TargetItemBean(R.drawable.ic_warning, "在终点附近提交"));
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
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            string = context.getString(R.string.msg_finish_invalid);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            i = 8;
        } else {
            boolean z = this.mDisEnough;
            if (z && this.mIsAroundEnd && this.mTotalTime >= this.mSelMinRunTime) {
                this.mStatus = 1;
                Context context2 = getContext();
                Intrinsics.checkNotNull(context2);
                string = context2.getString(R.string.msg_finish_complete_due);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                i2 = 0;
                i = 0;
            } else if (!z) {
                this.mStatus = 6;
                Context context3 = getContext();
                Intrinsics.checkNotNull(context3);
                string = context3.getString(R.string.msg_finish_uncomplete_dis);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                i = 10;
            } else if (this.mTotalTime < this.mSelMinRunTime) {
                this.mStatus = 10;
                Context context4 = getContext();
                Intrinsics.checkNotNull(context4);
                string = context4.getString(R.string.msg_finish_uncomplete_time);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                i = 9;
            } else {
                this.mStatus = 4;
                Context context5 = getContext();
                Intrinsics.checkNotNull(context5);
                string = context5.getString(R.string.msg_not_around_end);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                i = 12;
            }
        }
        SpannableString spannableString = new SpannableString(string + "上传后的数据我们将会存储，并提供给校方。");
        if (i2 > 0) {
            Context context6 = getContext();
            Intrinsics.checkNotNull(context6);
            spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context6, R.color.sport_green_cyan)), i2, i, 34);
        }
        return spannableString;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.CreditRunPIml
    public int getUnCompleteReason() {
        int i = this.mStatus;
        if (i == 2 || i == 4) {
            return 2;
        }
        if (i != 6) {
            return i != 10 ? 0 : 10;
        }
        return 1;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.RunEndContract.IPresenter
    public boolean hasStopTime() {
        return !SportRecordManager.getInstance().isUnFinish();
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.RunEndContract.IPresenter
    public boolean isAroundEnd() {
        List<FivePoint> list = this.mFivePoints;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (list.size() > 0) {
                List<FivePoint> list2 = this.mFivePoints;
                Intrinsics.checkNotNull(list2);
                FivePoint fivePoint = list2.get(0);
                if (getRunLocationService() != null) {
                    RunLocationService runLocationService = getRunLocationService();
                    Intrinsics.checkNotNull(runLocationService);
                    this.mIsAroundEnd = runLocationService.isAroundEnd(fivePoint.getGlat(), fivePoint.getGlon());
                }
            }
        }
        return this.mIsAroundEnd;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.RunEndContract.IPresenter
    public boolean isDisEnough() {
        return this.mDisEnough;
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
        return this.mDisEnough && this.mIsAroundEnd && this.mTotalTime >= ((long) this.mSelMinRunTime);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.RunEndContract.IPresenter
    public void setEndPointNonPass() {
        try {
            List<FivePoint> list = this.mFivePoints;
            if (list != null) {
                Intrinsics.checkNotNull(list);
                FivePoint fivePoint = list.get(0);
                if (fivePoint.getIsPass()) {
                    fivePoint.setIsPass(false);
                    this.mDbManager.saveOrUpdate(fivePoint);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl
    public void showHandleNetworkTime() {
        T t = this.mView;
        if (t != 0) {
            Intrinsics.checkNotNull(t);
            ((CreditRunContract.IView) t).showHandleNetworkTime();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void stepChanged(int step) {
    }
}
