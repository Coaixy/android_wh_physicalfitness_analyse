package com.kwad.sdk.crash.online.monitor.block;

import android.os.Looper;
import android.util.Printer;
import com.kwad.sdk.utils.ab;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    private static volatile boolean bdT;
    private static String bdU;
    private static List<String> bdV;
    private static List<String> bdW;
    private static volatile boolean bdX;
    private static volatile boolean bdY;

    public static boolean Qm() {
        if (bdT) {
            return false;
        }
        try {
            return ((Printer) ab.getField(Looper.getMainLooper(), "mLogging")) != null;
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.e("perfMonitor.MonitorDetector", "hasBlockMonitor ", e);
            bdT = true;
            return false;
        }
    }

    public static boolean Qn() {
        if (bdY) {
            return bdX;
        }
        try {
            String str = new String(com.kwad.sdk.core.a.c.LJ().decode("Y29tLnRlbmNlbnQubWF0cml4Lk1hdHJpeA=="));
            com.kwad.sdk.core.d.c.d("perfMonitor.MonitorDetector", "hasMatrix after:" + str);
            Class.forName(str);
            return true;
        } catch (ClassNotFoundException unused) {
            bdX = false;
            bdY = true;
            return bdX;
        }
    }

    public static void a(com.kwad.sdk.crash.online.monitor.a.a aVar) {
        bdV = aVar.ber;
        bdW = aVar.bes;
    }

    public static boolean bY(boolean z) {
        List<String> list = bdV;
        return (list == null || list.isEmpty()) ? h("Y29tLnRlbmNlbnQubWF0cml4LnRyYWNlLmNvcmUuTG9vcGVyTW9uaXRvcg==", true) : c(bdV, true);
    }

    public static boolean bZ(boolean z) {
        List<String> list = bdW;
        if (list == null || list.isEmpty()) {
            return false;
        }
        return c(bdW, false);
    }

    private static boolean c(List<String> list, boolean z) {
        if (bdT) {
            return false;
        }
        try {
            Printer printer = (Printer) ab.getField(Looper.getMainLooper(), "mLogging");
            if (printer != null) {
                bdU = printer.getClass().getName();
                com.kwad.sdk.core.d.c.d("perfMonitor.MonitorDetector", "originPrinter name:" + printer.getClass().getName());
                if (z) {
                    f.gx(bdU);
                }
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    String str = new String(com.kwad.sdk.core.a.c.LJ().decode(it.next()));
                    com.kwad.sdk.core.d.c.d("perfMonitor.MonitorDetector", "printer after:" + str);
                    if (printer.getClass().getName().contains(str)) {
                        com.kwad.sdk.core.d.c.d("perfMonitor.MonitorDetector", "printer monitor");
                        return true;
                    }
                }
            } else {
                com.kwad.sdk.core.d.c.d("perfMonitor.MonitorDetector", "printer not hook");
            }
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.e("perfMonitor.MonitorDetector", "hasBlockMonitor ", e);
            bdT = true;
        }
        return false;
    }

    private static boolean h(String str, boolean z) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        return c(arrayList, z);
    }
}
