package com.zjwh.android_wh_physicalfitness.mvi.exam;

import android.widget.TextView;
import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityExamModuleBinding;
import com.zjwh.android_wh_physicalfitness.entity.exam.ExamModuleBean;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "result", "Lcom/zjwh/android_wh_physicalfitness/entity/exam/ExamModuleBean;", "kotlin.jvm.PlatformType", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExamModuleActivity$initView$1 extends Lambda implements Function1<ExamModuleBean, Unit> {
    final /* synthetic */ ExamModuleActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExamModuleActivity$initView$1(ExamModuleActivity examModuleActivity) {
        super(1);
        this.this$0 = examModuleActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ExamModuleBean examModuleBean) {
        invoke2(examModuleBean);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ExamModuleBean examModuleBean) {
        ActivityExamModuleBinding binding;
        ActivityExamModuleBinding binding2;
        ActivityExamModuleBinding binding3;
        ActivityExamModuleBinding binding4;
        ActivityExamModuleBinding binding5;
        ActivityExamModuleBinding binding6;
        ActivityExamModuleBinding binding7;
        ActivityExamModuleBinding binding8;
        ActivityExamModuleBinding binding9;
        ActivityExamModuleBinding binding10;
        ActivityExamModuleBinding binding11;
        ActivityExamModuleBinding binding12;
        ActivityExamModuleBinding binding13;
        ActivityExamModuleBinding binding14;
        ActivityExamModuleBinding binding15;
        ActivityExamModuleBinding binding16;
        ActivityExamModuleBinding binding17;
        ActivityExamModuleBinding binding18;
        ActivityExamModuleBinding binding19;
        ActivityExamModuleBinding binding20;
        ActivityExamModuleBinding binding21;
        ActivityExamModuleBinding binding22;
        ActivityExamModuleBinding binding23;
        ActivityExamModuleBinding binding24;
        ActivityExamModuleBinding binding25;
        ActivityExamModuleBinding binding26;
        ActivityExamModuleBinding binding27;
        ActivityExamModuleBinding binding28;
        ActivityExamModuleBinding binding29;
        ActivityExamModuleBinding binding30;
        ActivityExamModuleBinding binding31;
        ActivityExamModuleBinding binding32;
        ActivityExamModuleBinding binding33;
        if (examModuleBean != null) {
            ExamModuleActivity examModuleActivity = this.this$0;
            ExamModuleBean.MockExam mockExam = examModuleBean.getMockExam();
            binding2 = examModuleActivity.getBinding();
            binding2.tvSimulate.setText(mockExam.getName());
            DateUtil dateUtil = DateUtil.INSTANCE;
            String dateFormat = dateUtil.dateFormat("yyyy-MM-dd HH:mm:ss", mockExam.getValidDateBegin());
            String dateFormat2 = dateUtil.dateFormat("yyyy-MM-dd HH:mm:ss", mockExam.getValidDateEnd());
            binding3 = examModuleActivity.getBinding();
            binding3.tvSimulateDate.setText(dateFormat + "至" + dateFormat2);
            long validDateBegin = mockExam.getValidDateBegin();
            long validDateEnd = mockExam.getValidDateEnd();
            long timestamp = examModuleBean.getTimestamp();
            boolean z = validDateBegin <= timestamp && timestamp <= validDateEnd;
            binding4 = examModuleActivity.getBinding();
            binding4.clSimulate.setBackgroundResource(z ? R.drawable.ic_exam_simulation : R.drawable.ic_exam_unstart);
            binding5 = examModuleActivity.getBinding();
            binding5.ivSimulateArrow.setVisibility(z ? 0 : 8);
            binding6 = examModuleActivity.getBinding();
            binding6.clSimulate.setEnabled(z);
            binding7 = examModuleActivity.getBinding();
            TextView textView = binding7.tvSimulateEnd;
            long validDateBegin2 = mockExam.getValidDateBegin();
            long validDateEnd2 = mockExam.getValidDateEnd();
            long timestamp2 = examModuleBean.getTimestamp();
            textView.setVisibility((validDateBegin2 > timestamp2 || timestamp2 > validDateEnd2) ? 0 : 8);
            binding8 = examModuleActivity.getBinding();
            binding8.tvSimulateEnd.setText(examModuleBean.getTimestamp() < mockExam.getValidDateBegin() ? "未开始" : examModuleBean.getTimestamp() > mockExam.getValidDateEnd() ? "已结束" : "");
            ExamModuleBean.RealExam realExam = examModuleBean.getRealExam();
            binding9 = examModuleActivity.getBinding();
            binding9.tvFormal.setText(realExam.getName());
            binding10 = examModuleActivity.getBinding();
            binding10.tvFormalDate.setText(realExam.timeSection());
            int status = realExam.getStatus();
            if (status == 0) {
                binding11 = examModuleActivity.getBinding();
                binding11.clFormal.setBackgroundResource(R.drawable.ic_exam_unstart);
                binding12 = examModuleActivity.getBinding();
                binding12.tvFormalStart.setVisibility(0);
                binding13 = examModuleActivity.getBinding();
                binding13.ivFormalArrow.setVisibility(8);
                binding14 = examModuleActivity.getBinding();
                binding14.llPoint.setVisibility(8);
                binding15 = examModuleActivity.getBinding();
                binding15.clFormal.setEnabled(false);
            } else if (status == 1) {
                binding16 = examModuleActivity.getBinding();
                binding16.clFormal.setBackgroundResource(R.drawable.ic_exam_formal);
                binding17 = examModuleActivity.getBinding();
                binding17.tvFormalStart.setVisibility(8);
                if (realExam.getHaveTakenExam()) {
                    binding21 = examModuleActivity.getBinding();
                    binding21.ivFormalArrow.setVisibility(8);
                    binding22 = examModuleActivity.getBinding();
                    binding22.llPoint.setVisibility(0);
                    binding23 = examModuleActivity.getBinding();
                    binding23.tvPoint.setText(String.valueOf(realExam.getScore()));
                    binding24 = examModuleActivity.getBinding();
                    binding24.tvTips.setText("分");
                } else {
                    binding18 = examModuleActivity.getBinding();
                    binding18.llPoint.setVisibility(8);
                    binding19 = examModuleActivity.getBinding();
                    binding19.ivFormalArrow.setVisibility(0);
                }
                binding20 = examModuleActivity.getBinding();
                binding20.clFormal.setEnabled(true);
            } else if (status == 2) {
                binding25 = examModuleActivity.getBinding();
                binding25.clFormal.setBackgroundResource(R.drawable.ic_exam_formal);
                binding26 = examModuleActivity.getBinding();
                binding26.tvFormalStart.setVisibility(8);
                binding27 = examModuleActivity.getBinding();
                binding27.ivFormalArrow.setVisibility(8);
                binding28 = examModuleActivity.getBinding();
                binding28.llPoint.setVisibility(0);
                if (realExam.getHaveTakenExam()) {
                    binding32 = examModuleActivity.getBinding();
                    binding32.tvPoint.setText(String.valueOf(realExam.getScore()));
                    binding33 = examModuleActivity.getBinding();
                    binding33.tvTips.setText("分");
                } else {
                    binding29 = examModuleActivity.getBinding();
                    binding29.tvPoint.setVisibility(0);
                    binding30 = examModuleActivity.getBinding();
                    binding30.tvTips.setText("未考核");
                }
                binding31 = examModuleActivity.getBinding();
                binding31.clFormal.setEnabled(realExam.getHaveTakenExam());
            }
        }
        binding = this.this$0.getBinding();
        binding.smartRefresh.finishRefresh();
    }
}
