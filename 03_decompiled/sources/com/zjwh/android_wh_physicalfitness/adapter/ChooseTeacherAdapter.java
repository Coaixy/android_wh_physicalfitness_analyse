package com.zjwh.android_wh_physicalfitness.adapter;

import android.text.TextUtils;
import android.widget.RelativeLayout;
import androidx.core.content.ContextCompat;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.TeacherResModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.xutils.common.util.DensityUtil;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0014R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/ChooseTeacherAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/TeacherResModel;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "items", "", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "convert", "", "holder", "item", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ChooseTeacherAdapter extends BaseQuickAdapter<TeacherResModel, BaseViewHolder> {

    @NotNull
    private final List<TeacherResModel> items;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChooseTeacherAdapter(@NotNull List<TeacherResModel> items) {
        super(R.layout.item_teacher, items);
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
    }

    @NotNull
    public final List<TeacherResModel> getItems() {
        return this.items;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull TeacherResModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getMid() < 0) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, DensityUtil.dip2px(60.0f));
            layoutParams.topMargin = DensityUtil.dip2px(8.0f);
            layoutParams.bottomMargin = DensityUtil.dip2px(8.0f);
            holder.itemView.setLayoutParams(layoutParams);
        } else {
            holder.itemView.setLayoutParams(new RelativeLayout.LayoutParams(-1, DensityUtil.dip2px(60.0f)));
        }
        holder.setTextColor(R.id.tv_teachername, ContextCompat.getColor(getContext(), item.getMid() < 0 ? R.color.text_color_hint : R.color.text_color_major));
        holder.setVisible(R.id.tv_teachernumber, !TextUtils.isEmpty(item.getCampusId()));
        holder.setText(R.id.tv_teachername, item.getTeacherName());
        if (TextUtils.isEmpty(item.getCampusId())) {
            holder.setText(R.id.tv_teachernumber, "");
        } else {
            holder.setText(R.id.tv_teachernumber, "教职工号 " + item.getCampusId());
        }
        holder.setVisible(R.id.iv_choose, item.getMyTeacher());
        holder.setVisible(R.id.line, holder.getPosition() != this.items.size() - 1);
    }
}
