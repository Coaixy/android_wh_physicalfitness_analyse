package com.zjwh.android_wh_physicalfitness.mvi.home.fragment;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.flyjingfish.android_aop_annotation.AndroidAopJoinPoint;
import com.flyjingfish.android_aop_annotation.aop_anno.AopKeep;
import com.flyjingfish.android_aop_annotation.utils.InvokeMethod;
import com.gyf.immersionbar.ImmersionBar;
import com.hjq.permissions.Permission;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.lufunds.sdk.asset.LuAssetServer;
import com.lufunds.sdk.asset.impl.AuthorizeCallBack;
import com.lufunds.sdk.asset.impl.AuthorizeInnerCallback;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.youth.banner.Banner;
import com.youth.banner.listener.OnPageChangeListener;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.BannerImageAdapter;
import com.zjwh.android_wh_physicalfitness.adapter.UserModuleListAdapter;
import com.zjwh.android_wh_physicalfitness.aop.Permissions;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.common.BaseFragment;
import com.zjwh.android_wh_physicalfitness.config.Constant;
import com.zjwh.android_wh_physicalfitness.config.SpKey;
import com.zjwh.android_wh_physicalfitness.databinding.FragmentMeBinding;
import com.zjwh.android_wh_physicalfitness.entity.BannerBean;
import com.zjwh.android_wh_physicalfitness.entity.MineFragmentListBean;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.entity.mine.BaseExtendedInfoEntity;
import com.zjwh.android_wh_physicalfitness.entity.mine.BaseUserInfoEntity;
import com.zjwh.android_wh_physicalfitness.entity.mine.SelectedComponentsBean;
import com.zjwh.android_wh_physicalfitness.mvi.banner.BannerViewModel;
import com.zjwh.android_wh_physicalfitness.mvi.home.HomeActivity;
import com.zjwh.android_wh_physicalfitness.mvi.home.HomeViewModel;
import com.zjwh.android_wh_physicalfitness.mvi.home.fragment.MeFragment;
import com.zjwh.android_wh_physicalfitness.mvi.me.ChangeMyCampusActivity;
import com.zjwh.android_wh_physicalfitness.mvi.me.ContractUsActivity;
import com.zjwh.android_wh_physicalfitness.mvi.me.HeadImgViewerBoxActivity;
import com.zjwh.android_wh_physicalfitness.mvi.me.QRCodeActivity;
import com.zjwh.android_wh_physicalfitness.mvi.me.UserInfoActivity;
import com.zjwh.android_wh_physicalfitness.mvi.me.VipPayActivity;
import com.zjwh.android_wh_physicalfitness.mvi.register.BindAccountActivity;
import com.zjwh.android_wh_physicalfitness.mvi.run.ExerciseLogActivity;
import com.zjwh.android_wh_physicalfitness.mvi.setting.SettingActivity;
import com.zjwh.android_wh_physicalfitness.statistics.EventTrackingManager;
import com.zjwh.android_wh_physicalfitness.statistics.MeTab;
import com.zjwh.android_wh_physicalfitness.statistics.TrackingModelEnum;
import com.zjwh.android_wh_physicalfitness.statistics.TrackingModelId;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.BannerExposureTracker;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import com.zjwh.android_wh_physicalfitness.utils.DataStoreUtils;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import com.zjwh.android_wh_physicalfitness.utils.EntryOnePay;
import com.zjwh.android_wh_physicalfitness.utils.SPUtils;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.ViewExtKt;
import com.zjwh.android_wh_physicalfitness.utils.qrcode.ScanActivity;
import com.zjwh.android_wh_physicalfitness.view.BaseItemDecoration;
import com.zjwh.android_wh_physicalfitness.view.ImageBoxView;
import com.zjwh.android_wh_physicalfitness.view.SmartTextView;
import com.zjwh.android_wh_physicalfitness.view.TextViewDrawable;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xutils.common.util.DensityUtil;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u0018H\u0002J\b\u0010\u001a\u001a\u00020\u0018H\u0002J\b\u0010\u001b\u001a\u00020\u0018H\u0014J\b\u0010\u001c\u001a\u00020\u0018H\u0003J\b\u0010\u001d\u001a\u00020\u0018H\u0002J\b\u0010\u001e\u001a\u00020\u0018H\u0014J\b\u0010\u001f\u001a\u00020\u0018H\u0016J\b\u0010 \u001a\u00020\u0018H\u0002J\u0018\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0002J\u0010\u0010&\u001a\u00020\u00182\u0006\u0010'\u001a\u00020(H\u0002J\f\u0010)\u001a\u00020\u0018*\u00020*H\u0002J\f\u0010+\u001a\u00020\u0018*\u00020,H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0014\u0010\u0015¨\u0006-"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/home/fragment/MeFragment;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseFragment;", "Lcom/zjwh/android_wh_physicalfitness/databinding/FragmentMeBinding;", "()V", "adapterTypeBottom", "Lcom/zjwh/android_wh_physicalfitness/adapter/UserModuleListAdapter;", "exposureTracker", "Lcom/zjwh/android_wh_physicalfitness/utils/BannerExposureTracker;", "isOpenPlugin", "", "mBannerAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/BannerImageAdapter;", "mBannerViewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/banner/BannerViewModel;", "getMBannerViewModel", "()Lcom/zjwh/android_wh_physicalfitness/mvi/banner/BannerViewModel;", "mBannerViewModel$delegate", "Lkotlin/Lazy;", "viewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/home/HomeViewModel;", "getViewModel", "()Lcom/zjwh/android_wh_physicalfitness/mvi/home/HomeViewModel;", "viewModel$delegate", "getLuEncryptData", "", "getPhotoPendant", "getUserData", "initView", "ivScan", "loadAssetView", "loadData", "onResume", "sportTypeList", "trackBannerExposure", "position", "", "data", "Lcom/zjwh/android_wh_physicalfitness/entity/BannerBean;", "updateRunCampus", "runCampus", "", "setUserExtendedData", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/BaseExtendedInfoEntity;", "setUserInfo", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/BaseUserInfoEntity;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeFragment.kt\ncom/zjwh/android_wh_physicalfitness/mvi/home/fragment/MeFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,478:1\n172#2,9:479\n106#2,15:488\n256#3,2:503\n256#3,2:505\n1855#4,2:507\n1#5:509\n*S KotlinDebug\n*F\n+ 1 MeFragment.kt\ncom/zjwh/android_wh_physicalfitness/mvi/home/fragment/MeFragment\n*L\n67#1:479,9\n68#1:488,15\n133#1:503,2\n136#1:505,2\n197#1:507,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class MeFragment extends BaseFragment<FragmentMeBinding> {

    @NotNull
    private UserModuleListAdapter adapterTypeBottom;

    @NotNull
    private final BannerExposureTracker exposureTracker;
    private boolean isOpenPlugin;
    private volatile AndroidAopJoinPoint ivScan$$85e1600167cab601ace45318084c9717$$AndroidAOPField;

    @NotNull
    private final BannerImageAdapter mBannerAdapter;

    /* renamed from: mBannerViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mBannerViewModel;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    public class Invokea090e5909c93412d37934276126cf7c9 implements InvokeMethod {
        @Override // com.flyjingfish.android_aop_annotation.utils.InvokeMethod
        public Object invoke(Object obj, Object[] objArr) {
            ((MeFragment) obj).ivScan$$85e1600167cab601ace45318084c9717$$AndroidAOP();
            return null;
        }
    }

    public MeFragment() {
        final Function0 function0 = null;
        this.viewModel = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(HomeViewModel.class), new Function0<ViewModelStore>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.MeFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                return Fragment.this.requireActivity().getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.MeFragment$special$$inlined$activityViewModels$default$2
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.MeFragment$special$$inlined$activityViewModels$default$3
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
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.MeFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.MeFragment$special$$inlined$viewModels$default$2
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
        this.mBannerViewModel = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(BannerViewModel.class), new Function0<ViewModelStore>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.MeFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.MeFragment$special$$inlined$viewModels$default$4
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.MeFragment$special$$inlined$viewModels$default$5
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
        this.mBannerAdapter = new BannerImageAdapter(null, TrackingModelId.ME, null, 5, null);
        this.adapterTypeBottom = new UserModuleListAdapter();
        this.isOpenPlugin = true;
        this.exposureTracker = new BannerExposureTracker();
    }

    private final void getLuEncryptData() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new MeFragment$getLuEncryptData$1(this, null), 3, null);
    }

    private final BannerViewModel getMBannerViewModel() {
        return (BannerViewModel) this.mBannerViewModel.getValue();
    }

    private final void getPhotoPendant() {
        getViewModel().getPhotoPendant(new Function1<SelectedComponentsBean, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.MeFragment$getPhotoPendant$1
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
                FragmentMeBinding binding;
                String str;
                binding = MeFragment.this.getBinding();
                ImageBoxView imageBoxView = binding.ivIcon;
                if (selectedComponentsBean == null || (str = selectedComponentsBean.getContent()) == null) {
                    str = "";
                }
                imageBoxView.setBorderImageUrl(str);
            }
        }, new Function1<String, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.MeFragment$getPhotoPendant$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable String str) {
                FragmentMeBinding binding;
                binding = MeFragment.this.getBinding();
                binding.ivIcon.setBorderImageUrl("");
            }
        });
    }

    private final void getUserData() {
        getMBannerViewModel().requestBanner(15, new Function2<List<? extends BannerBean>, Integer, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.MeFragment$getUserData$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends BannerBean> list, Integer num) {
                invoke(list, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull List<? extends BannerBean> list, int i) {
                FragmentMeBinding binding;
                BannerExposureTracker bannerExposureTracker;
                FragmentMeBinding binding2;
                Intrinsics.checkNotNullParameter(list, "list");
                binding = MeFragment.this.getBinding();
                Banner userBanner = binding.userBanner;
                Intrinsics.checkNotNullExpressionValue(userBanner, "userBanner");
                ViewExtKt.visible(userBanner);
                bannerExposureTracker = MeFragment.this.exposureTracker;
                bannerExposureTracker.markExposed("me", String.valueOf(list.get(0).getId()));
                EventTrackingManager.statistics$default(EventTrackingManager.INSTANCE, TrackingModelId.ME, MeTab.ME_BANNER_EXPOSURE.getModelType() + list.get(0).getId(), null, 4, null);
                binding2 = MeFragment.this.getBinding();
                binding2.userBanner.setDatas(list);
            }
        }, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.MeFragment$getUserData$2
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
                FragmentMeBinding binding;
                binding = MeFragment.this.getBinding();
                Banner userBanner = binding.userBanner;
                Intrinsics.checkNotNullExpressionValue(userBanner, "userBanner");
                ViewExtKt.gone(userBanner);
            }
        });
        getViewModel().getUserData(new Function1<String, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.MeFragment$getUserData$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable String str) {
                MeFragment.this.dismissLoadingDialog();
            }
        }, new Function3<Integer, String, String, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.MeFragment$getUserData$4
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str, String str2) {
                invoke(num.intValue(), str, str2);
                return Unit.INSTANCE;
            }

            public final void invoke(int i, @Nullable String str, @Nullable String str2) {
                if (i == 10168) {
                    Context requireContext = MeFragment.this.requireContext();
                    Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                    new MessageDialog.Builder(requireContext).setTitle("提示").setMessage(str).setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.MeFragment$getUserData$4.1
                        @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                        public void onCancel(@Nullable BaseDialog baseDialog) {
                            MessageDialog.OnListener.DefaultImpls.onCancel(this, baseDialog);
                        }

                        @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                        public void onConfirm(@Nullable BaseDialog dialog) {
                        }
                    });
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HomeViewModel getViewModel() {
        return (HomeViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Permissions(requestCode = {"用于读取二维码信息"}, value = {Permission.CAMERA})
    @AopKeep
    public final void ivScan() {
        if (this.ivScan$$85e1600167cab601ace45318084c9717$$AndroidAOPField == null) {
            synchronized (this) {
                if (this.ivScan$$85e1600167cab601ace45318084c9717$$AndroidAOPField == null) {
                    AndroidAopJoinPoint androidAopJoinPoint = new AndroidAopJoinPoint("com_zjwh_android_wh_physicalfitness_mvi_home_fragment_MeFragment$Invokea090e5909c93412d37934276126cf7c9", MeFragment.class, "ivScan", "ivScan$$85e1600167cab601ace45318084c9717$$AndroidAOP", false, this);
                    androidAopJoinPoint.setCutMatchClassNames(new String[0]);
                    androidAopJoinPoint.setArgClasses(new Class[0]);
                    androidAopJoinPoint.setParamNames(new String[0]);
                    androidAopJoinPoint.setReturnClass(Void.TYPE);
                    androidAopJoinPoint.setInvokeMethod(new Invokea090e5909c93412d37934276126cf7c9(), false);
                    this.ivScan$$85e1600167cab601ace45318084c9717$$AndroidAOPField = androidAopJoinPoint;
                }
            }
        }
        this.ivScan$$85e1600167cab601ace45318084c9717$$AndroidAOPField.joinPointExecute(null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadAssetView() {
        LuAssetServer.getInstance().loadAssetView(this, getBinding().luContentView, EntryOnePay.INSTANCE.getLuEncryptData(), new AuthorizeCallBack() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.MeFragment$loadAssetView$1
            @Override // com.lufunds.sdk.asset.impl.AuthorizeCallBack
            public void authorize(@Nullable AuthorizeInnerCallback callback) {
                if (EntryOnePay.luIsAuth) {
                    if (callback != null) {
                        callback.onAuthorize(true);
                    }
                } else if (callback != null) {
                    EntryOnePay entryOnePay = EntryOnePay.INSTANCE;
                    Context requireContext = MeFragment.this.requireContext();
                    Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                    entryOnePay.showPrivateDialog(requireContext);
                }
            }

            @Override // com.lufunds.sdk.asset.impl.AuthorizeCallBack
            public void initInner(@Nullable AuthorizeInnerCallback callback) {
                EntryOnePay.INSTANCE.setAuthorizeInnerCallback(callback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadData$lambda$2(MeFragment this$0, RefreshLayout it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.getPhotoPendant();
        this$0.getUserData();
        this$0.sportTypeList();
        this$0.getBinding().meSmart.finishRefresh(3000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setUserExtendedData(BaseExtendedInfoEntity baseExtendedInfoEntity) {
        FragmentMeBinding binding = getBinding();
        if (baseExtendedInfoEntity.getHeadPendantUrl() != null) {
            binding.ivIcon.setBorderImageUrl(baseExtendedInfoEntity.getHeadPendantUrl());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setUserInfo(BaseUserInfoEntity baseUserInfoEntity) {
        FragmentMeBinding binding = getBinding();
        int i = baseUserInfoEntity.getGender() == Constant.getFemale() ? R.drawable.avatar_male_2 : R.drawable.avatar_male_3;
        binding.ivIcon.setErrorResId(i);
        ImageBoxView imageBoxView = binding.ivIcon;
        String icon = baseUserInfoEntity.getIcon();
        int length = icon.length();
        Object obj = icon;
        if (length == 0) {
            obj = Integer.valueOf(i);
        }
        imageBoxView.setImageUrl(obj);
        binding.userInfoIdCard.setText("ID: " + getViewModel().getMUId());
        String nickname = UserManager.getInstance().getUserInfo().getNickname();
        SmartTextView smartTextView = binding.tvName;
        if (nickname.length() == 0) {
            nickname = baseUserInfoEntity.getName();
        }
        smartTextView.setText(nickname);
        UserInfo userInfo = UserManager.getInstance().getUserInfo();
        userInfo.setIcon(baseUserInfoEntity.getIcon());
        userInfo.setPsign(baseUserInfoEntity.getPerSign());
        userInfo.setNickname(baseUserInfoEntity.getName());
        boolean isPrivilegeUser = UserManager.getInstance().getUserInfo().isPrivilegeUser();
        TextView textView = binding.tvVipTime;
        DateUtil dateUtil = DateUtil.INSTANCE;
        textView.setText((CharSequence) AppExtendKt.go(TuplesKt.to("您的会员有效期" + dateUtil.getYYMMSS().format(Long.valueOf(UserManager.getInstance().getUserInfo().getStartTime())) + "至" + dateUtil.getYYMMSS().format(Long.valueOf(UserManager.getInstance().getUserInfo().getEndTime())), "开通畅享会员专属权益"), isPrivilegeUser));
        binding.ivVipIcon.setImageResource(((Number) AppExtendKt.go(TuplesKt.to(Integer.valueOf(R.drawable.vip_icon_premium), Integer.valueOf(R.drawable.vip_icon_premium_no)), isPrivilegeUser)).intValue());
        binding.userVipLayout.setOnClickListener(new View.OnClickListener() { // from class: u80
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MeFragment.setUserInfo$lambda$7$lambda$6(MeFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUserInfo$lambda$7$lambda$6(MeFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        VipPayActivity.Companion companion = VipPayActivity.INSTANCE;
        FragmentActivity requireActivity = this$0.requireActivity();
        Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
        companion.start(requireActivity, this$0.getString(R.string.vip_member_center));
        EventTrackingManager.statistics$default(EventTrackingManager.INSTANCE, TrackingModelEnum.ME.getModelId(), MeTab.ME_VIP_ENTRANCE_CLICK.getModelType(), null, 4, null);
    }

    private final void sportTypeList() {
        getViewModel().requestTopList(new Function1<List<MineFragmentListBean>, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.MeFragment$sportTypeList$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<MineFragmentListBean> list) {
                invoke2(list);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull List<MineFragmentListBean> list) {
                UserModuleListAdapter userModuleListAdapter;
                Intrinsics.checkNotNullParameter(list, "list");
                if (UserManager.getInstance().isTourist()) {
                    return;
                }
                userModuleListAdapter = MeFragment.this.adapterTypeBottom;
                userModuleListAdapter.setList(list);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackBannerExposure(int position, BannerBean data) {
        if (this.exposureTracker.shouldTrackExposure("me", String.valueOf(data.getId()))) {
            this.exposureTracker.markExposed("me", String.valueOf(data.getId()));
            EventTrackingManager.statistics$default(EventTrackingManager.INSTANCE, TrackingModelId.ME, MeTab.ME_BANNER_EXPOSURE.getModelType() + data.getId(), null, 4, null);
            AppExtendKt.log("发送曝光埋点" + data.getId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateRunCampus(String runCampus) {
        if (!StringsKt.contains$default((CharSequence) runCampus, (CharSequence) PPSLabelView.Code, false, 2, (Object) null)) {
            getBinding().tvCampus.setText("");
            getBinding().tvSchoolName.setText(runCampus);
            return;
        }
        List split$default = StringsKt.split$default((CharSequence) runCampus, new String[]{PPSLabelView.Code}, false, 0, 6, (Object) null);
        if (!split$default.isEmpty()) {
            getBinding().tvSchoolName.setText((CharSequence) split$default.get(0));
            if (((CharSequence) split$default.get(1)).length() > 0) {
                getBinding().tvCampus.setText((CharSequence) split$default.get(1));
            } else {
                getBinding().tvCampus.setText("");
            }
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void initView() {
        ImmersionBar.setTitleBar(this, getBinding().tbSportTitleContent);
        getBinding().ivIcon.setInteriorDp(70);
        getBinding().userBanner.setAdapter(this.mBannerAdapter);
        getBinding().userBanner.setBannerGalleryEffect(8, 8, 1.0f);
        getBinding().userBanner.addBannerLifecycleObserver(this);
        getBinding().userFunctionTop.setAdapter(this.adapterTypeBottom);
        getBinding().userFunctionTop.addItemDecoration(new BaseItemDecoration(DensityUtil.dip2px(12.0f), 0, 0, 0, 0, false, false, 126, null));
        getViewModel().getMHomePageBaseUserInfo().observe(requireActivity(), new MeFragment$sam$androidx_lifecycle_Observer$0(new Function1<BaseUserInfoEntity, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.MeFragment$initView$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseUserInfoEntity baseUserInfoEntity) {
                invoke2(baseUserInfoEntity);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable BaseUserInfoEntity baseUserInfoEntity) {
                if (baseUserInfoEntity != null) {
                    MeFragment.this.setUserInfo(baseUserInfoEntity);
                }
            }
        }));
        getViewModel().getMHomePageHeadInfoBean().observe(requireActivity(), new MeFragment$sam$androidx_lifecycle_Observer$0(new Function1<BaseExtendedInfoEntity, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.MeFragment$initView$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseExtendedInfoEntity baseExtendedInfoEntity) {
                invoke2(baseExtendedInfoEntity);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable BaseExtendedInfoEntity baseExtendedInfoEntity) {
                if (baseExtendedInfoEntity != null) {
                    MeFragment.this.setUserExtendedData(baseExtendedInfoEntity);
                }
            }
        }));
        HomeActivity.INSTANCE.getChangeCampus().observe(getViewLifecycleOwner(), new MeFragment$sam$androidx_lifecycle_Observer$0(new Function1<Pair<? extends String, ? extends Integer>, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.MeFragment$initView$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends String, ? extends Integer> pair) {
                invoke2((Pair<String, Integer>) pair);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Pair<String, Integer> pair) {
                if (pair != null) {
                    MeFragment meFragment = MeFragment.this;
                    CacheDataUtils.clearGeoFenceCache();
                    String first = pair.getFirst();
                    SPUtils.setParam(SpKey.SP_KEY_RUN_CAMPUS, first);
                    SPUtils.setParam(SpKey.SP_KEY_RUN_UNID, pair.getSecond());
                    if (first != null) {
                        meFragment.updateRunCampus(first);
                    }
                }
            }
        }));
        FlowKt.launchIn(FlowKt.onEach(DataStoreUtils.INSTANCE.getData("PRIVILEGE_BUY_CONFIG_KEY", Boolean.TRUE), new MeFragment$initView$4(this, null)), LifecycleOwnerKt.getLifecycleScope(this));
    }

    @AopKeep
    public final void ivScan$$85e1600167cab601ace45318084c9717$$AndroidAOP() {
        EventTrackingManager.statistics$default(EventTrackingManager.INSTANCE, TrackingModelEnum.ME.getModelId(), MeTab.ME_SETTING.getModelType(), null, 4, null);
        ScanActivity.Companion companion = ScanActivity.INSTANCE;
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        companion.launch(requireContext);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void loadData() {
        FragmentMeBinding binding = getBinding();
        TextView textView = binding.tvSchoolName;
        String runCampus = CacheDataUtils.getRunCampus();
        Intrinsics.checkNotNullExpressionValue(runCampus, "getRunCampus(...)");
        String str = "";
        if (StringsKt.contains$default((CharSequence) runCampus, (CharSequence) PPSLabelView.Code, false, 2, (Object) null)) {
            String runCampus2 = CacheDataUtils.getRunCampus();
            Intrinsics.checkNotNullExpressionValue(runCampus2, "getRunCampus(...)");
            List split$default = StringsKt.split$default((CharSequence) runCampus2, new String[]{PPSLabelView.Code}, false, 0, 6, (Object) null);
            if (((CharSequence) split$default.get(1)).length() > 0) {
                binding.tvCampus.setText((CharSequence) split$default.get(1));
            } else {
                binding.tvCampus.setText("");
            }
            if (!split$default.isEmpty()) {
                str = (String) split$default.get(0);
            }
        } else {
            binding.tvCampus.setText("");
            str = CacheDataUtils.getRunCampus();
        }
        textView.setText(str);
        if (UserManager.getInstance().isTourist()) {
            Group bindingSchool = binding.bindingSchool;
            Intrinsics.checkNotNullExpressionValue(bindingSchool, "bindingSchool");
            bindingSchool.setVisibility(8);
            Group noSchool = binding.noSchool;
            Intrinsics.checkNotNullExpressionValue(noSchool, "noSchool");
            ViewExtKt.visible(noSchool);
        } else {
            Group bindingSchool2 = binding.bindingSchool;
            Intrinsics.checkNotNullExpressionValue(bindingSchool2, "bindingSchool");
            bindingSchool2.setVisibility(0);
            Group noSchool2 = binding.noSchool;
            Intrinsics.checkNotNullExpressionValue(noSchool2, "noSchool");
            ViewExtKt.gone(noSchool2);
        }
        binding.userInfoIdCard.setText("ID: " + UserManager.getInstance().getUId());
        FrameLayout itemSportRecords = binding.itemSportRecords;
        Intrinsics.checkNotNullExpressionValue(itemSportRecords, "itemSportRecords");
        AppExtendKt.setOnClickListen$default(itemSportRecords, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.MeFragment$loadData$1$1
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
                MeFragment.this.startActivity(new Intent(MeFragment.this.requireContext(), (Class<?>) ExerciseLogActivity.class));
            }
        }, 1, null);
        AppCompatImageView ivSetting = binding.ivSetting;
        Intrinsics.checkNotNullExpressionValue(ivSetting, "ivSetting");
        AppExtendKt.setOnClickListen$default(ivSetting, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.MeFragment$loadData$1$2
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
                EventTrackingManager.statistics$default(EventTrackingManager.INSTANCE, TrackingModelEnum.ME.getModelId(), MeTab.ME_SETTING.getModelType(), null, 4, null);
                MeFragment.this.startActivity(new Intent(MeFragment.this.requireContext(), (Class<?>) SettingActivity.class));
            }
        }, 1, null);
        LinearLayout userInfo = binding.userInfo;
        Intrinsics.checkNotNullExpressionValue(userInfo, "userInfo");
        AppExtendKt.setOnClickListen$default(userInfo, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.MeFragment$loadData$1$3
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
                HomeViewModel viewModel;
                EventTrackingManager.statistics$default(EventTrackingManager.INSTANCE, TrackingModelEnum.ME.getModelId(), MeTab.ME_USER_INFO_CLICK.getModelType(), null, 4, null);
                UserInfoActivity.Companion companion = UserInfoActivity.INSTANCE;
                FragmentActivity requireActivity = MeFragment.this.requireActivity();
                Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
                viewModel = MeFragment.this.getViewModel();
                companion.start(requireActivity, viewModel.getMUId());
            }
        }, 1, null);
        AppCompatImageView ivService = getBinding().ivService;
        Intrinsics.checkNotNullExpressionValue(ivService, "ivService");
        AppExtendKt.setOnClickListen$default(ivService, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.MeFragment$loadData$1$4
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
                ContractUsActivity.Companion companion = ContractUsActivity.INSTANCE;
                FragmentActivity requireActivity = MeFragment.this.requireActivity();
                Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
                companion.start(requireActivity);
            }
        }, 1, null);
        AppCompatImageView ivScan = getBinding().ivScan;
        Intrinsics.checkNotNullExpressionValue(ivScan, "ivScan");
        AppExtendKt.setOnClickListen$default(ivScan, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.MeFragment$loadData$1$5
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
                MeFragment.this.ivScan();
            }
        }, 1, null);
        TextView tvUnboundSchool = getBinding().tvUnboundSchool;
        Intrinsics.checkNotNullExpressionValue(tvUnboundSchool, "tvUnboundSchool");
        AppExtendKt.setOnClickListen$default(tvUnboundSchool, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.MeFragment$loadData$1$6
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
                BindAccountActivity.Companion companion = BindAccountActivity.INSTANCE;
                FragmentActivity requireActivity = MeFragment.this.requireActivity();
                Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
                companion.start(requireActivity, true, false);
            }
        }, 1, null);
        TextViewDrawable userInfoIdCard = getBinding().userInfoIdCard;
        Intrinsics.checkNotNullExpressionValue(userInfoIdCard, "userInfoIdCard");
        AppExtendKt.setOnClickListen$default(userInfoIdCard, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.MeFragment$loadData$1$7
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
                EventTrackingManager.statistics$default(EventTrackingManager.INSTANCE, TrackingModelEnum.ME.getModelId(), MeTab.ME_QRCODE.getModelType(), null, 4, null);
                QRCodeActivity.Companion companion = QRCodeActivity.INSTANCE;
                FragmentActivity requireActivity = MeFragment.this.requireActivity();
                Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
                companion.start(requireActivity);
            }
        }, 1, null);
        ImageBoxView ivIcon = getBinding().ivIcon;
        Intrinsics.checkNotNullExpressionValue(ivIcon, "ivIcon");
        AppExtendKt.setOnClickListen$default(ivIcon, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.MeFragment$loadData$1$8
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
                HomeViewModel viewModel;
                EventTrackingManager.statistics$default(EventTrackingManager.INSTANCE, TrackingModelEnum.ME.getModelId(), MeTab.ME_AVATAR_CLICK.getModelType(), null, 4, null);
                HeadImgViewerBoxActivity.Companion companion = HeadImgViewerBoxActivity.INSTANCE;
                FragmentActivity requireActivity = MeFragment.this.requireActivity();
                Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
                viewModel = MeFragment.this.getViewModel();
                BaseUserInfoEntity value = viewModel.getMHomePageBaseUserInfo().getValue();
                companion.start(requireActivity, value != null ? value.getIcon() : null, true);
            }
        }, 1, null);
        TextView tvCampus = getBinding().tvCampus;
        Intrinsics.checkNotNullExpressionValue(tvCampus, "tvCampus");
        ImageView schoolToggleGreen = getBinding().schoolToggleGreen;
        Intrinsics.checkNotNullExpressionValue(schoolToggleGreen, "schoolToggleGreen");
        TextView tvSchoolName = getBinding().tvSchoolName;
        Intrinsics.checkNotNullExpressionValue(tvSchoolName, "tvSchoolName");
        Iterator it = CollectionsKt.arrayListOf(tvCampus, schoolToggleGreen, tvSchoolName).iterator();
        while (it.hasNext()) {
            AppExtendKt.setOnClickListen$default((View) it.next(), 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.MeFragment$loadData$1$9$1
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
                    ChangeMyCampusActivity.Companion companion = ChangeMyCampusActivity.INSTANCE;
                    FragmentActivity requireActivity = MeFragment.this.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
                    companion.start(requireActivity);
                }
            }, 1, null);
        }
        getBinding().meSmart.setEnableLoadMore(false);
        getBinding().meSmart.setOnRefreshListener(new OnRefreshListener() { // from class: t80
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                MeFragment.loadData$lambda$2(MeFragment.this, refreshLayout);
            }
        });
        getBinding().userBanner.addOnPageChangeListener(new OnPageChangeListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.fragment.MeFragment$loadData$3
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
                bannerImageAdapter = MeFragment.this.mBannerAdapter;
                int realPosition = bannerImageAdapter.getRealPosition(position);
                MeFragment meFragment = MeFragment.this;
                bannerImageAdapter2 = meFragment.mBannerAdapter;
                BannerBean data = bannerImageAdapter2.getData(realPosition);
                Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
                meFragment.trackBannerExposure(realPosition, data);
            }
        });
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        EventTrackingManager.statistics$default(EventTrackingManager.INSTANCE, TrackingModelId.ME, MeTab.ME_EXPOSURE.getModelType(), null, 4, null);
        if (isHidden()) {
            return;
        }
        getPhotoPendant();
        getUserData();
        if (this.isOpenPlugin) {
            this.isOpenPlugin = false;
            sportTypeList();
            getLuEncryptData();
        } else {
            AuthorizeInnerCallback authorizeInnerCallback = EntryOnePay.INSTANCE.getAuthorizeInnerCallback();
            if (authorizeInnerCallback != null) {
                authorizeInnerCallback.refresh();
            }
        }
    }
}
