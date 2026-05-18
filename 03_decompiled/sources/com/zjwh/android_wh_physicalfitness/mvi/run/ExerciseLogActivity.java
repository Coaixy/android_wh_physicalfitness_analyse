package com.zjwh.android_wh_physicalfitness.mvi.run;

import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.hjq.bar.TitleBar;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.adapter.SemesterListAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.common.BaseFragment;
import com.zjwh.android_wh_physicalfitness.common.FragmentPagerAdapter;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityExerciseLogBinding;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J\b\u0010\u001a\u001a\u00020\u0018H\u0014J\b\u0010\u001b\u001a\u00020\u0018H\u0002J\b\u0010\u001c\u001a\u00020\u0018H\u0014J\u0010\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J\b\u0010\u001e\u001a\u00020\u0018H\u0014J\u0012\u0010\u001f\u001a\u00020\u00182\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u0010\u0010\"\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0006\u0010\bR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R!\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\n\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/run/ExerciseLogActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityExerciseLogBinding;", "()V", "currentTabIndex", "", "isOpenDiana", "", "()Z", "isOpenDiana$delegate", "Lkotlin/Lazy;", "mDrawerAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/SemesterListAdapter;", "pagerAdapter", "Lcom/zjwh/android_wh_physicalfitness/common/FragmentPagerAdapter;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseFragment;", "tabViews", "", "Landroid/widget/TextView;", "getTabViews", "()Ljava/util/List;", "tabViews$delegate", "tabWidth", "changeTab", "", "tabIndex", a.c, "initSlidingIndicator", "initView", "loadContentForTab", "onDestroy", "onRightClick", "titleBar", "Lcom/hjq/bar/TitleBar;", "updateTabStates", "selectedIndex", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExerciseLogActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExerciseLogActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/run/ExerciseLogActivity\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,271:1\n256#2,2:272\n256#2,2:274\n1864#3,3:276\n*S KotlinDebug\n*F\n+ 1 ExerciseLogActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/run/ExerciseLogActivity\n*L\n69#1:272,2\n126#1:274,2\n219#1:276,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExerciseLogActivity extends BaseActivity<ActivityExerciseLogBinding> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private int currentTabIndex;

    @Nullable
    private SemesterListAdapter mDrawerAdapter;

    @Nullable
    private FragmentPagerAdapter<BaseFragment<?>> pagerAdapter;
    private int tabWidth;

    /* renamed from: isOpenDiana$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isOpenDiana = LazyKt.lazy(new Function0<Boolean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.ExerciseLogActivity$isOpenDiana$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final native Boolean invoke();
    });

    /* renamed from: tabViews$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy tabViews = LazyKt.lazy(new Function0<List<? extends TextView>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.ExerciseLogActivity$tabViews$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final List<? extends TextView> invoke() {
            boolean isOpenDiana;
            ActivityExerciseLogBinding binding;
            ActivityExerciseLogBinding binding2;
            ActivityExerciseLogBinding binding3;
            ActivityExerciseLogBinding binding4;
            ActivityExerciseLogBinding binding5;
            ActivityExerciseLogBinding binding6;
            ActivityExerciseLogBinding binding7;
            isOpenDiana = ExerciseLogActivity.this.isOpenDiana();
            if (!isOpenDiana) {
                binding = ExerciseLogActivity.this.getBinding();
                TextView textView = binding.tvOutdoorRunning;
                binding2 = ExerciseLogActivity.this.getBinding();
                TextView textView2 = binding2.tvAiSport;
                binding3 = ExerciseLogActivity.this.getBinding();
                return CollectionsKt.listOf((Object[]) new TextView[]{textView, textView2, binding3.tvIndoorExercise});
            }
            binding4 = ExerciseLogActivity.this.getBinding();
            TextView textView3 = binding4.tvOutdoorRunning;
            binding5 = ExerciseLogActivity.this.getBinding();
            TextView textView4 = binding5.tvAiSport;
            binding6 = ExerciseLogActivity.this.getBinding();
            TextView textView5 = binding6.tvIndoorExercise;
            binding7 = ExerciseLogActivity.this.getBinding();
            return CollectionsKt.listOf((Object[]) new TextView[]{textView3, textView4, textView5, binding7.tvAiExercise});
        }
    });

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/run/ExerciseLogActivity$Companion;", "", "()V", "start", "", "activity", "Landroid/app/Activity;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final native void start(@NotNull Activity activity);

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native void changeTab(int tabIndex);

    private final native List<TextView> getTabViews();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initData$lambda$7(ExerciseLogActivity exerciseLogActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void initSlidingIndicator();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initView$lambda$4(ExerciseLogActivity exerciseLogActivity, BaseQuickAdapter baseQuickAdapter, View view, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public final native boolean isOpenDiana();

    private final native void loadContentForTab(int tabIndex);

    private final native void updateTabStates(int selectedIndex);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onDestroy();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction, com.hjq.bar.OnTitleBarListener
    public native void onRightClick(@Nullable TitleBar titleBar);
}
