package com.zjwh.android_wh_physicalfitness.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.databinding.ItemExamJudgeQuestionBinding;
import com.zjwh.android_wh_physicalfitness.databinding.ItemExamOptionQuestionBinding;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.ViewUtils;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002()BC\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\b\u0010\u001f\u001a\u00020\nH\u0016J\u0010\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\nH\u0016J\u0018\u0010\"\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\nH\u0016J\u0018\u0010$\u001a\u00020\u00022\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\nH\u0016R\u000e\u0010\f\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u000fj\b\u0012\u0004\u0012\u00020\u0005`\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u0018\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u0004\u0012\u00020\u001a0\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/ExamQuestionAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "questionMap", "", "", "answers", "", "userAnswers", "isExamType", "", "(Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;I)V", "TYPE_JUDGE", "TYPE_OPTION", "cacheUserAnswers", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "getCacheUserAnswers", "()Ljava/util/HashSet;", "isCanClickable", "", "()Z", "setCanClickable", "(Z)V", "selectOptionCallBack", "Lkotlin/Function1;", "", "getSelectOptionCallBack", "()Lkotlin/jvm/functions/Function1;", "setSelectOptionCallBack", "(Lkotlin/jvm/functions/Function1;)V", "getItemCount", "getItemViewType", "position", "onBindViewHolder", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", br.f.F, "JudgeViewHolder", "OptionViewHolder", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ExamQuestionAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private final int TYPE_JUDGE;
    private final int TYPE_OPTION;

    @NotNull
    private final Set<String> answers;

    @NotNull
    private final HashSet<String> cacheUserAnswers;
    private boolean isCanClickable;
    private final int isExamType;

    @NotNull
    private final Map<String, String> questionMap;

    @NotNull
    private Function1<? super Set<String>, Unit> selectOptionCallBack;

    @Nullable
    private Set<String> userAnswers;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\"\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\u000e\u001a\u00020\tJ\u0018\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/ExamQuestionAdapter$OptionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/zjwh/android_wh_physicalfitness/adapter/ExamQuestionAdapter;Landroid/view/View;)V", "binding", "Lcom/zjwh/android_wh_physicalfitness/databinding/ItemExamOptionQuestionBinding;", "optionPositionMap", "", "", "", "bind", "", "map", "position", "setSelectOptionStatus", "isRight", "", "textView", "Landroid/widget/TextView;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class OptionViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        private final ItemExamOptionQuestionBinding binding;

        @NotNull
        private final Map<Integer, String> optionPositionMap;
        final /* synthetic */ ExamQuestionAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OptionViewHolder(@NotNull ExamQuestionAdapter examQuestionAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = examQuestionAdapter;
            ItemExamOptionQuestionBinding bind = ItemExamOptionQuestionBinding.bind(itemView);
            Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
            this.binding = bind;
            this.optionPositionMap = MapsKt.mapOf(TuplesKt.to(0, "A"), TuplesKt.to(1, "B"), TuplesKt.to(2, "C"), TuplesKt.to(3, "D"));
        }

        private final void setSelectOptionStatus(boolean isRight, TextView textView) {
            textView.setText("");
            textView.setBackgroundResource(isRight ? R.drawable.ic_exam_right_option : R.drawable.ic_exam_error_option);
        }

        public final void bind(@NotNull Map<String, String> map, int position) {
            Intrinsics.checkNotNullParameter(map, "map");
            final String str = this.optionPositionMap.get(Integer.valueOf(position));
            if (str == null) {
                str = "";
            }
            this.binding.tvOption.setText(str);
            TextView textView = this.binding.tvQuestion;
            String str2 = map.get(str);
            textView.setText(str2 != null ? str2 : "");
            ConstraintLayout root = this.binding.getRoot();
            Set set = this.this$0.userAnswers;
            root.setEnabled(set != null ? set.isEmpty() : true);
            ConstraintLayout root2 = this.binding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
            final ExamQuestionAdapter examQuestionAdapter = this.this$0;
            AppExtendKt.setOnClickListen$default(root2, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.adapter.ExamQuestionAdapter$OptionViewHolder$bind$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Code restructure failed: missing block: B:13:0x0040, code lost:
                
                    if (r0 == 3) goto L12;
                 */
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void invoke2() {
                    /*
                        r2 = this;
                        com.zjwh.android_wh_physicalfitness.adapter.ExamQuestionAdapter r0 = com.zjwh.android_wh_physicalfitness.adapter.ExamQuestionAdapter.this
                        boolean r0 = r0.getIsCanClickable()
                        if (r0 != 0) goto L9
                        return
                    L9:
                        com.zjwh.android_wh_physicalfitness.adapter.ExamQuestionAdapter$OptionViewHolder r0 = r2
                        com.zjwh.android_wh_physicalfitness.databinding.ItemExamOptionQuestionBinding r0 = com.zjwh.android_wh_physicalfitness.adapter.ExamQuestionAdapter.OptionViewHolder.access$getBinding$p(r0)
                        androidx.constraintlayout.widget.ConstraintLayout r0 = r0.getRoot()
                        com.zjwh.android_wh_physicalfitness.utils.ViewUtils.hapticFeedback(r0)
                        com.zjwh.android_wh_physicalfitness.adapter.ExamQuestionAdapter r0 = com.zjwh.android_wh_physicalfitness.adapter.ExamQuestionAdapter.this
                        java.util.HashSet r0 = r0.getCacheUserAnswers()
                        java.lang.String r1 = r3
                        boolean r0 = r0.contains(r1)
                        if (r0 == 0) goto L30
                        com.zjwh.android_wh_physicalfitness.adapter.ExamQuestionAdapter r0 = com.zjwh.android_wh_physicalfitness.adapter.ExamQuestionAdapter.this
                        java.util.HashSet r0 = r0.getCacheUserAnswers()
                        java.lang.String r1 = r3
                        r0.remove(r1)
                        goto L6e
                    L30:
                        com.zjwh.android_wh_physicalfitness.adapter.ExamQuestionAdapter r0 = com.zjwh.android_wh_physicalfitness.adapter.ExamQuestionAdapter.this
                        int r0 = com.zjwh.android_wh_physicalfitness.adapter.ExamQuestionAdapter.access$isExamType$p(r0)
                        r1 = 1
                        if (r0 == r1) goto L42
                        com.zjwh.android_wh_physicalfitness.adapter.ExamQuestionAdapter r0 = com.zjwh.android_wh_physicalfitness.adapter.ExamQuestionAdapter.this
                        int r0 = com.zjwh.android_wh_physicalfitness.adapter.ExamQuestionAdapter.access$isExamType$p(r0)
                        r1 = 3
                        if (r0 != r1) goto L63
                    L42:
                        com.zjwh.android_wh_physicalfitness.adapter.ExamQuestionAdapter r0 = com.zjwh.android_wh_physicalfitness.adapter.ExamQuestionAdapter.this
                        java.util.HashSet r0 = r0.getCacheUserAnswers()
                        int r0 = r0.size()
                        if (r0 <= 0) goto L63
                        com.zjwh.android_wh_physicalfitness.adapter.ExamQuestionAdapter r0 = com.zjwh.android_wh_physicalfitness.adapter.ExamQuestionAdapter.this
                        java.util.HashSet r0 = r0.getCacheUserAnswers()
                        r0.clear()
                        com.zjwh.android_wh_physicalfitness.adapter.ExamQuestionAdapter r0 = com.zjwh.android_wh_physicalfitness.adapter.ExamQuestionAdapter.this
                        java.util.HashSet r0 = r0.getCacheUserAnswers()
                        java.lang.String r1 = r3
                        r0.add(r1)
                        goto L6e
                    L63:
                        com.zjwh.android_wh_physicalfitness.adapter.ExamQuestionAdapter r0 = com.zjwh.android_wh_physicalfitness.adapter.ExamQuestionAdapter.this
                        java.util.HashSet r0 = r0.getCacheUserAnswers()
                        java.lang.String r1 = r3
                        r0.add(r1)
                    L6e:
                        com.zjwh.android_wh_physicalfitness.adapter.ExamQuestionAdapter r0 = com.zjwh.android_wh_physicalfitness.adapter.ExamQuestionAdapter.this
                        kotlin.jvm.functions.Function1 r0 = r0.getSelectOptionCallBack()
                        com.zjwh.android_wh_physicalfitness.adapter.ExamQuestionAdapter r1 = com.zjwh.android_wh_physicalfitness.adapter.ExamQuestionAdapter.this
                        java.util.HashSet r1 = r1.getCacheUserAnswers()
                        r0.invoke(r1)
                        com.zjwh.android_wh_physicalfitness.adapter.ExamQuestionAdapter r0 = com.zjwh.android_wh_physicalfitness.adapter.ExamQuestionAdapter.this
                        r0.notifyDataSetChanged()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.adapter.ExamQuestionAdapter$OptionViewHolder$bind$1.invoke2():void");
                }
            }, 1, null);
            if (this.this$0.userAnswers == null || !(!r9.isEmpty())) {
                if (!this.this$0.getCacheUserAnswers().isEmpty()) {
                    this.binding.tvOption.setBackgroundResource(R.drawable.selector_exam_option_status);
                    this.binding.tvOption.setSelected(this.this$0.getCacheUserAnswers().contains(str));
                    return;
                } else {
                    this.binding.tvOption.setBackgroundResource(R.drawable.selector_exam_option_status);
                    this.binding.tvOption.setSelected(false);
                    return;
                }
            }
            Set set2 = this.this$0.userAnswers;
            if (set2 != null) {
                this.binding.tvOption.setSelected(set2.contains(str));
            }
            if (!this.binding.tvOption.isSelected()) {
                this.binding.tvOption.setBackgroundResource(R.drawable.selector_exam_option_status);
                return;
            }
            boolean contains = this.this$0.answers.contains(str);
            TextView tvOption = this.binding.tvOption;
            Intrinsics.checkNotNullExpressionValue(tvOption, "tvOption");
            setSelectOptionStatus(contains, tvOption);
        }
    }

    public /* synthetic */ ExamQuestionAdapter(Map map, Set set, Set set2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(map, set, (i2 & 4) != 0 ? null : set2, (i2 & 8) != 0 ? 1 : i);
    }

    @NotNull
    public final HashSet<String> getCacheUserAnswers() {
        return this.cacheUserAnswers;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.questionMap.isEmpty()) {
            return 1;
        }
        return this.questionMap.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return this.questionMap.isEmpty() ? this.TYPE_JUDGE : this.TYPE_OPTION;
    }

    @NotNull
    public final Function1<Set<String>, Unit> getSelectOptionCallBack() {
        return this.selectOptionCallBack;
    }

    /* renamed from: isCanClickable, reason: from getter */
    public final boolean getIsCanClickable() {
        return this.isCanClickable;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof OptionViewHolder) {
            ((OptionViewHolder) holder).bind(this.questionMap, position);
        } else if (holder instanceof JudgeViewHolder) {
            ((JudgeViewHolder) holder).bind();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == this.TYPE_OPTION) {
            View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_exam_option_question, parent, false);
            Intrinsics.checkNotNull(inflate);
            return new OptionViewHolder(this, inflate);
        }
        View inflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_exam_judge_question, parent, false);
        Intrinsics.checkNotNull(inflate2);
        return new JudgeViewHolder(this, inflate2);
    }

    public final void setCanClickable(boolean z) {
        this.isCanClickable = z;
    }

    public final void setSelectOptionCallBack(@NotNull Function1<? super Set<String>, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.selectOptionCallBack = function1;
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/ExamQuestionAdapter$JudgeViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/zjwh/android_wh_physicalfitness/adapter/ExamQuestionAdapter;Landroid/view/View;)V", "binding", "Lcom/zjwh/android_wh_physicalfitness/databinding/ItemExamJudgeQuestionBinding;", "bind", "", "setSelectOptionStatus", "textView", "Landroid/widget/TextView;", "isRight", "", "setUnSelectOptionStatus", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class JudgeViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        private final ItemExamJudgeQuestionBinding binding;
        final /* synthetic */ ExamQuestionAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JudgeViewHolder(@NotNull ExamQuestionAdapter examQuestionAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = examQuestionAdapter;
            ItemExamJudgeQuestionBinding bind = ItemExamJudgeQuestionBinding.bind(itemView);
            Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
            this.binding = bind;
        }

        private final void setSelectOptionStatus(boolean isRight, TextView textView) {
            textView.setCompoundDrawablesWithIntrinsicBounds(isRight ? R.drawable.ic_exam_right_option : R.drawable.ic_exam_error_option, 0, 0, 0);
        }

        private final void setUnSelectOptionStatus(TextView textView) {
            textView.setCompoundDrawablesWithIntrinsicBounds(R.drawable.shape_exam_garden_option, 0, 0, 0);
        }

        public final void bind() {
            TextView textView = this.binding.tvRight;
            Set set = this.this$0.userAnswers;
            textView.setEnabled(set != null ? set.isEmpty() : true);
            ItemExamJudgeQuestionBinding itemExamJudgeQuestionBinding = this.binding;
            itemExamJudgeQuestionBinding.tvError.setEnabled(itemExamJudgeQuestionBinding.tvRight.isEnabled());
            TextView tvRight = this.binding.tvRight;
            Intrinsics.checkNotNullExpressionValue(tvRight, "tvRight");
            final ExamQuestionAdapter examQuestionAdapter = this.this$0;
            AppExtendKt.setOnClickListen$default(tvRight, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.adapter.ExamQuestionAdapter$JudgeViewHolder$bind$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                    ItemExamJudgeQuestionBinding itemExamJudgeQuestionBinding2;
                    if (ExamQuestionAdapter.this.getIsCanClickable()) {
                        itemExamJudgeQuestionBinding2 = this.binding;
                        ViewUtils.hapticFeedback(itemExamJudgeQuestionBinding2.tvRight);
                        if (ExamQuestionAdapter.this.getCacheUserAnswers().size() > 0) {
                            ExamQuestionAdapter.this.getCacheUserAnswers().clear();
                            ExamQuestionAdapter.this.getCacheUserAnswers().add("true");
                        } else {
                            ExamQuestionAdapter.this.getCacheUserAnswers().add("true");
                        }
                        ExamQuestionAdapter.this.getSelectOptionCallBack().invoke(ExamQuestionAdapter.this.getCacheUserAnswers());
                        ExamQuestionAdapter.this.notifyDataSetChanged();
                    }
                }
            }, 1, null);
            TextView tvError = this.binding.tvError;
            Intrinsics.checkNotNullExpressionValue(tvError, "tvError");
            final ExamQuestionAdapter examQuestionAdapter2 = this.this$0;
            AppExtendKt.setOnClickListen$default(tvError, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.adapter.ExamQuestionAdapter$JudgeViewHolder$bind$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                    ItemExamJudgeQuestionBinding itemExamJudgeQuestionBinding2;
                    if (ExamQuestionAdapter.this.getIsCanClickable()) {
                        itemExamJudgeQuestionBinding2 = this.binding;
                        ViewUtils.hapticFeedback(itemExamJudgeQuestionBinding2.tvError);
                        if (ExamQuestionAdapter.this.getCacheUserAnswers().size() > 0) {
                            ExamQuestionAdapter.this.getCacheUserAnswers().clear();
                            ExamQuestionAdapter.this.getCacheUserAnswers().add("false");
                        } else {
                            ExamQuestionAdapter.this.getCacheUserAnswers().add("false");
                        }
                        ExamQuestionAdapter.this.getSelectOptionCallBack().invoke(ExamQuestionAdapter.this.getCacheUserAnswers());
                        ExamQuestionAdapter.this.notifyDataSetChanged();
                    }
                }
            }, 1, null);
            if (this.this$0.userAnswers == null || !(!r3.isEmpty())) {
                if (true ^ this.this$0.getCacheUserAnswers().isEmpty()) {
                    TextView textView2 = this.this$0.getCacheUserAnswers().contains("true") ? this.binding.tvRight : this.binding.tvError;
                    Intrinsics.checkNotNull(textView2);
                    setSelectOptionStatus(textView2);
                    TextView textView3 = this.this$0.getCacheUserAnswers().contains("true") ? this.binding.tvError : this.binding.tvRight;
                    Intrinsics.checkNotNull(textView3);
                    setUnSelectOptionStatus(textView3);
                    return;
                }
                TextView tvRight2 = this.binding.tvRight;
                Intrinsics.checkNotNullExpressionValue(tvRight2, "tvRight");
                setUnSelectOptionStatus(tvRight2);
                TextView tvError2 = this.binding.tvError;
                Intrinsics.checkNotNullExpressionValue(tvError2, "tvError");
                setUnSelectOptionStatus(tvError2);
                return;
            }
            Set set2 = this.this$0.userAnswers;
            if (set2 != null) {
                ExamQuestionAdapter examQuestionAdapter3 = this.this$0;
                if (set2.contains("true")) {
                    boolean contains = examQuestionAdapter3.answers.contains("true");
                    TextView tvRight3 = this.binding.tvRight;
                    Intrinsics.checkNotNullExpressionValue(tvRight3, "tvRight");
                    setSelectOptionStatus(contains, tvRight3);
                    TextView tvError3 = this.binding.tvError;
                    Intrinsics.checkNotNullExpressionValue(tvError3, "tvError");
                    setUnSelectOptionStatus(tvError3);
                    return;
                }
                boolean contains2 = examQuestionAdapter3.answers.contains("false");
                TextView tvError4 = this.binding.tvError;
                Intrinsics.checkNotNullExpressionValue(tvError4, "tvError");
                setSelectOptionStatus(contains2, tvError4);
                TextView tvRight4 = this.binding.tvRight;
                Intrinsics.checkNotNullExpressionValue(tvRight4, "tvRight");
                setUnSelectOptionStatus(tvRight4);
            }
        }

        private final void setSelectOptionStatus(TextView textView) {
            textView.setCompoundDrawablesWithIntrinsicBounds(R.drawable.shape_exam_green_option, 0, 0, 0);
        }
    }

    public ExamQuestionAdapter(@NotNull Map<String, String> questionMap, @NotNull Set<String> answers, @Nullable Set<String> set, int i) {
        Intrinsics.checkNotNullParameter(questionMap, "questionMap");
        Intrinsics.checkNotNullParameter(answers, "answers");
        this.questionMap = questionMap;
        this.answers = answers;
        this.userAnswers = set;
        this.isExamType = i;
        this.TYPE_OPTION = 1;
        this.isCanClickable = true;
        this.cacheUserAnswers = new HashSet<>();
        this.selectOptionCallBack = new Function1<Set<? extends String>, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.adapter.ExamQuestionAdapter$selectOptionCallBack$1
            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull Set<String> it) {
                Intrinsics.checkNotNullParameter(it, "it");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Set<? extends String> set2) {
                invoke2((Set<String>) set2);
                return Unit.INSTANCE;
            }
        };
    }
}
