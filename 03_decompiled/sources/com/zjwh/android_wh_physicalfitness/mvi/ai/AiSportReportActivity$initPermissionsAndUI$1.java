package com.zjwh.android_wh_physicalfitness.mvi.ai;

import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityAiSportReportBinding;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.view.dialog.AISportPermissionsDialog;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "type", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AiSportReportActivity$initPermissionsAndUI$1 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ AiSportReportActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiSportReportActivity$initPermissionsAndUI$1(AiSportReportActivity aiSportReportActivity) {
        super(1);
        this.this$0 = aiSportReportActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.CharSequence] */
    public final void invoke(int i) {
        AISportPermissionsDialog.Builder dialog;
        CharSequence charSequence;
        String str = i != 1 ? i != 2 ? i != 3 ? "" : "运动已结束，是否上传运动成绩及视频。上传后将允许老师查看成绩及视频" : "运动已结束，是否上传运动成绩及视频。上传后允许老师查看成绩" : "运动已结束，是否上传运动成绩及视频";
        AiSportReportActivity aiSportReportActivity = this.this$0;
        String str2 = str;
        if (i == 2) {
            str2 = AppExtendKt.setTextSpan(str, AppExtendKt.go(TuplesKt.to(23, 29), AppExtendKt.toStyleSpan(1)), AppExtendKt.go(TuplesKt.to(23, 29), AppExtendKt.toForegroundColorSpan("#FF333333")));
        } else if (i == 3) {
            str2 = AppExtendKt.setTextSpan(str, AppExtendKt.go(TuplesKt.to(23, 31), AppExtendKt.toStyleSpan(1)), AppExtendKt.go(TuplesKt.to(23, 31), AppExtendKt.toForegroundColorSpan("#FF333333")), AppExtendKt.go(TuplesKt.to(31, 33), AppExtendKt.toForegroundColorSpan("#FFFF0707")));
        }
        aiSportReportActivity.massage = str2;
        dialog = this.this$0.getDialog();
        AISportPermissionsDialog.Builder canceledOnTouchOutside = dialog.setCanceledOnTouchOutside(false);
        charSequence = this.this$0.massage;
        AISportPermissionsDialog.Builder message = canceledOnTouchOutside.setMessage(charSequence);
        final AiSportReportActivity aiSportReportActivity2 = this.this$0;
        message.setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.ai.AiSportReportActivity$initPermissionsAndUI$1.1
            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
            public void onCancel(@Nullable BaseDialog baseDialog) {
                MessageDialog.OnListener.DefaultImpls.onCancel(this, baseDialog);
            }

            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
            public void onConfirm(@Nullable BaseDialog dialog2) {
                ActivityAiSportReportBinding binding;
                ActivityAiSportReportBinding binding2;
                AiSportReportActivity.this.isAuto = true;
                binding = AiSportReportActivity.this.getBinding();
                binding.tvShare.callOnClick();
                if (dialog2 != null) {
                    dialog2.dismiss();
                }
                binding2 = AiSportReportActivity.this.getBinding();
                binding2.tvShare.setText("上传中…");
            }
        }).show();
    }
}
