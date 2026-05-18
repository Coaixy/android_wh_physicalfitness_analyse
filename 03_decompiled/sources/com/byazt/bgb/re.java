package com.byazt.bgb;

import android.graphics.PointF;
import android.util.JsonReader;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, 10, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class re {
    public static com.byazt.kx.ix st(JsonReader jsonReader, com.byazt.ya.re reVar, int i) throws IOException {
        boolean z = i == 3;
        boolean z2 = false;
        String str = null;
        com.byazt.fu.t<PointF, PointF> tVar = null;
        com.byazt.fu.re reVar2 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "d":
                    if (jsonReader.nextInt() != 3) {
                        z = false;
                        break;
                    } else {
                        z = true;
                        break;
                    }
                case "p":
                    tVar = st.ix(jsonReader, reVar);
                    break;
                case "s":
                    reVar2 = k.l(jsonReader, reVar);
                    break;
                case "hd":
                    z2 = jsonReader.nextBoolean();
                    break;
                case "nm":
                    str = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.byazt.kx.ix(str, tVar, reVar2, z, z2);
    }
}
