package com.zjwh.android_wh_physicalfitness.adapter;

import android.app.Activity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.NoticeListAdapter;
import com.zjwh.android_wh_physicalfitness.entity.NoticeListBean;
import com.zjwh.android_wh_physicalfitness.mvi.notice.NoticeDetailActivity;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class NoticeListAdapter extends RecyclerView.Adapter<MyViewHolder> {
    private List<NoticeListBean> mList = new ArrayList();

    public class MyViewHolder extends RecyclerView.ViewHolder {
        private View mLine;
        private TextView tvAuthor;
        private TextView tvTime;
        private TextView tvTitle;

        public MyViewHolder(View itemView) {
            super(itemView);
            this.tvTitle = (TextView) itemView.findViewById(R.id.tv_title);
            this.tvAuthor = (TextView) itemView.findViewById(R.id.tv_author);
            this.tvTime = (TextView) itemView.findViewById(R.id.tv_time);
            this.mLine = itemView.findViewById(R.id.line);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onBindViewHolder$0(MyViewHolder myViewHolder, NoticeListBean noticeListBean, View view) {
        NoticeDetailActivity.INSTANCE.start((Activity) myViewHolder.itemView.getContext(), noticeListBean.getId());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<NoticeListBean> list = this.mList;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void setData(List<NoticeListBean> list) {
        this.mList.clear();
        this.mList.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(final MyViewHolder holder, int position) {
        final NoticeListBean noticeListBean = this.mList.get(position);
        if (noticeListBean == null) {
            return;
        }
        holder.tvTitle.setText(TextUtils.isEmpty(noticeListBean.getTitle()) ? "" : noticeListBean.getTitle());
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(noticeListBean.getPublisherRole())) {
            sb.append(noticeListBean.getPublisherRole());
        }
        if (!TextUtils.isEmpty(noticeListBean.getPublisher())) {
            if (sb.length() > 0) {
                sb.append("  ");
            }
            sb.append(noticeListBean.getPublisher());
        }
        holder.tvAuthor.setText(sb.toString());
        holder.tvTime.setText(DateUtil.INSTANCE.dateFormat(DateUtil.FORMAT_TYPE_YMD_2, noticeListBean.getPublishDate()));
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.zjwh.android_wh_physicalfitness.adapter.OooO0OO
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NoticeListAdapter.lambda$onBindViewHolder$0(NoticeListAdapter.MyViewHolder.this, noticeListBean, view);
            }
        });
        holder.mLine.setVisibility(position == getItemCount() + (-1) ? 8 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new MyViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.notici_list_item, parent, false));
    }
}
