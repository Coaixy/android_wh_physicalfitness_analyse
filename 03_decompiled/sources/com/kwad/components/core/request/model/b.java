package com.kwad.components.core.request.model;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.k.a.d;
import com.kwad.sdk.k.a.e;
import com.kwad.sdk.k.a.f;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbiUtil;
import com.kwad.sdk.utils.ac;
import com.kwad.sdk.utils.bf;
import com.kwad.sdk.utils.bl;
import com.kwad.sdk.utils.bt;
import com.kwad.sdk.utils.cf;
import com.kwad.sdk.utils.s;
import com.umeng.analytics.pro.bm;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b implements com.kwad.sdk.core.b {
    private String ML;
    private int Rn;
    private String ajB;
    private String ajC;
    private boolean ajD;
    private List<a> ajE;
    private f ajF;
    private d ajG;
    private com.kwad.sdk.k.a.b ajH;
    private List<e> ajI;
    private String ajn;
    private int ajo;
    private String ajp;
    private Long ajq;
    private Long ajr;
    private Long ajs;
    private Long ajt;
    private String aju;
    private String ajv;
    private long ajx;
    private String ajy;
    private long ajz;
    private List<cf.a> ajw = new CopyOnWriteArrayList();
    private int ajA = -1;
    private float screenBrightness = -1.0f;
    private int Rq = -1;

    @KsJson
    public static class a extends com.kwad.sdk.core.response.a.a implements com.kwad.sdk.core.b {
        public int ajJ = -1;
        public int ajK = -1;
        public int ajL = -1;
        public int streamType;

        private a(int i) {
            this.streamType = i;
        }

        public static List<a> aM(Context context) {
            AudioManager audioManager;
            int streamMinVolume;
            ArrayList arrayList = new ArrayList();
            if (context == null || com.kwad.sdk.core.config.e.al(256L)) {
                return arrayList;
            }
            try {
                audioManager = (AudioManager) context.getSystemService("audio");
            } catch (Exception unused) {
            }
            if (audioManager == null) {
                return arrayList;
            }
            for (int i = 0; i <= 5; i++) {
                a aVar = new a(i);
                int bJ = bJ(i);
                aVar.ajL = audioManager.getStreamVolume(bJ);
                aVar.ajJ = audioManager.getStreamMaxVolume(bJ);
                if (Build.VERSION.SDK_INT >= 28) {
                    streamMinVolume = audioManager.getStreamMinVolume(bJ);
                    aVar.ajK = streamMinVolume;
                }
                arrayList.add(aVar);
            }
            return arrayList;
        }

        private static int bJ(int i) {
            if (i == 0) {
                return 0;
            }
            int i2 = 1;
            if (i != 1) {
                i2 = 2;
                if (i != 2) {
                    i2 = 3;
                    if (i != 3) {
                        i2 = 4;
                        if (i != 4) {
                            i2 = 5;
                            if (i != 5) {
                                return 0;
                            }
                        }
                    }
                }
            }
            return i2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0041 A[Catch: Exception -> 0x0044, TryCatch #0 {Exception -> 0x0044, blocks: (B:7:0x001e, B:9:0x0024, B:15:0x0037, B:17:0x0041, B:20:0x0048, B:24:0x004e, B:27:0x0054), top: B:6:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void aL(@androidx.annotation.NonNull android.content.Context r7) {
        /*
            r6 = this;
            r0 = 512(0x200, double:2.53E-321)
            boolean r0 = com.kwad.sdk.core.config.e.al(r0)
            if (r0 == 0) goto L9
            return
        L9:
            android.content.IntentFilter r0 = new android.content.IntentFilter
            r0.<init>()
            java.lang.String r1 = "android.intent.action.ACTION_POWER_CONNECTED"
            r0.addAction(r1)
            java.lang.String r1 = "android.intent.action.ACTION_POWER_DISCONNECTED"
            r0.addAction(r1)
            java.lang.String r1 = "android.intent.action.BATTERY_CHANGED"
            r0.addAction(r1)
            r1 = 0
            android.content.Intent r7 = r7.registerReceiver(r1, r0)     // Catch: java.lang.Exception -> L44
            if (r7 == 0) goto L56
            java.lang.String r0 = "status"
            r1 = -1
            int r0 = r7.getIntExtra(r0, r1)     // Catch: java.lang.Exception -> L44
            r2 = 0
            r3 = 1
            r4 = 2
            if (r0 == r4) goto L36
            r5 = 5
            if (r0 != r5) goto L34
            goto L36
        L34:
            r0 = r2
            goto L37
        L36:
            r0 = r3
        L37:
            r6.ajD = r0     // Catch: java.lang.Exception -> L44
            java.lang.String r0 = "plugged"
            int r7 = r7.getIntExtra(r0, r1)     // Catch: java.lang.Exception -> L44
            if (r7 != r4) goto L46
            r6.Rq = r3     // Catch: java.lang.Exception -> L44
            goto L5a
        L44:
            r7 = move-exception
            goto L57
        L46:
            if (r7 != r3) goto L4b
            r6.Rq = r4     // Catch: java.lang.Exception -> L44
            goto L5a
        L4b:
            r0 = 4
            if (r7 != r0) goto L52
            r7 = 3
            r6.Rq = r7     // Catch: java.lang.Exception -> L44
            goto L5a
        L52:
            if (r7 != 0) goto L56
            r6.Rq = r2     // Catch: java.lang.Exception -> L44
        L56:
            return
        L57:
            com.kwad.sdk.core.d.c.printStackTrace(r7)
        L5a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwad.components.core.request.model.b.aL(android.content.Context):void");
    }

    private static Context getContext() {
        return ServiceProvider.TU();
    }

    @WorkerThread
    public static b wd() {
        b bVar = new b();
        bVar.ajo = bt.WA();
        bVar.ajp = AbiUtil.cJ(getContext());
        bVar.Rn = bt.er(getContext());
        bVar.ajq = Long.valueOf(bt.es(getContext()));
        bVar.ajr = Long.valueOf(bt.eo(getContext()));
        bVar.ajs = Long.valueOf(bt.Wx());
        bVar.ajt = Long.valueOf(bt.Wy());
        bVar.aju = bf.dS(getContext());
        bVar.ajv = bf.dT(getContext());
        bVar.ajw.addAll(bf.o(getContext(), 15));
        bVar.ajx = bt.WF();
        bVar.ajz = bt.WG();
        bVar.ajC = bt.WH();
        bVar.ajB = bt.WI();
        bVar.ML = bt.WJ();
        bVar.ajy = bt.WK();
        Context context = getContext();
        if (context != null) {
            bVar.ajA = bt.ez(context);
            bVar.ajE = new CopyOnWriteArrayList(a.aM(context));
            bVar.aL(context);
        }
        bVar.ajG = s.Uv();
        bVar.ajH = bf.Ts();
        bVar.ajI = bl.Wg().Wh();
        bVar.ajF = bf.Tt();
        try {
            bVar.ajn = Build.HARDWARE;
        } catch (Throwable unused) {
        }
        return bVar;
    }

    @Override // com.kwad.sdk.core.b
    public final void parseJson(@Nullable JSONObject jSONObject) {
    }

    @Override // com.kwad.sdk.core.b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        ac.putValue(jSONObject, "cpuCount", this.ajo);
        ac.putValue(jSONObject, "cpuAbi", this.ajp);
        ac.putValue(jSONObject, "batteryPercent", this.Rn);
        ac.putValue(jSONObject, "totalMemorySize", this.ajq.longValue());
        ac.putValue(jSONObject, "availableMemorySize", this.ajr.longValue());
        ac.putValue(jSONObject, "totalDiskSize", this.ajs.longValue());
        ac.putValue(jSONObject, "availableDiskSize", this.ajt.longValue());
        ac.putValue(jSONObject, "imsi", this.aju);
        ac.putValue(jSONObject, bm.aa, this.ajv);
        ac.putValue(jSONObject, "wifiList", this.ajw);
        ac.putValue(jSONObject, "bootTime", this.ajx);
        ac.putValue(jSONObject, "romName", this.ML);
        ac.putValue(jSONObject, "romVersion", this.ajy);
        ac.putValue(jSONObject, "romBuildTimestamp", this.ajz);
        ac.putValue(jSONObject, "ringerMode", this.ajA);
        ac.putValue(jSONObject, "audioStreamInfo", this.ajE);
        ac.putValue(jSONObject, "baseBandVersion", this.ajB);
        ac.putValue(jSONObject, "fingerPrint", this.ajC);
        ac.putValue(jSONObject, "screenBrightness", this.screenBrightness);
        ac.putValue(jSONObject, "isCharging", this.ajD);
        ac.putValue(jSONObject, "chargeType", this.Rq);
        f fVar = this.ajF;
        if (fVar != null) {
            ac.a(jSONObject, "simCardInfo", fVar);
        }
        d dVar = this.ajG;
        if (dVar != null) {
            ac.a(jSONObject, "environmentInfo", dVar);
        }
        com.kwad.sdk.k.a.b bVar = this.ajH;
        if (bVar != null) {
            ac.a(jSONObject, "baseStationInfo", bVar);
        }
        List<e> list = this.ajI;
        if (list != null) {
            ac.putValue(jSONObject, "sensorEventInfoList", list);
        }
        ac.putValue(jSONObject, "machineName", this.ajn);
        return jSONObject;
    }
}
