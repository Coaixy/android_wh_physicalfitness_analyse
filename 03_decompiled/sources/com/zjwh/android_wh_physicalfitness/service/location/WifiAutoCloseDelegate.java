package com.zjwh.android_wh_physicalfitness.service.location;

import android.content.Context;
import android.os.Build;
import com.zjwh.android_wh_physicalfitness.othe.LocationStatusManager;
import com.zjwh.android_wh_physicalfitness.utils.PowerManagerUtil;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J(\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0016J \u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\bH\u0016¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/service/location/WifiAutoCloseDelegate;", "Lcom/zjwh/android_wh_physicalfitness/service/location/IWifiAutoCloseDelegate;", "()V", "initOnServiceStarted", "", "context", "Landroid/content/Context;", "isUseful", "", "onLocateFail", "errorCode", "", "isScreenOn", "isWifiable", "onLocateSuccess", "isMobileable", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class WifiAutoCloseDelegate implements IWifiAutoCloseDelegate {
    @Override // com.zjwh.android_wh_physicalfitness.service.location.IWifiAutoCloseDelegate
    public void initOnServiceStarted(@Nullable Context context) {
        LocationStatusManager.getInstance().initStateFromPreference(context);
    }

    @Override // com.zjwh.android_wh_physicalfitness.service.location.IWifiAutoCloseDelegate
    public boolean isUseful(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Matcher matcher = Pattern.compile("xiaomi", 2).matcher(Build.MANUFACTURER);
        Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
        return matcher.find();
    }

    @Override // com.zjwh.android_wh_physicalfitness.service.location.IWifiAutoCloseDelegate
    public void onLocateFail(@NotNull Context context, int errorCode, boolean isScreenOn, boolean isWifiable) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isScreenOn && errorCode == 4 && !isWifiable) {
            LocationStatusManager.getInstance().resetToInit(context);
        } else if (LocationStatusManager.getInstance().isFailOnScreenOff(context, errorCode, isScreenOn, isWifiable)) {
            PowerManagerUtil.getInstance().wakeUpScreen(context);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.service.location.IWifiAutoCloseDelegate
    public void onLocateSuccess(@NotNull Context context, boolean isScreenOn, boolean isMobileable) {
        Intrinsics.checkNotNullParameter(context, "context");
        LocationStatusManager.getInstance().onLocationSuccess(context, isScreenOn, isMobileable);
    }
}
