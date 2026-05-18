package com.byazt.bgb;

import android.util.JsonReader;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.byazt.kx.f;
import com.bykv.vk.component.ttvideo.LiveConfigKey;
import com.hihonor.adsdk.base.mediation.comm.adevent.AdEventType;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

@com.byazt.od.st(st = {0, 1, 10, 153})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class yq {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static com.byazt.kx.f st(JsonReader jsonReader, com.byazt.ya.re reVar) throws IOException {
        char c;
        String str;
        char c2;
        ArrayList arrayList = new ArrayList();
        float f = 0.0f;
        String str2 = null;
        com.byazt.fu.ix ixVar = null;
        com.byazt.fu.st stVar = null;
        com.byazt.fu.ix ixVar2 = null;
        f.st stVar2 = null;
        f.ix ixVar3 = null;
        boolean z = false;
        com.byazt.fu.k kVar = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName.hashCode()) {
                case 99:
                    if (nextName.equals("c")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 100:
                    if (nextName.equals(com.kuaishou.weapon.p0.t.t)) {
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
                case AdEventType.AD_MINI_APP /* 119 */:
                    if (nextName.equals(IAdInterListener.AdReqParam.WIDTH)) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 3324:
                    if (nextName.equals(LiveConfigKey.HIGH)) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 3447:
                    if (nextName.equals("lc")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 3454:
                    if (nextName.equals("lj")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 3487:
                    if (nextName.equals("ml")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 3519:
                    if (nextName.equals("nm")) {
                        c = '\b';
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
                    stVar = k.mi(jsonReader, reVar);
                    break;
                case 1:
                    str = str2;
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        jsonReader.beginObject();
                        com.byazt.fu.ix ixVar4 = null;
                        String str3 = null;
                        while (jsonReader.hasNext()) {
                            String nextName2 = jsonReader.nextName();
                            nextName2.hashCode();
                            if (nextName2.equals("n")) {
                                str3 = jsonReader.nextString();
                            } else if (nextName2.equals("v")) {
                                ixVar4 = k.st(jsonReader, reVar);
                            } else {
                                jsonReader.skipValue();
                            }
                        }
                        jsonReader.endObject();
                        str3.hashCode();
                        switch (str3.hashCode()) {
                            case 100:
                                if (str3.equals(com.kuaishou.weapon.p0.t.t)) {
                                    c2 = 0;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 103:
                                if (str3.equals("g")) {
                                    c2 = 1;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 111:
                                if (str3.equals("o")) {
                                    c2 = 2;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            default:
                                c2 = 65535;
                                break;
                        }
                        switch (c2) {
                            case 0:
                            case 1:
                                reVar.st(true);
                                arrayList.add(ixVar4);
                                break;
                            case 2:
                                ixVar = ixVar4;
                                break;
                        }
                    }
                    jsonReader.endArray();
                    if (arrayList.size() == 1) {
                        arrayList.add(arrayList.get(0));
                        str2 = str;
                        break;
                    }
                    str2 = str;
                    break;
                case 2:
                    kVar = k.ix(jsonReader, reVar);
                    break;
                case 3:
                    ixVar2 = k.st(jsonReader, reVar);
                    break;
                case 4:
                    z = jsonReader.nextBoolean();
                    break;
                case 5:
                    str = str2;
                    stVar2 = f.st.values()[jsonReader.nextInt() - 1];
                    str2 = str;
                    break;
                case 6:
                    str = str2;
                    ixVar3 = f.ix.values()[jsonReader.nextInt() - 1];
                    str2 = str;
                    break;
                case 7:
                    str = str2;
                    f = (float) jsonReader.nextDouble();
                    str2 = str;
                    break;
                case '\b':
                    str2 = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    str = str2;
                    str2 = str;
                    break;
            }
        }
        return new com.byazt.kx.f(str2, ixVar, arrayList, stVar, kVar == null ? new com.byazt.fu.k(Collections.singletonList(new com.byazt.zja.st(100))) : kVar, ixVar2, stVar2, ixVar3, f, z);
    }
}
