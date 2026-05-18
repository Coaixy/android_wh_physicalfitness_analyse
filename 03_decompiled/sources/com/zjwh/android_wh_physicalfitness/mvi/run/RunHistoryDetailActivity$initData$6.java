package com.zjwh.android_wh_physicalfitness.mvi.run;

import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.youth.banner.listener.OnPageChangeListener;
import com.zjwh.android_wh_physicalfitness.adapter.BannerImageAdapter;
import com.zjwh.android_wh_physicalfitness.entity.BannerBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\f"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/run/RunHistoryDetailActivity$initData$6", "Lcom/youth/banner/listener/OnPageChangeListener;", "onPageScrollStateChanged", "", CommonConstant.ReqAccessTokenParam.STATE_LABEL, "", "onPageScrolled", "position", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunHistoryDetailActivity$initData$6 implements OnPageChangeListener {
    final /* synthetic */ RunHistoryDetailActivity this$0;

    public RunHistoryDetailActivity$initData$6(RunHistoryDetailActivity runHistoryDetailActivity) {
        this.this$0 = runHistoryDetailActivity;
    }

    @Override // com.youth.banner.listener.OnPageChangeListener
    public void onPageScrollStateChanged(int state) {
    }

    @Override // com.youth.banner.listener.OnPageChangeListener
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
    }

    @Override // com.youth.banner.listener.OnPageChangeListener
    public void onPageSelected(int position) {
        BannerImageAdapter bannerImageAdapter;
        BannerImageAdapter bannerImageAdapter2;
        bannerImageAdapter = this.this$0.mBannerAdapter;
        int realPosition = bannerImageAdapter.getRealPosition(position);
        RunHistoryDetailActivity runHistoryDetailActivity = this.this$0;
        bannerImageAdapter2 = runHistoryDetailActivity.mBannerAdapter;
        BannerBean data = bannerImageAdapter2.getData(realPosition);
        Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
        runHistoryDetailActivity.trackBannerExposure(realPosition, data);
    }
}
