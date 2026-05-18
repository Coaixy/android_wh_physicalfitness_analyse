package com.byazt.juy;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.bgw.by;
import com.byazt.bgw.gi;
import com.byazt.bgw.wy;
import com.byazt.bk.IDownloadHttpService;
import com.byazt.juy.jf;
import com.byazt.leu.BaseException;
import com.byazt.stf.DownloadHandleService;
import com.byazt.yon.DownloadInfo;
import com.byazt.yon.DownloadTask;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.igexin.assist.util.AssistUtils;
import com.igexin.sdk.PushConsts;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import okhttp3.Dispatcher;
import okhttp3.Dns;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 40, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    public static int f3794a;
    public static boolean an;
    public static volatile sl ax;
    public static final List<Object> b;
    public static volatile DownloadReceiver c;
    public static volatile ek dm;
    public static volatile q dw;
    public static volatile ExecutorService e;
    public static volatile wy eb;
    public static volatile ExecutorService ek;
    public static volatile ExecutorService f;
    public static volatile ExecutorService g;
    public static volatile iy gi;
    public static final int gu;
    public static volatile ExecutorService i;
    public static volatile m ix;
    public static volatile ExecutorService iy;
    public static boolean ja;
    public static volatile ExecutorService jf;
    public static final List<com.byazt.bgw.v> jz;
    public static volatile dm k;
    public static volatile v l;
    public static volatile st lg;
    public static volatile IDownloadHttpService m;
    public static volatile ek mi;
    public static f nh;
    public static boolean oj;
    public static volatile ScheduledExecutorService p;
    public static volatile ExecutorService q;
    public static volatile com.byazt.eid.ix qj;
    public static volatile com.byazt.stf.st re;
    public static int rt;
    public static com.byazt.eid.l s;
    public static volatile IDownloadHttpService sl;
    public static volatile boolean sp;
    public static volatile Context st;
    public static volatile com.byazt.bk.dm t;
    public static final int tp;
    public static final int uh;
    public static volatile jf ut;
    public static volatile com.byazt.bk.dm v;
    public static volatile com.byazt.bk.re vr;
    public static volatile mi x;
    public static volatile com.byazt.bk.re y;
    public static int yq;
    public static volatile gi z;
    public static final int zw;
    public static volatile List<by> ab = new ArrayList();
    public static volatile boolean wy = false;
    public static volatile OkHttpClient mp = null;
    public static final List<com.byazt.bgw.t> by = new ArrayList();
    public static boolean j = false;

    public interface st {

        /* renamed from: com.byazt.juy.l$st$st, reason: collision with other inner class name */
        public interface InterfaceC0197st {
            void st();
        }

        t ix();

        ek st();

        g st(InterfaceC0197st interfaceC0197st);
    }

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors() + 1;
        uh = availableProcessors;
        tp = (Runtime.getRuntime().availableProcessors() * 2) + 1;
        zw = availableProcessors;
        gu = availableProcessors;
        rt = 8192;
        jz = new ArrayList();
        b = new ArrayList();
        ja = true;
        an = false;
        sp = false;
    }

    private l() {
    }

    public static st a() {
        return lg;
    }

    public static com.byazt.stf.st ab() {
        if (re == null) {
            synchronized (l.class) {
                try {
                    if (re == null) {
                        re = new com.byazt.stf.eb();
                    }
                } finally {
                }
            }
        }
        return re;
    }

    public static ExecutorService ax() {
        return f != null ? f : e();
    }

    public static boolean b() {
        StringBuilder sb = new StringBuilder("supportMultiProc::=");
        sb.append(lg != null);
        com.byazt.vej.st.st("wjd", sb.toString());
        return lg != null;
    }

    public static dm by() {
        if (k == null) {
            synchronized (l.class) {
                try {
                    if (k == null) {
                        k = new com.byazt.stf.l();
                    }
                } finally {
                }
            }
        }
        return k;
    }

    public static m c() {
        if (ix == null) {
            synchronized (l.class) {
                try {
                    if (ix == null) {
                        ix = new com.byazt.stf.k();
                    }
                } finally {
                }
            }
        }
        return ix;
    }

    public static IDownloadHttpService dm() {
        if (sl == null) {
            synchronized (l.class) {
                try {
                    if (sl == null) {
                        sl = new com.byazt.stf.mi();
                    }
                } finally {
                }
            }
        }
        return sl;
    }

    public static ek dw() {
        if (mi == null) {
            synchronized (l.class) {
                try {
                    if (mi == null) {
                        mi = new com.byazt.stf.dm();
                    }
                } finally {
                }
            }
        }
        return mi;
    }

    public static ExecutorService e() {
        if (iy == null) {
            synchronized (l.class) {
                try {
                    if (iy == null) {
                        int i2 = zw;
                        com.byazt.yo.k kVar = new com.byazt.yo.k(i2, i2, 15L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new com.byazt.zrc.st("DownloadThreadPool-mix-fixed", true));
                        try {
                            kVar.allowCoreThreadTimeOut(true);
                        } catch (Throwable th) {
                            com.byazt.hd.ax.st(th);
                        }
                        iy = kVar;
                    }
                } finally {
                }
            }
        }
        return iy;
    }

    public static List<by> eb() {
        List<by> list;
        synchronized (ab) {
            list = ab;
        }
        return list;
    }

    public static ExecutorService ek() {
        return q != null ? q : e();
    }

    public static ExecutorService f() {
        if (g == null) {
            synchronized (l.class) {
                try {
                    if (g == null) {
                        int i2 = gu;
                        com.byazt.yo.k kVar = new com.byazt.yo.k(i2, i2, 15L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new com.byazt.zrc.st("DownloadThreadPool-db-fixed", true));
                        try {
                            kVar.allowCoreThreadTimeOut(true);
                        } catch (Throwable th) {
                            com.byazt.hd.ax.st(th);
                        }
                        g = kVar;
                    }
                } finally {
                }
            }
        }
        return g;
    }

    public static ScheduledExecutorService g() {
        if (p == null) {
            synchronized (l.class) {
                try {
                    if (p == null) {
                        p = new com.byazt.yo.eb(1, new com.byazt.zrc.st("DownloadThreadPool-Schedule", true));
                    }
                } finally {
                }
            }
        }
        return p;
    }

    public static ek gi() {
        if (dm == null) {
            synchronized (l.class) {
                try {
                    if (dm == null) {
                        dm = lg.st();
                    }
                } finally {
                }
            }
        }
        return dm;
    }

    public static synchronized boolean gu() {
        boolean z2;
        synchronized (l.class) {
            z2 = oj;
        }
        return z2;
    }

    public static com.byazt.bk.re i() {
        return y;
    }

    public static synchronized void ix(DownloaderBuilder downloaderBuilder) {
        synchronized (l.class) {
            l(downloaderBuilder);
        }
    }

    public static ExecutorService iy() {
        if (jf == null) {
            synchronized (l.class) {
                try {
                    if (jf == null) {
                        int i2 = tp;
                        com.byazt.yo.k kVar = new com.byazt.yo.k(i2, i2, 15L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new com.byazt.zrc.st("DownloadThreadPool-chunk-fixed", true));
                        try {
                            kVar.allowCoreThreadTimeOut(true);
                        } catch (Throwable th) {
                            com.byazt.hd.ax.st(th);
                        }
                        jf = kVar;
                    }
                } finally {
                }
            }
        }
        return jf;
    }

    public static wy j() {
        return eb;
    }

    private static void ja() {
        if (c == null) {
            c = new DownloadReceiver();
        }
        if (j) {
            return;
        }
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(PushConsts.ACTION_BROADCAST_NETWORK_CHANGE);
            st.registerReceiver(c, intentFilter);
            j = true;
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }

    public static OkHttpClient.Builder jf() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        builder.connectTimeout(30000L, timeUnit).readTimeout(30000L, timeUnit).writeTimeout(30000L, timeUnit).retryOnConnectionFailure(true).followRedirects(true).protocols(Collections.singletonList(Protocol.HTTP_1_1));
        if (i != null) {
            builder.dispatcher(new Dispatcher(i));
        }
        return builder;
    }

    public static boolean jz() {
        return sp;
    }

    public static IDownloadHttpService k() {
        return m;
    }

    private static void l(DownloaderBuilder downloaderBuilder) {
        if (downloaderBuilder != null) {
            if (downloaderBuilder.getContext() != null) {
                st(downloaderBuilder.getContext());
            }
            if (downloaderBuilder.getDownloadCache() != null) {
                st(downloaderBuilder.getDownloadCache());
            }
            if (downloaderBuilder.getIdGenerator() != null) {
                st(downloaderBuilder.getIdGenerator());
            }
            if (downloaderBuilder.getChunkCntCalculator() != null) {
                st(downloaderBuilder.getChunkCntCalculator());
            }
            if (downloaderBuilder.getNotificationClickCallback() != null) {
                st(downloaderBuilder.getNotificationClickCallback());
            }
            if (downloaderBuilder.getMaxDownloadPoolSize() != 0) {
                ix(downloaderBuilder.getMaxDownloadPoolSize());
            }
            if (downloaderBuilder.getHttpService() != null) {
                st(downloaderBuilder.getHttpService());
            }
            if (downloaderBuilder.getHeadHttpService() != null) {
                st(downloaderBuilder.getHeadHttpService());
            }
            if (downloaderBuilder.getDownloadLaunchHandler() != null) {
                st(downloaderBuilder.getDownloadLaunchHandler());
            }
            if (downloaderBuilder.getCPUThreadExecutor() != null) {
                l(downloaderBuilder.getCPUThreadExecutor());
            }
            if (downloaderBuilder.getIOThreadExecutor() != null) {
                k(downloaderBuilder.getIOThreadExecutor());
            }
            if (downloaderBuilder.getMixDefaultDownloadExecutor() != null) {
                eb(downloaderBuilder.getMixDefaultDownloadExecutor());
            }
            if (downloaderBuilder.getMixFrequentDownloadExecutor() != null) {
                re(downloaderBuilder.getMixFrequentDownloadExecutor());
            }
            if (downloaderBuilder.getMixApkDownloadExecutor() != null) {
                mi(downloaderBuilder.getMixApkDownloadExecutor());
            }
            if (downloaderBuilder.getDBThreadExecutor() != null) {
                dm(downloaderBuilder.getDBThreadExecutor());
            }
            if (downloaderBuilder.getChunkThreadExecutor() != null) {
                st(downloaderBuilder.getChunkThreadExecutor());
            }
            if (downloaderBuilder.getOkHttpDispatcherExecutor() != null) {
                ix(downloaderBuilder.getOkHttpDispatcherExecutor());
            }
            if (!downloaderBuilder.getDownloadCompleteHandlers().isEmpty()) {
                st(downloaderBuilder.getDownloadCompleteHandlers());
            }
            if (downloaderBuilder.getMonitorConfig() != null) {
                gi = downloaderBuilder.getMonitorConfig();
            }
            if (downloaderBuilder.getWriteBufferSize() > 1024) {
                rt = downloaderBuilder.getWriteBufferSize();
            }
            if (downloaderBuilder.getChunkAdjustCalculator() != null) {
                st(downloaderBuilder.getChunkAdjustCalculator());
            }
            if (downloaderBuilder.isDownloadInMultiProcess()) {
                wy = true;
            }
            if (downloaderBuilder.getDownloadExpSwitch() != 0) {
                f3794a = downloaderBuilder.getDownloadExpSwitch();
            }
            if (downloaderBuilder.getDownloadSetting() != null) {
                st(downloaderBuilder.getDownloadSetting());
            }
            if (downloaderBuilder.getDownloadDns() != null) {
                y = downloaderBuilder.getDownloadDns();
            }
            if (downloaderBuilder.getTTNetHandler() != null) {
                jf tTNetHandler = downloaderBuilder.getTTNetHandler();
                ut = tTNetHandler;
                if (tTNetHandler.st()) {
                    st(ut.ix());
                    st(ut.l());
                } else {
                    st(dm());
                    st(lg());
                }
            }
            ix(downloaderBuilder.needAutoRefreshUnSuccessTask());
            if (downloaderBuilder.getDownloadMonitorListener() != null) {
                st(downloaderBuilder.getDownloadMonitorListener());
            }
        }
    }

    public static com.byazt.bk.dm lg() {
        if (t == null) {
            synchronized (l.class) {
                try {
                    if (t == null) {
                        t = new com.byazt.stf.re();
                    }
                } finally {
                }
            }
        }
        return t;
    }

    public static boolean m() {
        return com.byazt.ytr.st.l().st("switch_not_auto_boot_service", an ? 1 : 0) > 0;
    }

    public static com.byazt.eid.ix mi() {
        return qj;
    }

    @NonNull
    public static JSONObject mp() {
        return (z == null || z.st() == null) ? com.byazt.oqj.eb.lg : z.st();
    }

    public static f oj() {
        return nh;
    }

    public static com.byazt.bk.re p() {
        if (vr == null) {
            synchronized (l.class) {
                try {
                    if (vr == null) {
                        vr = new com.byazt.bk.re() { // from class: com.byazt.juy.l.2
                            @Override // com.byazt.bk.re
                            public List<InetAddress> st(String str) throws UnknownHostException {
                                return Dns.SYSTEM.lookup(str);
                            }
                        };
                    }
                } finally {
                }
            }
        }
        return vr;
    }

    public static OkHttpClient q() {
        if (mp == null) {
            synchronized (l.class) {
                try {
                    if (mp == null) {
                        mp = jf().build();
                    }
                } finally {
                }
            }
        }
        return mp;
    }

    public static List<com.byazt.bgw.t> qj() {
        return by;
    }

    public static com.byazt.bk.dm re() {
        return v;
    }

    @NonNull
    public static com.byazt.eid.l rt() {
        if (s == null) {
            s = new com.byazt.eid.l() { // from class: com.byazt.juy.l.3
                @Override // com.byazt.eid.l
                public void ix(int i2, String str, JSONObject jSONObject) {
                }

                @Override // com.byazt.eid.l
                public void st(int i2, String str, JSONObject jSONObject) {
                }
            };
        }
        return s;
    }

    public static ExecutorService sl() {
        if (ek == null) {
            synchronized (l.class) {
                try {
                    if (ek == null) {
                        int i2 = uh;
                        com.byazt.yo.k kVar = new com.byazt.yo.k(i2, i2, 15L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new com.byazt.zrc.st("DownloadThreadPool-cpu-fixed", true));
                        try {
                            kVar.allowCoreThreadTimeOut(true);
                        } catch (Throwable th) {
                            com.byazt.hd.ax.st(th);
                        }
                        ek = kVar;
                    }
                } finally {
                }
            }
        }
        return ek;
    }

    public static void st(f fVar) {
    }

    public static ExecutorService t() {
        return e != null ? e : sl();
    }

    public static jf tp() {
        if (ut == null) {
            synchronized (l.class) {
                try {
                    if (ut == null) {
                        ut = new jf.st();
                    }
                } finally {
                }
            }
        }
        return ut;
    }

    public static q uh() {
        if (dw == null) {
            synchronized (l.class) {
                try {
                    if (dw == null) {
                        dw = new com.byazt.stf.m();
                    }
                } finally {
                }
            }
        }
        return dw;
    }

    public static synchronized int ut() {
        int i2;
        synchronized (l.class) {
            i2 = rt;
        }
        return i2;
    }

    public static synchronized iy v() {
        iy iyVar;
        synchronized (l.class) {
            iyVar = gi;
        }
        return iyVar;
    }

    public static boolean vr() {
        return ja;
    }

    public static int wy() {
        return f3794a;
    }

    public static synchronized sl x() {
        sl slVar;
        synchronized (l.class) {
            slVar = ax;
        }
        return slVar;
    }

    public static void y() {
        if (TextUtils.isEmpty(com.byazt.oqj.eb.l)) {
            com.byazt.oqj.eb.l = AssistUtils.BRAND_OPPO;
            com.byazt.oqj.eb.ix = AssistUtils.BRAND_OPPO.toUpperCase();
        }
    }

    public static mi yq() {
        if (x == null) {
            synchronized (l.class) {
                try {
                    if (x == null) {
                        x = new com.byazt.stf.ix();
                    }
                } finally {
                }
            }
        }
        return x;
    }

    public static v z() {
        if (l == null) {
            synchronized (l.class) {
                try {
                    if (l == null) {
                        l = new com.byazt.stf.lg();
                    }
                } finally {
                }
            }
        }
        return l;
    }

    public static synchronized Context zw() {
        Context context;
        synchronized (l.class) {
            context = st;
        }
        return context;
    }

    private static void k(ExecutorService executorService) {
        if (executorService != null) {
            e = executorService;
        }
    }

    private static void mi(ExecutorService executorService) {
        if (executorService != null) {
            q = executorService;
        }
    }

    private static void re(ExecutorService executorService) {
        if (executorService != null) {
            f = executorService;
        }
    }

    public static synchronized void st(DownloaderBuilder downloaderBuilder) {
        synchronized (l.class) {
            if (sp) {
                com.byazt.vej.st.eb("DownloadComponentManager", "component has init");
                return;
            }
            boolean z2 = wy;
            l(downloaderBuilder);
            if (ix == null) {
                ix = new com.byazt.stf.k();
            }
            if (mi == null) {
                mi = new com.byazt.stf.dm();
            }
            if (dm == null && lg != null) {
                dm = lg.st();
            }
            if (l == null) {
                l = new com.byazt.stf.lg();
            }
            if (re == null) {
                re = new com.byazt.stf.eb();
            }
            if (k == null) {
                k = new com.byazt.stf.l();
            }
            if (x == null) {
                x = new com.byazt.stf.ix();
            }
            if (dw == null) {
                dw = new com.byazt.stf.m();
            }
            int i2 = yq;
            if (i2 <= 0 || i2 > uh) {
                yq = uh;
            }
            ja();
            if (wy && !z2 && !com.byazt.eox.re.l()) {
                com.byazt.stf.sl.st(true).startService();
            } else if (com.byazt.eox.re.k()) {
                ExecutorService t2 = t();
                if (t2 != null) {
                    t2.execute(new Runnable() { // from class: com.byazt.juy.l.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Context zw2 = l.zw();
                            if (zw2 != null) {
                                com.byazt.eox.re.k(zw2);
                            }
                        }
                    });
                }
            } else {
                Context zw2 = zw();
                if (zw2 != null) {
                    com.byazt.eox.re.k(zw2);
                }
            }
            y();
            sp = true;
        }
    }

    public static synchronized void ix() {
        synchronized (l.class) {
            if (wy) {
                return;
            }
            wy = true;
            try {
                Intent intent = new Intent(zw(), (Class<?>) DownloadHandleService.class);
                intent.setAction("com.ss.android.downloader.action.MULTI_PROCESS_NOTIFY");
                zw().startService(intent);
                if (!com.byazt.eox.re.l()) {
                    com.byazt.stf.sl.st(true).startService();
                }
            } catch (Throwable th) {
                wy = false;
                com.byazt.hd.ax.st(th);
            }
        }
    }

    private static void eb(ExecutorService executorService) {
        if (executorService != null) {
            iy = executorService;
        }
    }

    private static void dm(ExecutorService executorService) {
        if (executorService != null) {
            g = executorService;
        }
    }

    public static void ix(com.byazt.bgw.v vVar) {
        List<com.byazt.bgw.v> list = jz;
        synchronized (list) {
            if (vVar != null) {
                try {
                    if (list.contains(vVar)) {
                        list.remove(vVar);
                    }
                } finally {
                }
            }
        }
    }

    public static void ix(DownloadTask downloadTask, int i2) {
        List<Object> list = b;
        synchronized (list) {
            try {
                Iterator<Object> it = list.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static com.byazt.bk.mi ix(String str, List<com.byazt.yon.l> list, int i2, boolean z2, DownloadInfo downloadInfo) throws BaseException, IOException {
        com.byazt.bk.dm re2 = i2 == 1 ? re() : lg();
        if (re2 != null) {
            long j2 = 0;
            try {
                if (z2) {
                    try {
                        j2 = System.currentTimeMillis();
                    } catch (IOException e2) {
                        throw e2;
                    }
                }
                com.byazt.bk.mi st2 = re2.st(str, list);
                if (z2) {
                    com.byazt.eid.st.st(st2, str, null, System.currentTimeMillis() - j2, TtmlNode.TAG_HEAD, i2, null, downloadInfo);
                }
                return st2;
            } catch (Throwable th) {
                if (z2) {
                    com.byazt.eid.st.st(null, str, null, System.currentTimeMillis() - j2, TtmlNode.TAG_HEAD, i2, null, downloadInfo);
                }
                throw th;
            }
        }
        throw new BaseException(1022, new IOException("httpService not exist, netLib = " + i2));
    }

    public static void ix(ExecutorService executorService) {
        if (executorService != null) {
            i = executorService;
        }
    }

    public static void ix(Runnable runnable) {
        ix(runnable, false);
    }

    public static void ix(Runnable runnable, boolean z2) {
        if (runnable == null) {
            return;
        }
        if (z2 && !com.byazt.eox.re.k()) {
            runnable.run();
        } else {
            t().execute(runnable);
        }
    }

    public static synchronized void st() {
        synchronized (l.class) {
            try {
                if (j && c != null && st != null) {
                    st.unregisterReceiver(c);
                    j = false;
                }
            } catch (Exception e2) {
                com.byazt.hd.ax.st(e2);
            }
        }
    }

    private static void ix(int i2) {
        if (i2 > 0) {
            yq = i2;
        }
    }

    private static void ix(boolean z2) {
        ja = z2;
    }

    public static void st(by byVar) {
        if (byVar == null) {
            return;
        }
        synchronized (ab) {
            ab.add(byVar);
        }
    }

    public static void st(com.byazt.bgw.v vVar) {
        List<com.byazt.bgw.v> list = jz;
        synchronized (list) {
            if (vVar != null) {
                try {
                    if (!list.contains(vVar)) {
                        list.add(vVar);
                    }
                } finally {
                }
            }
        }
    }

    public static void st(com.byazt.oqj.k kVar) {
        List<com.byazt.bgw.v> list = jz;
        synchronized (list) {
            try {
                for (com.byazt.bgw.v vVar : list) {
                    if (vVar != null && kVar != com.byazt.oqj.k.SYNC_START && kVar == com.byazt.oqj.k.SYNC_SUCCESS) {
                        vVar.st();
                    }
                }
                if (kVar == com.byazt.oqj.k.SYNC_SUCCESS) {
                    jz.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized boolean l() {
        boolean z2;
        synchronized (l.class) {
            z2 = wy;
        }
        return z2;
    }

    private static void l(ExecutorService executorService) {
        if (executorService != null) {
            ek = executorService;
        }
    }

    public static void st(DownloadTask downloadTask, int i2) {
        List<Object> list = b;
        synchronized (list) {
            try {
                Iterator<Object> it = list.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void l(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (!com.byazt.eox.re.k()) {
            runnable.run();
        } else {
            f().execute(runnable);
        }
    }

    public static com.byazt.bk.lg st(boolean z2, int i2, String str, List<com.byazt.yon.l> list) throws Exception {
        return st(z2, i2, str, null, list, 0, false, null);
    }

    public static com.byazt.bk.lg st(boolean z2, int i2, String str, String str2, List<com.byazt.yon.l> list, int i3, boolean z3, DownloadInfo downloadInfo) throws Exception {
        List<com.byazt.yon.l> list2;
        int i4;
        com.byazt.bk.lg st2;
        if (!TextUtils.isEmpty(str2)) {
            List<com.byazt.yon.l> arrayList = list == null ? new ArrayList<>() : list;
            arrayList.add(new com.byazt.yon.l("ss_d_request_host_ip_114", str2));
            list2 = arrayList;
            i4 = 1;
        } else if (z2) {
            list2 = list;
            i4 = i3;
        } else {
            i4 = 2;
            list2 = list;
        }
        int[] st3 = st(i4);
        Exception exc = null;
        for (int i5 : st3) {
            try {
                st2 = st(i2, str, str2, list2, i5, z3, downloadInfo);
            } catch (Exception e2) {
                if (downloadInfo.isExpiredRedownload() && com.byazt.eox.re.mi(e2) && com.byazt.eox.re.l(list2)) {
                    com.byazt.vej.st.st("dcach::http exception 304, throw excepiton, not retry " + e2);
                    throw e2;
                }
                exc = e2;
            }
            if (st2 != null) {
                return st2;
            }
        }
        if (exc == null) {
            return null;
        }
        throw exc;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.byazt.bk.lg st(int r11, java.lang.String r12, java.lang.String r13, java.util.List<com.byazt.yon.l> r14, int r15, boolean r16, com.byazt.yon.DownloadInfo r17) throws com.byazt.leu.BaseException, java.io.IOException {
        /*
            r7 = r15
            r0 = 1
            if (r7 != r0) goto L9
            com.byazt.bk.IDownloadHttpService r0 = k()
            goto Ld
        L9:
            com.byazt.bk.IDownloadHttpService r0 = dm()
        Ld:
            if (r0 == 0) goto L57
            r1 = 0
            r2 = 0
            if (r16 == 0) goto L18
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L20
        L18:
            r4 = r11
            r5 = r12
            r6 = r14
            goto L24
        L1c:
            r0 = move-exception
            r5 = r12
        L1e:
            r8 = r1
            goto L43
        L20:
            r0 = move-exception
            r5 = r12
        L22:
            r1 = r0
            goto L42
        L24:
            com.byazt.bk.lg r0 = r0.downloadWithConnection(r11, r12, r14)     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L40
            if (r16 == 0) goto L3d
            long r8 = java.lang.System.currentTimeMillis()
            long r8 = r8 - r2
            java.lang.String r6 = "get"
            r10 = 0
            r1 = r0
            r2 = r12
            r3 = r13
            r4 = r8
            r7 = r15
            r8 = r10
            r9 = r17
            com.byazt.eid.st.st(r1, r2, r3, r4, r6, r7, r8, r9)
        L3d:
            return r0
        L3e:
            r0 = move-exception
            goto L1e
        L40:
            r0 = move-exception
            goto L22
        L42:
            throw r1     // Catch: java.lang.Throwable -> L3e
        L43:
            if (r16 == 0) goto L56
            long r9 = java.lang.System.currentTimeMillis()
            long r9 = r9 - r2
            java.lang.String r6 = "get"
            r1 = 0
            r2 = r12
            r3 = r13
            r4 = r9
            r7 = r15
            r9 = r17
            com.byazt.eid.st.st(r1, r2, r3, r4, r6, r7, r8, r9)
        L56:
            throw r0
        L57:
            com.byazt.leu.BaseException r0 = new com.byazt.leu.BaseException
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "httpService not exist, netLib = "
            r2.<init>(r3)
            r2.append(r15)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            r2 = 1022(0x3fe, float:1.432E-42)
            r0.<init>(r2, r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.juy.l.st(int, java.lang.String, java.lang.String, java.util.List, int, boolean, com.byazt.yon.DownloadInfo):com.byazt.bk.lg");
    }

    public static com.byazt.bk.mi st(String str, List<com.byazt.yon.l> list) throws Exception {
        return st(str, list, 0, false, null);
    }

    public static com.byazt.bk.mi st(String str, List<com.byazt.yon.l> list, int i2, boolean z2, DownloadInfo downloadInfo) throws Exception {
        com.byazt.bk.mi ix2;
        Exception e2 = null;
        for (int i3 : st(i2)) {
            try {
                ix2 = ix(str, list, i3, z2, downloadInfo);
            } catch (Exception e3) {
                e2 = e3;
            }
            if (ix2 != null) {
                return ix2;
            }
        }
        if (e2 == null) {
            return null;
        }
        throw e2;
    }

    private static int[] st(int i2) {
        if (i2 == 1) {
            return new int[]{0};
        }
        if (i2 == 2) {
            return new int[]{1};
        }
        if (i2 != 3) {
            return new int[]{1, 0};
        }
        return new int[]{0, 1};
    }

    public static synchronized void st(sl slVar) {
        synchronized (l.class) {
            if (slVar != null) {
                ax = slVar;
                if (ix instanceof com.byazt.stf.k) {
                    ((com.byazt.stf.k) ix).dm();
                }
            }
        }
    }

    public static void st(ExecutorService executorService) {
        if (executorService != null) {
            jf = executorService;
        }
    }

    private static void st(List<com.byazt.bgw.t> list) {
        List<com.byazt.bgw.t> list2 = by;
        if (list2.isEmpty()) {
            synchronized (list2) {
                list2.addAll(list);
            }
        }
    }

    public static void st(boolean z2) {
        an = z2;
    }

    public static void st(Runnable runnable) {
        st(runnable, false);
    }

    public static void st(Runnable runnable, boolean z2) {
        if (runnable == null) {
            return;
        }
        if (z2 && !com.byazt.eox.re.k()) {
            runnable.run();
        } else {
            sl().execute(runnable);
        }
    }

    public static Future st(Runnable runnable, long j2, TimeUnit timeUnit) {
        if (runnable == null) {
            return null;
        }
        return g().schedule(runnable, j2, timeUnit);
    }

    public static void st(IDownloadHttpService iDownloadHttpService) {
        if (iDownloadHttpService != null) {
            m = iDownloadHttpService;
        }
        oj = m != null;
    }

    public static void st(com.byazt.bk.dm dmVar) {
        if (dmVar != null) {
            v = dmVar;
        }
    }

    private static void st(m mVar) {
        if (mVar != null) {
            ix = mVar;
        }
    }

    private static void st(v vVar) {
        if (vVar != null) {
            l = vVar;
        }
    }

    private static void st(com.byazt.eid.ix ixVar) {
        if (ixVar != null) {
            qj = ixVar;
        }
    }

    public static void st(gi giVar) {
        z = giVar;
        com.byazt.ytr.st.st();
    }

    private static void st(dm dmVar) {
        if (dmVar != null) {
            k = dmVar;
        }
    }

    public static void st(wy wyVar) {
        if (wyVar != null) {
            eb = wyVar;
        }
    }

    private static void st(mi miVar) {
        if (miVar != null) {
            x = miVar;
        }
    }

    public static synchronized void st(Context context) {
        synchronized (l.class) {
            if (context != null) {
                if (st == null) {
                    st = context.getApplicationContext();
                    com.byazt.yah.st.st().st(st);
                }
            }
        }
    }

    public static int st(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return 0;
        }
        String taskKey = downloadInfo.getTaskKey();
        if (TextUtils.isEmpty(taskKey)) {
            taskKey = downloadInfo.getUrl();
        }
        return st(taskKey, downloadInfo.getSavePath());
    }

    public static int st(String str, String str2) {
        v z2 = z();
        if (z2 == null) {
            return 0;
        }
        return z2.st(str, str2);
    }

    public static void st(com.byazt.eid.l lVar) {
        s = lVar;
    }

    public static void st(st stVar) {
        com.byazt.vej.st.st("wjd", "setIndependentServiceCreator::creator=" + stVar);
        lg = stVar;
    }
}
