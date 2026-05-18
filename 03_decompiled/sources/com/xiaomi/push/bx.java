package com.xiaomi.push;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.xiaomi.push.af;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class bx {

    /* renamed from: a, reason: collision with root package name */
    private static volatile bx f12089a;

    /* renamed from: a, reason: collision with other field name */
    private Context f200a;

    /* renamed from: a, reason: collision with other field name */
    private bw f201a;

    /* renamed from: a, reason: collision with other field name */
    private final HashMap<String, bv> f203a = new HashMap<>();

    /* renamed from: a, reason: collision with other field name */
    private ThreadPoolExecutor f204a = new ThreadPoolExecutor(1, 1, 15, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* renamed from: a, reason: collision with other field name */
    private final ArrayList<a> f202a = new ArrayList<>();

    public static abstract class a implements Runnable {

        /* renamed from: a, reason: collision with other field name */
        private a f206a;

        /* renamed from: a, reason: collision with other field name */
        private String f207a;

        /* renamed from: a, reason: collision with other field name */
        private WeakReference<Context> f208a;
        protected String b;

        /* renamed from: a, reason: collision with other field name */
        protected bv f205a = null;

        /* renamed from: a, reason: collision with other field name */
        private Random f209a = new Random();

        /* renamed from: a, reason: collision with root package name */
        private int f12091a = 0;

        public a(String str) {
            this.f207a = str;
        }

        public SQLiteDatabase a() {
            return this.f205a.getWritableDatabase();
        }

        public abstract void a(Context context, SQLiteDatabase sQLiteDatabase);

        public void b(Context context) {
        }

        @Override // java.lang.Runnable
        public final void run() {
            final Context context;
            WeakReference<Context> weakReference = this.f208a;
            if (weakReference == null || (context = weakReference.get()) == null || context.getFilesDir() == null || this.f205a == null || TextUtils.isEmpty(this.f207a)) {
                return;
            }
            File file = new File(this.f207a);
            v.a(context, new File(file.getParentFile(), bb.b(file.getAbsolutePath())), new Runnable() { // from class: com.xiaomi.push.bx.a.1
                @Override // java.lang.Runnable
                public void run() {
                    SQLiteDatabase sQLiteDatabase = null;
                    try {
                        try {
                            sQLiteDatabase = a.this.a();
                            if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                                sQLiteDatabase.beginTransaction();
                                a.this.a(context, sQLiteDatabase);
                                sQLiteDatabase.setTransactionSuccessful();
                            }
                            if (sQLiteDatabase != null) {
                                try {
                                    sQLiteDatabase.endTransaction();
                                } catch (Exception e) {
                                    e = e;
                                    com.xiaomi.channel.commonutils.logger.b.a(e);
                                    a.this.a(context);
                                }
                            }
                            bv bvVar = a.this.f205a;
                            if (bvVar != null) {
                                bvVar.close();
                            }
                        } catch (Exception e2) {
                            com.xiaomi.channel.commonutils.logger.b.a(e2);
                            if (sQLiteDatabase != null) {
                                try {
                                    sQLiteDatabase.endTransaction();
                                } catch (Exception e3) {
                                    e = e3;
                                    com.xiaomi.channel.commonutils.logger.b.a(e);
                                    a.this.a(context);
                                }
                            }
                            bv bvVar2 = a.this.f205a;
                            if (bvVar2 != null) {
                                bvVar2.close();
                            }
                        }
                        a.this.a(context);
                    } catch (Throwable th) {
                        if (sQLiteDatabase != null) {
                            try {
                                sQLiteDatabase.endTransaction();
                            } catch (Exception e4) {
                                com.xiaomi.channel.commonutils.logger.b.a(e4);
                                a.this.a(context);
                                throw th;
                            }
                        }
                        bv bvVar3 = a.this.f205a;
                        if (bvVar3 != null) {
                            bvVar3.close();
                        }
                        a.this.a(context);
                        throw th;
                    }
                }
            });
        }

        /* renamed from: a, reason: collision with other method in class */
        public Object mo276a() {
            return null;
        }

        /* renamed from: a, reason: collision with other method in class */
        public String m277a() {
            return this.f207a;
        }

        public void a(Context context) {
            a aVar = this.f206a;
            if (aVar != null) {
                aVar.a(context, mo276a());
            }
            b(context);
        }

        public void a(Context context, Object obj) {
            bx.a(context).a(this);
        }

        public void a(bv bvVar, Context context) {
            this.f205a = bvVar;
            this.b = bvVar.a();
            this.f208a = new WeakReference<>(context);
        }

        public void a(a aVar) {
            this.f206a = aVar;
        }

        /* renamed from: a, reason: collision with other method in class */
        public boolean m278a() {
            return this.f205a == null || TextUtils.isEmpty(this.b) || this.f208a == null;
        }
    }

    public static abstract class b<T> extends a {

        /* renamed from: a, reason: collision with root package name */
        private int f12093a;

        /* renamed from: a, reason: collision with other field name */
        private String f211a;

        /* renamed from: a, reason: collision with other field name */
        private List<String> f212a;

        /* renamed from: a, reason: collision with other field name */
        private String[] f213a;
        private List<T> b;
        private String c;
        private String d;
        private String e;

        public b(String str, List<String> list, String str2, String[] strArr, String str3, String str4, String str5, int i) {
            super(str);
            this.b = new ArrayList();
            this.f212a = list;
            this.f211a = str2;
            this.f213a = strArr;
            this.c = str3;
            this.d = str4;
            this.e = str5;
            this.f12093a = i;
        }

        @Override // com.xiaomi.push.bx.a
        public SQLiteDatabase a() {
            return ((a) this).f205a.getReadableDatabase();
        }

        public abstract T a(Context context, Cursor cursor);

        public abstract void a(Context context, List<T> list);

        @Override // com.xiaomi.push.bx.a
        public void a(Context context, SQLiteDatabase sQLiteDatabase) {
            String[] strArr;
            this.b.clear();
            List<String> list = this.f212a;
            if (list == null || list.size() <= 0) {
                strArr = null;
            } else {
                String[] strArr2 = new String[this.f212a.size()];
                this.f212a.toArray(strArr2);
                strArr = strArr2;
            }
            int i = this.f12093a;
            Cursor query = sQLiteDatabase.query(super.b, strArr, this.f211a, this.f213a, this.c, this.d, this.e, i > 0 ? String.valueOf(i) : null);
            if (query != null && query.moveToFirst()) {
                do {
                    T a2 = a(context, query);
                    if (a2 != null) {
                        this.b.add(a2);
                    }
                } while (query.moveToNext());
                query.close();
            }
            a(context, (List) this.b);
        }
    }

    public static class c extends a {

        /* renamed from: a, reason: collision with root package name */
        private ArrayList<a> f12094a;

        public c(String str, ArrayList<a> arrayList) {
            super(str);
            ArrayList<a> arrayList2 = new ArrayList<>();
            this.f12094a = arrayList2;
            arrayList2.addAll(arrayList);
        }

        @Override // com.xiaomi.push.bx.a
        public final void a(Context context) {
            super.a(context);
            Iterator<a> it = this.f12094a.iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (next != null) {
                    next.a(context);
                }
            }
        }

        @Override // com.xiaomi.push.bx.a
        public void a(Context context, SQLiteDatabase sQLiteDatabase) {
            Iterator<a> it = this.f12094a.iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (next != null) {
                    next.a(context, sQLiteDatabase);
                }
            }
        }
    }

    public static class d extends a {

        /* renamed from: a, reason: collision with root package name */
        private String f12095a;

        /* renamed from: a, reason: collision with other field name */
        protected String[] f214a;

        public d(String str, String str2, String[] strArr) {
            super(str);
            this.f12095a = str2;
            this.f214a = strArr;
        }

        @Override // com.xiaomi.push.bx.a
        public void a(Context context, SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.delete(this.b, this.f12095a, this.f214a);
        }
    }

    public static class e extends a {

        /* renamed from: a, reason: collision with root package name */
        private ContentValues f12096a;

        public e(String str, ContentValues contentValues) {
            super(str);
            this.f12096a = contentValues;
        }

        @Override // com.xiaomi.push.bx.a
        public void a(Context context, SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.insert(this.b, null, this.f12096a);
        }
    }

    private bx(Context context) {
        this.f200a = context;
    }

    private bv a(String str) {
        bv bvVar = this.f203a.get(str);
        if (bvVar == null) {
            synchronized (this.f203a) {
                if (bvVar == null) {
                    try {
                        bvVar = this.f201a.a(this.f200a, str);
                        this.f203a.put(str, bvVar);
                    } finally {
                    }
                }
            }
        }
        return bvVar;
    }

    public void b(a aVar) {
        bv bvVar;
        if (aVar == null) {
            return;
        }
        if (this.f201a == null) {
            throw new IllegalStateException("should exec init method first!");
        }
        String m277a = aVar.m277a();
        synchronized (this.f203a) {
            try {
                bvVar = this.f203a.get(m277a);
                if (bvVar == null) {
                    bvVar = this.f201a.a(this.f200a, m277a);
                    this.f203a.put(m277a, bvVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.f204a.isShutdown()) {
            return;
        }
        aVar.a(bvVar, this.f200a);
        a((Runnable) aVar);
    }

    public static bx a(Context context) {
        if (f12089a == null) {
            synchronized (bx.class) {
                try {
                    if (f12089a == null) {
                        f12089a = new bx(context);
                    }
                } finally {
                }
            }
        }
        return f12089a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public String m275a(String str) {
        return a(str).a();
    }

    private void a() {
        af.a(this.f200a).b(new af.a() { // from class: com.xiaomi.push.bx.1
            @Override // com.xiaomi.push.af.a
            /* renamed from: a */
            public String mo266a() {
                return "100957";
            }

            @Override // java.lang.Runnable
            public void run() {
                synchronized (bx.this.f202a) {
                    try {
                        if (bx.this.f202a.size() > 0) {
                            if (bx.this.f202a.size() > 1) {
                                bx bxVar = bx.this;
                                bxVar.a(bxVar.f202a);
                            } else {
                                bx bxVar2 = bx.this;
                                bxVar2.b((a) bxVar2.f202a.get(0));
                            }
                            bx.this.f202a.clear();
                            System.gc();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }, com.xiaomi.push.service.ah.a(this.f200a).a(gl.StatDataProcessFrequency.a(), 5));
    }

    public void a(a aVar) {
        bv bvVar;
        if (aVar == null) {
            return;
        }
        if (this.f201a == null) {
            throw new IllegalStateException("should exec init method first!");
        }
        String m277a = aVar.m277a();
        synchronized (this.f203a) {
            try {
                bvVar = this.f203a.get(m277a);
                if (bvVar == null) {
                    bvVar = this.f201a.a(this.f200a, m277a);
                    this.f203a.put(m277a, bvVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.f204a.isShutdown()) {
            return;
        }
        aVar.a(bvVar, this.f200a);
        synchronized (this.f202a) {
            this.f202a.add(aVar);
            a();
        }
    }

    public void a(Runnable runnable) {
        if (this.f204a.isShutdown()) {
            return;
        }
        this.f204a.execute(runnable);
    }

    public void a(ArrayList<a> arrayList) {
        if (this.f201a == null) {
            throw new IllegalStateException("should exec setDbHelperFactory method first!");
        }
        HashMap hashMap = new HashMap();
        if (this.f204a.isShutdown()) {
            return;
        }
        Iterator<a> it = arrayList.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (next.m278a()) {
                next.a(a(next.m277a()), this.f200a);
            }
            ArrayList arrayList2 = (ArrayList) hashMap.get(next.m277a());
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                hashMap.put(next.m277a(), arrayList2);
            }
            arrayList2.add(next);
        }
        for (String str : hashMap.keySet()) {
            ArrayList arrayList3 = (ArrayList) hashMap.get(str);
            if (arrayList3 != null && arrayList3.size() > 0) {
                c cVar = new c(str, arrayList3);
                cVar.a(((a) arrayList3.get(0)).f205a, this.f200a);
                this.f204a.execute(cVar);
            }
        }
    }
}
