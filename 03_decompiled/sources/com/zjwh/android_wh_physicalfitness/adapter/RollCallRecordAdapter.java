package com.zjwh.android_wh_physicalfitness.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.rollcall.RollCallRecordBean;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class RollCallRecordAdapter extends RecyclerView.Adapter<ViewHolder> {
    private List<RollCallRecordBean> mItems = new ArrayList();

    public class ViewHolder extends RecyclerView.ViewHolder {
        private View mLine;
        private TextView mTvRecordDate;
        private TextView mTvSignInTime;
        private TextView mTvStatus;

        public ViewHolder(View itemView) {
            super(itemView);
            this.mTvRecordDate = (TextView) itemView.findViewById(R.id.tvRecordDate);
            this.mTvSignInTime = (TextView) itemView.findViewById(R.id.tvSignInTime);
            this.mTvStatus = (TextView) itemView.findViewById(R.id.tvStatus);
            this.mLine = itemView.findViewById(R.id.line);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void onBind(RollCallRecordBean bean, boolean hideLine) {
            TextView textView = this.mTvRecordDate;
            DateUtil dateUtil = DateUtil.INSTANCE;
            textView.setText(dateUtil.dateFormat(DateUtil.FORMAT_TYPE_YMD_2, bean.getRecordDate()));
            this.mTvSignInTime.setText(dateUtil.dateFormat("HH:mm:ss", bean.getRecordDate()));
            this.mLine.setVisibility(hideLine ? 8 : 0);
            int status = bean.getStatus();
            if (status == 2) {
                this.mTvStatus.setText("旷课");
                this.mTvStatus.setBackgroundResource(R.drawable.run_finish_status_2_bg);
                return;
            }
            if (status == 3) {
                this.mTvStatus.setText("事假");
                this.mTvStatus.setBackgroundResource(R.drawable.run_finish_status_3_bg);
                return;
            }
            if (status == 4) {
                this.mTvStatus.setText("病假");
                this.mTvStatus.setBackgroundResource(R.drawable.run_finish_status_3_bg);
            } else if (status == 5) {
                this.mTvStatus.setText("早退");
                this.mTvStatus.setBackgroundResource(R.drawable.run_finish_status_2_bg);
            } else if (status != 6) {
                this.mTvStatus.setText("出勤");
                this.mTvStatus.setBackgroundResource(R.drawable.run_finish_status_1_bg);
            } else {
                this.mTvStatus.setText("迟到");
                this.mTvStatus.setBackgroundResource(R.drawable.run_finish_status_2_bg);
            }
        }
    }

    public void addItems(List<RollCallRecordBean> ittems) {
        this.mItems.addAll(ittems);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<RollCallRecordBean> list = this.mItems;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void setItems(List<RollCallRecordBean> items) {
        this.mItems.clear();
        this.mItems.addAll(items);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder holder, int position) {
        RollCallRecordBean rollCallRecordBean = this.mItems.get(position);
        if (rollCallRecordBean == null) {
            return;
        }
        holder.onBind(rollCallRecordBean, position == this.mItems.size() - 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.roll_call_record_item, parent, false));
    }
}
