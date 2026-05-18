package com.kwad.sdk.ip.direct;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.NetworkMonitor;
import com.kwad.sdk.core.response.model.HttpDnsInfo;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.a.f;
import com.kwad.sdk.service.a.h;
import com.tianmu.http.constant.HttpConstant;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    private static int bfN = -1;
    private static volatile boolean bfO;
    private static c bfW;
    private static HandlerThread bfX;
    private static Handler bfY;
    private static List<HttpDnsInfo.IpInfo> bfP = new CopyOnWriteArrayList();
    private static List<HttpDnsInfo.IpInfo> bfQ = new CopyOnWriteArrayList();
    private static List<HttpDnsInfo.IpInfo> bfR = new CopyOnWriteArrayList();
    private static List<c> bfS = new CopyOnWriteArrayList();
    private static List<c> bfT = new CopyOnWriteArrayList();
    private static PriorityBlockingQueue<c> bfU = new PriorityBlockingQueue<>();
    private static AtomicInteger bfV = new AtomicInteger(0);
    private static volatile boolean bfZ = false;
    private static float bga = -1.0f;
    private static float bgb = -1.0f;
    private static float bgc = -1.0f;
    private static int bgd = 0;
    private static volatile boolean bge = false;
    private static volatile boolean bgf = false;
    private static NetworkMonitor.a bgg = new NetworkMonitor.a() { // from class: com.kwad.sdk.ip.direct.a.1
        @Override // com.kwad.sdk.core.NetworkMonitor.a
        public final void a(NetworkMonitor.NetworkState networkState) {
            com.kwad.sdk.core.d.c.d("IpDirect_Helper", "*********onNetworkChange");
            if (!a.bgf) {
                a.access$002(true);
            } else {
                a.access$102(true);
                com.kwad.sdk.core.d.c.d("IpDirect_Helper", "*********onNetworkChange sHasNetChanged true");
            }
        }
    };
    private static Runnable bgh = new Runnable() { // from class: com.kwad.sdk.ip.direct.a.3
        @Override // java.lang.Runnable
        public final void run() {
            a.Ra();
        }
    };

    private static void P(List<HttpDnsInfo.IpInfo> list) {
        b(list, bfS);
        if (bfS.isEmpty()) {
            return;
        }
        Iterator<c> it = bfS.iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            f += it.next().Rq();
        }
        bga = f / bfS.size();
    }

    private static void Q(List<HttpDnsInfo.IpInfo> list) {
        b(list, bfT);
        if (bfT.isEmpty()) {
            return;
        }
        int i = 0;
        float f = 0.0f;
        for (c cVar : bfT) {
            if (cVar != null) {
                i += cVar.getWeight();
                f += cVar.getWeight() * cVar.Rq();
            }
        }
        if (i != 0) {
            bgb = f / i;
        }
    }

    private static void QV() {
        Handler handler;
        if (bfZ || (handler = bfY) == null) {
            return;
        }
        handler.obtainMessage(1).sendToTarget();
    }

    public static String QW() {
        c cVar = bfW;
        return cVar != null ? cVar.getIp() : "";
    }

    public static float QX() {
        return bga;
    }

    public static float QY() {
        return bgb;
    }

    public static float QZ() {
        return bgc;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void Ra() {
        Rf();
        List<HttpDnsInfo.IpInfo> list = bfP;
        List<HttpDnsInfo.IpInfo> list2 = bfQ;
        clear();
        if (bfZ) {
            com.kwad.sdk.core.d.c.d("IpDirect_Helper", "is picking return");
            return;
        }
        com.kwad.sdk.core.d.c.d("IpDirect_Helper", "start pick");
        bfZ = true;
        P(list);
        Q(list2);
        if (bfS.isEmpty() && bfT.isEmpty()) {
            h hVar = (h) ServiceProvider.get(h.class);
            if (hVar == null) {
                bfZ = false;
                return;
            } else {
                if (!hVar.FQ()) {
                    com.kwad.sdk.core.d.c.d("IpDirect_Helper", "isIpPreferEnable:false");
                    bfZ = false;
                    return;
                }
                Rd();
            }
        }
        bfZ = false;
        com.kwad.sdk.core.d.c.d("IpDirect_Helper", "end pick");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void Rb() {
        if (Rc()) {
            return;
        }
        Re();
    }

    private static boolean Rc() {
        List<c> list = bfS;
        List<c> list2 = bfT;
        if (!list.isEmpty()) {
            bfW = list.get(new Random().nextInt(list.size()));
            com.kwad.sdk.core.d.c.d("IpDirect_Helper", "set from recommend:" + bfW);
            bgd = 1;
            return true;
        }
        int i = 0;
        if (list2.isEmpty()) {
            return false;
        }
        Random random = new Random();
        int i2 = 0;
        for (c cVar : list2) {
            if (cVar != null) {
                i2 += cVar.getWeight();
            }
        }
        if (i2 <= 0) {
            return false;
        }
        int nextInt = random.nextInt(i2);
        int i3 = 0;
        while (true) {
            if (i3 >= list2.size()) {
                break;
            }
            if (list2.get(i3) != null) {
                nextInt -= list2.get(i3).getWeight();
            }
            if (nextInt < 0) {
                i = i3;
                break;
            }
            i3++;
        }
        bfW = list2.get(i);
        com.kwad.sdk.core.d.c.d("IpDirect_Helper", "set from backUp:" + bfW);
        bgd = 2;
        return true;
    }

    private static void Rd() {
        List<HttpDnsInfo.IpInfo> list = bfR;
        if (list.isEmpty()) {
            return;
        }
        for (HttpDnsInfo.IpInfo ipInfo : list) {
            if (ipInfo != null && !TextUtils.isEmpty(ipInfo.ip)) {
                c f = b.f(ipInfo.ip, bfN);
                if (f.isSuccess()) {
                    bfU.offer(f);
                }
            }
        }
        c peek = bfU.peek();
        if (peek != null) {
            bgc = peek.Rq();
        }
    }

    private static void Re() {
        if (bfU.isEmpty()) {
            return;
        }
        c peek = bfU.peek();
        if (peek.Rq() < bfN) {
            bfW = peek;
            com.kwad.sdk.core.d.c.d("IpDirect_Helper", "set from Other:" + bfW);
            bgd = 3;
        }
    }

    private static void Rf() {
        if (bfN == -1) {
            h hVar = (h) ServiceProvider.get(h.class);
            if (hVar != null) {
                bfN = hVar.FR();
            } else {
                bfN = 200;
            }
        }
    }

    private static boolean Rg() {
        if (bge) {
            com.kwad.sdk.core.d.c.d("IpDirect_Helper", "sHasNetChanged direct can not use");
            return false;
        }
        int i = bfV.get();
        com.kwad.sdk.core.d.c.d("IpDirect_Helper", "value:" + i);
        return i <= 3;
    }

    private static void Rh() {
        bfV.getAndIncrement();
        com.kwad.sdk.core.d.c.d("IpDirect_Helper", "addFailedTimes:" + bfV.intValue());
    }

    public static void Ri() {
        c cVar;
        Handler handler;
        if (!bfO || (cVar = bfW) == null || TextUtils.isEmpty(cVar.getIp()) || (handler = bfY) == null) {
            return;
        }
        handler.obtainMessage(2).sendToTarget();
    }

    public static void Rj() {
        Rh();
        Rk();
        Rl();
        bgd = 0;
        Rb();
        Ra();
    }

    private static void Rk() {
        HttpDnsInfo.IpInfo ipInfo;
        HttpDnsInfo.IpInfo ipInfo2;
        c cVar = bfW;
        String ip = cVar == null ? "" : cVar.getIp();
        if (TextUtils.isEmpty(ip)) {
            return;
        }
        Iterator<HttpDnsInfo.IpInfo> it = bfP.iterator();
        while (true) {
            ipInfo = null;
            if (!it.hasNext()) {
                ipInfo2 = null;
                break;
            }
            ipInfo2 = it.next();
            if (ipInfo2 != null && TextUtils.equals(ip, ipInfo2.ip)) {
                break;
            }
        }
        if (ipInfo2 != null) {
            bfP.remove(ipInfo2);
            ipInfo2 = null;
        }
        Iterator<HttpDnsInfo.IpInfo> it2 = bfQ.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            HttpDnsInfo.IpInfo next = it2.next();
            if (next != null && TextUtils.equals(ip, next.ip)) {
                ipInfo2 = next;
                break;
            }
        }
        if (ipInfo2 != null) {
            bfQ.remove(ipInfo2);
        } else {
            ipInfo = ipInfo2;
        }
        Iterator<HttpDnsInfo.IpInfo> it3 = bfR.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            HttpDnsInfo.IpInfo next2 = it3.next();
            if (next2 != null && TextUtils.equals(ip, next2.ip)) {
                ipInfo = next2;
                break;
            }
        }
        if (ipInfo != null) {
            bfR.remove(ipInfo);
        }
    }

    private static void Rl() {
        c cVar;
        if (bfW == null) {
            return;
        }
        List<c> list = bfS;
        if (list != null && !list.isEmpty() && bfS.contains(bfW)) {
            bfS.remove(bfW);
            com.kwad.sdk.core.d.c.d("IpDirect_Helper", "sRecommendEntityList remove:" + bfW);
        }
        List<c> list2 = bfT;
        if (list2 != null && !list2.isEmpty()) {
            if (bfT.contains(bfW)) {
                bfT.remove(bfW);
                com.kwad.sdk.core.d.c.d("IpDirect_Helper", "sBackUpIpEntityList remove:" + bfW);
            }
            Iterator<c> it = bfT.iterator();
            while (true) {
                if (!it.hasNext()) {
                    cVar = null;
                    break;
                }
                cVar = it.next();
                if (cVar != null && TextUtils.equals(cVar.getIp(), bfW.getIp())) {
                    com.kwad.sdk.core.d.c.d("IpDirect_Helper", "set removeEntity:" + cVar.getIp());
                    break;
                }
            }
            if (cVar != null) {
                bfT.remove(cVar);
                com.kwad.sdk.core.d.c.d("IpDirect_Helper", "sBackUpIpEntityList remove removeEntity:" + cVar);
            }
        }
        c peek = bfU.peek();
        if (peek != null && peek == bfW) {
            bfU.poll();
        }
        bfW = null;
    }

    public static void a(HttpDnsInfo httpDnsInfo) {
        if (httpDnsInfo == null) {
            return;
        }
        h hVar = (h) ServiceProvider.get(h.class);
        if (hVar == null) {
            com.kwad.sdk.core.d.c.w("IpDirect_Helper", "sdkConfigProvider == null");
            return;
        }
        boolean FP = hVar.FP();
        bfO = FP;
        com.kwad.sdk.core.d.c.d("IpDirect_Helper", "isEnable:" + FP);
        if (FP) {
            com.kwad.sdk.core.d.c.d("IpDirect_Helper", httpDnsInfo.toString());
            List<HttpDnsInfo.IpInfo> list = httpDnsInfo.recommendList;
            bfP = list;
            bfQ = httpDnsInfo.backUpList;
            bfR = httpDnsInfo.otherList;
            if (list.isEmpty() && bfQ.isEmpty() && bfR.isEmpty()) {
                com.kwad.sdk.core.d.c.w("IpDirect_Helper", "HttpDnsInfo is empty");
            } else {
                init();
                QV();
            }
        }
    }

    public static /* synthetic */ boolean access$002(boolean z) {
        bgf = true;
        return true;
    }

    public static /* synthetic */ boolean access$102(boolean z) {
        bge = true;
        return true;
    }

    private static void b(List<HttpDnsInfo.IpInfo> list, List<c> list2) {
        if (list == null) {
            return;
        }
        for (HttpDnsInfo.IpInfo ipInfo : list) {
            if (ipInfo != null && !TextUtils.isEmpty(ipInfo.ip)) {
                com.kwad.sdk.core.d.c.d("IpDirect_Helper", ipInfo.toString());
                c f = b.f(ipInfo.ip, bfN);
                f.eR(ipInfo.weight);
                if (f.isSuccess() && f.Rq() < bfN) {
                    list2.add(f);
                }
            }
        }
    }

    private static void clear() {
        bfS.clear();
        bfT.clear();
        bfU.clear();
    }

    @Nullable
    public static String gK(String str) {
        if (!bfO) {
            com.kwad.sdk.core.d.c.d("IpDirect_Helper", "getIpByHost return by sIpDirectEnable false");
            return "";
        }
        if (gL(str)) {
            com.kwad.sdk.core.d.c.d("IpDirect_Helper", "isHostInvalid:false ：" + str);
            return "";
        }
        if (!Rg()) {
            com.kwad.sdk.core.d.c.d("IpDirect_Helper", "canUseIpDirect:false");
            return "";
        }
        String QW = QW();
        com.kwad.sdk.core.d.c.d("IpDirect_Helper", "getIpByHost ip:" + QW);
        return QW;
    }

    private static boolean gL(String str) {
        boolean z = !TextUtils.equals(HttpConstant.HTTPS + str, com.kwad.sdk.h.EH());
        if (z) {
            com.kwad.sdk.core.d.c.d("IpDirect_Helper", "非核心域名 current host:" + com.kwad.sdk.h.EH() + "try direct host:https://" + str);
        }
        return z;
    }

    public static int getType() {
        return bgd;
    }

    private static void init() {
        if (bfX != null) {
            return;
        }
        HandlerThread handlerThread = new HandlerThread("IpDirectHelper");
        bfX = handlerThread;
        handlerThread.start();
        bfY = new Handler(bfX.getLooper()) { // from class: com.kwad.sdk.ip.direct.a.2
            @Override // android.os.Handler
            public final void handleMessage(@NonNull Message message) {
                int i = message.what;
                if (i == 1) {
                    a.Ra();
                    a.Rb();
                } else {
                    if (i != 2) {
                        return;
                    }
                    a.Rj();
                }
            }
        };
        f fVar = (f) ServiceProvider.get(f.class);
        if (fVar != null) {
            NetworkMonitor.getInstance().a(fVar.getContext(), bgg);
        }
    }
}
