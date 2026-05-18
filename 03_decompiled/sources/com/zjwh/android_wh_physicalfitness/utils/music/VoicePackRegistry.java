package com.zjwh.android_wh_physicalfitness.utils.music;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\u000b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/music/VoicePackRegistry;", "", "()V", "hasDedicatedRaw", "", "packId", "Lcom/zjwh/android_wh_physicalfitness/utils/music/VoicePackId;", "clip", "Lcom/zjwh/android_wh_physicalfitness/utils/music/VoiceClip;", "resolveRawId", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class VoicePackRegistry {

    @NotNull
    public static final VoicePackRegistry INSTANCE = new VoicePackRegistry();

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VoicePackId.values().length];
            try {
                iArr[VoicePackId.STANDARD_FEMALE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VoicePackId.STANDARD_MALE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VoicePackId.ANIME_ACGN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private VoicePackRegistry() {
    }

    public final boolean hasDedicatedRaw(@NotNull VoicePackId packId, @NotNull VoiceClip clip) {
        Intrinsics.checkNotNullParameter(packId, "packId");
        Intrinsics.checkNotNullParameter(clip, "clip");
        return packId == VoicePackId.STANDARD_FEMALE || resolveRawId(packId, clip) != VoiceClipDefaults.INSTANCE.rawId(clip);
    }

    public final int resolveRawId(@NotNull VoicePackId packId, @NotNull VoiceClip clip) {
        Intrinsics.checkNotNullParameter(packId, "packId");
        Intrinsics.checkNotNullParameter(clip, "clip");
        int i = WhenMappings.$EnumSwitchMapping$0[packId.ordinal()];
        if (i == 1) {
            return VoiceClipDefaults.INSTANCE.rawId(clip);
        }
        if (i == 2) {
            return VoiceClipStandardMaleRaws.INSTANCE.rawId(clip);
        }
        if (i == 3) {
            return VoiceClipAnimeRaws.INSTANCE.rawId(clip);
        }
        throw new NoWhenBranchMatchedException();
    }
}
