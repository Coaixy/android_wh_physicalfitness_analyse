package com.zjwh.android_wh_physicalfitness.adapter;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.huawei.openalliance.ad.constant.br;
import com.umeng.socialize.common.SocializeConstants;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.TeachPlanDetailAdapter;
import com.zjwh.android_wh_physicalfitness.entity.mine.teachplan.TeachPlanDetailListBean;
import com.zjwh.android_wh_physicalfitness.mvi.FileReaderActivityKt;
import com.zjwh.android_wh_physicalfitness.mvi.ImageViewerActivity;
import com.zjwh.android_wh_physicalfitness.mvi.VideoPlayActivity;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\bH\u0016J\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\bH\u0016J\u0014\u0010\u0011\u001a\u00020\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0013R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/TeachPlanDetailAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/zjwh/android_wh_physicalfitness/adapter/TeachPlanDetailAdapter$MyViewHolder;", "()V", "mList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/teachplan/TeachPlanDetailListBean;", "getItemCount", "", "onBindViewHolder", "", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", br.f.F, "setData", "list", "", "MyViewHolder", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class TeachPlanDetailAdapter extends RecyclerView.Adapter<MyViewHolder> {

    @NotNull
    private List<TeachPlanDetailListBean> mList = new ArrayList();

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/TeachPlanDetailAdapter$MyViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "ivIcon", "Landroid/widget/ImageView;", "getIvIcon", "()Landroid/widget/ImageView;", "setIvIcon", "(Landroid/widget/ImageView;)V", "tvInfo", "Landroid/widget/TextView;", "getTvInfo", "()Landroid/widget/TextView;", "setTvInfo", "(Landroid/widget/TextView;)V", "tvName", "getTvName", "setTvName", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class MyViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        private ImageView ivIcon;

        @NotNull
        private TextView tvInfo;

        @NotNull
        private TextView tvName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MyViewHolder(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            View findViewById = view.findViewById(R.id.ivIcon);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            this.ivIcon = (ImageView) findViewById;
            View findViewById2 = view.findViewById(R.id.tvName);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
            this.tvName = (TextView) findViewById2;
            View findViewById3 = view.findViewById(R.id.tvInfo);
            Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
            this.tvInfo = (TextView) findViewById3;
        }

        @NotNull
        public final ImageView getIvIcon() {
            return this.ivIcon;
        }

        @NotNull
        public final TextView getTvInfo() {
            return this.tvInfo;
        }

        @NotNull
        public final TextView getTvName() {
            return this.tvName;
        }

        public final void setIvIcon(@NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(imageView, "<set-?>");
            this.ivIcon = imageView;
        }

        public final void setTvInfo(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.tvInfo = textView;
        }

        public final void setTvName(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.tvName = textView;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0(TeachPlanDetailListBean bean, MyViewHolder holder, View view) {
        Intrinsics.checkNotNullParameter(bean, "$bean");
        Intrinsics.checkNotNullParameter(holder, "$holder");
        String fileType = bean.getFileType();
        int hashCode = fileType.hashCode();
        if (hashCode == -748101438) {
            if (fileType.equals("archive")) {
                Context context = holder.itemView.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                FileReaderActivityKt.startFileReaderActivity((Activity) context, bean.getUrl());
                return;
            }
            return;
        }
        if (hashCode == 110986) {
            if (fileType.equals(SocializeConstants.KEY_PIC)) {
                ImageViewerActivity.Companion companion = ImageViewerActivity.INSTANCE;
                Context context2 = holder.itemView.getContext();
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                companion.start((Activity) context2, CollectionsKt.arrayListOf(bean.getUrl()), 0, false);
                return;
            }
            return;
        }
        if (hashCode == 112202875 && fileType.equals("video")) {
            VideoPlayActivity.Companion companion2 = VideoPlayActivity.INSTANCE;
            Context context3 = holder.itemView.getContext();
            Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type android.app.Activity");
            companion2.start((Activity) context3, bean.getUrl());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mList.size();
    }

    public final void setData(@NotNull List<TeachPlanDetailListBean> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.mList.clear();
        this.mList.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull final MyViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final TeachPlanDetailListBean teachPlanDetailListBean = this.mList.get(position);
        String fileType = teachPlanDetailListBean.getFileType();
        int hashCode = fileType.hashCode();
        if (hashCode != -748101438) {
            if (hashCode != 110986) {
                if (hashCode == 112202875 && fileType.equals("video")) {
                    holder.getIvIcon().setImageResource(R.drawable.teach_plan_video_icon);
                }
            } else if (fileType.equals(SocializeConstants.KEY_PIC)) {
                if (TextUtils.isEmpty(teachPlanDetailListBean.getUrl())) {
                    holder.getIvIcon().setImageResource(R.color.color_FF666666);
                } else {
                    Glide.with(holder.itemView.getContext()).load(teachPlanDetailListBean.getUrl()).centerCrop().into(holder.getIvIcon());
                }
            }
        } else if (fileType.equals("archive")) {
            holder.getIvIcon().setImageResource(R.drawable.teach_plan_archive_icon);
        }
        holder.getTvName().setText(teachPlanDetailListBean.getFname());
        String format = new DecimalFormat("#.##").format(Integer.valueOf(teachPlanDetailListBean.getFsize() / 1024));
        String dateFormat = DateUtil.INSTANCE.dateFormat("yyyy-MM-dd HH:mm:ss", teachPlanDetailListBean.getCreatedTime());
        holder.getTvInfo().setText(format + "KB " + dateFormat + "上传");
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: mx0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TeachPlanDetailAdapter.onBindViewHolder$lambda$0(TeachPlanDetailListBean.this, holder, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public MyViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.teach_plan_detail_list_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new MyViewHolder(inflate);
    }
}
