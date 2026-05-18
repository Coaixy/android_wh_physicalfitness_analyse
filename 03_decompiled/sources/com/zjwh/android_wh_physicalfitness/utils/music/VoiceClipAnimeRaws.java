package com.zjwh.android_wh_physicalfitness.utils.music;

import androidx.annotation.RawRes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/music/VoiceClipAnimeRaws;", "", "()V", "rawId", "", "clip", "Lcom/zjwh/android_wh_physicalfitness/utils/music/VoiceClip;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class VoiceClipAnimeRaws {

    @NotNull
    public static final VoiceClipAnimeRaws INSTANCE = new VoiceClipAnimeRaws();

    private VoiceClipAnimeRaws() {
    }

    @RawRes
    public final int rawId(@NotNull VoiceClip clip) {
        Intrinsics.checkNotNullParameter(clip, "clip");
        return VoiceClipDefaults.INSTANCE.rawId(clip);
    }
}
