package com.kwad.sdk.crash.report;

import android.util.Log;
import androidx.annotation.Nullable;
import com.kwad.sdk.crash.model.message.ExceptionMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class c implements e {
    private ArrayList<a> beF = new ArrayList<>();

    public static class a {
        private ExceptionMessage beG;
        private int beH;

        public a(ExceptionMessage exceptionMessage, int i) {
            this.beG = exceptionMessage;
            this.beH = i;
        }
    }

    private void Qw() {
        if (this.beF.isEmpty()) {
            return;
        }
        try {
            Iterator<a> it = this.beF.iterator();
            while (it.hasNext()) {
                a next = it.next();
                b(next.beG, next.beH, null);
                it.remove();
            }
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(th);
        }
    }

    private void b(ExceptionMessage exceptionMessage, int i, @Nullable CountDownLatch countDownLatch) {
        if (exceptionMessage == null || !c(exceptionMessage)) {
            return;
        }
        if (i == 3) {
            com.kwad.sdk.crash.report.a.b(exceptionMessage);
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(com.kwad.sdk.crash.report.request.c.d(exceptionMessage));
        com.kwad.sdk.crash.report.request.b.a(arrayList, countDownLatch);
    }

    private boolean c(ExceptionMessage exceptionMessage) {
        try {
            com.kwad.sdk.crash.e PT = com.kwad.sdk.crash.e.PT();
            if (PT.PY() != null && PT.PX() != 2) {
                List<com.kwad.sdk.crash.a> list = PT.PY().bcW;
                double d = PT.PY().bcx;
                String appId = PT.getAppId();
                String sdkVersion = PT.getSdkVersion();
                for (com.kwad.sdk.crash.a aVar : list) {
                    if (aVar != null) {
                        if (!com.kwad.sdk.crash.utils.c.b(aVar.bcu) && !aVar.bcu.contains(appId)) {
                        }
                        if (com.kwad.sdk.crash.utils.c.b(aVar.bcv) || aVar.bcv.contains(sdkVersion)) {
                            if (com.kwad.sdk.crash.utils.c.b(aVar.bcw) || a(exceptionMessage.mCrashDetail, aVar.bcw)) {
                                d = aVar.bcx;
                            }
                        }
                    }
                }
                return Math.random() < d;
            }
            return true;
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.w("BaseExceptionUploader", Log.getStackTraceString(e));
            return true;
        }
    }

    public final void a(ExceptionMessage exceptionMessage, int i, @Nullable CountDownLatch countDownLatch) {
        try {
            Qw();
            b(exceptionMessage, i, countDownLatch);
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(th);
            this.beF.add(new a(exceptionMessage, i));
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }
    }

    private static boolean a(String str, List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (str.contains(it.next())) {
                return true;
            }
        }
        return false;
    }
}
