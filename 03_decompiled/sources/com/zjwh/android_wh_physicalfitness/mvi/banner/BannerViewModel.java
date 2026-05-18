package com.zjwh.android_wh_physicalfitness.mvi.banner;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.zjwh.android_wh_physicalfitness.config.MyKey;
import com.zjwh.android_wh_physicalfitness.entity.BannerBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.DiscoveryApiManager;
import com.zjwh.android_wh_physicalfitness.utils.GsonUtil;
import com.zjwh.android_wh_physicalfitness.utils.SPUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0005¢\u0006\u0002\u0010\u0002J<\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u001e\u0010\u0007\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\f¨\u0006\u000e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/banner/BannerViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "requestBanner", "", "type", "", "onShowBanner", "Lkotlin/Function2;", "", "Lcom/zjwh/android_wh_physicalfitness/entity/BannerBean;", "onHideBanner", "Lkotlin/Function0;", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class BannerViewModel extends ViewModel {
    public static final int COMMUNITY_BANNER_TYPE = 5;
    public static final int CREDIT_RUN_TYPE = 4;
    public static final int HOME_BANNER_TYPE = 9;
    public static final int MUSIC_MAIN_BANNER_TYPE = 3;
    public static final int RUN_HISTORY_BANNER_TYPE = 2;
    public static final int SPORT_HOME_BANNER_TYPE = 8;
    public static final int SURVEY_BANNER_TYPE = 7;
    public static final int USER_BANNER_TYPE = 15;

    public final void requestBanner(final int type, @NotNull final Function2<? super List<? extends BannerBean>, ? super Integer, Unit> onShowBanner, @NotNull final Function0<Unit> onHideBanner) {
        Intrinsics.checkNotNullParameter(onShowBanner, "onShowBanner");
        Intrinsics.checkNotNullParameter(onHideBanner, "onHideBanner");
        FlowKt.launchIn(DiscoveryApiManager.INSTANCE.getHomeResource(new HttpCallback<JsonObject>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.banner.BannerViewModel$requestBanner$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                onHideBanner.invoke();
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable JsonObject result) {
                Unit unit;
                if (result != null) {
                    int i = type;
                    Function2<List<? extends BannerBean>, Integer, Unit> function2 = onShowBanner;
                    Function0<Unit> function0 = onHideBanner;
                    List<? extends BannerBean> list = (List) GsonUtil.getInstance().fromJson(result.get(String.valueOf(i)), new TypeToken<List<? extends BannerBean>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.banner.BannerViewModel$requestBanner$1$onSuccess$1$banners$1
                    }.getType());
                    List<? extends BannerBean> list2 = list;
                    if (list2 == null || list2.isEmpty()) {
                        function0.invoke();
                    } else {
                        if (i == 4) {
                            SPUtils.setParam(MyKey.BANNER, GsonUtil.GsonString(list));
                        }
                        Intrinsics.checkNotNull(list);
                        function2.invoke(list, Integer.valueOf(i));
                    }
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    onHideBanner.invoke();
                }
            }
        }, CollectionsKt.listOf(Integer.valueOf(type))), ViewModelKt.getViewModelScope(this));
    }
}
