package com.zjwh.android_wh_physicalfitness.mvi.home.plan;

import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.model.RunCalendarDetailModel;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.view.HeadersAnimView;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/home/plan/RunPlanDetailActivity$getCalendarDetail$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "Lcom/zjwh/android_wh_physicalfitness/model/RunCalendarDetailModel;", "onError", "", "code", "", "message", "", "data", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunPlanDetailActivity$getCalendarDetail$1 implements HttpCallback<RunCalendarDetailModel> {
    final /* synthetic */ RunPlanDetailActivity this$0;

    public RunPlanDetailActivity$getCalendarDetail$1(RunPlanDetailActivity runPlanDetailActivity) {
        this.this$0 = runPlanDetailActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        HttpCallback.DefaultImpls.onFinished(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable RunCalendarDetailModel result) {
        RunPlanDetailActivity.access$getBinding(this.this$0).hav.setCapacity(5);
        RunPlanDetailActivity.access$getBinding(this.this$0).hav.setViewPadding(0);
        RunPlanDetailActivity.access$getBinding(this.this$0).hav.setMarginLeftValue(AppExtendKt.getDp(14));
        if (result != null) {
            RunPlanDetailActivity runPlanDetailActivity = this.this$0;
            List<String> urls = result.getUrls();
            if (urls != null) {
                HeadersAnimView hav = RunPlanDetailActivity.access$getBinding(runPlanDetailActivity).hav;
                Intrinsics.checkNotNullExpressionValue(hav, "hav");
                HeadersAnimView.setData$default(hav, runPlanDetailActivity, CollectionsKt.toMutableList((Collection) urls), false, false, 12, null);
            }
            RunPlanDetailActivity.access$getBinding(runPlanDetailActivity).textView2.setText("与" + Integer.valueOf(result.getRunNumber()) + "人一起坚持");
        }
    }
}
