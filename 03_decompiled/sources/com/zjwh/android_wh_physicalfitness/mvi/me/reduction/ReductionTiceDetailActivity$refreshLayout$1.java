package com.zjwh.android_wh_physicalfitness.mvi.me.reduction;

import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityReductionDetailTiceBinding;
import com.zjwh.android_wh_physicalfitness.entity.reduction.PhysicalFreeTestApplyDetailModel;
import com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.ReductionTiceDetailViewModel;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import com.zjwh.android_wh_physicalfitness.utils.ViewExtKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/zjwh/android_wh_physicalfitness/entity/reduction/PhysicalFreeTestApplyDetailModel;", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ReductionTiceDetailActivity$refreshLayout$1 extends Lambda implements Function1<PhysicalFreeTestApplyDetailModel, Unit> {
    final /* synthetic */ ReductionTiceDetailActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReductionTiceDetailActivity$refreshLayout$1(ReductionTiceDetailActivity reductionTiceDetailActivity) {
        super(1);
        this.this$0 = reductionTiceDetailActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PhysicalFreeTestApplyDetailModel physicalFreeTestApplyDetailModel) {
        invoke2(physicalFreeTestApplyDetailModel);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull PhysicalFreeTestApplyDetailModel requestDetailData) {
        ActivityReductionDetailTiceBinding binding;
        ActivityReductionDetailTiceBinding binding2;
        ActivityReductionDetailTiceBinding binding3;
        ActivityReductionDetailTiceBinding binding4;
        ActivityReductionDetailTiceBinding binding5;
        ActivityReductionDetailTiceBinding binding6;
        ActivityReductionDetailTiceBinding binding7;
        ActivityReductionDetailTiceBinding binding8;
        ActivityReductionDetailTiceBinding binding9;
        ActivityReductionDetailTiceBinding binding10;
        ActivityReductionDetailTiceBinding binding11;
        ActivityReductionDetailTiceBinding binding12;
        ActivityReductionDetailTiceBinding binding13;
        ReductionTiceDetailViewModel viewModel;
        ActivityReductionDetailTiceBinding binding14;
        ActivityReductionDetailTiceBinding binding15;
        ActivityReductionDetailTiceBinding binding16;
        ActivityReductionDetailTiceBinding binding17;
        ActivityReductionDetailTiceBinding binding18;
        ActivityReductionDetailTiceBinding binding19;
        ActivityReductionDetailTiceBinding binding20;
        ActivityReductionDetailTiceBinding binding21;
        ActivityReductionDetailTiceBinding binding22;
        ActivityReductionDetailTiceBinding binding23;
        ActivityReductionDetailTiceBinding binding24;
        ActivityReductionDetailTiceBinding binding25;
        ActivityReductionDetailTiceBinding binding26;
        ActivityReductionDetailTiceBinding binding27;
        ActivityReductionDetailTiceBinding binding28;
        ActivityReductionDetailTiceBinding binding29;
        ActivityReductionDetailTiceBinding binding30;
        ActivityReductionDetailTiceBinding binding31;
        Intrinsics.checkNotNullParameter(requestDetailData, "$this$requestDetailData");
        binding = this.this$0.getBinding();
        binding.tvTitleReason.setText("原因：" + requestDetailData.getReason());
        this.this$0.getAdapter().setNewInstance(requestDetailData.adapterData());
        binding2 = this.this$0.getBinding();
        TextView textView = binding2.tvRevertDate;
        DateUtil dateUtil = DateUtil.INSTANCE;
        textView.setText(dateUtil.dateFormat("yyyy-MM-dd HH:mm:ss", requestDetailData.getCreateTime()));
        int status = requestDetailData.getStatus();
        if (status == 0) {
            binding3 = this.this$0.getBinding();
            binding3.ivNode1.setImageResource(R.drawable.ic_check_circle_color_primary);
            binding4 = this.this$0.getBinding();
            binding4.tvNode2.setText("老师审核");
            binding5 = this.this$0.getBinding();
            ConstraintLayout feedBackContainer = binding5.feedBackContainer;
            Intrinsics.checkNotNullExpressionValue(feedBackContainer, "feedBackContainer");
            ViewExtKt.gone(feedBackContainer);
            ReductionTiceDetailActivity reductionTiceDetailActivity = this.this$0;
            binding6 = reductionTiceDetailActivity.getBinding();
            reductionTiceDetailActivity.btnActionWithDraw(binding6);
            return;
        }
        if (status == 1) {
            binding7 = this.this$0.getBinding();
            ConstraintLayout feedBackContainer2 = binding7.feedBackContainer;
            Intrinsics.checkNotNullExpressionValue(feedBackContainer2, "feedBackContainer");
            ViewExtKt.visible(feedBackContainer2);
            binding8 = this.this$0.getBinding();
            binding8.tvNode2.setText("老师已同意");
            binding9 = this.this$0.getBinding();
            binding9.tvNode2.setTextColor(ContextCompat.getColor(this.this$0, R.color.color_primary));
            binding10 = this.this$0.getBinding();
            binding10.vLine1.setBackgroundColor(ContextCompat.getColor(this.this$0, R.color.color_primary));
            binding11 = this.this$0.getBinding();
            binding11.ivNode1.setImageResource(R.drawable.bg_button_agree);
            binding12 = this.this$0.getBinding();
            binding12.ivNode2.setImageResource(R.drawable.ic_check_circle_color_primary);
            binding13 = this.this$0.getBinding();
            TextView textView2 = binding13.tvTitle;
            viewModel = this.this$0.getViewModel();
            textView2.setText(viewModel.getPhysicalName());
            binding14 = this.this$0.getBinding();
            binding14.tvStatus.setTextColor(ContextCompat.getColor(this.this$0, R.color.color_primary));
            binding15 = this.this$0.getBinding();
            binding15.tvStatus.setText("同意");
            binding16 = this.this$0.getBinding();
            binding16.tvStatus.setBackgroundResource(R.drawable.shape_color_primary_alpha_small);
            binding17 = this.this$0.getBinding();
            binding17.tvContent2.setText(requestDetailData.getTestNameTypeDesc());
            binding18 = this.this$0.getBinding();
            binding18.tvApplicationDate.setText(dateUtil.dateFormat("yyyy-MM-dd HH:mm:ss", requestDetailData.getReviewTime()));
            return;
        }
        if (status != 2) {
            if (status != 3) {
                return;
            }
            binding30 = this.this$0.getBinding();
            ConstraintLayout feedBackContainer3 = binding30.feedBackContainer;
            Intrinsics.checkNotNullExpressionValue(feedBackContainer3, "feedBackContainer");
            ViewExtKt.gone(feedBackContainer3);
            ReductionTiceDetailActivity reductionTiceDetailActivity2 = this.this$0;
            binding31 = reductionTiceDetailActivity2.getBinding();
            reductionTiceDetailActivity2.alreadyDrawStatus(binding31, requestDetailData.getCreateTime());
            return;
        }
        binding19 = this.this$0.getBinding();
        ConstraintLayout feedBackContainer4 = binding19.feedBackContainer;
        Intrinsics.checkNotNullExpressionValue(feedBackContainer4, "feedBackContainer");
        ViewExtKt.visible(feedBackContainer4);
        binding20 = this.this$0.getBinding();
        binding20.tvNode2.setText("老师已拒绝");
        binding21 = this.this$0.getBinding();
        binding21.tvStatus.setText("拒绝");
        binding22 = this.this$0.getBinding();
        binding22.tvNode2.setTextColor(ContextCompat.getColor(this.this$0, R.color.color_warning));
        binding23 = this.this$0.getBinding();
        binding23.tvStatus.setTextColor(ContextCompat.getColor(this.this$0, R.color.color_warning));
        binding24 = this.this$0.getBinding();
        binding24.tvStatus.setBackgroundResource(R.drawable.shape_color_warning_weak_small);
        binding25 = this.this$0.getBinding();
        binding25.ivNode1.setImageResource(R.drawable.bg_button_agree);
        binding26 = this.this$0.getBinding();
        binding26.ivNode2.setImageResource(R.drawable.shape_red_radius);
        binding27 = this.this$0.getBinding();
        binding27.tvTitle.setText("拒绝原因");
        binding28 = this.this$0.getBinding();
        TextView textView3 = binding28.tvContent2;
        String reviewReason = requestDetailData.getReviewReason();
        if (reviewReason == null) {
            reviewReason = "";
        }
        textView3.setText(reviewReason);
        binding29 = this.this$0.getBinding();
        binding29.tvApplicationDate.setText(dateUtil.dateFormat("yyyy-MM-dd HH:mm:ss", requestDetailData.getReviewTime()));
    }
}
