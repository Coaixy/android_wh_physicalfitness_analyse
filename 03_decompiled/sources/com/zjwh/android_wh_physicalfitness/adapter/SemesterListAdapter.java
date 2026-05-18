package com.zjwh.android_wh_physicalfitness.adapter;

import android.view.View;
import com.chad.library.adapter.base.BaseDelegateMultiAdapter;
import com.chad.library.adapter.base.delegate.BaseMultiTypeDelegate;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.SemesterListAdapter;
import com.zjwh.android_wh_physicalfitness.entity.homepage.SemesterInfo;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0014¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/SemesterListAdapter;", "Lcom/chad/library/adapter/base/BaseDelegateMultiAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/SemesterInfo;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "convert", "", "holder", "item", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class SemesterListAdapter extends BaseDelegateMultiAdapter<SemesterInfo, BaseViewHolder> {
    /* JADX WARN: Multi-variable type inference failed */
    public SemesterListAdapter() {
        super(null, 1, 0 == true ? 1 : 0);
        BaseMultiTypeDelegate<SemesterInfo> addItemType;
        setMultiTypeDelegate(new BaseMultiTypeDelegate<SemesterInfo>() { // from class: com.zjwh.android_wh_physicalfitness.adapter.SemesterListAdapter.1
            @Override // com.chad.library.adapter.base.delegate.BaseMultiTypeDelegate
            public int getItemType(@NotNull List<? extends SemesterInfo> data, int position) {
                Intrinsics.checkNotNullParameter(data, "data");
                return data.get(position).getViewType();
            }
        });
        BaseMultiTypeDelegate<SemesterInfo> multiTypeDelegate = getMultiTypeDelegate();
        if (multiTypeDelegate == null || (addItemType = multiTypeDelegate.addItemType(1, R.layout.semester_title_layout)) == null) {
            return;
        }
        addItemType.addItemType(2, R.layout.semester_list_item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$0(SemesterListAdapter this$0, BaseViewHolder holder, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(holder, "$holder");
        Intrinsics.checkNotNull(view);
        this$0.setOnItemClick(view, holder.getAdapterPosition());
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull final BaseViewHolder holder, @NotNull SemesterInfo item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        int itemViewType = holder.getItemViewType();
        if (itemViewType == 1) {
            holder.setText(R.id.tv_title, item.getSname());
            return;
        }
        if (itemViewType != 2) {
            return;
        }
        boolean z = getItem(holder.getAdapterPosition() - 1).getViewType() == 2;
        holder.setText(R.id.tv_semester_name, item.getSname());
        if (item.getEndDate() > 0) {
            int i = R.id.tv_semester_time;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            DateUtil dateUtil = DateUtil.INSTANCE;
            String format = String.format("%s-%s", Arrays.copyOf(new Object[]{dateUtil.dateFormat(DateUtil.FORMAT_TYPE_YMD_2, item.getStartDate()), dateUtil.dateFormat(DateUtil.FORMAT_TYPE_YMD_2, item.getEndDate())}, 2));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            holder.setText(i, format);
        } else {
            holder.setText(R.id.tv_semester_time, "目前累计全部记录");
        }
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: ps0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SemesterListAdapter.convert$lambda$0(SemesterListAdapter.this, holder, view);
            }
        });
        holder.setVisible(R.id.current_line, z);
    }
}
