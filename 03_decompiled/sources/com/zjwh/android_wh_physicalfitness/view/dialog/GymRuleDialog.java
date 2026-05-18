package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.amap.api.navi.AmapRouteActivity;
import com.heytap.mcssdk.constant.b;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.common.BottomSheetDialog;
import com.zjwh.android_wh_physicalfitness.common.action.AnimAction;
import com.zjwh.android_wh_physicalfitness.databinding.DialogGymRuleBinding;
import com.zjwh.android_wh_physicalfitness.entity.TaskRuleDetail;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import com.zjwh.android_wh_physicalfitness.view.dialog.GymRuleDialog;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/GymRuleDialog;", "", "()V", "Builder", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class GymRuleDialog {

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H\u0014J\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0015R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/GymRuleDialog$Builder;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$Builder;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "binding", "Lcom/zjwh/android_wh_physicalfitness/databinding/DialogGymRuleBinding;", "getBinding", "()Lcom/zjwh/android_wh_physicalfitness/databinding/DialogGymRuleBinding;", "binding$delegate", "Lkotlin/Lazy;", "gymTimeAdapter", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/GymTimeAdapter;", "scoreAdapter", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/ScoreRuleAdapter;", "createDialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", AmapRouteActivity.THEME_ID, "", "setRuleData", b.p, "Lcom/zjwh/android_wh_physicalfitness/entity/TaskRuleDetail;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Builder extends BaseDialog.Builder<Builder> {

        /* renamed from: binding$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy binding;

        @NotNull
        private final GymTimeAdapter gymTimeAdapter;

        @NotNull
        private final ScoreRuleAdapter scoreAdapter;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull final Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.binding = LazyKt.lazy(new Function0<DialogGymRuleBinding>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.GymRuleDialog$Builder$binding$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final DialogGymRuleBinding invoke() {
                    DialogGymRuleBinding bind = DialogGymRuleBinding.bind(LayoutInflater.from(context).inflate(R.layout.dialog_gym_rule, (ViewGroup) new FrameLayout(context), false));
                    Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
                    return bind;
                }
            });
            ScoreRuleAdapter scoreRuleAdapter = new ScoreRuleAdapter();
            this.scoreAdapter = scoreRuleAdapter;
            GymTimeAdapter gymTimeAdapter = new GymTimeAdapter();
            this.gymTimeAdapter = gymTimeAdapter;
            setContentView(getBinding().getRoot());
            setAnimStyle(AnimAction.INSTANCE.getANIM_BOTTOM());
            DialogGymRuleBinding binding = getBinding();
            RecyclerView recyclerView = binding.rvScoreRules;
            recyclerView.setLayoutManager(new LinearLayoutManager(context));
            recyclerView.setAdapter(scoreRuleAdapter);
            RecyclerView recyclerView2 = binding.rvGymTimes;
            recyclerView2.setLayoutManager(new LinearLayoutManager(context));
            recyclerView2.setAdapter(gymTimeAdapter);
            binding.ivClose.setOnClickListener(new View.OnClickListener() { // from class: ls
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GymRuleDialog.Builder.lambda$3$lambda$2(GymRuleDialog.Builder.this, view);
                }
            });
        }

        private final DialogGymRuleBinding getBinding() {
            return (DialogGymRuleBinding) this.binding.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void lambda$3$lambda$2(Builder this$0, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.dismiss();
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.BaseDialog.Builder
        @NotNull
        public BaseDialog createDialog(@NotNull Context context, int themeId) {
            Intrinsics.checkNotNullParameter(context, "context");
            BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(context, themeId);
            bottomSheetDialog.getBottomSheetBehavior().setPeekHeight(getResources().getDisplayMetrics().heightPixels / 2);
            return bottomSheetDialog;
        }

        @NotNull
        public final Builder setRuleData(@NotNull TaskRuleDetail rule) {
            Intrinsics.checkNotNullParameter(rule, "rule");
            TextView textView = getBinding().tvTaskTime;
            DateUtil dateUtil = DateUtil.INSTANCE;
            textView.setText(dateUtil.getYYMMSS().format(Long.valueOf(rule.getTaskStartDate())) + "-" + dateUtil.getYYMMSS().format(Long.valueOf(rule.getTaskEndDate())));
            getBinding().tvTaskRequirement.setText("任务天数" + rule.getTaskDays() + "天，每日达标需达" + rule.getDailyGoals() + "分钟，单次最低在场时长要求为" + rule.getMinimumDuration() + "分钟");
            this.scoreAdapter.setList(rule.getEvaluationCriteria());
            this.gymTimeAdapter.setList(rule.getAreaList());
            return this;
        }
    }
}
