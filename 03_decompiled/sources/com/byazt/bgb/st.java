package com.byazt.bgb;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.util.ArrayList;

@com.byazt.od.st(st = {0, 1, 10, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public static com.byazt.fu.t<PointF, PointF> ix(JsonReader jsonReader, com.byazt.ya.re reVar) throws IOException {
        jsonReader.beginObject();
        com.byazt.fu.eb ebVar = null;
        com.byazt.fu.ix ixVar = null;
        com.byazt.fu.ix ixVar2 = null;
        boolean z = false;
        while (jsonReader.peek() != JsonToken.END_OBJECT) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "k":
                    ebVar = st(jsonReader, reVar);
                    break;
                case "x":
                    if (jsonReader.peek() != JsonToken.STRING) {
                        ixVar = k.st(jsonReader, reVar);
                        break;
                    } else {
                        z = true;
                        jsonReader.skipValue();
                        break;
                    }
                case "y":
                    if (jsonReader.peek() != JsonToken.STRING) {
                        ixVar2 = k.st(jsonReader, reVar);
                        break;
                    } else {
                        z = true;
                        jsonReader.skipValue();
                        break;
                    }
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (z) {
            reVar.st("Lottie doesn't support expressions.");
        }
        return ebVar != null ? ebVar : new com.byazt.fu.lg(ixVar, ixVar2);
    }

    public static com.byazt.fu.eb st(JsonReader jsonReader, com.byazt.ya.re reVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                arrayList.add(dw.st(jsonReader, reVar));
            }
            jsonReader.endArray();
            jf.st(arrayList);
        } else {
            arrayList.add(new com.byazt.zja.st(q.ix(jsonReader, com.byazt.fn.lg.st())));
        }
        return new com.byazt.fu.eb(arrayList);
    }
}
