package com.igexin.push.core.d;

import android.content.Context;
import android.text.TextUtils;
import com.getui.gtc.api.GtcManager;
import com.getui.gtc.api.SdkInfo;
import com.igexin.push.config.SDKUrlConfig;
import com.igexin.push.config.a.AnonymousClass9;
import com.igexin.push.core.d.f;
import com.igexin.push.core.m;
import com.igexin.push.core.n;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class a implements e {

    /* renamed from: a, reason: collision with root package name */
    private static final String f6124a = "DycSdkConfig";
    private Map<String, String> b = new HashMap();

    private int a(String str, int i) {
        if (!b(str)) {
            return i;
        }
        try {
            return Integer.valueOf(a(str)).intValue();
        } catch (Exception unused) {
            return i;
        }
    }

    private static void d() {
        String str = com.igexin.push.core.e.f6143a;
        String str2 = com.igexin.push.core.e.A;
        GtcManager.getInstance().loadSdk(new SdkInfo.Builder().appid(com.igexin.push.core.e.f6143a).cid(com.igexin.push.core.e.A).moduleName(com.igexin.push.core.b.j).version("3.3.12.0").build());
    }

    private static /* synthetic */ void e() {
        String str = com.igexin.push.core.e.f6143a;
        String str2 = com.igexin.push.core.e.A;
        GtcManager.getInstance().loadSdk(new SdkInfo.Builder().appid(com.igexin.push.core.e.f6143a).cid(com.igexin.push.core.e.A).moduleName(com.igexin.push.core.b.j).version("3.3.12.0").build());
    }

    @Override // com.igexin.push.core.d.e
    public final Map<String, String> b() {
        return a(true);
    }

    @Override // com.igexin.push.core.d.e
    public final boolean c() {
        com.igexin.c.a.c.a.a("DycSdkConfig| parse config success", new Object[0]);
        return true;
    }

    private Boolean a(String str, Boolean bool) {
        if (!b(str)) {
            return bool;
        }
        try {
            return Boolean.valueOf(a(str));
        } catch (Exception unused) {
            return bool;
        }
    }

    private boolean b(String str) {
        Map<String, String> map = this.b;
        if (map == null) {
            return false;
        }
        return map.containsKey(str);
    }

    private Long a(String str, Long l) {
        if (!b(str)) {
            return l;
        }
        try {
            return Long.valueOf(a(str));
        } catch (Exception unused) {
            return l;
        }
    }

    private String a(String str) {
        return this.b.get(str);
    }

    private String a(String str, String str2) {
        if (!b(str)) {
            return str2;
        }
        try {
            String a2 = a(str);
            return TextUtils.isEmpty(a2) ? str2 : a2;
        } catch (Exception unused) {
            return str2;
        }
    }

    @Override // com.igexin.push.core.d.e
    public final Map<String, String> a() {
        return a(false);
    }

    private static Map<String, String> a(Context context, f fVar) {
        return com.getui.gtc.dyc.b.a.a(context, fVar.f6140a);
    }

    private Map<String, String> a(boolean z) {
        SDKUrlConfig.getConfigServiceUrl();
        String str = com.igexin.push.core.e.f6143a;
        Map<String, String> a2 = a(com.igexin.push.core.e.l, new f.a().b(com.igexin.push.core.b.j).a(SDKUrlConfig.getConfigServiceUrl()).f("3.3.12.0").c(com.igexin.push.core.e.f6143a).d(com.igexin.push.core.e.A).e(com.getui.gtc.dyc.b.b.f4721a).a(z ? 1L : 86400000L).a(new g() { // from class: com.igexin.push.core.d.a.1
            @Override // com.igexin.push.core.d.g
            public final void a(String str2) {
                com.igexin.c.a.c.a.a(a.f6124a, str2);
                com.igexin.c.a.c.a.a("DycSdkConfig| get gtc config error ,message is : ".concat(String.valueOf(str2)), new Object[0]);
            }

            @Override // com.igexin.push.core.d.g
            public final void a(Map<String, String> map) {
                a.this.a(map);
                String str2 = com.igexin.push.core.e.f6143a;
                String str3 = com.igexin.push.core.e.A;
                GtcManager.getInstance().loadSdk(new SdkInfo.Builder().appid(com.igexin.push.core.e.f6143a).cid(com.igexin.push.core.e.A).moduleName(com.igexin.push.core.b.j).version("3.3.12.0").build());
            }
        }).a());
        a(a2);
        return a2;
    }

    @Override // com.igexin.push.core.d.e
    public final boolean a(Map<String, String> map) {
        if (map != null) {
            try {
            } catch (Throwable th) {
                com.igexin.c.a.c.a.a(th);
                com.igexin.c.a.c.a.a(f6124a, th.toString());
            }
            if (map.size() != 0) {
                this.b = map;
                com.igexin.c.a.c.a.a("DycSdkConfig|parse sdk config from server resp = " + this.b.toString(), new Object[0]);
                com.igexin.push.config.d.j = a("sdk.feature.sendmessage.enable", Boolean.valueOf(com.igexin.push.config.d.j)).booleanValue();
                com.igexin.push.config.d.h = a("sdk.readlocalcell.enable", Boolean.valueOf(com.igexin.push.config.d.h)).booleanValue();
                com.igexin.push.config.d.g = a("sdk.domainbackup.enable", Boolean.valueOf(com.igexin.push.config.d.g)).booleanValue();
                boolean booleanValue = a("sdk.feature.setsilenttime.enable", Boolean.valueOf(com.igexin.push.config.d.l)).booleanValue();
                com.igexin.push.config.d.l = booleanValue;
                if (!booleanValue && com.igexin.push.config.d.c != 0) {
                    m.a();
                    m.a(12, 0);
                }
                com.igexin.push.config.d.k = a("sdk.feature.settag.enable", Boolean.valueOf(com.igexin.push.config.d.k)).booleanValue();
                com.igexin.push.config.d.m = a("sdk.feature.setheartbeatinterval.enable", Boolean.valueOf(com.igexin.push.config.d.m)).booleanValue();
                com.igexin.push.config.d.n = a("sdk.feature.setsockettimeout.enable", Boolean.valueOf(com.igexin.push.config.d.n)).booleanValue();
                com.igexin.push.config.d.q = a("sdk.report.initialize.enable", Boolean.valueOf(com.igexin.push.config.d.q)).booleanValue();
                com.igexin.push.config.d.o = a("sdk.feature.feedback.enable", Boolean.valueOf(com.igexin.push.config.d.o)).booleanValue();
                com.igexin.push.config.d.p = a("sdk.daemon.enable", Boolean.valueOf(com.igexin.push.config.d.p)).booleanValue();
                com.igexin.push.config.d.x = a("sdk.polling.dis.cnt", com.igexin.push.config.d.x);
                com.igexin.push.config.d.y = a("sdk.polling.login.interval", Long.valueOf(com.igexin.push.config.d.y)).longValue();
                com.igexin.push.config.d.z = a("sdk.polling.exit.heartbeat.cnt", com.igexin.push.config.d.z);
                com.igexin.push.config.d.N = a("sdk.ral.send.maxcnt", com.igexin.push.config.d.N);
                com.igexin.push.config.d.A = a("sdk.httpdata.maxsize", com.igexin.push.config.d.A);
                com.igexin.push.config.d.B = a("sdk.hide.righticon.blacklist", com.igexin.push.config.d.B);
                String a2 = a("sdk.taskid.blacklist", com.igexin.push.config.d.C);
                com.igexin.push.config.d.C = a2;
                if (TextUtils.isEmpty(a2)) {
                    com.igexin.push.config.d.C = "none";
                } else {
                    n.a();
                    n.b();
                }
                com.igexin.push.config.d.E = a("sdk.applink.feedback.enable", Boolean.valueOf(com.igexin.push.config.d.E)).booleanValue();
                String a3 = a("sdk.applink.domains", com.igexin.push.config.d.F);
                com.igexin.push.config.d.F = a3;
                if (TextUtils.isEmpty(a3)) {
                    com.igexin.push.config.d.F = "none";
                }
                String a4 = a("sdk.del.alarm.brand", com.igexin.push.config.d.G);
                com.igexin.push.config.d.G = a4;
                if (TextUtils.isEmpty(a4)) {
                    com.igexin.push.config.d.G = "none";
                }
                com.igexin.push.config.d.L = a("sdk.vivopush.enable", Boolean.valueOf(com.igexin.push.config.d.L)).booleanValue();
                com.igexin.push.config.d.O = a("sdk.upload.gzip.limit", Long.valueOf(com.igexin.push.config.d.O)).longValue();
                com.igexin.push.config.d.M = a("sdk.multiPuh.stoplist", com.igexin.push.config.d.M);
                com.igexin.push.config.d.P = a("sdk.startservice.limit", com.igexin.push.config.d.P);
                com.igexin.push.config.d.D = a("sdk.miui.wakeup.enable", Boolean.valueOf(com.igexin.push.config.d.D)).booleanValue();
                com.igexin.push.config.d.f6051a = a("sdk.querytag.interval", Long.valueOf(com.igexin.push.config.d.f6051a)).longValue();
                com.igexin.push.config.d.Q = a("sdk.zxsdk.enable", Boolean.valueOf(com.igexin.push.config.d.Q)).booleanValue();
                com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) com.igexin.push.config.a.a().new AnonymousClass9(com.igexin.push.config.d.Q), true, false);
                com.igexin.push.config.d.R = a("sdk.type253.enable", com.igexin.push.config.d.R);
                com.igexin.push.config.d.S = a("sdk.type253.interval", Long.valueOf(com.igexin.push.config.d.S)).longValue();
                com.igexin.push.config.d.T = a("sdk.dud.enable", Boolean.valueOf(com.igexin.push.config.d.T)).booleanValue();
                com.igexin.push.config.d.U = a("sdk.honorpush.enable", Boolean.valueOf(com.igexin.push.config.d.U)).booleanValue();
                com.igexin.push.config.d.V = a("sdk.type144.enable", Boolean.valueOf(com.igexin.push.config.d.V)).booleanValue();
                com.igexin.push.config.d.W = a("sdk.type144.interval", Long.valueOf(com.igexin.push.config.d.W)).longValue();
                com.igexin.push.config.d.X = a("sdk.use.gtwf.enable", Boolean.valueOf(com.igexin.push.config.d.X)).booleanValue();
                com.igexin.push.config.d.Y = a("sdk.type10.cidnull.delay", com.igexin.push.config.d.Y);
                com.igexin.push.config.d.Z = a("sdk.newhostad.enable", Boolean.valueOf(com.igexin.push.config.d.Z)).booleanValue();
                com.igexin.push.config.d.aa = a("sdk.al.notify.enable", Boolean.valueOf(com.igexin.push.config.d.aa)).booleanValue();
                com.igexin.push.config.d.ab = a("sdk.sd.rf.enable", com.igexin.push.config.d.ab);
                com.igexin.push.config.d.ac = a("sdk.log.al.enable", Boolean.valueOf(com.igexin.push.config.d.ac)).booleanValue();
                com.igexin.push.config.d.ad = a("sdk.notification.failed.feedback.brand", com.igexin.push.config.d.ad);
                com.igexin.push.config.d.ae = a("sdk.radiotype.enable", Boolean.valueOf(com.igexin.push.config.d.ae)).booleanValue();
                return true;
            }
        }
        return false;
    }
}
