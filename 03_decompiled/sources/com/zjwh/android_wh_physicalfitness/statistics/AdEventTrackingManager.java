package com.zjwh.android_wh_physicalfitness.statistics;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import android.os.Looper;
import android.os.MessageQueue;
import com.google.android.exoplayer2.C;
import com.google.gson.reflect.TypeToken;
import com.zjwh.android_wh_physicalfitness.advertise.AdPosition;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.DiscoveryApiManager;
import com.zjwh.android_wh_physicalfitness.statistics.AdEventTrackingManager;
import com.zjwh.android_wh_physicalfitness.statistics.EventTrackingManager;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.GsonUtil;
import com.zjwh.android_wh_physicalfitness.utils.ServerDate;
import com.zjwh.android_wh_physicalfitness.utils.log.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u001b\u001a\u00020\u0015H\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001fH\u0002J\b\u0010 \u001a\u00020\u0010H\u0002J\u0006\u0010!\u001a\u00020\u001dJ \u0010\"\u001a\u00020\u001d2\u0016\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u00190\u0018j\b\u0012\u0004\u0012\u00020\u0019`\u001aH\u0003JW\u0010$\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\u00042\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\b\b\u0002\u0010*\u001a\u00020\u00042\b\b\u0002\u0010+\u001a\u00020\u00152\b\u0010,\u001a\u0004\u0018\u00010\u00102\b\u0010-\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010/J_\u0010$\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\u00042\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\b\b\u0002\u0010*\u001a\u00020\u00042\b\b\u0002\u0010+\u001a\u00020\u00152\b\u0010,\u001a\u0004\u0018\u00010\u00102\b\u0010-\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u00042\u0006\u00100\u001a\u00020'¢\u0006\u0002\u00101JU\u00102\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\u00042\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010+\u001a\u00020\u00152\b\b\u0002\u0010*\u001a\u00020\u00042\b\u0010,\u001a\u0004\u0018\u00010\u00102\b\u0010-\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u00103J;\u00104\u001a\u00020\u00192\u0006\u00105\u001a\u00020\u00042\u0006\u00106\u001a\u00020\u00152\b\u0010,\u001a\u0004\u0018\u00010\u00102\b\u0010-\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u00107JM\u00108\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\u00042\u0006\u0010&\u001a\u00020'2\u0006\u00105\u001a\u00020\u00042\b\b\u0002\u0010*\u001a\u00020\u00042\b\u0010,\u001a\u0004\u0018\u00010\u00102\b\u0010-\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u00109JE\u0010:\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\u00042\u0006\u0010(\u001a\u00020)2\b\b\u0002\u0010*\u001a\u00020\u00042\b\u0010,\u001a\u0004\u0018\u00010\u00102\b\u0010-\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010;J\u0018\u0010<\u001a\u00020\u001d2\u0006\u0010=\u001a\u00020\u00192\b\b\u0002\u0010>\u001a\u00020?J\u0018\u0010@\u001a\u00020\u001d2\u0010\b\u0002\u0010A\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R#\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00100\u0014j\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0010`\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00190\u0018j\b\u0012\u0004\u0012\u00020\u0019`\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/statistics/AdEventTrackingManager;", "", "()V", "CACHE_SIZE", "", "HIGH_SPACE_TIME", "LOW_SPACE_TIME", "SAVE_SPACE_TIME", "ad_spf", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "getAd_spf", "()Landroid/content/SharedPreferences;", "ad_spf$delegate", "Lkotlin/Lazy;", "saveLocalTime", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "trackingIdMap", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/LinkedHashMap;", "trackingModelList", "Ljava/util/ArrayList;", "Lcom/zjwh/android_wh_physicalfitness/statistics/ADTrackingModel;", "Lkotlin/collections/ArrayList;", "barrierFreeSwitch", "cleanMapCache", "", "getLocalDataList", "", "getRealLocalTime", "rejectPVIdleHandler", "saveTracking", "trackingModels", "setAdEventItem", "type", "hasAd", "", "ad", "Lcom/zjwh/android_wh_physicalfitness/advertise/AdPosition;", "platformType", "adId", "strategyId", "crowdId", "matchSourceType", "(IZLcom/zjwh/android_wh_physicalfitness/advertise/AdPosition;ILjava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;)Lcom/zjwh/android_wh_physicalfitness/statistics/ADTrackingModel;", "isSportEnd", "(IZLcom/zjwh/android_wh_physicalfitness/advertise/AdPosition;ILjava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Z)Lcom/zjwh/android_wh_physicalfitness/statistics/ADTrackingModel;", "setInteractionStatistics", "(IZLcom/zjwh/android_wh_physicalfitness/advertise/AdPosition;Ljava/lang/String;ILjava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;)Lcom/zjwh/android_wh_physicalfitness/statistics/ADTrackingModel;", "setSplashOrAd", "startType", "adPosition", "(ILjava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;)Lcom/zjwh/android_wh_physicalfitness/statistics/ADTrackingModel;", "setSplashStatistics", "(IZIILjava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;)Lcom/zjwh/android_wh_physicalfitness/statistics/ADTrackingModel;", "setTimeOrSwitchItem", "(ILcom/zjwh/android_wh_physicalfitness/advertise/AdPosition;ILjava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;)Lcom/zjwh/android_wh_physicalfitness/statistics/ADTrackingModel;", "statistics", "model", "exModel", "Lcom/zjwh/android_wh_physicalfitness/statistics/EventTrackingManager$ExposureModel;", "uploadADTracking", "dataList", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AdEventTrackingManager {
    private static final int CACHE_SIZE = 150;
    private static final int HIGH_SPACE_TIME = 15000;
    private static final int LOW_SPACE_TIME = 3000;
    private static final int SAVE_SPACE_TIME = 15000;
    private static long saveLocalTime;

    @NotNull
    public static final AdEventTrackingManager INSTANCE = new AdEventTrackingManager();

    /* renamed from: ad_spf$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy ad_spf = LazyKt.lazy(new Function0<SharedPreferences>() { // from class: com.zjwh.android_wh_physicalfitness.statistics.AdEventTrackingManager$ad_spf$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final SharedPreferences invoke() {
            return MyApplication.INSTANCE.getMInstance().getSharedPreferences("AD_PV_DB", 0);
        }
    });

    @NotNull
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO());

    @NotNull
    private static final ArrayList<ADTrackingModel> trackingModelList = new ArrayList<>();

    @NotNull
    private static final LinkedHashMap<String, Long> trackingIdMap = new LinkedHashMap<String, Long>() { // from class: com.zjwh.android_wh_physicalfitness.statistics.AdEventTrackingManager$trackingIdMap$1
        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsKey(Object obj) {
            if (obj instanceof String) {
                return containsKey((String) obj);
            }
            return false;
        }

        public /* bridge */ boolean containsValue(Long l) {
            return super.containsValue((Object) l);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<Map.Entry<String, Long>> entrySet() {
            return getEntries();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Long get(Object obj) {
            if (obj instanceof String) {
                return get((String) obj);
            }
            return null;
        }

        public /* bridge */ Set<Map.Entry<String, Long>> getEntries() {
            return super.entrySet();
        }

        public /* bridge */ Set<String> getKeys() {
            return super.keySet();
        }

        public final /* bridge */ Long getOrDefault(Object obj, Long l) {
            return !(obj instanceof String) ? l : getOrDefault((String) obj, l);
        }

        public /* bridge */ int getSize() {
            return super.size();
        }

        public /* bridge */ Collection<Long> getValues() {
            return super.values();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<String> keySet() {
            return getKeys();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Long remove(Object obj) {
            if (obj instanceof String) {
                return remove((String) obj);
            }
            return null;
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(@Nullable Map.Entry<String, Long> eldest) {
            return size() > 1000;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Collection<Long> values() {
            return getValues();
        }

        public /* bridge */ boolean containsKey(String str) {
            return super.containsKey((Object) str);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsValue(Object obj) {
            if (obj instanceof Long) {
                return containsValue((Long) obj);
            }
            return false;
        }

        public /* bridge */ Long get(String str) {
            return (Long) super.get((Object) str);
        }

        public /* bridge */ Long getOrDefault(String str, Long l) {
            return (Long) super.getOrDefault((Object) str, (String) l);
        }

        public /* bridge */ Long remove(String str) {
            return (Long) super.remove((Object) str);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object get(Object obj) {
            if (obj instanceof String) {
                return get((String) obj);
            }
            return null;
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
            return !(obj instanceof String) ? obj2 : getOrDefault((String) obj, (Long) obj2);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object remove(Object obj) {
            if (obj instanceof String) {
                return remove((String) obj);
            }
            return null;
        }

        @Override // java.util.HashMap, java.util.Map
        public final /* bridge */ boolean remove(Object obj, Object obj2) {
            if ((obj instanceof String) && (obj2 instanceof Long)) {
                return remove((String) obj, (Long) obj2);
            }
            return false;
        }

        public /* bridge */ boolean remove(String str, Long l) {
            return super.remove((Object) str, (Object) l);
        }
    };

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AdPosition.values().length];
            try {
                iArr[AdPosition.SPLASH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdPosition.HOT_SPLASH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AdPosition.INTERSTITIAL_RUN_RECORD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AdPosition.INTERSTITIAL_HOME_REVERSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AdPosition.INTERSTITIAL_HOME_HOST.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AdPosition.HOME_NATIVE_EXPRESS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AdPosition.GAME_VIDEO_AD.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[AdPosition.RUN_RECORD_NATIVE_EXPRESS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[AdPosition.TIANMU_SUSPEND_AD.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private AdEventTrackingManager() {
    }

    private final String barrierFreeSwitch() {
        return "0";
    }

    private final synchronized void cleanMapCache() {
        Iterator<Map.Entry<String, Long>> it = trackingIdMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Long> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            long realLocalTime = getRealLocalTime();
            Long value = next.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
            if (Math.abs(realLocalTime - value.longValue()) > C.DEFAULT_SEEK_FORWARD_INCREMENT_MS) {
                it.remove();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SharedPreferences getAd_spf() {
        return (SharedPreferences) ad_spf.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<ADTrackingModel> getLocalDataList() {
        String string = getAd_spf().getString("ad_pv_data", "");
        if (string == null || string.length() <= 0) {
            return null;
        }
        return (List) GsonUtil.getInstance().fromJson(string, new TypeToken<List<? extends ADTrackingModel>>() { // from class: com.zjwh.android_wh_physicalfitness.statistics.AdEventTrackingManager$getLocalDataList$1
        }.getType());
    }

    private final long getRealLocalTime() {
        return ServerDate.INSTANCE.getServerDate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean rejectPVIdleHandler$lambda$0() {
        AdEventTrackingManager adEventTrackingManager = INSTANCE;
        if (Math.abs(adEventTrackingManager.getRealLocalTime() - saveLocalTime) < C.DEFAULT_SEEK_FORWARD_INCREMENT_MS) {
            return true;
        }
        saveLocalTime = adEventTrackingManager.getRealLocalTime();
        ArrayList<ADTrackingModel> arrayList = trackingModelList;
        if (arrayList.size() <= 0) {
            return true;
        }
        adEventTrackingManager.saveTracking(arrayList);
        adEventTrackingManager.cleanMapCache();
        return true;
    }

    @SuppressLint({"ApplySharedPref"})
    private final synchronized void saveTracking(ArrayList<ADTrackingModel> trackingModels) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getIO(), null, new AdEventTrackingManager$saveTracking$1(trackingModels, null), 2, null);
    }

    public static /* synthetic */ ADTrackingModel setSplashOrAd$default(AdEventTrackingManager adEventTrackingManager, int i, String str, Long l, Long l2, Integer num, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            num = null;
        }
        return adEventTrackingManager.setSplashOrAd(i, str, l, l2, num);
    }

    public static /* synthetic */ ADTrackingModel setTimeOrSwitchItem$default(AdEventTrackingManager adEventTrackingManager, int i, AdPosition adPosition, int i2, Long l, Long l2, Integer num, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        int i4 = i2;
        if ((i3 & 32) != 0) {
            num = null;
        }
        return adEventTrackingManager.setTimeOrSwitchItem(i, adPosition, i4, l, l2, num);
    }

    public static /* synthetic */ void statistics$default(AdEventTrackingManager adEventTrackingManager, ADTrackingModel aDTrackingModel, EventTrackingManager.ExposureModel exposureModel, int i, Object obj) {
        if ((i & 2) != 0) {
            exposureModel = EventTrackingManager.ExposureModel.NONE;
        }
        adEventTrackingManager.statistics(aDTrackingModel, exposureModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void uploadADTracking$default(AdEventTrackingManager adEventTrackingManager, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        adEventTrackingManager.uploadADTracking(list);
    }

    public final void rejectPVIdleHandler() {
        Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: o000OO0O
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                boolean rejectPVIdleHandler$lambda$0;
                rejectPVIdleHandler$lambda$0 = AdEventTrackingManager.rejectPVIdleHandler$lambda$0();
                return rejectPVIdleHandler$lambda$0;
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0048, code lost:
    
        if (r1 != 5) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.zjwh.android_wh_physicalfitness.statistics.ADTrackingModel setAdEventItem(int r20, boolean r21, @org.jetbrains.annotations.NotNull com.zjwh.android_wh_physicalfitness.advertise.AdPosition r22, int r23, @org.jetbrains.annotations.NotNull java.lang.String r24, @org.jetbrains.annotations.Nullable java.lang.Long r25, @org.jetbrains.annotations.Nullable java.lang.Long r26, @org.jetbrains.annotations.Nullable java.lang.Integer r27) {
        /*
            r19 = this;
            java.lang.String r0 = "ad"
            r1 = r22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "adId"
            r8 = r24
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.zjwh.android_wh_physicalfitness.statistics.ADTrackingModel r0 = new com.zjwh.android_wh_physicalfitness.statistics.ADTrackingModel
            int[] r2 = com.zjwh.android_wh_physicalfitness.statistics.AdEventTrackingManager.WhenMappings.$EnumSwitchMapping$0
            int r3 = r22.ordinal()
            r3 = r2[r3]
            java.lang.String r4 = "2"
            switch(r3) {
                case 1: goto L2e;
                case 2: goto L2e;
                case 3: goto L2b;
                case 4: goto L1d;
                case 5: goto L1d;
                case 6: goto L28;
                case 7: goto L25;
                case 8: goto L22;
                case 9: goto L1f;
                default: goto L1d;
            }
        L1d:
            r3 = r4
            goto L30
        L1f:
            java.lang.String r3 = "7"
            goto L30
        L22:
            java.lang.String r3 = "6"
            goto L30
        L25:
            java.lang.String r3 = "5"
            goto L30
        L28:
            java.lang.String r3 = "4"
            goto L30
        L2b:
            java.lang.String r3 = "3"
            goto L30
        L2e:
            java.lang.String r3 = "1"
        L30:
            r4 = 1
            r5 = r21 ^ 1
            long r6 = r19.getRealLocalTime()
            int r1 = r22.ordinal()
            r1 = r2[r1]
            r2 = 2
            if (r1 == r2) goto L4f
            r9 = 9
            if (r1 == r9) goto L4a
            r9 = 4
            if (r1 == r9) goto L4c
            r9 = 5
            if (r1 == r9) goto L4f
        L4a:
            r9 = r4
            goto L50
        L4c:
            r1 = 3
            r9 = r1
            goto L50
        L4f:
            r9 = r2
        L50:
            java.lang.String r11 = r19.barrierFreeSwitch()
            r1 = 0
            if (r25 == 0) goto L5d
            long r12 = r25.longValue()
            goto L5e
        L5d:
            r12 = r1
        L5e:
            if (r26 == 0) goto L64
            long r1 = r26.longValue()
        L64:
            r14 = r1
            if (r27 == 0) goto L6e
            int r1 = r27.intValue()
        L6b:
            r16 = r1
            goto L70
        L6e:
            r1 = 0
            goto L6b
        L70:
            r17 = 128(0x80, float:1.8E-43)
            r18 = 0
            r10 = 0
            r1 = r0
            r2 = r20
            r4 = r5
            r5 = r6
            r7 = r9
            r8 = r24
            r9 = r11
            r11 = r23
            r1.<init>(r2, r3, r4, r5, r7, r8, r9, r10, r11, r12, r14, r16, r17, r18)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.statistics.AdEventTrackingManager.setAdEventItem(int, boolean, com.zjwh.android_wh_physicalfitness.advertise.AdPosition, int, java.lang.String, java.lang.Long, java.lang.Long, java.lang.Integer):com.zjwh.android_wh_physicalfitness.statistics.ADTrackingModel");
    }

    @NotNull
    public final ADTrackingModel setInteractionStatistics(int type, boolean hasAd, @NotNull AdPosition ad, @NotNull String adId, int platformType, @Nullable Long strategyId, @Nullable Long crowdId, @Nullable Integer matchSourceType) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        Intrinsics.checkNotNullParameter(adId, "adId");
        int[] iArr = WhenMappings.$EnumSwitchMapping$0;
        String str = iArr[ad.ordinal()] == 3 ? "3" : "2";
        int i = !hasAd ? 1 : 0;
        long realLocalTime = getRealLocalTime();
        int i2 = iArr[ad.ordinal()];
        return new ADTrackingModel(type, str, i, realLocalTime, i2 != 4 ? i2 != 5 ? 1 : 2 : 3, adId, barrierFreeSwitch(), 0, platformType, strategyId != null ? strategyId.longValue() : 0L, crowdId != null ? crowdId.longValue() : 0L, matchSourceType != null ? matchSourceType.intValue() : 0, 128, null);
    }

    @NotNull
    public final ADTrackingModel setSplashOrAd(int startType, @NotNull String adPosition, @Nullable Long strategyId, @Nullable Long crowdId, @Nullable Integer matchSourceType) {
        Intrinsics.checkNotNullParameter(adPosition, "adPosition");
        return new ADTrackingModel(0, adPosition, 1, getRealLocalTime(), startType, "", barrierFreeSwitch(), 0, 0, strategyId != null ? strategyId.longValue() : 0L, crowdId != null ? crowdId.longValue() : 0L, matchSourceType != null ? matchSourceType.intValue() : 0, 128, null);
    }

    @NotNull
    public final ADTrackingModel setSplashStatistics(int type, boolean hasAd, int startType, int platformType, @Nullable Long strategyId, @Nullable Long crowdId, @Nullable Integer matchSourceType) {
        return new ADTrackingModel(type, "1", !hasAd ? 1 : 0, getRealLocalTime(), startType, "", barrierFreeSwitch(), 0, platformType, strategyId != null ? strategyId.longValue() : 0L, crowdId != null ? crowdId.longValue() : 0L, matchSourceType != null ? matchSourceType.intValue() : 0, 128, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003f, code lost:
    
        if (r1 != 5) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0054  */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.zjwh.android_wh_physicalfitness.statistics.ADTrackingModel setTimeOrSwitchItem(int r20, @org.jetbrains.annotations.NotNull com.zjwh.android_wh_physicalfitness.advertise.AdPosition r21, int r22, @org.jetbrains.annotations.Nullable java.lang.Long r23, @org.jetbrains.annotations.Nullable java.lang.Long r24, @org.jetbrains.annotations.Nullable java.lang.Integer r25) {
        /*
            r19 = this;
            java.lang.String r0 = "ad"
            r1 = r21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            com.zjwh.android_wh_physicalfitness.statistics.ADTrackingModel r0 = new com.zjwh.android_wh_physicalfitness.statistics.ADTrackingModel
            int[] r2 = com.zjwh.android_wh_physicalfitness.statistics.AdEventTrackingManager.WhenMappings.$EnumSwitchMapping$0
            int r3 = r21.ordinal()
            r3 = r2[r3]
            java.lang.String r4 = "2"
            switch(r3) {
                case 1: goto L27;
                case 2: goto L27;
                case 3: goto L24;
                case 4: goto L16;
                case 5: goto L16;
                case 6: goto L21;
                case 7: goto L1e;
                case 8: goto L1b;
                case 9: goto L18;
                default: goto L16;
            }
        L16:
            r3 = r4
            goto L29
        L18:
            java.lang.String r3 = "7"
            goto L29
        L1b:
            java.lang.String r3 = "6"
            goto L29
        L1e:
            java.lang.String r3 = "5"
            goto L29
        L21:
            java.lang.String r3 = "4"
            goto L29
        L24:
            java.lang.String r3 = "3"
            goto L29
        L27:
            java.lang.String r3 = "1"
        L29:
            long r5 = r19.getRealLocalTime()
            int r1 = r21.ordinal()
            r1 = r2[r1]
            r2 = 2
            if (r1 == r2) goto L45
            r4 = 9
            r7 = 1
            if (r1 == r4) goto L46
            r4 = 4
            if (r1 == r4) goto L42
            r4 = 5
            if (r1 == r4) goto L45
            goto L46
        L42:
            r1 = 3
            r7 = r1
            goto L46
        L45:
            r7 = r2
        L46:
            java.lang.String r9 = r19.barrierFreeSwitch()
            r1 = 0
            if (r23 == 0) goto L54
            long r10 = r23.longValue()
            r12 = r10
            goto L55
        L54:
            r12 = r1
        L55:
            if (r24 == 0) goto L5b
            long r1 = r24.longValue()
        L5b:
            r14 = r1
            if (r25 == 0) goto L65
            int r1 = r25.intValue()
        L62:
            r16 = r1
            goto L67
        L65:
            r1 = 0
            goto L62
        L67:
            r17 = 128(0x80, float:1.8E-43)
            r18 = 0
            r4 = 1
            java.lang.String r8 = ""
            r10 = 0
            r1 = r0
            r2 = r20
            r11 = r22
            r1.<init>(r2, r3, r4, r5, r7, r8, r9, r10, r11, r12, r14, r16, r17, r18)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.statistics.AdEventTrackingManager.setTimeOrSwitchItem(int, com.zjwh.android_wh_physicalfitness.advertise.AdPosition, int, java.lang.Long, java.lang.Long, java.lang.Integer):com.zjwh.android_wh_physicalfitness.statistics.ADTrackingModel");
    }

    public final void statistics(@NotNull ADTrackingModel model, @NotNull EventTrackingManager.ExposureModel exModel) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(exModel, "exModel");
        AppExtendKt.log(model.toString());
        FlowKt.launchIn(DiscoveryApiManager.INSTANCE.pvDataAd(model, new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.statistics.AdEventTrackingManager$statistics$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
            }
        }), scope);
    }

    public final void uploadADTracking(@Nullable List<ADTrackingModel> dataList) {
        if (dataList == null) {
            Log.d("tag", "------->> stater上报打点数据" + dataList);
            Log.d("javaClass", "trackingModelList " + trackingModelList);
            dataList = getLocalDataList();
            Log.d("tag", "------->>end 上报打点数据" + dataList);
        }
        List<ADTrackingModel> list = dataList;
        if (list == null || list.isEmpty()) {
            ArrayList<ADTrackingModel> arrayList = trackingModelList;
            if (arrayList.size() > 0) {
                saveTracking(arrayList);
                return;
            }
            return;
        }
        Log.d("javaClass", "------->> 上报打点数据 " + dataList);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0076  */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.zjwh.android_wh_physicalfitness.statistics.ADTrackingModel setAdEventItem(int r20, boolean r21, @org.jetbrains.annotations.NotNull com.zjwh.android_wh_physicalfitness.advertise.AdPosition r22, int r23, @org.jetbrains.annotations.NotNull java.lang.String r24, @org.jetbrains.annotations.Nullable java.lang.Long r25, @org.jetbrains.annotations.Nullable java.lang.Long r26, @org.jetbrains.annotations.Nullable java.lang.Integer r27, boolean r28) {
        /*
            r19 = this;
            java.lang.String r0 = "ad"
            r1 = r22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "adId"
            r8 = r24
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.zjwh.android_wh_physicalfitness.statistics.ADTrackingModel r0 = new com.zjwh.android_wh_physicalfitness.statistics.ADTrackingModel
            int[] r2 = com.zjwh.android_wh_physicalfitness.statistics.AdEventTrackingManager.WhenMappings.$EnumSwitchMapping$0
            int r3 = r22.ordinal()
            r3 = r2[r3]
            java.lang.String r4 = "2"
            switch(r3) {
                case 1: goto L2e;
                case 2: goto L2e;
                case 3: goto L2b;
                case 4: goto L1d;
                case 5: goto L1d;
                case 6: goto L28;
                case 7: goto L25;
                case 8: goto L22;
                case 9: goto L1f;
                default: goto L1d;
            }
        L1d:
            r3 = r4
            goto L30
        L1f:
            java.lang.String r3 = "7"
            goto L30
        L22:
            java.lang.String r3 = "6"
            goto L30
        L25:
            java.lang.String r3 = "5"
            goto L30
        L28:
            java.lang.String r3 = "4"
            goto L30
        L2b:
            java.lang.String r3 = "3"
            goto L30
        L2e:
            java.lang.String r3 = "1"
        L30:
            r4 = 1
            r5 = r21 ^ 1
            long r6 = r19.getRealLocalTime()
            int r1 = r22.ordinal()
            r1 = r2[r1]
            r2 = 2
            if (r1 == r2) goto L68
            r9 = 9
            if (r1 == r9) goto L66
            r9 = 4
            if (r1 == r9) goto L64
            r9 = 5
            if (r1 == r9) goto L68
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = r28
            java.lang.Object r1 = com.zjwh.android_wh_physicalfitness.utils.AppExtendKt.go(r1, r2)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
        L62:
            r9 = r1
            goto L69
        L64:
            r1 = 3
            goto L62
        L66:
            r9 = r4
            goto L69
        L68:
            r9 = r2
        L69:
            java.lang.String r11 = r19.barrierFreeSwitch()
            r1 = 0
            if (r25 == 0) goto L76
            long r12 = r25.longValue()
            goto L77
        L76:
            r12 = r1
        L77:
            if (r26 == 0) goto L7d
            long r1 = r26.longValue()
        L7d:
            r14 = r1
            if (r27 == 0) goto L87
            int r1 = r27.intValue()
        L84:
            r16 = r1
            goto L89
        L87:
            r1 = 0
            goto L84
        L89:
            r17 = 128(0x80, float:1.8E-43)
            r18 = 0
            r10 = 0
            r1 = r0
            r2 = r20
            r4 = r5
            r5 = r6
            r7 = r9
            r8 = r24
            r9 = r11
            r11 = r23
            r1.<init>(r2, r3, r4, r5, r7, r8, r9, r10, r11, r12, r14, r16, r17, r18)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.statistics.AdEventTrackingManager.setAdEventItem(int, boolean, com.zjwh.android_wh_physicalfitness.advertise.AdPosition, int, java.lang.String, java.lang.Long, java.lang.Long, java.lang.Integer, boolean):com.zjwh.android_wh_physicalfitness.statistics.ADTrackingModel");
    }
}
