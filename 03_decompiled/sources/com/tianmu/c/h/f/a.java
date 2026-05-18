package com.tianmu.c.h.f;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.Handler;
import android.os.Looper;
import androidx.core.app.NotificationCompat;
import com.byazt.wmm.AdBaseConstants;
import com.cdo.oaps.ad.OapsKey;
import com.tianmu.biz.utils.t;
import com.tianmu.c.h.d.b;
import com.tianmu.c.h.e.g;
import com.tianmu.c.h.e.h;
import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {
    private static volatile a b;

    /* renamed from: a, reason: collision with root package name */
    private Handler f10643a = new Handler(Looper.getMainLooper());

    /* renamed from: com.tianmu.c.h.f.a$a, reason: collision with other inner class name */
    public class C1084a implements h {

        /* renamed from: a, reason: collision with root package name */
        final b[] f10644a;
        final g b;
        final a c;

        /* renamed from: com.tianmu.c.h.f.a$a$a, reason: collision with other inner class name */
        public class RunnableC1085a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final C1084a f10645a;

            public RunnableC1085a(C1084a c1084a) {
                this.f10645a = c1084a;
            }

            @Override // java.lang.Runnable
            public void run() {
                C1084a c1084a = this.f10645a;
                b bVar = c1084a.f10644a[0];
                g gVar = c1084a.b;
                if (bVar != null) {
                    gVar.a(bVar);
                } else {
                    gVar.a();
                }
            }
        }

        public C1084a(a aVar, b[] bVarArr, g gVar) {
            this.c = aVar;
            this.f10644a = bVarArr;
            this.b = gVar;
        }

        @Override // com.tianmu.c.h.e.h
        public void a() {
            if (this.c.f10643a == null || this.b == null) {
                return;
            }
            this.c.f10643a.post(new RunnableC1085a(this));
        }

        @Override // com.tianmu.c.h.e.h
        public void b() {
        }

        @Override // com.tianmu.c.h.e.h
        public void a(Cursor cursor) {
            this.f10644a[0] = this.c.a(cursor);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public b a(Cursor cursor) {
        if (cursor != null) {
            try {
                b bVar = new b();
                bVar.e(cursor.getString(cursor.getColumnIndexOrThrow("key")));
                bVar.i(cursor.getString(cursor.getColumnIndexOrThrow("path")));
                bVar.f(cursor.getString(cursor.getColumnIndexOrThrow("name")));
                bVar.b(cursor.getString(cursor.getColumnIndexOrThrow("cover")));
                bVar.h(cursor.getString(cursor.getColumnIndexOrThrow("package_name")));
                bVar.a(cursor.getString(cursor.getColumnIndexOrThrow(AdBaseConstants.MARKET_OPEN_CLICK_ID)));
                bVar.j(cursor.getString(cursor.getColumnIndexOrThrow("scheme")));
                bVar.k(cursor.getString(cursor.getColumnIndexOrThrow("start_downloads")));
                bVar.c(cursor.getString(cursor.getColumnIndexOrThrow("downloadeds")));
                bVar.l(cursor.getString(cursor.getColumnIndexOrThrow("start_installs")));
                bVar.d(cursor.getString(cursor.getColumnIndexOrThrow("installeds")));
                bVar.g(cursor.getString(cursor.getColumnIndexOrThrow("opens")));
                bVar.b(cursor.getInt(cursor.getColumnIndexOrThrow(NotificationCompat.CATEGORY_PROGRESS)));
                bVar.a(cursor.getLong(cursor.getColumnIndexOrThrow(OapsKey.KEY_SIZE)));
                bVar.a(cursor.getInt(cursor.getColumnIndexOrThrow("create_time")));
                return bVar;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public static a a() {
        if (b == null) {
            synchronized (a.class) {
                try {
                    if (b == null) {
                        b = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public void a(b bVar) {
        ArrayList arrayList = new ArrayList();
        ContentValues contentValues = new ContentValues();
        contentValues.put("key", bVar.e());
        contentValues.put("package_name", bVar.h());
        contentValues.put("path", bVar.i());
        contentValues.put("name", bVar.f());
        contentValues.put("cover", bVar.b());
        contentValues.put(AdBaseConstants.MARKET_OPEN_CLICK_ID, bVar.a());
        contentValues.put("scheme", bVar.k());
        contentValues.put("start_downloads", bVar.m());
        contentValues.put("downloadeds", bVar.c());
        contentValues.put("start_installs", bVar.n());
        contentValues.put("installeds", bVar.d());
        contentValues.put("opens", bVar.g());
        contentValues.put(NotificationCompat.CATEGORY_PROGRESS, Integer.valueOf(bVar.j()));
        contentValues.put(OapsKey.KEY_SIZE, Long.valueOf(bVar.l()));
        contentValues.put("create_time", Long.valueOf(t.b()));
        arrayList.add(contentValues);
        com.tianmu.c.h.a.b().a("download_app_info", arrayList);
    }

    public void a(g<b> gVar, String str) {
        com.tianmu.c.h.a.b().a("download_app_info", "package_name=?", new String[]{str}, null, new C1084a(this, new b[1], gVar));
    }
}
