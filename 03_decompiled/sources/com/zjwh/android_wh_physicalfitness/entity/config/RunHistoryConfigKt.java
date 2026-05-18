package com.zjwh.android_wh_physicalfitness.entity.config;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001¨\u0006\u0002"}, d2 = {"main", "", "sportsword_1_3_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRunHistoryConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunHistoryConfig.kt\ncom/zjwh/android_wh_physicalfitness/entity/config/RunHistoryConfigKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,98:1\n1747#2,3:99\n*S KotlinDebug\n*F\n+ 1 RunHistoryConfig.kt\ncom/zjwh/android_wh_physicalfitness/entity/config/RunHistoryConfigKt\n*L\n86#1:99,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class RunHistoryConfigKt {
    public static final void main() {
        List listOf = CollectionsKt.listOf(3);
        boolean z = false;
        if (!(listOf instanceof Collection) || !listOf.isEmpty()) {
            Iterator it = listOf.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 3}).contains(Integer.valueOf(((Number) it.next()).intValue()))) {
                    z = true;
                    break;
                }
            }
        }
        System.out.println(z);
    }
}
