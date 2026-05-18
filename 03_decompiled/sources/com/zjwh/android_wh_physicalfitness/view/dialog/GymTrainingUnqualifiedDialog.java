package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.heytap.mcssdk.constant.b;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.common.action.AnimAction;
import com.zjwh.android_wh_physicalfitness.databinding.DialogGymTrainingUnqualifiedBinding;
import com.zjwh.android_wh_physicalfitness.entity.SportRecordData;
import com.zjwh.android_wh_physicalfitness.mvi.me.GymTrainingAppealActivity;
import com.zjwh.android_wh_physicalfitness.utils.ViewExtKt;
import com.zjwh.android_wh_physicalfitness.view.dialog.GymTrainingUnqualifiedDialog;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/GymTrainingUnqualifiedDialog;", "", "()V", "Builder", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class GymTrainingUnqualifiedDialog {

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\rR\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/GymTrainingUnqualifiedDialog$Builder;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$Builder;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "binding", "Lcom/zjwh/android_wh_physicalfitness/databinding/DialogGymTrainingUnqualifiedBinding;", "getBinding", "()Lcom/zjwh/android_wh_physicalfitness/databinding/DialogGymTrainingUnqualifiedBinding;", "binding$delegate", "Lkotlin/Lazy;", "setData", b.p, "Lcom/zjwh/android_wh_physicalfitness/entity/SportRecordData;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Builder extends BaseDialog.Builder<Builder> {

        /* renamed from: binding$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull final Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.binding = LazyKt.lazy(new Function0<DialogGymTrainingUnqualifiedBinding>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.GymTrainingUnqualifiedDialog$Builder$binding$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final DialogGymTrainingUnqualifiedBinding invoke() {
                    DialogGymTrainingUnqualifiedBinding bind = DialogGymTrainingUnqualifiedBinding.bind(LayoutInflater.from(context).inflate(R.layout.dialog_gym_training_unqualified, (ViewGroup) new FrameLayout(context), false));
                    Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
                    return bind;
                }
            });
            setContentView(getBinding().getRoot());
            setAnimStyle(AnimAction.INSTANCE.getANIM_BOTTOM());
            getBinding().ivClose.setOnClickListener(new View.OnClickListener() { // from class: ts
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GymTrainingUnqualifiedDialog.Builder._init_$lambda$0(GymTrainingUnqualifiedDialog.Builder.this, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(Builder this$0, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.dismiss();
        }

        private final DialogGymTrainingUnqualifiedBinding getBinding() {
            return (DialogGymTrainingUnqualifiedBinding) this.binding.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setData$lambda$3$lambda$2(SportRecordData rule, Builder this_apply, View view) {
            Intrinsics.checkNotNullParameter(rule, "$rule");
            Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
            if (rule.getAppealStatus() != null) {
                return;
            }
            GymTrainingAppealActivity.Companion companion = GymTrainingAppealActivity.INSTANCE;
            Context contextBuilder = this_apply.getContextBuilder();
            int id = rule.getId();
            String reason = rule.getReason();
            Intrinsics.checkNotNull(reason);
            companion.start(contextBuilder, id, reason);
            this_apply.dismiss();
        }

        @NotNull
        public final Builder setData(@NotNull final SportRecordData rule) {
            Intrinsics.checkNotNullParameter(rule, "rule");
            getBinding().tvTip.setText(String.valueOf(rule.getReason()));
            String refuseReason = rule.getRefuseReason();
            if (refuseReason != null) {
                TextView tvUnqualifiedTip = getBinding().tvUnqualifiedTip;
                Intrinsics.checkNotNullExpressionValue(tvUnqualifiedTip, "tvUnqualifiedTip");
                ViewExtKt.visible(tvUnqualifiedTip);
                TextView tvUnqualifiedReason = getBinding().tvUnqualifiedReason;
                Intrinsics.checkNotNullExpressionValue(tvUnqualifiedReason, "tvUnqualifiedReason");
                ViewExtKt.visible(tvUnqualifiedReason);
                getBinding().tvUnqualifiedReason.setText(refuseReason);
            }
            if (rule.getAppealStatus() != null) {
                Integer appealStatus = rule.getAppealStatus();
                if (appealStatus != null && appealStatus.intValue() == 0) {
                    getBinding().btnKnow.setText("申述中");
                    getBinding().btnKnow.setClickable(false);
                } else if (appealStatus != null && appealStatus.intValue() == 1) {
                    getBinding().btnKnow.setText("已通过");
                    getBinding().btnKnow.setClickable(false);
                } else if (appealStatus != null && appealStatus.intValue() == 2) {
                    getBinding().btnKnow.setText("已拒绝");
                    getBinding().btnKnow.setClickable(false);
                }
            } else {
                getBinding().btnKnow.setText("申述");
                getBinding().btnKnow.setClickable(true);
            }
            getBinding().btnKnow.setOnClickListener(new View.OnClickListener() { // from class: ss
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GymTrainingUnqualifiedDialog.Builder.setData$lambda$3$lambda$2(SportRecordData.this, this, view);
                }
            });
            return this;
        }
    }
}
