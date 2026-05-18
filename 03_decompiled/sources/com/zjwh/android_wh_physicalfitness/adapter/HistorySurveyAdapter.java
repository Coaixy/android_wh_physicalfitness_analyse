package com.zjwh.android_wh_physicalfitness.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.HistorySurveyEntity;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0014¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/HistorySurveyAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/HistorySurveyEntity;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "convert", "", "holder", "item", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class HistorySurveyAdapter extends BaseQuickAdapter<HistorySurveyEntity, BaseViewHolder> {
    /* JADX WARN: Multi-variable type inference failed */
    public HistorySurveyAdapter() {
        super(R.layout.item_history_survey, null, 2, 0 == true ? 1 : 0);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull HistorySurveyEntity item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        int i = R.id.tv_survey_title;
        String name = item.getName();
        if (name == null) {
            name = "";
        }
        holder.setText(i, name);
        int i2 = R.id.tv_reward_name;
        String rewardName = item.getRewardName();
        if (rewardName == null) {
            rewardName = "";
        }
        holder.setText(i2, "活动奖励：" + rewardName);
        try {
            holder.setText(R.id.tv_survey_date, new SimpleDateFormat("yyyy/MM/dd", Locale.getDefault()).format(new Date(item.getStartTime())));
        } catch (Exception unused) {
            holder.setText(R.id.tv_survey_date, "");
        }
    }
}
