package com.zjwh.android_wh_physicalfitness.mvi.home.run;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.acse.ottn.activity.AcseHelpManager;
import com.hjq.permissions.XXPermissions;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.umeng.analytics.pro.bm;
import com.umeng.analytics.pro.f;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.common.BaseFragment;
import com.zjwh.android_wh_physicalfitness.databinding.FragmentHomeMapBinding;
import com.zjwh.android_wh_physicalfitness.entity.HomePageInfo;
import com.zjwh.android_wh_physicalfitness.entity.homepage.SemesterInfoModel;
import com.zjwh.android_wh_physicalfitness.entity.run.RunGoalsQueryResModel;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import com.zjwh.android_wh_physicalfitness.mvi.home.SportTypeViewModel;
import com.zjwh.android_wh_physicalfitness.mvi.home.run.OutdoorFragment;
import com.zjwh.android_wh_physicalfitness.mvi.me.SportSettingActivityKt;
import com.zjwh.android_wh_physicalfitness.mvi.run.OutdoorRunActivity;
import com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunFreeStartViewModel;
import com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunStartView;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.statistics.UMengHelper;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import com.zjwh.android_wh_physicalfitness.utils.DataStoreUtils;
import com.zjwh.android_wh_physicalfitness.utils.MyRunningGoalStore;
import com.zjwh.android_wh_physicalfitness.utils.SPUtils;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.ViewExtKt;
import com.zjwh.android_wh_physicalfitness.view.TextViewDrawable;
import com.zjwh.android_wh_physicalfitness.view.dialog.BottomTipDialog;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import com.zjwh.android_wh_physicalfitness.view.dialog.SetMyRunningGoalDialog;
import com.zjwh.android_wh_physicalfitness.view.running.RunStartButtonState;
import com.zjwh.map.gaode.GaoDeRunControl;
import com.zjwh.map.gaode.GaoDeUtils;
import com.zjwh.map.gaode.IRunStartControl2;
import com.zjwh.sw.map.entity.SWFixedPoint;
import com.zjwh.sw.map.entity.SWLatLng;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0016H\u0002J\b\u0010\u0018\u001a\u00020\bH\u0002J\b\u0010\u0019\u001a\u00020\bH\u0002J\b\u0010\u001a\u001a\u00020\u0016H\u0002J\b\u0010\u001b\u001a\u00020\u0016H\u0002J\b\u0010\u001c\u001a\u00020\u0016H\u0014J\u0012\u0010\u001c\u001a\u00020\u00162\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016Jd\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\b\u0010&\u001a\u0004\u0018\u00010#2\u0006\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020!2\u0006\u0010)\u001a\u00020\b2\u0006\u0010*\u001a\u00020\b2\u0006\u0010+\u001a\u00020!2\b\u0010,\u001a\u0004\u0018\u00010#H\u0016J\b\u0010-\u001a\u00020\u0016H\u0014J\b\u0010.\u001a\u00020\u0016H\u0016J\b\u0010/\u001a\u00020\u0016H\u0016J\b\u00100\u001a\u00020\u0016H\u0016J\u0010\u00101\u001a\u00020\u00162\u0006\u00102\u001a\u00020\u001eH\u0016J\b\u00103\u001a\u00020#H\u0002JT\u00104\u001a\u00020\u00162\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\b\u0010&\u001a\u0004\u0018\u00010#2\u0006\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020!2\u0006\u0010)\u001a\u00020\b2\u0006\u0010*\u001a\u00020\b2\u0006\u0010+\u001a\u00020!2\b\u00105\u001a\u0004\u0018\u00010#H\u0002J\b\u00106\u001a\u00020\u0016H\u0002J \u00107\u001a\u00020\u00162\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u00020<H\u0016J\b\u0010=\u001a\u00020\u0016H\u0002J\b\u0010>\u001a\u00020\u0016H\u0016J&\u0010?\u001a\u00020\u00162\f\u0010@\u001a\b\u0012\u0004\u0012\u00020B0A2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020!H\u0016J\u0018\u0010F\u001a\u00020\u00162\u0006\u0010G\u001a\u00020#2\u0006\u0010H\u001a\u00020\bH\u0016J\u001c\u0010I\u001a\u00020\u00162\u0012\u0010J\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020D0A0AH\u0016J\u0010\u0010K\u001a\u00020\u00162\u0006\u0010L\u001a\u00020!H\u0016J\b\u0010M\u001a\u00020\u0016H\u0002J\b\u0010N\u001a\u00020\u0016H\u0002J\u0010\u0010O\u001a\u00020\u00162\u0006\u0010L\u001a\u00020!H\u0016J\u0010\u0010P\u001a\u00020\u00162\u0006\u0010$\u001a\u00020#H\u0002J\u0010\u0010Q\u001a\u00020\u00162\u0006\u0010L\u001a\u00020\u000eH\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012¨\u0006R"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/home/run/OutdoorFragment;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseFragment;", "Lcom/zjwh/android_wh_physicalfitness/databinding/FragmentHomeMapBinding;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/model/RunStartView;", "()V", "mGPSDialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "mIsLocOpen", "", "mMapControl", "Lcom/zjwh/map/gaode/IRunStartControl2;", "mPresenterMapScoring", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/model/RunFreeStartViewModel;", "startButtonState", "Lcom/zjwh/android_wh_physicalfitness/view/running/RunStartButtonState;", "viewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/home/SportTypeViewModel;", "getViewModel", "()Lcom/zjwh/android_wh_physicalfitness/mvi/home/SportTypeViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "checkGPS", "", "checkPermission", "hasSemesterGoal", "hasShownOutdoorSemesterTip", "initListener", "initMapScoring", "initView", "savedInstanceState", "Landroid/os/Bundle;", "jump2Sport", bm.bw, "", "runes", "", "startPoint", "fivePoints", "imageUrl", "checkStatus", "failureReason", "serverCheckStatus", "faceEnable", "faceVerifyType", "aliPayUUid", "loadData", "onDestroy", "onPause", "onResume", "onSaveInstanceState", "outState", "outdoorSemesterTipSpKey", "prepositionService", "alipayUuid", "refreshMyGoalDisplay", "setMyLocation", f.C, "", f.D, HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, "", "setShownOutdoorSemesterTip", "showExtraError", "showFivePoint", "points", "", "Lcom/zjwh/sw/map/entity/SWFixedPoint;", "curLocation", "Lcom/zjwh/sw/map/entity/SWLatLng;", "type", "showFivePointError", "message", "needFinish", "showGeoFence", "fences", "showGpsState", CommonConstant.ReqAccessTokenParam.STATE_LABEL, "showMyRunningGoalDialog", "showOutdoorSemesterGoalTipDialog", "showTopState", "startRunFree", "updateStartButtonState", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOutdoorFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OutdoorFragment.kt\ncom/zjwh/android_wh_physicalfitness/mvi/home/run/OutdoorFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,473:1\n106#2,15:474\n256#3,2:489\n256#3,2:491\n256#3,2:493\n*S KotlinDebug\n*F\n+ 1 OutdoorFragment.kt\ncom/zjwh/android_wh_physicalfitness/mvi/home/run/OutdoorFragment\n*L\n66#1:474,15\n279#1:489,2\n282#1:491,2\n296#1:493,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class OutdoorFragment extends BaseFragment<FragmentHomeMapBinding> implements RunStartView {

    @Nullable
    private BaseDialog mGPSDialog;
    private boolean mIsLocOpen;

    @Nullable
    private IRunStartControl2 mMapControl;

    @NotNull
    private RunFreeStartViewModel mPresenterMapScoring;

    @NotNull
    private RunStartButtonState startButtonState;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RunStartButtonState.values().length];
            try {
                iArr[RunStartButtonState.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RunStartButtonState.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RunStartButtonState.DISABLED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public OutdoorFragment() {
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.OutdoorFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.OutdoorFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        final Function0 function02 = null;
        this.viewModel = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(SportTypeViewModel.class), new Function0<ViewModelStore>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.OutdoorFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                ViewModelStoreOwner m12viewModels$lambda1;
                m12viewModels$lambda1 = FragmentViewModelLazyKt.m12viewModels$lambda1(Lazy.this);
                return m12viewModels$lambda1.getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.OutdoorFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CreationExtras invoke() {
                ViewModelStoreOwner m12viewModels$lambda1;
                CreationExtras creationExtras;
                Function0 function03 = Function0.this;
                if (function03 != null && (creationExtras = (CreationExtras) function03.invoke()) != null) {
                    return creationExtras;
                }
                m12viewModels$lambda1 = FragmentViewModelLazyKt.m12viewModels$lambda1(lazy);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = m12viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) m12viewModels$lambda1 : null;
                return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.OutdoorFragment$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelProvider.Factory invoke() {
                ViewModelStoreOwner m12viewModels$lambda1;
                ViewModelProvider.Factory defaultViewModelProviderFactory;
                m12viewModels$lambda1 = FragmentViewModelLazyKt.m12viewModels$lambda1(lazy);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = m12viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) m12viewModels$lambda1 : null;
                return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? Fragment.this.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
        this.mPresenterMapScoring = new RunFreeStartViewModel();
        this.startButtonState = RunStartButtonState.DISABLED;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void checkGPS() {
        BaseDialog baseDialog;
        if (!isAdded() || getContext() == null) {
            return;
        }
        ConstraintLayout permissionNoLocation = getBinding().permissionNoLocation;
        Intrinsics.checkNotNullExpressionValue(permissionNoLocation, "permissionNoLocation");
        permissionNoLocation.setVisibility(8);
        if (Utils.isLocationEnabled(requireContext())) {
            if (!this.mIsLocOpen) {
                RunFreeStartViewModel runFreeStartViewModel = this.mPresenterMapScoring;
                Context requireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                runFreeStartViewModel.initLocation(requireContext);
                this.mPresenterMapScoring.startLocation();
                this.mIsLocOpen = true;
            }
            updateStartButtonState(this.mPresenterMapScoring.getMValidLatLng() == null ? RunStartButtonState.LOADING : RunStartButtonState.NORMAL);
            return;
        }
        if (this.mGPSDialog == null) {
            Context requireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext2, "requireContext(...)");
            this.mGPSDialog = ((MessageDialog.Builder) ((MessageDialog.Builder) new MessageDialog.Builder(requireContext2).setCanceledOnTouchOutside(false)).setCancelable(false)).setTitle(R.string.no_gps).setMessage(R.string.msg_no_gps).setCancel(R.string.cancel).setConfirm(R.string.open).setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.OutdoorFragment$checkGPS$1
                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                public void onCancel(@Nullable BaseDialog dialog) {
                    if (dialog != null) {
                        dialog.dismiss();
                    }
                }

                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                public void onConfirm(@Nullable BaseDialog dialog) {
                    if (dialog != null) {
                        dialog.dismiss();
                    }
                    try {
                        Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
                        PackageManager packageManager = OutdoorFragment.this.requireContext().getPackageManager();
                        if ((packageManager != null ? packageManager.resolveActivity(intent, 65536) : null) != null) {
                            OutdoorFragment.this.startActivity(intent);
                        } else {
                            ToastUtil.INSTANCE.show("启动错误，请手动开启GPS");
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }).create();
        }
        BaseDialog baseDialog2 = this.mGPSDialog;
        if (baseDialog2 == null || baseDialog2.isShowing() || (baseDialog = this.mGPSDialog) == null) {
            return;
        }
        baseDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkPermission() {
        if (!isAdded() || getContext() == null) {
            return;
        }
        if (!XXPermissions.isGranted(requireContext(), "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION")) {
            ConstraintLayout permissionNoLocation = getBinding().permissionNoLocation;
            Intrinsics.checkNotNullExpressionValue(permissionNoLocation, "permissionNoLocation");
            permissionNoLocation.setVisibility(0);
        } else {
            ConstraintLayout permissionNoLocation2 = getBinding().permissionNoLocation;
            Intrinsics.checkNotNullExpressionValue(permissionNoLocation2, "permissionNoLocation");
            permissionNoLocation2.setVisibility(8);
            checkGPS();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SportTypeViewModel getViewModel() {
        return (SportTypeViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean hasSemesterGoal() {
        HomePageInfo cacheHomePageInfo = CacheDataUtils.getCacheHomePageInfo();
        SemesterInfoModel semesterInfoModel = cacheHomePageInfo != null ? cacheHomePageInfo.getSemesterInfoModel() : null;
        if (semesterInfoModel == null) {
            return false;
        }
        return semesterInfoModel.getSemesterGoal() > 0 || semesterInfoModel.getSemesterGoalCount() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean hasShownOutdoorSemesterTip() {
        return Intrinsics.areEqual(SPUtils.getParam(outdoorSemesterTipSpKey(), Boolean.FALSE), Boolean.TRUE);
    }

    private final void initListener() {
        ConstraintLayout permissionNoLocation = getBinding().permissionNoLocation;
        Intrinsics.checkNotNullExpressionValue(permissionNoLocation, "permissionNoLocation");
        AppExtendKt.setOnClickListen$default(permissionNoLocation, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.OutdoorFragment$initListener$1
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
                SportTypeViewModel viewModel;
                viewModel = OutdoorFragment.this.getViewModel();
                Context requireContext = OutdoorFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                AnonymousClass1 anonymousClass1 = new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.OutdoorFragment$initListener$1.1
                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }
                };
                final OutdoorFragment outdoorFragment = OutdoorFragment.this;
                viewModel.getPermissionsLocation(requireContext, "户外跑将使用移动设备的定位服务，请前往开启", "取消", "去设置", anonymousClass1, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.OutdoorFragment$initListener$1.2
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
                        OutdoorFragment.this.checkPermission();
                    }
                });
            }
        }, 1, null);
        LinearLayout btnMapGoal = getBinding().btnMapGoal;
        Intrinsics.checkNotNullExpressionValue(btnMapGoal, "btnMapGoal");
        AppExtendKt.setOnClickListen$default(btnMapGoal, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.OutdoorFragment$initListener$2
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
                UMengHelper.uMengEvent(OutdoorFragment.this.requireContext(), UMengHelper.UMengEventId.CLICK_TARGET_BUTTON, UMengHelper.UMengKey.RUN_MODEL, "6");
                OutdoorFragment.this.showMyRunningGoalDialog();
            }
        }, 1, null);
        ImageView IvLocation = getBinding().IvLocation;
        Intrinsics.checkNotNullExpressionValue(IvLocation, "IvLocation");
        AppExtendKt.setOnClickListen$default(IvLocation, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.OutdoorFragment$initListener$3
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
                FragmentHomeMapBinding binding;
                IRunStartControl2 iRunStartControl2;
                binding = OutdoorFragment.this.getBinding();
                Location myLocation = binding.mapView.getMap().getMyLocation();
                if (myLocation != null) {
                    SWLatLng initLatLng = GaoDeUtils.initLatLng(myLocation.getLatitude(), myLocation.getLongitude(), -1.0d, -1.0d, OutdoorFragment.this.requireContext());
                    iRunStartControl2 = OutdoorFragment.this.mMapControl;
                    if (iRunStartControl2 != null) {
                        iRunStartControl2.resetMyLocation(initLatLng.getGLat(), initLatLng.getGLon());
                    }
                }
                UMengHelper.uMengEvent(OutdoorFragment.this.requireContext(), UMengHelper.UMengEventId.CLICK_LOCATION_BUTTON, UMengHelper.UMengKey.RUN_MODEL, "6");
            }
        }, 1, null);
        FrameLayout sportTypeStartBtn = getBinding().sportTypeStartBtn;
        Intrinsics.checkNotNullExpressionValue(sportTypeStartBtn, "sportTypeStartBtn");
        AppExtendKt.setOnClickListen$default(sportTypeStartBtn, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.OutdoorFragment$initListener$4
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
                SportTypeViewModel viewModel;
                UMengHelper.uMengEvent(OutdoorFragment.this.requireContext(), UMengHelper.UMengEventId.CLICK_GO_BUTTON, UMengHelper.UMengKey.RUN_MODEL, "6");
                viewModel = OutdoorFragment.this.getViewModel();
                Context requireContext = OutdoorFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                AnonymousClass1 anonymousClass1 = new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.OutdoorFragment$initListener$4.1
                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }
                };
                final OutdoorFragment outdoorFragment = OutdoorFragment.this;
                viewModel.getPermissionsLocation(requireContext, "户外跑将使用移动设备的定位服务，请前往开启", "取消", "去设置", anonymousClass1, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.OutdoorFragment$initListener$4.2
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
                        RunStartButtonState runStartButtonState;
                        RunFreeStartViewModel runFreeStartViewModel;
                        boolean hasSemesterGoal;
                        RunFreeStartViewModel runFreeStartViewModel2;
                        boolean hasShownOutdoorSemesterTip;
                        runStartButtonState = OutdoorFragment.this.startButtonState;
                        if (runStartButtonState == RunStartButtonState.LOADING) {
                            return;
                        }
                        runFreeStartViewModel = OutdoorFragment.this.mPresenterMapScoring;
                        if (runFreeStartViewModel.getMValidLatLng() == null) {
                            ToastUtil.INSTANCE.show("正在获取定位，请稍候");
                            return;
                        }
                        hasSemesterGoal = OutdoorFragment.this.hasSemesterGoal();
                        if (hasSemesterGoal) {
                            hasShownOutdoorSemesterTip = OutdoorFragment.this.hasShownOutdoorSemesterTip();
                            if (!hasShownOutdoorSemesterTip) {
                                OutdoorFragment.this.showOutdoorSemesterGoalTipDialog();
                                return;
                            }
                        }
                        runFreeStartViewModel2 = OutdoorFragment.this.mPresenterMapScoring;
                        RunFreeStartViewModel.jump2Sport$default(runFreeStartViewModel2, -1, false, 1, "", null, 16, null);
                    }
                });
            }
        }, 1, null);
        LinearLayout btnMapSportWarmUp = getBinding().btnMapSportWarmUp;
        Intrinsics.checkNotNullExpressionValue(btnMapSportWarmUp, "btnMapSportWarmUp");
        AppExtendKt.setOnClickListen$default(btnMapSportWarmUp, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.OutdoorFragment$initListener$5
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
                UMengHelper.uMengEvent(OutdoorFragment.this.requireContext(), UMengHelper.UMengEventId.CLICK_WARMUP_BUTTON, UMengHelper.UMengKey.RUN_MODEL, "6");
                WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
                FragmentActivity requireActivity = OutdoorFragment.this.requireActivity();
                Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
                companion.start(requireActivity, OutdoorFragment.this.getString(R.string.sport_course) + "#/pages/detail/detail?type=warmup");
            }
        }, 1, null);
    }

    private final void initMapScoring() {
        if (Utils.needChangeThemeRes()) {
            IRunStartControl2 iRunStartControl2 = this.mMapControl;
            if (iRunStartControl2 != null) {
                iRunStartControl2.onImageReplace(Utils.getRunPointMap(), 2);
                return;
            }
            return;
        }
        IRunStartControl2 iRunStartControl22 = this.mMapControl;
        if (iRunStartControl22 != null) {
            iRunStartControl22.onImageReplace(null, 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jump2Sport$lambda$0(OutdoorFragment this$0, String startPoint, String fivePoints, String str, boolean z, int i, boolean z2, boolean z3, int i2, String str2, String str3) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(startPoint, "$startPoint");
        Intrinsics.checkNotNullParameter(fivePoints, "$fivePoints");
        Intrinsics.checkNotNull(str3);
        int parseInt = Integer.parseInt(str3);
        if (parseInt != 0) {
            if (parseInt != 1) {
                if (parseInt != 2) {
                    if (parseInt != 3) {
                        this$0.updateStartButtonState(RunStartButtonState.NORMAL);
                        return;
                    }
                }
            }
            FragmentActivity requireActivity = this$0.requireActivity();
            Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
            SportSettingActivityKt.startSportSettingActivity(requireActivity);
            this$0.updateStartButtonState(RunStartButtonState.NORMAL);
            return;
        }
        this$0.prepositionService(startPoint, fivePoints, str, z, i, z2, z3, i2, str2);
    }

    private final String outdoorSemesterTipSpKey() {
        return "outdoor_semester_goal_tip_shown_" + UserManager.getInstance().getUId();
    }

    private final void prepositionService(final String startPoint, String fivePoints, String imageUrl, boolean checkStatus, int failureReason, boolean serverCheckStatus, boolean faceEnable, int faceVerifyType, String alipayUuid) {
        SportTypeViewModel viewModel = getViewModel();
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        viewModel.getPermissionsBackgroundLocation(requireContext, "户外跑需在后台记录轨迹，请授权「始终允许」位置权限", "暂不设置", "去设置", new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.OutdoorFragment$prepositionService$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                OutdoorFragment.this.startRunFree(startPoint);
            }
        }, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.OutdoorFragment$prepositionService$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                OutdoorFragment.this.startRunFree(startPoint);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshMyGoalDisplay() {
        Pair<String, String> lastGoalLabelAndValue = MyRunningGoalStore.INSTANCE.getLastGoalLabelAndValue(MyRunningGoalStore.RunType.OUTDOOR);
        if (lastGoalLabelAndValue == null) {
            getBinding().layoutGoalNoSet.setVisibility(0);
            getBinding().layoutGoalSet.setVisibility(8);
        } else {
            getBinding().layoutGoalSet.setVisibility(0);
            getBinding().layoutGoalNoSet.setVisibility(8);
            getBinding().tvMyGoalLabel.setText(lastGoalLabelAndValue.getFirst());
            getBinding().tvMyGoalValue.setText(lastGoalLabelAndValue.getSecond());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setShownOutdoorSemesterTip() {
        SPUtils.setParam(outdoorSemesterTipSpKey(), Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showMyRunningGoalDialog() {
        FlowKt.launchIn(CommonApiManager.INSTANCE.queryRunGoals(MyRunningGoalStore.RunType.OUTDOOR, new HttpCallback<RunGoalsQueryResModel>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.OutdoorFragment$showMyRunningGoalDialog$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                ToastUtil toastUtil = ToastUtil.INSTANCE;
                if (message == null) {
                    message = "加载失败";
                }
                toastUtil.show(message);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable RunGoalsQueryResModel result) {
                Context requireContext = OutdoorFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                SetMyRunningGoalDialog.Builder runType = new SetMyRunningGoalDialog.Builder(requireContext).setRunType(MyRunningGoalStore.RunType.OUTDOOR);
                if (result == null) {
                    result = new RunGoalsQueryResModel(null, null, 3, null);
                }
                SetMyRunningGoalDialog.Builder goalsData = runType.setGoalsData(result);
                final OutdoorFragment outdoorFragment = OutdoorFragment.this;
                SetMyRunningGoalDialog.Builder onConfirm = goalsData.setOnConfirm(new Function2<String, String, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.OutdoorFragment$showMyRunningGoalDialog$1$onSuccess$1
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
                        invoke2(str, str2);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull String str, @NotNull String str2) {
                        Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
                        Intrinsics.checkNotNullParameter(str2, "<anonymous parameter 1>");
                        OutdoorFragment.this.refreshMyGoalDisplay();
                    }
                });
                final OutdoorFragment outdoorFragment2 = OutdoorFragment.this;
                onConfirm.setOnNoGoal(new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.OutdoorFragment$showMyRunningGoalDialog$1$onSuccess$2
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
                        OutdoorFragment.this.refreshMyGoalDisplay();
                    }
                }).show();
            }
        }), LifecycleOwnerKt.getLifecycleScope(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showOutdoorSemesterGoalTipDialog() {
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        new BottomTipDialog.Builder(requireContext).setTitle("户外跑不计入成绩").setTitleIcon("📢").setMessage("户外跑不计入学校跑步成绩，如需计算成绩， 请选择校园跑").setConfirmText("我知道了").setCancelText(null).setListener(new BottomTipDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.OutdoorFragment$showOutdoorSemesterGoalTipDialog$1
            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.BottomTipDialog.OnListener
            public void onCancel(@Nullable BaseDialog dialog) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.BottomTipDialog.OnListener
            public void onClose(@Nullable BaseDialog baseDialog) {
                BottomTipDialog.OnListener.DefaultImpls.onClose(this, baseDialog);
            }

            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.BottomTipDialog.OnListener
            public void onConfirm(@Nullable BaseDialog dialog) {
                OutdoorFragment.this.setShownOutdoorSemesterTip();
                if (dialog != null) {
                    dialog.dismiss();
                }
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startRunFree(String startPoint) {
        OutdoorRunActivity.Companion companion = OutdoorRunActivity.INSTANCE;
        FragmentActivity requireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
        companion.start(requireActivity, startPoint);
    }

    private final void updateStartButtonState(RunStartButtonState state) {
        if (this.startButtonState == state) {
            return;
        }
        this.startButtonState = state;
        getBinding().imgStartBtn.setAlpha(1.0f);
        getBinding().imgStartBtn.setEnabled(state == RunStartButtonState.NORMAL);
        int i = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
        if (i == 1) {
            getBinding().layoutStartBtnTip.setVisibility(8);
            return;
        }
        if (i == 2) {
            getBinding().layoutStartBtnTip.setVisibility(0);
            getBinding().tvStartBtnState.setText("跑步准备中");
            getBinding().tvStartBtnFreezeTime.setVisibility(8);
        } else {
            if (i != 3) {
                return;
            }
            getBinding().layoutStartBtnTip.setVisibility(0);
            getBinding().tvStartBtnState.setText("去跑步");
            getBinding().tvStartBtnFreezeTime.setVisibility(8);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void initView(@Nullable Bundle savedInstanceState) {
        super.initView(savedInstanceState);
        TextViewDrawable tvTarget = getBinding().tvTarget;
        Intrinsics.checkNotNullExpressionValue(tvTarget, "tvTarget");
        ViewExtKt.gone(tvTarget);
        TextViewDrawable tvRunningArea = getBinding().tvRunningArea;
        Intrinsics.checkNotNullExpressionValue(tvRunningArea, "tvRunningArea");
        ViewExtKt.gone(tvRunningArea);
        ImageView btnRefresh = getBinding().btnRefresh;
        Intrinsics.checkNotNullExpressionValue(btnRefresh, "btnRefresh");
        ViewExtKt.gone(btnRefresh);
        AppCompatImageView ivSportTip = getBinding().ivSportTip;
        Intrinsics.checkNotNullExpressionValue(ivSportTip, "ivSportTip");
        ViewExtKt.gone(ivSportTip);
        TextViewDrawable sportTip = getBinding().sportTip;
        Intrinsics.checkNotNullExpressionValue(sportTip, "sportTip");
        ViewExtKt.gone(sportTip);
        TextView tvMapUserId = getBinding().tvMapUserId;
        Intrinsics.checkNotNullExpressionValue(tvMapUserId, "tvMapUserId");
        ViewExtKt.gone(tvMapUserId);
        GaoDeRunControl gaoDeRunControl = new GaoDeRunControl(getBinding().mapView);
        this.mMapControl = gaoDeRunControl;
        gaoDeRunControl.onCreate(savedInstanceState);
        initMapScoring();
        this.mPresenterMapScoring.setRunAreaIdInternal(-1);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunStartView
    public void jump2Sport(int policy, @NotNull String runes, @NotNull final String startPoint, @NotNull final String fivePoints, @Nullable final String imageUrl, final boolean checkStatus, final int failureReason, final boolean serverCheckStatus, final boolean faceEnable, final int faceVerifyType, @Nullable final String aliPayUUid) {
        Intrinsics.checkNotNullParameter(runes, "runes");
        Intrinsics.checkNotNullParameter(startPoint, "startPoint");
        Intrinsics.checkNotNullParameter(fivePoints, "fivePoints");
        if (!isAdded() || getContext() == null) {
            return;
        }
        if (((Boolean) DataStoreUtils.INSTANCE.getSyncData("ACZK_HELP_OPEN", Boolean.FALSE)).booleanValue()) {
            AcseHelpManager.startRunning(requireActivity(), true, false, new AcseHelpManager.OnCurrentStateCallBack() { // from class: gg0
                @Override // com.acse.ottn.activity.AcseHelpManager.OnCurrentStateCallBack
                public final void onState(String str) {
                    OutdoorFragment.jump2Sport$lambda$0(OutdoorFragment.this, startPoint, fivePoints, imageUrl, checkStatus, failureReason, serverCheckStatus, faceEnable, faceVerifyType, aliPayUUid, str);
                }
            });
        } else {
            prepositionService(startPoint, fivePoints, imageUrl, checkStatus, failureReason, serverCheckStatus, faceEnable, faceVerifyType, aliPayUUid);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void loadData() {
        refreshMyGoalDisplay();
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        getBinding().mapView.onDestroy();
        IRunStartControl2 iRunStartControl2 = this.mMapControl;
        if (iRunStartControl2 != null) {
            iRunStartControl2.onDestroy();
        }
        this.mMapControl = null;
        this.mPresenterMapScoring.onDestroy();
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        getBinding().mapView.onPause();
        IRunStartControl2 iRunStartControl2 = this.mMapControl;
        if (iRunStartControl2 != null) {
            iRunStartControl2.onPause();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        refreshMyGoalDisplay();
        IRunStartControl2 iRunStartControl2 = this.mMapControl;
        if (iRunStartControl2 != null) {
            iRunStartControl2.onResume();
        }
        getBinding().mapView.onResume();
        checkPermission();
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        IRunStartControl2 iRunStartControl2 = this.mMapControl;
        if (iRunStartControl2 != null) {
            iRunStartControl2.onSaveInstanceState(outState);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunStartView
    public void setMyLocation(double lat, double lng, float direction) {
        if (!isAdded() || getContext() == null) {
            return;
        }
        IRunStartControl2 iRunStartControl2 = this.mMapControl;
        if (iRunStartControl2 != null) {
            iRunStartControl2.setMyLocation(lat, lng, direction);
        }
        getViewModel().setMCurLocLl(new SWLatLng(lat, lng, -1.0d, -1.0d));
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunStartView
    public void showExtraError() {
        ToastUtil.show(R.string.get_extra_fail);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunStartView
    public void showFivePoint(@NotNull List<? extends SWFixedPoint> points, @NotNull SWLatLng curLocation, int type) {
        Intrinsics.checkNotNullParameter(points, "points");
        Intrinsics.checkNotNullParameter(curLocation, "curLocation");
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunStartView
    public void showFivePointError(@NotNull String message, boolean needFinish) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunStartView
    public void showGeoFence(@NotNull List<? extends List<? extends SWLatLng>> fences) {
        Intrinsics.checkNotNullParameter(fences, "fences");
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunStartView
    public void showGpsState(int state) {
        getBinding().ivGpsStrength.setImageResource(state == 1 ? R.drawable.run_gps_high : R.drawable.run_gps_low);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunStartView
    public void showTopState(int state) {
        if (state == 1) {
            updateStartButtonState(RunStartButtonState.NORMAL);
        } else if (state != 2) {
            updateStartButtonState(RunStartButtonState.DISABLED);
        } else {
            updateStartButtonState(RunStartButtonState.LOADING);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void initView() {
        TextView tvMapUserId = getBinding().tvMapUserId;
        Intrinsics.checkNotNullExpressionValue(tvMapUserId, "tvMapUserId");
        ViewExtKt.gone(tvMapUserId);
        initListener();
        RunFreeStartViewModel runFreeStartViewModel = this.mPresenterMapScoring;
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        runFreeStartViewModel.setRunStartView(this, requireContext);
        refreshMyGoalDisplay();
    }
}
