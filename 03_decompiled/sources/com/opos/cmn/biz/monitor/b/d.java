package com.opos.cmn.biz.monitor.b;

import android.content.Context;
import android.os.Handler;
import com.opos.cmn.biz.monitor.b.a;
import com.opos.cmn.biz.monitor.b.c;
import com.opos.cmn.func.a.a.d;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class d implements a {
    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] b(com.opos.cmn.func.a.a.e eVar, String str) {
        if (com.opos.cmn.biz.monitor.e.a(str) && eVar != null && 200 == eVar.f7407a && eVar.d > 0 && eVar.c != null) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[1024];
                do {
                    int read = eVar.c.read(bArr);
                    if (-1 == read) {
                        return byteArrayOutputStream.toByteArray();
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                } while (byteArrayOutputStream.size() <= 8192);
                return null;
            } catch (Throwable th) {
                com.opos.cmn.an.f.a.d("DefaultRequestResolver", "getResponseBytes error,url" + str, th);
            }
        }
        return null;
    }

    @Override // com.opos.cmn.biz.monitor.b.a
    public void a(final Context context, final b bVar, final a.InterfaceC0848a interfaceC0848a) {
        final Handler handler = new Handler(context.getMainLooper());
        com.opos.cmn.an.j.b.a().execute(new Runnable() { // from class: com.opos.cmn.biz.monitor.b.d.1
            @Override // java.lang.Runnable
            public void run() {
                com.opos.cmn.func.a.a.e eVar = null;
                final c a2 = null;
                com.opos.cmn.func.a.a.e eVar2 = null;
                try {
                    try {
                        Map<String, String> c = bVar.c();
                        if (c == null) {
                            c = new HashMap<>();
                        }
                        c.put("Route-Data", com.opos.cmn.biz.a.e.a(context));
                        com.opos.cmn.func.a.a.d a3 = new d.a().a(bVar.d()).a(c).a(bVar.b()).b(bVar.a()).a();
                        com.opos.cmn.an.f.a.b("DefaultRequestResolver", "netRequest is = " + a3 + ". url = " + a3.b);
                        com.opos.cmn.func.a.a.e a4 = com.opos.cmn.func.a.a.b.a().a(context, a3);
                        if (a4 != null) {
                            try {
                                a2 = new c.a(a4.f7407a).a(a4.e).a(d.b(a4, bVar.a())).a();
                            } catch (Exception e) {
                                e = e;
                                eVar = a4;
                                com.opos.cmn.an.f.a.d("DefaultRequestResolver", "resolve fail," + e.toString());
                                handler.post(new Runnable() { // from class: com.opos.cmn.biz.monitor.b.d.1.2
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        interfaceC0848a.a();
                                    }
                                });
                                if (eVar != null) {
                                    eVar.a();
                                    return;
                                }
                                return;
                            } catch (Throwable th) {
                                th = th;
                                eVar2 = a4;
                                if (eVar2 != null) {
                                    eVar2.a();
                                }
                                throw th;
                            }
                        }
                        com.opos.cmn.an.f.a.b("DefaultRequestResolver", "response is = " + a2);
                        handler.post(new Runnable() { // from class: com.opos.cmn.biz.monitor.b.d.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                c cVar = a2;
                                if (cVar != null) {
                                    interfaceC0848a.a(cVar);
                                } else {
                                    interfaceC0848a.a();
                                }
                            }
                        });
                        if (a4 != null) {
                            a4.a();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            }
        });
    }
}
