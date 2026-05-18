package com.zjwh.android_wh_physicalfitness.adapter;

import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.pay.UserExperienceCardEntity;
import com.zjwh.android_wh_physicalfitness.net.glide.GlideExtKt;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/CouponAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/pay/UserExperienceCardEntity;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "type", "", "(I)V", "getType", "()I", "convert", "", "holder", "item", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class CouponAdapter extends BaseQuickAdapter<UserExperienceCardEntity, BaseViewHolder> {
    private final int type;

    public CouponAdapter(int i) {
        super(R.layout.item_coupon, null, 2, null);
        this.type = i;
    }

    public final int getType() {
        return this.type;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull UserExperienceCardEntity item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.setText(R.id.item_vip_tip_tv, item.getCardName());
        if (this.type != 1) {
            holder.setText(R.id.item_quantity, "总数量：" + item.getQuantity());
            holder.setText(R.id.item_usedQuantity, "已用：" + item.getUsedQuantity());
        }
        int i = R.id.item_vip_user_date_tv;
        DateUtil dateUtil = DateUtil.INSTANCE;
        holder.setText(i, "有效期" + dateUtil.getYYMMSS_2().format(Long.valueOf(item.getStartTime())) + "-" + dateUtil.getYYMMSS_2().format(Long.valueOf(item.getEndTime())));
        int status = item.getStatus();
        if (status == 1) {
            holder.itemView.setBackgroundResource(R.drawable.ic_item_coupon_bg);
            holder.setImageResource(R.id.item_vip_state, R.drawable.ic_item_coupon_state_1);
        } else if (status == 2) {
            holder.itemView.setBackgroundResource(R.drawable.ic_item_coupon_no_bg);
            holder.setImageResource(R.id.item_vip_state, R.drawable.ic_item_coupon_state_2);
        } else if (status == 3) {
            holder.itemView.setBackgroundResource(R.drawable.ic_item_coupon_no_bg);
            holder.setImageResource(R.id.item_vip_state, R.drawable.ic_item_coupon_state_3);
        }
        GlideExtKt.loadEngine((ImageView) holder.getView(R.id.item_vip_icon), item.getLogo()).errorRes(R.drawable.icon_user_vip).load();
    }
}
