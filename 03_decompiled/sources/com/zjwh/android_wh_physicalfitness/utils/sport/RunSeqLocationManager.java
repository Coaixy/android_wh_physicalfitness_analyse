package com.zjwh.android_wh_physicalfitness.utils.sport;

import android.content.Context;
import com.zjwh.android_wh_physicalfitness.entity.database.FivePoint;
import com.zjwh.android_wh_physicalfitness.listener.LocationCallback;
import com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback;
import com.zjwh.android_wh_physicalfitness.utils.AppDiagLogStore;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.sw.map.entity.SWLatLng;
import java.util.List;
import org.xutils.ex.DbException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
class RunSeqLocationManager extends RunLocationManager {
    private boolean mDiagLoggedFirstGetPointType;

    public RunSeqLocationManager(Context context) {
        super(context);
    }

    private int passPoint(final FivePoint fivePoint, final SWLatLng cur) throws DbException {
        int i;
        SWLatLng sWLatLng = new SWLatLng(fivePoint.getGlat(), fivePoint.getGlon(), fivePoint.getLat(), fivePoint.getLon());
        AppDiagLogStore appDiagLogStore = AppDiagLogStore.INSTANCE;
        appDiagLogStore.appendTextLine(this.mContext.getApplicationContext(), "顺序跑 开始计算距离 cur" + cur + "target" + sWLatLng);
        double distance = this.mLocationControl.getDistance(cur, sWLatLng);
        appDiagLogStore.appendTextLine(this.mContext.getApplicationContext(), "顺序跑 点位数据距离" + distance + "经过的五个点" + fivePoint + "获取到的点位" + cur);
        if (distance <= 25.0d) {
            updateFivePoint(fivePoint);
            i = 2;
        } else {
            i = 0;
        }
        handleNearFivePoint(fivePoint, distance);
        return i;
    }

    private void updateFivePoint(FivePoint fivePoint) throws DbException {
        fivePoint.setIsPass(true);
        Utils.getDb().saveOrUpdate(fivePoint);
        LocationCallback locationCallback = this.mCallback;
        if (locationCallback instanceof RunLocationCallback) {
            ((RunLocationCallback) locationCallback).passFivePoint(fivePoint.getPosition());
        }
        List<FivePoint> list = this.mFivePoints;
        if (list != null && list.size() > 0) {
            this.mFivePoints.remove(0);
        }
        AppDiagLogStore.INSTANCE.appendTextLine(this.mContext.getApplicationContext(), "顺序跑 更新点位" + fivePoint);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.RunLocationManager
    public synchronized int getPointType(SWLatLng cur) {
        try {
            List<FivePoint> fivePointList = getFivePointList();
            if (!this.mDiagLoggedFirstGetPointType) {
                this.mDiagLoggedFirstGetPointType = true;
                AppDiagLogStore.INSTANCE.appendTextLine(this.mContext.getApplicationContext(), "[LocDiag] RunSeqLocationManager.getPointType firstCall listSize=" + (fivePointList == null ? -1 : fivePointList.size()) + " recordFlag=" + SportRecordManager.getInstance().getTimestamp() + " cur=" + cur);
            }
            if (fivePointList == null || fivePointList.size() <= 0) {
                AppDiagLogStore.INSTANCE.appendTextLine(this.mContext.getApplicationContext(), "顺序跑 五个点数据为空" + cur);
                return 0;
            }
            try {
                FivePoint fivePoint = fivePointList.get(0);
                if (fivePoint.getPosition() == 999) {
                    return 0;
                }
                return passPoint(fivePoint, cur);
            } catch (DbException e) {
                e.printStackTrace();
                AppDiagLogStore.INSTANCE.appendTextLine(this.mContext.getApplicationContext(), "顺序跑服务更新五个点出现异常" + e.getLocalizedMessage());
                Utils.reportError("顺序跑服务更新五个点出现异常");
                return super.getPointType(cur);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.RunLocationManager
    public void handleInValidPoint() {
        super.handleInValidPoint();
        if (!this.mNoStartPoint || this.mIsRecovery) {
            return;
        }
        int i = this.mLocationCount;
        if (i == 10 || (this.mIsOpenSpace && i == 5)) {
            LocationCallback locationCallback = this.mCallback;
            if (locationCallback instanceof RunLocationCallback) {
                this.mLocationCount = 0;
                this.mIsTipShow = true;
                if (!this.mIsOpenSpace) {
                    ((RunLocationCallback) locationCallback).showSpaceTip(true, false);
                } else {
                    this.mChangeSpaceCount++;
                    ((RunLocationCallback) locationCallback).showSpaceTip(false, isGPSBad() && this.mChangeSpaceCount >= 2);
                }
            }
        }
    }
}
