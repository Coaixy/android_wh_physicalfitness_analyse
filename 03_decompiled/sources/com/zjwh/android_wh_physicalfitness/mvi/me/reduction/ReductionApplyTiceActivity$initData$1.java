package com.zjwh.android_wh_physicalfitness.mvi.me.reduction;

import android.content.Intent;
import android.widget.TextView;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityReductionApplyTiceBinding;
import com.zjwh.android_wh_physicalfitness.entity.tice.PhysicalCurrentModel;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.utils.ViewExtKt;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/me/reduction/ReductionApplyTiceActivity$initData$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "Lcom/zjwh/android_wh_physicalfitness/entity/tice/PhysicalCurrentModel;", "onError", "", "code", "", "message", "", "data", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReductionApplyTiceActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReductionApplyTiceActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/reduction/ReductionApplyTiceActivity$initData$1\n+ 2 AppExtend.kt\ncom/zjwh/android_wh_physicalfitness/utils/AppExtendKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,354:1\n325#2,4:355\n329#2,11:360\n340#2,2:372\n325#2,4:374\n329#2,11:379\n340#2,2:391\n325#2,4:393\n329#2,11:398\n340#2,2:410\n13309#3:359\n13310#3:371\n13309#3:378\n13310#3:390\n13309#3:397\n13310#3:409\n*S KotlinDebug\n*F\n+ 1 ReductionApplyTiceActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/reduction/ReductionApplyTiceActivity$initData$1\n*L\n87#1:355,4\n87#1:360,11\n87#1:372,2\n92#1:374,4\n92#1:379,11\n92#1:391,2\n97#1:393,4\n97#1:398,11\n97#1:410,2\n87#1:359\n87#1:371\n92#1:378\n92#1:390\n97#1:397\n97#1:409\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ReductionApplyTiceActivity$initData$1 implements HttpCallback<PhysicalCurrentModel> {
    final /* synthetic */ ReductionApplyTiceActivity this$0;

    public ReductionApplyTiceActivity$initData$1(ReductionApplyTiceActivity reductionApplyTiceActivity) {
        this.this$0 = reductionApplyTiceActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
        ToastUtil toastUtil = ToastUtil.INSTANCE;
        if (message == null) {
            message = "获取体测信息失败";
        }
        toastUtil.showToast(message);
        this.this$0.showComplete();
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        HttpCallback.DefaultImpls.onFinished(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable PhysicalCurrentModel result) {
        Unit unit;
        ActivityReductionApplyTiceBinding binding;
        if (result != null) {
            ReductionApplyTiceActivity reductionApplyTiceActivity = this.this$0;
            int status = result.getStatus();
            if (status == 1) {
                reductionApplyTiceActivity.startActivity(new Intent(reductionApplyTiceActivity, (Class<?>) ReductionCommitRecordTiceListActivity.class));
                reductionApplyTiceActivity.finish();
                return;
            }
            if (status == 2) {
                reductionApplyTiceActivity.startActivity(new Intent(reductionApplyTiceActivity, (Class<?>) ReductionCommitRecordTiceListActivity.class));
                reductionApplyTiceActivity.finish();
                return;
            }
            if (status == 3) {
                StatusLayout statusLayout = reductionApplyTiceActivity.getStatusLayout();
                if (statusLayout != null) {
                    ViewExtKt.gone(statusLayout);
                }
                binding = reductionApplyTiceActivity.getBinding();
                TextView noData = binding.noData;
                Intrinsics.checkNotNullExpressionValue(noData, "noData");
                ViewExtKt.visible(noData);
                return;
            }
            if (status == 4) {
                reductionApplyTiceActivity.startActivity(new Intent(reductionApplyTiceActivity, (Class<?>) ReductionCommitRecordTiceListActivity.class));
                reductionApplyTiceActivity.finish();
                return;
            } else {
                reductionApplyTiceActivity.physicalId = result.getId();
                reductionApplyTiceActivity.setupPhysicalTestProjects(result.getScore());
                reductionApplyTiceActivity.showComplete();
                unit = Unit.INSTANCE;
            }
        } else {
            unit = null;
        }
        if (unit == null) {
            ReductionApplyTiceActivity reductionApplyTiceActivity2 = this.this$0;
            ToastUtil.INSTANCE.showToast("未获取到体测信息");
            reductionApplyTiceActivity2.showComplete();
        }
    }
}
