package com.zjwh.android_wh_physicalfitness.adapter;

import androidx.core.content.ContextCompat;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.reduction.CommitRecorderListItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0002H\u0014¨\u0006\u000e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/ReductionCommitRecordListAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/reduction/CommitRecorderListItem;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "data", "", "(Ljava/util/List;)V", "btnStatusStyleSet", "", "holder", "str", "", "convert", "item", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReductionCommitRecordListAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReductionCommitRecordListAdapter.kt\ncom/zjwh/android_wh_physicalfitness/adapter/ReductionCommitRecordListAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,54:1\n1#2:55\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ReductionCommitRecordListAdapter extends BaseQuickAdapter<CommitRecorderListItem, BaseViewHolder> {
    /* JADX WARN: Multi-variable type inference failed */
    public ReductionCommitRecordListAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    private final void btnStatusStyleSet(BaseViewHolder holder, String str) {
        holder.setText(R.id.tvStatus, str).setTextColor(R.id.tvStatus, ContextCompat.getColor(getContext(), Intrinsics.areEqual(str, "撤回") ? R.color.text_color_hint : R.color.white));
        switch (str.hashCode()) {
            case 691843:
                if (str.equals("同意")) {
                    holder.setBackgroundResource(R.id.tvStatus, R.drawable.shape_reduction_status_gree);
                    break;
                }
                break;
            case 816715:
                if (str.equals("拒绝")) {
                    holder.setBackgroundResource(R.id.tvStatus, R.drawable.shape_reduction_status_red);
                    break;
                }
                break;
            case 820922:
                if (str.equals("撤回")) {
                    holder.setBackgroundResource(R.id.tvStatus, R.drawable.shape_reduction_status_gray);
                    break;
                }
                break;
            case 23389270:
                if (str.equals("审核中")) {
                    holder.setBackgroundResource(R.id.tvStatus, R.drawable.shape_reduction_status_yellow);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ReductionCommitRecordListAdapter(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull CommitRecorderListItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        BaseViewHolder text = holder.setText(R.id.tvSemester, item.getSemesterName()).setText(R.id.tvCommitTime, "提交时间：" + item.createTimeFormat());
        btnStatusStyleSet(text, item.statusStr());
        text.setVisible(R.id.splitLine, holder.getAdapterPosition() != 0);
    }

    public ReductionCommitRecordListAdapter(@Nullable List<CommitRecorderListItem> list) {
        super(R.layout.item_reduction, list);
    }
}
