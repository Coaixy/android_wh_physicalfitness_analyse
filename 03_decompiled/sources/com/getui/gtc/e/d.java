package com.getui.gtc.e;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.Base64;
import com.getui.gtc.base.crypt.SecureCryptTools;
import com.getui.gtc.base.db.AbstractTable;
import com.kuaishou.weapon.p0.t;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class d extends AbstractTable {

    /* renamed from: a, reason: collision with root package name */
    public String f4736a;
    public String b;
    public long c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;
    public String m;
    public long n;
    public long o;
    public long p;
    public long q;
    public final Set<String> r = new HashSet();

    private String a(int i) {
        Cursor cursor = null;
        try {
            cursor = getReadableDatabase().query(t.k, new String[]{"a", "b"}, "a=?", new String[]{String.valueOf(i)}, null, null, null);
        } catch (Throwable th) {
            try {
                com.getui.gtc.i.c.a.b(th);
                if (cursor == null) {
                    return "";
                }
            } finally {
                if (cursor != null) {
                    cursor.close();
                }
            }
        }
        if (cursor == null || !cursor.moveToNext()) {
            if (cursor == null) {
                return "";
            }
            return "";
        }
        String string = cursor.getString(1);
        cursor.close();
        return string;
    }

    public final JSONObject b() {
        try {
            String a2 = a(17);
            if (!TextUtils.isEmpty(a2)) {
                return new JSONObject(new String(SecureCryptTools.getInstance().decrypt(Base64.decode(a2, 0))));
            }
        } catch (Throwable th) {
            com.getui.gtc.i.c.a.c(th);
        }
        return new JSONObject();
    }

    public final void c(String str) {
        if (a(10, str)) {
            this.j = str;
        }
    }

    @Override // com.getui.gtc.base.db.AbstractTable
    public String createSql() {
        return "CREATE TABLE IF NOT EXISTS r (a TEXT PRIMARY KEY, b TEXT)";
    }

    public final void d(String str) {
        try {
            if (a(11, Base64.encodeToString(SecureCryptTools.getInstance().encrypt(str.getBytes()), 0))) {
                this.k = str;
            }
        } catch (Throwable th) {
            com.getui.gtc.i.c.a.c(th);
        }
    }

    public final void e(String str) {
        try {
            if (a(12, Base64.encodeToString(SecureCryptTools.getInstance().encrypt(str.getBytes()), 0))) {
                this.l = str;
            }
        } catch (Throwable th) {
            com.getui.gtc.i.c.a.c(th);
        }
    }

    public final void f(String str) {
        if (a(7, str)) {
            this.f4736a = str;
        }
    }

    public final void g(String str) {
        if (a(20, str)) {
            this.b = str;
        }
    }

    @Override // com.getui.gtc.base.db.AbstractTable
    public String getTableName() {
        return t.k;
    }

    public final void h(String str) {
        if (TextUtils.isEmpty(str) || !this.r.contains(str)) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.r);
        arrayList.remove(str);
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            sb.append((String) arrayList.get(i));
            if (i < size - 1) {
                sb.append(",");
            }
        }
        if (a(8, sb.toString())) {
            this.r.remove(str);
        }
    }

    @Override // com.getui.gtc.base.db.AbstractTable
    public void initCache() {
        Cursor cursor = null;
        try {
            try {
                cursor = getReadableDatabase().query(t.k, new String[]{"a", "b"}, null, null, null, null, null);
                if (cursor != null) {
                    while (cursor.moveToNext()) {
                        switch (cursor.getInt(0)) {
                            case 4:
                                this.d = cursor.getString(1);
                                break;
                            case 6:
                                this.c = cursor.getLong(1);
                                break;
                            case 7:
                                this.f4736a = cursor.getString(1);
                                break;
                            case 8:
                                String string = cursor.getString(1);
                                if (!TextUtils.isEmpty(string)) {
                                    this.r.addAll(Arrays.asList(string.split(",")));
                                    break;
                                } else {
                                    break;
                                }
                            case 9:
                                this.i = cursor.getString(1);
                                break;
                            case 10:
                                this.j = cursor.getString(1);
                                break;
                            case 11:
                                try {
                                    String string2 = cursor.getString(1);
                                    if (!TextUtils.isEmpty(string2)) {
                                        this.k = new String(SecureCryptTools.getInstance().decrypt(Base64.decode(string2, 0)));
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    com.getui.gtc.i.c.a.c(th);
                                }
                            case 12:
                                try {
                                    String string3 = cursor.getString(1);
                                    if (!TextUtils.isEmpty(string3)) {
                                        this.l = new String(SecureCryptTools.getInstance().decrypt(Base64.decode(string3, 0)));
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    com.getui.gtc.i.c.a.c(th);
                                }
                            case 13:
                                try {
                                    String string4 = cursor.getString(1);
                                    if (!TextUtils.isEmpty(string4)) {
                                        this.m = new String(SecureCryptTools.getInstance().decrypt(Base64.decode(string4, 0)));
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    com.getui.gtc.i.c.a.c(th);
                                }
                            case 14:
                                this.n = cursor.getLong(1);
                                break;
                            case 15:
                                this.o = cursor.getLong(1);
                                break;
                            case 16:
                                this.p = cursor.getLong(1);
                                break;
                            case 19:
                                this.q = cursor.getLong(1);
                                this.p = cursor.getLong(1);
                                break;
                            case 20:
                                this.b = cursor.getString(1);
                                break;
                            case 21:
                                this.e = cursor.getString(1);
                                break;
                            case 22:
                                this.f = cursor.getString(1);
                                break;
                            case 23:
                                this.g = cursor.getString(1);
                                break;
                            case 24:
                                this.h = cursor.getString(1);
                                break;
                        }
                    }
                }
                if (cursor != null) {
                    cursor.close();
                }
            } catch (Throwable th4) {
                if (cursor != null) {
                    cursor.close();
                }
                throw th4;
            }
        } catch (Exception e) {
            com.getui.gtc.i.c.a.b(e);
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    public final JSONObject a() {
        try {
            String a2 = a(18);
            if (TextUtils.isEmpty(a2)) {
                return null;
            }
            return new JSONObject(new String(SecureCryptTools.getInstance().decrypt(Base64.decode(a2, 0))));
        } catch (Throwable th) {
            com.getui.gtc.i.c.a.c(th);
            return null;
        }
    }

    public final void b(String str) {
        if (a(24, str)) {
            this.h = str;
        }
    }

    public final void a(String str) {
        if (a(23, str)) {
            this.g = str;
        }
    }

    public final void b(JSONObject jSONObject) {
        try {
            a(17, Base64.encodeToString(SecureCryptTools.getInstance().encrypt(jSONObject.toString().getBytes()), 0));
        } catch (Throwable th) {
            com.getui.gtc.i.c.a.c(th);
        }
    }

    public final void a(Collection<String> collection) {
        if (collection.size() <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.r);
        arrayList.addAll(collection);
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            sb.append((String) arrayList.get(i));
            if (i < size - 1) {
                sb.append(",");
            }
        }
        if (a(8, sb.toString())) {
            this.r.addAll(collection);
        }
    }

    public final void a(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                if (jSONObject.length() != 0) {
                    a(18, Base64.encodeToString(SecureCryptTools.getInstance().encrypt(jSONObject.toString().getBytes()), 0));
                    return;
                }
            } catch (Throwable th) {
                com.getui.gtc.i.c.a.c(th);
                return;
            }
        }
        a(18, "");
    }

    public final boolean a(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("a", Integer.valueOf(i));
        contentValues.put("b", Long.valueOf(j));
        return replace(null, contentValues) != -1;
    }

    public final boolean a(int i, String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("a", Integer.valueOf(i));
        contentValues.put("b", str);
        return replace(null, contentValues) != -1;
    }
}
