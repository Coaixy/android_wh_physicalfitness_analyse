package com.zjwh.android_wh_physicalfitness.utils.sport.sensor;

import android.content.Context;
import android.os.Build;
import com.baidu.mobads.sdk.internal.bn;
import com.zjwh.android_wh_physicalfitness.utils.AppDiagLogStore;
import com.zjwh.android_wh_physicalfitness.utils.sport.SportRecordManager;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0007J\b\u0010\u000b\u001a\u00020\fH\u0007¨\u0006\r"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/sport/sensor/SensorDiag;", "", "()V", "emitSportSensorDiag", "", "context", "Landroid/content/Context;", "json", "Lorg/json/JSONObject;", "putDeviceMeta", "putFlagIfPresent", "sportFlagOrMinusOne", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SensorDiag {

    @NotNull
    public static final SensorDiag INSTANCE = new SensorDiag();

    private SensorDiag() {
    }

    @JvmStatic
    public static final void emitSportSensorDiag(@NotNull Context context, @NotNull JSONObject json) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(json, "json");
        try {
            putDeviceMeta(json);
            putFlagIfPresent(json);
            AppDiagLogStore appDiagLogStore = AppDiagLogStore.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            appDiagLogStore.appendJsonLine(applicationContext, json, AppDiagLogStore.DiagFlow.SENSOR);
        } catch (Exception unused) {
        }
    }

    @JvmStatic
    public static final void putDeviceMeta(@NotNull JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        json.put("timestamp_ms", System.currentTimeMillis());
        json.put(bn.f, Build.VERSION.SDK_INT);
        String str = Build.MANUFACTURER;
        if (str == null) {
            str = "";
        }
        json.put("manufacturer", str);
        String str2 = Build.MODEL;
        json.put("model", str2 != null ? str2 : "");
    }

    @JvmStatic
    public static final void putFlagIfPresent(@NotNull JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        long sportFlagOrMinusOne = sportFlagOrMinusOne();
        if (sportFlagOrMinusOne > 0) {
            json.put("flag", sportFlagOrMinusOne);
        }
    }

    @JvmStatic
    public static final long sportFlagOrMinusOne() {
        try {
            long timestamp = SportRecordManager.getInstance().getTimestamp();
            if (timestamp > 0) {
                return timestamp;
            }
            return -1L;
        } catch (Exception unused) {
            return -1L;
        }
    }
}
