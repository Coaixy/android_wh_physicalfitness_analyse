package com.zjwh.android_wh_physicalfitness.mvi.run;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.entity.database.MyLocation;
import com.zjwh.android_wh_physicalfitness.utils.GZipHelper;
import com.zjwh.android_wh_physicalfitness.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\t\u001a \u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u0001\u001a,\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\f2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u0001\u001a-\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0011\u001aC\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0002\u0010\u0018\u001a\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u0006\u001a\u0010\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u0015H\u0002\u001a\u0018\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0004H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"ALTITUDE_CHART_GROUP_BY_POINT_DEFAULT", "", "PACE_CHART_GROUP_BY_POINT_DEFAULT", "PACE_CHART_USE_MINUTE_BUCKETS_MIN_SPAN_SEC", "", "buildAltitudeChartJsonFromLocations", "", "points", "", "Lcom/zjwh/android_wh_physicalfitness/entity/database/MyLocation;", "groupByPoint", "buildPaceChartPayloadFromLocations", "", "", "buildStepFreqChartPayload", "stepsPerTenSecZipOrPlain", "runTotalTimeSec", "(Ljava/lang/String;Ljava/lang/Long;)Ljava/util/Map;", "buildStrideChartPayload", "speedPerTenSecZipOrPlain", "totalDisMeters", "", "totalSteps", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;)Ljava/util/Map;", "decompressOrRaw", "raw", "floorAltitudeSummary", "x", "tenSecSegmentMinuteKey", "endMs", "startMs", "sportsword_1_3_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPaceChartFromLocations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaceChartFromLocations.kt\ncom/zjwh/android_wh_physicalfitness/mvi/run/PaceChartFromLocationsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,302:1\n1#2:303\n1#2:324\n766#3:304\n857#3,2:305\n1603#3,9:314\n1855#3:323\n1856#3:325\n1612#3:326\n1549#3:327\n1620#3,3:328\n766#3:331\n857#3,2:332\n1963#3,14:334\n1549#3:355\n1620#3,3:356\n1549#3:366\n1620#3,3:367\n1549#3:377\n1620#3,3:378\n372#4,7:307\n372#4,7:348\n372#4,7:359\n372#4,7:370\n*S KotlinDebug\n*F\n+ 1 PaceChartFromLocations.kt\ncom/zjwh/android_wh_physicalfitness/mvi/run/PaceChartFromLocationsKt\n*L\n87#1:324\n62#1:304\n62#1:305,2\n87#1:314,9\n87#1:323\n87#1:325\n87#1:326\n96#1:327\n96#1:328,3\n97#1:331\n97#1:332,2\n97#1:334,14\n150#1:355\n150#1:356,3\n220#1:366\n220#1:367,3\n280#1:377\n280#1:378,3\n84#1:307,7\n147#1:348,7\n216#1:359,7\n277#1:370,7\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class PaceChartFromLocationsKt {
    public static final boolean ALTITUDE_CHART_GROUP_BY_POINT_DEFAULT = true;
    public static final boolean PACE_CHART_GROUP_BY_POINT_DEFAULT = true;
    private static final long PACE_CHART_USE_MINUTE_BUCKETS_MIN_SPAN_SEC = 60;

    @NotNull
    public static final String buildAltitudeChartJsonFromLocations(@Nullable List<? extends MyLocation> list, boolean z) {
        List list2;
        List<? extends MyLocation> list3 = list;
        if (list3 == null || list3.isEmpty()) {
            return "{}";
        }
        if (z) {
            List createListBuilder = CollectionsKt.createListBuilder();
            for (MyLocation myLocation : list) {
                if (myLocation.getType() != -1) {
                    double bdA = myLocation.getBdA();
                    if (bdA != 0.0d) {
                        createListBuilder.add(MapsKt.mapOf(TuplesKt.to(CrashHianalyticsData.TIME, Integer.valueOf((int) myLocation.getTotalTime())), TuplesKt.to("value", Double.valueOf(bdA))));
                    }
                }
            }
            list2 = CollectionsKt.build(createListBuilder);
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (MyLocation myLocation2 : list) {
                if (myLocation2.getType() != -1) {
                    double bdA2 = myLocation2.getBdA();
                    if (bdA2 != 0.0d) {
                        Integer valueOf = Integer.valueOf(((((int) myLocation2.getTotalTime()) / 60) + 1) * 60);
                        Object obj = linkedHashMap.get(valueOf);
                        if (obj == null) {
                            obj = new ArrayList();
                            linkedHashMap.put(valueOf, obj);
                        }
                        ((List) obj).add(Double.valueOf(bdA2));
                    }
                }
            }
            if (linkedHashMap.isEmpty()) {
                return "{}";
            }
            Set keySet = linkedHashMap.keySet();
            Intrinsics.checkNotNullExpressionValue(keySet, "<get-keys>(...)");
            List sorted = CollectionsKt.sorted(keySet);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(sorted, 10));
            Iterator it = sorted.iterator();
            while (it.hasNext()) {
                int intValue = ((Number) it.next()).intValue();
                Intrinsics.checkNotNull(linkedHashMap.get(Integer.valueOf(intValue)));
                arrayList.add(MapsKt.mapOf(TuplesKt.to(CrashHianalyticsData.TIME, Integer.valueOf(intValue)), TuplesKt.to("value", Double.valueOf(Math.round(CollectionsKt.averageOfDouble((List) r4) * 10.0d) / 10.0d))));
            }
            list2 = arrayList;
        }
        if (list2.isEmpty()) {
            return "{}";
        }
        Iterator it2 = list2.iterator();
        double d = -1.7976931348623157E308d;
        double d2 = Double.MAX_VALUE;
        while (it2.hasNext()) {
            Object obj2 = ((Map) it2.next()).get("value");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Number");
            double doubleValue = ((Number) obj2).doubleValue();
            if (doubleValue > d) {
                d = doubleValue;
            }
            if (doubleValue < d2) {
                d2 = doubleValue;
            }
        }
        String json = GsonUtil.getInstance().toJson(MapsKt.mapOf(TuplesKt.to("data", list2), TuplesKt.to("maxValue", Double.valueOf(floorAltitudeSummary(d))), TuplesKt.to("minValue", Double.valueOf(floorAltitudeSummary(d2)))));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public static /* synthetic */ String buildAltitudeChartJsonFromLocations$default(List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return buildAltitudeChartJsonFromLocations(list, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x016c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x011b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0275  */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.Map<java.lang.String, java.lang.Object> buildPaceChartPayloadFromLocations(@org.jetbrains.annotations.Nullable java.util.List<? extends com.zjwh.android_wh_physicalfitness.entity.database.MyLocation> r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 639
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.run.PaceChartFromLocationsKt.buildPaceChartPayloadFromLocations(java.util.List, boolean):java.util.Map");
    }

    public static /* synthetic */ Map buildPaceChartPayloadFromLocations$default(List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return buildPaceChartPayloadFromLocations(list, z);
    }

    @NotNull
    public static final Map<String, Object> buildStepFreqChartPayload(@Nullable String str, @Nullable Long l) {
        JSONArray jSONArray;
        int i;
        long j;
        String decompressOrRaw = decompressOrRaw(str);
        if (decompressOrRaw == null) {
            return MapsKt.emptyMap();
        }
        try {
            JSONArray jSONArray2 = new JSONArray(decompressOrRaw);
            if (jSONArray2.length() == 0) {
                return MapsKt.emptyMap();
            }
            int i2 = 0;
            long optLong = jSONArray2.getJSONObject(0).optLong("beginTime", 0L);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int length = jSONArray2.length();
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            int i8 = Integer.MAX_VALUE;
            while (i3 < length) {
                JSONObject jSONObject = jSONArray2.getJSONObject(i3);
                if (jSONObject.optInt(CommonConstant.ReqAccessTokenParam.STATE_LABEL, i2) == 0) {
                    int optInt = jSONObject.optInt("stepsNum", i2);
                    jSONArray = jSONArray2;
                    long j2 = optLong;
                    long optLong2 = jSONObject.optLong(br.f.h, 0L);
                    long optLong3 = (optLong2 - jSONObject.optLong("beginTime", 0L)) / 1000;
                    i = length;
                    long coerceAtLeast = RangesKt.coerceAtLeast(optLong3, 1L);
                    if (optInt > 0) {
                        i5 += optInt;
                        int i9 = (int) ((optInt * 60) / coerceAtLeast);
                        i6 += i9;
                        i4++;
                        if (i9 > i7) {
                            i7 = i9;
                        }
                        if (i9 < i8) {
                            i8 = i9;
                        }
                        j = j2;
                        Integer valueOf = Integer.valueOf(tenSecSegmentMinuteKey(optLong2, j));
                        Object obj = linkedHashMap.get(valueOf);
                        if (obj == null) {
                            obj = new ArrayList();
                            linkedHashMap.put(valueOf, obj);
                        }
                        ((List) obj).add(Integer.valueOf(i9));
                    } else {
                        j = j2;
                    }
                } else {
                    jSONArray = jSONArray2;
                    i = length;
                    j = optLong;
                }
                i3++;
                optLong = j;
                length = i;
                jSONArray2 = jSONArray;
                i2 = 0;
            }
            if (i4 == 0) {
                return MapsKt.emptyMap();
            }
            Set keySet = linkedHashMap.keySet();
            Intrinsics.checkNotNullExpressionValue(keySet, "<get-keys>(...)");
            List sorted = CollectionsKt.sorted(keySet);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(sorted, 10));
            Iterator it = sorted.iterator();
            while (it.hasNext()) {
                int intValue = ((Number) it.next()).intValue();
                Object obj2 = linkedHashMap.get(Integer.valueOf(intValue));
                Intrinsics.checkNotNull(obj2);
                List list = (List) obj2;
                Pair pair = TuplesKt.to(CrashHianalyticsData.TIME, Integer.valueOf(intValue));
                Integer num = (Integer) CollectionsKt.minOrNull((Iterable) list);
                Pair pair2 = TuplesKt.to("minValue", Integer.valueOf(num != null ? num.intValue() : 0));
                Integer num2 = (Integer) CollectionsKt.maxOrNull((Iterable) list);
                arrayList.add(MapsKt.mapOf(pair, pair2, TuplesKt.to("maxValue", Integer.valueOf(num2 != null ? num2.intValue() : 0))));
            }
            int roundToInt = (l == null || l.longValue() <= 0 || i5 <= 0) ? i6 / i4 : MathKt.roundToInt((i5 * 60.0f) / l.longValue());
            Pair pair3 = TuplesKt.to("data", arrayList);
            Pair pair4 = TuplesKt.to("avgValue", Integer.valueOf(roundToInt));
            Pair pair5 = TuplesKt.to("maxValue", Integer.valueOf(i7));
            if (i8 >= Integer.MAX_VALUE) {
                i8 = 0;
            }
            return MapsKt.mapOf(pair3, pair4, pair5, TuplesKt.to("minValue", Integer.valueOf(i8)));
        } catch (Exception unused) {
            return MapsKt.emptyMap();
        }
    }

    public static /* synthetic */ Map buildStepFreqChartPayload$default(String str, Long l, int i, Object obj) {
        if ((i & 2) != 0) {
            l = null;
        }
        return buildStepFreqChartPayload(str, l);
    }

    @NotNull
    public static final Map<String, Object> buildStrideChartPayload(@Nullable String str, @Nullable String str2, @Nullable Double d, @Nullable Integer num) {
        String decompressOrRaw;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        long j;
        String decompressOrRaw2 = decompressOrRaw(str);
        if (decompressOrRaw2 != null && (decompressOrRaw = decompressOrRaw(str2)) != null) {
            try {
                JSONArray jSONArray3 = new JSONArray(decompressOrRaw2);
                JSONArray jSONArray4 = new JSONArray(decompressOrRaw);
                if (jSONArray3.length() != 0 && jSONArray4.length() != 0) {
                    int i = 0;
                    Long valueOf = Long.valueOf(Math.min(jSONArray3.getJSONObject(0).optLong("beginTime", Long.MAX_VALUE), jSONArray4.getJSONObject(0).optLong("beginTime", Long.MAX_VALUE)));
                    if (valueOf.longValue() == Long.MAX_VALUE) {
                        valueOf = null;
                    }
                    if (valueOf == null) {
                        return MapsKt.emptyMap();
                    }
                    long longValue = valueOf.longValue();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int min = Math.min(jSONArray3.length(), jSONArray4.length());
                    double d2 = Double.MAX_VALUE;
                    int i2 = 0;
                    int i3 = 0;
                    double d3 = 0.0d;
                    double d4 = 0.0d;
                    while (i2 < min) {
                        JSONObject jSONObject = jSONArray4.getJSONObject(i2);
                        if (jSONObject.optInt(CommonConstant.ReqAccessTokenParam.STATE_LABEL, i) == 0) {
                            int optInt = jSONObject.optInt("stepsNum", i);
                            jSONArray = jSONArray4;
                            jSONArray2 = jSONArray3;
                            long j2 = longValue;
                            double optDouble = jSONArray3.getJSONObject(i2).optDouble("distance", 0.0d);
                            if (optInt <= 0 || optDouble <= 0.0d) {
                                j = j2;
                            } else {
                                d3 += optDouble;
                                i3 += optInt;
                                double d5 = (optDouble / optInt) * 100.0d;
                                if (d5 > d4) {
                                    d4 = d5;
                                }
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                long optLong = jSONObject.optLong(br.f.h, 0L);
                                j = j2;
                                Integer valueOf2 = Integer.valueOf(tenSecSegmentMinuteKey(optLong, j));
                                Object obj = linkedHashMap.get(valueOf2);
                                if (obj == null) {
                                    obj = new ArrayList();
                                    linkedHashMap.put(valueOf2, obj);
                                }
                                ((List) obj).add(Double.valueOf(d5));
                            }
                        } else {
                            jSONArray = jSONArray4;
                            jSONArray2 = jSONArray3;
                            j = longValue;
                        }
                        i2++;
                        longValue = j;
                        jSONArray4 = jSONArray;
                        jSONArray3 = jSONArray2;
                        i = 0;
                    }
                    if (i3 > 0 && !linkedHashMap.isEmpty()) {
                        Set keySet = linkedHashMap.keySet();
                        Intrinsics.checkNotNullExpressionValue(keySet, "<get-keys>(...)");
                        List sorted = CollectionsKt.sorted(keySet);
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(sorted, 10));
                        Iterator it = sorted.iterator();
                        while (it.hasNext()) {
                            int intValue = ((Number) it.next()).intValue();
                            Object obj2 = linkedHashMap.get(Integer.valueOf(intValue));
                            Intrinsics.checkNotNull(obj2);
                            List list = (List) obj2;
                            Double minOrNull = CollectionsKt.minOrNull((Iterable<? extends Double>) list);
                            Intrinsics.checkNotNull(minOrNull);
                            double doubleValue = minOrNull.doubleValue();
                            Double maxOrNull = CollectionsKt.maxOrNull((Iterable<? extends Double>) list);
                            Intrinsics.checkNotNull(maxOrNull);
                            arrayList.add(MapsKt.mapOf(TuplesKt.to(CrashHianalyticsData.TIME, Integer.valueOf(intValue)), TuplesKt.to("minValue", Integer.valueOf(MathKt.roundToInt(doubleValue))), TuplesKt.to("maxValue", Integer.valueOf(MathKt.roundToInt(maxOrNull.doubleValue())))));
                        }
                        return MapsKt.mapOf(TuplesKt.to("data", arrayList), TuplesKt.to("avgValue", Double.valueOf((d == null || d.doubleValue() <= 0.0d || num == null || num.intValue() <= 0) ? Math.rint((d3 * 100.0d) / i3) : Math.rint((d.doubleValue() * 100.0d) / num.intValue()))), TuplesKt.to("maxValue", Double.valueOf(MathKt.roundToInt(d4))), TuplesKt.to("minValue", Double.valueOf(MathKt.roundToInt(d2))));
                    }
                    return MapsKt.emptyMap();
                }
                return MapsKt.emptyMap();
            } catch (Exception unused) {
                return MapsKt.emptyMap();
            }
        }
        return MapsKt.emptyMap();
    }

    public static /* synthetic */ Map buildStrideChartPayload$default(String str, String str2, Double d, Integer num, int i, Object obj) {
        if ((i & 4) != 0) {
            d = null;
        }
        if ((i & 8) != 0) {
            num = null;
        }
        return buildStrideChartPayload(str, str2, d, num);
    }

    @Nullable
    public static final String decompressOrRaw(@Nullable String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        String uncompress = GZipHelper.INSTANCE.uncompress(str);
        if (uncompress != null) {
            if (!(!StringsKt.isBlank(uncompress))) {
                uncompress = null;
            }
            if (uncompress != null) {
                return uncompress;
            }
        }
        if (StringsKt.startsWith$default(StringsKt.trimStart((CharSequence) str).toString(), "[", false, 2, (Object) null) || StringsKt.startsWith$default(StringsKt.trimStart((CharSequence) str).toString(), "{", false, 2, (Object) null)) {
            return str;
        }
        return null;
    }

    private static final double floorAltitudeSummary(double d) {
        return Math.floor(d * 10.0d) / 10.0d;
    }

    private static final int tenSecSegmentMinuteKey(long j, long j2) {
        return (((RangesKt.coerceAtLeast((int) ((j - j2) / 1000), 1) - 1) / 60) + 1) * 60;
    }
}
