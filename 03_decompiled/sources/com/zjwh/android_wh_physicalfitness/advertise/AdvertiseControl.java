package com.zjwh.android_wh_physicalfitness.advertise;

import android.content.SharedPreferences;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import com.zjwh.android_wh_physicalfitness.entity.ad.AdUserMatchDTO;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.DiscoveryApiManager;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eJ\u0006\u0010 \u001a\u00020!J\u0006\u0010\"\u001a\u00020!J\u0006\u0010#\u001a\u00020!J\u0006\u0010$\u001a\u00020!J\u0006\u0010%\u001a\u00020!J\u0006\u0010&\u001a\u00020!J\u0010\u0010'\u001a\u00020\u001c2\b\b\u0002\u0010(\u001a\u00020!J%\u0010)\u001a\u0004\u0018\u00010\u00042\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010+\u001a\u00020\u0004H\u0002¢\u0006\u0002\u0010,J\u000e\u0010-\u001a\u00020\u001c2\u0006\u0010.\u001a\u00020\u0004J\u000e\u0010/\u001a\u00020\u001c2\u0006\u0010.\u001a\u00020\u0004J\u000e\u00100\u001a\u00020\u001c2\u0006\u0010.\u001a\u00020\u0004J\u000e\u00101\u001a\u00020\u001c2\u0006\u0010.\u001a\u00020\u0004J\u000e\u00102\u001a\u00020\u001c2\u0006\u0010.\u001a\u00020\u0004J\u000e\u00103\u001a\u00020\u001c2\u0006\u0010.\u001a\u00020\u0004R$\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR$\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR$\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR$\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0018\u001a\n \u001a*\u0004\u0018\u00010\u00190\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/advertise/AdvertiseControl;", "", "()V", "value", "", "coldSplashTimestamp", "getColdSplashTimestamp", "()J", "setColdSplashTimestamp", "(J)V", "homeHostTimestamp", "getHomeHostTimestamp", "setHomeHostTimestamp", "homeInformationTimestamp", "getHomeInformationTimestamp", "setHomeInformationTimestamp", "hotSplashTimestamp", "getHotSplashTimestamp", "setHotSplashTimestamp", "mineTimestamp", "getMineTimestamp", "setMineTimestamp", "scope", "Lkotlinx/coroutines/CoroutineScope;", "spf", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "applyAdMatchConfig", "", "list", "", "Lcom/zjwh/android_wh_physicalfitness/entity/ad/AdUserMatchDTO;", "canLoadColdSplash", "", "canLoadHostHome", "canLoadHotSplash", "canLoadInformationHome", "canLoadMine", "canLoadReverseHome", "requestAdConfig", "isUpdateTime", "resolveMaxInterval", "strategies", "defaultWhenMaxIntervalZero", "(Ljava/util/List;J)Ljava/lang/Long;", "setColdSplashTime", "timestamp", "setHostHomeTimestamp", "setHotSplashTime", "setInformationHomeTime", "setMineTime", "setReverseHomeTime", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAdvertiseControl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdvertiseControl.kt\ncom/zjwh/android_wh_physicalfitness/advertise/AdvertiseControl\n+ 2 SharedPreferences.kt\nandroidx/core/content/SharedPreferencesKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,188:1\n39#2,12:189\n39#2,12:201\n39#2,12:213\n39#2,12:225\n39#2,12:237\n39#2,12:253\n39#2,12:265\n39#2,12:277\n39#2,12:289\n39#2,12:301\n39#2,12:313\n1747#3,3:249\n1#4:252\n*S KotlinDebug\n*F\n+ 1 AdvertiseControl.kt\ncom/zjwh/android_wh_physicalfitness/advertise/AdvertiseControl\n*L\n32#1:189,12\n36#1:201,12\n40#1:213,12\n44#1:225,12\n48#1:237,12\n107#1:253,12\n118#1:265,12\n129#1:277,12\n140#1:289,12\n151#1:301,12\n162#1:313,12\n64#1:249,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class AdvertiseControl {
    private final SharedPreferences spf = MyApplication.INSTANCE.getMInstance().getSharedPreferences("sw_adver", 0);

    @NotNull
    private final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO());

    private final long getColdSplashTimestamp() {
        return this.spf.getLong("interval_coldSplash", 0L);
    }

    private final long getHomeHostTimestamp() {
        return this.spf.getLong("interval_homeHost", 60000L);
    }

    private final long getHomeInformationTimestamp() {
        return this.spf.getLong("interval_homeInformation", 0L);
    }

    private final long getHotSplashTimestamp() {
        return this.spf.getLong("interval_hotSplash", 60000L);
    }

    private final long getMineTimestamp() {
        return this.spf.getLong("interval_mine", 30000L);
    }

    public static /* synthetic */ void requestAdConfig$default(AdvertiseControl advertiseControl, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        advertiseControl.requestAdConfig(z);
    }

    private final Long resolveMaxInterval(List<AdUserMatchDTO> strategies, long defaultWhenMaxIntervalZero) {
        if (strategies.isEmpty()) {
            return null;
        }
        List<AdUserMatchDTO> list = strategies;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Long isShow = ((AdUserMatchDTO) it.next()).isShow();
                if ((isShow != null ? isShow.longValue() : 1L) == 0) {
                    return Long.MAX_VALUE;
                }
            }
        }
        Iterator<T> it2 = list.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        long intervalMillis = AdMatchStrategyResolver.INSTANCE.intervalMillis((AdUserMatchDTO) it2.next());
        while (it2.hasNext()) {
            long intervalMillis2 = AdMatchStrategyResolver.INSTANCE.intervalMillis((AdUserMatchDTO) it2.next());
            if (intervalMillis < intervalMillis2) {
                intervalMillis = intervalMillis2;
            }
        }
        return intervalMillis > 0 ? Long.valueOf(intervalMillis) : Long.valueOf(defaultWhenMaxIntervalZero);
    }

    private final void setColdSplashTimestamp(long j) {
        SharedPreferences spf = this.spf;
        Intrinsics.checkNotNullExpressionValue(spf, "spf");
        SharedPreferences.Editor edit = spf.edit();
        edit.putLong("interval_coldSplash", j);
        edit.apply();
    }

    private final void setHomeHostTimestamp(long j) {
        SharedPreferences spf = this.spf;
        Intrinsics.checkNotNullExpressionValue(spf, "spf");
        SharedPreferences.Editor edit = spf.edit();
        edit.putLong("interval_homeHost", j);
        edit.apply();
    }

    private final void setHomeInformationTimestamp(long j) {
        SharedPreferences spf = this.spf;
        Intrinsics.checkNotNullExpressionValue(spf, "spf");
        SharedPreferences.Editor edit = spf.edit();
        edit.putLong("interval_homeInformation", j);
        edit.apply();
    }

    private final void setHotSplashTimestamp(long j) {
        SharedPreferences spf = this.spf;
        Intrinsics.checkNotNullExpressionValue(spf, "spf");
        SharedPreferences.Editor edit = spf.edit();
        edit.putLong("interval_hotSplash", j);
        edit.apply();
    }

    private final void setMineTimestamp(long j) {
        SharedPreferences spf = this.spf;
        Intrinsics.checkNotNullExpressionValue(spf, "spf");
        SharedPreferences.Editor edit = spf.edit();
        edit.putLong("interval_mine", j);
        edit.apply();
    }

    public final void applyAdMatchConfig(@NotNull List<AdUserMatchDTO> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        AdMatchStrategyResolver adMatchStrategyResolver = AdMatchStrategyResolver.INSTANCE;
        Long resolveMaxInterval = resolveMaxInterval(adMatchStrategyResolver.filteredStrategies(list, 1, 1), 0L);
        if (resolveMaxInterval != null) {
            setColdSplashTimestamp(resolveMaxInterval.longValue());
        }
        Long resolveMaxInterval2 = resolveMaxInterval(adMatchStrategyResolver.filteredStrategies(list, 1, 2), 60000L);
        if (resolveMaxInterval2 != null) {
            setHotSplashTimestamp(resolveMaxInterval2.longValue());
        }
        Long resolveMaxInterval3 = resolveMaxInterval(adMatchStrategyResolver.filteredStrategies(list, 2, 1), 0L);
        if (resolveMaxInterval3 != null) {
            setHomeInformationTimestamp(resolveMaxInterval3.longValue());
        }
        Long resolveMaxInterval4 = resolveMaxInterval(adMatchStrategyResolver.filteredStrategies(list, 2, 2), 60000L);
        if (resolveMaxInterval4 != null) {
            setHomeHostTimestamp(resolveMaxInterval4.longValue());
        }
        Long resolveMaxInterval5 = resolveMaxInterval(adMatchStrategyResolver.filteredStrategies(list, 6, -1), 30000L);
        if (resolveMaxInterval5 != null) {
            setMineTimestamp(resolveMaxInterval5.longValue());
        }
        AppExtendKt.log("广告策略时间更新: coldSplash=" + getColdSplashTimestamp() + "ms, hotSplash=" + getHotSplashTimestamp() + "ms, homeInformation=" + getHomeInformationTimestamp() + "ms, homeHost=" + getHomeHostTimestamp() + "ms, mine=" + getMineTimestamp() + "ms");
    }

    public final boolean canLoadColdSplash() {
        return Math.abs(System.currentTimeMillis() - this.spf.getLong("coldSplash", 0L)) >= getColdSplashTimestamp();
    }

    public final boolean canLoadHostHome() {
        long abs = Math.abs(System.currentTimeMillis() - this.spf.getLong("hostHome", 0L));
        AppExtendKt.log("差值 " + abs + "  " + (abs >= getHomeHostTimestamp()));
        return abs >= getHomeHostTimestamp();
    }

    public final boolean canLoadHotSplash() {
        return Math.abs(System.currentTimeMillis() - this.spf.getLong("hotSplash", 0L)) >= getHotSplashTimestamp();
    }

    public final boolean canLoadInformationHome() {
        return Math.abs(System.currentTimeMillis() - this.spf.getLong("informationHome", 0L)) >= getHomeInformationTimestamp();
    }

    public final boolean canLoadMine() {
        return Math.abs(System.currentTimeMillis() - this.spf.getLong("mine", 0L)) >= getMineTimestamp();
    }

    public final boolean canLoadReverseHome() {
        return Math.abs(System.currentTimeMillis() - this.spf.getLong("hostHome", 0L)) >= getHomeHostTimestamp();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void requestAdConfig(final boolean isUpdateTime) {
        FlowKt.launchIn(DiscoveryApiManager.INSTANCE.getAdMatchConfig(new HttpCallback<List<? extends AdUserMatchDTO>>() { // from class: com.zjwh.android_wh_physicalfitness.advertise.AdvertiseControl$requestAdConfig$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                AppExtendKt.log("广告策略请求失败: code=" + code + ", msg=" + message);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public /* bridge */ /* synthetic */ void onSuccess(List<? extends AdUserMatchDTO> list) {
                onSuccess2((List<AdUserMatchDTO>) list);
            }

            /* renamed from: onSuccess, reason: avoid collision after fix types in other method */
            public void onSuccess2(@Nullable List<AdUserMatchDTO> result) {
                if (result != null) {
                    boolean z = isUpdateTime;
                    AdvertiseControl advertiseControl = this;
                    AppExtendKt.log("广告策略列表: " + result);
                    if (z) {
                        advertiseControl.applyAdMatchConfig(result);
                    }
                    CacheDataUtils.setAdMatchConfig(result);
                }
            }
        }), this.scope);
    }

    public final void setColdSplashTime(long timestamp) {
        SharedPreferences spf = this.spf;
        Intrinsics.checkNotNullExpressionValue(spf, "spf");
        SharedPreferences.Editor edit = spf.edit();
        edit.putLong("coldSplash", timestamp);
        edit.apply();
    }

    public final void setHostHomeTimestamp(long timestamp) {
        SharedPreferences spf = this.spf;
        Intrinsics.checkNotNullExpressionValue(spf, "spf");
        SharedPreferences.Editor edit = spf.edit();
        edit.putLong("hostHome", timestamp);
        edit.apply();
    }

    public final void setHotSplashTime(long timestamp) {
        SharedPreferences spf = this.spf;
        Intrinsics.checkNotNullExpressionValue(spf, "spf");
        SharedPreferences.Editor edit = spf.edit();
        edit.putLong("hotSplash", timestamp);
        edit.apply();
    }

    public final void setInformationHomeTime(long timestamp) {
        SharedPreferences spf = this.spf;
        Intrinsics.checkNotNullExpressionValue(spf, "spf");
        SharedPreferences.Editor edit = spf.edit();
        edit.putLong("informationHome", timestamp);
        edit.apply();
    }

    public final void setMineTime(long timestamp) {
        SharedPreferences spf = this.spf;
        Intrinsics.checkNotNullExpressionValue(spf, "spf");
        SharedPreferences.Editor edit = spf.edit();
        edit.putLong("mine", timestamp);
        edit.apply();
    }

    public final void setReverseHomeTime(long timestamp) {
        SharedPreferences spf = this.spf;
        Intrinsics.checkNotNullExpressionValue(spf, "spf");
        SharedPreferences.Editor edit = spf.edit();
        edit.putLong("hostHome", timestamp);
        edit.apply();
    }
}
