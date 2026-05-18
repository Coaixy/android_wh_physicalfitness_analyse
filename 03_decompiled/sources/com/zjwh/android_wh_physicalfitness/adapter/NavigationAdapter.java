package com.zjwh.android_wh_physicalfitness.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.mine.IconBean;
import com.zjwh.android_wh_physicalfitness.net.glide.GlideExtKt;
import com.zjwh.android_wh_physicalfitness.net.glide.ImageLoader;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0002H\u0014J\u0018\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH\u0002J\u000e\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\tJ\u000e\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/NavigationAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/IconBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "isGuest", "", "(Z)V", "isTop", "selectedPosition", "", "convert", "", "holder", "item", "defaultItem", "isCheck", "setSelectedPosition", "position", "setTop", "boolean", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class NavigationAdapter extends BaseQuickAdapter<IconBean, BaseViewHolder> {
    private final boolean isGuest;
    private boolean isTop;
    private int selectedPosition;

    public NavigationAdapter() {
        this(false, 1, null);
    }

    private final int defaultItem(boolean isCheck, int selectedPosition) {
        return selectedPosition != 10001 ? selectedPosition != 10002 ? selectedPosition != 10004 ? ((Number) AppExtendKt.go(TuplesKt.to(Integer.valueOf(R.drawable.ic_main_bottom_run_pressed_text), Integer.valueOf(R.drawable.ic_main_bottom_run_text)), !isCheck)).intValue() : ((Number) AppExtendKt.go(TuplesKt.to(Integer.valueOf(R.drawable.ic_main_bottom_mine_pressed_text), Integer.valueOf(R.drawable.ic_main_bottom_mine_text)), !isCheck)).intValue() : ((Number) AppExtendKt.go(TuplesKt.to(Integer.valueOf(R.drawable.ic_main_bottom_home_pressed_text), Integer.valueOf(R.drawable.ic_main_bottom_home_text)), !isCheck)).intValue() : ((Number) AppExtendKt.go(TuplesKt.to(Integer.valueOf(R.drawable.ic_main_bottom_run_pressed_text), Integer.valueOf(R.drawable.ic_main_bottom_run_text)), !isCheck)).intValue();
    }

    public final void setSelectedPosition(int position) {
        this.selectedPosition = position;
        notifyDataSetChanged();
    }

    public final void setTop(boolean r1) {
        this.isTop = r1;
    }

    public /* synthetic */ NavigationAdapter(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull IconBean item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        if (this.isGuest) {
            ((ImageView) holder.getView(R.id.iv_home_navigation_icon)).setImageResource(defaultItem(holder.getAdapterPosition() == this.selectedPosition, item.getModuleId()));
        } else {
            ImageLoader<?> errorRes = GlideExtKt.loadEngine((ImageView) holder.getView(R.id.iv_home_navigation_icon), AppExtendKt.go(TuplesKt.to(item.getIconSelected(), item.getIconNormal()), holder.getAdapterPosition() == this.selectedPosition)).placeholderRes(defaultItem(holder.getAdapterPosition() == this.selectedPosition, item.getModuleId())).errorRes(defaultItem(holder.getAdapterPosition() == this.selectedPosition, item.getModuleId()));
            DiskCacheStrategy ALL = DiskCacheStrategy.ALL;
            Intrinsics.checkNotNullExpressionValue(ALL, "ALL");
            errorRes.diskCacheStrategy(ALL).load();
        }
        ((TextView) holder.getView(R.id.tv_home_navigation_title)).setText(item.getText());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NavigationAdapter(boolean z) {
        super(R.layout.home_navigation_item, null, 2, 0 == true ? 1 : 0);
        this.isGuest = z;
        this.selectedPosition = 1;
    }
}
