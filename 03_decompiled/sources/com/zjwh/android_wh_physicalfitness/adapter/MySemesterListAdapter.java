package com.zjwh.android_wh_physicalfitness.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.SemesterInfoBean;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class MySemesterListAdapter extends RecyclerView.Adapter<MyViewHolder> {
    private List<SemesterInfoBean> mList = new ArrayList();
    private OnSemesterSelectedListener mListener;
    private int mSelectedPos;

    public class MyViewHolder extends RecyclerView.ViewHolder {
        private ImageView iv;

        /* renamed from: tv, reason: collision with root package name */
        private TextView f12591tv;

        public MyViewHolder(View itemView) {
            super(itemView);
            this.f12591tv = (TextView) itemView.findViewById(R.id.f12590tv);
            this.iv = (ImageView) itemView.findViewById(R.id.iv);
        }
    }

    public interface OnSemesterSelectedListener {
        void onSemesterSelectedListener(SemesterInfoBean bean);
    }

    public MySemesterListAdapter(OnSemesterSelectedListener mListener) {
        this.mListener = mListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSelected(int pos) {
        List<SemesterInfoBean> list = this.mList;
        if (list == null || list.size() <= this.mSelectedPos || this.mList.size() <= pos) {
            return;
        }
        this.mList.get(this.mSelectedPos).setSelected(false);
        notifyItemChanged(this.mSelectedPos);
        this.mList.get(pos).setSelected(true);
        notifyItemChanged(pos);
        this.mSelectedPos = pos;
    }

    public void clearData() {
        this.mList.clear();
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<SemesterInfoBean> list = this.mList;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void setData(List<SemesterInfoBean> list) {
        this.mSelectedPos = 0;
        this.mList.clear();
        this.mList.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(final MyViewHolder holder, int position) {
        final SemesterInfoBean semesterInfoBean = this.mList.get(position);
        if (semesterInfoBean == null) {
            return;
        }
        holder.f12591tv.setText(semesterInfoBean.getName());
        holder.iv.setImageResource(semesterInfoBean.isSelected() ? R.drawable.schools_checked : R.drawable.schools_unchecked);
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.zjwh.android_wh_physicalfitness.adapter.MySemesterListAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                MySemesterListAdapter.this.setSelected(holder.getAdapterPosition() - 1);
                if (MySemesterListAdapter.this.mListener != null) {
                    MySemesterListAdapter.this.mListener.onSemesterSelectedListener(semesterInfoBean);
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new MyViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.school_list_item, parent, false));
    }
}
