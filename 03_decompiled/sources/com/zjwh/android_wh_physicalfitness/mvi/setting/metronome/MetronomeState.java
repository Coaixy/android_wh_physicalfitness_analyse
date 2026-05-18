package com.zjwh.android_wh_physicalfitness.mvi.setting.metronome;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.coroutines.debug.internal.DebugCoroutineInfoImplKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeState;", "", "(Ljava/lang/String;I)V", "STOPPED", DebugCoroutineInfoImplKt.RUNNING, "PAUSED", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class MetronomeState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MetronomeState[] $VALUES;
    public static final MetronomeState STOPPED = new MetronomeState("STOPPED", 0);
    public static final MetronomeState RUNNING = new MetronomeState(DebugCoroutineInfoImplKt.RUNNING, 1);
    public static final MetronomeState PAUSED = new MetronomeState("PAUSED", 2);

    private static final /* synthetic */ MetronomeState[] $values() {
        return new MetronomeState[]{STOPPED, RUNNING, PAUSED};
    }

    static {
        MetronomeState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private MetronomeState(String str, int i) {
    }

    @NotNull
    public static EnumEntries<MetronomeState> getEntries() {
        return $ENTRIES;
    }

    public static MetronomeState valueOf(String str) {
        return (MetronomeState) Enum.valueOf(MetronomeState.class, str);
    }

    public static MetronomeState[] values() {
        return (MetronomeState[]) $VALUES.clone();
    }
}
