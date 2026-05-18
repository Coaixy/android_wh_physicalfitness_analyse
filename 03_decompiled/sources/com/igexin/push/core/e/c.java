package com.igexin.push.core.e;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.igexin.push.core.b.k;
import com.igexin.push.core.d;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class c implements a {
    private static c c;
    private ArrayList<k> d;
    private boolean e;
    private String b = "MessageDataManager";

    /* renamed from: a, reason: collision with root package name */
    public int f6145a = -1;

    /* renamed from: com.igexin.push.core.e.c$1, reason: invalid class name */
    public class AnonymousClass1 extends com.igexin.push.b.d {
        public AnonymousClass1() {
        }

        @Override // com.igexin.push.b.d
        public final void a_() throws Exception {
            Cursor cursor = null;
            try {
                com.igexin.push.b.b bVar = d.a.f6125a.i;
                cursor = bVar.a("message", new String[]{"status"}, new String[]{"0"}, null, null);
                if (cursor != null) {
                    while (cursor.moveToNext()) {
                        byte[] blob = cursor.getBlob(cursor.getColumnIndex("info"));
                        long j = cursor.getLong(cursor.getColumnIndex("createtime"));
                        try {
                            JSONObject jSONObject = new JSONObject(new String(com.igexin.c.b.a.c(blob)));
                            String string = jSONObject.getString("taskid");
                            if (jSONObject.has("condition") && !c.b(jSONObject) && System.currentTimeMillis() - j > 259200000) {
                                String unused = c.this.b;
                                com.igexin.c.a.c.a.a(c.this.b + "|del condition taskid = " + string, new Object[0]);
                                bVar.a("message", new String[]{"taskid"}, new String[]{string});
                            }
                        } catch (Throwable th) {
                            com.igexin.c.a.c.a.a(th);
                        }
                    }
                }
            } catch (Throwable th2) {
                try {
                    com.igexin.c.a.c.a.a(th2);
                    if (cursor != null) {
                        cursor.close();
                    }
                } finally {
                    if (cursor != null) {
                        cursor.close();
                    }
                }
            }
        }
    }

    /* renamed from: com.igexin.push.core.e.c$2, reason: invalid class name */
    public class AnonymousClass2 extends com.igexin.push.b.d {
        public AnonymousClass2() {
        }

        @Override // com.igexin.push.b.d
        public final void a_() throws Exception {
            d.a.f6125a.i.a("message", "createtime <= ".concat(String.valueOf(System.currentTimeMillis() - 604800000)));
        }
    }

    public static c a() {
        if (c == null) {
            synchronized (c.class) {
                try {
                    if (c == null) {
                        c = new c();
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public static int b() {
        Cursor cursor = null;
        try {
            cursor = d.a.f6125a.i.a("message", null, null, null, null);
        } catch (Throwable th) {
            try {
                com.igexin.c.a.c.a.a(th);
                if (cursor == null) {
                    return 0;
                }
            } finally {
                if (cursor != null) {
                    cursor.close();
                }
            }
        }
        if (cursor == null) {
            if (cursor == null) {
                return 0;
            }
            return 0;
        }
        int count = cursor.getCount();
        cursor.close();
        return count;
    }

    private void c() {
        com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new AnonymousClass1(), false, true);
    }

    private void d() {
        com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new AnonymousClass2(), false, true);
    }

    private static void e() {
    }

    private void e(SQLiteDatabase sQLiteDatabase) {
        Cursor cursor = null;
        try {
            cursor = sQLiteDatabase.query("message", null, "status =?", new String[]{"0"}, null, null, null, null);
            if (cursor != null) {
                ArrayList<k> arrayList = new ArrayList<>();
                while (cursor.moveToNext()) {
                    arrayList.add(new k(cursor.getInt(cursor.getColumnIndex("id")), cursor.getString(cursor.getColumnIndex("messageid")), cursor.getString(cursor.getColumnIndex("taskid")), cursor.getString(cursor.getColumnIndex("appid")), cursor.getBlob(cursor.getColumnIndexOrThrow("info")), cursor.getBlob(cursor.getColumnIndex("msgextra")), cursor.getString(cursor.getColumnIndex("key")), cursor.getInt(cursor.getColumnIndex("status")), cursor.getLong(cursor.getColumnIndex("createtime"))));
                }
                try {
                    this.d = arrayList;
                    arrayList.size();
                } catch (Throwable th) {
                    th = th;
                    try {
                        com.igexin.c.a.c.a.a(th);
                        if (cursor != null) {
                            cursor.close();
                            return;
                        }
                        return;
                    } finally {
                    }
                }
            }
            if (cursor != null) {
                cursor.close();
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.igexin.push.core.e.a
    public final void b(SQLiteDatabase sQLiteDatabase) {
    }

    @Override // com.igexin.push.core.e.a
    public final void c(SQLiteDatabase sQLiteDatabase) {
    }

    public final void d(SQLiteDatabase sQLiteDatabase) {
        this.e = true;
        Cursor cursor = null;
        try {
            cursor = sQLiteDatabase.query("message", null, "status =?", new String[]{"0"}, null, null, null, null);
            if (cursor != null) {
                ArrayList<k> arrayList = new ArrayList<>();
                while (cursor.moveToNext()) {
                    arrayList.add(new k(cursor.getInt(cursor.getColumnIndex("id")), cursor.getString(cursor.getColumnIndex("messageid")), cursor.getString(cursor.getColumnIndex("taskid")), cursor.getString(cursor.getColumnIndex("appid")), cursor.getBlob(cursor.getColumnIndexOrThrow("info")), cursor.getBlob(cursor.getColumnIndex("msgextra")), cursor.getString(cursor.getColumnIndex("key")), cursor.getInt(cursor.getColumnIndex("status")), cursor.getLong(cursor.getColumnIndex("createtime"))));
                }
                this.d = arrayList;
                arrayList.size();
            }
            if (cursor != null) {
                cursor.close();
            }
        } catch (Throwable th) {
            try {
                com.igexin.c.a.c.a.a(th);
                if (cursor != null) {
                    cursor.close();
                }
            } finally {
            }
        }
    }

    public static void a(int i, String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", Integer.valueOf(i));
        d.a.f6125a.i.a("message", contentValues, new String[]{"taskid"}, new String[]{str});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("condition");
            if (jSONObject2.has(NetworkUtil.NETWORK_TYPE_WIFI) || jSONObject2.has("screenOn") || jSONObject2.has("ssid") || jSONObject2.has("duration")) {
                return false;
            }
            return !jSONObject2.has("netConnected");
        } catch (Exception e) {
            com.igexin.c.a.c.a.a(e);
            return true;
        }
    }

    private void a(ContentValues contentValues) {
        try {
            if (this.f6145a == -1) {
                this.f6145a = b();
            }
            if (this.f6145a < 1000) {
                if (d.a.f6125a.i.a("message", contentValues) != -1) {
                    this.f6145a++;
                    return;
                }
                return;
            }
            int a2 = d.a.f6125a.i.a("message", "id IN (SELECT id from message where status IS NULL or status=1 or status=2 order by id asc limit 250)");
            this.f6145a -= a2;
            if (a2 < 250) {
                this.f6145a -= d.a.f6125a.i.a("message", "id IN (SELECT id from message where status=0 order by id asc limit " + (250 - a2) + ")");
            }
            if (d.a.f6125a.i.a("message", contentValues) != -1) {
                this.f6145a++;
            }
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
        }
    }

    @Override // com.igexin.push.core.e.a
    public final void a(SQLiteDatabase sQLiteDatabase) {
        ArrayList<k> arrayList;
        if (!this.e || (arrayList = this.d) == null || arrayList.size() <= 0) {
            return;
        }
        ArrayList<k> arrayList2 = this.d;
        try {
            Iterator<k> it = arrayList2.iterator();
            while (it.hasNext()) {
                k next = it.next();
                byte[] bArr = next.e;
                ContentValues contentValues = new ContentValues();
                contentValues.put("id", Long.valueOf(next.f6102a));
                contentValues.put("messageid", next.b);
                contentValues.put("taskid", next.c);
                contentValues.put("appid", next.d);
                if (bArr != null) {
                    contentValues.put("info", bArr);
                }
                byte[] bArr2 = next.f;
                if (bArr2 != null) {
                    contentValues.put("msgextra", bArr2);
                }
                contentValues.put("key", next.g);
                contentValues.put("status", Integer.valueOf(next.h));
                contentValues.put("createtime", Long.valueOf(next.i));
                sQLiteDatabase.insert("message", null, contentValues);
            }
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
        }
        arrayList2.clear();
    }

    private static void a(SQLiteDatabase sQLiteDatabase, ArrayList<k> arrayList) {
        try {
            Iterator<k> it = arrayList.iterator();
            while (it.hasNext()) {
                k next = it.next();
                byte[] bArr = next.e;
                ContentValues contentValues = new ContentValues();
                contentValues.put("id", Long.valueOf(next.f6102a));
                contentValues.put("messageid", next.b);
                contentValues.put("taskid", next.c);
                contentValues.put("appid", next.d);
                if (bArr != null) {
                    contentValues.put("info", bArr);
                }
                byte[] bArr2 = next.f;
                if (bArr2 != null) {
                    contentValues.put("msgextra", bArr2);
                }
                contentValues.put("key", next.g);
                contentValues.put("status", Integer.valueOf(next.h));
                contentValues.put("createtime", Long.valueOf(next.i));
                sQLiteDatabase.insert("message", null, contentValues);
            }
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
        }
        arrayList.clear();
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00f1, code lost:
    
        if (r14 == null) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00f3, code lost:
    
        r14.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00f6, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ee, code lost:
    
        if (r15 == null) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(java.lang.String r13, int r14, int r15) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.igexin.push.core.e.c.a(java.lang.String, int, int):void");
    }

    public static boolean a(String str) {
        boolean z = false;
        Cursor cursor = null;
        try {
            cursor = d.a.f6125a.i.a("message", new String[]{"taskid"}, new String[]{str}, null, null);
            if (cursor != null) {
                if (cursor.getCount() > 0) {
                    z = true;
                }
            }
            return z;
        } catch (Throwable th) {
            try {
                com.igexin.c.a.c.a.a(th);
                if (cursor != null) {
                    cursor.close();
                }
                return false;
            } finally {
                if (cursor != null) {
                    cursor.close();
                }
            }
        }
    }
}
