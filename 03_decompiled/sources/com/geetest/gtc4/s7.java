package com.geetest.gtc4;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class s7 extends i0 {
    public s7(p1 p1Var, ByteArrayInputStream byteArrayInputStream) {
        super(p1Var, byteArrayInputStream);
    }

    public final r7 d(int i) {
        long a2 = a(i);
        if (a2 != -1) {
            return new r7(new String(a(a2), StandardCharsets.UTF_8));
        }
        this.b.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            f3 a3 = this.b.a();
            if (a3 == null) {
                throw new q1("Unexpected end of stream");
            }
            p5 p5Var = a3.f4454a;
            if (h7.d.equals(a3)) {
                return new r7(new String(byteArrayOutputStream.toByteArray(), StandardCharsets.UTF_8));
            }
            if (p5Var != p5.UNICODE_STRING) {
                throw new q1("Unexpected major type " + p5Var);
            }
            String str = ((r7) a3).d;
            if (str == null) {
                str = com.igexin.push.core.b.m;
            }
            byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
            byteArrayOutputStream.write(bytes, 0, bytes.length);
        }
    }
}
