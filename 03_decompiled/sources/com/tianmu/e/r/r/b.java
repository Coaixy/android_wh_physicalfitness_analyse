package com.tianmu.e.r.r;

import androidx.annotation.NonNull;
import com.tianmu.e.r.p.d;
import com.tianmu.e.r.r.o;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b<Data> implements o<byte[], Data> {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1121b<Data> f10977a;

    public static class a implements p<byte[], ByteBuffer> {
        @Override // com.tianmu.e.r.r.p
        @NonNull
        public o<byte[], ByteBuffer> a(@NonNull s sVar) {
            return new b(new C1120a(this));
        }

        /* renamed from: com.tianmu.e.r.r.b$a$a, reason: collision with other inner class name */
        public class C1120a implements InterfaceC1121b<ByteBuffer> {
            public C1120a(a aVar) {
            }

            @Override // com.tianmu.e.r.r.b.InterfaceC1121b
            public Class<ByteBuffer> a() {
                return ByteBuffer.class;
            }

            @Override // com.tianmu.e.r.r.b.InterfaceC1121b
            public ByteBuffer a(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }
    }

    /* renamed from: com.tianmu.e.r.r.b$b, reason: collision with other inner class name */
    public interface InterfaceC1121b<Data> {
        Class<Data> a();

        Data a(byte[] bArr);
    }

    public static class c<Data> implements com.tianmu.e.r.p.d<Data> {

        /* renamed from: a, reason: collision with root package name */
        private final byte[] f10978a;
        private final InterfaceC1121b<Data> b;

        public c(byte[] bArr, InterfaceC1121b<Data> interfaceC1121b) {
            this.f10978a = bArr;
            this.b = interfaceC1121b;
        }

        @Override // com.tianmu.e.r.p.d
        @NonNull
        public Class<Data> a() {
            return this.b.a();
        }

        @Override // com.tianmu.e.r.p.d
        public void b() {
        }

        @Override // com.tianmu.e.r.p.d
        @NonNull
        public com.tianmu.e.r.a c() {
            return com.tianmu.e.r.a.LOCAL;
        }

        @Override // com.tianmu.e.r.p.d
        public void cancel() {
        }

        @Override // com.tianmu.e.r.p.d
        public void a(@NonNull com.tianmu.e.i iVar, @NonNull d.a<? super Data> aVar) {
            aVar.a((d.a<? super Data>) this.b.a(this.f10978a));
        }
    }

    public static class d implements p<byte[], InputStream> {

        public class a implements InterfaceC1121b<InputStream> {
            public a(d dVar) {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.tianmu.e.r.r.b.InterfaceC1121b
            public InputStream a(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }

            @Override // com.tianmu.e.r.r.b.InterfaceC1121b
            public Class<InputStream> a() {
                return InputStream.class;
            }
        }

        @Override // com.tianmu.e.r.r.p
        @NonNull
        public o<byte[], InputStream> a(@NonNull s sVar) {
            return new b(new a(this));
        }
    }

    public b(InterfaceC1121b<Data> interfaceC1121b) {
        this.f10977a = interfaceC1121b;
    }

    @Override // com.tianmu.e.r.r.o
    public o.a<Data> a(@NonNull byte[] bArr, int i, int i2, @NonNull com.tianmu.e.r.k kVar) {
        return new o.a<>(new com.tianmu.e.v.d(bArr), new c(bArr, this.f10977a));
    }

    @Override // com.tianmu.e.r.r.o
    public boolean a(@NonNull byte[] bArr) {
        return true;
    }
}
