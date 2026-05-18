package com.kwad.sdk.i;

import android.text.TextUtils;
import com.kwad.sdk.i.e;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class h {
    private final AtomicBoolean bhA;
    private d bhD;
    private g bhE;
    private ConcurrentLinkedQueue<i> bhF;
    private f bhG;
    private final AtomicBoolean mHasInit;
    private static final AtomicBoolean bhB = new AtomicBoolean(false);
    private static final AtomicInteger bhC = new AtomicInteger(0);
    private static final float aIJ = new Random().nextFloat();

    public static final class a {
        private static final h bhJ = new h(0);
    }

    public /* synthetic */ h(byte b) {
        this();
    }

    public static h RG() {
        return a.bhJ;
    }

    private void RN() {
        ConcurrentLinkedQueue<i> concurrentLinkedQueue = this.bhF;
        if (concurrentLinkedQueue == null) {
            return;
        }
        Iterator<i> it = concurrentLinkedQueue.iterator();
        while (it.hasNext()) {
            b(it.next());
        }
        this.bhF.clear();
        this.bhF = null;
    }

    private void b(final i iVar) {
        d dVar = this.bhD;
        if (dVar == null || j.R(dVar.bhn) || this.bhE == null || this.bhG == null) {
            return;
        }
        j.a(new n() { // from class: com.kwad.sdk.i.h.1
            @Override // com.kwad.sdk.i.n
            public final void doTask() {
                h hVar = h.this;
                e a2 = hVar.a(hVar.bhD, iVar);
                if (a2 == null) {
                    return;
                }
                iVar.l(a2.aJk);
                m.a(iVar, a2.bho == 2);
            }
        });
    }

    private boolean c(e.b bVar) {
        List<String> list = bVar.bcv;
        if (j.R(list)) {
            return true;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(this.bhE.getSdkVersion(), it.next())) {
                return true;
            }
        }
        return false;
    }

    private boolean d(e.b bVar) {
        String androidId = this.bhE.getAndroidId();
        String deviceId = this.bhE.getDeviceId();
        String imei = this.bhE.getImei();
        String oaid = this.bhE.getOaid();
        List<String> list = bVar.bhw;
        if (j.R(list)) {
            return true;
        }
        for (String str : list) {
            if (TextUtils.equals(str, androidId) || TextUtils.equals(str, deviceId) || TextUtils.equals(str, imei) || TextUtils.equals(str, oaid)) {
                return true;
            }
        }
        return false;
    }

    private static d gU(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            d dVar = new d();
            dVar.parseJson(jSONObject);
            return dVar;
        } catch (Throwable unused) {
            j.RQ();
            return null;
        }
    }

    public final void RH() {
        if (!this.mHasInit.get() || this.bhD == null) {
            return;
        }
        j.RR();
        m.RT();
    }

    public final synchronized void RI() {
        this.bhA.set(true);
    }

    public final synchronized void RJ() {
        this.bhA.set(false);
    }

    public final g RK() {
        return this.bhE;
    }

    public final f RL() {
        return this.bhG;
    }

    public final long RM() {
        return this.bhD.Rz();
    }

    public final void g(String str, String str2, String str3) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                if (this.bhA.get()) {
                    j.RR();
                    return;
                }
                i gX = i.RP().gV(str).gW(str2).gX(str3);
                if (this.mHasInit.get()) {
                    b(gX);
                } else {
                    if (bhB.get()) {
                        return;
                    }
                    j.RR();
                    a(gX);
                }
            }
        } catch (Throwable unused) {
            j.RQ();
        }
    }

    private h() {
        this.mHasInit = new AtomicBoolean(false);
        this.bhA = new AtomicBoolean(false);
    }

    private boolean b(e.b bVar) {
        List<String> list = bVar.bcu;
        if (j.R(list)) {
            return true;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(this.bhE.getAppId(), it.next())) {
                return true;
            }
        }
        return false;
    }

    public final void a(String str, g gVar, f fVar) {
        if (this.mHasInit.get()) {
            return;
        }
        try {
            j.RR();
            this.bhE = gVar;
            this.bhG = fVar;
            this.bhD = gU(str);
            this.mHasInit.set(true);
            RN();
        } catch (Throwable unused) {
            bhB.set(true);
            j.RQ();
        }
    }

    private static boolean c(e.a aVar, String str) {
        List<String> list = aVar.bht;
        if (j.R(list)) {
            return true;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (str.contains(it.next())) {
                return true;
            }
        }
        return false;
    }

    private static boolean b(e.a aVar, String str) {
        List<String> list = aVar.bhs;
        if (j.R(list)) {
            return true;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(str, it.next())) {
                return true;
            }
        }
        return false;
    }

    private void a(i iVar) {
        if (this.bhF == null) {
            this.bhF = new ConcurrentLinkedQueue<>();
        }
        AtomicInteger atomicInteger = bhC;
        if (atomicInteger.get() >= 500) {
            return;
        }
        atomicInteger.incrementAndGet();
        this.bhF.add(iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public e a(d dVar, i iVar) {
        List<e> list = dVar.bhn;
        if (j.R(list)) {
            return null;
        }
        for (e eVar : list) {
            if (a(eVar.bhp) && a(eVar.bhq, iVar)) {
                double d = eVar.aJk;
                if (d > 0.0d && aIJ <= d) {
                    return eVar;
                }
            }
        }
        return null;
    }

    private boolean a(e.b bVar) {
        if (bVar.bhx != e.b.bhu) {
            return bVar.RA();
        }
        bVar.cb(b(bVar) && c(bVar) && d(bVar));
        return bVar.RA();
    }

    private boolean a(e.a aVar, i iVar) {
        return a(aVar, iVar.bhK) && b(aVar, iVar.bhL) && c(aVar, iVar.bhM);
    }

    private static boolean a(e.a aVar, String str) {
        List<String> list = aVar.bhr;
        if (j.R(list)) {
            return true;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(str, it.next())) {
                return true;
            }
        }
        return false;
    }
}
