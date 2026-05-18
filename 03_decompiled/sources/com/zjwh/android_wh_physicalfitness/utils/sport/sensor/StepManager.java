package com.zjwh.android_wh_physicalfitness.utils.sport.sensor;

import android.content.Context;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.entity.database.StepsPerTenSec;
import com.zjwh.android_wh_physicalfitness.utils.SportLogUtils;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.log.Log;
import com.zjwh.android_wh_physicalfitness.utils.sport.RunLocationManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import org.xutils.ex.DbException;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001d\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u001f\u001a\u00020 J\u0018\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0006H\u0002J\u0010\u0010%\u001a\u00020 2\u0006\u0010&\u001a\u00020'H\u0002J \u0010(\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u0006H\u0002J\u0010\u0010,\u001a\u00020 2\u0006\u0010-\u001a\u00020\u0006H\u0016J\u0010\u0010.\u001a\u00020 2\u0006\u0010-\u001a\u00020\u0006H\u0016J\u0006\u0010/\u001a\u00020 J\u0010\u00100\u001a\u00020 2\u0006\u00101\u001a\u00020\bH\u0016J\u0010\u00102\u001a\u00020 2\u0006\u00103\u001a\u00020\bH\u0016J\u0010\u00104\u001a\u00020 2\u0006\u00105\u001a\u00020\u0006H\u0016J\u0010\u00106\u001a\u00020 2\u0006\u0010-\u001a\u00020\u0006H\u0016J&\u00107\u001a\u00020 2\u0006\u00105\u001a\u00020\u00062\u0006\u00108\u001a\u00020\u00182\u0006\u00109\u001a\u00020\u00062\u0006\u0010:\u001a\u00020\nJ&\u0010;\u001a\u00020 2\u0006\u00105\u001a\u00020\u00062\u0006\u00108\u001a\u00020\u00182\u0006\u00109\u001a\u00020\u00062\u0006\u0010:\u001a\u00020\nJ\u000e\u0010<\u001a\u00020 2\u0006\u0010=\u001a\u00020\nJ\u000e\u0010>\u001a\u00020 2\u0006\u0010?\u001a\u00020\fJ\u000e\u0010@\u001a\u00020 2\u0006\u0010A\u001a\u00020\u0014J\u0006\u0010B\u001a\u00020 J\u0010\u0010C\u001a\u00020 2\u0006\u00101\u001a\u00020\bH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/sport/sensor/StepManager;", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/sensor/OnSensorListener;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "mAccelerateStep", "", "mAvgDiff", "", "mBeginTime", "", "mCallback", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/sensor/SensorCallback;", "mContext", "mCurCountStep", "mCurDetectorStep", "mDiff", "mDiffCount", "mDiffSum", "mIsValid", "", "mLastCountStep", "mLastDetectorStep", "mLastDistance", "", "mLastStep", "mMaxDiff", "mMinDiff", "mSensorManager", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/sensor/ISensorManager;", "mStep", "calculateStep", "", "emitSensorCallbackDrop", "callbackType", "", "stepDelta", "emitSportSensorDiag", "json", "Lorg/json/JSONObject;", "getStep", "countStep", "accelerateStep", "detectorStep", "onAccelerateStepChanged", "step", "onCountStepChanged", "onDestroy", "onDiffChanged", "diff", "onOrientationChanged", "x", "onScreenState", CommonConstant.ReqAccessTokenParam.STATE_LABEL, "onStepChanged", "saveStep", "TotalDistance", "queueNum", "flag", "saveStepSpeed", "setBeginTime", "beginTime", "setCallback", br.f.L, "setValid", "isValid", "startSensor", "stepChanged", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class StepManager implements OnSensorListener {
    private int mAccelerateStep;
    private float mAvgDiff;
    private long mBeginTime;

    @Nullable
    private SensorCallback mCallback;

    @NotNull
    private final Context mContext;
    private int mCurCountStep;
    private int mCurDetectorStep;
    private float mDiff;
    private int mDiffCount;
    private float mDiffSum;
    private boolean mIsValid;
    private int mLastCountStep;
    private int mLastDetectorStep;
    private double mLastDistance;
    private int mLastStep;
    private float mMaxDiff;
    private float mMinDiff;

    @NotNull
    private final ISensorManager mSensorManager;
    private int mStep;

    public StepManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.mMinDiff = 1000.0f;
        this.mDiffCount = 1;
        this.mContext = context;
        SensorManager sensorManager = new SensorManager();
        this.mSensorManager = sensorManager;
        sensorManager.initSensor(context);
        sensorManager.setCallback(this);
    }

    private final void emitSensorCallbackDrop(String callbackType, int stepDelta) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(a.InterfaceC0463a.hnadsd, "sensor_callback_drop");
            jSONObject.put("callback_type", callbackType);
            jSONObject.put("step_delta", stepDelta);
            jSONObject.put("is_valid", false);
            jSONObject.put("accepted", false);
            emitSportSensorDiag(jSONObject);
        } catch (Exception unused) {
        }
    }

    private final void emitSportSensorDiag(JSONObject json) {
        SensorDiag.emitSportSensorDiag(this.mContext, json);
    }

    private final int getStep(int countStep, int accelerateStep, int detectorStep) {
        return (countStep <= 0 || accelerateStep <= 0 || detectorStep <= 0) ? countStep > 0 ? countStep : detectorStep > 0 ? detectorStep : accelerateStep : MathKt.roundToInt(((countStep + accelerateStep) + detectorStep) / 3.0f);
    }

    private final void stepChanged(float diff) {
        float f = this.mMaxDiff;
        if (diff > f) {
            f = diff;
        }
        this.mMaxDiff = f;
        if (diff > 0.01d) {
            float f2 = this.mMinDiff;
            if (diff < f2) {
                f2 = diff;
            }
            this.mMinDiff = f2;
            float f3 = this.mDiffSum + diff;
            this.mDiffSum = f3;
            int i = this.mDiffCount;
            this.mAvgDiff = f3 / i;
            this.mDiffCount = i + 1;
        }
    }

    public final void calculateStep() {
        int i = this.mCurCountStep - this.mLastCountStep;
        int i2 = i > 8 ? 8 : i;
        int i3 = this.mCurDetectorStep - this.mLastDetectorStep;
        int i4 = i3 > 8 ? 8 : i3;
        Log.i(RunLocationManager.LOG_TAG_STEP, "count: " + i + " accelerateStep: " + this.mAccelerateStep + " detectorTemp: " + i3);
        int step = getStep(i2, this.mAccelerateStep, i4);
        int i5 = step <= 8 ? step : 8;
        String str = (i2 <= 0 || this.mAccelerateStep <= 0 || i4 <= 0) ? i2 > 0 ? "count_only" : i4 > 0 ? "detector_only" : "accelerate_only" : "three_avg";
        boolean z = i == 0 && this.mAccelerateStep == 0 && i3 == 0;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(a.InterfaceC0463a.hnadsd, "step_calc_snapshot");
            jSONObject.put("is_valid", this.mIsValid);
            jSONObject.put("step_source_count_raw", i);
            jSONObject.put("step_source_count_capped", i2);
            jSONObject.put("step_source_accelerate", this.mAccelerateStep);
            jSONObject.put("step_source_detector_raw", i3);
            jSONObject.put("step_source_detector_capped", i4);
            jSONObject.put("step_calc_method", str);
            jSONObject.put("step_final_raw", step);
            jSONObject.put("step_final_capped", i5);
            jSONObject.put("step_total_after", this.mStep + i5);
            jSONObject.put("cur_count_total", this.mCurCountStep);
            jSONObject.put("cur_detector_total", this.mCurDetectorStep);
            if (z && this.mIsValid) {
                jSONObject.put("warn", "all_sensor_zero_while_valid");
            }
            emitSportSensorDiag(jSONObject);
        } catch (Exception unused) {
        }
        Log.i(RunLocationManager.LOG_TAG_STEP, "real: " + i5);
        this.mStep = this.mStep + i5;
        stepChanged(this.mDiff);
        this.mLastCountStep = this.mCurCountStep;
        this.mLastDetectorStep = this.mCurDetectorStep;
        this.mAccelerateStep = 0;
        SensorCallback sensorCallback = this.mCallback;
        if (sensorCallback != null) {
            sensorCallback.onStep(this.mStep);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.sensor.OnSensorListener
    public void onAccelerateStepChanged(int step) {
        if (!this.mIsValid && step != 0) {
            emitSensorCallbackDrop("accelerate", step);
        }
        if (this.mIsValid) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(a.InterfaceC0463a.hnadsd, "sensor_callback");
                jSONObject.put("callback_type", "accelerate");
                jSONObject.put("step_delta", step);
                jSONObject.put("cur_accelerate_after", this.mAccelerateStep + step);
                jSONObject.put("is_valid", true);
                jSONObject.put("accepted", true);
                emitSportSensorDiag(jSONObject);
            } catch (Exception unused) {
            }
            this.mAccelerateStep += step;
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.sensor.OnSensorListener
    public void onCountStepChanged(int step) {
        if (!this.mIsValid && step != 0) {
            emitSensorCallbackDrop(a.Q0, step);
        }
        if (this.mIsValid) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(a.InterfaceC0463a.hnadsd, "sensor_callback");
                jSONObject.put("callback_type", a.Q0);
                jSONObject.put("step_delta", step);
                jSONObject.put("cur_count_after", this.mCurCountStep + step);
                jSONObject.put("is_valid", true);
                jSONObject.put("accepted", true);
                emitSportSensorDiag(jSONObject);
            } catch (Exception unused) {
            }
            this.mCurCountStep += step;
        }
    }

    public final void onDestroy() {
        this.mSensorManager.onDestroy();
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.sensor.OnSensorListener
    public void onDiffChanged(float diff) {
        this.mDiff = diff;
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.sensor.OnSensorListener
    public void onOrientationChanged(float x) {
        SensorCallback sensorCallback = this.mCallback;
        if (sensorCallback != null) {
            sensorCallback.onOrientationChanged(x);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.sensor.OnSensorListener
    public void onScreenState(int state) {
        SensorCallback sensorCallback = this.mCallback;
        if (sensorCallback != null) {
            sensorCallback.onScreenState(state);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.sensor.OnSensorListener
    public void onStepChanged(int step) {
        if (!this.mIsValid && step != 0) {
            emitSensorCallbackDrop("detector", step);
        }
        if (this.mIsValid) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(a.InterfaceC0463a.hnadsd, "sensor_callback");
                jSONObject.put("callback_type", "detector");
                jSONObject.put("step_delta", step);
                jSONObject.put("cur_detector_after", this.mCurDetectorStep + step);
                jSONObject.put("is_valid", true);
                jSONObject.put("accepted", true);
                emitSportSensorDiag(jSONObject);
            } catch (Exception unused) {
            }
            this.mCurDetectorStep += step;
        }
    }

    public final void saveStep(int state, double TotalDistance, int queueNum, long flag) {
        int i = this.mStep - this.mLastStep;
        double d = TotalDistance - this.mLastDistance;
        long currentTimeMillis = System.currentTimeMillis();
        Log.i(RunLocationManager.LOG_TAG_STEP, "temp: [" + i + "] distance: [" + d + "] totalStep: [" + this.mStep + "] flag: [" + flag + "]");
        StepsPerTenSec stepsPerTenSec = new StepsPerTenSec(i, this.mBeginTime, currentTimeMillis, flag, this.mMaxDiff, this.mMinDiff, this.mAvgDiff, state, queueNum);
        this.mMaxDiff = 0.0f;
        this.mMinDiff = 1000.0f;
        this.mAvgDiff = 0.0f;
        this.mDiffSum = 0.0f;
        this.mDiffCount = 1;
        this.mBeginTime = currentTimeMillis;
        try {
            Utils.getDb().saveBindingId(stepsPerTenSec);
        } catch (DbException e) {
            e.printStackTrace();
            SportLogUtils.getInstanceLog().writeLogToSDCard("步频存储异常");
        }
        this.mLastDistance = TotalDistance;
        this.mLastStep = this.mStep;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(3:2|3|4)|(5:5|6|7|8|9)|10|11|12|13|14|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00f1, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00f2, code lost:
    
        r0.printStackTrace();
        com.zjwh.android_wh_physicalfitness.utils.SportLogUtils.getInstanceLog().writeLogToSDCard("步频、配速存储异常");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void saveStepSpeed(int r24, double r25, int r27, long r28) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.sport.sensor.StepManager.saveStepSpeed(int, double, int, long):void");
    }

    public final void setBeginTime(long beginTime) {
        this.mBeginTime = beginTime;
    }

    public final void setCallback(@NotNull SensorCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.mCallback = callback;
    }

    public final void setValid(boolean isValid) {
        boolean z = this.mIsValid;
        this.mIsValid = isValid;
        if (z != isValid) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(a.InterfaceC0463a.hnadsd, "step_valid_state_change");
                jSONObject.put("is_valid_before", z);
                jSONObject.put("is_valid_after", isValid);
                jSONObject.put("step_total_at_change", this.mStep);
                jSONObject.put("cur_count_total", this.mCurCountStep);
                jSONObject.put("cur_detector_total", this.mCurDetectorStep);
                jSONObject.put("last_count_snap", this.mLastCountStep);
                jSONObject.put("last_detector_snap", this.mLastDetectorStep);
                jSONObject.put("accelerate_pending", this.mAccelerateStep);
                emitSportSensorDiag(jSONObject);
            } catch (Exception unused) {
            }
            if (isValid) {
                this.mLastCountStep = this.mCurCountStep;
                this.mLastDetectorStep = this.mCurDetectorStep;
                this.mAccelerateStep = 0;
            }
        }
    }

    public final void startSensor() {
        this.mSensorManager.startSensor();
    }
}
