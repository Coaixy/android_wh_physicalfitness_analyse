package com.byazt.lx;

import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public enum t {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2");

    public final String eb;

    t(String str) {
        this.eb = str;
    }

    public static t st(String str) throws IOException {
        t tVar = HTTP_1_0;
        if (str.equals(tVar.eb)) {
            return tVar;
        }
        t tVar2 = HTTP_1_1;
        if (str.equals(tVar2.eb)) {
            return tVar2;
        }
        t tVar3 = HTTP_2;
        if (str.equals(tVar3.eb)) {
            return tVar3;
        }
        t tVar4 = SPDY_3;
        if (str.equals(tVar4.eb)) {
            return tVar4;
        }
        throw new IOException("Unexpected protocol: ".concat(str));
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.eb;
    }
}
