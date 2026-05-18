package com.igexin.push.f;

import android.database.Cursor;
import com.igexin.push.core.b.k;
import com.igexin.push.core.d;
import com.igexin.push.core.n;
import com.igexin.push.extension.mod.PushMessageInterface;
import com.igexin.push.extension.mod.PushTaskBean;
import java.util.PriorityQueue;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class e implements com.igexin.push.f.b.c {
    private static volatile e c;

    /* renamed from: a, reason: collision with root package name */
    public String f6278a = "ReDisplayTask";
    public volatile long b = 0;

    public static e a() {
        if (c == null) {
            synchronized (e.class) {
                try {
                    if (c == null) {
                        c = new e();
                    }
                } finally {
                }
            }
        }
        return c;
    }

    private void c() {
        Cursor cursor = null;
        try {
            cursor = d.a.f6125a.i.a("message", new String[0], "status = '1' and notify_status = '1' and redisplay_freq != '0' and redisplay_num <= redisplay_freq  order by expect_redisplay_time asc limit 1");
            if (cursor != null && cursor.getCount() == 1 && cursor.moveToFirst()) {
                this.b = cursor.getLong(cursor.getColumnIndex("expect_redisplay_time"));
            } else {
                this.b = Long.MAX_VALUE;
            }
            System.currentTimeMillis();
        } catch (Throwable th) {
            try {
                com.igexin.c.a.c.a.a(th);
                com.igexin.c.a.c.a.b(this.f6278a, " get next redisplay message fail" + th.toString());
                if (cursor != null) {
                    cursor.close();
                }
            } finally {
                if (cursor != null) {
                    cursor.close();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0087, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0084, code lost:
    
        if (r1 == null) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.PriorityQueue<com.igexin.push.core.b.k> e() {
        /*
            r10 = this;
            java.util.PriorityQueue r0 = new java.util.PriorityQueue
            r0.<init>()
            r1 = 0
            com.igexin.push.core.d r2 = com.igexin.push.core.d.a.a()     // Catch: java.lang.Throwable -> L62
            com.igexin.push.b.b r2 = r2.i     // Catch: java.lang.Throwable -> L62
            java.lang.String r3 = "message"
            r4 = 0
            java.lang.String[] r4 = new java.lang.String[r4]     // Catch: java.lang.Throwable -> L62
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L62
            java.lang.String r6 = "status = '1' and notify_status = '1' and redisplay_freq != '0' and redisplay_num <= redisplay_freq and expect_redisplay_time <= "
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L62
            long r6 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L62
            r8 = 1000(0x3e8, double:4.94E-321)
            long r6 = r6 / r8
            r5.append(r6)     // Catch: java.lang.Throwable -> L62
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L62
            android.database.Cursor r1 = r2.a(r3, r4, r5)     // Catch: java.lang.Throwable -> L62
            if (r1 == 0) goto L64
        L2c:
            boolean r2 = r1.moveToNext()     // Catch: java.lang.Throwable -> L62
            if (r2 == 0) goto L64
            java.lang.String r2 = "msgextra"
            int r2 = r1.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L62
            byte[] r2 = r1.getBlob(r2)     // Catch: java.lang.Throwable -> L62
            java.lang.String r3 = "expect_redisplay_time"
            int r3 = r1.getColumnIndex(r3)     // Catch: java.lang.Throwable -> L62
            long r3 = r1.getLong(r3)     // Catch: java.lang.Throwable -> L62
            java.lang.String r5 = new java.lang.String     // Catch: java.lang.Throwable -> L62
            java.lang.String r6 = "info"
            int r6 = r1.getColumnIndex(r6)     // Catch: java.lang.Throwable -> L62
            byte[] r6 = r1.getBlob(r6)     // Catch: java.lang.Throwable -> L62
            byte[] r6 = com.igexin.c.b.a.c(r6)     // Catch: java.lang.Throwable -> L62
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L62
            com.igexin.push.core.b.k r6 = new com.igexin.push.core.b.k     // Catch: java.lang.Throwable -> L62
            r6.<init>(r2, r5, r3)     // Catch: java.lang.Throwable -> L62
            r0.offer(r6)     // Catch: java.lang.Throwable -> L62
            goto L2c
        L62:
            r2 = move-exception
            goto L6a
        L64:
            if (r1 == 0) goto L87
        L66:
            r1.close()
            goto L87
        L6a:
            com.igexin.c.a.c.a.a(r2)     // Catch: java.lang.Throwable -> L88
            java.lang.String r3 = r10.f6278a     // Catch: java.lang.Throwable -> L88
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L88
            java.lang.String r5 = "get redisplay message"
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L88
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L88
            r4.append(r2)     // Catch: java.lang.Throwable -> L88
            java.lang.String r2 = r4.toString()     // Catch: java.lang.Throwable -> L88
            com.igexin.c.a.c.a.b(r3, r2)     // Catch: java.lang.Throwable -> L88
            if (r1 == 0) goto L87
            goto L66
        L87:
            return r0
        L88:
            r0 = move-exception
            if (r1 == 0) goto L8e
            r1.close()
        L8e:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.igexin.push.f.e.e():java.util.PriorityQueue");
    }

    @Override // com.igexin.push.f.b.c
    public final boolean d() {
        boolean z = System.currentTimeMillis() / 1000 >= this.b;
        com.igexin.c.a.c.a.a(this.f6278a + " | ReDisplayTask isMatch =" + z + "， nextReDisplayTime =" + this.b, new Object[0]);
        return z;
    }

    @Override // com.igexin.push.f.b.c
    public final void b() {
        if (com.igexin.push.g.c.a(System.currentTimeMillis())) {
            com.igexin.c.a.c.a.b(this.f6278a, "message in silent time period, ignored...");
        } else {
            com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new d() { // from class: com.igexin.push.f.e.1
                @Override // com.igexin.push.f.d
                public final void b() {
                    JSONObject a2;
                    String string;
                    String string2;
                    String a3;
                    PushTaskBean pushTaskBean;
                    e eVar;
                    PriorityQueue e = e.this.e();
                    String unused = e.this.f6278a;
                    e.size();
                    com.igexin.c.a.c.a.a(e.this.f6278a + " | priorityQueue size = " + e.size(), new Object[0]);
                    while (true) {
                        k kVar = (k) e.poll();
                        if (kVar == null) {
                            return;
                        }
                        try {
                            a2 = kVar.a();
                            string = a2.getString("taskid");
                            string2 = a2.getString("messageid");
                            com.igexin.push.core.a.b.d();
                            a3 = com.igexin.push.core.a.b.a(string, string2);
                            pushTaskBean = com.igexin.push.core.e.ah.get(a3);
                        } catch (Throwable th) {
                            String unused2 = e.this.f6278a;
                            com.igexin.c.a.c.a.a(th);
                        }
                        if (pushTaskBean == null) {
                            n.a().a(a2, kVar.f, false);
                            pushTaskBean = com.igexin.push.core.e.ah.get(a3);
                            if (pushTaskBean != null) {
                                if (n.a().b(string, string2) != PushMessageInterface.ActionPrepareState.success) {
                                }
                            }
                            eVar = e.this;
                            String unused3 = eVar.f6278a;
                        }
                        if (n.a().a(pushTaskBean.getConditionMap(), string, pushTaskBean)) {
                            String actionIdByType = pushTaskBean.getActionIdByType("notification");
                            if (actionIdByType == null) {
                                eVar = e.this;
                            } else {
                                n.a().a(string, string2, actionIdByType);
                            }
                        } else {
                            eVar = e.this;
                        }
                        String unused32 = eVar.f6278a;
                    }
                }
            }, true);
        }
    }

    @Override // com.igexin.push.f.b.c
    public final void a(long j) {
    }
}
