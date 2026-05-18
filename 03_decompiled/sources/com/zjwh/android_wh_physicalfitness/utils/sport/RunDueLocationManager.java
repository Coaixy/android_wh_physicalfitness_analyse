package com.zjwh.android_wh_physicalfitness.utils.sport;

import android.content.Context;
import com.zjwh.android_wh_physicalfitness.entity.database.FivePoint;
import com.zjwh.android_wh_physicalfitness.listener.LocationCallback;
import com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.sw.map.entity.SWLatLng;
import java.util.List;
import org.xutils.ex.DbException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class RunDueLocationManager extends RunLocationManager2 {
    public RunDueLocationManager(Context context) {
        super(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0060 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0036 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean getSportStatus() {
        /*
            r9 = this;
            r0 = 0
            r1 = 1
            com.zjwh.android_wh_physicalfitness.utils.sport.SportRecordManager r2 = com.zjwh.android_wh_physicalfitness.utils.sport.SportRecordManager.getInstance()     // Catch: java.lang.Exception -> L57
            java.util.List r2 = r2.getFivePoint()     // Catch: java.lang.Exception -> L57
            com.zjwh.android_wh_physicalfitness.utils.sport.SportRecordManager r3 = com.zjwh.android_wh_physicalfitness.utils.sport.SportRecordManager.getInstance()     // Catch: java.lang.Exception -> L57
            int r3 = r3.getSelDistance()     // Catch: java.lang.Exception -> L57
            double r3 = (double) r3     // Catch: java.lang.Exception -> L57
            double r5 = r9.mTotalDistance     // Catch: java.lang.Exception -> L57
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 > 0) goto L1b
            r3 = r1
            goto L1c
        L1b:
            r3 = r0
        L1c:
            com.zjwh.android_wh_physicalfitness.utils.sport.SportRecordManager r4 = com.zjwh.android_wh_physicalfitness.utils.sport.SportRecordManager.getInstance()     // Catch: java.lang.Exception -> L30
            int r4 = r4.getSelMinRunTime()     // Catch: java.lang.Exception -> L30
            if (r4 <= 0) goto L33
            long r5 = r9.mTotalTime     // Catch: java.lang.Exception -> L30
            long r7 = (long) r4
            int r4 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r4 < 0) goto L2e
            goto L33
        L2e:
            r4 = r0
            goto L34
        L30:
            r2 = move-exception
        L31:
            r4 = r1
            goto L5a
        L33:
            r4 = r1
        L34:
            if (r2 == 0) goto L5d
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Exception -> L50
            r5 = r0
        L3b:
            boolean r6 = r2.hasNext()     // Catch: java.lang.Exception -> L50
            if (r6 == 0) goto L52
            java.lang.Object r6 = r2.next()     // Catch: java.lang.Exception -> L50
            com.zjwh.android_wh_physicalfitness.entity.database.FivePoint r6 = (com.zjwh.android_wh_physicalfitness.entity.database.FivePoint) r6     // Catch: java.lang.Exception -> L50
            boolean r6 = r6.getIsPass()     // Catch: java.lang.Exception -> L50
            if (r6 == 0) goto L3b
            int r5 = r5 + 1
            goto L3b
        L50:
            r2 = move-exception
            goto L5a
        L52:
            r2 = 2
            if (r5 < r2) goto L5d
            r2 = r1
            goto L5e
        L57:
            r2 = move-exception
            r3 = r0
            goto L31
        L5a:
            r2.printStackTrace()
        L5d:
            r2 = r0
        L5e:
            if (r2 == 0) goto L65
            if (r3 == 0) goto L65
            if (r4 == 0) goto L65
            r0 = r1
        L65:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.sport.RunDueLocationManager.getSportStatus():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int passPoint(final com.zjwh.android_wh_physicalfitness.entity.database.FivePoint r11, final com.zjwh.sw.map.entity.SWLatLng r12, final int r13) throws org.xutils.ex.DbException {
        /*
            r10 = this;
            com.zjwh.sw.map.entity.SWLatLng r9 = new com.zjwh.sw.map.entity.SWLatLng
            double r1 = r11.getGlat()
            double r3 = r11.getGlon()
            double r5 = r11.getLat()
            double r7 = r11.getLon()
            r0 = r9
            r0.<init>(r1, r3, r5, r7)
            com.zjwh.sw.map.interfaces.IRunLocationControl r0 = r10.mLocationControl
            double r0 = r0.getDistance(r12, r9)
            r2 = 4627730092099895296(0x4039000000000000, double:25.0)
            int r12 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r0 = 0
            if (r12 > 0) goto L5d
            int r12 = r11.getIsFixed()
            r1 = 1
            if (r12 == r1) goto L2f
            r10.updateFivePoint(r11, r13)
        L2d:
            r12 = r0
            goto L3e
        L2f:
            boolean r12 = r10.getSportStatus()
            if (r12 == 0) goto L2d
            long r12 = r10.mTotalTime
            r2 = 30
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 <= 0) goto L2d
            r12 = r1
        L3e:
            java.util.List<com.zjwh.android_wh_physicalfitness.entity.database.FivePoint> r13 = r10.mFivePoints
            if (r13 == 0) goto L46
            int r0 = r13.size()
        L46:
            int r13 = 5 - r0
            com.zjwh.android_wh_physicalfitness.listener.LocationCallback r0 = r10.mCallback
            boolean r2 = r0 instanceof com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
            if (r2 == 0) goto L57
            com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback r0 = (com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback) r0
            int r11 = r11.getId()
            r0.passFivePoint(r11, r12, r13)
        L57:
            if (r12 == 0) goto L5c
            r11 = 2
            r0 = r11
            goto L5d
        L5c:
            r0 = r1
        L5d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.sport.RunDueLocationManager.passPoint(com.zjwh.android_wh_physicalfitness.entity.database.FivePoint, com.zjwh.sw.map.entity.SWLatLng, int):int");
    }

    private void updateFivePoint(FivePoint fivePoint, int position) throws DbException {
        fivePoint.setIsPass(true);
        Utils.getDb().saveOrUpdate(fivePoint);
        List<FivePoint> list = this.mFivePoints;
        if (list == null || list.size() <= position) {
            return;
        }
        this.mFivePoints.remove(position);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.RunLocationManager2
    public synchronized int getPointType(SWLatLng cur) {
        List<FivePoint> fivePointList = getFivePointList();
        if (fivePointList == null) {
            return 0;
        }
        for (int i = 0; i < fivePointList.size(); i++) {
            try {
                int passPoint = passPoint(fivePointList.get(i), cur, i);
                if (passPoint != 0) {
                    return passPoint;
                }
            } catch (DbException e) {
                e.printStackTrace();
                Utils.reportError("跑步服务更新五个点异常");
            }
        }
        return super.getPointType(cur);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.RunLocationManager2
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
