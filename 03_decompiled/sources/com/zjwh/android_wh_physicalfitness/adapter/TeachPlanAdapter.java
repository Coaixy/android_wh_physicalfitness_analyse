package com.zjwh.android_wh_physicalfitness.adapter;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.TeachPlanAdapter;
import com.zjwh.android_wh_physicalfitness.entity.mine.teachplan.TeachPlanClassBean;
import com.zjwh.android_wh_physicalfitness.mvi.teachplan.TeachPlanListActivityKt;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\bH\u0016J\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\bH\u0016J\u0014\u0010\u0011\u001a\u00020\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0013R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/TeachPlanAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/zjwh/android_wh_physicalfitness/adapter/TeachPlanAdapter$MyViewHolder;", "()V", "mList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/teachplan/TeachPlanClassBean;", "getItemCount", "", "onBindViewHolder", "", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", br.f.F, "setData", "list", "", "MyViewHolder", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class TeachPlanAdapter extends RecyclerView.Adapter<MyViewHolder> {

    @NotNull
    private List<TeachPlanClassBean> mList = new ArrayList();

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\u001a\u0010\u000e\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/TeachPlanAdapter$MyViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "tvClassName", "Landroid/widget/TextView;", "getTvClassName", "()Landroid/widget/TextView;", "setTvClassName", "(Landroid/widget/TextView;)V", "tvClassNum", "getTvClassNum", "setTvClassNum", "tvSemester", "getTvSemester", "setTvSemester", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class MyViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        private TextView tvClassName;

        @NotNull
        private TextView tvClassNum;

        @NotNull
        private TextView tvSemester;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MyViewHolder(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            View findViewById = view.findViewById(R.id.tvSemester);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            this.tvSemester = (TextView) findViewById;
            View findViewById2 = view.findViewById(R.id.tvClassName);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
            this.tvClassName = (TextView) findViewById2;
            View findViewById3 = view.findViewById(R.id.tvClassNum);
            Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
            this.tvClassNum = (TextView) findViewById3;
        }

        @NotNull
        public final TextView getTvClassName() {
            return this.tvClassName;
        }

        @NotNull
        public final TextView getTvClassNum() {
            return this.tvClassNum;
        }

        @NotNull
        public final TextView getTvSemester() {
            return this.tvSemester;
        }

        public final void setTvClassName(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.tvClassName = textView;
        }

        public final void setTvClassNum(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.tvClassNum = textView;
        }

        public final void setTvSemester(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.tvSemester = textView;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0(TeachPlanClassBean bean, MyViewHolder holder, View view) {
        Intrinsics.checkNotNullParameter(bean, "$bean");
        Intrinsics.checkNotNullParameter(holder, "$holder");
        if (bean.getClassNum() <= 0) {
            ToastUtil.INSTANCE.show("暂无课时信息");
            return;
        }
        Context context = holder.itemView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        String className = bean.getClassName();
        if (className == null) {
            className = "";
        }
        int cid = bean.getCid();
        int classNum = bean.getClassNum();
        String semesterName = bean.getSemesterName();
        TeachPlanListActivityKt.startTeachPlanListActivity(activity, className, cid, classNum, semesterName != null ? semesterName : "");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mList.size();
    }

    public final void setData(@NotNull List<TeachPlanClassBean> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.mList.clear();
        this.mList.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull final MyViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final TeachPlanClassBean teachPlanClassBean = this.mList.get(position);
        holder.getTvSemester().setText(teachPlanClassBean.getSemesterName());
        holder.getTvClassName().setText(teachPlanClassBean.getClassName());
        holder.getTvClassNum().setText(teachPlanClassBean.getClassNum() + "课时");
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: lx0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TeachPlanAdapter.onBindViewHolder$lambda$0(TeachPlanClassBean.this, holder, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public MyViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_teach_plan, parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new MyViewHolder(inflate);
    }
}
