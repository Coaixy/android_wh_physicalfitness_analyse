package com.zjwh.android_wh_physicalfitness.mvi.me;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.gtups.sdk.core.ErrorCode;
import com.hjq.bar.TitleBar;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityHeadImgviewerBoxBinding;
import com.zjwh.android_wh_physicalfitness.mvi.me.box.HeadImgViewerBoxFragment;
import com.zjwh.android_wh_physicalfitness.mvi.me.box.IndividuationBottomFragment;
import com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.HeadImgViewerBoxViewModel;
import java.io.File;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 -2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002-.B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0005H\u0002J\b\u0010\u001c\u001a\u00020\u001aH\u0014J\b\u0010\u001d\u001a\u00020\u001aH\u0002J\b\u0010\u001e\u001a\u00020\u001aH\u0014J\u0010\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0005H\u0002J\"\u0010 \u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00052\b\u0010#\u001a\u0004\u0018\u00010$H\u0015J\u0012\u0010%\u001a\u00020\u001a2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\u0010\u0010(\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u0005H\u0002J\u0010\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020,H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R!\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0016\u0010\u0017¨\u0006/"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/HeadImgViewerBoxActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityHeadImgviewerBoxBinding;", "()V", "currentTabIndex", "", "headImgViewerBoxFragment", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/box/HeadImgViewerBoxFragment;", "individuationBottomFragment", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/box/IndividuationBottomFragment;", "mImgPath", "", "tabViews", "", "Landroid/widget/TextView;", "getTabViews", "()Ljava/util/List;", "tabViews$delegate", "Lkotlin/Lazy;", "tabWidth", "viewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/HeadImgViewerBoxViewModel;", "getViewModel", "()Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/HeadImgViewerBoxViewModel;", "viewModel$delegate", "changeTab", "", "tabIndex", a.c, "initSlidingIndicator", "initView", "loadContentForTab", "onActivityResult", "requestCode", ErrorCode.RESULT_CODE, "data", "Landroid/content/Intent;", "onRightClick", "titleBar", "Lcom/hjq/bar/TitleBar;", "updateTabStates", "selectedIndex", "uploadFile", "file", "Ljava/io/File;", "Companion", "ViewPagerAdapter", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHeadImgViewerBoxActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeadImgViewerBoxActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/HeadImgViewerBoxActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,298:1\n75#2,13:299\n1864#3,3:312\n1#4:315\n*S KotlinDebug\n*F\n+ 1 HeadImgViewerBoxActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/HeadImgViewerBoxActivity\n*L\n47#1:299,13\n166#1:312,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class HeadImgViewerBoxActivity extends BaseActivity<ActivityHeadImgviewerBoxBinding> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String EXTRA_IMAGE_PATHS = "extra_image_paths";

    @NotNull
    private static final String EXTRA_IS_MYSELF = "extra_is_myself";
    private int currentTabIndex;

    @Nullable
    private HeadImgViewerBoxFragment headImgViewerBoxFragment;

    @Nullable
    private IndividuationBottomFragment individuationBottomFragment;

    @Nullable
    private String mImgPath;

    /* renamed from: tabViews$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy tabViews = LazyKt.lazy(new Function0<List<? extends TextView>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.HeadImgViewerBoxActivity$tabViews$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final List<? extends TextView> invoke() {
            ActivityHeadImgviewerBoxBinding binding;
            ActivityHeadImgviewerBoxBinding binding2;
            binding = HeadImgViewerBoxActivity.this.getBinding();
            TextView textView = binding.themeItemTypeHeadTv;
            binding2 = HeadImgViewerBoxActivity.this.getBinding();
            return CollectionsKt.listOf((Object[]) new TextView[]{textView, binding2.themeItemTypeThemeTv});
        }
    });
    private int tabWidth;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/HeadImgViewerBoxActivity$Companion;", "", "()V", "EXTRA_IMAGE_PATHS", "", "EXTRA_IS_MYSELF", "start", "", "activity", "Landroid/app/Activity;", "imagePaths", "isMySelf", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final native void start(@NotNull Activity activity, @Nullable String imagePaths, boolean isMySelf);

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H\u0016¨\u0006\n"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/HeadImgViewerBoxActivity$ViewPagerAdapter;", "Landroidx/fragment/app/FragmentPagerAdapter;", "fm", "Landroidx/fragment/app/FragmentManager;", "(Lcom/zjwh/android_wh_physicalfitness/mvi/me/HeadImgViewerBoxActivity;Landroidx/fragment/app/FragmentManager;)V", "getCount", "", "getItem", "Landroidx/fragment/app/Fragment;", "position", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class ViewPagerAdapter extends FragmentPagerAdapter {
        final /* synthetic */ HeadImgViewerBoxActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewPagerAdapter(@NotNull HeadImgViewerBoxActivity headImgViewerBoxActivity, FragmentManager fm) {
            super(fm, 1);
            Intrinsics.checkNotNullParameter(fm, "fm");
            this.this$0 = headImgViewerBoxActivity;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return 2;
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter
        @NotNull
        public Fragment getItem(int position) {
            if (this.this$0.headImgViewerBoxFragment == null) {
                this.this$0.headImgViewerBoxFragment = new HeadImgViewerBoxFragment();
            }
            if (this.this$0.individuationBottomFragment == null) {
                this.this$0.individuationBottomFragment = new IndividuationBottomFragment();
            }
            if (position == 0) {
                HeadImgViewerBoxFragment headImgViewerBoxFragment = this.this$0.headImgViewerBoxFragment;
                Intrinsics.checkNotNull(headImgViewerBoxFragment);
                return headImgViewerBoxFragment;
            }
            if (position != 1) {
                HeadImgViewerBoxFragment headImgViewerBoxFragment2 = this.this$0.headImgViewerBoxFragment;
                Intrinsics.checkNotNull(headImgViewerBoxFragment2);
                return headImgViewerBoxFragment2;
            }
            IndividuationBottomFragment individuationBottomFragment = this.this$0.individuationBottomFragment;
            Intrinsics.checkNotNull(individuationBottomFragment);
            return individuationBottomFragment;
        }
    }

    public HeadImgViewerBoxActivity() {
        final Function0 function0 = null;
        this.viewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(HeadImgViewerBoxViewModel.class), new Function0<ViewModelStore>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.HeadImgViewerBoxActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                return ComponentActivity.this.getViewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.HeadImgViewerBoxActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelProvider.Factory invoke() {
                return ComponentActivity.this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.HeadImgViewerBoxActivity$special$$inlined$viewModels$default$3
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
                return (function02 == null || (creationExtras = (CreationExtras) function02.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : creationExtras;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native void changeTab(int tabIndex);

    private final native List<TextView> getTabViews();

    private final native HeadImgViewerBoxViewModel getViewModel();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initData$lambda$1(HeadImgViewerBoxActivity headImgViewerBoxActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void initSlidingIndicator();

    private final native void loadContentForTab(int tabIndex);

    private final native void updateTabStates(int selectedIndex);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void uploadFile(File file);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    @Deprecated(message = "Deprecated in Java", replaceWith = @ReplaceWith(expression = "super.onActivityResult(requestCode, resultCode, data)", imports = {"com.zjwh.android_wh_physicalfitness.activity.common.BaseBindingActivity"}))
    public native void onActivityResult(int requestCode, int resultCode, @Nullable Intent data);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction, com.hjq.bar.OnTitleBarListener
    public native void onRightClick(@Nullable TitleBar titleBar);
}
