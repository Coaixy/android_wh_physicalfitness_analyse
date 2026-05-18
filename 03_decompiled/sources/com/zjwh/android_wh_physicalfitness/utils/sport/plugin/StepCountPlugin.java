package com.zjwh.android_wh_physicalfitness.utils.sport.plugin;

import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.zjwh.android_wh_physicalfitness.entity.database.MyLocation;
import com.zjwh.android_wh_physicalfitness.entity.database.StepsPerTenSec;
import com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback;
import com.zjwh.android_wh_physicalfitness.utils.sport.SportRecordManager;
import com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin;
import com.zjwh.android_wh_physicalfitness.utils.sport.sensor.SensorCallback;
import com.zjwh.android_wh_physicalfitness.utils.sport.sensor.StepManager;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0007H\u0016J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u0007H\u0016J\u0010\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0007H\u0016J\u0010\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0005H\u0016J\u0010\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0005H\u0016J\u0018\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\r\u001a\u00020\u0007H\u0016J\u0010\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0007H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/sport/plugin/StepCountPlugin;", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/plugin/IRunPlugin;", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/sensor/SensorCallback;", "()V", "lastStepOffset", "", "runContextRef", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/plugin/RunContext;", "stepManager", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/sensor/StepManager;", "onDestroy", "", "onInit", "context", "onOrientationChanged", "x", "", "onPauseChanged", "isPaused", "", "onRecovery", "onScreenState", CommonConstant.ReqAccessTokenParam.STATE_LABEL, "onStep", "step", "onTimeTick", "totalTime", "", "onValid", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStepCountPlugin.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StepCountPlugin.kt\ncom/zjwh/android_wh_physicalfitness/utils/sport/plugin/StepCountPlugin\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,82:1\n1855#2,2:83\n*S KotlinDebug\n*F\n+ 1 StepCountPlugin.kt\ncom/zjwh/android_wh_physicalfitness/utils/sport/plugin/StepCountPlugin\n*L\n58#1:83,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class StepCountPlugin implements IRunPlugin, SensorCallback {
    private int lastStepOffset;

    @Nullable
    private RunContext runContextRef;

    @Nullable
    private StepManager stepManager;

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    @NotNull
    public String getPluginId() {
        return IRunPlugin.DefaultImpls.getPluginId(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    public void onDestroy() {
        StepManager stepManager = this.stepManager;
        if (stepManager != null) {
            stepManager.onDestroy();
        }
        this.stepManager = null;
        this.runContextRef = null;
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    public void onFinish(@NotNull RunContext runContext) {
        IRunPlugin.DefaultImpls.onFinish(this, runContext);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    public void onInit(@NotNull RunContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.runContextRef = context;
        StepManager stepManager = new StepManager(context.getAppContext());
        stepManager.setCallback(this);
        stepManager.startSensor();
        this.stepManager = stepManager;
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    public void onLocationUpdate(@NotNull MyLocation myLocation, boolean z, @NotNull RunContext runContext) {
        IRunPlugin.DefaultImpls.onLocationUpdate(this, myLocation, z, runContext);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.sensor.SensorCallback
    public void onOrientationChanged(float x) {
        RunLocationCallback callback;
        RunContext runContext = this.runContextRef;
        if (runContext == null || (callback = runContext.getCallback()) == null) {
            return;
        }
        callback.locDataChanged(null, x);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    public void onPauseChanged(boolean isPaused, @NotNull RunContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        StepManager stepManager = this.stepManager;
        if (stepManager != null) {
            stepManager.setValid(context.getIsValid() && !isPaused);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    public void onRecovery(@NotNull RunContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        StepManager stepManager = this.stepManager;
        if (stepManager != null) {
            stepManager.setBeginTime(System.currentTimeMillis());
        }
        try {
            List<StepsPerTenSec> stepList = SportRecordManager.getInstance().getStepList();
            if (stepList == null || !(!stepList.isEmpty())) {
                return;
            }
            Iterator<T> it = stepList.iterator();
            int i = 0;
            while (it.hasNext()) {
                i += ((StepsPerTenSec) it.next()).getStepsNum();
            }
            this.lastStepOffset = i;
        } catch (Exception unused) {
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.sensor.SensorCallback
    public void onScreenState(int state) {
        RunContext runContext = this.runContextRef;
        if (runContext == null) {
            return;
        }
        runContext.setScreenState(state);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.sensor.SensorCallback
    public void onStep(int step) {
        RunContext runContext = this.runContextRef;
        if (runContext == null) {
            return;
        }
        runContext.setTotalSteps(step + this.lastStepOffset);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    public void onTimeTick(long totalTime, @NotNull RunContext context) {
        StepManager stepManager;
        StepManager stepManager2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!context.getIsValid() || context.getIsPaused()) {
            return;
        }
        if (totalTime == 1 && (stepManager2 = this.stepManager) != null) {
            stepManager2.setBeginTime(System.currentTimeMillis() - 1000);
        }
        StepManager stepManager3 = this.stepManager;
        if (stepManager3 != null) {
            stepManager3.calculateStep();
        }
        if (totalTime <= 0 || totalTime % 10 != 0 || (stepManager = this.stepManager) == null) {
            return;
        }
        stepManager.saveStepSpeed(0, context.getTotalDistance(), context.getQueueNum(), SportRecordManager.getInstance().getTimestamp());
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    public void onValid(@NotNull RunContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        StepManager stepManager = this.stepManager;
        if (stepManager != null) {
            stepManager.setValid(context.getIsValid() && !context.getIsPaused());
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    public void onValidPoint(@NotNull MyLocation myLocation, double d, double d2, @NotNull RunContext runContext) {
        IRunPlugin.DefaultImpls.onValidPoint(this, myLocation, d, d2, runContext);
    }
}
