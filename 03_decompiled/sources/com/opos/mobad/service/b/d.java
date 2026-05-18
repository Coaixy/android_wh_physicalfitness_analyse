package com.opos.mobad.service.b;

import android.content.Context;
import android.text.TextUtils;
import com.opos.cmn.i.a;
import com.opos.mobad.d.a.a;
import com.opos.mobad.j;
import com.opos.mobad.s;
import com.sensetime.stmobile.STMobileHumanActionNative;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private Context f8662a;
    private f b;
    private com.opos.cmn.i.a c;
    private volatile List<a.b> d;
    private volatile Map<Integer, a.b> e;
    private a f;

    /* renamed from: com.opos.mobad.service.b.d$1, reason: invalid class name */
    public class AnonymousClass1 implements a.b {
        public AnonymousClass1() {
        }

        @Override // com.opos.cmn.i.a.b
        public void a(final a.InterfaceC0869a interfaceC0869a) {
            final List list = d.this.d;
            final Map map = d.this.e;
            if (list != null && list.size() > 0) {
                com.opos.cmn.an.f.a.b("Dynamic-Loader", "start to load action");
                com.opos.cmn.an.j.b.c(new Runnable() { // from class: com.opos.mobad.service.b.d.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            com.opos.mobad.f.e.a().a(list, new a.InterfaceC0930a() { // from class: com.opos.mobad.service.b.d.1.1.1
                                @Override // com.opos.mobad.d.a.a.InterfaceC0930a
                                public void a() {
                                    com.opos.cmn.an.f.a.b("Dynamic-Loader", "FileLoader onComplete");
                                    RunnableC09601 runnableC09601 = RunnableC09601.this;
                                    d.this.b((Map<Integer, a.b>) map);
                                    a.InterfaceC0869a interfaceC0869a2 = interfaceC0869a;
                                    if (interfaceC0869a2 != null) {
                                        interfaceC0869a2.a();
                                    }
                                }

                                @Override // com.opos.mobad.d.a.a.InterfaceC0930a
                                public void a(String str) {
                                }

                                @Override // com.opos.mobad.d.a.a.InterfaceC0930a
                                public void a(String str, int i) {
                                    com.opos.cmn.an.f.a.b("Dynamic-Loader", "FileLoader info =", Integer.valueOf(i), str);
                                }
                            }, j.a(f.a(d.this.f8662a)));
                        } catch (Exception e) {
                            com.opos.cmn.an.f.a.d("Dynamic-Loader", "", e);
                        }
                    }
                });
            } else {
                com.opos.cmn.an.f.a.b("Dynamic-Loader", "load action but empty load info");
                if (interfaceC0869a != null) {
                    interfaceC0869a.b();
                }
            }
        }
    }

    public interface a {
        void a(String str, int i);
    }

    public d(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f8662a = applicationContext;
        this.b = new f(applicationContext);
        this.c = new com.opos.cmn.i.a(new AnonymousClass1(), Integer.MAX_VALUE, 10000);
    }

    private void b(int i, String str) {
        com.opos.cmn.an.f.a.c("Dynamic-Loader", i + " onSetZipPath:" + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        b.a().b(i, str);
    }

    private Map<Integer, a.b> c(Map<Integer, String> map) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        if (map != null && !map.isEmpty()) {
            int i = 0;
            for (Integer num : map.keySet()) {
                int intValue = num.intValue();
                if (i >= 10) {
                    break;
                }
                String str = map.get(num);
                if (!TextUtils.isEmpty(str)) {
                    if (a(str)) {
                        File a2 = f.a(this.f8662a, this.b.b(str));
                        if (a2 != null) {
                            c(intValue, a2.getAbsolutePath());
                        }
                    } else {
                        concurrentHashMap.put(num, new a.b(str, "", ".dynamic"));
                        i++;
                    }
                }
            }
            com.opos.cmn.an.f.a.a("Dynamic-Loader", "load info list =", concurrentHashMap);
        }
        return concurrentHashMap;
    }

    public void a(int i, String str) {
        if (TextUtils.isEmpty(str)) {
            com.opos.cmn.an.f.a.b("Dynamic-Loader", "no need load template empty url = " + str);
            return;
        }
        if (a(str)) {
            return;
        }
        com.opos.cmn.an.f.a.b("Dynamic-Loader", "loadMaterial url = " + str);
        ArrayList arrayList = new ArrayList();
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        a.b bVar = new a.b(str, "", ".dynamic");
        arrayList.add(bVar);
        concurrentHashMap.put(Integer.valueOf(i), bVar);
        this.d = arrayList;
        this.e = concurrentHashMap;
        this.c.a();
    }

    public static void a(Context context) {
        try {
            String a2 = f.a(context);
            j a3 = j.a(a2);
            if (a3 != null) {
                try {
                    try {
                        if (s.a(a3, 6, 70)) {
                            c.a(new File(a2), j.b(a2));
                            File file = new File(f.b(context));
                            c.a(file);
                            c.a(file, STMobileHumanActionNative.ST_MOBILE_BODY_CONTOUR, 20);
                        }
                    } catch (Exception e) {
                        com.opos.cmn.an.f.a.a("Dynamic-Loader", "", (Throwable) e);
                        if (a3 == null) {
                            return;
                        }
                    }
                } catch (Throwable th) {
                    if (a3 != null) {
                        a3.b();
                    }
                    throw th;
                }
            }
            if (a3 == null) {
                return;
            }
            a3.b();
        } catch (Exception e2) {
            com.opos.cmn.an.f.a.a("Dynamic-Loader", "", (Throwable) e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Map<Integer, a.b> map) {
        String str;
        a aVar;
        for (final Integer num : map.keySet()) {
            a.b bVar = map.get(num);
            com.opos.cmn.an.f.a.c("Dynamic-Loader", "unzip url:" + bVar.f8191a);
            if (!TextUtils.isEmpty(bVar.f8191a)) {
                String b = this.b.b(bVar.f8191a);
                com.opos.cmn.an.f.a.c("Dynamic-Loader", "filePath:" + b);
                if (TextUtils.isEmpty(b)) {
                    str = "prepare failed!zipPath or destPath is empty!";
                } else {
                    File file = new File(b);
                    if (file.exists()) {
                        com.opos.cmn.an.f.a.c("Dynamic-Loader", "unzipFile:" + b);
                        b(num.intValue(), b);
                        int a2 = e.a(this.f8662a, b, new com.opos.mobad.service.i.a<String>() { // from class: com.opos.mobad.service.b.d.2
                            @Override // com.opos.mobad.service.i.a
                            public void a(String str2) {
                                com.opos.cmn.an.f.a.c("Dynamic-Loader", "unzipFileSync callback:" + str2);
                                d.this.c(num.intValue(), str2);
                            }
                        });
                        com.opos.cmn.an.f.a.c("Dynamic-Loader", "unzipFileSync:" + a2);
                        if (a2 != 0 && (aVar = this.f) != null) {
                            aVar.a(bVar.f8191a, a2);
                        }
                        if (file.exists()) {
                            try {
                                file.delete();
                            } catch (Exception e) {
                                com.opos.cmn.an.f.a.a("Dynamic-Loader", "", (Throwable) e);
                            }
                        }
                    } else {
                        str = "prepare failed!zipPath not exist";
                    }
                }
                com.opos.cmn.an.f.a.c("Dynamic-Loader", str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(int i, String str) {
        com.opos.cmn.an.f.a.c("Dynamic-Loader", i + " onSetUnZipPath:" + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        b.a().a(i, str);
    }

    public void a(a aVar) {
        this.f = aVar;
    }

    public void a(Map<Integer, String> map) {
        if (map == null || map.isEmpty()) {
            com.opos.cmn.an.f.a.b("Dynamic-Loader", "loadMaterialList fail ");
            return;
        }
        this.e = c(map);
        this.d = new ArrayList();
        Iterator<a.b> it = this.e.values().iterator();
        while (it.hasNext()) {
            this.d.add(it.next());
        }
        if (this.d == null || this.d.size() < 0) {
            return;
        }
        this.c.a();
    }

    public boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File a2 = f.a(this.f8662a, this.b.b(str));
        if (a2 == null) {
            com.opos.cmn.an.f.a.a("Dynamic-Loader", "check file exit but not exit: " + str);
            return false;
        }
        if (a2.exists()) {
            com.opos.cmn.an.f.a.b("Dynamic-Loader", "check file exit: ", str, a2.getAbsolutePath());
            return true;
        }
        com.opos.cmn.an.f.a.b("Dynamic-Loader", "check file exit but not exit: " + str + ", file =" + a2.getAbsolutePath());
        return false;
    }
}
