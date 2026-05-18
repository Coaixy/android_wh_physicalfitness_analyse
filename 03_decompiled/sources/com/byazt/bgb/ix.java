package com.byazt.bgb;

import android.util.JsonReader;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, 10, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    private static com.byazt.fu.v ix(JsonReader jsonReader, com.byazt.ya.re reVar) throws IOException {
        jsonReader.beginObject();
        com.byazt.fu.st stVar = null;
        com.byazt.fu.st stVar2 = null;
        com.byazt.fu.ix ixVar = null;
        com.byazt.fu.ix ixVar2 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "t":
                    ixVar2 = k.st(jsonReader, reVar);
                    break;
                case "fc":
                    stVar = k.mi(jsonReader, reVar);
                    break;
                case "sc":
                    stVar2 = k.mi(jsonReader, reVar);
                    break;
                case "sw":
                    ixVar = k.st(jsonReader, reVar);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return new com.byazt.fu.v(stVar, stVar2, ixVar, ixVar2);
    }

    public static com.byazt.fu.v st(JsonReader jsonReader, com.byazt.ya.re reVar) throws IOException {
        jsonReader.beginObject();
        com.byazt.fu.v vVar = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            if (nextName.equals("a")) {
                vVar = ix(jsonReader, reVar);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return vVar == null ? new com.byazt.fu.v(null, null, null, null) : vVar;
    }
}
