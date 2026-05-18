package com.zjwh.android_wh_physicalfitness.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.database.NearBySchoolBean;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ChangeCampusAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private final List<NearBySchoolBean> mItems;
    private final OnItemClickListener mOnItemClickListener;

    public static class MyHeaderViewHolder extends RecyclerView.ViewHolder {
        private final TextView txtTitle;

        public MyHeaderViewHolder(View itemView) {
            super(itemView);
            this.txtTitle = (TextView) itemView.findViewById(R.id.tv_title);
        }
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {
        private final View mLine;
        private final TextView tvCampus;

        public MyViewHolder(View itemView) {
            super(itemView);
            this.tvCampus = (TextView) itemView.findViewById(R.id.tv_current_school);
            this.mLine = itemView.findViewById(R.id.current_line);
        }
    }

    public interface OnItemClickListener {
        void onItemClickListener(NearBySchoolBean bean);
    }

    public ChangeCampusAdapter(List<NearBySchoolBean> mItems, OnItemClickListener listener) {
        this.mOnItemClickListener = listener;
        this.mItems = mItems;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<NearBySchoolBean> list = this.mItems;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return this.mItems.get(position).getViewType();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        final NearBySchoolBean nearBySchoolBean = this.mItems.get(position);
        if (holder instanceof MyHeaderViewHolder) {
            ((MyHeaderViewHolder) holder).txtTitle.setText(nearBySchoolBean.getCampusName());
            return;
        }
        if (holder instanceof MyViewHolder) {
            boolean z = this.mItems.get(position - 1).getViewType() == 2;
            MyViewHolder myViewHolder = (MyViewHolder) holder;
            myViewHolder.tvCampus.setText(nearBySchoolBean.getCampusName());
            myViewHolder.mLine.setVisibility(z ? 0 : 8);
            holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.zjwh.android_wh_physicalfitness.adapter.ChangeCampusAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    if (ChangeCampusAdapter.this.mOnItemClickListener != null) {
                        ChangeCampusAdapter.this.mOnItemClickListener.onItemClickListener(nearBySchoolBean);
                    }
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return viewType != 2 ? new MyHeaderViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.change_school_title_layout, parent, false)) : new MyViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.my_campus_item, parent, false));
    }
}
