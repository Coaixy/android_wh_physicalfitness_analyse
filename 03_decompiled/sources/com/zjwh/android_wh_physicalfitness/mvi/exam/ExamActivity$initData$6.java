package com.zjwh.android_wh_physicalfitness.mvi.exam;

import com.cdo.oaps.ad.Launcher;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.igexin.push.g.q;
import com.zjwh.android_wh_physicalfitness.adapter.ExamAdapter;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityExamBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", q.f, "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExamActivity$initData$6 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ ExamActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExamActivity$initData$6(ExamActivity examActivity) {
        super(1);
        this.this$0 = examActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        ExamAdapter adapter;
        BottomSheetBehavior sheetBehavior;
        ActivityExamBinding binding;
        adapter = this.this$0.getAdapter();
        if (i < adapter.getItemCount()) {
            binding = this.this$0.getBinding();
            binding.viewPage.setCurrentItem(i);
        }
        sheetBehavior = this.this$0.getSheetBehavior();
        sheetBehavior.setState(4);
    }
}
