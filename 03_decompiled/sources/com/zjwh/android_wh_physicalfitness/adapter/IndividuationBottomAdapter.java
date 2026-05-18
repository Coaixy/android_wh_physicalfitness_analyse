package com.zjwh.android_wh_physicalfitness.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.IndividuationBottomAdapter;
import com.zjwh.android_wh_physicalfitness.entity.mine.IndividuationBottomBean;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0014J\u0006\u0010\u000b\u001a\u00020\u0006J\u000e\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0006R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/IndividuationBottomAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/IndividuationBottomBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "selectedPosition", "", "convert", "", "holder", "item", "getSelectedPosition", "setSelectedPosition", "position", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIndividuationBottomAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IndividuationBottomAdapter.kt\ncom/zjwh/android_wh_physicalfitness/adapter/IndividuationBottomAdapter\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,94:1\n256#2,2:95\n256#2,2:98\n1#3:97\n*S KotlinDebug\n*F\n+ 1 IndividuationBottomAdapter.kt\ncom/zjwh/android_wh_physicalfitness/adapter/IndividuationBottomAdapter\n*L\n89#1:95,2\n90#1:98,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class IndividuationBottomAdapter extends BaseQuickAdapter<IndividuationBottomBean, BaseViewHolder> {
    private int selectedPosition;

    public IndividuationBottomAdapter() {
        super(R.layout.individuation_bottom_item, null, 2, null);
        this.selectedPosition = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$4$lambda$1(IndividuationBottomAdapter this$0, RecyclerView recyclerView, BaseViewHolder holder, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(recyclerView, "$recyclerView");
        Intrinsics.checkNotNullParameter(holder, "$holder");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 1>");
        this$0.setOnItemClick(recyclerView, holder.getAdapterPosition());
    }

    public final int getSelectedPosition() {
        return this.selectedPosition;
    }

    public final void setSelectedPosition(int position) {
        int i = this.selectedPosition;
        if (i == position) {
            this.selectedPosition = -1;
        } else {
            this.selectedPosition = position;
        }
        if (i != -1) {
            notifyItemChanged(i);
        }
        int i2 = this.selectedPosition;
        if (i2 != -1) {
            notifyItemChanged(i2);
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull final BaseViewHolder holder, @NotNull IndividuationBottomBean item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        TextView textView = (TextView) holder.getView(R.id.item_name);
        textView.setText(item.getName());
        textView.setTextColor(((Number) AppExtendKt.go(TuplesKt.to(Integer.valueOf(AppExtendKt.toResourceColor(R.color.color_text_secondary)), Integer.valueOf(AppExtendKt.toResourceColor(R.color.color_text_bright))), holder.getAdapterPosition() != this.selectedPosition)).intValue());
        RequestOptions transform = new RequestOptions().transform(new RoundedCorners(10));
        Intrinsics.checkNotNullExpressionValue(transform, "transform(...)");
        RequestOptions requestOptions = transform;
        ImageView imageView = (ImageView) holder.getView(R.id.item_bg);
        String backgroundImage = item.getBackgroundImage();
        if (backgroundImage == null) {
            backgroundImage = "";
        }
        AppExtendKt.loadInto(imageView, backgroundImage).apply((BaseRequestOptions<?>) requestOptions).error(R.color.white).into((ImageView) holder.getView(R.id.item_bg));
        holder.getView(R.id.view5).setBackgroundResource(((Number) AppExtendKt.go(TuplesKt.to(Integer.valueOf(R.drawable.res_shape_box_select_no), Integer.valueOf(R.drawable.res_shape_box_select)), this.selectedPosition != holder.getAdapterPosition())).intValue());
        final RecyclerView recyclerView = (RecyclerView) holder.getView(R.id.individuation_bottom_item_recyclerview);
        Unit unit = null;
        recyclerView.setAdapter(null);
        IndividuationBottomItemAdapter individuationBottomItemAdapter = new IndividuationBottomItemAdapter();
        recyclerView.setAdapter(individuationBottomItemAdapter);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), item.getIcon().size()));
        individuationBottomItemAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: sv
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                IndividuationBottomAdapter.convert$lambda$4$lambda$1(IndividuationBottomAdapter.this, recyclerView, holder, baseQuickAdapter, view, i);
            }
        });
        individuationBottomItemAdapter.setList(item.getIcon());
        if (item.getSuperscript() != null) {
            holder.getView(R.id.item_superscript).setVisibility(0);
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            holder.getView(R.id.item_superscript).setVisibility(8);
        }
    }
}
