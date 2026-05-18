package com.zjwh.android_wh_physicalfitness.mvi.ai;

import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityAiSportReportBinding;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.view.dialog.AISportPermissionsDialog;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AiSportReportActivity$setBtnAction$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function0<Unit> $upLoad;
    final /* synthetic */ AiSportReportActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiSportReportActivity$setBtnAction$1(AiSportReportActivity aiSportReportActivity, Function0<Unit> function0) {
        super(0);
        this.this$0 = aiSportReportActivity;
        this.$upLoad = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        boolean z;
        CharSequence charSequence;
        if (!Utils.isNetworkConnected(this.this$0)) {
            AppExtendKt.toast(AppExtendKt.toResourceString(R.string.network_not_connected));
            return;
        }
        z = this.this$0.isAuto;
        if (z) {
            this.$upLoad.invoke();
            return;
        }
        AISportPermissionsDialog.Builder canceledOnTouchOutside = new AISportPermissionsDialog.Builder(this.this$0).setCanceledOnTouchOutside(false);
        charSequence = this.this$0.massage;
        AISportPermissionsDialog.Builder message = canceledOnTouchOutside.setMessage(charSequence);
        final Function0<Unit> function0 = this.$upLoad;
        final AiSportReportActivity aiSportReportActivity = this.this$0;
        message.setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.ai.AiSportReportActivity$setBtnAction$1.1
            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
            public void onCancel(@Nullable BaseDialog baseDialog) {
                MessageDialog.OnListener.DefaultImpls.onCancel(this, baseDialog);
            }

            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
            public void onConfirm(@Nullable BaseDialog dialog) {
                ActivityAiSportReportBinding binding;
                ActivityAiSportReportBinding binding2;
                ActivityAiSportReportBinding binding3;
                if (dialog != null) {
                    dialog.dismiss();
                }
                function0.invoke();
                binding = aiSportReportActivity.getBinding();
                binding.tvShare.setBackgroundResource(R.drawable.bg_button_agree);
                binding2 = aiSportReportActivity.getBinding();
                binding2.tvShare.setTextColor(aiSportReportActivity.getColor(R.color.color_system_alpha));
                binding3 = aiSportReportActivity.getBinding();
                binding3.tvShare.setText("上传中…");
            }
        }).show();
    }
}
