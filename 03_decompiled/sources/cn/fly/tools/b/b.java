package cn.fly.tools.b;

import android.app.ActivityManager;
import android.app.Application;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.Configuration;
import android.net.Proxy;
import android.net.wifi.ScanResult;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.Looper;
import android.os.Process;
import android.os.StatFs;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.CellInfo;
import android.telephony.NeighboringCellInfo;
import android.text.TextUtils;
import cn.fly.commons.C1257r;
import cn.fly.commons.CSCenter;
import cn.fly.commons.FlyMeta;
import cn.fly.commons.x;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.NtFetcher;
import cn.fly.tools.utils.ReflectHelper;
import cn.fly.tools.utils.ResHelper;
import cn.fly.tools.utils.a;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.igexin.push.g.s;
import com.kuaishou.weapon.p0.t;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.RandomAccessFile;
import java.lang.reflect.Method;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.BlockingQueue;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class b {
    private static b b;

    /* renamed from: a, reason: collision with root package name */
    private Context f1380a;
    private volatile int c = -1;

    private b(Context context) {
        this.f1380a = context.getApplicationContext();
    }

    public static synchronized b a(Context context) {
        b bVar;
        synchronized (b.class) {
            try {
                if (b == null && context != null) {
                    b = new b(context);
                }
                bVar = b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    private HashMap<String, Object> aA() {
        HashMap<String, Object> c = cn.fly.commons.f.c();
        if (c.isEmpty()) {
            return null;
        }
        return (HashMap) c.get(x.b("010<cb*ePccch8be%ddRd5decj"));
    }

    private String aB() {
        ObjectInputStream objectInputStream;
        FileInputStream fileInputStream;
        File cacheRootFile;
        File file = new File(s(), x.b("008Qdk]gc6ciAe@dkekhb"));
        if (file.exists()) {
            File file2 = new File(file, x.b("003Eckcbdg"));
            if (file2.exists() && (cacheRootFile = ResHelper.getCacheRootFile(this.f1380a, x.b("003Hckcbdg"))) != null && file2.renameTo(cacheRootFile)) {
                file2.delete();
            }
        }
        File cacheRootFile2 = ResHelper.getCacheRootFile(this.f1380a, x.b("003 ckcbdg"));
        String str = null;
        if (cacheRootFile2 != null && !cacheRootFile2.exists()) {
            return null;
        }
        try {
            fileInputStream = new FileInputStream(cacheRootFile2);
            try {
                objectInputStream = new ObjectInputStream(fileInputStream);
                try {
                    Object readObject = objectInputStream.readObject();
                    if (readObject != null && (readObject instanceof char[])) {
                        str = String.valueOf((char[]) readObject);
                    }
                    C1257r.a(objectInputStream, fileInputStream);
                } catch (Throwable th) {
                    th = th;
                    try {
                        FlyLog.getInstance().d(th);
                        C1257r.a(objectInputStream, fileInputStream);
                        return str;
                    } catch (Throwable th2) {
                        C1257r.a(objectInputStream, fileInputStream);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                objectInputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            objectInputStream = null;
            fileInputStream = null;
        }
        return str;
    }

    private HashMap<String, String> aC() {
        try {
            return (HashMap) ResHelper.readObjectFromFile(ResHelper.getDataCacheFile(this.f1380a, x.b("004Pck]cd,eh")).getAbsolutePath());
        } catch (Throwable th) {
            FlyLog.getInstance().w(th);
            ResHelper.getDataCacheFile(this.f1380a, x.b("004<ck@cdUeh")).delete();
            return null;
        }
    }

    private Set<String> aD() {
        InputStream inputStream;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        Throwable th;
        Object obj;
        HashSet hashSet = new HashSet();
        if (cn.fly.commons.e.b() && !x.b("005Gce'eMchfccf").equalsIgnoreCase(DH.SyncMtd.getManufacturerForFly()) && j.a()) {
            try {
                try {
                    obj = C1257r.c(x.b("016iWceheDfZcheh(h he@icb_dg,cDdi3e;eh"));
                    try {
                        inputStream = (InputStream) ReflectHelper.invokeInstanceMethod(obj, x.b("014-di=eh%dd]diJcf$h=dk(hWci<ec1ce"), new Object[0]);
                        try {
                            inputStreamReader = new InputStreamReader(inputStream, s.b);
                            try {
                                bufferedReader = new BufferedReader(inputStreamReader);
                                try {
                                    for (String readLine = bufferedReader.readLine(); readLine != null; readLine = bufferedReader.readLine()) {
                                        String trim = readLine.trim();
                                        if (trim.length() > 8 && trim.substring(0, 8).equalsIgnoreCase(x.b("008icb_dgZcCdi5ej"))) {
                                            String trim2 = trim.substring(8).trim();
                                            if (!TextUtils.isEmpty(trim2)) {
                                                hashSet.add(trim2);
                                            }
                                        }
                                    }
                                    C1257r.a(bufferedReader, inputStreamReader, inputStream);
                                } catch (Throwable th2) {
                                    th = th2;
                                    try {
                                        FlyLog.getInstance().w(th);
                                        C1257r.a(bufferedReader, inputStreamReader, inputStream);
                                        if (obj != null) {
                                            ReflectHelper.invokeInstanceMethod(obj, x.b("007AcbIe@ehZhOcicjdb"), new Object[0]);
                                        }
                                        return hashSet;
                                    } catch (Throwable th3) {
                                        C1257r.a(bufferedReader, inputStreamReader, inputStream);
                                        if (obj != null) {
                                            try {
                                                ReflectHelper.invokeInstanceMethod(obj, x.b("007AcbIe@ehZhOcicjdb"), new Object[0]);
                                            } catch (Throwable unused) {
                                            }
                                        }
                                        throw th3;
                                    }
                                }
                            } catch (Throwable th4) {
                                bufferedReader = null;
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            bufferedReader = null;
                            th = th5;
                            inputStreamReader = null;
                        }
                    } catch (Throwable th6) {
                        inputStreamReader = null;
                        bufferedReader = null;
                        th = th6;
                        inputStream = null;
                    }
                } catch (Throwable unused2) {
                }
            } catch (Throwable th7) {
                inputStream = null;
                inputStreamReader = null;
                bufferedReader = null;
                th = th7;
                obj = null;
            }
            if (obj != null) {
                ReflectHelper.invokeInstanceMethod(obj, x.b("007AcbIe@ehZhOcicjdb"), new Object[0]);
            }
        }
        return hashSet;
    }

    private Set<String> aE() {
        InputStream inputStream;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        Throwable th;
        Object obj;
        HashSet hashSet = new HashSet();
        if (cn.fly.commons.e.b()) {
            BufferedReader bufferedReader2 = null;
            try {
                try {
                    obj = C1257r.c(x.b("032b!cecbhe0icb=dg8cBdiDe8hecdcf[e2cidbgj]cbh0chccch7h8chDe*ehhegjLcXhe") + x.b("026cd@cbcicjchcbckch-dhedh>ck1cbh!chcjPd0ckgbecdddf") + PPSLabelView.Code + x.b("0082gjgjcfeh$eEciheeg"));
                    try {
                        inputStream = (InputStream) ReflectHelper.invokeInstanceMethod(obj, x.b("014QdiNehEdd1diTcfAhTdk3hWciPecEce"), new Object[0]);
                        if (inputStream != null) {
                            try {
                                inputStreamReader = new InputStreamReader(inputStream, s.b);
                                try {
                                    bufferedReader = new BufferedReader(inputStreamReader);
                                } catch (Throwable th2) {
                                    bufferedReader = null;
                                    th = th2;
                                }
                            } catch (Throwable th3) {
                                bufferedReader = null;
                                th = th3;
                                inputStreamReader = null;
                            }
                            try {
                                String b2 = x.b("012icb.dg(cSdi3eYdf+cJce.e0hh");
                                for (String readLine = bufferedReader.readLine(); readLine != null; readLine = bufferedReader.readLine()) {
                                    String trim = readLine.trim();
                                    if (trim.length() > b2.length() && trim.substring(0, b2.length()).equalsIgnoreCase(b2)) {
                                        String trim2 = trim.substring(b2.length()).trim();
                                        if (!TextUtils.isEmpty(trim2)) {
                                            hashSet.add(trim2);
                                        }
                                    }
                                }
                                bufferedReader2 = bufferedReader;
                            } catch (Throwable th4) {
                                th = th4;
                                try {
                                    FlyLog.getInstance().w(th);
                                    C1257r.a(bufferedReader, inputStreamReader, inputStream);
                                    if (obj != null) {
                                        ReflectHelper.invokeInstanceMethod(obj, x.b("0074cbZe<eh[h3cicjdb"), new Object[0]);
                                    }
                                    return hashSet;
                                } catch (Throwable th5) {
                                    C1257r.a(bufferedReader, inputStreamReader, inputStream);
                                    if (obj != null) {
                                        try {
                                            ReflectHelper.invokeInstanceMethod(obj, x.b("0074cbZe<eh[h3cicjdb"), new Object[0]);
                                        } catch (Throwable unused) {
                                        }
                                    }
                                    throw th5;
                                }
                            }
                        } else {
                            inputStreamReader = null;
                        }
                        C1257r.a(bufferedReader2, inputStreamReader, inputStream);
                    } catch (Throwable th6) {
                        inputStreamReader = null;
                        bufferedReader = null;
                        th = th6;
                        inputStream = null;
                    }
                } catch (Throwable unused2) {
                }
            } catch (Throwable th7) {
                inputStream = null;
                inputStreamReader = null;
                bufferedReader = null;
                th = th7;
                obj = null;
            }
            if (obj != null) {
                ReflectHelper.invokeInstanceMethod(obj, x.b("0074cbZe<eh[h3cicjdb"), new Object[0]);
            }
        }
        return hashSet;
    }

    private Set<String> aF() {
        HashSet hashSet = new HashSet();
        if (cn.fly.commons.e.b()) {
            for (int i = 10000; i <= 13000; i++) {
                String[] strArr = (String[]) ReflectHelper.invokeInstanceMethod(this.f1380a.getPackageManager(), "getPackagesForUid", new Object[]{Integer.valueOf(i)}, new Class[]{Integer.TYPE}, null);
                if (strArr != null && !TextUtils.isEmpty(strArr[0]) && !strArr[0].startsWith(x.b("035b4cjceckdicjcjdiDfeBck5cdDcbcicjchcbck<h@cichPbg$cicjce:efEcheeci]cAcidb"))) {
                    hashSet.add(strArr[0]);
                }
            }
        }
        return hashSet;
    }

    private boolean aG() {
        try {
            return ((Boolean) ReflectHelper.invokeStaticMethod(ReflectHelper.importClass(x.b("016cdQcbcicjchcbckcjehckekLe*eecfdi")), x.b("019Lchehek1eIeecfdidi0e'cidccj+ddebheVcb"), new Object[0])).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    private String ay() {
        try {
            return Data.byteToHex(Data.SHA1(((Object) null) + ":" + ((Object) null) + ":" + c.a(this.f1380a).d().n()));
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return null;
        }
    }

    private String az() {
        HashMap hashMap;
        HashMap<String, Object> aA = aA();
        if (aA == null || (hashMap = (HashMap) aA.get(x.b("010Pcb-e@ccch?be@ddId4decj"))) == null) {
            return null;
        }
        try {
            return Data.byteToHex(Data.SHA1(((Object) null) + ":" + ((Object) null) + ":" + ((String) hashMap.get(x.b("005Lcecjcb0ef")))));
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return null;
        }
    }

    public static Context w() {
        return C1257r.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0031, code lost:
    
        if (r5 == null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0033, code lost:
    
        r3.add(r5);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.HashMap<java.lang.String, java.lang.Object> A() {
        /*
            r9 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.io.FileReader r1 = new java.io.FileReader     // Catch: java.lang.Throwable -> L37
            java.lang.String r2 = "013kiEcicjObkbiIcfch?d(decj"
            java.lang.String r2 = cn.fly.commons.x.b(r2)     // Catch: java.lang.Throwable -> L37
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L37
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L37
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L37
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L37
            r3.<init>()     // Catch: java.lang.Throwable -> L37
            java.lang.String r4 = "010i<cicj@be,ehehcjcieh"
            java.lang.String r4 = cn.fly.commons.x.b(r4)     // Catch: java.lang.Throwable -> L37
            r0.put(r4, r3)     // Catch: java.lang.Throwable -> L37
            r4 = 0
        L24:
            r5 = r4
        L25:
            java.lang.String r6 = r2.readLine()     // Catch: java.lang.Throwable -> L37
            if (r6 == 0) goto L80
            boolean r7 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Throwable -> L37
            if (r7 == 0) goto L39
            if (r5 == 0) goto L24
            r3.add(r5)     // Catch: java.lang.Throwable -> L37
            goto L24
        L37:
            r1 = move-exception
            goto L87
        L39:
            java.lang.String r6 = r6.trim()     // Catch: java.lang.Throwable -> L37
            java.lang.String r7 = "009i(cicjGbe^ehehcjci"
            java.lang.String r7 = cn.fly.commons.x.b(r7)     // Catch: java.lang.Throwable -> L37
            boolean r7 = r6.startsWith(r7)     // Catch: java.lang.Throwable -> L37
            if (r7 == 0) goto L53
            if (r5 == 0) goto L4e
            r3.add(r5)     // Catch: java.lang.Throwable -> L37
        L4e:
            java.util.HashMap r5 = new java.util.HashMap     // Catch: java.lang.Throwable -> L37
            r5.<init>()     // Catch: java.lang.Throwable -> L37
        L53:
            java.lang.String r7 = ":"
            java.lang.String[] r6 = r6.split(r7)     // Catch: java.lang.Throwable -> L37
            int r7 = r6.length     // Catch: java.lang.Throwable -> L37
            r8 = 1
            if (r7 <= r8) goto L25
            r7 = 0
            if (r5 != 0) goto L70
            r7 = r6[r7]     // Catch: java.lang.Throwable -> L37
            java.lang.String r7 = r7.trim()     // Catch: java.lang.Throwable -> L37
            r6 = r6[r8]     // Catch: java.lang.Throwable -> L37
            java.lang.String r6 = r6.trim()     // Catch: java.lang.Throwable -> L37
            r0.put(r7, r6)     // Catch: java.lang.Throwable -> L37
            goto L25
        L70:
            r7 = r6[r7]     // Catch: java.lang.Throwable -> L37
            java.lang.String r7 = r7.trim()     // Catch: java.lang.Throwable -> L37
            r6 = r6[r8]     // Catch: java.lang.Throwable -> L37
            java.lang.String r6 = r6.trim()     // Catch: java.lang.Throwable -> L37
            r5.put(r7, r6)     // Catch: java.lang.Throwable -> L37
            goto L25
        L80:
            r2.close()     // Catch: java.lang.Throwable -> L37
            r1.close()     // Catch: java.lang.Throwable -> L37
            goto L8e
        L87:
            cn.fly.tools.log.NLog r2 = cn.fly.tools.FlyLog.getInstance()
            r2.d(r1)
        L8e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.tools.b.b.A():java.util.HashMap");
    }

    public ArrayList<ArrayList<String>> B() {
        ArrayList<ArrayList<String>> arrayList = new ArrayList<>();
        if (DH.SyncMtd.getOSVersionIntForFly() < 28) {
            try {
                FileReader fileReader = new FileReader(x.b("017ki5cicjLbkhh7dbFk:cbcichcc6eAcieh"));
                BufferedReader bufferedReader = new BufferedReader(fileReader);
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    if (!TextUtils.isEmpty(readLine)) {
                        String[] split = readLine.trim().split(PPSLabelView.Code);
                        if (split.length > 1) {
                            ArrayList<String> arrayList2 = new ArrayList<>();
                            for (String str : split) {
                                if (!TextUtils.isEmpty(str)) {
                                    arrayList2.add(str.trim());
                                }
                            }
                            arrayList.add(arrayList2);
                        }
                    }
                }
                bufferedReader.close();
                fileReader.close();
            } catch (Throwable th) {
                FlyLog.getInstance().d(th.getMessage(), new Object[0]);
            }
        }
        return arrayList;
    }

    public String C() {
        String a2 = e.a(this.f1380a).a(x.b("014IcicjckdgCe9ci0def4ckcdYe(cecf"), "0");
        return a2 == null ? "0" : a2;
    }

    public HashMap<String, HashMap<String, Long>> D() {
        long availableBlocksLong;
        long freeBlocksLong;
        long blockCountLong;
        long blockSizeLong;
        HashMap<String, HashMap<String, Long>> hashMap = new HashMap<>();
        String[] strArr = {x.b("006>ehcbNbcBcicb"), x.b("004Kcb%chc")};
        for (int i = 0; i < 2; i++) {
            String str = strArr[i];
            HashMap<String, Long> hashMap2 = new HashMap<>();
            hashMap2.put("available", -1L);
            hashMap2.put(x.b("004;deci^ee"), -1L);
            hashMap2.put(x.b("005h)cj]hcf"), -1L);
            hashMap.put(str, hashMap2);
        }
        HashMap hashMap3 = new HashMap();
        String s = s();
        if (s != null) {
            hashMap3.put(x.b("006)ehcbUbcUcicb"), new StatFs(s));
        }
        File dataDirectory = Environment.getDataDirectory();
        if (dataDirectory != null) {
            hashMap3.put(x.b("004'cbFchc"), new StatFs(dataDirectory.getPath()));
        }
        for (Map.Entry entry : hashMap3.entrySet()) {
            StatFs statFs = (StatFs) entry.getValue();
            if (DH.SyncMtd.getOSVersionIntForFly() <= 18) {
                availableBlocksLong = statFs.getAvailableBlocks() * statFs.getBlockSize();
                freeBlocksLong = statFs.getFreeBlocks() * statFs.getBlockSize();
                blockCountLong = statFs.getBlockCount();
                blockSizeLong = statFs.getBlockSize();
            } else {
                availableBlocksLong = statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
                freeBlocksLong = statFs.getFreeBlocksLong() * statFs.getBlockSizeLong();
                blockCountLong = statFs.getBlockCountLong();
                blockSizeLong = statFs.getBlockSizeLong();
            }
            long j = blockCountLong * blockSizeLong;
            HashMap<String, Long> hashMap4 = hashMap.get(entry.getKey());
            hashMap4.put("available", Long.valueOf(availableBlocksLong));
            hashMap4.put(x.b("004Hdeci%ee"), Long.valueOf(freeBlocksLong));
            hashMap4.put(x.b("005h^cj3hcf"), Long.valueOf(j));
        }
        return hashMap;
    }

    public HashMap<String, Long> E() {
        HashMap<String, Long> hashMap = new HashMap<>();
        hashMap.put("available", -1L);
        hashMap.put(x.b("005hLcjEhcf"), -1L);
        hashMap.put(x.b("0051chehedcjef"), -1L);
        hashMap.put(x.b("009hg;ciKeRehCg+cj!f4cb"), -1L);
        Object systemServiceSafe = DH.SyncMtd.getSystemServiceSafe(x.b("008cbh-chccchZh0db"));
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ReflectHelper.invokeInstanceMethodNoThrow(systemServiceSafe, x.b("013=diTehYgb=eEcecjcidbddTd decj"), null, memoryInfo);
        hashMap.put("available", Long.valueOf(memoryInfo.availMem));
        if (DH.SyncMtd.getOSVersionIntForFly() >= 16) {
            hashMap.put(x.b("005hEcjFhcf"), Long.valueOf(memoryInfo.totalMem));
        }
        hashMap.put(x.b("005]chehedcjef"), Long.valueOf(memoryInfo.lowMemory ? 1L : 0L));
        hashMap.put(x.b("009hg?ci9eUeh_g]cj3fKcb"), Long.valueOf(memoryInfo.threshold));
        return hashMap;
    }

    public String F() {
        return cn.fly.tools.utils.f.a().b();
    }

    public boolean G() {
        BufferedReader bufferedReader;
        Throwable th;
        String[] strArr = {x.b("020bEcjceck'h<cjJi]gfcj-gdMefcfckce%c8dichehdg"), x.b("0243chcjckdich_hg=cfeeckRgGcfehdgdbcbdickce.c^dichehdg"), x.b("032Ocb_e,ckcicjeeccck%cdVcbcicjchcbckdh;i9cjehNeUcbckchJd7eh;hcffeJci"), x.b("028NcjcidickceTe,cjef%bchXck7eXcbdhFi:cjehGe^cbckceZcdcNdi7e>ci"), x.b("0276cecj>eZckehSgPchfccfdgcfckci1e1cbchciRebh[eh8hFcjci9c4di'e"), x.b("018%ceBe)ckef>eQcheh g5cfckdg0e1ci@def*ehcf"), x.b("027Xchcjckdich.hgRcfeeckcccceegdegggegckce.cgXcjeh+gOcjgfcj"), x.b("013;ejcjcjdgckfdchcffecfckff3i"), "club.youppgd.adhook", x.b("027?ch2b>cfck2dLcf_ffihTcick5ciif7cheh4hZcb4ehebhBcjci"), x.b("032-chcjckdichPhgZcfeeck9gVcfehdgdbcbdickceKe%cecjcidbcb0ehebh?cjci"), x.b("034bOcjceckdichDhg9cfeeckRbcidh4cichPi[ehckdgMe!ci8defLdeMfc?ehAge]ci")};
        for (int i = 0; i < 12; i++) {
            if (c.a(this.f1380a).d().a(strArr[i], 0) != null) {
                return true;
            }
        }
        try {
            throw new Exception("msk");
        } catch (Throwable th2) {
            for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
                if (stackTraceElement.getClassName().contains(x.b("035PcbSe,ckcicjeeccckHcdMcbcicjchcbckdhViMcjeh.eBcbckffDiUcjeh]e^cbeicichcbdiQe"))) {
                    return true;
                }
            }
            try {
                try {
                    ClassLoader.getSystemClassLoader().loadClass(x.b("036_cb9e1ckcicjeeccck_cd3cbcicjchcbckdh_iUcjehQe2cbckffOi7cjeh)eYcbejYefieKcieh")).newInstance();
                    try {
                        ClassLoader.getSystemClassLoader().loadClass(x.b("035QcbAe9ckcicjeeccckJcdQcbcicjchcbckdh$iXcjeh e.cbckff8iDcjehUeScbeicichcbdi+e")).newInstance();
                    } catch (IllegalAccessException | InstantiationException unused) {
                    }
                    return true;
                } catch (IllegalAccessException | InstantiationException unused2) {
                    return true;
                }
            } catch (Throwable unused3) {
                try {
                    bufferedReader = new BufferedReader(new FileReader(x.b("006kiIcicjPbk") + Process.myPid() + x.b("005k;ceRciXeh")));
                    boolean z = false;
                    while (true) {
                        try {
                            String readLine = bufferedReader.readLine();
                            if (readLine == null || z) {
                                break;
                            }
                            z = readLine.toLowerCase().contains(x.b("006.dh3i;cjehBeDcb"));
                        } catch (Throwable th3) {
                            th = th3;
                            try {
                                FlyLog.getInstance().d(th);
                                C1257r.a(bufferedReader);
                                return false;
                            } catch (Throwable th4) {
                                C1257r.a(bufferedReader);
                                throw th4;
                            }
                        }
                    }
                    C1257r.a(bufferedReader);
                    return z;
                } catch (Throwable th5) {
                    bufferedReader = null;
                    th = th5;
                }
            }
        }
    }

    public boolean H() {
        return (this.f1380a.getResources().getConfiguration().screenLayout & 15) >= 3;
    }

    public boolean I() {
        boolean z = false;
        try {
            if (DH.SyncMtd.getOSVersionIntForFly() < 17 ? Settings.Secure.getInt(this.f1380a.getContentResolver(), "adb_enabled", 0) > 0 : Settings.Secure.getInt(this.f1380a.getContentResolver(), "adb_enabled", 0) > 0) {
                z = true;
            }
        } catch (Throwable unused) {
        }
        return z;
    }

    public boolean J() {
        boolean z = false;
        try {
            if (DH.SyncMtd.getOSVersionIntForFly() < 17 ? Settings.Secure.getInt(this.f1380a.getContentResolver(), "development_settings_enabled", 0) > 0 : Settings.Secure.getInt(this.f1380a.getContentResolver(), "development_settings_enabled", 0) > 0) {
                z = true;
            }
        } catch (Throwable unused) {
        }
        return z;
    }

    public boolean K() {
        Intent a2 = C1257r.a((BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        return a2 != null && a2.getIntExtra("plugged", -1) == 2;
    }

    public boolean L() {
        return false;
    }

    public boolean M() {
        ApplicationInfo a2 = c.a(this.f1380a).d().a(false, DH.SyncMtd.getPackageName(), 1);
        return (a2 == null || (a2.flags & 2) == 0) ? false : true;
    }

    public boolean N() {
        String host;
        int port;
        try {
            if (DH.SyncMtd.getOSVersionIntForFly() >= 14) {
                host = System.getProperty(x.b("014ghhi0ck(iQcicjdhdbejcjeh-h"));
                String property = System.getProperty(x.b("014ghhi;ck1iJcicjdhdbfkcjci]h"));
                if (property == null) {
                    property = "-1";
                }
                try {
                    port = Integer.parseInt(property);
                } catch (Throwable unused) {
                    port = -1;
                }
            } else {
                host = Proxy.getHost(this.f1380a);
                port = Proxy.getPort(this.f1380a);
            }
            return (TextUtils.isEmpty(host) || port == -1) ? false : true;
        } catch (Throwable unused2) {
            return false;
        }
    }

    public boolean O() {
        return (DH.SyncMtd.getOSVersionIntForFly() >= 29) && (c.a(this.f1380a).d().ar().targetSdkVersion >= 29);
    }

    public String P() {
        try {
            String id = TimeZone.getDefault().getID();
            if (!TextUtils.isEmpty(id)) {
                return id;
            }
            Configuration configuration = new Configuration();
            configuration.setToDefaults();
            Settings.System.getConfiguration(this.f1380a.getContentResolver(), configuration);
            Locale locale = configuration.locale;
            if (locale == null) {
                locale = Locale.getDefault();
            }
            return Calendar.getInstance(locale).getTimeZone().getID();
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return null;
        }
    }

    public String Q() {
        return c.a(this.f1380a).d().a(x.b("015]cicjckeecfch7fNcbckde6fc3cccjci"));
    }

    public String R() {
        return c.a(this.f1380a).d().a(x.b("020+diehceckcc6eAciehchcjMd>ckee-c7ehBe3ee1cd9cb"));
    }

    public String S() {
        return c.a(this.f1380a).d().a(x.b("016+cicjck8iXcicjcbcfYbhZckeecj=c]cicb"));
    }

    public String T() {
        return c.a(this.f1380a).d().a(x.b("017+cicjckeecj3cOcicbckSifch;decjcice"));
    }

    public int U() {
        return NtFetcher.getInstance(this.f1380a).getDtNtType();
    }

    public String V() {
        return Build.BRAND;
    }

    public boolean W() {
        return b(this.f1380a) != 0;
    }

    public String X() {
        String str = "";
        try {
            if (DH.SyncMtd.getOSVersionIntForFly() >= 28) {
                str = Application.getProcessName();
            } else {
                Method declaredMethod = Class.forName(x.b("026cd9cbcicjchcbckCcii*ckecFbh9chccchBhEdbeb7gJciDecScb"), false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", null);
                declaredMethod.setAccessible(true);
                Object invoke = declaredMethod.invoke(null, null);
                if (invoke instanceof String) {
                    str = (String) invoke;
                }
            }
        } catch (Throwable th) {
            FlyLog.getInstance().d("getProcessName: " + th, new Object[0]);
        }
        return str;
    }

    public long Y() {
        Object b2 = c.a(this.f1380a).d().b(false, 0, n(), 0);
        if (b2 != null) {
            return cn.fly.tools.c.e(b2, DH.SyncMtd.getPackageName());
        }
        return 0L;
    }

    public String Z() {
        return Build.DEVICE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.io.BufferedReader] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String aa() {
        /*
            r10 = this;
            r0 = 1
            r1 = 2
            r2 = 0
            java.lang.String r3 = "007UcbSe>ehBhRcicjdb"
            r4 = 0
            java.lang.String r5 = "021bchAheXkiYcicj.bkGehSef8de7kb(dicicjcfNi"
            java.lang.String r5 = cn.fly.commons.x.b(r5)     // Catch: java.lang.Throwable -> L50
            java.lang.Object r5 = cn.fly.commons.C1257r.c(r5)     // Catch: java.lang.Throwable -> L50
            java.lang.String r6 = "014_diPehSdd)di4cfPhYdk-h%ci^ec6ce"
            java.lang.String r6 = cn.fly.commons.x.b(r6)     // Catch: java.lang.Throwable -> L4c
            java.lang.Object[] r7 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L4c
            java.lang.Object r6 = cn.fly.tools.utils.ReflectHelper.invokeInstanceMethodNoThrow(r5, r6, r4, r7)     // Catch: java.lang.Throwable -> L4c
            java.io.InputStream r6 = (java.io.InputStream) r6     // Catch: java.lang.Throwable -> L4c
            if (r6 == 0) goto L34
            java.io.BufferedReader r7 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L31
            java.io.InputStreamReader r8 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L31
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L31
            r7.<init>(r8)     // Catch: java.lang.Throwable -> L31
            java.lang.String r8 = r7.readLine()     // Catch: java.lang.Throwable -> L2f
            goto L36
        L2f:
            r8 = move-exception
            goto L54
        L31:
            r8 = move-exception
            r7 = r4
            goto L54
        L34:
            r7 = r4
            r8 = r7
        L36:
            java.io.Closeable[] r1 = new java.io.Closeable[r1]
            r1[r2] = r7
            r1[r0] = r6
            cn.fly.commons.C1257r.a(r1)
            if (r5 == 0) goto L4a
            java.lang.String r0 = cn.fly.commons.x.b(r3)
            java.lang.Object[] r1 = new java.lang.Object[r2]
            cn.fly.tools.utils.ReflectHelper.invokeInstanceMethodNoThrow(r5, r0, r4, r1)
        L4a:
            r4 = r8
            goto L6f
        L4c:
            r8 = move-exception
            r6 = r4
        L4e:
            r7 = r6
            goto L54
        L50:
            r8 = move-exception
            r5 = r4
            r6 = r5
            goto L4e
        L54:
            cn.fly.tools.log.NLog r9 = cn.fly.tools.FlyLog.getInstance()     // Catch: java.lang.Throwable -> L70
            r9.d(r8)     // Catch: java.lang.Throwable -> L70
            java.io.Closeable[] r1 = new java.io.Closeable[r1]
            r1[r2] = r7
            r1[r0] = r6
            cn.fly.commons.C1257r.a(r1)
            if (r5 == 0) goto L6f
            java.lang.String r0 = cn.fly.commons.x.b(r3)
            java.lang.Object[] r1 = new java.lang.Object[r2]
            cn.fly.tools.utils.ReflectHelper.invokeInstanceMethodNoThrow(r5, r0, r4, r1)
        L6f:
            return r4
        L70:
            r8 = move-exception
            java.io.Closeable[] r1 = new java.io.Closeable[r1]
            r1[r2] = r7
            r1[r0] = r6
            cn.fly.commons.C1257r.a(r1)
            if (r5 == 0) goto L85
            java.lang.String r0 = cn.fly.commons.x.b(r3)
            java.lang.Object[] r1 = new java.lang.Object[r2]
            cn.fly.tools.utils.ReflectHelper.invokeInstanceMethodNoThrow(r5, r0, r4, r1)
        L85:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.tools.b.b.aa():java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String ab() {
        /*
            r11 = this;
            r0 = 1
            r1 = 2
            r2 = 0
            java.lang.String r3 = "007GcbVeGeh:hLcicjdb"
            r4 = 0
            java.lang.String r5 = "017bch$he6ki5cicjLbkbi$cfchDdPdecj"
            java.lang.String r5 = cn.fly.commons.x.b(r5)     // Catch: java.lang.Throwable -> L79
            java.lang.Object r5 = cn.fly.commons.C1257r.c(r5)     // Catch: java.lang.Throwable -> L79
            java.lang.String r6 = "014KdiQehWddDdiXcf)h3dkPh]ciZec[ce"
            java.lang.String r6 = cn.fly.commons.x.b(r6)     // Catch: java.lang.Throwable -> L75
            java.lang.Object[] r7 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L75
            java.lang.Object r6 = cn.fly.tools.utils.ReflectHelper.invokeInstanceMethodNoThrow(r5, r6, r4, r7)     // Catch: java.lang.Throwable -> L75
            java.io.InputStream r6 = (java.io.InputStream) r6     // Catch: java.lang.Throwable -> L75
            if (r6 == 0) goto L60
            java.lang.StringBuffer r7 = new java.lang.StringBuffer     // Catch: java.lang.Throwable -> L5d
            r7.<init>()     // Catch: java.lang.Throwable -> L5d
            java.io.BufferedReader r8 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L5d
            java.io.InputStreamReader r9 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L5d
            java.lang.String r10 = "utf-8"
            r9.<init>(r6, r10)     // Catch: java.lang.Throwable -> L5d
            r8.<init>(r9)     // Catch: java.lang.Throwable -> L5d
        L31:
            java.lang.String r9 = r8.readLine()     // Catch: java.lang.Throwable -> L3b
            if (r9 == 0) goto L3d
            r7.append(r9)     // Catch: java.lang.Throwable -> L3b
            goto L31
        L3b:
            r7 = move-exception
            goto L7d
        L3d:
            r8.close()     // Catch: java.lang.Throwable -> L3b
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> L3b
            java.lang.String r7 = r7.toLowerCase()     // Catch: java.lang.Throwable -> L3b
            java.io.Closeable[] r1 = new java.io.Closeable[r1]
            r1[r2] = r8
            r1[r0] = r6
            cn.fly.commons.C1257r.a(r1)
            if (r5 == 0) goto L5c
            java.lang.String r0 = cn.fly.commons.x.b(r3)
            java.lang.Object[] r1 = new java.lang.Object[r2]
            cn.fly.tools.utils.ReflectHelper.invokeInstanceMethodNoThrow(r5, r0, r4, r1)
        L5c:
            return r7
        L5d:
            r7 = move-exception
            r8 = r4
            goto L7d
        L60:
            java.io.Closeable[] r1 = new java.io.Closeable[r1]
            r1[r2] = r4
            r1[r0] = r6
            cn.fly.commons.C1257r.a(r1)
            if (r5 == 0) goto L98
            java.lang.String r0 = cn.fly.commons.x.b(r3)
            java.lang.Object[] r1 = new java.lang.Object[r2]
            cn.fly.tools.utils.ReflectHelper.invokeInstanceMethodNoThrow(r5, r0, r4, r1)
            goto L98
        L75:
            r7 = move-exception
            r6 = r4
        L77:
            r8 = r6
            goto L7d
        L79:
            r7 = move-exception
            r5 = r4
            r6 = r5
            goto L77
        L7d:
            cn.fly.tools.log.NLog r9 = cn.fly.tools.FlyLog.getInstance()     // Catch: java.lang.Throwable -> L9b
            r9.d(r7)     // Catch: java.lang.Throwable -> L9b
            java.io.Closeable[] r1 = new java.io.Closeable[r1]
            r1[r2] = r8
            r1[r0] = r6
            cn.fly.commons.C1257r.a(r1)
            if (r5 == 0) goto L98
            java.lang.String r0 = cn.fly.commons.x.b(r3)
            java.lang.Object[] r1 = new java.lang.Object[r2]
            cn.fly.tools.utils.ReflectHelper.invokeInstanceMethodNoThrow(r5, r0, r4, r1)
        L98:
            java.lang.String r0 = ""
            return r0
        L9b:
            r7 = move-exception
            java.io.Closeable[] r1 = new java.io.Closeable[r1]
            r1[r2] = r8
            r1[r0] = r6
            cn.fly.commons.C1257r.a(r1)
            if (r5 == 0) goto Lb0
            java.lang.String r0 = cn.fly.commons.x.b(r3)
            java.lang.Object[] r1 = new java.lang.Object[r2]
            cn.fly.tools.utils.ReflectHelper.invokeInstanceMethodNoThrow(r5, r0, r4, r1)
        Lb0:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.tools.b.b.ab():java.lang.String");
    }

    public String ac() {
        return cn.fly.commons.c.d.b(this.f1380a);
    }

    public boolean ad() {
        return CSCenter.getInstance().isSystemInfoAvailable() ? DH.SyncMtd.getOSVersionIntForFly() < 17 || Settings.Global.getInt(this.f1380a.getContentResolver(), "auto_time", 0) == 1 : Settings.Global.getInt(this.f1380a.getContentResolver(), "auto_time", 0) == 1;
    }

    public HashMap<String, Object> ae() {
        return cn.fly.commons.c.d.a(this.f1380a);
    }

    public String af() {
        return Settings.Secure.getString(this.f1380a.getContentResolver(), x.b("010cd-cbcicjchcbcgchcb"));
    }

    public long ag() {
        return Build.TIME;
    }

    public double ah() {
        return ResHelper.getScreenInch(this.f1380a);
    }

    public int ai() {
        return ResHelper.getScreenPpi(this.f1380a);
    }

    public boolean aj() {
        return x.b("007KejUc<cicecj-dZdb").equalsIgnoreCase((String) ReflectHelper.invokeStaticMethodNoThrow(ReflectHelper.importClassNoThrow(x.b("025bIcjceck!gXcfMc_efTe%chckehdbeh6hePceckeicfch2f-cbfhdh"), null), x.b("010;diZeh4fgeheici;cdLcb"), null, new Object[0]));
    }

    public String ak() {
        return c.a(this.f1380a).d().a(x.b("028gIefcgeh5bWckeecfch*f@cbck-ifchGdecjciceckcc9e3ciehchcjSd"));
    }

    public String al() {
        String str = null;
        try {
            String ay = c.a(this.f1380a).d().ay();
            String a2 = c.a(this.f1380a).d().a("ro.build.ver.physical");
            if (!TextUtils.isEmpty(a2) && a2.contains(ay)) {
                Matcher matcher = Pattern.compile(ay + "(\\.\\d+)?").matcher(a2);
                while (matcher.find()) {
                    str = matcher.group();
                }
            }
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
        return str;
    }

    public int am() {
        try {
            return Settings.Secure.getInt(this.f1380a.getContentResolver(), x.b("015iOcfci[e5cgcecjcbJe7cgeh'hche"));
        } catch (Settings.SettingNotFoundException unused) {
            return -1;
        }
    }

    public String an() {
        return DH.SyncMtd.getOSVersionIntForFly() >= 23 ? Build.VERSION.SECURITY_PATCH : "";
    }

    public HashMap<String, Long> ao() {
        HashMap<String, Long> hashMap = new HashMap<>();
        hashMap.put(x.b("005hAcj^hcf"), -1L);
        hashMap.put(x.b("003TceWcMdh"), -1L);
        hashMap.put(x.b("004Gdeci_ee"), -1L);
        Runtime runtime = Runtime.getRuntime();
        hashMap.put(x.b("005h!cj4hcf"), Long.valueOf(runtime.totalMemory()));
        hashMap.put(x.b("003'ceLcSdh"), Long.valueOf(runtime.maxMemory()));
        hashMap.put(x.b("004^deciLee"), Long.valueOf(runtime.freeMemory()));
        return hashMap;
    }

    public int ap() {
        try {
            return Settings.Secure.getInt(this.f1380a.getContentResolver(), x.b("024iFcfciTe2cgEedgcdbeIcbcgcecjcbCe,cgeh?hche"));
        } catch (Settings.SettingNotFoundException unused) {
            return -1;
        }
    }

    public Object aq() {
        int intValue;
        int intValue2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        Object systemServiceSafe;
        HashMap hashMap = null;
        if (cn.fly.commons.e.h()) {
            Object invokeInstanceMethodNoThrow = CSCenter.getInstance().isCellLocationDataEnable() ? (!DH.SyncMtd.checkPermission(x.b("041cd'cbcicjchcbckUie.cicechehehchcj_d ckecdcdcfhdkdkcgdcfgecfidkfhcgedfgdcecebddfgdf")) || (systemServiceSafe = DH.SyncMtd.getSystemServiceSafe(x.b("005igDcj+de"))) == null) ? null : ReflectHelper.invokeInstanceMethodNoThrow(systemServiceSafe, x.b("015QdiEehAdc-eff=edcj@bchBchcj:d"), null, new Object[0]) : CSCenter.getInstance().getCellLocation();
            if (invokeInstanceMethodNoThrow != null) {
                hashMap = new HashMap();
                int i6 = -1;
                if (x.b("0168dccbceFc!dc,eff)edcj8bch2chcjJd").equals(invokeInstanceMethodNoThrow.getClass().getSimpleName())) {
                    hashMap.put(x.b("016.dccbce1c7dcXeffOedcj4bchUchcj d"), 1);
                    int intValue3 = ((Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethodNoThrow(invokeInstanceMethodNoThrow, x.b("022<di2ehUei?c4eh(e$dk3hch>chcj]dSed!chNchAh?cfcb_e"), -1, new Object[0]), -1)).intValue();
                    int intValue4 = ((Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethodNoThrow(invokeInstanceMethodNoThrow, x.b("023]di>eh'ei9c^ehSe@dkOhch-chcjPd%edcj.d<dich h!cfcb4e"), -1, new Object[0]), -1)).intValue();
                    i2 = ((Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethodNoThrow(invokeInstanceMethodNoThrow, x.b("016WdiTehReiKc,eh'e'dk$hch+chcj9d)ddcb"), -1, new Object[0]), -1)).intValue();
                    i3 = ((Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethodNoThrow(invokeInstanceMethodNoThrow, x.b("011;diEeh6dkdbehQhe+ceddcb"), -1, new Object[0]), -1)).intValue();
                    i = ((Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethodNoThrow(invokeInstanceMethodNoThrow, x.b("012%di'eh7dfEehWefcjcidgddcb"), -1, new Object[0]), -1)).intValue();
                    intValue2 = -1;
                    i4 = intValue4;
                    i5 = intValue3;
                    intValue = -1;
                } else {
                    hashMap.put(x.b("0169dccbce.cFdc3eff$edcj^bch*chcj(d"), -1);
                    intValue = ((Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethodNoThrow(invokeInstanceMethodNoThrow, x.b("006[di=ehHfkeh%b"), -1, new Object[0]), -1)).intValue();
                    int intValue5 = ((Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethodNoThrow(invokeInstanceMethodNoThrow, x.b("0069diLehGedKcb"), -1, new Object[0]), -1)).intValue();
                    intValue2 = ((Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethodNoThrow(invokeInstanceMethodNoThrow, x.b("006 diYeh]dcchcb"), -1, new Object[0]), -1)).intValue();
                    i = -1;
                    i2 = -1;
                    i3 = -1;
                    i4 = -1;
                    i6 = intValue5;
                    i5 = -1;
                }
                hashMap.put(x.b("003fcb"), Integer.valueOf(i6));
                hashMap.put(x.b("004beff"), Integer.valueOf(intValue2));
                hashMap.put(x.b("003i6ehIb"), Integer.valueOf(intValue));
                hashMap.put(x.b("003Oeechcb"), Integer.valueOf(i2));
                hashMap.put(x.b("003Pehchcb"), Integer.valueOf(i3));
                hashMap.put(x.b("003dBchcb"), Integer.valueOf(i));
                hashMap.put(x.b("003fch"), Integer.valueOf(i5));
                hashMap.put(x.b("003fWcjId"), Integer.valueOf(i4));
            }
        }
        return hashMap;
    }

    public String ar() {
        LocaleList localeList;
        Locale locale;
        if (DH.SyncMtd.getOSVersionIntForFly() < 33 || (localeList = (LocaleList) ReflectHelper.invokeInstanceMethodNoThrow(DH.SyncMtd.getSystemServiceSafe("locale"), "getApplicationLocales", null, new Object[0])) == null || localeList.isEmpty() || (locale = localeList.get(0)) == null) {
            return null;
        }
        return locale.getLanguage();
    }

    public int as() {
        if (DH.SyncMtd.getOSVersionIntForFly() < 34) {
            return 0;
        }
        try {
            return ((Integer) ReflectHelper.invokeInstanceMethod(this.f1380a.getSystemService(Class.forName("android.app.GrammaticalInflectionManager")), "getApplicationGrammaticalGender", new Object[0])).intValue();
        } catch (Throwable unused) {
            return 0;
        }
    }

    public boolean at() {
        String str;
        RandomAccessFile randomAccessFile = null;
        try {
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(x.b("006kiOcicj=bk") + Process.myPid() + x.b("007k)eh1hch3cfeh"), t.k);
            str = "0";
            while (true) {
                try {
                    String readLine = randomAccessFile2.readLine();
                    if (readLine == null) {
                        break;
                    }
                    String replace = readLine.trim().replace("\t", "").trim().replace(PPSLabelView.Code, "");
                    if (replace.contains(x.b("010FebciKcbe6cifkchcbEj"))) {
                        str = replace.substring(10);
                    }
                } catch (Throwable th) {
                    th = th;
                    randomAccessFile = randomAccessFile2;
                    try {
                        FlyLog.getInstance().d(th);
                        C1257r.a(randomAccessFile);
                        if (TextUtils.isEmpty(str)) {
                        }
                        return false;
                    } catch (Throwable th2) {
                        C1257r.a(randomAccessFile);
                        throw th2;
                    }
                }
            }
            C1257r.a(randomAccessFile2);
        } catch (Throwable th3) {
            th = th3;
            str = "0";
        }
        if (!TextUtils.isEmpty(str) || TextUtils.equals("0", str)) {
            return false;
        }
        return h(str);
    }

    public ArrayList<HashMap<String, Object>> au() {
        List<CellInfo> allCellInfo;
        Object systemServiceSafe;
        int oSVersionIntForFly = DH.SyncMtd.getOSVersionIntForFly();
        ArrayList<HashMap<String, Object>> arrayList = null;
        if (oSVersionIntForFly >= 17 && cn.fly.commons.e.h()) {
            if (CSCenter.getInstance().isCellLocationDataEnable()) {
                FlyLog.getInstance().d("gtci: direct", new Object[0]);
                allCellInfo = (((oSVersionIntForFly >= 29 || !DH.SyncMtd.checkPermission(x.b("041cd?cbcicjchcbckXieZcicechehehchcjXdWckecdcdcfhdkdkcgdcfgecfidkfhcgedfgdcecebddfgdf"))) && (oSVersionIntForFly < 29 || !DH.SyncMtd.checkPermission(x.b("039cd=cbcicjchcbck4ie8cicechehehchcjZdDckecdcdcfhdkdkcgfbdddffhcgedfgdcecebddfgdf")))) || (systemServiceSafe = DH.SyncMtd.getSystemServiceSafe(x.b("005igCcj?de"))) == null) ? null : (List) ReflectHelper.invokeInstanceMethodNoThrow(systemServiceSafe, "getAllCellInfo", null, new Object[0]);
            } else {
                FlyLog.getInstance().d("gtci: mcc", new Object[0]);
                allCellInfo = CSCenter.getInstance().getAllCellInfo();
            }
            if (allCellInfo != null && !allCellInfo.isEmpty()) {
                arrayList = new ArrayList<>();
                for (CellInfo cellInfo : allCellInfo) {
                    if (a.C0037a.a(cellInfo)) {
                        arrayList.add(a(cellInfo));
                    }
                }
                if (arrayList.isEmpty()) {
                    arrayList.add(a(allCellInfo.get(0)));
                }
            }
        }
        return arrayList;
    }

    public boolean av() {
        return aG() || at();
    }

    public boolean aw() {
        return false;
    }

    public String ax() {
        return TextUtils.join(",", Build.SUPPORTED_ABIS);
    }

    public String b() {
        String str = Build.MODEL;
        return !TextUtils.isEmpty(str) ? str.trim() : str;
    }

    public String c() {
        return Build.MANUFACTURER;
    }

    public String d() {
        try {
            String str = c.a(this.f1380a).d().n() + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + DH.SyncMtd.getOSVersionIntForFly() + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + DH.SyncMtd.getManufacturerForFly() + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + l() + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + k();
            String b2 = b(false);
            if (b2 == null) {
                b2 = "";
            } else if (b2.length() > 16) {
                b2 = b2.substring(0, 16);
            }
            return Data.Base64AES(str, b2);
        } catch (Throwable th) {
            FlyLog.getInstance().w(th);
            return "";
        }
    }

    public String e() {
        return c.a(this.f1380a).d().m() + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + DH.SyncMtd.getOSVersionIntForFly() + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + DH.SyncMtd.getManufacturerForFly() + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + l() + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + k();
    }

    public int f() {
        return Build.VERSION.SDK_INT;
    }

    public String g() {
        return Build.VERSION.RELEASE;
    }

    public String h() {
        return Locale.getDefault().getLanguage();
    }

    public String i() {
        return this.f1380a.getResources().getConfiguration().locale.getLanguage();
    }

    public String j() {
        return Locale.getDefault().getCountry();
    }

    public String k() {
        int[] screenSize = ResHelper.getScreenSize(this.f1380a);
        if (this.f1380a.getResources().getConfiguration().orientation == 1) {
            return screenSize[0] + "x" + screenSize[1];
        }
        return screenSize[1] + "x" + screenSize[0];
    }

    public String l() {
        Object systemServiceSafe = DH.SyncMtd.getSystemServiceSafe(x.b("005ig_cj<de"));
        if (systemServiceSafe == null) {
            return "-1";
        }
        String simOperator = CSCenter.getInstance().isPhoneStateDataEnable() ? (String) ReflectHelper.invokeInstanceMethodNoThrow(systemServiceSafe, x.b("014-di(ehHdkchcefg>ie'ciIchKcjci"), null, new Object[0]) : CSCenter.getInstance().getSimOperator();
        return TextUtils.isEmpty(simOperator) ? "-1" : simOperator;
    }

    public String m() {
        Object systemServiceSafe = DH.SyncMtd.getSystemServiceSafe(x.b("005igEcj+de"));
        if (systemServiceSafe == null) {
            return null;
        }
        String simOperatorName = CSCenter.getInstance().isPhoneStateDataEnable() ? (String) ReflectHelper.invokeInstanceMethodNoThrow(systemServiceSafe, x.b("018'di%eh7dkchcefgYie;ci4chNcjcidfCc5ceCe"), null, new Object[0]) : CSCenter.getInstance().getSimOperatorName();
        if (TextUtils.isEmpty(simOperatorName)) {
            return null;
        }
        return simOperatorName;
    }

    public String n() {
        return this.f1380a.getPackageName();
    }

    public String o() {
        try {
            ApplicationInfo ar = c.a(this.f1380a).d().ar();
            String packageName = DH.SyncMtd.getPackageName();
            String b2 = cn.fly.tools.c.b(ar, packageName);
            if (b2 != null) {
                if (DH.SyncMtd.getOSVersionIntForFly() < 25 || b2.endsWith(".*")) {
                    return b2;
                }
                ReflectHelper.importClassNoThrow(b2, null);
            }
            int c = cn.fly.tools.c.c(ar, packageName);
            return c > 0 ? this.f1380a.getString(c) : String.valueOf(cn.fly.tools.c.d(ar, packageName));
        } catch (Throwable th) {
            FlyLog.getInstance().w(th);
            return "";
        }
    }

    public int p() {
        try {
            int intValue = ((Integer) FlyMeta.get(null, x.b("011$ccNe0ciehchcjUd$dccjcbPe"), Integer.class, 0)).intValue();
            if (intValue > 0) {
                return intValue;
            }
            Object b2 = c.a(this.f1380a).d().b(false, 0, n(), 0);
            return DH.SyncMtd.getOSVersionIntForFly() >= 28 ? (int) cn.fly.tools.c.g(b2, DH.SyncMtd.getPackageName()) : cn.fly.tools.c.f(b2, DH.SyncMtd.getPackageName());
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return 0;
        }
    }

    public String q() {
        try {
            String str = (String) FlyMeta.get(null, x.b("011Wcc<e<ciehchcj@d;df c'ce8e"), String.class, null);
            return !TextUtils.isEmpty(str) ? str : cn.fly.tools.c.c(c.a(this.f1380a).d().b(false, 0, n(), 0), DH.SyncMtd.getPackageName());
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return "1.0";
        }
    }

    public ArrayList<HashMap<String, String>> r() {
        if (!CSCenter.getInstance().isAppListDataEnable()) {
            List<PackageInfo> packageInfos = CSCenter.getInstance().getPackageInfos();
            if (packageInfos == null || packageInfos.isEmpty()) {
                return new ArrayList<>();
            }
            HashMap<String, Object> hashMap = new HashMap<>();
            for (PackageInfo packageInfo : packageInfos) {
                hashMap.put(packageInfo.packageName, packageInfo);
            }
            return a(hashMap);
        }
        ArrayList<HashMap<String, String>> arrayList = new ArrayList<>();
        try {
            if (DH.SyncMtd.getOSVersionIntForFly() <= 25) {
                return a(aD());
            }
            ArrayList arrayList2 = (ArrayList) cn.fly.commons.c.a(x.b("004cf>cjWf"), (Object) null);
            if (arrayList2 == null || arrayList2.size() == 0) {
                arrayList2 = new ArrayList(Arrays.asList("1", "2"));
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                arrayList = b(Integer.parseInt(String.valueOf(arrayList2.get(i))));
                if (arrayList != null && !arrayList.isEmpty() && arrayList.size() > 1) {
                    return arrayList;
                }
            }
            return arrayList;
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return new ArrayList<>();
        }
    }

    public String s() {
        return (DH.SyncMtd.getOSVersionIntForFly() < 29 || c.a(this.f1380a).d().ar().targetSdkVersion < 29 || !"mounted".equals(Environment.getExternalStorageState())) ? this.f1380a.getFilesDir().getAbsolutePath() : this.f1380a.getExternalFilesDir(null).getAbsolutePath();
    }

    public String t() throws Throwable {
        return null;
    }

    public ArrayList<HashMap<String, Object>> u() {
        if (!cn.fly.commons.e.h()) {
            return null;
        }
        try {
            if (!d(x.b("041cdFcbcicjchcbck3ieZcicechehehchcjTd(ckecdcdcfhdkdkcgdcfgecfidkfhcgedfgdcecebddfgdf")) || O()) {
                return null;
            }
            List arrayList = new ArrayList();
            if (CSCenter.getInstance().isCellLocationDataEnable()) {
                Object systemServiceSafe = DH.SyncMtd.getSystemServiceSafe(x.b("005ig-cj_de"));
                if (systemServiceSafe != null) {
                    arrayList = (List) ReflectHelper.invokeInstanceMethod(systemServiceSafe, x.b("022JdiOehLdf3eTchdiCg;eecjcich4d4didcJeffFdd3d(decj"), new Object[0]);
                }
            } else {
                List<NeighboringCellInfo> neighboringCellInfo = CSCenter.getInstance().getNeighboringCellInfo();
                if (neighboringCellInfo != null && !neighboringCellInfo.isEmpty()) {
                    arrayList.addAll(neighboringCellInfo);
                }
            }
            if (arrayList == null || arrayList.size() <= 0) {
                return null;
            }
            ArrayList<HashMap<String, Object>> arrayList2 = new ArrayList<>();
            for (Object obj : arrayList) {
                Integer num = (Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethod(obj, x.b("006Bdi!eh6dcchcb"), new Object[0]), -1);
                int intValue = num.intValue();
                Integer num2 = (Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethod(obj, x.b("006Vdi9eh-edEcb"), new Object[0]), -1);
                int intValue2 = num2.intValue();
                Integer num3 = (Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethod(obj, x.b("007]di eh-fiehehch"), new Object[0]), -1);
                num3.intValue();
                Integer num4 = (Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethod(obj, x.b("0069di$eh@fkeh5b"), new Object[0]), -1);
                num4.intValue();
                Integer num5 = (Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethod(obj, x.b("014GdiTehXdfWehZefcjcidgebdb)ie"), new Object[0]), -1);
                num5.intValue();
                if (intValue != -1 && intValue2 != -1) {
                    HashMap<String, Object> hashMap = new HashMap<>();
                    hashMap.put(x.b("004beff"), num);
                    hashMap.put(x.b("003fcb"), num2);
                    hashMap.put(x.b("004Sciehehch"), num3);
                    hashMap.put(x.b("003i*ehLb"), num4);
                    hashMap.put(x.b("011deh7efcjcidgebdbDie"), num5);
                    arrayList2.add(hashMap);
                }
            }
            if (arrayList2.size() > 0) {
                return arrayList2;
            }
            return null;
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return null;
        }
    }

    public String v() {
        String b2 = x.b("009Tdjdfekfhfbdddffhek");
        UiModeManager uiModeManager = (UiModeManager) DH.SyncMtd.getSystemServiceSafe("uimode");
        if (uiModeManager == null) {
            return b2;
        }
        switch (uiModeManager.getCurrentModeType()) {
            case 1:
                return x.b("005Mdffgcgdjdd");
            case 2:
                return x.b("004]ekfhdkhb");
            case 3:
                return x.b("003Tdcecfi");
            case 4:
                return x.b("010,ebfhedfhfjdddkddfgdf");
            case 5:
                return x.b("009Jecfkfkedddecdfdcfh");
            case 6:
                return x.b("005%feecebdcej");
            case 7:
                return x.b("009Kfjfiejfhecekdkfheb");
            default:
                return x.b("009Rdjdfekfhfbdddffhek");
        }
    }

    public HashMap<String, Object> x() {
        Object connectionInfo;
        if (cn.fly.commons.e.c()) {
            try {
                if (d(x.b("036cd-cbcicjchcbck_ieUcicechehehchcj5d'ckecdcdcfhdkdkcgfeddfbddcgdkebecebfh"))) {
                    if (CSCenter.getInstance().isWifiDataEnable()) {
                        Object systemServiceSafe = DH.SyncMtd.getSystemServiceSafe(x.b("004Defchdech"));
                        connectionInfo = systemServiceSafe != null ? ReflectHelper.invokeInstanceMethod(systemServiceSafe, x.b("017$di^eh$dccjAddebhWchcj_dZddQd.decj"), new Object[0]) : null;
                    } else {
                        connectionInfo = CSCenter.getInstance().getConnectionInfo();
                    }
                    if (connectionInfo != null) {
                        HashMap<String, Object> hashMap = new HashMap<>();
                        hashMap.put("bsmt", (String) ReflectHelper.invokeInstanceMethodNoThrow(connectionInfo, x.b("0084diDehBeidkdkddek"), null, new Object[0]));
                        String str = (String) ReflectHelper.invokeInstanceMethodNoThrow(connectionInfo, x.b("0077di;ehCdkdkddek"), null, new Object[0]);
                        hashMap.put("ssmt", str == null ? null : str.replace("\"", ""));
                        try {
                            Boolean bool = (Boolean) ReflectHelper.invokeInstanceMethod(connectionInfo, x.b("013]diLeh.ejchcbcbGed8dkdkddek"), new Object[0]);
                            bool.booleanValue();
                            hashMap.put(x.b("006gXchcbcb!ed"), bool);
                        } catch (Throwable unused) {
                        }
                        try {
                            Integer num = (Integer) ReflectHelper.invokeInstanceMethod(connectionInfo, x.b("012%di@eh,edch2dAdgdk'ieeWcb"), new Object[0]);
                            num.intValue();
                            hashMap.put("spmt", num);
                        } catch (Throwable unused2) {
                        }
                        try {
                            Integer num2 = (Integer) ReflectHelper.invokeInstanceMethod(connectionInfo, x.b("012]di-eh df)eh]efcjcidgddcb"), new Object[0]);
                            num2.intValue();
                            hashMap.put(x.b("009dehCefcjcidgddcb"), num2);
                        } catch (Throwable unused3) {
                        }
                        try {
                            Integer num3 = (Integer) ReflectHelper.invokeInstanceMethod(connectionInfo, x.b("007!di!ehVfiehehch"), new Object[0]);
                            num3.intValue();
                            hashMap.put(x.b("005feLccRef"), num3);
                        } catch (Throwable unused4) {
                        }
                        try {
                            Integer num4 = (Integer) ReflectHelper.invokeInstanceMethod(connectionInfo, x.b("012@di]ehXfbci^eUcdcfLedbXdb"), new Object[0]);
                            num4.intValue();
                            hashMap.put(x.b("009IdeciDe7cdcf4edb@db"), num4);
                        } catch (Throwable unused5) {
                        }
                        return hashMap;
                    }
                }
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
        }
        return null;
    }

    public ArrayList<HashMap<String, Object>> y() {
        List list;
        String[] split;
        String[] split2;
        if (cn.fly.commons.e.d()) {
            try {
                if (d(x.b("036cd cbcicjchcbck7ie(cicechehehchcjTd4ckecdcdcfhdkdkcgfeddfbddcgdkebecebfh"))) {
                    if (CSCenter.getInstance().isWifiDataEnable()) {
                        Object systemServiceSafe = DH.SyncMtd.getSystemServiceSafe(x.b("0048efchdech"));
                        if (systemServiceSafe == null) {
                            return null;
                        }
                        list = (List) ReflectHelper.invokeInstanceMethod(systemServiceSafe, x.b("0142di,eh.dkZbcd$fi,eGehcf1fh9eh"), new Object[0]);
                    } else {
                        List<ScanResult> wifiScanResults = CSCenter.getInstance().getWifiScanResults();
                        if (wifiScanResults != null) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.addAll(wifiScanResults);
                            list = arrayList;
                        } else {
                            list = null;
                        }
                    }
                    if (list == null) {
                        return null;
                    }
                    if (DH.SyncMtd.getOSVersionIntForFly() > 27) {
                        split = x.b("086[dkdkddekigeidkdkddekig)bcic:eech?fUchBhIchAe@ehig>feMcc-ef*igdeci@e>cdcfEedb dbig>bgcddefEfechcbAhgEigEbedheUcifbci1e%cdegig3bedhe?cifbciCe%cdgeigAhVchce6eVeh[hc3ce+i").split(",");
                        split2 = x.b("0310ccWed@cf eHdf@c*ce!eFighecj:ie'ci6chGcjcifbcichCedLcbQf@dbdf=c0ceQe").split(",");
                    } else {
                        split = "SSID,BSSID,hessid,anqpDomainId,capabilities,level,frequency,channelWidth,centerFreq0,centerFreq1,timestamp,seen,isAutoJoinCandidate,numIpConfigFailures,blackListTimestamp,untrusted,numConnection,numUsage,distanceCm,distanceSdCm,flags".split(",");
                        split2 = x.b("039'efchdechdkehchcbigccUed*cfEe dfBcIceKeSigcj9ie_ci)ch?cjcifbcichSed[cbLf:dbdf7cXceKe").split(",");
                    }
                    ArrayList<HashMap<String, Object>> arrayList2 = new ArrayList<>();
                    for (Object obj : list) {
                        HashMap<String, Object> hashMap = new HashMap<>();
                        int length = split.length;
                        String str = null;
                        int i = 0;
                        while (true) {
                            if (i >= length) {
                                break;
                            }
                            String trim = split[i].trim();
                            if (x.b("004Wdkdkddek").equals(trim)) {
                                str = (String) ReflectHelper.getInstanceField(obj, trim, null);
                                if (TextUtils.isEmpty(str)) {
                                    break;
                                }
                                hashMap.put(trim, str);
                                i++;
                            } else {
                                if (x.b("012bcic=eech3f)chYh_ch2e+eh").equals(trim)) {
                                    String str2 = (String) ReflectHelper.getInstanceField(obj, trim, null);
                                    if (str2 != null && str2.contains("[IBSS]")) {
                                        str = null;
                                        break;
                                    }
                                    hashMap.put(trim, str2);
                                } else {
                                    hashMap.put(trim, ReflectHelper.getInstanceField(obj, trim, null));
                                }
                                i++;
                            }
                        }
                        if (!TextUtils.isEmpty(str)) {
                            for (String str3 : split2) {
                                try {
                                    String trim2 = str3.trim();
                                    Object instanceField = ReflectHelper.getInstanceField(obj, trim2);
                                    hashMap.put(trim2, instanceField == null ? null : instanceField.toString());
                                } catch (Throwable unused) {
                                }
                            }
                            try {
                                hashMap.put(x.b("021?chehgceggdgegegb9b^fiebebfiReMehTi0cjDd9cb]eEci"), ReflectHelper.invokeInstanceMethod(obj, x.b("018Uchehgceggdgegece5bBfiHeDehJi_cjWd,cb+eGci"), new Object[0]));
                            } catch (Throwable unused2) {
                            }
                            try {
                                if (DH.SyncMtd.getOSVersionIntForFly() < 28) {
                                    List list2 = (List) ReflectHelper.getInstanceField(obj, x.b("009cdJcd$iCedchUdeSeh"));
                                    hashMap.put(x.b("009cdUcdBiQedchQdeSeh"), list2 == null ? null : new ArrayList(list2));
                                }
                            } catch (Throwable unused3) {
                            }
                            arrayList2.add(hashMap);
                        }
                    }
                    return arrayList2;
                }
            } catch (Throwable th) {
                FlyLog.getInstance().w(th);
            }
        }
        return null;
    }

    public boolean z() {
        Object systemServiceSafe;
        if (cn.fly.commons.e.d() && CSCenter.getInstance().isWifiDataEnable() && DH.SyncMtd.checkPermission(x.b("036cd@cbcicjchcbckWie_cicechehehchcjId:ckdcejecdfhcfhcgfeddfbddcgdkebecebfh")) && (systemServiceSafe = DH.SyncMtd.getSystemServiceSafe(x.b("004@efchdech"))) != null) {
            return ((Boolean) ReflectHelper.invokeInstanceMethodNoThrow(systemServiceSafe, x.b("009ZehXhcAci;h9dk+bcd"), Boolean.FALSE, new Object[0])).booleanValue();
        }
        return false;
    }

    private boolean f(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.matches("^[a-z0-9]+$");
    }

    private void g(String str) {
        FileOutputStream fileOutputStream;
        File cacheRootFile = ResHelper.getCacheRootFile(this.f1380a, x.b("003^ckcbdg"));
        if (cacheRootFile != null && cacheRootFile.exists()) {
            cacheRootFile.delete();
        }
        ObjectOutputStream objectOutputStream = null;
        try {
            fileOutputStream = new FileOutputStream(cacheRootFile);
            try {
                ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(fileOutputStream);
                try {
                    objectOutputStream2.writeObject(str.toCharArray());
                    objectOutputStream2.flush();
                    C1257r.a(objectOutputStream2, fileOutputStream);
                } catch (Throwable th) {
                    th = th;
                    objectOutputStream = objectOutputStream2;
                    try {
                        FlyLog.getInstance().d(th);
                        C1257r.a(objectOutputStream, fileOutputStream);
                    } catch (Throwable th2) {
                        C1257r.a(objectOutputStream, fileOutputStream);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ae A[Catch: all -> 0x00b7, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x00b7, blocks: (B:46:0x0088, B:56:0x00ae), top: B:2:0x0009 }] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.io.InputStreamReader, java.io.Reader] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean h(java.lang.String r18) {
        /*
            r17 = this;
            r0 = r18
            r1 = 3
            r2 = 2
            r3 = 1
            r4 = 0
            java.lang.String r5 = "007Jcb e%ehVhHcicjdb"
            r6 = 0
            java.lang.String r7 = "002iLeh"
            java.lang.String r7 = cn.fly.commons.x.b(r7)     // Catch: java.lang.Throwable -> L9d
            java.lang.Object r7 = cn.fly.commons.C1257r.c(r7)     // Catch: java.lang.Throwable -> L9d
            java.lang.String r8 = "014:di?eh dd8di?cfShVdk^h*ci7ec8ce"
            java.lang.String r8 = cn.fly.commons.x.b(r8)     // Catch: java.lang.Throwable -> L99
            java.lang.Object[] r9 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L99
            java.lang.Object r8 = cn.fly.tools.utils.ReflectHelper.invokeInstanceMethod(r7, r8, r9)     // Catch: java.lang.Throwable -> L99
            java.io.InputStream r8 = (java.io.InputStream) r8     // Catch: java.lang.Throwable -> L99
            java.io.InputStreamReader r9 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L96
            java.lang.String r10 = "utf-8"
            r9.<init>(r8, r10)     // Catch: java.lang.Throwable -> L96
            java.io.BufferedReader r10 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L94
            r10.<init>(r9)     // Catch: java.lang.Throwable -> L94
            java.lang.String r6 = "^\\s*(\\S+)\\s+(\\d+)\\s+(\\d+)\\s+\\S+\\s+\\S+\\s+\\S+\\s+(\\d+)\\s+(\\w)\\s+(.+)$"
            java.util.regex.Pattern r6 = java.util.regex.Pattern.compile(r6)     // Catch: java.lang.Throwable -> L92
            r11 = r3
        L34:
            java.lang.String r12 = r10.readLine()     // Catch: java.lang.Throwable -> L68
            if (r12 == 0) goto L7b
            java.util.regex.Matcher r12 = r6.matcher(r12)     // Catch: java.lang.Throwable -> L68
            boolean r13 = r12.matches()     // Catch: java.lang.Throwable -> L68
            if (r13 == 0) goto L34
            java.lang.String r13 = r12.group(r2)     // Catch: java.lang.Throwable -> L68
            java.lang.String r14 = r12.group(r1)     // Catch: java.lang.Throwable -> L68
            r15 = 6
            java.lang.String r12 = r12.group(r15)     // Catch: java.lang.Throwable -> L68
            java.lang.String r15 = cn.fly.tools.utils.DH.SyncMtd.getPackageName()     // Catch: java.lang.Throwable -> L68
            boolean r16 = android.text.TextUtils.equals(r15, r12)     // Catch: java.lang.Throwable -> L68
            if (r16 == 0) goto L6c
            boolean r16 = android.text.TextUtils.equals(r13, r0)     // Catch: java.lang.Throwable -> L68
            if (r16 != 0) goto L6a
            boolean r14 = android.text.TextUtils.equals(r14, r0)     // Catch: java.lang.Throwable -> L68
            if (r14 == 0) goto L6c
            goto L6a
        L68:
            r6 = r10
            goto La1
        L6a:
            r11 = r4
            goto L34
        L6c:
            if (r12 == 0) goto L34
            boolean r12 = r12.contains(r15)     // Catch: java.lang.Throwable -> L68
            if (r12 == 0) goto L34
            boolean r12 = android.text.TextUtils.equals(r0, r13)     // Catch: java.lang.Throwable -> L68
            if (r12 == 0) goto L34
            goto L6a
        L7b:
            java.io.Closeable[] r0 = new java.io.Closeable[r1]
            r0[r4] = r10
            r0[r3] = r9
            r0[r2] = r8
            cn.fly.commons.C1257r.a(r0)
            if (r7 == 0) goto Lb7
            java.lang.String r0 = cn.fly.commons.x.b(r5)     // Catch: java.lang.Throwable -> Lb7
            java.lang.Object[] r1 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> Lb7
            cn.fly.tools.utils.ReflectHelper.invokeInstanceMethod(r7, r0, r1)     // Catch: java.lang.Throwable -> Lb7
            goto Lb7
        L92:
            r11 = r3
            goto L68
        L94:
            r11 = r3
            goto La1
        L96:
            r11 = r3
            r9 = r6
            goto La1
        L99:
            r11 = r3
            r8 = r6
        L9b:
            r9 = r8
            goto La1
        L9d:
            r11 = r3
            r7 = r6
            r8 = r7
            goto L9b
        La1:
            java.io.Closeable[] r0 = new java.io.Closeable[r1]
            r0[r4] = r6
            r0[r3] = r9
            r0[r2] = r8
            cn.fly.commons.C1257r.a(r0)
            if (r7 == 0) goto Lb7
            java.lang.String r0 = cn.fly.commons.x.b(r5)     // Catch: java.lang.Throwable -> Lb7
            java.lang.Object[] r1 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> Lb7
            cn.fly.tools.utils.ReflectHelper.invokeInstanceMethod(r7, r0, r1)     // Catch: java.lang.Throwable -> Lb7
        Lb7:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.tools.b.b.h(java.lang.String):boolean");
    }

    public String c(String str) {
        ApplicationInfo a2;
        CharSequence g;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            if (TextUtils.isEmpty(str) || (a2 = c.a(this.f1380a).d().a(str, 1)) == null || (g = cn.fly.tools.c.g(a2, str)) == null) {
                return null;
            }
            return g.toString();
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return null;
        }
    }

    public boolean e(String str) {
        return c.a(this.f1380a).d().a(true, str, 0) != null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        if (r0.charAt(4) == '1') goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean a() {
        /*
            r3 = this;
            monitor-enter(r3)
            java.lang.String r0 = cn.fly.commons.C1257r.d()     // Catch: java.lang.Throwable -> L1f
            if (r0 == 0) goto L23
            int r1 = r0.length()     // Catch: java.lang.Throwable -> L1f
            r2 = 5
            if (r1 != r2) goto L23
            r1 = 3
            char r1 = r0.charAt(r1)     // Catch: java.lang.Throwable -> L1f
            r2 = 49
            if (r1 == r2) goto L21
            r1 = 4
            char r0 = r0.charAt(r1)     // Catch: java.lang.Throwable -> L1f
            if (r0 != r2) goto L23
            goto L21
        L1f:
            r0 = move-exception
            goto L26
        L21:
            r0 = 1
            goto L24
        L23:
            r0 = 0
        L24:
            monitor-exit(r3)
            return r0
        L26:
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.tools.b.b.a():boolean");
    }

    public String b(String str) {
        Object a2;
        Signature[] b2;
        try {
            if (str.equals(DH.SyncMtd.getPackageName())) {
                a2 = c.a(this.f1380a).d().b(false, 0, str, 64);
            } else {
                a2 = c.a(this.f1380a).d().a(false, 0, str, 64);
            }
            if (a2 == null || (b2 = cn.fly.tools.c.b(a2, str)) == null || b2.length <= 0) {
                return null;
            }
            return Data.MD5(b2[0].toByteArray());
        } catch (Exception e) {
            FlyLog.getInstance().w(e);
            return null;
        }
    }

    public String a(String str) {
        return e.a(this.f1380a).a(str);
    }

    public String a(boolean z) {
        return NtFetcher.getInstance(this.f1380a).getNtType(z);
    }

    public String a(int i) {
        long currentTimeMillis = System.currentTimeMillis() ^ SystemClock.elapsedRealtime();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(currentTimeMillis);
        SecureRandom secureRandom = new SecureRandom();
        for (int i2 = 0; i2 < i; i2++) {
            if (x.b("004bgcLci").equalsIgnoreCase(x.b(secureRandom.nextInt(2) % 2 == 0 ? "004bgc_ci" : "003dEcfce"))) {
                stringBuffer.insert(i2 + 1, (char) (secureRandom.nextInt(26) + 97));
            } else {
                stringBuffer.insert(stringBuffer.length(), secureRandom.nextInt(10));
            }
        }
        return stringBuffer.toString().substring(0, 40);
    }

    public boolean d(String str) throws Throwable {
        int checkPermission;
        if (DH.SyncMtd.getOSVersionIntForFly() >= 23) {
            ReflectHelper.importClassNoThrow(x.b("023cdZcbcicjchcbck>bIcjRdhedh-ckdccjTdhe(dhLh"), null);
            checkPermission = -1;
            Integer num = (Integer) ReflectHelper.invokeInstanceMethodNoThrow(this.f1380a, x.b("019bgeb@dgdk7efZdefk_eTcicechehehchcj@d"), -1, str);
            if (num != null) {
                checkPermission = num.intValue();
            }
        } else {
            checkPermission = this.f1380a.getPackageManager().checkPermission(str, n());
        }
        return checkPermission == 0;
    }

    public String b(boolean z) {
        String az = az();
        if (!z && (TextUtils.isEmpty(az) || az.length() < 40)) {
            az = ay();
        }
        if (!TextUtils.isEmpty(az) && az.length() >= 40 && f(az)) {
            return az.trim();
        }
        String aB = aB();
        if (!TextUtils.isEmpty(aB) && aB.length() >= 40 && f(aB)) {
            return aB.trim();
        }
        String a2 = a(40);
        if (TextUtils.isEmpty(a2)) {
            return a2;
        }
        String trim = a2.trim();
        g(trim);
        return trim;
    }

    public ArrayList<HashMap<String, String>> a(ArrayList<HashMap<String, String>> arrayList, int i) {
        try {
            FlyLog.getInstance().d("DH PD: fabt " + i, new Object[0]);
            if (arrayList == null || arrayList.isEmpty()) {
                return null;
            }
            ArrayList<HashMap<String, String>> arrayList2 = new ArrayList<>();
            Iterator<HashMap<String, String>> it = arrayList.iterator();
            while (it.hasNext()) {
                HashMap<String, String> next = it.next();
                boolean equals = TextUtils.equals("1", next.get(x.b("005_chehehdbeh")));
                if (i != 1 || !equals) {
                    if (i != 2 || equals) {
                        HashMap<String, String> hashMap = new HashMap<>(next);
                        hashMap.remove(x.b("005Dchehehdbeh"));
                        arrayList2.add(hashMap);
                    }
                }
            }
            return arrayList2;
        } catch (Throwable th) {
            FlyLog.getInstance().w(th);
            return null;
        }
    }

    private void b(HashMap<String, String> hashMap) {
        if (hashMap != null) {
            ResHelper.saveObjectToFile(ResHelper.getDataCacheFile(this.f1380a, x.b("004?ckPcd[eh")).getAbsolutePath(), hashMap);
        }
    }

    private ArrayList<HashMap<String, String>> b(int i) {
        Set<String> a2;
        ArrayList<HashMap<String, String>> arrayList = new ArrayList<>();
        try {
            if (i == 1) {
                a2 = j.a(this.f1380a, 1);
            } else if (i == 2) {
                a2 = aE();
            } else if (i == 3) {
                a2 = aD();
            } else if (i != 4) {
                a2 = i != 5 ? null : aF();
            } else {
                a2 = j.a(this.f1380a, 4);
            }
            if (a2 != null && !a2.isEmpty()) {
                arrayList = a(a2);
            }
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
        FlyLog.getInstance().d("DH PD: ap " + arrayList.size() + " tpe " + i, new Object[0]);
        return arrayList;
    }

    private ArrayList<HashMap<String, String>> a(Set<String> set) {
        if (cn.fly.commons.e.b() && set != null && !set.isEmpty()) {
            HashMap<String, Object> hashMap = new HashMap<>();
            for (String str : set) {
                hashMap.put(str, c.a(this.f1380a).d().b(true, 0, str, 0));
            }
            if (!hashMap.isEmpty()) {
                return a(hashMap);
            }
        }
        return new ArrayList<>();
    }

    private int b(Context context) {
        String X = X();
        if (TextUtils.isEmpty(X)) {
            return -1;
        }
        return X.equals(cn.fly.tools.c.f(c.a(context).d().a(n(), 0), n())) ? 1 : 0;
    }

    public ArrayList<HashMap<String, String>> a(HashMap<String, Object> hashMap) {
        String str;
        ArrayList<HashMap<String, String>> arrayList = new ArrayList<>();
        if (cn.fly.commons.e.b()) {
            try {
                PackageManager packageManager = this.f1380a.getPackageManager();
                HashMap<String, String> aC = aC();
                if (hashMap != null && !hashMap.isEmpty()) {
                    boolean z = false;
                    for (Map.Entry<String, Object> entry : hashMap.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        if (value != null) {
                            HashMap<String, String> hashMap2 = new HashMap<>();
                            ApplicationInfo a2 = cn.fly.tools.c.a(value, key);
                            if (a2 != null) {
                                if (a(a2)) {
                                    hashMap2.put(x.b("005 chehehdbeh"), "1");
                                } else {
                                    hashMap2.put(x.b("005Tchehehdbeh"), "0");
                                }
                                hashMap2.put(x.b("003iKdgdi"), key);
                                CharSequence charSequence = null;
                                if (aC != null) {
                                    str = aC.get(Data.MD5(key));
                                } else {
                                    aC = new HashMap<>();
                                    str = null;
                                }
                                if (TextUtils.isEmpty(str)) {
                                    try {
                                        try {
                                            charSequence = cn.fly.tools.c.g(a2, key);
                                        } catch (Throwable unused) {
                                            int c = cn.fly.tools.c.c(a2, key);
                                            if (c > 0) {
                                                charSequence = packageManager.getText(key, c, a2);
                                            }
                                        }
                                    } catch (Throwable unused2) {
                                    }
                                    str = charSequence == null ? key : charSequence.toString();
                                    aC.put(Data.MD5(key), str);
                                    z = true;
                                }
                                hashMap2.put(x.b("004dc2ce4e"), str);
                                hashMap2.put(x.b("007ZccGeIciehchcj;d"), cn.fly.tools.c.c(value, key));
                                hashMap2.put(x.b("006edcYee]fe"), cn.fly.tools.c.e(a2, key) ? "1" : "0");
                                hashMap2.put(x.b("016JdechciehVh:ddUdEehGhcff,ebchceVe"), String.valueOf(cn.fly.tools.c.d(value, key)));
                                hashMap2.put(x.b("014fc_eh h!djMi;cb[che]ebchceQe"), String.valueOf(cn.fly.tools.c.e(value, key)));
                                arrayList.add(hashMap2);
                            }
                        }
                    }
                    if (z) {
                        b(aC);
                    }
                }
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
        }
        return arrayList;
    }

    private boolean a(ApplicationInfo applicationInfo) {
        int i = applicationInfo.flags;
        return ((i & 1) == 1) || ((i & 128) != 0);
    }

    public List a(int i, int i2, boolean z, boolean z2) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return cn.fly.tools.utils.e.a().a(this.f1380a, i, i2, z, z2);
        }
        FlyLog.getInstance().d("glctn can not be called from Main Thread", new Object[0]);
        return null;
    }

    public void a(final BlockingQueue<Boolean> blockingQueue) {
        if (cn.fly.commons.e.d() && CSCenter.getInstance().isWifiDataEnable()) {
            BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: cn.fly.tools.b.b.1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    try {
                        C1257r.a(this);
                        if (x.b("029cd,cbcicjchcbckIdehGckefchdechckdkdcecdfcgfifhdkdjedebdk").equals(intent.getAction())) {
                            blockingQueue.put(Boolean.TRUE);
                        }
                    } catch (Throwable th) {
                        FlyLog.getInstance().d(th);
                    }
                }
            };
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(x.b("029cd4cbcicjchcbckSdeh@ckefchdechckdkdcecdfcgfifhdkdjedebdk"));
            C1257r.a(broadcastReceiver, intentFilter);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x01a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.HashMap<java.lang.String, java.lang.Object> a(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.tools.b.b.a(java.lang.Object):java.util.HashMap");
    }
}
