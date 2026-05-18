package com.kwad.sdk.crash.online.monitor.block;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {
    private static List<String> bed = null;
    private static List<String> bee = null;
    private static int bef = 5;

    public static void a(com.kwad.sdk.crash.online.monitor.a.a aVar) {
        bed = new ArrayList();
        List<String> list = aVar.beq;
        if (list == null || list.isEmpty()) {
            bed.add("com.kwad");
            bed.add("com.kwai");
            bed.add("com.ksad");
            bed.add("tkruntime");
            bed.add("tachikoma");
            bed.add("kuaishou");
        } else {
            bed.addAll(aVar.beq);
        }
        bef = aVar.bev;
        bee = new ArrayList();
        List<String> list2 = aVar.bep;
        if (list2 != null && !list2.isEmpty()) {
            bee.addAll(aVar.bep);
            return;
        }
        bee.add("android.");
        bee.add("androidx.");
        bee.add("org.");
        bee.add("java.");
    }

    private static boolean gs(String str) {
        List<String> list = bee;
        if (list == null) {
            return false;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (str.contains(it.next())) {
                return true;
            }
        }
        return false;
    }

    private static boolean gt(String str) {
        List<String> list = bed;
        if (list == null) {
            return false;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (str.contains(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static String gu(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String[] split = str.split("\n");
        com.kwad.sdk.core.d.c.d("perfMonitor.Filter", "stacks after split:" + split.length);
        boolean z = false;
        int i = 0;
        for (String str2 : split) {
            if (z || !gs(str2)) {
                if (i >= bef) {
                    return "";
                }
                if (gt(str2)) {
                    return str;
                }
                i++;
                z = true;
            }
        }
        return "";
    }
}
