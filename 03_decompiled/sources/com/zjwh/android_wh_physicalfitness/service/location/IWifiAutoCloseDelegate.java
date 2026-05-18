package com.zjwh.android_wh_physicalfitness.service.location;

import android.content.Context;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&J(\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H&J \u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H&¨\u0006\u000f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/service/location/IWifiAutoCloseDelegate;", "", "initOnServiceStarted", "", "context", "Landroid/content/Context;", "isUseful", "", "onLocateFail", "errorCode", "", "isScreenOn", "isWifiable", "onLocateSuccess", "isMobileable", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface IWifiAutoCloseDelegate {
    void initOnServiceStarted(@Nullable Context context);

    boolean isUseful(@NotNull Context context);

    void onLocateFail(@NotNull Context context, int errorCode, boolean isScreenOn, boolean isWifiable);

    void onLocateSuccess(@NotNull Context context, boolean isScreenOn, boolean isMobileable);
}
