package com.zjwh.android_wh_physicalfitness.mvi.setting;

import com.zjwh.android_wh_physicalfitness.databinding.ActivityStatisticsSettingBinding;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.DataStoreUtils;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\t\u001a\u00020\u0004H\u0016J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/setting/StatisticsSettingActivity$updateSmsSwitch$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "", "onError", "", "code", "", "message", "data", "onFinished", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class StatisticsSettingActivity$updateSmsSwitch$1 implements HttpCallback<String> {
    final /* synthetic */ boolean $isOpen;
    final /* synthetic */ StatisticsSettingActivity this$0;

    public StatisticsSettingActivity$updateSmsSwitch$1(boolean z, StatisticsSettingActivity statisticsSettingActivity) {
        this.$isOpen = z;
        this.this$0 = statisticsSettingActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        ActivityStatisticsSettingBinding binding;
        HttpCallback.DefaultImpls.onFinished(this);
        binding = this.this$0.getBinding();
        binding.swMarketingService.setEnabled(true);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable String result) {
        ActivityStatisticsSettingBinding binding;
        if (result != null) {
            boolean z = this.$isOpen;
            StatisticsSettingActivity statisticsSettingActivity = this.this$0;
            DataStoreUtils.INSTANCE.putSyncData("sms_open", Boolean.valueOf(z));
            binding = statisticsSettingActivity.getBinding();
            binding.swMarketingService.setChecked(z);
            statisticsSettingActivity.smsIsOpen = z;
        }
        AppExtendKt.log("结果" + result);
    }
}
