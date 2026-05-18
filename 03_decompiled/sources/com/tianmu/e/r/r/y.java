package com.tianmu.e.r.r;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import com.tianmu.e.r.r.o;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class y<Data> implements o<Uri, Data> {
    private static final Set<String> b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "content", "android.resource")));

    /* renamed from: a, reason: collision with root package name */
    private final c<Data> f11019a;

    public static final class a implements p<Uri, AssetFileDescriptor>, c<AssetFileDescriptor> {

        /* renamed from: a, reason: collision with root package name */
        private final ContentResolver f11020a;

        public a(ContentResolver contentResolver) {
            this.f11020a = contentResolver;
        }

        @Override // com.tianmu.e.r.r.y.c
        public com.tianmu.e.r.p.d<AssetFileDescriptor> a(Uri uri) {
            return new com.tianmu.e.r.p.a(this.f11020a, uri);
        }

        @Override // com.tianmu.e.r.r.p
        public o<Uri, AssetFileDescriptor> a(s sVar) {
            return new y(this);
        }
    }

    public static class b implements p<Uri, ParcelFileDescriptor>, c<ParcelFileDescriptor> {

        /* renamed from: a, reason: collision with root package name */
        private final ContentResolver f11021a;

        public b(ContentResolver contentResolver) {
            this.f11021a = contentResolver;
        }

        @Override // com.tianmu.e.r.r.y.c
        public com.tianmu.e.r.p.d<ParcelFileDescriptor> a(Uri uri) {
            return new com.tianmu.e.r.p.i(this.f11021a, uri);
        }

        @Override // com.tianmu.e.r.r.p
        @NonNull
        public o<Uri, ParcelFileDescriptor> a(s sVar) {
            return new y(this);
        }
    }

    public interface c<Data> {
        com.tianmu.e.r.p.d<Data> a(Uri uri);
    }

    public static class d implements p<Uri, InputStream>, c<InputStream> {

        /* renamed from: a, reason: collision with root package name */
        private final ContentResolver f11022a;

        public d(ContentResolver contentResolver) {
            this.f11022a = contentResolver;
        }

        @Override // com.tianmu.e.r.r.y.c
        public com.tianmu.e.r.p.d<InputStream> a(Uri uri) {
            return new com.tianmu.e.r.p.o(this.f11022a, uri);
        }

        @Override // com.tianmu.e.r.r.p
        @NonNull
        public o<Uri, InputStream> a(s sVar) {
            return new y(this);
        }
    }

    public y(c<Data> cVar) {
        this.f11019a = cVar;
    }

    @Override // com.tianmu.e.r.r.o
    public o.a<Data> a(@NonNull Uri uri, int i, int i2, @NonNull com.tianmu.e.r.k kVar) {
        return new o.a<>(new com.tianmu.e.v.d(uri), this.f11019a.a(uri));
    }

    @Override // com.tianmu.e.r.r.o
    public boolean a(@NonNull Uri uri) {
        return b.contains(uri.getScheme());
    }
}
