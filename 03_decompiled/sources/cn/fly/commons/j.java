package cn.fly.commons;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.log.NLog;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.FileLocker;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.ResHelper;
import java.io.File;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class j {
    private static volatile j d;
    private volatile ArrayList<String> g;
    private ArrayList<String> h;
    private ReentrantReadWriteLock i;
    private ScheduledExecutorService m;
    private volatile boolean n;
    private static final CountDownLatch c = new CountDownLatch(1);

    /* renamed from: a, reason: collision with root package name */
    public static HashMap<String, String> f1265a = new HashMap<>();
    private static final ArrayList<String> b = new ArrayList<>(Arrays.asList("cfgc.zztfly.com"));
    private volatile CountDownLatch j = c;
    private volatile boolean k = true;
    private AtomicBoolean l = new AtomicBoolean(false);
    private String o = "1/AHtA5SU4S98A+xZeKe64Gh3JIq961UY1+qEpKPZ+k=,niSzpNQDCJiJro9C6C+GneOoUjWk70xX1KLHPpNB9Nc=,ENwvHToz6w+XCZAmjNfqU3VuOyh/Ss2zb3+H65LBFuo=,WiR8mRXE8y0bUCBXb5ANHm6FxZc88IkTfazvI4W1xEI=,o49gWtV4hzbcs49d8AZNHkmSuZgJzeVA6xzi0UvfYV4=,Dg4ufHH1m2l1ciTqHX9C64n/ck/WQuYF28F9TYx0nFU=,IPXH1AK0hdLdtpo1cpFKjhaO57Sa0ltYg1rPQw3KxhY=,gjbOGpHpQjcKECAVdj2APwUZFeHIk0W9phwI2ldEJZo=,rSGUi5gypYk5upy3k46aciTvh+HztGIDmfs99pr7tb8=,ju2QK9VWinXtv6vWLwfj1n6RSVxbfFyU4rMUuyLW1uU=,lQHPokrqL9VDRkQn8+Lipyy34Q458Ej+inousRqw/LA=,OD7M5KRKKIKwj33r+CkGWY/8uTQGFkfVbf0gtEkNJm8=,uacHev2j7Cz6UmfQBKQk2MPmNgWnoxFH693vr8ubGAc=,V+fPpvjbDqW7yWki/gLvfJY5chlN8MDo9vRkktzB2Ls=,tXVPXd36IOCjqd/wtwxqSWWT/awmw+T4qMZoeEhgT1M=";
    private String p = "ezqF9qISN8ShdhR2agxPrZukVky3cdvFDIGa38SQmb0=,A3YEcd462Jz9Q/qaKF6dX/X7zxwiGzqrzV6JMLRFR6o=,3jxEu1sdMQq3HBHxXguwhyLSvJvM4EIHgF5Zv9MUE9U=,BNlrrD3MVpkIOwPn0nIMjHomP+yzbg1eGLh0Bifzuhg=,DQ9m4i6OwE3Ox4rtEbBj/1ycI8MYMRqWS5e8Ggmn1LM=,LN0Qtw/zlINc/6ZsffuwUZXqnu9VYk0CkhzekIbpNJE=,6uGthZL9XlaMUBrffAhZQWHmrYX8cbavo+HOtFc8sk4=,oC4zi6fe8JbZBHXHwGcPXeBEfWeQ+3v4tPStXOU9v9Y=,axdtozQ1KvV6GYJ5/JnVqzqVuLmzyYScUWJoOzD5bmM=,kZ4B2pbpNP38dU4qkHo2xvCX0Km3UIU/eK7+GJva/go=,9FnPiuPbw6uEux20ekcYp9QYLBJAsd7e7DCx2tgaUKE=,I/pGSfVmP68clpkMjeumvF991FtKZXiAwM0sNwq4MGI=,/CSbPmuBBhYaOEf1tspQF6NpHYsS3VRJeq+D6vJo3M0=,f/uKR9QlIpBApIcBfm4rhc4SpdJWuSdJfN4O1tj8pKk=,i1l9ocj9Rzep1zQWi6RwCuav0M1+v4isP/sCESvtyMI=";
    private volatile HashMap<String, HashMap<String, ArrayList<String>>> e = ae.b().n();
    private volatile HashMap<String, HashMap<String, ArrayList<String>>> f = ae.b().o();

    public class a implements Runnable {
        private ArrayList<String> b;
        private long c;

        private long a(long j) {
            long currentTimeMillis = System.currentTimeMillis();
            long max = Math.max(currentTimeMillis, j + 10800000);
            Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("Asia/Shanghai"));
            calendar.setTimeInMillis(max);
            int i = calendar.get(11);
            if ((i < 0 || i >= 8) && (i < 20 || i > 23)) {
                calendar.set(11, 20);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                max = calendar.getTimeInMillis();
            }
            return Math.max(0L, max - currentTimeMillis);
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th;
            long j;
            long j2 = 300000;
            try {
                j = a(this.c);
            } catch (Throwable th2) {
                th = th2;
                j = 300000;
            }
            try {
                if (j == 0) {
                    j.this.a(this.b);
                    if (j.this.j.getCount() > 0) {
                        j.this.j.await();
                    }
                    if (!j.this.n) {
                        ae.b().a((Long) 0L);
                    }
                } else {
                    j.this.n = true;
                    j2 = j;
                }
                try {
                    if (j.this.n) {
                        j.this.m.schedule(this, j2, TimeUnit.MILLISECONDS);
                    }
                } catch (Throwable th3) {
                    FlyLog.getInstance().d(th3, "DM " + th3.getMessage(), new Object[0]);
                }
            } catch (Throwable th4) {
                th = th4;
                try {
                    FlyLog.getInstance().d(th, "DM " + th.getMessage(), new Object[0]);
                    try {
                        if (j.this.n) {
                            j.this.m.schedule(this, j, TimeUnit.MILLISECONDS);
                        }
                    } catch (Throwable th5) {
                        FlyLog.getInstance().d(th5, "DM " + th5.getMessage(), new Object[0]);
                    }
                } catch (Throwable th6) {
                    try {
                        if (j.this.n) {
                            j.this.m.schedule(this, j, TimeUnit.MILLISECONDS);
                        }
                    } catch (Throwable th7) {
                        FlyLog.getInstance().d(th7, "DM " + th7.getMessage(), new Object[0]);
                    }
                    throw th6;
                }
            }
        }

        private a(ArrayList<String> arrayList, long j) {
            this.b = arrayList;
            this.c = j;
        }
    }

    public class b {
        private b() {
        }

        private HashMap<String, String> b() {
            HashMap<String, String> hashMap = (HashMap) ae.b().c("key_bnd_hst", null);
            NLog flyLog = FlyLog.getInstance();
            StringBuilder sb = new StringBuilder();
            sb.append("DM HSB r bnd hst buf. sz: ");
            sb.append((hashMap == null || hashMap.isEmpty()) ? 0 : hashMap.size());
            flyLog.d(sb.toString(), new Object[0]);
            if (hashMap != null && hashMap.containsKey("sdkVer")) {
                String str = hashMap.get("sdkVer");
                NLog flyLog2 = FlyLog.getInstance();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("DM HSB hst_v: ");
                sb2.append(str);
                sb2.append(", sdk_v: ");
                String str2 = FlySDK.SDK_VERSION_NAME;
                sb2.append(str2);
                flyLog2.d(sb2.toString(), new Object[0]);
                if (str2.equals(str)) {
                    hashMap.remove("sdkVer");
                    return hashMap;
                }
            }
            return null;
        }

        private HashMap<String, String> c(String str, String str2) {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return null;
            }
            try {
                String AES128PaddingDecode = Data.AES128PaddingDecode(str, str2);
                if (a(AES128PaddingDecode)) {
                    return HashonHelper.fromJson(AES128PaddingDecode);
                }
                FlyLog.getInstance().d("DM HSB bnd hst NOT hit: not json", new Object[0]);
                return null;
            } catch (Throwable th) {
                FlyLog.getInstance().d("DM HSB bnd hst NOT hit: " + th.getMessage(), new Object[0]);
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:11:0x0085 A[Catch: all -> 0x0054, TryCatch #1 {all -> 0x0054, blocks: (B:3:0x0003, B:6:0x0047, B:9:0x0071, B:11:0x0085, B:12:0x008b, B:14:0x0099, B:16:0x0123, B:21:0x009f, B:23:0x00ba, B:26:0x00db, B:28:0x00f6, B:29:0x00e1, B:30:0x00c0, B:32:0x0057, B:34:0x0063), top: B:2:0x0003 }] */
        /* JADX WARN: Removed duplicated region for block: B:31:0x008a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void a() {
            /*
                Method dump skipped, instructions count: 367
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.fly.commons.j.b.a():void");
        }

        private void b(HashMap<String, String> hashMap) {
            int i;
            if (hashMap != null) {
                hashMap.remove("sdkVer");
                i = 0;
                for (Map.Entry<String, String> entry : hashMap.entrySet()) {
                    i += a(entry.getKey(), entry.getValue());
                }
            } else {
                i = 0;
            }
            FlyLog.getInstance().d("DM HSB def hst replaced: " + i, new Object[0]);
        }

        private HashMap<String, String> b(String str, String str2) {
            HashMap<String, String> hashMap = null;
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                String[] split = str2.split(",");
                FlyLog.getInstance().d("DM HSB enTxt sz: " + split.length, new Object[0]);
                int length = split.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    hashMap = c(str, split[i]);
                    if (hashMap != null) {
                        FlyLog.getInstance().d("DM HSB bnd hst hit by: " + str, new Object[0]);
                        break;
                    }
                    i++;
                }
            }
            return hashMap;
        }

        private void a(HashMap<String, String> hashMap) {
            ae.b().b("key_bnd_hst", hashMap);
        }

        private int a(String str, String str2) {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return 0;
            }
            try {
                if ("gcfg".equals(str)) {
                    j.b.clear();
                    j.b.add(str2);
                }
                j.f1265a.put(str, str2);
                return 1;
            } catch (Throwable th) {
                FlyLog.getInstance().d(th, "DM HSB replace def hst error", new Object[0]);
                return 0;
            }
        }

        private boolean a(String str) {
            if (str != null && !str.trim().isEmpty()) {
                String trim = str.trim();
                if ((trim.startsWith("{") && trim.endsWith(com.alipay.sdk.util.f.d)) || (trim.startsWith("[") && trim.endsWith("]"))) {
                    try {
                        try {
                            new JSONObject(trim);
                            return true;
                        } catch (JSONException unused) {
                            new JSONArray(trim);
                            return true;
                        }
                    } catch (JSONException unused2) {
                    }
                }
            }
            return false;
        }
    }

    static {
        f1265a.put("gcfg", "cfgc.zztfly.com");
        f1265a.put("gclg", "upc.zztfly.com");
        f1265a.put(com.kuaishou.weapon.p0.t.n, "errc.zztfly.com");
        f1265a.put("dg", "devc.zztfly.com");
        f1265a.put("dtc", "fdl.zztfly.com");
        f1265a.put("tcig", "tgc.zztfly.com");
        f1265a.put("gdg", "gd.zztfly.com");
    }

    private j() {
        a(this.f);
        ArrayList<String> q = ae.b().q();
        this.h = q;
        if (q == null || q.isEmpty()) {
            this.h = b;
        }
        this.i = new ReentrantReadWriteLock();
        new b().a();
    }

    private ArrayList<String> f() {
        if (this.g != null && !this.g.isEmpty()) {
            return this.g;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            File dataCacheFile = ResHelper.getDataCacheFile(FlySDK.getContext(), ".dmfbd");
            if (dataCacheFile.exists() && dataCacheFile.length() > 0) {
                arrayList.addAll((ArrayList) C1257r.a(dataCacheFile, Data.rawMD5(DH.SyncMtd.getPackageName())));
            }
        } catch (Throwable th) {
            FlyLog.getInstance().d(th, "DM " + th.getMessage(), new Object[0]);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        File[] listFiles;
        try {
            ArrayList arrayList = new ArrayList();
            File file = new File(FlySDK.getContext().getFilesDir(), "sblf");
            if (file.exists() && file.isDirectory() && (listFiles = file.listFiles()) != null && listFiles.length > 0) {
                arrayList.add(file);
                v.a(v.a(v.i), new u() { // from class: cn.fly.commons.j.4
                    @Override // cn.fly.commons.u
                    public boolean a(FileLocker fileLocker) {
                        try {
                            Object obj = v.l;
                            synchronized (obj) {
                                obj.notifyAll();
                            }
                            return true;
                        } catch (Throwable th) {
                            FlyLog.getInstance().d(th, "DM " + th.getMessage(), new Object[0]);
                            return true;
                        }
                    }
                });
            }
            if (arrayList.isEmpty()) {
                long longValue = ae.b().r().longValue();
                if (longValue == 0) {
                    longValue = System.currentTimeMillis();
                    ae.b().a(Long.valueOf(longValue));
                }
                long j = longValue;
                ArrayList<String> f = f();
                if (f == null || f.isEmpty()) {
                    return;
                }
                ScheduledExecutorService scheduledExecutorService = ac.f;
                this.m = scheduledExecutorService;
                scheduledExecutorService.schedule(new a(f, j), 0L, TimeUnit.MILLISECONDS);
            }
        } catch (Throwable th) {
            FlyLog.getInstance().d(th, "DM " + th.getMessage(), new Object[0]);
        }
    }

    public void b() {
        this.k = false;
    }

    public void c() {
        a(this.h);
    }

    public void d() {
        try {
            if (this.l.compareAndSet(false, true)) {
                ac.f1180a.execute(new Runnable() { // from class: cn.fly.commons.j.3
                    /* JADX WARN: Removed duplicated region for block: B:85:0x0284 A[ADDED_TO_REGION] */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public void run() {
                        /*
                            Method dump skipped, instructions count: 700
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: cn.fly.commons.j.AnonymousClass3.run():void");
                    }
                });
            }
        } catch (Throwable th) {
            FlyLog.getInstance().d(th, "DM " + th.getMessage(), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(String str) {
        InetAddress[] allByName;
        if (!TextUtils.isEmpty(str)) {
            try {
                synchronized (j.class) {
                    allByName = InetAddress.getAllByName(str);
                }
                if (allByName != null) {
                    for (InetAddress inetAddress : allByName) {
                        if (!c(inetAddress.getHostAddress())) {
                            FlyLog.getInstance().d("DM ck ht: " + str + ", fai", new Object[0]);
                            return false;
                        }
                    }
                }
                FlyLog.getInstance().d("DM ck ht: " + str + ", suc", new Object[0]);
                return true;
            } catch (Throwable th) {
                FlyLog.getInstance().d(th, "DM " + th.getMessage(), new Object[0]);
            }
        }
        FlyLog.getInstance().d("DM ck ht: " + str + ", fai_emp|exp", new Object[0]);
        return false;
    }

    private static boolean c(String str) {
        if (TextUtils.isEmpty(str) || str.equals("127.0.0.1") || str.startsWith("10.") || str.startsWith("192.168")) {
            return false;
        }
        if (str.startsWith("172.")) {
            String[] split = str.split("\\.");
            if (split.length > 1) {
                try {
                    int parseInt = Integer.parseInt(split[1]);
                    return parseInt < 16 || parseInt > 31;
                } catch (Throwable th) {
                    FlyLog.getInstance().d(th, "DM " + th.getMessage(), new Object[0]);
                }
            }
        }
        return true;
    }

    private void a(HashMap<String, HashMap<String, ArrayList<String>>> hashMap) {
        try {
            HashMap<String, String> p = ae.b().p();
            if ((hashMap == null || hashMap.isEmpty()) && p != null && !p.isEmpty()) {
                HashMap<String, HashMap<String, ArrayList<String>>> hashMap2 = new HashMap<>();
                Set<String> keySet = p.keySet();
                if (keySet != null) {
                    for (String str : keySet) {
                        if (!TextUtils.isEmpty(str) && str.contains("-")) {
                            HashMap<String, ArrayList<String>> hashMap3 = new HashMap<>();
                            String substring = str.substring(0, str.indexOf("-"));
                            String substring2 = str.substring(str.indexOf("-") + 1);
                            if (!TextUtils.isEmpty(substring) && !TextUtils.isEmpty(substring2)) {
                                ArrayList<String> arrayList = new ArrayList<>();
                                arrayList.add(p.get(str));
                                hashMap3.put(substring2, arrayList);
                                hashMap2.put(substring, hashMap3);
                            }
                        }
                    }
                }
                if (hashMap2.isEmpty()) {
                    ae.b().c(hashMap2);
                    ae.b().d((HashMap<String, String>) null);
                }
            }
        } catch (Throwable unused) {
        }
    }

    private void b(ArrayList<String> arrayList) {
        try {
            File dataCacheFile = ResHelper.getDataCacheFile(FlySDK.getContext(), ".dmfbd", true);
            if (dataCacheFile.exists()) {
                C1257r.a(dataCacheFile, Data.rawMD5(DH.SyncMtd.getPackageName()), arrayList);
            }
        } catch (Throwable th) {
            FlyLog.getInstance().d(th, "DM " + th.getMessage(), new Object[0]);
        }
    }

    public static j a() {
        if (d == null) {
            synchronized (j.class) {
                try {
                    if (d == null) {
                        d = new j();
                    }
                } finally {
                }
            }
        }
        return d;
    }

    public String a(String str) {
        return C1257r.a(a().a("FCOMMON", str, f1265a.get(str), false));
    }

    public String a(String str, String str2, String str3, boolean z) {
        HashMap<String, ArrayList<String>> hashMap;
        ArrayList<String> arrayList;
        FlyLog.getInstance().d("DM get: " + str + "-" + str2 + "-" + str3 + "-" + z, new Object[0]);
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && this.k) {
            try {
            } catch (Throwable th) {
                try {
                    FlyLog.getInstance().d(th, "DM " + th.getMessage(), new Object[0]);
                    try {
                        this.i.readLock().unlock();
                    } catch (Throwable th2) {
                        FlyLog.getInstance().d(th2, "DM " + th2.getMessage(), new Object[0]);
                    }
                } catch (Throwable th3) {
                    try {
                        this.i.readLock().unlock();
                    } catch (Throwable th4) {
                        FlyLog.getInstance().d(th4, "DM " + th4.getMessage(), new Object[0]);
                    }
                    throw th3;
                }
            }
            if (this.i.readLock().tryLock(3000L, TimeUnit.MILLISECONDS)) {
                if (this.e != null && this.e.containsKey(str)) {
                    HashMap<String, ArrayList<String>> hashMap2 = this.e.get(str);
                    if (hashMap2 != null && hashMap2.containsKey(str2)) {
                        ArrayList<String> arrayList2 = hashMap2.get(str2);
                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                            if (this.f != null && this.f.containsKey(str) && (hashMap = this.f.get(str)) != null && hashMap.containsKey(str2) && (arrayList = hashMap.get(str2)) != null) {
                                Iterator<String> it = arrayList.iterator();
                                while (it.hasNext()) {
                                    String next = it.next();
                                    if (arrayList2.contains(next)) {
                                        try {
                                            this.i.readLock().unlock();
                                        } catch (Throwable th5) {
                                            FlyLog.getInstance().d(th5, "DM " + th5.getMessage(), new Object[0]);
                                        }
                                        return next;
                                    }
                                }
                            }
                            String str4 = arrayList2.get(0);
                            try {
                                this.i.readLock().unlock();
                            } catch (Throwable th6) {
                                FlyLog.getInstance().d(th6, "DM " + th6.getMessage(), new Object[0]);
                            }
                            return str4;
                        }
                        try {
                            this.i.readLock().unlock();
                        } catch (Throwable th7) {
                            FlyLog.getInstance().d(th7, "DM " + th7.getMessage(), new Object[0]);
                        }
                        return str3;
                    }
                    try {
                        this.i.readLock().unlock();
                    } catch (Throwable th8) {
                        FlyLog.getInstance().d(th8, "DM " + th8.getMessage(), new Object[0]);
                    }
                    return str3;
                }
                try {
                    this.i.readLock().unlock();
                } catch (Throwable th9) {
                    FlyLog.getInstance().d(th9, "DM " + th9.getMessage(), new Object[0]);
                }
                return str3;
            }
            try {
                this.i.readLock().unlock();
            } catch (Throwable th10) {
                FlyLog.getInstance().d(th10, "DM " + th10.getMessage(), new Object[0]);
            }
            return str3;
        }
        FlyLog.getInstance().d("DM Params 'sName' or 'aName' is null", new Object[0]);
        return str3;
    }

    public void a(final ArrayList<String> arrayList) {
        if (this.j != c && this.j.getCount() != 0) {
            FlyLog.getInstance().d("DM obt abort", new Object[0]);
            return;
        }
        FlyLog.getInstance().d("DM obt start", new Object[0]);
        this.j = new CountDownLatch(1);
        ac.f1180a.execute(new Runnable() { // from class: cn.fly.commons.j.1
            @Override // java.lang.Runnable
            public void run() {
                j jVar = j.this;
                jVar.a(jVar.j, 0, arrayList);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(14:0|1|(3:72|73|(6:75|(1:201)(2:79|(2:81|(2:83|(2:85|(1:198)(13:89|90|91|(1:189)(5:95|(6:98|(3:102|(6:105|(1:109)|110|(2:112|113)(1:115)|114|103)|116)|117|(2:119|120)(1:122)|121|96)|123|124|(5:161|162|(1:164)|166|167)(1:126))|127|128|(1:157)(2:132|(1:134)(1:156))|135|136|(2:140|(3:142|(1:144)|145)(1:146))|147|148|149)))(1:199))(1:200))|32|(1:37)|34|35))|3|4|(2:10|(4:13|(3:15|(4:18|(3:20|21|22)(1:24)|23|16)|25)(1:27)|26|11))|29|30|31|32|(0)|34|35|(4:(0)|(1:48)|(1:177)|(1:194))) */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0479, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x047a, code lost:
    
        cn.fly.tools.FlyLog.getInstance().d(r0, "DM " + r0.getMessage(), new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0467, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0497, code lost:
    
        cn.fly.tools.FlyLog.getInstance().d(r0, "DM " + r0.getMessage(), new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x04b3, code lost:
    
        r18.i.writeLock().unlock();
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x04bd, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x04be, code lost:
    
        cn.fly.tools.FlyLog.getInstance().d(r0, "DM " + r0.getMessage(), new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x04f1, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0547 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(java.util.concurrent.CountDownLatch r19, int r20, java.util.ArrayList<java.lang.String> r21) {
        /*
            Method dump skipped, instructions count: 1367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.commons.j.a(java.util.concurrent.CountDownLatch, int, java.util.ArrayList):void");
    }
}
