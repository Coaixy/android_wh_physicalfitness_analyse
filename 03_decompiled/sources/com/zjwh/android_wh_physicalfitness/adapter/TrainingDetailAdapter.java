package com.zjwh.android_wh_physicalfitness.adapter;

import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.TrainingDetailAdapter;
import com.zjwh.android_wh_physicalfitness.entity.ImageInfo;
import com.zjwh.android_wh_physicalfitness.entity.SportRecordData;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0014J \u0010\r\u001a\u00020\t2\u0018\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\t0\u0006R\"\u0010\u0005\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/TrainingDetailAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/SportRecordData;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "onImageClickListener", "Lkotlin/Function1;", "", "Lcom/zjwh/android_wh_physicalfitness/entity/ImageInfo;", "", "convert", "holder", "item", "setOnImageClickListener", br.f.s, "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class TrainingDetailAdapter extends BaseQuickAdapter<SportRecordData, BaseViewHolder> {

    @Nullable
    private Function1<? super List<ImageInfo>, Unit> onImageClickListener;

    /* JADX WARN: Multi-variable type inference failed */
    public TrainingDetailAdapter() {
        super(R.layout.item_training_item, null, 2, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$2$lambda$1$lambda$0(TrainingDetailAdapter this$0, SportRecordData item, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(item, "$item");
        Function1<? super List<ImageInfo>, Unit> function1 = this$0.onImageClickListener;
        if (function1 != null) {
            List<ImageInfo> images = item.getImages();
            if (images == null) {
                images = new ArrayList<>();
            }
            function1.invoke(images);
        }
    }

    public final void setOnImageClickListener(@NotNull Function1<? super List<ImageInfo>, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onImageClickListener = listener;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull final SportRecordData item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        int i = R.id.tvTime;
        DateUtil dateUtil = DateUtil.INSTANCE;
        holder.setText(i, dateUtil.getHHMMSS_FORMAT().format(Long.valueOf(item.getStartTime())) + "-" + dateUtil.getHHMMSS_FORMAT().format(Long.valueOf(item.getEndTime())));
        holder.setText(R.id.tvDuration, (item.getExerciseDuration() / ((long) 60)) + "分钟");
        TextView textView = (TextView) holder.getView(R.id.tvImageCount);
        List<ImageInfo> images = item.getImages();
        textView.setText(String.valueOf(images != null ? images.size() : 0));
        textView.setPaintFlags(textView.getPaintFlags() | 8);
        textView.setTextColor(textView.getContext().getColor(R.color.color_module_3));
        textView.setOnClickListener(new View.OnClickListener() { // from class: iz0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TrainingDetailAdapter.convert$lambda$2$lambda$1$lambda$0(TrainingDetailAdapter.this, item, view);
            }
        });
        holder.setText(R.id.tvStatus, item.getStatus() == 0 ? "合格" : "不合格");
        holder.setTextColor(R.id.tvStatus, item.getStatus() == 0 ? getContext().getColor(R.color.color_text_bright) : getContext().getColor(R.color.color_warning));
    }
}
