package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.animation.ValueAnimator;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import androidx.fragment.app.DialogFragment;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.databinding.DialogExerciseInfoBinding;
import com.zjwh.android_wh_physicalfitness.view.StarView;
import com.zjwh.android_wh_physicalfitness.view.dialog.ExerciseInfoDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Q\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t*\u0001\b\u0018\u0000  2\u00020\u0001:\u0002 !B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J&\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u001a\u001a\u00020\u0011H\u0016J\u001a\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u000e\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u000bJ\b\u0010\u001f\u001a\u00020\u0011H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\tR\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/ExerciseInfoDialog;", "Landroidx/fragment/app/DialogFragment;", "()V", "binding", "Lcom/zjwh/android_wh_physicalfitness/databinding/DialogExerciseInfoBinding;", "mAnimationHandler", "Landroid/os/Handler;", "mAnimationRunnable", "com/zjwh/android_wh_physicalfitness/view/dialog/ExerciseInfoDialog$mAnimationRunnable$1", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/ExerciseInfoDialog$mAnimationRunnable$1;", "mListener", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/ExerciseInfoDialog$OnOkClickListener;", "mStep", "", "starView", "Lcom/zjwh/android_wh_physicalfitness/view/StarView;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "onDestroy", "onViewCreated", "view", "setOnOkClickListener", br.f.s, "startDistanceChange", "Companion", "OnOkClickListener", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExerciseInfoDialog extends DialogFragment {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String EXTRA_STEP = "extra_step";
    private DialogExerciseInfoBinding binding;

    @Nullable
    private Handler mAnimationHandler = new Handler();

    @NotNull
    private ExerciseInfoDialog$mAnimationRunnable$1 mAnimationRunnable = new Runnable() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.ExerciseInfoDialog$mAnimationRunnable$1
        /* JADX WARN: Code restructure failed: missing block: B:21:0x004f, code lost:
        
            r0 = r3.this$0.mAnimationHandler;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0018, code lost:
        
            r0 = r3.this$0.starView;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                r3 = this;
                com.zjwh.android_wh_physicalfitness.view.dialog.ExerciseInfoDialog r0 = com.zjwh.android_wh_physicalfitness.view.dialog.ExerciseInfoDialog.this
                com.zjwh.android_wh_physicalfitness.view.StarView r0 = com.zjwh.android_wh_physicalfitness.view.dialog.ExerciseInfoDialog.access$getStarView$p(r0)
                if (r0 != 0) goto L9
                return
            L9:
                com.zjwh.android_wh_physicalfitness.view.dialog.ExerciseInfoDialog r0 = com.zjwh.android_wh_physicalfitness.view.dialog.ExerciseInfoDialog.this
                com.zjwh.android_wh_physicalfitness.view.StarView r0 = com.zjwh.android_wh_physicalfitness.view.dialog.ExerciseInfoDialog.access$getStarView$p(r0)
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                boolean r0 = r0.isRunning()
                if (r0 != 0) goto L23
                com.zjwh.android_wh_physicalfitness.view.dialog.ExerciseInfoDialog r0 = com.zjwh.android_wh_physicalfitness.view.dialog.ExerciseInfoDialog.this
                com.zjwh.android_wh_physicalfitness.view.StarView r0 = com.zjwh.android_wh_physicalfitness.view.dialog.ExerciseInfoDialog.access$getStarView$p(r0)
                if (r0 == 0) goto L23
                r0.start()
            L23:
                com.zjwh.android_wh_physicalfitness.view.dialog.ExerciseInfoDialog r0 = com.zjwh.android_wh_physicalfitness.view.dialog.ExerciseInfoDialog.this
                com.zjwh.android_wh_physicalfitness.view.StarView r0 = com.zjwh.android_wh_physicalfitness.view.dialog.ExerciseInfoDialog.access$getStarView$p(r0)
                if (r0 == 0) goto L30
                r1 = 10
                r0.addStars(r1)
            L30:
                com.zjwh.android_wh_physicalfitness.view.dialog.ExerciseInfoDialog r0 = com.zjwh.android_wh_physicalfitness.view.dialog.ExerciseInfoDialog.this
                android.os.Handler r0 = com.zjwh.android_wh_physicalfitness.view.dialog.ExerciseInfoDialog.access$getMAnimationHandler$p(r0)
                if (r0 == 0) goto L3d
                r1 = 200(0xc8, double:9.9E-322)
                r0.postDelayed(r3, r1)
            L3d:
                com.zjwh.android_wh_physicalfitness.view.dialog.ExerciseInfoDialog r0 = com.zjwh.android_wh_physicalfitness.view.dialog.ExerciseInfoDialog.this
                com.zjwh.android_wh_physicalfitness.view.StarView r0 = com.zjwh.android_wh_physicalfitness.view.dialog.ExerciseInfoDialog.access$getStarView$p(r0)
                if (r0 == 0) goto L4a
                int r0 = r0.getStarNums()
                goto L4b
            L4a:
                r0 = 0
            L4b:
                r1 = 30
                if (r0 < r1) goto L5b
                com.zjwh.android_wh_physicalfitness.view.dialog.ExerciseInfoDialog r0 = com.zjwh.android_wh_physicalfitness.view.dialog.ExerciseInfoDialog.this
                android.os.Handler r0 = com.zjwh.android_wh_physicalfitness.view.dialog.ExerciseInfoDialog.access$getMAnimationHandler$p(r0)
                if (r0 == 0) goto L5b
                r1 = 0
                r0.removeCallbacksAndMessages(r1)
            L5b:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.view.dialog.ExerciseInfoDialog$mAnimationRunnable$1.run():void");
        }
    };

    @Nullable
    private OnOkClickListener mListener;
    private int mStep;

    @Nullable
    private StarView starView;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/ExerciseInfoDialog$Companion;", "", "()V", "EXTRA_STEP", "", "newInstance", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/ExerciseInfoDialog;", "step", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ExerciseInfoDialog newInstance(int step) {
            ExerciseInfoDialog exerciseInfoDialog = new ExerciseInfoDialog();
            Bundle bundle = new Bundle();
            bundle.putInt(ExerciseInfoDialog.EXTRA_STEP, step);
            exerciseInfoDialog.setArguments(bundle);
            return exerciseInfoDialog;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/ExerciseInfoDialog$OnOkClickListener;", "", "onClick", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface OnOkClickListener {
        void onClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(ExerciseInfoDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        StarView starView = this$0.starView;
        if (starView != null) {
            starView.stop();
        }
        this$0.dismiss();
        OnOkClickListener onOkClickListener = this$0.mListener;
        if (onOkClickListener != null) {
            onOkClickListener.onClick();
        }
    }

    private final void startDistanceChange() {
        ValueAnimator ofInt = ValueAnimator.ofInt(0, this.mStep);
        ofInt.setDuration(1000L);
        ofInt.start();
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: wk
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ExerciseInfoDialog.startDistanceChange$lambda$2(ExerciseInfoDialog.this, valueAnimator);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startDistanceChange$lambda$2(ExerciseInfoDialog this$0, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int intValue = ((Integer) animatedValue).intValue();
        DialogExerciseInfoBinding dialogExerciseInfoBinding = this$0.binding;
        DialogExerciseInfoBinding dialogExerciseInfoBinding2 = null;
        if (dialogExerciseInfoBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogExerciseInfoBinding = null;
        }
        dialogExerciseInfoBinding.tvCurDis.setText(String.valueOf(intValue));
        if (intValue >= this$0.mStep) {
            DialogExerciseInfoBinding dialogExerciseInfoBinding3 = this$0.binding;
            if (dialogExerciseInfoBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogExerciseInfoBinding3 = null;
            }
            dialogExerciseInfoBinding3.tvOk.setAnimation(AnimationUtils.loadAnimation(this$0.getContext(), R.anim.fade_in_from_bottom));
            DialogExerciseInfoBinding dialogExerciseInfoBinding4 = this$0.binding;
            if (dialogExerciseInfoBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                dialogExerciseInfoBinding2 = dialogExerciseInfoBinding4;
            }
            dialogExerciseInfoBinding2.tvOk.setVisibility(0);
            Handler handler = this$0.mAnimationHandler;
            if (handler != null) {
                handler.postDelayed(this$0.mAnimationRunnable, 1000L);
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.mStep = arguments.getInt(EXTRA_STEP, 0);
        }
        setStyle(0, android.R.style.Theme.Translucent.NoTitleBar.Fullscreen);
        setCancelable(false);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        DialogExerciseInfoBinding bind = DialogExerciseInfoBinding.bind(inflater.inflate(R.layout.dialog_exercise_info, container, false));
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        if (bind == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bind = null;
        }
        return bind.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Handler handler = this.mAnimationHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mAnimationRunnable);
        }
        this.mAnimationHandler = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.starView = new StarView(requireContext());
        DialogExerciseInfoBinding dialogExerciseInfoBinding = this.binding;
        DialogExerciseInfoBinding dialogExerciseInfoBinding2 = null;
        if (dialogExerciseInfoBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogExerciseInfoBinding = null;
        }
        dialogExerciseInfoBinding.clContent.addView(this.starView);
        startDistanceChange();
        DialogExerciseInfoBinding dialogExerciseInfoBinding3 = this.binding;
        if (dialogExerciseInfoBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dialogExerciseInfoBinding2 = dialogExerciseInfoBinding3;
        }
        dialogExerciseInfoBinding2.tvOk.setOnClickListener(new View.OnClickListener() { // from class: xk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ExerciseInfoDialog.onViewCreated$lambda$1(ExerciseInfoDialog.this, view2);
            }
        });
    }

    public final void setOnOkClickListener(@NotNull OnOkClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mListener = listener;
    }
}
