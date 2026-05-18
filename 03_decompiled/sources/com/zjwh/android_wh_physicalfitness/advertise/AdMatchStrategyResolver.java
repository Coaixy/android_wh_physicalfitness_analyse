package com.zjwh.android_wh_physicalfitness.advertise;

import com.zjwh.android_wh_physicalfitness.entity.ad.AdUserMatchDTO;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u00014B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0004H\u0002J\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0016H\u0002J*\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\u00162\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004J\u000e\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0014J$\u0010\u001d\u001a\u00020\u001e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\u00162\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"J\u001c\u0010#\u001a\u00020\u001e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\u00162\u0006\u0010\u001f\u001a\u00020 J\u000e\u0010$\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 J\u0016\u0010%\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u00042\u0006\u0010'\u001a\u00020(J$\u0010)\u001a\u00020\u001e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\u00162\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004J\u0018\u0010*\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\"J\u0016\u0010+\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u00042\u0006\u0010'\u001a\u00020(J,\u0010,\u001a\u00020\u001e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\u00162\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\"J&\u0010-\u001a\u0004\u0018\u00010\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\u00162\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"J\u001e\u0010.\u001a\u0004\u0018\u00010\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\u00162\u0006\u0010\u001f\u001a\u00020 J&\u0010/\u001a\u0004\u0018\u00010\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\u00162\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004J.\u00100\u001a\u0004\u0018\u00010\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\u00162\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\"J\u001a\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004022\u0006\u0010\u001f\u001a\u00020 J\"\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004022\u0006\u0010&\u001a\u00020\u00042\u0006\u0010'\u001a\u00020(R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/advertise/AdMatchStrategyResolver;", "", "()V", "COLD_HOT_COLD", "", "COLD_HOT_HOT", "COLD_HOT_NONE", "SLOT_HOME_FEED", "SLOT_HOME_INTERSTITIAL", "SLOT_MINE_FEED", "SLOT_RUN_END", "SLOT_RUN_END_FEED", "SLOT_SPLASH", "SLOT_TIANMU", "SLOT_XYZ", "convertToMillis", "", "value", "unit", "dominantAmongAllowed", "Lcom/zjwh/android_wh_physicalfitness/entity/ad/AdUserMatchDTO;", "strategies", "", "filteredStrategies", "list", "slotType", "coldHotType", "intervalMillis", "dto", "pvIds", "Lcom/zjwh/android_wh_physicalfitness/advertise/AdPvTrackIds;", "ad", "Lcom/zjwh/android_wh_physicalfitness/advertise/AdPosition;", "mode", "Lcom/zjwh/android_wh_physicalfitness/advertise/AdMatchStrategyResolver$Mode;", "pvIdsBestEffort", "pvIdsBestEffortForAd", "pvIdsBestEffortForEnterPage", "startType", "adPosition", "", "pvIdsBestEffortForSlot", "pvIdsForAd", "pvIdsForEnterPage", "pvIdsForSlot", "resolveDto", "resolveDtoBestEffort", "resolveDtoBestEffortForSlot", "resolveDtoForSlot", "slotAndColdForAd", "Lkotlin/Pair;", "slotAndColdForEnterPage", "Mode", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAdMatchStrategyResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdMatchStrategyResolver.kt\ncom/zjwh/android_wh_physicalfitness/advertise/AdMatchStrategyResolver\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,205:1\n766#2:206\n857#2,2:207\n766#2:209\n857#2,2:210\n288#2,2:212\n288#2,2:214\n1747#2,3:216\n766#2:220\n857#2,2:221\n1#3:219\n*S KotlinDebug\n*F\n+ 1 AdMatchStrategyResolver.kt\ncom/zjwh/android_wh_physicalfitness/advertise/AdMatchStrategyResolver\n*L\n77#1:206\n77#1:207,2\n81#1:209\n81#1:210,2\n105#1:212,2\n123#1:214,2\n193#1:216,3\n196#1:220\n196#1:221,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class AdMatchStrategyResolver {
    private static final int COLD_HOT_COLD = 1;
    private static final int COLD_HOT_HOT = 2;
    private static final int COLD_HOT_NONE = 0;

    @NotNull
    public static final AdMatchStrategyResolver INSTANCE = new AdMatchStrategyResolver();
    private static final int SLOT_HOME_FEED = 4;
    private static final int SLOT_HOME_INTERSTITIAL = 2;
    private static final int SLOT_MINE_FEED = 6;
    private static final int SLOT_RUN_END = 3;
    private static final int SLOT_RUN_END_FEED = 5;
    private static final int SLOT_SPLASH = 1;
    private static final int SLOT_TIANMU = 9;
    private static final int SLOT_XYZ = 8;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/advertise/AdMatchStrategyResolver$Mode;", "", "(Ljava/lang/String;I)V", "DOMINANT_HIT", "BLOCKING_POLICY", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Mode {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Mode[] $VALUES;
        public static final Mode DOMINANT_HIT = new Mode("DOMINANT_HIT", 0);
        public static final Mode BLOCKING_POLICY = new Mode("BLOCKING_POLICY", 1);

        private static final /* synthetic */ Mode[] $values() {
            return new Mode[]{DOMINANT_HIT, BLOCKING_POLICY};
        }

        static {
            Mode[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private Mode(String str, int i) {
        }

        @NotNull
        public static EnumEntries<Mode> getEntries() {
            return $ENTRIES;
        }

        public static Mode valueOf(String str) {
            return (Mode) Enum.valueOf(Mode.class, str);
        }

        public static Mode[] values() {
            return (Mode[]) $VALUES.clone();
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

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
                iArr[AdPosition.INTERSTITIAL_HOME_INFORMATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AdPosition.INTERSTITIAL_HOME_HOST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AdPosition.INTERSTITIAL_HOME_REVERSE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AdPosition.INTERSTITIAL_RUN_RECORD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AdPosition.HOME_NATIVE_EXPRESS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[AdPosition.RUN_RECORD_NATIVE_EXPRESS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[AdPosition.INTERSTITIAL_MINE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[AdPosition.GAME_VIDEO_AD.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[AdPosition.TIANMU_SUSPEND_AD.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Mode.values().length];
            try {
                iArr2[Mode.BLOCKING_POLICY.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[Mode.DOMINANT_HIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private AdMatchStrategyResolver() {
    }

    private final long convertToMillis(long value, int unit) {
        int i;
        if (unit != 1) {
            if (unit == 2) {
                i = 60;
            } else if (unit == 3) {
                i = 3600;
            } else if (unit == 4) {
                i = 86400;
            }
            value *= i;
        }
        return value * 1000;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.util.List<com.zjwh.android_wh_physicalfitness.entity.ad.AdUserMatchDTO>] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.util.ArrayList, java.util.Collection] */
    private final AdUserMatchDTO dominantAmongAllowed(List<AdUserMatchDTO> strategies) {
        Iterable iterable = (Iterable) strategies;
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                Long isShow = ((AdUserMatchDTO) it.next()).isShow();
                if ((isShow != null ? isShow.longValue() : 1L) == 0) {
                    return null;
                }
            }
        }
        Iterator it2 = iterable.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        long intervalMillis = INSTANCE.intervalMillis((AdUserMatchDTO) it2.next());
        while (it2.hasNext()) {
            long intervalMillis2 = INSTANCE.intervalMillis((AdUserMatchDTO) it2.next());
            if (intervalMillis < intervalMillis2) {
                intervalMillis = intervalMillis2;
            }
        }
        if (intervalMillis > 0) {
            strategies = new ArrayList<>();
            for (Object obj : iterable) {
                if (INSTANCE.intervalMillis((AdUserMatchDTO) obj) == intervalMillis) {
                    strategies.add(obj);
                }
            }
        }
        final Comparator comparator = new Comparator() { // from class: com.zjwh.android_wh_physicalfitness.advertise.AdMatchStrategyResolver$dominantAmongAllowed$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Long strategyId = ((AdUserMatchDTO) t).getStrategyId();
                if (strategyId == null) {
                    strategyId = r0;
                }
                Long strategyId2 = ((AdUserMatchDTO) t2).getStrategyId();
                return ComparisonsKt.compareValues(strategyId, strategyId2 != null ? strategyId2 : 0L);
            }
        };
        return (AdUserMatchDTO) CollectionsKt.maxWithOrNull((Iterable) strategies, new Comparator() { // from class: com.zjwh.android_wh_physicalfitness.advertise.AdMatchStrategyResolver$dominantAmongAllowed$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int compare = comparator.compare(t, t2);
                if (compare != 0) {
                    return compare;
                }
                long crowdId = ((AdUserMatchDTO) t).getCrowdId();
                if (crowdId == null) {
                    crowdId = 0L;
                }
                long crowdId2 = ((AdUserMatchDTO) t2).getCrowdId();
                if (crowdId2 == null) {
                    crowdId2 = 0L;
                }
                return ComparisonsKt.compareValues(crowdId, crowdId2);
            }
        });
    }

    public static /* synthetic */ AdPvTrackIds pvIdsForAd$default(AdMatchStrategyResolver adMatchStrategyResolver, AdPosition adPosition, Mode mode, int i, Object obj) {
        if ((i & 2) != 0) {
            mode = Mode.DOMINANT_HIT;
        }
        return adMatchStrategyResolver.pvIdsForAd(adPosition, mode);
    }

    @NotNull
    public final List<AdUserMatchDTO> filteredStrategies(@NotNull List<AdUserMatchDTO> list, int slotType, int coldHotType) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (coldHotType == -1) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((AdUserMatchDTO) obj).getMatchSlotType() == slotType) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            AdUserMatchDTO adUserMatchDTO = (AdUserMatchDTO) obj2;
            if (adUserMatchDTO.getMatchSlotType() == slotType && (adUserMatchDTO.getColdHotType() == 0 || adUserMatchDTO.getColdHotType() == coldHotType)) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    public final long intervalMillis(@NotNull AdUserMatchDTO dto) {
        Intrinsics.checkNotNullParameter(dto, "dto");
        Long startInterval = dto.getStartInterval();
        long longValue = startInterval != null ? startInterval.longValue() : 0L;
        Integer startUnit = dto.getStartUnit();
        return convertToMillis(longValue, startUnit != null ? startUnit.intValue() : 0);
    }

    @NotNull
    public final AdPvTrackIds pvIds(@NotNull List<AdUserMatchDTO> list, @NotNull AdPosition ad, @NotNull Mode mode) {
        Integer matchSourceType;
        Long crowdId;
        Long strategyId;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(ad, "ad");
        Intrinsics.checkNotNullParameter(mode, "mode");
        AdUserMatchDTO resolveDto = resolveDto(list, ad, mode);
        if (resolveDto == null) {
            resolveDto = resolveDtoBestEffort(list, ad);
        }
        long j = 0;
        long longValue = (resolveDto == null || (strategyId = resolveDto.getStrategyId()) == null) ? 0L : strategyId.longValue();
        if (resolveDto != null && (crowdId = resolveDto.getCrowdId()) != null) {
            j = crowdId.longValue();
        }
        return new AdPvTrackIds(longValue, j, (resolveDto == null || (matchSourceType = resolveDto.getMatchSourceType()) == null) ? 0 : matchSourceType.intValue());
    }

    @NotNull
    public final AdPvTrackIds pvIdsBestEffort(@NotNull List<AdUserMatchDTO> list, @NotNull AdPosition ad) {
        Integer matchSourceType;
        Long crowdId;
        Long strategyId;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(ad, "ad");
        AdUserMatchDTO resolveDtoBestEffort = resolveDtoBestEffort(list, ad);
        long j = 0;
        long longValue = (resolveDtoBestEffort == null || (strategyId = resolveDtoBestEffort.getStrategyId()) == null) ? 0L : strategyId.longValue();
        if (resolveDtoBestEffort != null && (crowdId = resolveDtoBestEffort.getCrowdId()) != null) {
            j = crowdId.longValue();
        }
        return new AdPvTrackIds(longValue, j, (resolveDtoBestEffort == null || (matchSourceType = resolveDtoBestEffort.getMatchSourceType()) == null) ? 0 : matchSourceType.intValue());
    }

    @NotNull
    public final AdPvTrackIds pvIdsBestEffortForAd(@NotNull AdPosition ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        List<AdUserMatchDTO> adMatchConfig = CacheDataUtils.getAdMatchConfig();
        Intrinsics.checkNotNullExpressionValue(adMatchConfig, "getAdMatchConfig(...)");
        return pvIdsBestEffort(adMatchConfig, ad);
    }

    @NotNull
    public final AdPvTrackIds pvIdsBestEffortForEnterPage(int startType, @NotNull String adPosition) {
        Intrinsics.checkNotNullParameter(adPosition, "adPosition");
        List<AdUserMatchDTO> adMatchConfig = CacheDataUtils.getAdMatchConfig();
        Pair<Integer, Integer> slotAndColdForEnterPage = slotAndColdForEnterPage(startType, adPosition);
        int intValue = slotAndColdForEnterPage.component1().intValue();
        int intValue2 = slotAndColdForEnterPage.component2().intValue();
        Intrinsics.checkNotNull(adMatchConfig);
        return pvIdsBestEffortForSlot(adMatchConfig, intValue, intValue2);
    }

    @NotNull
    public final AdPvTrackIds pvIdsBestEffortForSlot(@NotNull List<AdUserMatchDTO> list, int slotType, int coldHotType) {
        Integer matchSourceType;
        Long crowdId;
        Long strategyId;
        Intrinsics.checkNotNullParameter(list, "list");
        AdUserMatchDTO resolveDtoBestEffortForSlot = resolveDtoBestEffortForSlot(list, slotType, coldHotType);
        long j = 0;
        long longValue = (resolveDtoBestEffortForSlot == null || (strategyId = resolveDtoBestEffortForSlot.getStrategyId()) == null) ? 0L : strategyId.longValue();
        if (resolveDtoBestEffortForSlot != null && (crowdId = resolveDtoBestEffortForSlot.getCrowdId()) != null) {
            j = crowdId.longValue();
        }
        return new AdPvTrackIds(longValue, j, (resolveDtoBestEffortForSlot == null || (matchSourceType = resolveDtoBestEffortForSlot.getMatchSourceType()) == null) ? 0 : matchSourceType.intValue());
    }

    @NotNull
    public final AdPvTrackIds pvIdsForAd(@NotNull AdPosition ad, @NotNull Mode mode) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        Intrinsics.checkNotNullParameter(mode, "mode");
        List<AdUserMatchDTO> adMatchConfig = CacheDataUtils.getAdMatchConfig();
        Intrinsics.checkNotNullExpressionValue(adMatchConfig, "getAdMatchConfig(...)");
        return pvIds(adMatchConfig, ad, mode);
    }

    @NotNull
    public final AdPvTrackIds pvIdsForEnterPage(int startType, @NotNull String adPosition) {
        Intrinsics.checkNotNullParameter(adPosition, "adPosition");
        return pvIdsBestEffortForEnterPage(startType, adPosition);
    }

    @NotNull
    public final AdPvTrackIds pvIdsForSlot(@NotNull List<AdUserMatchDTO> list, int slotType, int coldHotType, @NotNull Mode mode) {
        Integer matchSourceType;
        Long crowdId;
        Long strategyId;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(mode, "mode");
        AdUserMatchDTO resolveDtoForSlot = resolveDtoForSlot(list, slotType, coldHotType, mode);
        long j = 0;
        long longValue = (resolveDtoForSlot == null || (strategyId = resolveDtoForSlot.getStrategyId()) == null) ? 0L : strategyId.longValue();
        if (resolveDtoForSlot != null && (crowdId = resolveDtoForSlot.getCrowdId()) != null) {
            j = crowdId.longValue();
        }
        return new AdPvTrackIds(longValue, j, (resolveDtoForSlot == null || (matchSourceType = resolveDtoForSlot.getMatchSourceType()) == null) ? 0 : matchSourceType.intValue());
    }

    @Nullable
    public final AdUserMatchDTO resolveDto(@NotNull List<AdUserMatchDTO> list, @NotNull AdPosition ad, @NotNull Mode mode) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(ad, "ad");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Pair<Integer, Integer> slotAndColdForAd = slotAndColdForAd(ad);
        return resolveDtoForSlot(list, slotAndColdForAd.component1().intValue(), slotAndColdForAd.component2().intValue(), mode);
    }

    @Nullable
    public final AdUserMatchDTO resolveDtoBestEffort(@NotNull List<AdUserMatchDTO> list, @NotNull AdPosition ad) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(ad, "ad");
        Pair<Integer, Integer> slotAndColdForAd = slotAndColdForAd(ad);
        return resolveDtoBestEffortForSlot(list, slotAndColdForAd.component1().intValue(), slotAndColdForAd.component2().intValue());
    }

    @Nullable
    public final AdUserMatchDTO resolveDtoBestEffortForSlot(@NotNull List<AdUserMatchDTO> list, int slotType, int coldHotType) {
        Intrinsics.checkNotNullParameter(list, "list");
        List<AdUserMatchDTO> filteredStrategies = filteredStrategies(list, slotType, coldHotType);
        Object obj = null;
        if (filteredStrategies.isEmpty()) {
            return null;
        }
        Iterator<T> it = filteredStrategies.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Long isShow = ((AdUserMatchDTO) next).isShow();
            if ((isShow != null ? isShow.longValue() : 1L) == 0) {
                obj = next;
                break;
            }
        }
        AdUserMatchDTO adUserMatchDTO = (AdUserMatchDTO) obj;
        if (adUserMatchDTO != null) {
            return adUserMatchDTO;
        }
        AdUserMatchDTO dominantAmongAllowed = dominantAmongAllowed(filteredStrategies);
        return dominantAmongAllowed == null ? (AdUserMatchDTO) CollectionsKt.firstOrNull((List) filteredStrategies) : dominantAmongAllowed;
    }

    @Nullable
    public final AdUserMatchDTO resolveDtoForSlot(@NotNull List<AdUserMatchDTO> list, int slotType, int coldHotType, @NotNull Mode mode) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(mode, "mode");
        List<AdUserMatchDTO> filteredStrategies = filteredStrategies(list, slotType, coldHotType);
        Object obj = null;
        if (filteredStrategies.isEmpty()) {
            return null;
        }
        int i = WhenMappings.$EnumSwitchMapping$1[mode.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return dominantAmongAllowed(filteredStrategies);
            }
            throw new NoWhenBranchMatchedException();
        }
        Iterator<T> it = filteredStrategies.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Long isShow = ((AdUserMatchDTO) next).isShow();
            if ((isShow != null ? isShow.longValue() : 1L) == 0) {
                obj = next;
                break;
            }
        }
        return (AdUserMatchDTO) obj;
    }

    @NotNull
    public final Pair<Integer, Integer> slotAndColdForAd(@NotNull AdPosition ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        switch (WhenMappings.$EnumSwitchMapping$0[ad.ordinal()]) {
            case 1:
                return TuplesKt.to(1, 1);
            case 2:
                return TuplesKt.to(1, 2);
            case 3:
                return TuplesKt.to(2, 1);
            case 4:
                return TuplesKt.to(2, 2);
            case 5:
                return TuplesKt.to(2, 0);
            case 6:
                return TuplesKt.to(3, -1);
            case 7:
                return TuplesKt.to(4, -1);
            case 8:
                return TuplesKt.to(5, -1);
            case 9:
                return TuplesKt.to(6, -1);
            case 10:
                return TuplesKt.to(8, -1);
            case 11:
                return TuplesKt.to(9, -1);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @NotNull
    public final Pair<Integer, Integer> slotAndColdForEnterPage(int startType, @NotNull String adPosition) {
        Intrinsics.checkNotNullParameter(adPosition, "adPosition");
        int i = 1;
        switch (adPosition.hashCode()) {
            case 49:
                if (adPosition.equals("1")) {
                    return TuplesKt.to(1, Integer.valueOf(RangesKt.coerceIn(startType, 1, 2)));
                }
                break;
            case 50:
                if (adPosition.equals("2")) {
                    if (startType == 2) {
                        i = 2;
                    } else if (startType == 3) {
                        i = 0;
                    }
                    return TuplesKt.to(2, Integer.valueOf(i));
                }
                break;
            case 51:
                if (adPosition.equals("3")) {
                    return TuplesKt.to(3, -1);
                }
                break;
        }
        return TuplesKt.to(2, -1);
    }
}
