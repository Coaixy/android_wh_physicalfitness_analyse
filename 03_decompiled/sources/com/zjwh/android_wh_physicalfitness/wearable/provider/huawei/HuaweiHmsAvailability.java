package com.zjwh.android_wh_physicalfitness.wearable.provider.huawei;

import android.app.Activity;
import android.content.Context;
import com.huawei.hms.api.HuaweiApiAvailability;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0016\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/wearable/provider/huawei/HuaweiHmsAvailability;", "", "()V", "isHmsCoreReady", "", "context", "Landroid/content/Context;", "resolveHmsCoreIfNeeded", "activity", "Landroid/app/Activity;", "requestCode", "", "wearable_core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class HuaweiHmsAvailability {

    @NotNull
    public static final HuaweiHmsAvailability INSTANCE = new HuaweiHmsAvailability();

    private HuaweiHmsAvailability() {
    }

    public final boolean isHmsCoreReady(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return HuaweiApiAvailability.getInstance().isHuaweiMobileServicesAvailable(context) == 0;
    }

    public final boolean resolveHmsCoreIfNeeded(@NotNull Activity activity, int requestCode) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        HuaweiApiAvailability huaweiApiAvailability = HuaweiApiAvailability.getInstance();
        int isHuaweiMobileServicesAvailable = huaweiApiAvailability.isHuaweiMobileServicesAvailable(activity);
        if (isHuaweiMobileServicesAvailable == 0 || !huaweiApiAvailability.isUserResolvableError(isHuaweiMobileServicesAvailable)) {
            return false;
        }
        huaweiApiAvailability.resolveError(activity, isHuaweiMobileServicesAvailable, requestCode);
        return true;
    }
}
