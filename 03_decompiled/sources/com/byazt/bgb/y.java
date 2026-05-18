package com.byazt.bgb;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, 10, 193})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class y implements tp<com.byazt.zja.k> {
    public static final y st = new y();

    private y() {
    }

    @Override // com.byazt.bgb.tp
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public com.byazt.zja.k ix(JsonReader jsonReader, float f) throws IOException {
        boolean z = jsonReader.peek() == JsonToken.BEGIN_ARRAY;
        if (z) {
            jsonReader.beginArray();
        }
        float nextDouble = (float) jsonReader.nextDouble();
        float nextDouble2 = (float) jsonReader.nextDouble();
        while (jsonReader.hasNext()) {
            jsonReader.skipValue();
        }
        if (z) {
            jsonReader.endArray();
        }
        return new com.byazt.zja.k((nextDouble / 100.0f) * f, (nextDouble2 / 100.0f) * f);
    }
}
