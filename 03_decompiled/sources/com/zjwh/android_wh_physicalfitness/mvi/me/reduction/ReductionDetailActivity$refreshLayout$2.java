package com.zjwh.android_wh_physicalfitness.mvi.me.reduction;

import android.view.ViewGroup;
import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.ReductionAdapter;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityReductionDetailBinding;
import com.zjwh.android_wh_physicalfitness.databinding.ReductionItemTemplateBinding;
import com.zjwh.android_wh_physicalfitness.databinding.ReductionLeaderAgreeTemplateBinding;
import com.zjwh.android_wh_physicalfitness.databinding.ReductionRefuseTemplateBinding;
import com.zjwh.android_wh_physicalfitness.entity.reduction.ReductionDetail;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/zjwh/android_wh_physicalfitness/entity/reduction/ReductionDetail;", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ReductionDetailActivity$refreshLayout$2 extends Lambda implements Function1<ReductionDetail, Unit> {
    final /* synthetic */ ReductionAdapter $adapter;
    final /* synthetic */ ActivityReductionDetailBinding $binding;
    final /* synthetic */ ReductionDetailActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReductionDetailActivity$refreshLayout$2(ActivityReductionDetailBinding activityReductionDetailBinding, ReductionAdapter reductionAdapter, ReductionDetailActivity reductionDetailActivity) {
        super(1);
        this.$binding = activityReductionDetailBinding;
        this.$adapter = reductionAdapter;
        this.this$0 = reductionDetailActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ReductionDetail reductionDetail) {
        invoke2(reductionDetail);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull ReductionDetail requestDetailData) {
        Intrinsics.checkNotNullParameter(requestDetailData, "$this$requestDetailData");
        ActivityReductionDetailBinding activityReductionDetailBinding = this.$binding;
        ReductionAdapter reductionAdapter = this.$adapter;
        ReductionDetailActivity reductionDetailActivity = this.this$0;
        activityReductionDetailBinding.tvTitleReason.setText("原因：" + requestDetailData.getReason());
        activityReductionDetailBinding.tvNode2.setText(requestDetailData.getManagerName() + "老师\n审核中");
        reductionAdapter.setNewInstance(requestDetailData.adapterData());
        if (requestDetailData.getStatus() == 1) {
            reductionDetailActivity.btnActionWithDraw(activityReductionDetailBinding);
        }
        reductionDetailActivity.progressStatus(activityReductionDetailBinding, requestDetailData.getManagerName(), requestDetailData.covertUiProgressStatus());
        if (requestDetailData.getStatus() == 4) {
            reductionDetailActivity.alreadyDrawStatus(activityReductionDetailBinding, requestDetailData.timeFormat(requestDetailData.getBackTime()));
        }
        if (requestDetailData.getStatus() == -1) {
            ReductionRefuseTemplateBinding bind = ReductionRefuseTemplateBinding.bind(reductionDetailActivity.getLayoutInflater().inflate(R.layout.reduction_refuse_template, (ViewGroup) null));
            bind.tvContent1.setText("领导审核：");
            bind.tvApplicationDate.setText(requestDetailData.timeFormat(requestDetailData.getAdminApproveTime()));
            bind.tvContent2.setText(requestDetailData.getAdminApproveRemark());
            activityReductionDetailBinding.feedBackContainer.addView(bind.getRoot());
        }
        if (requestDetailData.getStatus() == 3) {
            ReductionLeaderAgreeTemplateBinding bind2 = ReductionLeaderAgreeTemplateBinding.bind(reductionDetailActivity.getLayoutInflater().inflate(R.layout.reduction_leader_agree_template, (ViewGroup) null));
            bind2.tvApplicationDate.setText(requestDetailData.timeFormat(requestDetailData.getAdminApproveTime()));
            activityReductionDetailBinding.feedBackContainer.addView(bind2.getRoot());
        }
        if (requestDetailData.getStatus() == 5 || requestDetailData.getStatus() == -1 || requestDetailData.getStatus() == 3) {
            ReductionItemTemplateBinding bind3 = ReductionItemTemplateBinding.bind(reductionDetailActivity.getLayoutInflater().inflate(R.layout.reduction_item_template, (ViewGroup) null));
            bind3.tvContent1.setText("教师审核：");
            bind3.tvApplicationDate.setText(requestDetailData.timeFormat(requestDetailData.getCreateTime()));
            bind3.tvSemester.setText(requestDetailData.getSemeterName());
            bind3.tvMorningRun.setVisibility(requestDetailData.isShowMorningRun() ? 0 : 8);
            if (requestDetailData.isShowMorningRun()) {
                bind3.tvMorningRun.setText(requestDetailData.morningRunDesTeacher());
            }
            bind3.tvKewaiRun.setVisibility(requestDetailData.isShowOutRun() ? 0 : 8);
            if (requestDetailData.isShowOutRun()) {
                bind3.tvKewaiRun.setText(requestDetailData.outRunDesTeacher());
            }
            bind3.tvIndoorRun.setVisibility(requestDetailData.isShowIndoorReduced() ? 0 : 8);
            if (requestDetailData.isShowIndoorReduced()) {
                bind3.tvIndoorRun.setText(requestDetailData.indoorReducedDesTeacher());
            }
            bind3.ivGree.setVisibility(0);
            activityReductionDetailBinding.feedBackContainer.addView(bind3.getRoot());
        }
        if (requestDetailData.getStatus() == -2) {
            ReductionRefuseTemplateBinding bind4 = ReductionRefuseTemplateBinding.bind(reductionDetailActivity.getLayoutInflater().inflate(R.layout.reduction_refuse_template, (ViewGroup) null));
            bind4.tvContent1.setText("教师审核：");
            bind4.tvApplicationDate.setText(requestDetailData.timeFormat(requestDetailData.getMidApproveTime()));
            bind4.tvContent2.setText(requestDetailData.getMidApproveRemark());
            activityReductionDetailBinding.feedBackContainer.addView(bind4.getRoot());
        }
        ReductionItemTemplateBinding bind5 = ReductionItemTemplateBinding.bind(reductionDetailActivity.getLayoutInflater().inflate(R.layout.reduction_item_template, (ViewGroup) null));
        bind5.tvContent1.setText("申请内容：");
        bind5.tvApplicationDate.setText(requestDetailData.timeFormat(requestDetailData.getCreateTime()));
        bind5.tvSemester.setText(requestDetailData.getSemeterName());
        bind5.tvMorningRun.setVisibility(requestDetailData.isShowMorningRun() ? 0 : 8);
        if (requestDetailData.isShowMorningRun()) {
            bind5.tvMorningRun.setText(requestDetailData.morningRunDes());
        }
        bind5.tvKewaiRun.setVisibility(requestDetailData.isShowOutRun() ? 0 : 8);
        if (requestDetailData.isShowOutRun()) {
            bind5.tvKewaiRun.setText(requestDetailData.outRunDes());
        }
        bind5.tvIndoorRun.setVisibility(requestDetailData.isShowIndoorReduced() ? 0 : 8);
        if (requestDetailData.isShowIndoorReduced()) {
            bind5.tvIndoorRun.setText(requestDetailData.indoorReducedDes());
        }
        activityReductionDetailBinding.feedBackContainer.addView(bind5.getRoot());
    }
}
