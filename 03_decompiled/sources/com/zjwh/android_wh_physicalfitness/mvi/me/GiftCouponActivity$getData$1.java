package com.zjwh.android_wh_physicalfitness.mvi.me;

import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.GiftCouponAdapter;
import com.zjwh.android_wh_physicalfitness.adapter.UserInfoTagAdapter;
import com.zjwh.android_wh_physicalfitness.config.Constant;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityGiftCouponBinding;
import com.zjwh.android_wh_physicalfitness.entity.pay.UserExperienceCardEntity;
import com.zjwh.android_wh_physicalfitness.entity.pay.UserExperienceCardListEntity;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.glide.GlideExtKt;
import com.zjwh.android_wh_physicalfitness.view.SmartTextView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/me/GiftCouponActivity$getData$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "Lcom/zjwh/android_wh_physicalfitness/entity/pay/UserExperienceCardListEntity;", "onError", "", "code", "", "message", "", "data", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGiftCouponActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GiftCouponActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/GiftCouponActivity$getData$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,144:1\n1#2:145\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class GiftCouponActivity$getData$1 implements HttpCallback<UserExperienceCardListEntity> {
    final /* synthetic */ GiftCouponActivity this$0;

    public GiftCouponActivity$getData$1(GiftCouponActivity giftCouponActivity) {
        this.this$0 = giftCouponActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        HttpCallback.DefaultImpls.onFinished(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable UserExperienceCardListEntity result) {
        ActivityGiftCouponBinding binding;
        ActivityGiftCouponBinding binding2;
        Object obj;
        ActivityGiftCouponBinding binding3;
        ActivityGiftCouponBinding binding4;
        UserInfoTagAdapter userInfoTagAdapter;
        UserInfoTagAdapter userInfoTagAdapter2;
        UserInfoTagAdapter userInfoTagAdapter3;
        UserInfoTagAdapter userInfoTagAdapter4;
        GiftCouponAdapter giftCouponAdapter;
        if (result != null) {
            GiftCouponActivity giftCouponActivity = this.this$0;
            List<UserExperienceCardEntity> sendModelList = result.getSendModelList();
            if (sendModelList != null) {
                giftCouponAdapter = giftCouponActivity.adapter;
                giftCouponAdapter.setList(sendModelList);
            }
            result.getGender();
            Constant.getFemale();
            int i = R.drawable.avatar_male_2;
            binding = giftCouponActivity.getBinding();
            SmartTextView smartTextView = binding.tvName;
            String name = result.getName();
            if (name == null) {
                name = "";
            }
            smartTextView.setText(name);
            binding2 = giftCouponActivity.getBinding();
            ImageView giftCouponUserIcon = binding2.giftCouponUserIcon;
            Intrinsics.checkNotNullExpressionValue(giftCouponUserIcon, "giftCouponUserIcon");
            String headImgUrl = result.getHeadImgUrl();
            if (headImgUrl != null) {
                int length = headImgUrl.length();
                obj = headImgUrl;
                if (length == 0) {
                    obj = Integer.valueOf(i);
                }
            } else {
                obj = null;
            }
            GlideExtKt.loadEngine(giftCouponUserIcon, obj).isCircleCrop().load();
            int i2 = result.getGender() == Constant.getFemale() ? R.drawable.ic_female_selected : R.drawable.ic_male_selected;
            binding3 = giftCouponActivity.getBinding();
            AppCompatImageView ivSex = binding3.ivSex;
            Intrinsics.checkNotNullExpressionValue(ivSex, "ivSex");
            GlideExtKt.loadEngine(ivSex, Integer.valueOf(i2)).load();
            ArrayList arrayList = new ArrayList();
            String campusName = result.getCampusName();
            if (campusName != null) {
                arrayList.add(campusName);
            }
            if (result.getEnrollmentYear() > 1970) {
                arrayList.add(result.getEnrollmentYear() + "级");
            }
            binding4 = giftCouponActivity.getBinding();
            RecyclerView recyclerView = binding4.rvUserInfoTag;
            userInfoTagAdapter = giftCouponActivity.mAdapter;
            recyclerView.setAdapter(userInfoTagAdapter);
            userInfoTagAdapter2 = giftCouponActivity.mAdapter;
            if (userInfoTagAdapter2.getData().size() > 0) {
                userInfoTagAdapter4 = giftCouponActivity.mAdapter;
                userInfoTagAdapter4.getData().clear();
            }
            userInfoTagAdapter3 = giftCouponActivity.mAdapter;
            userInfoTagAdapter3.addData((Collection) arrayList);
        }
    }
}
