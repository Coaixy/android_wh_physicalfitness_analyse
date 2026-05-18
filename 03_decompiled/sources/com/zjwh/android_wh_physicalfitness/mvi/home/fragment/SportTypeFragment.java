package com.zjwh.android_wh_physicalfitness.mvi.home.fragment;

import android.animation.ObjectAnimator;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.viewpager.widget.ViewPager;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseFragment;
import com.zjwh.android_wh_physicalfitness.common.FragmentPagerAdapter;
import com.zjwh.android_wh_physicalfitness.databinding.FragmentSportTypeBinding;
import com.zjwh.android_wh_physicalfitness.entity.HomePageInfo;
import com.zjwh.android_wh_physicalfitness.entity.homepage.RunModeModel;
import com.zjwh.android_wh_physicalfitness.entity.homepage.SemesterInfoModel;
import com.zjwh.android_wh_physicalfitness.httpmanager.CommonLiveBus;
import com.zjwh.android_wh_physicalfitness.mvi.home.HomeViewModel;
import com.zjwh.android_wh_physicalfitness.mvi.home.fragment.SportTypeFragment;
import com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment;
import com.zjwh.android_wh_physicalfitness.mvi.home.run.RunFreeFragment;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.ViewExtKt;
import com.zjwh.android_wh_physicalfitness.view.viewpage.NoScrollViewPager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\t\u001a\u00020\nH\u0002J\b\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0005H\u0002J\b\u0010\u000e\u001a\u00020\nH\u0002J\b\u0010\u000f\u001a\u00020\nH\u0014J\b\u0010\u0010\u001a\u00020\nH\u0014J\b\u0010\u0011\u001a\u00020\nH\u0016J\u0010\u0010\u0012\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0005H\u0002J\u0010\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0001\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/home/fragment/SportTypeFragment;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseFragment;", "Lcom/zjwh/android_wh_physicalfitness/databinding/FragmentSportTypeBinding;", "()V", "currentTabIndex", "", "pagerAdapter", "Lcom/zjwh/android_wh_physicalfitness/common/FragmentPagerAdapter;", "tabWidth", "applyCreditRunSubTabs", "", "buildOnlyFreeRun", "changeTab", "tabIndex", "initIndicator", "initView", "loadData", "onDestroy", "updateIndicatorPosition", "updateTabAppearance", "selectedIndex", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportTypeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportTypeFragment.kt\ncom/zjwh/android_wh_physicalfitness/mvi/home/fragment/SportTypeFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,191:1\n1864#2,3:192\n*S KotlinDebug\n*F\n+ 1 SportTypeFragment.kt\ncom/zjwh/android_wh_physicalfitness/mvi/home/fragment/SportTypeFragment\n*L\n150#1:192,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SportTypeFragment extends BaseFragment<FragmentSportTypeBinding> {
    private int currentTabIndex;

    @Nullable
    private FragmentPagerAdapter<BaseFragment<?>> pagerAdapter;
    private int tabWidth;

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyCreditRunSubTabs() {
        HomePageInfo cacheHomePageInfo = CacheDataUtils.getCacheHomePageInfo();
        if (cacheHomePageInfo == null) {
            buildOnlyFreeRun();
            AppExtendKt.log("getCacheHomePageInfo 是空的");
            return;
        }
        if (UserManager.getInstance().isSpecialSchool()) {
            AppExtendKt.log("特殊校区 是空的");
            buildOnlyFreeRun();
            return;
        }
        RunModeModel runModeModel = cacheHomePageInfo.getRunModeModel();
        RunModeModel morningRunModeModel = cacheHomePageInfo.getMorningRunModeModel();
        SemesterInfoModel semesterInfoModel = cacheHomePageInfo.getSemesterInfoModel();
        boolean z = false;
        boolean z2 = (semesterInfoModel != null && semesterInfoModel.isOpenRun()) || (semesterInfoModel != null && semesterInfoModel.isOpenMorningRun());
        boolean z3 = cacheHomePageInfo.isShowFreeRunEnableSwitch() || (runModeModel != null && runModeModel.isFreedomRunCalculate()) || (morningRunModeModel != null && morningRunModeModel.isFreedomRunCalculate());
        if (z3 && z2) {
            z = true;
        }
        FragmentPagerAdapter<BaseFragment<?>> fragmentPagerAdapter = new FragmentPagerAdapter<>(this);
        if (z) {
            FragmentPagerAdapter.addFragment$default(fragmentPagerAdapter, new RunCreditFragment(), null, 2, null);
            FragmentPagerAdapter.addFragment$default(fragmentPagerAdapter, new RunFreeFragment(), null, 2, null);
        } else if (z3) {
            FragmentPagerAdapter.addFragment$default(fragmentPagerAdapter, new RunFreeFragment(), null, 2, null);
        } else {
            FragmentPagerAdapter.addFragment$default(fragmentPagerAdapter, new RunCreditFragment(), null, 2, null);
        }
        this.pagerAdapter = fragmentPagerAdapter;
        getBinding().sportType.setAdapter(this.pagerAdapter);
        if (!z) {
            FrameLayout flSportTypeTabContainer = getBinding().flSportTypeTabContainer;
            Intrinsics.checkNotNullExpressionValue(flSportTypeTabContainer, "flSportTypeTabContainer");
            ViewExtKt.gone(flSportTypeTabContainer);
        } else {
            FrameLayout flSportTypeTabContainer2 = getBinding().flSportTypeTabContainer;
            Intrinsics.checkNotNullExpressionValue(flSportTypeTabContainer2, "flSportTypeTabContainer");
            ViewExtKt.visible(flSportTypeTabContainer2);
            getBinding().tvTabCredit.setOnClickListener(new View.OnClickListener() { // from class: sv0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SportTypeFragment.applyCreditRunSubTabs$lambda$2(SportTypeFragment.this, view);
                }
            });
            getBinding().tvTabFree.setOnClickListener(new View.OnClickListener() { // from class: tv0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SportTypeFragment.applyCreditRunSubTabs$lambda$3(SportTypeFragment.this, view);
                }
            });
            getBinding().flSportTypeTabContainer.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.SportTypeFragment$applyCreditRunSubTabs$4
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    FragmentSportTypeBinding binding;
                    int i;
                    int i2;
                    binding = SportTypeFragment.this.getBinding();
                    binding.flSportTypeTabContainer.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    SportTypeFragment.this.initIndicator();
                    SportTypeFragment sportTypeFragment = SportTypeFragment.this;
                    i = sportTypeFragment.currentTabIndex;
                    sportTypeFragment.updateIndicatorPosition(i);
                    SportTypeFragment sportTypeFragment2 = SportTypeFragment.this;
                    i2 = sportTypeFragment2.currentTabIndex;
                    sportTypeFragment2.updateTabAppearance(i2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyCreditRunSubTabs$lambda$2(SportTypeFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.changeTab(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyCreditRunSubTabs$lambda$3(SportTypeFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.changeTab(1);
    }

    private final void buildOnlyFreeRun() {
        FragmentPagerAdapter<BaseFragment<?>> fragmentPagerAdapter = this.pagerAdapter;
        if (fragmentPagerAdapter != null) {
            fragmentPagerAdapter.removeFragment();
        }
        FragmentPagerAdapter<BaseFragment<?>> fragmentPagerAdapter2 = new FragmentPagerAdapter<>(this);
        FragmentPagerAdapter.addFragment$default(fragmentPagerAdapter2, new RunFreeFragment(), null, 2, null);
        this.pagerAdapter = fragmentPagerAdapter2;
        getBinding().sportType.setAdapter(this.pagerAdapter);
        FrameLayout flSportTypeTabContainer = getBinding().flSportTypeTabContainer;
        Intrinsics.checkNotNullExpressionValue(flSportTypeTabContainer, "flSportTypeTabContainer");
        ViewExtKt.gone(flSportTypeTabContainer);
    }

    private final void changeTab(int tabIndex) {
        if (this.currentTabIndex == tabIndex) {
            return;
        }
        this.currentTabIndex = tabIndex;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(getBinding().vSportTypeIndicator, "translationX", this.tabWidth * tabIndex);
        ofFloat.setDuration(300L);
        ofFloat.start();
        updateTabAppearance(tabIndex);
        getBinding().sportType.setCurrentItem(tabIndex);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initIndicator() {
        FrameLayout flSportTypeTabContainer = getBinding().flSportTypeTabContainer;
        Intrinsics.checkNotNullExpressionValue(flSportTypeTabContainer, "flSportTypeTabContainer");
        int width = ((flSportTypeTabContainer.getWidth() - (flSportTypeTabContainer.getPaddingLeft() + flSportTypeTabContainer.getPaddingRight())) - AppExtendKt.getDp(6)) / 2;
        this.tabWidth = width;
        if (width <= 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getBinding().vSportTypeIndicator.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.width = this.tabWidth;
        layoutParams2.leftMargin = flSportTypeTabContainer.getPaddingLeft() + AppExtendKt.getDp(3);
        layoutParams2.rightMargin = flSportTypeTabContainer.getPaddingLeft() + AppExtendKt.getDp(3);
        getBinding().vSportTypeIndicator.setLayoutParams(layoutParams2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateIndicatorPosition(int tabIndex) {
        if (this.tabWidth <= 0) {
            return;
        }
        getBinding().vSportTypeIndicator.setTranslationX(tabIndex * this.tabWidth);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateTabAppearance(int selectedIndex) {
        int color = ContextCompat.getColor(requireContext(), R.color.color_text_bright);
        int color2 = ContextCompat.getColor(requireContext(), R.color.color_text_secondary);
        int i = 0;
        for (Object obj : CollectionsKt.listOf((Object[]) new TextView[]{getBinding().tvTabCredit, getBinding().tvTabFree})) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TextView textView = (TextView) obj;
            boolean z = i == selectedIndex;
            textView.setTextColor(z ? color : color2);
            textView.setTextSize(2, 14.0f);
            textView.setTypeface(z ? Typeface.create("sans-serif-medium", 0) : Typeface.DEFAULT, 0);
            i = i2;
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void initView() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void loadData() {
        FlowKt.launchIn(FlowKt.onEach(HomeViewModel.INSTANCE.getHomePageInfoFlow(), new SportTypeFragment$loadData$1(this, null)), LifecycleOwnerKt.getLifecycleScope(this));
        getBinding().sportType.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.SportTypeFragment$loadData$2
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int state) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int position) {
                SportTypeFragment.this.currentTabIndex = position;
                SportTypeFragment.this.updateIndicatorPosition(position);
                SportTypeFragment.this.updateTabAppearance(position);
            }
        });
        CommonLiveBus.INSTANCE.getSelectRunType().observe(this, new SportTypeFragment$sam$androidx_lifecycle_Observer$0(new Function1<Integer, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.SportTypeFragment$loadData$3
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
                FragmentSportTypeBinding binding;
                if (num != null && num.intValue() == -1) {
                    return;
                }
                binding = SportTypeFragment.this.getBinding();
                NoScrollViewPager noScrollViewPager = binding.sportType;
                Intrinsics.checkNotNull(num);
                noScrollViewPager.setCurrentItem(num.intValue());
            }
        }));
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        FragmentPagerAdapter<BaseFragment<?>> fragmentPagerAdapter = this.pagerAdapter;
        if (fragmentPagerAdapter != null) {
            fragmentPagerAdapter.removeFragment();
        }
        this.pagerAdapter = null;
    }
}
