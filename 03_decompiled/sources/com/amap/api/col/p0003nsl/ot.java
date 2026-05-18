package com.amap.api.col.p0003nsl;

import android.os.SystemClock;
import android.text.TextUtils;
import com.amap.api.col.p0003nsl.pa;
import com.amap.api.maps.AMapException;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ot {

    /* renamed from: a, reason: collision with root package name */
    public static int f3062a = 0;
    public static String b = "";
    public static HashMap<String, String> c;
    public static HashMap<String, String> d;
    public static HashMap<String, String> e;
    private static ot f;

    public interface a {
        URLConnection a();
    }

    public ot() {
        mg.e();
    }

    public static ot a() {
        if (f == null) {
            f = new ot();
        }
        return f;
    }

    public static pa.b b(pa paVar, boolean z) {
        return paVar.getDegradeAbility() == pa.a.FIX ? z ? pa.b.FIX_DEGRADE_BYERROR : pa.b.FIX_DEGRADE_ONLY : z ? pa.b.DEGRADE_BYERROR : pa.b.DEGRADE_ONLY;
    }

    public static boolean c(pa paVar) throws me {
        d(paVar);
        if (!b(paVar)) {
            return true;
        }
        if (paVar.getURL().equals(paVar.getIPV6URL()) || paVar.getDegradeAbility() == pa.a.SINGLE) {
            return false;
        }
        return mg.h;
    }

    @Deprecated
    private static pb d(pa paVar, boolean z) throws me {
        byte[] bArr;
        d(paVar);
        paVar.setHttpProtocol(z ? pa.c.HTTPS : pa.c.HTTP);
        pb pbVar = null;
        long j = 0;
        boolean z2 = false;
        if (b(paVar)) {
            boolean c2 = c(paVar);
            try {
                j = SystemClock.elapsedRealtime();
                pbVar = a(paVar, a(paVar, c2), c(paVar, c2));
            } catch (me e2) {
                if (e2.f() == 21 && paVar.getDegradeAbility() == pa.a.INTERRUPT_IO) {
                    throw e2;
                }
                if (!c2) {
                    throw e2;
                }
                z2 = true;
            }
        }
        return (pbVar == null || (bArr = pbVar.f3083a) == null || bArr.length <= 0) ? a(paVar, b(paVar, z2), a(paVar, j)) : pbVar;
    }

    public static pb a(pa paVar) throws me {
        return d(paVar, paVar.isHttps());
    }

    public static boolean b(pa paVar) throws me {
        d(paVar);
        try {
            String ipv6url = paVar.getIPV6URL();
            if (TextUtils.isEmpty(ipv6url)) {
                return false;
            }
            String host = new URL(ipv6url).getHost();
            if (!TextUtils.isEmpty(paVar.getIPDNSName())) {
                host = paVar.getIPDNSName();
            }
            return mg.g(host);
        } catch (Throwable unused) {
            return true;
        }
    }

    private static pb a(pa paVar, pa.b bVar, int i) throws me {
        try {
            d(paVar);
            paVar.setDegradeType(bVar);
            paVar.setReal_max_timeout(i);
            return new ox().c(paVar);
        } catch (me e2) {
            throw e2;
        } catch (Throwable th) {
            th.printStackTrace();
            throw new me(AMapException.ERROR_UNKNOWN);
        }
    }

    public static int c(pa paVar, boolean z) {
        try {
            d(paVar);
            int conntectionTimeout = paVar.getConntectionTimeout();
            int i = mg.e;
            if (paVar.getDegradeAbility() != pa.a.FIX) {
                if (paVar.getDegradeAbility() != pa.a.SINGLE && conntectionTimeout >= i && z) {
                    return i;
                }
            }
            return conntectionTimeout;
        } catch (Throwable unused) {
            return 5000;
        }
    }

    public static void d(pa paVar) throws me {
        if (paVar != null) {
            if (paVar.getURL() == null || "".equals(paVar.getURL())) {
                throw new me("request url is empty");
            }
            return;
        }
        throw new me("requeust is null");
    }

    public static pa.b a(pa paVar, boolean z) {
        if (paVar.getDegradeAbility() == pa.a.FIX) {
            return pa.b.FIX_NONDEGRADE;
        }
        if (paVar.getDegradeAbility() == pa.a.SINGLE) {
            return pa.b.NEVER_GRADE;
        }
        return z ? pa.b.FIRST_NONDEGRADE : pa.b.NEVER_GRADE;
    }

    public static int a(pa paVar, long j) {
        try {
            d(paVar);
            long j2 = 0;
            if (j != 0) {
                j2 = SystemClock.elapsedRealtime() - j;
            }
            int conntectionTimeout = paVar.getConntectionTimeout();
            if (paVar.getDegradeAbility() != pa.a.FIX && paVar.getDegradeAbility() != pa.a.SINGLE) {
                long j3 = conntectionTimeout;
                if (j2 < j3) {
                    long j4 = j3 - j2;
                    if (j4 >= 1000) {
                        return (int) j4;
                    }
                }
                return Math.min(1000, paVar.getConntectionTimeout());
            }
            return conntectionTimeout;
        } catch (Throwable unused) {
            return 5000;
        }
    }
}
