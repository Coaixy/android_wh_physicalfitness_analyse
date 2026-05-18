package com.umeng.analytics.pro;

import com.umeng.analytics.pro.co;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ce {

    /* renamed from: a, reason: collision with root package name */
    private final ByteArrayOutputStream f11243a;
    private final dg b;
    private cu c;

    public ce() {
        this(new co.a());
    }

    public byte[] a(bv bvVar) throws cb {
        this.f11243a.reset();
        bvVar.write(this.c);
        return this.f11243a.toByteArray();
    }

    public String b(bv bvVar) throws cb {
        return new String(a(bvVar));
    }

    public ce(cw cwVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.f11243a = byteArrayOutputStream;
        dg dgVar = new dg(byteArrayOutputStream);
        this.b = dgVar;
        this.c = cwVar.a(dgVar);
    }

    public String a(bv bvVar, String str) throws cb {
        try {
            return new String(a(bvVar), str);
        } catch (UnsupportedEncodingException unused) {
            throw new cb("JVM DOES NOT SUPPORT ENCODING: " + str);
        }
    }
}
