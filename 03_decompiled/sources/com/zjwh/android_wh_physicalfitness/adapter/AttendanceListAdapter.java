package com.zjwh.android_wh_physicalfitness.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.AttendanceListBean;
import com.zjwh.android_wh_physicalfitness.entity.AttendanceValidBean;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class AttendanceListAdapter extends RecyclerView.Adapter<ViewHolder> {
    private List<AttendanceListBean> mItems = new ArrayList();

    public static class ViewHolder extends RecyclerView.ViewHolder {
        private TextView mAttendanceTime;
        private View mLine;
        private TextView mState;
        private LinearLayout mValidLayout;
        private TextView mValidTime;

        public ViewHolder(View itemView) {
            super(itemView);
            this.mAttendanceTime = (TextView) itemView.findViewById(R.id.attendance_time);
            this.mValidTime = (TextView) itemView.findViewById(R.id.attendance_valid_time);
            this.mState = (TextView) itemView.findViewById(R.id.attendance_state);
            this.mValidLayout = (LinearLayout) itemView.findViewById(R.id.attendance_valid_layout);
            this.mLine = itemView.findViewById(R.id.line);
        }
    }

    private TextView getTextView(Context context, boolean isValid, String text) {
        TextView textView = new TextView(context);
        textView.setTextColor(ContextCompat.getColor(context, isValid ? R.color.text_color_major : R.color.color_warning));
        textView.setTextSize(13.0f);
        textView.setText(text);
        return textView;
    }

    public void addItems(List<AttendanceListBean> items) {
        this.mItems.addAll(items);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<AttendanceListBean> list = this.mItems;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void setItems(List<AttendanceListBean> items) {
        this.mItems.clear();
        this.mItems.addAll(items);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder holder, int position) {
        AttendanceListBean attendanceListBean = this.mItems.get(position);
        holder.mAttendanceTime.setText(DateUtil.INSTANCE.dateFormat("yyyy-MM-dd", attendanceListBean.getSigninTime()));
        holder.mValidTime.setText(String.format(Locale.getDefault(), "%d分钟", Integer.valueOf(attendanceListBean.getValidTime())));
        holder.mState.setText(attendanceListBean.getStatus() == 1 ? "出勤" : "无效");
        holder.mValidLayout.removeAllViews();
        if (attendanceListBean.getFragments() != null) {
            for (AttendanceValidBean attendanceValidBean : attendanceListBean.getFragments()) {
                LinearLayout linearLayout = holder.mValidLayout;
                Context context = holder.itemView.getContext();
                boolean z = attendanceListBean.getStatus() == 1;
                StringBuilder sb = new StringBuilder();
                DateUtil dateUtil = DateUtil.INSTANCE;
                sb.append(dateUtil.dateFormat(DateUtil.FORMAT_TYPE_HM, attendanceValidBean.getStartTime()));
                sb.append("-");
                sb.append(dateUtil.dateFormat(DateUtil.FORMAT_TYPE_HM, attendanceValidBean.getEndTime()));
                linearLayout.addView(getTextView(context, z, sb.toString()));
            }
        }
        holder.mAttendanceTime.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), attendanceListBean.getStatus() == 1 ? R.color.text_color_major : R.color.color_warning));
        holder.mValidTime.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), attendanceListBean.getStatus() == 1 ? R.color.text_color_major : R.color.color_warning));
        holder.mState.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), attendanceListBean.getStatus() == 1 ? R.color.text_color_major : R.color.color_warning));
        holder.mLine.setVisibility(position == getItemCount() - 1 ? 8 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.attendance_list_item, parent, false));
    }
}
