package com.kwad.components.core.t;

import androidx.annotation.Nullable;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class k {
    private static final ConcurrentHashMap<Integer, a> akY = new ConcurrentHashMap<>();
    public static final long akZ = com.kwad.sdk.core.config.e.KE().longValue() * 1000;
    private static final Map<Integer, bi> ala = new ConcurrentHashMap();
    private static Map<Integer, Long> alb = new HashMap();

    public static class a {
        private long JD;
        private final com.kwad.sdk.components.t ald;
        private final AtomicInteger ale;
        private long alf;
        private long alg;
        private long alh;

        public a(com.kwad.sdk.components.t tVar, long j, long j2, long j3, long j4) {
            AtomicInteger atomicInteger = new AtomicInteger(0);
            this.ale = atomicInteger;
            this.ald = tVar;
            atomicInteger.set(1);
            this.alf = j;
            this.JD = j2;
            this.alg = j3;
            this.alh = j4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void wR() {
            this.ale.incrementAndGet();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int wS() {
            return this.ale.decrementAndGet();
        }

        public final long wM() {
            return this.alf;
        }

        public final long wN() {
            return this.JD;
        }

        public final long wO() {
            return this.alg;
        }

        public final long wP() {
            return this.alh;
        }

        public final com.kwad.sdk.components.t wQ() {
            return this.ald;
        }
    }

    public static void a(Integer num, com.kwad.sdk.components.t tVar, long j, long j2, long j3, long j4) {
        if (tVar == null && (num == null || num.intValue() == 0)) {
            return;
        }
        try {
            e(num);
            ConcurrentHashMap<Integer, a> concurrentHashMap = akY;
            a aVar = concurrentHashMap.get(num);
            if (aVar != null) {
                aVar.wR();
            } else {
                concurrentHashMap.put(num, new a(tVar, j, j2, j3, j4));
            }
        } catch (Exception e) {
            ServiceProvider.reportSdkCaughtException(e);
        }
    }

    @Nullable
    public static a b(Integer num) {
        if (num != null && num.intValue() != 0) {
            try {
                e(num);
                a aVar = akY.get(num);
                if (aVar == null) {
                    return null;
                }
                aVar.wR();
                return aVar;
            } catch (Exception e) {
                ServiceProvider.reportSdkCaughtException(e);
            }
        }
        return null;
    }

    public static void c(Integer num) {
        if (num == null || num.intValue() == 0) {
            return;
        }
        try {
            a aVar = akY.get(num);
            if (aVar == null || aVar.wS() != 0) {
                return;
            }
            d(num);
        } catch (Exception e) {
            ServiceProvider.reportSdkCaughtException(e);
        }
    }

    private static void d(final Integer num) {
        if (num == null || num.intValue() == 0) {
            return;
        }
        e(num);
        bi biVar = new bi() { // from class: com.kwad.components.core.t.k.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                a aVar = (a) k.akY.get(num);
                if (aVar != null) {
                    aVar.ald.onDestroy();
                }
                k.alb.remove(num);
                k.akY.remove(num);
            }
        };
        ala.put(num, biVar);
        by.runOnUiThreadDelay(biVar, akZ);
    }

    private static void e(Integer num) {
        Map<Integer, bi> map = ala;
        bi biVar = map.get(num);
        if (biVar != null) {
            by.c(biVar);
            map.remove(num);
        }
    }

    @Nullable
    public static com.kwad.sdk.components.t a(Integer num) {
        if (num != null && num.intValue() != 0) {
            try {
                e(num);
                a aVar = akY.get(num);
                if (aVar == null) {
                    return null;
                }
                aVar.wR();
                return aVar.ald;
            } catch (Exception e) {
                ServiceProvider.reportSdkCaughtException(e);
            }
        }
        return null;
    }
}
