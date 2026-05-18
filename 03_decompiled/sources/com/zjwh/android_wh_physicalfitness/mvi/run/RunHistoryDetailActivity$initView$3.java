package com.zjwh.android_wh_physicalfitness.mvi.run;

import com.cdo.oaps.ad.Launcher;
import com.youth.banner.Banner;
import com.zjwh.android_wh_physicalfitness.entity.BannerBean;
import com.zjwh.android_wh_physicalfitness.statistics.EventTrackingManager;
import com.zjwh.android_wh_physicalfitness.statistics.SportTab;
import com.zjwh.android_wh_physicalfitness.utils.BannerExposureTracker;
import com.zjwh.android_wh_physicalfitness.utils.ViewExtKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "list", "", "Lcom/zjwh/android_wh_physicalfitness/entity/BannerBean;", "type", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunHistoryDetailActivity$initView$3 extends Lambda implements Function2<List<? extends BannerBean>, Integer, Unit> {
    final /* synthetic */ RunHistoryDetailActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RunHistoryDetailActivity$initView$3(RunHistoryDetailActivity runHistoryDetailActivity) {
        super(2);
        this.this$0 = runHistoryDetailActivity;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends BannerBean> list, Integer num) {
        invoke(list, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(@NotNull List<? extends BannerBean> list, int i) {
        BannerExposureTracker bannerExposureTracker;
        Intrinsics.checkNotNullParameter(list, "list");
        Banner runSportDetailBanner = RunHistoryDetailActivity.access$getBinding(this.this$0).runSportDetailBanner;
        Intrinsics.checkNotNullExpressionValue(runSportDetailBanner, "runSportDetailBanner");
        ViewExtKt.visible(runSportDetailBanner);
        bannerExposureTracker = this.this$0.exposureTracker;
        bannerExposureTracker.markExposed("sport_detail", String.valueOf(list.get(0).getId()));
        EventTrackingManager.statistics$default(EventTrackingManager.INSTANCE, 10001, SportTab.SPORT_DETAIL_BANNER_EXPOSURE.getModelType() + list.get(0).getId(), null, 4, null);
        RunHistoryDetailActivity.access$getBinding(this.this$0).runSportDetailBanner.setDatas(list);
    }
}
