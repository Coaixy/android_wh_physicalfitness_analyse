package com.xiaomi.push.service;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import com.xiaomi.push.es;
import com.xiaomi.push.fn;
import com.xiaomi.push.fo;
import com.xiaomi.push.fp;
import com.xiaomi.push.fr;
import com.xiaomi.push.service.am;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private u f12391a = new u();

    public am.b a(es esVar) {
        Collection<am.b> m777a = am.a().m777a(Integer.toString(esVar.a()));
        if (m777a.isEmpty()) {
            return null;
        }
        Iterator<am.b> it = m777a.iterator();
        if (m777a.size() == 1) {
            return it.next();
        }
        String g = esVar.g();
        while (it.hasNext()) {
            am.b next = it.next();
            if (TextUtils.equals(g, next.f973b)) {
                return next;
            }
        }
        return null;
    }

    public am.b a(fp fpVar) {
        Collection<am.b> m777a = am.a().m777a(fpVar.k());
        if (m777a.isEmpty()) {
            return null;
        }
        Iterator<am.b> it = m777a.iterator();
        if (m777a.size() == 1) {
            return it.next();
        }
        String m = fpVar.m();
        String l = fpVar.l();
        while (it.hasNext()) {
            am.b next = it.next();
            if (TextUtils.equals(m, next.f973b) || TextUtils.equals(l, next.f973b)) {
                return next;
            }
        }
        return null;
    }

    public static String a(am.b bVar) {
        StringBuilder sb;
        String str;
        if ("9".equals(bVar.g)) {
            sb = new StringBuilder();
            sb.append(bVar.f970a);
            str = ".permission.MIMC_RECEIVE";
        } else {
            sb = new StringBuilder();
            sb.append(bVar.f970a);
            str = ".permission.MIPUSH_RECEIVE";
        }
        sb.append(str);
        return sb.toString();
    }

    @SuppressLint({"WrongConstant"})
    public void a(Context context) {
        if ("com.xiaomi.xmsf".equals(context.getPackageName())) {
            Intent intent = new Intent();
            intent.setAction("com.xiaomi.push.service_started");
            if (com.xiaomi.push.j.m713c()) {
                intent.addFlags(16777216);
            }
            com.xiaomi.channel.commonutils.logger.b.m131a("[Bcst] send ***.push.service_started broadcast to inform push service has started.");
            intent.setPackage("com.android.mms");
            context.sendBroadcast(intent);
        }
    }

    private static void a(Context context, Intent intent, am.b bVar) {
        if ("com.xiaomi.xmsf".equals(context.getPackageName())) {
            context.sendBroadcast(intent);
        } else {
            context.sendBroadcast(intent, a(bVar));
        }
    }

    @SuppressLint({"DefaultLocale"})
    public void a(Context context, am.b bVar, int i) {
        if ("5".equalsIgnoreCase(bVar.g)) {
            return;
        }
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.channel_closed");
        intent.setPackage(bVar.f970a);
        intent.putExtra(an.w, bVar.g);
        intent.putExtra("ext_reason", i);
        intent.putExtra(an.t, bVar.f973b);
        intent.putExtra(an.K, bVar.i);
        if (bVar.f964a == null || !"9".equals(bVar.g)) {
            com.xiaomi.channel.commonutils.logger.b.m131a(String.format("[Bcst] notify channel closed. %s,%s,%d", bVar.g, bVar.f970a, Integer.valueOf(i)));
            a(context, intent, bVar);
            return;
        }
        try {
            bVar.f964a.send(Message.obtain(null, 17, intent));
        } catch (RemoteException unused) {
            bVar.f964a = null;
            StringBuilder sb = new StringBuilder("peer may died: ");
            String str = bVar.f973b;
            sb.append(str.substring(str.lastIndexOf(64)));
            com.xiaomi.channel.commonutils.logger.b.m131a(sb.toString());
        }
    }

    public void a(Context context, am.b bVar, String str, String str2) {
        if (bVar == null) {
            com.xiaomi.channel.commonutils.logger.b.d("error while notify kick by server!");
            return;
        }
        if ("5".equalsIgnoreCase(bVar.g)) {
            com.xiaomi.channel.commonutils.logger.b.d("mipush kicked by server");
            return;
        }
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.kicked");
        intent.setPackage(bVar.f970a);
        intent.putExtra("ext_kick_type", str);
        intent.putExtra("ext_kick_reason", str2);
        intent.putExtra("ext_chid", bVar.g);
        intent.putExtra(an.t, bVar.f973b);
        intent.putExtra(an.K, bVar.i);
        com.xiaomi.channel.commonutils.logger.b.m131a(String.format("[Bcst] notify packet(blob) arrival. %s,%s,%s", bVar.g, bVar.f970a, str2));
        a(context, intent, bVar);
    }

    @SuppressLint({"DefaultLocale"})
    public void a(Context context, am.b bVar, boolean z, int i, String str) {
        if ("5".equalsIgnoreCase(bVar.g)) {
            this.f12391a.a(context, bVar, z, i, str);
            return;
        }
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.channel_opened");
        intent.setPackage(bVar.f970a);
        intent.putExtra("ext_succeeded", z);
        if (!z) {
            intent.putExtra("ext_reason", i);
        }
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("ext_reason_msg", str);
        }
        intent.putExtra("ext_chid", bVar.g);
        intent.putExtra(an.t, bVar.f973b);
        intent.putExtra(an.K, bVar.i);
        com.xiaomi.channel.commonutils.logger.b.m131a(String.format("[Bcst] notify channel open result. %s,%s,%b,%d", bVar.g, bVar.f970a, Boolean.valueOf(z), Integer.valueOf(i)));
        a(context, intent, bVar);
    }

    public void a(XMPushService xMPushService, String str, es esVar) {
        am.b a2 = a(esVar);
        if (a2 == null) {
            com.xiaomi.channel.commonutils.logger.b.d("error while notify channel closed! channel " + str + " not registered");
            return;
        }
        if ("5".equalsIgnoreCase(str)) {
            this.f12391a.a(xMPushService, esVar, a2);
            return;
        }
        String str2 = a2.f970a;
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.new_msg");
        intent.setPackage(str2);
        intent.putExtra("ext_rcv_timestamp", SystemClock.elapsedRealtime());
        intent.putExtra("ext_chid", str);
        intent.putExtra("ext_raw_packet", esVar.m478a(a2.h));
        intent.putExtra(an.K, a2.i);
        intent.putExtra(an.C, a2.h);
        if (e.a(esVar)) {
            intent.putExtra("ext_downward_pkt_id", esVar.e());
        }
        if (a2.f964a != null) {
            try {
                a2.f964a.send(Message.obtain(null, 17, intent));
                com.xiaomi.channel.commonutils.logger.b.m131a("message was sent by messenger for chid=".concat(String.valueOf(str)));
                return;
            } catch (RemoteException unused) {
                a2.f964a = null;
                StringBuilder sb = new StringBuilder("peer may died: ");
                String str3 = a2.f973b;
                sb.append(str3.substring(str3.lastIndexOf(64)));
                com.xiaomi.channel.commonutils.logger.b.m131a(sb.toString());
            }
        }
        if ("com.xiaomi.xmsf".equals(str2)) {
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.m131a(String.format("[Bcst] notify packet(blob) arrival. %s,%s,%s", a2.g, a2.f970a, esVar.e()));
        if (e.a(esVar)) {
            at.a().a(esVar.e(), SystemClock.elapsedRealtime());
        }
        a(xMPushService, intent, a2);
    }

    public void a(XMPushService xMPushService, String str, fp fpVar) {
        String str2;
        am.b a2 = a(fpVar);
        if (a2 == null) {
            com.xiaomi.channel.commonutils.logger.b.d("error while notify channel closed! channel " + str + " not registered");
            return;
        }
        if ("5".equalsIgnoreCase(str)) {
            this.f12391a.a(xMPushService, fpVar, a2);
            return;
        }
        String str3 = a2.f970a;
        if (fpVar instanceof fo) {
            str2 = "com.xiaomi.push.new_msg";
        } else if (fpVar instanceof fn) {
            str2 = "com.xiaomi.push.new_iq";
        } else {
            if (!(fpVar instanceof fr)) {
                com.xiaomi.channel.commonutils.logger.b.d("unknown packet type, drop it");
                return;
            }
            str2 = "com.xiaomi.push.new_pres";
        }
        Intent intent = new Intent();
        intent.setAction(str2);
        intent.setPackage(str3);
        intent.putExtra("ext_chid", str);
        intent.putExtra("ext_packet", fpVar.a());
        intent.putExtra(an.K, a2.i);
        intent.putExtra(an.C, a2.h);
        com.xiaomi.channel.commonutils.logger.b.m131a(String.format("[Bcst] notify packet arrival. %s,%s,%s", a2.g, a2.f970a, fpVar.j()));
        if ("3".equalsIgnoreCase(str)) {
            intent.putExtra(an.x, fpVar.f501a);
            intent.putExtra(an.y, System.currentTimeMillis());
        }
        a(xMPushService, intent, a2);
    }
}
