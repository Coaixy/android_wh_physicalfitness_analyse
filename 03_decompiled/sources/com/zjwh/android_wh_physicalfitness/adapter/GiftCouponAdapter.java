package com.zjwh.android_wh_physicalfitness.adapter;

import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.pay.UserExperienceCardEntity;
import com.zjwh.android_wh_physicalfitness.net.glide.GlideExtKt;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0014J\u0006\u0010\u000b\u001a\u00020\u0006J\u000e\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0006R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/GiftCouponAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/pay/UserExperienceCardEntity;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "selectedPosition", "", "convert", "", "holder", "item", "getSelectedPosition", "setSelectedPosition", "position", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class GiftCouponAdapter extends BaseQuickAdapter<UserExperienceCardEntity, BaseViewHolder> {
    private int selectedPosition;

    public GiftCouponAdapter() {
        super(R.layout.item_gift_coupon, null, 2, null);
        this.selectedPosition = -1;
    }

    public final int getSelectedPosition() {
        return this.selectedPosition;
    }

    public final void setSelectedPosition(int position) {
        if (this.selectedPosition == position) {
            this.selectedPosition = -1;
            notifyItemChanged(position);
        } else {
            this.selectedPosition = position;
            notifyItemChanged(position);
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull UserExperienceCardEntity item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        ((ImageView) holder.getView(R.id.item_vip_check)).setImageResource(((Number) AppExtendKt.go(TuplesKt.to(Integer.valueOf(R.drawable.ic_vip_check_circle), Integer.valueOf(R.drawable.ic_vip_check_circle_)), holder.getAdapterPosition() != this.selectedPosition)).intValue());
        holder.setText(R.id.item_vip_tip_tv, item.getCardName());
        int i = R.id.item_vip_user_date_tv;
        DateUtil dateUtil = DateUtil.INSTANCE;
        holder.setText(i, "有效期" + dateUtil.getYYMMSS_2().format(Long.valueOf(item.getStartTime())) + "-" + dateUtil.getYYMMSS_2().format(Long.valueOf(item.getEndTime())));
        GlideExtKt.loadEngine((ImageView) holder.getView(R.id.item_vip_icon), item.getLogo()).errorRes(R.drawable.icon_user_vip).load();
        int status = item.getStatus();
        if (status == 0) {
            holder.itemView.setAlpha(((Number) AppExtendKt.go(TuplesKt.to(Float.valueOf(1.0f), Float.valueOf(0.6f)), holder.getAdapterPosition() == this.selectedPosition)).floatValue());
            holder.itemView.setBackgroundResource(((Number) AppExtendKt.go(TuplesKt.to(Integer.valueOf(R.drawable.ic_item_coupon_bg), Integer.valueOf(R.drawable.ic_item_coupon_bg_)), holder.getAdapterPosition() != this.selectedPosition)).intValue());
        } else {
            if (status != 1) {
                return;
            }
            holder.itemView.setAlpha(1.0f);
            holder.itemView.setBackgroundResource(R.drawable.ic_item_coupon_no_bg);
        }
    }
}
