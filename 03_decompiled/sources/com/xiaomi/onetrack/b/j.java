package com.xiaomi.onetrack.b;

import android.database.sqlite.SQLiteDatabase;
import com.google.common.base.Ascii;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class j implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f11927a;
    public final /* synthetic */ h b;

    public j(h hVar, String str) {
        this.b = hVar;
        this.f11927a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        g gVar;
        try {
            gVar = this.b.b;
            SQLiteDatabase writableDatabase = gVar.getWritableDatabase();
            String d = s.d(new byte[]{7, 68, Ascii.SYN, 59, 15, 86, 92, 90}, "f4fdf2");
            writableDatabase.delete(s.d(new byte[]{92, 78, 4, 95, 17, 75, 62, 6, 94, 95, 66, 2}, "98a1e8"), d, new String[]{this.f11927a});
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
