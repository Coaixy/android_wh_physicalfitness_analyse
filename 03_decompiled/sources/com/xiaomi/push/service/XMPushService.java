package com.xiaomi.push.service;

import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import com.google.android.exoplayer2.C;
import com.igexin.sdk.PushConsts;
import com.xiaomi.mipush.sdk.ErrorCode;
import com.xiaomi.push.bi;
import com.xiaomi.push.ch;
import com.xiaomi.push.co;
import com.xiaomi.push.cu;
import com.xiaomi.push.cy;
import com.xiaomi.push.dc;
import com.xiaomi.push.dq;
import com.xiaomi.push.du;
import com.xiaomi.push.ea;
import com.xiaomi.push.ep;
import com.xiaomi.push.eq;
import com.xiaomi.push.es;
import com.xiaomi.push.ez;
import com.xiaomi.push.fb;
import com.xiaomi.push.fc;
import com.xiaomi.push.fe;
import com.xiaomi.push.fg;
import com.xiaomi.push.fh;
import com.xiaomi.push.fj;
import com.xiaomi.push.fl;
import com.xiaomi.push.fo;
import com.xiaomi.push.fp;
import com.xiaomi.push.ga;
import com.xiaomi.push.gb;
import com.xiaomi.push.ge;
import com.xiaomi.push.gg;
import com.xiaomi.push.gl;
import com.xiaomi.push.hc;
import com.xiaomi.push.hg;
import com.xiaomi.push.hq;
import com.xiaomi.push.hv;
import com.xiaomi.push.service.am;
import com.xiaomi.push.service.at;
import com.xiaomi.push.service.n;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class XMPushService extends Service implements fe {
    private static boolean b = false;

    /* renamed from: a, reason: collision with other field name */
    private ContentObserver f905a;

    /* renamed from: a, reason: collision with other field name */
    private ez f907a;

    /* renamed from: a, reason: collision with other field name */
    private fb f908a;

    /* renamed from: a, reason: collision with other field name */
    private fc f909a;

    /* renamed from: a, reason: collision with other field name */
    private a f911a;

    /* renamed from: a, reason: collision with other field name */
    private f f912a;

    /* renamed from: a, reason: collision with other field name */
    private k f913a;

    /* renamed from: a, reason: collision with other field name */
    private r f914a;

    /* renamed from: a, reason: collision with other field name */
    private t f915a;

    /* renamed from: a, reason: collision with other field name */
    private as f917a;

    /* renamed from: a, reason: collision with other field name */
    private com.xiaomi.push.service.h f918a;

    /* renamed from: a, reason: collision with other field name */
    private Object f921a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f924a = false;

    /* renamed from: a, reason: collision with root package name */
    private int f12304a = 0;

    /* renamed from: b, reason: collision with other field name */
    private int f925b = 0;

    /* renamed from: a, reason: collision with other field name */
    private long f904a = 0;

    /* renamed from: a, reason: collision with other field name */
    protected Class f920a = XMJobService.class;
    private int c = -1;

    /* renamed from: a, reason: collision with other field name */
    private ak f916a = null;

    /* renamed from: a, reason: collision with other field name */
    private com.xiaomi.push.service.n f919a = null;

    /* renamed from: a, reason: collision with other field name */
    Messenger f906a = null;

    /* renamed from: a, reason: collision with other field name */
    private Collection<aa> f923a = Collections.synchronizedCollection(new ArrayList());

    /* renamed from: a, reason: collision with other field name */
    private ArrayList<n> f922a = new ArrayList<>();

    /* renamed from: a, reason: collision with other field name */
    private fg f910a = new fg() { // from class: com.xiaomi.push.service.XMPushService.1
        @Override // com.xiaomi.push.fg
        public void a(es esVar) {
            if (com.xiaomi.push.service.e.a(esVar)) {
                at.a().a(esVar.e(), SystemClock.elapsedRealtime(), XMPushService.this.m743a());
            }
            XMPushService xMPushService = XMPushService.this;
            xMPushService.a(xMPushService.new d(esVar));
        }

        @Override // com.xiaomi.push.fg
        public void a(fp fpVar) {
            XMPushService xMPushService = XMPushService.this;
            xMPushService.a(xMPushService.new m(fpVar));
        }
    };

    public class a extends BroadcastReceiver {

        /* renamed from: a, reason: collision with other field name */
        private final Object f931a;

        private a() {
            this.f931a = new Object();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                com.xiaomi.channel.commonutils.logger.b.d("[Alarm] Cannot perform lock.notifyAll in the UI thread!");
                return;
            }
            synchronized (this.f931a) {
                try {
                    this.f931a.notifyAll();
                } catch (Exception e) {
                    com.xiaomi.channel.commonutils.logger.b.m131a("[Alarm] notify lock. ".concat(String.valueOf(e)));
                }
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            long currentTimeMillis = System.currentTimeMillis();
            com.xiaomi.channel.commonutils.logger.b.c("[Alarm] heartbeat alarm has been triggered.");
            if (!an.r.equals(intent.getAction())) {
                com.xiaomi.channel.commonutils.logger.b.m131a("[Alarm] cancel the old ping timer");
                ea.a();
                return;
            }
            if (TextUtils.equals(context.getPackageName(), intent.getPackage())) {
                com.xiaomi.channel.commonutils.logger.b.c("[Alarm] Ping XMChannelService on timer");
                try {
                    Intent intent2 = new Intent(context, (Class<?>) XMPushService.class);
                    intent2.putExtra("time_stamp", System.currentTimeMillis());
                    intent2.setAction("com.xiaomi.push.timer");
                    ServiceClient.getInstance(context).startServiceSafely(intent2);
                    a(3000L);
                    com.xiaomi.channel.commonutils.logger.b.m131a("[Alarm] heartbeat alarm finish in " + (System.currentTimeMillis() - currentTimeMillis));
                } catch (Throwable unused) {
                }
            }
        }

        private void a(long j) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                com.xiaomi.channel.commonutils.logger.b.d("[Alarm] Cannot perform lock.wait in the UI thread!");
                return;
            }
            synchronized (this.f931a) {
                try {
                    this.f931a.wait(j);
                } catch (InterruptedException e) {
                    com.xiaomi.channel.commonutils.logger.b.m131a("[Alarm] interrupt from waiting state. ".concat(String.valueOf(e)));
                }
            }
        }
    }

    public class b extends j {

        /* renamed from: a, reason: collision with other field name */
        am.b f932a;

        public b(am.b bVar) {
            super(9);
            this.f932a = bVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "bind the client. " + this.f932a.g;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo462a() {
            try {
                if (!XMPushService.this.m752c()) {
                    com.xiaomi.channel.commonutils.logger.b.d("trying bind while the connection is not created, quit!");
                    return;
                }
                am a2 = am.a();
                am.b bVar = this.f932a;
                am.b a3 = a2.a(bVar.g, bVar.f973b);
                if (a3 == null) {
                    com.xiaomi.channel.commonutils.logger.b.m131a("ignore bind because the channel " + this.f932a.g + " is removed ");
                    return;
                }
                if (a3.f968a == am.c.unbind) {
                    a3.a(am.c.binding, 0, 0, (String) null, (String) null);
                    XMPushService.this.f908a.a(a3);
                    eq.a(XMPushService.this, a3);
                } else {
                    com.xiaomi.channel.commonutils.logger.b.m131a("trying duplicate bind, ingore! " + a3.f968a);
                }
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.d("Meet error when trying to bind. ".concat(String.valueOf(e)));
                XMPushService.this.a(10, e);
            } catch (Throwable unused) {
            }
        }
    }

    public static class c extends j {

        /* renamed from: a, reason: collision with root package name */
        private final am.b f12321a;

        public c(am.b bVar) {
            super(12);
            this.f12321a = bVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "bind time out. chid=" + this.f12321a.g;
        }

        public boolean equals(Object obj) {
            if (obj instanceof c) {
                return TextUtils.equals(((c) obj).f12321a.g, this.f12321a.g);
            }
            return false;
        }

        public int hashCode() {
            return this.f12321a.g.hashCode();
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo462a() {
            this.f12321a.a(am.c.unbind, 1, 21, (String) null, (String) null);
        }
    }

    public class d extends j {

        /* renamed from: a, reason: collision with root package name */
        private es f12322a;

        public d(es esVar) {
            super(8);
            this.f12322a = esVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "receive a message.";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo462a() {
            XMPushService.this.f916a.a(this.f12322a);
            if (com.xiaomi.push.service.e.a(this.f12322a)) {
                XMPushService.this.a(new at.a(), C.DEFAULT_SEEK_FORWARD_INCREMENT_MS);
            }
        }
    }

    public class e extends j {
        public e() {
            super(1);
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "do reconnect..";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo462a() {
            if (XMPushService.this.m747a()) {
                XMPushService xMPushService = XMPushService.this;
                if (xMPushService.a(xMPushService.getApplicationContext())) {
                    XMPushService.this.f();
                    return;
                }
            }
            com.xiaomi.channel.commonutils.logger.b.m131a("should not connect. quit the job.");
        }
    }

    public class f extends BroadcastReceiver {
        public f() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            com.xiaomi.push.av.m233a();
            XMPushService.this.onStart(intent, 1);
        }
    }

    public class g extends j {

        /* renamed from: a, reason: collision with other field name */
        public Exception f934a;
        public int b;

        public g(int i, Exception exc) {
            super(2);
            this.b = i;
            this.f934a = exc;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "disconnect the connection.";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo462a() {
            XMPushService.this.a(this.b, this.f934a);
        }
    }

    public class h extends j {
        public h() {
            super(65535);
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "Init Job";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo462a() {
            XMPushService.this.c();
        }
    }

    public class i extends j {

        /* renamed from: a, reason: collision with root package name */
        private long f12327a;

        /* renamed from: a, reason: collision with other field name */
        private Intent f935a;

        public i(Intent intent) {
            super(15);
            this.f935a = intent;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "Handle intent action = " + this.f935a.getAction();
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo462a() {
            XMPushService.this.a(this.f935a, this.f12327a);
        }

        public void a(long j) {
            this.f12327a = j;
        }
    }

    public static abstract class j extends n.b {
        public j(int i) {
            super(i);
        }

        public abstract String a();

        /* renamed from: a */
        public abstract void mo462a();

        @Override // java.lang.Runnable
        public void run() {
            int i = this.f12396a;
            if (i != 4 && i != 8) {
                com.xiaomi.channel.commonutils.logger.b.m132a(com.xiaomi.channel.commonutils.logger.a.f11775a, a());
            }
            mo462a();
        }
    }

    public class k extends BroadcastReceiver {
        public k() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            com.xiaomi.channel.commonutils.logger.b.m131a("[HB] hold short heartbeat, " + com.xiaomi.push.j.a(intent));
            if (intent == null || intent.getExtras() == null) {
                return;
            }
            XMPushService.this.onStart(intent, 1);
        }
    }

    public class l extends j {
        public l() {
            super(5);
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "ask the job queue to quit";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo462a() {
            XMPushService.this.f919a.m814a();
        }
    }

    public class m extends j {

        /* renamed from: a, reason: collision with root package name */
        private fp f12330a;

        public m(fp fpVar) {
            super(8);
            this.f12330a = fpVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "receive a message.";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo462a() {
            XMPushService.this.f916a.a(this.f12330a);
        }
    }

    public interface n {
        /* renamed from: a */
        void mo540a();
    }

    public class o extends j {

        /* renamed from: a, reason: collision with other field name */
        boolean f938a;

        public o(boolean z) {
            super(4);
            this.f938a = z;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "send ping..";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo462a() {
            if (XMPushService.this.m752c()) {
                try {
                    if (!this.f938a) {
                        eq.a();
                    }
                    XMPushService.this.f908a.b(this.f938a);
                } catch (fj e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                    XMPushService.this.a(10, e);
                }
            }
        }
    }

    public class p extends j {

        /* renamed from: a, reason: collision with other field name */
        am.b f939a;

        public p(am.b bVar) {
            super(4);
            this.f939a = bVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "rebind the client. " + this.f939a.g;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo462a() {
            try {
                this.f939a.a(am.c.unbind, 1, 16, (String) null, (String) null);
                fb fbVar = XMPushService.this.f908a;
                am.b bVar = this.f939a;
                fbVar.a(bVar.g, bVar.f973b);
                XMPushService xMPushService = XMPushService.this;
                xMPushService.a(xMPushService.new b(this.f939a), 300L);
            } catch (fj e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
                XMPushService.this.a(10, e);
            }
        }
    }

    public class q extends j {
        public q() {
            super(3);
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "reset the connection.";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo462a() {
            XMPushService.this.a(11, (Exception) null);
            if (XMPushService.this.m747a()) {
                XMPushService xMPushService = XMPushService.this;
                if (xMPushService.a(xMPushService.getApplicationContext())) {
                    XMPushService.this.f();
                }
            }
        }
    }

    public class r extends BroadcastReceiver {
        public r() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            XMPushService.this.onStart(intent, 1);
        }
    }

    public class s extends j {

        /* renamed from: a, reason: collision with other field name */
        am.b f940a;

        /* renamed from: a, reason: collision with other field name */
        String f941a;
        int b;

        /* renamed from: b, reason: collision with other field name */
        String f942b;

        public s(am.b bVar, int i, String str, String str2) {
            super(9);
            this.f940a = bVar;
            this.b = i;
            this.f941a = str;
            this.f942b = str2;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "unbind the channel. " + this.f940a.g;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo462a() {
            if (this.f940a.f968a != am.c.unbind && XMPushService.this.f908a != null) {
                try {
                    fb fbVar = XMPushService.this.f908a;
                    am.b bVar = this.f940a;
                    fbVar.a(bVar.g, bVar.f973b);
                } catch (fj e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                    XMPushService.this.a(10, e);
                }
            }
            this.f940a.a(am.c.unbind, this.b, 0, this.f942b, this.f941a);
        }
    }

    public class t extends BroadcastReceiver {
        public t() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!XMPushService.this.f924a) {
                XMPushService.this.f924a = true;
            }
            XMPushService.this.onStart(intent, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(15:0|1|(1:3)(1:37)|4|(2:29|(3:31|(1:33)(1:35)|34)(10:36|10|(1:12)|13|(1:15)|16|17|(1:19)|21|(2:23|24)(1:26)))(1:8)|9|10|(0)|13|(0)|16|17|(0)|21|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00d3, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00d4, code lost:
    
        com.xiaomi.channel.commonutils.logger.b.a(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00cd A[Catch: Exception -> 0x00d3, TRY_LEAVE, TryCatch #0 {Exception -> 0x00d3, blocks: (B:17:0x00c7, B:19:0x00cd), top: B:16:0x00c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void c() {
        /*
            r10 = this;
            com.xiaomi.push.ch r0 = com.xiaomi.push.ch.a()
            r0.m320d()
            android.content.Context r0 = r10.getApplicationContext()
            com.xiaomi.push.service.m r0 = com.xiaomi.push.service.m.a(r0)
            r0.m808a()
            android.content.Context r0 = r10.getApplicationContext()
            com.xiaomi.push.service.b r0 = com.xiaomi.push.service.b.a(r0)
            java.lang.String r1 = r0.a()
            java.lang.String r2 = java.lang.String.valueOf(r1)
            java.lang.String r3 = "region of cache is "
            java.lang.String r2 = r3.concat(r2)
            java.lang.String r3 = "XMPushService"
            com.xiaomi.channel.commonutils.logger.b.m132a(r3, r2)
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            java.lang.String r4 = ""
            if (r2 == 0) goto L45
            java.lang.String r1 = r10.b()
            com.xiaomi.push.n r2 = com.xiaomi.push.j.a(r1)
            java.lang.String r2 = r2.name()
            r9 = r2
            r2 = r1
            r1 = r9
            goto L46
        L45:
            r2 = r4
        L46:
            boolean r5 = android.text.TextUtils.isEmpty(r1)
            java.lang.String r6 = "com.xiaomi.xmsf"
            java.lang.String r7 = "CN"
            r8 = 1
            if (r5 != 0) goto L65
            com.xiaomi.push.n r5 = com.xiaomi.push.n.China
            java.lang.String r5 = r5.name()
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto L65
            r0.a(r1, r8)
            r0.b(r7, r8)
        L63:
            r2 = r7
            goto L8b
        L65:
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L85
            java.lang.String r1 = r10.getPackageName()
            boolean r1 = r6.equals(r1)
            if (r1 == 0) goto L77
            r7 = r4
            goto L7d
        L77:
            com.xiaomi.push.n r1 = com.xiaomi.push.n.China
            java.lang.String r4 = r1.name()
        L7d:
            r0.a(r4, r8)
            r0.b(r7, r8)
            r1 = r4
            goto L63
        L85:
            com.xiaomi.push.n r0 = com.xiaomi.push.n.China
            java.lang.String r1 = r0.name()
        L8b:
            java.lang.String r0 = "after check, appRegion is "
            java.lang.String r4 = ", countryCode="
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1, r4, r2}
            com.xiaomi.channel.commonutils.logger.b.m133a(r3, r0)
            com.xiaomi.push.n r0 = com.xiaomi.push.n.China
            java.lang.String r0 = r0.name()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto La7
            java.lang.String r0 = "cn.app.chat.xiaomi.net"
            com.xiaomi.push.fc.a(r0)
        La7:
            a(r1)
            boolean r0 = r10.m741h()
            if (r0 == 0) goto Lc7
            java.lang.String r0 = "-->postOnCreate(): try trigger connect now"
            com.xiaomi.channel.commonutils.logger.b.m132a(r3, r0)
            com.xiaomi.push.service.XMPushService$13 r0 = new com.xiaomi.push.service.XMPushService$13
            r1 = 11
            r0.<init>(r1)
            r10.a(r0)
            com.xiaomi.push.service.XMPushService$14 r1 = new com.xiaomi.push.service.XMPushService$14
            r1.<init>()
            com.xiaomi.push.service.q.a(r1)
        Lc7:
            boolean r0 = com.xiaomi.push.s.m722a()     // Catch: java.lang.Exception -> Ld3
            if (r0 == 0) goto Ld7
            com.xiaomi.push.service.h r0 = r10.f918a     // Catch: java.lang.Exception -> Ld3
            r0.a(r10)     // Catch: java.lang.Exception -> Ld3
            goto Ld7
        Ld3:
            r0 = move-exception
            com.xiaomi.channel.commonutils.logger.b.a(r0)
        Ld7:
            java.lang.String r0 = r10.getPackageName()
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto Le8
            android.content.pm.ApplicationInfo r0 = r10.getApplicationInfo()
            com.xiaomi.push.g.a(r10, r0, r8)
        Le8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.XMPushService.c():void");
    }

    private void d() {
        com.xiaomi.push.aw m227a = com.xiaomi.push.av.m227a();
        com.xiaomi.push.service.m.a(getApplicationContext()).a(m227a);
        if (m227a != null) {
            StringBuilder sb = new StringBuilder("network changed,");
            sb.append("[type: " + m227a.m237a() + "[" + m227a.m239b() + "], state: " + m227a.m236a() + "/" + m227a.m235a());
            com.xiaomi.channel.commonutils.logger.b.m132a("XMPushService", sb.toString());
            NetworkInfo.State m236a = m227a.m236a();
            if (m236a == NetworkInfo.State.SUSPENDED || m236a == NetworkInfo.State.UNKNOWN) {
                return;
            }
        } else {
            com.xiaomi.channel.commonutils.logger.b.m132a("XMPushService", "network changed, no active network");
        }
        if (ep.a() != null) {
            ep.a().m464a();
        }
        ga.m538a((Context) this);
        this.f907a.d();
        if (com.xiaomi.push.av.m234a((Context) this)) {
            if (m752c() && m739f()) {
                b(false);
            }
            if (!m752c() && !m753d()) {
                this.f919a.a(1);
                a(new e());
            }
            dc.a(this).a();
        } else {
            a(new g(2, null));
        }
        e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (!m747a()) {
            ea.a();
        } else {
            if (ea.m456a()) {
                return;
            }
            ea.a(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        String str;
        fb fbVar = this.f908a;
        if (fbVar == null || !fbVar.m501b()) {
            fb fbVar2 = this.f908a;
            if (fbVar2 == null || !fbVar2.m502c()) {
                this.f909a.b(com.xiaomi.push.av.m230a((Context) this));
                g();
                if (this.f908a == null) {
                    am.a().a(this);
                    c(false);
                    return;
                }
                return;
            }
            str = "try to connect while is connected.";
        } else {
            str = "try to connect while connecting.";
        }
        com.xiaomi.channel.commonutils.logger.b.d(str);
    }

    private void g() {
        try {
            this.f907a.a(this.f910a, new fl() { // from class: com.xiaomi.push.service.XMPushService.5
                @Override // com.xiaomi.push.fl
                /* renamed from: a */
                public boolean mo323a(fp fpVar) {
                    return true;
                }
            });
            this.f907a.e();
            this.f908a = this.f907a;
        } catch (fj e2) {
            com.xiaomi.channel.commonutils.logger.b.a("fail to create Slim connection", e2);
            this.f907a.b(3, e2);
        }
    }

    private void h() {
    }

    private void i() {
        synchronized (this.f922a) {
            this.f922a.clear();
        }
    }

    private boolean j() {
        int intValue = Integer.valueOf(String.format("%tH", new Date())).intValue();
        int i2 = this.f12304a;
        int i3 = this.f925b;
        if (i2 > i3) {
            if (intValue >= i2 || intValue < i3) {
                return true;
            }
        } else if (i2 < i3 && intValue >= i2 && intValue < i3) {
            return true;
        }
        return false;
    }

    private boolean k() {
        if (TextUtils.equals(getPackageName(), "com.xiaomi.xmsf")) {
            return false;
        }
        return ah.a(this).a(gl.ForegroundServiceSwitch.a(), false);
    }

    /* renamed from: a, reason: collision with other method in class */
    public int m743a() {
        if (this.c < 0) {
            this.c = com.xiaomi.push.g.a((Context) this, "com.xiaomi.xmsf");
        }
        return this.c;
    }

    /* renamed from: b, reason: collision with other method in class */
    public com.xiaomi.push.service.h m749b() {
        return this.f918a;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f906a.getBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        String[] split;
        super.onCreate();
        com.xiaomi.channel.commonutils.logger.b.a(getApplicationContext());
        com.xiaomi.push.s.a((Context) this);
        com.xiaomi.push.service.p m825a = com.xiaomi.push.service.q.m825a((Context) this);
        if (m825a != null) {
            com.xiaomi.push.y.a(m825a.f12402a);
        }
        if (com.xiaomi.push.j.m708a(getApplicationContext())) {
            HandlerThread handlerThread = new HandlerThread("hb-alarm");
            handlerThread.start();
            Handler handler = new Handler(handlerThread.getLooper());
            this.f911a = new a();
            com.xiaomi.push.m.a(this, this.f911a, new IntentFilter(an.r), "com.xiaomi.xmsf.permission.MIPUSH_RECEIVE", handler, 4);
            b = true;
            handler.post(new Runnable() { // from class: com.xiaomi.push.service.XMPushService.7
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        PackageManager packageManager = XMPushService.this.getApplicationContext().getPackageManager();
                        ComponentName componentName = new ComponentName(XMPushService.this.getApplicationContext(), "com.xiaomi.push.service.receivers.PingReceiver");
                        if (packageManager.getComponentEnabledSetting(componentName) != 2) {
                            packageManager.setComponentEnabledSetting(componentName, 2, 1);
                        }
                    } catch (Throwable th) {
                        com.xiaomi.channel.commonutils.logger.b.m131a("[Alarm] disable ping receiver may be failure. ".concat(String.valueOf(th)));
                    }
                }
            });
        }
        this.f906a = new Messenger(new Handler() { // from class: com.xiaomi.push.service.XMPushService.8
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
                if (message != null) {
                    try {
                        int i2 = message.what;
                        if (i2 == 17) {
                            Object obj = message.obj;
                            if (obj != null) {
                                XMPushService.this.onStart((Intent) obj, 1);
                            }
                        } else if (i2 == 18) {
                            Message obtain = Message.obtain((Handler) null, 0);
                            obtain.what = 18;
                            Bundle bundle = new Bundle();
                            bundle.putString("xmsf_region", com.xiaomi.push.service.b.a(XMPushService.this.getApplicationContext()).a());
                            obtain.setData(bundle);
                            message.replyTo.send(obtain);
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        });
        ao.a(this);
        fc fcVar = new fc(null, 5222, "xiaomi.com", null) { // from class: com.xiaomi.push.service.XMPushService.9
            @Override // com.xiaomi.push.fc
            /* renamed from: a */
            public byte[] mo505a() {
                try {
                    dq.b bVar = new dq.b();
                    bVar.a(ax.a().m792a());
                    return bVar.m455a();
                } catch (Exception e2) {
                    com.xiaomi.channel.commonutils.logger.b.m131a("getOBBString err: " + e2.toString());
                    return null;
                }
            }
        };
        this.f909a = fcVar;
        fcVar.a(true);
        this.f907a = new ez(this, this.f909a);
        this.f918a = m745a();
        ea.a(this);
        this.f907a.a(this);
        this.f916a = new ak(this);
        this.f917a = new as(this);
        new com.xiaomi.push.service.i().a();
        ep.m465a().a(this);
        this.f919a = new com.xiaomi.push.service.n("Connection Controller Thread");
        am a2 = am.a();
        a2.b();
        a2.a(new am.a() { // from class: com.xiaomi.push.service.XMPushService.10
            @Override // com.xiaomi.push.service.am.a
            public void a() {
                XMPushService.this.e();
                if (am.a().m775a() <= 0) {
                    XMPushService xMPushService = XMPushService.this;
                    xMPushService.a(xMPushService.new g(12, null));
                }
            }
        });
        if (k()) {
            h();
        }
        ge.a(this).a(new com.xiaomi.push.service.o(this), "UPLOADER_PUSH_CHANNEL");
        a(new gb(this));
        a(new bd(this));
        if (com.xiaomi.push.j.m708a((Context) this)) {
            a(new al());
            if (com.xiaomi.push.i.m698a()) {
                a(new n() { // from class: com.xiaomi.push.service.XMPushService.11
                    @Override // com.xiaomi.push.service.XMPushService.n
                    /* renamed from: a */
                    public void mo540a() {
                        bi.a(XMPushService.this.getApplicationContext());
                    }
                });
            }
        }
        a(new h());
        this.f923a.add(ay.a(this));
        if (m741h()) {
            this.f912a = new f();
            com.xiaomi.push.m.a(this, this.f912a, new IntentFilter(PushConsts.ACTION_BROADCAST_NETWORK_CHANGE), (String) null, (Handler) null);
            this.f921a = com.xiaomi.push.av.m229a((Context) this);
        }
        if (com.xiaomi.push.j.m708a(getApplicationContext())) {
            this.f915a = new t();
            com.xiaomi.push.m.a(this, this.f915a, new IntentFilter("miui.net.wifi.DIGEST_INFORMATION_CHANGED"), "miui.net.wifi.permission.ACCESS_WIFI_DIGEST_INFO", null, 2);
            k kVar = new k();
            this.f913a = kVar;
            com.xiaomi.push.m.a(this, kVar, new IntentFilter("com.xiaomi.xmsf.USE_INTELLIGENT_HB"), "com.xiaomi.xmsf.permission.INTELLIGENT_HB", null, 2);
        }
        if ("com.xiaomi.xmsf".equals(getPackageName())) {
            Uri uriFor = Settings.System.getUriFor("power_supersave_mode_open");
            if (uriFor != null) {
                this.f905a = new ContentObserver(new Handler(Looper.getMainLooper())) { // from class: com.xiaomi.push.service.XMPushService.12
                    @Override // android.database.ContentObserver
                    public void onChange(boolean z) {
                        super.onChange(z);
                        boolean m740g = XMPushService.this.m740g();
                        com.xiaomi.channel.commonutils.logger.b.m131a("SuperPowerMode:".concat(String.valueOf(m740g)));
                        XMPushService.this.e();
                        if (!m740g) {
                            XMPushService.this.a(true);
                        } else {
                            XMPushService xMPushService = XMPushService.this;
                            xMPushService.a(xMPushService.new g(24, null));
                        }
                    }
                };
                try {
                    getContentResolver().registerContentObserver(uriFor, false, this.f905a);
                } catch (Throwable th) {
                    com.xiaomi.channel.commonutils.logger.b.d("register super-power-mode observer err:" + th.getMessage());
                }
            }
            int[] m736a = m736a();
            if (m736a != null) {
                this.f914a = new r();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
                com.xiaomi.push.m.a(this, this.f914a, intentFilter, (String) null, (Handler) null);
                this.f12304a = m736a[0];
                this.f925b = m736a[1];
                com.xiaomi.channel.commonutils.logger.b.m131a("falldown initialized: " + this.f12304a + "," + this.f925b);
            }
        }
        co.a(this, this.f907a);
        cu.a(this, this.f907a);
        String str = "";
        if (m825a != null) {
            try {
                if (!TextUtils.isEmpty(m825a.f1039a) && (split = m825a.f1039a.split("@")) != null && split.length > 0) {
                    str = split[0];
                }
            } catch (Exception unused) {
            }
        }
        cy.a(this);
        com.xiaomi.channel.commonutils.logger.b.e("XMPushService created. pid=" + Process.myPid() + ", uid=" + Process.myUid() + ", vc=" + com.xiaomi.push.g.a(getApplicationContext(), getPackageName()) + ", uuid=" + str);
    }

    @Override // android.app.Service
    public void onDestroy() {
        f fVar = this.f912a;
        if (fVar != null) {
            a(fVar);
            this.f912a = null;
        }
        Object obj = this.f921a;
        if (obj != null) {
            com.xiaomi.push.av.a(this, obj);
            this.f921a = null;
        }
        t tVar = this.f915a;
        if (tVar != null) {
            a(tVar);
            this.f915a = null;
        }
        k kVar = this.f913a;
        if (kVar != null) {
            a(kVar);
            this.f913a = null;
        }
        r rVar = this.f914a;
        if (rVar != null) {
            a(rVar);
            this.f914a = null;
        }
        a aVar = this.f911a;
        if (aVar != null) {
            a(aVar);
            this.f911a = null;
        }
        if ("com.xiaomi.xmsf".equals(getPackageName()) && this.f905a != null) {
            try {
                getContentResolver().unregisterContentObserver(this.f905a);
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.d("unregister super-power-mode err:" + th.getMessage());
            }
        }
        this.f923a.clear();
        this.f919a.m817b();
        a(new j(2) { // from class: com.xiaomi.push.service.XMPushService.4
            @Override // com.xiaomi.push.service.XMPushService.j
            public String a() {
                return "disconnect for service destroy.";
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            /* renamed from: a */
            public void mo462a() {
                if (XMPushService.this.f908a != null) {
                    XMPushService.this.f908a.b(15, (Exception) null);
                    XMPushService.this.f908a = null;
                }
            }
        });
        a(new l());
        am.a().b();
        am.a().a(this, 15);
        am.a().m779a();
        this.f907a.b(this);
        ax.a().m794a();
        ea.a();
        i();
        co.b(this, this.f907a);
        cu.b(this, this.f907a);
        super.onDestroy();
        com.xiaomi.channel.commonutils.logger.b.m131a("Service destroyed");
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i2) {
        String format;
        i iVar;
        long currentTimeMillis = System.currentTimeMillis();
        if (intent == null) {
            com.xiaomi.channel.commonutils.logger.b.d("onStart() with intent NULL");
        } else {
            try {
                String stringExtra = intent.getStringExtra(an.w);
                String stringExtra2 = intent.getStringExtra(an.G);
                String stringExtra3 = intent.getStringExtra("mipush_app_package");
                if (!PushConsts.ACTION_BROADCAST_NETWORK_CHANGE.equals(intent.getAction()) && !"miui.net.wifi.DIGEST_INFORMATION_CHANGED".equals(intent.getAction())) {
                    format = String.format("onStart() with intent.Action = %s, chid = %s, pkg = %s|%s", intent.getAction(), stringExtra, stringExtra2, stringExtra3);
                    com.xiaomi.channel.commonutils.logger.b.m132a("XMPushService", format);
                }
                format = String.format("onStart() with intent.Action = %s, chid = %s, pkg = %s|%s, intent = %s", intent.getAction(), stringExtra, stringExtra2, stringExtra3, com.xiaomi.push.j.a(intent));
                com.xiaomi.channel.commonutils.logger.b.m132a("XMPushService", format);
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.d("onStart() cause error: " + th.getMessage());
                return;
            }
        }
        if (intent != null && intent.getAction() != null) {
            if ("com.xiaomi.push.timer".equalsIgnoreCase(intent.getAction()) || "com.xiaomi.push.check_alive".equalsIgnoreCase(intent.getAction())) {
                if (this.f919a.m815a()) {
                    com.xiaomi.channel.commonutils.logger.b.d("ERROR, the job controller is blocked.");
                    am.a().a(this, 14);
                    stopSelf();
                } else {
                    iVar = new i(intent);
                    a(iVar);
                }
            } else if (!"com.xiaomi.push.network_status_changed".equalsIgnoreCase(intent.getAction())) {
                iVar = new i(intent);
                iVar.a(currentTimeMillis);
                a(iVar);
            }
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 50) {
            com.xiaomi.channel.commonutils.logger.b.c("[Prefs] spend " + currentTimeMillis2 + " ms, too more times.");
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i2, int i3) {
        onStart(intent, i3);
        return com.xiaomi.push.j.m708a((Context) this) ? 1 : 2;
    }

    private String b() {
        String str;
        com.xiaomi.push.ah.a();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Object obj = new Object();
        int i2 = 0;
        if ("com.xiaomi.xmsf".equals(getPackageName())) {
            ap a2 = ap.a(this);
            String str2 = null;
            while (true) {
                if (!TextUtils.isEmpty(str2) && a2.a() != 0) {
                    str = a();
                    break;
                }
                if (TextUtils.isEmpty(str2)) {
                    str2 = a();
                }
                try {
                    synchronized (obj) {
                        if (i2 < 30) {
                            try {
                                obj.wait(1000L);
                            } catch (Throwable th) {
                                throw th;
                            }
                        } else {
                            obj.wait(30000L);
                        }
                    }
                } catch (InterruptedException unused) {
                }
                i2++;
            }
        } else {
            str = "CN";
        }
        com.xiaomi.channel.commonutils.logger.b.m131a("wait coutrycode :" + str + " cost = " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " , count = " + i2);
        return str;
    }

    private void c(Intent intent) {
        String stringExtra = intent.getStringExtra(an.G);
        String stringExtra2 = intent.getStringExtra(an.K);
        Parcelable[] parcelableArrayExtra = intent.getParcelableArrayExtra("ext_packets");
        int length = parcelableArrayExtra.length;
        fo[] foVarArr = new fo[length];
        intent.getBooleanExtra("ext_encrypt", true);
        for (int i2 = 0; i2 < parcelableArrayExtra.length; i2++) {
            fo foVar = new fo((Bundle) parcelableArrayExtra[i2]);
            foVarArr[i2] = foVar;
            fo foVar2 = (fo) a(foVar, stringExtra, stringExtra2);
            foVarArr[i2] = foVar2;
            if (foVar2 == null) {
                return;
            }
        }
        am a2 = am.a();
        es[] esVarArr = new es[length];
        for (int i3 = 0; i3 < length; i3++) {
            fo foVar3 = foVarArr[i3];
            esVarArr[i3] = es.a(foVar3, a2.a(foVar3.k(), foVar3.m()).h);
        }
        c(new com.xiaomi.push.service.c(this, esVarArr));
    }

    /* renamed from: e, reason: collision with other method in class */
    public static boolean m738e() {
        return b;
    }

    /* renamed from: f, reason: collision with other method in class */
    private boolean m739f() {
        if (SystemClock.elapsedRealtime() - this.f904a < 30000) {
            return false;
        }
        return com.xiaomi.push.av.c(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g, reason: collision with other method in class */
    public boolean m740g() {
        return "com.xiaomi.xmsf".equals(getPackageName()) && Settings.System.getInt(getContentResolver(), "power_supersave_mode_open", 0) == 1;
    }

    /* renamed from: h, reason: collision with other method in class */
    private boolean m741h() {
        boolean z;
        String packageName = getPackageName();
        if ("com.xiaomi.xmsf".equals(packageName)) {
            com.xiaomi.channel.commonutils.logger.b.m131a("current sdk expect region is cn");
            z = com.xiaomi.push.n.China.name().equals(com.xiaomi.push.service.b.a(getApplicationContext()).a());
        } else {
            z = !com.xiaomi.push.service.r.a(this).m830b(packageName);
        }
        boolean z2 = z;
        if (!z2) {
            com.xiaomi.channel.commonutils.logger.b.m133a("XMPushService", "-->isPushEnabled(): isEnabled=", Boolean.valueOf(z2), ", package=", packageName, ", region=", com.xiaomi.push.service.b.a(getApplicationContext()).a());
        }
        return z2;
    }

    /* renamed from: i, reason: collision with other method in class */
    private boolean m742i() {
        return getApplicationContext().getPackageName().equals("com.xiaomi.xmsf") && j() && !com.xiaomi.push.i.m702b((Context) this) && !com.xiaomi.push.i.m699a(getApplicationContext());
    }

    /* renamed from: a, reason: collision with other method in class */
    public fb m744a() {
        return this.f908a;
    }

    /* renamed from: d, reason: collision with other method in class */
    public boolean m753d() {
        fb fbVar = this.f908a;
        return fbVar != null && fbVar.m501b();
    }

    private void c(j jVar) {
        this.f919a.a(jVar);
    }

    /* renamed from: b, reason: collision with other method in class */
    public void m750b() {
        com.xiaomi.push.service.m.a(getApplicationContext()).m813d();
        Iterator it = new ArrayList(this.f922a).iterator();
        while (it.hasNext()) {
            ((n) it.next()).mo540a();
        }
    }

    private void b(Intent intent) {
        long j2;
        es esVar;
        String stringExtra = intent.getStringExtra(an.G);
        String stringExtra2 = intent.getStringExtra(an.K);
        Bundle bundleExtra = intent.getBundleExtra("ext_packet");
        am a2 = am.a();
        if (bundleExtra != null) {
            fo foVar = (fo) a(new fo(bundleExtra), stringExtra, stringExtra2);
            if (foVar == null) {
                return;
            } else {
                esVar = es.a(foVar, a2.a(foVar.k(), foVar.m()).h);
            }
        } else {
            byte[] byteArrayExtra = intent.getByteArrayExtra("ext_raw_packet");
            if (byteArrayExtra != null) {
                try {
                    j2 = Long.parseLong(intent.getStringExtra(an.t));
                } catch (NumberFormatException unused) {
                    j2 = 0;
                }
                String stringExtra3 = intent.getStringExtra(an.u);
                String stringExtra4 = intent.getStringExtra(an.v);
                String stringExtra5 = intent.getStringExtra("ext_chid");
                am.b a3 = a2.a(stringExtra5, String.valueOf(j2));
                if (a3 != null) {
                    es esVar2 = new es();
                    try {
                        esVar2.a(Integer.parseInt(stringExtra5));
                    } catch (NumberFormatException unused2) {
                    }
                    esVar2.a("SECMSG", (String) null);
                    if (TextUtils.isEmpty(stringExtra3)) {
                        stringExtra3 = "xiaomi.com";
                    }
                    esVar2.a(j2, stringExtra3, stringExtra4);
                    esVar2.a(intent.getStringExtra("ext_pkt_id"));
                    esVar2.a(byteArrayExtra, a3.h);
                    com.xiaomi.channel.commonutils.logger.b.m131a("send a message: chid=" + stringExtra5 + ", packetId=" + intent.getStringExtra("ext_pkt_id"));
                    esVar = esVar2;
                }
            }
            esVar = null;
        }
        if (esVar != null) {
            c(new aw(this, esVar));
        }
    }

    private void c(boolean z) {
        try {
            if (com.xiaomi.push.s.m722a()) {
                if (!z) {
                    if (com.xiaomi.push.j.m708a((Context) this)) {
                        Intent intent = new Intent("miui.intent.action.NETWORK_BLOCKED");
                        intent.addFlags(1073741824);
                        sendBroadcast(intent);
                        return;
                    }
                    return;
                }
                if (com.xiaomi.push.j.m708a((Context) this)) {
                    Intent intent2 = new Intent("miui.intent.action.NETWORK_CONNECTED");
                    intent2.addFlags(1073741824);
                    sendBroadcast(intent2);
                }
                for (aa aaVar : (aa[]) this.f923a.toArray(new aa[0])) {
                    aaVar.mo796a();
                }
            }
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
        }
    }

    @Override // com.xiaomi.push.fe
    public void b(fb fbVar) {
        ep.a().b(fbVar);
        c(true);
        this.f917a.m787a();
        if (!ea.m456a() && !m742i()) {
            com.xiaomi.channel.commonutils.logger.b.m131a("reconnection successful, reactivate alarm.");
            ea.a(true);
        }
        Iterator<am.b> it = am.a().m776a().iterator();
        while (it.hasNext()) {
            a(new b(it.next()));
        }
        if (this.f924a || !com.xiaomi.push.j.m708a(getApplicationContext())) {
            return;
        }
        com.xiaomi.push.af.a(getApplicationContext()).a(new Runnable() { // from class: com.xiaomi.push.service.XMPushService.6
            @Override // java.lang.Runnable
            public void run() {
                XMPushService.this.f924a = true;
                try {
                    com.xiaomi.channel.commonutils.logger.b.m131a("try to trigger the wifi digest broadcast.");
                    Object systemService = XMPushService.this.getApplicationContext().getSystemService("MiuiWifiService");
                    if (systemService != null) {
                        com.xiaomi.push.ax.b(systemService, "sendCurrentWifiDigestInfo", new Object[0]);
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    private fp a(fp fpVar, String str, String str2) {
        String valueOf;
        String str3;
        am a2 = am.a();
        List<String> m778a = a2.m778a(str);
        if (m778a.isEmpty()) {
            valueOf = String.valueOf(str);
            str3 = "open channel should be called first before sending a packet, pkg=";
        } else {
            fpVar.o(str);
            String k2 = fpVar.k();
            if (TextUtils.isEmpty(k2)) {
                k2 = m778a.get(0);
                fpVar.l(k2);
            }
            am.b a3 = a2.a(k2, fpVar.m());
            if (!m752c()) {
                valueOf = String.valueOf(k2);
                str3 = "drop a packet as the channel is not connected, chid=";
            } else if (a3 == null || a3.f968a != am.c.binded) {
                valueOf = String.valueOf(k2);
                str3 = "drop a packet as the channel is not opened, chid=";
            } else {
                if (TextUtils.equals(str2, a3.i)) {
                    return fpVar;
                }
                valueOf = String.valueOf(str2);
                str3 = "invalid session. ";
            }
        }
        com.xiaomi.channel.commonutils.logger.b.m131a(str3.concat(valueOf));
        return null;
    }

    public void b(j jVar) {
        this.f919a.a(jVar.f12396a, jVar);
    }

    /* renamed from: c, reason: collision with other method in class */
    public boolean m752c() {
        fb fbVar = this.f908a;
        return fbVar != null && fbVar.m502c();
    }

    private am.b a(String str, Intent intent) {
        am.b a2 = am.a().a(str, intent.getStringExtra(an.t));
        if (a2 == null) {
            a2 = new am.b(this);
        }
        a2.g = intent.getStringExtra(an.w);
        a2.f973b = intent.getStringExtra(an.t);
        a2.c = intent.getStringExtra(an.A);
        a2.f970a = intent.getStringExtra(an.G);
        a2.e = intent.getStringExtra(an.E);
        a2.f = intent.getStringExtra(an.F);
        a2.f972a = intent.getBooleanExtra(an.D, false);
        a2.h = intent.getStringExtra(an.C);
        a2.i = intent.getStringExtra(an.K);
        a2.d = intent.getStringExtra(an.B);
        a2.f969a = this.f918a;
        a2.a((Messenger) intent.getParcelableExtra(an.O));
        a2.f962a = getApplicationContext();
        am.a().a(a2);
        return a2;
    }

    private void b(boolean z) {
        this.f904a = SystemClock.elapsedRealtime();
        if (!m752c()) {
            a(true);
        } else if (com.xiaomi.push.av.m234a((Context) this)) {
            c(new o(z));
        } else {
            c(new g(17, null));
            a(true);
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public com.xiaomi.push.service.h m745a() {
        return new com.xiaomi.push.service.h();
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m751b() {
        try {
            Class<?> a2 = com.xiaomi.push.s.a(this, "miui.os.Build");
            Field field = a2.getField("IS_CM_CUSTOMIZATION_TEST");
            Field field2 = a2.getField("IS_CU_CUSTOMIZATION_TEST");
            Field field3 = a2.getField("IS_CT_CUSTOMIZATION_TEST");
            if (!field.getBoolean(null) && !field2.getBoolean(null)) {
                if (!field3.getBoolean(null)) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private String a() {
        String m705a = com.xiaomi.push.j.m705a("ro.miui.region");
        return TextUtils.isEmpty(m705a) ? com.xiaomi.push.j.m705a("ro.product.locale.region") : m705a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m746a() {
        if (SystemClock.elapsedRealtime() - this.f904a >= fh.a() && com.xiaomi.push.av.c(this)) {
            b(true);
        }
    }

    public void a(int i2) {
        this.f919a.a(i2);
    }

    public void a(int i2, Exception exc) {
        StringBuilder sb = new StringBuilder("disconnect ");
        sb.append(hashCode());
        sb.append(", ");
        fb fbVar = this.f908a;
        sb.append(fbVar == null ? null : Integer.valueOf(fbVar.hashCode()));
        com.xiaomi.channel.commonutils.logger.b.m131a(sb.toString());
        fb fbVar2 = this.f908a;
        if (fbVar2 != null) {
            fbVar2.b(i2, exc);
            this.f908a = null;
        }
        a(7);
        a(4);
        am.a().a(this, i2);
    }

    private void a(BroadcastReceiver broadcastReceiver) {
        if (broadcastReceiver != null) {
            try {
                unregisterReceiver(broadcastReceiver);
            } catch (IllegalArgumentException e2) {
                com.xiaomi.channel.commonutils.logger.b.a(e2);
            }
        }
    }

    private void a(Intent intent) {
        Bundle extras;
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        String string = extras.getString("digest");
        com.xiaomi.push.service.m.a(getApplicationContext()).m809a(string);
        co.a(this, string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:172:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:180:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(android.content.Intent r16, long r17) {
        /*
            Method dump skipped, instructions count: 2202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.XMPushService.a(android.content.Intent, long):void");
    }

    public void a(es esVar) {
        fb fbVar = this.f908a;
        if (fbVar == null) {
            throw new fj("try send msg while connection is null.");
        }
        fbVar.b(esVar);
    }

    @Override // com.xiaomi.push.fe
    public void a(fb fbVar) {
        com.xiaomi.channel.commonutils.logger.b.c("begin to connect...");
        ep.a().a(fbVar);
    }

    @Override // com.xiaomi.push.fe
    public void a(fb fbVar, int i2, Exception exc) {
        ep.a().a(fbVar, i2, exc);
        if (m742i()) {
            return;
        }
        a(false);
    }

    @Override // com.xiaomi.push.fe
    public void a(fb fbVar, Exception exc) {
        ep.a().a(fbVar, exc);
        c(false);
        if (m742i()) {
            return;
        }
        a(false);
    }

    public void a(j jVar) {
        a(jVar, 0L);
    }

    public void a(j jVar, long j2) {
        try {
            this.f919a.a(jVar, j2);
        } catch (IllegalStateException e2) {
            com.xiaomi.channel.commonutils.logger.b.m131a("can't execute job err = " + e2.getMessage());
        }
    }

    public void a(n nVar) {
        synchronized (this.f922a) {
            this.f922a.add(nVar);
        }
    }

    public void a(am.b bVar) {
        if (bVar != null) {
            long a2 = bVar.a();
            com.xiaomi.channel.commonutils.logger.b.m131a("schedule rebind job in " + (a2 / 1000));
            a(new b(bVar), a2);
        }
    }

    private static void a(String str) {
        if (com.xiaomi.push.n.China.name().equals(str)) {
            ch.a("cn.app.chat.xiaomi.net", "cn.app.chat.xiaomi.net");
            ch.a("cn.app.chat.xiaomi.net", "111.13.141.211:443");
            ch.a("cn.app.chat.xiaomi.net", "39.156.81.172:443");
            ch.a("cn.app.chat.xiaomi.net", "111.202.1.250:443");
            ch.a("cn.app.chat.xiaomi.net", "123.125.102.213:443");
            ch.a("resolver.msg.xiaomi.net", "111.13.142.153:443");
            ch.a("resolver.msg.xiaomi.net", "111.202.1.252:443");
        }
    }

    private void a(String str, int i2) {
        Collection<am.b> m777a = am.a().m777a(str);
        if (m777a != null) {
            for (am.b bVar : m777a) {
                if (bVar != null) {
                    a(new s(bVar, i2, null, null));
                }
            }
        }
        am.a().m780a(str);
    }

    public void a(String str, String str2, int i2, String str3, String str4) {
        am.b a2 = am.a().a(str, str2);
        if (a2 != null) {
            a(new s(a2, i2, str4, str3));
        }
        am.a().m781a(str, str2);
    }

    public void a(final String str, final byte[] bArr, boolean z) {
        Collection<am.b> m777a = am.a().m777a("5");
        if (m777a.isEmpty()) {
            if (z) {
                com.xiaomi.push.service.t.b(str, bArr);
            }
        } else if (m777a.iterator().next().f968a == am.c.binded) {
            a(new j(4) { // from class: com.xiaomi.push.service.XMPushService.3
                @Override // com.xiaomi.push.service.XMPushService.j
                public String a() {
                    return "send mi push message";
                }

                @Override // com.xiaomi.push.service.XMPushService.j
                /* renamed from: a */
                public void mo462a() {
                    try {
                        w.a(XMPushService.this, str, bArr);
                    } catch (fj e2) {
                        com.xiaomi.channel.commonutils.logger.b.a(e2);
                        XMPushService.this.a(10, e2);
                    }
                }
            });
        } else if (z) {
            com.xiaomi.push.service.t.b(str, bArr);
        }
    }

    public void a(boolean z) {
        this.f917a.a(z);
    }

    public void a(byte[] bArr, String str) {
        if (bArr == null) {
            com.xiaomi.push.service.t.a(this, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, "null payload");
            com.xiaomi.channel.commonutils.logger.b.m131a("register request without payload");
            return;
        }
        hc hcVar = new hc();
        try {
            hq.a(hcVar, bArr);
            if (hcVar.f689a == gg.Registration) {
                hg hgVar = new hg();
                try {
                    hq.a(hgVar, hcVar.m617a());
                    a(new com.xiaomi.push.service.s(this, hcVar.b(), hgVar.b(), hgVar.c(), bArr));
                    du.a(getApplicationContext()).a(hcVar.b(), "E100003", hgVar.a(), 6002, null);
                    return;
                } catch (hv e2) {
                    com.xiaomi.channel.commonutils.logger.b.d("app register error. ".concat(String.valueOf(e2)));
                    com.xiaomi.push.service.t.a(this, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, " data action error.");
                    return;
                }
            }
            com.xiaomi.push.service.t.a(this, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, " registration action required.");
            com.xiaomi.channel.commonutils.logger.b.m131a("register request with invalid payload");
        } catch (hv e3) {
            com.xiaomi.channel.commonutils.logger.b.d("app register fail. ".concat(String.valueOf(e3)));
            com.xiaomi.push.service.t.a(this, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, " data container error.");
        }
    }

    public void a(es[] esVarArr) {
        fb fbVar = this.f908a;
        if (fbVar == null) {
            throw new fj("try send msg while connection is null.");
        }
        fbVar.a(esVarArr);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m747a() {
        boolean m234a = com.xiaomi.push.av.m234a((Context) this);
        boolean z = false;
        boolean z2 = am.a().m775a() > 0;
        boolean z3 = !m751b();
        boolean m741h = m741h();
        boolean z4 = !m740g();
        if (m234a && z2 && z3 && m741h && z4) {
            z = true;
        }
        if (!z) {
            com.xiaomi.channel.commonutils.logger.b.e(String.format("not conn, net=%s;cnt=%s;!dis=%s;enb=%s;!spm=%s;", Boolean.valueOf(m234a), Boolean.valueOf(z2), Boolean.valueOf(z3), Boolean.valueOf(m741h), Boolean.valueOf(z4)));
        }
        return z;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m748a(int i2) {
        return this.f919a.m816a(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(Context context) {
        try {
            com.xiaomi.push.ah.a();
            for (int i2 = 100; i2 > 0; i2--) {
                if (com.xiaomi.push.av.b(context)) {
                    com.xiaomi.channel.commonutils.logger.b.m131a("network connectivity ok.");
                    return true;
                }
                try {
                    Thread.sleep(100L);
                } catch (Exception unused) {
                }
            }
            return false;
        } catch (Exception unused2) {
            return true;
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    private boolean m735a(String str, Intent intent) {
        am.b a2 = am.a().a(str, intent.getStringExtra(an.t));
        boolean z = false;
        if (a2 == null || str == null) {
            return false;
        }
        String stringExtra = intent.getStringExtra(an.K);
        String stringExtra2 = intent.getStringExtra(an.C);
        if (!TextUtils.isEmpty(a2.i) && !TextUtils.equals(stringExtra, a2.i)) {
            com.xiaomi.channel.commonutils.logger.b.m131a("session changed. old session=" + a2.i + ", new session=" + stringExtra + " chid = " + str);
            z = true;
        }
        if (stringExtra2.equals(a2.h)) {
            return z;
        }
        com.xiaomi.channel.commonutils.logger.b.m131a("security changed. chid = " + str + " sechash = " + com.xiaomi.push.bb.a(stringExtra2));
        return true;
    }

    /* renamed from: a, reason: collision with other method in class */
    private int[] m736a() {
        String[] split;
        String a2 = ah.a(getApplicationContext()).a(gl.FallDownTimeRange.a(), "");
        if (!TextUtils.isEmpty(a2) && (split = a2.split(",")) != null && split.length >= 2) {
            int[] iArr = new int[2];
            try {
                iArr[0] = Integer.valueOf(split[0]).intValue();
                int intValue = Integer.valueOf(split[1]).intValue();
                iArr[1] = intValue;
                int i2 = iArr[0];
                if (i2 >= 0 && i2 <= 23 && intValue >= 0 && intValue <= 23 && i2 != intValue) {
                    return iArr;
                }
            } catch (NumberFormatException e2) {
                com.xiaomi.channel.commonutils.logger.b.d("parse falldown time range failure: ".concat(String.valueOf(e2)));
            }
        }
        return null;
    }
}
