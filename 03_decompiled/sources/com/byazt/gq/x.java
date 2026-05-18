package com.byazt.gq;

import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public enum x {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2");

    public final String eb;

    x(String str) {
        this.eb = str;
    }

    public static x st(String str) throws IOException {
        x xVar = HTTP_1_0;
        if (str.equals(xVar.eb)) {
            return xVar;
        }
        x xVar2 = HTTP_1_1;
        if (str.equals(xVar2.eb)) {
            return xVar2;
        }
        x xVar3 = HTTP_2;
        if (str.equals(xVar3.eb)) {
            return xVar3;
        }
        x xVar4 = SPDY_3;
        if (str.equals(xVar4.eb)) {
            return xVar4;
        }
        throw new IOException("Unexpected protocol: ".concat(str));
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.eb;
    }
}
