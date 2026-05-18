package com.zjwh.android_wh_physicalfitness.mvi.setting.metronome;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.hms.support.feature.result.CommonConstant;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/PresetBeatType;", "", CommonConstant.KEY_DISPLAY_NAME, "", "bpm", "", "(Ljava/lang/String;ILjava/lang/String;I)V", "getBpm", "()I", "getDisplayName", "()Ljava/lang/String;", "BEGINNER", "HEALTHY", "SPEED", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class PresetBeatType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PresetBeatType[] $VALUES;
    public static final PresetBeatType BEGINNER = new PresetBeatType("BEGINNER", 0, "入门", 160);
    public static final PresetBeatType HEALTHY = new PresetBeatType("HEALTHY", 1, "健康", 180);
    public static final PresetBeatType SPEED = new PresetBeatType("SPEED", 2, "速度", MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME);
    private final int bpm;

    @NotNull
    private final String displayName;

    private static final /* synthetic */ PresetBeatType[] $values() {
        return new PresetBeatType[]{BEGINNER, HEALTHY, SPEED};
    }

    static {
        PresetBeatType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PresetBeatType(String str, int i, String str2, int i2) {
        this.displayName = str2;
        this.bpm = i2;
    }

    @NotNull
    public static EnumEntries<PresetBeatType> getEntries() {
        return $ENTRIES;
    }

    public static PresetBeatType valueOf(String str) {
        return (PresetBeatType) Enum.valueOf(PresetBeatType.class, str);
    }

    public static PresetBeatType[] values() {
        return (PresetBeatType[]) $VALUES.clone();
    }

    public final int getBpm() {
        return this.bpm;
    }

    @NotNull
    public final String getDisplayName() {
        return this.displayName;
    }
}
