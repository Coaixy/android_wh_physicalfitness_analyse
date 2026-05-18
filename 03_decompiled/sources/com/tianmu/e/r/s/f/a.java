package com.tianmu.e.r.s.f;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.tianmu.e.r.f;
import com.tianmu.e.r.g;
import com.tianmu.e.r.k;
import com.tianmu.e.r.m;
import com.tianmu.e.r.q.v;
import com.tianmu.e.w.l;
import defpackage.oO00o00;
import defpackage.oO00o000;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

@RequiresApi(28)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final List<com.tianmu.e.r.f> f11061a;
    private final com.tianmu.e.r.q.a0.b b;

    /* renamed from: com.tianmu.e.r.s.f.a$a, reason: collision with other inner class name */
    public static final class C1125a implements v<Drawable> {

        /* renamed from: a, reason: collision with root package name */
        private final AnimatedImageDrawable f11062a;

        public C1125a(AnimatedImageDrawable animatedImageDrawable) {
            this.f11062a = animatedImageDrawable;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tianmu.e.r.q.v
        @NonNull
        public Drawable a() {
            return this.f11062a;
        }

        @Override // com.tianmu.e.r.q.v
        public int b() {
            int intrinsicWidth;
            int intrinsicHeight;
            intrinsicWidth = this.f11062a.getIntrinsicWidth();
            intrinsicHeight = this.f11062a.getIntrinsicHeight();
            return intrinsicWidth * intrinsicHeight * l.a(Bitmap.Config.ARGB_8888) * 2;
        }

        @Override // com.tianmu.e.r.q.v
        @NonNull
        public Class<Drawable> c() {
            return Drawable.class;
        }

        @Override // com.tianmu.e.r.q.v
        public void d() {
            this.f11062a.stop();
            this.f11062a.clearAnimationCallbacks();
        }
    }

    public static final class b implements m<ByteBuffer, Drawable> {

        /* renamed from: a, reason: collision with root package name */
        private final a f11063a;

        public b(a aVar) {
            this.f11063a = aVar;
        }

        @Override // com.tianmu.e.r.m
        public v<Drawable> a(@NonNull ByteBuffer byteBuffer, int i, int i2, @NonNull k kVar) {
            ImageDecoder.Source createSource;
            createSource = ImageDecoder.createSource(byteBuffer);
            return this.f11063a.a(createSource, i, i2, kVar);
        }

        @Override // com.tianmu.e.r.m
        public boolean a(@NonNull ByteBuffer byteBuffer, @NonNull k kVar) {
            return this.f11063a.a(byteBuffer);
        }
    }

    private a(List<com.tianmu.e.r.f> list, com.tianmu.e.r.q.a0.b bVar) {
        this.f11061a = list;
        this.b = bVar;
    }

    public static m<ByteBuffer, Drawable> a(List<com.tianmu.e.r.f> list, com.tianmu.e.r.q.a0.b bVar) {
        return new b(new a(list, bVar));
    }

    public static m<InputStream, Drawable> b(List<com.tianmu.e.r.f> list, com.tianmu.e.r.q.a0.b bVar) {
        return new c(new a(list, bVar));
    }

    public static final class c implements m<InputStream, Drawable> {

        /* renamed from: a, reason: collision with root package name */
        private final a f11064a;

        public c(a aVar) {
            this.f11064a = aVar;
        }

        @Override // com.tianmu.e.r.m
        public v<Drawable> a(@NonNull InputStream inputStream, int i, int i2, @NonNull k kVar) {
            ImageDecoder.Source createSource;
            createSource = ImageDecoder.createSource(com.tianmu.e.w.a.a(inputStream));
            return this.f11064a.a(createSource, i, i2, kVar);
        }

        @Override // com.tianmu.e.r.m
        public boolean a(@NonNull InputStream inputStream, @NonNull k kVar) {
            return this.f11064a.a(inputStream);
        }
    }

    public v<Drawable> a(@NonNull ImageDecoder.Source source, int i, int i2, @NonNull k kVar) {
        Drawable decodeDrawable;
        decodeDrawable = ImageDecoder.decodeDrawable(source, new com.tianmu.e.r.s.a(i, i2, kVar));
        if (oO00o000.OooO00o(decodeDrawable)) {
            return new C1125a(oO00o00.OooO00o(decodeDrawable));
        }
        throw new IOException("Received unexpected drawable type for animated image, failing: " + decodeDrawable);
    }

    private boolean a(f.b bVar) {
        return bVar == f.b.ANIMATED_WEBP || (Build.VERSION.SDK_INT >= 31 && bVar == f.b.ANIMATED_AVIF);
    }

    public boolean a(InputStream inputStream) {
        return a(g.b(this.f11061a, inputStream, this.b));
    }

    public boolean a(ByteBuffer byteBuffer) {
        return a(g.a(this.f11061a, byteBuffer));
    }
}
