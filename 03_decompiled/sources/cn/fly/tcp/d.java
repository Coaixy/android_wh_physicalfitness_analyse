package cn.fly.tcp;

import cn.fly.FlySDK;
import cn.fly.commons.ac;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.i;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private static a f1315a;

    public static void a() {
        ac.f1180a.execute(new i() { // from class: cn.fly.tcp.d.1
            @Override // cn.fly.tools.utils.i
            public void a() throws Throwable {
                boolean isInMainProcess = DH.SyncMtd.isInMainProcess();
                cn.fly.tcp.a.c.a().b("TpEntrance init, main p: " + isInMainProcess);
                if (isInMainProcess && !FlySDK.isForb()) {
                    b.a().b();
                    if (d.f1315a == null) {
                        synchronized (d.class) {
                            try {
                                if (d.f1315a == null) {
                                    a unused = d.f1315a = new a();
                                }
                            } finally {
                            }
                        }
                    }
                    d.f1315a.a();
                }
            }
        });
    }
}
