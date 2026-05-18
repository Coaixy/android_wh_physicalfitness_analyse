package com.igexin.push.core.a.a;

import android.os.Message;
import android.text.TextUtils;
import com.igexin.push.core.d;
import com.igexin.push.core.e.f.AnonymousClass24;
import com.igexin.push.core.e.f.AnonymousClass38;
import com.igexin.push.core.l;
import com.igexin.push.d.c;
import com.igexin.push.f.b.d;
import com.igexin.push.g.i;
import com.igexin.push.g.k;
import com.igexin.sdk.main.FeedbackImpl;
import com.igexin.sdk.router.GTBoater;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class c extends com.igexin.push.core.a.a {
    private static final String b = "LoginResult";

    /* renamed from: com.igexin.push.core.a.a.c$1, reason: invalid class name */
    public class AnonymousClass1 extends com.igexin.push.f.d {
        public AnonymousClass1() {
        }

        @Override // com.igexin.push.f.d
        public final void b() {
            try {
                com.igexin.push.core.e.d a2 = com.igexin.push.core.e.d.a(com.igexin.push.core.e.l);
                JSONObject a3 = a2.a();
                if (a3 == null) {
                    return;
                }
                Iterator<String> keys = a3.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    JSONObject jSONObject = a3.getJSONObject(next);
                    com.igexin.c.a.c.a.a("LoginResult|send unFeedback taskid = ".concat(String.valueOf(next)), new Object[0]);
                    jSONObject.put("appid", com.igexin.push.core.e.f6143a);
                    FeedbackImpl.getInstance().feedbackMultiBrandMessageAction(jSONObject, jSONObject.getString("multaid"));
                    keys.remove();
                }
                a2.b();
            } catch (Throwable th) {
                com.igexin.c.a.c.a.b(c.b, "feedbackMultiBrandPushMessage exception :" + th.toString());
                com.igexin.c.a.c.a.a(th);
            }
        }
    }

    private void d() {
        com.igexin.c.a.c.a.d.a().a("[LoginResult] Login successed with cid = " + com.igexin.push.core.e.A);
        com.igexin.push.d.c cVar = c.b.f6245a;
        cVar.c = System.currentTimeMillis();
        if (cVar.b) {
            com.igexin.c.a.c.a.a(com.igexin.push.d.c.f6241a, "loginRsp| enter polling");
            cVar.e = new com.igexin.push.d.e();
            d.a.f6273a.g();
            cVar.d = 0;
        } else {
            cVar.b();
        }
        String str = com.igexin.push.core.e.A;
        boolean z = com.igexin.push.core.e.v;
        com.igexin.c.a.c.a.a("loginRsp|" + com.igexin.push.core.e.A + "|success", new Object[0]);
        StringBuilder sb = new StringBuilder("isCidBroadcasted|");
        sb.append(com.igexin.push.core.e.v);
        com.igexin.c.a.c.a.a(sb.toString(), new Object[0]);
        if (!com.igexin.push.core.e.v) {
            l.a().c();
            com.igexin.push.core.e.v = true;
        }
        com.igexin.push.core.e.u = true;
        k.g();
        l.a().b();
        com.igexin.push.core.a.b.d();
        com.igexin.push.core.a.b.g();
        if (TextUtils.isEmpty(com.igexin.push.core.e.H)) {
            com.igexin.c.a.c.a.a("LoginResult device id is empty, get device id from server +++++", new Object[0]);
            com.igexin.push.core.a.b.d();
            com.igexin.push.core.a.b.h();
        }
        com.igexin.push.core.c.a.a().a(true);
        long currentTimeMillis = System.currentTimeMillis() - com.igexin.push.core.e.Q;
        com.igexin.c.a.c.a.a("LoginResult|lastAddphoneinfoTime: " + com.igexin.push.core.e.Q, new Object[0]);
        boolean z2 = currentTimeMillis - 86400000 > 0;
        boolean z3 = !com.igexin.c.b.a.a(com.igexin.push.core.e.K, com.igexin.push.core.e.I);
        boolean z4 = !com.igexin.push.core.e.A.equals(com.igexin.push.core.e.B);
        boolean b2 = com.igexin.push.g.c.b(com.igexin.push.core.e.l);
        boolean z5 = com.igexin.push.core.e.J != b2;
        if (z5) {
            com.igexin.push.core.e.f a2 = com.igexin.push.core.e.f.a();
            if (com.igexin.push.core.e.J != b2) {
                com.igexin.push.core.e.J = b2 ? 1 : 0;
                com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) a2.new AnonymousClass24(), false, true);
            }
        }
        boolean z6 = com.igexin.push.core.e.aM;
        com.igexin.c.a.c.a.a("LoginResult|PHONE_INFO_DATA_CHANGE= " + com.igexin.push.core.e.aM + ", isOverOneDay = " + z2 + ", isDeviceTokenDiff = " + z3 + ", isCidDiff = " + z4 + ", isNotificationEnableDiff= " + z5, new Object[0]);
        if (com.igexin.push.core.e.aM || z2 || z3 || z4 || z5) {
            com.igexin.push.core.a.b.d().i();
        }
        com.igexin.push.core.c.a.a();
        com.igexin.push.core.c.a.b();
        com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) com.igexin.push.core.e.f.a().new AnonymousClass38(), false, true);
        if (!com.igexin.push.core.e.A.equals(com.igexin.push.core.e.B)) {
            com.igexin.push.core.e.B = com.igexin.push.core.e.A;
        }
        Message obtain = Message.obtain();
        obtain.what = com.igexin.push.core.b.V;
        obtain.obj = new Object();
        d.a.f6125a.a(obtain);
        GTBoater.getInstance().initialize();
        if (com.igexin.assist.sdk.a.a().c()) {
            com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new AnonymousClass1(), false, true);
        }
        i.a(com.igexin.push.core.e.l, com.igexin.push.core.e.g, com.igexin.push.core.e.aO);
    }

    private static void e() {
        long currentTimeMillis = System.currentTimeMillis() - com.igexin.push.core.e.Q;
        com.igexin.c.a.c.a.a("LoginResult|lastAddphoneinfoTime: " + com.igexin.push.core.e.Q, new Object[0]);
        boolean z = currentTimeMillis - 86400000 > 0;
        boolean z2 = !com.igexin.c.b.a.a(com.igexin.push.core.e.K, com.igexin.push.core.e.I);
        boolean z3 = !com.igexin.push.core.e.A.equals(com.igexin.push.core.e.B);
        boolean b2 = com.igexin.push.g.c.b(com.igexin.push.core.e.l);
        boolean z4 = com.igexin.push.core.e.J != b2;
        if (z4) {
            com.igexin.push.core.e.f a2 = com.igexin.push.core.e.f.a();
            if (com.igexin.push.core.e.J != b2) {
                com.igexin.push.core.e.J = b2 ? 1 : 0;
                com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) a2.new AnonymousClass24(), false, true);
            }
        }
        boolean z5 = com.igexin.push.core.e.aM;
        com.igexin.c.a.c.a.a("LoginResult|PHONE_INFO_DATA_CHANGE= " + com.igexin.push.core.e.aM + ", isOverOneDay = " + z + ", isDeviceTokenDiff = " + z2 + ", isCidDiff = " + z3 + ", isNotificationEnableDiff= " + z4, new Object[0]);
        if (com.igexin.push.core.e.aM || z || z2 || z3 || z4) {
            com.igexin.push.core.a.b.d().i();
        }
    }

    private static void f() {
        com.igexin.c.a.c.a.d.a().a("[LoginResult] Login " + com.igexin.push.core.e.A + " failed");
        com.igexin.c.a.c.a.a(b, "login failed, clear session or cid");
        com.igexin.c.a.c.a.a("LoginResult login failed, clear session or cid", new Object[0]);
        com.igexin.push.core.e.f.a().b();
        com.igexin.push.core.k.a();
        com.igexin.push.core.k.c();
    }

    private static void g() {
        if (com.igexin.push.core.e.A.equals(com.igexin.push.core.e.B)) {
            return;
        }
        com.igexin.push.core.e.B = com.igexin.push.core.e.A;
    }

    private void h() {
        if (com.igexin.assist.sdk.a.a().c()) {
            com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new AnonymousClass1(), false, true);
        }
    }

    @Override // com.igexin.push.core.a.a
    public final void a() {
    }

    @Override // com.igexin.push.core.a.a
    public final void b() {
    }

    @Override // com.igexin.push.core.a.a
    public final boolean c() {
        return false;
    }

    @Override // com.igexin.push.core.a.a
    public final boolean a(Object obj) {
        if ((obj instanceof com.igexin.push.d.c.k) && !com.igexin.push.core.e.u) {
            com.igexin.push.c.c.a().d().e();
            if (((com.igexin.push.d.c.k) obj).b) {
                com.igexin.c.a.c.a.d.a().a("[LoginResult] Login successed with cid = " + com.igexin.push.core.e.A);
                com.igexin.push.d.c cVar = c.b.f6245a;
                cVar.c = System.currentTimeMillis();
                if (cVar.b) {
                    com.igexin.c.a.c.a.a(com.igexin.push.d.c.f6241a, "loginRsp| enter polling");
                    cVar.e = new com.igexin.push.d.e();
                    d.a.f6273a.g();
                    cVar.d = 0;
                } else {
                    cVar.b();
                }
                String str = com.igexin.push.core.e.A;
                boolean z = com.igexin.push.core.e.v;
                com.igexin.c.a.c.a.a("loginRsp|" + com.igexin.push.core.e.A + "|success", new Object[0]);
                StringBuilder sb = new StringBuilder("isCidBroadcasted|");
                sb.append(com.igexin.push.core.e.v);
                com.igexin.c.a.c.a.a(sb.toString(), new Object[0]);
                if (!com.igexin.push.core.e.v) {
                    l.a().c();
                    com.igexin.push.core.e.v = true;
                }
                com.igexin.push.core.e.u = true;
                k.g();
                l.a().b();
                com.igexin.push.core.a.b.d();
                com.igexin.push.core.a.b.g();
                if (TextUtils.isEmpty(com.igexin.push.core.e.H)) {
                    com.igexin.c.a.c.a.a("LoginResult device id is empty, get device id from server +++++", new Object[0]);
                    com.igexin.push.core.a.b.d();
                    com.igexin.push.core.a.b.h();
                }
                com.igexin.push.core.c.a.a().a(true);
                long currentTimeMillis = System.currentTimeMillis() - com.igexin.push.core.e.Q;
                com.igexin.c.a.c.a.a("LoginResult|lastAddphoneinfoTime: " + com.igexin.push.core.e.Q, new Object[0]);
                boolean z2 = currentTimeMillis - 86400000 > 0;
                boolean z3 = !com.igexin.c.b.a.a(com.igexin.push.core.e.K, com.igexin.push.core.e.I);
                boolean z4 = !com.igexin.push.core.e.A.equals(com.igexin.push.core.e.B);
                boolean b2 = com.igexin.push.g.c.b(com.igexin.push.core.e.l);
                boolean z5 = com.igexin.push.core.e.J != b2;
                if (z5) {
                    com.igexin.push.core.e.f a2 = com.igexin.push.core.e.f.a();
                    if (com.igexin.push.core.e.J != b2) {
                        com.igexin.push.core.e.J = b2 ? 1 : 0;
                        com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) a2.new AnonymousClass24(), false, true);
                    }
                }
                boolean z6 = com.igexin.push.core.e.aM;
                com.igexin.c.a.c.a.a("LoginResult|PHONE_INFO_DATA_CHANGE= " + com.igexin.push.core.e.aM + ", isOverOneDay = " + z2 + ", isDeviceTokenDiff = " + z3 + ", isCidDiff = " + z4 + ", isNotificationEnableDiff= " + z5, new Object[0]);
                if (com.igexin.push.core.e.aM || z2 || z3 || z4 || z5) {
                    com.igexin.push.core.a.b.d().i();
                }
                com.igexin.push.core.c.a.a();
                com.igexin.push.core.c.a.b();
                com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) com.igexin.push.core.e.f.a().new AnonymousClass38(), false, true);
                if (!com.igexin.push.core.e.A.equals(com.igexin.push.core.e.B)) {
                    com.igexin.push.core.e.B = com.igexin.push.core.e.A;
                }
                Message obtain = Message.obtain();
                obtain.what = com.igexin.push.core.b.V;
                obtain.obj = new Object();
                d.a.f6125a.a(obtain);
                GTBoater.getInstance().initialize();
                if (com.igexin.assist.sdk.a.a().c()) {
                    com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new AnonymousClass1(), false, true);
                }
                i.a(com.igexin.push.core.e.l, com.igexin.push.core.e.g, com.igexin.push.core.e.aO);
            } else {
                com.igexin.c.a.c.a.d.a().a("[LoginResult] Login " + com.igexin.push.core.e.A + " failed");
                com.igexin.c.a.c.a.a(b, "login failed, clear session or cid");
                com.igexin.c.a.c.a.a("LoginResult login failed, clear session or cid", new Object[0]);
                com.igexin.push.core.e.f.a().b();
                com.igexin.push.core.k.a();
                com.igexin.push.core.k.c();
            }
        }
        return true;
    }
}
