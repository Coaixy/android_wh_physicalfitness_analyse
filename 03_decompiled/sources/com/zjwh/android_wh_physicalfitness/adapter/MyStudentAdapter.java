package com.zjwh.android_wh_physicalfitness.adapter;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.StuClassResModel;
import com.zjwh.android_wh_physicalfitness.mvi.me.student.StudentListActivity;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class MyStudentAdapter extends RecyclerView.Adapter<MyViewHolder> {
    private List<StuClassResModel> mList = new ArrayList();

    public class MyViewHolder extends RecyclerView.ViewHolder {
        private View line;
        private RelativeLayout rlCourseStu;
        private TextView tv1;
        private TextView tv2;

        public MyViewHolder(View itemView) {
            super(itemView);
            this.tv1 = (TextView) itemView.findViewById(R.id.tv1_1);
            this.tv2 = (TextView) itemView.findViewById(R.id.tv1_2);
            this.rlCourseStu = (RelativeLayout) itemView.findViewById(R.id.rl_course_stu);
            this.line = itemView.findViewById(R.id.line);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void onBind(StuClassResModel bean) {
            this.tv1.setText(bean.getClassName());
            this.tv2.setText(this.itemView.getContext().getString(R.string.student_class_counts, Integer.valueOf(bean.getStudentNum())));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<StuClassResModel> list = this.mList;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void setData(List<StuClassResModel> list) {
        this.mList.clear();
        this.mList.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(final MyViewHolder holder, int position) {
        final StuClassResModel stuClassResModel = this.mList.get(position);
        if (stuClassResModel == null) {
            return;
        }
        holder.onBind(stuClassResModel);
        holder.rlCourseStu.setOnClickListener(new View.OnClickListener() { // from class: com.zjwh.android_wh_physicalfitness.adapter.MyStudentAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                StudentListActivity.start((Activity) holder.itemView.getContext(), stuClassResModel.getCid());
            }
        });
        holder.line.setVisibility(position == this.mList.size() + (-1) ? 8 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new MyViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_course_or_student, parent, false));
    }
}
