package com.zjwh.android_wh_physicalfitness.mvi.home.fragment;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.cmic.data.sdk.log.TYRZDataAgent;
import com.gyf.immersionbar.ImmersionBar;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.umeng.analytics.pro.bm;
import com.youth.banner.Banner;
import com.youth.banner.listener.OnPageChangeListener;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.activity.RunPlanActivity;
import com.zjwh.android_wh_physicalfitness.adapter.BannerImageAdapter;
import com.zjwh.android_wh_physicalfitness.adapter.CalendarDayAdapter;
import com.zjwh.android_wh_physicalfitness.advertise.AdMatchStrategyResolver;
import com.zjwh.android_wh_physicalfitness.advertise.AdPvTrackIds;
import com.zjwh.android_wh_physicalfitness.advertise.guandian.GuandianAdProvider;
import com.zjwh.android_wh_physicalfitness.advertise.tianmu.TianMuAdProvider;
import com.zjwh.android_wh_physicalfitness.common.BaseFragment;
import com.zjwh.android_wh_physicalfitness.config.Constant;
import com.zjwh.android_wh_physicalfitness.databinding.FragmentHomeBinding;
import com.zjwh.android_wh_physicalfitness.entity.BannerBean;
import com.zjwh.android_wh_physicalfitness.entity.HomePageInfo;
import com.zjwh.android_wh_physicalfitness.entity.PromosEntity;
import com.zjwh.android_wh_physicalfitness.entity.RunAreaModels;
import com.zjwh.android_wh_physicalfitness.entity.RunFaceCheckConfigDTO;
import com.zjwh.android_wh_physicalfitness.entity.SportHomeNoticeBean;
import com.zjwh.android_wh_physicalfitness.entity.ai.HomeAiStatus;
import com.zjwh.android_wh_physicalfitness.entity.config.RunHistoryConfig;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.entity.eventbus.RunPlanUpdateEvt;
import com.zjwh.android_wh_physicalfitness.entity.homepage.HomeDataIndexBean;
import com.zjwh.android_wh_physicalfitness.entity.homepage.HomeNotification;
import com.zjwh.android_wh_physicalfitness.entity.homepage.HomeRemind;
import com.zjwh.android_wh_physicalfitness.entity.homepage.NotificationType;
import com.zjwh.android_wh_physicalfitness.entity.message.MessageBodyBean;
import com.zjwh.android_wh_physicalfitness.entity.mine.SelectedComponentsBean;
import com.zjwh.android_wh_physicalfitness.entity.sport.GeoFenceBean;
import com.zjwh.android_wh_physicalfitness.entity.sport.SemesterInfoModelV2;
import com.zjwh.android_wh_physicalfitness.httpmanager.CommonLiveBus;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.model.CalendarDayModel;
import com.zjwh.android_wh_physicalfitness.model.CalendarDayStatus;
import com.zjwh.android_wh_physicalfitness.model.RunCalendarModel;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import com.zjwh.android_wh_physicalfitness.mvi.ai.AiTaskListActivity;
import com.zjwh.android_wh_physicalfitness.mvi.banner.BannerViewModel;
import com.zjwh.android_wh_physicalfitness.mvi.home.HomeViewModel;
import com.zjwh.android_wh_physicalfitness.mvi.home.adapter.HomeNotificationAdapter;
import com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment;
import com.zjwh.android_wh_physicalfitness.mvi.home.plan.RunPlanDetailActivity;
import com.zjwh.android_wh_physicalfitness.mvi.home.viewmode.SportHomeViewModel;
import com.zjwh.android_wh_physicalfitness.mvi.me.MyCourseActivity;
import com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunPolicyIView;
import com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunPolicyViewModel;
import com.zjwh.android_wh_physicalfitness.mvi.tice.TiCeYuYueActivity;
import com.zjwh.android_wh_physicalfitness.net.DiscoveryApiManager;
import com.zjwh.android_wh_physicalfitness.statistics.AdEventTrackingManager;
import com.zjwh.android_wh_physicalfitness.statistics.EventTrackingManager;
import com.zjwh.android_wh_physicalfitness.statistics.HomeTab;
import com.zjwh.android_wh_physicalfitness.statistics.TrackingModelId;
import com.zjwh.android_wh_physicalfitness.statistics.UMengHelper;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.BannerExposureTracker;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import com.zjwh.android_wh_physicalfitness.utils.CalendarUtils;
import com.zjwh.android_wh_physicalfitness.utils.RunPlanCalculator;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.ViewExtKt;
import com.zjwh.android_wh_physicalfitness.view.AdDragFrameLayout;
import com.zjwh.android_wh_physicalfitness.view.TextViewDrawable;
import com.zjwh.android_wh_physicalfitness.view.dialog.MyConfirmDialog;
import com.zjwh.android_wh_physicalfitness.view.dialog.SemesterTargetDialog;
import com.zjwh.android_wh_physicalfitness.view.dialog.SportRingDialog;
import com.zjwh.android_wh_physicalfitness.view.progress.HorizontalProgressBarView;
import com.zjwh.android_wh_physicalfitness.view.progress.RingStatisticsView;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u000eH\u0002J\u0010\u00106\u001a\u0002072\u0006\u00108\u001a\u000207H\u0002J\u0010\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<H\u0002J\b\u0010=\u001a\u000204H\u0002J\b\u0010>\u001a\u000204H\u0002J\u0018\u0010?\u001a\u0002042\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020\u000eH\u0002J\b\u0010C\u001a\u000204H\u0002J\b\u0010D\u001a\u000204H\u0002J\b\u0010E\u001a\u000204H\u0002J\b\u0010F\u001a\u000204H\u0002J\b\u0010G\u001a\u000204H\u0014J\u0018\u0010H\u001a\u0002042\u000e\u0010I\u001a\n\u0012\u0004\u0012\u00020J\u0018\u00010(H\u0002J\b\u0010K\u001a\u000204H\u0014J\b\u0010L\u001a\u000204H\u0016J\b\u0010M\u001a\u000204H\u0016J\u0018\u0010N\u001a\u0002042\u0006\u0010O\u001a\u0002072\u0006\u0010P\u001a\u00020\u000eH\u0016J\b\u0010Q\u001a\u000204H\u0016J^\u0010R\u001a\u0002042\u0006\u0010S\u001a\u00020T2\u0006\u0010U\u001a\u00020\u00102\b\u0010V\u001a\u0004\u0018\u00010W2\u000e\u0010X\u001a\n\u0012\u0004\u0012\u00020Z\u0018\u00010Y2\u0006\u0010[\u001a\u00020\u000e2\u0006\u0010P\u001a\u00020\u000e2\b\u0010O\u001a\u0004\u0018\u0001072\u0006\u0010\\\u001a\u00020T2\b\u0010]\u001a\u0004\u0018\u00010^H\u0016J\b\u0010_\u001a\u000204H\u0016J\u001a\u0010`\u001a\u0002042\u0006\u0010a\u001a\u00020b2\b\u0010c\u001a\u0004\u0018\u00010dH\u0016J\u0012\u0010e\u001a\u0002042\b\u0010f\u001a\u0004\u0018\u00010gH\u0007J\u0016\u0010h\u001a\u0002042\f\u0010i\u001a\b\u0012\u0004\u0012\u00020:0(H\u0002J$\u0010j\u001a\u00020k2\b\u0010l\u001a\u0004\u0018\u0001072\b\u0010m\u001a\u0004\u0018\u0001072\b\u0010n\u001a\u0004\u0018\u00010oJ\b\u0010p\u001a\u000204H\u0002J\u0018\u0010q\u001a\u0002042\u0006\u0010B\u001a\u00020\u000e2\u0006\u0010r\u001a\u00020:H\u0002J\u0010\u0010s\u001a\u0002042\u0006\u0010@\u001a\u00020AH\u0002J\u0018\u0010t\u001a\u0002042\u000e\u0010I\u001a\n\u0012\u0004\u0012\u00020J\u0018\u00010(H\u0002R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\n\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\n\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R!\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\n\u001a\u0004\b*\u0010+R\u000e\u0010-\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010.\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u0010\n\u001a\u0004\b0\u00101¨\u0006u"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/home/fragment/HomeFragment;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseFragment;", "Lcom/zjwh/android_wh_physicalfitness/databinding/FragmentHomeBinding;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/model/RunPolicyIView;", "()V", "activityViewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/home/HomeViewModel;", "getActivityViewModel", "()Lcom/zjwh/android_wh_physicalfitness/mvi/home/HomeViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "calendarAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/CalendarDayAdapter;", "calendarStatus", "", "calendarTipShowState", "", "currentTabIndex", "exposureTracker", "Lcom/zjwh/android_wh_physicalfitness/utils/BannerExposureTracker;", "isRunSuccess", "mBannerAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/BannerImageAdapter;", "mBannerViewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/banner/BannerViewModel;", "getMBannerViewModel", "()Lcom/zjwh/android_wh_physicalfitness/mvi/banner/BannerViewModel;", "mBannerViewModel$delegate", "mPolicyModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/model/RunPolicyViewModel;", "getMPolicyModel", "()Lcom/zjwh/android_wh_physicalfitness/mvi/sport/model/RunPolicyViewModel;", "mPolicyModel$delegate", "notificationAdapter", "Lcom/zjwh/android_wh_physicalfitness/mvi/home/adapter/HomeNotificationAdapter;", "semesterTargetDialog", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/SemesterTargetDialog$Builder;", "sportProgressDialog", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/SportRingDialog$Builder;", "tabViews", "", "Landroid/widget/TextView;", "getTabViews", "()Ljava/util/List;", "tabViews$delegate", "tabWidth", "viewmodel", "Lcom/zjwh/android_wh_physicalfitness/mvi/home/viewmode/SportHomeViewModel;", "getViewmodel", "()Lcom/zjwh/android_wh_physicalfitness/mvi/home/viewmode/SportHomeViewModel;", "viewmodel$delegate", "changeTab", "", "tabIndex", "compatEmoji", "", "rawEmoji", "createBannerFromAd", "Lcom/zjwh/android_wh_physicalfitness/entity/BannerBean;", "promosEntity", "Lcom/zjwh/android_wh_physicalfitness/entity/PromosEntity;", "getPhotoPendant", "getSemesterInfo", "handleCalendarDayClick", "day", "Lcom/zjwh/android_wh_physicalfitness/model/CalendarDayModel;", "position", "initCalendar", "initListener", "initRecyclerView", "initSlidingIndicator", "initView", "loadCalendarData", "list", "Lcom/zjwh/android_wh_physicalfitness/entity/config/RunHistoryConfig;", "loadData", "onDestroyView", "onPause", "onPolicyFailed", "message", "operateType", "onPolicyFinish", "onPolicySuccess", "timestamp", "", "isBluetoothVerify", "geoFencesBean", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/GeoFenceBean;", "runAreaModels", "", "Lcom/zjwh/android_wh_physicalfitness/entity/RunAreaModels;", bm.bw, "freezeRunTime", "runFaceCheckConfigDTO", "Lcom/zjwh/android_wh_physicalfitness/entity/RunFaceCheckConfigDTO;", "onResume", "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "runPlanUpdate", "evt", "Lcom/zjwh/android_wh_physicalfitness/entity/eventbus/RunPlanUpdateEvt;", "setAdBanner", "banners", "showSubmitDialog", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/MyConfirmDialog;", "title", "msg", "onClickListener", "Landroid/view/View$OnClickListener;", "startRunPlanActivityWithExistingData", "trackBannerExposure", "data", "updateCalendarStatusInfo", "updateCalendarVisibility", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHomeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeFragment.kt\ncom/zjwh/android_wh_physicalfitness/mvi/home/fragment/HomeFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1042:1\n172#2,9:1043\n106#2,15:1052\n106#2,15:1067\n106#2,15:1082\n256#3,2:1097\n256#3,2:1099\n256#3,2:1101\n256#3,2:1103\n256#3,2:1105\n256#3,2:1107\n256#3,2:1109\n256#3,2:1111\n256#3,2:1113\n256#3,2:1115\n1#4:1117\n*S KotlinDebug\n*F\n+ 1 HomeFragment.kt\ncom/zjwh/android_wh_physicalfitness/mvi/home/fragment/HomeFragment\n*L\n95#1:1043,9\n96#1:1052,15\n97#1:1067,15\n98#1:1082,15\n423#1:1097,2\n428#1:1099,2\n797#1:1101,2\n798#1:1103,2\n801#1:1105,2\n802#1:1107,2\n809#1:1109,2\n813#1:1111,2\n819#1:1113,2\n848#1:1115,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class HomeFragment extends BaseFragment<FragmentHomeBinding> implements RunPolicyIView {

    /* renamed from: activityViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy activityViewModel;

    @NotNull
    private final CalendarDayAdapter calendarAdapter;
    private int calendarStatus;
    private boolean calendarTipShowState;
    private int currentTabIndex;

    @NotNull
    private final BannerExposureTracker exposureTracker;
    private boolean isRunSuccess;

    @NotNull
    private final BannerImageAdapter mBannerAdapter;

    /* renamed from: mBannerViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mBannerViewModel;

    /* renamed from: mPolicyModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mPolicyModel;

    @NotNull
    private final HomeNotificationAdapter notificationAdapter;

    @Nullable
    private SemesterTargetDialog.Builder semesterTargetDialog;

    @Nullable
    private SportRingDialog.Builder sportProgressDialog;

    /* renamed from: tabViews$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy tabViews;
    private int tabWidth;

    /* renamed from: viewmodel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewmodel;

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CalendarDayStatus.values().length];
            try {
                iArr[CalendarDayStatus.COMPLETED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CalendarDayStatus.INCOMPLETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CalendarDayStatus.PLANNED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CalendarDayStatus.NO_PLAN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public HomeFragment() {
        final Function0 function0 = null;
        this.activityViewModel = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(HomeViewModel.class), new Function0<ViewModelStore>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                return Fragment.this.requireActivity().getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function02 = Function0.this;
                return (function02 == null || (creationExtras = (CreationExtras) function02.invoke()) == null) ? this.requireActivity().getDefaultViewModelCreationExtras() : creationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelProvider.Factory invoke() {
                return Fragment.this.requireActivity().getDefaultViewModelProviderFactory();
            }
        });
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$special$$inlined$viewModels$default$1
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
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final Lazy lazy = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$special$$inlined$viewModels$default$2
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
        this.mPolicyModel = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(RunPolicyViewModel.class), new Function0<ViewModelStore>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$special$$inlined$viewModels$default$4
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$special$$inlined$viewModels$default$5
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
        final Function0<Fragment> function03 = new Function0<Fragment>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$special$$inlined$viewModels$default$6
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
        final Lazy lazy2 = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$special$$inlined$viewModels$default$7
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
        this.viewmodel = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(SportHomeViewModel.class), new Function0<ViewModelStore>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$special$$inlined$viewModels$default$8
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
        }, new Function0<CreationExtras>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$special$$inlined$viewModels$default$9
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
                Function0 function04 = Function0.this;
                if (function04 != null && (creationExtras = (CreationExtras) function04.invoke()) != null) {
                    return creationExtras;
                }
                m12viewModels$lambda1 = FragmentViewModelLazyKt.m12viewModels$lambda1(lazy2);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = m12viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) m12viewModels$lambda1 : null;
                return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$special$$inlined$viewModels$default$10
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
                m12viewModels$lambda1 = FragmentViewModelLazyKt.m12viewModels$lambda1(lazy2);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = m12viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) m12viewModels$lambda1 : null;
                return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? Fragment.this.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
        final Function0<Fragment> function04 = new Function0<Fragment>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$special$$inlined$viewModels$default$11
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
        final Lazy lazy3 = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$special$$inlined$viewModels$default$12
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
        this.mBannerViewModel = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(BannerViewModel.class), new Function0<ViewModelStore>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$special$$inlined$viewModels$default$13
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
        }, new Function0<CreationExtras>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$special$$inlined$viewModels$default$14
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
                Function0 function05 = Function0.this;
                if (function05 != null && (creationExtras = (CreationExtras) function05.invoke()) != null) {
                    return creationExtras;
                }
                m12viewModels$lambda1 = FragmentViewModelLazyKt.m12viewModels$lambda1(lazy3);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = m12viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) m12viewModels$lambda1 : null;
                return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$special$$inlined$viewModels$default$15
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
                m12viewModels$lambda1 = FragmentViewModelLazyKt.m12viewModels$lambda1(lazy3);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = m12viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) m12viewModels$lambda1 : null;
                return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? Fragment.this.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
        this.mBannerAdapter = new BannerImageAdapter(null, TrackingModelId.HOME, null, 5, null);
        this.notificationAdapter = new HomeNotificationAdapter();
        this.calendarAdapter = new CalendarDayAdapter();
        this.exposureTracker = new BannerExposureTracker();
        this.tabViews = LazyKt.lazy(new Function0<List<? extends TextView>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$tabViews$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final List<? extends TextView> invoke() {
                FragmentHomeBinding binding;
                FragmentHomeBinding binding2;
                binding = HomeFragment.this.getBinding();
                TextView textView = binding.tvToWeek;
                binding2 = HomeFragment.this.getBinding();
                return CollectionsKt.listOf((Object[]) new TextView[]{textView, binding2.tvToMonth});
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void changeTab(int tabIndex) {
        if (this.currentTabIndex == tabIndex) {
            return;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(getBinding().vSlidingIndicator, "translationX", this.tabWidth * tabIndex);
        ofFloat.setDuration(300L);
        ofFloat.start();
        this.currentTabIndex = tabIndex;
        showLoadingRes(R.string.p2refresh_doing_end_refresh);
        getViewmodel().getRunDataIndex(tabIndex + 1);
    }

    private final String compatEmoji(String rawEmoji) {
        return Build.VERSION.SDK_INT > 29 ? rawEmoji : Intrinsics.areEqual(rawEmoji, "🥳") ? "🎉" : Intrinsics.areEqual(rawEmoji, "🫨") ? "😕" : rawEmoji;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BannerBean createBannerFromAd(PromosEntity promosEntity) {
        BannerBean bannerBean = new BannerBean();
        bannerBean.setId(Integer.parseInt(promosEntity.getActId()));
        bannerBean.setActId(promosEntity.getActId());
        bannerBean.setImgUrl(promosEntity.getAdUrl());
        bannerBean.setType(8);
        MessageBodyBean messageBodyBean = new MessageBodyBean();
        messageBodyBean.setType(16);
        messageBodyBean.setUrl(promosEntity.getGoUrl());
        bannerBean.setBody(messageBodyBean);
        bannerBean.setPromosEntity(promosEntity);
        return bannerBean;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HomeViewModel getActivityViewModel() {
        return (HomeViewModel) this.activityViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BannerViewModel getMBannerViewModel() {
        return (BannerViewModel) this.mBannerViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RunPolicyViewModel getMPolicyModel() {
        return (RunPolicyViewModel) this.mPolicyModel.getValue();
    }

    private final void getPhotoPendant() {
        UserInfo userInfo = UserManager.getInstance().getUserInfo();
        getBinding().homeSportRing.setAvatarUrl(userInfo.getIcon(), userInfo.getSex() == Constant.getFemale() ? R.drawable.avatar_male_2 : R.drawable.avatar_male_3);
        getActivityViewModel().getPhotoPendant(new Function1<SelectedComponentsBean, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$getPhotoPendant$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SelectedComponentsBean selectedComponentsBean) {
                invoke2(selectedComponentsBean);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable SelectedComponentsBean selectedComponentsBean) {
                FragmentHomeBinding binding;
                binding = HomeFragment.this.getBinding();
                binding.homeSportRing.setAvatarFrameUrl(selectedComponentsBean != null ? selectedComponentsBean.getContent() : null);
            }
        }, new Function1<String, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$getPhotoPendant$2
            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable String str) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }
        });
    }

    private final void getSemesterInfo() {
        getActivityViewModel().getSemesterInfo(new Function1<SemesterInfoModelV2, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$getSemesterInfo$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SemesterInfoModelV2 semesterInfoModelV2) {
                invoke2(semesterInfoModelV2);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable SemesterInfoModelV2 semesterInfoModelV2) {
                FragmentHomeBinding binding;
                FragmentHomeBinding binding2;
                SportRingDialog.Builder builder;
                SemesterTargetDialog.Builder builder2;
                SemesterTargetDialog.Builder builder3;
                FragmentHomeBinding binding3;
                if (semesterInfoModelV2 == null || semesterInfoModelV2.getGoalMethod() != 2 || semesterInfoModelV2.getSemesterGoal() <= 0) {
                    return;
                }
                binding = HomeFragment.this.getBinding();
                binding.homeSportRing.setBackgroundStyle(ContextCompat.getColor(HomeFragment.this.requireContext(), R.color.color_module_2_alpha));
                float semesterValid = semesterInfoModelV2.getSemesterValid();
                binding2 = HomeFragment.this.getBinding();
                binding2.homeSportRing.addSegmentProgressData(semesterValid, semesterInfoModelV2.getSemesterGoal(), ContextCompat.getColor(HomeFragment.this.requireContext(), R.color.color_module_2), "IndoorExercise");
                float max = semesterValid / Math.max(1, semesterInfoModelV2.getSemesterGoal());
                builder = HomeFragment.this.sportProgressDialog;
                if (builder != null) {
                    builder.setIndoorExerciseProgress(max);
                }
                builder2 = HomeFragment.this.semesterTargetDialog;
                if (builder2 == null) {
                    HomeFragment homeFragment = HomeFragment.this;
                    Context requireContext = homeFragment.requireContext();
                    Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                    homeFragment.semesterTargetDialog = new SemesterTargetDialog.Builder(requireContext);
                    binding3 = HomeFragment.this.getBinding();
                    binding3.homeSportTitle.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_right_arrow, 0);
                }
                builder3 = HomeFragment.this.semesterTargetDialog;
                if (builder3 != null) {
                    builder3.setIndoorExerciseProgress(Integer.valueOf((int) semesterValid), Integer.valueOf(semesterInfoModelV2.getSemesterGoal()), "次");
                }
            }
        });
    }

    private final List<TextView> getTabViews() {
        return (List) this.tabViews.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SportHomeViewModel getViewmodel() {
        return (SportHomeViewModel) this.viewmodel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleCalendarDayClick(CalendarDayModel day, int position) {
        this.calendarAdapter.setSelectedPosition(position);
        updateCalendarStatusInfo(day);
    }

    private final void initCalendar() {
        getBinding().homeCalendarRecycler.setAdapter(this.calendarAdapter);
        this.calendarAdapter.setOnItemClickListener(new Function2<CalendarDayModel, Integer, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$initCalendar$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(CalendarDayModel calendarDayModel, Integer num) {
                invoke(calendarDayModel, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull CalendarDayModel day, int i) {
                Intrinsics.checkNotNullParameter(day, "day");
                HomeFragment.this.handleCalendarDayClick(day, i);
            }
        });
        TextViewDrawable tvAllCalender = getBinding().tvAllCalender;
        Intrinsics.checkNotNullExpressionValue(tvAllCalender, "tvAllCalender");
        AppExtendKt.setOnClickListen$default(tvAllCalender, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$initCalendar$2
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
                EventTrackingManager.statistics$default(EventTrackingManager.INSTANCE, 10001, HomeTab.HOME_WEEK_ALL_CLICK.getModelType(), null, 4, null);
                RunPlanDetailActivity.Companion companion = RunPlanDetailActivity.INSTANCE;
                FragmentActivity requireActivity = HomeFragment.this.requireActivity();
                Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
                companion.start(requireActivity);
            }
        }, 1, null);
        RingStatisticsView homeSportRing = getBinding().homeSportRing;
        Intrinsics.checkNotNullExpressionValue(homeSportRing, "homeSportRing");
        AppExtendKt.setOnClickListen$default(homeSportRing, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$initCalendar$3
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
                SportRingDialog.Builder builder;
                builder = HomeFragment.this.sportProgressDialog;
                if (builder != null) {
                    builder.show();
                }
            }
        }, 1, null);
    }

    private final void initListener() {
        getViewmodel().getMRunHistoryConfig().observe(getViewLifecycleOwner(), new HomeFragment$sam$androidx_lifecycle_Observer$0(new Function1<List<? extends RunHistoryConfig>, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$initListener$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends RunHistoryConfig> list) {
                invoke2((List<RunHistoryConfig>) list);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable List<RunHistoryConfig> list) {
                HomeFragment.this.updateCalendarVisibility(list);
            }
        }));
        getViewmodel().getMHomeDataIndex().observe(getViewLifecycleOwner(), new HomeFragment$sam$androidx_lifecycle_Observer$0(new Function1<HomeDataIndexBean, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$initListener$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HomeDataIndexBean homeDataIndexBean) {
                invoke2(homeDataIndexBean);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable HomeDataIndexBean homeDataIndexBean) {
                FragmentHomeBinding binding;
                String str;
                Double weekCalorie;
                HomeFragment.this.dismissLoadingDialog();
                if (homeDataIndexBean != null) {
                    float weight = UserManager.getInstance().getUserInfo().getWeight();
                    if (weight > 0.0f) {
                        homeDataIndexBean.setWeekCalorie(Double.valueOf(RunPlanCalculator.INSTANCE.calculateCaloriesDouble(homeDataIndexBean.getWeekRunLength() / 1000.0f, weight)));
                    }
                }
                binding = HomeFragment.this.getBinding();
                binding.homeSportCumulativeMileage.setText(Utils.convertKmDouble2(homeDataIndexBean != null ? homeDataIndexBean.getRunCountLength() : 0));
                binding.homeSportWeekValue.setText(Utils.convertKmDouble2(homeDataIndexBean != null ? homeDataIndexBean.getWeekRunLength() : 0));
                TextView textView = binding.homeSportCalorieValue;
                if (homeDataIndexBean == null || (weekCalorie = homeDataIndexBean.getWeekCalorie()) == null || (str = Utils.convertDouble2(weekCalorie.doubleValue())) == null) {
                    str = "0.00";
                }
                textView.setText(str);
                binding.tvRecorder1.setText(Utils.convertKmDouble2(homeDataIndexBean != null ? homeDataIndexBean.getLongestDistance() : 0));
                binding.tvRecorder2.setText(String.valueOf((homeDataIndexBean != null ? homeDataIndexBean.getLongestTime() : 0) / 60));
                binding.tvRecorder3.setText(Utils.formatSpeed(homeDataIndexBean != null ? homeDataIndexBean.getBestSpeed() : 0.0d));
            }
        }));
        getViewmodel().getSportSelect().observe(getViewLifecycleOwner(), new HomeFragment$sam$androidx_lifecycle_Observer$0(new Function1<HomeAiStatus, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$initListener$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HomeAiStatus homeAiStatus) {
                invoke2(homeAiStatus);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(HomeAiStatus homeAiStatus) {
                SemesterTargetDialog.Builder builder;
                SemesterTargetDialog.Builder builder2;
                FragmentHomeBinding binding;
                builder = HomeFragment.this.semesterTargetDialog;
                if (builder == null) {
                    HomeFragment homeFragment = HomeFragment.this;
                    Context requireContext = homeFragment.requireContext();
                    Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                    homeFragment.semesterTargetDialog = new SemesterTargetDialog.Builder(requireContext);
                    binding = HomeFragment.this.getBinding();
                    binding.homeSportTitle.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_right_arrow, 0);
                }
                builder2 = HomeFragment.this.semesterTargetDialog;
                if (builder2 != null) {
                    builder2.setAISportTaskName(homeAiStatus.getName());
                }
            }
        }));
        getViewmodel().getMHomeRemind().observe(getViewLifecycleOwner(), new HomeFragment$sam$androidx_lifecycle_Observer$0(new Function1<HomeRemind, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$initListener$4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HomeRemind homeRemind) {
                invoke2(homeRemind);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(HomeRemind homeRemind) {
                HomeNotificationAdapter homeNotificationAdapter;
                if (homeRemind == null || homeRemind.getClassChooseRemind() == null) {
                    return;
                }
                homeNotificationAdapter = HomeFragment.this.notificationAdapter;
                NotificationType notificationType = NotificationType.COURSE_SELECTION;
                String content = homeRemind.getClassChooseRemind().getContent();
                if (content == null) {
                    content = "";
                }
                homeNotificationAdapter.addData((HomeNotificationAdapter) new HomeNotification("1", notificationType, "选课提醒", content, 0L, false, null, "course_selection", 112, null));
            }
        }));
        getViewmodel().getShowSportHomeNotice().observe(getViewLifecycleOwner(), new HomeFragment$sam$androidx_lifecycle_Observer$0(new Function1<List<? extends SportHomeNoticeBean>, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$initListener$5
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends SportHomeNoticeBean> list) {
                invoke2((List<SportHomeNoticeBean>) list);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<SportHomeNoticeBean> list) {
                HomeNotificationAdapter homeNotificationAdapter;
                String str;
                String str2;
                Intrinsics.checkNotNull(list);
                HomeFragment homeFragment = HomeFragment.this;
                for (SportHomeNoticeBean sportHomeNoticeBean : list) {
                    homeNotificationAdapter = homeFragment.notificationAdapter;
                    String valueOf = String.valueOf(sportHomeNoticeBean.getPhysicalId());
                    NotificationType notificationType = sportHomeNoticeBean.getType() == 3 ? NotificationType.WEEKLY_REPORT_NOTICE : NotificationType.PHYSICAL_TEST;
                    int type = sportHomeNoticeBean.getType();
                    String str3 = type != 1 ? type != 2 ? type != 3 ? "体测提醒" : "运动周报通知" : "体测预约" : "体测结果";
                    String valueOf2 = String.valueOf(sportHomeNoticeBean.getContent());
                    if (sportHomeNoticeBean.getType() != 1) {
                        if (sportHomeNoticeBean.getType() != 2) {
                            str = sportHomeNoticeBean.getType() == 3 ? "weekly_report_notice" : "physical_test_yy";
                        }
                        str2 = str;
                        homeNotificationAdapter.addData((HomeNotificationAdapter) new HomeNotification(valueOf, notificationType, str3, valueOf2, 0L, false, null, str2, 112, null));
                    }
                    str2 = "physical_test_notice";
                    homeNotificationAdapter.addData((HomeNotificationAdapter) new HomeNotification(valueOf, notificationType, str3, valueOf2, 0L, false, null, str2, 112, null));
                }
            }
        }));
        TextViewDrawable homeSportTitle = getBinding().homeSportTitle;
        Intrinsics.checkNotNullExpressionValue(homeSportTitle, "homeSportTitle");
        AppExtendKt.setOnClickListen$default(homeSportTitle, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$initListener$6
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
                SemesterTargetDialog.Builder builder;
                builder = HomeFragment.this.semesterTargetDialog;
                if (builder != null) {
                    builder.show();
                }
            }
        }, 1, null);
        View homeSportRule = getBinding().homeSportRule;
        Intrinsics.checkNotNullExpressionValue(homeSportRule, "homeSportRule");
        AppExtendKt.setOnClickListen$default(homeSportRule, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$initListener$7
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
                RunPolicyViewModel mPolicyModel;
                if (CacheDataUtils.getSemesterInfo() == null) {
                    HomeFragment.this.showSubmitDialog("提示", "学校未开设学期", null).show();
                } else {
                    mPolicyModel = HomeFragment.this.getMPolicyModel();
                    RunPolicyViewModel.getPolicy$default(mPolicyModel, 1, 1, false, 4, null);
                }
            }
        }, 1, null);
        TextView homeSportCalorieValue = getBinding().homeSportCalorieValue;
        Intrinsics.checkNotNullExpressionValue(homeSportCalorieValue, "homeSportCalorieValue");
        AppExtendKt.setOnClickListen$default(homeSportCalorieValue, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$initListener$8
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
                FragmentHomeBinding binding;
                binding = HomeFragment.this.getBinding();
                if (Intrinsics.areEqual(binding.homeSportCalorieValue.getText().toString(), "--")) {
                    HomeFragment.this.showToast("请先生成跑步日历");
                }
            }
        }, 1, null);
        TextView homeStartCalender = getBinding().homeStartCalender;
        Intrinsics.checkNotNullExpressionValue(homeStartCalender, "homeStartCalender");
        AppExtendKt.setOnClickListen$default(homeStartCalender, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$initListener$9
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
                EventTrackingManager.statistics$default(EventTrackingManager.INSTANCE, 10001, HomeTab.HOME_WEEK_GENERATED.getModelType(), null, 4, null);
                HomeFragment.this.startActivity(new Intent(HomeFragment.this.requireContext(), (Class<?>) RunPlanActivity.class));
            }
        }, 1, null);
        TextView tvToWeek = getBinding().tvToWeek;
        Intrinsics.checkNotNullExpressionValue(tvToWeek, "tvToWeek");
        AppExtendKt.setOnClickListen$default(tvToWeek, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$initListener$10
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
                HomeFragment.this.changeTab(0);
            }
        }, 1, null);
        TextView tvToMonth = getBinding().tvToMonth;
        Intrinsics.checkNotNullExpressionValue(tvToMonth, "tvToMonth");
        AppExtendKt.setOnClickListen$default(tvToMonth, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$initListener$11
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
                HomeFragment.this.changeTab(1);
            }
        }, 1, null);
        TextView homeUpdateCalender = getBinding().homeUpdateCalender;
        Intrinsics.checkNotNullExpressionValue(homeUpdateCalender, "homeUpdateCalender");
        AppExtendKt.setOnClickListen$default(homeUpdateCalender, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$initListener$12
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
                EventTrackingManager.statistics$default(EventTrackingManager.INSTANCE, 10001, HomeTab.HOME_WEEK_UPDATE_CLICK.getModelType(), null, 4, null);
                HomeFragment.this.startRunPlanActivityWithExistingData();
            }
        }, 1, null);
        getBinding().homeSmart.setEnableLoadMore(false);
        getBinding().homeSmart.setOnRefreshListener(new OnRefreshListener() { // from class: tt
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                HomeFragment.initListener$lambda$2(HomeFragment.this, refreshLayout);
            }
        });
        getBinding().homeBanner.addOnPageChangeListener(new OnPageChangeListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$initListener$14
            @Override // com.youth.banner.listener.OnPageChangeListener
            public void onPageScrollStateChanged(int state) {
            }

            @Override // com.youth.banner.listener.OnPageChangeListener
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            @Override // com.youth.banner.listener.OnPageChangeListener
            public void onPageSelected(int position) {
                BannerImageAdapter bannerImageAdapter;
                BannerImageAdapter bannerImageAdapter2;
                bannerImageAdapter = HomeFragment.this.mBannerAdapter;
                int realPosition = bannerImageAdapter.getRealPosition(position);
                HomeFragment homeFragment = HomeFragment.this;
                bannerImageAdapter2 = homeFragment.mBannerAdapter;
                BannerBean data = bannerImageAdapter2.getData(realPosition);
                Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
                homeFragment.trackBannerExposure(realPosition, data);
            }
        });
        ConstraintLayout calendarStatusLayout = getBinding().calendarStatusLayout;
        Intrinsics.checkNotNullExpressionValue(calendarStatusLayout, "calendarStatusLayout");
        AppExtendKt.setOnClickListen$default(calendarStatusLayout, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$initListener$15
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x0055  */
            /* JADX WARN: Removed duplicated region for block: B:16:0x0077  */
            /* JADX WARN: Removed duplicated region for block: B:19:0x007d  */
            /* JADX WARN: Removed duplicated region for block: B:21:0x0079  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void invoke2() {
                /*
                    r8 = this;
                    com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment r0 = com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment.this
                    com.zjwh.android_wh_physicalfitness.adapter.CalendarDayAdapter r0 = com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment.access$getCalendarAdapter$p(r0)
                    com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment r1 = com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment.this
                    com.zjwh.android_wh_physicalfitness.adapter.CalendarDayAdapter r1 = com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment.access$getCalendarAdapter$p(r1)
                    int r1 = r1.getSelectedPosition()
                    java.lang.Object r0 = r0.getItem(r1)
                    com.zjwh.android_wh_physicalfitness.model.CalendarDayModel r0 = (com.zjwh.android_wh_physicalfitness.model.CalendarDayModel) r0
                    com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment r1 = com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment.this
                    boolean r2 = com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment.access$getCalendarTipShowState$p(r1)
                    r3 = 1
                    r2 = r2 ^ r3
                    com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment.access$setCalendarTipShowState$p(r1, r2)
                    com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment r1 = com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment.this
                    int r1 = com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment.access$getCalendarStatus$p(r1)
                    java.lang.String r2 = "layoutStateTip"
                    r4 = 8
                    java.lang.String r5 = "calendarTipLayout"
                    if (r1 == 0) goto Lb7
                    r6 = 0
                    if (r1 == r3) goto L82
                    r7 = 2
                    if (r1 == r7) goto L37
                    goto Lc5
                L37:
                    com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment r1 = com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment.this
                    com.zjwh.android_wh_physicalfitness.databinding.FragmentHomeBinding r1 = com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment.access$getBinding(r1)
                    androidx.constraintlayout.widget.ConstraintLayout r1 = r1.calendarTipLayout
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
                    boolean r0 = r0.isToday()
                    if (r0 == 0) goto L52
                    com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment r0 = com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment.this
                    boolean r0 = com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment.access$getCalendarTipShowState$p(r0)
                    if (r0 == 0) goto L52
                    r0 = r3
                    goto L53
                L52:
                    r0 = r6
                L53:
                    if (r0 == 0) goto L57
                    r0 = r6
                    goto L58
                L57:
                    r0 = r4
                L58:
                    r1.setVisibility(r0)
                    com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment r0 = com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment.this
                    com.zjwh.android_wh_physicalfitness.databinding.FragmentHomeBinding r0 = com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment.access$getBinding(r0)
                    android.view.View r0 = r0.layoutStateTip
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
                    com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment r1 = com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment.this
                    com.zjwh.android_wh_physicalfitness.databinding.FragmentHomeBinding r1 = com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment.access$getBinding(r1)
                    androidx.constraintlayout.widget.ConstraintLayout r1 = r1.calendarTipLayout
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
                    int r1 = r1.getVisibility()
                    if (r1 != 0) goto L79
                    r1 = r3
                    goto L7a
                L79:
                    r1 = r6
                L7a:
                    r1 = r1 ^ r3
                    if (r1 == 0) goto L7e
                    r4 = r6
                L7e:
                    r0.setVisibility(r4)
                    goto Lc5
                L82:
                    com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment r0 = com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment.this
                    com.zjwh.android_wh_physicalfitness.databinding.FragmentHomeBinding r0 = com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment.access$getBinding(r0)
                    androidx.constraintlayout.widget.ConstraintLayout r0 = r0.calendarTipLayout
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
                    r0.setVisibility(r4)
                    com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment r0 = com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment.this
                    com.zjwh.android_wh_physicalfitness.databinding.FragmentHomeBinding r0 = com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment.access$getBinding(r0)
                    android.view.View r0 = r0.layoutStateTip
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
                    com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment r1 = com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment.this
                    com.zjwh.android_wh_physicalfitness.databinding.FragmentHomeBinding r1 = com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment.access$getBinding(r1)
                    androidx.constraintlayout.widget.ConstraintLayout r1 = r1.calendarTipLayout
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
                    int r1 = r1.getVisibility()
                    if (r1 != 0) goto Lae
                    r1 = r3
                    goto Laf
                Lae:
                    r1 = r6
                Laf:
                    r1 = r1 ^ r3
                    if (r1 == 0) goto Lb3
                    r4 = r6
                Lb3:
                    r0.setVisibility(r4)
                    goto Lc5
                Lb7:
                    com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment r0 = com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment.this
                    com.zjwh.android_wh_physicalfitness.databinding.FragmentHomeBinding r0 = com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment.access$getBinding(r0)
                    android.view.View r0 = r0.layoutStateTip
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
                    r0.setVisibility(r4)
                Lc5:
                    com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment r0 = com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment.this
                    com.zjwh.android_wh_physicalfitness.databinding.FragmentHomeBinding r0 = com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment.access$getBinding(r0)
                    android.widget.ImageView r0 = r0.calendarStatusArrow
                    com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment r1 = com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment.this
                    com.zjwh.android_wh_physicalfitness.databinding.FragmentHomeBinding r1 = com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment.access$getBinding(r1)
                    androidx.constraintlayout.widget.ConstraintLayout r1 = r1.calendarTipLayout
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
                    int r1 = r1.getVisibility()
                    if (r1 != 0) goto Le1
                    int r1 = com.zjwh.android_wh_physicalfitness.R.drawable.arrows_bottom_ic
                    goto Le3
                Le1:
                    int r1 = com.zjwh.android_wh_physicalfitness.R.drawable.arrows_top_ic
                Le3:
                    r0.setImageResource(r1)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$initListener$15.invoke2():void");
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$2(HomeFragment this$0, RefreshLayout it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.notificationAdapter.getData().clear();
        this$0.getActivityViewModel().requestHomePageData(new Function1<HomePageInfo, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$initListener$13$1
            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HomePageInfo it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HomePageInfo homePageInfo) {
                invoke2(homePageInfo);
                return Unit.INSTANCE;
            }
        });
        this$0.getViewmodel().requestSportHomeNotice();
        this$0.getViewmodel().getAISportSelect();
        this$0.getViewmodel().getHomeRemind();
        this$0.getViewmodel().getRunDataIndex(1);
        SportHomeViewModel.getRunHistoryConfig$default(this$0.getViewmodel(), null, null, null, 7, null);
        this$0.getSemesterInfo();
        this$0.getPhotoPendant();
        this$0.getBinding().homeSmart.finishRefresh(5000);
    }

    private final void initRecyclerView() {
        getBinding().homeNoticeRecycler.setAdapter(this.notificationAdapter);
        this.notificationAdapter.setOnItemClickListener(new Function1<HomeNotification, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$initRecyclerView$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HomeNotification homeNotification) {
                invoke2(homeNotification);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
            	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
            	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
             */
            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HomeNotification notification) {
                SportHomeViewModel viewmodel;
                HomeNotificationAdapter homeNotificationAdapter;
                Intrinsics.checkNotNullParameter(notification, "notification");
                String actionType = notification.getActionType();
                if (actionType != null) {
                    switch (actionType.hashCode()) {
                        case -2092756311:
                            if (actionType.equals("ai_reminder")) {
                                Context requireContext = HomeFragment.this.requireContext();
                                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                                requireContext.startActivity(new Intent(requireContext, (Class<?>) AiTaskListActivity.class));
                                break;
                            }
                            break;
                        case 194374877:
                            actionType.equals("sport_reminder");
                            break;
                        case 373499496:
                            if (actionType.equals("course_selection")) {
                                MyCourseActivity.Companion companion = MyCourseActivity.INSTANCE;
                                FragmentActivity requireActivity = HomeFragment.this.requireActivity();
                                Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
                                companion.start(requireActivity);
                                break;
                            }
                            break;
                        case 678153861:
                            if (actionType.equals("physical_test_yy")) {
                                viewmodel = HomeFragment.this.getViewmodel();
                                viewmodel.requestSportHomeNoticeClick(1);
                                TiCeYuYueActivity.Companion companion2 = TiCeYuYueActivity.INSTANCE;
                                FragmentActivity requireActivity2 = HomeFragment.this.requireActivity();
                                Intrinsics.checkNotNullExpressionValue(requireActivity2, "requireActivity(...)");
                                companion2.start(requireActivity2);
                                break;
                            }
                            break;
                        case 1175133117:
                            if (actionType.equals("physical_test_notice")) {
                                WebViewActivity.Companion companion3 = WebViewActivity.INSTANCE;
                                FragmentActivity requireActivity3 = HomeFragment.this.requireActivity();
                                Intrinsics.checkNotNullExpressionValue(requireActivity3, "requireActivity(...)");
                                companion3.start(requireActivity3, HomeFragment.this.getString(R.string.my_score_detail) + "?physicalId=" + notification.getId());
                                homeNotificationAdapter = HomeFragment.this.notificationAdapter;
                                homeNotificationAdapter.remove((HomeNotificationAdapter) notification);
                                break;
                            }
                            break;
                        case 1406966021:
                            if (actionType.equals("weekly_report_notice")) {
                                EventTrackingManager.statistics$default(EventTrackingManager.INSTANCE, 10001, HomeTab.HOME_WEEK_CLICK.getModelType(), null, 4, null);
                                DiscoveryApiManager discoveryApiManager = DiscoveryApiManager.INSTANCE;
                                final HomeFragment homeFragment = HomeFragment.this;
                                FlowKt.launchIn(discoveryApiManager.getRunWeeklyReport(new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$initRecyclerView$1.1
                                    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                                    public void onError(int code, @Nullable String message, @Nullable String data) {
                                    }

                                    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                                    public void onFinished() {
                                        HttpCallback.DefaultImpls.onFinished(this);
                                    }

                                    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                                    public void onSuccess(@Nullable String result) {
                                        if (result != null) {
                                            HomeFragment homeFragment2 = HomeFragment.this;
                                            WebViewActivity.Companion companion4 = WebViewActivity.INSTANCE;
                                            FragmentActivity requireActivity4 = homeFragment2.requireActivity();
                                            Intrinsics.checkNotNullExpressionValue(requireActivity4, "requireActivity(...)");
                                            companion4.start((Activity) requireActivity4, homeFragment2.getString(R.string.weekly_report) + "?fromApp=true&sign=" + result, false);
                                        }
                                    }
                                }), LifecycleOwnerKt.getLifecycleScope(HomeFragment.this));
                                break;
                            }
                            break;
                    }
                }
            }
        });
        this.notificationAdapter.setOnItemCloseClickListener(new Function1<HomeNotification, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$initRecyclerView$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HomeNotification homeNotification) {
                invoke2(homeNotification);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HomeNotification notification) {
                SportHomeViewModel viewmodel;
                HomeNotificationAdapter homeNotificationAdapter;
                Intrinsics.checkNotNullParameter(notification, "notification");
                if (Intrinsics.areEqual(notification.getActionType(), "weekly_report_notice")) {
                    viewmodel = HomeFragment.this.getViewmodel();
                    viewmodel.requestSportHomeNoticeClick(3);
                    homeNotificationAdapter = HomeFragment.this.notificationAdapter;
                    homeNotificationAdapter.remove((HomeNotificationAdapter) notification);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initSlidingIndicator() {
        this.tabWidth = getBinding().llTabs.getWidth() / getTabViews().size();
        ViewGroup.LayoutParams layoutParams = getBinding().vSlidingIndicator.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.width = this.tabWidth;
        layoutParams2.leftMargin = 0;
        getBinding().vSlidingIndicator.setLayoutParams(layoutParams2);
    }

    private final void loadCalendarData(final List<RunHistoryConfig> list) {
        SportHomeViewModel.getCurrentWeekCalendar$default(getViewmodel(), 0, new Function1<RunCalendarModel, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$loadCalendarData$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(RunCalendarModel runCalendarModel) {
                invoke2(runCalendarModel);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull RunCalendarModel calendarModel) {
                FragmentHomeBinding binding;
                boolean z;
                CalendarDayAdapter calendarDayAdapter;
                CalendarDayAdapter calendarDayAdapter2;
                CalendarDayAdapter calendarDayAdapter3;
                CalendarDayAdapter calendarDayAdapter4;
                FragmentHomeBinding binding2;
                Intrinsics.checkNotNullParameter(calendarModel, "calendarModel");
                binding = HomeFragment.this.getBinding();
                ConstraintLayout constraintLayout = binding.layoutRunPlan;
                z = HomeFragment.this.isRunSuccess;
                int i = 0;
                constraintLayout.setVisibility((z && calendarModel.getRunCalendarConfigModels().isEmpty()) ? 8 : 0);
                if (calendarModel.getRunCalendarConfigModels().isEmpty()) {
                    binding2 = HomeFragment.this.getBinding();
                    Group groupNoCalender = binding2.groupNoCalender;
                    Intrinsics.checkNotNullExpressionValue(groupNoCalender, "groupNoCalender");
                    groupNoCalender.setVisibility(0);
                    Group groupCalender = binding2.groupCalender;
                    Intrinsics.checkNotNullExpressionValue(groupCalender, "groupCalender");
                    groupCalender.setVisibility(8);
                    ConstraintLayout calendarTipLayout = binding2.calendarTipLayout;
                    Intrinsics.checkNotNullExpressionValue(calendarTipLayout, "calendarTipLayout");
                    calendarTipLayout.setVisibility(8);
                    binding2.homeSportCalorieValue.setText("--");
                    return;
                }
                HomeFragment.this.calendarStatus = CalendarUtils.INSTANCE.getCalendarStatus(calendarModel.getRunCalendarConfigModels(), list);
                List<RunHistoryConfig> list2 = list;
                RunHistoryConfig runHistoryConfig = null;
                if (list2 != null) {
                    Iterator<T> it = list2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (((RunHistoryConfig) next).getEnabled() == 1) {
                            runHistoryConfig = next;
                            break;
                        }
                    }
                    runHistoryConfig = runHistoryConfig;
                }
                List<CalendarDayModel> updateCalendarStatus = CalendarUtils.INSTANCE.updateCalendarStatus(calendarModel.getRunCalendarConfigModels(), calendarModel.getRunRecordResModels(), runHistoryConfig, true);
                calendarDayAdapter = HomeFragment.this.calendarAdapter;
                calendarDayAdapter.setList(updateCalendarStatus);
                calendarDayAdapter2 = HomeFragment.this.calendarAdapter;
                int selectedPosition = calendarDayAdapter2.getSelectedPosition();
                if (selectedPosition != -1 && selectedPosition < updateCalendarStatus.size()) {
                    calendarDayAdapter4 = HomeFragment.this.calendarAdapter;
                    calendarDayAdapter4.setSelectedPosition(selectedPosition);
                    HomeFragment.this.updateCalendarStatusInfo(updateCalendarStatus.get(selectedPosition));
                    return;
                }
                Iterator<CalendarDayModel> it2 = updateCalendarStatus.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        i = -1;
                        break;
                    } else if (it2.next().isToday()) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i != -1) {
                    calendarDayAdapter3 = HomeFragment.this.calendarAdapter;
                    calendarDayAdapter3.setSelectedPosition(i);
                    HomeFragment.this.updateCalendarStatusInfo(updateCalendarStatus.get(i));
                }
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAdBanner(List<? extends BannerBean> banners) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new HomeFragment$setAdBanner$1(this, banners, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startRunPlanActivityWithExistingData() {
        startActivity(new Intent(requireContext(), (Class<?>) RunPlanActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackBannerExposure(int position, BannerBean data) {
        PromosEntity promosEntity;
        if (this.exposureTracker.shouldTrackExposure("home", String.valueOf(data.getId()))) {
            if (data.getBody().getType() == 16 && (promosEntity = data.getPromosEntity()) != null) {
                TYRZDataAgent.onEvent("banner", promosEntity.toMapExpose(), new TYRZDataAgent.OnCallback() { // from class: st
                    @Override // com.cmic.data.sdk.log.TYRZDataAgent.OnCallback
                    public final void onEventComplete(JSONObject jSONObject) {
                        HomeFragment.trackBannerExposure$lambda$7$lambda$5(jSONObject);
                    }
                });
                try {
                    Context requireContext = requireContext();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("advert_id", promosEntity.getActId());
                    jSONObject.put("advert_type", UMengHelper.UMengValue.EXPOSURE);
                    jSONObject.put("advert_place", "Progress_page");
                    Unit unit = Unit.INSTANCE;
                    UMengHelper.uMengEvent(requireContext, UMengHelper.UMengEventId.ADVERT, jSONObject);
                } catch (JSONException unused) {
                }
            }
            this.exposureTracker.markExposed("home", String.valueOf(data.getId()));
            EventTrackingManager.statistics$default(EventTrackingManager.INSTANCE, TrackingModelId.HOME, HomeTab.HOME_BANNER_EXPOSURE.getModelType() + data.getId(), null, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void trackBannerExposure$lambda$7$lambda$5(JSONObject jSONObject) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateCalendarStatusInfo(CalendarDayModel day) {
        TextView calendarStatusIcon = getBinding().calendarStatusIcon;
        Intrinsics.checkNotNullExpressionValue(calendarStatusIcon, "calendarStatusIcon");
        TextView calendarStatusTitle = getBinding().calendarStatusTitle;
        Intrinsics.checkNotNullExpressionValue(calendarStatusTitle, "calendarStatusTitle");
        TextView calendarStatusCalories = getBinding().calendarStatusCalories;
        Intrinsics.checkNotNullExpressionValue(calendarStatusCalories, "calendarStatusCalories");
        HorizontalProgressBarView calendarProgressLayout = getBinding().calendarProgressLayout;
        Intrinsics.checkNotNullExpressionValue(calendarProgressLayout, "calendarProgressLayout");
        TextView calendarExtraInfo = getBinding().calendarExtraInfo;
        Intrinsics.checkNotNullExpressionValue(calendarExtraInfo, "calendarExtraInfo");
        FragmentHomeBinding binding = getBinding();
        Group groupNoCalender = binding.groupNoCalender;
        Intrinsics.checkNotNullExpressionValue(groupNoCalender, "groupNoCalender");
        groupNoCalender.setVisibility(8);
        Group groupCalender = binding.groupCalender;
        Intrinsics.checkNotNullExpressionValue(groupCalender, "groupCalender");
        groupCalender.setVisibility(0);
        int i = this.calendarStatus;
        if (i == 0) {
            ConstraintLayout calendarTipLayout = binding.calendarTipLayout;
            Intrinsics.checkNotNullExpressionValue(calendarTipLayout, "calendarTipLayout");
            calendarTipLayout.setVisibility(8);
            View layoutStateTip = binding.layoutStateTip;
            Intrinsics.checkNotNullExpressionValue(layoutStateTip, "layoutStateTip");
            layoutStateTip.setVisibility(8);
            binding.layoutRunPlan.setBackgroundResource(R.drawable.shape_calendar_bg);
        } else if (i == 1) {
            binding.layoutRunPlan.setBackgroundResource(R.drawable.shape_calendar_up_bg);
            TextView homeUpdateCalender = binding.homeUpdateCalender;
            Intrinsics.checkNotNullExpressionValue(homeUpdateCalender, "homeUpdateCalender");
            homeUpdateCalender.setVisibility(0);
            binding.calendarTipIcon.setText("🔄");
            binding.calendarTipTitle.setText("由于您未按照跑步日历进行跑步，导致当前规划已无法满足学期任务，请更新规划~");
            View layoutStateTip2 = binding.layoutStateTip;
            Intrinsics.checkNotNullExpressionValue(layoutStateTip2, "layoutStateTip");
            layoutStateTip2.setVisibility(8);
        } else if (i == 2) {
            binding.layoutRunPlan.setBackgroundResource(R.drawable.shape_calendar_up_bg2);
            TextView homeUpdateCalender2 = binding.homeUpdateCalender;
            Intrinsics.checkNotNullExpressionValue(homeUpdateCalender2, "homeUpdateCalender");
            homeUpdateCalender2.setVisibility(8);
            binding.calendarTipIcon.setText("⚠️");
            binding.calendarTipTitle.setText("根据计分规则，本学期跑步目标已无法完成，您可继续进行跑步");
        }
        String str = day.isToday() ? "今日" : "当日";
        int i2 = WhenMappings.$EnumSwitchMapping$0[day.getStatus().ordinal()];
        if (i2 == 1) {
            calendarStatusIcon.setText(compatEmoji("🥳"));
            calendarStatusTitle.setText(str + "跑步目标已完成");
            calendarStatusCalories.setText(day.getCalories() + "千卡");
            calendarExtraInfo.setText("有效里程" + Utils.convertDouble3(((double) day.getValidDistance()) / ((double) 1000)) + "公里");
            calendarProgressLayout.setVisibility(8);
            calendarExtraInfo.setVisibility(0);
            return;
        }
        if (i2 != 2 && i2 != 3) {
            if (i2 != 4) {
                return;
            }
            calendarStatusIcon.setText(compatEmoji("🎉"));
            calendarStatusTitle.setText(str + "没有跑步计划，适当休息下吧～");
            calendarStatusCalories.setText("");
            calendarProgressLayout.setVisibility(8);
            calendarExtraInfo.setVisibility(8);
            return;
        }
        calendarStatusIcon.setText("🏃");
        calendarStatusTitle.setText("校园跑目标·" + (((int) day.getGoal()) / 1000) + "公里");
        calendarStatusCalories.setText(day.getCalories() + "千卡");
        calendarProgressLayout.setProgress(day.getValidDistance(), day.getGoal(), day.getInvalidDistance());
        calendarProgressLayout.setVisibility(0);
        calendarExtraInfo.setVisibility(day.getInvalidDistance() > 0.0f ? 0 : 8);
        calendarExtraInfo.setText("黄色区域(" + Utils.convertDouble3(day.getInvalidDistance() / 1000) + "公里)不计入成绩");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0051, code lost:
    
        if (java.lang.Float.parseFloat(r0) > r7) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0054, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0064, code lost:
    
        r9.isRunSuccess = r5;
        r0 = getBinding().layoutRunPlan;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, "layoutRunPlan");
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0071, code lost:
    
        if (r2 == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0074, code lost:
    
        r6 = 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0075, code lost:
    
        r0.setVisibility(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0078, code lost:
    
        if (r2 == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007a, code lost:
    
        loadCalendarData(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007d, code lost:
    
        r2 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0062, code lost:
    
        if ((r1 != null ? r1.getValidTotalCount() : 0) > r0.getSemesterGoalCount()) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateCalendarVisibility(java.util.List<com.zjwh.android_wh_physicalfitness.entity.config.RunHistoryConfig> r10) {
        /*
            r9 = this;
            com.zjwh.android_wh_physicalfitness.entity.homepage.SemesterInfoModel r0 = com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils.getSemesterInfo()
            com.zjwh.android_wh_physicalfitness.entity.HomePageInfo r1 = com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils.getCacheHomePageInfo()
            r2 = 0
            if (r1 == 0) goto L10
            com.zjwh.android_wh_physicalfitness.entity.homepage.RunModel r1 = r1.getRunModel()
            goto L11
        L10:
            r1 = r2
        L11:
            r3 = 8
            java.lang.String r4 = "layoutRunPlan"
            if (r0 == 0) goto L7f
            int r2 = r0.getSemesterGoal()
            r5 = 1
            r6 = 0
            if (r2 > 0) goto L28
            int r2 = r0.getSemesterGoalCount()
            if (r2 <= 0) goto L26
            goto L28
        L26:
            r2 = r6
            goto L29
        L28:
            r2 = r5
        L29:
            int r7 = r0.getGoalMethod()
            if (r7 != 0) goto L56
            int r0 = r0.getSemesterGoal()
            float r0 = (float) r0
            r7 = 1148846080(0x447a0000, float:1000.0)
            float r0 = r0 / r7
            double r7 = (double) r0
            if (r1 == 0) goto L3f
            double r0 = r1.getValidTotalDis()
            goto L41
        L3f:
            r0 = 0
        L41:
            java.lang.String r0 = com.zjwh.android_wh_physicalfitness.utils.Utils.convertDouble3(r0)
            java.lang.String r1 = "convertDouble3(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            float r0 = java.lang.Float.parseFloat(r0)
            double r0 = (double) r0
            int r0 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r0 <= 0) goto L54
            goto L64
        L54:
            r5 = r6
            goto L64
        L56:
            int r0 = r0.getSemesterGoalCount()
            if (r1 == 0) goto L61
            int r1 = r1.getValidTotalCount()
            goto L62
        L61:
            r1 = r6
        L62:
            if (r1 <= r0) goto L54
        L64:
            r9.isRunSuccess = r5
            androidx.viewbinding.ViewBinding r0 = r9.getBinding()
            com.zjwh.android_wh_physicalfitness.databinding.FragmentHomeBinding r0 = (com.zjwh.android_wh_physicalfitness.databinding.FragmentHomeBinding) r0
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.layoutRunPlan
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            if (r2 == 0) goto L74
            goto L75
        L74:
            r6 = r3
        L75:
            r0.setVisibility(r6)
            if (r2 == 0) goto L7d
            r9.loadCalendarData(r10)
        L7d:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
        L7f:
            if (r2 != 0) goto L8f
            androidx.viewbinding.ViewBinding r10 = r9.getBinding()
            com.zjwh.android_wh_physicalfitness.databinding.FragmentHomeBinding r10 = (com.zjwh.android_wh_physicalfitness.databinding.FragmentHomeBinding) r10
            androidx.constraintlayout.widget.ConstraintLayout r10 = r10.layoutRunPlan
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r4)
            r10.setVisibility(r3)
        L8f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment.updateCalendarVisibility(java.util.List):void");
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void initView() {
        ImmersionBar.setTitleBar(this, getBinding().titleBar);
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        this.sportProgressDialog = new SportRingDialog.Builder(requireContext);
        AdPvTrackIds pvIdsForEnterPage = AdMatchStrategyResolver.INSTANCE.pvIdsForEnterPage(1, "2");
        long strategyId = pvIdsForEnterPage.getStrategyId();
        long crowdId = pvIdsForEnterPage.getCrowdId();
        int matchSourceType = pvIdsForEnterPage.getMatchSourceType();
        AdEventTrackingManager adEventTrackingManager = AdEventTrackingManager.INSTANCE;
        AdEventTrackingManager.statistics$default(adEventTrackingManager, adEventTrackingManager.setSplashOrAd(1, "2", Long.valueOf(strategyId), Long.valueOf(crowdId), Integer.valueOf(matchSourceType)), null, 2, null);
        getBinding().flHomeSegmentedControl.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$initView$1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                FragmentHomeBinding binding;
                binding = HomeFragment.this.getBinding();
                binding.flHomeSegmentedControl.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                HomeFragment.this.initSlidingIndicator();
            }
        });
        getBinding().homeSportRing.setCounterClockwise(true);
        getMPolicyModel().setRunPolicyIView(this);
        HomeViewModel activityViewModel = getActivityViewModel();
        FragmentActivity requireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
        activityViewModel.requestAd(requireActivity);
        getBinding().homeBanner.setAdapter(this.mBannerAdapter);
        getBinding().homeBanner.setBannerGalleryEffect(8, 8, 1.0f);
        getBinding().homeBanner.addBannerLifecycleObserver(this);
        getBinding().homeSportTitle.setText("学期目标 ID:" + UserManager.getInstance().getUId());
        initRecyclerView();
        initCalendar();
        initListener();
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void loadData() {
        getViewmodel().requestSportHomeNotice();
        getViewmodel().getAISportSelect();
        getViewmodel().getHomeRemind();
        getViewmodel().getRunDataIndex(1);
        SportHomeViewModel.getRunHistoryConfig$default(getViewmodel(), null, null, null, 7, null);
        FlowKt.launchIn(FlowKt.onEach(HomeViewModel.INSTANCE.getHomePageInfoFlow(), new HomeFragment$loadData$1(this, null)), LifecycleOwnerKt.getLifecycleScope(this));
        getSemesterInfo();
        CommonLiveBus.INSTANCE.getPidUpdated().observe(getViewLifecycleOwner(), new HomeFragment$sam$androidx_lifecycle_Observer$0(new Function1<Boolean, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$loadData$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                BannerViewModel mBannerViewModel;
                Intrinsics.checkNotNull(bool);
                if (bool.booleanValue()) {
                    mBannerViewModel = HomeFragment.this.getMBannerViewModel();
                    final HomeFragment homeFragment = HomeFragment.this;
                    Function2<List<? extends BannerBean>, Integer, Unit> function2 = new Function2<List<? extends BannerBean>, Integer, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$loadData$2.1
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(List<? extends BannerBean> list, Integer num) {
                            invoke(list, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(@NotNull List<? extends BannerBean> list, int i) {
                            FragmentHomeBinding binding;
                            Intrinsics.checkNotNullParameter(list, "list");
                            binding = HomeFragment.this.getBinding();
                            Banner homeBanner = binding.homeBanner;
                            Intrinsics.checkNotNullExpressionValue(homeBanner, "homeBanner");
                            ViewExtKt.visible(homeBanner);
                            HomeFragment.this.setAdBanner(list);
                        }
                    };
                    final HomeFragment homeFragment2 = HomeFragment.this;
                    mBannerViewModel.requestBanner(9, function2, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$loadData$2.2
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
                            FragmentHomeBinding binding;
                            binding = HomeFragment.this.getBinding();
                            Banner homeBanner = binding.homeBanner;
                            Intrinsics.checkNotNullExpressionValue(homeBanner, "homeBanner");
                            ViewExtKt.gone(homeBanner);
                        }
                    });
                }
            }
        }));
        TianMuAdProvider tianMuAdProvider = TianMuAdProvider.INSTANCE;
        FragmentActivity requireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
        AdDragFrameLayout homeAd = getBinding().homeAd;
        Intrinsics.checkNotNullExpressionValue(homeAd, "homeAd");
        TianMuAdProvider.getSuspendAd$default(tianMuAdProvider, requireActivity, homeAd, null, 4, null);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        EventBus.getDefault().unregister(this);
        TianMuAdProvider.INSTANCE.releaseAd();
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        getActivityViewModel().onPause();
        TianMuAdProvider.INSTANCE.onPause();
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunPolicyIView
    public void onPolicyFailed(@NotNull String message, int operateType) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunPolicyIView
    public void onPolicyFinish() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunPolicyIView
    public void onPolicySuccess(long timestamp, boolean isBluetoothVerify, @Nullable GeoFenceBean geoFencesBean, @Nullable List<RunAreaModels> runAreaModels, int policy, int operateType, @Nullable String message, long freezeRunTime, @Nullable RunFaceCheckConfigDTO runFaceCheckConfigDTO) {
        WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
        FragmentActivity requireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
        companion.start(requireActivity, getString(R.string.run_rule_url) + "?policy=" + policy);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (!isHidden()) {
            getPhotoPendant();
        }
        getActivityViewModel().onResume();
        EventTrackingManager.statistics$default(EventTrackingManager.INSTANCE, 10001, HomeTab.HOME_EXPOSURE.getModelType(), null, 4, null);
        GuandianAdProvider guandianAdProvider = GuandianAdProvider.INSTANCE;
        FragmentActivity requireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
        CardView flNative = getBinding().flNative;
        Intrinsics.checkNotNullExpressionValue(flNative, "flNative");
        guandianAdProvider.getAd(requireActivity, flNative);
        TianMuAdProvider.INSTANCE.onResume();
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        EventBus.getDefault().register(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void runPlanUpdate(@Nullable RunPlanUpdateEvt evt) {
        if (evt != null) {
            loadCalendarData(getViewmodel().getMRunHistoryConfig().getValue());
            getViewmodel().getRunDataIndex(this.currentTabIndex + 1);
        }
    }

    @NotNull
    public final MyConfirmDialog showSubmitDialog(@Nullable String title, @Nullable String msg, @Nullable View.OnClickListener onClickListener) {
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        MyConfirmDialog builder = new MyConfirmDialog(requireContext).builder();
        builder.setCancelable(false);
        builder.setCanceledOnTouchOutside(false);
        if (!TextUtils.isEmpty(title)) {
            builder.setTitle(title);
        }
        if (!TextUtils.isEmpty(msg)) {
            builder.setMsg(msg);
        }
        builder.setNegative(R.string.sure, R.color.color_primary, onClickListener);
        builder.show();
        return builder;
    }
}
