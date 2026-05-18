package com.tianmu.e.r.r;

import android.net.Uri;
import androidx.annotation.NonNull;
import com.tianmu.e.r.r.o;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class z<Data> implements o<Uri, Data> {
    private static final Set<String> b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));

    /* renamed from: a, reason: collision with root package name */
    private final o<h, Data> f11023a;

    public static class a implements p<Uri, InputStream> {
        @Override // com.tianmu.e.r.r.p
        @NonNull
        public o<Uri, InputStream> a(s sVar) {
            return new z(sVar.a(h.class, InputStream.class));
        }
    }

    public z(o<h, Data> oVar) {
        this.f11023a = oVar;
    }

    @Override // com.tianmu.e.r.r.o
    public o.a<Data> a(@NonNull Uri uri, int i, int i2, @NonNull com.tianmu.e.r.k kVar) {
        return this.f11023a.a(new h(uri.toString()), i, i2, kVar);
    }

    @Override // com.tianmu.e.r.r.o
    public boolean a(@NonNull Uri uri) {
        return b.contains(uri.getScheme());
    }
}
