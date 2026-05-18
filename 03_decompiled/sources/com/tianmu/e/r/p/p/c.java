package com.tianmu.e.r.p.p;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.tianmu.e.i;
import com.tianmu.e.r.p.d;
import com.tianmu.e.r.p.g;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c implements com.tianmu.e.r.p.d<InputStream> {

    /* renamed from: a, reason: collision with root package name */
    private final Uri f10894a;
    private final e b;
    private InputStream c;

    public static class a implements d {
        private static final String[] b = {"_data"};

        /* renamed from: a, reason: collision with root package name */
        private final ContentResolver f10895a;

        public a(ContentResolver contentResolver) {
            this.f10895a = contentResolver;
        }

        @Override // com.tianmu.e.r.p.p.d
        public Cursor a(Uri uri) {
            return this.f10895a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, b, "kind = 1 AND image_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    public static class b implements d {
        private static final String[] b = {"_data"};

        /* renamed from: a, reason: collision with root package name */
        private final ContentResolver f10896a;

        public b(ContentResolver contentResolver) {
            this.f10896a = contentResolver;
        }

        @Override // com.tianmu.e.r.p.p.d
        public Cursor a(Uri uri) {
            return this.f10896a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, b, "kind = 1 AND video_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    @VisibleForTesting
    public c(Uri uri, e eVar) {
        this.f10894a = uri;
        this.b = eVar;
    }

    public static c a(Context context, Uri uri) {
        return a(context, uri, new a(context.getContentResolver()));
    }

    public static c b(Context context, Uri uri) {
        return a(context, uri, new b(context.getContentResolver()));
    }

    private InputStream d() {
        InputStream b2 = this.b.b(this.f10894a);
        int a2 = b2 != null ? this.b.a(this.f10894a) : -1;
        return a2 != -1 ? new g(b2, a2) : b2;
    }

    @Override // com.tianmu.e.r.p.d
    @NonNull
    public com.tianmu.e.r.a c() {
        return com.tianmu.e.r.a.LOCAL;
    }

    @Override // com.tianmu.e.r.p.d
    public void cancel() {
    }

    private static c a(Context context, Uri uri, d dVar) {
        return new c(uri, new e(com.tianmu.e.c.a(context).g().a(), dVar, com.tianmu.e.c.a(context).b(), context.getContentResolver()));
    }

    @Override // com.tianmu.e.r.p.d
    public void b() {
        InputStream inputStream = this.c;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.tianmu.e.r.p.d
    @NonNull
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // com.tianmu.e.r.p.d
    public void a(@NonNull i iVar, @NonNull d.a<? super InputStream> aVar) {
        try {
            InputStream d = d();
            this.c = d;
            aVar.a((d.a<? super InputStream>) d);
        } catch (FileNotFoundException e) {
            aVar.a((Exception) e);
        }
    }
}
