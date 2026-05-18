package com.zjwh.android_wh_physicalfitness.mvi.ai;

import android.widget.TextView;
import com.cdo.oaps.ad.Launcher;
import com.hjq.bar.TitleBar;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityAiSportReportBinding;
import com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiSportReportViewModel;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AiSportReportActivity$setBtnAction$upLoad$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ AiSportReportActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiSportReportActivity$setBtnAction$upLoad$1(AiSportReportActivity aiSportReportActivity) {
        super(0);
        this.this$0 = aiSportReportActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ActivityAiSportReportBinding binding;
        AiSportReportViewModel aiSportReportViewModel;
        binding = this.this$0.getBinding();
        binding.tvShare.setEnabled(false);
        aiSportReportViewModel = this.this$0.viewModel;
        final AiSportReportActivity aiSportReportActivity = this.this$0;
        Function1<Long, Unit> function1 = new Function1<Long, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.ai.AiSportReportActivity$setBtnAction$upLoad$1.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                invoke(l.longValue());
                return Unit.INSTANCE;
            }

            public final void invoke(long j) {
                ActivityAiSportReportBinding binding2;
                ActivityAiSportReportBinding binding3;
                AiSportReportViewModel aiSportReportViewModel2;
                ActivityAiSportReportBinding binding4;
                ActivityAiSportReportBinding binding5;
                AppExtendKt.log("上传成功！！！");
                AiSportReportActivity.this.clearUploadCacheTag = true;
                binding2 = AiSportReportActivity.this.getBinding();
                binding2.tvShare.setEnabled(false);
                binding3 = AiSportReportActivity.this.getBinding();
                binding3.tvShare.setText("上传成功");
                TitleBar titleBar = AiSportReportActivity.this.getTitleBar();
                TextView rightView = titleBar != null ? titleBar.getRightView() : null;
                if (rightView != null) {
                    rightView.setText("删除");
                }
                AiSportReportActivity aiSportReportActivity2 = AiSportReportActivity.this;
                aiSportReportViewModel2 = aiSportReportActivity2.viewModel;
                aiSportReportActivity2.setOnDeleteClickListener(j, aiSportReportViewModel2.getSqliteEntity());
                binding4 = AiSportReportActivity.this.getBinding();
                binding4.tvShare.setBackgroundResource(R.drawable.bg_button_refuse);
                binding5 = AiSportReportActivity.this.getBinding();
                binding5.tvShare.setTextColor(AiSportReportActivity.this.getColor(R.color.color_text_gray));
                AiSportReportActivity.this.isAuto = false;
            }
        };
        final AiSportReportActivity aiSportReportActivity2 = this.this$0;
        aiSportReportViewModel.uploadSportData(aiSportReportActivity, function1, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.ai.AiSportReportActivity$setBtnAction$upLoad$1.2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ActivityAiSportReportBinding binding2;
                ActivityAiSportReportBinding binding3;
                ActivityAiSportReportBinding binding4;
                ActivityAiSportReportBinding binding5;
                AppExtendKt.log("上传失败！！！");
                AiSportReportActivity.this.clearUploadCacheTag = false;
                binding2 = AiSportReportActivity.this.getBinding();
                binding2.tvShare.setEnabled(true);
                binding3 = AiSportReportActivity.this.getBinding();
                binding3.tvShare.setBackgroundResource(R.drawable.bg_button_refuse);
                binding4 = AiSportReportActivity.this.getBinding();
                binding4.tvShare.setTextColor(AiSportReportActivity.this.getColor(R.color.color_text_gray));
                binding5 = AiSportReportActivity.this.getBinding();
                binding5.tvShare.setText("上传失败，点击重传");
                AiSportReportActivity.this.isAuto = false;
            }
        });
    }
}
