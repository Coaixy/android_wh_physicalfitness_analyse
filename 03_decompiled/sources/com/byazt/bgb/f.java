package com.byazt.bgb;

import android.util.JsonReader;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, 10, 107})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class f implements tp<Integer> {
    public static final f st = new f();

    private f() {
    }

    @Override // com.byazt.bgb.tp
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Integer ix(JsonReader jsonReader, float f) throws IOException {
        return Integer.valueOf(Math.round(q.ix(jsonReader) * f));
    }
}
