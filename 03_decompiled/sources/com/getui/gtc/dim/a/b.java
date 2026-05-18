package com.getui.gtc.dim.a;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.Base64;
import com.getui.gtc.base.GtcProvider;
import com.getui.gtc.base.crypt.CryptTools;
import com.getui.gtc.base.crypt.SecureCryptTools;
import com.getui.gtc.base.db.AbstractTable;
import com.getui.gtc.dim.b.h;
import com.getui.gtc.dim.e.c;
import com.kuaishou.weapon.p0.t;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class b extends AbstractTable {
    public final h a(String str) {
        h hVar;
        Cursor cursor = null;
        r2 = null;
        h hVar2 = null;
        try {
            Cursor query = getReadableDatabase().query(t.t, new String[]{"t", "b"}, "a=?", new String[]{String.valueOf(str)}, null, null, null);
            if (query != null) {
                try {
                    if (query.moveToNext()) {
                        String string = query.getString(query.getColumnIndex("b"));
                        hVar = new h(null, query.getLong(query.getColumnIndex("t")));
                        try {
                            if (!TextUtils.isEmpty(string)) {
                                if (string.equals("-1")) {
                                    File file = new File(GtcProvider.context().getCacheDir(), CryptTools.digestToHexString("MD5", (str + com.umeng.analytics.process.a.d).getBytes()));
                                    if (file.exists()) {
                                        string = new String(c.a(file));
                                    }
                                }
                                hVar.f4698a = c.a(SecureCryptTools.getInstance().decrypt(Base64.decode(string, 0)));
                            }
                            hVar2 = hVar;
                        } catch (Throwable th) {
                            th = th;
                            cursor = query;
                            try {
                                com.getui.gtc.dim.e.b.a(th);
                                return hVar;
                            } finally {
                                if (cursor != null) {
                                    cursor.close();
                                }
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    hVar = null;
                }
            }
            if (query == null) {
                return hVar2;
            }
            query.close();
            return hVar2;
        } catch (Throwable th3) {
            th = th3;
            hVar = null;
        }
    }

    @Override // com.getui.gtc.base.db.AbstractTable
    public String createSql() {
        return "CREATE TABLE IF NOT EXISTS d (a TEXT PRIMARY KEY, t TEXT, b TEXT)";
    }

    @Override // com.getui.gtc.base.db.AbstractTable
    public String getTableName() {
        return t.t;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006b A[Catch: all -> 0x005a, TRY_ENTER, TryCatch #1 {all -> 0x005a, blocks: (B:47:0x003e, B:49:0x0044, B:6:0x005f, B:13:0x006b, B:16:0x008e, B:18:0x0094, B:20:0x0099, B:23:0x009c, B:26:0x00da), top: B:46:0x003e }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.getui.gtc.dim.a.b.a():void");
    }

    public final boolean a(String str, Object obj) {
        String str2;
        try {
            try {
                str2 = Base64.encodeToString(SecureCryptTools.getInstance().encrypt(c.b(obj)), 0);
                if (str2.length() > 5120) {
                    c.a(str2.getBytes(), new File(GtcProvider.context().getCacheDir(), CryptTools.digestToHexString("MD5", (str + com.umeng.analytics.process.a.d).getBytes())));
                    str2 = "-1";
                }
            } catch (Throwable unused) {
                str2 = "";
                com.getui.gtc.dim.e.b.b("dim storage save failed: ".concat(String.valueOf(obj)));
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("a", str);
            contentValues.put("t", Long.valueOf(System.currentTimeMillis()));
            contentValues.put("b", str2);
            com.getui.gtc.dim.e.b.a(str + " update dim storage cache = " + str2);
            return replace(null, contentValues) != -1;
        } catch (Throwable th) {
            com.getui.gtc.dim.e.b.a(th);
            return false;
        }
    }
}
