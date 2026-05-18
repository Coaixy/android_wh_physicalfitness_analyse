package com.xiaomi.onetrack.g;

import android.text.TextUtils;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.d.d;
import com.xiaomi.onetrack.d.f;
import com.xiaomi.onetrack.util.m;
import com.xiaomi.onetrack.util.p;
import ijiami_1011.s.s.s;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public static final int f11969a = 10000;
    public static final int b = 15000;
    private static final int o = 3;
    private static String h = s.d(new byte[]{120, Ascii.NAK, 66, 69, 100, SignedBytes.MAX_POWER_OF_TWO, 8, 9}, "0a6514");
    private static final String i = s.d(new byte[]{126, 115, 53}, "96aed7");
    private static final String j = s.d(new byte[]{102, Byte.MAX_VALUE, 99, 54}, "600bc9");
    private static final String k = s.d(new byte[]{66}, "d4ff41");
    private static final String l = s.d(new byte[]{92}, "a56a38");
    private static final String m = s.d(new byte[]{51, 109, 34, Ascii.EM, 10}, "f9d42e");
    private static final String n = s.d(new byte[]{94, 92, 16, 11, 57, Ascii.NAK, 5, 14, 81, 95, 89, 0, 90, 82, 58, 8, 7, 0, 4, 15, 19, 112, Ascii.DC4, 79, Ascii.ESC, Ascii.US, 0, 34, 71, 69}, "35ebff");
    public static final String c = s.d(new byte[]{123, 99, 58, 48, 43, 38}, "47ecbb");
    public static final String d = s.d(new byte[]{121, 96, 111, Ascii.ETB, Ascii.DC2}, "640cab");
    public static final String e = s.d(new byte[]{42, 100, 105, 94, 3, 66}, "e060f6");
    public static final String f = s.d(new byte[]{41, 100, 58, Ascii.NAK, 7, 95, 5, 0, SignedBytes.MAX_POWER_OF_TWO}, "f0efb1");
    public static final String g = s.d(new byte[]{123, 97, 109, Ascii.DC2, 67, 91, Ascii.NAK, 10, 81, 95, 91}, "452b14");

    private b() {
    }

    public static String a(String str) {
        return a(str, null, false);
    }

    public static String b(String str, Map<String, String> map) {
        return b(str, map, true);
    }

    private static String a(String str, String str2, Map<String, String> map, boolean z) {
        String a2;
        OutputStream outputStream;
        InputStream inputStream;
        HttpURLConnection httpURLConnection;
        String str3;
        HttpURLConnection httpURLConnection2 = null;
        if (map == null) {
            a2 = null;
        } else {
            try {
                a2 = a(map, z);
            } catch (Exception e2) {
                e = e2;
                outputStream = null;
                inputStream = null;
                httpURLConnection = null;
                p.b(h, s.d(new byte[]{46, 76, Ascii.NAK, Ascii.SYN, 98, Ascii.DC2, 8, 9, 65, 16, 103, 41, 53, 108, 65, -126, -113, -20, -123, -39, -110, -43, -117, -28, -125, Byte.MIN_VALUE, -39}, "f8af7f"), e);
                m.a(inputStream);
                m.a(outputStream);
                m.a(httpURLConnection);
                return null;
            } catch (Throwable th) {
                th = th;
                outputStream = null;
                inputStream = null;
                m.a(inputStream);
                m.a(outputStream);
                m.a(httpURLConnection2);
                throw th;
            }
        }
        String str4 = i;
        if (!str4.equals(str) || a2 == null) {
            str3 = str2;
        } else {
            str3 = str2 + s.d(new byte[]{9, 69}, "6e5cf5") + a2;
        }
        httpURLConnection = (HttpURLConnection) new URL(str3).openConnection();
        try {
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(b);
            try {
                try {
                    if (str4.equals(str)) {
                        httpURLConnection.setRequestMethod(str4);
                    } else {
                        String str5 = j;
                        if (str5.equals(str) && a2 != null) {
                            httpURLConnection.setRequestMethod(str5);
                            httpURLConnection.setRequestProperty(s.d(new byte[]{112, 94, 93, 69, 80, 88, Ascii.NAK, 72, 102, 73, 71, 3}, "313156"), s.d(new byte[]{7, 70, 71, 10, 90, 2, 0, 17, 91, 95, 89, 73, Ascii.RS, Ascii.ESC, SignedBytes.MAX_POWER_OF_TWO, 17, 68, 76, 7, 10, SignedBytes.MAX_POWER_OF_TWO, 93, 26, 19, Ascii.DC4, 90, 82, 8, 80, 14, 5, 0, 86}, "f67f3a"));
                            httpURLConnection.setDoOutput(true);
                            byte[] bytes = a2.getBytes(m);
                            outputStream = httpURLConnection.getOutputStream();
                            try {
                                outputStream.write(bytes, 0, bytes.length);
                                outputStream.flush();
                                int responseCode = httpURLConnection.getResponseCode();
                                inputStream = httpURLConnection.getInputStream();
                                byte[] b2 = m.b(inputStream);
                                p.a(h, String.format(s.d(new byte[]{125, 68, 65, Ascii.NAK, 49, 77, 8, 9, 65, 16, 103, 41, 102, 100, Ascii.NAK, -127, -36, -77, -123, -39, -110, -42, ByteSourceJsonBootstrapper.UTF8_BOM_3, -10, -48, -70, -86, 69, 17, 75, 13, 95, Ascii.DC2, Ascii.NAK, 68, 74, Ascii.NAK, 83, 90, 1, 1, 3, 65, SignedBytes.MAX_POWER_OF_TWO, 65}, "505ed9"), str2, Integer.valueOf(responseCode)));
                                String str6 = new String(b2, m);
                                m.a(inputStream);
                                m.a(outputStream);
                                m.a(httpURLConnection);
                                return str6;
                            } catch (Exception e3) {
                                e = e3;
                                inputStream = null;
                                p.b(h, s.d(new byte[]{46, 76, Ascii.NAK, Ascii.SYN, 98, Ascii.DC2, 8, 9, 65, 16, 103, 41, 53, 108, 65, -126, -113, -20, -123, -39, -110, -43, -117, -28, -125, Byte.MIN_VALUE, -39}, "f8af7f"), e);
                                m.a(inputStream);
                                m.a(outputStream);
                                m.a(httpURLConnection);
                                return null;
                            } catch (Throwable th2) {
                                th = th2;
                                inputStream = null;
                                httpURLConnection2 = httpURLConnection;
                                m.a(inputStream);
                                m.a(outputStream);
                                m.a(httpURLConnection2);
                                throw th;
                            }
                        }
                    }
                    byte[] b22 = m.b(inputStream);
                    p.a(h, String.format(s.d(new byte[]{125, 68, 65, Ascii.NAK, 49, 77, 8, 9, 65, 16, 103, 41, 102, 100, Ascii.NAK, -127, -36, -77, -123, -39, -110, -42, ByteSourceJsonBootstrapper.UTF8_BOM_3, -10, -48, -70, -86, 69, 17, 75, 13, 95, Ascii.DC2, Ascii.NAK, 68, 74, Ascii.NAK, 83, 90, 1, 1, 3, 65, SignedBytes.MAX_POWER_OF_TWO, 65}, "505ed9"), str2, Integer.valueOf(responseCode)));
                    String str62 = new String(b22, m);
                    m.a(inputStream);
                    m.a(outputStream);
                    m.a(httpURLConnection);
                    return str62;
                } catch (Exception e4) {
                    e = e4;
                    p.b(h, s.d(new byte[]{46, 76, Ascii.NAK, Ascii.SYN, 98, Ascii.DC2, 8, 9, 65, 16, 103, 41, 53, 108, 65, -126, -113, -20, -123, -39, -110, -43, -117, -28, -125, Byte.MIN_VALUE, -39}, "f8af7f"), e);
                    m.a(inputStream);
                    m.a(outputStream);
                    m.a(httpURLConnection);
                    return null;
                }
            } catch (Throwable th3) {
                th = th3;
                httpURLConnection2 = httpURLConnection;
                m.a(inputStream);
                m.a(outputStream);
                m.a(httpURLConnection2);
                throw th;
            }
            outputStream = null;
            int responseCode2 = httpURLConnection.getResponseCode();
            inputStream = httpURLConnection.getInputStream();
        } catch (Exception e5) {
            e = e5;
            outputStream = null;
            inputStream = null;
        } catch (Throwable th4) {
            th = th4;
            outputStream = null;
            inputStream = null;
        }
    }

    public static String b(String str, Map<String, String> map, boolean z) {
        return a(j, str, map, z);
    }

    public static String a(String str, Map<String, String> map) {
        return a(str, map, true);
    }

    public static boolean b(String str) {
        HttpURLConnection httpURLConnection;
        int responseCode;
        if (TextUtils.isEmpty(str)) {
            p.a(h, s.d(new byte[]{5, 14, 115, 6, SignedBytes.MAX_POWER_OF_TWO, 116, 5, 40, 93, 94, 94, Ascii.DC2, 14, 19, Ascii.DC4, 7, 86, 96, 19, 9, Ascii.DC2, 89, 68, 70, 15, Ascii.DC4, 88, 15}, "aa4c45"));
            return true;
        }
        HttpURLConnection httpURLConnection2 = null;
        int i2 = 0;
        int i3 = 0;
        while (i2 < 3) {
            try {
                try {
                    try {
                        if (i3 / 100 == 3) {
                            i2++;
                            str = httpURLConnection2.getHeaderField(s.d(new byte[]{45, 11, 81, 84, SignedBytes.MAX_POWER_OF_TWO, 8, 14, 11}, "ad254a"));
                            p.a(h, s.d(new byte[]{70, 6, 82, 80, 66, 3, 2, 17, Ascii.DC2, 69, 69, 10, Ascii.DC4, 10, 69, 3}, "4c690f") + str);
                        }
                        httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (ProtocolException e2) {
                    e = e2;
                } catch (Exception e3) {
                    e = e3;
                }
            } catch (Exception unused) {
            }
            try {
                httpURLConnection.setInstanceFollowRedirects(false);
                httpURLConnection.setRequestMethod(i);
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setReadTimeout(b);
                responseCode = httpURLConnection.getResponseCode();
                p.a(h, s.d(new byte[]{120, 80, Byte.MAX_VALUE, 89, 91, 94, Ascii.NAK, 10, SignedBytes.MAX_POWER_OF_TWO, 16, 80, 3, 77, Ascii.DC4, -38, -103, -126, -47, -48, -25, 71, 66, 91, 92}, "942657") + str + s.d(new byte[]{105, 49, 0, Ascii.NAK, 65, 86, 15, Ascii.SYN, 87, 115, 88, 2, 83, -116, -39, -4}, "6cef19") + responseCode);
            } catch (ProtocolException e4) {
                e = e4;
                httpURLConnection2 = httpURLConnection;
                if (TextUtils.isEmpty(e.getMessage()) && e.getMessage().contains(s.d(new byte[]{84, 2, 6, 68, 122, 124}, "f26d57"))) {
                    p.a(h, s.d(new byte[]{17, 84, 69, Ascii.DC2, 12, 94, Ascii.DC2, 0, Ascii.DC2, 83, 88, 2, 6, 17, 95, 17, 67, 2, 81, 85, Ascii.RS, 16, 85, 19, 4, 17, 69, Ascii.SYN, 2, 68, Ascii.DC4, Ascii.SYN, Ascii.DC2, 92, 94, 8, 6, 17, 95, 17, 67, 89, 15, 19, 83, 92, 94, 2, 77}, "c16bc0"));
                    try {
                        m.a(httpURLConnection2);
                    } catch (Exception unused2) {
                    }
                    return true;
                }
                httpURLConnection = httpURLConnection2;
                m.a(httpURLConnection);
                return false;
            } catch (Exception e5) {
                e = e5;
                httpURLConnection2 = httpURLConnection;
                p.b(h, s.d(new byte[]{42, 76, Ascii.NAK, 71, 103, Ascii.NAK, 8, 9, 65, 16, 83, 9, 37, 93, Ascii.NAK, 118, 86, 44, 14, 11, 91, 68, 88, Ascii.DC4, 66, -36, -39, -67, -42, -35, -63, Byte.MIN_VALUE, -114, -78, -46, -34, -38, 2}, "b8a72a") + e.getMessage());
                m.a(httpURLConnection2);
                return false;
            } catch (Throwable th2) {
                th = th2;
                httpURLConnection2 = httpURLConnection;
                try {
                    m.a(httpURLConnection2);
                } catch (Exception unused3) {
                }
                throw th;
            }
            if (responseCode / 100 != 5 && responseCode / 100 != 3) {
                try {
                    m.a(httpURLConnection);
                } catch (Exception unused4) {
                }
                return true;
            }
            if (responseCode / 100 != 3) {
                m.a(httpURLConnection);
                return false;
            }
            i3 = responseCode;
            httpURLConnection2 = httpURLConnection;
        }
        p.a(h, s.d(new byte[]{74, 82, 86, 10, SignedBytes.MAX_POWER_OF_TWO, 0, 2, 17, 113, 95, 66, 8, 76, Ascii.ETB, 12, 94, Ascii.DC2, 86, 77, 69, SignedBytes.MAX_POWER_OF_TWO, 85, 67, 19, 74, 89, Ascii.DC2, Ascii.ETB, SignedBytes.MAX_POWER_OF_TWO, 16, 4}, "872c2e"));
        try {
            m.a(httpURLConnection2);
        } catch (Exception unused5) {
        }
        return true;
    }

    public static String a(String str, Map<String, String> map, boolean z) {
        return a(i, str, map, z);
    }

    public static String a(String str, byte[] bArr) {
        OutputStream outputStream;
        InputStream inputStream;
        HttpURLConnection httpURLConnection;
        p.a(h, s.d(new byte[]{87, 13, 104, 9, 65, 16, 65, 16, SignedBytes.MAX_POWER_OF_TWO, 92, 10}, "3b8f2d") + str + s.d(new byte[]{Ascii.CAN, 16, 14, 83, 87, 4}, "40b699") + bArr.length);
        HttpURLConnection httpURLConnection2 = null;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setReadTimeout(b);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setRequestMethod(j);
                httpURLConnection.setRequestProperty(s.d(new byte[]{115, 9, 88, Ascii.SYN, 83, 89, Ascii.NAK, 72, 102, 73, 71, 3}, "0f6b67"), s.d(new byte[]{83, 69, 73, 9, 95, 83, 0, 17, 91, 95, 89, 73, 93, 86, 77, 0, 66, Ascii.GS, Ascii.DC2, 17, SignedBytes.MAX_POWER_OF_TWO, 85, 86, 11}, "259e60"));
                String str2 = f.a().b()[1];
                httpURLConnection.setRequestProperty(c, str2);
                httpURLConnection.setRequestProperty(d, Long.toString(System.currentTimeMillis()));
                httpURLConnection.setRequestProperty(e, c.a(com.xiaomi.onetrack.f.a.b()).toString());
                httpURLConnection.setRequestProperty(f, com.xiaomi.onetrack.f.a.e());
                httpURLConnection.setRequestProperty(g, s.d(new byte[]{3, 75, 2}, "0e2219"));
                p.a(h, s.d(new byte[]{74, 95, 84, 9}, "9603d2") + str2);
                outputStream = httpURLConnection.getOutputStream();
                try {
                    outputStream.write(bArr, 0, bArr.length);
                    outputStream.flush();
                    int responseCode = httpURLConnection.getResponseCode();
                    inputStream = httpURLConnection.getInputStream();
                    try {
                        try {
                            byte[] b2 = m.b(inputStream);
                            p.a(h, String.format(s.d(new byte[]{121, Ascii.ETB, 17, 70, 109, 65, 8, 9, 65, 16, 103, 41, 98, 55, 69, -46, Byte.MIN_VALUE, ByteSourceJsonBootstrapper.UTF8_BOM_3, -123, -39, -110, -42, ByteSourceJsonBootstrapper.UTF8_BOM_3, -10, -44, -23, -6, Ascii.SYN, 77, 71, 13, 95, Ascii.DC2, Ascii.NAK, 68, 74, 17, 0, 10, 82, 93, 15, 65, SignedBytes.MAX_POWER_OF_TWO, 65}, "1ce685"), str, Integer.valueOf(responseCode)));
                            String str3 = new String(b2, m);
                            m.a(inputStream);
                            m.a(outputStream);
                            m.a(httpURLConnection);
                            return str3;
                        } catch (IOException e2) {
                            e = e2;
                            p.b(h, String.format(s.d(new byte[]{121, 68, 17, 70, 48, 65, 8, 9, 65, 16, 103, 41, 98, 100, 69, -46, -35, ByteSourceJsonBootstrapper.UTF8_BOM_3, -123, -39, -110, -43, -109, -41, -39, -124, -64, 26, 69, SignedBytes.MAX_POWER_OF_TWO, 19, 9, 8, 16, Ascii.DC2, Ascii.NAK, Ascii.GS, 16, 0, 68, Ascii.ETB, 90, 19, 95, Ascii.DC2, Ascii.NAK, 68}, "10e6e5"), str, e.getMessage()));
                            m.a(inputStream);
                            m.a(outputStream);
                            m.a(httpURLConnection);
                            return null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        httpURLConnection2 = httpURLConnection;
                        m.a(inputStream);
                        m.a(outputStream);
                        m.a(httpURLConnection2);
                        throw th;
                    }
                } catch (IOException e3) {
                    e = e3;
                    inputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = null;
                    httpURLConnection2 = httpURLConnection;
                    m.a(inputStream);
                    m.a(outputStream);
                    m.a(httpURLConnection2);
                    throw th;
                }
            } catch (IOException e4) {
                e = e4;
                outputStream = null;
                inputStream = null;
            } catch (Throwable th3) {
                th = th3;
                outputStream = null;
                inputStream = null;
            }
        } catch (IOException e5) {
            e = e5;
            outputStream = null;
            inputStream = null;
            httpURLConnection = null;
        } catch (Throwable th4) {
            th = th4;
            outputStream = null;
            inputStream = null;
            m.a(inputStream);
            m.a(outputStream);
            m.a(httpURLConnection2);
            throw th;
        }
    }

    public static String a(Map<String, String> map) {
        StringBuilder sb = new StringBuilder();
        if (map != null) {
            ArrayList arrayList = new ArrayList(map.keySet());
            Collections.sort(arrayList);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!TextUtils.isEmpty(str)) {
                    sb.append(str);
                    sb.append(map.get(str));
                }
            }
        }
        sb.append(n);
        return d.c(sb.toString());
    }

    private static String a(Map<String, String> map, boolean z) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            try {
                if (!TextUtils.isEmpty(entry.getKey())) {
                    if (sb.length() > 0) {
                        sb.append(k);
                    }
                    String key = entry.getKey();
                    String str = m;
                    sb.append(URLEncoder.encode(key, str));
                    sb.append(l);
                    sb.append(URLEncoder.encode(entry.getValue() == null ? s.d(new byte[]{90, 69, 85, 10}, "409f0a") : entry.getValue(), str));
                }
            } catch (UnsupportedEncodingException unused) {
                p.b(h, s.d(new byte[]{5, 13, 68, 93, 3, Ascii.DC2, 65, Ascii.NAK, 83, 66, 86, 11, 16, 66, 80, 81, 11, 10, 4, 1}, "cb60bf"));
            }
        }
        if (z) {
            String a2 = a(map);
            if (sb.length() > 0) {
                sb.append(k);
            }
            String d2 = s.d(new byte[]{Ascii.DC2, 13, 85, 10}, "ad2db8");
            String str2 = m;
            sb.append(URLEncoder.encode(d2, str2));
            sb.append(l);
            sb.append(URLEncoder.encode(a2, str2));
        }
        return sb.toString();
    }
}
