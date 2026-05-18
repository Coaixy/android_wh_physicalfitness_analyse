package cn.fly.verify;

import android.text.TextUtils;
import cn.fly.tools.utils.HashonHelper;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static Boolean f1594a;
    private static byte[] b;
    private static ArrayList<HashMap<String, Object>> c;
    private static ExecutorService d = Executors.newSingleThreadExecutor();

    private static ArrayList<HashMap<String, Object>> e() {
        try {
            String d2 = cn.fly.verify.util.f.d();
            if (TextUtils.isEmpty(d2)) {
                return null;
            }
            String[] split = d2.split("&&");
            if (split.length != 2) {
                cn.fly.verify.util.f.a((String) null);
                return null;
            }
            String str = split[0];
            return (ArrayList) HashonHelper.fromJson(cn.fly.verify.util.c.b(cn.fly.verify.util.h.b(str), split[1]).trim(), ArrayList.class);
        } catch (Throwable th) {
            e.a().a(th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean f() {
        Boolean bool;
        if (f1594a == null) {
            File file = new File(cn.fly.verify.util.a.c().getFilesDir(), ".preverfy_xhs");
            if (file.exists()) {
                bool = Boolean.FALSE;
            } else {
                try {
                    file.createNewFile();
                } catch (IOException unused) {
                }
                bool = Boolean.TRUE;
            }
            f1594a = bool;
        }
        return f1594a.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void g() {
        if (c == null) {
            ArrayList<HashMap<String, Object>> e = e();
            c = e;
            if (e == null) {
                c = new ArrayList<>();
            }
        }
    }

    private static byte[] h() {
        if (b == null) {
            try {
                b = cn.fly.verify.util.c.a();
            } catch (Throwable th) {
                e.a().a(th);
            }
        }
        return b;
    }

    public static void a() {
        d.execute(new Runnable() { // from class: cn.fly.verify.c.1
            @Override // java.lang.Runnable
            public void run() {
                List list;
                try {
                    int m = ah.a().m();
                    if (m != 1) {
                        e.a().a("cancel upload, logSwitch: " + m);
                        return;
                    }
                    c.g();
                    if (c.c.isEmpty()) {
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    int size = c.c.size();
                    e.a().a("upload check total size: " + size);
                    if (size > 100) {
                        list = c.c.subList(size - 101, size - 1);
                    } else {
                        list = c.c;
                    }
                    arrayList.addAll(list);
                    HashMap<String, Object> hashMap = new HashMap<>();
                    hashMap.put("list", arrayList);
                    try {
                        i.a(false).a(hashMap, h.a(4) + "api/log");
                        if (size > 100) {
                            c.c.removeAll(arrayList);
                            c.c(c.c);
                            e.a().a("upload size: " + arrayList.size() + ", remain size: " + c.c.size());
                        } else {
                            ArrayList unused = c.c = null;
                            cn.fly.verify.util.f.a((String) null);
                        }
                    } catch (Throwable th) {
                        e.a().a(th);
                    }
                } catch (Throwable th2) {
                    e.a().a(th2);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static HashMap<String, Object> b(b bVar, boolean z) {
        bVar.a(z);
        return g.a().a(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(ArrayList<HashMap<String, Object>> arrayList) {
        try {
            String fromObject = HashonHelper.fromObject(arrayList);
            if (TextUtils.isEmpty(fromObject)) {
                return;
            }
            String[] a2 = cn.fly.verify.util.c.a(h(), fromObject);
            cn.fly.verify.util.f.a(a2[0] + "&&" + a2[1]);
        } catch (Throwable th) {
            e.a().a(th);
            cn.fly.verify.util.f.a((String) null);
        }
    }

    public static void a(final b bVar) {
        d.execute(new Runnable() { // from class: cn.fly.verify.c.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    HashMap<String, Object> hashMap = new HashMap<>();
                    ArrayList arrayList = new ArrayList();
                    HashMap b2 = c.b(b.this, c.f());
                    if (b2 != null && !b2.isEmpty()) {
                        arrayList.add(b2);
                    }
                    hashMap.put("list", arrayList);
                    try {
                        i.a(false).a(hashMap, h.a(4) + "api/log");
                        e.a().a("forceUploadLog: " + b.this.c() + "," + b.this.d());
                    } catch (Throwable th) {
                        e.a().a(th);
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    public static void b(final b bVar) {
        d.execute(new Runnable() { // from class: cn.fly.verify.c.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (cn.fly.verify.util.f.e()) {
                        e.a().a("del log");
                        c.a(new d(f.LOG).c("delLog"));
                    }
                    if (ah.a().m() != -1) {
                        c.g();
                        HashMap b2 = c.b(b.this, c.f());
                        if (b2 != null && !b2.isEmpty()) {
                            c.c.add(b2);
                        }
                        c.c(c.c);
                    }
                } catch (Throwable th) {
                    e.a().a(th);
                }
            }
        });
    }
}
