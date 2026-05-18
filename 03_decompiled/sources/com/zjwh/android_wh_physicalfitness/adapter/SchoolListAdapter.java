package com.zjwh.android_wh_physicalfitness.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.SchoolsAndSemeBean;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class SchoolListAdapter extends RecyclerView.Adapter<MyViewHolder> {
    private List<SchoolsAndSemeBean> mList = new ArrayList();
    private OnSchoolSelectedListener mListener;
    private int mSelectedPos;

    public class MyViewHolder extends RecyclerView.ViewHolder {
        private ImageView iv;

        /* renamed from: tv, reason: collision with root package name */
        private TextView f12592tv;

        public MyViewHolder(View itemView) {
            super(itemView);
            this.f12592tv = (TextView) itemView.findViewById(R.id.f12590tv);
            this.iv = (ImageView) itemView.findViewById(R.id.iv);
        }
    }

    public interface OnSchoolSelectedListener {
        void onSchoolSelectedListener(SchoolsAndSemeBean bean, int pos);
    }

    public SchoolListAdapter(OnSchoolSelectedListener mListener) {
        this.mListener = mListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSelected(int pos) {
        List<SchoolsAndSemeBean> list = this.mList;
        if (list == null || list.size() <= this.mSelectedPos || this.mList.size() <= pos) {
            return;
        }
        this.mList.get(this.mSelectedPos).setSelected(false);
        notifyItemChanged(this.mSelectedPos);
        this.mList.get(pos).setSelected(true);
        notifyItemChanged(pos);
        this.mSelectedPos = pos;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<SchoolsAndSemeBean> list = this.mList;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void setData(List<SchoolsAndSemeBean> list) {
        this.mSelectedPos = 0;
        this.mList.clear();
        this.mList.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(final MyViewHolder holder, int position) {
        final SchoolsAndSemeBean schoolsAndSemeBean = this.mList.get(position);
        if (schoolsAndSemeBean == null) {
            return;
        }
        holder.f12592tv.setText(schoolsAndSemeBean.getName());
        holder.iv.setImageResource(schoolsAndSemeBean.isSelected() ? R.drawable.schools_checked : R.drawable.schools_unchecked);
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.zjwh.android_wh_physicalfitness.adapter.SchoolListAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (SchoolListAdapter.this.mSelectedPos == holder.getAdapterPosition() - 1) {
                    return;
                }
                SchoolListAdapter.this.setSelected(holder.getAdapterPosition() - 1);
                if (SchoolListAdapter.this.mListener != null) {
                    SchoolListAdapter.this.mListener.onSchoolSelectedListener(schoolsAndSemeBean, holder.getAdapterPosition() - 1);
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new MyViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.school_list_item, parent, false));
    }
}
