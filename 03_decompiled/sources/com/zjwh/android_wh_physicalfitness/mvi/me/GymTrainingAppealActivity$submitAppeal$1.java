package com.zjwh.android_wh_physicalfitness.mvi.me;

import androidx.lifecycle.LifecycleOwnerKt;
import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityGymTrainingAppealBinding;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.DiscoveryApiManager;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "uploadedImages", "", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class GymTrainingAppealActivity$submitAppeal$1 extends Lambda implements Function1<List<? extends String>, Unit> {
    final /* synthetic */ String $appealReason;
    final /* synthetic */ GymTrainingAppealActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GymTrainingAppealActivity$submitAppeal$1(GymTrainingAppealActivity gymTrainingAppealActivity, String str) {
        super(1);
        this.this$0 = gymTrainingAppealActivity;
        this.$appealReason = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends String> list) {
        invoke2((List<String>) list);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull List<String> uploadedImages) {
        int i;
        Intrinsics.checkNotNullParameter(uploadedImages, "uploadedImages");
        DiscoveryApiManager discoveryApiManager = DiscoveryApiManager.INSTANCE;
        i = this.this$0.recordId;
        String str = this.$appealReason;
        final GymTrainingAppealActivity gymTrainingAppealActivity = this.this$0;
        FlowKt.launchIn(discoveryApiManager.submitGymTrainingAppeal(i, str, uploadedImages, new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.GymTrainingAppealActivity$submitAppeal$1.1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                ActivityGymTrainingAppealBinding binding;
                binding = GymTrainingAppealActivity.this.getBinding();
                binding.btnSubmit.setEnabled(true);
                if (message == null) {
                    message = "提交失败，请重试";
                }
                ToastUtil.showSuccessToast(message, false);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
                ToastUtil.showSuccessToast("申诉提交成功", true);
                GymTrainingAppealActivity.this.finish();
            }
        }), LifecycleOwnerKt.getLifecycleScope(this.this$0));
    }
}
