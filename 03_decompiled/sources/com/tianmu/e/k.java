package com.tianmu.e;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.os.Trace;
import androidx.annotation.Nullable;
import com.bumptech.glide.Registry;
import com.tianmu.e.d;
import com.tianmu.e.r.p.e;
import com.tianmu.e.r.p.k;
import com.tianmu.e.r.p.m;
import com.tianmu.e.r.r.a;
import com.tianmu.e.r.r.a0.a;
import com.tianmu.e.r.r.a0.b;
import com.tianmu.e.r.r.a0.c;
import com.tianmu.e.r.r.a0.d;
import com.tianmu.e.r.r.a0.e;
import com.tianmu.e.r.r.b;
import com.tianmu.e.r.r.d;
import com.tianmu.e.r.r.e;
import com.tianmu.e.r.r.g;
import com.tianmu.e.r.r.l;
import com.tianmu.e.r.r.t;
import com.tianmu.e.r.r.u;
import com.tianmu.e.r.r.v;
import com.tianmu.e.r.r.w;
import com.tianmu.e.r.r.x;
import com.tianmu.e.r.r.y;
import com.tianmu.e.r.r.z;
import com.tianmu.e.r.s.d.b0;
import com.tianmu.e.r.s.d.c0;
import com.tianmu.e.r.s.d.p;
import com.tianmu.e.r.s.d.t;
import com.tianmu.e.r.s.d.z;
import com.tianmu.e.r.s.e.a;
import com.tianmu.e.w.f;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class k {

    public class a implements f.b<j> {

        /* renamed from: a, reason: collision with root package name */
        private boolean f10850a;
        final c b;
        final List c;
        final com.tianmu.e.s.a d;

        public a(c cVar, List list, com.tianmu.e.s.a aVar) {
            this.b = cVar;
            this.c = list;
            this.d = aVar;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tianmu.e.w.f.b
        public j a() {
            if (this.f10850a) {
                throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
            }
            Trace.beginSection("Glide registry");
            this.f10850a = true;
            try {
                return k.a(this.b, this.c, this.d);
            } finally {
                this.f10850a = false;
                Trace.endSection();
            }
        }
    }

    public static j a(c cVar, List<com.tianmu.e.s.c> list, @Nullable com.tianmu.e.s.a aVar) {
        com.tianmu.e.r.q.a0.e c = cVar.c();
        com.tianmu.e.r.q.a0.b b = cVar.b();
        Context applicationContext = cVar.f().getApplicationContext();
        f e = cVar.f().e();
        j jVar = new j();
        a(applicationContext, jVar, c, b, e);
        a(applicationContext, cVar, jVar, list, aVar);
        return jVar;
    }

    public static f.b<j> b(c cVar, List<com.tianmu.e.s.c> list, @Nullable com.tianmu.e.s.a aVar) {
        return new a(cVar, list, aVar);
    }

    private static void a(Context context, c cVar, j jVar, List<com.tianmu.e.s.c> list, @Nullable com.tianmu.e.s.a aVar) {
        for (com.tianmu.e.s.c cVar2 : list) {
            try {
                cVar2.a(context, cVar, jVar);
            } catch (AbstractMethodError e) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: " + cVar2.getClass().getName(), e);
            }
        }
        if (aVar != null) {
            aVar.a(context, cVar, jVar);
        }
    }

    private static void a(Context context, j jVar, com.tianmu.e.r.q.a0.e eVar, com.tianmu.e.r.q.a0.b bVar, f fVar) {
        com.tianmu.e.r.m gVar;
        com.tianmu.e.r.m zVar;
        j jVar2;
        Object obj;
        jVar.a((com.tianmu.e.r.f) new com.tianmu.e.r.s.d.k());
        int i = Build.VERSION.SDK_INT;
        if (i >= 27) {
            jVar.a((com.tianmu.e.r.f) new p());
        }
        Resources resources = context.getResources();
        List<com.tianmu.e.r.f> a2 = jVar.a();
        com.tianmu.e.r.s.h.a aVar = new com.tianmu.e.r.s.h.a(context, a2, eVar, bVar);
        com.tianmu.e.r.m<ParcelFileDescriptor, Bitmap> c = c0.c(eVar);
        com.tianmu.e.r.s.d.m mVar = new com.tianmu.e.r.s.d.m(jVar.a(), resources.getDisplayMetrics(), eVar, bVar);
        if (i < 28 || !fVar.a(d.b.class)) {
            gVar = new com.tianmu.e.r.s.d.g(mVar);
            zVar = new z(mVar, bVar);
        } else {
            zVar = new t();
            gVar = new com.tianmu.e.r.s.d.h();
        }
        if (i >= 28) {
            jVar.a("Animation", InputStream.class, Drawable.class, com.tianmu.e.r.s.f.a.b(a2, bVar));
            jVar.a("Animation", ByteBuffer.class, Drawable.class, com.tianmu.e.r.s.f.a.a(a2, bVar));
        }
        com.tianmu.e.r.s.f.e eVar2 = new com.tianmu.e.r.s.f.e(context);
        com.tianmu.e.r.s.d.c cVar = new com.tianmu.e.r.s.d.c(bVar);
        com.tianmu.e.r.s.i.a aVar2 = new com.tianmu.e.r.s.i.a();
        com.tianmu.e.r.s.i.d dVar = new com.tianmu.e.r.s.i.d();
        ContentResolver contentResolver = context.getContentResolver();
        jVar.a(ByteBuffer.class, new com.tianmu.e.r.r.c()).a(InputStream.class, new v(bVar)).a(Registry.BUCKET_BITMAP, ByteBuffer.class, Bitmap.class, gVar).a(Registry.BUCKET_BITMAP, InputStream.class, Bitmap.class, zVar);
        if (com.tianmu.e.r.p.m.c()) {
            jVar.a(Registry.BUCKET_BITMAP, ParcelFileDescriptor.class, Bitmap.class, new com.tianmu.e.r.s.d.v(mVar));
        }
        jVar.a(Registry.BUCKET_BITMAP, ParcelFileDescriptor.class, Bitmap.class, c).a(Registry.BUCKET_BITMAP, AssetFileDescriptor.class, Bitmap.class, c0.a(eVar)).a(Bitmap.class, Bitmap.class, x.a.a()).a(Registry.BUCKET_BITMAP, Bitmap.class, Bitmap.class, new b0()).a(Bitmap.class, (com.tianmu.e.r.n) cVar).a(Registry.BUCKET_BITMAP_DRAWABLE, ByteBuffer.class, BitmapDrawable.class, new com.tianmu.e.r.s.d.a(resources, gVar)).a(Registry.BUCKET_BITMAP_DRAWABLE, InputStream.class, BitmapDrawable.class, new com.tianmu.e.r.s.d.a(resources, zVar)).a(Registry.BUCKET_BITMAP_DRAWABLE, ParcelFileDescriptor.class, BitmapDrawable.class, new com.tianmu.e.r.s.d.a(resources, c)).a(BitmapDrawable.class, (com.tianmu.e.r.n) new com.tianmu.e.r.s.d.b(eVar, cVar)).a("Animation", InputStream.class, com.tianmu.e.r.s.h.c.class, new com.tianmu.e.r.s.h.j(a2, aVar, bVar)).a("Animation", ByteBuffer.class, com.tianmu.e.r.s.h.c.class, aVar).a(com.tianmu.e.r.s.h.c.class, (com.tianmu.e.r.n) new com.tianmu.e.r.s.h.d()).a(com.tianmu.e.q.a.class, com.tianmu.e.q.a.class, x.a.a()).a(Registry.BUCKET_BITMAP, com.tianmu.e.q.a.class, Bitmap.class, new com.tianmu.e.r.s.h.h(eVar)).a(Uri.class, Drawable.class, eVar2).a(Uri.class, Bitmap.class, new com.tianmu.e.r.s.d.x(eVar2, eVar)).a((e.a<?>) new a.C1124a()).a(File.class, ByteBuffer.class, new d.b()).a(File.class, InputStream.class, new g.e()).a(File.class, File.class, new com.tianmu.e.r.s.g.a()).a(File.class, ParcelFileDescriptor.class, new g.b()).a(File.class, File.class, x.a.a()).a((e.a<?>) new k.a(bVar));
        if (com.tianmu.e.r.p.m.c()) {
            jVar2 = jVar;
            obj = AssetFileDescriptor.class;
            jVar2.a((e.a<?>) new m.a());
        } else {
            jVar2 = jVar;
            obj = AssetFileDescriptor.class;
        }
        com.tianmu.e.r.r.p<Integer, InputStream> c2 = com.tianmu.e.r.r.f.c(context);
        com.tianmu.e.r.r.p<Integer, AssetFileDescriptor> a3 = com.tianmu.e.r.r.f.a(context);
        com.tianmu.e.r.r.p<Integer, Drawable> b = com.tianmu.e.r.r.f.b(context);
        Class cls = Integer.TYPE;
        jVar2.a(cls, InputStream.class, c2).a(Integer.class, InputStream.class, c2).a(cls, (Class) obj, (com.tianmu.e.r.r.p) a3).a(Integer.class, (Class) obj, (com.tianmu.e.r.r.p) a3).a(cls, Drawable.class, b).a(Integer.class, Drawable.class, b).a(Uri.class, InputStream.class, u.b(context)).a(Uri.class, (Class) obj, (com.tianmu.e.r.r.p) u.a(context));
        t.c cVar2 = new t.c(resources);
        t.a aVar3 = new t.a(resources);
        t.b bVar2 = new t.b(resources);
        jVar2.a(Integer.class, Uri.class, cVar2).a(cls, Uri.class, cVar2).a(Integer.class, (Class) obj, (com.tianmu.e.r.r.p) aVar3).a(cls, (Class) obj, (com.tianmu.e.r.r.p) aVar3).a(Integer.class, InputStream.class, bVar2).a(cls, InputStream.class, bVar2);
        jVar2.a(String.class, InputStream.class, new e.c()).a(Uri.class, InputStream.class, new e.c()).a(String.class, InputStream.class, new w.c()).a(String.class, ParcelFileDescriptor.class, new w.b()).a(String.class, (Class) obj, (com.tianmu.e.r.r.p) new w.a()).a(Uri.class, InputStream.class, new a.c(context.getAssets())).a(Uri.class, (Class) obj, (com.tianmu.e.r.r.p) new a.b(context.getAssets())).a(Uri.class, InputStream.class, new b.a(context)).a(Uri.class, InputStream.class, new c.a(context));
        if (i >= 29) {
            jVar2.a(Uri.class, InputStream.class, new d.c(context));
            jVar2.a(Uri.class, ParcelFileDescriptor.class, new d.b(context));
        }
        jVar2.a(Uri.class, InputStream.class, new y.d(contentResolver)).a(Uri.class, ParcelFileDescriptor.class, new y.b(contentResolver)).a(Uri.class, (Class) obj, (com.tianmu.e.r.r.p) new y.a(contentResolver)).a(Uri.class, InputStream.class, new z.a()).a(URL.class, InputStream.class, new e.a()).a(Uri.class, File.class, new l.a(context)).a(com.tianmu.e.r.r.h.class, InputStream.class, new a.C1118a()).a(byte[].class, ByteBuffer.class, new b.a()).a(byte[].class, InputStream.class, new b.d()).a(Uri.class, Uri.class, x.a.a()).a(Drawable.class, Drawable.class, x.a.a()).a(Drawable.class, Drawable.class, new com.tianmu.e.r.s.f.f()).a(Bitmap.class, BitmapDrawable.class, new com.tianmu.e.r.s.i.b(resources)).a(Bitmap.class, byte[].class, aVar2).a(Drawable.class, byte[].class, new com.tianmu.e.r.s.i.c(eVar, aVar2, dVar)).a(com.tianmu.e.r.s.h.c.class, byte[].class, dVar);
        com.tianmu.e.r.m<ByteBuffer, Bitmap> b2 = c0.b(eVar);
        jVar2.a(ByteBuffer.class, Bitmap.class, b2);
        jVar2.a(ByteBuffer.class, BitmapDrawable.class, new com.tianmu.e.r.s.d.a(resources, b2));
    }
}
