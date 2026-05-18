package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.yfanads.android.adx.thirdpart.filedownload.model.FileDownloadModel;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.databinding.DialogSemesterTargetBinding;
import com.zjwh.android_wh_physicalfitness.httpmanager.CommonLiveBus;
import com.zjwh.android_wh_physicalfitness.mvi.ai.AiTaskListActivity;
import com.zjwh.android_wh_physicalfitness.mvi.home.SportProgressActivity;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.view.dialog.SemesterTargetDialog;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/SemesterTargetDialog;", "", "()V", "Builder", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SemesterTargetDialog {

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0004\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0006J\u001e\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u0006J\u001e\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u0006J\u001e\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u0006R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/SemesterTargetDialog$Builder;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$Builder;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "aiTaskName", "", "binding", "Lcom/zjwh/android_wh_physicalfitness/databinding/DialogSemesterTargetBinding;", "getBinding", "()Lcom/zjwh/android_wh_physicalfitness/databinding/DialogSemesterTargetBinding;", "binding$delegate", "Lkotlin/Lazy;", "indoorExerciseCurrent", "", "indoorExerciseTotal", "indoorExerciseUnit", "morningRunCurrent", "morningRunTotal", "morningRunUnit", "outdoorRunCurrent", "outdoorRunTotal", "outdoorRunUnit", "setAISportTaskName", "", "taskName", "setIndoorExerciseProgress", "current", FileDownloadModel.TOTAL, "unit", "setMorningRunProgress", "setOutdoorRunProgress", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSemesterTargetDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemesterTargetDialog.kt\ncom/zjwh/android_wh_physicalfitness/view/dialog/SemesterTargetDialog$Builder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,109:1\n256#2,2:110\n256#2,2:112\n256#2,2:114\n256#2,2:116\n*S KotlinDebug\n*F\n+ 1 SemesterTargetDialog.kt\ncom/zjwh/android_wh_physicalfitness/view/dialog/SemesterTargetDialog$Builder\n*L\n82#1:110,2\n91#1:112,2\n100#1:114,2\n106#1:116,2\n*E\n"})
    public static final class Builder extends BaseDialog.Builder<Builder> {

        @NotNull
        private String aiTaskName;

        /* renamed from: binding$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy binding;

        @NotNull
        private Number indoorExerciseCurrent;

        @NotNull
        private Number indoorExerciseTotal;

        @NotNull
        private String indoorExerciseUnit;

        @NotNull
        private Number morningRunCurrent;

        @NotNull
        private Number morningRunTotal;

        @NotNull
        private String morningRunUnit;

        @NotNull
        private Number outdoorRunCurrent;

        @NotNull
        private Number outdoorRunTotal;

        @NotNull
        private String outdoorRunUnit;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull final Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.binding = LazyKt.lazy(new Function0<DialogSemesterTargetBinding>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SemesterTargetDialog$Builder$binding$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final DialogSemesterTargetBinding invoke() {
                    DialogSemesterTargetBinding bind = DialogSemesterTargetBinding.bind(LayoutInflater.from(context).inflate(R.layout.dialog_semester_target, (ViewGroup) new FrameLayout(context), false));
                    Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
                    return bind;
                }
            });
            this.outdoorRunCurrent = 0;
            this.outdoorRunTotal = 0;
            this.outdoorRunUnit = "km";
            this.morningRunCurrent = 0;
            this.morningRunTotal = 0;
            this.morningRunUnit = "km";
            this.indoorExerciseCurrent = 0;
            this.indoorExerciseTotal = 0;
            this.indoorExerciseUnit = "次";
            this.aiTaskName = "";
            setContentView(getBinding().getRoot());
            DialogSemesterTargetBinding binding = getBinding();
            binding.tvOutdoorRunning.setText(this.outdoorRunCurrent + "/" + this.outdoorRunTotal);
            binding.tvOutdoorRunningUnit.setText(this.outdoorRunUnit);
            binding.tvMorningRunning.setText(this.morningRunCurrent + "/" + this.morningRunTotal);
            binding.tvMorningRunningUnit.setText(this.morningRunUnit);
            binding.tvIndoorExercise.setText(this.indoorExerciseCurrent + "/" + this.indoorExerciseTotal);
            binding.tvIndoorExerciseUnit.setText(this.indoorExerciseUnit);
            binding.tvAiSportUnit.setText(this.aiTaskName);
            ImageView dialogClose = binding.dialogClose;
            Intrinsics.checkNotNullExpressionValue(dialogClose, "dialogClose");
            AppExtendKt.setOnClickListen$default(dialogClose, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SemesterTargetDialog$Builder$1$1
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
                    SemesterTargetDialog.Builder.this.dismiss();
                }
            }, 1, null);
            ConstraintLayout layoutOutdoorRunning = binding.layoutOutdoorRunning;
            Intrinsics.checkNotNullExpressionValue(layoutOutdoorRunning, "layoutOutdoorRunning");
            AppExtendKt.setOnClickListen$default(layoutOutdoorRunning, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SemesterTargetDialog$Builder$1$2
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
                    Activity activity = SemesterTargetDialog.Builder.this.getActivity();
                    if (activity != null) {
                        SportProgressActivity.INSTANCE.start(activity);
                    }
                    SemesterTargetDialog.Builder.this.dismiss();
                }
            }, 1, null);
            ConstraintLayout layoutMorningRunning = binding.layoutMorningRunning;
            Intrinsics.checkNotNullExpressionValue(layoutMorningRunning, "layoutMorningRunning");
            AppExtendKt.setOnClickListen$default(layoutMorningRunning, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SemesterTargetDialog$Builder$1$3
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
                    Activity activity = SemesterTargetDialog.Builder.this.getActivity();
                    if (activity != null) {
                        SportProgressActivity.INSTANCE.start(activity);
                    }
                    SemesterTargetDialog.Builder.this.dismiss();
                }
            }, 1, null);
            ConstraintLayout layoutIndoorExercise = binding.layoutIndoorExercise;
            Intrinsics.checkNotNullExpressionValue(layoutIndoorExercise, "layoutIndoorExercise");
            AppExtendKt.setOnClickListen$default(layoutIndoorExercise, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SemesterTargetDialog$Builder$1$4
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
                    CommonLiveBus.INSTANCE.getSelectIndoorRun().postValue(1);
                    SemesterTargetDialog.Builder.this.dismiss();
                }
            }, 1, null);
            ConstraintLayout layoutAiSport = binding.layoutAiSport;
            Intrinsics.checkNotNullExpressionValue(layoutAiSport, "layoutAiSport");
            AppExtendKt.setOnClickListen$default(layoutAiSport, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SemesterTargetDialog$Builder$1$5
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
                    Activity activity = SemesterTargetDialog.Builder.this.getActivity();
                    if (activity != null) {
                        AiTaskListActivity.INSTANCE.start(activity);
                    }
                    SemesterTargetDialog.Builder.this.dismiss();
                }
            }, 1, null);
        }

        private final DialogSemesterTargetBinding getBinding() {
            return (DialogSemesterTargetBinding) this.binding.getValue();
        }

        public final void setAISportTaskName(@NotNull String taskName) {
            Intrinsics.checkNotNullParameter(taskName, "taskName");
            this.aiTaskName = taskName;
            getBinding().tvAiSportUnit.setText(taskName);
            ConstraintLayout layoutAiSport = getBinding().layoutAiSport;
            Intrinsics.checkNotNullExpressionValue(layoutAiSport, "layoutAiSport");
            layoutAiSport.setVisibility(0);
        }

        public final void setIndoorExerciseProgress(@NotNull Number current, @NotNull Number total, @NotNull String unit) {
            Intrinsics.checkNotNullParameter(current, "current");
            Intrinsics.checkNotNullParameter(total, "total");
            Intrinsics.checkNotNullParameter(unit, "unit");
            this.indoorExerciseCurrent = current;
            this.indoorExerciseTotal = total;
            this.indoorExerciseUnit = unit;
            getBinding().tvIndoorExercise.setText(current + "/" + total);
            getBinding().tvIndoorExerciseUnit.setText(unit);
            ConstraintLayout layoutIndoorExercise = getBinding().layoutIndoorExercise;
            Intrinsics.checkNotNullExpressionValue(layoutIndoorExercise, "layoutIndoorExercise");
            layoutIndoorExercise.setVisibility(0);
        }

        public final void setMorningRunProgress(@NotNull Number current, @NotNull Number total, @NotNull String unit) {
            Intrinsics.checkNotNullParameter(current, "current");
            Intrinsics.checkNotNullParameter(total, "total");
            Intrinsics.checkNotNullParameter(unit, "unit");
            this.morningRunCurrent = current;
            this.morningRunTotal = total;
            this.morningRunUnit = unit;
            getBinding().tvMorningRunning.setText(current + "/" + total);
            getBinding().tvMorningRunningUnit.setText(unit);
            ConstraintLayout layoutMorningRunning = getBinding().layoutMorningRunning;
            Intrinsics.checkNotNullExpressionValue(layoutMorningRunning, "layoutMorningRunning");
            layoutMorningRunning.setVisibility(0);
        }

        public final void setOutdoorRunProgress(@NotNull Number current, @NotNull Number total, @NotNull String unit) {
            Intrinsics.checkNotNullParameter(current, "current");
            Intrinsics.checkNotNullParameter(total, "total");
            Intrinsics.checkNotNullParameter(unit, "unit");
            this.outdoorRunCurrent = current;
            this.outdoorRunTotal = total;
            this.outdoorRunUnit = unit;
            getBinding().tvOutdoorRunning.setText(current + "/" + total);
            getBinding().tvOutdoorRunningUnit.setText(unit);
            ConstraintLayout layoutOutdoorRunning = getBinding().layoutOutdoorRunning;
            Intrinsics.checkNotNullExpressionValue(layoutOutdoorRunning, "layoutOutdoorRunning");
            layoutOutdoorRunning.setVisibility(0);
        }
    }
}
