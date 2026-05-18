package com.zjwh.android_wh_physicalfitness.utils;

import com.zjwh.android_wh_physicalfitness.entity.mine.HomeIconAndSkin;
import com.zjwh.android_wh_physicalfitness.entity.mine.IconBean;
import com.zjwh.android_wh_physicalfitness.entity.mine.IndividuationBottomBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.DiscoveryApiManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0015R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/SkipManger;", "", "()V", "constantList", "", "", "getConstantList", "()Ljava/util/List;", "homeBottomKey", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "tabs", "Ljava/util/ArrayList;", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/IconBean;", "Lkotlin/collections/ArrayList;", "getTabs", "()Ljava/util/ArrayList;", "getHomeSkip", "", "isClear", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SkipManger {

    @NotNull
    public static final String homeBottomKey = "homeBottom";

    @NotNull
    public static final SkipManger INSTANCE = new SkipManger();

    @NotNull
    private static final ArrayList<IconBean> tabs = CollectionsKt.arrayListOf(new IconBean(10002, "进展", "", "", "", "", 1, "", null, null, null, null, 3840, null), new IconBean(10001, "运动", "", "", "", "", 2, "", null, null, null, null, 3840, null), new IconBean(10004, "我的", "", "", "", "", 5, "", null, null, null, null, 3840, null));

    @NotNull
    private static final List<Integer> constantList = CollectionsKt.listOf((Object[]) new Integer[]{10002, 10001, 10004});

    @NotNull
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));

    private SkipManger() {
    }

    public static /* synthetic */ void getHomeSkip$default(SkipManger skipManger, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        skipManger.getHomeSkip(z);
    }

    @NotNull
    public final List<Integer> getConstantList() {
        return constantList;
    }

    public final void getHomeSkip(final boolean isClear) {
        FlowKt.launchIn(DiscoveryApiManager.INSTANCE.getHomeBottomImageSelect(new HttpCallback<HomeIconAndSkin>() { // from class: com.zjwh.android_wh_physicalfitness.utils.SkipManger$getHomeSkip$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable HomeIconAndSkin result) {
                Unit unit;
                if (result != null) {
                    boolean z = isClear;
                    IndividuationBottomBean homeIconModel = result.getHomeIconModel();
                    if (homeIconModel != null) {
                        DataStoreUtils.INSTANCE.putSyncData(SkipManger.homeBottomKey, GsonUtil.getInstance().toJson(homeIconModel));
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    if (unit == null && z) {
                        DataStoreUtils.INSTANCE.putSyncData(SkipManger.homeBottomKey, "");
                    }
                }
            }
        }), scope);
    }

    @NotNull
    public final ArrayList<IconBean> getTabs() {
        return tabs;
    }
}
