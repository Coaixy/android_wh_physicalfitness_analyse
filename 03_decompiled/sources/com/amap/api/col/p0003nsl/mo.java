package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class mo {

    /* renamed from: a, reason: collision with root package name */
    private static volatile b f2978a = b.Unknow;
    private static volatile d b = d.Unknow;
    private static volatile String c = "";
    private static volatile String d = "";
    private static volatile long e = -1;
    private static volatile a f = a.Unknow;
    private static volatile long g = -1;
    private static volatile String h = "";
    private static volatile String i = "";
    private static volatile long j = 0;
    private static volatile long k = 0;
    private static volatile boolean l = false;
    private static volatile boolean m = true;

    public enum a {
        Unknow(-1),
        NotAgree(0),
        DidAgree(1);

        private int d;

        a(int i) {
            this.d = i;
        }

        public final int a() {
            return this.d;
        }

        public static a a(int i) {
            a aVar = NotAgree;
            if (i == aVar.a()) {
                return aVar;
            }
            a aVar2 = DidAgree;
            return i == aVar2.a() ? aVar2 : Unknow;
        }
    }

    public enum b {
        Unknow(-1),
        NotContain(0),
        DidContain(1);

        private int d;

        b(int i) {
            this.d = i;
        }

        public final int a() {
            return this.d;
        }

        public static b a(int i) {
            b bVar = NotContain;
            if (i == bVar.a()) {
                return bVar;
            }
            b bVar2 = DidContain;
            return i == bVar2.a() ? bVar2 : Unknow;
        }
    }

    public enum c {
        SuccessCode(0),
        ShowUnknowCode(555570),
        ShowNoShowCode(555571),
        InfoUnknowCode(555572),
        InfoNotContainCode(555573),
        AgreeUnknowCode(555574),
        AgreeNotAgreeCode(555575),
        InvaildUserKeyCode(10001),
        IllegalArgument(20001);

        private final int j;

        c(int i) {
            this.j = i;
        }

        public final int a() {
            return this.j;
        }
    }

    public enum d {
        Unknow(-1),
        NotShow(0),
        DidShow(1);

        private int d;

        d(int i) {
            this.d = i;
        }

        public final int a() {
            return this.d;
        }

        public static d a(int i) {
            d dVar = NotShow;
            if (i == dVar.a()) {
                return dVar;
            }
            d dVar2 = DidShow;
            return i == dVar2.a() ? dVar2 : Unknow;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(Context context, JSONObject jSONObject) {
        try {
            oc ocVar = new oc();
            ocVar.b = context;
            ocVar.f3046a = jSONObject;
            new ot();
            pb a2 = ot.a(ocVar);
            if (a2 == null) {
                return false;
            }
            JSONObject jSONObject2 = new JSONObject(ms.a(a2.f3083a));
            if (jSONObject2.has("status")) {
                return jSONObject2.getInt("status") == 1;
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void d(Context context) {
        synchronized (mo.class) {
            if (context == null) {
                return;
            }
            if (!l) {
                e(context);
                l = true;
            }
            try {
                oi.a(context, "AMap.privacy.data", "AMap.privacy.data", String.format("%d&%d&%d&%s&%s&%d&%d&%s&%s&%d&%d", Integer.valueOf(f2978a.a()), Integer.valueOf(b.a()), Long.valueOf(e), c, d, Integer.valueOf(f.a()), Long.valueOf(g), h, i, Long.valueOf(j), Long.valueOf(k)));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    private static void e(Context context) {
        String str;
        if (context == null) {
            return;
        }
        try {
            str = oi.a(context, "AMap.privacy.data", "AMap.privacy.data");
        } catch (Throwable th) {
            th.printStackTrace();
            str = null;
        }
        if (str == null) {
            return;
        }
        String[] split = str.split("&");
        if (split.length != 11) {
            return;
        }
        try {
            f2978a = b.a(Integer.parseInt(split[0]));
            b = d.a(Integer.parseInt(split[1]));
            e = Long.parseLong(split[2]);
            d = split[3];
            d = split[4];
            f = a.a(Integer.parseInt(split[5]));
            g = Long.parseLong(split[6]);
            h = split[7];
            i = split[8];
            j = Long.parseLong(split[9]);
            k = Long.parseLong(split[10]);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String f(Context context) {
        return context.getFilesDir().getAbsolutePath() + "/AMap/Privacy/Upload";
    }

    private static String g(Context context) {
        return context.getFilesDir().getAbsolutePath() + "/AMap/Privacy/Reload";
    }

    public static void a(Context context, boolean z, boolean z2, mr mrVar) {
        d dVar;
        b bVar;
        if (z2) {
            dVar = d.DidShow;
        } else {
            dVar = d.NotShow;
        }
        if (z) {
            bVar = b.DidContain;
        } else {
            bVar = b.NotContain;
        }
        a(context, dVar, bVar, mrVar);
    }

    private static synchronized void a(Context context, d dVar, b bVar, mr mrVar) {
        synchronized (mo.class) {
            if (context == null || mrVar == null) {
                return;
            }
            try {
                if (!l) {
                    e(context);
                    l = true;
                }
                Boolean bool = Boolean.FALSE;
                if (dVar != b) {
                    bool = Boolean.TRUE;
                    b = dVar;
                }
                if (bVar != f2978a) {
                    bool = Boolean.TRUE;
                    f2978a = bVar;
                }
                if (bool.booleanValue()) {
                    c = mrVar.a();
                    d = mrVar.b();
                    long currentTimeMillis = System.currentTimeMillis();
                    e = currentTimeMillis;
                    j = currentTimeMillis;
                    d(context);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(long j2) {
        return String.format("%d-%s", Long.valueOf(j2), "privacy.data");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ArrayList<File> b(String str) {
        ArrayList<File> arrayList = new ArrayList<>();
        if (str != null && str.length() != 0) {
            File file = new File(str);
            if (!file.exists()) {
                return arrayList;
            }
            File[] listFiles = file.listFiles();
            for (File file2 : listFiles) {
                if (file2.isFile()) {
                    arrayList.add(file2);
                }
            }
        }
        return arrayList;
    }

    public static /* synthetic */ void b(Context context) {
        try {
            Iterator<File> it = b(g(context)).iterator();
            while (it.hasNext()) {
                File next = it.next();
                try {
                    String name = next.getName();
                    if (!name.endsWith("-privacy.data")) {
                        next.delete();
                    } else {
                        String[] split = name.split("-");
                        if (split == null && split.length != 2) {
                            next.delete();
                        } else if (Long.parseLong(split[0]) <= 0) {
                            next.delete();
                        } else {
                            FileInputStream fileInputStream = new FileInputStream(next);
                            byte[] bArr = new byte[fileInputStream.available()];
                            fileInputStream.read(bArr);
                            if (b(context, new JSONObject(new String(oi.b(context, bArr))))) {
                                next.delete();
                            }
                        }
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static void a(Context context, boolean z, mr mrVar) {
        a aVar;
        if (z) {
            aVar = a.DidAgree;
        } else {
            aVar = a.NotAgree;
        }
        a(context, aVar, mrVar);
    }

    private static synchronized void a(Context context, a aVar, mr mrVar) {
        synchronized (mo.class) {
            if (context == null || mrVar == null) {
                return;
            }
            try {
                if (!l) {
                    e(context);
                    l = true;
                }
                if (aVar != f) {
                    f = aVar;
                    h = mrVar.a();
                    i = mrVar.b();
                    long currentTimeMillis = System.currentTimeMillis();
                    g = currentTimeMillis;
                    j = currentTimeMillis;
                    d(context);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized mp a(final Context context, mr mrVar) {
        boolean z;
        synchronized (mo.class) {
            try {
                if (context != null && mrVar != null) {
                    if (!l) {
                        e(context);
                        l = true;
                    }
                    mp mpVar = null;
                    if (b != d.DidShow) {
                        if (b == d.Unknow) {
                            mpVar = new mp(c.ShowUnknowCode, mrVar);
                        } else if (b == d.NotShow) {
                            mpVar = new mp(c.ShowNoShowCode, mrVar);
                        }
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z && f2978a != b.DidContain) {
                        if (f2978a == b.Unknow) {
                            mpVar = new mp(c.InfoUnknowCode, mrVar);
                        } else if (f2978a == b.NotContain) {
                            mpVar = new mp(c.InfoNotContainCode, mrVar);
                        }
                        z = false;
                    }
                    if (z && f != a.DidAgree) {
                        if (f == a.Unknow) {
                            mpVar = new mp(c.AgreeUnknowCode, mrVar);
                        } else if (f == a.NotAgree) {
                            mpVar = new mp(c.AgreeNotAgreeCode, mrVar);
                        }
                        z = false;
                    }
                    if (k != j) {
                        final long j2 = j;
                        k = j;
                        try {
                            final JSONObject jSONObject = new JSONObject();
                            jSONObject.put("privacyInfo", f2978a.a());
                            jSONObject.put("privacyShow", b.a());
                            jSONObject.put("showTime", e);
                            jSONObject.put("show2SDK", c);
                            jSONObject.put("show2SDKVer", d);
                            jSONObject.put("privacyAgree", f.a());
                            jSONObject.put("agreeTime", g);
                            jSONObject.put("agree2SDK", h);
                            jSONObject.put("agree2SDKVer", i);
                            final boolean z2 = m;
                            qc.a().b(new qd() { // from class: com.amap.api.col.3nsl.mo.2
                                @Override // com.amap.api.col.p0003nsl.qd
                                public final void runTask() {
                                    if (z2) {
                                        Iterator it = mo.b(mo.f(context)).iterator();
                                        while (it.hasNext()) {
                                            mo.a(context, ((File) it.next()).getName());
                                        }
                                    }
                                    mo.d(context);
                                    mo.a(context, jSONObject, j2);
                                    boolean b2 = mo.b(context, jSONObject);
                                    if (b2) {
                                        mo.b(context, mo.b(j2));
                                    }
                                    if (z2) {
                                        mo.b(context);
                                    }
                                    if (b2) {
                                        return;
                                    }
                                    mo.a(context, mo.b(j2));
                                }
                            });
                        } catch (Throwable unused) {
                        }
                    } else if (m) {
                        qc.a().b(new qd() { // from class: com.amap.api.col.3nsl.mo.1
                            @Override // com.amap.api.col.p0003nsl.qd
                            public final void runTask() {
                                Iterator it = mo.b(mo.f(context)).iterator();
                                while (it.hasNext()) {
                                    mo.a(context, ((File) it.next()).getName());
                                }
                                mo.b(context);
                            }
                        });
                    }
                    m = false;
                    String f2 = mf.f(context);
                    if (f2 == null || f2.length() <= 0) {
                        mpVar = new mp(c.InvaildUserKeyCode, mrVar);
                        Log.e(mrVar.a(), String.format("获取apikey失败：\nerrorCode : %d\n原因：%s", Integer.valueOf(mpVar.f2985a.a()), mpVar.b));
                    }
                    if (z) {
                        mpVar = new mp(c.SuccessCode, mrVar);
                    } else {
                        Log.e(mrVar.a(), String.format("隐私合规校验失败：\nerrorCode : %d\n原因：%s", Integer.valueOf(mpVar.f2985a.a()), mpVar.b));
                    }
                    return mpVar;
                }
                return new mp(c.IllegalArgument, mrVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void b(Context context, String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        try {
            File file = new File(f(context) + "/" + str);
            if (file.exists()) {
                file.delete();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static /* synthetic */ void a(Context context, String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        try {
            File file = new File(f(context) + "/" + str);
            if (file.exists()) {
                File file2 = new File(g(context) + "/" + str);
                if (!file2.getParentFile().exists()) {
                    file2.getParentFile().mkdirs();
                }
                file.renameTo(file2);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static /* synthetic */ void a(Context context, JSONObject jSONObject, long j2) {
        byte[] a2;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            a2 = oi.a(context, jSONObject.toString().getBytes());
            String b2 = b(j2);
            File file = new File(f(context) + "/" + b2);
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            fileOutputStream = new FileOutputStream(file);
        } catch (Throwable th) {
            th = th;
        }
        try {
            fileOutputStream.write(a2);
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        } catch (Throwable th3) {
            fileOutputStream2 = fileOutputStream;
            th = th3;
            try {
                th.printStackTrace();
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (Throwable th4) {
                        th4.printStackTrace();
                    }
                }
            } catch (Throwable th5) {
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (Throwable th6) {
                        th6.printStackTrace();
                    }
                }
                throw th5;
            }
        }
    }
}
