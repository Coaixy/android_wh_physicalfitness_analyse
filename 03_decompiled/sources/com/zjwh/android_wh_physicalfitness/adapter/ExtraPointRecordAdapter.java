package com.zjwh.android_wh_physicalfitness.adapter;

import androidx.core.content.ContextCompat;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.extraPoint.ExtraPointListModelEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0002J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0014¨\u0006\f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/ExtraPointRecordAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/extraPoint/ExtraPointListModelEntity;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "btnStatusStyleSet", "", "holder", "str", "", "convert", "item", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExtraPointRecordAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtraPointRecordAdapter.kt\ncom/zjwh/android_wh_physicalfitness/adapter/ExtraPointRecordAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,61:1\n1#2:62\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ExtraPointRecordAdapter extends BaseQuickAdapter<ExtraPointListModelEntity, BaseViewHolder> {
    /* JADX WARN: Multi-variable type inference failed */
    public ExtraPointRecordAdapter() {
        super(R.layout.item_extra_point_record, null, 2, 0 == true ? 1 : 0);
    }

    private final void btnStatusStyleSet(BaseViewHolder holder, String str) {
        holder.setText(R.id.tvStatus, str).setTextColor(R.id.tvStatus, ContextCompat.getColor(getContext(), Intrinsics.areEqual(str, "撤回") ? R.color.text_color_hint : R.color.white));
        int hashCode = str.hashCode();
        if (hashCode == 23389270) {
            if (str.equals("审核中")) {
                holder.setTextColorRes(R.id.tvStatus, R.color.gray_99);
            }
        } else if (hashCode == 23928765) {
            if (str.equals("已拒绝")) {
                holder.setTextColorRes(R.id.tvStatus, R.color.color_warning);
            }
        } else if (hashCode == 24292447 && str.equals("已通过")) {
            holder.setTextColorRes(R.id.tvStatus, R.color.color_primary);
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull ExtraPointListModelEntity item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        btnStatusStyleSet(holder.setText(R.id.tvSemester, item.getSname()).setText(R.id.tvCommitTime, "提交时间：" + item.createTimeFormat()), item.statusStr());
    }
}
