package com.zjwh.android_wh_physicalfitness.adapter;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.HistoryRankAdapter;
import com.zjwh.android_wh_physicalfitness.entity.rank.HistoryRank;
import com.zjwh.android_wh_physicalfitness.entity.rank.RankHistoryBean;
import com.zjwh.android_wh_physicalfitness.mvi.home.RankingListActivity;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001d\u001eB\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\r\u001a\u00020\u0007H\u0016J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0007H\u0016J\u0018\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0007H\u0016J\u001c\u0010\u0016\u001a\u00020\u000f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u0010\u0010\u001b\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/HistoryRankAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/zjwh/android_wh_physicalfitness/adapter/HistoryRankAdapter$MyHistoryRankViewHolder;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", CommonConstant.KEY_GENDER, "", "historyRankList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/rank/RankHistoryBean;", "mListener", "Lcom/zjwh/android_wh_physicalfitness/adapter/HistoryRankAdapter$OnItemClickListener;", "getItemCount", "onBindViewHolder", "", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", br.f.F, "setData", "items", "", "isFirst", "", "setOnClickListener", br.f.s, "MyHistoryRankViewHolder", "OnItemClickListener", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class HistoryRankAdapter extends RecyclerView.Adapter<MyHistoryRankViewHolder> {

    @NotNull
    private final Context context;
    private final int gender;

    @NotNull
    private final List<RankHistoryBean> historyRankList;

    @Nullable
    private OnItemClickListener mListener;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0004R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000e¨\u0006\u0015"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/HistoryRankAdapter$MyHistoryRankViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "line", "getLine", "()Landroid/view/View;", "setLine", "tvDate", "Landroid/widget/TextView;", "getTvDate", "()Landroid/widget/TextView;", "setTvDate", "(Landroid/widget/TextView;)V", "tvDis", "getTvDis", "setTvDis", "tvOrder", "getTvOrder", "setTvOrder", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class MyHistoryRankViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        private View line;

        @NotNull
        private TextView tvDate;

        @NotNull
        private TextView tvDis;

        @NotNull
        private TextView tvOrder;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MyHistoryRankViewHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View findViewById = itemView.findViewById(R.id.tvDate);
            Intrinsics.checkNotNull(findViewById, "null cannot be cast to non-null type android.widget.TextView");
            this.tvDate = (TextView) findViewById;
            View findViewById2 = itemView.findViewById(R.id.tvRank);
            Intrinsics.checkNotNull(findViewById2, "null cannot be cast to non-null type android.widget.TextView");
            this.tvOrder = (TextView) findViewById2;
            View findViewById3 = itemView.findViewById(R.id.tvDis);
            Intrinsics.checkNotNull(findViewById3, "null cannot be cast to non-null type android.widget.TextView");
            this.tvDis = (TextView) findViewById3;
            View findViewById4 = itemView.findViewById(R.id.line);
            Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
            this.line = findViewById4;
        }

        @NotNull
        public final View getLine() {
            return this.line;
        }

        @NotNull
        public final TextView getTvDate() {
            return this.tvDate;
        }

        @NotNull
        public final TextView getTvDis() {
            return this.tvDis;
        }

        @NotNull
        public final TextView getTvOrder() {
            return this.tvOrder;
        }

        public final void setLine(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "<set-?>");
            this.line = view;
        }

        public final void setTvDate(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.tvDate = textView;
        }

        public final void setTvDis(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.tvDis = textView;
        }

        public final void setTvOrder(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.tvOrder = textView;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/HistoryRankAdapter$OnItemClickListener;", "", "onItemClick", "", "item", "Lcom/zjwh/android_wh_physicalfitness/entity/rank/HistoryRank;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface OnItemClickListener {
        void onItemClick(@Nullable HistoryRank item);
    }

    public HistoryRankAdapter(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.historyRankList = new ArrayList();
        this.gender = UserManager.getInstance().getUserInfo().getSex();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0(RankHistoryBean item, View view) {
        Intrinsics.checkNotNullParameter(item, "$item");
        if (item.getType() == 1) {
            String dateFormat = DateUtil.INSTANCE.dateFormat("yyyy-MM-dd", item.getDate());
            RankingListActivity.Companion companion = RankingListActivity.INSTANCE;
            Activity scanForActivity = Utils.scanForActivity(view.getContext());
            Intrinsics.checkNotNullExpressionValue(scanForActivity, "scanForActivity(...)");
            companion.start(scanForActivity, dateFormat, false);
            return;
        }
        String dateFormat2 = DateUtil.INSTANCE.dateFormat(DateUtil.FORMAT_TYPE_YM_2, item.getDate());
        RankingListActivity.Companion companion2 = RankingListActivity.INSTANCE;
        Activity scanForActivity2 = Utils.scanForActivity(view.getContext());
        Intrinsics.checkNotNullExpressionValue(scanForActivity2, "scanForActivity(...)");
        companion2.start(scanForActivity2, dateFormat2, 3, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.historyRankList.size();
    }

    public final void setData(@NotNull List<RankHistoryBean> items, boolean isFirst) {
        Intrinsics.checkNotNullParameter(items, "items");
        if (isFirst) {
            this.historyRankList.clear();
            this.historyRankList.addAll(items);
            notifyDataSetChanged();
        } else {
            int size = this.historyRankList.size();
            this.historyRankList.addAll(items);
            notifyItemRangeInserted(size, items.size());
        }
    }

    public final void setOnClickListener(@Nullable OnItemClickListener listener) {
        this.mListener = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull MyHistoryRankViewHolder holder, int position) {
        int rank;
        StringBuilder sb;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        final RankHistoryBean rankHistoryBean = this.historyRankList.get(position);
        holder.getTvDate().setText(DateUtil.INSTANCE.dateFormat(rankHistoryBean.getType() == 1 ? DateUtil.FORMAT_TYPE_YMD_2 : DateUtil.FORMAT_TYPE_YM, rankHistoryBean.getDate()));
        if (rankHistoryBean.getRank() > 0) {
            TextView tvOrder = holder.getTvOrder();
            if (this.gender == 1) {
                rank = rankHistoryBean.getRank();
                sb = new StringBuilder();
                str = "男生第 ";
            } else {
                rank = rankHistoryBean.getRank();
                sb = new StringBuilder();
                str = "女生第 ";
            }
            sb.append(str);
            sb.append(rank);
            sb.append(" 名");
            tvOrder.setText(sb.toString());
            TextView tvDis = holder.getTvDis();
            if (rankHistoryBean.getType() == 1) {
                str2 = "";
            } else {
                str2 = "总公里数：" + Utils.convertKmDouble(rankHistoryBean.getLength()) + "KM";
            }
            tvDis.setText(str2);
            holder.getTvDis().setVisibility(0);
        } else {
            holder.getTvOrder().setText("未进入榜单，继续努力");
            holder.getTvDis().setVisibility(8);
        }
        holder.getLine().setVisibility(position < getItemCount() - 1 ? 0 : 8);
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: ht
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HistoryRankAdapter.onBindViewHolder$lambda$0(RankHistoryBean.this, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public MyHistoryRankViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View inflate = LayoutInflater.from(this.context).inflate(R.layout.item_rank_history, parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new MyHistoryRankViewHolder(inflate);
    }
}
