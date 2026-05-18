package com.xiaomi.onetrack.util;

import android.content.Context;
import android.os.Build;
import android.os.Debug;
import android.os.Process;
import android.system.Os;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.huawei.openalliance.ad.views.PPSLabelView;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import kotlin.io.encoding.Base64;
import okio.Utf8;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public static final String f11979a = ijiami_1011.s.s.s.d(new byte[]{3, 26, 7, 76, 5}, "146b76");
    public static final String b = ijiami_1011.s.s.s.d(new byte[]{Byte.MAX_VALUE, 10, 7, 100, 69, 4, 2, 14, Ascii.DC2, 2, Ascii.EM, 87, Ascii.RS, 86}, "0db07e");
    private static final String k = ijiami_1011.s.s.s.d(new byte[]{Ascii.DC4, 0, 80, 68, 65, 70, 89, Ascii.SYN, 56}, "12a7ac");
    private static final String l = ijiami_1011.s.s.s.d(new byte[]{17, 1, 80, Ascii.NAK, Ascii.SYN, Ascii.DC4, 89, Ascii.SYN, Ascii.DC2, Ascii.NAK, 5, 87, 71, 19, 68, 94, 69, 59}, "43af61");
    public static final String c = ijiami_1011.s.s.s.d(new byte[]{37, 74, 89, SignedBytes.MAX_POWER_OF_TWO, 80, 97, Ascii.NAK, 12, 94}, "f88384");
    public static final String d = ijiami_1011.s.s.s.d(new byte[]{Ascii.CAN, Ascii.ESC, 73, 19, Ascii.US, 73, 75, 69, Ascii.CAN, 26, Ascii.GS, 70, Ascii.CAN, Ascii.ESC, 73, 19, Ascii.US, 73, 75, 69, Ascii.CAN, 26, Ascii.GS, 70, Ascii.CAN, Ascii.ESC, 73, 19, Ascii.US, 73, 75, 69, Ascii.CAN, 26, Ascii.GS, 70, Ascii.CAN, Ascii.ESC, 73, 19, Ascii.US, 73, 75, 69, Ascii.CAN, 26, Ascii.GS, 70, Ascii.CAN, Ascii.ESC, 73, 19, Ascii.US, 73, 75, 69, Ascii.CAN, 26, Ascii.GS, 70, Ascii.CAN, Ascii.ESC, 73}, "21c35c");
    public static final String e = ijiami_1011.s.s.s.d(new byte[]{Ascii.US, Ascii.RS, 73, Ascii.DC4, 75, Ascii.FS, 76, 69, Ascii.US, Ascii.GS, 26, 70, Ascii.US, Ascii.RS, 73, Ascii.DC4, 75, Ascii.FS, 76, 69, Ascii.US, Ascii.GS, 26, 70, Ascii.US, Ascii.RS, 73, Ascii.DC4, 75, Ascii.FS, 76, 69, Ascii.US, Ascii.GS, 26, 70, Ascii.US, Ascii.RS, 73, Ascii.DC4, 75, Ascii.FS, 76, 69, Ascii.US, Ascii.GS, 26, 70, Ascii.US, Ascii.RS, 73, Ascii.DC4, 75, Ascii.FS, 76, 69, Ascii.US, Ascii.GS, 26, 70, Ascii.US, Ascii.RS, 73}, "23d4f1");
    public static final String f = ijiami_1011.s.s.s.d(new byte[]{26, Ascii.FS, 78, Ascii.SYN, 73, Ascii.ESC, 74, 69, Ascii.EM, Ascii.ESC, Ascii.FS, 70, 26, Ascii.FS, 78, Ascii.SYN, 73, Ascii.ESC, 74, 69, Ascii.EM, Ascii.ESC, Ascii.FS, 70, 26, Ascii.FS, 78, Ascii.SYN, 73, Ascii.ESC, 74, 69, Ascii.EM, Ascii.ESC, Ascii.FS, 70, 26, Ascii.FS, 78, Ascii.SYN, 73, Ascii.ESC, 74, 69, Ascii.EM, Ascii.ESC, Ascii.FS, 70, 26, Ascii.FS, 78, Ascii.SYN, 73, Ascii.ESC, 74, 69, Ascii.EM, Ascii.ESC, Ascii.FS, 70, 26, Ascii.FS, 78}, "17e6b0");
    public static final String g = ijiami_1011.s.s.s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 65, 75, 75, 73, 126, 44, 72, 86, 84, 16, 50, Ascii.RS, 112, 122, 8, 9, 94, 91, Ascii.SYN, 65, Ascii.RS, 100, 53, 106, 98}, "9822d3");
    public static final String h = ijiami_1011.s.s.s.d(new byte[]{8, 84, Ascii.DC4, 80}, "b5b18d");
    public static final String i = ijiami_1011.s.s.s.d(new byte[]{65, 13, 92, 3, 17, 69, 14, 11, 87}, "5b1ab1");
    public static final String j = ijiami_1011.s.s.s.d(new byte[]{Ascii.CAN, 92, 83, SignedBytes.MAX_POWER_OF_TWO, 81, 76, Ascii.EM, 6, SignedBytes.MAX_POWER_OF_TWO, 81, 68, 14}, "66260b");
    private static final String[] m = {ijiami_1011.s.s.s.d(new byte[]{75, 83, 3, 66, 80, 75, 13, 10, 81, 81, 91, 73, Ascii.ETB, 66}, "d7b61d"), ijiami_1011.s.s.s.d(new byte[]{Ascii.SYN, 85, 86, 77, 89, Ascii.FS, 13, 10, 81, 81, 91, 73, 91, 88, 89, Ascii.SYN, 75, 70}, "917983"), ijiami_1011.s.s.s.d(new byte[]{77, 85, 2, 69, 81, 26, 13, 10, 81, 81, 91, 73, 26, 83, 10, 95, Ascii.US, 70, Ascii.DC4}, "b1c105"), ijiami_1011.s.s.s.d(new byte[]{73, 75, Ascii.ESC, 68, 67, 86, 12, 74, 74, 82, 94, 8, 73, 75, Ascii.ETB}, "f8b773"), ijiami_1011.s.s.s.d(new byte[]{Ascii.GS, 65, 26, 17, 70, 83, 12, 74, 80, 89, 89, 73, 65, 71}, "22cb26"), ijiami_1011.s.s.s.d(new byte[]{Ascii.ESC, Ascii.ETB, 76, 68, 69, 6, 12, 74, 80, 89, 89, 73, 26, 1, 77, 67, Ascii.RS, 16, Ascii.DC4}, "4d571c"), ijiami_1011.s.s.s.d(new byte[]{75, 16, 79, 65, 69, 6, 12, 74, 80, 89, 89, 73, 2, 2, 95, 94, 66, 2, 7, 0, Ascii.GS, 67, 66}, "dc621c"), ijiami_1011.s.s.s.d(new byte[]{Ascii.GS, Ascii.NAK, 78, 68, Ascii.ETB, 0, 12, 74, 65, 84, Ascii.CAN, Ascii.RS, 80, 15, 89, Ascii.CAN, 16, 16}, "2f77ce"), ijiami_1011.s.s.s.d(new byte[]{Ascii.SYN, 74, 65, 65, 77, 87, 12, 74, 71, 67, 69, 73, 78, 92, Ascii.NAK, 92, 92, 87, 5, 72, SignedBytes.MAX_POWER_OF_TWO, 95, 88, Ascii.DC2, Ascii.SYN, 74, 77}, "998292"), ijiami_1011.s.s.s.d(new byte[]{Ascii.ETB, 17, 81, 88, 95, 74, Ascii.DC2, 16}, "8b311e"), ijiami_1011.s.s.s.d(new byte[]{73, 68, 71, 74, 3, 10, 15, 74, 65, 69}, "f72eac")};

    private b() {
    }

    public static long a(String str) {
        try {
            return new SimpleDateFormat(g, Locale.US).parse(str).getTime();
        } catch (ParseException e2) {
            e2.printStackTrace();
            return 0L;
        }
    }

    public static String b() {
        return TextUtils.join(ijiami_1011.s.s.s.d(new byte[]{Ascii.ESC}, "7879f5"), Build.SUPPORTED_ABIS);
    }

    public static String c() {
        StringBuilder sb = new StringBuilder();
        sb.append(ijiami_1011.s.s.s.d(new byte[]{Ascii.SYN, 96, 68, 87, 0, 1, Ascii.DC2, Ascii.SYN, Ascii.DC2, 99, 66, 11, 91, 81, 68, 65, 67, 76, 39, Ascii.ETB, 93, 93, 13, 70, 87, 94, 82, 74, 12, 13, 5, 75, 93, 67, Ascii.EM, 34, 83, 82, 67, 95, 77, 41, 4, 8, 93, 66, 78, 47, 88, 86, 89, 17, 105}, "6068cd"));
        Locale locale = Locale.US;
        Object[] objArr = {"", ijiami_1011.s.s.s.d(new byte[]{104, SignedBytes.MAX_POWER_OF_TWO, 68, 17, 41, 35, 72}, "8379ba")};
        String str = k;
        sb.append(String.format(locale, str, objArr));
        sb.append(String.format(locale, str, "", ijiami_1011.s.s.s.d(new byte[]{73, 78, Ascii.RS, Ascii.NAK, Ascii.GS, Ascii.EM}, "dc3804")));
        try {
            Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
            Debug.getMemoryInfo(memoryInfo);
            sb.append(String.format(locale, str, ijiami_1011.s.s.s.d(new byte[]{122, 81, Ascii.DC4, 85, Ascii.NAK, 42, 4, 4, 66, 10}, "00b45b"), memoryInfo.getMemoryStat(ijiami_1011.s.s.s.d(new byte[]{68, 66, 92, 93, 85, 68, Ascii.CAN, 75, 88, 81, 65, 7, 26, 95, 84, 81, 68}, "771046"))));
            sb.append(String.format(locale, str, ijiami_1011.s.s.s.d(new byte[]{118, 81, 71, 80, 16, 87, 65, 45, 87, 81, 71, 92}, "8039f2"), memoryInfo.getMemoryStat(ijiami_1011.s.s.s.d(new byte[]{74, Ascii.SYN, 11, 92, 80, Ascii.SYN, Ascii.CAN, 75, 92, 81, 67, 15, 79, 6, 75, 89, 84, 5, 17}, "9cf11d"))));
            sb.append(String.format(locale, str, ijiami_1011.s.s.s.d(new byte[]{123, 14, 84, 6, 89}, "8a0cc8"), memoryInfo.getMemoryStat(ijiami_1011.s.s.s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 66, 9, 95, 3, 69, Ascii.CAN, 75, 81, 95, 83, 3}, "37d2b7"))));
            sb.append(String.format(locale, str, ijiami_1011.s.s.s.d(new byte[]{53, Ascii.SYN, 80, 81, 88, 92}, "fb123f"), memoryInfo.getMemoryStat(ijiami_1011.s.s.s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 69, 89, 84, 81, 75, Ascii.CAN, 75, 65, 68, 86, 5, 88}, "304909"))));
            sb.append(String.format(locale, str, ijiami_1011.s.s.s.d(new byte[]{115, 65, 89, SignedBytes.MAX_POWER_OF_TWO, 12, 94, 2, Ascii.SYN, 8}, "4380d7"), memoryInfo.getMemoryStat(ijiami_1011.s.s.s.d(new byte[]{65, Ascii.ETB, 91, 12, 7, 19, Ascii.CAN, 75, 85, 66, 86, Ascii.SYN, 90, 11, 85, Ascii.DC2}, "2b6afa"))));
            sb.append(String.format(locale, str, ijiami_1011.s.s.s.d(new byte[]{99, 66, 94, 65, 84, 68, 4, 69, 125, 68, 95, 3, 65, 10}, "307750"), memoryInfo.getMemoryStat(ijiami_1011.s.s.s.d(new byte[]{68, 68, 91, 94, 89, 70, Ascii.CAN, 75, 66, 66, 94, 16, 86, 69, 83, Ascii.RS, 87, SignedBytes.MAX_POWER_OF_TWO, 9, 0, SignedBytes.MAX_POWER_OF_TWO}, "716384"))));
            sb.append(String.format(locale, str, ijiami_1011.s.s.s.d(new byte[]{107, Ascii.ESC, Ascii.NAK, 66, 83, 12, 91}, "8bf66a"), memoryInfo.getMemoryStat(ijiami_1011.s.s.s.d(new byte[]{16, 70, 93, 93, 3, 17, Ascii.CAN, 75, 65, 73, 68, Ascii.DC2, 6, 94}, "c300bc"))));
            sb.append(String.format(locale, l, ijiami_1011.s.s.s.d(new byte[]{48, 41, 98, 120, 120, 15}, "df6945"), memoryInfo.getMemoryStat(ijiami_1011.s.s.s.d(new byte[]{71, 70, 9, 91, 84, 75, Ascii.CAN, 75, 70, 95, 67, 7, 88, Ascii.RS, Ascii.DC4, 69, 70}, "43d659")), ijiami_1011.s.s.s.d(new byte[]{99, 119, 100, 120, 46, 19, 50, 50, 115, 96, 13}, "7809b3"), memoryInfo.getMemoryStat(ijiami_1011.s.s.s.d(new byte[]{65, Ascii.ETB, 9, 11, 87, 19, Ascii.CAN, 75, 70, 95, 67, 7, 94, 79, Ascii.ETB, 17, 87, 17}, "2bdf6a"))));
        } catch (Exception e2) {
            p.b(c, ijiami_1011.s.s.s.d(new byte[]{38, 17, 80, Ascii.ETB, 80, 109, Ascii.NAK, 12, 94, 16, 80, 3, 17, 51, 67, 11, 91, 93, Ascii.DC2, Ascii.SYN, Byte.MAX_VALUE, 85, 90, 9, Ascii.ETB, 26, 120, 10, 94, 87, 65, 3, 83, 89, 91, 3, 1}, "ec1d88"), e2);
        }
        return sb.toString();
    }

    public static String d() {
        return ijiami_1011.s.s.s.d(new byte[]{85, 82, 85, 10, 69, 78, 65, 12, 92, 86, 88, 92, 50, Ascii.ETB, 107, Ascii.FS, 68, 67, 4, 8, Ascii.DC2, 99, 66, 11, 85, 86, 74, Ascii.FS, Ascii.ETB, Ascii.US, 39, Ascii.ETB, 93, 93, 13, 70, Ascii.ETB, 71, 74, 10, 84, Ascii.CAN, 12, 0, 95, 89, 89, 0, 87, Ascii.RS, 50}, "878e77") + b(ijiami_1011.s.s.s.d(new byte[]{Ascii.CAN, Ascii.DC4, SignedBytes.MAX_POWER_OF_TWO, 93, 83, Ascii.CAN, 12, 0, 95, 89, 89, 0, 88}, "7d2207")) + ijiami_1011.s.s.s.d(new byte[]{Ascii.GS, 56, 70, 54, 74, 91, 2, 0, 65, 67, Ascii.ETB, 53, 68, 83, Ascii.DC2, 19, 75, Ascii.DC4, 73, 35, SignedBytes.MAX_POWER_OF_TWO, 95, 90, 92, 16, Ascii.GS, Ascii.SYN, Ascii.DC4, 87, 87, 78, 53, 123, 116, Ascii.CAN, Ascii.NAK, 68, 83, Ascii.DC2, 19, 75, Ascii.GS, 107}, "02ff84") + b(ijiami_1011.s.s.s.d(new byte[]{Ascii.US, 67, 65, 89, 82, 77, Ascii.DC2, 0, 94, 86, Ascii.CAN, Ascii.NAK, 68, 82, 71, 67, 66}, "03361b")) + ijiami_1011.s.s.s.d(new byte[]{Ascii.NAK, 51, Ascii.DC2, 104, Ascii.SYN, 93, 2, 0, 65, 67, Ascii.ETB, 42, 81, 84, 91, 76, Ascii.ETB, Ascii.DC2, 73, 35, SignedBytes.MAX_POWER_OF_TWO, 95, 90, 92, Ascii.CAN, Ascii.SYN, 66, 74, 11, 81, 78, 53, 123, 116, Ascii.CAN, 10, 81, 84, 91, 76, Ascii.ETB, Ascii.ESC, 107}, "8928d2") + b(ijiami_1011.s.s.s.d(new byte[]{Ascii.CAN, 72, 70, 11, 83, Ascii.SYN, Ascii.DC2, 0, 94, 86, Ascii.CAN, 10, 94, 85, 93, 16, 67}, "784d09")) + ijiami_1011.s.s.s.d(new byte[]{72, 104}, "ebc7e2") + c() + "\n";
    }

    public static String e() {
        if (Build.VERSION.SDK_INT >= 29) {
            return ijiami_1011.s.s.s.d(new byte[]{92, 80, 77, Ascii.DC2, 86, 70, 10, 69, 91, 94, 81, 9, 8, Utf8.REPLACEMENT_BYTE, 119, 10, 77, Ascii.DC4, Ascii.DC2, 16, 66, SignedBytes.MAX_POWER_OF_TWO, 88, Ascii.DC4, 70, 80, 93, 69, 86, 90, 65, 36, 92, 84, 69, 9, 91, 81, Ascii.EM, 52, Ascii.EM, Ascii.FS, 32, 53, 123, 16, 91, 3, 68, 80, 85, 69, 11, 13, 72, 69, 83, 94, 83, 70, 94, 84, 77, 0, 75, 26, 107, 111}, "259e94");
        }
        return ijiami_1011.s.s.s.d(new byte[]{88, 3, 68, Ascii.DC4, 13, 17, 10, 69, 91, 94, 81, 9, 12, 108, 16, 55, 33, 51, 65, 10, 68, 85, 69, 70, Byte.MAX_VALUE, 54, 70, 87, 66, 75, 39, Ascii.ETB, 93, 93, 13, 70, Ascii.EM, Ascii.SYN, 66, 12, 1, 76, 49, 44, 118, Ascii.US, 89, 3, 66, 73, 68, 0, Ascii.DC2, 74, 107}, "6f0cbc") + a(ijiami_1011.s.s.s.d(new byte[]{74, 67, 69, 9, 1, 78, Ascii.DC2, 0, 94, 86, Ascii.CAN, 8, 0, 71, Ascii.CAN, Ascii.DC2, 1, 17}, "e37fba"), 1024) + ijiami_1011.s.s.s.d(new byte[]{79, 107, 67, 102, 118, 96, 65, 10, 68, 85, 69, 70, 43, 49, Ascii.NAK, 4, Ascii.NAK, Ascii.CAN, 39, Ascii.ETB, 93, 93, 13, 70, 77, 17, 17, 93, 86, Ascii.US, 49, 44, 118, Ascii.US, 89, 3, Ascii.SYN, 78, Ascii.ETB, 81, 69, 6, 72, 111}, "bac250") + a(ijiami_1011.s.s.s.d(new byte[]{26, 17, 19, 94, 0, Ascii.SYN, Ascii.DC2, 0, 94, 86, Ascii.CAN, 8, 80, Ascii.NAK, 78, 69, 0, 73, 87}, "5aa1c9"), 1024) + ijiami_1011.s.s.s.d(new byte[]{79, 111, Ascii.EM, 54, 117, 98, 65, 10, 68, 85, 69, 70, 43, 53, 79, 87, 17, 26, 39, Ascii.ETB, 93, 93, 13, 70, 77, Ascii.NAK, 75, 12, 82, Ascii.GS, 49, 44, 118, Ascii.US, 89, 3, Ascii.SYN, 74, 76, 7, 65, Ascii.ESC, 107}, "be9c12") + a(ijiami_1011.s.s.s.d(new byte[]{Ascii.SYN, Ascii.NAK, 69, 93, 7, 74, Ascii.DC2, 0, 94, 86, Ascii.CAN, 8, 92, 17, Ascii.CAN, 71, 0, Ascii.NAK}, "9e72de"), 1024) + ijiami_1011.s.s.s.d(new byte[]{Ascii.US, 62, Ascii.ETB, 49, 34, 104, 65, 10, 68, 85, 69, 70, 123, 100, 65, 82, 70, 16, 39, Ascii.ETB, 93, 93, 13, 70, Ascii.GS, 68, 69, 11, 5, Ascii.ETB, 49, 44, 118, Ascii.US, 89, 3, 70, Ascii.ESC, 66, 0, Ascii.SYN, 14, 72, 111}, "247df8") + a(ijiami_1011.s.s.s.d(new byte[]{26, 69, 67, 9, 91, Ascii.US, Ascii.DC2, 0, 94, 86, Ascii.CAN, 8, 80, 65, Ascii.RS, 19, 92, SignedBytes.MAX_POWER_OF_TWO, 87}, "551f80"), 1024) + ijiami_1011.s.s.s.d(new byte[]{Ascii.EM, 58, Ascii.CAN, 43, 115, 126, 49, 69, 91, 94, Ascii.ETB, 47, 100, 70, 12, 66, Ascii.CAN, 117, 19, 10, 95, 10, Ascii.ETB, 73, 68, 66, 87, 1, Ascii.US, 99, 40, 33, Ascii.GS, 94, 82, Ascii.DC2, Ascii.ESC, 89, 91, 15, SignedBytes.MAX_POWER_OF_TWO, 26, 107}, "408b03") + a(ijiami_1011.s.s.s.d(new byte[]{Ascii.GS, Ascii.SYN, 66, 10, 85, Ascii.GS, Ascii.DC2, 0, 94, 86, Ascii.CAN, 8, 87, Ascii.DC2, Ascii.US, 12, 85, 95, 17}, "2f0e62"), 256) + ijiami_1011.s.s.s.d(new byte[]{Ascii.ESC, 57, 65, 112, 39, 47, 49, 69, 91, 94, Ascii.ETB, 47, 102, 69, 87, Ascii.EM, 76, 36, 19, 10, 95, 10, Ascii.ETB, 73, 70, 65, 14, 90, 75, 50, 40, 33, Ascii.GS, 94, 82, Ascii.DC2, Ascii.EM, 90, 2, 84, Ascii.DC4, 84, 72, 111}, "63a9db") + a(ijiami_1011.s.s.s.d(new byte[]{Ascii.ETB, Ascii.DC4, 69, 89, 84, 75, Ascii.DC2, 0, 94, 86, Ascii.CAN, 8, 93, 16, Ascii.CAN, 95, 84, 9, 17, 83}, "8d767d"), 256) + ijiami_1011.s.s.s.d(new byte[]{78, 62, 70, 97, 124, Byte.MAX_VALUE, 57, 69, 86, 95, 90, 7, 10, 90, 70, Ascii.FS, 116, 68, 14, 8, 8, 16, Ascii.CAN, Ascii.SYN, 17, 91, 5, Ascii.ESC, 98, Byte.MAX_VALUE, 37, 74, 92, 85, 67, 73, Ascii.SYN, 90, 15, 76, Ascii.ESC, 60}, "c4f426") + a(ijiami_1011.s.s.s.d(new byte[]{77, 73, 66, 87, 0, Ascii.CAN, Ascii.DC2, 0, 94, 86, Ascii.CAN, 8, 7, 77, Ascii.US, 77, 13, 94, Ascii.EM}, "b908c7"), 256) + "\n";
    }

    public static String f() {
        String str;
        StringBuilder sb = new StringBuilder(ijiami_1011.s.s.s.d(new byte[]{93, 68, 80, 95, Ascii.CAN, 95, 8, 9, 87, 67, 13, 108}, "245189"));
        try {
            File[] listFiles = new File(ijiami_1011.s.s.s.d(new byte[]{78, 67, 19, 9, 7, Ascii.CAN, Ascii.DC2, 0, 94, 86, Ascii.CAN, 0, 5}, "a3afd7")).listFiles(new c());
            if (listFiles != null) {
                int i2 = 0;
                for (File file : listFiles) {
                    try {
                        str = Os.readlink(file.getAbsolutePath());
                    } catch (Exception unused) {
                        str = null;
                    }
                    sb.append(ijiami_1011.s.s.s.d(new byte[]{70, 16, 16, 67, 7, 82, 65}, "f00ca6"));
                    sb.append(file.getName());
                    sb.append(ijiami_1011.s.s.s.d(new byte[]{89, 69}, "ce7e3e"));
                    sb.append(TextUtils.isEmpty(str) ? ijiami_1011.s.s.s.d(new byte[]{90, 13, 6}, "e29b05") : str.trim());
                    sb.append('\n');
                    i2++;
                    if (i2 > 1024) {
                        break;
                    }
                }
                if (listFiles.length > 1024) {
                    sb.append(ijiami_1011.s.s.s.d(new byte[]{Ascii.NAK, 69, Ascii.ETB, Ascii.CAN, 75, 79, 79, 75, Ascii.FS, Ascii.RS, Base64.padSymbol}, "5e78ea"));
                }
                sb.append(ijiami_1011.s.s.s.d(new byte[]{Ascii.DC2, 70, 68, 67, 75, 86, Ascii.DC4, 8, 80, 85, 69, 70, 93, 0, 68, 37, 39, 75, 91, 69}, "2fdcc8"));
                sb.append(listFiles.length);
                sb.append(ijiami_1011.s.s.s.d(new byte[]{74, Base64.padSymbol}, "c7bb46"));
            }
        } catch (Exception unused2) {
        }
        sb.append('\n');
        return sb.toString();
    }

    public static String a(int i2, int i3, int i4) {
        int myPid = Process.myPid();
        StringBuilder sb = new StringBuilder();
        sb.append(ijiami_1011.s.s.s.d(new byte[]{84, 9, 80, 84, 83, 69, 91, 111}, "8f7721"));
        if (i2 > 0) {
            a(myPid, sb, ijiami_1011.s.s.s.d(new byte[]{94, 80, 94, 93}, "3173ae"), i2, 'D');
        }
        if (i3 > 0) {
            a(myPid, sb, ijiami_1011.s.s.s.d(new byte[]{70, Ascii.FS, 65, 67, 86, 15}, "5e273b"), i3, 'W');
        }
        if (i4 > 0) {
            a(myPid, sb, ijiami_1011.s.s.s.d(new byte[]{4, Ascii.DC2, 92, 11, 66, 67}, "ad9e60"), i3, 'I');
        }
        sb.append("\n");
        return sb.toString();
    }

    private static String b(String str) {
        return a(str, 0);
    }

    public static String a(Context context) {
        String str;
        try {
            str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            str = null;
        }
        return TextUtils.isEmpty(str) ? ijiami_1011.s.s.s.d(new byte[]{16, 88, 93, 90, 14, 68, 15}, "e664a3") : str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x005a, code lost:
    
        if (r0 == null) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(android.content.Context r5, int r6) {
        /*
            r5 = 0
            java.io.BufferedReader r0 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L59
            java.io.FileReader r1 = new java.io.FileReader     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L59
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L59
            r2.<init>()     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L59
            r3 = 6
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L59
            r3 = {x0060: FILL_ARRAY_DATA , data: [24, 67, 69, 87, 82, 27} // fill-array     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L59
            java.lang.String r4 = "737814"
            java.lang.String r3 = ijiami_1011.s.s.s.d(r3, r4)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L59
            r2.append(r3)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L59
            r2.append(r6)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L59
            r6 = 8
            byte[] r6 = new byte[r6]     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L59
            r6 = {x0068: FILL_ARRAY_DATA , data: [27, 82, 9, 82, 85, 11, 15, 0} // fill-array     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L59
            java.lang.String r3 = "41d69b"
            java.lang.String r6 = ijiami_1011.s.s.s.d(r6, r3)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L59
            r2.append(r6)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L59
            java.lang.String r6 = r2.toString()     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L59
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L59
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L59
            java.lang.String r6 = r0.readLine()     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L5a
            boolean r1 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L5a
            if (r1 != 0) goto L5c
            java.lang.String r6 = r6.trim()     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L5a
            boolean r1 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L5a
            if (r1 != 0) goto L5c
            r0.close()     // Catch: java.lang.Exception -> L4d
        L4d:
            return r6
        L4e:
            r5 = move-exception
            r6 = r5
            r5 = r0
            goto L53
        L52:
            r6 = move-exception
        L53:
            if (r5 == 0) goto L58
            r5.close()     // Catch: java.lang.Exception -> L58
        L58:
            throw r6
        L59:
            r0 = r5
        L5a:
            if (r0 == 0) goto L5f
        L5c:
            r0.close()     // Catch: java.lang.Exception -> L5f
        L5f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.onetrack.util.b.a(android.content.Context, int):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.String] */
    private static String a(String str, int i2) {
        BufferedReader bufferedReader;
        int i3 = 0;
        StringBuilder sb = new StringBuilder();
        ?? r4 = 0;
        r4 = 0;
        try {
            try {
                bufferedReader = new BufferedReader(new FileReader(str));
                while (true) {
                    try {
                        r4 = bufferedReader.readLine();
                        if (r4 == 0) {
                            break;
                        }
                        String trim = r4.trim();
                        if (trim.length() > 0) {
                            i3++;
                            if (i2 == 0 || i3 <= i2) {
                                sb.append("  ");
                                sb.append(trim);
                                sb.append("\n");
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        r4 = bufferedReader;
                        p.c(c, ijiami_1011.s.s.s.d(new byte[]{117, 69, 84, 67, 92, 96, Ascii.NAK, 12, 94, 16, 80, 3, 66, 126, 91, 86, 91, Ascii.GS}, "675045") + str + ijiami_1011.s.s.s.d(new byte[]{79, Ascii.DC4, 82, 7, 8, 92, 4, 1}, "f44fa0"), e);
                        if (r4 != 0) {
                            bufferedReader = r4;
                            bufferedReader.close();
                        }
                        return sb.toString();
                    } catch (Throwable th) {
                        th = th;
                        r4 = bufferedReader;
                        if (r4 != 0) {
                            try {
                                r4.close();
                            } catch (Exception unused) {
                            }
                        }
                        throw th;
                    }
                }
                if (i2 > 0 && i3 > i2) {
                    r4 = "7651b4";
                    sb.append(ijiami_1011.s.s.s.d(new byte[]{Ascii.ETB, Ascii.SYN, Ascii.ESC, Ascii.US, 76, 26, 79, 75, 56}, "7651b4"));
                    sb.append(ijiami_1011.s.s.s.d(new byte[]{68, 67, 16, 86, Ascii.ETB, 8, 3, 0, SignedBytes.MAX_POWER_OF_TWO, 16, 88, 0, 68, 17, 93, 91, 13, Ascii.ETB, 5, Ascii.SYN, 8, 16}, "dc88be"));
                    sb.append(i3);
                    sb.append(ijiami_1011.s.s.s.d(new byte[]{76, 50}, "e86354"));
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e3) {
            e = e3;
        }
        try {
            bufferedReader.close();
        } catch (Exception unused2) {
        }
        return sb.toString();
    }

    public static String a(Date date, Date date2, String str, String str2, String str3) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(g, Locale.US);
        StringBuilder sb = new StringBuilder();
        sb.append(ijiami_1011.s.s.s.d(new byte[]{Ascii.CAN, 79, 76, 65, Ascii.FS, 73, 75, 69, Ascii.CAN, 26, Ascii.GS, 70, Ascii.CAN, 79, 76, 65, Ascii.FS, 73, 75, 69, Ascii.CAN, 26, Ascii.GS, 70, Ascii.CAN, 79, 76, 65, Ascii.FS, 73, 75, 69, Ascii.CAN, 26, Ascii.GS, 70, Ascii.CAN, 79, 76, 65, Ascii.FS, 73, 75, 69, Ascii.CAN, 26, Ascii.GS, 70, Ascii.CAN, 79, 76, 65, Ascii.FS, 73, 75, 69, Ascii.CAN, 26, Ascii.GS, 70, Ascii.CAN, 79, 76, 107, 98, 12, 12, 7, 65, 68, 88, 8, 87, 69, 11, 0, 93, 6, 19, 95, Ascii.DC2, Ascii.ETB, 120, 8, 87, 49, Ascii.DC4, 0, 85, 8, 65, 87, Ascii.FS, 1, Ascii.EM, 84, Ascii.NAK, 111, 37, 19, 87, 16, 9, 69, 70, 73, 71, 3, 8, 69, 65}, "2efa6c"));
        sb.append(str);
        sb.append(ijiami_1011.s.s.s.d(new byte[]{66, 60, 99, 69, 3, 17, Ascii.NAK, 69, 70, 89, 90, 3, 95, Ascii.SYN, Ascii.ETB}, "e601bc"));
        sb.append(simpleDateFormat.format(date));
        sb.append(ijiami_1011.s.s.s.d(new byte[]{Ascii.DC4, 56, 122, 75, 3, 65, 9, 69, 70, 89, 90, 3, 9, Ascii.DC2, Ascii.RS}, "3299b2"));
        sb.append(simpleDateFormat.format(date2));
        sb.append(ijiami_1011.s.s.s.d(new byte[]{Ascii.SYN, 107, 37, 71, Ascii.NAK, 68, 40, 33, 8, 16, 16}, "1ad7ed"));
        sb.append(str2);
        sb.append(ijiami_1011.s.s.s.d(new byte[]{69, 56, 34, 19, 71, 69, Ascii.ETB, 0, SignedBytes.MAX_POWER_OF_TWO, 67, 94, 9, 12, 8, 67, 68}, "b2cc7e"));
        sb.append(str3);
        sb.append(ijiami_1011.s.s.s.d(new byte[]{Ascii.RS, 62, 54, 13, 10, 77, 4, 1, 8, 16, 16}, "94dbe9"));
        sb.append(a() ? ijiami_1011.s.s.s.d(new byte[]{60, 81, Ascii.SYN}, "e4e420") : ijiami_1011.s.s.s.d(new byte[]{122, 13}, "4bbefd"));
        sb.append(ijiami_1011.s.s.s.d(new byte[]{Ascii.ETB, 57, 35, 97, 43, 69, 13, 0, 68, 85, 91, 92, 16, Ascii.DC4}, "03b1be"));
        sb.append(Build.VERSION.SDK_INT);
        sb.append(ijiami_1011.s.s.s.d(new byte[]{Ascii.NAK, 51, 119, 101, Ascii.ETB, Ascii.DC4, 4, Ascii.ETB, 65, 89, 88, 8, 8, Ascii.EM, Ascii.US}, "29867b"));
        sb.append(Build.VERSION.RELEASE);
        sb.append(ijiami_1011.s.s.s.d(new byte[]{66, Base64.padSymbol, 117, 119, 43, Ascii.ETB, 13, 12, 65, 68, 13, 70, 66}, "e745b7"));
        sb.append(b());
        sb.append(ijiami_1011.s.s.s.d(new byte[]{68, 60, 125, 5, 95, 71, 7, 4, 81, 68, 66, Ascii.DC4, 6, 68, 10, 68, Ascii.SYN}, "c60d12"));
        sb.append(Build.MANUFACTURER);
        sb.append(ijiami_1011.s.s.s.d(new byte[]{Ascii.US, 60, 36, 70, 7, 86, 5, 95, Ascii.DC2, Ascii.ETB}, "86f4f8"));
        sb.append(Build.BRAND);
        sb.append(ijiami_1011.s.s.s.d(new byte[]{Ascii.ETB, 62, Byte.MAX_VALUE, 92, 87, 87, 13, 95, Ascii.DC2, Ascii.ETB}, "042332"));
        sb.append(Build.MODEL);
        sb.append(ijiami_1011.s.s.s.d(new byte[]{65, 56, 122, 76, 91, 95, 5, 69, 84, 89, 89, 1, 3, SignedBytes.MAX_POWER_OF_TWO, 72, 75, 91, 93, Ascii.NAK, 95, Ascii.DC2, Ascii.ETB}, "f28923"));
        sb.append(Build.FINGERPRINT);
        sb.append(ijiami_1011.s.s.s.d(new byte[]{70, 51}, "a9a930"));
        return sb.toString();
    }

    private static void a(int i2, StringBuilder sb, String str, int i3, char c2) {
        BufferedReader bufferedReader;
        String num = Integer.toString(i2);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(PPSLabelView.Code);
        sb2.append(num);
        sb2.append(PPSLabelView.Code);
        ArrayList arrayList = new ArrayList();
        arrayList.add(ijiami_1011.s.s.s.d(new byte[]{Ascii.CAN, 70, Ascii.ESC, 75, Ascii.NAK, 83, 12, 74, 80, 89, 89, 73, 91, 90, 5, 91, 0, 66}, "75b8a6"));
        arrayList.add(ijiami_1011.s.s.s.d(new byte[]{Ascii.RS, 84}, "367aea"));
        arrayList.add(str);
        arrayList.add(ijiami_1011.s.s.s.d(new byte[]{Ascii.DC4, 86}, "9218ae"));
        arrayList.add(ijiami_1011.s.s.s.d(new byte[]{76, 69}, "a36931"));
        arrayList.add(ijiami_1011.s.s.s.d(new byte[]{17, 13, 70, 83, 87, 1, Ascii.NAK, 12, 95, 85}, "ee466e"));
        arrayList.add(ijiami_1011.s.s.s.d(new byte[]{Ascii.RS, 69}, "319c63"));
        arrayList.add(Integer.toString(i3));
        arrayList.add(ijiami_1011.s.s.s.d(new byte[]{Ascii.DC4, Ascii.FS, 68, 12, 87}, "914e39"));
        arrayList.add(num);
        arrayList.add(ijiami_1011.s.s.s.d(new byte[]{Ascii.RS, 88}, "4bad29") + c2);
        Object[] array = arrayList.toArray();
        sb.append(ijiami_1011.s.s.s.d(new byte[]{75, Ascii.ESC, Ascii.NAK, 26, 78, Ascii.GS, 76, 72, Ascii.US, 16, 67, 7, 15, 90, Ascii.CAN, 82, 13, 84, 65, 10, 84, 16, 91, 9, 1, Ascii.SYN}, "f687c0"));
        sb.append(str);
        sb.append(ijiami_1011.s.s.s.d(new byte[]{Ascii.EM, 17}, "999300"));
        sb.append(TextUtils.join(PPSLabelView.Code, array));
        sb.append(ijiami_1011.s.s.s.d(new byte[]{Ascii.EM, 59}, "01a942"));
        BufferedReader bufferedReader2 = null;
        try {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(new ProcessBuilder(new String[0]).command(arrayList).start().getInputStream()));
            } catch (Exception e2) {
                e = e2;
            }
            while (true) {
                try {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine != null) {
                            sb.append(readLine);
                            sb.append("\n");
                        }
                    } catch (Exception e3) {
                        e = e3;
                        bufferedReader2 = bufferedReader;
                        p.b(c, ijiami_1011.s.s.s.d(new byte[]{37, 66, 89, Ascii.ETB, 88, 49, Ascii.NAK, 12, 94, 16, 69, 19, 8, 16, 84, 11, 87, 7, 0, 17, Ascii.DC2, 83, 88, 11, 11, 81, 86, 0, 16, 2, 0, 12, 94, 85, 83}, "f08d0d"), e);
                        if (bufferedReader2 != null) {
                            bufferedReader = bufferedReader2;
                            bufferedReader.close();
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader2 = bufferedReader;
                        if (bufferedReader2 != null) {
                            try {
                                bufferedReader2.close();
                            } catch (IOException unused) {
                            }
                        }
                        throw th;
                    }
                    bufferedReader.close();
                    return;
                } catch (IOException unused2) {
                    return;
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static boolean a() {
        try {
            for (String str : m) {
                if (new File(str).exists()) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }
}
