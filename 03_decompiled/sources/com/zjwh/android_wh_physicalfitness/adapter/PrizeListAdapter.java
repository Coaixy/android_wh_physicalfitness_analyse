package com.zjwh.android_wh_physicalfitness.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.PrizeListBean;
import com.zjwh.android_wh_physicalfitness.statistics.StatisticsManage;
import com.zjwh.android_wh_physicalfitness.statistics.UMengHelper;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class PrizeListAdapter extends RecyclerView.Adapter<PrizeViewHolder> {
    private List<PrizeListBean> mList = new ArrayList();
    private StatisticsManage manage = new StatisticsManage();

    public void addList(List<PrizeListBean> list) {
        this.mList.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<PrizeListBean> list = this.mList;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void setList(List<PrizeListBean> list) {
        StatisticsManage statisticsManage = this.manage;
        if (statisticsManage != null) {
            statisticsManage.clear();
        }
        this.mList.clear();
        this.mList.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull final PrizeViewHolder holder, int position) {
        PrizeListBean prizeListBean = this.mList.get(position);
        if (this.manage != null && !prizeListBean.getPrizeName().equals(holder.itemView.getContext().getString(R.string.default_prize_name))) {
            this.manage.exposure(holder.itemView.getContext(), position, null, UMengHelper.UMengEventId.MYREWARD, "exposure_" + prizeListBean.getPrizeName(), prizeListBean.getAdExposingCodes());
        }
        holder.onBind(prizeListBean, this.manage);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public PrizeViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new PrizeViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_gift_list_item, parent, false));
    }
}
