package com.zjwh.android_wh_physicalfitness.mvi.exam;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.ViewModelProvider;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityExamModuleBinding;
import com.zjwh.android_wh_physicalfitness.mvi.exam.viewmode.ExamModuleViewModel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0014J\b\u0010\f\u001a\u00020\u000bH\u0014J\b\u0010\r\u001a\u00020\u000bH\u0014R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/exam/ExamModuleActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityExamModuleBinding;", "()V", "viewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/exam/viewmode/ExamModuleViewModel;", "getViewModel", "()Lcom/zjwh/android_wh_physicalfitness/mvi/exam/viewmode/ExamModuleViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", a.c, "", "initView", "onResume", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExamModuleActivity extends BaseActivity<ActivityExamModuleBinding> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0<ExamModuleViewModel>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.exam.ExamModuleActivity$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ExamModuleViewModel invoke() {
            return (ExamModuleViewModel) new ViewModelProvider(ExamModuleActivity.this).get(ExamModuleViewModel.class);
        }
    });

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/exam/ExamModuleActivity$Companion;", "", "()V", "start", "", "context", "Landroid/content/Context;", "examId", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final native void start(@NotNull Context context, @NotNull String examId);

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native ExamModuleViewModel getViewModel();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initData$lambda$0(ExamModuleActivity examModuleActivity, RefreshLayout refreshLayout);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initData$lambda$1(ExamModuleActivity examModuleActivity, View view);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onResume();
}
