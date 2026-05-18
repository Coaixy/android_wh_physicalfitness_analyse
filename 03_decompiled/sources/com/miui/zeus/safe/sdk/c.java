package com.miui.zeus.safe.sdk;

import android.content.Context;
import android.content.pm.PackageManager;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.huawei.openalliance.ad.views.PPSLabelView;
import ijiami_1011.s.s.s;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Scanner;
import kotlin.io.encoding.Base64;
import okio.Utf8;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c {
    public static final String[] b = {s.d(new byte[]{76, Ascii.SYN, Ascii.US, 66, Ascii.SYN, 7, 12, 74, 83, SignedBytes.MAX_POWER_OF_TWO, 71, 73, 48, 16, Ascii.SYN, 84, 16, Ascii.ETB, Ascii.DC2, 0, SignedBytes.MAX_POWER_OF_TWO, Ascii.RS, 86, Ascii.SYN, 8}, "cef1bb"), s.d(new byte[]{78, 75, 1, 8, 94, 73, Ascii.DC2, 16}, "a8ca0f"), s.d(new byte[]{78, 17, 79, Ascii.NAK, 17, 4, 12, 74, 80, 89, 89, 73, Ascii.DC2, Ascii.ETB}, "ab6fea"), s.d(new byte[]{Ascii.RS, 17, 65, 68, 65, 1, 12, 74, 74, 82, 94, 8, Ascii.RS, 17, 77}, "1b875d"), s.d(new byte[]{76, 0, 85, 77, 4, 73, 13, 10, 81, 81, 91, 73, Ascii.ESC, 6, 93, 87, 74, Ascii.NAK, Ascii.DC4}, "cd49ef"), s.d(new byte[]{Ascii.ETB, 5, 83, Ascii.ETB, 83, Ascii.SYN, 13, 10, 81, 81, 91, 73, 90, 8, 92, 76, 65, 76}, "8a2c29"), s.d(new byte[]{74, Ascii.NAK, Ascii.GS, Ascii.ETB, Ascii.SYN, 84, 12, 74, 65, 84, Ascii.CAN, Ascii.RS, 7, 15, 10, 75, 17, 68}, "efddb1"), s.d(new byte[]{75, 68, Ascii.GS, SignedBytes.MAX_POWER_OF_TWO, 77, 1, 12, 74, 80, 89, 89, 73, 2, 86, 13, 95, 74, 5, 7, 0, Ascii.GS, 67, 66}, "d7d39d"), s.d(new byte[]{76, 6, 5, 17, 87, Ascii.ETB, 13, 10, 81, 81, 91, 73, 16, Ascii.ETB}, "cbde68"), s.d(new byte[]{75, 66, Ascii.DC4, 77, 0, 15, 15, 74, 65, 69}, "d1abbf")};
    public static final String[] c = {s.d(new byte[]{90, 94, 84, Ascii.RS, 92, 11, Ascii.DC2, 13, 71, 86, 88, 19, Ascii.ETB, 80, 87, 84, SignedBytes.MAX_POWER_OF_TWO, 11, 8, 1, Ascii.FS, 67, 66}, "91902d"), s.d(new byte[]{7, 14, 84, 26, 10, 88, Ascii.DC2, 13, 71, 86, 88, 19, 74, 0, 87, 80, Ascii.SYN, 88, 8, 1, Ascii.FS, 67, 66, 72, 1, 13, 80, SignedBytes.MAX_POWER_OF_TWO, 1}, "da94d7"), s.d(new byte[]{85, 68, 74, 0, 88, 83, 8, 11, 84, 89, 69, 3, Ascii.RS, 66, 17, 19, 85, SignedBytes.MAX_POWER_OF_TWO, Ascii.DC2, 16}, "01dc02"), s.d(new byte[]{84, 92, 8, 26, 88, 13, Ascii.DC4, Ascii.SYN, 90, 89, 92, 2, 66, 71, 17, 85, Ascii.GS, 17, Ascii.DC4, Ascii.NAK, 87, 66, 66, Ascii.NAK, 82, 65}, "73e43b"), s.d(new byte[]{87, 10, 88, Ascii.ETB, 66, 13, 8, Ascii.ETB, 86, SignedBytes.MAX_POWER_OF_TWO, 86, Ascii.DC4, SignedBytes.MAX_POWER_OF_TWO, Ascii.FS, Ascii.ESC, 74, 67, Ascii.NAK, 4, Ascii.ETB, 71, 67, 82, Ascii.DC4}, "4e596e"), s.d(new byte[]{84, 94, 8, 75, 72, 6, 13, 9, 93, 71, 82, Ascii.NAK, Ascii.EM, 66, 16}, "71ee1c")};
    public static final String[] d = {s.d(new byte[]{86, 91, 91, Ascii.US, 82, 11, Ascii.DC4, Ascii.SYN, 90, 89, 92, 2, SignedBytes.MAX_POWER_OF_TWO, SignedBytes.MAX_POWER_OF_TWO, 66, 80, Ascii.ETB, Ascii.SYN, 14, 8, 95, 81, 89, 7, 82, 81, 68}, "54619d"), s.d(new byte[]{86, 89, 91, 79, 82, 91, 12, 10, 92, 70, 94, 2, 80, 89, Ascii.CAN, 13, 67, 81, 10, Ascii.FS, 66, 81, 67, 5, 93, 83, 68}, "566a62"), s.d(new byte[]{82, 11, 93, 75, 81, 10, 4, 9, 66, 69, 68, 72, 93, 5, 83, 14, 75, Ascii.DC2, 0, 17, 81, 88}, "1d0e2b"), s.d(new byte[]{2, 86, 92, 74, 74, 87, 12, 1, SignedBytes.MAX_POWER_OF_TWO, 95, 94, 2, 79, 88, 65, Ascii.DC4, 73, 67, 0, Ascii.ETB, 83, 94, 67, 15, 15, 92}, "a91d86")};
    public static final String[] e = {s.d(new byte[]{6, 91, 91, 74, 7, 4, Ascii.ETB, 4, 86, 70, 86, 8, 6, 81, Ascii.CAN, Ascii.SYN, 12, 14, Ascii.NAK, 6, 94, 95, 86, 13}, "e46dca"), s.d(new byte[]{2, 82, Ascii.US, 71, 9, 85, Ascii.ETB, 75, 83, 94, 83, Ascii.DC4, 9, 94, 85, Ascii.ESC, Ascii.RS, 71, 14, Ascii.SYN, 87, 84, Ascii.EM, 15, 8, 68, 69, 84, 10, 91, 4, Ascii.ETB}, "f715f7"), s.d(new byte[]{7, 88, 85, 72, SignedBytes.MAX_POWER_OF_TWO, 82, Ascii.DC4, Ascii.ETB, 91, 91, Ascii.EM, Ascii.NAK, 17, 85, 75, Ascii.DC2, 65, 82, Ascii.NAK, 0}, "d78f33"), s.d(new byte[]{1, 14, 84, Ascii.FS, 82, 80, Ascii.ETB, 4, 86, 70, 86, 8, 1, 4, Ascii.ETB, SignedBytes.MAX_POWER_OF_TWO, 89, 90, Ascii.NAK, 6, 94, 95, 86, 13, Ascii.DC2, 13, 76, 65}, "ba9265"), s.d(new byte[]{84, 11, 14, Ascii.SYN, Ascii.EM, 87, 2, 13, 65, SignedBytes.MAX_POWER_OF_TWO, 88, 8, 80, 74, Ascii.ETB, 93, 14, 70, 19, 10, 93, 68, 69, 3, 90, 11, Ascii.NAK, 93, 9, 84}, "7dc8c6"), s.d(new byte[]{81, 91, 92, 76, 80, 90, 17, 13, 93, 66, 86, Ascii.NAK, Ascii.FS, 92, 88, 6, 84, 90, Ascii.CAN, Ascii.ETB, 93, 95, 67}, "241b17"), s.d(new byte[]{90, 90, 89, Ascii.US, 87, 87, 19, 8, 75, 88, 90, 72, 81, 92, 80, 84, 67, 87, 14, 17}, "954118")};
    public static final String[] f = {s.d(new byte[]{77, Ascii.SYN, Ascii.FS, 67, Ascii.ETB, 80, 12}, "bee0c5"), s.d(new byte[]{Ascii.GS, Ascii.DC2, 72, 65, 68, 80, 12, 74, 80, 89, 89}, "2a1205"), s.d(new byte[]{Ascii.SYN, 67, Ascii.GS, 71, 76, 92, 12, 74, 65, 82, 94, 8}, "90d489"), s.d(new byte[]{76, 74, Ascii.GS, 69, 67, 1, 12, 74, 74, 82, 94, 8}, "c9d67d"), s.d(new byte[]{73, 69, 87, 92, 83, 10, 19, 74, 80, 89, 89}, "f3227e"), s.d(new byte[]{75, 67, 91, 81, 8}, "d098f1"), s.d(new byte[]{Ascii.RS, 86, Ascii.SYN, 90}, "13b973")};
    public static final Map<String, String> g = new HashMap();
    public static volatile c h;

    /* renamed from: a, reason: collision with root package name */
    public boolean f7009a;

    public c() {
        this.f7009a = ((ArrayList) b()).size() > 0 || ((ArrayList) a(a.a())).size() > 0 || ((ArrayList) a()).size() > 0 || ((ArrayList) c()).size() > 0;
    }

    public final List<String> a() {
        InputStream inputStream;
        Map<String, String> map = g;
        map.put(s.d(new byte[]{99, 17, 12, Ascii.GS, 82, 3, 3, 16, 85, 87, 86, 4, 84, 6, 62}, "8cc36f"), s.d(new byte[]{104, 80, 57}, "3ad48a"));
        map.put(s.d(new byte[]{Utf8.REPLACEMENT_BYTE, 69, 12, Ascii.RS, 74, 85, 2, 16, SignedBytes.MAX_POWER_OF_TWO, 85, 106}, "d7c090"), s.d(new byte[]{Base64.padSymbol, 1, 56}, "f1e572"));
        String[] strArr = null;
        try {
            inputStream = Runtime.getRuntime().exec(s.d(new byte[]{95, 4, 16, 68, 70, 89, 17}, "8ad446")).getInputStream();
        } catch (IOException unused) {
            inputStream = null;
        }
        if (inputStream != null) {
            String str = "";
            try {
                str = new Scanner(inputStream).useDelimiter(s.d(new byte[]{56, 39}, "dfb3e4")).next();
            } catch (NoSuchElementException unused2) {
            } catch (Throwable th) {
                try {
                    inputStream.close();
                } catch (IOException unused3) {
                }
                throw th;
            }
            try {
                inputStream.close();
            } catch (IOException unused4) {
            }
            strArr = str.split("\n");
        }
        ArrayList arrayList = new ArrayList();
        if (strArr == null) {
            return arrayList;
        }
        for (String str2 : strArr) {
            for (String str3 : g.keySet()) {
                if (str2.contains(str3) && str2.contains(g.get(str3))) {
                    arrayList.add(str2);
                }
            }
        }
        return arrayList;
    }

    public final List<String> b() {
        InputStream inputStream;
        String[] strArr = null;
        try {
            inputStream = Runtime.getRuntime().exec(s.d(new byte[]{89, 14, Ascii.ETB, 93, 71}, "4ab338")).getInputStream();
        } catch (IOException unused) {
            inputStream = null;
        }
        if (inputStream != null) {
            String str = "";
            try {
                str = new Scanner(inputStream).useDelimiter(s.d(new byte[]{108, 37}, "0d1171")).next();
            } catch (NoSuchElementException unused2) {
            } catch (Throwable th) {
                try {
                    inputStream.close();
                } catch (IOException unused3) {
                }
                throw th;
            }
            try {
                inputStream.close();
            } catch (IOException unused4) {
            }
            strArr = str.split("\n");
        }
        ArrayList arrayList = new ArrayList();
        if (strArr == null) {
            return arrayList;
        }
        for (String str2 : strArr) {
            String[] split = str2.split(PPSLabelView.Code);
            if (split.length >= 4) {
                String str3 = split[1];
                String str4 = split[3];
                int i = 0;
                while (true) {
                    String[] strArr2 = f;
                    if (i < strArr2.length) {
                        String str5 = strArr2[i];
                        if (str3.equalsIgnoreCase(str5)) {
                            String[] split2 = str4.split(s.d(new byte[]{Ascii.EM}, "58fb3a"));
                            int i2 = 0;
                            while (true) {
                                if (i2 >= split2.length) {
                                    break;
                                }
                                if (s.d(new byte[]{Ascii.SYN, 71}, "d02590").equalsIgnoreCase(split2[i2])) {
                                    arrayList.add(str5);
                                    break;
                                }
                                i2++;
                            }
                        }
                        i++;
                    }
                }
            }
        }
        return arrayList;
    }

    public final List<String> c() {
        ArrayList arrayList = new ArrayList();
        int length = b.length;
        for (int i = 0; i < length; i++) {
            String str = b[i];
            if (new File(str).exists()) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public final List<String> a(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(Arrays.asList(c));
        arrayList.addAll(Arrays.asList(d));
        arrayList.addAll(Arrays.asList(e));
        PackageManager packageManager = context.getPackageManager();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            try {
                packageManager.getPackageInfo(str, 0);
                arrayList2.add(str);
            } catch (Exception unused) {
            }
        }
        return arrayList2;
    }
}
