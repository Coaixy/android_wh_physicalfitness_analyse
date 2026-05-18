package com.zjwh.android_wh_physicalfitness.mvi.me.reduction;

import android.widget.TextView;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityReductionCommitRecordTiceListBinding;
import com.zjwh.android_wh_physicalfitness.entity.tice.PhysicalCurrentModel;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.utils.ViewExtKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/me/reduction/ReductionCommitRecordTiceListActivity$initData$2", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "Lcom/zjwh/android_wh_physicalfitness/entity/tice/PhysicalCurrentModel;", "onError", "", "code", "", "message", "", "data", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ReductionCommitRecordTiceListActivity$initData$2 implements HttpCallback<PhysicalCurrentModel> {
    final /* synthetic */ ReductionCommitRecordTiceListActivity this$0;

    public ReductionCommitRecordTiceListActivity$initData$2(ReductionCommitRecordTiceListActivity reductionCommitRecordTiceListActivity) {
        this.this$0 = reductionCommitRecordTiceListActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        HttpCallback.DefaultImpls.onFinished(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable PhysicalCurrentModel result) {
        ActivityReductionCommitRecordTiceListBinding binding;
        ActivityReductionCommitRecordTiceListBinding binding2;
        ActivityReductionCommitRecordTiceListBinding binding3;
        ActivityReductionCommitRecordTiceListBinding binding4;
        ActivityReductionCommitRecordTiceListBinding binding5;
        ActivityReductionCommitRecordTiceListBinding binding6;
        ActivityReductionCommitRecordTiceListBinding binding7;
        ActivityReductionCommitRecordTiceListBinding binding8;
        ActivityReductionCommitRecordTiceListBinding binding9;
        if (result != null) {
            ReductionCommitRecordTiceListActivity reductionCommitRecordTiceListActivity = this.this$0;
            int status = result.getStatus();
            if (status == 1) {
                binding = reductionCommitRecordTiceListActivity.getBinding();
                binding.tvUnderReview.setText("不在学期内");
                binding2 = reductionCommitRecordTiceListActivity.getBinding();
                TextView tvUnderReview = binding2.tvUnderReview;
                Intrinsics.checkNotNullExpressionValue(tvUnderReview, "tvUnderReview");
                ViewExtKt.visible(tvUnderReview);
                return;
            }
            if (status == 2) {
                binding3 = reductionCommitRecordTiceListActivity.getBinding();
                binding3.tvUnderReview.setText("没有选老师");
                binding4 = reductionCommitRecordTiceListActivity.getBinding();
                TextView tvUnderReview2 = binding4.tvUnderReview;
                Intrinsics.checkNotNullExpressionValue(tvUnderReview2, "tvUnderReview");
                ViewExtKt.visible(tvUnderReview2);
                return;
            }
            if (status == 3) {
                binding5 = reductionCommitRecordTiceListActivity.getBinding();
                binding5.tvUnderReview.setText("当前没有进行中的体测");
                binding6 = reductionCommitRecordTiceListActivity.getBinding();
                TextView tvUnderReview3 = binding6.tvUnderReview;
                Intrinsics.checkNotNullExpressionValue(tvUnderReview3, "tvUnderReview");
                ViewExtKt.visible(tvUnderReview3);
                return;
            }
            if (status != 4) {
                binding9 = reductionCommitRecordTiceListActivity.getBinding();
                TextView tvUnderReview4 = binding9.tvUnderReview;
                Intrinsics.checkNotNullExpressionValue(tvUnderReview4, "tvUnderReview");
                ViewExtKt.gone(tvUnderReview4);
                return;
            }
            binding7 = reductionCommitRecordTiceListActivity.getBinding();
            binding7.tvUnderReview.setText("有审核中的免测申请");
            binding8 = reductionCommitRecordTiceListActivity.getBinding();
            TextView tvUnderReview5 = binding8.tvUnderReview;
            Intrinsics.checkNotNullExpressionValue(tvUnderReview5, "tvUnderReview");
            ViewExtKt.visible(tvUnderReview5);
        }
    }
}
