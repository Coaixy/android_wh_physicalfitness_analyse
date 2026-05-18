package com.zjwh.android_wh_physicalfitness.mvi.exam;

import androidx.viewpager2.widget.ViewPager2;
import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.adapter.ExamAdapter;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityExamBinding;
import com.zjwh.android_wh_physicalfitness.mvi.exam.viewmode.ExamViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "isRight", "", "source", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExamActivity$initData$5 extends Lambda implements Function2<Boolean, Integer, Unit> {
    final /* synthetic */ ExamActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExamActivity$initData$5(ExamActivity examActivity) {
        super(2);
        this.this$0 = examActivity;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Integer num) {
        invoke(bool.booleanValue(), num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, int i) {
        ExamViewModel viewModel;
        ExamViewModel viewModel2;
        ExamAdapter adapter;
        ExamViewModel viewModel3;
        ActivityExamBinding binding;
        ExamAdapter adapter2;
        ActivityExamBinding binding2;
        if (z) {
            binding = this.this$0.getBinding();
            int currentItem = binding.viewPage.getCurrentItem();
            adapter2 = this.this$0.getAdapter();
            if (currentItem < adapter2.getItemCount() - 1) {
                binding2 = this.this$0.getBinding();
                ViewPager2 viewPager2 = binding2.viewPage;
                viewPager2.setCurrentItem(viewPager2.getCurrentItem() + 1);
            }
        }
        viewModel = this.this$0.getViewModel();
        viewModel.doAnswer(z, i);
        viewModel2 = this.this$0.getViewModel();
        ExamViewModel.AnswerProcessStatus value = viewModel2.getExamAnswerProcessStatus().getValue();
        if (value != null) {
            ExamActivity examActivity = this.this$0;
            int rightNum = value.getRightNum() + value.getErrorNum();
            adapter = examActivity.getAdapter();
            if (rightNum == adapter.getItemCount()) {
                viewModel3 = examActivity.getViewModel();
                viewModel3.uploadExamAnswer();
            }
        }
    }
}
