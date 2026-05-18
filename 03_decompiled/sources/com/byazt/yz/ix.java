package com.byazt.yz;

import android.text.TextUtils;
import com.byazt.ku.dm;
import com.byazt.oeb.TTEncryptUtils;
import com.byazt.xe.m;
import com.efs.sdk.base.Constants;
import com.igexin.push.g.s;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.zip.Deflater;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1783, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static l ix = null;
    public static boolean st = false;

    /* renamed from: com.byazt.yz.ix$ix, reason: collision with other inner class name */
    public enum EnumC0325ix {
        NONE(0),
        MOBILE(1),
        MOBILE_2G(2),
        MOBILE_3G(3),
        WIFI(4),
        MOBILE_4G(5);

        public final int mi;

        EnumC0325ix(int i) {
            this.mi = i;
        }
    }

    public enum st {
        NONE(0),
        GZIP(1),
        DEFLATER(2);

        public final int k;

        st(int i) {
            this.k = i;
        }
    }

    public static boolean ix() {
        return true;
    }

    private static re l(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return new re(203);
        }
        String str = new String(bArr, Charset.forName(s.b));
        try {
            JSONObject jSONObject = new JSONObject(str);
            return jSONObject.length() > 0 ? new re(0, jSONObject) : new re(204, str);
        } catch (JSONException unused) {
            return new re(204, str);
        }
    }

    public static boolean st() {
        return true;
    }

    private static byte[] ix(byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        try {
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            try {
                m.ix(th);
                gZIPOutputStream.close();
                return null;
            } catch (Throwable th2) {
                gZIPOutputStream.close();
                throw th2;
            }
        }
    }

    public static re st(long j, String str, byte[] bArr, st stVar, String str2, boolean z) throws IOException {
        String str3;
        if (str == null) {
            return new re(201);
        }
        if (bArr == null) {
            bArr = new byte[0];
        }
        int length = bArr.length;
        if (st.GZIP == stVar && length > 128) {
            bArr = ix(bArr);
            str3 = Constants.CP_GZIP;
        } else if (st.DEFLATER != stVar || length <= 128) {
            str3 = null;
        } else {
            bArr = st(bArr);
            str3 = "deflate";
        }
        String str4 = str3;
        byte[] bArr2 = bArr;
        if (bArr2 == null) {
            return new re(202);
        }
        if (!z) {
            return st(str, bArr2, str2, str4, "POST", true, false);
        }
        byte[] a2 = TTEncryptUtils.a(bArr2, bArr2.length);
        if (a2 != null) {
            if (TextUtils.isEmpty(new URL(str).getQuery())) {
                if (!str.endsWith("?")) {
                    str = str + "?";
                }
            } else if (!str.endsWith("&")) {
                str = str + "&";
            }
            str = str + "encrypt=true";
            str2 = "application/octet-stream;tt-data=a";
            bArr2 = a2;
        }
        return st(str, bArr2, str2, str4, "POST", true, true);
    }

    public static String ix(Map map) {
        return dm.eb().l();
    }

    private static byte[] st(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        Deflater deflater = new Deflater();
        deflater.setInput(bArr);
        deflater.finish();
        byte[] bArr2 = new byte[8192];
        while (!deflater.finished()) {
            byteArrayOutputStream.write(bArr2, 0, deflater.deflate(bArr2));
        }
        deflater.end();
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x010a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.byazt.yz.re st(java.lang.String r5, byte[] r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, boolean r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.yz.ix.st(java.lang.String, byte[], java.lang.String, java.lang.String, java.lang.String, boolean, boolean):com.byazt.yz.re");
    }

    public static re st(String str, String str2) {
        return st(str, str2, st());
    }

    public static String st(Map map) {
        return dm.eb().ix();
    }

    public static re st(eb ebVar) {
        if (ebVar == null) {
            return new re(201);
        }
        try {
            return st(2097152L, ebVar.st(), ebVar.l(), st.GZIP, "application/json; charset=utf-8", ebVar.ix());
        } catch (Throwable th) {
            m.ix(th);
            return new re(207, th);
        }
    }

    public static re st(String str, String str2, boolean z) {
        try {
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                return st(2097152L, str, str2.getBytes(), st.GZIP, "application/json; charset=utf-8", z);
            }
            return new re(201);
        } catch (Throwable th) {
            m.ix(th);
            return new re(207, th);
        }
    }

    private static byte[] st(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int read = inputStream.read(bArr);
            if (-1 != read) {
                byteArrayOutputStream.write(bArr, 0, read);
            } else {
                inputStream.close();
                try {
                    return byteArrayOutputStream.toByteArray();
                } finally {
                    com.byazt.xe.re.st(byteArrayOutputStream);
                }
            }
        }
    }
}
