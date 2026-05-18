package com.kwad.sdk.core.threads;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.i;
import com.yfanads.android.adx.thirdpart.filedownload.model.FileDownloadModel;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c {
    public static final String TAG = "c";
    private static int aXK;
    private static int aXL;
    private static int aXM;
    private static final ConcurrentHashMap<ThreadPoolExecutor, Long> aXN = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<ThreadPoolExecutor, String> aXO = new ConcurrentHashMap<>();
    private static long interval;
    private static long startTime;

    public static /* synthetic */ int Og() {
        int i = aXK;
        aXK = i + 1;
        return i;
    }

    public static void a(ThreadPoolExecutor threadPoolExecutor, String str) {
        aXN.put(threadPoolExecutor, Long.valueOf(threadPoolExecutor.getCompletedTaskCount()));
        aXO.put(threadPoolExecutor, str);
    }

    public static void dA(final String str) {
        i.execute(new bi() { // from class: com.kwad.sdk.core.threads.c.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                d fp;
                int i;
                if (TextUtils.isEmpty(str) || (fp = c.fp(str)) == null || (i = fp.aXL) == 0) {
                    return;
                }
                int unused = c.aXL = i;
                if (Math.random() * c.aXL >= 1.0d) {
                    return;
                }
                c.a(fp);
            }
        });
    }

    public static d fp(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            d dVar = new d();
            dVar.parseJson(jSONObject);
            return dVar;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static b b(ThreadPoolExecutor threadPoolExecutor, String str) {
        if (threadPoolExecutor == 0) {
            return null;
        }
        b bVar = new b();
        bVar.aXA = str;
        bVar.aXB = threadPoolExecutor.getCorePoolSize();
        bVar.aXC = threadPoolExecutor.getMaximumPoolSize();
        bVar.aXD = threadPoolExecutor.getPoolSize();
        bVar.aXE = threadPoolExecutor.getActiveCount();
        bVar.aXH = threadPoolExecutor.getQueue() == null ? 0 : threadPoolExecutor.getQueue().size();
        ConcurrentHashMap<ThreadPoolExecutor, Long> concurrentHashMap = aXN;
        long longValue = (!concurrentHashMap.containsKey(threadPoolExecutor) || concurrentHashMap.get(threadPoolExecutor) == null) ? 0L : concurrentHashMap.get(threadPoolExecutor).longValue();
        long completedTaskCount = threadPoolExecutor.getCompletedTaskCount();
        bVar.aXG = completedTaskCount - longValue;
        concurrentHashMap.put(threadPoolExecutor, Long.valueOf(completedTaskCount));
        if (threadPoolExecutor instanceof com.kwad.sdk.core.threads.a.c) {
            bVar.aXF = ((com.kwad.sdk.core.threads.a.c) threadPoolExecutor).Ok();
        } else {
            bVar.aXF = 0L;
        }
        bVar.aXI = SystemClock.elapsedRealtime() - startTime;
        bVar.interval = interval;
        bVar.aXJ = aXL;
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(d dVar) {
        com.kwad.sdk.core.threads.a.b.aXS = true;
        com.kwad.sdk.core.threads.a.a.aXS = true;
        interval = dVar.interval;
        aXM = dVar.aXR;
        HandlerThread handlerThread = new HandlerThread("pollingHT");
        handlerThread.start();
        final Handler handler = new Handler(handlerThread.getLooper());
        startTime = SystemClock.elapsedRealtime();
        handler.post(new bi() { // from class: com.kwad.sdk.core.threads.c.2
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                ExecutorService fo;
                for (String str : GlobalThreadPools.Oa()) {
                    if (str != null && !c.aXO.containsValue(str) && (fo = GlobalThreadPools.fo(str)) != null && (fo instanceof ThreadPoolExecutor) && !c.aXN.containsKey(fo)) {
                        c.a((ThreadPoolExecutor) fo, str);
                    }
                }
                int i = 0;
                for (ThreadPoolExecutor threadPoolExecutor : c.aXO.keySet()) {
                    String str2 = (String) c.aXO.get(threadPoolExecutor);
                    i += threadPoolExecutor.getPoolSize();
                    b b = c.b(threadPoolExecutor, str2);
                    if (b != null) {
                        com.kwad.sdk.commercial.c.s(b);
                    }
                }
                b bVar = new b();
                bVar.aXA = FileDownloadModel.TOTAL;
                bVar.aXD = i;
                com.kwad.sdk.commercial.c.s(bVar);
                c.Og();
                if (c.aXK < c.aXM) {
                    handler.postDelayed(this, c.interval);
                }
            }
        });
    }
}
