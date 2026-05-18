package com.byazt.bgb;

import android.graphics.Path;
import android.util.JsonReader;
import java.io.IOException;
import java.util.Collections;

@com.byazt.od.st(st = {0, 1, 10, 209})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ut {
    public static com.byazt.kx.ek st(JsonReader jsonReader, com.byazt.ya.re reVar) throws IOException {
        com.byazt.fu.k kVar = null;
        String str = null;
        com.byazt.fu.st stVar = null;
        boolean z = false;
        boolean z2 = false;
        int i = 1;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "fillEnabled":
                    z = jsonReader.nextBoolean();
                    break;
                case "c":
                    stVar = k.mi(jsonReader, reVar);
                    break;
                case "o":
                    kVar = k.ix(jsonReader, reVar);
                    break;
                case "r":
                    i = jsonReader.nextInt();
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
        if (kVar == null) {
            kVar = new com.byazt.fu.k(Collections.singletonList(new com.byazt.zja.st(100)));
        }
        return new com.byazt.kx.ek(str, z, i == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, stVar, kVar, z2);
    }
}
