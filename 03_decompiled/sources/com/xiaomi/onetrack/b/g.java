package com.xiaomi.onetrack.b;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import ijiami_1011.s.s.s;
import kotlin.io.encoding.Base64;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class g extends SQLiteOpenHelper {
    private static final int j = 1;
    private static final String i = s.d(new byte[]{112, 12, 89, 95, 80, 81, 37, 4, 70, 81, 85, 7, SignedBytes.MAX_POWER_OF_TWO, 6, Byte.MAX_VALUE, 92, 85, 70, 4, Ascii.ETB}, "3c7996");

    /* renamed from: a, reason: collision with root package name */
    public static final String f11923a = s.d(new byte[]{11, 93, 83, Base64.padSymbol, Ascii.SYN, 66, 0, 6, 89, 111, 84, 10, 11, 70, 82}, "d36bb0");
    public static final String b = s.d(new byte[]{87, Ascii.DC4, 6, 11, 76, Ascii.SYN, 62, 6, 94, 95, 66, 2}, "2bce8e");
    public static final String c = s.d(new byte[]{103, 91, 82}, "826c4e");
    public static final String d = s.d(new byte[]{3, 66, 19, 102, 89, 6}, "b2c90b");
    public static final String e = s.d(new byte[]{1, 90, 12, 66, 1, 107, 5, 4, 70, 81}, "b6c7e4");
    public static final String f = s.d(new byte[]{81, 83, 77, 3, 57, 81, 0, Ascii.SYN, 90}, "529bf9");
    public static final String g = s.d(new byte[]{Ascii.DC2, 90, 89, 92, 68, 67, 0, 8, 66}, "f34977");
    public static final String h = s.d(new byte[]{119, 101, 112, 117, 101, 114, 65, 49, 115, 114, 123, 35, Ascii.DC4, 82, 67, 81, 95, 67, Ascii.DC2, 58, 81, 92, 88, 19, 80, Ascii.ETB, Ascii.GS, 107, 88, 83, 65, 69, 123, 126, 99, 35, 115, 114, 103, Ascii.DC4, 97, 101, 40, 40, 115, 98, 110, 70, Byte.MAX_VALUE, 114, 108, Ascii.DC4, 112, 98, 53, 42, 123, 126, 116, 52, 113, 122, 112, 122, 101, Ascii.ESC, 0, Ascii.NAK, 66, 111, 94, 2, Ascii.DC4, 99, 112, 108, 101, Ascii.ESC, 2, 9, 93, 69, 83, 57, 80, 86, 65, 85, 17, 99, 36, Base64.padSymbol, 102, Ascii.FS, 67, 15, 89, 82, 70, SignedBytes.MAX_POWER_OF_TWO, 80, 90, 17, 69, 123, 126, 99, 35, 115, 114, 103, Ascii.CAN, 85, 86, Ascii.NAK, 4, 109, 88, 86, Ascii.NAK, 92, Ascii.ETB, 97, 113, 105, 99, 72}, "475417");

    public g(Context context) {
        super(context, s.d(new byte[]{95, 13, 0, 110, 67, Ascii.DC4, 0, 6, 89, 111, 84, 10, 95, Ascii.SYN, 1}, "0ce17f"), (SQLiteDatabase.CursorFactory) null, 1);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(h);
        s.d(new byte[]{87, 86, 123, 67, 80, 83, Ascii.NAK, 0, 8, 16}, "888152");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
    }
}
