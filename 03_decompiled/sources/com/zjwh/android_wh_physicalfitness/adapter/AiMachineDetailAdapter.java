package com.zjwh.android_wh_physicalfitness.adapter;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.SportVideoInvalidAction;
import com.zjwh.android_wh_physicalfitness.entity.VideoFrameResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/AiMachineDetailAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/SportVideoInvalidAction;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "videoFrameResult", "Lcom/zjwh/android_wh_physicalfitness/entity/VideoFrameResult;", "(Lcom/zjwh/android_wh_physicalfitness/entity/VideoFrameResult;)V", "convert", "", "holder", "item", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class AiMachineDetailAdapter extends BaseQuickAdapter<SportVideoInvalidAction, BaseViewHolder> {

    @NotNull
    private final VideoFrameResult videoFrameResult;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiMachineDetailAdapter(@NotNull VideoFrameResult videoFrameResult) {
        super(R.layout.item_video_playback, null, 2, null);
        Intrinsics.checkNotNullParameter(videoFrameResult, "videoFrameResult");
        this.videoFrameResult = videoFrameResult;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull SportVideoInvalidAction item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        RequestOptions transform = new RequestOptions().transform(new RoundedCorners(2));
        Intrinsics.checkNotNullExpressionValue(transform, "transform(...)");
        ShapeableImageView shapeableImageView = (ShapeableImageView) holder.getView(R.id.siv_video_playback_item);
        Glide.with(shapeableImageView.getContext()).load(this.videoFrameResult.getFrameByTimestamp(item.getStartPosition())).apply((BaseRequestOptions<?>) transform).into(shapeableImageView);
    }
}
