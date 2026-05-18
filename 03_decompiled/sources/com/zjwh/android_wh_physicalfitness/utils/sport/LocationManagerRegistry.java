package com.zjwh.android_wh_physicalfitness.utils.sport;

import android.content.Context;
import android.content.Intent;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.xiaomi.mipush.sdk.MiPushClient;
import com.zjwh.android_wh_physicalfitness.listener.ILocationManager;
import com.zjwh.android_wh_physicalfitness.utils.AppDiagLogStore;
import com.zjwh.android_wh_physicalfitness.utils.SportLogUtils;
import com.zjwh.android_wh_physicalfitness.utils.sport.plugin.RunModeConfigs;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\bJ \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J(\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00052\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0006R,\u0010\u0003\u001a \u0012\u0004\u0012\u00020\u0005\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/sport/LocationManagerRegistry;", "", "()V", "creators", "", "", "Lkotlin/Function2;", "Landroid/content/Context;", "Landroid/content/Intent;", "Lcom/zjwh/android_wh_physicalfitness/listener/ILocationManager;", "create", "context", "serviceType", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "logPluginEngineCreated", "", "appCtx", "label", "", MiPushClient.COMMAND_REGISTER, "creator", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class LocationManagerRegistry {

    @NotNull
    public static final LocationManagerRegistry INSTANCE;

    @NotNull
    private static final Map<Integer, Function2<Context, Intent, ILocationManager>> creators;

    static {
        LocationManagerRegistry locationManagerRegistry = new LocationManagerRegistry();
        INSTANCE = locationManagerRegistry;
        creators = new LinkedHashMap();
        locationManagerRegistry.register(7, new Function2<Context, Intent, ILocationManager>() { // from class: com.zjwh.android_wh_physicalfitness.utils.sport.LocationManagerRegistry.1
            @Override // kotlin.jvm.functions.Function2
            @NotNull
            public final ILocationManager invoke(@NotNull Context ctx, @NotNull Intent intent) {
                Intrinsics.checkNotNullParameter(ctx, "ctx");
                Intrinsics.checkNotNullParameter(intent, "<anonymous parameter 1>");
                return new PluginableLocationManager(ctx, RunModeConfigs.INSTANCE.outdoor());
            }
        });
        locationManagerRegistry.register(8, new Function2<Context, Intent, ILocationManager>() { // from class: com.zjwh.android_wh_physicalfitness.utils.sport.LocationManagerRegistry.2
            @Override // kotlin.jvm.functions.Function2
            @NotNull
            public final ILocationManager invoke(@NotNull Context ctx, @NotNull Intent intent) {
                Intrinsics.checkNotNullParameter(ctx, "ctx");
                Intrinsics.checkNotNullParameter(intent, "<anonymous parameter 1>");
                return new PluginableLocationManager(ctx, RunModeConfigs.INSTANCE.randomRun());
            }
        });
        locationManagerRegistry.register(9, new Function2<Context, Intent, ILocationManager>() { // from class: com.zjwh.android_wh_physicalfitness.utils.sport.LocationManagerRegistry.3
            @Override // kotlin.jvm.functions.Function2
            @NotNull
            public final ILocationManager invoke(@NotNull Context ctx, @NotNull Intent intent) {
                Intrinsics.checkNotNullParameter(ctx, "ctx");
                Intrinsics.checkNotNullParameter(intent, "<anonymous parameter 1>");
                LocationManagerRegistry locationManagerRegistry2 = LocationManagerRegistry.INSTANCE;
                Context applicationContext = ctx.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                locationManagerRegistry2.logPluginEngineCreated(applicationContext, 9, "PluginableLocationManager+RunModeConfigs.sequenceRun()");
                return new PluginableLocationManager(ctx, RunModeConfigs.INSTANCE.sequenceRun());
            }
        });
        locationManagerRegistry.register(10, new Function2<Context, Intent, ILocationManager>() { // from class: com.zjwh.android_wh_physicalfitness.utils.sport.LocationManagerRegistry.4
            @Override // kotlin.jvm.functions.Function2
            @NotNull
            public final ILocationManager invoke(@NotNull Context ctx, @NotNull Intent intent) {
                Intrinsics.checkNotNullParameter(ctx, "ctx");
                Intrinsics.checkNotNullParameter(intent, "<anonymous parameter 1>");
                return new PluginableLocationManager(ctx, RunModeConfigs.INSTANCE.endRun());
            }
        });
    }

    private LocationManagerRegistry() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logPluginEngineCreated(Context appCtx, int serviceType, String label) {
        String str = "[LocDiag] PluginRunService LocationManagerRegistry serviceType=" + serviceType + PPSLabelView.Code + label + " recordFlag=" + SportRecordManager.getInstance().getTimestamp();
        SportLogUtils.getInstanceLog().writeLogToSDCard(str);
        AppDiagLogStore.INSTANCE.appendTextLine(appCtx, str);
    }

    @NotNull
    public final ILocationManager create(@NotNull Context context, int serviceType, @NotNull Intent intent) {
        ILocationManager invoke;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Function2<Context, Intent, ILocationManager> function2 = creators.get(Integer.valueOf(serviceType));
        return (function2 == null || (invoke = function2.invoke(context, intent)) == null) ? new NormalLocationManager(context) : invoke;
    }

    public final void register(int serviceType, @NotNull Function2<? super Context, ? super Intent, ? extends ILocationManager> creator) {
        Intrinsics.checkNotNullParameter(creator, "creator");
        creators.put(Integer.valueOf(serviceType), creator);
    }
}
