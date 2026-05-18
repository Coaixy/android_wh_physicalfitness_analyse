package com.tianmu.e.r.r;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.tianmu.e.r.r.o;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a<Data> implements o<Uri, Data> {
    private static final int c = 22;

    /* renamed from: a, reason: collision with root package name */
    private final AssetManager f10964a;
    private final InterfaceC1117a<Data> b;

    /* renamed from: com.tianmu.e.r.r.a$a, reason: collision with other inner class name */
    public interface InterfaceC1117a<Data> {
        com.tianmu.e.r.p.d<Data> a(AssetManager assetManager, String str);
    }

    public static class b implements p<Uri, AssetFileDescriptor>, InterfaceC1117a<AssetFileDescriptor> {

        /* renamed from: a, reason: collision with root package name */
        private final AssetManager f10965a;

        public b(AssetManager assetManager) {
            this.f10965a = assetManager;
        }

        @Override // com.tianmu.e.r.r.a.InterfaceC1117a
        public com.tianmu.e.r.p.d<AssetFileDescriptor> a(AssetManager assetManager, String str) {
            return new com.tianmu.e.r.p.h(assetManager, str);
        }

        @Override // com.tianmu.e.r.r.p
        @NonNull
        public o<Uri, AssetFileDescriptor> a(s sVar) {
            return new a(this.f10965a, this);
        }
    }

    public static class c implements p<Uri, InputStream>, InterfaceC1117a<InputStream> {

        /* renamed from: a, reason: collision with root package name */
        private final AssetManager f10966a;

        public c(AssetManager assetManager) {
            this.f10966a = assetManager;
        }

        @Override // com.tianmu.e.r.r.a.InterfaceC1117a
        public com.tianmu.e.r.p.d<InputStream> a(AssetManager assetManager, String str) {
            return new com.tianmu.e.r.p.n(assetManager, str);
        }

        @Override // com.tianmu.e.r.r.p
        @NonNull
        public o<Uri, InputStream> a(s sVar) {
            return new a(this.f10966a, this);
        }
    }

    public a(AssetManager assetManager, InterfaceC1117a<Data> interfaceC1117a) {
        this.f10964a = assetManager;
        this.b = interfaceC1117a;
    }

    @Override // com.tianmu.e.r.r.o
    public o.a<Data> a(@NonNull Uri uri, int i, int i2, @NonNull com.tianmu.e.r.k kVar) {
        return new o.a<>(new com.tianmu.e.v.d(uri), this.b.a(this.f10964a, uri.toString().substring(c)));
    }

    @Override // com.tianmu.e.r.r.o
    public boolean a(@NonNull Uri uri) {
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }
}
