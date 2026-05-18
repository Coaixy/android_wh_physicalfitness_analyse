package com.zjwh.android_wh_physicalfitness.common;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.widget.NestedScrollView;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.gyf.immersionbar.ImmersionBar;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.umeng.analytics.pro.f;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.RunMapFragment;
import com.zjwh.android_wh_physicalfitness.config.SpKey;
import com.zjwh.android_wh_physicalfitness.databinding.BaseRunFragmentBinding;
import com.zjwh.android_wh_physicalfitness.entity.RunRuleModel;
import com.zjwh.android_wh_physicalfitness.entity.database.FivePoint;
import com.zjwh.android_wh_physicalfitness.entity.sport.GeoFencesBean;
import com.zjwh.android_wh_physicalfitness.entity.sport.GeoFencesPointBean;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import com.zjwh.android_wh_physicalfitness.mvi.setting.metronome.MetronomeAutoStopManager;
import com.zjwh.android_wh_physicalfitness.mvi.setting.metronome.MetronomeConfig;
import com.zjwh.android_wh_physicalfitness.mvi.setting.metronome.MetronomeManager;
import com.zjwh.android_wh_physicalfitness.mvi.setting.metronome.MetronomeSettingsDialog;
import com.zjwh.android_wh_physicalfitness.mvi.sport.IRunMap;
import com.zjwh.android_wh_physicalfitness.utils.AnimatorUtil;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import com.zjwh.android_wh_physicalfitness.utils.DataStoreUtils;
import com.zjwh.android_wh_physicalfitness.utils.GsonUtil;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.log.Log;
import com.zjwh.android_wh_physicalfitness.utils.map.MapControlManager;
import com.zjwh.android_wh_physicalfitness.utils.map.WHMapView;
import com.zjwh.android_wh_physicalfitness.utils.sport.SportRecordManager;
import com.zjwh.android_wh_physicalfitness.view.TextViewDrawable;
import com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton;
import com.zjwh.map.gaode.GaoDeRunMapControl;
import com.zjwh.sw.map.TypeErrorException;
import com.zjwh.sw.map.entity.LineBean;
import com.zjwh.sw.map.entity.SWFixedPoint;
import com.zjwh.sw.map.entity.SWLatLng;
import com.zjwh.sw.map.interfaces.IRunMapControl;
import com.zjwh.sw.map.interfaces.listener.IPopViewCallback;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u0084\u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005:\u0002\u0084\u0001B\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!H\u0016J\u0016\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%J\u0010\u0010'\u001a\u00020\u001f2\b\u0010(\u001a\u0004\u0018\u00010)J\b\u0010*\u001a\u00020\u001fH\u0016J\u001c\u0010+\u001a\u00020\u001f2\b\u0010,\u001a\u0004\u0018\u00010-2\b\u0010.\u001a\u0004\u0018\u00010-H\u0016J\u0006\u0010/\u001a\u00020\u001fJ\u0006\u00100\u001a\u00020\u001fJ\b\u00101\u001a\u00020\u001fH\u0014J\u0012\u00101\u001a\u00020\u001f2\b\u00102\u001a\u0004\u0018\u000103H\u0016J\b\u00104\u001a\u00020%H\u0016J\b\u00105\u001a\u00020\u001fH\u0014J\u0010\u00106\u001a\u00020\u001f2\u0006\u00107\u001a\u000208H\u0016J\b\u00109\u001a\u00020\u001fH\u0016J\u0012\u0010:\u001a\u00020\u001f2\b\u0010;\u001a\u0004\u0018\u00010<H\u0016J\b\u0010=\u001a\u00020\u001fH\u0016J\u001a\u0010>\u001a\u00020\u001f2\b\u0010;\u001a\u0004\u0018\u00010?2\u0006\u0010@\u001a\u00020AH\u0016J\b\u0010B\u001a\u00020\u001fH\u0016J\u0006\u0010C\u001a\u00020\u001fJ\u0010\u0010D\u001a\u00020\u001f2\u0006\u0010E\u001a\u00020%H\u0016J\u0018\u0010F\u001a\u00020\u001f2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020\u001dH\u0016J\b\u0010J\u001a\u00020\u001fH\u0002J\u000e\u0010K\u001a\u00020\u001f2\u0006\u0010L\u001a\u00020%J\u000e\u0010M\u001a\u00020\u001f2\u0006\u0010N\u001a\u00020\u001dJ\u0012\u0010O\u001a\u00020\u001f2\b\u0010P\u001a\u0004\u0018\u00010)H\u0016J\u000e\u0010Q\u001a\u00020\u001f2\u0006\u0010L\u001a\u00020%J&\u0010R\u001a\u00020\u001f2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020U0T2\b\u0010V\u001a\u0004\u0018\u00010W2\u0006\u0010X\u001a\u00020\u001dJ\u0018\u0010Y\u001a\u00020\u001f2\u0006\u0010Z\u001a\u00020\u001d2\u0006\u0010[\u001a\u00020\u001dH\u0016J\u0010\u0010\\\u001a\u00020\u001f2\u0006\u0010]\u001a\u00020%H\u0002J\u000e\u0010^\u001a\u00020\u001f2\u0006\u0010_\u001a\u00020%J \u0010`\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\u0006\u0010a\u001a\u00020AH\u0016J\u0016\u0010b\u001a\u00020\u001f2\u0006\u0010c\u001a\u00020\u001d2\u0006\u0010d\u001a\u00020)J<\u0010e\u001a\u00020\u001f2\b\u0010f\u001a\u0004\u0018\u00010)2\u0006\u0010g\u001a\u00020\u001d2\n\b\u0002\u0010h\u001a\u0004\u0018\u00010)2\n\b\u0002\u0010i\u001a\u0004\u0018\u00010)2\n\b\u0002\u0010j\u001a\u0004\u0018\u00010)J\u0012\u0010k\u001a\u00020\u001f2\b\u0010l\u001a\u0004\u0018\u00010)H\u0016J\u001a\u0010k\u001a\u00020\u001f2\b\u0010l\u001a\u0004\u0018\u00010)2\u0006\u0010m\u001a\u00020\u001dH\u0016J\u000e\u0010n\u001a\u00020\u001f2\u0006\u0010d\u001a\u00020)J\u0012\u0010o\u001a\u00020\u001f2\b\u0010p\u001a\u0004\u0018\u00010WH\u0016J\u0012\u0010q\u001a\u00020\u001f2\b\u0010r\u001a\u0004\u0018\u00010)H\u0016J\b\u0010s\u001a\u00020\u001fH\u0002J\b\u0010t\u001a\u00020\u001fH\u0002J\b\u0010u\u001a\u00020\u001fH\u0002J\u0006\u0010v\u001a\u00020\u001fJ6\u0010w\u001a\u00020x2\u0006\u0010r\u001a\u00020H2\u0006\u0010y\u001a\u00020A2\u0006\u0010z\u001a\u00020A2\u0006\u0010{\u001a\u00020A2\u0006\u0010|\u001a\u00020A2\u0006\u0010}\u001a\u00020HJ \u0010~\u001a\u00020\u001f2\u0006\u0010c\u001a\u00020\u001d2\u0006\u0010\u007f\u001a\u00020%2\b\u0010d\u001a\u0004\u0018\u00010)J \u0010\u0080\u0001\u001a\u00020\u001f2\u0006\u0010c\u001a\u00020\u001d2\u0007\u0010\u0081\u0001\u001a\u00020%2\u0006\u0010d\u001a\u00020)J\u0010\u0010\u0082\u0001\u001a\u00020\u001f2\u0007\u0010\u0083\u0001\u001a\u00020AR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0085\u0001"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/common/RunMapFragment;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseFragment;", "Lcom/zjwh/android_wh_physicalfitness/databinding/BaseRunFragmentBinding;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/IRunMap;", "Lcom/zjwh/android_wh_physicalfitness/view/progress/NewRunOperateButton$OnClickListener;", "Lcom/zjwh/android_wh_physicalfitness/view/progress/NewRunOperateButton$OnProgressListener;", "()V", "autoStopManager", "Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeAutoStopManager;", "behavior", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Landroidx/core/widget/NestedScrollView;", "mActivity", "Lcom/zjwh/android_wh_physicalfitness/common/BaseRunActivity;", "mFixedAnimator", "Landroid/animation/AnimatorSet;", "mLocationAnimator", "mMapControl", "Lcom/zjwh/sw/map/interfaces/IRunMapControl;", "mPauseAnimator", "Landroid/animation/Animator;", "mTipAnimator", "metronomeManager", "Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeManager;", "getMetronomeManager", "()Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeManager;", "metronomeManager$delegate", "Lkotlin/Lazy;", "randomPositionNumber", "", "animateMapStatus", "", f.C, "", "lon", "changeInArea", "inArea", "", "isManualPause", "changePauseText", "message", "", "drawGeoFence", "drawLocus", "lastLine", "Lcom/zjwh/sw/map/entity/LineBean;", "curLine", "hideKeepOnBtn", "hideTargetTip", "initView", "savedInstanceState", "Landroid/os/Bundle;", "isStatusBarEnabled", "loadData", "onAttach", "context", "Landroid/content/Context;", "onDestroy", "onOperateClick", "view", "Landroid/view/View;", "onPause", "onProgress", "Lcom/zjwh/android_wh_physicalfitness/view/progress/NewRunOperateButton;", NotificationCompat.CATEGORY_PROGRESS, "", "onResume", "pauseMusic", "runPause", "pause", "setAvgStep", "avgStep", "", "stepState", "setBehavior", "setCardLayoutVisibility", "isVisible", "setConsumption", "kcal", "setDistance", "distance", "setFaceVisible", "setFivePoint", "fivePointList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/database/FivePoint;", "curLocation", "Lcom/zjwh/sw/map/entity/SWLatLng;", WebViewActivity.SPORT_TYPE, "setGps", "textRes", "imgRes", "setLockLayoutVisibility", "lock", "setMapPopView", "isSequence", "setMyLocation", HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, "setNextPassPoint", "position", "pointName", "setRunningGoalDisplay", "titleLine", "progressPercent", "avgPaceStr", "fastestPaceStr", "remainingStr", "setSpeed", "speed", "speedState", "setSportName", "setStartPoint", "latLng", "setTime", CrashHianalyticsData.TIME, "showMetronomeSettingsDialog", "startBottomSheetBlinkAnimation", "startLockAnimator", "startMusic", "translationAnim", "Landroid/view/animation/TranslateAnimation;", "fromX", "toX", "fromY", "toY", "offsetTime", "updatePassIcon", "isAssign", "updatePassIconForSequence", "isLast", "zoomTo", "zoom", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRunMapFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunMapFragment.kt\ncom/zjwh/android_wh_physicalfitness/common/RunMapFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,781:1\n256#2,2:782\n256#2,2:784\n256#2,2:786\n256#2,2:788\n256#2,2:790\n256#2,2:792\n256#2,2:797\n256#2,2:799\n256#2,2:801\n296#2:803\n256#2,2:804\n256#2,2:806\n298#2,2:808\n256#2,2:810\n254#2:812\n256#2,2:813\n256#2,2:815\n256#2,2:817\n256#2,2:819\n256#2,2:831\n256#2,2:833\n256#2,2:835\n277#2,2:837\n256#2,2:839\n256#2,2:841\n256#2,2:843\n256#2,2:845\n256#2,2:847\n298#2,2:849\n298#2,2:851\n766#3:794\n857#3,2:795\n470#4:821\n470#4:822\n470#4:823\n470#4:824\n470#4:825\n470#4:826\n470#4:827\n470#4:828\n470#4:829\n470#4:830\n*S KotlinDebug\n*F\n+ 1 RunMapFragment.kt\ncom/zjwh/android_wh_physicalfitness/common/RunMapFragment\n*L\n208#1:782,2\n214#1:784,2\n216#1:786,2\n224#1:788,2\n243#1:790,2\n253#1:792,2\n276#1:797,2\n282#1:799,2\n283#1:801,2\n320#1:803\n323#1:804,2\n332#1:806,2\n350#1:808,2\n382#1:810,2\n431#1:812\n432#1:813,2\n435#1:815,2\n493#1:817,2\n502#1:819,2\n633#1:831,2\n689#1:833,2\n690#1:835,2\n691#1:837,2\n692#1:839,2\n694#1:841,2\n701#1:843,2\n702#1:845,2\n704#1:847,2\n729#1:849,2\n371#1:851,2\n262#1:794\n262#1:795,2\n538#1:821\n539#1:822\n540#1:823\n568#1:824\n569#1:825\n585#1:826\n586#1:827\n587#1:828\n613#1:829\n614#1:830\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class RunMapFragment extends BaseFragment<BaseRunFragmentBinding> implements IRunMap, NewRunOperateButton.OnClickListener, NewRunOperateButton.OnProgressListener {
    public static final int REQUEST_CODE_FIX = 1000;

    @Nullable
    private BottomSheetBehavior<NestedScrollView> behavior;

    @Nullable
    private BaseRunActivity<?> mActivity;

    @Nullable
    private AnimatorSet mFixedAnimator;

    @Nullable
    private AnimatorSet mLocationAnimator;

    @Nullable
    private IRunMapControl mMapControl;

    @Nullable
    private Animator mPauseAnimator;

    @Nullable
    private AnimatorSet mTipAnimator;
    private int randomPositionNumber;

    /* renamed from: metronomeManager$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy metronomeManager = LazyKt.lazy(new Function0<MetronomeManager>() { // from class: com.zjwh.android_wh_physicalfitness.common.RunMapFragment$metronomeManager$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final MetronomeManager invoke() {
            return MetronomeManager.INSTANCE.getInstance();
        }
    });

    @NotNull
    private final MetronomeAutoStopManager autoStopManager = MetronomeAutoStopManager.INSTANCE.getInstance();

    private final MetronomeManager getMetronomeManager() {
        return (MetronomeManager) this.metronomeManager.getValue();
    }

    private final void setBehavior() {
        BottomSheetBehavior<NestedScrollView> from = BottomSheetBehavior.from(getBinding().bottomSheet);
        this.behavior = from;
        if (from != null) {
            from.setHalfExpandedRatio(0.5f);
        }
        BottomSheetBehavior<NestedScrollView> bottomSheetBehavior = this.behavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(4);
        }
        BottomSheetBehavior<NestedScrollView> bottomSheetBehavior2 = this.behavior;
        Intrinsics.checkNotNull(bottomSheetBehavior2);
        bottomSheetBehavior2.addBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: com.zjwh.android_wh_physicalfitness.common.RunMapFragment$setBehavior$1
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public void onSlide(@NotNull View bottomSheet, float slideOffset) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public void onStateChanged(@NotNull View bottomSheet, int newState) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (newState == 4) {
                    ConstraintLayout mixInfo = RunMapFragment.this.getBinding().mixInfo;
                    Intrinsics.checkNotNullExpressionValue(mixInfo, "mixInfo");
                    if (mixInfo.getVisibility() == 8) {
                        RunMapFragment.this.getBinding().maxInfo.setVisibility(8);
                        RunMapFragment.this.getBinding().mixInfo.setVisibility(0);
                        RunMapFragment.this.getBinding().layoutOutArea.animate().translationY(((bottomSheet.getTop() - RunMapFragment.this.getBinding().layoutOutArea.getHeight()) - RunMapFragment.this.getBinding().layoutOutArea.getTop()) - AppExtendKt.getDp(12)).setDuration(300L).start();
                        return;
                    }
                }
                if (newState == 3) {
                    ConstraintLayout maxInfo = RunMapFragment.this.getBinding().maxInfo;
                    Intrinsics.checkNotNullExpressionValue(maxInfo, "maxInfo");
                    if (maxInfo.getVisibility() == 8) {
                        RunMapFragment.this.getBinding().mixInfo.setVisibility(8);
                        RunMapFragment.this.getBinding().maxInfo.setVisibility(0);
                        RunMapFragment.this.getBinding().layoutOutArea.animate().translationY(((bottomSheet.getTop() - RunMapFragment.this.getBinding().layoutOutArea.getHeight()) - RunMapFragment.this.getBinding().layoutOutArea.getTop()) - AppExtendKt.getDp(12)).setDuration(300L).start();
                    }
                }
            }
        });
    }

    private final void setLockLayoutVisibility(boolean lock) {
        IRunMapControl iRunMapControl = this.mMapControl;
        if (iRunMapControl != null && iRunMapControl != null) {
            iRunMapControl.changeMapTouch(!lock);
        }
        if (lock) {
            NewRunOperateButton runUnlockView = getBinding().runUnlockView;
            Intrinsics.checkNotNullExpressionValue(runUnlockView, "runUnlockView");
            runUnlockView.setVisibility(0);
            getBinding().runPause.setVisibility(4);
            getBinding().runLockBtn.setVisibility(4);
            return;
        }
        NewRunOperateButton runUnlockView2 = getBinding().runUnlockView;
        Intrinsics.checkNotNullExpressionValue(runUnlockView2, "runUnlockView");
        runUnlockView2.setVisibility(8);
        getBinding().runPause.setVisibility(0);
        AppCompatImageView sportMusic = getBinding().sportMusic;
        Intrinsics.checkNotNullExpressionValue(sportMusic, "sportMusic");
        sportMusic.setVisibility(0);
        getBinding().runLockBtn.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View setMapPopView$lambda$3(RunMapFragment this$0, boolean z, int i, String str) {
        String string;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        View inflate = LayoutInflater.from(this$0.requireActivity()).inflate(R.layout.layout_infowindow, (ViewGroup) null);
        AppExtendKt.log(z + " 创建marker pop 窗口视图" + i);
        TextView textView = (TextView) inflate.findViewById(R.id.tv_title);
        TextView textView2 = (TextView) inflate.findViewById(R.id.tv_address);
        if (z) {
            string = i + "号点";
        } else {
            string = i != 1 ? i != 2 ? this$0.getString(R.string.txt_normal_point) : this$0.getString(R.string.txt_end_point) : this$0.getString(R.string.txt_assess_point);
            Intrinsics.checkNotNull(string);
        }
        textView.setText(string);
        textView2.setText(str);
        if (i == 99999) {
            return null;
        }
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showMetronomeSettingsDialog() {
        MetronomeConfig config = getMetronomeManager().getConfig();
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        MetronomeSettingsDialog metronomeSettingsDialog = new MetronomeSettingsDialog(requireContext, config);
        metronomeSettingsDialog.show();
        metronomeSettingsDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: uq0
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                RunMapFragment.showMetronomeSettingsDialog$lambda$4(RunMapFragment.this, dialogInterface);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showMetronomeSettingsDialog$lambda$4(RunMapFragment this$0, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.startMusic();
    }

    private final void startBottomSheetBlinkAnimation() {
        getBinding().PauseAnimation.startAnimation(AnimationUtils.loadAnimation(requireContext(), R.anim.bottom_sheet_blink));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v16, types: [com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract$IPresenter] */
    public final void startLockAnimator() {
        getBinding().runPause.setVisibility(4);
        getBinding().llPause.setVisibility(4);
        AppCompatImageView sportMusic = getBinding().sportMusic;
        Intrinsics.checkNotNullExpressionValue(sportMusic, "sportMusic");
        sportMusic.setVisibility(8);
        getBinding().runLockBtn.setEnabled(false);
        getBinding().runLockBtn.setEnabled(true);
        setLockLayoutVisibility(true);
        BaseRunActivity<?> baseRunActivity = this.mActivity;
        Intrinsics.checkNotNull(baseRunActivity);
        baseRunActivity.getPresenter().changeLock(true);
        getBinding().runLockBtn.clearAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updatePassIcon$lambda$1(RunMapFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.hasExist()) {
            this$0.getBinding().runSequenceFiveNumber.setTextColor(this$0.requireContext().getColor(R.color.color_module_1));
            this$0.getBinding().tvPassPoint.setText("已打卡");
            this$0.getBinding().tvPassPoint.setTextColor(this$0.requireContext().getColor(R.color.color_text_secondary_alpha));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updatePassIconForSequence$lambda$2(RunMapFragment this$0, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.hasExist()) {
            this$0.getBinding().runSequenceFiveNumber.setTextColor(this$0.requireContext().getColor(R.color.color_module_1));
            this$0.getBinding().tvPassPoint.setText("已打卡");
            this$0.getBinding().tvPassPoint.setTextColor(this$0.requireContext().getColor(R.color.color_text_secondary_alpha));
            if (z) {
                this$0.getBinding().passIconTip.setText("已打卡全部点位");
                TextView nextPassTip = this$0.getBinding().nextPassTip;
                Intrinsics.checkNotNullExpressionValue(nextPassTip, "nextPassTip");
                nextPassTip.setVisibility(8);
            }
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.IRunMap
    public void animateMapStatus(double lat, double lon) {
        IRunMapControl iRunMapControl;
        if (hasExist() && (iRunMapControl = this.mMapControl) != null) {
            Intrinsics.checkNotNull(iRunMapControl);
            iRunMapControl.resetMyLocation(lat, lon);
        }
    }

    public final void changeInArea(boolean inArea, boolean isManualPause) {
        TextView layoutOutArea = getBinding().layoutOutArea;
        Intrinsics.checkNotNullExpressionValue(layoutOutArea, "layoutOutArea");
        layoutOutArea.setVisibility(inArea ^ true ? 0 : 8);
        getBinding().tvPause.setText("您已脱离有效区域，脱离期间自动暂停");
        if (!inArea) {
            BottomSheetBehavior<NestedScrollView> bottomSheetBehavior = this.behavior;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.setState(3);
            }
            getBinding().mixInfo.setVisibility(8);
            getBinding().maxInfo.setVisibility(0);
            setCardLayoutVisibility(true);
        }
        ImageView PauseAnimation = getBinding().PauseAnimation;
        Intrinsics.checkNotNullExpressionValue(PauseAnimation, "PauseAnimation");
        PauseAnimation.setVisibility(inArea ^ true ? 0 : 8);
        if (inArea) {
            Animator animator = this.mPauseAnimator;
            if (animator != null) {
                Intrinsics.checkNotNull(animator);
                animator.cancel();
                this.mPauseAnimator = null;
            }
        } else {
            this.mPauseAnimator = AnimatorUtil.startAlphaAnimator(getBinding().PauseAnimation);
        }
        if (!inArea) {
            getBinding().runKeep.setVisibility(8);
        }
        if (inArea && isManualPause) {
            getBinding().runKeep.setVisibility(0);
        }
    }

    public final void changePauseText(@Nullable String message) {
        TextViewDrawable textViewDrawable = getBinding().tvPause;
        if (message == null) {
            message = "";
        }
        textViewDrawable.setText(message);
        getBinding().llPause.setVisibility(0);
        setCardLayoutVisibility(true);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.IRunMap
    public void drawGeoFence() {
        List<GeoFencesBean> GsonToList = GsonUtil.GsonToList(SportRecordManager.getInstance().getGeoFencesJson(), GeoFencesBean.class);
        AppExtendKt.log("获取围栏列表" + GsonToList);
        if (GsonToList != null) {
            for (GeoFencesBean geoFencesBean : GsonToList) {
                ArrayList arrayList = new ArrayList();
                for (GeoFencesPointBean geoFencesPointBean : geoFencesBean.getPoints()) {
                    arrayList.add(new SWLatLng(geoFencesPointBean.getGlat(), geoFencesPointBean.getGlon(), geoFencesPointBean.getLat(), geoFencesPointBean.getLng()));
                }
                IRunMapControl iRunMapControl = this.mMapControl;
                Intrinsics.checkNotNull(iRunMapControl);
                iRunMapControl.addGeoFence(arrayList);
            }
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.IRunMap
    public void drawLocus(@Nullable LineBean lastLine, @Nullable LineBean curLine) {
        if (hasExist()) {
            try {
                IRunMapControl iRunMapControl = this.mMapControl;
                if (iRunMapControl != null) {
                    Intrinsics.checkNotNull(iRunMapControl);
                    iRunMapControl.addLine(lastLine, curLine);
                }
            } catch (TypeErrorException e) {
                e.printStackTrace();
            }
        }
    }

    public final void hideKeepOnBtn() {
        getBinding().runKeep.setVisibility(8);
    }

    public final void hideTargetTip() {
        getBinding().tvTarget.setVisibility(8);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void initView() {
        ImmersionBar.setTitleBar(this, getBinding().title);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public boolean isStatusBarEnabled() {
        return true;
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void loadData() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.mActivity = (BaseRunActivity) context;
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        IRunMapControl iRunMapControl = this.mMapControl;
        if (iRunMapControl != null) {
            Intrinsics.checkNotNull(iRunMapControl);
            iRunMapControl.onDestroy();
            this.mMapControl = null;
        }
        Animator animator = this.mPauseAnimator;
        if (animator != null) {
            if (animator != null) {
                animator.cancel();
            }
            this.mPauseAnimator = null;
        }
        AnimatorSet animatorSet = this.mLocationAnimator;
        if (animatorSet != null) {
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            this.mLocationAnimator = null;
        }
        AnimatorSet animatorSet2 = this.mTipAnimator;
        if (animatorSet2 != null) {
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            this.mTipAnimator = null;
        }
        AnimatorSet animatorSet3 = this.mFixedAnimator;
        if (animatorSet3 != null) {
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            this.mFixedAnimator = null;
        }
        this.autoStopManager.destroy();
        getMetronomeManager().stop();
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.OnClickListener
    public void onOperateClick(@Nullable View view) {
        BaseRunActivity<?> baseRunActivity = this.mActivity;
        Intrinsics.checkNotNull(baseRunActivity);
        baseRunActivity.runPause();
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        IRunMapControl iRunMapControl = this.mMapControl;
        if (iRunMapControl != null) {
            Intrinsics.checkNotNull(iRunMapControl);
            iRunMapControl.onPause();
        }
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract$IPresenter] */
    @Override // com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton.OnProgressListener
    public void onProgress(@Nullable NewRunOperateButton view, float progress) {
        ?? presenter;
        if (view == null || progress != view.getMMaxCount()) {
            return;
        }
        if (view.getId() != R.id.run_unlock_view) {
            BaseRunActivity<?> baseRunActivity = this.mActivity;
            Intrinsics.checkNotNull(baseRunActivity);
            baseRunActivity.finishSport();
        } else {
            setLockLayoutVisibility(false);
            BaseRunActivity<?> baseRunActivity2 = this.mActivity;
            if (baseRunActivity2 == null || (presenter = baseRunActivity2.getPresenter()) == 0) {
                return;
            }
            presenter.changeLock(false);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        IRunMapControl iRunMapControl = this.mMapControl;
        if (iRunMapControl != null) {
            Intrinsics.checkNotNull(iRunMapControl);
            iRunMapControl.onResume();
        }
    }

    public final void pauseMusic() {
        getMetronomeManager().pause();
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.IRunInfo
    public void runPause(boolean pause) {
        if (!pause) {
            getBinding().runKeep.setVisibility(8);
            NewRunOperateButton runFinish = getBinding().runFinish;
            Intrinsics.checkNotNullExpressionValue(runFinish, "runFinish");
            runFinish.setVisibility(8);
            LinearLayout llPause = getBinding().llPause;
            Intrinsics.checkNotNullExpressionValue(llPause, "llPause");
            llPause.setVisibility(8);
            setCardLayoutVisibility(false);
            NewRunOperateButton runUnlockView = getBinding().runUnlockView;
            Intrinsics.checkNotNullExpressionValue(runUnlockView, "runUnlockView");
            runUnlockView.setVisibility(8);
            setLockLayoutVisibility(false);
            startMusic();
            return;
        }
        getBinding().runKeep.setVisibility(0);
        NewRunOperateButton runFinish2 = getBinding().runFinish;
        Intrinsics.checkNotNullExpressionValue(runFinish2, "runFinish");
        runFinish2.setVisibility(0);
        NewRunOperateButton runUnlockView2 = getBinding().runUnlockView;
        Intrinsics.checkNotNullExpressionValue(runUnlockView2, "runUnlockView");
        runUnlockView2.setVisibility(8);
        NewRunOperateButton runPause = getBinding().runPause;
        Intrinsics.checkNotNullExpressionValue(runPause, "runPause");
        runPause.setVisibility(4);
        LinearLayout llPause2 = getBinding().llPause;
        Intrinsics.checkNotNullExpressionValue(llPause2, "llPause");
        llPause2.setVisibility(0);
        setCardLayoutVisibility(true);
        ImageButton runLockBtn = getBinding().runLockBtn;
        Intrinsics.checkNotNullExpressionValue(runLockBtn, "runLockBtn");
        runLockBtn.setVisibility(8);
        pauseMusic();
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.IRunInfo
    public void setAvgStep(long avgStep, int stepState) {
        String str;
        int parseColor = stepState != 0 ? stepState != 3 ? Color.parseColor("#FF4700") : Color.parseColor("#FFFFFF") : Color.parseColor("#FFFFFF");
        getBinding().tvStepAvg.setText(String.valueOf(avgStep));
        getBinding().tvStepAvg.setTextColor(parseColor);
        getBinding().tvStepAvg2.setText(String.valueOf(avgStep));
        getBinding().tvStepAvg2.setTextColor(parseColor);
        if (stepState != 0) {
            if (stepState == 1) {
                str = "步频过慢";
            } else if (stepState != 3) {
                str = "步频过快";
            }
            int parseColor2 = (stepState != 0 || stepState == 3) ? Color.parseColor("#6E7085") : Color.parseColor("#FF4700");
            getBinding().tvStepAvgLabel.setText(str);
            getBinding().tvStepAvgLabel.setTextColor(parseColor2);
            getBinding().tvStepAvgLabel2.setText(str);
            getBinding().tvStepAvgLabel2.setTextColor(parseColor2);
        }
        str = "平均步频";
        if (stepState != 0) {
        }
        getBinding().tvStepAvgLabel.setText(str);
        getBinding().tvStepAvgLabel.setTextColor(parseColor2);
        getBinding().tvStepAvgLabel2.setText(str);
        getBinding().tvStepAvgLabel2.setTextColor(parseColor2);
    }

    public final void setCardLayoutVisibility(boolean isVisible) {
        TextView passIconTip = getBinding().passIconTip;
        Intrinsics.checkNotNullExpressionValue(passIconTip, "passIconTip");
        if (passIconTip.getVisibility() == 0) {
            ConstraintLayout cardDataLayout = getBinding().cardDataLayout;
            Intrinsics.checkNotNullExpressionValue(cardDataLayout, "cardDataLayout");
            cardDataLayout.setVisibility(0);
        } else {
            ConstraintLayout cardDataLayout2 = getBinding().cardDataLayout;
            Intrinsics.checkNotNullExpressionValue(cardDataLayout2, "cardDataLayout");
            cardDataLayout2.setVisibility(isVisible ? 0 : 8);
        }
    }

    public final void setConsumption(int kcal) {
        getBinding().tvConsume2.setText(String.valueOf(kcal));
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.IRunInfo
    public void setDistance(@Nullable String distance) {
        if (distance != null) {
            getBinding().tvValidDistance.setText(distance);
            getBinding().tvValidDistance2.setText(distance);
        }
    }

    public final void setFaceVisible(boolean isVisible) {
        ConstraintLayout faceErrorLayout = getBinding().faceErrorLayout;
        Intrinsics.checkNotNullExpressionValue(faceErrorLayout, "faceErrorLayout");
        faceErrorLayout.setVisibility(isVisible ? 8 : 0);
    }

    public final void setFivePoint(@NotNull List<? extends FivePoint> fivePointList, @Nullable SWLatLng curLocation, int sportType) {
        SWLatLng sWLatLng;
        Intrinsics.checkNotNullParameter(fivePointList, "fivePointList");
        boolean z = true;
        if (sportType != 1) {
            TextView nextPassTip = getBinding().nextPassTip;
            Intrinsics.checkNotNullExpressionValue(nextPassTip, "nextPassTip");
            nextPassTip.setVisibility(0);
            getBinding().passIconTip.setText(fivePointList.isEmpty() ^ true ? fivePointList.get(0).getPointName() : "");
        } else {
            getBinding().passIconTip.setText(sportType == 1 ? "计分跑-随机跑" : "终点跑");
        }
        getBinding().tvPassPoint.setTextColor(requireContext().getColor(R.color.color_text_secondary_alpha));
        ArrayList arrayList = new ArrayList();
        for (Object obj : fivePointList) {
            if (((FivePoint) obj).getIsPass()) {
                arrayList.add(obj);
            }
        }
        this.randomPositionNumber = arrayList.size();
        if (sportType == 1) {
            getBinding().tvPassPoint.setText("途径点");
        } else {
            getBinding().tvPassPoint.setText("已打卡");
        }
        if (this.randomPositionNumber == 5) {
            TextView passIconTip = getBinding().passIconTip;
            Intrinsics.checkNotNullExpressionValue(passIconTip, "passIconTip");
            passIconTip.setVisibility(0);
            getBinding().passIconTip.setText("已打卡全部点位");
        }
        TextView textView = getBinding().runSequenceFiveNumber;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.getDefault(), "%d/5", Arrays.copyOf(new Object[]{Integer.valueOf(this.randomPositionNumber)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        textView.setText(format);
        getBinding().passIconTip.setVisibility(0);
        TextView runSequenceFiveNumber = getBinding().runSequenceFiveNumber;
        Intrinsics.checkNotNullExpressionValue(runSequenceFiveNumber, "runSequenceFiveNumber");
        runSequenceFiveNumber.setVisibility(0);
        TextView tvPassPoint = getBinding().tvPassPoint;
        Intrinsics.checkNotNullExpressionValue(tvPassPoint, "tvPassPoint");
        tvPassPoint.setVisibility(0);
        if (hasExist() && this.mMapControl != null) {
            try {
                ArrayList arrayList2 = new ArrayList();
                for (FivePoint fivePoint : fivePointList) {
                    arrayList2.add(new SWFixedPoint(fivePoint.getLat(), fivePoint.getLon(), fivePoint.getGlat(), fivePoint.getGlon(), fivePoint.getIsFixed(), fivePoint.getPosition(), fivePoint.getIsPass(), fivePoint.getPointName()));
                }
                RunRuleModel runRuleModel = CacheDataUtils.getRunRuleModel();
                IRunMapControl iRunMapControl = this.mMapControl;
                Intrinsics.checkNotNull(iRunMapControl);
                if (sportType == 3 && runRuleModel.getSequenceRule() == 1) {
                    sWLatLng = curLocation;
                } else {
                    sWLatLng = curLocation;
                    z = false;
                }
                iRunMapControl.setFivePoint(arrayList2, sWLatLng, sportType, z);
            } catch (TypeErrorException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.IRunInfo
    public void setGps(int textRes, int imgRes) {
        getBinding().runGpsStrength.setImageResource(imgRes);
        TextView runGpsTip = getBinding().runGpsTip;
        Intrinsics.checkNotNullExpressionValue(runGpsTip, "runGpsTip");
        runGpsTip.setVisibility(textRes != R.string.txt_gps_good ? 0 : 8);
        getBinding().runGpsTip.setText(getString(textRes));
    }

    public final void setMapPopView(final boolean isSequence) {
        IRunMapControl iRunMapControl = this.mMapControl;
        if (iRunMapControl == null || iRunMapControl == null) {
            return;
        }
        iRunMapControl.setPopViewCallback(new IPopViewCallback() { // from class: wq0
            @Override // com.zjwh.sw.map.interfaces.listener.IPopViewCallback
            public final View createInfoView(int i, String str) {
                View mapPopView$lambda$3;
                mapPopView$lambda$3 = RunMapFragment.setMapPopView$lambda$3(RunMapFragment.this, isSequence, i, str);
                return mapPopView$lambda$3;
            }
        });
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.IRunMap
    public void setMyLocation(double lat, double lon, float direction) {
        IRunMapControl iRunMapControl;
        if (hasExist() && (iRunMapControl = this.mMapControl) != null) {
            Intrinsics.checkNotNull(iRunMapControl);
            iRunMapControl.setMyLocation(lat, lon, direction);
        }
    }

    public final void setNextPassPoint(int position, @NotNull String pointName) {
        Intrinsics.checkNotNullParameter(pointName, "pointName");
        Log.d("日志", pointName + "点位" + position);
        setCardLayoutVisibility(true);
        TextView passIconTip = getBinding().passIconTip;
        Intrinsics.checkNotNullExpressionValue(passIconTip, "passIconTip");
        passIconTip.setVisibility(0);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.getDefault(), "%d/5", Arrays.copyOf(new Object[]{Integer.valueOf(position)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        getBinding().runSequenceFiveNumber.setText(format);
        getBinding().passIconTip.setText(pointName);
    }

    public final void setRunningGoalDisplay(@Nullable String titleLine, int progressPercent, @Nullable String avgPaceStr, @Nullable String fastestPaceStr, @Nullable String remainingStr) {
        String str;
        if (titleLine == null || StringsKt.isBlank(titleLine)) {
            getBinding().myRunningGoal.setVisibility(8);
            return;
        }
        getBinding().myRunningGoal.setVisibility(0);
        getBinding().tvRunGoalTitle.setText(titleLine);
        if (StringsKt.contains$default((CharSequence) titleLine, (CharSequence) "配速", false, 2, (Object) null)) {
            getBinding().tvRunGoalProgress.setVisibility(8);
            getBinding().tvRunGoalRemaining.setVisibility(8);
            getBinding().runGoalProgressBar.setVisibility(8);
            getBinding().layoutRunGoalPace.setVisibility(0);
            TextView textView = getBinding().tvRunGoalFastestPace;
            if (fastestPaceStr == null) {
                fastestPaceStr = "--";
            }
            textView.setText("最快配速 " + fastestPaceStr);
            return;
        }
        getBinding().tvRunGoalProgress.setVisibility(0);
        getBinding().runGoalProgressBar.setVisibility(0);
        getBinding().layoutRunGoalPace.setVisibility(8);
        int coerceIn = RangesKt.coerceIn(progressPercent, 0, 100);
        TextView textView2 = getBinding().tvRunGoalProgress;
        if (coerceIn >= 100) {
            str = "恭喜你 完成本次运动目标！";
        } else {
            str = "已完成" + coerceIn + "%";
        }
        textView2.setText(str);
        getBinding().runGoalProgressBar.setProgress(coerceIn);
        if (remainingStr == null || StringsKt.isBlank(remainingStr)) {
            getBinding().tvRunGoalRemaining.setVisibility(8);
        } else {
            getBinding().tvRunGoalRemaining.setVisibility(0);
            getBinding().tvRunGoalRemaining.setText(remainingStr);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.IRunInfo
    public void setSpeed(@Nullable String speed) {
        if (speed != null) {
            getBinding().tvSpeed.setText(speed);
            getBinding().tvSpeed2.setText(speed);
        }
        TextView textView = getBinding().tvRunGoalAvgPace;
        if (speed == null) {
            speed = "--";
        }
        textView.setText("平均配速 " + speed);
    }

    public final void setSportName(@NotNull String pointName) {
        Intrinsics.checkNotNullParameter(pointName, "pointName");
        TextView passIconTip = getBinding().passIconTip;
        Intrinsics.checkNotNullExpressionValue(passIconTip, "passIconTip");
        passIconTip.setVisibility(0);
        getBinding().passIconTip.setText(pointName);
        setCardLayoutVisibility(true);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.IRunMap
    public void setStartPoint(@Nullable SWLatLng latLng) {
        if (hasExist()) {
            try {
                IRunMapControl iRunMapControl = this.mMapControl;
                if (iRunMapControl != null) {
                    Intrinsics.checkNotNull(iRunMapControl);
                    iRunMapControl.setStartPoint(latLng);
                }
            } catch (TypeErrorException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.IRunInfo
    public void setTime(@Nullable String time) {
        TextView textView = getBinding().tvValidTime;
        if (time == null) {
            time = "";
        }
        textView.setText(time);
    }

    public final void startMusic() {
        if (getMetronomeManager().getConfig().isEnabled()) {
            getMetronomeManager().start();
        } else {
            getMetronomeManager().stop();
        }
    }

    @NotNull
    public final TranslateAnimation translationAnim(long time, float fromX, float toX, float fromY, float toY, long offsetTime) {
        TranslateAnimation translateAnimation = new TranslateAnimation(fromX, toX, fromY, toY);
        translateAnimation.setDuration(time);
        translateAnimation.setInterpolator(new DecelerateInterpolator());
        translateAnimation.setStartOffset(offsetTime);
        return translateAnimation;
    }

    public final void updatePassIcon(int position, boolean isAssign, @Nullable String pointName) {
        if (hasExist()) {
            IRunMapControl iRunMapControl = this.mMapControl;
            if (iRunMapControl != null) {
                Intrinsics.checkNotNull(iRunMapControl);
                iRunMapControl.passPoint(position, isAssign);
            }
            TextView passIconTip = getBinding().passIconTip;
            Intrinsics.checkNotNullExpressionValue(passIconTip, "passIconTip");
            if (passIconTip.getVisibility() == 8) {
                getBinding().passIconTip.setVisibility(0);
                getBinding().passIconTip.setText(pointName);
                TextView nextPassTip = getBinding().nextPassTip;
                Intrinsics.checkNotNullExpressionValue(nextPassTip, "nextPassTip");
                nextPassTip.setVisibility(0);
            }
            this.randomPositionNumber++;
            TextView textView = getBinding().runSequenceFiveNumber;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format(Locale.getDefault(), "%d/5", Arrays.copyOf(new Object[]{Integer.valueOf(this.randomPositionNumber)}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            textView.setText(format);
            getBinding().runSequenceFiveNumber.setTextColor(requireContext().getColor(R.color.color_primary));
            getBinding().tvPassPoint.setText("打卡成功");
            getBinding().tvPassPoint.setTextColor(requireContext().getColor(R.color.color_primary));
            if (this.randomPositionNumber == 5) {
                TextView passIconTip2 = getBinding().passIconTip;
                Intrinsics.checkNotNullExpressionValue(passIconTip2, "passIconTip");
                passIconTip2.setVisibility(0);
                getBinding().passIconTip.setText("已打卡全部点位");
            }
            new Handler().postDelayed(new Runnable() { // from class: tq0
                @Override // java.lang.Runnable
                public final void run() {
                    RunMapFragment.updatePassIcon$lambda$1(RunMapFragment.this);
                }
            }, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        }
    }

    public final void updatePassIconForSequence(int position, final boolean isLast, @NotNull String pointName) {
        Intrinsics.checkNotNullParameter(pointName, "pointName");
        Log.d("日志", pointName + "点位" + position);
        if (hasExist()) {
            IRunMapControl iRunMapControl = this.mMapControl;
            if (iRunMapControl != null) {
                Intrinsics.checkNotNull(iRunMapControl);
                iRunMapControl.passPointForSequence(position, isLast);
            }
            if (isLast) {
                getBinding().passIconTip.setText("已打卡全部点位");
                TextView nextPassTip = getBinding().nextPassTip;
                Intrinsics.checkNotNullExpressionValue(nextPassTip, "nextPassTip");
                nextPassTip.setVisibility(8);
            } else {
                setNextPassPoint(position + 1, pointName);
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            int i = position + 1;
            String format = String.format(Locale.getDefault(), "点位%d打卡成功", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            new SpannableString(format);
            TextView textView = getBinding().runSequenceFiveNumber;
            String format2 = String.format(Locale.getDefault(), "%d/5", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
            Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
            textView.setText(format2);
            getBinding().runSequenceFiveNumber.setTextColor(requireContext().getColor(R.color.color_primary));
            getBinding().tvPassPoint.setText("打卡成功");
            getBinding().tvPassPoint.setTextColor(requireContext().getColor(R.color.color_primary));
            new Handler().postDelayed(new Runnable() { // from class: vq0
                @Override // java.lang.Runnable
                public final void run() {
                    RunMapFragment.updatePassIconForSequence$lambda$2(RunMapFragment.this, isLast);
                }
            }, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        }
    }

    public final void zoomTo(float zoom) {
        IRunMapControl iRunMapControl = this.mMapControl;
        if (iRunMapControl != null) {
            Intrinsics.checkNotNull(iRunMapControl);
            iRunMapControl.zoomTo(zoom);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void initView(@Nullable Bundle savedInstanceState) {
        GaoDeRunMapControl runMapControl;
        if (Utils.needChangeThemeRes()) {
            MapControlManager mapControlManager = MapControlManager.INSTANCE;
            WHMapView mvMap = getBinding().mvMap;
            Intrinsics.checkNotNullExpressionValue(mvMap, "mvMap");
            runMapControl = mapControlManager.getRunMapControl(mvMap, Utils.getRunPointMap());
        } else {
            MapControlManager mapControlManager2 = MapControlManager.INSTANCE;
            WHMapView mvMap2 = getBinding().mvMap;
            Intrinsics.checkNotNullExpressionValue(mvMap2, "mvMap");
            runMapControl = mapControlManager2.getRunMapControl(mvMap2, null);
        }
        this.mMapControl = runMapControl;
        if (runMapControl != null) {
            runMapControl.onCreate(savedInstanceState);
        }
        setBehavior();
        getBinding().runUserId.setText("ID:" + UserManager.getInstance().getUId());
        getBinding().runKeep.setOnOperateClickListener(this);
        getBinding().runPause.setOnOperateClickListener(this);
        getBinding().runFinish.setOnOperateProgressListener(this);
        getBinding().runUnlockView.setOnOperateProgressListener(this);
        ImageButton runLockBtn = getBinding().runLockBtn;
        Intrinsics.checkNotNullExpressionValue(runLockBtn, "runLockBtn");
        AppExtendKt.setOnClickListen$default(runLockBtn, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.common.RunMapFragment$initView$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                RunMapFragment.this.startLockAnimator();
            }
        }, 1, null);
        TextView tvTarget = getBinding().tvTarget;
        Intrinsics.checkNotNullExpressionValue(tvTarget, "tvTarget");
        AppExtendKt.setOnClickListen$default(tvTarget, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.common.RunMapFragment$initView$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                BaseRunActivity baseRunActivity;
                baseRunActivity = RunMapFragment.this.mActivity;
                if (baseRunActivity != null) {
                    baseRunActivity.showTarget();
                }
            }
        }, 1, null);
        AppCompatImageView faceErrorClose = getBinding().faceErrorClose;
        Intrinsics.checkNotNullExpressionValue(faceErrorClose, "faceErrorClose");
        AppExtendKt.setOnClickListen$default(faceErrorClose, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.common.RunMapFragment$initView$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                RunMapFragment.this.setFaceVisible(true);
            }
        }, 1, null);
        AppCompatImageView sportMusic = getBinding().sportMusic;
        Intrinsics.checkNotNullExpressionValue(sportMusic, "sportMusic");
        AppExtendKt.setOnClickListen$default(sportMusic, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.common.RunMapFragment$initView$4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                DataStoreUtils.INSTANCE.putSyncData(SpKey.SPORT_MUSIC_TIP, Boolean.FALSE);
                RunMapFragment.this.showMetronomeSettingsDialog();
            }
        }, 1, null);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.IRunInfo
    public void setSpeed(@Nullable String speed, int speedState) {
        int parseColor;
        String str;
        int parseColor2;
        if (speed != null) {
            if (speedState == 0) {
                parseColor = Color.parseColor("#FFFFFF");
            } else if (speedState != 3) {
                parseColor = Color.parseColor("#FF4700");
            } else {
                parseColor = Color.parseColor("#FFFFFF");
            }
            getBinding().tvSpeed.setText(speed);
            getBinding().tvSpeed.setTextColor(parseColor);
            getBinding().tvSpeed2.setText(speed);
            getBinding().tvSpeed2.setTextColor(parseColor);
            getBinding().tvRunGoalAvgPace.setText("平均配速 " + speed);
            if (speedState != 0) {
                if (speedState == 1) {
                    str = "配速过慢";
                } else if (speedState != 3) {
                    str = "配速过快";
                }
                if (speedState == 0 && speedState != 3) {
                    parseColor2 = Color.parseColor("#FF4700");
                } else {
                    parseColor2 = Color.parseColor("#6E7085");
                }
                getBinding().tvSpeedLabel.setText(str);
                getBinding().tvSpeedLabel.setTextColor(parseColor2);
                getBinding().tvSpeedLabel2.setText(str);
                getBinding().tvSpeedLabel2.setTextColor(parseColor2);
            }
            str = "平均配速";
            if (speedState == 0) {
            }
            parseColor2 = Color.parseColor("#6E7085");
            getBinding().tvSpeedLabel.setText(str);
            getBinding().tvSpeedLabel.setTextColor(parseColor2);
            getBinding().tvSpeedLabel2.setText(str);
            getBinding().tvSpeedLabel2.setTextColor(parseColor2);
        }
    }
}
