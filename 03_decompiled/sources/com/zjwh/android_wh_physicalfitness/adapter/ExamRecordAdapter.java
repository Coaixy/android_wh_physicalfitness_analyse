package com.zjwh.android_wh_physicalfitness.adapter;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.databinding.ItemExamRecordBinding;
import com.zjwh.android_wh_physicalfitness.entity.exam.ExamBean;
import com.zjwh.android_wh_physicalfitness.entity.exam.ExamUserAnswerBean;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001dB\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0013\u001a\u00020\u0005H\u0016J\u001c\u0010\u0014\u001a\u00020\u000b2\n\u0010\u0015\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0005H\u0016J\u001c\u0010\u0017\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0005H\u0016J\u000e\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0005J(\u0010\u001c\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R&\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/ExamRecordAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/zjwh/android_wh_physicalfitness/adapter/ExamRecordAdapter$ViewHolder;", "()V", "currentPosition", "", "dataList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamBean$Questions;", "itemClickListener", "Lkotlin/Function1;", "", "getItemClickListener", "()Lkotlin/jvm/functions/Function1;", "setItemClickListener", "(Lkotlin/jvm/functions/Function1;)V", "userAnswerMap", "", "Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamUserAnswerBean;", "getItemCount", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", br.f.F, "setCurrentPosition", "setDate", "ViewHolder", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ExamRecordAdapter extends RecyclerView.Adapter<ViewHolder> {
    private int currentPosition;

    @NotNull
    private List<ExamBean.Questions> dataList = CollectionsKt.emptyList();

    @NotNull
    private Map<Integer, ExamUserAnswerBean> userAnswerMap = MapsKt.emptyMap();

    @NotNull
    private Function1<? super Integer, Unit> itemClickListener = new Function1<Integer, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.adapter.ExamRecordAdapter$itemClickListener$1
        public final void invoke(int i) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }
    };

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/ExamRecordAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/zjwh/android_wh_physicalfitness/adapter/ExamRecordAdapter;Landroid/view/View;)V", "binding", "Lcom/zjwh/android_wh_physicalfitness/databinding/ItemExamRecordBinding;", "bind", "", "bean", "Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamBean$Questions;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        private final ItemExamRecordBinding binding;
        final /* synthetic */ ExamRecordAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull ExamRecordAdapter examRecordAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = examRecordAdapter;
            ItemExamRecordBinding bind = ItemExamRecordBinding.bind(itemView);
            Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
            this.binding = bind;
        }

        public final void bind(@NotNull ExamBean.Questions bean) {
            Intrinsics.checkNotNullParameter(bean, "bean");
            ExamRecordAdapter examRecordAdapter = this.this$0;
            this.binding.tvNum.setText(String.valueOf(bean.getOrder()));
            if (examRecordAdapter.userAnswerMap.get(Integer.valueOf(bean.getOrder())) == null) {
                this.binding.tvNum.setBackgroundResource(R.drawable.shape_exam_record_status_default);
                this.binding.tvNum.setTextColor(Color.parseColor("#FF464646"));
                this.binding.vSelect.setBackgroundResource(R.drawable.shape_exam_record_status_select);
            } else {
                Set<String> answers = bean.getAnswers();
                Object obj = examRecordAdapter.userAnswerMap.get(Integer.valueOf(bean.getOrder()));
                Intrinsics.checkNotNull(obj);
                boolean isEquals = AppExtendKt.isEquals(answers, ((ExamUserAnswerBean) obj).getAnswers());
                this.binding.tvNum.setBackgroundResource(isEquals ? R.drawable.shape_exam_record_status_green : R.drawable.shape_exam_record_status_red);
                this.binding.tvNum.setTextColor(Color.parseColor(isEquals ? "#FF15CD85" : "#FFFE7154"));
                this.binding.vSelect.setBackgroundResource(isEquals ? R.drawable.shape_exam_record_status_select_green : R.drawable.shape_exam_record_status_select_red);
            }
            this.binding.vSelect.setVisibility(this.this$0.currentPosition == getLayoutPosition() ? 0 : 8);
            ConstraintLayout root = this.binding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            final ExamRecordAdapter examRecordAdapter2 = this.this$0;
            AppExtendKt.setOnClickListen$default(root, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.adapter.ExamRecordAdapter$ViewHolder$bind$2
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
                    ExamRecordAdapter.this.getItemClickListener().invoke(Integer.valueOf(this.getLayoutPosition()));
                }
            }, 1, null);
        }
    }

    @NotNull
    public final Function1<Integer, Unit> getItemClickListener() {
        return this.itemClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.dataList.size();
    }

    public final void setCurrentPosition(int currentPosition) {
        this.currentPosition = currentPosition;
        notifyItemRangeChanged(0, getItemCount());
    }

    public final void setDate(@NotNull List<ExamBean.Questions> dataList, @NotNull Map<Integer, ExamUserAnswerBean> userAnswerMap) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(userAnswerMap, "userAnswerMap");
        this.dataList = dataList;
        this.userAnswerMap = userAnswerMap;
    }

    public final void setItemClickListener(@NotNull Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.itemClickListener = function1;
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
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_exam_record, parent, false);
        Intrinsics.checkNotNull(inflate);
        return new ViewHolder(this, inflate);
    }
}
