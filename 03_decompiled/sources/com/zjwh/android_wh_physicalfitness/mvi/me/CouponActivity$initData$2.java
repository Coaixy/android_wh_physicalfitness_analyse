package com.zjwh.android_wh_physicalfitness.mvi.me;

import androidx.viewpager.widget.ViewPager;
import com.angcyo.tablayout.DslTabLayout;
import com.angcyo.tablayout.delegate.ViewPager1Delegate;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityCouponBinding;
import com.zjwh.android_wh_physicalfitness.entity.PagerSlidingTabBean;
import com.zjwh.android_wh_physicalfitness.entity.pay.UserExperienceNumberEntity;
import com.zjwh.android_wh_physicalfitness.ext.DialogKt;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\n\u001a\u00020\u0004H\u0016J\u0012\u0010\u000b\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\r"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/me/CouponActivity$initData$2", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "Lcom/zjwh/android_wh_physicalfitness/entity/pay/UserExperienceNumberEntity;", "onError", "", "code", "", "message", "", "data", "onFinished", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CouponActivity$initData$2 implements HttpCallback<UserExperienceNumberEntity> {
    final /* synthetic */ ArrayList<PagerSlidingTabBean> $listItems;
    final /* synthetic */ CouponActivity this$0;

    public CouponActivity$initData$2(ArrayList<PagerSlidingTabBean> arrayList, CouponActivity couponActivity) {
        this.$listItems = arrayList;
        this.this$0 = couponActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
        this.$listItems.add(new PagerSlidingTabBean("体验卡(0})"));
        this.$listItems.add(new PagerSlidingTabBean("赠送卡(0})"));
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        ActivityCouponBinding binding;
        ActivityCouponBinding binding2;
        HttpCallback.DefaultImpls.onFinished(this);
        binding = this.this$0.getBinding();
        DslTabLayout dslTabLayout = binding.individuationTab;
        ArrayList<PagerSlidingTabBean> arrayList = this.$listItems;
        CouponActivity couponActivity = this.this$0;
        dslTabLayout.getTabIndicator().setIndicatorHeight(AppExtendKt.getDp(8));
        dslTabLayout.getTabIndicator().setIndicatorYOffset(AppExtendKt.getDp(15));
        dslTabLayout.getTabIndicator().setIndicatorStyle(2);
        Intrinsics.checkNotNull(dslTabLayout);
        DialogKt.setAddTab(dslTabLayout, arrayList);
        ViewPager1Delegate.Companion companion = ViewPager1Delegate.INSTANCE;
        binding2 = couponActivity.getBinding();
        ViewPager vpContent = binding2.vpContent;
        Intrinsics.checkNotNullExpressionValue(vpContent, "vpContent");
        ViewPager1Delegate.Companion.install$default(companion, vpContent, dslTabLayout, null, 4, null);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable UserExperienceNumberEntity result) {
        if (result == null) {
            ArrayList<PagerSlidingTabBean> arrayList = this.$listItems;
            arrayList.add(new PagerSlidingTabBean("体验卡(0})"));
            arrayList.add(new PagerSlidingTabBean("赠送卡(0})"));
            return;
        }
        ArrayList<PagerSlidingTabBean> arrayList2 = this.$listItems;
        arrayList2.clear();
        Integer experienceCardNumber = result.getExperienceCardNumber();
        arrayList2.add(new PagerSlidingTabBean("体验卡(" + (experienceCardNumber != null ? experienceCardNumber.intValue() : 0) + ")"));
        Integer giveCardNumber = result.getGiveCardNumber();
        arrayList2.add(new PagerSlidingTabBean("赠送卡(" + (giveCardNumber != null ? giveCardNumber.intValue() : 0) + ")"));
    }
}
