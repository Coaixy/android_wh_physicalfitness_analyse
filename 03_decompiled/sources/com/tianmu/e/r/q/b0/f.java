package com.tianmu.e.r.q.b0;

import android.content.Context;
import com.bumptech.glide.load.engine.cache.DiskCache;
import com.tianmu.e.r.q.b0.d;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class f extends d {

    public class a implements d.a {

        /* renamed from: a, reason: collision with root package name */
        final Context f10918a;
        final String b;

        public a(Context context, String str) {
            this.f10918a = context;
            this.b = str;
        }

        @Override // com.tianmu.e.r.q.b0.d.a
        public File a() {
            File cacheDir = this.f10918a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            String str = this.b;
            return str != null ? new File(cacheDir, str) : cacheDir;
        }
    }

    public f(Context context) {
        this(context, DiskCache.Factory.DEFAULT_DISK_CACHE_DIR, 262144000L);
    }

    public f(Context context, String str, long j) {
        super(new a(context, str), j);
    }
}
