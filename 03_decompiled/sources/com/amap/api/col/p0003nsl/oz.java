package com.amap.api.col.p0003nsl;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.amap.api.col.p0003nsl.pa;
import com.amap.api.col.p0003nsl.qa;
import com.amap.api.maps.AMapException;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class oz extends ot {
    private static oz f;
    private qc g;
    private Handler h;

    public static class a extends Handler {
        public /* synthetic */ a(Looper looper, byte b) {
            this(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                int i = message.what;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        private a(Looper looper) {
            super(looper);
        }

        public a() {
        }
    }

    private oz(boolean z) {
        if (z) {
            try {
                this.g = qc.a(new qa.a().a("amap-netmanger-threadpool-%d").c());
            } catch (Throwable th) {
                nv.c(th, "NetManger", "NetManger1");
                th.printStackTrace();
                return;
            }
        }
        if (Looper.myLooper() == null) {
            this.h = new a(Looper.getMainLooper(), (byte) 0);
        } else {
            this.h = new a();
        }
    }

    private static synchronized oz a(boolean z) {
        synchronized (oz.class) {
            try {
                oz ozVar = f;
                if (ozVar == null) {
                    f = new oz(z);
                } else if (z && ozVar.g == null) {
                    ozVar.g = qc.a(new qa.a().a("amap-netmanger-threadpool-%d").c());
                }
            } finally {
                return f;
            }
        }
        return f;
    }

    public static oz b() {
        return a(true);
    }

    public static oz c() {
        return a(false);
    }

    @Deprecated
    public static Map<String, String> d(pa paVar, boolean z) throws me {
        ot.d(paVar);
        paVar.setHttpProtocol(z ? pa.c.HTTPS : pa.c.HTTP);
        Map<String, String> map = null;
        long j = 0;
        boolean z2 = false;
        if (ot.b(paVar)) {
            boolean c = ot.c(paVar);
            try {
                j = SystemClock.elapsedRealtime();
                map = a(paVar, ot.a(paVar, c), ot.c(paVar, c));
            } catch (me e) {
                if (!c) {
                    throw e;
                }
                z2 = true;
            }
        }
        return map == null ? a(paVar, ot.b(paVar, z2), ot.a(paVar, j)) : map;
    }

    @Deprecated
    private static pb e(pa paVar, boolean z) throws me {
        byte[] bArr;
        ot.d(paVar);
        paVar.setHttpProtocol(z ? pa.c.HTTPS : pa.c.HTTP);
        pb pbVar = null;
        long j = 0;
        boolean z2 = false;
        if (ot.b(paVar)) {
            boolean c = ot.c(paVar);
            try {
                j = SystemClock.elapsedRealtime();
                pbVar = b(paVar, ot.a(paVar, c), ot.c(paVar, c));
            } catch (me e) {
                if (e.f() == 21 && paVar.getDegradeAbility() == pa.a.INTERRUPT_IO) {
                    throw e;
                }
                if (!c) {
                    throw e;
                }
                z2 = true;
            }
        }
        return (pbVar == null || (bArr = pbVar.f3083a) == null || bArr.length <= 0) ? b(paVar, ot.b(paVar, z2), ot.a(paVar, j)) : pbVar;
    }

    private static pb b(pa paVar, pa.b bVar, int i) throws me {
        try {
            ot.d(paVar);
            paVar.setDegradeType(bVar);
            paVar.setReal_max_timeout(i);
            return new ox().b(paVar);
        } catch (me e) {
            throw e;
        } catch (Throwable th) {
            th.printStackTrace();
            throw new me(AMapException.ERROR_UNKNOWN);
        }
    }

    private static Map<String, String> a(pa paVar, pa.b bVar, int i) throws me {
        try {
            ot.d(paVar);
            paVar.setDegradeType(bVar);
            paVar.setReal_max_timeout(i);
            return new ox().a(paVar);
        } catch (me e) {
            throw e;
        } catch (Throwable th) {
            th.printStackTrace();
            throw new me(AMapException.ERROR_UNKNOWN);
        }
    }

    public static synchronized void d() {
        synchronized (oz.class) {
            try {
                oz ozVar = f;
                if (ozVar != null) {
                    try {
                        qc qcVar = ozVar.g;
                        if (qcVar != null) {
                            qcVar.e();
                        }
                        Handler handler = ozVar.h;
                        if (handler != null) {
                            handler.removeCallbacksAndMessages(null);
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    f = null;
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    public static pb e(pa paVar) throws me {
        return e(paVar, paVar.isHttps());
    }
}
