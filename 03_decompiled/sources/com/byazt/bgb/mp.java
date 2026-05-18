package com.byazt.bgb;

import android.util.JsonReader;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, 10, 77})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class mp {
    public static com.byazt.kx.t st(JsonReader jsonReader, com.byazt.ya.re reVar) throws IOException {
        String str = null;
        com.byazt.fu.ix ixVar = null;
        boolean z = false;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "r":
                    ixVar = k.st(jsonReader, reVar, true);
                    break;
                case "hd":
                    z = jsonReader.nextBoolean();
                    break;
                case "nm":
                    str = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        if (z) {
            return null;
        }
        return new com.byazt.kx.t(str, ixVar);
    }
}
