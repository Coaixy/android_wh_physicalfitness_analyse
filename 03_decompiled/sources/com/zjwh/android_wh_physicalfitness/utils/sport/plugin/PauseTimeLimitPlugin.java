package com.zjwh.android_wh_physicalfitness.utils.sport.plugin;

import com.zjwh.android_wh_physicalfitness.entity.database.MyLocation;
import com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import com.zjwh.android_wh_physicalfitness.utils.sport.SportRecordManager;
import com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\b\u001a\u00020\u0003H\u0002J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/sport/plugin/PauseTimeLimitPlugin;", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/plugin/IRunPlugin;", "fixedMaxPauseSeconds", "", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "localPauseSeconds", "", "getMaxPauseTime", "onPauseChanged", "", "isPaused", "", "context", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/plugin/RunContext;", "onTimeTick", "totalTime", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPauseTimeLimitPlugin.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PauseTimeLimitPlugin.kt\ncom/zjwh/android_wh_physicalfitness/utils/sport/plugin/PauseTimeLimitPlugin\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,65:1\n1#2:66\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class PauseTimeLimitPlugin implements IRunPlugin {
    private static final long DEFAULT_MAX_PAUSE_SECONDS = 1800;

    @Nullable
    private final Long fixedMaxPauseSeconds;
    private int localPauseSeconds;

    /* JADX WARN: Multi-variable type inference failed */
    public PauseTimeLimitPlugin() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final long getMaxPauseTime() {
        Long l = this.fixedMaxPauseSeconds;
        if (l != null) {
            return l.longValue();
        }
        try {
            long runningPauseTime = CacheDataUtils.getRunRuleModel().getRunningPauseTime();
            return runningPauseTime > 0 ? runningPauseTime : DEFAULT_MAX_PAUSE_SECONDS;
        } catch (Exception unused) {
            return DEFAULT_MAX_PAUSE_SECONDS;
        }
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
    public void onPauseChanged(boolean isPaused, @NotNull RunContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isPaused) {
            this.localPauseSeconds = 0;
        } else if (this.localPauseSeconds > 0) {
            SportRecordManager.getInstance().updateTotalPauseTime(this.localPauseSeconds);
            this.localPauseSeconds = 0;
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    public void onRecovery(@NotNull RunContext runContext) {
        IRunPlugin.DefaultImpls.onRecovery(this, runContext);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    public void onTimeTick(long totalTime, @NotNull RunContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!context.getIsPaused() || context.getIsFaceCheckPause()) {
            return;
        }
        long maxPauseTime = getMaxPauseTime();
        boolean z = true;
        int i = this.localPauseSeconds + 1;
        this.localPauseSeconds = i;
        if (i != 30) {
            long totalPauseTime = maxPauseTime - (SportRecordManager.getInstance().getTotalPauseTime() + this.localPauseSeconds);
            if (context.getCallback() != null) {
                RunLocationCallback callback = context.getCallback();
                Intrinsics.checkNotNull(callback, "null cannot be cast to non-null type com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback");
                callback.tipPauseTime(totalPauseTime, false);
                return;
            }
            return;
        }
        long updateTotalPauseTime = SportRecordManager.getInstance().updateTotalPauseTime(30L);
        this.localPauseSeconds = 0;
        long j = maxPauseTime - updateTotalPauseTime;
        if (updateTotalPauseTime != 1200 && updateTotalPauseTime < maxPauseTime) {
            z = false;
        }
        if (context.getCallback() != null) {
            RunLocationCallback callback2 = context.getCallback();
            Intrinsics.checkNotNull(callback2, "null cannot be cast to non-null type com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback");
            callback2.tipPauseTime(j, z);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    public void onValid(@NotNull RunContext runContext) {
        IRunPlugin.DefaultImpls.onValid(this, runContext);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    public void onValidPoint(@NotNull MyLocation myLocation, double d, double d2, @NotNull RunContext runContext) {
        IRunPlugin.DefaultImpls.onValidPoint(this, myLocation, d, d2, runContext);
    }

    public PauseTimeLimitPlugin(@Nullable Long l) {
        this.fixedMaxPauseSeconds = l;
    }

    public /* synthetic */ PauseTimeLimitPlugin(Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l);
    }
}
