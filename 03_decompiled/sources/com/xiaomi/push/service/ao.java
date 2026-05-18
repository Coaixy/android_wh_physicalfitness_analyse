package com.xiaomi.push.service;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.xiaomi.push.cd;
import com.xiaomi.push.cg;
import com.xiaomi.push.ch;
import com.xiaomi.push.dp;
import com.xiaomi.push.dq;
import com.xiaomi.push.ej;
import com.xiaomi.push.ep;
import com.xiaomi.push.eq;
import com.xiaomi.push.fb;
import com.xiaomi.push.fy;
import com.xiaomi.push.service.ax;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ao extends ax.a implements ch.a {

    /* renamed from: a, reason: collision with root package name */
    private long f12362a;

    /* renamed from: a, reason: collision with other field name */
    private XMPushService f979a;

    public static class a implements ch.b {
        @Override // com.xiaomi.push.ch.b
        public String a(String str) {
            Uri.Builder buildUpon = Uri.parse(str).buildUpon();
            buildUpon.appendQueryParameter("sdkver", com.huawei.openalliance.ad.beans.inner.a.Code);
            buildUpon.appendQueryParameter("osver", String.valueOf(Build.VERSION.SDK_INT));
            buildUpon.appendQueryParameter("os", fy.a(com.xiaomi.push.j.e()));
            buildUpon.appendQueryParameter("mi", String.valueOf(com.xiaomi.push.s.a()));
            String builder = buildUpon.toString();
            com.xiaomi.channel.commonutils.logger.b.c("fetch bucket from : ".concat(String.valueOf(builder)));
            URL url = new URL(builder);
            int port = url.getPort() == -1 ? 80 : url.getPort();
            try {
                long currentTimeMillis = System.currentTimeMillis();
                String a2 = com.xiaomi.push.av.a(com.xiaomi.push.s.m720a(), url);
                eq.a(url.getHost() + ":" + port, (int) (System.currentTimeMillis() - currentTimeMillis), null);
                return a2;
            } catch (IOException e) {
                eq.a(url.getHost() + ":" + port, -1, e);
                throw e;
            }
        }
    }

    public static class b extends ch {
        public b(Context context, cg cgVar, ch.b bVar, String str) {
            super(context, cgVar, bVar, str);
        }

        @Override // com.xiaomi.push.ch
        public String a(ArrayList<String> arrayList, String str, String str2, boolean z) {
            try {
                if (ep.m465a().m470a()) {
                    str2 = ax.m789a();
                }
                return super.a(arrayList, str, str2, z);
            } catch (IOException e) {
                eq.a(0, ej.GSLB_ERR.a(), 1, null, com.xiaomi.push.av.b(ch.f12103a) ? 1 : 0);
                throw e;
            }
        }
    }

    public ao(XMPushService xMPushService) {
        this.f979a = xMPushService;
    }

    @Override // com.xiaomi.push.ch.a
    public ch a(Context context, cg cgVar, ch.b bVar, String str) {
        return new b(context, cgVar, bVar, str);
    }

    @Override // com.xiaomi.push.service.ax.a
    public void a(dp.a aVar) {
    }

    @Override // com.xiaomi.push.service.ax.a
    public void a(dq.b bVar) {
        cd b2;
        if (bVar.m381b() && bVar.m380a() && System.currentTimeMillis() - this.f12362a > 3600000) {
            com.xiaomi.channel.commonutils.logger.b.m131a("fetch bucket :" + bVar.m380a());
            this.f12362a = System.currentTimeMillis();
            ch a2 = ch.a();
            a2.m314a();
            a2.m317b();
            fb m744a = this.f979a.m744a();
            if (m744a == null || (b2 = a2.b(m744a.m496a().c())) == null) {
                return;
            }
            ArrayList<String> m301a = b2.m301a();
            Iterator<String> it = m301a.iterator();
            while (it.hasNext()) {
                if (it.next().equals(m744a.mo497a())) {
                    return;
                }
            }
            if (m301a.isEmpty()) {
                return;
            }
            com.xiaomi.channel.commonutils.logger.b.m131a("bucket changed, force reconnect");
            this.f979a.a(0, (Exception) null);
            this.f979a.a(false);
        }
    }

    public static void a(XMPushService xMPushService) {
        ao aoVar = new ao(xMPushService);
        ax.a().a(aoVar);
        synchronized (ch.class) {
            ch.a(aoVar);
            ch.a(xMPushService, null, new a(), "0", "push", "2.2");
        }
    }
}
