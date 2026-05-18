package cn.fly.commons;

import android.content.pm.ApplicationInfo;
import android.media.MediaDrm;
import android.os.Build;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.a;
import cn.fly.commons.c;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.Data;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class ab {
    private static volatile ab e;
    private HashMap<String, Integer> f;

    /* renamed from: a, reason: collision with root package name */
    private volatile String f1171a = null;
    private volatile String b = null;
    private volatile String c = null;
    private volatile String d = null;
    private final byte[] g = new byte[0];
    private final byte[] h = new byte[0];
    private AtomicBoolean i = new AtomicBoolean(false);

    private ab() {
    }

    private String j() {
        if (!TextUtils.isEmpty(g())) {
            return "12" + c(g());
        }
        if (!TextUtils.isEmpty(f())) {
            return "22" + c(f());
        }
        if (TextUtils.isEmpty(k())) {
            return "42" + c(UUID.randomUUID().toString());
        }
        return "32" + c(this.d);
    }

    private String k() {
        DH.requester(FlySDK.getContext()).getOD().request(new DH.DHResponder() { // from class: cn.fly.commons.ab.2
            @Override // cn.fly.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                String od = dHResponse.getOD();
                List<String> asList = Arrays.asList("00000000-0000-0000-0000-000000000000", "00000000000000000000000000000000");
                a.c d = f.d();
                if (d != null && d.d() != null) {
                    asList = d.d();
                }
                if (TextUtils.isEmpty(od) || asList.contains(od)) {
                    return;
                }
                ab.this.d = od;
            }
        });
        return this.d;
    }

    private String l() throws Throwable {
        if (DH.SyncMtd.getOSVersionIntForFly() < 18) {
            return null;
        }
        String brandForFly = DH.SyncMtd.getBrandForFly();
        String manufacturerForFly = DH.SyncMtd.getManufacturerForFly();
        if ("SMARTISAN".equalsIgnoreCase(brandForFly) || "SMARTISAN".equalsIgnoreCase(manufacturerForFly)) {
            return null;
        }
        final String[] strArr = {null};
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        ac.f1180a.execute(new cn.fly.tools.utils.i() { // from class: cn.fly.commons.ab.5
            @Override // cn.fly.tools.utils.i
            public void a() {
                long currentTimeMillis = System.currentTimeMillis();
                String a2 = o.a("061g;eijfddhhfhhhWf<efikhj'fc!dldd<g_hhfiOcf1efdchldldiejdiffikhhjfikhddl<iVejei5cUeihiffTc,ffdldkfiejhidchehfhe:cNhhhfhfikik_c9hffh");
                UUID uuid = new UUID(-1301668207276963122L, -6645017420763422227L);
                MediaDrm mediaDrm = null;
                try {
                    try {
                        MediaDrm mediaDrm2 = new MediaDrm(uuid);
                        try {
                            cn.fly.tools.a.f.a(FlySDK.getContext()).a(mediaDrm2.getClass(), mediaDrm2, o.a("012edi$diddZf]dhfi7fi>dgTj"), new Class[]{Object.class, byte[].class, String.class}, new Object[]{new WeakReference(mediaDrm2), ab.this.a(uuid), a2}, (Class<?>) null, (Class<?>) null);
                            byte[] propertyByteArray = mediaDrm2.getPropertyByteArray(o.a("0146dcDfKdddiDcfCek*e^didedgEfJeedc"));
                            strArr[0] = Data.byteToHex(propertyByteArray, 0, propertyByteArray.length);
                            FlyLog.getInstance().d("rddd wv c " + (System.currentTimeMillis() - currentTimeMillis), new Object[0]);
                            countDownLatch.countDown();
                            if (DH.SyncMtd.getOSVersionIntForFly() >= 28) {
                                mediaDrm2.release();
                            } else {
                                mediaDrm2.release();
                            }
                        } catch (Throwable th) {
                            th = th;
                            mediaDrm = mediaDrm2;
                            try {
                                FlyLog.getInstance().d(th);
                                countDownLatch.countDown();
                                if (DH.SyncMtd.getOSVersionIntForFly() >= 28) {
                                    if (mediaDrm != null) {
                                        mediaDrm.release();
                                    }
                                } else if (mediaDrm != null) {
                                    mediaDrm.release();
                                }
                            } catch (Throwable th2) {
                                try {
                                    countDownLatch.countDown();
                                    if (DH.SyncMtd.getOSVersionIntForFly() >= 28) {
                                        if (mediaDrm != null) {
                                            mediaDrm.release();
                                        }
                                    } else if (mediaDrm != null) {
                                        mediaDrm.release();
                                    }
                                } catch (Throwable th3) {
                                    FlyLog.getInstance().d(th3);
                                }
                                throw th2;
                            }
                        }
                    } catch (Throwable th4) {
                        FlyLog.getInstance().d(th4);
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            }
        });
        countDownLatch.await(1L, TimeUnit.SECONDS);
        return strArr[0];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String m() {
        long j;
        final String[] strArr = new String[1];
        if (c.a(o.a("003dgg"))) {
            try {
                String b = ae.b().b("key_pddt", (String) null);
                strArr[0] = b;
                if (!TextUtils.isEmpty(b)) {
                    long b2 = ae.b().b("key_lgpdt", 0L);
                    try {
                        j = Long.parseLong(String.valueOf(c.a(o.a("0069fiecfiej0dj"), 604800))) * 1000;
                    } catch (Throwable unused) {
                        j = 604800000;
                    }
                    if (System.currentTimeMillis() - b2 < j) {
                        FlyLog.getInstance().d("rddd che p useable", new Object[0]);
                        return strArr[0];
                    }
                }
                if ((o.a("004>dddidddk").equalsIgnoreCase(DH.SyncMtd.getManufacturerForFly()) && DH.SyncMtd.getOSVersionIntForFly() <= 25) || (o.a("006h5dgFd*fg:fKdi").equalsIgnoreCase(DH.SyncMtd.getManufacturerForFly()) && DH.SyncMtd.getOSVersionIntForFly() <= 22)) {
                    return null;
                }
                final List<String> n = n();
                if (!n.isEmpty()) {
                    final CountDownLatch countDownLatch = new CountDownLatch(1);
                    final StringBuilder sb = new StringBuilder();
                    DH.RequestBuilder requester = DH.requester(FlySDK.getContext());
                    Iterator<String> it = n.iterator();
                    while (it.hasNext()) {
                        requester.getAInfoForPkg(it.next(), 1);
                    }
                    requester.request(new DH.DHResponder() { // from class: cn.fly.commons.ab.6
                        @Override // cn.fly.tools.utils.DH.DHResponder
                        public void onResponse(DH.DHResponse dHResponse) {
                            int i = 0;
                            for (int i2 = 0; i2 < n.size(); i2++) {
                                try {
                                    ApplicationInfo aInfoForPkg = dHResponse.getAInfoForPkg(i2);
                                    if (aInfoForPkg != null) {
                                        sb.append((String) n.get(i2));
                                        sb.append(cn.fly.tools.c.a(aInfoForPkg, (String) n.get(i2)));
                                        i++;
                                    }
                                } catch (Throwable th) {
                                    countDownLatch.countDown();
                                    throw th;
                                }
                            }
                            if (i > 0) {
                                StringBuilder sb2 = sb;
                                String str = Build.BRAND;
                                Locale locale = Locale.ROOT;
                                sb2.append(str.toUpperCase(locale));
                                sb2.append(Build.MODEL.toUpperCase(locale));
                                sb2.append(Build.MANUFACTURER.toUpperCase(locale));
                                sb.append(i);
                                strArr[0] = Data.MD5(sb.toString());
                                ae.b().a("key_pddt", strArr[0]);
                                ae.b().a("key_lgpdt", System.currentTimeMillis());
                            }
                            countDownLatch.countDown();
                        }
                    });
                    try {
                        countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                    } catch (Throwable unused2) {
                    }
                }
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
        }
        return strArr[0];
    }

    private List<String> n() {
        final ArrayList arrayList = new ArrayList();
        DH.requester(FlySDK.getContext()).getSA().request(new DH.DHResponder() { // from class: cn.fly.commons.ab.7
            @Override // cn.fly.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                if (dHResponse.getSA() == null || dHResponse.getSA().isEmpty()) {
                    return;
                }
                Iterator<HashMap<String, String>> it = dHResponse.getSA().iterator();
                while (it.hasNext()) {
                    String str = it.next().get(o.a("003j8ehej"));
                    if (str != null && !str.contains("com.google.android") && !str.contains("com.miui.packageinstaller")) {
                        arrayList.add(str);
                    }
                }
                Collections.sort(arrayList);
            }
        });
        return arrayList;
    }

    public String c() {
        if (TextUtils.isEmpty(this.b)) {
            String b = ae.b().b("key_rdt2", (String) null);
            if (!TextUtils.isEmpty(b)) {
                this.b = b;
            }
        }
        return this.b;
    }

    public boolean d() {
        if (!TextUtils.isEmpty(this.b)) {
            return false;
        }
        synchronized (this) {
            try {
                if (!TextUtils.isEmpty(this.b)) {
                    return false;
                }
                return TextUtils.isEmpty(ae.b().b("key_rdt2", (String) null));
            } finally {
            }
        }
    }

    public synchronized String e() {
        String c;
        c = c();
        if (TextUtils.isEmpty(c)) {
            c = j();
            this.b = c;
            if (!TextUtils.isEmpty(c)) {
                ae.b().a("key_rdt2", c);
            }
        }
        return c;
    }

    public String f() {
        if (TextUtils.isEmpty(this.c)) {
            synchronized (this.h) {
                try {
                    if (TextUtils.isEmpty(this.c)) {
                        if (c.a()) {
                            this.c = m();
                        } else if (this.i.compareAndSet(false, true)) {
                            c.a(new c.b() { // from class: cn.fly.commons.ab.1
                                @Override // cn.fly.commons.c.b
                                public void a() {
                                    ab abVar = ab.this;
                                    abVar.c = abVar.m();
                                }
                            }, new boolean[0]);
                        }
                    }
                } finally {
                }
            }
        }
        return this.c;
    }

    public String g() {
        if (TextUtils.isEmpty(this.f1171a)) {
            synchronized (this.g) {
                try {
                    if (TextUtils.isEmpty(this.f1171a)) {
                        if (c.a()) {
                            this.f1171a = l();
                            b(this.f1171a);
                        } else {
                            c.a(new c.b() { // from class: cn.fly.commons.ab.3
                                @Override // cn.fly.commons.c.b
                                public void a() {
                                    DH.requester(FlySDK.getContext()).getDM(true).request(new DH.DHResponder() { // from class: cn.fly.commons.ab.3.1
                                        @Override // cn.fly.tools.utils.DH.DHResponder
                                        public void onResponse(DH.DHResponse dHResponse) throws Throwable {
                                            dHResponse.getDM();
                                        }
                                    });
                                    c.a(this);
                                }
                            }, new boolean[0]);
                        }
                    }
                } catch (Throwable th) {
                    FlyLog.getInstance().d(th);
                } finally {
                }
            }
        }
        return this.f1171a;
    }

    public String h() {
        if (!TextUtils.isEmpty(this.f1171a)) {
            return this.f1171a;
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) ae.b().a("key_drds");
        if (linkedHashMap == null || linkedHashMap.size() <= 0) {
            return null;
        }
        return (String) linkedHashMap.keySet().iterator().next();
    }

    public HashMap<String, Integer> i() {
        return this.f;
    }

    public String b() {
        return "2";
    }

    private String b(boolean z) {
        String g;
        if (z) {
            g = h();
        } else {
            g = g();
        }
        if (!TextUtils.isEmpty(g)) {
            return "12" + c(g);
        }
        return "42" + c(UUID.randomUUID().toString());
    }

    public static ab a() {
        if (e == null) {
            synchronized (ab.class) {
                try {
                    if (e == null) {
                        e = new ab();
                    }
                } finally {
                }
            }
        }
        return e;
    }

    private String c(String str) {
        StringBuilder sb = new StringBuilder(str);
        String manufacturerForFly = DH.SyncMtd.getManufacturerForFly();
        String modelForFly = DH.SyncMtd.getModelForFly();
        if (!TextUtils.isEmpty(manufacturerForFly)) {
            sb.append(manufacturerForFly.trim().toUpperCase());
        }
        if (!TextUtils.isEmpty(modelForFly)) {
            sb.append(modelForFly.trim().toUpperCase());
        }
        return Data.MD5(sb.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            HashMap hashMap = (HashMap) ae.b().a("key_drds");
            if (hashMap == null) {
                hashMap = new HashMap();
            }
            if (hashMap.containsKey(str)) {
                int intValue = ((Integer) hashMap.get(str)).intValue();
                if (intValue < 100000) {
                    hashMap.put(str, Integer.valueOf(intValue + 1));
                }
            } else {
                hashMap.put(str, 1);
            }
            ArrayList<Map.Entry> arrayList = new ArrayList(hashMap.entrySet());
            Collections.sort(arrayList, new Comparator<Map.Entry<String, Integer>>() { // from class: cn.fly.commons.ab.4
                @Override // java.util.Comparator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public int compare(Map.Entry<String, Integer> entry, Map.Entry<String, Integer> entry2) {
                    return entry2.getValue().compareTo(entry.getValue());
                }
            });
            for (int size = arrayList.size(); size > 7; size--) {
                arrayList.remove(size - 1);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : arrayList) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
            ae.b().a("key_drds", linkedHashMap);
            this.f = new LinkedHashMap();
            int min = Math.min(3, arrayList.size());
            for (int i = 0; i < min; i++) {
                Map.Entry entry2 = (Map.Entry) arrayList.get(i);
                this.f.put(entry2.getKey(), entry2.getValue());
            }
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
    }

    public String a(boolean z) {
        String c = c();
        if (TextUtils.isEmpty(c)) {
            c = b(z);
            this.b = c;
            if (!TextUtils.isEmpty(c)) {
                ae.b().a("key_rdt2", c);
            }
        }
        return c;
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, this.b)) {
            return;
        }
        FlyLog.getInstance().d("rddd saveRD pre is " + this.b + " cur is " + str, new Object[0]);
        ae.b().a("key_rdt2", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] a(UUID uuid) {
        long mostSignificantBits = uuid.getMostSignificantBits();
        long leastSignificantBits = uuid.getLeastSignificantBits();
        byte[] bArr = new byte[16];
        for (int i = 0; i < 8; i++) {
            int i2 = (7 - i) * 8;
            bArr[i] = (byte) (mostSignificantBits >>> i2);
            bArr[i + 8] = (byte) (leastSignificantBits >>> i2);
        }
        return bArr;
    }
}
