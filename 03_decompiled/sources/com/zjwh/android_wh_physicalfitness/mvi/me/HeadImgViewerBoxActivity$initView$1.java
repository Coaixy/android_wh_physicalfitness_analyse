package com.zjwh.android_wh_physicalfitness.mvi.me;

import android.view.ViewTreeObserver;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityHeadImgviewerBoxBinding;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/me/HeadImgViewerBoxActivity$initView$1", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "onGlobalLayout", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class HeadImgViewerBoxActivity$initView$1 implements ViewTreeObserver.OnGlobalLayoutListener {
    final /* synthetic */ HeadImgViewerBoxActivity this$0;

    public HeadImgViewerBoxActivity$initView$1(HeadImgViewerBoxActivity headImgViewerBoxActivity) {
        this.this$0 = headImgViewerBoxActivity;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        ActivityHeadImgviewerBoxBinding binding;
        binding = this.this$0.getBinding();
        binding.flSegmentedContainer.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        this.this$0.initSlidingIndicator();
    }
}
