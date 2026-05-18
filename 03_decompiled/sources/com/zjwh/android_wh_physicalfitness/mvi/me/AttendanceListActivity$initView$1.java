package com.zjwh.android_wh_physicalfitness.mvi.me;

import android.view.View;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityAttendanceListBinding;
import com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceListContract;
import com.zjwh.android_wh_physicalfitness.view.recycler.EndlessRecyclerOnScrollListener;
import com.zjwh.android_wh_physicalfitness.view.recycler.LoadingFooter;
import com.zjwh.android_wh_physicalfitness.view.recycler.RecyclerViewStateUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/me/AttendanceListActivity$initView$1", "Lcom/zjwh/android_wh_physicalfitness/view/recycler/EndlessRecyclerOnScrollListener;", "onLoadNextPage", "", "view", "Landroid/view/View;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AttendanceListActivity$initView$1 extends EndlessRecyclerOnScrollListener {
    final /* synthetic */ AttendanceListActivity this$0;

    public AttendanceListActivity$initView$1(AttendanceListActivity attendanceListActivity) {
        this.this$0 = attendanceListActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.recycler.EndlessRecyclerOnScrollListener, com.zjwh.android_wh_physicalfitness.view.recycler.OnListLoadNextPageListener
    public void onLoadNextPage(@Nullable View view) {
        ActivityAttendanceListBinding binding;
        AttendanceListContract.IPresenter iPresenter;
        AttendanceListContract.IPresenter iPresenter2;
        binding = this.this$0.getBinding();
        LoadingFooter.State footerViewState = RecyclerViewStateUtils.getFooterViewState(binding.recycler);
        Intrinsics.checkNotNullExpressionValue(footerViewState, "getFooterViewState(...)");
        if (footerViewState == LoadingFooter.State.Loading) {
            return;
        }
        iPresenter = this.this$0.mPresenter;
        if (iPresenter != null) {
            iPresenter2 = this.this$0.mPresenter;
            iPresenter2.loadMore();
        }
    }
}
