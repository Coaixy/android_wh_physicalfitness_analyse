package com.life.humanaction.staisport.utils;

import com.sensetime.stmobile.STMobileHumanActionNative;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/life/humanaction/staisport/utils/STmodelCreateConfig;", "", "()V", "mHumanActionCreateConfig", "", "mHumanActionDetectConfig", "", "mSTMobileHumanActionNative", "Lcom/sensetime/stmobile/STMobileHumanActionNative;", "getMSTMobileHumanActionNative", "()Lcom/sensetime/stmobile/STMobileHumanActionNative;", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class STmodelCreateConfig {
    public static final int mHumanActionCreateConfig = 131408;
    public static final long mHumanActionDetectConfig = 4697620480L;

    @NotNull
    public static final STmodelCreateConfig INSTANCE = new STmodelCreateConfig();

    @NotNull
    private static final STMobileHumanActionNative mSTMobileHumanActionNative = new STMobileHumanActionNative();

    private STmodelCreateConfig() {
    }

    @NotNull
    public final STMobileHumanActionNative getMSTMobileHumanActionNative() {
        return mSTMobileHumanActionNative;
    }
}
