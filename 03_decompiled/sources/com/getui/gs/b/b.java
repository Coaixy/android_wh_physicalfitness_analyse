package com.getui.gs.b;

import android.content.ContentValues;
import android.database.Cursor;
import com.getui.gs.h.b;
import com.getui.gtc.base.crypt.SecureCryptTools;
import com.getui.gtc.base.db.AbstractTable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class b extends AbstractTable {
    private final Map<Integer, Long> b = new HashMap(32);

    /* renamed from: a, reason: collision with root package name */
    public final Map<Integer, String> f4570a = new HashMap(8);

    public b() {
        for (int i = 2; i <= 30; i++) {
            this.b.put(Integer.valueOf(i), 0L);
        }
        this.b.put(3, -1L);
        this.b.put(31, -1L);
        this.f4570a.put(1, "");
        for (int i2 = 50; i2 <= 55; i2++) {
            this.f4570a.put(Integer.valueOf(i2), "");
        }
    }

    public final long a() {
        return this.b.get(2).longValue();
    }

    public final long b() {
        return this.b.get(3).longValue();
    }

    public final long c() {
        return this.b.get(31).longValue();
    }

    @Override // com.getui.gtc.base.db.AbstractTable
    public String createSql() {
        return "CREATE TABLE IF NOT EXISTS c (a INTEGER PRIMARY KEY, b BLOB)";
    }

    public final long d() {
        return this.b.get(4).longValue();
    }

    @Override // com.getui.gtc.base.db.AbstractTable
    public String getTableName() {
        return "c";
    }

    @Override // com.getui.gtc.base.db.AbstractTable
    public void initCache() {
        try {
            Cursor query = query(new String[]{"a", "b"}, null, null);
            if (query != null) {
                while (query.moveToNext()) {
                    try {
                        try {
                            int i = query.getInt(0);
                            byte[] decrypt = SecureCryptTools.getInstance().decrypt(query.getBlob(1));
                            if (this.b.containsKey(Integer.valueOf(i))) {
                                this.b.put(Integer.valueOf(i), Long.valueOf(Long.parseLong(new String(decrypt))));
                            } else if (this.f4570a.containsKey(Integer.valueOf(i))) {
                                this.f4570a.put(Integer.valueOf(i), new String(decrypt));
                            } else {
                                b.a.f4600a.f4599a.w("key not parser : ".concat(String.valueOf(i)));
                            }
                        } catch (Throwable th) {
                            b.a.f4600a.f4599a.w(th);
                        }
                    } finally {
                    }
                }
            }
            if (query != null) {
                query.close();
            }
        } catch (Exception e) {
            b.a.f4600a.f4599a.w(e);
        }
        if (b() == -1) {
            a(3, System.currentTimeMillis());
            com.getui.gs.a.d.f4569a = 1;
        }
        if (c() == -1) {
            a(31, System.currentTimeMillis());
        }
    }

    public final long a(int i) {
        Long l = this.b.get(Integer.valueOf(i));
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final String a(int i, String str) {
        String str2 = this.f4570a.get(Integer.valueOf(i));
        return str2 != null ? str2 : str;
    }

    public final void a(int i, long j) {
        if (a(i, String.valueOf(j).getBytes())) {
            this.b.put(Integer.valueOf(i), Long.valueOf(j));
        }
    }

    public final boolean a(int i, byte[] bArr) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("a", Integer.valueOf(i));
            contentValues.put("b", SecureCryptTools.getInstance().encrypt(bArr));
            return replace(null, contentValues) != -1;
        } catch (Throwable th) {
            b.a.f4600a.f4599a.w(th);
            return false;
        }
    }
}
