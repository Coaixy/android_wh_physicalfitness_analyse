package com.kwad.sdk.core.network.idc;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.kwad.sdk.core.d.c;
import com.kwad.sdk.core.network.d;
import com.kwad.sdk.export.proxy.AdHttpProxy;
import com.kwad.sdk.g;
import com.kwad.sdk.h;
import com.kwad.sdk.utils.aq;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.i;
import com.tianmu.http.constant.HttpConstant;
import java.net.URLDecoder;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    private static final int aTx;
    private final Map<String, String> aTs;
    private final com.kwad.sdk.core.network.idc.a.b aTt;
    private final Random aTu;
    private final Map<String, AtomicBoolean> aTv;
    private final Map<String, com.kwad.sdk.core.network.idc.a.a> aTw;
    private volatile int aTy;
    private volatile boolean aTz;
    private Context mContext;

    /* renamed from: com.kwad.sdk.core.network.idc.a$a, reason: collision with other inner class name */
    public static final class C0793a {
        private static final a aTC = new a(0);
    }

    static {
        aTx = com.kwad.framework.a.a.oF.booleanValue() ? 0 : 60000;
    }

    public /* synthetic */ a(byte b) {
        this();
    }

    public static a Mh() {
        return C0793a.aTC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public void Mi() {
        com.kwad.sdk.core.network.idc.a.b bU = b.bU(this.mContext);
        if (bU.isEmpty()) {
            bU = b.bT(this.mContext);
        }
        this.aTt.a(bU);
    }

    @WorkerThread
    private void X(@NonNull String str, String str2) {
        String host;
        StringBuilder sb;
        List<String> eP = this.aTt.eP(str2);
        if (eP.isEmpty() || (host = Uri.parse(str).getHost()) == null || host.isEmpty()) {
            return;
        }
        c.d("IdcManager", ">>> switchHost start, try get lock, type = " + str2 + ", old host = " + host);
        AtomicBoolean atomicBoolean = this.aTv.get(str2);
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                String eN = eN(str2);
                if (TextUtils.isEmpty(eN) || host.equals(eN)) {
                    int size = eP.size();
                    int indexOf = eP.indexOf(host);
                    boolean z = indexOf >= 0;
                    if (z) {
                        size--;
                    }
                    if (size <= 0) {
                        atomicBoolean.set(false);
                        sb = new StringBuilder("<<< switchHost end, type = ");
                    } else {
                        int nextInt = this.aTu.nextInt(size) + 1;
                        if (z) {
                            nextInt += indexOf;
                        }
                        int size2 = nextInt % eP.size();
                        String str3 = eP.get(size2);
                        c.d("IdcManager", "switchHost success, type = " + str2 + ", old host = " + host + ",new host = " + str3 + ",hostList = " + eP + ", key = " + size2);
                        Z(str2, str3);
                        if (q(str2, size2)) {
                            eK(str2);
                        }
                        atomicBoolean.set(false);
                        sb = new StringBuilder("<<< switchHost end, type = ");
                    }
                } else {
                    atomicBoolean.set(false);
                    sb = new StringBuilder("<<< switchHost end, type = ");
                }
                sb.append(str2);
                sb.append(", old host = ");
                sb.append(host);
                c.d("IdcManager", sb.toString());
            } catch (Throwable th) {
                atomicBoolean.set(false);
                c.d("IdcManager", "<<< switchHost end, type = " + str2 + ", old host = " + host);
                throw th;
            }
        }
    }

    private void Z(String str, String str2) {
        c.d("IdcManager", "updateCurrentIdc: hostType = " + str + ",new host = " + str2);
        this.aTs.put(str, str2);
        i.execute(new bi() { // from class: com.kwad.sdk.core.network.idc.a.3
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                b.a(a.this.mContext, (Map<String, String>) a.this.aTs);
            }
        });
    }

    private void eK(String str) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        c.d("IdcManager", "save switched host, type = " + str);
        this.aTw.put(str, new com.kwad.sdk.core.network.idc.a.a(elapsedRealtime, false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public boolean eM(String str) {
        boolean hS;
        String eN = eN(str);
        List<String> eP = this.aTt.eP(str);
        if (eP.isEmpty()) {
            return false;
        }
        String str2 = eP.get(0);
        if (TextUtils.equals(str2, eN)) {
            return true;
        }
        if ("api".equals(str)) {
            hS = c(com.kwad.framework.a.a.oF.booleanValue() ? "beta2-ad-open-api.test.gifshow.com" : str2, this.mContext);
        } else {
            hS = aq.hS(str2);
        }
        c.d("IdcManager", "perform ping action for " + str + ",mainHost = " + str2 + ",isSuccess = " + hS);
        if (hS) {
            Z(str, str2);
        }
        return hS;
    }

    private String eN(String str) {
        return this.aTs.get(str);
    }

    private boolean q(String str, int i) {
        return "api".equals(str) && i > 0 && !this.aTw.containsKey(str) && this.aTy > 0;
    }

    public final boolean Mj() {
        return !this.aTw.isEmpty();
    }

    @Nullable
    public final String Y(String str, String str2) {
        String str3 = this.aTs.get(str);
        return TextUtils.isEmpty(str3) ? str2 : str3;
    }

    public final String aa(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String eN = eN(str2);
        if (eN == null || eN.isEmpty()) {
            return str;
        }
        Uri parse = Uri.parse(str);
        if (TextUtils.isEmpty(parse.getPath()) || eN.equals(parse.getHost())) {
            return str;
        }
        Uri.Builder builder = new Uri.Builder();
        builder.authority(eN);
        if (TextUtils.isEmpty(parse.getScheme())) {
            builder.scheme("https");
        } else {
            builder.scheme(parse.getScheme());
        }
        builder.path(parse.getPath());
        if (!TextUtils.isEmpty(parse.getQuery())) {
            builder.query(parse.getQuery());
        }
        return URLDecoder.decode(builder.build().toString());
    }

    public final void eL(String str) {
        int i = this.aTy;
        if (this.aTz || i <= 0) {
            c.d("IdcManager", "performHostRollback is invalid, by in prepare = " + this.aTz + ",rollbackInterval = " + i);
            return;
        }
        com.kwad.sdk.core.network.idc.a.a aVar = this.aTw.get(str);
        if (aVar != null) {
            long elapsedRealtime = SystemClock.elapsedRealtime() - aVar.Mm();
            boolean z = elapsedRealtime > ((long) Math.max(i, aTx));
            c.d("IdcManager", "handleHostRollback: isAvailable = " + z + ",interval = " + elapsedRealtime + ",rollbackInterval = " + i + ",hostType = hostType");
            if (z) {
                AtomicBoolean atomicBoolean = this.aTv.get(str);
                try {
                    if (atomicBoolean.compareAndSet(false, true)) {
                        try {
                            boolean Ml = aVar.Ml();
                            c.d("IdcManager", "handleHostRollback: isInRollback = " + Ml);
                            if (!Ml) {
                                aVar.bF(true);
                                if (eM(str)) {
                                    this.aTw.remove(str);
                                    c.d("IdcManager", "handleHostRollback success,remove switched host, type = " + str);
                                } else {
                                    c.d("IdcManager", "rollbackToMainHost failed, reset attempt time.");
                                    eK(str);
                                }
                            }
                            atomicBoolean.set(false);
                            c.d("IdcManager", "handleHostRollback end, release lock.host = " + str);
                        } catch (Exception e) {
                            c.e("IdcManager", "handleHostRollback failed by " + e.getMessage());
                            atomicBoolean.set(false);
                            c.d("IdcManager", "handleHostRollback end, release lock.host = " + str);
                        }
                    }
                } catch (Throwable th) {
                    atomicBoolean.set(false);
                    c.d("IdcManager", "handleHostRollback end, release lock.host = " + str);
                    throw th;
                }
            }
        }
    }

    public final String eO(String str) {
        return aa(str, "cdn");
    }

    public final void h(String str, Throwable th) {
        a(str, "cdn", new DomainException(th));
    }

    public final void init(final Context context) {
        this.mContext = context.getApplicationContext();
        this.aTz = true;
        i.execute(new bi() { // from class: com.kwad.sdk.core.network.idc.a.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                a.this.aTs.putAll(b.bV(context));
                a.this.Mi();
                if (!a.this.aTt.isEmpty()) {
                    Iterator<String> it = a.this.aTt.Mo().iterator();
                    while (it.hasNext()) {
                        a.this.eM(it.next());
                    }
                }
                c.d("IdcManager", "idc prepare done.");
                a.a(a.this, false);
            }
        });
    }

    private a() {
        this.aTs = new ConcurrentHashMap(8);
        this.aTt = new com.kwad.sdk.core.network.idc.a.b();
        this.aTu = new Random(System.currentTimeMillis());
        HashMap hashMap = new HashMap();
        this.aTv = hashMap;
        this.aTw = new ConcurrentHashMap(4);
        this.aTy = 0;
        this.aTz = false;
        hashMap.put("api", new AtomicBoolean(false));
        hashMap.put("ulog", new AtomicBoolean(false));
        hashMap.put("zt", new AtomicBoolean(false));
        hashMap.put("cdn", new AtomicBoolean(false));
    }

    @WorkerThread
    private static boolean c(final String str, Context context) {
        boolean isNetworkConnected = aq.isNetworkConnected(context);
        c.d("IdcManager", "connect host = " + str + ",isNetworkConnected = " + isNetworkConnected);
        if (isNetworkConnected && str != null) {
            AdHttpProxy EF = g.EF();
            d dVar = new d() { // from class: com.kwad.sdk.core.network.idc.a.4
                @Override // com.kwad.sdk.core.network.d, com.kwad.sdk.core.network.b
                public final void buildBaseBody() {
                }

                @Override // com.kwad.sdk.core.network.d, com.kwad.sdk.core.network.b
                public final void buildBaseHeader() {
                }

                @Override // com.kwad.sdk.core.network.b, com.kwad.sdk.core.network.f
                public final String getUrl() {
                    return h.cL(HttpConstant.HTTPS + str);
                }
            };
            com.kwad.sdk.core.network.c doGet = EF.doGet(dVar.getUrl(), Collections.emptyMap());
            c.d("IdcManager", "perform connect host:" + dVar.getUrl());
            if (doGet != null) {
                c.d("IdcManager", "connect host response, rawCode = " + doGet.aSi + ",body = " + doGet.aSk);
                if (doGet.aSi == 200) {
                    return true;
                }
            }
        }
        return false;
    }

    public static /* synthetic */ boolean a(a aVar, boolean z) {
        aVar.aTz = false;
        return false;
    }

    public final void a(com.kwad.sdk.core.network.idc.a.b bVar, int i) {
        this.aTy = i * 1000;
        c.d("IdcManager", "updateIdcData,rollback interval = " + i);
        if (i == 0) {
            this.aTw.clear();
        }
        this.aTt.a(bVar);
        i.execute(new bi() { // from class: com.kwad.sdk.core.network.idc.a.2
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                b.a(a.this.mContext, a.this.aTt);
            }
        });
    }

    public final void a(String str, int i, Throwable th) {
        a(str, "ulog", new DomainException(i, th));
    }

    public final void a(String str, String str2, DomainException domainException) {
        if (str != null && a(domainException)) {
            X(str, str2);
        }
    }

    private static boolean a(DomainException domainException) {
        if (domainException.getHttpCode() >= 500) {
            return true;
        }
        return domainException.isConnectException();
    }
}
