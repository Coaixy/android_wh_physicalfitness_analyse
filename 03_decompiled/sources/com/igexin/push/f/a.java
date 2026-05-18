package com.igexin.push.f;

import com.igexin.push.core.n;
import com.igexin.push.extension.mod.PushTaskBean;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a implements com.igexin.push.f.b.c {
    private static final long b = 360000;
    private static a c = null;
    private static String d = "CheckCondition";

    /* renamed from: a, reason: collision with root package name */
    private long f6261a = 0;

    public static a a() {
        if (c == null) {
            synchronized (a.class) {
                try {
                    if (c == null) {
                        c = new a();
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public static void c() {
        n a2 = n.a();
        com.igexin.c.a.c.a.a("PushMessageExecutor|--------checkConditionStatus the pushMessageMap from db because log gkt...", new Object[0]);
        try {
            if (com.igexin.push.g.c.a(System.currentTimeMillis())) {
                com.igexin.c.a.c.a.b("PushMessageExecutor", "message in silent time , ignored...");
                return;
            }
            if (a2.d()) {
                return;
            }
            for (Map.Entry<String, PushTaskBean> entry : com.igexin.push.core.e.ah.entrySet()) {
                try {
                    entry.getKey();
                    PushTaskBean value = entry.getValue();
                    if (value != null && value.getStatus() == com.igexin.push.core.b.af) {
                        String taskId = value.getTaskId();
                        Map<String, String> conditionMap = value.getConditionMap();
                        if (conditionMap == null) {
                            return;
                        }
                        if (a2.a(conditionMap, taskId, value)) {
                            n.a(taskId, value.getMessageId());
                        }
                    }
                } catch (Exception e) {
                    com.igexin.c.a.c.a.a(e);
                    com.igexin.c.a.c.a.a("PushMessageExecutor|" + e.toString(), new Object[0]);
                }
            }
        } catch (Exception e2) {
            com.igexin.c.a.c.a.a(e2);
            com.igexin.c.a.c.a.a("PushMessageExecutor|" + e2.toString(), new Object[0]);
        }
    }

    private static boolean e() {
        long currentTimeMillis = System.currentTimeMillis();
        long j = com.igexin.push.core.e.S;
        if (j <= 0) {
            com.igexin.push.core.e.S = currentTimeMillis - 60000;
            return true;
        }
        if (currentTimeMillis - j <= 60000) {
            return false;
        }
        com.igexin.push.core.e.S = currentTimeMillis;
        return true;
    }

    @Override // com.igexin.push.f.b.c
    public final void b() {
        com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new com.igexin.push.b.d() { // from class: com.igexin.push.f.a.1
            @Override // com.igexin.push.b.d
            public final void a_() throws Exception {
                n.a().c();
            }
        }, false, true);
    }

    @Override // com.igexin.push.f.b.c
    public final boolean d() {
        return System.currentTimeMillis() - this.f6261a > b;
    }

    @Override // com.igexin.push.f.b.c
    public final void a(long j) {
        this.f6261a = j;
    }

    public final void a(boolean z) {
        if (!z || e()) {
            b();
        }
    }
}
