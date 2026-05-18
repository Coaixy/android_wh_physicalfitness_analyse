package com.zjwh.android_wh_physicalfitness.mvi.exam;

import android.content.Context;
import androidx.lifecycle.ViewModelProvider;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.adapter.ExamReadySimulateHistoryAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityExamReadyBinding;
import com.zjwh.android_wh_physicalfitness.entity.exam.ExamModuleBean;
import com.zjwh.android_wh_physicalfitness.mvi.exam.viewmode.ExamReadyViewModel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u000f\u001a\u00020\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u0010H\u0014J\b\u0010\u0012\u001a\u00020\u0010H\u0014J0\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0015H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/exam/ExamReadyActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityExamReadyBinding;", "()V", "adapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/ExamReadySimulateHistoryAdapter;", "getAdapter", "()Lcom/zjwh/android_wh_physicalfitness/adapter/ExamReadySimulateHistoryAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "viewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/exam/viewmode/ExamReadyViewModel;", "getViewModel", "()Lcom/zjwh/android_wh_physicalfitness/mvi/exam/viewmode/ExamReadyViewModel;", "viewModel$delegate", a.c, "", "initView", "onResume", "setExamDetail", "name", "", "date", "duration", "", "totalScore", "", "component", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExamReadyActivity extends BaseActivity<ActivityExamReadyBinding> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0<ExamReadyViewModel>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.exam.ExamReadyActivity$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ExamReadyViewModel invoke() {
            return (ExamReadyViewModel) new ViewModelProvider(ExamReadyActivity.this).get(ExamReadyViewModel.class);
        }
    });

    /* renamed from: adapter$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy adapter = LazyKt.lazy(new Function0<ExamReadySimulateHistoryAdapter>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.exam.ExamReadyActivity$adapter$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final native ExamReadySimulateHistoryAdapter invoke();
    });

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¨\u0006\r"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/exam/ExamReadyActivity$Companion;", "", "()V", "start", "", "context", "Landroid/content/Context;", "examId", "", "simulateDetail", "Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamModuleBean$MockExam;", "formalDetail", "Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamModuleBean$RealExam;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void start$default(Companion companion, Context context, int i, ExamModuleBean.MockExam mockExam, ExamModuleBean.RealExam realExam, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                mockExam = null;
            }
            if ((i2 & 8) != 0) {
                realExam = null;
            }
            companion.start(context, i, mockExam, realExam);
        }

        public final native void start(@NotNull Context context, int examId, @Nullable ExamModuleBean.MockExam simulateDetail, @Nullable ExamModuleBean.RealExam formalDetail);

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native ExamReadySimulateHistoryAdapter getAdapter();

    /* JADX INFO: Access modifiers changed from: private */
    public final native ExamReadyViewModel getViewModel();

    private final native void setExamDetail(String name, String date, long duration, int totalScore, String component);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onResume();
}
