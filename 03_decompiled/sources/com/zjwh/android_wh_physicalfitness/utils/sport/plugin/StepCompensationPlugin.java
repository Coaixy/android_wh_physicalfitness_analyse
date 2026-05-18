package com.zjwh.android_wh_physicalfitness.utils.sport.plugin;

import com.google.android.exoplayer2.C;
import com.zjwh.android_wh_physicalfitness.entity.database.MyLocation;
import com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.sport.SportRecordManager;
import com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/sport/plugin/StepCompensationPlugin;", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/plugin/IRunPlugin;", "()V", "lastCompensateStep", "", "stepLastTime", "", "onTimeTick", "", "totalTime", "context", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/plugin/RunContext;", "useStep2Distance", "ctx", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class StepCompensationPlugin implements IRunPlugin {
    private int lastCompensateStep;
    private long stepLastTime;

    private final void useStep2Distance(long totalTime, RunContext ctx) {
        double selDistance = SportRecordManager.getInstance().getSelDistance() * 0.2d;
        boolean z = ctx.getUnValidCount() > 2;
        if (ctx.getStepCompensation() + ctx.getTempStepDistance() >= selDistance || !z || ctx.getNoStartPoint()) {
            this.lastCompensateStep = 0;
            return;
        }
        double d = 0.0d;
        double totalSteps = this.lastCompensateStep > 0 ? (ctx.getTotalSteps() - this.lastCompensateStep) * 0.8d : 0.0d;
        if (ctx.getIsPaused()) {
            ctx.setTempStepDistance2(ctx.getTempStepDistance2() + totalSteps);
        } else {
            if (ctx.getStepCompensation() + ctx.getTempStepDistance() + totalSteps > selDistance) {
                totalSteps = (selDistance - ctx.getStepCompensation()) - ctx.getTempStepDistance();
            }
            ctx.setTempStepDistance(ctx.getTempStepDistance() + totalSteps);
            ctx.setTotalDistance(ctx.getTotalDistance() + totalSteps);
            long currentTimeMillis = System.currentTimeMillis();
            if (ctx.getCallback() != null) {
                long j = this.stepLastTime;
                if (currentTimeMillis - j >= C.DEFAULT_SEEK_FORWARD_INCREMENT_MS) {
                    if (totalSteps > 0.0d && currentTimeMillis - j > 0) {
                        d = (currentTimeMillis - j) / (AppExtendKt.ceilToPrecision(totalSteps) * 60);
                    }
                    long totalSteps2 = totalTime > 0 ? (ctx.getTotalSteps() * 60) / totalTime : 0L;
                    RunLocationCallback callback = ctx.getCallback();
                    Intrinsics.checkNotNull(callback, "null cannot be cast to non-null type com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback");
                    callback.speedChanged(d, totalSteps2);
                    RunLocationCallback callback2 = ctx.getCallback();
                    Intrinsics.checkNotNull(callback2, "null cannot be cast to non-null type com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback");
                    callback2.distanceChanged(ctx.getTotalDistance(), false);
                    RunLocationCallback callback3 = ctx.getCallback();
                    Intrinsics.checkNotNull(callback3, "null cannot be cast to non-null type com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback");
                    callback3.changeSignal(1);
                    this.stepLastTime = currentTimeMillis;
                }
            }
        }
        this.lastCompensateStep = ctx.getTotalSteps();
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    @NotNull
    public String getPluginId() {
        return IRunPlugin.DefaultImpls.getPluginId(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    public void onDestroy() {
        IRunPlugin.DefaultImpls.onDestroy(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    public void onFinish(@NotNull RunContext runContext) {
        IRunPlugin.DefaultImpls.onFinish(this, runContext);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    public void onInit(@NotNull RunContext runContext) {
        IRunPlugin.DefaultImpls.onInit(this, runContext);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    public void onLocationUpdate(@NotNull MyLocation myLocation, boolean z, @NotNull RunContext runContext) {
        IRunPlugin.DefaultImpls.onLocationUpdate(this, myLocation, z, runContext);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    public void onPauseChanged(boolean z, @NotNull RunContext runContext) {
        IRunPlugin.DefaultImpls.onPauseChanged(this, z, runContext);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    public void onRecovery(@NotNull RunContext runContext) {
        IRunPlugin.DefaultImpls.onRecovery(this, runContext);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    public void onTimeTick(long totalTime, @NotNull RunContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!context.getIsValid() || context.getNoStartPoint()) {
            return;
        }
        useStep2Distance(totalTime, context);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    public void onValid(@NotNull RunContext runContext) {
        IRunPlugin.DefaultImpls.onValid(this, runContext);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    public void onValidPoint(@NotNull MyLocation myLocation, double d, double d2, @NotNull RunContext runContext) {
        IRunPlugin.DefaultImpls.onValidPoint(this, myLocation, d, d2, runContext);
    }
}
