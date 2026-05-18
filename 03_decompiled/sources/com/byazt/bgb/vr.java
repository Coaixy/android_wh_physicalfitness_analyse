package com.byazt.bgb;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 10, 188})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class vr implements tp<com.byazt.kx.ax> {
    public static final vr st = new vr();

    private vr() {
    }

    @Override // com.byazt.bgb.tp
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public com.byazt.kx.ax ix(JsonReader jsonReader, float f) throws IOException {
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
        }
        jsonReader.beginObject();
        List<PointF> list = null;
        boolean z = false;
        List<PointF> list2 = null;
        List<PointF> list3 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "c":
                    z = jsonReader.nextBoolean();
                    break;
                case "i":
                    list2 = q.st(jsonReader, f);
                    break;
                case "o":
                    list3 = q.st(jsonReader, f);
                    break;
                case "v":
                    list = q.st(jsonReader, f);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (jsonReader.peek() == JsonToken.END_ARRAY) {
            jsonReader.endArray();
        }
        if (list == null || list2 == null || list3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (list.isEmpty()) {
            return new com.byazt.kx.ax(new PointF(), false, Collections.emptyList());
        }
        int size = list.size();
        PointF pointF = list.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i = 1; i < size; i++) {
            PointF pointF2 = list.get(i);
            int i2 = i - 1;
            arrayList.add(new com.byazt.ni.st(com.byazt.fn.dm.st(list.get(i2), list3.get(i2)), com.byazt.fn.dm.st(pointF2, list2.get(i)), pointF2));
        }
        if (z) {
            PointF pointF3 = list.get(0);
            int i3 = size - 1;
            arrayList.add(new com.byazt.ni.st(com.byazt.fn.dm.st(list.get(i3), list3.get(i3)), com.byazt.fn.dm.st(pointF3, list2.get(0)), pointF3));
        }
        return new com.byazt.kx.ax(pointF, z, arrayList);
    }
}
