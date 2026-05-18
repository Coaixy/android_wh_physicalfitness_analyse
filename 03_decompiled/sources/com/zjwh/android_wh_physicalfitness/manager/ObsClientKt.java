package com.zjwh.android_wh_physicalfitness.manager;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a,\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0086\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"go", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlin/Pair;", "boolean", "", "(Lkotlin/Pair;Z)Ljava/lang/Object;", "sportsword_1_3_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ObsClientKt {
    public static final <T> T go(@NotNull Pair<? extends T, ? extends T> pair, boolean z) {
        Intrinsics.checkNotNullParameter(pair, "<this>");
        return z ? pair.getFirst() : pair.getSecond();
    }
}
