package com.zjwh.android_wh_physicalfitness.mvi.run;

import android.app.Activity;
import android.view.View;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.config.MyKey;
import com.zjwh.android_wh_physicalfitness.entity.database.FivePoint;
import com.zjwh.android_wh_physicalfitness.mvi.run.CreditRunContract;
import com.zjwh.android_wh_physicalfitness.mvi.sport.RunRandomContract;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import com.zjwh.sw.map.entity.SWLatLng;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\"B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\u0006H\u0016J\b\u0010\n\u001a\u00020\u0002H\u0016J\b\u0010\u000b\u001a\u00020\u0006H\u0014J\u0018\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\"\u0010\u0010\u001a\u00020\u00062\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0012\u0010\u0016\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J&\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\"\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\u0018H\u0016¨\u0006#"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/run/RunRandomActivity;", "Lcom/zjwh/android_wh_physicalfitness/mvi/run/RunCreditActivity;", "Lcom/zjwh/android_wh_physicalfitness/mvi/run/CreditRunContract$IPresenter;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/RunRandomContract$IView;", "()V", "autoFinishSport", "", "needUpload", "", "finishSport", "getPresenter", a.c, "passPoint", "playAssess", "passCount", "", "setFivePoint", "fivePoint", "", "Lcom/zjwh/android_wh_physicalfitness/entity/database/FivePoint;", "startLocation", "Lcom/zjwh/sw/map/entity/SWLatLng;", "showLoadingDialog", "msg", "", "showSubmitDialog", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/MessageDialog$Builder;", "title", "onClickListener", "Landroid/view/View$OnClickListener;", "updatePassIcon", "position", "isAssign", "pointName", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class RunRandomActivity extends RunCreditActivity<CreditRunContract.IPresenter> implements RunRandomContract.IView {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bJ`\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000b¨\u0006\u0015"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/run/RunRandomActivity$Companion;", "", "()V", "start", "", "activity", "Landroid/app/Activity;", "distance", "", MyKey.Sel_MinRunTime, "runes", "", "startPoint", "fivePoints", "imageUrL", "checkStatus", "", "failureReason", "serverCheckStatus", "faceVerifyType", "alipayUuid", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final native void start(@NotNull Activity activity, int distance, int minRunTime);

        public final native void start(@NotNull Activity activity, @Nullable String runes, @Nullable String startPoint, @Nullable String fivePoints, @Nullable String imageUrL, boolean checkStatus, int failureReason, boolean serverCheckStatus, int faceVerifyType, @Nullable String alipayUuid);

        private Companion() {
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    public native void autoFinishSport(boolean needUpload);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseRunActivity
    public native void finishSport();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseRunActivity
    @NotNull
    public native CreditRunContract.IPresenter getPresenter();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.RunRandomContract.IView
    public native void passPoint(boolean playAssess, int passCount);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseRunActivity, com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    public native void setFivePoint(@Nullable List<? extends FivePoint> fivePoint, @Nullable SWLatLng startLocation);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    public void showLoadingDialog(@Nullable String msg) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    @NotNull
    public native MessageDialog.Builder showSubmitDialog(@Nullable String title, @Nullable String msg, @Nullable View.OnClickListener onClickListener);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.RunRandomContract.IView
    public native void updatePassIcon(int position, boolean isAssign, @Nullable String pointName);
}
