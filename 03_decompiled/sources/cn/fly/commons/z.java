package cn.fly.commons;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.FileLocker;
import cn.fly.tools.utils.ResHelper;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class z {

    /* renamed from: a, reason: collision with root package name */
    private static volatile z f1301a;
    private a b = new a();

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final File f1302a;
        private volatile byte[] b;
        private final ReentrantReadWriteLock c;
        private Map<String, Object> d;
        private volatile boolean e;

        private Map<String, Object> c() {
            final Map<String, Object>[] mapArr = {null};
            v.a(v.a(v.m), new u() { // from class: cn.fly.commons.z.a.2
                @Override // cn.fly.commons.u
                public boolean a(FileLocker fileLocker) {
                    try {
                        mapArr[0] = (Map) C1257r.a(a.this.f1302a, a.this.b());
                    } catch (Throwable th) {
                        FlyLog.getInstance().d(th);
                    }
                    return false;
                }
            });
            return mapArr[0];
        }

        private a() {
            Map<String, Object> c;
            this.c = new ReentrantReadWriteLock();
            this.d = new HashMap();
            this.e = false;
            File dataCacheFile = ResHelper.getDataCacheFile(FlySDK.getContext(), cn.fly.commons.a.l.a("005Nem[kk2edig"));
            this.f1302a = dataCacheFile;
            if (!dataCacheFile.exists() || dataCacheFile.length() <= 0 || (c = c()) == null || c.isEmpty()) {
                return;
            }
            this.d.putAll(c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public byte[] b() {
            if (this.b == null) {
                try {
                    this.b = cn.fly.commons.a.l.a("016RekZef2edelJe@edgg]eHedfkigifkgimij").getBytes("UTF-8");
                } catch (Throwable unused) {
                }
            }
            return this.b;
        }

        public a a(String str, Object obj) {
            this.c.writeLock().lock();
            try {
                this.d.put(str, obj);
                this.e = true;
                return this;
            } finally {
                this.c.writeLock().unlock();
            }
        }

        public <T> T b(String str, T t) {
            this.c.readLock().lock();
            try {
                return (T) ResHelper.forceCast(this.d.get(str), t);
            } finally {
                this.c.readLock().unlock();
            }
        }

        public boolean a() {
            this.c.writeLock().lock();
            try {
                if (this.e) {
                    a(this.d);
                }
                this.c.writeLock().unlock();
                return true;
            } catch (Throwable unused) {
                this.c.writeLock().unlock();
                return false;
            }
        }

        private void a(final Map<String, Object> map) throws IOException {
            v.a(v.a(v.m), new u() { // from class: cn.fly.commons.z.a.1
                @Override // cn.fly.commons.u
                public boolean a(FileLocker fileLocker) {
                    C1257r.a(a.this.f1302a, a.this.b(), map);
                    a.this.e = false;
                    return false;
                }
            });
        }
    }

    private z() {
    }

    public static z a() {
        if (f1301a == null) {
            synchronized (z.class) {
                try {
                    if (f1301a == null) {
                        f1301a = new z();
                    }
                } finally {
                }
            }
        }
        return f1301a;
    }

    public int b() {
        a aVar = this.b;
        String str = ae.e;
        int intValue = ((Integer) aVar.b(str, -1)).intValue();
        if (intValue == -1 && (intValue = ae.b().b(str, -1)) != -1) {
            a(intValue);
        }
        return intValue;
    }

    public int c(int i) {
        int intValue = ((Integer) this.b.b("key_wt_tms", Integer.valueOf(i))).intValue();
        if (intValue != i) {
            return intValue;
        }
        int c = ae.b().c(i);
        if (c != i) {
            this.b.a("key_wt_tms", Integer.valueOf(c)).a();
        }
        return c;
    }

    public z d(int i) {
        this.b.a("key_wt_dys", Integer.valueOf(Math.min(10000, i)));
        return this;
    }

    public z e(int i) {
        this.b.a("key_lch_tms", Integer.valueOf(Math.min(10000, i)));
        return this;
    }

    public long f() {
        long currentTimeMillis = System.currentTimeMillis() - ((Long) b("key_cvi", Long.valueOf(System.currentTimeMillis()))).longValue();
        if (currentTimeMillis > 1000) {
            return currentTimeMillis / 1000;
        }
        return 0L;
    }

    public boolean g() {
        if (((Boolean) this.b.b("keyR_drt_lch", Boolean.FALSE)).booleanValue()) {
            return true;
        }
        boolean k = ae.b().k();
        if (k) {
            this.b.a("keyR_drt_lch", Boolean.TRUE).a();
        }
        return k;
    }

    public boolean h() {
        return this.b.a();
    }

    public long d() {
        if (!DH.SyncMtd.isAut()) {
            return System.currentTimeMillis();
        }
        long longValue = ((Long) this.b.b("key_fst_lnch_tm", 0L)).longValue();
        if (longValue > 0) {
            return longValue;
        }
        long s = ae.b().s();
        if (s > 0) {
            a(s).h();
        } else {
            s = ae.b().i();
            if (s > 0) {
                a(s).h();
            }
        }
        if (s == 0) {
            a(System.currentTimeMillis()).h();
        }
        return s;
    }

    public int e() {
        int intValue = ((Integer) this.b.b("key_lch_tms", Integer.MIN_VALUE)).intValue();
        if (intValue != Integer.MIN_VALUE) {
            return intValue;
        }
        int j = ae.b().j();
        e(j);
        return j;
    }

    public int b(int i) {
        int intValue = ((Integer) this.b.b("key_wt_dys", Integer.valueOf(i))).intValue();
        if (intValue != i) {
            return intValue;
        }
        int b = ae.b().b(i);
        if (b != i) {
            this.b.a("key_wt_dys", Integer.valueOf(b)).a();
        }
        return b;
    }

    public void c() {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            if (!TextUtils.equals((String) this.b.b("key_acv", FlySDK.SDK_VERSION_NAME), DH.SyncMtd.getAppVersionName())) {
                a("key_acv", DH.SyncMtd.getAppVersionName()).a("key_cvi", Long.valueOf(System.currentTimeMillis())).h();
            } else if (currentTimeMillis == ((Long) this.b.b("key_cvi", Long.valueOf(currentTimeMillis))).longValue()) {
                a("key_cvi", Long.valueOf(System.currentTimeMillis())).h();
            }
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
    }

    public void a(int i) {
        this.b.a(ae.e, Integer.valueOf(i)).a();
    }

    public <T> T b(String str, T t) {
        return (T) this.b.b(str, t);
    }

    public z a(long j) {
        if (DH.SyncMtd.isAut()) {
            this.b.a("key_fst_lnch_tm", Long.valueOf(j));
        }
        return this;
    }

    public z a(boolean z) {
        this.b.a("keyR_drt_lch", Boolean.valueOf(z));
        return this;
    }

    public z a(String str, Object obj) {
        this.b.a(str, obj);
        return this;
    }
}
