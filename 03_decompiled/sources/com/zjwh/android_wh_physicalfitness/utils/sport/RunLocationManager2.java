package com.zjwh.android_wh_physicalfitness.utils.sport;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.google.android.exoplayer2.C;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.database.FivePoint;
import com.zjwh.android_wh_physicalfitness.entity.database.MyLocation;
import com.zjwh.android_wh_physicalfitness.entity.database.SpeedPerTenSec;
import com.zjwh.android_wh_physicalfitness.entity.database.StepsPerTenSec;
import com.zjwh.android_wh_physicalfitness.listener.LocationCallback;
import com.zjwh.android_wh_physicalfitness.listener.LocationWithTimeCallback;
import com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback;
import com.zjwh.android_wh_physicalfitness.utils.ActivityStack;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import com.zjwh.android_wh_physicalfitness.utils.GsonUtil;
import com.zjwh.android_wh_physicalfitness.utils.NotificationUtil;
import com.zjwh.android_wh_physicalfitness.utils.SPUtils;
import com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask;
import com.zjwh.android_wh_physicalfitness.utils.SportLogUtils;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.sport.sensor.MySensorListener;
import com.zjwh.android_wh_physicalfitness.utils.sport.sensor.OnSensorListener;
import com.zjwh.sw.map.entity.SWLatLng;
import com.zjwh.sw.sport.SWAesUtils;
import com.zjwh.sw.sport.SportJniUtils;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import org.xutils.ex.DbException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class RunLocationManager2 extends BaseLocationManager {
    private static final int INVALID_SPEED_LIMIT = 2;
    public static final int POINT_PASS_DISTANCE = 25;
    public static final String SP_KEY_GO_REBOOT = "goRebootTime";
    private static final String SP_KEY_LAST_GPS = "lastGpsTime";
    private static final long TIP_PAUSE_TIME = 1200;
    private int mAccelerateStep;
    LocationAnalysisHelper mAnalysisHelper;
    private float mAvgDiff;
    private long mBeginTime;
    int mChangeSpaceCount;
    private int mCurCountStep;
    private int mCurDetectorStep;
    private float mDiff;
    private int mDiffCount;
    private float mDiffSum;
    List<FivePoint> mFivePoints;
    private LocationGeoFenceHelper mGeoFenceHelper;
    private boolean mIsAlive;
    private boolean mIsFaceCheckPause;
    private boolean mIsFinish;
    boolean mIsOpenSpace;
    private boolean mIsPause;
    boolean mIsRecovery;
    boolean mIsTipShow;
    private int mLastCompensateStep;
    private int mLastCountStep;
    private int mLastDetectorStep;
    private double mLastDistance;
    SWLatLng mLastLatLng;
    private int mLastStep;
    private long mLastTime;
    private long mLastTotalTime;
    private SWLatLng mLastValidLatLng;
    private long mLastValidTime;
    int mLocationCount;
    private float mMaxDiff;
    private float mMinDiff;
    boolean mNoStartPoint;
    private int mPauseTime;
    private int mQueueNum;
    private int mScreenState;
    private MySensorListener mSensorListener;
    private int mStep;
    private double mStep2Distance;
    private long mStepLastTime;
    private double mTempStepDistance;
    private double mTempStepDistance2;
    private long mTimeOffset;
    double mTotalDistance;
    private int mUnValidCount;
    private long mUnValidTime;
    private int tipCount;

    public RunLocationManager2(Context context) {
        super(context);
        this.mIsTipShow = false;
        this.mIsOpenSpace = false;
        this.mNoStartPoint = true;
        this.mIsRecovery = false;
        this.mIsFinish = false;
        this.mIsPause = false;
        this.mIsFaceCheckPause = false;
        this.mIsAlive = false;
        this.mFivePoints = null;
        this.mTotalDistance = 0.0d;
        this.mScreenState = 1;
        this.mPauseTime = 0;
        this.mStep2Distance = 0.0d;
        this.mTempStepDistance = 0.0d;
        this.mTempStepDistance2 = 0.0d;
        this.mMaxDiff = 0.0f;
        this.mMinDiff = 1000.0f;
        this.mAvgDiff = 0.0f;
        this.mDiffSum = 0.0f;
        this.mAccelerateStep = 0;
        this.mDiffCount = 1;
    }

    private void calculateStep() {
        if (this.mCallback instanceof RunLocationCallback) {
            this.mStep += Math.min(getStep(Math.min(this.mCurCountStep - this.mLastCountStep, 8), this.mAccelerateStep, Math.min(this.mCurDetectorStep - this.mLastDetectorStep, 8)), 8);
            stepChanged(this.mDiff);
            this.mLastCountStep = this.mCurCountStep;
            this.mLastDetectorStep = this.mCurDetectorStep;
            this.mAccelerateStep = 0;
        }
    }

    private double getAvgSpeedBySpeed(final double speed) {
        if (speed == 0.0d) {
            return 0.0d;
        }
        return 50.0d / (speed * 3.0d);
    }

    private int getMaxPauseTime() {
        return CacheDataUtils.getRunRuleModel().getRunningPauseTime();
    }

    private double getSpeed(final double distance, final long curTime, final long lastTime, final long timerTime) {
        long j = curTime - lastTime;
        if (j != 0) {
            timerTime = j;
        }
        double ceilToPrecision = (distance <= 0.0d || timerTime <= 0) ? 0.0d : timerTime / (AppExtendKt.ceilToPrecision(distance) * 60.0d);
        if (ceilToPrecision <= 0.0d || ceilToPrecision > 10000.0d) {
            return 0.0d;
        }
        return ceilToPrecision;
    }

    private int getStep(int countStep, int accelerateStep, int detectorStep) {
        return (countStep <= 0 || accelerateStep <= 0 || detectorStep <= 0) ? countStep > 0 ? countStep : detectorStep > 0 ? detectorStep : accelerateStep : Math.round(((countStep + accelerateStep) + detectorStep) / 3.0f);
    }

    private long getTotalTime() {
        MyLocation location = SportRecordManager.getInstance().getLocation(null, true);
        if (location != null) {
            return location.getTotalTime();
        }
        return 0L;
    }

    private void handleFirstPoint(SWLatLng curLatLng, long curTime) {
        SportLogUtils.getInstanceLog().writeLogToSDCard("开始处理起点");
        this.mNoStartPoint = false;
        this.mLastValidLatLng = curLatLng;
        this.mLastValidTime = curTime;
        SPUtils.removeParam(Utils.SP_KEY_RUNNING_ANALYZE);
        Utils.errDataCollection(this.mChangeSpaceCount > 0 ? 50005 : 50002, Utils.getRunningAnalyzeUUID());
    }

    private void handleForceTip() {
        if ((System.currentTimeMillis() - this.mLastTime) - this.mTimeOffset <= 30000 || this.mScreenState != 2) {
            return;
        }
        int i = this.tipCount + 1;
        this.tipCount = i;
        LocationCallback locationCallback = this.mCallback;
        if ((locationCallback instanceof RunLocationCallback) && i == 3) {
            ((RunLocationCallback) locationCallback).tipForceLocation();
            this.tipCount = 0;
        }
    }

    private void handlePauseTime() {
        int i = this.mPauseTime + 1;
        this.mPauseTime = i;
        if (i == 30) {
            updateTotalPauseTime(i);
            this.mPauseTime = 0;
        }
    }

    private void handleTimeChange() {
        if (this.mCallback instanceof LocationWithTimeCallback) {
            if (!this.mIsValid) {
                long j = this.mUnValidTime + 1;
                this.mUnValidTime = j;
                if (j == 10) {
                    Utils.errDataCollection(10001, SportRecordManager.getInstance().getUUID());
                    return;
                }
                return;
            }
            calculateStep();
            useStep2Distance();
            LocationWithTimeCallback locationWithTimeCallback = (LocationWithTimeCallback) this.mCallback;
            long j2 = this.mTotalTime + 1;
            this.mTotalTime = j2;
            locationWithTimeCallback.timeChanged(j2);
            if (this.mTotalTime == 1) {
                this.mBeginTime = System.currentTimeMillis() - 1000;
            }
            if (this.mTotalTime % 10 == 0) {
                saveStepSpeed();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int handleValidPoint(double r10, double r12, com.zjwh.sw.map.entity.SWLatLng r14) {
        /*
            r9 = this;
            double r0 = r9.mTempStepDistance2
            double r10 = r10 - r0
            double r0 = r9.mTempStepDistance
            double r10 = r10 - r0
            r0 = 0
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 >= 0) goto L11
            double r2 = java.lang.Math.abs(r10)
            goto L12
        L11:
            r2 = r0
        L12:
            boolean r4 = r9.mIsPause
            r5 = 3
            if (r4 == 0) goto L2d
            double r10 = r9.mStep2Distance
            double r10 = r10 + r2
            r9.mStep2Distance = r10
            com.zjwh.android_wh_physicalfitness.utils.sport.LocationGeoFenceHelper r10 = r9.mGeoFenceHelper
            if (r10 == 0) goto Lb0
            com.zjwh.android_wh_physicalfitness.listener.LocationCallback r11 = r9.mCallback
            com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback r11 = (com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback) r11
            boolean r10 = r10.isInArea(r14)
            r11.changeInArea(r10)
            goto Lb0
        L2d:
            boolean r4 = r9.mIsRecovery
            r6 = 4611686018427387904(0x4000000000000000, double:2.0)
            r8 = 0
            if (r4 == 0) goto L6c
            com.zjwh.android_wh_physicalfitness.utils.SportLogUtils r10 = com.zjwh.android_wh_physicalfitness.utils.SportLogUtils.getInstanceLog()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r2 = "恢复跑步 是否拉活: "
            r11.append(r2)
            boolean r2 = r9.mIsAlive
            r11.append(r2)
            java.lang.String r11 = r11.toString()
            r10.writeLogToSDCard(r11)
            int r10 = (r12 > r6 ? 1 : (r12 == r6 ? 0 : -1))
            if (r10 < 0) goto L55
            r9.getPointType(r14)
        L55:
            boolean r10 = r9.mIsAlive
            if (r10 == 0) goto L5c
            r10 = 9
            goto L5e
        L5c:
            r10 = 8
        L5e:
            r9.mIsRecovery = r8
            r9.mNoStartPoint = r8
            double r11 = r9.mStep2Distance
            double r13 = r9.mTempStepDistance
            double r11 = r11 + r13
            r9.mStep2Distance = r11
        L69:
            r5 = r10
            r10 = r0
            goto La6
        L6c:
            com.zjwh.android_wh_physicalfitness.utils.sport.LocationGeoFenceHelper r4 = r9.mGeoFenceHelper
            if (r4 == 0) goto L83
            boolean r4 = r4.isInArea(r14)
            if (r4 != 0) goto L83
            double r10 = r9.mStep2Distance
            double r10 = r10 + r2
            r9.mStep2Distance = r10
            com.zjwh.android_wh_physicalfitness.listener.LocationCallback r10 = r9.mCallback
            com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback r10 = (com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback) r10
            r10.changeInArea(r8)
            return r5
        L83:
            int r12 = (r12 > r6 ? 1 : (r12 == r6 ? 0 : -1))
            if (r12 >= 0) goto L90
            double r10 = r9.mStep2Distance
            double r12 = r9.mTempStepDistance
            double r10 = r10 + r12
            r9.mStep2Distance = r10
            r10 = 7
            goto L69
        L90:
            int r12 = r9.getPointType(r14)
            double r13 = r9.mStep2Distance
            double r13 = r13 + r2
            r9.mStep2Distance = r13
            com.zjwh.android_wh_physicalfitness.utils.sport.LocationGeoFenceHelper r13 = r9.mGeoFenceHelper
            if (r13 == 0) goto La5
            com.zjwh.android_wh_physicalfitness.listener.LocationCallback r13 = r9.mCallback
            com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback r13 = (com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback) r13
            r14 = 1
            r13.changeInArea(r14)
        La5:
            r5 = r12
        La6:
            double r12 = r9.mTotalDistance
            int r14 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r14 <= 0) goto Lad
            r0 = r10
        Lad:
            double r12 = r12 + r0
            r9.mTotalDistance = r12
        Lb0:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.sport.RunLocationManager2.handleValidPoint(double, double, com.zjwh.sw.map.entity.SWLatLng):int");
    }

    private MyLocation initPoint(int count, double lat, double lng, String getTime, int locType, float radius, double bdAltitude, float bdDirection, int bdGpsStatus, float bdSpeed, double gLat, double gLng, int mockGps, String realAddress, String locationId, String coorType, int mockGpsProbability, double disToRealLocation) {
        MyLocation initPoint = Utils.initPoint(count, lat, lng, getTime, locType, radius, bdAltitude, bdDirection, bdGpsStatus, bdSpeed, gLat, gLng, mockGps, realAddress, this.mScreenState, locationId, coorType, mockGpsProbability, disToRealLocation);
        initPoint.setFlag(SportRecordManager.getInstance().getTimestamp());
        initPoint.setTotalTime(this.mTotalTime);
        initPoint.setValidTime(this.mTotalTime);
        initPoint.setQueueNum(this.mQueueNum);
        return initPoint;
    }

    private void initSensor(Context context) {
        MySensorListener mySensorListener = new MySensorListener(context.getApplicationContext());
        this.mSensorListener = mySensorListener;
        mySensorListener.setOnSensorListener(new OnSensorListener() { // from class: com.zjwh.android_wh_physicalfitness.utils.sport.RunLocationManager2.2
            @Override // com.zjwh.android_wh_physicalfitness.utils.sport.sensor.OnSensorListener
            public void onAccelerateStepChanged(int step) {
                RunLocationManager2 runLocationManager2 = RunLocationManager2.this;
                if (!runLocationManager2.mIsValid || runLocationManager2.mIsPause) {
                    return;
                }
                RunLocationManager2.this.mAccelerateStep += step;
            }

            @Override // com.zjwh.android_wh_physicalfitness.utils.sport.sensor.OnSensorListener
            public void onCountStepChanged(int step) {
                RunLocationManager2 runLocationManager2 = RunLocationManager2.this;
                if (!runLocationManager2.mIsValid || runLocationManager2.mIsPause) {
                    return;
                }
                RunLocationManager2.this.mCurCountStep += step;
            }

            @Override // com.zjwh.android_wh_physicalfitness.utils.sport.sensor.OnSensorListener
            public void onDiffChanged(float diff) {
                RunLocationManager2.this.mDiff = diff;
            }

            @Override // com.zjwh.android_wh_physicalfitness.utils.sport.sensor.OnSensorListener
            public void onOrientationChanged(float x) {
                RunLocationManager2 runLocationManager2 = RunLocationManager2.this;
                runLocationManager2.mXDirection = x;
                LocationCallback locationCallback = runLocationManager2.mCallback;
                if (locationCallback != null) {
                    locationCallback.locDataChanged(null, x);
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.utils.sport.sensor.OnSensorListener
            public void onScreenState(int state) {
                RunLocationManager2.this.mScreenState = state;
            }

            @Override // com.zjwh.android_wh_physicalfitness.utils.sport.sensor.OnSensorListener
            public void onStepChanged(int step) {
                RunLocationManager2 runLocationManager2 = RunLocationManager2.this;
                if (!runLocationManager2.mIsValid || runLocationManager2.mIsPause) {
                    return;
                }
                RunLocationManager2.this.mCurDetectorStep += step;
            }
        });
        this.mSensorListener.start();
    }

    private boolean isEquals(final SWLatLng curLatLng) {
        SWLatLng sWLatLng = this.mLastLatLng;
        return sWLatLng != null && sWLatLng.getGLat() == curLatLng.getGLat() && this.mLastLatLng.getGLon() == curLatLng.getGLon();
    }

    private void saveStepSpeed() {
        int i = this.mStep - this.mLastStep;
        double d = this.mTotalDistance - this.mLastDistance;
        long currentTimeMillis = System.currentTimeMillis();
        LocationAnalysisHelper locationAnalysisHelper = this.mAnalysisHelper;
        int state = locationAnalysisHelper != null ? locationAnalysisHelper.getState() : 0;
        long timestamp = SportRecordManager.getInstance().getTimestamp();
        StepsPerTenSec stepsPerTenSec = new StepsPerTenSec(i, this.mBeginTime, currentTimeMillis, timestamp, this.mMaxDiff, this.mMinDiff, this.mAvgDiff, state, this.mQueueNum);
        SpeedPerTenSec speedPerTenSec = new SpeedPerTenSec(d, this.mBeginTime, currentTimeMillis, timestamp, state, this.mQueueNum);
        this.mMaxDiff = 0.0f;
        this.mMinDiff = 1000.0f;
        this.mAvgDiff = 0.0f;
        this.mDiffSum = 0.0f;
        this.mDiffCount = 1;
        this.mBeginTime = currentTimeMillis;
        try {
            Utils.getDb().saveBindingId(stepsPerTenSec);
            Utils.getDb().saveBindingId(speedPerTenSec);
        } catch (DbException e) {
            e.printStackTrace();
            SportLogUtils.getInstanceLog().writeLogToSDCard("步频、配速存储异常");
        }
        this.mLastDistance = this.mTotalDistance;
        this.mLastStep = this.mStep;
    }

    @SuppressLint({"NewApi"})
    private void showNotification(Context context, String message) {
        new NotificationUtil(context).sendNotification(AVMDLDataLoader.KeyIsEnableEventInfo, context.getString(R.string.app_name), message, "pause", PendingIntent.getActivity(context, 0, new Intent(context, ActivityStack.INSTANCE.currentActivity().getClass()), 67108864), "");
    }

    private void stepChanged(float diff) {
        this.mMaxDiff = Math.max(diff, this.mMaxDiff);
        if (diff > 0.01d) {
            this.mMinDiff = Math.min(diff, this.mMinDiff);
            float f = this.mDiffSum + diff;
            this.mDiffSum = f;
            int i = this.mDiffCount;
            this.mAvgDiff = f / i;
            this.mDiffCount = i + 1;
        }
    }

    private void updateTotalPauseTime(long pauseTime) {
        long updateTotalPauseTime = SportRecordManager.getInstance().updateTotalPauseTime(pauseTime);
        if (updateTotalPauseTime == TIP_PAUSE_TIME || updateTotalPauseTime == getMaxPauseTime()) {
            showNotification(this.mContext, updateTotalPauseTime == TIP_PAUSE_TIME ? "本次跑步剩余暂停时长10分钟，请抓紧时间完成跑步" : "本次跑步暂停时间过长，已自动结束");
            LocationCallback locationCallback = this.mCallback;
            if (locationCallback instanceof RunLocationCallback) {
                ((RunLocationCallback) locationCallback).tipPauseTime(getMaxPauseTime() - updateTotalPauseTime, true);
            }
        }
    }

    private void useStep2Distance() {
        double selDistance = SportRecordManager.getInstance().getSelDistance() * 0.2d;
        boolean z = this.mUnValidCount > 2;
        double d = this.mStep2Distance;
        double d2 = this.mTempStepDistance;
        if (d + d2 >= selDistance || !z || this.mNoStartPoint) {
            this.mLastCompensateStep = 0;
            return;
        }
        double d3 = this.mLastCompensateStep > 0 ? (this.mStep - r2) * 0.8d : 0.0d;
        if (this.mIsPause) {
            this.mTempStepDistance2 += d3;
        } else {
            double d4 = (d + d2) + d3 > selDistance ? (selDistance - d) - d2 : d3;
            this.mTempStepDistance = d2 + d4;
            this.mTotalDistance += d4;
            long currentTimeMillis = System.currentTimeMillis();
            if (this.mCallback instanceof RunLocationCallback) {
                long j = this.mStepLastTime;
                if (currentTimeMillis - j >= C.DEFAULT_SEEK_FORWARD_INCREMENT_MS) {
                    double speed = getSpeed(d4, currentTimeMillis, j, 0L);
                    long j2 = this.mTotalTime;
                    ((RunLocationCallback) this.mCallback).speedChanged(speed, j2 != 0 ? (this.mStep * 60) / j2 : 0L);
                    ((RunLocationCallback) this.mCallback).distanceChanged(this.mTotalDistance, false);
                    ((RunLocationCallback) this.mCallback).changeSignal(1);
                    this.mStepLastTime = System.currentTimeMillis();
                }
            }
        }
        this.mLastCompensateStep = this.mStep;
    }

    private void writeLog(final MyLocation locationBean, final int conScenario, final String provider) {
        new SafeAsyncTask<Void>() { // from class: com.zjwh.android_wh_physicalfitness.utils.sport.RunLocationManager2.1
            @Override // java.util.concurrent.Callable
            public Void call() throws Exception {
                SportLogUtils.getInstanceLog().writeLogToSDCard(SWAesUtils.encrtpyByJni(GsonUtil.getInstance().toJson(locationBean), SportJniUtils.getSecretKey(2)) + " 室内外置信度: " + conScenario + " 提供者: " + provider);
                return null;
            }
        }.execute();
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void aliveStart(boolean isPause, boolean isValid, long totalTime) {
        this.mIsValid = isValid;
        this.mTotalTime = totalTime;
        this.mIsAlive = true;
        setPause(isPause);
        setRecovery();
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void analysisDataSync() {
        LocationAnalysisHelper locationAnalysisHelper = this.mAnalysisHelper;
        if (locationAnalysisHelper != null) {
            locationAnalysisHelper.analysisDataBySync(this.mTotalTime, this.mQueueNum);
            this.mQueueNum++;
        }
    }

    public List<FivePoint> getFivePointList() {
        List<FivePoint> list = this.mFivePoints;
        long flag = (list == null || list.size() <= 0) ? 0L : this.mFivePoints.get(0).getFlag();
        if (this.mFivePoints == null || SportRecordManager.getInstance().getTimestamp() != flag) {
            List<FivePoint> fivePoint = SportRecordManager.getInstance().getFivePoint();
            this.mFivePoints = fivePoint;
            if (fivePoint != null) {
                if (fivePoint.size() != 5) {
                    this.mFivePoints.clear();
                    this.mFivePoints = null;
                    SportLogUtils.getInstanceLog().writeLogToSDCard("跑步服务获取五个点错误");
                } else {
                    Iterator<FivePoint> it = this.mFivePoints.iterator();
                    while (it.hasNext()) {
                        if (it.next().getIsPass()) {
                            it.remove();
                        }
                    }
                }
            }
        }
        return this.mFivePoints;
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public SWLatLng getLastLatLng() {
        return this.mLastLatLng;
    }

    public synchronized int getPointType(final SWLatLng cur) {
        return 0;
    }

    public void handleInValidPoint() {
        this.mUnValidCount++;
    }

    @Override // com.zjwh.sw.map.interfaces.listener.ILocationCallBack
    public void handleRunData(int count, double gLat, double gLng, String getTime, int locType, float radius, boolean isGPSLocation, double bdAltitude, float bdDirection, int bdGpsStatus, float bdSpeed, double bLat, double bLng, int userIndoorState, String provider, int mockGpsStrategy, String realAddress, String locationId, String coorType, int mockGpsProbability, double disToRealLocation) {
        long j;
        int i;
        if (isGPSLocation) {
            SPUtils.applyParam(SP_KEY_LAST_GPS, Long.valueOf(System.currentTimeMillis()));
        }
        if (this.mIsTipShow || this.mIsFinish) {
            return;
        }
        int i2 = this.mLocationCount;
        if (i2 < 10) {
            this.mLocationCount = i2 + 1;
        }
        try {
            Date string2Date = DateUtil.INSTANCE.string2Date("yyyy-MM-dd HH:mm:ss", getTime);
            long time = string2Date != null ? string2Date.getTime() : System.currentTimeMillis();
            SWLatLng sWLatLng = new SWLatLng(gLat, gLng, bLat, bLng);
            try {
                MyLocation initPoint = initPoint(count, bLat, bLng, getTime, locType, radius, bdAltitude, bdDirection, bdGpsStatus, bdSpeed, gLat, gLng, mockGpsStrategy, realAddress, locationId, coorType, mockGpsProbability, disToRealLocation);
                try {
                    double d = 0.0d;
                    if (SportJniUtils.isValidPoint(bdGpsStatus, bdSpeed, count, radius, isGPSLocation, isEquals(sWLatLng))) {
                        this.mUnValidCount = 0;
                        SWLatLng sWLatLng2 = this.mLastValidLatLng;
                        double distance = sWLatLng2 == null ? 0.0d : this.mLocationControl.getDistance(sWLatLng, sWLatLng2);
                        double speed = getSpeed(distance, time, this.mLastValidTime, (this.mTotalTime - this.mLastTotalTime) * 1000);
                        double avgSpeedBySpeed = speed > 0.0d ? getAvgSpeedBySpeed(speed) : 0.0d;
                        if (!this.mNoStartPoint || this.mIsRecovery) {
                            j = time;
                            i = handleValidPoint(distance, speed, sWLatLng);
                            this.mTempStepDistance = 0.0d;
                            this.mTempStepDistance2 = 0.0d;
                            this.mLastValidLatLng = sWLatLng;
                            this.mLastValidTime = j;
                            this.mLastTotalTime = this.mTotalTime;
                            initPoint.setAvgSpeed(Utils.convertDouble(avgSpeedBySpeed));
                            initPoint.setSpeed(Utils.convertDouble(speed));
                        } else {
                            j = time;
                            handleFirstPoint(sWLatLng, j);
                            i = 5;
                        }
                        LocationAnalysisHelper locationAnalysisHelper = this.mAnalysisHelper;
                        if (locationAnalysisHelper != null && locationAnalysisHelper.nextQueue(this.mTotalTime)) {
                            this.mAnalysisHelper.analysisDataByAsync(null, this.mQueueNum);
                            this.mQueueNum++;
                        }
                        d = speed;
                    } else {
                        j = time;
                        handleInValidPoint();
                        i = -1;
                    }
                    initPoint.setType(i);
                    initPoint.setTotalDis(this.mTotalDistance);
                    initPoint.setStepDistance(this.mStep2Distance);
                    initPoint.setValidDis(this.mTotalDistance);
                    Utils.getDb().saveBindingId(initPoint);
                    this.mLastLatLng = sWLatLng;
                    this.mLastTime = j;
                    if (this.mTimeOffset == 0) {
                        this.mTimeOffset = System.currentTimeMillis() - this.mLastTime;
                    }
                    LocationCallback locationCallback = this.mCallback;
                    if (locationCallback instanceof RunLocationCallback) {
                        if (!this.mNoStartPoint || this.mIsRecovery) {
                            ((RunLocationCallback) locationCallback).speedChanged(d, 0L);
                            ((RunLocationCallback) this.mCallback).distanceChanged(this.mTotalDistance, false);
                            ((RunLocationCallback) this.mCallback).latLngChanged(initPoint);
                        }
                        ((RunLocationCallback) this.mCallback).changeSignal(i != -1 ? 2 : 1);
                    }
                    if (initPoint.getType() == -1) {
                        writeLog(initPoint, userIndoorState, provider);
                    }
                } catch (DbException e) {
                    e = e;
                    e.printStackTrace();
                    SportLogUtils.getInstanceLog().writeLogToSDCard("跑步服务存储点位异常");
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                    SportLogUtils.getInstanceLog().writeLogToSDCard("跑步服务处理点位异常");
                }
            } catch (DbException e3) {
                e = e3;
            } catch (Exception e4) {
                e = e4;
            }
        } catch (DbException e5) {
            e = e5;
        } catch (Exception e6) {
            e = e6;
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.BaseLocationManager
    public void handleTime() {
        handleForceTip();
        if (this.mIsPause && !this.mIsFaceCheckPause) {
            handlePauseTime();
        }
        if (this.mTotalTime == -1) {
            this.mTotalTime = getTotalTime();
        }
        if (this.mCallback == null || this.mIsPause || this.mIsFaceCheckPause || this.mIsFinish) {
            return;
        }
        handleTimeChange();
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.BaseLocationManager, com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void initLocationControl(Intent intent) {
        if (intent.getBooleanExtra("extra_service_restart", false)) {
            this.mNoStartPoint = false;
        } else {
            this.mIsRecovery = false;
            this.mNoStartPoint = true;
        }
        super.initLocationControl(intent);
        this.mLocationControl.setIsRun(true);
        initSensor(this.mContext);
    }

    public boolean isGPSBad() {
        long longValue = ((Long) SPUtils.getParam(SP_KEY_LAST_GPS, 0L)).longValue();
        long longValue2 = ((Long) SPUtils.getParam("goRebootTime", 0L)).longValue();
        long currentTimeMillis = System.currentTimeMillis() - longValue;
        long currentTimeMillis2 = (System.currentTimeMillis() - SystemClock.elapsedRealtime()) - longValue2;
        return (currentTimeMillis2 <= 0 || currentTimeMillis2 >= 600000) && !((currentTimeMillis > 0L ? 1 : (currentTimeMillis == 0L ? 0 : -1)) > 0 && (currentTimeMillis > 600000L ? 1 : (currentTimeMillis == 600000L ? 0 : -1)) < 0);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.BaseLocationManager, com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void onDestroy() {
        super.onDestroy();
        MySensorListener mySensorListener = this.mSensorListener;
        if (mySensorListener != null) {
            mySensorListener.stop();
            this.mSensorListener = null;
        }
    }

    @Override // com.zjwh.sw.map.interfaces.listener.ILocationCallBack
    public void satelliteChanged(int satelliteNum) {
        LocationCallback locationCallback = this.mCallback;
        if (locationCallback != null && (locationCallback instanceof RunLocationCallback)) {
            ((RunLocationCallback) locationCallback).satelliteChanged(satelliteNum);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void setAnalysisHelper(LocationAnalysisHelper helper) {
        this.mAnalysisHelper = helper;
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void setFaceCheckPause(boolean isFaceCheckPause) {
        this.mIsFaceCheckPause = isFaceCheckPause;
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void setFinish() {
        this.mIsFinish = true;
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void setGeoFenceHelper(LocationGeoFenceHelper helper) {
        this.mGeoFenceHelper = helper;
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void setPause(boolean isPause) {
        this.mIsPause = isPause;
        if (!isPause || this.mIsFaceCheckPause) {
            return;
        }
        LocationCallback locationCallback = this.mCallback;
        if (locationCallback instanceof RunLocationCallback) {
            ((RunLocationCallback) locationCallback).tipPauseTime((getMaxPauseTime() - SportRecordManager.getInstance().getTotalPauseTime()) - this.mPauseTime, false);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void setRecovery() {
        this.mIsRecovery = true;
        this.mBeginTime = System.currentTimeMillis();
        try {
            MyLocation location = SportRecordManager.getInstance().getLocation(null, true);
            if (location != null) {
                this.mLastLatLng = new SWLatLng(location.getgLat(), location.getgLng(), location.getLat(), location.getLng());
                DateUtil dateUtil = DateUtil.INSTANCE;
                Date string2Date = dateUtil.string2Date("yyyy-MM-dd HH:mm:ss", location.getGainTime());
                this.mLastTime = string2Date != null ? string2Date.getTime() : System.currentTimeMillis();
                this.mStep2Distance = location.getStepDistance();
                this.mTotalDistance = location.getTotalDis();
                int queueNum = location.getQueueNum();
                this.mQueueNum = queueNum;
                LocationAnalysisHelper locationAnalysisHelper = this.mAnalysisHelper;
                if (locationAnalysisHelper != null) {
                    locationAnalysisHelper.setFirstTotalTime(queueNum, location.getFlag());
                    if (this.mAnalysisHelper.nextQueue(location.getTotalTime())) {
                        this.mQueueNum++;
                    }
                }
                MyLocation location2 = SportRecordManager.getInstance().getLocation(-1, true);
                if (location2 != null) {
                    this.mLastValidLatLng = new SWLatLng(location2.getgLat(), location2.getgLng(), location2.getLat(), location2.getLng());
                    Date string2Date2 = dateUtil.string2Date("yyyy-MM-dd HH:mm:ss", location2.getGainTime());
                    this.mLastValidTime = string2Date2 != null ? string2Date2.getTime() : System.currentTimeMillis();
                    this.mTempStepDistance = location.getTotalDis() - location2.getTotalDis();
                }
            }
        } catch (DbException e) {
            e.printStackTrace();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void setTipDismiss() {
        this.mIsTipShow = false;
        this.mIsOpenSpace = true;
    }
}
