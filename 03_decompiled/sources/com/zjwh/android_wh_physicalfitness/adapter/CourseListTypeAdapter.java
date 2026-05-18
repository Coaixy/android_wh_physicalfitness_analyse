package com.zjwh.android_wh_physicalfitness.adapter;

import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.CourseListTypeAdapter;
import com.zjwh.android_wh_physicalfitness.entity.course.SportCourseTypeClientModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0014J\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0006R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/CourseListTypeAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/course/SportCourseTypeClientModel;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "selectedPosition", "", "convert", "", "holder", "item", "setSelectedPosition", "position", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class CourseListTypeAdapter extends BaseQuickAdapter<SportCourseTypeClientModel, BaseViewHolder> {
    private int selectedPosition;

    /* JADX WARN: Multi-variable type inference failed */
    public CourseListTypeAdapter() {
        super(R.layout.item_course_menu, null, 2, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$0(CourseListTypeAdapter this$0, BaseViewHolder holder, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(holder, "$holder");
        Intrinsics.checkNotNull(view);
        this$0.setOnItemClick(view, holder.getBindingAdapterPosition());
    }

    public final void setSelectedPosition(int position) {
        this.selectedPosition = position;
        notifyDataSetChanged();
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull final BaseViewHolder holder, @NotNull SportCourseTypeClientModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        int i = R.id.title;
        String name = item.getName();
        if (name == null) {
            name = "";
        }
        holder.setText(i, name);
        holder.setBackgroundResource(R.id.title, holder.getAdapterPosition() == this.selectedPosition ? R.color.color_activity_bg : R.color.color_card_1);
        holder.setTextColorRes(R.id.title, holder.getAdapterPosition() == this.selectedPosition ? R.color.color_primary : R.color.color_text_bright);
        ((TextView) holder.getView(R.id.title)).setOnClickListener(new View.OnClickListener() { // from class: w8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CourseListTypeAdapter.convert$lambda$0(CourseListTypeAdapter.this, holder, view);
            }
        });
    }
}
