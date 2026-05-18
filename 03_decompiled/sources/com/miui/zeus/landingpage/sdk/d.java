package com.miui.zeus.landingpage.sdk;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.landingpage.sdk.activity.WebViewActivity;
import com.miui.zeus.mimo.sdk.m;
import com.miui.zeus.mimo.sdk.p8;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class d {
    public static boolean a(Intent intent, Context context) {
        try {
            context.startActivity(intent);
            return true;
        } catch (Exception e) {
            m.b(s.d(new byte[]{116, 2, 8, 93, 81, 15, 6, 53, 83, 87, 82, 51, 76, 10, 10, 74}, "8cf98a"), s.d(new byte[]{74, 78, 68, 16, 85, 90, 46, Ascii.NAK, 87, 94}, "977d07"), e);
            return false;
        }
    }

    public static boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(s.d(new byte[]{10, 70, 16, 68}, "b2d484")) || str.startsWith(s.d(new byte[]{92, Ascii.SYN, Ascii.SYN, 67, SignedBytes.MAX_POWER_OF_TWO}, "4bb33c"));
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003e A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean c(java.lang.String r5) {
        /*
            r0 = 15
            r1 = 16
            boolean r2 = android.text.TextUtils.isEmpty(r5)
            r3 = 0
            r4 = 0
            if (r2 != 0) goto L2b
            android.content.Intent r5 = android.content.Intent.parseUri(r5, r3)     // Catch: java.lang.Exception -> L11
            goto L2c
        L11:
            r5 = move-exception
            byte[] r1 = new byte[r1]
            r1 = {x0040: FILL_ARRAY_DATA , data: [47, 87, 11, 7, 91, 95, 6, 53, 83, 87, 82, 51, 23, 95, 9, 16} // fill-array
            java.lang.String r2 = "c6ec21"
            java.lang.String r1 = ijiami_1011.s.s.s.d(r1, r2)
            byte[] r0 = new byte[r0]
            r0 = {x004c: FILL_ARRAY_DATA , data: [11, 68, 85, 15, 113, 3, 4, 21, 126, 89, 89, 13, 68, 81, 10} // fill-array
            java.lang.String r2 = "d40a5f"
            java.lang.String r0 = ijiami_1011.s.s.s.d(r0, r2)
            com.miui.zeus.mimo.sdk.m.b(r1, r0, r5)
        L2b:
            r5 = r4
        L2c:
            if (r5 == 0) goto L3e
            r0 = 268435456(0x10000000, float:2.524355E-29)
            r5.addFlags(r0)
            r5.setComponent(r4)
            r5.setSelector(r4)
            boolean r5 = a(r5)
            return r5
        L3e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miui.zeus.landingpage.sdk.d.c(java.lang.String):boolean");
    }

    public static boolean d(String str) {
        Context context = p8.f6839a;
        if (!TextUtils.isEmpty(str) && a(str)) {
            try {
                Intent intent = new Intent(s.d(new byte[]{7, 87, 93, 19, 12, 15, 5, 75, 91, 94, 67, 3, 8, 77, Ascii.ETB, 0, 0, Ascii.DC2, 8, 10, 92, Ascii.RS, 97, 47, 35, 110}, "f99acf"));
                intent.setData(Uri.parse(str));
                intent.setPackage(s.d(new byte[]{2, 89, 85, Ascii.GS, 79, 81, 0, 10, 95, 89, Ascii.EM, 11, 0, 68, 83, 86, 67}, "a68378"));
                intent.addFlags(268435456);
                intent.addFlags(8388608);
                intent.addFlags(134217728);
                context.startActivity(intent);
                return true;
            } catch (Exception e) {
                m.b(s.d(new byte[]{124, 89, 13, 87, 88, 11, 6, 53, 83, 87, 82, 51, 68, 81, 15, SignedBytes.MAX_POWER_OF_TWO}, "08c31e"), s.d(new byte[]{Ascii.ETB, 16, 7, 71, 65, 116, 14, Ascii.DC2, 92, 92, 88, 7, 0, 38, Ascii.US, 120, 92, 125, 0, Ascii.ETB, 89, 85, 67}, "ddf550"), e);
            }
        }
        return false;
    }

    public static boolean a(String str) {
        return str.startsWith(s.d(new byte[]{95, 89, Ascii.ETB, 13, 87, 69}, "28ef21")) || str.startsWith(s.d(new byte[]{85, 10, 90, 83, Ascii.DC4, 91, 4, 17}, "8c72f0"));
    }

    public static boolean b(String str, boolean z, int i) {
        try {
            Context context = p8.f6839a;
            Intent intent = new Intent(context, (Class<?>) WebViewActivity.class);
            intent.setFlags(268435456);
            Bundle bundle = new Bundle();
            bundle.putString(s.d(new byte[]{13, 93, 75, 111, 66, 65, 13}, "f82073"), str);
            bundle.putBoolean(s.d(new byte[]{15, 93, Ascii.FS, 109, 65, 90, 14, Ascii.DC2, 109, 68, 88, Ascii.SYN, 59, 90, 4, SignedBytes.MAX_POWER_OF_TWO}, "d8e222"), z);
            bundle.putInt(s.d(new byte[]{82, 84, 73, 57, 89, Ascii.SYN, 8, 0, 92, 68, 86, Ascii.DC2, 80, 94, 94}, "910f6d"), i);
            intent.putExtras(bundle);
            context.startActivity(intent);
            return true;
        } catch (Exception e) {
            m.b(s.d(new byte[]{121, 2, 8, 93, 15, 11, 6, 53, 83, 87, 82, 51, 65, 10, 10, 74}, "5cf9fe"), s.d(new byte[]{71, 76, 87, Ascii.SYN, 68, 103, 4, 7, 100, 89, 82, 17, 117, 91, 66, 13, 70, 89, Ascii.NAK, Ascii.FS, Ascii.DC2, 85, 13}, "486d00"), e);
            return false;
        }
    }

    public static boolean a(Intent intent) {
        Context context = p8.f6839a;
        boolean z = false;
        if (context == null || intent == null) {
            m.b(s.d(new byte[]{Byte.MAX_VALUE, 84, 12, 87, 13, 87, 6, 53, 83, 87, 82, 51, 71, 92, 14, SignedBytes.MAX_POWER_OF_TWO}, "35b3d9"), s.d(new byte[]{87, 12, 95, 66, 4, 75, Ascii.NAK, 69, 93, 66, Ascii.ETB, 15, 90, Ascii.ETB, 84, 88, Ascii.NAK, 19, 2, 4, 92, 16, 89, 9, SignedBytes.MAX_POWER_OF_TWO, 67, 83, 83, 65, 93, Ascii.DC4, 9, 94}, "4c16a3"));
            return false;
        }
        if (TextUtils.isEmpty(intent.getPackage())) {
            Intent intent2 = new Intent(intent);
            c.a(intent2, context);
            z = a(intent2, context);
        }
        return !z ? a(intent, context) : z;
    }

    public static boolean a(String str, boolean z, int i) {
        if (p8.f6839a == null) {
            m.b(s.d(new byte[]{124, 80, 95, 87, 92, 95, 6, 53, 83, 87, 82, 51, 68, 88, 93, SignedBytes.MAX_POWER_OF_TWO}, "011351"), s.d(new byte[]{Ascii.ETB, 85, 15, 67, 95, 93, Ascii.NAK, 69, 91, 94, 94, Ascii.DC2, 55, 68, 7, 0, 84, 65, Ascii.DC2}, "d1dc12"));
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            m.b(s.d(new byte[]{47, 3, 10, 86, 81, 90, 6, 53, 83, 87, 82, 51, Ascii.ETB, 11, 8, 65}, "cbd284"), s.d(new byte[]{16, 66, 15, Ascii.NAK, 15, 75, 65, 0, 95, SignedBytes.MAX_POWER_OF_TWO, 67, Ascii.US}, "e0c5f8"));
            return false;
        }
        try {
            m.a(s.d(new byte[]{121, 83, 94, 7, 93, 89, 6, 53, 83, 87, 82, 51, 65, 91, 92, 16}, "520c47"), s.d(new byte[]{69, Ascii.ETB, 91, 13}, "0e705c") + str + s.d(new byte[]{74, 67, 66, 16, Ascii.DC2, 93, 14, Ascii.DC2, 102, 95, 71, 36, 7, 17, 95}, "fcb0a5") + z + s.d(new byte[]{Ascii.US, 87, Ascii.DC4, 13, 0, 87, Ascii.NAK, 4, 70, 89, 88, 8, 14}, "38fde9") + i);
            if (b(str)) {
                m.a(s.d(new byte[]{117, 4, 86, 86, 88, 13, 6, 53, 83, 87, 82, 51, 77, 12, 84, 65}, "9e821c"), s.d(new byte[]{Ascii.SYN, 70, 84, SignedBytes.MAX_POWER_OF_TWO, Ascii.DC2, 100, 4, 7, 100, 89, 82, 17, 36, 81, 65, 91, 16, 90, Ascii.NAK, Ascii.FS}, "e252f3"));
                return b(str, z, i);
            }
            if (a(str)) {
                m.a(s.d(new byte[]{40, 80, 89, 93, 89, 94, 6, 53, 83, 87, 82, 51, 16, 88, 91, 74}, "d17900"), s.d(new byte[]{Ascii.NAK, 70, 84, 71, 65, 123, Ascii.CAN, 40, 91, 125, 86, Ascii.DC4, 13, 87, 65}, "f25559"));
                return d(str);
            }
            m.a(s.d(new byte[]{42, 80, 95, 92, 95, 8, 6, 53, 83, 87, 82, 51, Ascii.DC2, 88, 93, 75}, "f1186f"), s.d(new byte[]{94, 73, 87, 11, 116, 0, 4, Ascii.NAK, 126, 89, 89, 13}, "192e0e"));
            return c(str);
        } catch (Exception e) {
            m.b(s.d(new byte[]{124, 85, 13, 5, 13, 8, 6, 53, 83, 87, 82, 51, 68, 93, 15, Ascii.DC2}, "04cadf"), s.d(new byte[]{14, 86, 93, 87, 70, 116, Ascii.EM, 6, 87, SignedBytes.MAX_POWER_OF_TWO, 67, 15, 13, 89, 9}, "b733f1"), e);
            return false;
        }
    }
}
