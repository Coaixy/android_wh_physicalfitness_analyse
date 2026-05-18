package com.zjwh.android_wh_physicalfitness.adapter;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.CheatingDetailsEntity;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import com.zjwh.android_wh_physicalfitness.utils.image.ImageLoader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0014¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/CaptureDetailsAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/CheatingDetailsEntity;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "convert", "", "holder", "item", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCaptureDetailsAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CaptureDetailsAdapter.kt\ncom/zjwh/android_wh_physicalfitness/adapter/CaptureDetailsAdapter\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,47:1\n256#2,2:48\n277#2,2:50\n1#3:52\n*S KotlinDebug\n*F\n+ 1 CaptureDetailsAdapter.kt\ncom/zjwh/android_wh_physicalfitness/adapter/CaptureDetailsAdapter\n*L\n37#1:48,2\n38#1:50,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class CaptureDetailsAdapter extends BaseQuickAdapter<CheatingDetailsEntity, BaseViewHolder> {
    public CaptureDetailsAdapter() {
        super(R.layout.item_capture_detail, null, 2, null);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull CheatingDetailsEntity item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        View view = holder.getView(R.id.line_top_item_sunshine);
        AppCompatTextView appCompatTextView = (AppCompatTextView) holder.getView(R.id.tv_name_item_sunshine);
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) holder.getView(R.id.tv_time_item_sunshine);
        AppCompatImageView appCompatImageView = (AppCompatImageView) holder.getView(R.id.iv_item_sunshine);
        View view2 = holder.getView(R.id.line_bottom_item_sunshine);
        view.setVisibility(holder.getAbsoluteAdapterPosition() != 0 ? 0 : 8);
        view2.setVisibility(holder.getAbsoluteAdapterPosition() == getItemCount() - 1 ? 4 : 0);
        String imgUrl = item.getImgUrl();
        if (imgUrl != null) {
            ImageLoader.INSTANCE.loadStringPhoto(getContext(), imgUrl, appCompatImageView);
        }
        appCompatTextView.setText(item.getName() + "号点");
        DateUtil dateUtil = DateUtil.INSTANCE;
        Long shootingTime = item.getShootingTime();
        appCompatTextView2.setText(dateUtil.dateFormat("yyyy-MM-dd HH:mm:ss", shootingTime != null ? shootingTime.longValue() : 0L));
    }
}
