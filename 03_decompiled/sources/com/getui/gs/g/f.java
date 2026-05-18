package com.getui.gs.g;

import com.getui.gs.b.e;
import com.getui.gs.h.b;
import com.getui.gs.ias.core.GsConfig;
import com.getui.gtc.base.log.Logger;
import com.getui.gtc.base.util.CommonUtil;
import com.google.android.exoplayer2.ExoPlayer;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.xiaomi.mipush.sdk.Constants;
import com.yfanads.android.adx.thirdpart.filedownload.model.FileDownloadModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f4593a;
    private final AtomicBoolean b;
    private final AtomicBoolean c;
    private final List<com.getui.gs.f.c> d;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final f f4594a = new f(0);
    }

    private f() {
        this.f4593a = new AtomicBoolean(true);
        this.b = new AtomicBoolean(true);
        this.c = new AtomicBoolean(true);
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        arrayList.add(new com.getui.gs.f.d(11));
        arrayList.add(new com.getui.gs.f.d(8));
    }

    private long a(int i) {
        com.getui.gs.b.e eVar;
        AtomicBoolean atomicBoolean;
        eVar = e.a.f4572a;
        long b = eVar.f4571a.b();
        boolean z = false;
        if (i != 8) {
            if (i == 11) {
                atomicBoolean = this.c;
            }
            if (com.getui.gs.a.d.f4569a != 1 && z) {
                return b;
            }
        }
        atomicBoolean = this.f4593a;
        z = atomicBoolean.getAndSet(false);
        return com.getui.gs.a.d.f4569a != 1 ? 0L : 0L;
    }

    private static long d(long j) {
        com.getui.gs.b.e eVar;
        eVar = e.a.f4572a;
        long a2 = eVar.f4571a.a(6);
        return (j <= 0 || Math.abs(j - a2) <= ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) ? a2 : j;
    }

    public final void b() {
        Iterator<com.getui.gs.f.c> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public final void c(long j) throws Throwable {
        com.getui.gs.b.e eVar;
        com.getui.gs.b.e eVar2;
        eVar = e.a.f4572a;
        eVar.f4571a.a(7, j);
        b.a.f4600a.f4599a.d("Type11 onSessionUpdate: session end time updated");
        eVar2 = e.a.f4572a;
        a(11, eVar2.f4571a.a(6), j);
    }

    public /* synthetic */ f(byte b) {
        this();
    }

    private e a(int i, String str, long j, long j2) {
        e eVar = new e();
        long currentTimeMillis = System.currentTimeMillis();
        eVar.b = currentTimeMillis;
        eVar.c = i;
        eVar.e = str;
        eVar.d = currentTimeMillis + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + a(i) + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + j + "#" + j2;
        eVar.f = com.getui.gs.a.d.g();
        eVar.g = com.getui.gs.h.d.b();
        eVar.h = com.getui.gs.a.d.i();
        eVar.i = com.getui.gs.h.a.a.a();
        eVar.j = com.getui.gs.a.d.j();
        eVar.k = com.getui.gs.a.d.n();
        eVar.l = com.getui.gs.a.d.l();
        eVar.m = com.getui.gs.a.d.m();
        return eVar;
    }

    public final void b(long j) throws Throwable {
        com.getui.gs.b.e eVar;
        com.getui.gs.b.e eVar2;
        if (CommonUtil.isAppForeground()) {
            long d = d(j);
            eVar = e.a.f4572a;
            eVar.f4571a.a(4, d);
            eVar2 = e.a.f4572a;
            eVar2.f4571a.a(5, d);
            if (GsConfig.getMinAppActiveDuration() <= 0) {
                b.a.f4600a.f4599a.d("Type8 onNewSession: new session created");
                a(8, d, d);
            }
        }
    }

    public final void a() throws Throwable {
        long currentTimeMillis = System.currentTimeMillis();
        a(currentTimeMillis, false);
        c(currentTimeMillis);
        b();
    }

    public final void a(int i, long j, long j2) throws Throwable {
        com.getui.gs.b.e eVar;
        com.getui.gs.b.e eVar2;
        Logger logger;
        String str;
        if (i == 11 && !com.getui.gs.c.a.a("sdk.ido.type11.enable", true)) {
            logger = b.a.f4600a.f4599a;
            str = "t11 closed";
        } else {
            if (i != 8 || com.getui.gs.c.a.a("sdk.ido.type8.enable", true)) {
                e a2 = a(i, com.getui.gs.h.f.a(com.getui.gs.a.d.d(), com.getui.gs.a.d.f(), j), j, j2);
                eVar = e.a.f4572a;
                com.getui.gs.b.f fVar = eVar.c;
                e a3 = fVar.a(a2.e, a2.c);
                if (a3 == null) {
                    fVar.a(a2);
                } else {
                    JSONObject jSONObject = a3.n;
                    jSONObject.put(FileDownloadModel.TOTAL, c.a(i, jSONObject.getString(FileDownloadModel.TOTAL)));
                    a2.a(jSONObject);
                    fVar.a(a3, a2);
                }
                if (i == 11 || i == 8) {
                    com.getui.gs.g.a aVar = new com.getui.gs.g.a();
                    aVar.b = a2.b;
                    aVar.d = a2.e;
                    aVar.c = i;
                    aVar.e = j;
                    aVar.f = j2;
                    eVar2 = e.a.f4572a;
                    eVar2.d.a(aVar, c.a(i));
                    return;
                }
                return;
            }
            logger = b.a.f4600a.f4599a;
            str = "t8 closed";
        }
        logger.d(str);
    }

    public final void a(long j) throws Throwable {
        if (CommonUtil.isAppForeground() && this.b.getAndSet(false)) {
            b(j);
        }
    }

    public final void a(long j, boolean z) throws Throwable {
        com.getui.gs.b.e eVar;
        com.getui.gs.b.e eVar2;
        if (z || CommonUtil.isAppForeground()) {
            eVar = e.a.f4572a;
            eVar.f4571a.a(5, j);
            b.a.f4600a.f4599a.d("Type8 onSessionUpdate: session end time updated");
            eVar2 = e.a.f4572a;
            long d = eVar2.f4571a.d();
            long j2 = j - d;
            if (j2 >= GsConfig.getMinAppActiveDuration() && j2 <= GsConfig.getMaxAppActiveDuration()) {
                a(8, d, j);
                return;
            }
            b.a.f4600a.f4599a.d("Type8 onSessionUpdate: the session duration " + j2 + " is invalid, must be the area of " + GsConfig.getMinAppActiveDuration() + Constants.WAVE_SEPARATOR + GsConfig.getMaxAppActiveDuration());
        }
    }
}
