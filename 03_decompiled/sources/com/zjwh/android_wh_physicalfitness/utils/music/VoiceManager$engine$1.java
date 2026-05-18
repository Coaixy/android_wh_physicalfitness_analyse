package com.zjwh.android_wh_physicalfitness.utils.music;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public /* synthetic */ class VoiceManager$engine$1 extends FunctionReferenceImpl implements Function1<VoiceClip, Integer> {
    public VoiceManager$engine$1(Object obj) {
        super(1, obj, VoiceManager.class, "rawIdForCurrentPack", "rawIdForCurrentPack(Lcom/zjwh/android_wh_physicalfitness/utils/music/VoiceClip;)I", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final Integer invoke(@NotNull VoiceClip p0) {
        int rawIdForCurrentPack;
        Intrinsics.checkNotNullParameter(p0, "p0");
        rawIdForCurrentPack = ((VoiceManager) this.receiver).rawIdForCurrentPack(p0);
        return Integer.valueOf(rawIdForCurrentPack);
    }
}
