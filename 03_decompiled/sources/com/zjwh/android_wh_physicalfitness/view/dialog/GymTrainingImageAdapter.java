package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.ImageInfo;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import com.zjwh.android_wh_physicalfitness.view.DashLineView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0014¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/GymTrainingImageAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/ImageInfo;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "convert", "", "holder", "item", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class GymTrainingImageAdapter extends BaseQuickAdapter<ImageInfo, BaseViewHolder> {
    public GymTrainingImageAdapter() {
        super(R.layout.item_gym_training_image, null, 2, null);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull ImageInfo item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Glide.with(getContext()).load(item.getUrl()).into((ImageView) holder.getView(R.id.ivPreview));
        holder.setText(R.id.tvGymName, item.getVenueName());
        holder.setText(R.id.tvPointNumber, item.getPointName());
        holder.setText(R.id.tvTimestamp, DateUtil.INSTANCE.getYYYYMMDDHHMMSS_FORMAT3().format(Long.valueOf(item.getDateTime())));
        DashLineView dashLineView = (DashLineView) holder.getView(R.id.viewTopDashLine);
        DashLineView dashLineView2 = (DashLineView) holder.getView(R.id.viewBottomDashLine);
        int adapterPosition = holder.getAdapterPosition();
        if (adapterPosition == 0) {
            dashLineView.setVisibility(4);
            dashLineView2.setVisibility(0);
        } else if (adapterPosition == getData().size() - 1) {
            dashLineView.setVisibility(0);
            dashLineView2.setVisibility(4);
        } else {
            dashLineView.setVisibility(0);
            dashLineView2.setVisibility(0);
        }
    }
}
