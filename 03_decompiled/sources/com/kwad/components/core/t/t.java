package com.kwad.components.core.t;

import android.os.SystemClock;
import android.text.TextUtils;
import com.kwad.sdk.core.config.item.r;
import com.kwad.sdk.internal.api.SceneImpl;
import com.uc.crashsdk.export.LogType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class t {
    public static final String TAG = "t";
    private static final String aln = "com.kwad.components.core.t.t";
    private static volatile t alo;
    private boolean alp = false;
    private r.a alq;

    private t() {
    }

    private static void R(long j) {
        com.kwad.sdk.core.d.c.d(TAG, "checkBySuper end:" + (SystemClock.elapsedRealtime() - j));
    }

    private boolean a(List<String> list, List<String> list2) {
        if (list == null || list.size() <= 0) {
            return false;
        }
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        for (StackTraceElement stackTraceElement : stackTrace) {
            String className = stackTraceElement.getClassName();
            if (className != null) {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    if (className.contains(it.next())) {
                        return true;
                    }
                }
            }
        }
        com.kwad.sdk.m.b.Tu().c(stackTrace);
        return a(list2, stackTrace);
    }

    private static boolean bk(String str) {
        return (str.startsWith("android") || str.startsWith(LogType.JAVA_TYPE) || str.startsWith("dalvik") || str.startsWith("com.android") || str.contains(aln) || !str.startsWith("androidx")) ? false : true;
    }

    private static boolean bl(String str) {
        return !str.startsWith("com.kwad");
    }

    private static boolean bm(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Class.forName(str);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static t wT() {
        if (alo == null) {
            synchronized (t.class) {
                try {
                    if (alo == null) {
                        alo = new t();
                    }
                } finally {
                }
            }
        }
        return alo;
    }

    private void wV() {
        r.a aVar = this.alq;
        if (aVar == null) {
            return;
        }
        if (!this.alp && aVar.aQw.size() > 0) {
            Iterator<String> it = this.alq.aQw.iterator();
            while (it.hasNext()) {
                boolean bm = bm(it.next());
                this.alp = bm;
                if (bm) {
                    break;
                }
            }
        }
        if (this.alp) {
            ArrayList arrayList = new ArrayList();
            if (this.alq.aQt.size() > 0) {
                for (Map.Entry<Integer, String> entry : this.alq.aQt.entrySet()) {
                    if (bm(entry.getValue())) {
                        arrayList.add(entry.getKey());
                    }
                }
            }
            r.a aVar2 = this.alq;
            com.kwad.components.core.p.a.vK().a(a(aVar2.aQu, aVar2.aQv), arrayList);
        }
    }

    public final boolean b(SceneImpl sceneImpl, String str) {
        boolean z;
        if (this.alp) {
            r.a aVar = this.alq;
            z = a(aVar.aQu, aVar.aQv);
        } else {
            z = false;
        }
        com.kwad.components.core.p.a.vK().a(sceneImpl, z, str);
        return z;
    }

    public final void init() {
        r.a aVar = (r.a) com.kwad.sdk.core.config.e.b(com.kwad.sdk.core.config.c.aNf);
        this.alq = aVar;
        if (aVar != null) {
            wV();
        }
    }

    public final int wU() {
        r.a aVar = this.alq;
        if (aVar != null) {
            return aVar.aQx;
        }
        return 0;
    }

    private boolean a(List<String> list, StackTraceElement[] stackTraceElementArr) {
        if (list != null && !list.isEmpty()) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            com.kwad.sdk.core.d.c.d(TAG, "checkBySuper begin:" + elapsedRealtime);
            int length = stackTraceElementArr.length;
            for (int i = 0; i < length; i++) {
                String className = stackTraceElementArr[i].getClassName();
                if (className != null && bk(className) && bl(className)) {
                    try {
                        if (a(list, Class.forName(className).getSuperclass())) {
                            R(elapsedRealtime);
                            return true;
                        }
                    } catch (Throwable unused) {
                    }
                    try {
                        if (className.contains("$") && a(list, Class.forName(className.substring(0, className.lastIndexOf("$"))).getSuperclass())) {
                            R(elapsedRealtime);
                            return true;
                        }
                    } catch (Throwable unused2) {
                        continue;
                    }
                }
            }
            R(elapsedRealtime);
        }
        return false;
    }

    private static boolean a(List<String> list, Class cls) {
        int i = 0;
        while (cls != null && !TextUtils.equals(cls.getName(), "java.lang.Object")) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (cls.getName().contains(it.next())) {
                    return true;
                }
            }
            cls = cls.getSuperclass();
            i++;
            if (i >= 4) {
                break;
            }
        }
        return false;
    }
}
