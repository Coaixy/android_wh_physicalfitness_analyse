package com.zjwh.android_wh_physicalfitness.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.entity.tice.TrainRecordInfoListModel;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0014¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/DianaErrorReportAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/tice/TrainRecordInfoListModel;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "convert", "", "holder", "item", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class DianaErrorReportAdapter extends BaseQuickAdapter<TrainRecordInfoListModel, BaseViewHolder> {
    public DianaErrorReportAdapter() {
        super(R.layout.item_diana_error_report, null, 2, null);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull TrainRecordInfoListModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        UserInfo userInfo = UserManager.getInstance().getUserInfo();
        holder.setText(R.id.tvNameSex, userInfo.getName());
        holder.setText(R.id.tvGender, userInfo.getSex() == 1 ? "男" : "女");
        holder.setText(R.id.tvCampusId, userInfo.getCampusId());
        holder.setText(R.id.tvSportItem, "体测名称：" + item.getPhysicalName());
        holder.setText(R.id.tvUsed, "项目：" + item.getSportItemName());
        holder.setText(R.id.tvUploadTime, DateUtil.INSTANCE.getYYYYMMDDHHMMSS_FORMAT2().format(Long.valueOf(item.getUploadTime())));
        holder.setText(R.id.tvState, "异常");
    }
}
