package com.byazt.bgb;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, 10, 25})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class dw {
    public static com.byazt.pva.lg st(JsonReader jsonReader, com.byazt.ya.re reVar) throws IOException {
        return new com.byazt.pva.lg(reVar, g.st(jsonReader, reVar, com.byazt.fn.lg.st(), gi.st, jsonReader.peek() == JsonToken.BEGIN_OBJECT, false));
    }
}
