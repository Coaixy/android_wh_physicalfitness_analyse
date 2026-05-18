package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.databinding.DialogSportRingBinding;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.view.dialog.SportRingDialog;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/SportRingDialog;", "", "()V", "Builder", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SportRingDialog {

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\fJ\u000e\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\fJ\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\fR\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/SportRingDialog$Builder;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$Builder;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "binding", "Lcom/zjwh/android_wh_physicalfitness/databinding/DialogSportRingBinding;", "getBinding", "()Lcom/zjwh/android_wh_physicalfitness/databinding/DialogSportRingBinding;", "binding$delegate", "Lkotlin/Lazy;", "indoorExerciseProgress", "", "morningRunProgress", "outdoorRunProgress", "setIndoorExerciseProgress", "", NotificationCompat.CATEGORY_PROGRESS, "setMorningRunProgress", "setOutdoorRunProgress", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSportRingDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportRingDialog.kt\ncom/zjwh/android_wh_physicalfitness/view/dialog/SportRingDialog$Builder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,72:1\n256#2,2:73\n256#2,2:75\n256#2,2:77\n*S KotlinDebug\n*F\n+ 1 SportRingDialog.kt\ncom/zjwh/android_wh_physicalfitness/view/dialog/SportRingDialog$Builder\n*L\n50#1:73,2\n58#1:75,2\n66#1:77,2\n*E\n"})
    public static final class Builder extends BaseDialog.Builder<Builder> {

        /* renamed from: binding$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy binding;
        private float indoorExerciseProgress;
        private float morningRunProgress;
        private float outdoorRunProgress;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull final Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.binding = LazyKt.lazy(new Function0<DialogSportRingBinding>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SportRingDialog$Builder$binding$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final DialogSportRingBinding invoke() {
                    DialogSportRingBinding bind = DialogSportRingBinding.bind(LayoutInflater.from(context).inflate(R.layout.dialog_sport_ring, (ViewGroup) new FrameLayout(context), false));
                    Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
                    return bind;
                }
            });
            setContentView(getBinding().getRoot());
            DialogSportRingBinding binding = getBinding();
            binding.progressOutdoorRunning.setProgress(this.outdoorRunProgress);
            binding.progressOutdoorRunning.setMaxProgress(1.0f);
            float f = 100;
            binding.tvOutdoorRunning.setText(((int) (this.outdoorRunProgress * f)) + "%");
            binding.progressMorningRunning.setProgress(this.morningRunProgress);
            binding.progressMorningRunning.setMaxProgress(1.0f);
            binding.tvMorningRunning.setText(((int) (this.morningRunProgress * f)) + "%");
            binding.progressIndoorExercise.setProgress(this.indoorExerciseProgress);
            binding.progressIndoorExercise.setMaxProgress(1.0f);
            binding.tvIndoorExercise.setText(((int) (this.indoorExerciseProgress * f)) + "%");
            ImageView dialogClose = binding.dialogClose;
            Intrinsics.checkNotNullExpressionValue(dialogClose, "dialogClose");
            AppExtendKt.setOnClickListen$default(dialogClose, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SportRingDialog$Builder$1$1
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
                    SportRingDialog.Builder.this.dismiss();
                }
            }, 1, null);
        }

        private final DialogSportRingBinding getBinding() {
            return (DialogSportRingBinding) this.binding.getValue();
        }

        public final void setIndoorExerciseProgress(float progress) {
            this.indoorExerciseProgress = progress;
            ConstraintLayout layoutIndoorExercise = getBinding().layoutIndoorExercise;
            Intrinsics.checkNotNullExpressionValue(layoutIndoorExercise, "layoutIndoorExercise");
            layoutIndoorExercise.setVisibility(0);
            getBinding().progressIndoorExercise.setProgress(this.indoorExerciseProgress);
            getBinding().progressIndoorExercise.setMaxProgress(1.0f);
            getBinding().tvIndoorExercise.setText(((int) (this.indoorExerciseProgress * 100)) + "%");
        }

        public final void setMorningRunProgress(float progress) {
            this.morningRunProgress = progress;
            ConstraintLayout layoutMorningRunning = getBinding().layoutMorningRunning;
            Intrinsics.checkNotNullExpressionValue(layoutMorningRunning, "layoutMorningRunning");
            layoutMorningRunning.setVisibility(0);
            getBinding().progressMorningRunning.setProgress(this.morningRunProgress);
            getBinding().progressMorningRunning.setMaxProgress(1.0f);
            getBinding().tvMorningRunning.setText(((int) (this.morningRunProgress * 100)) + "%");
        }

        public final void setOutdoorRunProgress(float progress) {
            this.outdoorRunProgress = progress;
            ConstraintLayout layoutOutdoorRunning = getBinding().layoutOutdoorRunning;
            Intrinsics.checkNotNullExpressionValue(layoutOutdoorRunning, "layoutOutdoorRunning");
            layoutOutdoorRunning.setVisibility(0);
            getBinding().progressOutdoorRunning.setProgress(this.outdoorRunProgress);
            getBinding().progressOutdoorRunning.setMaxProgress(1.0f);
            getBinding().tvOutdoorRunning.setText(((int) (this.outdoorRunProgress * 100)) + "%");
        }
    }
}
