package com.tianmu.e.r.r;

import android.util.Base64;
import androidx.annotation.NonNull;
import com.tianmu.e.r.p.d;
import com.tianmu.e.r.r.o;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class e<Model, Data> implements o<Model, Data> {

    /* renamed from: a, reason: collision with root package name */
    private final a<Data> f10980a;

    public interface a<Data> {
        Class<Data> a();

        Data a(String str);

        void a(Data data);
    }

    public static final class b<Data> implements com.tianmu.e.r.p.d<Data> {

        /* renamed from: a, reason: collision with root package name */
        private final String f10981a;
        private final a<Data> b;
        private Data c;

        public b(String str, a<Data> aVar) {
            this.f10981a = str;
            this.b = aVar;
        }

        @Override // com.tianmu.e.r.p.d
        @NonNull
        public Class<Data> a() {
            return this.b.a();
        }

        @Override // com.tianmu.e.r.p.d
        public void b() {
            try {
                this.b.a((a<Data>) this.c);
            } catch (IOException unused) {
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
                Data a2 = this.b.a(this.f10981a);
                this.c = a2;
                aVar.a((d.a<? super Data>) a2);
            } catch (IllegalArgumentException e) {
                aVar.a((Exception) e);
            }
        }
    }

    public static final class c<Model> implements p<Model, InputStream> {

        /* renamed from: a, reason: collision with root package name */
        private final a<InputStream> f10982a = new a(this);

        public class a implements a<InputStream> {
            public a(c cVar) {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.tianmu.e.r.r.e.a
            public InputStream a(String str) {
                if (!str.startsWith("data:image")) {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
                int indexOf = str.indexOf(44);
                if (indexOf == -1) {
                    throw new IllegalArgumentException("Missing comma in data URL.");
                }
                if (str.substring(0, indexOf).endsWith(";base64")) {
                    return new ByteArrayInputStream(Base64.decode(str.substring(indexOf + 1), 0));
                }
                throw new IllegalArgumentException("Not a base64 image data URL.");
            }

            @Override // com.tianmu.e.r.r.e.a
            public Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // com.tianmu.e.r.r.e.a
            public void a(InputStream inputStream) {
                inputStream.close();
            }
        }

        @Override // com.tianmu.e.r.r.p
        @NonNull
        public o<Model, InputStream> a(@NonNull s sVar) {
            return new e(this.f10982a);
        }
    }

    public e(a<Data> aVar) {
        this.f10980a = aVar;
    }

    @Override // com.tianmu.e.r.r.o
    public o.a<Data> a(@NonNull Model model, int i, int i2, @NonNull com.tianmu.e.r.k kVar) {
        return new o.a<>(new com.tianmu.e.v.d(model), new b(model.toString(), this.f10980a));
    }

    @Override // com.tianmu.e.r.r.o
    public boolean a(@NonNull Model model) {
        return model.toString().startsWith("data:image");
    }
}
