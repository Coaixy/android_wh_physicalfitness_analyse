package com.zjwh.android_wh_physicalfitness.utils.music;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0011\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0000H\u0096\u0002J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0011\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0010HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/music/VoiceTask;", "", "type", "Lcom/zjwh/android_wh_physicalfitness/utils/music/VoiceType;", "clip", "Lcom/zjwh/android_wh_physicalfitness/utils/music/VoiceClip;", "timestamp", "", "(Lcom/zjwh/android_wh_physicalfitness/utils/music/VoiceType;Lcom/zjwh/android_wh_physicalfitness/utils/music/VoiceClip;J)V", "getClip", "()Lcom/zjwh/android_wh_physicalfitness/utils/music/VoiceClip;", "getTimestamp", "()J", "getType", "()Lcom/zjwh/android_wh_physicalfitness/utils/music/VoiceType;", "compareTo", "", "other", "component1", "component2", "component3", "copy", "equals", "", "", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* data */ class VoiceTask implements Comparable<VoiceTask> {

    @NotNull
    private final VoiceClip clip;
    private final long timestamp;

    @NotNull
    private final VoiceType type;

    public VoiceTask(@NotNull VoiceType type, @NotNull VoiceClip clip, long j) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(clip, "clip");
        this.type = type;
        this.clip = clip;
        this.timestamp = j;
    }

    public static /* synthetic */ VoiceTask copy$default(VoiceTask voiceTask, VoiceType voiceType, VoiceClip voiceClip, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            voiceType = voiceTask.type;
        }
        if ((i & 2) != 0) {
            voiceClip = voiceTask.clip;
        }
        if ((i & 4) != 0) {
            j = voiceTask.timestamp;
        }
        return voiceTask.copy(voiceType, voiceClip, j);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final VoiceType getType() {
        return this.type;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final VoiceClip getClip() {
        return this.clip;
    }

    /* renamed from: component3, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    @NotNull
    public final VoiceTask copy(@NotNull VoiceType type, @NotNull VoiceClip clip, long timestamp) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(clip, "clip");
        return new VoiceTask(type, clip, timestamp);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoiceTask)) {
            return false;
        }
        VoiceTask voiceTask = (VoiceTask) other;
        return this.type == voiceTask.type && this.clip == voiceTask.clip && this.timestamp == voiceTask.timestamp;
    }

    @NotNull
    public final VoiceClip getClip() {
        return this.clip;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    @NotNull
    public final VoiceType getType() {
        return this.type;
    }

    public int hashCode() {
        return (((this.type.hashCode() * 31) + this.clip.hashCode()) * 31) + Long.hashCode(this.timestamp);
    }

    @NotNull
    public String toString() {
        return "VoiceTask(type=" + this.type + ", clip=" + this.clip + ", timestamp=" + this.timestamp + ")";
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull VoiceTask other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return Intrinsics.compare(this.type.getPriority(), other.type.getPriority());
    }

    public /* synthetic */ VoiceTask(VoiceType voiceType, VoiceClip voiceClip, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(voiceType, voiceClip, (i & 4) != 0 ? System.currentTimeMillis() : j);
    }
}
