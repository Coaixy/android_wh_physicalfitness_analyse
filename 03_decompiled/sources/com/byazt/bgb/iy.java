package com.byazt.bgb;

import android.util.JsonReader;
import com.amap.api.col.p0003nsl.nt;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.byazt.kx.f;
import com.bykv.vk.component.ttvideo.LiveConfigKey;
import com.hihonor.adsdk.base.mediation.comm.adevent.AdEventType;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

@com.byazt.od.st(st = {0, 1, 10, TbsListener.ErrorCode.RENAME_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class iy {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static com.byazt.kx.re st(JsonReader jsonReader, com.byazt.ya.re reVar) throws IOException {
        int i;
        com.byazt.kx.mi miVar;
        int i2;
        int i3;
        int i4 = 1;
        ArrayList arrayList = new ArrayList();
        float f = 0.0f;
        String str = null;
        com.byazt.kx.mi miVar2 = null;
        com.byazt.fu.l lVar = null;
        com.byazt.fu.re reVar2 = null;
        com.byazt.fu.re reVar3 = null;
        com.byazt.fu.ix ixVar = null;
        f.st stVar = null;
        f.ix ixVar2 = null;
        com.byazt.fu.ix ixVar3 = null;
        boolean z = false;
        com.byazt.fu.k kVar = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName.hashCode()) {
                case 100:
                    if (nextName.equals(com.kuaishou.weapon.p0.t.t)) {
                        i = 0;
                        break;
                    }
                    i = -1;
                    break;
                case 101:
                    if (nextName.equals(nt.h)) {
                        i = i4;
                        break;
                    }
                    i = -1;
                    break;
                case 103:
                    if (nextName.equals("g")) {
                        i = 2;
                        break;
                    }
                    i = -1;
                    break;
                case 111:
                    if (nextName.equals("o")) {
                        i = 3;
                        break;
                    }
                    i = -1;
                    break;
                case AdEventType.AD_INIT_FAIL /* 115 */:
                    if (nextName.equals("s")) {
                        i = 4;
                        break;
                    }
                    i = -1;
                    break;
                case 116:
                    if (nextName.equals("t")) {
                        i = 5;
                        break;
                    }
                    i = -1;
                    break;
                case AdEventType.AD_MINI_APP /* 119 */:
                    if (nextName.equals(IAdInterListener.AdReqParam.WIDTH)) {
                        i = 6;
                        break;
                    }
                    i = -1;
                    break;
                case 3324:
                    if (nextName.equals(LiveConfigKey.HIGH)) {
                        i = 7;
                        break;
                    }
                    i = -1;
                    break;
                case 3447:
                    if (nextName.equals("lc")) {
                        i = 8;
                        break;
                    }
                    i = -1;
                    break;
                case 3454:
                    if (nextName.equals("lj")) {
                        i = 9;
                        break;
                    }
                    i = -1;
                    break;
                case 3487:
                    if (nextName.equals("ml")) {
                        i = 10;
                        break;
                    }
                    i = -1;
                    break;
                case 3519:
                    if (nextName.equals("nm")) {
                        i = 11;
                        break;
                    }
                    i = -1;
                    break;
                default:
                    i = -1;
                    break;
            }
            switch (i) {
                case 0:
                    miVar = miVar2;
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        jsonReader.beginObject();
                        com.byazt.fu.ix ixVar4 = null;
                        String str2 = null;
                        while (jsonReader.hasNext()) {
                            String nextName2 = jsonReader.nextName();
                            nextName2.hashCode();
                            if (nextName2.equals("n")) {
                                str2 = jsonReader.nextString();
                            } else if (nextName2.equals("v")) {
                                ixVar4 = k.st(jsonReader, reVar);
                            } else {
                                jsonReader.skipValue();
                            }
                        }
                        jsonReader.endObject();
                        if (str2.equals("o")) {
                            ixVar3 = ixVar4;
                            i4 = 1;
                        } else {
                            if (str2.equals(com.kuaishou.weapon.p0.t.t) || str2.equals("g")) {
                                i3 = 1;
                                reVar.st(true);
                                arrayList.add(ixVar4);
                            } else {
                                i3 = 1;
                            }
                            i4 = i3;
                        }
                    }
                    i2 = i4;
                    jsonReader.endArray();
                    if (arrayList.size() == i2) {
                        arrayList.add(arrayList.get(0));
                        i4 = i2;
                        miVar2 = miVar;
                        break;
                    }
                    i4 = i2;
                    miVar2 = miVar;
                    break;
                case 1:
                    reVar3 = k.l(jsonReader, reVar);
                    break;
                case 2:
                    miVar = miVar2;
                    jsonReader.beginObject();
                    int i5 = -1;
                    while (jsonReader.hasNext()) {
                        String nextName3 = jsonReader.nextName();
                        nextName3.hashCode();
                        if (nextName3.equals("k")) {
                            lVar = k.st(jsonReader, reVar, i5);
                        } else if (nextName3.equals("p")) {
                            i5 = jsonReader.nextInt();
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    miVar2 = miVar;
                    break;
                case 3:
                    kVar = k.ix(jsonReader, reVar);
                    break;
                case 4:
                    reVar2 = k.l(jsonReader, reVar);
                    break;
                case 5:
                    miVar2 = jsonReader.nextInt() == i4 ? com.byazt.kx.mi.LINEAR : com.byazt.kx.mi.RADIAL;
                    break;
                case 6:
                    ixVar = k.st(jsonReader, reVar);
                    break;
                case 7:
                    z = jsonReader.nextBoolean();
                    break;
                case 8:
                    stVar = f.st.values()[jsonReader.nextInt() - i4];
                    break;
                case 9:
                    ixVar2 = f.ix.values()[jsonReader.nextInt() - i4];
                    break;
                case 10:
                    miVar = miVar2;
                    f = (float) jsonReader.nextDouble();
                    miVar2 = miVar;
                    break;
                case 11:
                    str = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    i2 = i4;
                    miVar = miVar2;
                    i4 = i2;
                    miVar2 = miVar;
                    break;
            }
        }
        return new com.byazt.kx.re(str, miVar2, lVar, kVar == null ? new com.byazt.fu.k(Collections.singletonList(new com.byazt.zja.st(100))) : kVar, reVar2, reVar3, ixVar, stVar, ixVar2, f, arrayList, ixVar3, z);
    }
}
