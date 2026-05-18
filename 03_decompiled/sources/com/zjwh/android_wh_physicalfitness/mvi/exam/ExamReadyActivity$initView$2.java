package com.zjwh.android_wh_physicalfitness.mvi.exam;

import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityExamReadyBinding;
import com.zjwh.android_wh_physicalfitness.entity.exam.ExamModuleBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.exam.ExamActivity;
import com.zjwh.android_wh_physicalfitness.mvi.exam.viewmode.ExamReadyViewModel;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExamReadyActivity$initView$2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ ExamReadyActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExamReadyActivity$initView$2(ExamReadyActivity examReadyActivity) {
        super(0);
        this.this$0 = examReadyActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ActivityExamReadyBinding binding;
        ExamReadyViewModel viewModel;
        binding = this.this$0.getBinding();
        binding.tvStart.setEnabled(false);
        viewModel = this.this$0.getViewModel();
        final ExamReadyActivity examReadyActivity = this.this$0;
        viewModel.syncTimestamp(new HttpCallback<Long>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.exam.ExamReadyActivity$initView$2.1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                ToastUtil.showSuccessToast(message, false);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                ActivityExamReadyBinding binding2;
                binding2 = ExamReadyActivity.this.getBinding();
                binding2.tvStart.setEnabled(true);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable Long result) {
                ExamReadyViewModel viewModel2;
                ExamReadyViewModel viewModel3;
                boolean z;
                ExamReadyViewModel viewModel4;
                ExamReadyViewModel viewModel5;
                ExamReadyViewModel viewModel6;
                viewModel2 = ExamReadyActivity.this.getViewModel();
                if (viewModel2.isFormalExam()) {
                    long longValue = result != null ? result.longValue() : 0L;
                    viewModel5 = ExamReadyActivity.this.getViewModel();
                    ExamModuleBean.RealExam formalDetail = viewModel5.getFormalDetail();
                    z = longValue - (formalDetail != null ? formalDetail.getEndDate() : 0L) < 0;
                    if (z) {
                        ExamActivity.Companion companion = ExamActivity.INSTANCE;
                        ExamReadyActivity examReadyActivity2 = ExamReadyActivity.this;
                        viewModel6 = examReadyActivity2.getViewModel();
                        companion.start(examReadyActivity2, viewModel6.getExamId(), 2);
                        ExamReadyActivity.this.finish();
                    }
                } else {
                    long longValue2 = result != null ? result.longValue() : 0L;
                    viewModel3 = ExamReadyActivity.this.getViewModel();
                    ExamModuleBean.MockExam simulateDetail = viewModel3.getSimulateDetail();
                    z = longValue2 - (simulateDetail != null ? simulateDetail.getValidDateEnd() : 0L) < 0;
                    if (z) {
                        ExamActivity.Companion companion2 = ExamActivity.INSTANCE;
                        ExamReadyActivity examReadyActivity3 = ExamReadyActivity.this;
                        viewModel4 = examReadyActivity3.getViewModel();
                        companion2.start(examReadyActivity3, viewModel4.getExamId(), 1);
                    }
                }
                if (z) {
                    return;
                }
                ToastUtil.INSTANCE.show("考试已结束");
            }
        });
    }
}
