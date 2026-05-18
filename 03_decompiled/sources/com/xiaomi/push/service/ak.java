package com.xiaomi.push.service;

import android.text.TextUtils;
import com.umeng.socialize.net.dplus.CommonNetImpl;
import com.xiaomi.push.cd;
import com.xiaomi.push.ch;
import com.xiaomi.push.dc;
import com.xiaomi.push.dq;
import com.xiaomi.push.ej;
import com.xiaomi.push.eq;
import com.xiaomi.push.es;
import com.xiaomi.push.fc;
import com.xiaomi.push.fm;
import com.xiaomi.push.fn;
import com.xiaomi.push.fo;
import com.xiaomi.push.fp;
import com.xiaomi.push.ga;
import com.xiaomi.push.service.am;
import java.util.Date;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ak {

    /* renamed from: a, reason: collision with root package name */
    private XMPushService f12351a;

    public ak(XMPushService xMPushService) {
        this.f12351a = xMPushService;
    }

    private void c(es esVar) {
        am.b a2;
        String g = esVar.g();
        String num = Integer.toString(esVar.a());
        if (TextUtils.isEmpty(g) || TextUtils.isEmpty(num) || (a2 = am.a().a(num, g)) == null) {
            return;
        }
        ga.a(this.f12351a, a2.f970a, esVar.c(), true, true, System.currentTimeMillis());
    }

    public void a(es esVar) {
        if (5 != esVar.a()) {
            c(esVar);
        }
        try {
            b(esVar);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a("handle Blob chid = " + esVar.a() + " cmd = " + esVar.m473a() + " packetid = " + esVar.e() + " failure ", e);
        }
    }

    public void b(es esVar) {
        am.c cVar;
        int i;
        String m473a = esVar.m473a();
        if (esVar.a() == 0) {
            if ("PING".equals(m473a)) {
                byte[] m477a = esVar.m477a();
                if (m477a != null && m477a.length > 0) {
                    dq.j a2 = dq.j.a(m477a);
                    if (a2.m431b()) {
                        ax.a().a(a2.m429a());
                    }
                }
                if (!"com.xiaomi.xmsf".equals(this.f12351a.getPackageName())) {
                    this.f12351a.m746a();
                }
                if ("1".equals(esVar.e())) {
                    com.xiaomi.channel.commonutils.logger.b.m131a("received a server ping");
                } else {
                    eq.b();
                }
                this.f12351a.m750b();
                return;
            }
            if (!"SYNC".equals(m473a)) {
                if ("NOTIFY".equals(esVar.m473a())) {
                    dq.h a3 = dq.h.a(esVar.m477a());
                    com.xiaomi.channel.commonutils.logger.b.m131a("notify by server err = " + a3.c() + " desc = " + a3.m423a());
                    return;
                }
                return;
            }
            if ("CONF".equals(esVar.m480b())) {
                ax.a().a(dq.b.a(esVar.m477a()));
                return;
            }
            if (TextUtils.equals("U", esVar.m480b())) {
                dq.k a4 = dq.k.a(esVar.m477a());
                dc.a(this.f12351a).a(a4.m433a(), a4.m436b(), new Date(a4.m432a()), new Date(a4.m435b()), a4.c() * 1024, a4.e());
                es esVar2 = new es();
                esVar2.a(0);
                esVar2.a(esVar.m473a(), "UCA");
                esVar2.a(esVar.e());
                XMPushService xMPushService = this.f12351a;
                xMPushService.a(new aw(xMPushService, esVar2));
                return;
            }
            if (TextUtils.equals("P", esVar.m480b())) {
                dq.i a5 = dq.i.a(esVar.m477a());
                es esVar3 = new es();
                esVar3.a(0);
                esVar3.a(esVar.m473a(), "PCA");
                esVar3.a(esVar.e());
                dq.i iVar = new dq.i();
                if (a5.m427a()) {
                    iVar.a(a5.m426a());
                }
                esVar3.a(iVar.m455a(), (String) null);
                XMPushService xMPushService2 = this.f12351a;
                xMPushService2.a(new aw(xMPushService2, esVar3));
                com.xiaomi.channel.commonutils.logger.b.m131a("ACK msgP: id = " + esVar.e());
                return;
            }
            return;
        }
        String num = Integer.toString(esVar.a());
        if ("SECMSG".equals(esVar.m473a())) {
            if (!esVar.m476a()) {
                this.f12351a.m749b().a(this.f12351a, num, esVar);
                return;
            }
            com.xiaomi.channel.commonutils.logger.b.m131a("Recv SECMSG errCode = " + esVar.b() + " errStr = " + esVar.m483c());
            return;
        }
        if (!"BIND".equals(m473a)) {
            if ("KICK".equals(m473a)) {
                dq.g a6 = dq.g.a(esVar.m477a());
                String g = esVar.g();
                String m418a = a6.m418a();
                String m420b = a6.m420b();
                com.xiaomi.channel.commonutils.logger.b.m131a("kicked by server, chid=" + num + " res= " + am.b.a(g) + " type=" + m418a + " reason=" + m420b);
                if (!"wait".equals(m418a)) {
                    this.f12351a.a(num, g, 3, m420b, m418a);
                    am.a().m781a(num, g);
                    return;
                }
                am.b a7 = am.a().a(num, g);
                if (a7 != null) {
                    this.f12351a.a(a7);
                    a7.a(am.c.unbind, 3, 0, m420b, m418a);
                    return;
                }
                return;
            }
            return;
        }
        dq.d a8 = dq.d.a(esVar.m477a());
        String g2 = esVar.g();
        am.b a9 = am.a().a(num, g2);
        if (a9 == null) {
            return;
        }
        if (a8.m394a()) {
            com.xiaomi.channel.commonutils.logger.b.m131a("SMACK: channel bind succeeded, chid=" + esVar.a());
            a9.a(am.c.binded, 1, 0, (String) null, (String) null);
            return;
        }
        String m393a = a8.m393a();
        if ("auth".equals(m393a)) {
            if ("invalid-sig".equals(a8.m395b())) {
                com.xiaomi.channel.commonutils.logger.b.m131a("SMACK: bind error invalid-sig token = " + a9.c + " sec = " + a9.h);
                eq.a(0, ej.BIND_INVALID_SIG.a(), 1, null, 0);
            }
            cVar = am.c.unbind;
            i = 5;
        } else {
            if (!CommonNetImpl.CANCEL.equals(m393a)) {
                if ("wait".equals(m393a)) {
                    this.f12351a.a(a9);
                    a9.a(am.c.unbind, 1, 7, a8.m395b(), m393a);
                }
                com.xiaomi.channel.commonutils.logger.b.m131a("SMACK: channel bind failed, chid=" + num + " reason=" + a8.m395b());
            }
            cVar = am.c.unbind;
            i = 7;
        }
        a9.a(cVar, 1, i, a8.m395b(), m393a);
        am.a().m781a(num, g2);
        com.xiaomi.channel.commonutils.logger.b.m131a("SMACK: channel bind failed, chid=" + num + " reason=" + a8.m395b());
    }

    private void a(fm fmVar) {
        String c = fmVar.c();
        if (TextUtils.isEmpty(c)) {
            return;
        }
        String[] split = c.split(";");
        cd a2 = ch.a().a(fc.a(), false);
        if (a2 == null || split.length <= 0) {
            return;
        }
        a2.a(split);
        this.f12351a.a(20, (Exception) null);
        this.f12351a.a(true);
    }

    private void b(fp fpVar) {
        am.b a2;
        String l = fpVar.l();
        String k = fpVar.k();
        if (TextUtils.isEmpty(l) || TextUtils.isEmpty(k) || (a2 = am.a().a(k, l)) == null) {
            return;
        }
        ga.a(this.f12351a, a2.f970a, ga.a(fpVar.mo514a()), true, true, System.currentTimeMillis());
    }

    public void a(fp fpVar) {
        if (!"5".equals(fpVar.k())) {
            b(fpVar);
        }
        String k = fpVar.k();
        if (TextUtils.isEmpty(k)) {
            k = "1";
            fpVar.l("1");
        }
        if (k.equals("0")) {
            com.xiaomi.channel.commonutils.logger.b.m131a("Received wrong packet with chid = 0 : " + fpVar.mo514a());
        }
        if (fpVar instanceof fn) {
            fm a2 = fpVar.a("kick");
            if (a2 != null) {
                String l = fpVar.l();
                String a3 = a2.a("type");
                String a4 = a2.a("reason");
                com.xiaomi.channel.commonutils.logger.b.m131a("kicked by server, chid=" + k + " res=" + am.b.a(l) + " type=" + a3 + " reason=" + a4);
                if (!"wait".equals(a3)) {
                    this.f12351a.a(k, l, 3, a4, a3);
                    am.a().m781a(k, l);
                    return;
                }
                am.b a5 = am.a().a(k, l);
                if (a5 != null) {
                    this.f12351a.a(a5);
                    a5.a(am.c.unbind, 3, 0, a4, a3);
                    return;
                }
                return;
            }
        } else if (fpVar instanceof fo) {
            fo foVar = (fo) fpVar;
            if ("redir".equals(foVar.b())) {
                fm a6 = foVar.a("hosts");
                if (a6 != null) {
                    a(a6);
                    return;
                }
                return;
            }
        }
        this.f12351a.m749b().a(this.f12351a, k, fpVar);
    }
}
