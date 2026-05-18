package com.opos.mobad.f;

import android.content.Context;
import android.text.TextUtils;
import com.opos.mobad.d.a;
import com.opos.mobad.d.a.a;
import com.opos.mobad.s;
import com.tianmu.http.constant.HttpConstant;
import java.io.Closeable;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import okio.Buffer;
import okio.BufferedSource;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class e implements com.opos.mobad.d.a, com.opos.mobad.d.a.a {

    /* renamed from: a, reason: collision with root package name */
    private static volatile e f8234a;
    private Context b;
    private d c;

    private e() {
    }

    public void b(String str, String str2, int i, int i2, a.InterfaceC0929a interfaceC0929a) {
        if (this.b != null) {
            this.c.b(str, str2, i, i2, interfaceC0929a);
        } else if (interfaceC0929a != null) {
            interfaceC0929a.a(2, null);
        }
    }

    public static e a() {
        e eVar;
        e eVar2 = f8234a;
        if (eVar2 != null) {
            return eVar2;
        }
        synchronized (e.class) {
            try {
                eVar = f8234a;
                if (eVar == null) {
                    eVar = new e();
                    f8234a = eVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    private <T extends a.b> void b(List<T> list, final a.InterfaceC0930a interfaceC0930a, final com.opos.mobad.d.a.b bVar) {
        final CountDownLatch countDownLatch = new CountDownLatch(list.size());
        final Set synchronizedSet = Collections.synchronizedSet(new HashSet());
        if (bVar != null && !s.a(bVar, 6, 70)) {
            if (bVar != null) {
                bVar.b();
            }
            if (interfaceC0930a != null) {
                interfaceC0930a.a();
                return;
            }
            return;
        }
        int i = 0;
        while (i < list.size()) {
            final T t = list.get(i);
            final boolean z = i == list.size() - 1;
            com.opos.cmn.an.j.b.c(new Runnable() { // from class: com.opos.mobad.f.e.1
                @Override // java.lang.Runnable
                public void run() {
                    a.b bVar2 = t;
                    if (bVar2 != null) {
                        if (synchronizedSet.contains(bVar2.f8191a)) {
                            com.opos.cmn.an.f.a.b("fLoader", "url repeat:" + t.f8191a);
                        } else {
                            synchronizedSet.add(t.f8191a);
                            a.InterfaceC0930a interfaceC0930a2 = interfaceC0930a;
                            if (interfaceC0930a2 != null) {
                                interfaceC0930a2.a(t.f8191a);
                            }
                            d dVar = e.this.c;
                            a.b bVar3 = t;
                            if (dVar.a(bVar3.f8191a, bVar3.b, bVar3.c)) {
                                a.InterfaceC0930a interfaceC0930a3 = interfaceC0930a;
                                if (interfaceC0930a3 != null) {
                                    interfaceC0930a3.a(t.f8191a, 1);
                                }
                            } else {
                                e eVar = e.this;
                                a.b bVar4 = t;
                                eVar.a(bVar4.f8191a, bVar4.b, bVar4.c, interfaceC0930a);
                            }
                        }
                    }
                    countDownLatch.countDown();
                    if (z) {
                        com.opos.cmn.an.f.a.b("fLoader", "wait for complete");
                        try {
                            try {
                                countDownLatch.await(5000L, TimeUnit.MILLISECONDS);
                            } catch (Exception e) {
                                com.opos.cmn.an.f.a.b("fLoader", "wait time out ", e);
                            }
                            a.InterfaceC0930a interfaceC0930a4 = interfaceC0930a;
                            if (interfaceC0930a4 != null) {
                                interfaceC0930a4.a();
                            }
                        } finally {
                            com.opos.mobad.d.a.b bVar5 = bVar;
                            if (bVar5 != null) {
                                bVar5.b();
                            }
                        }
                    }
                }
            });
            i++;
        }
    }

    private boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(HttpConstant.HTTPS) || str.startsWith("http://");
    }

    public void a(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        this.c = new d(applicationContext);
    }

    private void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e) {
                com.opos.cmn.an.f.a.b("fLoader", "close", e);
            }
        }
    }

    @Override // com.opos.mobad.d.a
    public void a(String str, String str2, int i, int i2, a.InterfaceC0929a interfaceC0929a) {
        if (this.b == null) {
            if (interfaceC0929a != null) {
                interfaceC0929a.a(2, null);
            }
        } else if (b(str)) {
            this.c.b(str, str2, i, i2, interfaceC0929a);
        } else {
            this.c.a(str, str2, i, i2, interfaceC0929a);
        }
    }

    @Override // com.opos.mobad.d.a
    public void a(String str, String str2, a.InterfaceC0929a interfaceC0929a) {
        if (this.b == null) {
            if (interfaceC0929a != null) {
                interfaceC0929a.a(2, null);
            }
        } else if (b(str)) {
            this.c.b(str, str2, interfaceC0929a);
        } else {
            this.c.a(str, str2, interfaceC0929a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(java.lang.String r18, java.lang.String r19, java.lang.String r20, com.opos.mobad.d.a.a.InterfaceC0930a r21) {
        /*
            Method dump skipped, instructions count: 449
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.f.e.a(java.lang.String, java.lang.String, java.lang.String, com.opos.mobad.d.a.a$a):void");
    }

    private void a(String str, String str2, String str3, BufferedSource bufferedSource, Buffer buffer, a.InterfaceC0930a interfaceC0930a) {
        int i;
        int a2 = buffer == null ? this.c.a(str, bufferedSource, str2, str3) : this.c.a(str, bufferedSource, buffer, str2, str3);
        if (a2 == 0) {
            if (interfaceC0930a == null) {
                return;
            } else {
                i = 0;
            }
        } else if (a2 == 1) {
            if (interfaceC0930a == null) {
                return;
            } else {
                i = 2;
            }
        } else if (interfaceC0930a == null) {
            return;
        } else {
            i = 3;
        }
        interfaceC0930a.a(str, i);
    }

    public <T extends a.b> void a(List<T> list, a.InterfaceC0930a interfaceC0930a) {
        a(list, interfaceC0930a, (com.opos.mobad.d.a.b) null);
    }

    public <T extends a.b> void a(List<T> list, a.InterfaceC0930a interfaceC0930a, com.opos.mobad.d.a.b bVar) {
        if (this.b != null && list != null && list.size() > 0) {
            b(list, interfaceC0930a, bVar);
        } else if (interfaceC0930a != null) {
            interfaceC0930a.a();
        }
    }

    public boolean a(String str) {
        return this.c.a(str);
    }
}
