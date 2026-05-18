package com.zjwh.android_wh_physicalfitness.mvi.exam;

import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.adapter.ExamAdapter;
import com.zjwh.android_wh_physicalfitness.adapter.ExamRecordAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityExamBinding;
import com.zjwh.android_wh_physicalfitness.mvi.exam.viewmode.ExamViewModel;
import com.zjwh.android_wh_physicalfitness.view.dialog.ExamUploadDialog;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001%B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010 \u001a\u00020!H\u0014J\b\u0010\"\u001a\u00020!H\u0014J\b\u0010#\u001a\u00020!H\u0016J\b\u0010$\u001a\u00020!H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR)\u0010\u000f\u001a\u0010\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\u00110\u00110\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\t\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\t\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\t\u001a\u0004\b\u001d\u0010\u001e¨\u0006&"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/exam/ExamActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityExamBinding;", "()V", "adapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/ExamAdapter;", "getAdapter", "()Lcom/zjwh/android_wh_physicalfitness/adapter/ExamAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "recordAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/ExamRecordAdapter;", "getRecordAdapter", "()Lcom/zjwh/android_wh_physicalfitness/adapter/ExamRecordAdapter;", "recordAdapter$delegate", "sheetBehavior", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "kotlin.jvm.PlatformType", "getSheetBehavior", "()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "sheetBehavior$delegate", "uploadDialog", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/ExamUploadDialog;", "getUploadDialog", "()Lcom/zjwh/android_wh_physicalfitness/view/dialog/ExamUploadDialog;", "uploadDialog$delegate", "viewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/exam/viewmode/ExamViewModel;", "getViewModel", "()Lcom/zjwh/android_wh_physicalfitness/mvi/exam/viewmode/ExamViewModel;", "viewModel$delegate", a.c, "", "initView", "onBackPressed", "showUploadFailDialog", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExamActivity extends BaseActivity<ActivityExamBinding> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0<ExamViewModel>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.exam.ExamActivity$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ExamViewModel invoke() {
            return (ExamViewModel) new ViewModelProvider(ExamActivity.this).get(ExamViewModel.class);
        }
    });

    /* renamed from: adapter$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy adapter = LazyKt.lazy(new Function0<ExamAdapter>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.exam.ExamActivity$adapter$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final native ExamAdapter invoke();
    });

    /* renamed from: recordAdapter$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy recordAdapter = LazyKt.lazy(new Function0<ExamRecordAdapter>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.exam.ExamActivity$recordAdapter$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final native ExamRecordAdapter invoke();
    });

    /* renamed from: sheetBehavior$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy sheetBehavior = LazyKt.lazy(new Function0<BottomSheetBehavior<ConstraintLayout>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.exam.ExamActivity$sheetBehavior$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final BottomSheetBehavior<ConstraintLayout> invoke() {
            ActivityExamBinding binding;
            binding = ExamActivity.this.getBinding();
            return BottomSheetBehavior.from(binding.clControl);
        }
    });

    /* renamed from: uploadDialog$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy uploadDialog = LazyKt.lazy(new Function0<ExamUploadDialog>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.exam.ExamActivity$uploadDialog$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final native ExamUploadDialog invoke();
    });

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b¨\u0006\n"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/exam/ExamActivity$Companion;", "", "()V", "start", "", "context", "Landroid/content/Context;", "examId", "", "examType", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final native void start(@NotNull Context context, int examId, int examType);

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native ExamAdapter getAdapter();

    /* JADX INFO: Access modifiers changed from: private */
    public final native ExamRecordAdapter getRecordAdapter();

    /* JADX INFO: Access modifiers changed from: private */
    public final native BottomSheetBehavior<ConstraintLayout> getSheetBehavior();

    /* JADX INFO: Access modifiers changed from: private */
    public final native ExamUploadDialog getUploadDialog();

    /* JADX INFO: Access modifiers changed from: private */
    public final native ExamViewModel getViewModel();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initData$lambda$4(ExamActivity examActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void onBackPressed$lambda$1(ExamActivity examActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void showUploadFailDialog();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void showUploadFailDialog$lambda$6(ExamActivity examActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void showUploadFailDialog$lambda$7(ExamActivity examActivity, View view);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public native void onBackPressed();
}
