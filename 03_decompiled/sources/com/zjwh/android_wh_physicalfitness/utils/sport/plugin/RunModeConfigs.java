package com.zjwh.android_wh_physicalfitness.utils.sport.plugin;

import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¨\u0006\n"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/sport/plugin/RunModeConfigs;", "", "()V", "basePlugins", "", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/plugin/IRunPlugin;", "endRun", "outdoor", "randomRun", "sequenceRun", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunModeConfigs {

    @NotNull
    public static final RunModeConfigs INSTANCE = new RunModeConfigs();

    private RunModeConfigs() {
    }

    private final List<IRunPlugin> basePlugins() {
        return CollectionsKt.listOf((Object[]) new IRunPlugin[]{new StepCountPlugin(), new StepCompensationPlugin(), new FreezeDetectionPlugin(), new PauseTimeLimitPlugin(null, 1, null)});
    }

    @NotNull
    public final List<IRunPlugin> endRun() {
        return CollectionsKt.plus((Collection) basePlugins(), (Iterable) CollectionsKt.listOf((Object[]) new IRunPlugin[]{new GeoFencePlugin(), new AnalysisPlugin()}));
    }

    @NotNull
    public final List<IRunPlugin> outdoor() {
        return CollectionsKt.listOf((Object[]) new IRunPlugin[]{new StepCountPlugin(), new StepCompensationPlugin(), new FreezeDetectionPlugin(), new PauseTimeLimitPlugin(1800L)});
    }

    @NotNull
    public final List<IRunPlugin> randomRun() {
        return CollectionsKt.plus((Collection) basePlugins(), (Iterable) CollectionsKt.listOf((Object[]) new IRunPlugin[]{new GeoFencePlugin(), new AnalysisPlugin(), new FivePointPlugin(PointCheckStrategy.RANDOM, "随机跑")}));
    }

    @NotNull
    public final List<IRunPlugin> sequenceRun() {
        return CollectionsKt.plus((Collection) basePlugins(), (Iterable) CollectionsKt.listOf((Object[]) new IRunPlugin[]{new GeoFencePlugin(), new AnalysisPlugin(), new FivePointPlugin(PointCheckStrategy.SEQUENTIAL, "顺序跑")}));
    }
}
