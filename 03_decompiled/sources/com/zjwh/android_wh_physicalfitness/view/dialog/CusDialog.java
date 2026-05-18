package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.common.action.AnimAction;
import com.zjwh.android_wh_physicalfitness.databinding.DialogCusBinding;
import com.zjwh.android_wh_physicalfitness.view.dialog.CusDialog;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/CusDialog;", "", "()V", "Builder", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CusDialog {

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0011\u001a\u00020\u0012H\u0002R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/CusDialog$Builder;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$Builder;", "context", "Landroid/content/Context;", "isFreeSportType", "", "(Landroid/content/Context;Z)V", "binding", "Lcom/zjwh/android_wh_physicalfitness/databinding/DialogCusBinding;", "getBinding", "()Lcom/zjwh/android_wh_physicalfitness/databinding/DialogCusBinding;", "binding$delegate", "Lkotlin/Lazy;", "handler", "Landroid/os/Handler;", "runnable", "Ljava/lang/Runnable;", "setAnimation", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Builder extends BaseDialog.Builder<Builder> {

        /* renamed from: binding$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy binding;

        @NotNull
        private final Handler handler;

        @NotNull
        private final Runnable runnable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull final Context context, boolean z) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.binding = LazyKt.lazy(new Function0<DialogCusBinding>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.CusDialog$Builder$binding$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final DialogCusBinding invoke() {
                    DialogCusBinding bind = DialogCusBinding.bind(LayoutInflater.from(context).inflate(R.layout.dialog_cus, (ViewGroup) new FrameLayout(context), false));
                    Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
                    return bind;
                }
            });
            Handler handler = new Handler(Looper.getMainLooper());
            this.handler = handler;
            Runnable runnable = new Runnable() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.CusDialog$Builder$runnable$1
                @Override // java.lang.Runnable
                public void run() {
                    DialogCusBinding binding;
                    DialogCusBinding binding2;
                    Handler handler2;
                    binding = CusDialog.Builder.this.getBinding();
                    int parseInt = Integer.parseInt(binding.tvTime.getText().toString());
                    if (parseInt != 1) {
                        CusDialog.Builder.this.setAnimation();
                        binding2 = CusDialog.Builder.this.getBinding();
                        binding2.tvTime.setText(String.valueOf(parseInt - 1));
                        handler2 = CusDialog.Builder.this.handler;
                        handler2.postDelayed(this, 1000L);
                    }
                }
            };
            this.runnable = runnable;
            setContentView(getBinding().getRoot());
            setAnimStyle(AnimAction.INSTANCE.getANIM_SCALE());
            if (z) {
                getBinding().getRoot().setBackgroundResource(R.drawable.bg_sport_cus_free);
            }
            setAnimation();
            handler.postDelayed(runnable, 1000L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final DialogCusBinding getBinding() {
            return (DialogCusBinding) this.binding.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setAnimation() {
            AnimationSet animationSet = new AnimationSet(true);
            ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.5f, 1.0f, 0.5f, 1, 0.5f, 1, 0.5f);
            scaleAnimation.setDuration(1000L);
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.8f);
            alphaAnimation.setDuration(1000L);
            animationSet.addAnimation(scaleAnimation);
            animationSet.addAnimation(alphaAnimation);
            getBinding().tvTime.startAnimation(animationSet);
        }
    }
}
