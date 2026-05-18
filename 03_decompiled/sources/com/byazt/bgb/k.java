package com.byazt.bgb;

import android.util.JsonReader;
import java.io.IOException;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 10, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k {
    public static com.byazt.fu.dm eb(JsonReader jsonReader, com.byazt.ya.re reVar) throws IOException {
        return new com.byazt.fu.dm(st(jsonReader, com.byazt.fn.lg.st(), reVar, vr.st));
    }

    public static com.byazt.fu.k ix(JsonReader jsonReader, com.byazt.ya.re reVar) throws IOException {
        return new com.byazt.fu.k(st(jsonReader, reVar, f.st));
    }

    public static com.byazt.fu.mi k(JsonReader jsonReader, com.byazt.ya.re reVar) throws IOException {
        return new com.byazt.fu.mi(st(jsonReader, reVar, y.st));
    }

    public static com.byazt.fu.re l(JsonReader jsonReader, com.byazt.ya.re reVar) throws IOException {
        return new com.byazt.fu.re(jf.st(jsonReader, reVar, com.byazt.fn.lg.st(), qj.st, true));
    }

    public static com.byazt.fu.st mi(JsonReader jsonReader, com.byazt.ya.re reVar) throws IOException {
        return new com.byazt.fu.st(st(jsonReader, reVar, mi.st));
    }

    public static com.byazt.fu.m re(JsonReader jsonReader, com.byazt.ya.re reVar) throws IOException {
        return new com.byazt.fu.m(st(jsonReader, com.byazt.fn.lg.st(), reVar, lg.st));
    }

    public static com.byazt.fu.ix st(JsonReader jsonReader, com.byazt.ya.re reVar) throws IOException {
        return st(jsonReader, reVar, true);
    }

    public static com.byazt.fu.ix st(JsonReader jsonReader, com.byazt.ya.re reVar, boolean z) throws IOException {
        return new com.byazt.fu.ix(st(jsonReader, z ? com.byazt.fn.lg.st() : 1.0f, reVar, sl.st));
    }

    public static com.byazt.fu.l st(JsonReader jsonReader, com.byazt.ya.re reVar, int i) throws IOException {
        return new com.byazt.fu.l(st(jsonReader, reVar, new ek(i)));
    }

    private static <T> List<com.byazt.zja.st<T>> st(JsonReader jsonReader, com.byazt.ya.re reVar, tp<T> tpVar) throws IOException {
        return jf.st(jsonReader, reVar, 1.0f, tpVar, false);
    }

    private static <T> List<com.byazt.zja.st<T>> st(JsonReader jsonReader, float f, com.byazt.ya.re reVar, tp<T> tpVar) throws IOException {
        return jf.st(jsonReader, reVar, f, tpVar, false);
    }
}
