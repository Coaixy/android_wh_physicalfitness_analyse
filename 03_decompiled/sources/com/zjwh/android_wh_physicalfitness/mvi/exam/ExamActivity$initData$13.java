package com.zjwh.android_wh_physicalfitness.mvi.exam;

import android.widget.TextView;
import androidx.viewpager2.widget.ViewPager2;
import com.zjwh.android_wh_physicalfitness.adapter.ExamAdapter;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityExamBinding;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/exam/ExamActivity$initData$13", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "onPageSelected", "", "position", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExamActivity$initData$13 extends ViewPager2.OnPageChangeCallback {
    final /* synthetic */ ExamActivity this$0;

    public ExamActivity$initData$13(ExamActivity examActivity) {
        this.this$0 = examActivity;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageSelected(int position) {
        ActivityExamBinding binding;
        ExamAdapter adapter;
        super.onPageSelected(position);
        binding = this.this$0.getBinding();
        TextView textView = binding.tvProgress;
        adapter = this.this$0.getAdapter();
        textView.setText((position + 1) + "/" + adapter.getItemCount());
    }
}
