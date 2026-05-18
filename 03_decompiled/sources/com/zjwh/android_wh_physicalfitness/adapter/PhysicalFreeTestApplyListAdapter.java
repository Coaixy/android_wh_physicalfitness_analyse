package com.zjwh.android_wh_physicalfitness.adapter;

import android.content.Context;
import androidx.core.content.ContextCompat;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.reduction.PhysicalFreeTestApplyListModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0002H\u0014¨\u0006\u000e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/PhysicalFreeTestApplyListAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/reduction/PhysicalFreeTestApplyListModel;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "data", "", "(Ljava/util/List;)V", "btnStatusStyleSet", "", "holder", "str", "", "convert", "item", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhysicalFreeTestApplyListAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhysicalFreeTestApplyListAdapter.kt\ncom/zjwh/android_wh_physicalfitness/adapter/PhysicalFreeTestApplyListAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,66:1\n1#2:67\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class PhysicalFreeTestApplyListAdapter extends BaseQuickAdapter<PhysicalFreeTestApplyListModel, BaseViewHolder> {
    /* JADX WARN: Multi-variable type inference failed */
    public PhysicalFreeTestApplyListAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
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
        int i;
        BaseViewHolder text = holder.setText(R.id.tvStatus, str);
        int i2 = R.id.tvStatus;
        Context context = getContext();
        switch (str.hashCode()) {
            case 23389270:
                if (str.equals("审核中")) {
                    i = R.color.color_module_1;
                    break;
                }
                i = R.color.color_primary;
                break;
            case 23928765:
                if (str.equals("已拒绝")) {
                    i = R.color.color_warning;
                    break;
                }
                i = R.color.color_primary;
                break;
            case 23932972:
                if (str.equals("已撤回")) {
                    i = R.color.color_text_gray;
                    break;
                }
                i = R.color.color_primary;
                break;
            case 24292447:
                if (str.equals("已通过")) {
                    i = R.color.color_primary;
                    break;
                }
                i = R.color.color_primary;
                break;
            default:
                i = R.color.color_primary;
                break;
        }
        text.setTextColor(i2, ContextCompat.getColor(context, i));
        switch (str.hashCode()) {
            case 23389270:
                if (str.equals("审核中")) {
                    holder.setBackgroundResource(R.id.tvStatus, R.drawable.shape_color_module_1_alpha_small);
                    break;
                }
                break;
            case 23928765:
                if (str.equals("已拒绝")) {
                    holder.setBackgroundResource(R.id.tvStatus, R.drawable.shape_color_warning_weak_small);
                    break;
                }
                break;
            case 23932972:
                if (str.equals("已撤回")) {
                    holder.setBackgroundResource(R.id.tvStatus, R.drawable.shape_color_gray_back_small);
                    break;
                }
                break;
            case 24292447:
                if (str.equals("已通过")) {
                    holder.setBackgroundResource(R.id.tvStatus, R.drawable.shape_color_primary_alpha_small);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ PhysicalFreeTestApplyListAdapter(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull PhysicalFreeTestApplyListModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        btnStatusStyleSet(holder.setText(R.id.tvSemester, item.getPhysicalName()).setText(R.id.tvCommitTime, "提交时间：" + item.createTimeFormat()), item.statusStr());
    }

    public PhysicalFreeTestApplyListAdapter(@Nullable List<PhysicalFreeTestApplyListModel> list) {
        super(R.layout.item_reduction_tice, list);
    }
}
