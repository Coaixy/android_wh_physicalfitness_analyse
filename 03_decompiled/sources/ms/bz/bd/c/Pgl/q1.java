package ms.bz.bd.c.Pgl;

import android.text.TextUtils;
import android.view.Display;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.io.encoding.Base64;
import okio.Utf8;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public final class q1 {
    private static q1 st;
    private String dm;
    private int eb = 1;
    private long ix;
    private long k;
    private long l;
    private String lg;
    private boolean m;
    private String mi;
    private long re;

    private q1() {
    }

    public static String ix(Display[] displayArr) {
        try {
            StringBuilder sb = new StringBuilder();
            for (Display display : displayArr) {
                StringBuilder sb2 = new StringBuilder();
                Object st2 = st(display, (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "fbb0ac", new byte[]{122, 68, Ascii.CAN, 87, 78, 120, 100, 90, 26, 110, 113, 111}));
                sb2.append(st(st2, (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "f42403", new byte[]{120, 33, 79, 69, Ascii.GS, Ascii.DC4, 100, Ascii.SYN, 104, 101, 112, 51, 111, 65, 2, 33})));
                sb2.append((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "998e4c", new byte[]{100}));
                sb2.append(st(st2, (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "9b3c3e", new byte[]{46, 108, 65, 16, Ascii.US})));
                sb2.append((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "0740f6", new byte[]{109}));
                sb2.append(st(st2, (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "de4d23", new byte[]{123, 102, 74, Ascii.NAK})));
                sb2.append((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "6e7e5e", new byte[]{107}));
                sb2.append(st(st2, (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "ce6dea", new byte[]{102, 126, 85, Ascii.NAK})));
                if (!sb.toString().contains(sb2.toString())) {
                    if (sb.length() > 0) {
                        sb.append((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "d3b45b", new byte[]{46}));
                    }
                    sb.append((CharSequence) sb2);
                }
            }
            if (sb.length() > 0) {
                return sb.toString();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static Object st(Object obj, String str) {
        Field field;
        try {
            Method declaredMethod = Class.class.getDeclaredMethod((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "bd8d6e", new byte[]{116, 99, 95, 52, 12, 113, 109, 68, 123, 49, 119, SignedBytes.MAX_POWER_OF_TWO, 66, Ascii.NAK, 5, 118}), String.class);
            if (declaredMethod == null || (field = (Field) declaredMethod.invoke(obj.getClass(), str)) == null) {
                return null;
            }
            field.setAccessible(true);
            return field.get(obj);
        } catch (Throwable unused) {
            return null;
        }
    }

    public final boolean k() {
        return this.ix > 0 || this.l > 0 || this.re > 0;
    }

    public final JSONObject l() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "315e4f", new byte[]{35, 39}), this.ix);
            jSONObject.put((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "12d1e2", new byte[]{50, 36}), this.l);
            jSONObject.put((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "f6de21", new byte[]{115, 57}), this.eb);
            jSONObject.put((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "01d3d1", new byte[]{37, 39}), this.re);
            jSONObject.put((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "1d94a2", new byte[]{35, 103, 78}), this.m ? 1 : 0);
            jSONObject.put((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "596875", new byte[]{41, Utf8.REPLACEMENT_BYTE}), this.mi);
            if (!TextUtils.isEmpty(this.dm)) {
                jSONObject.put((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "6e2e84", new byte[]{55, 108}), this.dm);
            }
            if (!TextUtils.isEmpty(this.lg)) {
                jSONObject.put((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "861d89", new byte[]{45, Base64.padSymbol}), this.lg);
            }
            this.k = System.currentTimeMillis();
            jSONObject.put((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "881a67", new byte[]{42, 46}), this.k / 1000);
            if (jSONObject.length() > 0) {
                return jSONObject;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String st(Display[] displayArr) {
        try {
            StringBuilder sb = new StringBuilder();
            for (Display display : displayArr) {
                Object st2 = st(display, (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "c92e80", new byte[]{Byte.MAX_VALUE, Ascii.DC4, 86, Ascii.US, 2, 53, 80, Ascii.EM, 96, 62, 115, 60, 68, Utf8.REPLACEMENT_BYTE, 6, 42, 101}));
                if (st2 != null && !sb.toString().contains(st2.toString())) {
                    sb.append(st2);
                    sb.append((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "a8f663", new byte[]{43}));
                }
            }
            if (sb.length() > 0) {
                return sb.toString();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final void ix() {
        this.m = true;
    }

    public static q1 st() {
        if (st == null) {
            st = new q1();
        }
        return st;
    }

    public final void ix(long j) {
        this.l = j;
        this.mi = (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "0c789b", new byte[]{51, 100, 73, 67, 16, 112});
    }

    public final void ix(String str) {
        this.lg = str;
    }

    public final void st(int i) {
        if (this.eb != i) {
            this.re = System.currentTimeMillis() / 1000;
        }
        this.eb = i;
    }

    public final void st(long j) {
        this.ix = j;
        this.mi = (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "4a97c0", new byte[]{36, 103, 78});
    }

    public final void st(String str) {
        this.dm = str;
    }
}
