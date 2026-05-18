package com.byazt.bgb;

import android.graphics.Path;
import android.util.JsonReader;
import com.amap.api.col.p0003nsl.nt;
import com.bykv.vk.component.ttvideo.LiveConfigKey;
import com.hihonor.adsdk.base.mediation.comm.adevent.AdEventType;
import java.io.IOException;
import java.util.Collections;

@com.byazt.od.st(st = {0, 1, 10, 106})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class e {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static com.byazt.kx.eb st(JsonReader jsonReader, com.byazt.ya.re reVar) throws IOException {
        char c;
        com.byazt.fu.k kVar = null;
        Path.FillType fillType = Path.FillType.WINDING;
        String str = null;
        com.byazt.kx.mi miVar = null;
        com.byazt.fu.l lVar = null;
        com.byazt.fu.re reVar2 = null;
        com.byazt.fu.re reVar3 = null;
        boolean z = false;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName.hashCode()) {
                case 101:
                    if (nextName.equals(nt.h)) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 103:
                    if (nextName.equals("g")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 111:
                    if (nextName.equals("o")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 114:
                    if (nextName.equals(com.kuaishou.weapon.p0.t.k)) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case AdEventType.AD_INIT_FAIL /* 115 */:
                    if (nextName.equals("s")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 116:
                    if (nextName.equals("t")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 3324:
                    if (nextName.equals(LiveConfigKey.HIGH)) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 3519:
                    if (nextName.equals("nm")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    reVar3 = k.l(jsonReader, reVar);
                    break;
                case 1:
                    jsonReader.beginObject();
                    int i = -1;
                    while (jsonReader.hasNext()) {
                        String nextName2 = jsonReader.nextName();
                        nextName2.hashCode();
                        if (nextName2.equals("k")) {
                            lVar = k.st(jsonReader, reVar, i);
                        } else if (nextName2.equals("p")) {
                            i = jsonReader.nextInt();
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    break;
                case 2:
                    kVar = k.ix(jsonReader, reVar);
                    break;
                case 3:
                    fillType = jsonReader.nextInt() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case 4:
                    reVar2 = k.l(jsonReader, reVar);
                    break;
                case 5:
                    miVar = jsonReader.nextInt() == 1 ? com.byazt.kx.mi.LINEAR : com.byazt.kx.mi.RADIAL;
                    break;
                case 6:
                    z = jsonReader.nextBoolean();
                    break;
                case 7:
                    str = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.byazt.kx.eb(str, miVar, fillType, lVar, kVar == null ? new com.byazt.fu.k(Collections.singletonList(new com.byazt.zja.st(100))) : kVar, reVar2, reVar3, null, null, z);
    }
}
