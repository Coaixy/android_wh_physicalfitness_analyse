package com.tianmu.e.r.r;

import androidx.annotation.NonNull;
import com.tianmu.e.r.p.d;
import com.tianmu.e.r.r.o;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class d implements o<File, ByteBuffer> {

    public static final class a implements com.tianmu.e.r.p.d<ByteBuffer> {

        /* renamed from: a, reason: collision with root package name */
        private final File f10979a;

        public a(File file) {
            this.f10979a = file;
        }

        @Override // com.tianmu.e.r.p.d
        @NonNull
        public Class<ByteBuffer> a() {
            return ByteBuffer.class;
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
        public void a(@NonNull com.tianmu.e.i iVar, @NonNull d.a<? super ByteBuffer> aVar) {
            try {
                aVar.a((d.a<? super ByteBuffer>) com.tianmu.e.w.a.a(this.f10979a));
            } catch (IOException e) {
                aVar.a((Exception) e);
            }
        }
    }

    public static class b implements p<File, ByteBuffer> {
        @Override // com.tianmu.e.r.r.p
        @NonNull
        public o<File, ByteBuffer> a(@NonNull s sVar) {
            return new d();
        }
    }

    @Override // com.tianmu.e.r.r.o
    public o.a<ByteBuffer> a(@NonNull File file, int i, int i2, @NonNull com.tianmu.e.r.k kVar) {
        return new o.a<>(new com.tianmu.e.v.d(file), new a(file));
    }

    @Override // com.tianmu.e.r.r.o
    public boolean a(@NonNull File file) {
        return true;
    }
}
