package cn.fly.commons;

import android.os.Message;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.utils.ResHelper;
import com.huawei.openalliance.ad.views.PPSLabelView;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.UnknownHostException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private static final String f1259a = m.a("004Kfnfehk2i");
    private static h b;
    private NetCommunicator c;
    private String f;
    private SimpleDateFormat d = new SimpleDateFormat(m.a("0251gegegegejmjejejmfefekhhmhm$mWfhfhHm!hkhkfngngngnkhif"));
    private HashMap<String, Object> e = new HashMap<>();
    private String g = m.a("008@hkhhflfjIgf*fh:h");
    private Runnable h = new cn.fly.tools.utils.i() { // from class: cn.fly.commons.h.1
        @Override // cn.fly.tools.utils.i
        public void a() {
            if (c.d()) {
                h.this.b();
            }
        }
    };

    private h() {
        this.f = null;
        this.f = UUID.randomUUID().toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        boolean z;
        File[] listFiles;
        if (this.e.size() > 0) {
            z = a(this.e);
            if (!z) {
                c(this.e);
            }
            this.e.clear();
        } else {
            z = true;
        }
        if (z) {
            File d = d();
            if (!d.exists() || !d.isDirectory() || (listFiles = d.listFiles()) == null || listFiles.length <= 0) {
                return;
            }
            for (File file : listFiles) {
                if (a((HashMap<String, Object>) ResHelper.readObjectFromFile(file.getAbsolutePath())) && !file.delete()) {
                    file.delete();
                }
            }
        }
    }

    private void c() {
        if (this.c == null) {
            this.c = new NetCommunicator(1024, "ab0a0a6473d1891d388773574764b239d4ad80cb2fd3a83d81d03901c1548c13fee7c9692c326e6682b239d4c5d0021d1b607642c47ec29f10b0602908c3e6c9", "23c3c8cb41c47dd288cc7f4c218fbc7c839a34e0a0d1b2130e87b7914936b120a2d6570ee7ac66282328d50f2acfd82f2259957c89baea32547758db05de9cd7c6822304c8e45742f24bbbe41c1e12f09e18c6fab4d078065f2e5aaed94c900c66e8bbf8a120eefa7bd1fb52114d529250084f5f6f369ed4ce9645978dd30c51");
        }
    }

    private File d() {
        return new File(ResHelper.getDataCache(FlySDK.getContext()), f1259a);
    }

    public static synchronized h a() {
        h hVar;
        synchronized (h.class) {
            try {
                if (b == null) {
                    b = new h();
                }
                hVar = b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return hVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0061 A[Catch: all -> 0x0013, LOOP:0: B:15:0x005b->B:17:0x0061, LOOP_END, TryCatch #0 {all -> 0x0013, blocks: (B:3:0x0002, B:5:0x000c, B:8:0x001b, B:10:0x003b, B:12:0x0041, B:14:0x0044, B:15:0x005b, B:17:0x0061, B:19:0x007d, B:23:0x0015), top: B:2:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void c(java.util.HashMap<java.lang.String, java.lang.Object> r7) {
        /*
            r6 = this;
            java.lang.String r0 = "_"
            java.io.File r1 = r6.d()     // Catch: java.lang.Throwable -> L13
            boolean r2 = r1.exists()     // Catch: java.lang.Throwable -> L13
            if (r2 == 0) goto L15
            boolean r2 = r1.isDirectory()     // Catch: java.lang.Throwable -> L13
            if (r2 != 0) goto L1b
            goto L15
        L13:
            r7 = move-exception
            goto L85
        L15:
            r1.delete()     // Catch: java.lang.Throwable -> L13
            r1.mkdirs()     // Catch: java.lang.Throwable -> L13
        L1b:
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L13
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L13
            r3.<init>()     // Catch: java.lang.Throwable -> L13
            java.lang.String r4 = cn.fly.commons.h.f1259a     // Catch: java.lang.Throwable -> L13
            r3.append(r4)     // Catch: java.lang.Throwable -> L13
            r3.append(r0)     // Catch: java.lang.Throwable -> L13
            r5 = 0
            r3.append(r5)     // Catch: java.lang.Throwable -> L13
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L13
            r2.<init>(r1, r3)     // Catch: java.lang.Throwable -> L13
            boolean r3 = r2.exists()     // Catch: java.lang.Throwable -> L13
            if (r3 == 0) goto L7d
            java.io.File[] r3 = r1.listFiles()     // Catch: java.lang.Throwable -> L13
            if (r3 == 0) goto L7d
            int r3 = r3.length     // Catch: java.lang.Throwable -> L13
            if (r3 <= 0) goto L7d
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L13
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L13
            r3.<init>()     // Catch: java.lang.Throwable -> L13
            r3.append(r4)     // Catch: java.lang.Throwable -> L13
            r3.append(r0)     // Catch: java.lang.Throwable -> L13
            r3.append(r5)     // Catch: java.lang.Throwable -> L13
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L13
            r2.<init>(r1, r3)     // Catch: java.lang.Throwable -> L13
        L5b:
            boolean r3 = r2.exists()     // Catch: java.lang.Throwable -> L13
            if (r3 == 0) goto L7d
            int r5 = r5 + 1
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L13
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L13
            r3.<init>()     // Catch: java.lang.Throwable -> L13
            java.lang.String r4 = cn.fly.commons.h.f1259a     // Catch: java.lang.Throwable -> L13
            r3.append(r4)     // Catch: java.lang.Throwable -> L13
            r3.append(r0)     // Catch: java.lang.Throwable -> L13
            r3.append(r5)     // Catch: java.lang.Throwable -> L13
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L13
            r2.<init>(r1, r3)     // Catch: java.lang.Throwable -> L13
            goto L5b
        L7d:
            java.lang.String r0 = r2.getPath()     // Catch: java.lang.Throwable -> L13
            cn.fly.tools.utils.ResHelper.saveObjectToFile(r0, r7)     // Catch: java.lang.Throwable -> L13
            goto L8c
        L85:
            cn.fly.tools.log.NLog r0 = cn.fly.tools.FlyLog.getInstance()
            r0.d(r7)
        L8c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.commons.h.c(java.util.HashMap):void");
    }

    public synchronized void a(int i, int i2, Throwable th, String str) {
        a(i, i2, th, null, str);
    }

    public synchronized void a(int i, int i2, String str, String str2) {
        a(i, i2, null, str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private synchronized void a(int i, int i2, Throwable th, String str, String str2) {
        try {
            if (th == null) {
                FlyLog.getInstance().d(str, new Object[0]);
            } else {
                FlyLog.getInstance().d(th);
            }
            if (f.a()) {
                return;
            }
            final Message message = new Message();
            message.what = 1;
            message.arg1 = 1;
            Long valueOf = Long.valueOf(System.currentTimeMillis());
            if (th == null) {
                th = str;
            }
            message.obj = new Object[]{valueOf, th, Integer.valueOf(i), Integer.valueOf(i2), str2};
            ac.b.execute(new cn.fly.tools.utils.i() { // from class: cn.fly.commons.h.2
                @Override // cn.fly.tools.utils.i
                public void a() {
                    h.this.a(message);
                }
            });
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private boolean b(HashMap<String, Object> hashMap) throws Throwable {
        if (hashMap == null || hashMap.isEmpty()) {
            return true;
        }
        HashMap<String, Object> e = q.e();
        e.put(m.a("006hPflflfmflhk"), hashMap);
        c();
        HashMap hashMap2 = (HashMap) this.c.requestWithoutEncode(false, NetCommunicator.getCommonDefaultHeaders(), e, j.a().a("dtc") + "/v2/sdrl", true);
        return hashMap2 == null || hashMap2.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Message message) {
        String valueOf;
        if (this.e.size() > 10) {
            c(this.e);
            this.e.clear();
        }
        Object[] objArr = (Object[]) message.obj;
        this.e.put(m.a("002Yhkfe"), this.f);
        ArrayList arrayList = (ArrayList) this.e.get(m.a("004i:fkhkTk"));
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        HashMap hashMap = new HashMap();
        hashMap.put(m.a("002ek"), objArr[0]);
        Object obj = objArr[1];
        if (obj instanceof Throwable) {
            valueOf = a((Throwable) obj);
        } else {
            valueOf = String.valueOf(obj);
        }
        if (!TextUtils.isEmpty(valueOf)) {
            valueOf = valueOf.replaceAll("\r\n\t", PPSLabelView.Code).replaceAll("\n\t", PPSLabelView.Code).replaceAll("\n", PPSLabelView.Code);
        }
        hashMap.put(m.a("002Kfhgl"), "[" + this.d.format(objArr[0]) + "][" + objArr[2] + "][" + objArr[3] + "][" + objArr[4] + "] " + valueOf);
        hashMap.put(m.a("002hk"), objArr[2]);
        hashMap.put(m.a("002l6fm"), objArr[3]);
        hashMap.put(this.g, objArr[4]);
        arrayList.add(hashMap);
        this.e.put(m.a("004i0fkhk3k"), arrayList);
        if (f.a()) {
            return;
        }
        ac.b.execute(this.h);
    }

    private boolean a(HashMap<String, Object> hashMap) {
        try {
            return b(hashMap);
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            try {
                return b(hashMap);
            } catch (Throwable th2) {
                FlyLog.getInstance().d(th2);
                return false;
            }
        }
    }

    private String a(Throwable th) {
        if (th == null) {
            return "";
        }
        Throwable th2 = th;
        while (true) {
            StringWriter stringWriter = null;
            if (th2 != null) {
                try {
                    if (th2 instanceof UnknownHostException) {
                        C1257r.a(null);
                        return "";
                    }
                    th2 = th2.getCause();
                } catch (Throwable th3) {
                    th = th3;
                }
            } else {
                StringWriter stringWriter2 = new StringWriter();
                try {
                    PrintWriter printWriter = new PrintWriter(stringWriter2);
                    th.printStackTrace(printWriter);
                    printWriter.flush();
                    String stringWriter3 = stringWriter2.toString();
                    C1257r.a(stringWriter2);
                    return stringWriter3;
                } catch (Throwable th4) {
                    th = th4;
                    stringWriter = stringWriter2;
                }
            }
            th = th3;
            try {
                if (th instanceof OutOfMemoryError) {
                    String a2 = m.a("023XglXhkAgn!kfeQgjheflWfeh.gn@kEflfk'gEglkhfmfmfh");
                    C1257r.a(stringWriter);
                    return a2;
                }
                String message = th.getMessage();
                C1257r.a(stringWriter);
                return message;
            } catch (Throwable th5) {
                C1257r.a(stringWriter);
                throw th5;
            }
        }
    }
}
