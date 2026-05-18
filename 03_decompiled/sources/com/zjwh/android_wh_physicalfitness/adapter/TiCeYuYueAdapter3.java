package com.zjwh.android_wh_physicalfitness.adapter;

import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.TiCeYuYueAdapter3;
import com.zjwh.android_wh_physicalfitness.entity.tice.TiCeItem3;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import com.zjwh.android_wh_physicalfitness.utils.LayoutKt;
import com.zjwh.android_wh_physicalfitness.utils.ViewExtKt;
import com.zjwh.android_wh_physicalfitness.view.recycler.expendable.ChildViewHolder;
import com.zjwh.android_wh_physicalfitness.view.recycler.expendable.ExpandableGroup;
import com.zjwh.android_wh_physicalfitness.view.recycler.expendable.ExpandableRecyclerViewAdapter;
import com.zjwh.android_wh_physicalfitness.view.recycler.expendable.GroupViewHolder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xutils.common.util.DensityUtil;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u0016\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0003&'(B\u0019\u0012\u0012\u0010\u0004\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\b\u0010\f\u001a\u00020\u0011H\u0002J0\u0010\u0012\u001a\u00020\u000f2\n\u0010\u0013\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u000b2\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0016\u001a\u00020\u000bH\u0016J(\u0010\u0017\u001a\u00020\u000f2\n\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u000b2\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0016J\u001c\u0010\u0018\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000bH\u0016J\u001c\u0010\u001c\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000bH\u0016J\u0018\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000bH\u0016J\u0018\u0010 \u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000bH\u0016J\u0010\u0010!\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010#J\u000e\u0010$\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\tR\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\r¨\u0006)"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/TiCeYuYueAdapter3;", "Lcom/zjwh/android_wh_physicalfitness/view/recycler/expendable/ExpandableRecyclerViewAdapter;", "Lcom/zjwh/android_wh_physicalfitness/adapter/TiCeYuYueAdapter3$ParentViewHolder;", "Lcom/zjwh/android_wh_physicalfitness/adapter/TiCeYuYueAdapter3$MyChildViewHolder;", "groups", "", "Lcom/zjwh/android_wh_physicalfitness/view/recycler/expendable/ExpandableGroup;", "(Ljava/util/List;)V", br.f.L, "Lcom/zjwh/android_wh_physicalfitness/adapter/TiCeYuYueAdapter3$Callback;", "grayColor", "", "hasFinish", "Ljava/lang/Integer;", "clear", "", "expandFirst", "", "onBindChildViewHolder", "holder", "flatPosition", "group", "childIndex", "onBindGroupViewHolder", "onCreateChildViewHolder", "parent", "Landroid/view/ViewGroup;", br.f.F, "onCreateGroupViewHolder", "onGroupCollapsed", "positionStart", "itemCount", "onGroupExpanded", "setIcon", "title", "", "setOnChildClick", NotificationCompat.CATEGORY_CALL, "Callback", "MyChildViewHolder", "ParentViewHolder", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class TiCeYuYueAdapter3 extends ExpandableRecyclerViewAdapter<ParentViewHolder, MyChildViewHolder> {

    @Nullable
    private Callback callback;
    private final int grayColor;

    @Nullable
    private Integer hasFinish;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H&¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/TiCeYuYueAdapter3$Callback;", "", "onBookingClick", "", "selectedId", "", "onCancelClick", "recordId", "cancelTimes", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface Callback {
        void onBookingClick(int selectedId);

        void onCancelClick(int recordId, int cancelTimes);
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0013\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\u0015\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\u0017\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\u0019\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/TiCeYuYueAdapter3$MyChildViewHolder;", "Lcom/zjwh/android_wh_physicalfitness/view/recycler/expendable/ChildViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/zjwh/android_wh_physicalfitness/adapter/TiCeYuYueAdapter3;Landroid/view/View;)V", "mIV", "Landroid/widget/ImageView;", "getMIV", "()Landroid/widget/ImageView;", "mIvEndIcon", "Landroidx/appcompat/widget/AppCompatImageView;", "getMIvEndIcon", "()Landroidx/appcompat/widget/AppCompatImageView;", "mTvEndTitle", "Landroid/widget/TextView;", "getMTvEndTitle", "()Landroid/widget/TextView;", "mTvGrade", "getMTvGrade", "mTvName", "getMTvName", "mTvSex", "getMTvSex", "mTvTime", "getMTvTime", "mtvCancel", "getMtvCancel", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MyChildViewHolder extends ChildViewHolder {

        @NotNull
        private final ImageView mIV;

        @NotNull
        private final AppCompatImageView mIvEndIcon;

        @NotNull
        private final TextView mTvEndTitle;

        @NotNull
        private final TextView mTvGrade;

        @NotNull
        private final TextView mTvName;

        @NotNull
        private final TextView mTvSex;

        @NotNull
        private final TextView mTvTime;

        @NotNull
        private final TextView mtvCancel;
        final /* synthetic */ TiCeYuYueAdapter3 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MyChildViewHolder(@NotNull TiCeYuYueAdapter3 tiCeYuYueAdapter3, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = tiCeYuYueAdapter3;
            View findViewById = itemView.findViewById(R.id.iv);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            this.mIV = (ImageView) findViewById;
            View findViewById2 = itemView.findViewById(R.id.tvTime);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
            this.mTvTime = (TextView) findViewById2;
            View findViewById3 = itemView.findViewById(R.id.tvName);
            Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
            this.mTvName = (TextView) findViewById3;
            View findViewById4 = itemView.findViewById(R.id.tvGrade);
            Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
            this.mTvGrade = (TextView) findViewById4;
            View findViewById5 = itemView.findViewById(R.id.tvGender);
            Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(...)");
            this.mTvSex = (TextView) findViewById5;
            View findViewById6 = itemView.findViewById(R.id.tvCancel);
            Intrinsics.checkNotNullExpressionValue(findViewById6, "findViewById(...)");
            this.mtvCancel = (TextView) findViewById6;
            View findViewById7 = itemView.findViewById(R.id.ivEndIcon);
            Intrinsics.checkNotNullExpressionValue(findViewById7, "findViewById(...)");
            this.mIvEndIcon = (AppCompatImageView) findViewById7;
            View findViewById8 = itemView.findViewById(R.id.tvEndTitle);
            Intrinsics.checkNotNullExpressionValue(findViewById8, "findViewById(...)");
            this.mTvEndTitle = (TextView) findViewById8;
        }

        @NotNull
        public final ImageView getMIV() {
            return this.mIV;
        }

        @NotNull
        public final AppCompatImageView getMIvEndIcon() {
            return this.mIvEndIcon;
        }

        @NotNull
        public final TextView getMTvEndTitle() {
            return this.mTvEndTitle;
        }

        @NotNull
        public final TextView getMTvGrade() {
            return this.mTvGrade;
        }

        @NotNull
        public final TextView getMTvName() {
            return this.mTvName;
        }

        @NotNull
        public final TextView getMTvSex() {
            return this.mTvSex;
        }

        @NotNull
        public final TextView getMTvTime() {
            return this.mTvTime;
        }

        @NotNull
        public final TextView getMtvCancel() {
            return this.mtvCancel;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/TiCeYuYueAdapter3$ParentViewHolder;", "Lcom/zjwh/android_wh_physicalfitness/view/recycler/expendable/GroupViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/zjwh/android_wh_physicalfitness/adapter/TiCeYuYueAdapter3;Landroid/view/View;)V", "mIvArrow", "Landroid/widget/ImageView;", "getMIvArrow", "()Landroid/widget/ImageView;", "mIvIcon", "getMIvIcon", "tvParentTitle", "Landroid/widget/TextView;", "getTvParentTitle", "()Landroid/widget/TextView;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class ParentViewHolder extends GroupViewHolder {

        @NotNull
        private final ImageView mIvArrow;

        @NotNull
        private final ImageView mIvIcon;
        final /* synthetic */ TiCeYuYueAdapter3 this$0;

        @NotNull
        private final TextView tvParentTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ParentViewHolder(@NotNull TiCeYuYueAdapter3 tiCeYuYueAdapter3, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = tiCeYuYueAdapter3;
            View findViewById = itemView.findViewById(R.id.ivTiCeTitle);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            this.mIvIcon = (ImageView) findViewById;
            View findViewById2 = itemView.findViewById(R.id.ivArrowUp);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
            this.mIvArrow = (ImageView) findViewById2;
            View findViewById3 = itemView.findViewById(R.id.tvTime);
            Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
            this.tvParentTitle = (TextView) findViewById3;
        }

        @NotNull
        public final ImageView getMIvArrow() {
            return this.mIvArrow;
        }

        @NotNull
        public final ImageView getMIvIcon() {
            return this.mIvIcon;
        }

        @NotNull
        public final TextView getTvParentTitle() {
            return this.tvParentTitle;
        }
    }

    public TiCeYuYueAdapter3(@Nullable List<? extends ExpandableGroup<?>> list) {
        super(list);
        this.grayColor = Color.parseColor("#A6A6A6");
    }

    private final boolean hasFinish() {
        Integer num = this.hasFinish;
        return num != null && num.intValue() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindChildViewHolder$lambda$0(TiCeYuYueAdapter3 this$0, TiCeItem3 bean, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(bean, "$bean");
        Callback callback = this$0.callback;
        if (callback != null) {
            callback.onCancelClick(bean.getId(), bean.getBookTimes());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindChildViewHolder$lambda$1(TiCeYuYueAdapter3 this$0, TiCeItem3 bean, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(bean, "$bean");
        Callback callback = this$0.callback;
        if (callback != null) {
            callback.onBookingClick(bean.getId());
        }
    }

    public final void clear() {
        getGroups().clear();
        notifyDataSetChanged();
    }

    public final void expandFirst() {
        toggleGroup(0);
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.recycler.expendable.ExpandableRecyclerViewAdapter
    public /* bridge */ /* synthetic */ void onBindChildViewHolder(MyChildViewHolder myChildViewHolder, int i, ExpandableGroup expandableGroup, int i2) {
        onBindChildViewHolder2(myChildViewHolder, i, (ExpandableGroup<?>) expandableGroup, i2);
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.recycler.expendable.ExpandableRecyclerViewAdapter
    public /* bridge */ /* synthetic */ void onBindGroupViewHolder(ParentViewHolder parentViewHolder, int i, ExpandableGroup expandableGroup) {
        onBindGroupViewHolder2(parentViewHolder, i, (ExpandableGroup<?>) expandableGroup);
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.recycler.expendable.ExpandableRecyclerViewAdapter, com.zjwh.android_wh_physicalfitness.view.recycler.expendable.ExpandCollapseListener
    public void onGroupCollapsed(int positionStart, int itemCount) {
        super.onGroupCollapsed(positionStart, itemCount);
        int i = positionStart - 1;
        int i2 = this.expandableList.getUnflattenedPosition(i).groupPos;
        List<? extends ExpandableGroup> groups = getGroups();
        ExpandableGroup expandableGroup = groups != null ? groups.get(i2) : null;
        if (expandableGroup != null) {
            expandableGroup.setExpand(false);
        }
        notifyItemChanged(i);
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.recycler.expendable.ExpandableRecyclerViewAdapter, com.zjwh.android_wh_physicalfitness.view.recycler.expendable.ExpandCollapseListener
    public void onGroupExpanded(int positionStart, int itemCount) {
        super.onGroupExpanded(positionStart, itemCount);
        int i = this.expandableList.getUnflattenedPosition(positionStart).groupPos;
        List<? extends ExpandableGroup> groups = getGroups();
        ExpandableGroup expandableGroup = groups != null ? groups.get(i) : null;
        if (expandableGroup != null) {
            expandableGroup.setExpand(true);
        }
        notifyItemChanged(positionStart - 1);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final int setIcon(@Nullable String title) {
        if (title != null) {
            switch (title.hashCode()) {
                case -207316207:
                    if (title.equals("坐位体前屈")) {
                        return R.drawable.small_tiqianqu_icon;
                    }
                    break;
                case 2648985:
                    if (title.equals("50米跑")) {
                        return R.drawable.small_run_50_icon;
                    }
                    break;
                case 32572974:
                    if (title.equals("肺活量")) {
                        return R.drawable.small_feihuoliang_icon;
                    }
                    break;
                case 54217206:
                    if (title.equals("800米跑")) {
                        return R.drawable.small_run_800_icon;
                    }
                    break;
                case 745344887:
                    if (title.equals("引体向上")) {
                        return R.drawable.small_yintixiangshang_icon;
                    }
                    break;
                case 960178872:
                    if (title.equals("立定跳远")) {
                        return R.drawable.small_jump_icon;
                    }
                    break;
                case 1126817575:
                    if (title.equals("身高体重")) {
                        return R.drawable.small_height_weight_icon;
                    }
                    break;
                case 1449657437:
                    if (title.equals("1000米跑")) {
                        return R.drawable.small_run_1000_icon;
                    }
                    break;
                case 1899075145:
                    if (title.equals("一分钟仰卧起坐")) {
                        return R.drawable.small_yangwoqizuo_icon;
                    }
                    break;
            }
        }
        return R.drawable.small_height_weight_icon;
    }

    public final void setOnChildClick(@NotNull Callback call) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.callback = call;
    }

    /* renamed from: onBindChildViewHolder, reason: avoid collision after fix types in other method */
    public void onBindChildViewHolder2(@NotNull MyChildViewHolder holder, int flatPosition, @NotNull ExpandableGroup<?> group, int childIndex) {
        String str;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(group, "group");
        Object obj = group.getItems().get(childIndex);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.zjwh.android_wh_physicalfitness.entity.tice.TiCeItem3");
        final TiCeItem3 tiCeItem3 = (TiCeItem3) obj;
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) layoutParams)).bottomMargin = (childIndex != 0 || group.getItemCount() <= 1) ? DensityUtil.dip2px(8.0f) : 0;
        holder.getMTvName().setText("教师姓名：" + tiCeItem3.getTeacherName());
        TextView mTvTime = holder.getMTvTime();
        DateUtil dateUtil = DateUtil.INSTANCE;
        mTvTime.setText(dateUtil.dateFormat(DateUtil.FORMAT_TYPE_HM, tiCeItem3.getStartTime()) + "-" + dateUtil.dateFormat(DateUtil.FORMAT_TYPE_HM, tiCeItem3.getEndTime()));
        TextView mTvGrade = holder.getMTvGrade();
        if (tiCeItem3.getGrade() == -1) {
            str = "测试年级：不限";
        } else {
            str = "测试年级：" + tiCeItem3.getGrade();
        }
        mTvGrade.setText(str);
        holder.getMTvSex().setText(tiCeItem3.getGender() == 0 ? "测试性别：女" : tiCeItem3.getGender() == 1 ? "测试性别：男" : "测试性别：不限");
        holder.getMTvEndTitle().setText(tiCeItem3.getTypeName());
        holder.getMtvCancel().setOnClickListener(new View.OnClickListener() { // from class: ey0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TiCeYuYueAdapter3.onBindChildViewHolder$lambda$0(TiCeYuYueAdapter3.this, tiCeItem3, view);
            }
        });
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: fy0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TiCeYuYueAdapter3.onBindChildViewHolder$lambda$1(TiCeYuYueAdapter3.this, tiCeItem3, view);
            }
        });
        if (tiCeItem3.getStatus() == 1 || tiCeItem3.getStatus() == 2) {
            ViewExtKt.visible(holder.getMtvCancel());
            holder.itemView.setClickable(false);
        }
        if (tiCeItem3.getStatus() == 6) {
            ViewExtKt.visible(holder.getMtvCancel());
            holder.getMtvCancel().setText("已结束");
            holder.getMtvCancel().setBackgroundResource(R.drawable.shape_ticeyuyue_child_cancel_0);
            holder.getMtvCancel().setClickable(false);
            holder.itemView.setClickable(false);
        }
        if (hasFinish()) {
            holder.getMTvTime().setTextColor(this.grayColor);
            holder.getMTvEndTitle().setTextColor(this.grayColor);
            holder.getMIV().setColorFilter(this.grayColor);
            holder.getMtvCancel().setBackgroundResource(R.drawable.shape_ticeyuyue_child_cancel_0);
            holder.getMtvCancel().setClickable(false);
            holder.getMIvEndIcon().setColorFilter(this.grayColor);
        }
        holder.getMIvEndIcon().setImageResource(setIcon(tiCeItem3.getTypeName()));
    }

    /* renamed from: onBindGroupViewHolder, reason: avoid collision after fix types in other method */
    public void onBindGroupViewHolder2(@NotNull ParentViewHolder holder, int flatPosition, @NotNull ExpandableGroup<?> group) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(group, "group");
        TextView tvParentTitle = holder.getTvParentTitle();
        DateUtil dateUtil = DateUtil.INSTANCE;
        String title = group.getTitle();
        Intrinsics.checkNotNullExpressionValue(title, "getTitle(...)");
        tvParentTitle.setText(dateUtil.dateFormat(DateUtil.FORMAT_TYPE_N_Y_R, Long.parseLong(title)));
        this.hasFinish = group.getHasFinish();
        if (hasFinish()) {
            holder.getTvParentTitle().setTextColor(this.grayColor);
            holder.getMIvIcon().setColorFilter(this.grayColor);
            holder.getMIvArrow().setColorFilter(this.grayColor);
        }
        holder.getMIvArrow().setImageResource(group.isExpand() ? R.drawable.vector_arrow_up : R.drawable.vector_arrow_down);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.zjwh.android_wh_physicalfitness.view.recycler.expendable.ExpandableRecyclerViewAdapter
    @NotNull
    public MyChildViewHolder onCreateChildViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MyChildViewHolder(this, LayoutKt.inflateParent$default(R.layout.item_ticeyuyue3_child, parent, false, 2, null));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.zjwh.android_wh_physicalfitness.view.recycler.expendable.ExpandableRecyclerViewAdapter
    @NotNull
    public ParentViewHolder onCreateGroupViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ParentViewHolder(this, LayoutKt.inflateParent$default(R.layout.item_ticeyuyue3_title, parent, false, 2, null));
    }
}
