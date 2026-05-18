package com.zjwh.android_wh_physicalfitness.utils;

import android.os.SystemClock;
import kotlin.Metadata;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/ServerDate;", "", "()V", "elapsedRealtime", "", "localTime", "timeOffset", "aSyncServerDate", "", "getServerDate", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ServerDate {

    @NotNull
    public static final ServerDate INSTANCE = new ServerDate();
    private static long elapsedRealtime;
    private static long localTime;
    private static long timeOffset;

    private ServerDate() {
    }

    public final void aSyncServerDate() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new ServerDate$aSyncServerDate$1(null), 3, null);
    }

    public final long getServerDate() {
        return (elapsedRealtime == 0 || localTime == 0) ? System.currentTimeMillis() : (SystemClock.elapsedRealtime() - elapsedRealtime) + localTime + timeOffset;
    }
}
