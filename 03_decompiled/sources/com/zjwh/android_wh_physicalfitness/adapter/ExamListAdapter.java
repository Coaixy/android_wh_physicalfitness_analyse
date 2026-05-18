package com.zjwh.android_wh_physicalfitness.adapter;

import android.graphics.Color;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.ExamListAdapter;
import com.zjwh.android_wh_physicalfitness.databinding.ItemExamListBinding;
import com.zjwh.android_wh_physicalfitness.entity.exam.ExamListBean;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import com.zjwh.android_wh_physicalfitness.utils.SPUtils;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.ViewUtils;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001$B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0015\u001a\u00020\nH\u0016J\u000e\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\nJ\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\nJ\u001c\u0010\u001b\u001a\u00020\u000b2\n\u0010\u001c\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0017\u001a\u00020\nH\u0016J\u001c\u0010\u001d\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\nH\u0016J\u000e\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020#R\u001e\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R&\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR&\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/ExamListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/zjwh/android_wh_physicalfitness/adapter/ExamListAdapter$ViewHolder;", "()V", "dataList", "Ljava/util/ArrayList;", "Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamListBean$PlanBean;", "Lkotlin/collections/ArrayList;", "itemClickListener", "Lkotlin/Function1;", "", "", "getItemClickListener", "()Lkotlin/jvm/functions/Function1;", "setItemClickListener", "(Lkotlin/jvm/functions/Function1;)V", "itemUploadClickListener", "getItemUploadClickListener", "setItemUploadClickListener", "serTimestamp", "", "getItemCount", "getItemData", "position", "hasLocalCache", "", "examId", "onBindViewHolder", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", br.f.F, "setData", "examListBean", "Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamListBean;", "ViewHolder", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ExamListAdapter extends RecyclerView.Adapter<ViewHolder> {

    @NotNull
    private ArrayList<ExamListBean.PlanBean> dataList = new ArrayList<>();

    @NotNull
    private Function1<? super Integer, Unit> itemClickListener = new Function1<Integer, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.adapter.ExamListAdapter$itemClickListener$1
        public final void invoke(int i) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }
    };

    @NotNull
    private Function1<? super Integer, Unit> itemUploadClickListener = new Function1<Integer, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.adapter.ExamListAdapter$itemUploadClickListener$1
        public final void invoke(int i) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }
    };
    private long serTimestamp;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ \u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/ExamListAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/zjwh/android_wh_physicalfitness/adapter/ExamListAdapter;Landroid/view/View;)V", "binding", "Lcom/zjwh/android_wh_physicalfitness/databinding/ItemExamListBinding;", "bind", "", "plan", "Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamListBean$PlanBean;", "setScoreTextView", "textview", "Landroid/widget/TextView;", "isPass", "", "text", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        private final ItemExamListBinding binding;
        final /* synthetic */ ExamListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull ExamListAdapter examListAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = examListAdapter;
            ItemExamListBinding bind = ItemExamListBinding.bind(itemView);
            Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
            this.binding = bind;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$1(ExamListAdapter this$0, ViewHolder this$1, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            this$0.getItemClickListener().invoke(Integer.valueOf(this$1.getLayoutPosition()));
        }

        private final void setScoreTextView(TextView textview, boolean isPass, String text) {
            int parseColor = isPass ? Color.parseColor("#FF15CD85") : Color.parseColor("#FFFE7154");
            SpannableString spannableString = new SpannableString(text);
            spannableString.setSpan(new AbsoluteSizeSpan(ViewUtils.dip2Px(20.0f, textview.getContext())), 0, text.length() - 1, 17);
            spannableString.setSpan(new ForegroundColorSpan(parseColor), 0, text.length() - 1, 17);
            spannableString.setSpan(new AbsoluteSizeSpan(ViewUtils.dip2Px(12.0f, textview.getContext())), text.length() - 1, text.length(), 17);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF707070")), text.length() - 1, text.length(), 17);
            textview.setText(spannableString);
        }

        public final void bind(@NotNull ExamListBean.PlanBean plan) {
            Intrinsics.checkNotNullParameter(plan, "plan");
            ExamListAdapter examListAdapter = this.this$0;
            this.binding.tvTitle.setText(plan.getName());
            this.binding.tvDate.setText(plan.dateSection());
            plan.setShowUpload(((plan.getStatus() == 2 && !plan.getHaveTakenExam()) || plan.getStatus() == 1) && examListAdapter.hasLocalCache(plan.getId()));
            if (plan.getShowUpload()) {
                this.binding.tvUpload.setVisibility(0);
                this.binding.ivArrow.setVisibility(8);
                this.binding.tvStatus.setVisibility(8);
                TextView tvUpload = this.binding.tvUpload;
                Intrinsics.checkNotNullExpressionValue(tvUpload, "tvUpload");
                final ExamListAdapter examListAdapter2 = this.this$0;
                AppExtendKt.setOnClickListen$default(tvUpload, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.adapter.ExamListAdapter$ViewHolder$bind$2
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
                        ExamListAdapter.this.getItemUploadClickListener().invoke(Integer.valueOf(this.getLayoutPosition()));
                    }
                }, 1, null);
            } else {
                this.binding.tvUpload.setVisibility(8);
                this.binding.ivArrow.setVisibility(0);
                this.binding.tvStatus.setVisibility(0);
                int status = plan.getStatus();
                if (status == 0) {
                    long abs = Math.abs(plan.getDate() - this.this$0.serTimestamp);
                    if (abs <= 60000) {
                        this.binding.tvStatus.setText("即将开始");
                    } else {
                        String formatDate3HourMinSen = DateUtil.INSTANCE.formatDate3HourMinSen(abs / 1000);
                        this.binding.tvStatus.setText("倒计时：" + formatDate3HourMinSen);
                    }
                    this.binding.tvStatus.setTextColor(Color.parseColor("#FFFE7154"));
                } else if (status != 1) {
                    if (status == 2) {
                        if (plan.getHaveTakenExam()) {
                            String str = plan.getScore() + "分";
                            TextView tvStatus = this.binding.tvStatus;
                            Intrinsics.checkNotNullExpressionValue(tvStatus, "tvStatus");
                            setScoreTextView(tvStatus, plan.getLevel() > 0, str);
                        } else {
                            this.binding.tvStatus.setText("未考核");
                            this.binding.tvStatus.setTextColor(Color.parseColor("#FFFE7154"));
                        }
                    }
                } else if (plan.getHaveTakenExam()) {
                    String str2 = plan.getScore() + "分";
                    TextView tvStatus2 = this.binding.tvStatus;
                    Intrinsics.checkNotNullExpressionValue(tvStatus2, "tvStatus");
                    setScoreTextView(tvStatus2, plan.getLevel() > 0, str2);
                } else {
                    this.binding.tvStatus.setText("已开始");
                    this.binding.tvStatus.setTextColor(Color.parseColor("#FF8889FF"));
                }
            }
            this.binding.getRoot().setEnabled(!plan.getShowUpload());
            ConstraintLayout root = this.binding.getRoot();
            final ExamListAdapter examListAdapter3 = this.this$0;
            root.setOnClickListener(new View.OnClickListener() { // from class: pk
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ExamListAdapter.ViewHolder.bind$lambda$1(ExamListAdapter.this, this, view);
                }
            });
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

    @NotNull
    public final ExamListBean.PlanBean getItemData(int position) {
        ExamListBean.PlanBean planBean = this.dataList.get(position);
        Intrinsics.checkNotNullExpressionValue(planBean, "get(...)");
        return planBean;
    }

    @NotNull
    public final Function1<Integer, Unit> getItemUploadClickListener() {
        return this.itemUploadClickListener;
    }

    public final boolean hasLocalCache(int examId) {
        int uId = UserManager.getInstance().getUId();
        return !TextUtils.isEmpty(SPUtils.getParam(uId + "examUploadAnswer" + examId, "").toString());
    }

    public final void setData(@NotNull ExamListBean examListBean) {
        Intrinsics.checkNotNullParameter(examListBean, "examListBean");
        this.dataList.clear();
        this.dataList.addAll(examListBean.getPlanList());
        this.serTimestamp = examListBean.getTimestamp();
        notifyItemRangeChanged(0, this.dataList.size());
    }

    public final void setItemClickListener(@NotNull Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.itemClickListener = function1;
    }

    public final void setItemUploadClickListener(@NotNull Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.itemUploadClickListener = function1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ExamListBean.PlanBean planBean = this.dataList.get(position);
        Intrinsics.checkNotNullExpressionValue(planBean, "get(...)");
        holder.bind(planBean);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_exam_list, parent, false);
        Intrinsics.checkNotNull(inflate);
        return new ViewHolder(this, inflate);
    }
}
