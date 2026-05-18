package com.xiaomi.onetrack.c;

import android.os.HandlerThread;
import android.text.TextUtils;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.util.x;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class s {
    private p g;
    private static final String d = ijiami_1011.s.s.s.d(new byte[]{48, Ascii.NAK, 95, 11, 4, 87, 4, Ascii.ETB, 119, 94, 80, 15, 11, 0}, "ee3de3");
    private static final String e = ijiami_1011.s.s.s.d(new byte[]{82, 89, 82, 85}, "1660f4");

    /* renamed from: a, reason: collision with root package name */
    public static final String f11950a = ijiami_1011.s.s.s.d(new byte[]{80, 10, 12, 0, 91, 95}, "3ebf28");
    public static final String b = ijiami_1011.s.s.s.d(new byte[]{2, 19, 65, 122, 93}, "cc1396");
    public static final String c = ijiami_1011.s.s.s.d(new byte[]{65, 4, 75, 17, 95, 91, 15}, "7a9b64");
    private static final String f = ijiami_1011.s.s.s.d(new byte[]{108, 102, 116, Ascii.RS, 12}, "922347");

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final s f11951a = new s();

        private a() {
        }
    }

    private s() {
        b();
    }

    public static s a() {
        return a.f11951a;
    }

    private void b() {
        HandlerThread handlerThread = new HandlerThread(ijiami_1011.s.s.s.d(new byte[]{90, 92, 4, 66, 75, 82, 2, 14, 109, 69, 71, 10, 90, 83, 5, 83, 75, 108, Ascii.SYN, 10, SignedBytes.MAX_POWER_OF_TWO, 91, 82, Ascii.DC4}, "52a693"));
        handlerThread.start();
        this.g = new p(handlerThread.getLooper());
    }

    private boolean b(String str) {
        JSONObject jSONObject;
        int optInt;
        try {
            jSONObject = new JSONObject(str);
            optInt = jSONObject.optInt(e);
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.p.b(d, ijiami_1011.s.s.s.d(new byte[]{Ascii.DC4, 88, 69, 75, 0, 49, 17, 9, 93, 81, 83, 15, 10, 94, 101, 93, Ascii.SYN, 17, 13, 17, Ascii.DC2, 85, 79, 5, 1, 73, 67, 81, 10, 10, 65}, "d978ed"), e2);
        }
        if (optInt == 0) {
            com.xiaomi.onetrack.util.p.a(d, ijiami_1011.s.s.s.d(new byte[]{-121, -79, -94, -43, -24, -84, -124, -22, -93, -39, -73, -25, -121, -84, -126, -42, ByteSourceJsonBootstrapper.UTF8_BOM_1, -99, -124, -19, -126, -42, -85, -21, -124, -77, -109, -41, -55, -100}, "a920b3"));
            com.xiaomi.onetrack.b.a.a().a(jSONObject);
            return true;
        }
        if (optInt == -3) {
            com.xiaomi.onetrack.util.p.b(d, ijiami_1011.s.s.s.d(new byte[]{68, 88, 6, 94, 84, 76, Ascii.DC4, Ascii.ETB, 87, 16, 82, Ascii.RS, 71, 88, 19, 85, 81, Ascii.DC4, 65, Ascii.DC2, 91, 92, 91, 70, 66, 65, 5, 81, 65, 93}, "71a058"));
            com.xiaomi.onetrack.d.f.a().c();
        } else {
            com.xiaomi.onetrack.util.p.b(d, ijiami_1011.s.s.s.d(new byte[]{125, SignedBytes.MAX_POWER_OF_TWO, Ascii.SYN, 92, 74, 95, 65, Ascii.SYN, 70, 81, 67, 19, 75, Ascii.DC2, 7, 92, 92, 0, 92}, "82d38e") + optInt);
        }
        return false;
    }

    public synchronized void a(int i, boolean z) {
        try {
            p pVar = this.g;
            if (pVar != null) {
                pVar.a(i, z);
            } else {
                com.xiaomi.onetrack.util.p.b(d, ijiami_1011.s.s.s.d(new byte[]{26, Ascii.ESC, 73, Ascii.DC4, 91, 9, 17, 10, 65, 67, 94, 4, 92, 84, 79, Ascii.DC4, 71, Ascii.DC4, 13, 10, 83, 84, Ascii.ETB, Ascii.DC2, 89, 92, 6, 70, Ascii.DC2, Ascii.ETB, 9, 10, 71, 92, 83, 70, 94, 94, Ascii.ETB, Ascii.DC4, 80, 1, 65, 11, 71, 92, 91}, "01c42d"));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void a(boolean z) {
        p pVar = this.g;
        if (pVar != null) {
            pVar.a(z);
        } else {
            com.xiaomi.onetrack.util.p.b(d, ijiami_1011.s.s.s.d(new byte[]{Ascii.US, Ascii.EM, 73, 19, 11, 88, 17, 10, 65, 67, 94, 4, 89, 86, 79, 19, Ascii.ETB, 69, 13, 10, 83, 84, Ascii.ETB, Ascii.DC2, 92, 94, 6, 65, 66, 70, 9, 10, 71, 92, 83, 70, 91, 92, Ascii.ETB, 19, 0, 80, 65, 11, 71, 92, 91}, "53c3b5"));
        }
    }

    public boolean a(int i) {
        com.xiaomi.onetrack.util.p.a(d, ijiami_1011.s.s.s.d(new byte[]{-121, -66, -48, -48, -121, -66, -119, -54, -119, -43, -72, -16, -124, -90, -45, -45, -70, -106, -124, -33, -95, -43, -114, -48, -122, -117, -23, -47, -117, -104, -121, -16, -126, -42, -70, -56}, "b3c578"));
        while (true) {
            h a2 = c.a().a(i);
            if (a2 == null) {
                com.xiaomi.onetrack.util.p.a(d, ijiami_1011.s.s.s.d(new byte[]{-41, -119, -59, -47, -126, -117, -121, -8, -109, -44, -116, -48, -42, -88, -32, -47, -102, -120, -124, -40, -89, -44, -113, -36, -42, -101, -34, -42, -120, -76, -124, -24, -127, -43, -121, -32, -39, -115, -16, -36, -81, -90, 77, 69, 66, 66, 94, 9, 67, 91, 16, SignedBytes.MAX_POWER_OF_TWO, 9}, "12d948") + i);
                return true;
            }
            ArrayList<Long> arrayList = a2.c;
            boolean a3 = a(a2.f11939a);
            String str = ijiami_1011.s.s.s.d(new byte[]{Ascii.ETB, 69, 14, 91, 85, 6, 65, Ascii.SYN, 71, 83, 84, 3, 17, 70, 88}, "b5b44b") + a3;
            String str2 = d;
            com.xiaomi.onetrack.util.p.a(str2, str);
            if (!a3) {
                return false;
            }
            if (c.a().a(arrayList) == 0) {
                com.xiaomi.onetrack.util.p.b(str2, ijiami_1011.s.s.s.d(new byte[]{93, 81, 89, 85, Ascii.DC2, 86, 65, 33, 112, 16, 81, 7, 80, 88, 80, 84, 71}, "9450f3"), new Throwable());
                break;
            }
            if (a2.d) {
                com.xiaomi.onetrack.util.p.a(str2, ijiami_1011.s.s.s.d(new byte[]{122, 10, Ascii.CAN, 84, 14, Ascii.ETB, 4, 69, SignedBytes.MAX_POWER_OF_TWO, 85, 84, 9, 70, 1, 75, Ascii.EM, 7, 10, 19, 69, 66, 66, 94, 9, 9}, "4e89ae") + i);
                break;
            }
        }
        return true;
    }

    private boolean a(JSONArray jSONArray) {
        try {
            String b2 = x.a().b();
            String jSONArray2 = jSONArray.toString();
            String str = d;
            com.xiaomi.onetrack.util.p.a(str, ijiami_1011.s.s.s.d(new byte[]{68, 70, 86, 73, 10, 87, 0, 1, 8}, "d670f8") + jSONArray2);
            byte[] a2 = a(a(jSONArray2));
            com.xiaomi.onetrack.util.p.a(str, ijiami_1011.s.s.s.d(new byte[]{86, 7, 95, 95, Ascii.ETB, 82, 65, Ascii.US, 91, SignedBytes.MAX_POWER_OF_TWO, Ascii.ETB, 7, 90, 6, Ascii.EM, 85, 11, 84, 19, Ascii.FS, 66, 68, Ascii.ESC, 70, 88, 7, 87, 13}, "4b90e7") + jSONArray2.length() + ijiami_1011.s.s.s.d(new byte[]{Ascii.GS, 19, 0, 85, 16, 93, 19, 88}, "13a3d8") + a2.length);
            String a3 = com.xiaomi.onetrack.g.b.a(b2, a2);
            StringBuilder sb = new StringBuilder();
            sb.append(ijiami_1011.s.s.s.d(new byte[]{65, 83, 88, 87, 34, 82, Ascii.NAK, 4, 102, 95, 100, 3, SignedBytes.MAX_POWER_OF_TWO, SignedBytes.MAX_POWER_OF_TWO, 83, 65, 70, 65, 4, Ascii.SYN, 66, 95, 89, Ascii.NAK, 87, 12, Ascii.SYN}, "2663f3"));
            sb.append(a3);
            com.xiaomi.onetrack.util.p.a(str, sb.toString());
            if (TextUtils.isEmpty(a3)) {
                return false;
            }
            return b(a3);
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.p.b(d, ijiami_1011.s.s.s.d(new byte[]{117, Ascii.RS, 5, 87, Ascii.DC4, Ascii.DC2, 8, 10, 92, 16, SignedBytes.MAX_POWER_OF_TWO, 14, 89, 10, 3, Ascii.DC2, 17, Ascii.SYN, 13, 10, 83, 84, 94, 8, 87, 70}, "0ff2df"), e2);
            return false;
        }
    }

    private static byte[] a(String str) {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream;
        String str2;
        GZIPOutputStream gZIPOutputStream2 = null;
        byte[] bArr = null;
        gZIPOutputStream2 = null;
        try {
            try {
                str2 = f;
                byteArrayOutputStream = new ByteArrayOutputStream(str.getBytes(str2).length);
            } catch (Throwable th) {
                th = th;
                gZIPOutputStream2 = gZIPOutputStream;
            }
        } catch (Exception e2) {
            e = e2;
            byteArrayOutputStream = null;
            gZIPOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            byteArrayOutputStream = null;
        }
        try {
            gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            try {
                gZIPOutputStream.write(str.getBytes(str2));
                gZIPOutputStream.finish();
                bArr = byteArrayOutputStream.toByteArray();
            } catch (Exception e3) {
                e = e3;
                com.xiaomi.onetrack.util.p.b(d, ijiami_1011.s.s.s.d(new byte[]{Ascii.SYN, Ascii.RS, 81, 70, 32, 83, Ascii.NAK, 4, Ascii.DC2, 86, 86, 15, 90, 1, 92, Ascii.ETB, 68}, "6d86d2") + e.toString());
                com.xiaomi.onetrack.util.m.a((OutputStream) byteArrayOutputStream);
                com.xiaomi.onetrack.util.m.a((OutputStream) gZIPOutputStream);
                return bArr;
            }
        } catch (Exception e4) {
            e = e4;
            gZIPOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            com.xiaomi.onetrack.util.m.a((OutputStream) byteArrayOutputStream);
            com.xiaomi.onetrack.util.m.a((OutputStream) gZIPOutputStream2);
            throw th;
        }
        com.xiaomi.onetrack.util.m.a((OutputStream) byteArrayOutputStream);
        com.xiaomi.onetrack.util.m.a((OutputStream) gZIPOutputStream);
        return bArr;
    }

    private byte[] a(byte[] bArr) {
        if (bArr != null) {
            return com.xiaomi.onetrack.d.a.a(bArr, com.xiaomi.onetrack.d.c.a(com.xiaomi.onetrack.d.f.a().b()[0]));
        }
        com.xiaomi.onetrack.util.p.b(d, ijiami_1011.s.s.s.d(new byte[]{82, 90, 13, Ascii.DC2, 82, 86, Ascii.NAK, 69, 91, 67, Ascii.ETB, 8, 68, 89, 15}, "15cf78"));
        return null;
    }
}
