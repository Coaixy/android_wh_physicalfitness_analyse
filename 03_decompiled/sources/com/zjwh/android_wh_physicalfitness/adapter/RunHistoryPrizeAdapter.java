package com.zjwh.android_wh_physicalfitness.adapter;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.PrizeListBean;
import com.zjwh.android_wh_physicalfitness.othe.JPushCmdUtils;
import com.zjwh.android_wh_physicalfitness.statistics.StatisticsManage;
import com.zjwh.android_wh_physicalfitness.statistics.UMengHelper;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class RunHistoryPrizeAdapter extends RecyclerView.Adapter<MyViewHolder> {
    private List<PrizeListBean> mList = new ArrayList();
    private StatisticsManage manage = new StatisticsManage();

    public static class MyViewHolder extends RecyclerView.ViewHolder {
        private ImageView ivPrizeIcon;
        private View mLine;
        private TextView tvDate;
        private TextView tvPrizeName;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            this.tvPrizeName = (TextView) itemView.findViewById(R.id.tvPrizeName);
            this.tvDate = (TextView) itemView.findViewById(R.id.tvDate);
            this.ivPrizeIcon = (ImageView) itemView.findViewById(R.id.ivPrizeIcon);
            this.mLine = itemView.findViewById(R.id.strokeLine);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<PrizeListBean> list = this.mList;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void setData(List<PrizeListBean> list) {
        StatisticsManage statisticsManage = this.manage;
        if (statisticsManage != null) {
            statisticsManage.clear();
        }
        this.mList.clear();
        this.mList.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull final MyViewHolder holder, @SuppressLint({"RecyclerView"}) int position) {
        final PrizeListBean prizeListBean = this.mList.get(position);
        if (prizeListBean == null) {
            return;
        }
        StatisticsManage statisticsManage = this.manage;
        if (statisticsManage != null) {
            statisticsManage.exposure(holder.itemView.getContext(), position, null, UMengHelper.UMengEventId.DWREWARD, "exposure_" + prizeListBean.getPrizeName(), prizeListBean.getAdExposingCodes());
        }
        holder.tvPrizeName.setText(TextUtils.isEmpty(prizeListBean.getPrizeName()) ? "" : prizeListBean.getPrizeName());
        holder.tvDate.setVisibility((prizeListBean.getPrizeValidStartTime() <= 0 || prizeListBean.getPrizeValidEndTime() <= 0) ? 8 : 0);
        TextView textView = holder.tvDate;
        DateUtil dateUtil = DateUtil.INSTANCE;
        textView.setText(String.format("有效日期：%s ~ %s", dateUtil.dateFormat(DateUtil.FORMAT_TYPE_YMD_2, prizeListBean.getPrizeValidStartTime()), dateUtil.dateFormat(DateUtil.FORMAT_TYPE_YMD_2, prizeListBean.getPrizeValidEndTime())));
        if (!TextUtils.isEmpty(prizeListBean.getLogoUrl())) {
            Glide.with(holder.itemView.getContext()).load(prizeListBean.getLogoUrl()).into(holder.ivPrizeIcon);
        } else if (prizeListBean.getPrizeValidStartTime() == -1) {
            holder.ivPrizeIcon.setImageResource(R.drawable.ic_warning);
        } else {
            holder.ivPrizeIcon.setImageResource(0);
        }
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.zjwh.android_wh_physicalfitness.adapter.RunHistoryPrizeAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (TextUtils.isEmpty(prizeListBean.getDefinedUrl())) {
                    return;
                }
                if (RunHistoryPrizeAdapter.this.manage != null) {
                    RunHistoryPrizeAdapter.this.manage.click(holder.itemView.getContext(), null, UMengHelper.UMengEventId.DWREWARD, "click_" + prizeListBean.getPrizeName());
                }
                JPushCmdUtils.jumpAppActivity((Activity) holder.itemView.getContext(), prizeListBean.getDefinedUrl());
            }
        });
        holder.mLine.setVisibility(position != getItemCount() + (-1) ? 0 : 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new MyViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.run_history_prize_list_item, parent, false));
    }
}
