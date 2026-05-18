package com.tianmu.e.r.r;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tianmu.e.r.r.o;
import java.io.InputStream;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class u<DataT> implements o<Uri, DataT> {

    /* renamed from: a, reason: collision with root package name */
    private final Context f11011a;
    private final o<Integer, DataT> b;

    public static final class a implements p<Uri, AssetFileDescriptor> {

        /* renamed from: a, reason: collision with root package name */
        private final Context f11012a;

        public a(Context context) {
            this.f11012a = context;
        }

        @Override // com.tianmu.e.r.r.p
        @NonNull
        public o<Uri, AssetFileDescriptor> a(@NonNull s sVar) {
            return new u(this.f11012a, sVar.a(Integer.class, AssetFileDescriptor.class));
        }
    }

    public static final class b implements p<Uri, InputStream> {

        /* renamed from: a, reason: collision with root package name */
        private final Context f11013a;

        public b(Context context) {
            this.f11013a = context;
        }

        @Override // com.tianmu.e.r.r.p
        @NonNull
        public o<Uri, InputStream> a(@NonNull s sVar) {
            return new u(this.f11013a, sVar.a(Integer.class, InputStream.class));
        }
    }

    public u(Context context, o<Integer, DataT> oVar) {
        this.f11011a = context.getApplicationContext();
        this.b = oVar;
    }

    @Nullable
    private o.a<DataT> b(@NonNull Uri uri, int i, int i2, @NonNull com.tianmu.e.r.k kVar) {
        o.a<DataT> aVar = null;
        try {
            int parseInt = Integer.parseInt(uri.getPathSegments().get(0));
            if (parseInt != 0) {
                aVar = this.b.a(Integer.valueOf(parseInt), i, i2, kVar);
            } else if (Log.isLoggable("ResourceUriLoader", 5)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Failed to parse a valid non-0 resource id from: ");
                sb.append(uri);
            }
        } catch (NumberFormatException unused) {
            if (Log.isLoggable("ResourceUriLoader", 5)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Failed to parse resource id from: ");
                sb2.append(uri);
            }
        }
        return aVar;
    }

    @Nullable
    private o.a<DataT> c(@NonNull Uri uri, int i, int i2, @NonNull com.tianmu.e.r.k kVar) {
        List<String> pathSegments = uri.getPathSegments();
        String str = pathSegments.get(0);
        int identifier = this.f11011a.getResources().getIdentifier(pathSegments.get(1), str, this.f11011a.getPackageName());
        if (identifier != 0) {
            return this.b.a(Integer.valueOf(identifier), i, i2, kVar);
        }
        if (!Log.isLoggable("ResourceUriLoader", 5)) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Failed to find resource id for: ");
        sb.append(uri);
        return null;
    }

    @Override // com.tianmu.e.r.r.o
    @Nullable
    public o.a<DataT> a(@NonNull Uri uri, int i, int i2, @NonNull com.tianmu.e.r.k kVar) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 1) {
            return b(uri, i, i2, kVar);
        }
        if (pathSegments.size() == 2) {
            return c(uri, i, i2, kVar);
        }
        if (Log.isLoggable("ResourceUriLoader", 5)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Failed to parse resource uri: ");
            sb.append(uri);
        }
        return null;
    }

    public static p<Uri, InputStream> b(Context context) {
        return new b(context);
    }

    public static p<Uri, AssetFileDescriptor> a(Context context) {
        return new a(context);
    }

    @Override // com.tianmu.e.r.r.o
    public boolean a(@NonNull Uri uri) {
        return "android.resource".equals(uri.getScheme()) && this.f11011a.getPackageName().equals(uri.getAuthority());
    }
}
