package com.zjwh.android_wh_physicalfitness.mvi.ai;

import android.widget.TextView;
import androidx.lifecycle.LifecycleOwnerKt;
import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.databinding.ActivitySportClockBinding;
import com.zjwh.android_wh_physicalfitness.entity.ai.AiConfig;
import com.zjwh.android_wh_physicalfitness.entity.ai.SportRecord;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lkotlinx/coroutines/Job;", "data1", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/SportRecord;", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SportClockActivity$requestAiList$request2$1 extends Lambda implements Function1<SportRecord, Job> {
    final /* synthetic */ String $dateFormat1;
    final /* synthetic */ boolean $today;
    final /* synthetic */ SportClockActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportClockActivity$requestAiList$request2$1(SportClockActivity sportClockActivity, String str, boolean z) {
        super(1);
        this.this$0 = sportClockActivity;
        this.$dateFormat1 = str;
        this.$today = z;
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final Job invoke(@NotNull final SportRecord data1) {
        Intrinsics.checkNotNullParameter(data1, "data1");
        CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
        long longExtra = this.this$0.getIntent().getLongExtra("intentKeyTaskId", 0L);
        String str = this.$dateFormat1;
        final SportClockActivity sportClockActivity = this.this$0;
        final boolean z = this.$today;
        return FlowKt.launchIn(commonApiManager.getAISportConfig(longExtra, str, new HttpCallback<AiConfig>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.ai.SportClockActivity$requestAiList$request2$1.1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable AiConfig result) {
                ActivitySportClockBinding binding;
                ActivitySportClockBinding binding2;
                ActivitySportClockBinding binding3;
                Unit unit;
                ActivitySportClockBinding binding4;
                ActivitySportClockBinding binding5;
                ActivitySportClockBinding binding6;
                ActivitySportClockBinding binding7;
                ActivitySportClockBinding binding8;
                ActivitySportClockBinding binding9;
                ActivitySportClockBinding binding10;
                ActivitySportClockBinding binding11;
                ActivitySportClockBinding binding12;
                ActivitySportClockBinding binding13;
                ActivitySportClockBinding binding14;
                ActivitySportClockBinding binding15;
                binding = SportClockActivity.this.getBinding();
                binding.tvNeedCompleteToday.setVisibility(((Number) AppExtendKt.go(TuplesKt.to(0, 4), z && data1.isNotStandard())).intValue());
                binding2 = SportClockActivity.this.getBinding();
                TextView textView = binding2.sportStatus;
                Pair pair = TuplesKt.to(0, 4);
                binding3 = SportClockActivity.this.getBinding();
                textView.setVisibility(((Number) AppExtendKt.go(pair, binding3.tvNeedCompleteToday.getVisibility() == 4)).intValue());
                if (result != null) {
                    SportRecord sportRecord = data1;
                    SportClockActivity sportClockActivity2 = SportClockActivity.this;
                    String valueOf = String.valueOf(sportRecord.needCompleteNumber());
                    if (result.getReductionConfig() != null) {
                        String convertDouble2 = UserManager.getInstance().getUserInfo().getSex() == 1 ? result.getReductionConfig().isKM() ? Utils.convertDouble2(result.getReductionConfig().getBoyReductionNum() / 1000.0d) : String.valueOf(result.getReductionConfig().getBoyReductionNum()) : result.getReductionConfig().isKM() ? Utils.convertDouble2(result.getReductionConfig().getGirlReductionNum() / 1000.0d) : String.valueOf(result.getReductionConfig().getGirlReductionNum());
                        binding12 = sportClockActivity2.getBinding();
                        TextView tvNeedCompleteToday = binding12.tvNeedCompleteToday;
                        Intrinsics.checkNotNullExpressionValue(tvNeedCompleteToday, "tvNeedCompleteToday");
                        Intrinsics.checkNotNull(convertDouble2);
                        sportClockActivity2.setNeedCompleteStyle2(tvNeedCompleteToday, valueOf, convertDouble2, result.getReductionConfig().getModelType(), result.getReductionConfig().getType());
                        binding13 = sportClockActivity2.getBinding();
                        binding13.sportStatus.setText((CharSequence) AppExtendKt.go(TuplesKt.to("未完成 " + sportRecord.toDayStand() + "/" + sportRecord.getGoalSportCount() + ",完成可减免" + convertDouble2 + (result.getReductionConfig().isKM() ? "公里" : "次") + (result.getReductionConfig().getType() == 1 ? "晨跑" : "课外跑"), "已完成,减免" + convertDouble2 + (result.getReductionConfig().isKM() ? "公里" : "次") + (result.getReductionConfig().getType() == 1 ? "晨跑" : "课外跑")), sportRecord.isNotStandard()));
                        binding14 = sportClockActivity2.getBinding();
                        binding14.sportStatus.setBackgroundResource(((Number) AppExtendKt.go(TuplesKt.to(Integer.valueOf(R.drawable.res_shape_circular_gray), Integer.valueOf(R.drawable.res_shape_circular_orange)), sportRecord.isNotStandard())).intValue());
                        binding15 = sportClockActivity2.getBinding();
                        binding15.flBottomContainer.setVisibility(0);
                    } else {
                        binding8 = sportClockActivity2.getBinding();
                        TextView tvNeedCompleteToday2 = binding8.tvNeedCompleteToday;
                        Intrinsics.checkNotNullExpressionValue(tvNeedCompleteToday2, "tvNeedCompleteToday");
                        sportClockActivity2.setNeedCompleteStyle(tvNeedCompleteToday2, String.valueOf(sportRecord.needCompleteNumber()));
                        binding9 = sportClockActivity2.getBinding();
                        binding9.sportStatus.setText((CharSequence) AppExtendKt.go(TuplesKt.to("未完成 " + sportRecord.toDayStand() + "/" + sportRecord.getGoalSportCount(), "已完成"), sportRecord.isNotStandard()));
                        binding10 = sportClockActivity2.getBinding();
                        binding10.sportStatus.setBackgroundResource(((Number) AppExtendKt.go(TuplesKt.to(Integer.valueOf(R.drawable.res_shape_circular_gray), Integer.valueOf(R.drawable.res_shape_circular_orange)), sportRecord.isNotStandard())).intValue());
                        binding11 = sportClockActivity2.getBinding();
                        binding11.flBottomContainer.setVisibility(0);
                    }
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    SportClockActivity sportClockActivity3 = SportClockActivity.this;
                    SportRecord sportRecord2 = data1;
                    binding4 = sportClockActivity3.getBinding();
                    TextView tvNeedCompleteToday3 = binding4.tvNeedCompleteToday;
                    Intrinsics.checkNotNullExpressionValue(tvNeedCompleteToday3, "tvNeedCompleteToday");
                    sportClockActivity3.setNeedCompleteStyle(tvNeedCompleteToday3, String.valueOf(sportRecord2.needCompleteNumber()));
                    binding5 = sportClockActivity3.getBinding();
                    binding5.sportStatus.setText((CharSequence) AppExtendKt.go(TuplesKt.to("未完成 " + sportRecord2.toDayStand() + "/" + sportRecord2.getGoalSportCount(), "已完成"), sportRecord2.isNotStandard()));
                    binding6 = sportClockActivity3.getBinding();
                    binding6.sportStatus.setBackgroundResource(((Number) AppExtendKt.go(TuplesKt.to(Integer.valueOf(R.drawable.res_shape_circular_gray), Integer.valueOf(R.drawable.res_shape_circular_orange)), sportRecord2.isNotStandard())).intValue());
                    binding7 = sportClockActivity3.getBinding();
                    binding7.flBottomContainer.setVisibility(0);
                }
            }
        }), LifecycleOwnerKt.getLifecycleScope(this.this$0));
    }
}
