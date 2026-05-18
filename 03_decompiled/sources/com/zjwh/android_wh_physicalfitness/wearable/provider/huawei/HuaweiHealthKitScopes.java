package com.zjwh.android_wh_physicalfitness.wearable.provider.huawei;

import com.huawei.hms.hihealth.data.Scopes;
import com.zjwh.android_wh_physicalfitness.wearable.model.MetricType;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/wearable/provider/huawei/HuaweiHealthKitScopes;", "", "()V", "scopesFor", "", "", "metrics", "", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/MetricType;", "(Ljava/util/Set;)[Ljava/lang/String;", "wearable_core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHuaweiHealthKitScopes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HuaweiHealthKitScopes.kt\ncom/zjwh/android_wh_physicalfitness/wearable/provider/huawei/HuaweiHealthKitScopes\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,42:1\n37#2,2:43\n*S KotlinDebug\n*F\n+ 1 HuaweiHealthKitScopes.kt\ncom/zjwh/android_wh_physicalfitness/wearable/provider/huawei/HuaweiHealthKitScopes\n*L\n39#1:43,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class HuaweiHealthKitScopes {

    @NotNull
    public static final HuaweiHealthKitScopes INSTANCE = new HuaweiHealthKitScopes();

    private HuaweiHealthKitScopes() {
    }

    @NotNull
    public final String[] scopesFor(@NotNull Set<? extends MetricType> metrics) {
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        if (metrics.isEmpty()) {
            return new String[]{Scopes.HEALTHKIT_STEP_READ, Scopes.HEALTHKIT_HEARTRATE_READ};
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (metrics.contains(MetricType.STEPS)) {
            linkedHashSet.add(Scopes.HEALTHKIT_STEP_READ);
            linkedHashSet.add(Scopes.HEALTHKIT_STEP_WRITE);
        }
        if (metrics.contains(MetricType.HEART_RATE)) {
            linkedHashSet.add(Scopes.HEALTHKIT_HEARTRATE_READ);
            linkedHashSet.add(Scopes.HEALTHKIT_HEARTRATE_WRITE);
        }
        if (metrics.contains(MetricType.GROUND_CONTACT_TIME) || metrics.contains(MetricType.VERTICAL_OSCILLATION)) {
            linkedHashSet.add(Scopes.HEALTHKIT_ACTIVITY_RECORD_READ);
            linkedHashSet.add(Scopes.HEALTHKIT_ACTIVITY_RECORD_WRITE);
        }
        if (linkedHashSet.isEmpty()) {
            linkedHashSet.add(Scopes.HEALTHKIT_STEP_READ);
            linkedHashSet.add(Scopes.HEALTHKIT_HEARTRATE_READ);
        }
        return (String[]) linkedHashSet.toArray(new String[0]);
    }
}
