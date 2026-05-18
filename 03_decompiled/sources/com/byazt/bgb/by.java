package com.byazt.bgb;

import android.util.JsonReader;
import java.io.IOException;
import java.util.ArrayList;

@com.byazt.od.st(st = {0, 1, 10, 420})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class by {
    public static com.byazt.kx.e st(JsonReader jsonReader, com.byazt.ya.re reVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        String str = null;
        boolean z = false;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "hd":
                    z = jsonReader.nextBoolean();
                    break;
                case "it":
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        com.byazt.kx.l st = dm.st(jsonReader, reVar);
                        if (st != null) {
                            arrayList.add(st);
                        }
                    }
                    jsonReader.endArray();
                    break;
                case "nm":
                    str = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.byazt.kx.e(str, arrayList, z);
    }
}
