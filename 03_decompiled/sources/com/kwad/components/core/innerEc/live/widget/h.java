package com.kwad.components.core.innerEc.live.widget;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.kwad.sdk.R;
import com.kwad.sdk.utils.bi;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class h extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private final List<c> YF = new ArrayList();

    public static class a extends RecyclerView.ViewHolder {
        private final TextView YG;

        public a(@NonNull View view) {
            super(view);
            this.YG = (TextView) view.findViewById(R.id.ksad_content);
        }

        public final void c(c cVar) {
            this.YG.setText(cVar.sN());
        }
    }

    public static class b extends RecyclerView.ViewHolder {
        private final TextView YG;

        public b(@NonNull View view) {
            super(view);
            this.YG = (TextView) view.findViewById(R.id.ksad_content);
        }

        public final void c(c cVar) {
            this.YG.setText(cVar.sN());
            final ViewGroup viewGroup = (ViewGroup) this.YG.getParent();
            final ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            this.YG.post(new bi() { // from class: com.kwad.components.core.innerEc.live.widget.h.b.1
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    if (b.this.YG.getLineCount() == 1) {
                        viewGroup.setBackground(ContextCompat.getDrawable(b.this.itemView.getContext(), R.drawable.ksad_live_comment_single_line_bg));
                    } else {
                        viewGroup.setBackground(ContextCompat.getDrawable(b.this.itemView.getContext(), R.drawable.ksad_live_comment_double_line_bg));
                    }
                    viewGroup.setLayoutParams(layoutParams);
                }
            });
        }
    }

    public final void b(c cVar) {
        this.YF.add(cVar);
        notifyItemInserted(this.YF.size() - 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.YF.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.YF.get(i).getType();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        c cVar = this.YF.get(i);
        if (viewHolder instanceof b) {
            ((b) viewHolder).c(cVar);
        } else if (viewHolder instanceof a) {
            ((a) viewHolder).c(cVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        return i != 1 ? new b(from.inflate(R.layout.ksad_live_simple_list_item, viewGroup, false)) : new a(from.inflate(R.layout.ksad_live_system_notice_item, viewGroup, false));
    }

    public final void p(List<c> list) {
        int size = this.YF.size();
        this.YF.addAll(list);
        notifyItemRangeInserted(size, list.size());
    }
}
