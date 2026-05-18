package com.zjwh.android_wh_physicalfitness.mvi.home.fragment;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.viewpager.widget.ViewPager;
import com.cmic.data.sdk.log.TYRZDataAgent;
import com.gyf.immersionbar.ImmersionBar;
import com.youth.banner.Banner;
import com.youth.banner.listener.OnPageChangeListener;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.BannerImageAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseFragment;
import com.zjwh.android_wh_physicalfitness.common.FragmentPagerAdapter;
import com.zjwh.android_wh_physicalfitness.databinding.FragmentSportBinding;
import com.zjwh.android_wh_physicalfitness.entity.BannerBean;
import com.zjwh.android_wh_physicalfitness.entity.PromosEntity;
import com.zjwh.android_wh_physicalfitness.entity.message.MessageBodyBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.CommonLiveBus;
import com.zjwh.android_wh_physicalfitness.mvi.banner.BannerViewModel;
import com.zjwh.android_wh_physicalfitness.mvi.home.HomeViewModel;
import com.zjwh.android_wh_physicalfitness.mvi.home.fragment.SportFragment;
import com.zjwh.android_wh_physicalfitness.statistics.EventTrackingManager;
import com.zjwh.android_wh_physicalfitness.statistics.SportTab;
import com.zjwh.android_wh_physicalfitness.statistics.UMengHelper;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.BannerExposureTracker;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import com.zjwh.android_wh_physicalfitness.utils.ViewExtKt;
import java.util.HashMap;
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
import kotlin.ranges.RangesKt;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&H\u0002J\u0010\u0010'\u001a\u00020$2\u0006\u0010(\u001a\u00020\u0011H\u0002J\u0010\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0002J\b\u0010-\u001a\u00020$H\u0002J\b\u0010.\u001a\u00020$H\u0014J\b\u0010/\u001a\u00020\u001fH\u0016J\u0010\u00100\u001a\u00020$2\u0006\u0010(\u001a\u00020\u0011H\u0002J\b\u00101\u001a\u00020$H\u0014J\b\u00102\u001a\u00020$H\u0016J\b\u00103\u001a\u00020$H\u0016J\u0010\u00104\u001a\u00020\u00112\u0006\u00105\u001a\u00020\u0011H\u0002J\u0010\u00106\u001a\u00020$2\u0006\u0010(\u001a\u00020\u0011H\u0002J\u0016\u00107\u001a\u00020$2\f\u00108\u001a\b\u0012\u0004\u0012\u00020*0\u000bH\u0002J\u0017\u00109\u001a\u0004\u0018\u00010:2\u0006\u0010(\u001a\u00020\u0011H\u0002¢\u0006\u0002\u0010;J\u0018\u0010<\u001a\u00020$2\u0006\u0010=\u001a\u00020\u00112\u0006\u0010>\u001a\u00020*H\u0002J\u0010\u0010?\u001a\u00020$2\u0006\u0010(\u001a\u00020\u0011H\u0002J\u0010\u0010@\u001a\u00020$2\u0006\u0010A\u001a\u00020\u0011H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\t\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001c\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0001\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/home/fragment/SportFragment;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseFragment;", "Lcom/zjwh/android_wh_physicalfitness/databinding/FragmentSportBinding;", "()V", "activityViewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/home/HomeViewModel;", "getActivityViewModel", "()Lcom/zjwh/android_wh_physicalfitness/mvi/home/HomeViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "allTabViews", "", "Landroid/widget/TextView;", "getAllTabViews", "()Ljava/util/List;", "allTabViews$delegate", "currentTabIndex", "", "exposureTracker", "Lcom/zjwh/android_wh_physicalfitness/utils/BannerExposureTracker;", "indicatorWidthPx", "mBannerAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/BannerImageAdapter;", "mBannerViewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/banner/BannerViewModel;", "getMBannerViewModel", "()Lcom/zjwh/android_wh_physicalfitness/mvi/banner/BannerViewModel;", "mBannerViewModel$delegate", "pagerAdapter", "Lcom/zjwh/android_wh_physicalfitness/common/FragmentPagerAdapter;", "showCreditRun", "", "tabWidth", "visibleTabViews", "Landroid/view/View;", "applySportTabConfig", "", "info", "Lcom/zjwh/android_wh_physicalfitness/entity/HomePageInfo;", "changeTab", "tabIndex", "createBannerFromAd", "Lcom/zjwh/android_wh_physicalfitness/entity/BannerBean;", "promosEntity", "Lcom/zjwh/android_wh_physicalfitness/entity/PromosEntity;", "initSlidingIndicator", "initView", "isStatusBarEnabled", "loadContentForTab", "loadData", "onDestroy", "onResume", "pagerIndexForTab", "tabViewIndex", "scheduleSlidingIndicatorUpdate", "setAdBanner", "banners", "slidingIndicatorXForTab", "", "(I)Ljava/lang/Float;", "trackBannerExposure", "position", "data", "updateSlidingIndicatorPosition", "updateTabAppearance", "selectedPagerIndex", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportFragment.kt\ncom/zjwh/android_wh_physicalfitness/mvi/home/fragment/SportFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,465:1\n106#2,15:466\n172#2,9:481\n1864#3,3:490\n*S KotlinDebug\n*F\n+ 1 SportFragment.kt\ncom/zjwh/android_wh_physicalfitness/mvi/home/fragment/SportFragment\n*L\n62#1:466,15\n63#1:481,9\n306#1:490,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SportFragment extends BaseFragment<FragmentSportBinding> {

    /* renamed from: activityViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy activityViewModel;

    /* renamed from: allTabViews$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy allTabViews;
    private int currentTabIndex;

    @NotNull
    private final BannerExposureTracker exposureTracker;
    private int indicatorWidthPx;

    @NotNull
    private final BannerImageAdapter mBannerAdapter;

    /* renamed from: mBannerViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mBannerViewModel;

    @Nullable
    private FragmentPagerAdapter<BaseFragment<?>> pagerAdapter;
    private boolean showCreditRun;
    private int tabWidth;

    @NotNull
    private List<? extends View> visibleTabViews;

    /* JADX WARN: Multi-variable type inference failed */
    public SportFragment() {
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.SportFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.SportFragment$special$$inlined$viewModels$default$2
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
        this.mBannerViewModel = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(BannerViewModel.class), new Function0<ViewModelStore>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.SportFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.SportFragment$special$$inlined$viewModels$default$4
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.SportFragment$special$$inlined$viewModels$default$5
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
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(HomeViewModel.class);
        Function0<ViewModelStore> function03 = new Function0<ViewModelStore>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.SportFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                return Fragment.this.requireActivity().getViewModelStore();
            }
        };
        final Object[] objArr = 0 == true ? 1 : 0;
        this.activityViewModel = FragmentViewModelLazyKt.createViewModelLazy(this, orCreateKotlinClass, function03, new Function0<CreationExtras>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.SportFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function04 = Function0.this;
                return (function04 == null || (creationExtras = (CreationExtras) function04.invoke()) == null) ? this.requireActivity().getDefaultViewModelCreationExtras() : creationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.SportFragment$special$$inlined$activityViewModels$default$3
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
        this.visibleTabViews = CollectionsKt.emptyList();
        this.allTabViews = LazyKt.lazy(new Function0<List<? extends TextView>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.SportFragment$allTabViews$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final List<? extends TextView> invoke() {
                FragmentSportBinding binding;
                FragmentSportBinding binding2;
                FragmentSportBinding binding3;
                FragmentSportBinding binding4;
                binding = SportFragment.this.getBinding();
                TextView textView = binding.tvScoredRunning;
                binding2 = SportFragment.this.getBinding();
                TextView textView2 = binding2.tvOutdoorRunning;
                binding3 = SportFragment.this.getBinding();
                TextView textView3 = binding3.tvIndoorExercise;
                binding4 = SportFragment.this.getBinding();
                return CollectionsKt.listOf((Object[]) new TextView[]{textView, textView2, textView3, binding4.tvAiSport});
            }
        });
        this.mBannerAdapter = new BannerImageAdapter(null, 10001, 0 == true ? 1 : 0, 5, null);
        this.exposureTracker = new BannerExposureTracker();
        this.showCreditRun = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0057, code lost:
    
        if (java.lang.Float.parseFloat(r2) > r6) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0059, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0065, code lost:
    
        if (r3.getValidTotalCount() >= r2.getSemesterGoalCount()) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void applySportTabConfig(com.zjwh.android_wh_physicalfitness.entity.HomePageInfo r11) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.SportFragment.applySportTabConfig(com.zjwh.android_wh_physicalfitness.entity.HomePageInfo):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void changeTab(int tabIndex) {
        float f;
        if (this.currentTabIndex == tabIndex) {
            return;
        }
        if (this.indicatorWidthPx > 0) {
            Float slidingIndicatorXForTab = slidingIndicatorXForTab(tabIndex);
            if (slidingIndicatorXForTab != null) {
                f = slidingIndicatorXForTab.floatValue();
            } else {
                int i = this.tabWidth;
                f = (i - this.indicatorWidthPx) + (tabIndex * i);
            }
        } else {
            f = tabIndex * this.tabWidth;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(getBinding().vSlidingIndicator, "translationX", f);
        ofFloat.setDuration(300L);
        ofFloat.start();
        this.currentTabIndex = tabIndex;
        updateTabAppearance(tabIndex);
        loadContentForTab(tabIndex);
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

    private final List<TextView> getAllTabViews() {
        return (List) this.allTabViews.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BannerViewModel getMBannerViewModel() {
        return (BannerViewModel) this.mBannerViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initSlidingIndicator() {
        if (this.visibleTabViews.isEmpty()) {
            return;
        }
        this.tabWidth = getBinding().llTabs.getWidth() / this.visibleTabViews.size();
        this.indicatorWidthPx = getResources().getDimensionPixelSize(R.dimen.dp_38);
        ViewGroup.LayoutParams layoutParams = getBinding().vSlidingIndicator.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.width = this.indicatorWidthPx;
        layoutParams2.leftMargin = 0;
        getBinding().vSlidingIndicator.setLayoutParams(layoutParams2);
    }

    private final void loadContentForTab(int tabIndex) {
        getBinding().flContent.setCurrentItem(tabIndex);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int pagerIndexForTab(int tabViewIndex) {
        return this.showCreditRun ? tabViewIndex : RangesKt.coerceAtLeast(tabViewIndex - 1, 0);
    }

    private final void scheduleSlidingIndicatorUpdate(final int tabIndex) {
        getBinding().flSegmentedContainer.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.SportFragment$scheduleSlidingIndicatorUpdate$1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                FragmentSportBinding binding;
                binding = SportFragment.this.getBinding();
                binding.flSegmentedContainer.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                SportFragment.this.initSlidingIndicator();
                SportFragment.this.updateSlidingIndicatorPosition(tabIndex);
                SportFragment.this.updateTabAppearance(tabIndex);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAdBanner(List<? extends BannerBean> banners) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new SportFragment$setAdBanner$1(this, banners, null), 3, null);
    }

    private final Float slidingIndicatorXForTab(int tabIndex) {
        CharSequence text;
        String obj;
        Object orNull = CollectionsKt.getOrNull(this.visibleTabViews, tabIndex);
        TextView textView = orNull instanceof TextView ? (TextView) orNull : null;
        if (textView == null || (text = textView.getText()) == null || (obj = text.toString()) == null) {
            return null;
        }
        return Float.valueOf((((tabIndex + 0.5f) * this.tabWidth) + (textView.getPaint().measureText(obj) / 2.0f)) - this.indicatorWidthPx);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackBannerExposure(int position, BannerBean data) {
        PromosEntity promosEntity;
        if (this.exposureTracker.shouldTrackExposure("sport", String.valueOf(data.getId()))) {
            if (data.getBody().getType() == 16 && (promosEntity = data.getPromosEntity()) != null) {
                HashMap<String, String> mapExpose = promosEntity.toMapExpose();
                String obj = mapExpose.toString();
                Intrinsics.checkNotNullExpressionValue(obj, "toString(...)");
                AppExtendKt.log(obj);
                TYRZDataAgent.onEvent("banner", mapExpose, new TYRZDataAgent.OnCallback() { // from class: kv0
                    @Override // com.cmic.data.sdk.log.TYRZDataAgent.OnCallback
                    public final void onEventComplete(JSONObject jSONObject) {
                        SportFragment.trackBannerExposure$lambda$2$lambda$0(jSONObject);
                    }
                });
                try {
                    Context requireContext = requireContext();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("advert_id", promosEntity.getActId());
                    jSONObject.put("advert_type", UMengHelper.UMengValue.EXPOSURE);
                    jSONObject.put("advert_place", "Sports_page");
                    Unit unit = Unit.INSTANCE;
                    UMengHelper.uMengEvent(requireContext, UMengHelper.UMengEventId.ADVERT, jSONObject);
                } catch (JSONException unused) {
                }
            }
            this.exposureTracker.markExposed("sport", String.valueOf(data.getId()));
            EventTrackingManager.statistics$default(EventTrackingManager.INSTANCE, 10001, SportTab.SPORT_BANNER_EXPOSURE.getModelType() + data.getId(), null, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void trackBannerExposure$lambda$2$lambda$0(JSONObject jSONObject) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateSlidingIndicatorPosition(int tabIndex) {
        float f;
        if (this.visibleTabViews.isEmpty() || this.indicatorWidthPx <= 0) {
            return;
        }
        Float slidingIndicatorXForTab = slidingIndicatorXForTab(tabIndex);
        if (slidingIndicatorXForTab != null) {
            f = slidingIndicatorXForTab.floatValue();
        } else {
            int i = this.tabWidth;
            f = (tabIndex * i) + (i - this.indicatorWidthPx);
        }
        getBinding().vSlidingIndicator.setTranslationX(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateTabAppearance(int selectedPagerIndex) {
        if (!this.showCreditRun) {
            selectedPagerIndex++;
        }
        int color = ContextCompat.getColor(requireContext(), R.color.color_text_bright);
        int color2 = ContextCompat.getColor(requireContext(), R.color.color_text_secondary);
        int i = 0;
        for (Object obj : getAllTabViews()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TextView textView = (TextView) obj;
            if (textView instanceof TextView) {
                boolean z = textView.getVisibility() == 0 && i == selectedPagerIndex;
                textView.setTextColor(z ? color : color2);
                textView.setTextSize(2, z ? 18.0f : 16.0f);
                textView.setTypeface(z ? Typeface.create("sans-serif-medium", 0) : Typeface.DEFAULT, 0);
            }
            i = i2;
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void initView() {
        this.visibleTabViews = getAllTabViews();
        ImmersionBar.setTitleBar(this, getBinding().titleBar);
        getBinding().sportBanner.setAdapter(this.mBannerAdapter);
        getBinding().sportBanner.setBannerGalleryEffect(8, 8, 1.0f);
        getBinding().sportBanner.addBannerLifecycleObserver(this);
        getActivityViewModel().geoFenceForRun();
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public boolean isStatusBarEnabled() {
        return true;
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void loadData() {
        AppExtendKt.log("进入了加载SportFragment loadData");
        applySportTabConfig(CacheDataUtils.getCacheHomePageInfo());
        TextView tvScoredRunning = getBinding().tvScoredRunning;
        Intrinsics.checkNotNullExpressionValue(tvScoredRunning, "tvScoredRunning");
        AppExtendKt.setOnClickListen$default(tvScoredRunning, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.SportFragment$loadData$1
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
                int pagerIndexForTab;
                SportFragment sportFragment = SportFragment.this;
                pagerIndexForTab = sportFragment.pagerIndexForTab(0);
                sportFragment.changeTab(pagerIndexForTab);
            }
        }, 1, null);
        TextView tvOutdoorRunning = getBinding().tvOutdoorRunning;
        Intrinsics.checkNotNullExpressionValue(tvOutdoorRunning, "tvOutdoorRunning");
        AppExtendKt.setOnClickListen$default(tvOutdoorRunning, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.SportFragment$loadData$2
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
                int pagerIndexForTab;
                SportFragment sportFragment = SportFragment.this;
                pagerIndexForTab = sportFragment.pagerIndexForTab(1);
                sportFragment.changeTab(pagerIndexForTab);
            }
        }, 1, null);
        TextView tvIndoorExercise = getBinding().tvIndoorExercise;
        Intrinsics.checkNotNullExpressionValue(tvIndoorExercise, "tvIndoorExercise");
        AppExtendKt.setOnClickListen$default(tvIndoorExercise, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.SportFragment$loadData$3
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
                int pagerIndexForTab;
                SportFragment sportFragment = SportFragment.this;
                pagerIndexForTab = sportFragment.pagerIndexForTab(2);
                sportFragment.changeTab(pagerIndexForTab);
            }
        }, 1, null);
        TextView tvAiSport = getBinding().tvAiSport;
        Intrinsics.checkNotNullExpressionValue(tvAiSport, "tvAiSport");
        AppExtendKt.setOnClickListen$default(tvAiSport, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.SportFragment$loadData$4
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
                int pagerIndexForTab;
                SportFragment sportFragment = SportFragment.this;
                pagerIndexForTab = sportFragment.pagerIndexForTab(3);
                sportFragment.changeTab(pagerIndexForTab);
            }
        }, 1, null);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new SportFragment$loadData$5(this, null), 3, null);
        getBinding().flContent.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.SportFragment$loadData$6
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int state) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int position) {
                SportFragment.this.currentTabIndex = position;
                SportFragment.this.updateSlidingIndicatorPosition(position);
                SportFragment.this.updateTabAppearance(position);
            }
        });
        getActivityViewModel().getAczkHelpOpen();
        CommonLiveBus commonLiveBus = CommonLiveBus.INSTANCE;
        commonLiveBus.getPidUpdated().observe(getViewLifecycleOwner(), new SportFragment$sam$androidx_lifecycle_Observer$0(new Function1<Boolean, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.SportFragment$loadData$7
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
                    mBannerViewModel = SportFragment.this.getMBannerViewModel();
                    final SportFragment sportFragment = SportFragment.this;
                    Function2<List<? extends BannerBean>, Integer, Unit> function2 = new Function2<List<? extends BannerBean>, Integer, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.SportFragment$loadData$7.1
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(List<? extends BannerBean> list, Integer num) {
                            invoke(list, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(@NotNull List<? extends BannerBean> list, int i) {
                            FragmentSportBinding binding;
                            Intrinsics.checkNotNullParameter(list, "list");
                            binding = SportFragment.this.getBinding();
                            Banner sportBanner = binding.sportBanner;
                            Intrinsics.checkNotNullExpressionValue(sportBanner, "sportBanner");
                            ViewExtKt.visible(sportBanner);
                            SportFragment.this.setAdBanner(list);
                        }
                    };
                    final SportFragment sportFragment2 = SportFragment.this;
                    mBannerViewModel.requestBanner(8, function2, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.SportFragment$loadData$7.2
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
                            FragmentSportBinding binding;
                            binding = SportFragment.this.getBinding();
                            Banner sportBanner = binding.sportBanner;
                            Intrinsics.checkNotNullExpressionValue(sportBanner, "sportBanner");
                            ViewExtKt.gone(sportBanner);
                        }
                    });
                }
            }
        }));
        getBinding().sportBanner.addOnPageChangeListener(new OnPageChangeListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.SportFragment$loadData$8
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
                bannerImageAdapter = SportFragment.this.mBannerAdapter;
                int realPosition = bannerImageAdapter.getRealPosition(position);
                SportFragment sportFragment = SportFragment.this;
                bannerImageAdapter2 = sportFragment.mBannerAdapter;
                BannerBean data = bannerImageAdapter2.getData(realPosition);
                Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
                sportFragment.trackBannerExposure(realPosition, data);
            }
        });
        commonLiveBus.getSelectIndoorRun().observe(getViewLifecycleOwner(), new SportFragment$sam$androidx_lifecycle_Observer$0(new Function1<Integer, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.SportFragment$loadData$9
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke2(num);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                int pagerIndexForTab;
                if (num != null && num.intValue() == -1) {
                    return;
                }
                SportFragment sportFragment = SportFragment.this;
                pagerIndexForTab = sportFragment.pagerIndexForTab(2);
                sportFragment.changeTab(pagerIndexForTab);
            }
        }));
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.exposureTracker.clearExposureHistory();
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        EventTrackingManager.statistics$default(EventTrackingManager.INSTANCE, 10001, SportTab.SPORT_EXPOSURE.getModelType(), null, 4, null);
    }
}
