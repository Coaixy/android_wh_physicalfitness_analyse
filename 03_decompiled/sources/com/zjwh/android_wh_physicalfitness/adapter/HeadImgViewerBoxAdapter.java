package com.zjwh.android_wh_physicalfitness.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.HeadImgViewerBoxAdapter;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.entity.mine.SelectedComponentsBean;
import com.zjwh.android_wh_physicalfitness.net.glide.GlideExtKt;
import com.zjwh.android_wh_physicalfitness.net.glide.ImageLoader;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0014J\u0006\u0010\u000f\u001a\u00020\bJ\u000e\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0006J\u000e\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\bJ\u0006\u0010\u0014\u001a\u00020\fR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/HeadImgViewerBoxAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/SelectedComponentsBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "mImgPath", "", "selectedPosition", "", "userinfo", "Lcom/zjwh/android_wh_physicalfitness/entity/database/UserInfo;", "convert", "", "holder", "item", "getSelectedPosition", "setImageHead", "path", "setSelectedPosition", "position", "setUserinfo", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHeadImgViewerBoxAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeadImgViewerBoxAdapter.kt\ncom/zjwh/android_wh_physicalfitness/adapter/HeadImgViewerBoxAdapter\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,82:1\n256#2,2:83\n256#2,2:86\n1#3:85\n*S KotlinDebug\n*F\n+ 1 HeadImgViewerBoxAdapter.kt\ncom/zjwh/android_wh_physicalfitness/adapter/HeadImgViewerBoxAdapter\n*L\n78#1:83,2\n79#1:86,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class HeadImgViewerBoxAdapter extends BaseQuickAdapter<SelectedComponentsBean, BaseViewHolder> {

    @Nullable
    private String mImgPath;
    private int selectedPosition;

    @Nullable
    private UserInfo userinfo;

    public HeadImgViewerBoxAdapter() {
        super(R.layout.head_image_item_box, null, 2, null);
        this.selectedPosition = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$4$lambda$1(HeadImgViewerBoxAdapter this$0, BaseViewHolder holder, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(holder, "$holder");
        Intrinsics.checkNotNull(view);
        this$0.setOnItemClick(view, holder.getAdapterPosition());
    }

    public final int getSelectedPosition() {
        return this.selectedPosition;
    }

    public final void setImageHead(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.mImgPath = path;
    }

    public final void setSelectedPosition(int position) {
        if (this.selectedPosition == position) {
            this.selectedPosition = -1;
            notifyDataSetChanged();
        } else {
            this.selectedPosition = position;
            notifyDataSetChanged();
        }
    }

    public final void setUserinfo() {
        this.userinfo = UserManager.getInstance().getUserInfo();
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull final BaseViewHolder holder, @NotNull SelectedComponentsBean item) {
        Unit unit;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.setIsRecyclable(false);
        holder.getView(R.id.item_box_bg).setBackgroundResource(((Number) AppExtendKt.go(TuplesKt.to(Integer.valueOf(R.drawable.res_shape_box_select_no), Integer.valueOf(R.drawable.res_shape_box_select)), holder.getAdapterPosition() != this.selectedPosition)).intValue());
        TextView textView = (TextView) holder.getView(R.id.tv_name);
        textView.setText(item.getName());
        textView.setTextColor(((Number) AppExtendKt.go(TuplesKt.to(Integer.valueOf(AppExtendKt.toResourceColor(R.color.color_text_secondary)), Integer.valueOf(AppExtendKt.toResourceColor(R.color.color_text_bright))), holder.getAdapterPosition() != this.selectedPosition)).intValue());
        Context context = getContext();
        String str = this.mImgPath;
        ImageView imageView = (ImageView) holder.getView(R.id.item_icon);
        UserInfo userInfo = this.userinfo;
        Utils.setIcon(context, str, imageView, userInfo != null ? userInfo.getSex() : 0);
        ImageView imageView2 = (ImageView) holder.getView(R.id.item_icon_box);
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: bt
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HeadImgViewerBoxAdapter.convert$lambda$4$lambda$1(HeadImgViewerBoxAdapter.this, holder, view);
            }
        });
        ImageLoader<?> loadEngine = GlideExtKt.loadEngine(imageView2, item.getContent());
        DiskCacheStrategy ALL = DiskCacheStrategy.ALL;
        Intrinsics.checkNotNullExpressionValue(ALL, "ALL");
        loadEngine.diskCacheStrategy(ALL).load();
        if (item.getSuperscript() != null) {
            holder.getView(R.id.item_superscript).setVisibility(0);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            holder.getView(R.id.item_superscript).setVisibility(8);
        }
    }
}
