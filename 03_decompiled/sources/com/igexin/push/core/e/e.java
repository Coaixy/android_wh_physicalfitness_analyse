package com.igexin.push.core.e;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.igexin.push.core.b.n;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class e implements a {
    private static final String b = "RALDataManager";
    private static final int c = 318;
    private static final int d = 300;
    private static volatile e e;

    /* renamed from: a, reason: collision with root package name */
    public final List<n> f6149a = new CopyOnWriteArrayList();

    /* renamed from: com.igexin.push.core.e.e$3, reason: invalid class name */
    public class AnonymousClass3 extends com.igexin.push.b.d {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f6152a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(ContentValues contentValues, long j) {
            super(contentValues);
            this.f6152a = j;
        }

        @Override // com.igexin.push.b.d
        public final void a_() throws Exception {
            this.d.update(com.igexin.push.core.b.aa, this.h, "id=?", new String[]{String.valueOf(this.f6152a)});
        }
    }

    private e() {
    }

    private int a(byte b2) {
        Iterator<n> it = this.f6149a.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next().c == b2) {
                i++;
            }
        }
        return i;
    }

    private List<n> b() {
        return this.f6149a;
    }

    @Override // com.igexin.push.core.e.a
    public final void c(SQLiteDatabase sQLiteDatabase) {
    }

    public static ContentValues a(n nVar) {
        if (nVar == null) {
            return null;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Long.valueOf(nVar.f6107a));
        contentValues.put("data", com.igexin.c.b.a.b(nVar.b.getBytes()));
        contentValues.put("type", Byte.valueOf(nVar.c));
        contentValues.put(CrashHianalyticsData.TIME, Long.valueOf(nVar.d));
        contentValues.put("send_times", Integer.valueOf(nVar.e));
        return contentValues;
    }

    private void b(byte b2) {
        n nVar;
        try {
            Iterator<n> it = this.f6149a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    nVar = null;
                    break;
                } else {
                    nVar = it.next();
                    if (nVar.c == b2) {
                        break;
                    }
                }
            }
            if (nVar != null) {
                a(nVar.f6107a, true);
            }
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
        }
    }

    public final n a(long j) {
        for (n nVar : this.f6149a) {
            if (nVar.f6107a == j) {
                return nVar;
            }
        }
        return null;
    }

    @Override // com.igexin.push.core.e.a
    public final void b(SQLiteDatabase sQLiteDatabase) {
        Cursor cursor = null;
        try {
            try {
                cursor = sQLiteDatabase.query(com.igexin.push.core.b.aa, new String[]{"id", "data", "type", CrashHianalyticsData.TIME, "send_times"}, null, null, null, null, null);
                long currentTimeMillis = System.currentTimeMillis();
                if (cursor != null) {
                    while (cursor.moveToNext()) {
                        long j = cursor.getLong(0);
                        byte b2 = (byte) cursor.getInt(2);
                        long j2 = cursor.getLong(3);
                        int i = cursor.getInt(4);
                        if ((j2 == 0 || currentTimeMillis - j2 <= 259200000) && i < com.igexin.push.config.d.N - 1) {
                            List<n> list = this.f6149a;
                            n nVar = new n(j, new String(com.igexin.c.b.a.c(cursor.getBlob(1))), b2, j2);
                            nVar.e = i;
                            list.add(nVar);
                        } else {
                            a(j, true);
                        }
                    }
                }
                if (cursor != null) {
                    cursor.close();
                }
            } catch (Exception e2) {
                com.igexin.c.a.c.a.a(e2);
                if (cursor != null) {
                    cursor.close();
                }
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    public static e a() {
        if (e == null) {
            synchronized (e.class) {
                try {
                    if (e == null) {
                        e = new e();
                    }
                } finally {
                }
            }
        }
        return e;
    }

    public final void b(final n nVar) {
        byte b2;
        if (this.f6149a.size() < 318 || (b2 = nVar.c) == 2 || b2 == 7) {
            byte b3 = nVar.c;
            if (b3 != 2) {
                if (b3 != 3) {
                    if (b3 != 5) {
                        if (b3 != 6) {
                            if (b3 != 7) {
                                if (b3 == 8 && a((byte) 8) >= 3) {
                                    return;
                                }
                            }
                        } else if (a((byte) 6) >= 10) {
                            return;
                        }
                    } else if (a((byte) 5) >= 3) {
                        return;
                    }
                } else if (a((byte) 3) >= 300) {
                    return;
                }
                this.f6149a.add(nVar);
                com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new com.igexin.push.b.d(a(nVar)) { // from class: com.igexin.push.core.e.e.1
                    @Override // com.igexin.push.b.d
                    public final void a_() throws Exception {
                        this.d.replace(com.igexin.push.core.b.aa, null, this.h);
                    }
                }, false, true);
            }
            b(b3);
            this.f6149a.add(nVar);
            com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new com.igexin.push.b.d(a(nVar)) { // from class: com.igexin.push.core.e.e.1
                @Override // com.igexin.push.b.d
                public final void a_() throws Exception {
                    this.d.replace(com.igexin.push.core.b.aa, null, this.h);
                }
            }, false, true);
        }
    }

    public final void a(final long j, boolean z) {
        n a2 = a(j);
        if (a2 != null) {
            this.f6149a.remove(a2);
        }
        com.igexin.c.a.b.e.a().a(new com.igexin.push.b.d(a(a2)) { // from class: com.igexin.push.core.e.e.2
            @Override // com.igexin.push.b.d
            public final void a_() throws Exception {
                this.d.delete(com.igexin.push.core.b.aa, "id=?", new String[]{String.valueOf(j)});
            }
        }, z, !z);
    }

    @Override // com.igexin.push.core.e.a
    public final void a(SQLiteDatabase sQLiteDatabase) {
    }

    private boolean a(long j, long j2) {
        n a2 = a(j);
        if (a2 == null) {
            return false;
        }
        a2.d = j2;
        a2.e++;
        com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new AnonymousClass3(a(a2), j), true, true);
        return true;
    }
}
