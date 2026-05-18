package com.kwad.sdk.core.report;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class d implements l<e> {
    private static final String[] aUs = {"count(*)"};
    private static boolean aUt = false;
    protected c aUu;

    public d(c cVar) {
        a(cVar);
    }

    private void a(c cVar) {
        this.aUu = cVar;
    }

    private synchronized void c(e eVar) {
        if (aUt) {
            getTag();
            new StringBuilder("deleteAction action = ").append(eVar);
        }
        try {
            this.aUu.getReadableDatabase().delete(MP(), "actionId=?", new String[]{eVar.actionId});
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTrace(e);
        }
    }

    @Override // com.kwad.sdk.core.report.l
    public final synchronized void H(List<e> list) {
        if (aUt) {
            getTag();
            new StringBuilder("delete size= ").append(list.size());
        }
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                sQLiteDatabase = this.aUu.getReadableDatabase();
                sQLiteDatabase.beginTransaction();
                Iterator<e> it = list.iterator();
                while (it.hasNext()) {
                    c(it.next());
                }
                sQLiteDatabase.setTransactionSuccessful();
                try {
                    sQLiteDatabase.endTransaction();
                } catch (Exception e) {
                    com.kwad.sdk.core.d.c.printStackTrace(e);
                }
            } catch (Exception e2) {
                com.kwad.sdk.core.d.c.printStackTrace(e2);
                if (sQLiteDatabase != null) {
                    try {
                        sQLiteDatabase.endTransaction();
                    } catch (Exception e3) {
                        com.kwad.sdk.core.d.c.printStackTrace(e3);
                    }
                }
            }
        } finally {
        }
    }

    public abstract String MP();

    public abstract String[] MQ();

    public final synchronized List<e> MR() {
        Cursor cursor = null;
        try {
            try {
                String[] MQ = MQ();
                cursor = this.aUu.getReadableDatabase().query(MP(), MQ.length == 0 ? null : MQ, null, null, null, null, null);
                if (cursor != null) {
                    ArrayList<e> arrayList = new ArrayList();
                    while (cursor.moveToNext()) {
                        try {
                            arrayList.add(f(cursor));
                        } catch (Exception e) {
                            com.kwad.sdk.core.d.c.printStackTrace(e);
                        }
                    }
                    if (aUt) {
                        getTag();
                        new StringBuilder("read size= ").append(arrayList.size());
                        for (e eVar : arrayList) {
                            getTag();
                            new StringBuilder("read action=").append(eVar);
                        }
                    }
                    return arrayList;
                }
            } catch (Exception e2) {
                com.kwad.sdk.core.d.c.printStackTrace(e2);
            }
            return new ArrayList();
        } finally {
            com.kwad.sdk.crash.utils.b.closeQuietly(cursor);
        }
    }

    @Override // com.kwad.sdk.core.report.l
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final synchronized void o(e eVar) {
        if (aUt) {
            getTag();
            new StringBuilder("write = ").append(eVar);
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("actionId", eVar.actionId);
            contentValues.put("aLog", eVar.toJson().toString());
            try {
                this.aUu.getReadableDatabase().insert(MP(), null, contentValues);
            } catch (Exception e) {
                com.kwad.sdk.core.d.c.printStackTrace(e);
            }
        } catch (Exception e2) {
            com.kwad.sdk.core.d.c.printStackTrace(e2);
        }
    }

    @Override // com.kwad.sdk.core.report.l
    public final synchronized List<e> eu(int i) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                cursor = this.aUu.getReadableDatabase().query(MP(), MQ(), null, null, null, null, null, "0,200");
                while (cursor.moveToNext()) {
                    try {
                        arrayList.add(f(cursor));
                    } catch (Exception e) {
                        com.kwad.sdk.core.d.c.printStackTrace(e);
                    }
                }
            } catch (Exception e2) {
                com.kwad.sdk.core.d.c.printStackTrace(e2);
            }
        } finally {
            com.kwad.sdk.crash.utils.b.closeQuietly(cursor);
        }
        return arrayList;
    }

    public abstract e f(@NonNull Cursor cursor);

    public abstract String getTag();

    @Override // com.kwad.sdk.core.report.l
    public final synchronized long size() {
        long j;
        Cursor cursor = null;
        try {
            try {
                cursor = this.aUu.getReadableDatabase().query(MP(), aUs, null, null, null, null, null);
                cursor.moveToFirst();
                j = cursor.getLong(0);
            } catch (Exception e) {
                com.kwad.sdk.core.d.c.printStackTraceOnly(e);
                j = 0;
            }
        } finally {
            com.kwad.sdk.crash.utils.b.closeQuietly(cursor);
        }
        return j;
    }
}
