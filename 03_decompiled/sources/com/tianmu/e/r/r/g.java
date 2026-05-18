package com.tianmu.e.r.r;

import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import com.tianmu.e.r.p.d;
import com.tianmu.e.r.r.o;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class g<Data> implements o<File, Data> {

    /* renamed from: a, reason: collision with root package name */
    private final d<Data> f10988a;

    public static class a<Data> implements p<File, Data> {

        /* renamed from: a, reason: collision with root package name */
        private final d<Data> f10989a;

        public a(d<Data> dVar) {
            this.f10989a = dVar;
        }

        @Override // com.tianmu.e.r.r.p
        @NonNull
        public final o<File, Data> a(@NonNull s sVar) {
            return new g(this.f10989a);
        }
    }

    public static class b extends a<ParcelFileDescriptor> {

        public class a implements d<ParcelFileDescriptor> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.tianmu.e.r.r.g.d
            public ParcelFileDescriptor a(File file) {
                return ParcelFileDescriptor.open(file, 268435456);
            }

            @Override // com.tianmu.e.r.r.g.d
            public Class<ParcelFileDescriptor> a() {
                return ParcelFileDescriptor.class;
            }

            @Override // com.tianmu.e.r.r.g.d
            public void a(ParcelFileDescriptor parcelFileDescriptor) {
                parcelFileDescriptor.close();
            }
        }

        public b() {
            super(new a());
        }
    }

    public static final class c<Data> implements com.tianmu.e.r.p.d<Data> {

        /* renamed from: a, reason: collision with root package name */
        private final File f10990a;
        private final d<Data> b;
        private Data c;

        public c(File file, d<Data> dVar) {
            this.f10990a = file;
            this.b = dVar;
        }

        @Override // com.tianmu.e.r.p.d
        @NonNull
        public Class<Data> a() {
            return this.b.a();
        }

        @Override // com.tianmu.e.r.p.d
        public void b() {
            Data data = this.c;
            if (data != null) {
                try {
                    this.b.a((d<Data>) data);
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.tianmu.e.r.p.d
        @NonNull
        public com.tianmu.e.r.a c() {
            return com.tianmu.e.r.a.LOCAL;
        }

        @Override // com.tianmu.e.r.p.d
        public void cancel() {
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [Data, java.lang.Object] */
        @Override // com.tianmu.e.r.p.d
        public void a(@NonNull com.tianmu.e.i iVar, @NonNull d.a<? super Data> aVar) {
            try {
                Data a2 = this.b.a(this.f10990a);
                this.c = a2;
                aVar.a((d.a<? super Data>) a2);
            } catch (FileNotFoundException e) {
                aVar.a((Exception) e);
            }
        }
    }

    public interface d<Data> {
        Class<Data> a();

        Data a(File file);

        void a(Data data);
    }

    public static class e extends a<InputStream> {

        public class a implements d<InputStream> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.tianmu.e.r.r.g.d
            public InputStream a(File file) {
                return new FileInputStream(file);
            }

            @Override // com.tianmu.e.r.r.g.d
            public Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // com.tianmu.e.r.r.g.d
            public void a(InputStream inputStream) {
                inputStream.close();
            }
        }

        public e() {
            super(new a());
        }
    }

    public g(d<Data> dVar) {
        this.f10988a = dVar;
    }

    @Override // com.tianmu.e.r.r.o
    public o.a<Data> a(@NonNull File file, int i, int i2, @NonNull com.tianmu.e.r.k kVar) {
        return new o.a<>(new com.tianmu.e.v.d(file), new c(file, this.f10988a));
    }

    @Override // com.tianmu.e.r.r.o
    public boolean a(@NonNull File file) {
        return true;
    }
}
