package com.zjwh.android_wh_physicalfitness.utils.sport.plugin;

import com.zjwh.android_wh_physicalfitness.entity.database.MyLocation;
import com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback;
import com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/sport/plugin/FreezeDetectionPlugin;", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/plugin/IRunPlugin;", "()V", "tipCount", "", "onTimeTick", "", "totalTime", "", "context", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/plugin/RunContext;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class FreezeDetectionPlugin implements IRunPlugin {
    private int tipCount;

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
        if ((System.currentTimeMillis() - context.getLastLocationTime()) - context.getTimeOffset() <= 30000 || context.getScreenState() != 2) {
            return;
        }
        this.tipCount++;
        if (context.getCallback() == null || this.tipCount != 3) {
            return;
        }
        RunLocationCallback callback = context.getCallback();
        Intrinsics.checkNotNull(callback, "null cannot be cast to non-null type com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback");
        callback.tipForceLocation();
        this.tipCount = 0;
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
