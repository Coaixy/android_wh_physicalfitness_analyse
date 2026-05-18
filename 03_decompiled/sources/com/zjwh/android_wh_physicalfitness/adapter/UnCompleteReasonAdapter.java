package com.zjwh.android_wh_physicalfitness.adapter;

import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.zjwh.android_wh_physicalfitness.BuildConfig;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.UnCompleteReasonAdapter;
import com.zjwh.android_wh_physicalfitness.entity.sport.CompleteConditionBean;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.view.TextViewDrawable;
import com.zjwh.android_wh_physicalfitness.view.dialog.CaptureDetailsDialog;
import com.zjwh.android_wh_physicalfitness.view.dialog.FaceDetailsDialog;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class UnCompleteReasonAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private int mRrid = 0;
    private String mRunFaceCheck = "";
    private List<CompleteConditionBean> mList = new ArrayList();

    public static class HeadViewHolder extends RecyclerView.ViewHolder {
        private TextView mTvDetailRule;

        public HeadViewHolder(@NonNull View itemView) {
            super(itemView);
            this.mTvDetailRule = (TextView) itemView.findViewById(R.id.tvDetailRule);
        }
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {
        private ImageView mIvReasonIcon;
        private ImageView mIvState;
        private TextViewDrawable mTvReason;

        public MyViewHolder(View itemView) {
            super(itemView);
            this.mTvReason = (TextViewDrawable) itemView.findViewById(R.id.tvReason);
            this.mIvState = (ImageView) itemView.findViewById(R.id.ivState);
            this.mIvReasonIcon = (ImageView) itemView.findViewById(R.id.ivReasonIcon);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$0(RecyclerView.ViewHolder viewHolder, View view) {
        new CaptureDetailsDialog.Builder(Utils.scanForActivity(viewHolder.itemView.getContext())).setRrid(this.mRrid).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$1(RecyclerView.ViewHolder viewHolder, View view) {
        new FaceDetailsDialog.Builder(viewHolder.itemView.getContext()).setRunFaceCheck(this.mRunFaceCheck).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onBindViewHolder$2(RecyclerView.ViewHolder viewHolder, View view) {
        WebViewActivity.INSTANCE.start(Utils.scanForActivity(viewHolder.itemView.getContext()), BuildConfig.SPORT_TIP);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<CompleteConditionBean> list = this.mList;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull final RecyclerView.ViewHolder holder, int position) {
        if (!(holder instanceof MyViewHolder)) {
            if (holder instanceof HeadViewHolder) {
                ((HeadViewHolder) holder).mTvDetailRule.setOnClickListener(new View.OnClickListener() { // from class: tz0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        UnCompleteReasonAdapter.lambda$onBindViewHolder$2(RecyclerView.ViewHolder.this, view);
                    }
                });
                return;
            }
            return;
        }
        CompleteConditionBean completeConditionBean = this.mList.get(position);
        if (completeConditionBean == null) {
            return;
        }
        if (completeConditionBean.getType() == 17 && this.mRrid > 0) {
            ((MyViewHolder) holder).mTvReason.setOnClickListener(new View.OnClickListener() { // from class: rz0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UnCompleteReasonAdapter.this.lambda$onBindViewHolder$0(holder, view);
                }
            });
        } else if (completeConditionBean.getType() != 18 || this.mRrid <= 0) {
            ((MyViewHolder) holder).mTvReason.clearAllDrawable();
        } else {
            ((MyViewHolder) holder).mTvReason.setOnClickListener(new View.OnClickListener() { // from class: sz0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UnCompleteReasonAdapter.this.lambda$onBindViewHolder$1(holder, view);
                }
            });
        }
        MyViewHolder myViewHolder = (MyViewHolder) holder;
        myViewHolder.mTvReason.setText(completeConditionBean.getReason());
        myViewHolder.mTvReason.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), completeConditionBean.getCompleteStatus() == 1 ? R.color.color_text_secondary : R.color.color_module_1_error));
        myViewHolder.mTvReason.setTypeface(Typeface.defaultFromStyle(1));
        myViewHolder.mIvState.setVisibility(8);
        myViewHolder.mIvReasonIcon.setImageResource(completeConditionBean.getCompleteStatus() == 2 ? R.drawable.sport_reason_review_new_icon : completeConditionBean.getCompleteStatus() == 1 ? R.drawable.sport_reason_uncomplete_new_icon : R.drawable.ic_warning);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return viewType == 0 ? new HeadViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.uncomplete_reason_list_head_view, parent, false)) : new MyViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.uncomplete_reason_list_item, parent, false));
    }

    public void setData(List<CompleteConditionBean> list) {
        this.mList.clear();
        this.mList.addAll(list);
        notifyDataSetChanged();
    }

    public void setRunFaceCheck(String faceCheck) {
        this.mRunFaceCheck = faceCheck;
    }

    public void setmRrid(int rrid) {
        this.mRrid = rrid;
    }
}
