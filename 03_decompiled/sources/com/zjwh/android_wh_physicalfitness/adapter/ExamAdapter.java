package com.zjwh.android_wh_physicalfitness.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.ExamAdapter;
import com.zjwh.android_wh_physicalfitness.databinding.ItemExamBinding;
import com.zjwh.android_wh_physicalfitness.entity.exam.ExamBean;
import com.zjwh.android_wh_physicalfitness.entity.exam.ExamUserAnswerBean;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001eB\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0014\u001a\u00020\u0007H\u0016J\u001c\u0010\u0015\u001a\u00020\b2\n\u0010\u0016\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0007H\u0016J\u001c\u0010\u0018\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0007H\u0016J8\u0010\u001c\u001a\u00020\b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\"\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00120\u0011j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012`\u0013R.\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00120\u0011j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012`\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/ExamAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/zjwh/android_wh_physicalfitness/adapter/ExamAdapter$ViewHolder;", "()V", "answerCallback", "Lkotlin/Function2;", "", "", "", "getAnswerCallback", "()Lkotlin/jvm/functions/Function2;", "setAnswerCallback", "(Lkotlin/jvm/functions/Function2;)V", "dataList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamBean$Questions;", "userAnswersMap", "Ljava/util/HashMap;", "Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamUserAnswerBean;", "Lkotlin/collections/HashMap;", "getItemCount", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", br.f.F, "setData", "list", "ViewHolder", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ExamAdapter extends RecyclerView.Adapter<ViewHolder> {

    @Nullable
    private Function2<? super Boolean, ? super Integer, Unit> answerCallback;

    @NotNull
    private List<ExamBean.Questions> dataList = CollectionsKt.emptyList();

    @NotNull
    private HashMap<Integer, ExamUserAnswerBean> userAnswersMap = new HashMap<>();

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ$\u0010\u000f\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u0011H\u0002J\u0012\u0010\u0013\u001a\u00020\n*\b\u0012\u0004\u0012\u00020\n0\u0011H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/ExamAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/zjwh/android_wh_physicalfitness/adapter/ExamAdapter;Landroid/view/View;)V", "binding", "Lcom/zjwh/android_wh_physicalfitness/databinding/ItemExamBinding;", "typeMap", "", "", "", "bind", "", "questions", "Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamBean$Questions;", "showAnswerLayout", "answers", "", "userAnswers", "convertString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nExamAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExamAdapter.kt\ncom/zjwh/android_wh_physicalfitness/adapter/ExamAdapter$ViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,150:1\n1864#2,3:151\n*S KotlinDebug\n*F\n+ 1 ExamAdapter.kt\ncom/zjwh/android_wh_physicalfitness/adapter/ExamAdapter$ViewHolder\n*L\n124#1:151,3\n*E\n"})
    public final class ViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        private final ItemExamBinding binding;
        final /* synthetic */ ExamAdapter this$0;

        @NotNull
        private final Map<Integer, String> typeMap;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull ExamAdapter examAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = examAdapter;
            ItemExamBinding bind = ItemExamBinding.bind(itemView);
            Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
            this.binding = bind;
            this.typeMap = MapsKt.mapOf(TuplesKt.to(1, "单选题"), TuplesKt.to(2, "多选题"), TuplesKt.to(3, "判断题"));
        }

        private final String convertString(Set<String> set) {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            for (Object obj : set) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String str = (String) obj;
                if (Intrinsics.areEqual(str, "true")) {
                    str = "正确";
                } else if (Intrinsics.areEqual(str, "false")) {
                    str = "错误";
                }
                sb.append(str);
                if (i < set.size() - 1) {
                    sb.append("、");
                }
                i = i2;
            }
            String sb2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
            return sb2;
        }

        private final void showAnswerLayout(Set<String> answers, Set<String> userAnswers) {
            if (this.binding.clAnswer.getVisibility() == 0) {
                return;
            }
            this.binding.clAnswer.setVisibility(0);
            this.binding.tvAnswer.setText(convertString(answers));
            this.binding.tvUserAnswer.setText(convertString(userAnswers));
        }

        public final void bind(@NotNull final ExamBean.Questions questions) {
            Intrinsics.checkNotNullParameter(questions, "questions");
            final ExamAdapter examAdapter = this.this$0;
            this.binding.clAnswer.setVisibility(8);
            this.binding.tvType.setText(this.typeMap.get(Integer.valueOf(questions.getKind())));
            this.binding.tvTopic.setText(questions.getTopic());
            ExamUserAnswerBean examUserAnswerBean = (ExamUserAnswerBean) examAdapter.userAnswersMap.get(Integer.valueOf(questions.getOrder()));
            Map<String, String> options = questions.getOptions();
            if (options == null) {
                options = new HashMap<>();
            }
            final ExamQuestionAdapter examQuestionAdapter = new ExamQuestionAdapter(options, questions.getAnswers(), examUserAnswerBean != null ? examUserAnswerBean.getAnswers() : null, questions.getKind());
            examQuestionAdapter.setCanClickable(true);
            this.binding.rvContent.setAdapter(examQuestionAdapter);
            int kind = questions.getKind();
            if (kind != 1) {
                if (kind == 2) {
                    if (examUserAnswerBean != null) {
                        this.binding.tvComplete.setVisibility(8);
                        this.binding.tvHint.setVisibility(8);
                        if (!AppExtendKt.isEquals(examUserAnswerBean.getAnswers(), questions.getAnswers())) {
                            showAnswerLayout(questions.getAnswers(), examUserAnswerBean.getAnswers());
                        }
                    } else {
                        this.binding.clAnswer.setVisibility(8);
                        this.binding.tvComplete.setVisibility(0);
                        this.binding.tvHint.setVisibility(0);
                        this.binding.tvComplete.setEnabled(false);
                    }
                    examQuestionAdapter.setSelectOptionCallBack(new Function1<Set<? extends String>, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.adapter.ExamAdapter$ViewHolder$bind$1$3
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Set<? extends String> set) {
                            invoke2((Set<String>) set);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull Set<String> it) {
                            ItemExamBinding itemExamBinding;
                            ItemExamBinding itemExamBinding2;
                            Intrinsics.checkNotNullParameter(it, "it");
                            itemExamBinding = ExamAdapter.ViewHolder.this.binding;
                            itemExamBinding.tvComplete.setEnabled(it.size() > 1);
                            itemExamBinding2 = ExamAdapter.ViewHolder.this.binding;
                            itemExamBinding2.tvHint.setVisibility(it.size() > 1 ? 8 : 0);
                        }
                    });
                    TextView tvComplete = this.binding.tvComplete;
                    Intrinsics.checkNotNullExpressionValue(tvComplete, "tvComplete");
                    AppExtendKt.setOnClickListen$default(tvComplete, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.adapter.ExamAdapter$ViewHolder$bind$1$4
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
                            ExamUserAnswerBean examUserAnswerBean2 = new ExamUserAnswerBean(ExamBean.Questions.this.getOrder(), ExamBean.Questions.this.getQuestionId(), examQuestionAdapter.getCacheUserAnswers());
                            examAdapter.userAnswersMap.put(Integer.valueOf(ExamBean.Questions.this.getOrder()), examUserAnswerBean2);
                            examAdapter.notifyItemChanged(this.getLayoutPosition());
                            Function2<Boolean, Integer, Unit> answerCallback = examAdapter.getAnswerCallback();
                            if (answerCallback != null) {
                                answerCallback.invoke(Boolean.valueOf(AppExtendKt.isEquals(examUserAnswerBean2.getAnswers(), ExamBean.Questions.this.getAnswers())), Integer.valueOf(ExamBean.Questions.this.getScore()));
                            }
                        }
                    }, 1, null);
                    return;
                }
                if (kind != 3) {
                    return;
                }
            }
            this.binding.tvHint.setVisibility(8);
            if (examUserAnswerBean != null) {
                this.binding.tvComplete.setVisibility(8);
                this.binding.tvHint.setVisibility(8);
                if (!AppExtendKt.isEquals(examUserAnswerBean.getAnswers(), questions.getAnswers())) {
                    showAnswerLayout(questions.getAnswers(), examUserAnswerBean.getAnswers());
                }
            } else {
                this.binding.tvComplete.setVisibility(0);
                this.binding.clAnswer.setVisibility(8);
                this.binding.tvComplete.setEnabled(false);
            }
            examQuestionAdapter.setSelectOptionCallBack(new Function1<Set<? extends String>, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.adapter.ExamAdapter$ViewHolder$bind$1$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Set<? extends String> set) {
                    invoke2((Set<String>) set);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull Set<String> it) {
                    ItemExamBinding itemExamBinding;
                    Intrinsics.checkNotNullParameter(it, "it");
                    itemExamBinding = ExamAdapter.ViewHolder.this.binding;
                    itemExamBinding.tvComplete.setEnabled(!it.isEmpty());
                }
            });
            TextView tvComplete2 = this.binding.tvComplete;
            Intrinsics.checkNotNullExpressionValue(tvComplete2, "tvComplete");
            AppExtendKt.setOnClickListen$default(tvComplete2, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.adapter.ExamAdapter$ViewHolder$bind$1$2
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
                    ExamQuestionAdapter.this.setCanClickable(false);
                    ExamUserAnswerBean examUserAnswerBean2 = new ExamUserAnswerBean(questions.getOrder(), questions.getQuestionId(), ExamQuestionAdapter.this.getCacheUserAnswers());
                    examAdapter.userAnswersMap.put(Integer.valueOf(questions.getOrder()), examUserAnswerBean2);
                    examAdapter.notifyItemChanged(this.getLayoutPosition());
                    Function2<Boolean, Integer, Unit> answerCallback = examAdapter.getAnswerCallback();
                    if (answerCallback != null) {
                        answerCallback.invoke(Boolean.valueOf(AppExtendKt.isEquals(examUserAnswerBean2.getAnswers(), questions.getAnswers())), Integer.valueOf(questions.getScore()));
                    }
                }
            }, 1, null);
        }
    }

    @Nullable
    public final Function2<Boolean, Integer, Unit> getAnswerCallback() {
        return this.answerCallback;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.dataList.size();
    }

    public final void setAnswerCallback(@Nullable Function2<? super Boolean, ? super Integer, Unit> function2) {
        this.answerCallback = function2;
    }

    public final void setData(@NotNull List<ExamBean.Questions> list, @NotNull HashMap<Integer, ExamUserAnswerBean> userAnswersMap) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(userAnswersMap, "userAnswersMap");
        this.dataList = list;
        this.userAnswersMap = userAnswersMap;
        notifyItemRangeChanged(0, list.size());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(this.dataList.get(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_exam, parent, false);
        Intrinsics.checkNotNull(inflate);
        return new ViewHolder(this, inflate);
    }
}
