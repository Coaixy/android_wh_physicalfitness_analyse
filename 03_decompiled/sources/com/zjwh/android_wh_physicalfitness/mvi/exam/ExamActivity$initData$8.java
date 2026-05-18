package com.zjwh.android_wh_physicalfitness.mvi.exam;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.zjwh.android_wh_physicalfitness.adapter.ExamRecordAdapter;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityExamBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/exam/ExamActivity$initData$8", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$BottomSheetCallback;", "onSlide", "", "bottomSheet", "Landroid/view/View;", "slideOffset", "", "onStateChanged", "newState", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExamActivity$initData$8 extends BottomSheetBehavior.BottomSheetCallback {
    final /* synthetic */ ExamActivity this$0;

    public ExamActivity$initData$8(ExamActivity examActivity) {
        this.this$0 = examActivity;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
    public void onSlide(@NotNull View bottomSheet, float slideOffset) {
        ActivityExamBinding binding;
        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        binding = this.this$0.getBinding();
        binding.vMask.getBackground().mutate().setAlpha((int) (255 * slideOffset));
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
    public void onStateChanged(@NotNull View bottomSheet, int newState) {
        ActivityExamBinding binding;
        ExamRecordAdapter recordAdapter;
        ActivityExamBinding binding2;
        ActivityExamBinding binding3;
        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        if (newState == 4) {
            binding3 = this.this$0.getBinding();
            binding3.vMask.setVisibility(8);
        } else {
            binding = this.this$0.getBinding();
            binding.vMask.setVisibility(0);
        }
        if (newState == 3) {
            recordAdapter = this.this$0.getRecordAdapter();
            binding2 = this.this$0.getBinding();
            recordAdapter.setCurrentPosition(binding2.viewPage.getCurrentItem());
        }
    }
}
