package com.byazt.si;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import com.byazt.bk.m;
import com.byazt.eox.re;
import com.byazt.hd.ax;
import com.byazt.yon.DownloadInfo;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 468, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static long ix;
    public static final Handler k;
    public static final HandlerThread l;
    public static long st;

    static {
        HandlerThread handlerThread = new HandlerThread("Downloader-preconnecter");
        l = handlerThread;
        ix();
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        k = handler;
        handler.post(new Runnable() { // from class: com.byazt.si.ix.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Process.setThreadPriority(10);
                } catch (Throwable unused) {
                }
            }
        });
    }

    private static void ix() {
        st = com.byazt.ytr.st.l().st("preconnect_connection_outdate_time", 300000L);
        ix = com.byazt.ytr.st.l().st("preconnect_head_info_outdate_time", 300000L);
        st.st().st(com.byazt.ytr.st.l().st("preconnect_max_cache_size", 3));
    }

    public static Looper st() {
        return l.getLooper();
    }

    public static void st(final String str, final m mVar) {
        k.post(new Runnable() { // from class: com.byazt.si.ix.2
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str)) {
                    m mVar2 = mVar;
                    if (mVar2 != null) {
                        mVar2.st(null);
                        return;
                    }
                    return;
                }
                try {
                    try {
                        List<com.byazt.yon.l> ix2 = ix.ix(0L, null, null);
                        r1 = st.st().st(str) ? st.st().st(str, ix2) : null;
                        if (r1 == null) {
                            l lVar = new l(str, ix2, 0L);
                            try {
                                lVar.st();
                                if (lVar.eb()) {
                                    st.st().st(str, lVar);
                                }
                                r1 = lVar;
                            } catch (Exception e) {
                                e = e;
                                r1 = lVar;
                                ax.st(e);
                                try {
                                    r1.l();
                                    return;
                                } catch (Throwable unused) {
                                    return;
                                }
                            } catch (Throwable th) {
                                th = th;
                                r1 = lVar;
                                try {
                                    r1.l();
                                } catch (Throwable unused2) {
                                }
                                throw th;
                            }
                        }
                        Map<String, String> lg = r1.lg();
                        m mVar3 = mVar;
                        if (mVar3 != null) {
                            mVar3.st(lg);
                        }
                        try {
                            r1.l();
                        } catch (Throwable unused3) {
                        }
                    } catch (Exception e2) {
                        e = e2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<com.byazt.yon.l> ix(long j, DownloadInfo downloadInfo, List<com.byazt.yon.l> list) {
        return re.st(list, downloadInfo == null ? null : downloadInfo.geteTag(), j, 0L);
    }
}
