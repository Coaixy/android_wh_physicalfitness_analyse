package com.byazt.bgb;

import android.util.JsonReader;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, 10, 168})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class wy {
    public static com.byazt.kx.sl st(JsonReader jsonReader, com.byazt.ya.re reVar) throws IOException {
        String str = null;
        com.byazt.fu.ix ixVar = null;
        com.byazt.fu.ix ixVar2 = null;
        com.byazt.fu.sl slVar = null;
        boolean z = false;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "c":
                    ixVar = k.st(jsonReader, reVar, false);
                    break;
                case "o":
                    ixVar2 = k.st(jsonReader, reVar, false);
                    break;
                case "hd":
                    z = jsonReader.nextBoolean();
                    break;
                case "nm":
                    str = jsonReader.nextString();
                    break;
                case "tr":
                    slVar = l.st(jsonReader, reVar);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.byazt.kx.sl(str, ixVar, ixVar2, slVar, z);
    }
}
