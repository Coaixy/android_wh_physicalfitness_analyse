package com.kwad.sdk.i;

import androidx.annotation.WorkerThread;
import com.kwad.sdk.i.l;
import com.kwai.adclient.kscommerciallogger.model.BusinessType;
import com.kwai.adclient.kscommerciallogger.model.SubBusinessType;
import com.kwai.adclient.kscommerciallogger.model.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class m {
    private static final Map<String, k> bhS = new ConcurrentHashMap();
    private static long bhT;

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void H(List<k> list) {
        synchronized (m.class) {
            if (list != null) {
                Iterator<k> it = list.iterator();
                while (it.hasNext()) {
                    bhS.remove(it.next().actionId);
                }
            }
        }
    }

    public static void RT() {
        long currentTimeMillis = System.currentTimeMillis() - bhT;
        if (bhS.size() <= 0 || currentTimeMillis <= h.RG().RM()) {
            return;
        }
        bhT = System.currentTimeMillis();
        final List<k> actionList = getActionList();
        actionList.size();
        j.RR();
        l.a(actionList, new l.a() { // from class: com.kwad.sdk.i.m.1
            @Override // com.kwad.sdk.i.l.a
            public final void onSuccess() {
                j.RR();
                m.H(actionList);
            }
        });
    }

    @WorkerThread
    public static synchronized void a(i iVar, boolean z) {
        synchronized (m.class) {
            try {
                Map<String, k> map = bhS;
                if (map.size() > 200) {
                    j.am("LogRequestManger", "enqueueAction fail size limit");
                } else {
                    k b = b(iVar, z);
                    map.put(b.actionId, b);
                }
                RT();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static k b(i iVar, boolean z) {
        com.kwai.adclient.kscommerciallogger.model.c Ye = (z ? c.a.Yc() : c.a.Yd()).c(BusinessType.OTHER).b(SubBusinessType.OTHER).iE("ad_sdk_local_log").iD(iVar.bhL).B(iVar.toJson()).Ye();
        return new k(Ye.XW(), Ye.toString(), iVar);
    }

    private static synchronized List<k> getActionList() {
        ArrayList arrayList;
        synchronized (m.class) {
            Map<String, k> map = bhS;
            arrayList = new ArrayList(map.size());
            Iterator<Map.Entry<String, k>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getValue());
            }
        }
        return arrayList;
    }
}
