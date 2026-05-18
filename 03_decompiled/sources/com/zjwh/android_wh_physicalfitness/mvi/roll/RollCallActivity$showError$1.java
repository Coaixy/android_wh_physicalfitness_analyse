package com.zjwh.android_wh_physicalfitness.mvi.roll;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.zjwh.android_wh_physicalfitness.common.action.StatusAction;
import com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallContract;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/roll/RollCallActivity$showError$1", "Lcom/zjwh/android_wh_physicalfitness/view/StatusLayout$OnRetryListener;", "onRetry", "", TtmlNode.TAG_LAYOUT, "Lcom/zjwh/android_wh_physicalfitness/view/StatusLayout;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RollCallActivity$showError$1 implements StatusLayout.OnRetryListener {
    final /* synthetic */ RollCallActivity this$0;

    public RollCallActivity$showError$1(RollCallActivity rollCallActivity) {
        this.this$0 = rollCallActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.StatusLayout.OnRetryListener
    public void onRetry(@NotNull StatusLayout layout) {
        RollCallContract.IPresenter presenter;
        Intrinsics.checkNotNullParameter(layout, "layout");
        StatusAction.DefaultImpls.showLoading$default(this.this$0, 0, 1, null);
        presenter = this.this$0.getPresenter();
        presenter.getClassInfo(this.this$0);
    }
}
