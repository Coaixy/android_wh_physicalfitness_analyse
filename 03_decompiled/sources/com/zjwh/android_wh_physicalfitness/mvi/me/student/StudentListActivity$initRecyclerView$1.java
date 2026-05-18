package com.zjwh.android_wh_physicalfitness.mvi.me.student;

import androidx.core.content.ContextCompat;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.StudentResModel;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0014J(\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002J \u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002¨\u0006\u000e"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/me/student/StudentListActivity$initRecyclerView$1", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/StudentResModel;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "convert", "", "holder", "item", "setCount", "currentCount", "", "totalCount", "tvResId", "setMeter", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class StudentListActivity$initRecyclerView$1 extends BaseQuickAdapter<StudentResModel, BaseViewHolder> {
    final /* synthetic */ StudentListActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StudentListActivity$initRecyclerView$1(StudentListActivity studentListActivity, int i, List<StudentResModel> list) {
        super(i, list);
        this.this$0 = studentListActivity;
    }

    private final void setCount(BaseViewHolder holder, int currentCount, int totalCount, int tvResId) {
        if (totalCount > -1) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format(Locale.CHINA, "%d/%d次", Arrays.copyOf(new Object[]{Integer.valueOf(currentCount), Integer.valueOf(totalCount)}, 2));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            holder.setText(tvResId, format);
        } else {
            holder.setText(tvResId, "--次");
        }
        holder.setTextColor(tvResId, ContextCompat.getColor(holder.itemView.getContext(), (totalCount > currentCount || totalCount == -1) ? R.color.text_color_black : R.color.color_primary));
    }

    private final void setMeter(BaseViewHolder holder, int currentCount, int totalCount) {
        if (totalCount > -1) {
            int i = R.id.tvRunData;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format("%s/%s公里", Arrays.copyOf(new Object[]{Utils.convertDouble3(currentCount / 1000.0d), Utils.convertDouble3(totalCount / 1000.0d)}, 2));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            holder.setText(i, format);
        } else {
            holder.setText(R.id.tvRunData, "--公里");
        }
        holder.setTextColor(R.id.tvRunData, ContextCompat.getColor(holder.itemView.getContext(), (totalCount > currentCount || totalCount == -1) ? R.color.text_color_black : R.color.color_primary));
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00aa, code lost:
    
        if (r8.getTotalExerciseCount() <= r8.getCurrentExerciseCount()) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00e7, code lost:
    
        if (r8.getTotalExerciseCount() <= r8.getCurrentExerciseCount()) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x010a, code lost:
    
        if (r8.getTotalExerciseCount() <= r8.getCurrentExerciseCount()) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x012d, code lost:
    
        if (r8.getTotalRunCount() <= r8.getCurrentRunCount()) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x014f, code lost:
    
        if (r8.getTotalRunCount() <= r8.getCurrentRunCount()) goto L27;
     */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void convert(@org.jetbrains.annotations.NotNull com.chad.library.adapter.base.viewholder.BaseViewHolder r7, @org.jetbrains.annotations.NotNull com.zjwh.android_wh_physicalfitness.entity.StudentResModel r8) {
        /*
            Method dump skipped, instructions count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.me.student.StudentListActivity$initRecyclerView$1.convert(com.chad.library.adapter.base.viewholder.BaseViewHolder, com.zjwh.android_wh_physicalfitness.entity.StudentResModel):void");
    }
}
