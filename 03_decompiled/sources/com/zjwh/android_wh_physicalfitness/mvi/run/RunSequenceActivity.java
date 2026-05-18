package com.zjwh.android_wh_physicalfitness.mvi.run;

import android.app.Activity;
import com.zjwh.android_wh_physicalfitness.config.MyKey;
import com.zjwh.android_wh_physicalfitness.entity.database.FivePoint;
import com.zjwh.android_wh_physicalfitness.mvi.run.CreditRunContract;
import com.zjwh.sw.map.entity.SWLatLng;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\"\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\"\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016¨\u0006\u0014"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/run/RunSequenceActivity;", "Lcom/zjwh/android_wh_physicalfitness/mvi/run/RunRandomActivity;", "()V", "getPresenter", "Lcom/zjwh/android_wh_physicalfitness/mvi/run/CreditRunContract$IPresenter;", "setFivePoint", "", "fivePoint", "", "Lcom/zjwh/android_wh_physicalfitness/entity/database/FivePoint;", "startLocation", "Lcom/zjwh/sw/map/entity/SWLatLng;", "updatePassIcon", "position", "", "isAssign", "", "pointName", "", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunSequenceActivity extends RunRandomActivity {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bJ`\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000b¨\u0006\u0015"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/run/RunSequenceActivity$Companion;", "", "()V", "start", "", "activity", "Landroid/app/Activity;", "distance", "", MyKey.Sel_MinRunTime, "runes", "", "startPoint", "fivePoints", "imageUrL", "checkStatus", "", "failureReason", "serverCheckStatus", "faceVerifyType", "alipayUuid", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final native void start(@NotNull Activity activity, int distance, int minRunTime);

        public final native void start(@NotNull Activity activity, @Nullable String runes, @Nullable String startPoint, @Nullable String fivePoints, @Nullable String imageUrL, boolean checkStatus, int failureReason, boolean serverCheckStatus, int faceVerifyType, @Nullable String alipayUuid);

        private Companion() {
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.RunRandomActivity, com.zjwh.android_wh_physicalfitness.common.BaseRunActivity
    @NotNull
    public native CreditRunContract.IPresenter getPresenter();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.RunRandomActivity, com.zjwh.android_wh_physicalfitness.common.BaseRunActivity, com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    public native void setFivePoint(@Nullable List<? extends FivePoint> fivePoint, @Nullable SWLatLng startLocation);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.RunRandomActivity, com.zjwh.android_wh_physicalfitness.mvi.sport.RunRandomContract.IView
    public native void updatePassIcon(int position, boolean isAssign, @Nullable String pointName);
}
