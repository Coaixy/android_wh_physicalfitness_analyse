package com.zjwh.android_wh_physicalfitness.mvi.indoor;

import android.view.View;
import com.zjwh.android_wh_physicalfitness.view.recycler.EndlessRecyclerOnScrollListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRecordActivity$initView$1$2", "Lcom/zjwh/android_wh_physicalfitness/view/recycler/EndlessRecyclerOnScrollListener;", "onLoadNextPage", "", "view", "Landroid/view/View;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExerciseRecordActivity$initView$1$2 extends EndlessRecyclerOnScrollListener {
    final /* synthetic */ ExerciseRecordActivity this$0;

    public ExerciseRecordActivity$initView$1$2(ExerciseRecordActivity exerciseRecordActivity) {
        this.this$0 = exerciseRecordActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.recycler.EndlessRecyclerOnScrollListener, com.zjwh.android_wh_physicalfitness.view.recycler.OnListLoadNextPageListener
    public void onLoadNextPage(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.this$0.loadMoreData();
    }
}
