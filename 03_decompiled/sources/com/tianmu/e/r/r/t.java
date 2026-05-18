package com.tianmu.e.r.r;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.fasterxml.jackson.core.JsonPointer;
import com.tianmu.e.r.r.o;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class t<Data> implements o<Integer, Data> {

    /* renamed from: a, reason: collision with root package name */
    private final o<Uri, Data> f11007a;
    private final Resources b;

    public static final class a implements p<Integer, AssetFileDescriptor> {

        /* renamed from: a, reason: collision with root package name */
        private final Resources f11008a;

        public a(Resources resources) {
            this.f11008a = resources;
        }

        @Override // com.tianmu.e.r.r.p
        public o<Integer, AssetFileDescriptor> a(s sVar) {
            return new t(this.f11008a, sVar.a(Uri.class, AssetFileDescriptor.class));
        }
    }

    public static class b implements p<Integer, InputStream> {

        /* renamed from: a, reason: collision with root package name */
        private final Resources f11009a;

        public b(Resources resources) {
            this.f11009a = resources;
        }

        @Override // com.tianmu.e.r.r.p
        @NonNull
        public o<Integer, InputStream> a(s sVar) {
            return new t(this.f11009a, sVar.a(Uri.class, InputStream.class));
        }
    }

    public static class c implements p<Integer, Uri> {

        /* renamed from: a, reason: collision with root package name */
        private final Resources f11010a;

        public c(Resources resources) {
            this.f11010a = resources;
        }

        @Override // com.tianmu.e.r.r.p
        @NonNull
        public o<Integer, Uri> a(s sVar) {
            return new t(this.f11010a, x.a());
        }
    }

    public t(Resources resources, o<Uri, Data> oVar) {
        this.b = resources;
        this.f11007a = oVar;
    }

    @Nullable
    private Uri b(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.b.getResourcePackageName(num.intValue()) + JsonPointer.SEPARATOR + this.b.getResourceTypeName(num.intValue()) + JsonPointer.SEPARATOR + this.b.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException unused) {
            if (Log.isLoggable("ResourceLoader", 5)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Received invalid resource id: ");
                sb.append(num);
            }
            return null;
        }
    }

    @Override // com.tianmu.e.r.r.o
    public o.a<Data> a(@NonNull Integer num, int i, int i2, @NonNull com.tianmu.e.r.k kVar) {
        Uri b2 = b(num);
        if (b2 == null) {
            return null;
        }
        return this.f11007a.a(b2, i, i2, kVar);
    }

    @Override // com.tianmu.e.r.r.o
    public boolean a(@NonNull Integer num) {
        return true;
    }
}
