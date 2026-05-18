package com.zjwh.android_wh_physicalfitness.activity;

import androidx.recyclerview.widget.RecyclerView;
import com.zjwh.android_wh_physicalfitness.manager.PickerLayoutManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/zjwh/android_wh_physicalfitness/activity/RunPlanActivity$initHeightWeightPicker$1", "Lcom/zjwh/android_wh_physicalfitness/manager/PickerLayoutManager$OnPickerListener;", "onPicked", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "position", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class RunPlanActivity$initHeightWeightPicker$1 implements PickerLayoutManager.OnPickerListener {
    final /* synthetic */ RunPlanActivity this$0;

    public RunPlanActivity$initHeightWeightPicker$1(RunPlanActivity runPlanActivity) {
        this.this$0 = runPlanActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.manager.PickerLayoutManager.OnPickerListener
    public void onPicked(@NotNull RecyclerView recyclerView, int position) {
        float f;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        float f2 = position + 150;
        f = this.this$0.currentHeight;
        if (f2 == f) {
            return;
        }
        this.this$0.currentHeight = f2;
        this.this$0.updateUserInfo();
    }
}
