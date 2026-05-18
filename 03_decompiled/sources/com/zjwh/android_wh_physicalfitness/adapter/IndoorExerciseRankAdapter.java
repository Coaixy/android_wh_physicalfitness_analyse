package com.zjwh.android_wh_physicalfitness.adapter;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.rank.IndoorExerciseRankBean;
import com.zjwh.android_wh_physicalfitness.view.IconView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0015B\u0005¢\u0006\u0002\u0010\u0003J\u0014\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\nJ\b\u0010\u000b\u001a\u00020\fH\u0016J\u001c\u0010\r\u001a\u00020\b2\n\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\fH\u0016J\u001c\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\fH\u0016J\u0014\u0010\u0014\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\nR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/IndoorExerciseRankAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/zjwh/android_wh_physicalfitness/adapter/IndoorExerciseRankAdapter$MyViewHolder;", "()V", "mList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/rank/IndoorExerciseRankBean;", "addData", "", "list", "", "getItemCount", "", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", br.f.F, "setData", "MyViewHolder", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class IndoorExerciseRankAdapter extends RecyclerView.Adapter<MyViewHolder> {

    @NotNull
    private List<IndoorExerciseRankBean> mList = new ArrayList();

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R\u001a\u0010\u001a\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R\u001a\u0010\u001d\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0014\"\u0004\b\u001f\u0010\u0016¨\u0006 "}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/IndoorExerciseRankAdapter$MyViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/zjwh/android_wh_physicalfitness/adapter/IndoorExerciseRankAdapter;Landroid/view/View;)V", "mIconView", "Lcom/zjwh/android_wh_physicalfitness/view/IconView;", "getMIconView", "()Lcom/zjwh/android_wh_physicalfitness/view/IconView;", "setMIconView", "(Lcom/zjwh/android_wh_physicalfitness/view/IconView;)V", "mIvNumber", "Landroid/widget/ImageView;", "getMIvNumber", "()Landroid/widget/ImageView;", "setMIvNumber", "(Landroid/widget/ImageView;)V", "mStepNum", "Landroid/widget/TextView;", "getMStepNum", "()Landroid/widget/TextView;", "setMStepNum", "(Landroid/widget/TextView;)V", "mStudentName", "getMStudentName", "setMStudentName", "mStudentSign", "getMStudentSign", "setMStudentSign", "mTvNumber", "getMTvNumber", "setMTvNumber", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MyViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        private IconView mIconView;

        @NotNull
        private ImageView mIvNumber;

        @NotNull
        private TextView mStepNum;

        @NotNull
        private TextView mStudentName;

        @NotNull
        private TextView mStudentSign;

        @NotNull
        private TextView mTvNumber;
        final /* synthetic */ IndoorExerciseRankAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MyViewHolder(@NotNull IndoorExerciseRankAdapter indoorExerciseRankAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = indoorExerciseRankAdapter;
            View findViewById = itemView.findViewById(R.id.tvTitle);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            this.mStudentName = (TextView) findViewById;
            View findViewById2 = itemView.findViewById(R.id.tvNumber);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
            this.mTvNumber = (TextView) findViewById2;
            View findViewById3 = itemView.findViewById(R.id.ivNumber);
            Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
            this.mIvNumber = (ImageView) findViewById3;
            View findViewById4 = itemView.findViewById(R.id.iconView);
            Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
            this.mIconView = (IconView) findViewById4;
            View findViewById5 = itemView.findViewById(R.id.tvSubTitle);
            Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(...)");
            this.mStudentSign = (TextView) findViewById5;
            View findViewById6 = itemView.findViewById(R.id.tvTagView);
            Intrinsics.checkNotNullExpressionValue(findViewById6, "findViewById(...)");
            this.mStepNum = (TextView) findViewById6;
        }

        @NotNull
        public final IconView getMIconView() {
            return this.mIconView;
        }

        @NotNull
        public final ImageView getMIvNumber() {
            return this.mIvNumber;
        }

        @NotNull
        public final TextView getMStepNum() {
            return this.mStepNum;
        }

        @NotNull
        public final TextView getMStudentName() {
            return this.mStudentName;
        }

        @NotNull
        public final TextView getMStudentSign() {
            return this.mStudentSign;
        }

        @NotNull
        public final TextView getMTvNumber() {
            return this.mTvNumber;
        }

        public final void setMIconView(@NotNull IconView iconView) {
            Intrinsics.checkNotNullParameter(iconView, "<set-?>");
            this.mIconView = iconView;
        }

        public final void setMIvNumber(@NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(imageView, "<set-?>");
            this.mIvNumber = imageView;
        }

        public final void setMStepNum(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.mStepNum = textView;
        }

        public final void setMStudentName(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.mStudentName = textView;
        }

        public final void setMStudentSign(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.mStudentSign = textView;
        }

        public final void setMTvNumber(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.mTvNumber = textView;
        }
    }

    public final void addData(@NotNull List<IndoorExerciseRankBean> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.mList.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mList.size();
    }

    public final void setData(@NotNull List<IndoorExerciseRankBean> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.mList.clear();
        this.mList.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull MyViewHolder holder, int position) {
        String str;
        Intrinsics.checkNotNullParameter(holder, "holder");
        IndoorExerciseRankBean indoorExerciseRankBean = this.mList.get(position);
        holder.getMIconView().setData(indoorExerciseRankBean.getIconUrl(), indoorExerciseRankBean.getGender());
        holder.getMTvNumber().setText(String.valueOf(indoorExerciseRankBean.getOrder()));
        int order = indoorExerciseRankBean.getOrder();
        if (order == 1) {
            holder.getMIvNumber().setImageResource(R.drawable.rank_first_icon);
            holder.getMIvNumber().setVisibility(0);
            holder.getMTvNumber().setVisibility(8);
        } else if (order == 2) {
            holder.getMIvNumber().setImageResource(R.drawable.rank_second_icon);
            holder.getMIvNumber().setVisibility(0);
            holder.getMTvNumber().setVisibility(8);
        } else if (order != 3) {
            holder.getMIvNumber().setVisibility(8);
            holder.getMTvNumber().setVisibility(0);
        } else {
            holder.getMIvNumber().setImageResource(R.drawable.rank_third_icon);
            holder.getMIvNumber().setVisibility(0);
            holder.getMTvNumber().setVisibility(8);
        }
        holder.getMStudentName().setText(TextUtils.isEmpty(indoorExerciseRankBean.getName()) ? "" : indoorExerciseRankBean.getName());
        holder.getMStudentSign().setText(TextUtils.isEmpty(indoorExerciseRankBean.getSign()) ? holder.itemView.getContext().getString(R.string.txt_default_signature) : indoorExerciseRankBean.getSign());
        TextView mStepNum = holder.getMStepNum();
        if (indoorExerciseRankBean.getTotalStep() > 0) {
            str = indoorExerciseRankBean.getTotalStep() + "步";
        } else {
            str = "0步";
        }
        mStepNum.setText(str);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public MyViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.indoor_exercise_rank_list_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new MyViewHolder(this, inflate);
    }
}
