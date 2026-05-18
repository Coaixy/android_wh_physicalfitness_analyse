package com.zjwh.android_wh_physicalfitness.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.rollcall.RollCallRankBean;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class RollCallAdapter extends RecyclerView.Adapter<ViewHolder> {
    private List<RollCallRankBean> mItems = new ArrayList();

    public class ViewHolder extends RecyclerView.ViewHolder {
        private ImageView mIvIcon;
        private ImageView mIvRankIcon;
        private TextView mTvCampusId;
        private TextView mTvRankNum;
        private TextView mTvRankTime;
        private TextView mTvStudentName;

        public ViewHolder(View itemView) {
            super(itemView);
            this.mTvRankNum = (TextView) itemView.findViewById(R.id.tvRankNum);
            this.mTvStudentName = (TextView) itemView.findViewById(R.id.tvStudentName);
            this.mTvCampusId = (TextView) itemView.findViewById(R.id.tvCampusId);
            this.mTvRankTime = (TextView) itemView.findViewById(R.id.tvRankTime);
            this.mIvRankIcon = (ImageView) itemView.findViewById(R.id.ivRankIcon);
            this.mIvIcon = (ImageView) itemView.findViewById(R.id.ivIcon);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void onBind(RollCallRankBean bean) {
            if (bean == null) {
                return;
            }
            this.mTvStudentName.setText(bean.getStudentName());
            this.mTvCampusId.setText(bean.getCampusId());
            this.mTvRankNum.setText(String.valueOf(bean.getOrder()));
            this.mTvRankTime.setText(DateUtil.INSTANCE.dateFormat(DateUtil.FORMAT_TYPE_HM, bean.getSignTime()));
            Utils.setIcon(this.itemView.getContext(), bean.getIcon(), this.mIvIcon, bean.getSex());
            int order = bean.getOrder();
            if (order == 1) {
                this.mIvRankIcon.setImageResource(R.drawable.roll_call_rank_first_icon);
                this.mIvRankIcon.setVisibility(0);
                this.mTvRankNum.setVisibility(4);
            } else if (order == 2) {
                this.mIvRankIcon.setImageResource(R.drawable.roll_call_rank_second_icon);
                this.mIvRankIcon.setVisibility(0);
                this.mTvRankNum.setVisibility(4);
            } else if (order != 3) {
                this.mIvRankIcon.setImageResource(R.color.white);
                this.mIvRankIcon.setVisibility(8);
                this.mTvRankNum.setVisibility(0);
            } else {
                this.mIvRankIcon.setImageResource(R.drawable.roll_call_rank_third_icon);
                this.mIvRankIcon.setVisibility(0);
                this.mTvRankNum.setVisibility(4);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<RollCallRankBean> list = this.mItems;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void setItems(List<RollCallRankBean> items) {
        this.mItems.clear();
        this.mItems.addAll(items);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder holder, int position) {
        holder.onBind(this.mItems.get(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.roll_call_rank_item, parent, false));
    }
}
