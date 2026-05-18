package com.kwad.sdk.crash.b;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwad.library.solder.lib.i;
import com.kwad.sdk.core.d.c;
import com.kwad.sdk.crash.e;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    private static Set<String> bdp;

    static {
        HashSet hashSet = new HashSet();
        bdp = hashSet;
        hashSet.add("commonHT");
        bdp.add("reportHT");
        bdp.add("IpDirectHelper");
        bdp.add("filedownloader serial thread");
        bdp.add("RemitHandoverToDB");
        bdp.add("source-status-callback");
        bdp.add("ObiwanMMAPTracer");
        bdp.add("FrameSequence decoding thread");
    }

    private static boolean O(@NonNull List<StackTraceElement[]> list) {
        Iterator<StackTraceElement[]> it = list.iterator();
        while (it.hasNext()) {
            if (a(it.next())) {
                return true;
            }
        }
        return false;
    }

    private static boolean a(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr == null || stackTraceElementArr.length == 0) {
            return false;
        }
        String[] PU = e.PT().PU();
        if (PU == null || PU.length == 0) {
            return true;
        }
        boolean z = false;
        for (String str : PU) {
            z = a(stackTraceElementArr, str);
            if (z) {
                break;
            }
        }
        if (z) {
            for (String str2 : e.PT().PV()) {
                if (b(stackTraceElementArr, str2)) {
                    return false;
                }
            }
        }
        return z;
    }

    private static boolean b(StackTraceElement[] stackTraceElementArr, String str) {
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            String className = stackTraceElement.getClassName();
            if (!TextUtils.isEmpty(className) && className.contains(str)) {
                c.d("AnrAndNativeAdExceptionCollector", "CrashFilter excludeTags element className=" + className + " exclude tag=" + str);
                return true;
            }
        }
        return false;
    }

    private static boolean gm(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return gn(str) || str.startsWith("ksad-") || str.startsWith("filedownloader serial thread");
    }

    private static boolean gn(String str) {
        if (TextUtils.isEmpty(str) || !str.contains("kwad.kwadsdk")) {
            return false;
        }
        c.d("CrashFilter", "needReportByThreadStr:" + str);
        return true;
    }

    public static boolean go(String str) {
        if (gm(str) || i.cy(str)) {
            return true;
        }
        Set<String> set = bdp;
        if (set == null || !set.contains(str)) {
            return false;
        }
        c.d("CrashFilter", "needReportByThreadName:" + str);
        return true;
    }

    public static boolean gp(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String[] PU = e.PT().PU();
        if (PU == null || PU.length == 0) {
            return true;
        }
        boolean z = false;
        for (String str2 : PU) {
            z = str.contains(str2);
            if (z) {
                break;
            }
        }
        if (z) {
            for (String str3 : e.PT().PV()) {
                if (str.contains(str3)) {
                    return false;
                }
            }
        }
        return z;
    }

    public static boolean v(@NonNull Throwable th) {
        ArrayList arrayList = new ArrayList(5);
        for (int i = 0; i < 5; i++) {
            arrayList.add(th.getStackTrace());
            th = th.getCause();
            if (th == null) {
                break;
            }
        }
        return O(arrayList);
    }

    private static boolean a(@NonNull StackTraceElement[] stackTraceElementArr, String str) {
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            String className = stackTraceElement.getClassName();
            if (!TextUtils.isEmpty(className) && className.contains(str)) {
                c.d("AnrAndNativeAdExceptionCollector", "CrashFilter filterTags element className=" + className + " filter tag=" + str);
                return true;
            }
        }
        return false;
    }
}
