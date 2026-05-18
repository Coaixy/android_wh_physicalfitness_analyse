package cn.fly.tools.b;

import android.content.Context;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C1257r;
import cn.fly.commons.ac;
import cn.fly.commons.ae;
import cn.fly.commons.x;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.ResHelper;
import java.io.File;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private static d f1383a = null;
    private static volatile boolean d = false;
    private Context b;
    private HashMap<String, Object> c;
    private volatile File g;
    private long k;
    private long l;
    private long m;
    private final byte[] e = new byte[0];
    private AtomicBoolean f = new AtomicBoolean(false);
    private ConcurrentLinkedQueue<CountDownLatch> h = new ConcurrentLinkedQueue<>();
    private volatile String i = null;
    private volatile int j = -1;

    private d(Context context) {
        this.b = context;
    }

    private String e() {
        try {
            String str = (String) cn.fly.commons.c.b(x.b("002.eheh"), null);
            return str == null ? (String) cn.fly.commons.c.b(x.b("009.eheecidkefchZhbg"), null) : str;
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return null;
        }
    }

    public static boolean c() {
        return d;
    }

    public CountDownLatch d() {
        ConcurrentLinkedQueue<CountDownLatch> concurrentLinkedQueue = this.h;
        if (concurrentLinkedQueue == null || concurrentLinkedQueue.isEmpty()) {
            return null;
        }
        return this.h.peek();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String c(String str) {
        String[] split;
        if (TextUtils.isEmpty(str) || (split = str.split("#")) == null || split.length != 2) {
            return null;
        }
        return split[1];
    }

    public int b() {
        return this.j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String b(String str) {
        String[] split;
        if (TextUtils.isEmpty(str) || (split = str.split("#")) == null || split.length != 2) {
            return null;
        }
        return split[0];
    }

    private void d(String str) {
        File dataCacheFile = ResHelper.getDataCacheFile(this.b, str);
        if (!dataCacheFile.exists() || dataCacheFile.length() <= 0) {
            return;
        }
        dataCacheFile.delete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e(String str) {
        return (TextUtils.isEmpty(b(str)) || TextUtils.isEmpty(c(str))) ? false : true;
    }

    public static d a(Context context) {
        if (f1383a == null) {
            synchronized (d.class) {
                try {
                    if (f1383a == null) {
                        f1383a = new d(context);
                    }
                } finally {
                }
            }
        }
        return f1383a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File b(File file, String str) {
        if (!file.exists()) {
            file.mkdirs();
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        d(str);
        return new File(file, str);
    }

    public final CountDownLatch a() {
        return a(e());
    }

    public void a(int i) {
        this.j = i;
    }

    public final CountDownLatch a(final String str) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        FlyLog.getInstance().d("dhs ofr: " + countDownLatch, new Object[0]);
        this.h.offer(countDownLatch);
        ac.d.execute(new Runnable() { // from class: cn.fly.tools.b.d.1
            /* JADX WARN: Removed duplicated region for block: B:47:0x02c4 A[Catch: all -> 0x0134, TryCatch #1 {all -> 0x0134, blocks: (B:7:0x001c, B:9:0x005b, B:18:0x0138, B:20:0x014b, B:38:0x028c, B:40:0x0295, B:42:0x029b, B:45:0x02a4, B:47:0x02c4, B:49:0x02ea, B:50:0x0344, B:52:0x0372, B:54:0x037e, B:56:0x038b, B:58:0x0391, B:64:0x03d5, B:75:0x02fd, B:79:0x0331), top: B:6:0x001c, outer: #5 }] */
            /* JADX WARN: Removed duplicated region for block: B:62:0x03d2 A[Catch: all -> 0x03d5, TRY_LEAVE, TryCatch #2 {all -> 0x03d5, blocks: (B:60:0x03cc, B:62:0x03d2), top: B:59:0x03cc }] */
            /* JADX WARN: Removed duplicated region for block: B:79:0x0331 A[Catch: all -> 0x0134, TryCatch #1 {all -> 0x0134, blocks: (B:7:0x001c, B:9:0x005b, B:18:0x0138, B:20:0x014b, B:38:0x028c, B:40:0x0295, B:42:0x029b, B:45:0x02a4, B:47:0x02c4, B:49:0x02ea, B:50:0x0344, B:52:0x0372, B:54:0x037e, B:56:0x038b, B:58:0x0391, B:64:0x03d5, B:75:0x02fd, B:79:0x0331), top: B:6:0x001c, outer: #5 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void run() {
                /*
                    Method dump skipped, instructions count: 1671
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: cn.fly.tools.b.d.AnonymousClass1.run():void");
            }
        });
        return countDownLatch;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(File file) {
        if (this.g != null && this.g.exists()) {
            if (this.g.delete()) {
                FlyLog.getInstance().d("dhs dof succ", new Object[0]);
            } else {
                FlyLog.getInstance().d("dhs dof fail", new Object[0]);
            }
        }
        this.g = file;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HashMap<String, Object> a(File file, String str) {
        HashMap hashMap = new HashMap();
        String d2 = ae.b().d();
        if (TextUtils.isEmpty(d2)) {
            d2 = HashonHelper.fromHashMap(hashMap);
        }
        HashMap<String, Object> hashMap2 = new HashMap<>();
        if (this.c == null) {
            HashMap<String, Object> hashMap3 = new HashMap<>();
            this.c = hashMap3;
            hashMap3.put("cacheMap", new ConcurrentHashMap());
            this.c.put("invokeTimesMap", new ConcurrentHashMap());
            this.c.put("expireTimeMap", new ConcurrentHashMap());
        }
        long currentTimeMillis = System.currentTimeMillis();
        try {
            cn.fly.commons.cc.a.a(FlySDK.getContext(), file.getAbsolutePath(), d2, hashMap2, this.c);
            this.k = System.currentTimeMillis() - currentTimeMillis;
            FlyLog.getInstance().d(TextUtils.isEmpty(null) ? String.format("dhs l %d", Long.valueOf(this.k)) : null, new Object[0]);
        } catch (Throwable th) {
            try {
                r6 = "dhs l e: " + th.getMessage();
                hashMap2.clear();
                cn.fly.commons.h.a().a(5, b(), th, "" + str);
                FlyLog.getInstance().d(th);
            } catch (Throwable unused) {
            }
            this.k = System.currentTimeMillis() - currentTimeMillis;
            if (TextUtils.isEmpty(r6)) {
                r6 = String.format("dhs l %d", Long.valueOf(this.k));
            }
            FlyLog.getInstance().d(r6, new Object[0]);
        }
        return hashMap2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str, File file, String str2) {
        FileOutputStream fileOutputStream;
        if (!TextUtils.isEmpty(str) && file != null) {
            long currentTimeMillis = System.currentTimeMillis();
            String str3 = null;
            try {
                if (file.exists()) {
                    file.delete();
                }
                fileOutputStream = new FileOutputStream(file);
                try {
                    FlyLog.getInstance().d("dhs d...", new Object[0]);
                    new NetworkHelper().download(str, fileOutputStream, null);
                    String MD5 = Data.MD5(file);
                    if (!TextUtils.equals(str2, MD5)) {
                        cn.fly.commons.h.a().a(-1, 20, "", str2);
                        if (file.exists()) {
                            file.delete();
                        }
                        C1257r.a(fileOutputStream);
                        if (TextUtils.isEmpty(null)) {
                            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                            this.l = currentTimeMillis2;
                            str3 = String.format("dhs d %d", Long.valueOf(currentTimeMillis2));
                        }
                        FlyLog.getInstance().d(str3, new Object[0]);
                        return "";
                    }
                    C1257r.a(fileOutputStream);
                    if (TextUtils.isEmpty(null)) {
                        long currentTimeMillis3 = System.currentTimeMillis() - currentTimeMillis;
                        this.l = currentTimeMillis3;
                        str3 = String.format("dhs d %d", Long.valueOf(currentTimeMillis3));
                    }
                    FlyLog.getInstance().d(str3, new Object[0]);
                    return MD5;
                } catch (Throwable th) {
                    th = th;
                    try {
                        if (file.exists()) {
                            file.delete();
                        }
                        str3 = "dhs d e: " + th.getMessage();
                        FlyLog.getInstance().d(th);
                        cn.fly.commons.h.a().a(2, b(), th, "" + str2);
                        C1257r.a(fileOutputStream);
                        if (TextUtils.isEmpty(str3)) {
                            long currentTimeMillis4 = System.currentTimeMillis() - currentTimeMillis;
                            this.l = currentTimeMillis4;
                            str3 = String.format("dhs d %d", Long.valueOf(currentTimeMillis4));
                        }
                        FlyLog.getInstance().d(str3, new Object[0]);
                        return "";
                    } catch (Throwable th2) {
                        C1257r.a(fileOutputStream);
                        if (TextUtils.isEmpty(str3)) {
                            long currentTimeMillis5 = System.currentTimeMillis() - currentTimeMillis;
                            this.l = currentTimeMillis5;
                            str3 = String.format("dhs d %d", Long.valueOf(currentTimeMillis5));
                        }
                        FlyLog.getInstance().d(str3, new Object[0]);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        }
        return "";
    }
}
