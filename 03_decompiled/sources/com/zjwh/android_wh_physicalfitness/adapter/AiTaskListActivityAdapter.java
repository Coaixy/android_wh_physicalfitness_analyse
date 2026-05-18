package com.zjwh.android_wh_physicalfitness.adapter;

import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.ai.AiTaskItem;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0014J\u001c\u0010\u000b\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/AiTaskListActivityAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiTaskItem;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "data", "", "(Ljava/util/List;)V", "convert", "", "holder", "item", "surplusDay", "isShowDay", "", "content", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class AiTaskListActivityAdapter extends BaseQuickAdapter<AiTaskItem, BaseViewHolder> {
    /* JADX WARN: Multi-variable type inference failed */
    public AiTaskListActivityAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final BaseViewHolder surplusDay(BaseViewHolder baseViewHolder, boolean z, String str) {
        if (z) {
            AppExtendKt.setTextSpan((TextView) baseViewHolder.getView(R.id.tvStatus), "剩余 " + str + " 天", AppExtendKt.go(TuplesKt.to(3, Integer.valueOf(str.length() + 3)), AppExtendKt.toRelativeSizeSpan(1.6666666f)), AppExtendKt.go(TuplesKt.to(3, Integer.valueOf(str.length() + 3)), AppExtendKt.toForegroundColorSpan("#FE7154")));
        } else {
            ((TextView) baseViewHolder.getView(R.id.tvStatus)).setText(str);
        }
        return baseViewHolder;
    }

    public /* synthetic */ AiTaskListActivityAdapter(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull AiTaskItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        BaseViewHolder text = holder.setText(R.id.aiTask, item.getName()).setText(R.id.time, AppExtendKt.dateFormat(item.getTaskStartTime()) + "-" + AppExtendKt.dateFormat(item.getTaskEndTime())).setText(R.id.tvDay, item.getSuccessDate() + "/" + item.getAllDate());
        int i = R.id.icon;
        Integer mid = item.getMid();
        BaseViewHolder backgroundResource = text.setBackgroundResource(i, (mid != null ? mid.intValue() : 0) > 0 ? R.drawable.ic_ai_list_teacher : R.drawable.ic_ai_list_school);
        AppExtendKt.progress(backgroundResource.getView(R.id.progressParent), holder.getView(R.id.progress), item.getSuccessDate() / item.getAllDate());
        surplusDay(backgroundResource, item.isShowDay(), (String) AppExtendKt.go(TuplesKt.to(String.valueOf(item.getLeftDate()), item.completeStatus()), item.isShowDay()));
    }

    public AiTaskListActivityAdapter(@Nullable List<AiTaskItem> list) {
        super(R.layout.item_ai_task, list);
    }
}
