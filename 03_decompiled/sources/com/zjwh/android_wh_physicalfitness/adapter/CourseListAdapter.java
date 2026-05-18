package com.zjwh.android_wh_physicalfitness.adapter;

import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.course.CourseEntity;
import com.zjwh.android_wh_physicalfitness.net.glide.GlideExtKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0014¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/CourseListAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/course/CourseEntity;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "convert", "", "holder", "item", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class CourseListAdapter extends BaseQuickAdapter<CourseEntity, BaseViewHolder> {
    /* JADX WARN: Multi-variable type inference failed */
    public CourseListAdapter() {
        super(R.layout.item_course_content, null, 2, 0 == true ? 1 : 0);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull CourseEntity item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        GlideExtKt.loadEngine((ImageView) holder.getView(R.id.iv_course_background), item.getCoverUrl()).load();
        int i = R.id.tv_course_title;
        String name = item.getName();
        if (name == null) {
            name = "";
        }
        holder.setText(i, name);
        int i2 = R.id.iv_vip_icon;
        Integer courseType = item.getCourseType();
        holder.setGone(i2, courseType == null || courseType.intValue() != 2);
        int i3 = R.id.tv_course_type;
        Integer courseType2 = item.getCourseType();
        holder.setGone(i3, courseType2 == null || courseType2.intValue() != 1);
    }
}
