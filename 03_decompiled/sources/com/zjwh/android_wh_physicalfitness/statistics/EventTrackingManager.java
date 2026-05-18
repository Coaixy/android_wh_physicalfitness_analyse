package com.zjwh.android_wh_physicalfitness.statistics;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import android.os.Looper;
import android.os.MessageQueue;
import com.google.android.exoplayer2.C;
import com.google.gson.reflect.TypeToken;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import com.zjwh.android_wh_physicalfitness.statistics.EventTrackingManager;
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
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u00018B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\"\u001a\u00020#H\u0002J\u0006\u0010$\u001a\u00020%J\u0010\u0010&\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010'H\u0002J\b\u0010(\u001a\u00020\u0011H\u0002J\u000e\u0010)\u001a\u00020#H\u0082@¢\u0006\u0002\u0010*J(\u0010+\u001a\u00020#2\u0006\u0010,\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u001c2\b\b\u0002\u0010.\u001a\u00020\u0011H\u0082@¢\u0006\u0002\u0010/J\u0006\u00100\u001a\u00020#J \u00101\u001a\u00020#2\u0016\u00102\u001a\u0012\u0012\u0004\u0012\u00020 0\u001fj\b\u0012\u0004\u0012\u00020 `!H\u0003J \u00103\u001a\u00020#2\u0006\u0010,\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u001c2\b\b\u0002\u00104\u001a\u000205J\u0018\u00106\u001a\u00020%2\u0010\b\u0002\u00107\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010'R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0014\u001a\n \u0016*\u0004\u0018\u00010\u00150\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u0017\u0010\u0018R*\u0010\u001a\u001a\u001e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00110\u001bj\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0011`\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020 0\u001fj\b\u0012\u0004\u0012\u00020 `!X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/statistics/EventTrackingManager;", "", "()V", "CACHE_SIZE", "", "HIGH_SPACE_TIME", "LOW_SPACE_TIME", "SAVE_SPACE_TIME", "dailyActiveDao", "Lcom/zjwh/android_wh_physicalfitness/statistics/DailyActiveDao;", "getDailyActiveDao", "()Lcom/zjwh/android_wh_physicalfitness/statistics/DailyActiveDao;", "dailyActiveDao$delegate", "Lkotlin/Lazy;", "databaseMutex", "Ljava/util/concurrent/locks/ReentrantLock;", "saveLocalTime", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "spf", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "getSpf", "()Landroid/content/SharedPreferences;", "spf$delegate", "trackingIdMap", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/LinkedHashMap;", "trackingModelList", "Ljava/util/ArrayList;", "Lcom/zjwh/android_wh_physicalfitness/statistics/TrackingModel;", "Lkotlin/collections/ArrayList;", "cleanMapCache", "", "deleteJob", "Lkotlinx/coroutines/Job;", "getLocalDataList", "", "getRealLocalTime", "performDeleteOperation", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "performInsertOperation", "mode", "itemId", "createTime", "(ILjava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rejectPVIdleHandler", "saveTracking", "trackingModels", "statistics", "exModel", "Lcom/zjwh/android_wh_physicalfitness/statistics/EventTrackingManager$ExposureModel;", "uploadTracking", "dataList", "ExposureModel", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class EventTrackingManager {
    private static final int CACHE_SIZE = 150;
    private static final int HIGH_SPACE_TIME = 15000;
    private static final int LOW_SPACE_TIME = 3000;
    private static final int SAVE_SPACE_TIME = 15000;
    private static long saveLocalTime;

    @NotNull
    public static final EventTrackingManager INSTANCE = new EventTrackingManager();

    /* renamed from: spf$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy spf = LazyKt.lazy(new Function0<SharedPreferences>() { // from class: com.zjwh.android_wh_physicalfitness.statistics.EventTrackingManager$spf$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final SharedPreferences invoke() {
            return MyApplication.INSTANCE.getMInstance().getSharedPreferences("PV_DB", 0);
        }
    });

    /* renamed from: dailyActiveDao$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy dailyActiveDao = LazyKt.lazy(new Function0<DailyActiveDao>() { // from class: com.zjwh.android_wh_physicalfitness.statistics.EventTrackingManager$dailyActiveDao$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final DailyActiveDao invoke() {
            return DailyActiveDatabase.INSTANCE.getDatabase(MyApplication.INSTANCE.getMInstance()).dailyActiveDao();
        }
    });

    @NotNull
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO());

    @NotNull
    private static final ReentrantLock databaseMutex = new ReentrantLock();

    @NotNull
    private static final ArrayList<TrackingModel> trackingModelList = new ArrayList<>();

    @NotNull
    private static final LinkedHashMap<String, Long> trackingIdMap = new LinkedHashMap<String, Long>() { // from class: com.zjwh.android_wh_physicalfitness.statistics.EventTrackingManager$trackingIdMap$1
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

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/statistics/EventTrackingManager$ExposureModel;", "", "(Ljava/lang/String;I)V", "HIGH", "LOW", "NONE", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class ExposureModel {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ExposureModel[] $VALUES;
        public static final ExposureModel HIGH = new ExposureModel("HIGH", 0);
        public static final ExposureModel LOW = new ExposureModel("LOW", 1);
        public static final ExposureModel NONE = new ExposureModel("NONE", 2);

        private static final /* synthetic */ ExposureModel[] $values() {
            return new ExposureModel[]{HIGH, LOW, NONE};
        }

        static {
            ExposureModel[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ExposureModel(String str, int i) {
        }

        @NotNull
        public static EnumEntries<ExposureModel> getEntries() {
            return $ENTRIES;
        }

        public static ExposureModel valueOf(String str) {
            return (ExposureModel) Enum.valueOf(ExposureModel.class, str);
        }

        public static ExposureModel[] values() {
            return (ExposureModel[]) $VALUES.clone();
        }
    }

    private EventTrackingManager() {
    }

    private final synchronized void cleanMapCache() {
        try {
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
            Log.d("tag", "---->> 清除map  剩余size " + trackingIdMap.size());
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DailyActiveDao getDailyActiveDao() {
        return (DailyActiveDao) dailyActiveDao.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<TrackingModel> getLocalDataList() {
        String string = getSpf().getString("pv_data", "");
        if (string == null || string.length() <= 0) {
            return null;
        }
        return (List) GsonUtil.getInstance().fromJson(string, new TypeToken<List<? extends TrackingModel>>() { // from class: com.zjwh.android_wh_physicalfitness.statistics.EventTrackingManager$getLocalDataList$1
        }.getType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long getRealLocalTime() {
        return ServerDate.INSTANCE.getServerDate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SharedPreferences getSpf() {
        return (SharedPreferences) spf.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object performDeleteOperation(Continuation<? super Unit> continuation) {
        Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new EventTrackingManager$performDeleteOperation$2(null), continuation);
        return withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object performInsertOperation(int i, String str, long j, Continuation<? super Unit> continuation) {
        Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new EventTrackingManager$performInsertOperation$2(i, str, j, null), continuation);
        return withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit.INSTANCE;
    }

    public static /* synthetic */ Object performInsertOperation$default(EventTrackingManager eventTrackingManager, int i, String str, long j, Continuation continuation, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            j = 0;
        }
        return eventTrackingManager.performInsertOperation(i, str, j, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean rejectPVIdleHandler$lambda$0() {
        EventTrackingManager eventTrackingManager = INSTANCE;
        if (Math.abs(eventTrackingManager.getRealLocalTime() - saveLocalTime) < C.DEFAULT_SEEK_FORWARD_INCREMENT_MS) {
            return true;
        }
        saveLocalTime = eventTrackingManager.getRealLocalTime();
        ArrayList<TrackingModel> arrayList = trackingModelList;
        if (arrayList.size() <= 0) {
            return true;
        }
        eventTrackingManager.saveTracking(arrayList);
        eventTrackingManager.cleanMapCache();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ApplySharedPref"})
    public final synchronized void saveTracking(ArrayList<TrackingModel> trackingModels) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getIO(), null, new EventTrackingManager$saveTracking$1(trackingModels, null), 2, null);
    }

    public static /* synthetic */ void statistics$default(EventTrackingManager eventTrackingManager, int i, String str, ExposureModel exposureModel, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            exposureModel = ExposureModel.NONE;
        }
        eventTrackingManager.statistics(i, str, exposureModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Job uploadTracking$default(EventTrackingManager eventTrackingManager, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        return eventTrackingManager.uploadTracking(list);
    }

    @NotNull
    public final Job deleteJob() {
        Job launch$default;
        launch$default = BuildersKt__Builders_commonKt.launch$default(scope, null, null, new EventTrackingManager$deleteJob$1(null), 3, null);
        return launch$default;
    }

    public final void rejectPVIdleHandler() {
        Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: jk
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                boolean rejectPVIdleHandler$lambda$0;
                rejectPVIdleHandler$lambda$0 = EventTrackingManager.rejectPVIdleHandler$lambda$0();
                return rejectPVIdleHandler$lambda$0;
            }
        });
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new EventTrackingManager$rejectPVIdleHandler$2(null), 3, null);
    }

    public final void statistics(int mode, @NotNull String itemId, @NotNull ExposureModel exModel) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(exModel, "exModel");
        synchronized (this) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getDefault(), null, new EventTrackingManager$statistics$1$1(exModel, mode, itemId, null), 2, null);
        }
    }

    @NotNull
    public final Job uploadTracking(@Nullable List<TrackingModel> dataList) {
        Job launch$default;
        launch$default = BuildersKt__Builders_commonKt.launch$default(scope, null, null, new EventTrackingManager$uploadTracking$1(dataList, null), 3, null);
        return launch$default;
    }
}
