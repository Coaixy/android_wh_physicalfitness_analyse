package com.zjwh.android_wh_physicalfitness.utils.sport;

import com.huawei.hms.framework.common.ContainerUtils;
import com.zjwh.android_wh_physicalfitness.entity.RunRuleModel;
import com.zjwh.android_wh_physicalfitness.entity.database.AnalysisStateDB;
import com.zjwh.android_wh_physicalfitness.entity.database.MyLocation;
import com.zjwh.android_wh_physicalfitness.entity.database.SpeedPerTenSec;
import com.zjwh.android_wh_physicalfitness.entity.database.SportRecord;
import com.zjwh.android_wh_physicalfitness.entity.database.StepsPerTenSec;
import com.zjwh.android_wh_physicalfitness.entity.sport.AnalysisStateBean;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.sw.map.entity.LineBean;
import com.zjwh.sw.map.entity.SWLatLng;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.xutils.ex.DbException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class LocationAnalysisHelper {
    public static final int ANALYSIS_STATE_INVALID = 2;
    public static final int ANALYSIS_STATE_NORMAL = 0;
    public static final int ANALYSIS_STATE_TEMP = 1;
    private int intervalStepModel;
    private long mFirstTotalTime;
    private double mSpeedBottom;
    private double mSpeedTop;
    private int mStepBottom;
    private int mStepTop;
    private int mTimeInterval;
    private int speedStandard;
    private int stepsIndex;

    public interface AnalysisCallback {
        void doAnalysisDataResult(AnalysisStateBean analysisStateBean);
    }

    public LocationAnalysisHelper() {
        RunRuleModel runRuleModel = CacheDataUtils.getRunRuleModel();
        if (runRuleModel != null) {
            this.mTimeInterval = runRuleModel.getTimeInterval();
            this.mStepTop = runRuleModel.getStepTop();
            this.mStepBottom = runRuleModel.getStepBottom();
            this.mSpeedTop = runRuleModel.getSpeedTop();
            this.mSpeedBottom = runRuleModel.getSpeedBottom();
            this.intervalStepModel = runRuleModel.getIntervalStepModel();
            this.speedStandard = runRuleModel.getSpeedStandard();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AnalysisStateBean doingAnalysisData(SportRecord record, int queueNum) throws DbException {
        List<MyLocation> tempLocations = SportRecordManager.getInstance().getTempLocations(record, queueNum);
        if (tempLocations != null && tempLocations.size() != 0) {
            List<StepsPerTenSec> tempSteps = SportRecordManager.getInstance().getTempSteps(record);
            List<SpeedPerTenSec> tempSpeeds = SportRecordManager.getInstance().getTempSpeeds(record);
            int i = 0;
            MyLocation myLocation = (MyLocation) (queueNum == 0 ? tempLocations.get(0) : Utils.getDb().findById(MyLocation.class, Integer.valueOf(tempLocations.get(0).getId() - 1)));
            MyLocation myLocation2 = tempLocations.get(tempLocations.size() - 1);
            if (myLocation != null && myLocation2 != null) {
                long totalTime = myLocation2.getTotalTime() - myLocation.getTotalTime();
                double totalDis = myLocation2.getTotalDis() - myLocation.getTotalDis();
                if (totalTime == 0) {
                    return null;
                }
                double stepDistance = myLocation2.getStepDistance() - myLocation.getStepDistance();
                if (tempSteps != null) {
                    int size = tempSteps.size();
                    int i2 = this.stepsIndex;
                    if (size > i2) {
                        Iterator<StepsPerTenSec> it = tempSteps.subList(i2, tempSteps.size()).iterator();
                        while (it.hasNext()) {
                            i += it.next().getStepsNum();
                        }
                        this.stepsIndex = tempSteps.size();
                    }
                }
                DateUtil dateUtil = DateUtil.INSTANCE;
                AnalysisStateBean initStateBean = initStateBean(totalTime, totalDis, dateUtil.string2TimeMillis("yyyy-MM-dd HH:mm:ss", myLocation.getGainTime()), dateUtil.string2TimeMillis("yyyy-MM-dd HH:mm:ss", myLocation2.getGainTime()), this.mSpeedTop, this.mSpeedBottom, this.mTimeInterval, i, this.mStepTop, this.mStepBottom);
                handleStepAndSpeed(initStateBean.isValid(), tempSteps, tempSpeeds);
                initStateBean.setStep2Distance(stepDistance);
                saveDB(initStateBean, myLocation.getFlag());
                return initStateBean;
            }
        }
        return null;
    }

    private List<LineBean> handlePoint(MyLocation first, List<MyLocation> locations) throws DbException {
        ArrayList arrayList = new ArrayList();
        for (MyLocation myLocation : locations) {
            myLocation.setValidDis(first.getValidDis());
            myLocation.setValidTime(first.getValidTime());
            myLocation.setStepDistance(first.getStepDistance());
        }
        Utils.getDb().saveOrUpdate(locations);
        List<MyLocation> locationList = SportRecordManager.getInstance().getLocationList();
        if (locationList != null) {
            for (MyLocation myLocation2 : locationList) {
                arrayList.add(new LineBean(new SWLatLng(myLocation2.getgLat(), myLocation2.getgLng(), myLocation2.getLat(), myLocation2.getLng()), myLocation2.getType(), myLocation2.getSpeed(), myLocation2.getBdD()));
            }
        }
        return arrayList;
    }

    private void handleStepAndSpeed(boolean isValid, List<StepsPerTenSec> steps, List<SpeedPerTenSec> speeds) throws DbException {
        if (steps != null) {
            Iterator<StepsPerTenSec> it = steps.iterator();
            while (it.hasNext()) {
                it.next().setState(0);
            }
            Iterator<SpeedPerTenSec> it2 = speeds.iterator();
            while (it2.hasNext()) {
                it2.next().setState(isValid ? 0 : 2);
            }
            Utils.getDb().saveOrUpdate(steps);
            Utils.getDb().saveOrUpdate(speeds);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
    
        if (r5 >= (r33 * 0.7d)) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0048, code lost:
    
        r9 = 131072;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0056, code lost:
    
        if (r5 >= r33) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.zjwh.android_wh_physicalfitness.entity.sport.AnalysisStateBean initStateBean(long r17, double r19, long r21, long r23, double r25, double r27, long r29, int r31, int r32, int r33) {
        /*
            r16 = this;
            r0 = r17
            r2 = r19
            r4 = r33
            int r5 = r31 * 60
            long r5 = (long) r5
            long r5 = r5 / r0
            int r5 = (int) r5
            r6 = 0
            int r8 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r8 <= 0) goto L1d
            r6 = 1000(0x3e8, double:4.94E-321)
            long r6 = r6 * r0
            double r6 = (double) r6
            double r8 = com.zjwh.android_wh_physicalfitness.utils.AppExtendKt.ceilToPrecision(r19)
            r10 = 4633641066610819072(0x404e000000000000, double:60.0)
            double r8 = r8 * r10
            double r6 = r6 / r8
        L1d:
            r8 = 5
            int r8 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r8 > 0) goto L26
            r4 = 0
            r9 = 0
            goto L59
        L26:
            r10 = 2
            long r10 = r29 / r10
            int r8 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            r11 = 256(0x100, float:3.59E-43)
            if (r8 > 0) goto L4d
            r12 = 4604480259023595110(0x3fe6666666666666, double:0.7)
            double r14 = r25 * r12
            int r8 = (r6 > r14 ? 1 : (r6 == r14 ? 0 : -1))
            if (r8 >= 0) goto L3c
            goto L3d
        L3c:
            r11 = 0
        L3d:
            if (r32 > 0) goto L41
        L3f:
            r9 = 0
            goto L4a
        L41:
            double r14 = (double) r5
            double r9 = (double) r4
            double r9 = r9 * r12
            int r4 = (r14 > r9 ? 1 : (r14 == r9 ? 0 : -1))
            if (r4 >= 0) goto L3f
        L48:
            r9 = 131072(0x20000, float:1.83671E-40)
        L4a:
            r4 = r9
            r9 = r11
            goto L59
        L4d:
            int r8 = (r6 > r25 ? 1 : (r6 == r25 ? 0 : -1))
            if (r8 >= 0) goto L52
            goto L53
        L52:
            r11 = 0
        L53:
            if (r32 > 0) goto L56
            goto L3f
        L56:
            if (r5 >= r4) goto L3f
            goto L48
        L59:
            com.zjwh.android_wh_physicalfitness.entity.sport.AnalysisStateBean r8 = new com.zjwh.android_wh_physicalfitness.entity.sport.AnalysisStateBean
            r8.<init>()
            r8.setTotalTime(r0)
            r8.setDistance(r2)
            r0 = r21
            r8.setStartTime(r0)
            r0 = r23
            r8.setEndTime(r0)
            r8.setAvgSpeed(r6)
            long r0 = (long) r5
            r8.setAvgStep(r0)
            r0 = r9 | r4
            r8.setState(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = "：setState取值"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            org.xutils.common.util.LogUtil.d(r0)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.sport.LocationAnalysisHelper.initStateBean(long, double, long, long, double, double, long, int, int, int):com.zjwh.android_wh_physicalfitness.entity.sport.AnalysisStateBean");
    }

    private void saveDB(AnalysisStateBean bean, long flag) throws DbException {
        AnalysisStateDB analysisStateDB = new AnalysisStateDB();
        analysisStateDB.setDistance(Double.valueOf(bean.getDistance()));
        analysisStateDB.setEndTime(bean.getEndTime());
        analysisStateDB.setStartTime(bean.getStartTime());
        analysisStateDB.setAvgSpeed(Double.valueOf(bean.getAvgSpeed()));
        analysisStateDB.setAvgStep((int) bean.getAvgStep());
        analysisStateDB.setOriginAvgStep((int) bean.getAvgStep());
        analysisStateDB.setState(bean.getState());
        analysisStateDB.setFlag(flag);
        analysisStateDB.setSpeedStandard(this.speedStandard);
        analysisStateDB.setIntervalStepModel(this.intervalStepModel);
        Utils.getDb().saveOrUpdate(analysisStateDB);
    }

    public void analysisDataByAsync(final SportRecord record, final int queueNum) {
        new SafeAsyncTask<AnalysisStateBean>() { // from class: com.zjwh.android_wh_physicalfitness.utils.sport.LocationAnalysisHelper.1
            @Override // java.util.concurrent.Callable
            public AnalysisStateBean call() throws Exception {
                return LocationAnalysisHelper.this.doingAnalysisData(record, queueNum);
            }

            @Override // com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask
            public void onSuccess(AnalysisStateBean stateBean) throws Exception {
                super.onSuccess((AnonymousClass1) stateBean);
            }
        }.execute();
    }

    public void analysisDataBySync(long totalTime, int queueNum) {
        try {
            this.mFirstTotalTime = totalTime;
            doingAnalysisData(null, queueNum);
        } catch (DbException e) {
            e.printStackTrace();
        }
    }

    public List<AnalysisStateBean> getAnalysisStateList(long flag) throws DbException {
        List<AnalysisStateDB> analysisList = AnalysisStateDB.getAnalysisList(flag);
        ArrayList arrayList = new ArrayList();
        if (analysisList != null && analysisList.size() > 0) {
            for (AnalysisStateDB analysisStateDB : analysisList) {
                AnalysisStateBean analysisStateBean = new AnalysisStateBean();
                analysisStateBean.setStartTime(analysisStateDB.getStartTime());
                analysisStateBean.setEndTime(analysisStateDB.getEndTime());
                analysisStateBean.setAvgSpeed(analysisStateDB.getAvgSpeed().doubleValue());
                analysisStateBean.setAvgStep(analysisStateDB.getAvgStep());
                analysisStateBean.setState(analysisStateDB.getState());
                analysisStateBean.setDistance(analysisStateDB.getDistance().doubleValue());
                arrayList.add(analysisStateBean);
            }
        }
        return arrayList;
    }

    public int getState() {
        return this.mTimeInterval >= 10 ? 1 : 0;
    }

    public boolean nextQueue(long totalTime) {
        boolean z = totalTime - this.mFirstTotalTime >= ((long) this.mTimeInterval);
        if (z) {
            this.mFirstTotalTime = totalTime;
        }
        return z;
    }

    public void setFirstTotalTime(int queueNum, long timestamp) throws DbException {
        if (queueNum <= 0) {
            this.mFirstTotalTime = 0L;
            return;
        }
        MyLocation myLocation = (MyLocation) Utils.getDb().selector(MyLocation.class).where("flag", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(timestamp)).and("queueNum", ContainerUtils.KEY_VALUE_DELIMITER, Integer.valueOf(queueNum - 1)).orderBy("id", true).findFirst();
        if (myLocation != null) {
            this.mFirstTotalTime = myLocation.getTotalTime();
        }
    }
}
