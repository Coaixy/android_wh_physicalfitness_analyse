package com.tianmu.e.r.s.h;

import androidx.annotation.NonNull;
import com.tianmu.e.r.f;
import com.tianmu.e.r.k;
import com.tianmu.e.r.m;
import com.tianmu.e.r.q.v;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class j implements m<InputStream, c> {

    /* renamed from: a, reason: collision with root package name */
    private final List<com.tianmu.e.r.f> f11077a;
    private final m<ByteBuffer, c> b;
    private final com.tianmu.e.r.q.a0.b c;

    public j(List<com.tianmu.e.r.f> list, m<ByteBuffer, c> mVar, com.tianmu.e.r.q.a0.b bVar) {
        this.f11077a = list;
        this.b = mVar;
        this.c = bVar;
    }

    @Override // com.tianmu.e.r.m
    public v<c> a(@NonNull InputStream inputStream, int i, int i2, @NonNull k kVar) {
        byte[] a2 = a(inputStream);
        if (a2 == null) {
            return null;
        }
        return this.b.a(ByteBuffer.wrap(a2), i, i2, kVar);
    }

    @Override // com.tianmu.e.r.m
    public boolean a(@NonNull InputStream inputStream, @NonNull k kVar) {
        return !((Boolean) kVar.a(i.b)).booleanValue() && com.tianmu.e.r.g.b(this.f11077a, inputStream, this.c) == f.b.GIF;
    }

    private static byte[] a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
        } catch (IOException unused) {
            return null;
        }
    }
}
