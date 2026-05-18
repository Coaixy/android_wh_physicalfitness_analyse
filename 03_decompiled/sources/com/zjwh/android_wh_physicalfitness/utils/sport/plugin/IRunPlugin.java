package com.zjwh.android_wh_physicalfitness.utils.sport.plugin;

import com.zjwh.android_wh_physicalfitness.entity.database.MyLocation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0016J \u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u0013\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u0017\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0016J(\u0010\u0018\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\t\u001a\u00020\nH\u0016R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u001c"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/sport/plugin/IRunPlugin;", "", "pluginId", "", "getPluginId", "()Ljava/lang/String;", "onDestroy", "", "onFinish", "context", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/plugin/RunContext;", "onInit", "onLocationUpdate", "location", "Lcom/zjwh/android_wh_physicalfitness/entity/database/MyLocation;", "isValid", "", "onPauseChanged", "isPaused", "onRecovery", "onTimeTick", "totalTime", "", "onValid", "onValidPoint", "distance", "", "speed", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface IRunPlugin {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        @NotNull
        public static String getPluginId(@NotNull IRunPlugin iRunPlugin) {
            String simpleName = iRunPlugin.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            return simpleName;
        }

        public static void onDestroy(@NotNull IRunPlugin iRunPlugin) {
        }

        public static void onFinish(@NotNull IRunPlugin iRunPlugin, @NotNull RunContext context) {
            Intrinsics.checkNotNullParameter(context, "context");
        }

        public static void onInit(@NotNull IRunPlugin iRunPlugin, @NotNull RunContext context) {
            Intrinsics.checkNotNullParameter(context, "context");
        }

        public static void onLocationUpdate(@NotNull IRunPlugin iRunPlugin, @NotNull MyLocation location, boolean z, @NotNull RunContext context) {
            Intrinsics.checkNotNullParameter(location, "location");
            Intrinsics.checkNotNullParameter(context, "context");
        }

        public static void onPauseChanged(@NotNull IRunPlugin iRunPlugin, boolean z, @NotNull RunContext context) {
            Intrinsics.checkNotNullParameter(context, "context");
        }

        public static void onRecovery(@NotNull IRunPlugin iRunPlugin, @NotNull RunContext context) {
            Intrinsics.checkNotNullParameter(context, "context");
        }

        public static void onTimeTick(@NotNull IRunPlugin iRunPlugin, long j, @NotNull RunContext context) {
            Intrinsics.checkNotNullParameter(context, "context");
        }

        public static void onValid(@NotNull IRunPlugin iRunPlugin, @NotNull RunContext context) {
            Intrinsics.checkNotNullParameter(context, "context");
        }

        public static void onValidPoint(@NotNull IRunPlugin iRunPlugin, @NotNull MyLocation location, double d, double d2, @NotNull RunContext context) {
            Intrinsics.checkNotNullParameter(location, "location");
            Intrinsics.checkNotNullParameter(context, "context");
        }
    }

    @NotNull
    String getPluginId();

    void onDestroy();

    void onFinish(@NotNull RunContext context);

    void onInit(@NotNull RunContext context);

    void onLocationUpdate(@NotNull MyLocation location, boolean isValid, @NotNull RunContext context);

    void onPauseChanged(boolean isPaused, @NotNull RunContext context);

    void onRecovery(@NotNull RunContext context);

    void onTimeTick(long totalTime, @NotNull RunContext context);

    void onValid(@NotNull RunContext context);

    void onValidPoint(@NotNull MyLocation location, double distance, double speed, @NotNull RunContext context);
}
