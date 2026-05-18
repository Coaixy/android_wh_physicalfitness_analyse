package com.zjwh.android_wh_physicalfitness.mvi.me;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityPersonalInfoBinding;
import com.zjwh.android_wh_physicalfitness.entity.mine.ChangeCampusBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.ViewExtKt;
import com.zjwh.android_wh_physicalfitness.utils.transform.CircleTransform;
import com.zjwh.android_wh_physicalfitness.view.SettingBar;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/me/PersonalInfoActivity$getIssSwitchSchool$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/ChangeCampusBean;", "onError", "", "code", "", "message", "", "data", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPersonalInfoActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonalInfoActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/PersonalInfoActivity$getIssSwitchSchool$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,680:1\n256#2,2:681\n*S KotlinDebug\n*F\n+ 1 PersonalInfoActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/PersonalInfoActivity$getIssSwitchSchool$1\n*L\n271#1:681,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class PersonalInfoActivity$getIssSwitchSchool$1 implements HttpCallback<ChangeCampusBean> {
    final /* synthetic */ PersonalInfoActivity this$0;

    public PersonalInfoActivity$getIssSwitchSchool$1(PersonalInfoActivity personalInfoActivity) {
        this.this$0 = personalInfoActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        HttpCallback.DefaultImpls.onFinished(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable ChangeCampusBean result) {
        ActivityPersonalInfoBinding binding;
        ActivityPersonalInfoBinding binding2;
        ActivityPersonalInfoBinding binding3;
        ActivityPersonalInfoBinding binding4;
        boolean isOpenDiana;
        ActivityPersonalInfoBinding binding5;
        ActivityPersonalInfoBinding binding6;
        ActivityPersonalInfoBinding binding7;
        ActivityPersonalInfoBinding binding8;
        ActivityPersonalInfoBinding binding9;
        ActivityPersonalInfoBinding binding10;
        ActivityPersonalInfoBinding binding11;
        ActivityPersonalInfoBinding binding12;
        ActivityPersonalInfoBinding binding13;
        ActivityPersonalInfoBinding binding14;
        ActivityPersonalInfoBinding binding15;
        ActivityPersonalInfoBinding binding16;
        ActivityPersonalInfoBinding binding17;
        String str;
        ActivityPersonalInfoBinding binding18;
        ActivityPersonalInfoBinding binding19;
        ActivityPersonalInfoBinding binding20;
        ActivityPersonalInfoBinding binding21;
        ActivityPersonalInfoBinding binding22;
        ActivityPersonalInfoBinding binding23;
        ActivityPersonalInfoBinding binding24;
        ActivityPersonalInfoBinding binding25;
        ActivityPersonalInfoBinding binding26;
        ActivityPersonalInfoBinding binding27;
        if (result != null) {
            binding = this.this$0.getBinding();
            binding.tvCampus.setClickable(result.getOpenChangeCampus());
            binding2 = this.this$0.getBinding();
            binding2.tvCampus.setEnabled(result.getOpenChangeCampus());
            if (result.getOpenChangeCampus()) {
                binding3 = this.this$0.getBinding();
                binding3.tvCampus.setRightDrawable(R.drawable.ic_right_arrow);
            } else {
                binding27 = this.this$0.getBinding();
                binding27.tvCampus.setRightDrawable((Drawable) null);
            }
            binding4 = this.this$0.getBinding();
            SettingBar faceLayout = binding4.faceLayout;
            Intrinsics.checkNotNullExpressionValue(faceLayout, "faceLayout");
            faceLayout.setVisibility(result.getOpenFaceUpload() ? 0 : 8);
            isOpenDiana = this.this$0.isOpenDiana();
            if (!isOpenDiana) {
                binding5 = this.this$0.getBinding();
                SettingBar settingBar = binding5.faceLayout;
                String sourceUrl = result.getSourceUrl();
                settingBar.setClickable(sourceUrl == null || sourceUrl.length() == 0);
                binding6 = this.this$0.getBinding();
                SettingBar dianaSettingBar = binding6.dianaSettingBar;
                Intrinsics.checkNotNullExpressionValue(dianaSettingBar, "dianaSettingBar");
                ViewExtKt.gone(dianaSettingBar);
                String sourceUrl2 = result.getSourceUrl();
                if (sourceUrl2 == null || sourceUrl2.length() == 0) {
                    binding7 = this.this$0.getBinding();
                    ImageView ivFaceUrl = binding7.ivFaceUrl;
                    Intrinsics.checkNotNullExpressionValue(ivFaceUrl, "ivFaceUrl");
                    ViewExtKt.gone(ivFaceUrl);
                    binding8 = this.this$0.getBinding();
                    binding8.faceLayout.setRightTextColor(AppExtendKt.toResourceColor(R.color.color_warning));
                    binding9 = this.this$0.getBinding();
                    binding9.faceLayout.setRightText("去录入");
                    return;
                }
                binding10 = this.this$0.getBinding();
                binding10.faceLayout.setRightText("");
                binding11 = this.this$0.getBinding();
                ImageView ivFaceUrl2 = binding11.ivFaceUrl;
                Intrinsics.checkNotNullExpressionValue(ivFaceUrl2, "ivFaceUrl");
                ViewExtKt.visible(ivFaceUrl2);
                RequestBuilder transform = Glide.with((FragmentActivity) this.this$0).load(result.getSourceUrl()).transform(new CircleTransform());
                binding12 = this.this$0.getBinding();
                transform.into(binding12.ivFaceUrl);
                return;
            }
            binding13 = this.this$0.getBinding();
            SettingBar dianaSettingBar2 = binding13.dianaSettingBar;
            Intrinsics.checkNotNullExpressionValue(dianaSettingBar2, "dianaSettingBar");
            ViewExtKt.visible(dianaSettingBar2);
            binding14 = this.this$0.getBinding();
            SettingBar settingBar2 = binding14.dianaSettingBar;
            String faceUrl = result.getFaceUrl();
            settingBar2.setClickable(faceUrl == null || faceUrl.length() == 0 || result.getModelStatus() == 2);
            binding15 = this.this$0.getBinding();
            SettingBar settingBar3 = binding15.faceLayout;
            String faceUrl2 = result.getFaceUrl();
            settingBar3.setClickable(faceUrl2 == null || faceUrl2.length() == 0 || result.getModelStatus() == 2);
            binding16 = this.this$0.getBinding();
            SettingBar settingBar4 = binding16.dianaSettingBar;
            String faceUrl3 = result.getFaceUrl();
            if (faceUrl3 == null || faceUrl3.length() == 0) {
                binding17 = this.this$0.getBinding();
                binding17.dianaSettingBar.setRightTextColor(AppExtendKt.toResourceColor(R.color.color_warning));
                str = "去录入";
            } else {
                int modelStatus = result.getModelStatus();
                if (modelStatus == 0) {
                    binding24 = this.this$0.getBinding();
                    binding24.dianaSettingBar.setRightTextColor(AppExtendKt.toResourceColor(R.color.color_text_secondary));
                    str = "建模中";
                } else if (modelStatus != 1) {
                    binding26 = this.this$0.getBinding();
                    binding26.dianaSettingBar.setRightTextColor(AppExtendKt.toResourceColor(R.color.color_warning));
                    str = "建模失败";
                } else {
                    binding25 = this.this$0.getBinding();
                    binding25.dianaSettingBar.setRightTextColor(AppExtendKt.toResourceColor(R.color.color_text_secondary));
                    str = "建模成功";
                }
            }
            settingBar4.setRightText(str);
            String sourceUrl3 = result.getSourceUrl();
            if (sourceUrl3 == null || sourceUrl3.length() == 0) {
                binding18 = this.this$0.getBinding();
                ImageView ivFaceUrl3 = binding18.ivFaceUrl;
                Intrinsics.checkNotNullExpressionValue(ivFaceUrl3, "ivFaceUrl");
                ViewExtKt.gone(ivFaceUrl3);
                binding19 = this.this$0.getBinding();
                binding19.faceLayout.setRightTextColor(AppExtendKt.toResourceColor(R.color.color_warning));
                binding20 = this.this$0.getBinding();
                binding20.faceLayout.setRightText("去录入");
                return;
            }
            binding21 = this.this$0.getBinding();
            binding21.faceLayout.setRightText("");
            binding22 = this.this$0.getBinding();
            ImageView ivFaceUrl4 = binding22.ivFaceUrl;
            Intrinsics.checkNotNullExpressionValue(ivFaceUrl4, "ivFaceUrl");
            ViewExtKt.visible(ivFaceUrl4);
            RequestBuilder transform2 = Glide.with((FragmentActivity) this.this$0).load(result.getSourceUrl()).transform(new CircleTransform());
            binding23 = this.this$0.getBinding();
            transform2.into(binding23.ivFaceUrl);
        }
    }
}
