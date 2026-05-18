package com.zjwh.android_wh_physicalfitness.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.ClassResModel;
import com.zjwh.android_wh_physicalfitness.entity.eventbus.CourseBottomTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0002H\u0014R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/ChooseCourseAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/ClassResModel;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "items", "", "times", "Lcom/zjwh/android_wh_physicalfitness/entity/eventbus/CourseBottomTime;", "(Ljava/util/List;Lcom/zjwh/android_wh_physicalfitness/entity/eventbus/CourseBottomTime;)V", "getItems", "()Ljava/util/List;", "getTimes", "()Lcom/zjwh/android_wh_physicalfitness/entity/eventbus/CourseBottomTime;", "convert", "", "holder", "item", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ChooseCourseAdapter extends BaseQuickAdapter<ClassResModel, BaseViewHolder> {

    @NotNull
    private final List<ClassResModel> items;

    @Nullable
    private final CourseBottomTime times;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChooseCourseAdapter(@NotNull List<ClassResModel> items, @Nullable CourseBottomTime courseBottomTime) {
        super(R.layout.item_course, items);
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
        this.times = courseBottomTime;
    }

    @NotNull
    public final List<ClassResModel> getItems() {
        return this.items;
    }

    @Nullable
    public final CourseBottomTime getTimes() {
        return this.times;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull ClassResModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.isMax()) {
            holder.setText(R.id.tvCourse, item.getClassName() + "(" + item.getStudentCount() + ")");
        } else {
            holder.setText(R.id.tvCourse, item.getClassName() + "(" + item.getStudentCount() + "/" + item.getMaxStudent() + ")");
        }
        if (this.times == null) {
            if (item.getStudentCount() == item.getMaxStudent()) {
                holder.setText(R.id.tvChoose, "已选满");
                holder.itemView.setClickable(false);
                holder.setBackgroundResource(R.id.tvChoose, R.drawable.shape_item_course_bg_gray);
            } else {
                holder.setText(R.id.tvChoose, "选择");
                holder.setBackgroundResource(R.id.tvChoose, R.drawable.shape_item_course_bg_blue);
            }
        } else if (item.getStudentCount() < item.getMaxStudent()) {
            Long systemTime = this.times.getSystemTime();
            Intrinsics.checkNotNull(systemTime);
            long longValue = systemTime.longValue();
            Long startTime = this.times.getStartTime();
            Intrinsics.checkNotNull(startTime);
            if (longValue <= startTime.longValue()) {
                holder.setText(R.id.tvChoose, "未开始");
                holder.itemView.setClickable(false);
                holder.setBackgroundResource(R.id.tvChoose, R.drawable.shape_item_course_bg_gray);
            } else {
                Long systemTime2 = this.times.getSystemTime();
                Intrinsics.checkNotNull(systemTime2);
                long longValue2 = systemTime2.longValue();
                Long endTime = this.times.getEndTime();
                Intrinsics.checkNotNull(endTime);
                if (longValue2 >= endTime.longValue()) {
                    holder.setText(R.id.tvChoose, "已结束");
                    holder.itemView.setClickable(false);
                    holder.setBackgroundResource(R.id.tvChoose, R.drawable.shape_item_course_bg_gray);
                } else {
                    holder.setText(R.id.tvChoose, "选择");
                    holder.setBackgroundResource(R.id.tvChoose, R.drawable.shape_item_course_bg_blue);
                }
            }
        } else if (item.getMaxStudent() == -1) {
            Long systemTime3 = this.times.getSystemTime();
            Intrinsics.checkNotNull(systemTime3);
            long longValue3 = systemTime3.longValue();
            Long endTime2 = this.times.getEndTime();
            Intrinsics.checkNotNull(endTime2);
            if (longValue3 >= endTime2.longValue()) {
                holder.setText(R.id.tvChoose, "已结束");
                holder.itemView.setClickable(false);
                holder.setBackgroundResource(R.id.tvChoose, R.drawable.shape_item_course_bg_gray);
            } else {
                Long systemTime4 = this.times.getSystemTime();
                Intrinsics.checkNotNull(systemTime4);
                long longValue4 = systemTime4.longValue();
                Long startTime2 = this.times.getStartTime();
                Intrinsics.checkNotNull(startTime2);
                if (longValue4 <= startTime2.longValue()) {
                    holder.setText(R.id.tvChoose, "未开始");
                    holder.itemView.setClickable(false);
                    holder.setBackgroundResource(R.id.tvChoose, R.drawable.shape_item_course_bg_gray);
                } else {
                    holder.setText(R.id.tvChoose, "选择");
                    holder.setBackgroundResource(R.id.tvChoose, R.drawable.shape_item_course_bg_blue);
                }
            }
        } else {
            Long systemTime5 = this.times.getSystemTime();
            Intrinsics.checkNotNull(systemTime5);
            long longValue5 = systemTime5.longValue();
            Long endTime3 = this.times.getEndTime();
            Intrinsics.checkNotNull(endTime3);
            if (longValue5 >= endTime3.longValue()) {
                holder.setText(R.id.tvChoose, "已结束");
                holder.itemView.setClickable(false);
                holder.setBackgroundResource(R.id.tvChoose, R.drawable.shape_item_course_bg_gray);
            } else {
                Long systemTime6 = this.times.getSystemTime();
                Intrinsics.checkNotNull(systemTime6);
                long longValue6 = systemTime6.longValue();
                Long startTime3 = this.times.getStartTime();
                Intrinsics.checkNotNull(startTime3);
                if (longValue6 <= startTime3.longValue()) {
                    holder.setText(R.id.tvChoose, "未开始");
                    holder.itemView.setClickable(false);
                    holder.setBackgroundResource(R.id.tvChoose, R.drawable.shape_item_course_bg_gray);
                } else {
                    holder.setText(R.id.tvChoose, "已选满");
                    holder.itemView.setClickable(false);
                    holder.setBackgroundResource(R.id.tvChoose, R.drawable.shape_item_course_bg_gray);
                }
            }
        }
        holder.setVisible(R.id.line, holder.getAbsoluteAdapterPosition() != this.items.size() - 1);
    }
}
