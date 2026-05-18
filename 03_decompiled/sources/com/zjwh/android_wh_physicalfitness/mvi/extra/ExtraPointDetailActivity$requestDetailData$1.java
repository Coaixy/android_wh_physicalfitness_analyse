package com.zjwh.android_wh_physicalfitness.mvi.extra;

import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.ReductionAdapter;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityExtraPointDetailBinding;
import com.zjwh.android_wh_physicalfitness.entity.extraPoint.ExtraPointDetailEntity;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.glide.GlideExtKt;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import com.zjwh.android_wh_physicalfitness.utils.ViewExtKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/extra/ExtraPointDetailActivity$requestDetailData$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "Lcom/zjwh/android_wh_physicalfitness/entity/extraPoint/ExtraPointDetailEntity;", "onError", "", "code", "", "message", "", "data", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExtraPointDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtraPointDetailActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/extra/ExtraPointDetailActivity$requestDetailData$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,207:1\n256#2,2:208\n256#2,2:210\n256#2,2:212\n256#2,2:214\n*S KotlinDebug\n*F\n+ 1 ExtraPointDetailActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/extra/ExtraPointDetailActivity$requestDetailData$1\n*L\n92#1:208,2\n94#1:210,2\n148#1:212,2\n154#1:214,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExtraPointDetailActivity$requestDetailData$1 implements HttpCallback<ExtraPointDetailEntity> {
    final /* synthetic */ ReductionAdapter $adapter;
    final /* synthetic */ ExtraPointDetailActivity this$0;

    public ExtraPointDetailActivity$requestDetailData$1(ExtraPointDetailActivity extraPointDetailActivity, ReductionAdapter reductionAdapter) {
        this.this$0 = extraPointDetailActivity;
        this.$adapter = reductionAdapter;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        HttpCallback.DefaultImpls.onFinished(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable ExtraPointDetailEntity result) {
        ActivityExtraPointDetailBinding binding;
        ActivityExtraPointDetailBinding binding2;
        ActivityExtraPointDetailBinding binding3;
        ActivityExtraPointDetailBinding binding4;
        String str;
        String str2;
        boolean z;
        ActivityExtraPointDetailBinding binding5;
        ActivityExtraPointDetailBinding binding6;
        ActivityExtraPointDetailBinding binding7;
        ActivityExtraPointDetailBinding binding8;
        ActivityExtraPointDetailBinding binding9;
        ActivityExtraPointDetailBinding binding10;
        ActivityExtraPointDetailBinding binding11;
        ActivityExtraPointDetailBinding binding12;
        ActivityExtraPointDetailBinding binding13;
        ActivityExtraPointDetailBinding binding14;
        ActivityExtraPointDetailBinding binding15;
        ActivityExtraPointDetailBinding binding16;
        ActivityExtraPointDetailBinding binding17;
        ActivityExtraPointDetailBinding binding18;
        ActivityExtraPointDetailBinding binding19;
        ActivityExtraPointDetailBinding binding20;
        ActivityExtraPointDetailBinding binding21;
        ActivityExtraPointDetailBinding binding22;
        ActivityExtraPointDetailBinding binding23;
        ActivityExtraPointDetailBinding binding24;
        ActivityExtraPointDetailBinding binding25;
        ActivityExtraPointDetailBinding binding26;
        ActivityExtraPointDetailBinding binding27;
        ActivityExtraPointDetailBinding binding28;
        ActivityExtraPointDetailBinding binding29;
        ActivityExtraPointDetailBinding binding30;
        ActivityExtraPointDetailBinding binding31;
        ActivityExtraPointDetailBinding binding32;
        ActivityExtraPointDetailBinding binding33;
        ActivityExtraPointDetailBinding binding34;
        ActivityExtraPointDetailBinding binding35;
        ActivityExtraPointDetailBinding binding36;
        ActivityExtraPointDetailBinding binding37;
        ActivityExtraPointDetailBinding binding38;
        ActivityExtraPointDetailBinding binding39;
        ActivityExtraPointDetailBinding binding40;
        ActivityExtraPointDetailBinding binding41;
        ActivityExtraPointDetailBinding binding42;
        ActivityExtraPointDetailBinding binding43;
        ActivityExtraPointDetailBinding binding44;
        ActivityExtraPointDetailBinding binding45;
        ActivityExtraPointDetailBinding binding46;
        ActivityExtraPointDetailBinding binding47;
        ActivityExtraPointDetailBinding binding48;
        if (result != null) {
            ExtraPointDetailActivity extraPointDetailActivity = this.this$0;
            ReductionAdapter reductionAdapter = this.$adapter;
            binding = extraPointDetailActivity.getBinding();
            TextView textView = binding.tvExtraTime;
            DateUtil dateUtil = DateUtil.INSTANCE;
            textView.setText(dateUtil.dateFormat("yyyy-MM-dd HH:mm:ss", result.getApplyTime()));
            String str3 = "学期：" + result.getSname();
            ForegroundColorSpan foregroundColorSpan = AppExtendKt.toForegroundColorSpan("#999999");
            binding2 = extraPointDetailActivity.getBinding();
            TextView tvSemester = binding2.tvSemester;
            Intrinsics.checkNotNullExpressionValue(tvSemester, "tvSemester");
            AppExtendKt.setTextSpan(tvSemester, str3, AppExtendKt.go(TuplesKt.to(0, 3), foregroundColorSpan));
            String str4 = "类型：" + result.getCategoryName();
            binding3 = extraPointDetailActivity.getBinding();
            TextView tvType = binding3.tvType;
            Intrinsics.checkNotNullExpressionValue(tvType, "tvType");
            AppExtendKt.setTextSpan(tvType, str4, AppExtendKt.go(TuplesKt.to(0, 3), foregroundColorSpan));
            String str5 = "备注：" + result.getApplyContent();
            binding4 = extraPointDetailActivity.getBinding();
            TextView tvTip = binding4.tvTip;
            Intrinsics.checkNotNullExpressionValue(tvTip, "tvTip");
            AppExtendKt.setTextSpan(tvTip, str5, AppExtendKt.go(TuplesKt.to(0, 3), foregroundColorSpan));
            reductionAdapter.setNewInstance(result.adapterData());
            if (result.getApplyStatus() == 1) {
                binding45 = extraPointDetailActivity.getBinding();
                View vLine1 = binding45.vLine1;
                Intrinsics.checkNotNullExpressionValue(vLine1, "vLine1");
                ViewExtKt.visible(vLine1);
                binding46 = extraPointDetailActivity.getBinding();
                ImageView ivNode2 = binding46.ivNode2;
                Intrinsics.checkNotNullExpressionValue(ivNode2, "ivNode2");
                ViewExtKt.visible(ivNode2);
                binding47 = extraPointDetailActivity.getBinding();
                ImageView ivNode22 = binding47.ivNode2;
                Intrinsics.checkNotNullExpressionValue(ivNode22, "ivNode2");
                GlideExtKt.loadEngine(ivNode22, Integer.valueOf(R.drawable.ic_point_detail_status)).load();
                binding48 = extraPointDetailActivity.getBinding();
                binding48.tvNode2.setText(result.getTeacherName() + "老师\n审核中");
            }
            if (result.getTeacherVerify() != null) {
                binding23 = extraPointDetailActivity.getBinding();
                FrameLayout teacherTitleLayout = binding23.teacherTitleLayout;
                Intrinsics.checkNotNullExpressionValue(teacherTitleLayout, "teacherTitleLayout");
                teacherTitleLayout.setVisibility(result.getTeacherVerify().getApplyStatus() == 2 || result.getTeacherVerify().getApplyStatus() == 3 ? 0 : 8);
                binding24 = extraPointDetailActivity.getBinding();
                LinearLayout teacherDataLayout = binding24.teacherDataLayout;
                Intrinsics.checkNotNullExpressionValue(teacherDataLayout, "teacherDataLayout");
                teacherDataLayout.setVisibility(result.getTeacherVerify().getApplyStatus() == 2 || result.getTeacherVerify().getApplyStatus() == 3 ? 0 : 8);
                binding25 = extraPointDetailActivity.getBinding();
                str = "分";
                binding25.teacherExtraTime.setText(dateUtil.dateFormat("yyyy-MM-dd HH:mm:ss", result.getTeacherVerify().getVerifyTime()));
                int applyStatus = result.getTeacherVerify().getApplyStatus();
                z = true;
                if (applyStatus == 1) {
                    str2 = "分数：";
                    binding26 = extraPointDetailActivity.getBinding();
                    View vLine12 = binding26.vLine1;
                    Intrinsics.checkNotNullExpressionValue(vLine12, "vLine1");
                    ViewExtKt.visible(vLine12);
                    binding27 = extraPointDetailActivity.getBinding();
                    ImageView ivNode23 = binding27.ivNode2;
                    Intrinsics.checkNotNullExpressionValue(ivNode23, "ivNode2");
                    ViewExtKt.visible(ivNode23);
                    binding28 = extraPointDetailActivity.getBinding();
                    ImageView ivNode24 = binding28.ivNode2;
                    Intrinsics.checkNotNullExpressionValue(ivNode24, "ivNode2");
                    GlideExtKt.loadEngine(ivNode24, Integer.valueOf(R.drawable.ic_point_detail_status)).load();
                    binding29 = extraPointDetailActivity.getBinding();
                    binding29.tvNode2.setText(result.getTeacherVerify().getVerifierName() + "老师\n审核中");
                } else if (applyStatus != 2) {
                    if (applyStatus != 3) {
                        binding43 = extraPointDetailActivity.getBinding();
                        ImageView ivNode25 = binding43.ivNode2;
                        Intrinsics.checkNotNullExpressionValue(ivNode25, "ivNode2");
                        ViewExtKt.gone(ivNode25);
                        binding44 = extraPointDetailActivity.getBinding();
                        View vLine13 = binding44.vLine1;
                        Intrinsics.checkNotNullExpressionValue(vLine13, "vLine1");
                        ViewExtKt.gone(vLine13);
                    } else {
                        binding36 = extraPointDetailActivity.getBinding();
                        View vLine14 = binding36.vLine1;
                        Intrinsics.checkNotNullExpressionValue(vLine14, "vLine1");
                        ViewExtKt.visible(vLine14);
                        binding37 = extraPointDetailActivity.getBinding();
                        ImageView ivNode26 = binding37.ivNode2;
                        Intrinsics.checkNotNullExpressionValue(ivNode26, "ivNode2");
                        ViewExtKt.visible(ivNode26);
                        binding38 = extraPointDetailActivity.getBinding();
                        ImageView ivNode27 = binding38.ivNode2;
                        Intrinsics.checkNotNullExpressionValue(ivNode27, "ivNode2");
                        GlideExtKt.loadEngine(ivNode27, Integer.valueOf(R.drawable.attendance_range_out)).load();
                        binding39 = extraPointDetailActivity.getBinding();
                        binding39.tvNode2.setText(result.getTeacherVerify().getVerifierName() + "老师\n已拒绝");
                        binding40 = extraPointDetailActivity.getBinding();
                        binding40.tvNode2.setTextColor(AppExtendKt.toResourceColor(R.color.color_warning));
                        String str6 = "拒绝原因\n " + result.getTeacherVerify().getVerifyContent();
                        binding41 = extraPointDetailActivity.getBinding();
                        TextView teacherData1 = binding41.teacherData1;
                        Intrinsics.checkNotNullExpressionValue(teacherData1, "teacherData1");
                        AppExtendKt.setTextSpan(teacherData1, str6, AppExtendKt.go(TuplesKt.to(0, 4), AppExtendKt.toForegroundColorSpan("#999999")));
                        binding42 = extraPointDetailActivity.getBinding();
                        LinearLayout bottomView = binding42.bottomView;
                        Intrinsics.checkNotNullExpressionValue(bottomView, "bottomView");
                        ViewExtKt.visible(bottomView);
                    }
                    str2 = "分数：";
                } else {
                    binding30 = extraPointDetailActivity.getBinding();
                    View vLine15 = binding30.vLine1;
                    Intrinsics.checkNotNullExpressionValue(vLine15, "vLine1");
                    ViewExtKt.visible(vLine15);
                    binding31 = extraPointDetailActivity.getBinding();
                    ImageView ivNode28 = binding31.ivNode2;
                    Intrinsics.checkNotNullExpressionValue(ivNode28, "ivNode2");
                    ViewExtKt.visible(ivNode28);
                    binding32 = extraPointDetailActivity.getBinding();
                    ImageView ivNode29 = binding32.ivNode2;
                    Intrinsics.checkNotNullExpressionValue(ivNode29, "ivNode2");
                    GlideExtKt.loadEngine(ivNode29, Integer.valueOf(R.drawable.attendance_range_in)).load();
                    binding33 = extraPointDetailActivity.getBinding();
                    binding33.tvNode2.setText(result.getTeacherVerify().getVerifierName() + "老师\n已同意");
                    binding34 = extraPointDetailActivity.getBinding();
                    TextView teacherData12 = binding34.teacherData1;
                    Intrinsics.checkNotNullExpressionValue(teacherData12, "teacherData1");
                    AppExtendKt.setTextSpan(teacherData12, str3, AppExtendKt.go(TuplesKt.to(0, 3), foregroundColorSpan));
                    int point = result.getTeacherVerify().getPoint();
                    StringBuilder sb = new StringBuilder();
                    str2 = "分数：";
                    sb.append(str2);
                    sb.append(point);
                    sb.append(str);
                    String sb2 = sb.toString();
                    binding35 = extraPointDetailActivity.getBinding();
                    TextView teacherData2 = binding35.teacherData2;
                    Intrinsics.checkNotNullExpressionValue(teacherData2, "teacherData2");
                    AppExtendKt.setTextSpan(teacherData2, sb2, AppExtendKt.go(TuplesKt.to(0, 3), AppExtendKt.toForegroundColorSpan("#999999")));
                }
            } else {
                str = "分";
                str2 = "分数：";
                z = true;
            }
            if (result.getAdminVerify() != null) {
                binding5 = extraPointDetailActivity.getBinding();
                FrameLayout adminTitleLayout = binding5.adminTitleLayout;
                Intrinsics.checkNotNullExpressionValue(adminTitleLayout, "adminTitleLayout");
                adminTitleLayout.setVisibility((result.getAdminVerify().getApplyStatus() == 2 || result.getAdminVerify().getApplyStatus() == 3) ? z : false ? 0 : 8);
                binding6 = extraPointDetailActivity.getBinding();
                binding6.adminExtraTime.setText(dateUtil.dateFormat("yyyy-MM-dd HH:mm:ss", result.getAdminVerify().getVerifyTime()));
                binding7 = extraPointDetailActivity.getBinding();
                LinearLayout adminDataLayout = binding7.adminDataLayout;
                Intrinsics.checkNotNullExpressionValue(adminDataLayout, "adminDataLayout");
                adminDataLayout.setVisibility(result.getAdminVerify().getApplyStatus() == 2 || result.getAdminVerify().getApplyStatus() == 3 ? 0 : 8);
                int applyStatus2 = result.getAdminVerify().getApplyStatus();
                if (applyStatus2 == 2) {
                    binding8 = extraPointDetailActivity.getBinding();
                    View vLine2 = binding8.vLine2;
                    Intrinsics.checkNotNullExpressionValue(vLine2, "vLine2");
                    ViewExtKt.visible(vLine2);
                    binding9 = extraPointDetailActivity.getBinding();
                    ImageView ivNode3 = binding9.ivNode3;
                    Intrinsics.checkNotNullExpressionValue(ivNode3, "ivNode3");
                    ViewExtKt.visible(ivNode3);
                    binding10 = extraPointDetailActivity.getBinding();
                    ImageView ivNode32 = binding10.ivNode3;
                    Intrinsics.checkNotNullExpressionValue(ivNode32, "ivNode3");
                    GlideExtKt.loadEngine(ivNode32, Integer.valueOf(R.drawable.attendance_range_in)).load();
                    binding11 = extraPointDetailActivity.getBinding();
                    binding11.tvNode3.setText("管理员\n已同意");
                    binding12 = extraPointDetailActivity.getBinding();
                    TextView adminData1 = binding12.adminData1;
                    Intrinsics.checkNotNullExpressionValue(adminData1, "adminData1");
                    AppExtendKt.setTextSpan(adminData1, str3, AppExtendKt.go(TuplesKt.to(0, 3), foregroundColorSpan));
                    String str7 = str2 + result.getAdminVerify().getPoint() + str;
                    binding13 = extraPointDetailActivity.getBinding();
                    TextView adminData2 = binding13.adminData2;
                    Intrinsics.checkNotNullExpressionValue(adminData2, "adminData2");
                    AppExtendKt.setTextSpan(adminData2, str7, AppExtendKt.go(TuplesKt.to(0, 3), foregroundColorSpan));
                    binding14 = extraPointDetailActivity.getBinding();
                    LinearLayout bottomView2 = binding14.bottomView;
                    Intrinsics.checkNotNullExpressionValue(bottomView2, "bottomView");
                    ViewExtKt.gone(bottomView2);
                    return;
                }
                if (applyStatus2 != 3) {
                    binding21 = extraPointDetailActivity.getBinding();
                    ImageView ivNode33 = binding21.ivNode3;
                    Intrinsics.checkNotNullExpressionValue(ivNode33, "ivNode3");
                    ViewExtKt.gone(ivNode33);
                    binding22 = extraPointDetailActivity.getBinding();
                    View vLine22 = binding22.vLine2;
                    Intrinsics.checkNotNullExpressionValue(vLine22, "vLine2");
                    ViewExtKt.gone(vLine22);
                    return;
                }
                binding15 = extraPointDetailActivity.getBinding();
                View vLine23 = binding15.vLine2;
                Intrinsics.checkNotNullExpressionValue(vLine23, "vLine2");
                ViewExtKt.visible(vLine23);
                binding16 = extraPointDetailActivity.getBinding();
                ImageView ivNode34 = binding16.ivNode3;
                Intrinsics.checkNotNullExpressionValue(ivNode34, "ivNode3");
                ViewExtKt.visible(ivNode34);
                binding17 = extraPointDetailActivity.getBinding();
                ImageView ivNode35 = binding17.ivNode3;
                Intrinsics.checkNotNullExpressionValue(ivNode35, "ivNode3");
                GlideExtKt.loadEngine(ivNode35, Integer.valueOf(R.drawable.attendance_range_out)).load();
                binding18 = extraPointDetailActivity.getBinding();
                binding18.tvNode3.setText("管理员\n已拒绝");
                String str8 = "拒绝原因\n " + result.getAdminVerify().getVerifyContent();
                binding19 = extraPointDetailActivity.getBinding();
                TextView adminData12 = binding19.adminData1;
                Intrinsics.checkNotNullExpressionValue(adminData12, "adminData1");
                AppExtendKt.setTextSpan(adminData12, str8, AppExtendKt.go(TuplesKt.to(0, 4), foregroundColorSpan));
                binding20 = extraPointDetailActivity.getBinding();
                LinearLayout bottomView3 = binding20.bottomView;
                Intrinsics.checkNotNullExpressionValue(bottomView3, "bottomView");
                ViewExtKt.visible(bottomView3);
            }
        }
    }
}
