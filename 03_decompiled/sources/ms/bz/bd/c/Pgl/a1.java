package ms.bz.bd.c.Pgl;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.google.common.base.Ascii;
import kotlin.io.encoding.Base64;
import ms.bz.bd.c.Pgl.pblk;
import okio.Utf8;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public final class a1 {
    private final Context st;

    public a1(Context context) {
        this.st = context;
    }

    private static String st(Cursor cursor) {
        if (cursor == null || cursor.isClosed()) {
            return null;
        }
        cursor.moveToFirst();
        int columnIndex = cursor.getColumnIndex((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "37550b", new byte[]{52, 52, 74, 84, 10}));
        String string = columnIndex > 0 ? cursor.getString(columnIndex) : null;
        int columnIndex2 = cursor.getColumnIndex((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "81a346", new byte[]{42, 60, Ascii.SYN, 66}));
        if (columnIndex2 > 0) {
            cursor.getInt(columnIndex2);
        }
        int columnIndex3 = cursor.getColumnIndex((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "fa1ba0", new byte[]{114, 123, 82, Ascii.US, 76, 34, 97}));
        if (columnIndex3 > 0) {
            cursor.getLong(columnIndex3);
        }
        return string;
    }

    public final void st(pblk.pblb pblbVar) {
        Cursor cursor;
        try {
            this.st.getPackageManager().getPackageInfo((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "13a39e", new byte[]{35, 62, Ascii.US, 9, 11, 119, 59, 8, 37, 45, 38, Base64.padSymbol, 11, 74, 3, 60, Base64.padSymbol, 2, 53, 109, 41, 53, 1, 67, 13}), 0);
        } catch (Exception unused) {
        }
        Uri parse = Uri.parse((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "fe0acc", new byte[]{116, 104, 77, 1, 89, 122, 113, Ascii.RS, 46, 126, 116, 104, 78, 91, 81, 113, 108, 94, 116, Byte.MAX_VALUE, 113, 107, 90, Ascii.CAN, 89, 58, 106, 84, 100, Utf8.REPLACEMENT_BYTE, 126, 99, 80, 17, 87, 59}));
        try {
            cursor = this.st.getContentResolver().query(parse, null, null, new String[]{(String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "fce8a6", new byte[]{120, 96, Ascii.US, 72})}, null);
        } catch (Throwable unused2) {
            cursor = null;
        }
        try {
            String st = st(cursor);
            if (pblbVar != null) {
                pblbVar.st(st);
            }
            if (cursor == null) {
                return;
            }
        } catch (Throwable unused3) {
            if (cursor == null) {
                return;
            }
            cursor.close();
        }
        cursor.close();
    }
}
