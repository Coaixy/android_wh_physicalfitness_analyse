package com.zjwh.android_wh_physicalfitness.mvi.teachplan;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.mvi.teachplan.TeachPlanListActivity;
import com.zjwh.android_wh_physicalfitness.mvi.teachplan.TeachPlanListActivity$initView$1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0014¨\u0006\b"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/teachplan/TeachPlanListActivity$initView$1", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "convert", "", "holder", "item", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class TeachPlanListActivity$initView$1 extends BaseQuickAdapter<String, BaseViewHolder> {
    final /* synthetic */ TeachPlanListActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeachPlanListActivity$initView$1(TeachPlanListActivity teachPlanListActivity, int i, List<String> list) {
        super(i, list);
        this.this$0 = teachPlanListActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$0(TeachPlanListActivity this$0, BaseViewHolder holder, View view) {
        int i;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(holder, "$holder");
        i = this$0.mCid;
        TeachPlanDetailActivityKt.startTeachPlanDetailActivity(this$0, i, holder.getAdapterPosition() + 1);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull final BaseViewHolder holder, @NotNull String item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.setText(R.id.tvName, item);
        View view = holder.itemView;
        final TeachPlanListActivity teachPlanListActivity = this.this$0;
        view.setOnClickListener(new View.OnClickListener() { // from class: nx0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TeachPlanListActivity$initView$1.convert$lambda$0(TeachPlanListActivity.this, holder, view2);
            }
        });
    }
}
