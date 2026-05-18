package com.sw.emoji.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.sw.emoji.R;
import com.sw.emoji.entity.EmotionBean;
import com.sw.emoji.interfaces.EmoticonClickListener;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class EmotionsAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private List<EmotionBean> mItems;
    private EmoticonClickListener<EmotionBean> mOnClickListener;

    public class IvViewHolder extends RecyclerView.ViewHolder {
        private ImageView mEmoji;

        public IvViewHolder(View itemView) {
            super(itemView);
            this.mEmoji = (ImageView) itemView.findViewById(R.id.emoji);
        }
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private AppCompatTextView mEmoji;

        public ViewHolder(View itemView) {
            super(itemView);
            this.mEmoji = (AppCompatTextView) itemView.findViewById(R.id.emoji);
        }
    }

    public EmotionsAdapter(List<EmotionBean> items, EmoticonClickListener<EmotionBean> onClickListener) {
        this.mItems = items;
        this.mOnClickListener = onClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<EmotionBean> list = this.mItems;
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
    public void onBindViewHolder(final RecyclerView.ViewHolder holder, int position) {
        final EmotionBean emotionBean = this.mItems.get(position);
        if (holder instanceof IvViewHolder) {
            ((IvViewHolder) holder).mEmoji.setImageResource(emotionBean.getResId());
        } else {
            ((ViewHolder) holder).mEmoji.setText(emotionBean.getEmoji());
        }
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.sw.emoji.adapter.EmotionsAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (EmotionsAdapter.this.mOnClickListener != null) {
                    EmotionsAdapter.this.mOnClickListener.onEmoticonClick(emotionBean);
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return viewType != 2 ? new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_emotion, parent, false)) : new IvViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_emotion_iv, parent, false));
    }
}
