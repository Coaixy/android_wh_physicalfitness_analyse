package com.zjwh.android_wh_physicalfitness.utils.sport;

import android.content.Context;
import android.content.Intent;
import com.zjwh.android_wh_physicalfitness.entity.database.SportRecordV2;
import com.zjwh.android_wh_physicalfitness.listener.LocationCallback;
import com.zjwh.android_wh_physicalfitness.listener.LocationWithTimeCallback;
import com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.map.MapControlManager;
import com.zjwh.android_wh_physicalfitness.utils.sport.sensor.SensorCallback;
import com.zjwh.android_wh_physicalfitness.utils.sport.sensor.StepManager;
import com.zjwh.map.gaode.GaoDeIndoorLocationControl;
import com.zjwh.sw.map.entity.SWLatLng;
import com.zjwh.sw.map.interfaces.IIndoorLocationControl;
import com.zjwh.sw.map.interfaces.listener.IOnceLocationCallback;
import org.xutils.ex.DbException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class RunExerciseLocationManager extends BaseLocationManager implements IOnceLocationCallback, SensorCallback {
    private boolean mIsFinish;
    private boolean mIsPause;
    private int mLastStep;
    private IIndoorLocationControl mLocationControl;
    private int mPauseTime;
    private int mStep;
    private StepManager mStepManager;

    public RunExerciseLocationManager(Context context) {
        super(context);
        this.mIsFinish = false;
        this.mIsPause = false;
        this.mPauseTime = 0;
        this.mLastStep = 0;
    }

    private void handlePauseTime() {
        this.mPauseTime++;
        LocationCallback locationCallback = this.mCallback;
        if (locationCallback instanceof RunLocationCallback) {
            ((RunLocationCallback) locationCallback).tipPauseTime(SportRecordV2Manager.getInstance().getTotalPauseTime() + this.mPauseTime, false);
        }
        if (this.mPauseTime == 30) {
            SportRecordV2Manager.getInstance().updateTotalPauseTime(this.mPauseTime);
            this.mPauseTime = 0;
        }
    }

    private void handleTimeChange() {
        LocationCallback locationCallback = this.mCallback;
        if (locationCallback instanceof LocationWithTimeCallback) {
            long j = this.mTotalTime;
            this.mTotalTime = j + 1;
            ((LocationWithTimeCallback) locationCallback).timeChanged(j);
            if (this.mIsValid) {
                StepManager stepManager = this.mStepManager;
                if (stepManager != null && (this.mCallback instanceof RunLocationCallback)) {
                    if (this.mTotalTime == 1) {
                        stepManager.setBeginTime(System.currentTimeMillis() - 1000);
                    }
                    this.mStepManager.calculateStep();
                    if (this.mTotalTime % 10 == 0) {
                        this.mStepManager.saveStep(0, 0.0d, 0, SportRecordV2Manager.getInstance().getTimestamp());
                    }
                }
                LocationCallback locationCallback2 = this.mCallback;
                if (locationCallback2 instanceof RunLocationCallback) {
                    ((RunLocationCallback) locationCallback2).stepChanged(this.mStep);
                }
                updateSportRecord();
            }
        }
    }

    private void updateSportRecord() {
        try {
            SportRecordV2 sportRecord = SportRecordV2Manager.getInstance().getSportRecord(5, 0);
            if (sportRecord != null) {
                sportRecord.setTotalStep(this.mStep);
                sportRecord.setTotalTime(this.mTotalTime);
                Utils.getDb().saveOrUpdate(sportRecord);
            }
        } catch (DbException e) {
            e.printStackTrace();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void aliveStart(boolean isPause, boolean isValid, long totalTime) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void analysisDataSync() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public SWLatLng getLastLatLng() {
        return null;
    }

    @Override // com.zjwh.sw.map.interfaces.listener.ILocationCallBack
    public void handleRunData(int count, double gLat, double gLng, String getTime, int locType, float radius, boolean isGPSLocation, double bdAltitude, float bdDirection, int bdGpsStatus, float bdSpeed, double bLat, double bLng, int userIndoorState, String provider, int mockGpsStrategy, String realAddress, String locationId, String coorType, int mockGpsProbability, double disToRealLocation) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.BaseLocationManager
    public void handleTime() {
        if (this.mIsPause) {
            handlePauseTime();
        }
        if (this.mTotalTime == -1) {
            this.mTotalTime = 0L;
        }
        if (this.mCallback == null || this.mIsPause || this.mIsFinish) {
            return;
        }
        handleTimeChange();
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.BaseLocationManager, com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void initLocationControl(Intent intent) {
        GaoDeIndoorLocationControl indoorLocationControl = MapControlManager.INSTANCE.getIndoorLocationControl(this);
        this.mLocationControl = indoorLocationControl;
        indoorLocationControl.initLocation(this.mContext);
        startTime();
        StepManager stepManager = new StepManager(this.mContext);
        this.mStepManager = stepManager;
        stepManager.setCallback(this);
        this.mStepManager.startSensor();
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.BaseLocationManager, com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void onDestroy() {
        super.onDestroy();
        IIndoorLocationControl iIndoorLocationControl = this.mLocationControl;
        if (iIndoorLocationControl != null) {
            iIndoorLocationControl.onDestroy();
            this.mLocationControl = null;
        }
        StepManager stepManager = this.mStepManager;
        if (stepManager != null) {
            stepManager.onDestroy();
            this.mStepManager = null;
        }
    }

    @Override // com.zjwh.sw.map.interfaces.listener.IOnceLocationCallback
    public void onLocationChanged(double lat, double lng, String address, int code) {
        if (code == 0) {
            try {
                SportRecordV2 sportRecord = SportRecordV2Manager.getInstance().getSportRecord(5, -1);
                sportRecord.setAddress(address);
                sportRecord.setLatitude(lat);
                sportRecord.setLongitude(lng);
                Utils.getDb().saveOrUpdate(sportRecord);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.sensor.SensorCallback
    public void onOrientationChanged(float x) {
        this.mXDirection = x;
        LocationCallback locationCallback = this.mCallback;
        if (locationCallback != null) {
            locationCallback.locDataChanged(null, x);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.sensor.SensorCallback
    public void onScreenState(int state) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.sensor.SensorCallback
    public void onStep(int step) {
        this.mStep = this.mLastStep + step;
    }

    @Override // com.zjwh.sw.map.interfaces.listener.ILocationCallBack
    public void satelliteChanged(int satelliteNum) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void setAnalysisHelper(LocationAnalysisHelper helper) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void setFaceCheckPause(boolean isFaceCheckPause) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void setFinish() {
        this.mIsFinish = true;
        StepManager stepManager = this.mStepManager;
        if (stepManager != null) {
            stepManager.saveStep(0, 0.0d, 0, SportRecordV2Manager.getInstance().getTimestamp());
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void setGeoFenceHelper(LocationGeoFenceHelper helper) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void setPause(boolean isPause) {
        this.mIsPause = isPause;
        StepManager stepManager = this.mStepManager;
        if (stepManager != null) {
            stepManager.setValid(this.mIsValid && !isPause);
        }
        if (this.mIsPause) {
            LocationCallback locationCallback = this.mCallback;
            if (locationCallback instanceof RunLocationCallback) {
                ((RunLocationCallback) locationCallback).tipPauseTime(SportRecordV2Manager.getInstance().getTotalPauseTime() + this.mPauseTime, true);
            }
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void setRecovery() {
        StepManager stepManager = this.mStepManager;
        if (stepManager != null) {
            stepManager.setBeginTime(System.currentTimeMillis());
        }
        SportRecordV2 sportRecord = SportRecordV2Manager.getInstance().getSportRecord(5, 0);
        if (sportRecord != null) {
            this.mTotalTime = sportRecord.getTotalTime();
            if (sportRecord.getTotalStep() > this.mStep) {
                this.mLastStep = sportRecord.getTotalStep();
            }
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void setTipDismiss() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.BaseLocationManager, com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void setValid() {
        super.setValid();
        StepManager stepManager = this.mStepManager;
        if (stepManager != null) {
            stepManager.setValid(this.mIsValid && !this.mIsPause);
        }
    }
}
