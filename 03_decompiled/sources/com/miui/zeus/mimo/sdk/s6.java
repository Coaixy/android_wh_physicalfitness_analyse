package com.miui.zeus.mimo.sdk;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.google.common.base.Ascii;
import java.util.concurrent.Callable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class s6 implements Callable<Boolean> {
    @Override // java.util.concurrent.Callable
    public Boolean call() {
        Boolean bool;
        boolean z = true;
        Context context = p8.f6839a;
        if (context == null) {
            return Boolean.FALSE;
        }
        Cursor cursor = null;
        try {
            try {
                cursor = context.getContentResolver().query(Uri.parse(ijiami_1011.s.s.s.d(new byte[]{84, 11, 87, Ascii.ETB, 0, 95, Ascii.NAK, 95, Ascii.GS, Ascii.US, 84, 9, 90, 74, 65, 10, 4, 94, 12, 12, Ascii.FS, 93, 86, Ascii.DC4, 92, 1, 77, 77, Ascii.NAK, 67, 14, 19, 91, 84, 82, Ascii.DC4, Ascii.EM, 32, 80, 17, 0, 82, Ascii.NAK, 40, 83, 89, 91, 54, 69, 11, 79, 10, 1, 84, 19}, "7d9ce1")), null, null, null, null);
                if (cursor != null) {
                    cursor.moveToFirst();
                    r6.c = cursor.getInt(cursor.getColumnIndexOrThrow(ijiami_1011.s.s.s.d(new byte[]{Ascii.DC2, 66, Ascii.DC2, 73, 88, 70, Ascii.NAK, 52, 71, 89, 84, 13, 38, 86, 15, 92, 126, 90, Ascii.DC2, 17, 83, 92, 91}, "a7b974")));
                }
                m.a(r6.f6855a, ijiami_1011.s.s.s.d(new byte[]{91, 65, 50, 76, Ascii.SYN, 66, 14, Ascii.ETB, 70, 97, 66, 15, 81, 89, 38, 88, 11, 87, 40, 11, 65, 68, 86, 10, 94, Ascii.RS, 65, 84, 53, 71, 17, Ascii.NAK, 93, 66, 67, 52, 87, 65, Ascii.DC4, 85, Ascii.DC2, Ascii.DC2, 92, 69}, "22a9f2") + r6.c);
                if (r6.c != 0) {
                    z = false;
                }
                bool = Boolean.valueOf(z);
                if (cursor == null) {
                    return bool;
                }
            } catch (Exception e) {
                m.b(r6.f6855a, ijiami_1011.s.s.s.d(new byte[]{13, 75, 102, Ascii.DC4, 73, Ascii.SYN, 14, Ascii.ETB, 70, 97, 66, 15, 7, 83, 114, 0, 84, 3, 40, 11, 65, 68, 86, 10, 8}, "d85a9f"), e);
                r6.c = -1;
                bool = Boolean.FALSE;
                if (cursor == null) {
                    return bool;
                }
            }
            cursor.close();
            return bool;
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }
}
