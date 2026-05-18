package com.zjwh.android_wh_physicalfitness.utils.sport.plugin;

import com.zjwh.android_wh_physicalfitness.entity.database.MyLocation;
import com.zjwh.android_wh_physicalfitness.utils.sport.LocationAnalysisHelper;
import com.zjwh.android_wh_physicalfitness.utils.sport.SportRecordManager;
import com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xutils.ex.DbException;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u001a\u0010\f\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J(\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/sport/plugin/AnalysisPlugin;", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/plugin/IRunPlugin;", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/plugin/AnalysisAware;", "()V", "helper", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/LocationAnalysisHelper;", "queueNum", "", "onAnalysisDataSync", "", "context", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/plugin/RunContext;", "onAnalysisHelperSet", "onFinish", "onRecovery", "onValid", "onValidPoint", "location", "Lcom/zjwh/android_wh_physicalfitness/entity/database/MyLocation;", "distance", "", "speed", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AnalysisPlugin implements IRunPlugin, AnalysisAware {

    @Nullable
    private LocationAnalysisHelper helper;
    private int queueNum;

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    @NotNull
    public String getPluginId() {
        return IRunPlugin.DefaultImpls.getPluginId(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.AnalysisAware
    public void onAnalysisDataSync(@NotNull RunContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LocationAnalysisHelper locationAnalysisHelper = this.helper;
        if (locationAnalysisHelper != null) {
            locationAnalysisHelper.analysisDataBySync(context.getTotalTime(), this.queueNum);
        }
        int i = this.queueNum + 1;
        this.queueNum = i;
        context.setQueueNum(i);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.AnalysisAware
    public void onAnalysisHelperSet(@Nullable LocationAnalysisHelper helper, @NotNull RunContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.helper = helper;
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    public void onDestroy() {
        IRunPlugin.DefaultImpls.onDestroy(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    public void onFinish(@NotNull RunContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        onAnalysisDataSync(context);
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
    public void onRecovery(@NotNull RunContext context) {
        LocationAnalysisHelper locationAnalysisHelper;
        Intrinsics.checkNotNullParameter(context, "context");
        int queueNum = context.getQueueNum();
        this.queueNum = queueNum;
        try {
            LocationAnalysisHelper locationAnalysisHelper2 = this.helper;
            if (locationAnalysisHelper2 != null) {
                locationAnalysisHelper2.setFirstTotalTime(queueNum, SportRecordManager.getInstance().getTimestamp());
            }
            MyLocation location = SportRecordManager.getInstance().getLocation(null, true);
            if (location == null || (locationAnalysisHelper = this.helper) == null) {
                return;
            }
            Intrinsics.checkNotNull(locationAnalysisHelper);
            if (locationAnalysisHelper.nextQueue(location.getTotalTime())) {
                int i = this.queueNum + 1;
                this.queueNum = i;
                context.setQueueNum(i);
            }
        } catch (DbException unused) {
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    public void onTimeTick(long j, @NotNull RunContext runContext) {
        IRunPlugin.DefaultImpls.onTimeTick(this, j, runContext);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    public void onValid(@NotNull RunContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.queueNum = 0;
        context.setQueueNum(0);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    public void onValidPoint(@NotNull MyLocation location, double distance, double speed, @NotNull RunContext context) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(context, "context");
        LocationAnalysisHelper locationAnalysisHelper = this.helper;
        if (locationAnalysisHelper != null && locationAnalysisHelper.nextQueue(context.getTotalTime())) {
            locationAnalysisHelper.analysisDataByAsync(null, this.queueNum);
            int i = this.queueNum + 1;
            this.queueNum = i;
            context.setQueueNum(i);
        }
    }
}
