package com.zjwh.android_wh_physicalfitness.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.MyCampusBean;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ChangeMyCampusAdapter extends RecyclerView.Adapter<MyViewHolder> {
    private List<MyCampusBean> mList = new ArrayList();
    private OnCampusSelectedListener mListener;

    public class MyViewHolder extends RecyclerView.ViewHolder {
        private TextView tvCampus;

        public MyViewHolder(View itemView) {
            super(itemView);
            this.tvCampus = (TextView) itemView.findViewById(R.id.tvCampus);
        }
    }

    public interface OnCampusSelectedListener {
        void onCampusSelectedListener(MyCampusBean bean);
    }

    public ChangeMyCampusAdapter(OnCampusSelectedListener mListener) {
        this.mListener = mListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<MyCampusBean> list = this.mList;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void setData(List<MyCampusBean> list) {
        this.mList.clear();
        this.mList.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(final MyViewHolder holder, int position) {
        final MyCampusBean myCampusBean = this.mList.get(position);
        if (myCampusBean == null) {
            return;
        }
        holder.tvCampus.setText(myCampusBean.getName());
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.zjwh.android_wh_physicalfitness.adapter.ChangeMyCampusAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (ChangeMyCampusAdapter.this.mListener == null || !myCampusBean.isAllowChange()) {
                    ToastUtil.INSTANCE.showToast("该校区无法切入");
                } else {
                    ChangeMyCampusAdapter.this.mListener.onCampusSelectedListener(myCampusBean);
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new MyViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.change_my_campus_item, parent, false));
    }
}
