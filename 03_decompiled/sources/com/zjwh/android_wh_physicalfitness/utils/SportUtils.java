package com.zjwh.android_wh_physicalfitness.utils;

import android.app.Activity;
import android.content.Context;
import android.os.Environment;
import com.life.humanaction.staisport.sdk.AiSportEnum;
import java.io.File;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/SportUtils;", "", "()V", "AI_SPORT_MAP", "", "", "Lcom/life/humanaction/staisport/sdk/AiSportEnum;", "getAI_SPORT_MAP", "()Ljava/util/Map;", "getVideoCachePath", "", "context", "Landroid/content/Context;", "hideSystemUI", "", "activity", "Landroid/app/Activity;", "setLayoutOrientation", "isLandScape", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SportUtils {

    @NotNull
    public static final SportUtils INSTANCE = new SportUtils();

    @NotNull
    private static final Map<Integer, AiSportEnum> AI_SPORT_MAP = MapsKt.mapOf(TuplesKt.to(1, AiSportEnum.SitUp), TuplesKt.to(2, AiSportEnum.JumpRope), TuplesKt.to(3, AiSportEnum.PushUp), TuplesKt.to(4, AiSportEnum.JumpJack), TuplesKt.to(5, AiSportEnum.DeepSquat), TuplesKt.to(6, AiSportEnum.GluteBridge), TuplesKt.to(7, AiSportEnum.OneLegJump), TuplesKt.to(8, AiSportEnum.HalfSquatJump), TuplesKt.to(9, AiSportEnum.DeepSquatJump), TuplesKt.to(10, AiSportEnum.UpwardLeg), TuplesKt.to(11, AiSportEnum.TwoLegsJump), TuplesKt.to(12, AiSportEnum.ArmsRound), TuplesKt.to(13, AiSportEnum.AbdominalJump), TuplesKt.to(14, AiSportEnum.SitCycling), TuplesKt.to(15, AiSportEnum.ASLR), TuplesKt.to(16, AiSportEnum.SitAndReach), TuplesKt.to(17, AiSportEnum.Crunch), TuplesKt.to(18, AiSportEnum.Burpee), TuplesKt.to(19, AiSportEnum.Plank), TuplesKt.to(20, AiSportEnum.PulseUp));

    private SportUtils() {
    }

    @NotNull
    public final Map<Integer, AiSportEnum> getAI_SPORT_MAP() {
        return AI_SPORT_MAP;
    }

    @NotNull
    public final String getVideoCachePath(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_MOVIES);
        String path = externalFilesDir != null ? externalFilesDir.getPath() : null;
        if (path != null) {
            return path;
        }
        return context.getCacheDir().getPath() + "/video";
    }

    public final void hideSystemUI(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        activity.getWindow().getDecorView().setSystemUiVisibility(5894);
    }

    public final void setLayoutOrientation(@NotNull Activity activity, boolean isLandScape) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        activity.setRequestedOrientation(!isLandScape ? 1 : 0);
    }
}
