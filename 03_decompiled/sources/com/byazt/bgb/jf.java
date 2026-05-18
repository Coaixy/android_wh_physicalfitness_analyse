package com.byazt.bgb;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 10, 145})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class jf {
    public static <T> List<com.byazt.zja.st<T>> st(JsonReader jsonReader, com.byazt.ya.re reVar, float f, tp<T> tpVar, boolean z) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonToken.STRING) {
            reVar.st("Lottie doesn't support expressions.");
            return arrayList;
        }
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            if (!nextName.equals("k")) {
                jsonReader.skipValue();
            } else if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
                jsonReader.beginArray();
                if (jsonReader.peek() == JsonToken.NUMBER) {
                    arrayList.add(g.st(jsonReader, reVar, f, tpVar, false, z));
                } else {
                    while (jsonReader.hasNext()) {
                        arrayList.add(g.st(jsonReader, reVar, f, tpVar, true, z));
                    }
                }
                jsonReader.endArray();
            } else {
                arrayList.add(g.st(jsonReader, reVar, f, tpVar, false, z));
            }
        }
        jsonReader.endObject();
        st(arrayList);
        return arrayList;
    }

    public static <T> void st(List<? extends com.byazt.zja.st<T>> list) {
        int i;
        T t;
        int size = list.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            com.byazt.zja.st<T> stVar = list.get(i2);
            i2++;
            com.byazt.zja.st<T> stVar2 = list.get(i2);
            stVar.mi = Float.valueOf(stVar2.re);
            if (stVar.ix == null && (t = stVar2.st) != null) {
                stVar.ix = t;
                if (stVar instanceof com.byazt.pva.lg) {
                    ((com.byazt.pva.lg) stVar).st();
                }
            }
        }
        com.byazt.zja.st<T> stVar3 = list.get(i);
        if ((stVar3.st == null || stVar3.ix == null) && list.size() > 1) {
            list.remove(stVar3);
        }
    }
}
