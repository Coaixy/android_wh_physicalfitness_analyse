package com.zjwh.android_wh_physicalfitness.utils.music;

import com.zjwh.android_wh_physicalfitness.utils.music.VoiceRuleFilter;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\n\u001a\u0004\u0018\u00010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\rJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000bH\u0002J\u0006\u0010\u0012\u001a\u00020\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/music/VoiceRuleFilter;", "", "()V", "goalAchievedTimestamp", "", "onceFlags", "", "Lcom/zjwh/android_wh_physicalfitness/utils/music/VoiceClip;", "paceAdjustCount", "", "filter", "Lcom/zjwh/android_wh_physicalfitness/utils/music/VoiceTask;", "candidates", "", "onGoalAchieved", "", "recordPlayed", "task", "reset", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVoiceRuleFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoiceRuleFilter.kt\ncom/zjwh/android_wh_physicalfitness/utils/music/VoiceRuleFilter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,73:1\n1747#2,3:74\n1747#2,3:77\n*S KotlinDebug\n*F\n+ 1 VoiceRuleFilter.kt\ncom/zjwh/android_wh_physicalfitness/utils/music/VoiceRuleFilter\n*L\n42#1:74,3\n46#1:77,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class VoiceRuleFilter {
    private long goalAchievedTimestamp;

    @NotNull
    private final Set<VoiceClip> onceFlags = new LinkedHashSet();
    private int paceAdjustCount;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean filter$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean filter$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean filter$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean filter$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean filter$lambda$6(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj)).booleanValue();
    }

    private final void recordPlayed(VoiceTask task) {
        if (task.getType() == VoiceType.PACE_ADJUST) {
            this.paceAdjustCount++;
        }
        if (task.getType() == VoiceType.CALORIES) {
            this.onceFlags.add(task.getClip());
        }
        if (task.getClip() == VoiceClip.GOAL_ACHIEVED) {
            this.onceFlags.add(task.getClip());
            onGoalAchieved();
        }
        if (task.getClip() == VoiceClip.GOAL_ONE_THIRD || task.getClip() == VoiceClip.GOAL_TWO_THIRDS) {
            this.onceFlags.add(task.getClip());
        }
    }

    @Nullable
    public final VoiceTask filter(@NotNull List<VoiceTask> candidates) {
        VoiceTask voiceTask;
        Intrinsics.checkNotNullParameter(candidates, "candidates");
        if (candidates.isEmpty()) {
            return null;
        }
        List mutableList = CollectionsKt.toMutableList((Collection) candidates);
        if (this.goalAchievedTimestamp > 0 && System.currentTimeMillis() - this.goalAchievedTimestamp < 600000) {
            final VoiceRuleFilter$filter$1 voiceRuleFilter$filter$1 = new Function1<VoiceTask, Boolean>() { // from class: com.zjwh.android_wh_physicalfitness.utils.music.VoiceRuleFilter$filter$1
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final Boolean invoke(@NotNull VoiceTask it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.valueOf(it.getType() == VoiceType.MILESTONE);
                }
            };
            mutableList.removeIf(new Predicate() { // from class: y31
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    boolean filter$lambda$0;
                    filter$lambda$0 = VoiceRuleFilter.filter$lambda$0(Function1.this, obj);
                    return filter$lambda$0;
                }
            });
        }
        if (this.paceAdjustCount >= 2) {
            final VoiceRuleFilter$filter$2 voiceRuleFilter$filter$2 = new Function1<VoiceTask, Boolean>() { // from class: com.zjwh.android_wh_physicalfitness.utils.music.VoiceRuleFilter$filter$2
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final Boolean invoke(@NotNull VoiceTask it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.valueOf(it.getType() == VoiceType.PACE_ADJUST);
                }
            };
            mutableList.removeIf(new Predicate() { // from class: z31
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    boolean filter$lambda$1;
                    filter$lambda$1 = VoiceRuleFilter.filter$lambda$1(Function1.this, obj);
                    return filter$lambda$1;
                }
            });
        }
        final Function1<VoiceTask, Boolean> function1 = new Function1<VoiceTask, Boolean>() { // from class: com.zjwh.android_wh_physicalfitness.utils.music.VoiceRuleFilter$filter$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull VoiceTask it) {
                Set set;
                Intrinsics.checkNotNullParameter(it, "it");
                set = VoiceRuleFilter.this.onceFlags;
                return Boolean.valueOf(set.contains(it.getClip()));
            }
        };
        mutableList.removeIf(new Predicate() { // from class: a41
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean filter$lambda$2;
                filter$lambda$2 = VoiceRuleFilter.filter$lambda$2(Function1.this, obj);
                return filter$lambda$2;
            }
        });
        if (mutableList.isEmpty()) {
            return null;
        }
        if (mutableList.size() > 1) {
            List list = mutableList;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (((VoiceTask) it.next()).getType() != VoiceType.PACE_ADJUST) {
                        final VoiceRuleFilter$filter$5 voiceRuleFilter$filter$5 = new Function1<VoiceTask, Boolean>() { // from class: com.zjwh.android_wh_physicalfitness.utils.music.VoiceRuleFilter$filter$5
                            @Override // kotlin.jvm.functions.Function1
                            @NotNull
                            public final Boolean invoke(@NotNull VoiceTask it2) {
                                Intrinsics.checkNotNullParameter(it2, "it");
                                return Boolean.valueOf(it2.getType() == VoiceType.PACE_ADJUST);
                            }
                        };
                        mutableList.removeIf(new Predicate() { // from class: b41
                            @Override // java.util.function.Predicate
                            public final boolean test(Object obj) {
                                boolean filter$lambda$4;
                                filter$lambda$4 = VoiceRuleFilter.filter$lambda$4(Function1.this, obj);
                                return filter$lambda$4;
                            }
                        });
                        break;
                    }
                }
            }
        }
        List list2 = mutableList;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (((VoiceTask) it2.next()).getType() == VoiceType.GOAL_TRACKING) {
                    final VoiceRuleFilter$filter$7 voiceRuleFilter$filter$7 = new Function1<VoiceTask, Boolean>() { // from class: com.zjwh.android_wh_physicalfitness.utils.music.VoiceRuleFilter$filter$7
                        @Override // kotlin.jvm.functions.Function1
                        @NotNull
                        public final Boolean invoke(@NotNull VoiceTask it3) {
                            Intrinsics.checkNotNullParameter(it3, "it");
                            return Boolean.valueOf(it3.getType() == VoiceType.MILESTONE);
                        }
                    };
                    mutableList.removeIf(new Predicate() { // from class: c41
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            boolean filter$lambda$6;
                            filter$lambda$6 = VoiceRuleFilter.filter$lambda$6(Function1.this, obj);
                            return filter$lambda$6;
                        }
                    });
                    break;
                }
            }
        }
        if (mutableList.isEmpty() || (voiceTask = (VoiceTask) CollectionsKt.minOrNull((Iterable) list2)) == null) {
            return null;
        }
        recordPlayed(voiceTask);
        return voiceTask;
    }

    public final void onGoalAchieved() {
        this.goalAchievedTimestamp = System.currentTimeMillis();
    }

    public final void reset() {
        this.paceAdjustCount = 0;
        this.goalAchievedTimestamp = 0L;
        this.onceFlags.clear();
    }
}
