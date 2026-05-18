package com.zjwh.android_wh_physicalfitness.mvi.setting.metronome;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fJ\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0007HÆ\u0003J\t\u0010,\u001a\u00020\tHÆ\u0003J\t\u0010-\u001a\u00020\tHÆ\u0003J\t\u0010.\u001a\u00020\fHÆ\u0003J\t\u0010/\u001a\u00020\u000eHÆ\u0003JO\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u00101\u001a\u00020\u00032\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u00103\u001a\u00020\tJ\t\u00104\u001a\u00020\tHÖ\u0001J\t\u00105\u001a\u000206HÖ\u0001R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010\n\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0015\"\u0004\b(\u0010\u0017¨\u00067"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeConfig;", "", "isEnabled", "", "type", "Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeType;", "presetType", "Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/PresetBeatType;", "customBpm", "", "volume", "beatStyle", "Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/BeatStyle;", "presetAudioStyle", "Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/PresetAudioStyle;", "(ZLcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeType;Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/PresetBeatType;IILcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/BeatStyle;Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/PresetAudioStyle;)V", "getBeatStyle", "()Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/BeatStyle;", "setBeatStyle", "(Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/BeatStyle;)V", "getCustomBpm", "()I", "setCustomBpm", "(I)V", "()Z", "setEnabled", "(Z)V", "getPresetAudioStyle", "()Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/PresetAudioStyle;", "setPresetAudioStyle", "(Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/PresetAudioStyle;)V", "getPresetType", "()Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/PresetBeatType;", "setPresetType", "(Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/PresetBeatType;)V", "getType", "()Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeType;", "setType", "(Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeType;)V", "getVolume", "setVolume", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "getCurrentBpm", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* data */ class MetronomeConfig {

    @NotNull
    private BeatStyle beatStyle;
    private int customBpm;
    private boolean isEnabled;

    @NotNull
    private PresetAudioStyle presetAudioStyle;

    @NotNull
    private PresetBeatType presetType;

    @NotNull
    private MetronomeType type;
    private int volume;

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MetronomeType.values().length];
            try {
                iArr[MetronomeType.PRESET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MetronomeType.CUSTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public MetronomeConfig() {
        this(false, null, null, 0, 0, null, null, 127, null);
    }

    public static /* synthetic */ MetronomeConfig copy$default(MetronomeConfig metronomeConfig, boolean z, MetronomeType metronomeType, PresetBeatType presetBeatType, int i, int i2, BeatStyle beatStyle, PresetAudioStyle presetAudioStyle, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z = metronomeConfig.isEnabled;
        }
        if ((i3 & 2) != 0) {
            metronomeType = metronomeConfig.type;
        }
        MetronomeType metronomeType2 = metronomeType;
        if ((i3 & 4) != 0) {
            presetBeatType = metronomeConfig.presetType;
        }
        PresetBeatType presetBeatType2 = presetBeatType;
        if ((i3 & 8) != 0) {
            i = metronomeConfig.customBpm;
        }
        int i4 = i;
        if ((i3 & 16) != 0) {
            i2 = metronomeConfig.volume;
        }
        int i5 = i2;
        if ((i3 & 32) != 0) {
            beatStyle = metronomeConfig.beatStyle;
        }
        BeatStyle beatStyle2 = beatStyle;
        if ((i3 & 64) != 0) {
            presetAudioStyle = metronomeConfig.presetAudioStyle;
        }
        return metronomeConfig.copy(z, metronomeType2, presetBeatType2, i4, i5, beatStyle2, presetAudioStyle);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final MetronomeType getType() {
        return this.type;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final PresetBeatType getPresetType() {
        return this.presetType;
    }

    /* renamed from: component4, reason: from getter */
    public final int getCustomBpm() {
        return this.customBpm;
    }

    /* renamed from: component5, reason: from getter */
    public final int getVolume() {
        return this.volume;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final BeatStyle getBeatStyle() {
        return this.beatStyle;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final PresetAudioStyle getPresetAudioStyle() {
        return this.presetAudioStyle;
    }

    @NotNull
    public final MetronomeConfig copy(boolean isEnabled, @NotNull MetronomeType type, @NotNull PresetBeatType presetType, int customBpm, int volume, @NotNull BeatStyle beatStyle, @NotNull PresetAudioStyle presetAudioStyle) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(presetType, "presetType");
        Intrinsics.checkNotNullParameter(beatStyle, "beatStyle");
        Intrinsics.checkNotNullParameter(presetAudioStyle, "presetAudioStyle");
        return new MetronomeConfig(isEnabled, type, presetType, customBpm, volume, beatStyle, presetAudioStyle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetronomeConfig)) {
            return false;
        }
        MetronomeConfig metronomeConfig = (MetronomeConfig) other;
        return this.isEnabled == metronomeConfig.isEnabled && this.type == metronomeConfig.type && this.presetType == metronomeConfig.presetType && this.customBpm == metronomeConfig.customBpm && this.volume == metronomeConfig.volume && this.beatStyle == metronomeConfig.beatStyle && this.presetAudioStyle == metronomeConfig.presetAudioStyle;
    }

    @NotNull
    public final BeatStyle getBeatStyle() {
        return this.beatStyle;
    }

    public final int getCurrentBpm() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.type.ordinal()];
        if (i == 1) {
            return this.presetType.getBpm();
        }
        if (i == 2) {
            return this.customBpm;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final int getCustomBpm() {
        return this.customBpm;
    }

    @NotNull
    public final PresetAudioStyle getPresetAudioStyle() {
        return this.presetAudioStyle;
    }

    @NotNull
    public final PresetBeatType getPresetType() {
        return this.presetType;
    }

    @NotNull
    public final MetronomeType getType() {
        return this.type;
    }

    public final int getVolume() {
        return this.volume;
    }

    public int hashCode() {
        return (((((((((((Boolean.hashCode(this.isEnabled) * 31) + this.type.hashCode()) * 31) + this.presetType.hashCode()) * 31) + Integer.hashCode(this.customBpm)) * 31) + Integer.hashCode(this.volume)) * 31) + this.beatStyle.hashCode()) * 31) + this.presetAudioStyle.hashCode();
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    public final void setBeatStyle(@NotNull BeatStyle beatStyle) {
        Intrinsics.checkNotNullParameter(beatStyle, "<set-?>");
        this.beatStyle = beatStyle;
    }

    public final void setCustomBpm(int i) {
        this.customBpm = i;
    }

    public final void setEnabled(boolean z) {
        this.isEnabled = z;
    }

    public final void setPresetAudioStyle(@NotNull PresetAudioStyle presetAudioStyle) {
        Intrinsics.checkNotNullParameter(presetAudioStyle, "<set-?>");
        this.presetAudioStyle = presetAudioStyle;
    }

    public final void setPresetType(@NotNull PresetBeatType presetBeatType) {
        Intrinsics.checkNotNullParameter(presetBeatType, "<set-?>");
        this.presetType = presetBeatType;
    }

    public final void setType(@NotNull MetronomeType metronomeType) {
        Intrinsics.checkNotNullParameter(metronomeType, "<set-?>");
        this.type = metronomeType;
    }

    public final void setVolume(int i) {
        this.volume = i;
    }

    @NotNull
    public String toString() {
        return "MetronomeConfig(isEnabled=" + this.isEnabled + ", type=" + this.type + ", presetType=" + this.presetType + ", customBpm=" + this.customBpm + ", volume=" + this.volume + ", beatStyle=" + this.beatStyle + ", presetAudioStyle=" + this.presetAudioStyle + ")";
    }

    public MetronomeConfig(boolean z, @NotNull MetronomeType type, @NotNull PresetBeatType presetType, int i, int i2, @NotNull BeatStyle beatStyle, @NotNull PresetAudioStyle presetAudioStyle) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(presetType, "presetType");
        Intrinsics.checkNotNullParameter(beatStyle, "beatStyle");
        Intrinsics.checkNotNullParameter(presetAudioStyle, "presetAudioStyle");
        this.isEnabled = z;
        this.type = type;
        this.presetType = presetType;
        this.customBpm = i;
        this.volume = i2;
        this.beatStyle = beatStyle;
        this.presetAudioStyle = presetAudioStyle;
    }

    public /* synthetic */ MetronomeConfig(boolean z, MetronomeType metronomeType, PresetBeatType presetBeatType, int i, int i2, BeatStyle beatStyle, PresetAudioStyle presetAudioStyle, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? false : z, (i3 & 2) != 0 ? MetronomeType.PRESET : metronomeType, (i3 & 4) != 0 ? PresetBeatType.HEALTHY : presetBeatType, (i3 & 8) != 0 ? 180 : i, (i3 & 16) != 0 ? 50 : i2, (i3 & 32) != 0 ? BeatStyle.PRESET_AUDIO : beatStyle, (i3 & 64) != 0 ? PresetAudioStyle.DA : presetAudioStyle);
    }
}
