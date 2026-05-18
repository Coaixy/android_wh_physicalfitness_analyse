package com.zjwh.android_wh_physicalfitness.mvi.run;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.zjwh.android_wh_physicalfitness.databinding.BaseRunFragmentBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/run/OutdoorRunActivity$setupBottomSheet$1", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$BottomSheetCallback;", "onSlide", "", "bottomSheet", "Landroid/view/View;", "slideOffset", "", "onStateChanged", "newState", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class OutdoorRunActivity$setupBottomSheet$1 extends BottomSheetBehavior.BottomSheetCallback {
    final /* synthetic */ OutdoorRunActivity this$0;

    public OutdoorRunActivity$setupBottomSheet$1(OutdoorRunActivity outdoorRunActivity) {
        this.this$0 = outdoorRunActivity;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
    public void onSlide(@NotNull View bottomSheet, float slideOffset) {
        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
    public void onStateChanged(@NotNull View bottomSheet, int newState) {
        BaseRunFragmentBinding binding;
        BaseRunFragmentBinding binding2;
        BaseRunFragmentBinding binding3;
        BaseRunFragmentBinding binding4;
        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        if (newState == 3) {
            binding = this.this$0.getBinding();
            binding.mixInfo.setVisibility(8);
            binding2 = this.this$0.getBinding();
            binding2.maxInfo.setVisibility(0);
            return;
        }
        if (newState != 4) {
            return;
        }
        binding3 = this.this$0.getBinding();
        binding3.maxInfo.setVisibility(8);
        binding4 = this.this$0.getBinding();
        binding4.mixInfo.setVisibility(0);
    }
}
