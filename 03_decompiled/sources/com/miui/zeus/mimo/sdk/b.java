package com.miui.zeus.mimo.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.LinearLayout;
import androidx.core.view.MotionEventCompat;
import com.autonavi.amap.mapcore.AMapEngineUtils;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.auth.aidl.ICheckListener;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.g4;
import com.miui.zeus.mimo.sdk.server.MimoAdServer;
import com.miui.zeus.mimo.sdk.track.info.AdEvent;
import com.miui.zeus.mimo.sdk.utils.MimoSdkInitHolder;
import com.miui.zeus.mimo.sdk.view.component.AdMarkICP;
import com.miui.zeus.mimo.sdk.view.component.BrandICP;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.io.encoding.Base64;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public static Class<? extends i> f6629a;
    public static u8 b;

    public static int a(g6 g6Var) {
        if (g6Var != null) {
            return a(g6Var.i, ijiami_1011.s.s.s.d(new byte[]{49, 88, 85, 83, 83}, "b0486e")) ? 2 : 5;
        }
        return 0;
    }

    public static float b(View view) {
        if (view == null) {
            return 0.0f;
        }
        try {
            float alpha = view.getAlpha();
            int i = 0;
            while (view.getParent() != null && i <= 5 && (view.getParent() instanceof View)) {
                view = (View) view.getParent();
                alpha = Math.min(alpha, view.getAlpha());
                i++;
                if (alpha == 0.0f) {
                    break;
                }
            }
            return alpha;
        } catch (Exception e) {
            e.printStackTrace();
            return 1.0f;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.miui.zeus.mimo.sdk.i c(android.content.Context r4) {
        /*
            r0 = 28
            java.lang.Class<? extends com.miui.zeus.mimo.sdk.i> r1 = com.miui.zeus.mimo.sdk.b.f6629a
            if (r1 == 0) goto L34
            java.lang.Object r1 = r1.newInstance()     // Catch: java.lang.Exception -> Ld
            com.miui.zeus.mimo.sdk.i r1 = (com.miui.zeus.mimo.sdk.i) r1     // Catch: java.lang.Exception -> Ld
            goto L35
        Ld:
            r1 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            byte[] r0 = new byte[r0]
            r0 = {x0048: FILL_ARRAY_DATA , data: [8, 87, 81, 22, 16, 64, 13, 4, 75, 85, 69, 70, 8, 87, 75, 22, 81, 94, 2, 0, 18, 85, 69, 20, 14, 75, 2, 66} // fill-array
            java.lang.String r3 = "a98b00"
            java.lang.String r0 = ijiami_1011.s.s.s.d(r0, r3)
            r2.append(r0)
            java.lang.String r0 = r1.getMessage()
            r2.append(r0)
            r0 = 17
            byte[] r0 = new byte[r0]
            r0 = {x005a: FILL_ARRAY_DATA , data: [107, 80, 20, 18, 96, 93, 0, 28, 87, 66, 113, 7, 82, 65, 14, 19, 73} // fill-array
            java.lang.String r1 = "15aa01"
            ijiami_1011.s.s.s.d(r0, r1)
        L34:
            r1 = 0
        L35:
            if (r1 != 0) goto L3c
            com.miui.zeus.mimo.sdk.j r1 = new com.miui.zeus.mimo.sdk.j
            r1.<init>()
        L3c:
            boolean r0 = r1 instanceof com.miui.zeus.mimo.sdk.g
            if (r0 == 0) goto L46
            r0 = r1
            com.miui.zeus.mimo.sdk.g r0 = (com.miui.zeus.mimo.sdk.g) r0
            r0.setContext(r4)
        L46:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miui.zeus.mimo.sdk.b.c(android.content.Context):com.miui.zeus.mimo.sdk.i");
    }

    public static int d(String str) {
        try {
            return Integer.parseInt(str) + AMapEngineUtils.MIN_LONGITUDE_DEGREE;
        } catch (Exception unused) {
            return -999;
        }
    }

    public static int e(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(str, options);
                return options.outWidth > options.outHeight ? 1 : 0;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return -1;
    }

    public static int f(String str) {
        try {
            return (int) (Float.parseFloat(str) * 100.0f);
        } catch (Exception unused) {
            return -999;
        }
    }

    public static boolean g(String str) {
        return str == null || str.length() == 0;
    }

    public static boolean h(String str) {
        return !g(str);
    }

    public static Set<String> i(String str) {
        HashSet hashSet = new HashSet();
        Matcher matcher = Pattern.compile(ijiami_1011.s.s.s.d(new byte[]{Ascii.ETB, 82, 74, 100, 69, 79, 5, 4, 70, 81, 107, Ascii.NAK, 75, 14, 100, 75, Ascii.FS, 76, Base64.padSymbol, Ascii.RS, Ascii.FS, 26, 8, 58, Ascii.FS, 26, 3}, "a3886d")).matcher(str);
        while (matcher.find()) {
            String group = matcher.group(1);
            HashSet hashSet2 = new HashSet();
            try {
                JSONObject jSONObject = new JSONObject(group);
                if (jSONObject.has(ijiami_1011.s.s.s.d(new byte[]{92, 91, 91, 93, 99, 67, 13}, "584361"))) {
                    hashSet2.add(jSONObject.optString(ijiami_1011.s.s.s.d(new byte[]{91, 83, 13, 12, 51, 65, 13}, "20bbf3")));
                }
                if (jSONObject.has(ijiami_1011.s.s.s.d(new byte[]{11, 94, 83, 109, 68, 91, Ascii.DC2}, "b34867"))) {
                    JSONArray optJSONArray = jSONObject.optJSONArray(ijiami_1011.s.s.s.d(new byte[]{81, 9, 84, 103, 17, 8, Ascii.DC2}, "8d32cd"));
                    for (int i = 0; i < optJSONArray.length(); i++) {
                        hashSet2.add(optJSONArray.optString(i));
                    }
                }
                if (jSONObject.has(ijiami_1011.s.s.s.d(new byte[]{5, Ascii.NAK, 71, 97, 65, 88, 19, 0, 100, 89, 83, 3, 11}, "de7257"))) {
                    JSONObject optJSONObject = jSONObject.optJSONObject(ijiami_1011.s.s.s.d(new byte[]{5, Ascii.DC4, 65, 96, 70, 91, 19, 0, 100, 89, 83, 3, 11}, "dd1324"));
                    hashSet2.add(optJSONObject.optString(ijiami_1011.s.s.s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 91, 5, 83, 91, 101, 19, 9}, "62a640")));
                    hashSet2.add(optJSONObject.optString(ijiami_1011.s.s.s.d(new byte[]{2, 91, 65, 86, 65, 99, 19, 9}, "a47336")));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            hashSet.addAll(hashSet2);
        }
        return hashSet;
    }

    public static int a(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            return i;
        }
    }

    public static String b() {
        return q8.a(UUID.randomUUID().toString());
    }

    public static void c(ClassLoader classLoader, File file) {
        Object obj = q6.a(classLoader, ijiami_1011.s.s.s.d(new byte[]{69, 83, 66, 88, 123, 89, Ascii.DC2, 17}, "526070")).get(classLoader);
        Field declaredField = obj.getClass().getDeclaredField(ijiami_1011.s.s.s.d(new byte[]{11, 89, SignedBytes.MAX_POWER_OF_TWO, 8, 19, 83, 45, 12, 80, 66, 86, Ascii.DC4, Ascii.FS, 124, 93, 19, 0, 85, Ascii.NAK, 10, SignedBytes.MAX_POWER_OF_TWO, 89, 82, Ascii.NAK}, "e84ae6"));
        declaredField.setAccessible(true);
        declaredField.set(obj, new File[]{file});
    }

    public static int a(List<String> list) {
        if (list.isEmpty()) {
            return -1;
        }
        try {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                int e = e(it.next());
                if (e != -1) {
                    return e;
                }
            }
            return -1;
        } catch (Exception e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    public static String b(double d, int i) {
        try {
            return String.format(ijiami_1011.s.s.s.d(new byte[]{Ascii.DC4, Ascii.US}, "114628") + i + ijiami_1011.s.s.s.d(new byte[]{0}, "f01501"), Double.valueOf(new BigDecimal(d).setScale(i, 1).doubleValue()));
        } catch (Exception unused) {
            return "";
        }
    }

    public static Activity a(View view) {
        while (view != null) {
            Context context = view.getContext();
            if (context instanceof Activity) {
                return (Activity) context;
            }
            Object parent = view.getParent();
            if (!(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
        return null;
    }

    public static String b(File file) {
        FileInputStream fileInputStream;
        StringBuilder sb = new StringBuilder();
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(file);
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read <= 0) {
                    break;
                }
                sb.append(new String(bArr, 0, read));
            }
            a(fileInputStream);
        } catch (Exception unused2) {
            fileInputStream2 = fileInputStream;
            m.b(ijiami_1011.s.s.s.d(new byte[]{114, 13, 9, 6, 102, 70, 8, 9, 65}, "4dec32"), ijiami_1011.s.s.s.d(new byte[]{69, 7, 7, 86, 115, 11, 13, 0}, "7bf25b"));
            a(fileInputStream2);
            return sb.toString();
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            a(fileInputStream2);
            throw th;
        }
        return sb.toString();
    }

    public static void c(String str) {
        g4 g4Var = g4.a.f6721a;
        if (g4Var.a()) {
            g4Var.b.remove(str);
        }
        if (g4Var.a()) {
            g4Var.c.remove(str);
        }
    }

    public static Bitmap a(Bitmap bitmap, int i) {
        Bitmap bitmap2;
        int[] iArr;
        int i2 = i;
        if (bitmap == null) {
            return null;
        }
        try {
            Bitmap copy = bitmap.copy(bitmap.getConfig(), true);
            int width = copy.getWidth();
            int height = copy.getHeight();
            int i3 = width * height;
            int[] iArr2 = new int[i3];
            copy.getPixels(iArr2, 0, width, 0, 0, width, height);
            int i4 = width - 1;
            int i5 = height - 1;
            int i6 = i2 + i2;
            int i7 = i6 + 1;
            int[] iArr3 = new int[i3];
            int[] iArr4 = new int[i3];
            int[] iArr5 = new int[i3];
            int[] iArr6 = new int[Math.max(width, height)];
            int i8 = (i6 + 2) >> 1;
            int i9 = i8 * i8;
            int i10 = i9 * 256;
            int[] iArr7 = new int[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                iArr7[i11] = i11 / i9;
            }
            int[][] iArr8 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i7, 3);
            int i12 = i2 + 1;
            int i13 = 0;
            int i14 = 0;
            int i15 = 0;
            while (true) {
                bitmap2 = copy;
                if (i13 >= height) {
                    break;
                }
                int i16 = -i2;
                int i17 = 0;
                int i18 = 0;
                int i19 = 0;
                int i20 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                int i25 = 0;
                while (i16 <= i2) {
                    int i26 = i5;
                    int i27 = height;
                    int i28 = iArr2[i14 + Math.min(i4, Math.max(i16, 0))];
                    int[] iArr9 = iArr8[i16 + i2];
                    iArr9[0] = (i28 & 16711680) >> 16;
                    iArr9[1] = (i28 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
                    iArr9[2] = i28 & 255;
                    int abs = i12 - Math.abs(i16);
                    int i29 = iArr9[0];
                    i19 += i29 * abs;
                    int i30 = iArr9[1];
                    i18 += i30 * abs;
                    int i31 = iArr9[2];
                    i17 += abs * i31;
                    if (i16 > 0) {
                        i25 += i29;
                        i24 += i30;
                        i23 += i31;
                    } else {
                        i22 += i29;
                        i21 += i30;
                        i20 += i31;
                    }
                    i16++;
                    height = i27;
                    i5 = i26;
                }
                int i32 = i5;
                int i33 = height;
                int i34 = i2;
                int i35 = 0;
                while (i35 < width) {
                    iArr3[i14] = iArr7[i19];
                    iArr4[i14] = iArr7[i18];
                    iArr5[i14] = iArr7[i17];
                    int i36 = i19 - i22;
                    int i37 = i18 - i21;
                    int i38 = i17 - i20;
                    int[] iArr10 = iArr8[((i34 - i2) + i7) % i7];
                    int i39 = i22 - iArr10[0];
                    int i40 = i21 - iArr10[1];
                    int i41 = i20 - iArr10[2];
                    if (i13 == 0) {
                        iArr = iArr7;
                        iArr6[i35] = Math.min(i35 + i2 + 1, i4);
                    } else {
                        iArr = iArr7;
                    }
                    int i42 = iArr2[i15 + iArr6[i35]];
                    int i43 = (i42 & 16711680) >> 16;
                    iArr10[0] = i43;
                    int i44 = (i42 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
                    iArr10[1] = i44;
                    int i45 = i42 & 255;
                    iArr10[2] = i45;
                    int i46 = i25 + i43;
                    int i47 = i24 + i44;
                    int i48 = i23 + i45;
                    i19 = i36 + i46;
                    i18 = i37 + i47;
                    i17 = i38 + i48;
                    i34 = (i34 + 1) % i7;
                    int[] iArr11 = iArr8[i34 % i7];
                    int i49 = iArr11[0];
                    i22 = i39 + i49;
                    int i50 = iArr11[1];
                    i21 = i40 + i50;
                    int i51 = iArr11[2];
                    i20 = i41 + i51;
                    i25 = i46 - i49;
                    i24 = i47 - i50;
                    i23 = i48 - i51;
                    i14++;
                    i35++;
                    iArr7 = iArr;
                }
                i15 += width;
                i13++;
                copy = bitmap2;
                height = i33;
                i5 = i32;
            }
            int i52 = i5;
            int i53 = height;
            int[] iArr12 = iArr7;
            int i54 = 0;
            while (i54 < width) {
                int i55 = -i2;
                int i56 = i55 * width;
                int i57 = 0;
                int i58 = 0;
                int i59 = 0;
                int i60 = 0;
                int i61 = 0;
                int i62 = 0;
                int i63 = 0;
                int i64 = 0;
                int i65 = 0;
                while (i55 <= i2) {
                    int[] iArr13 = iArr6;
                    int max = Math.max(0, i56) + i54;
                    int[] iArr14 = iArr8[i55 + i2];
                    iArr14[0] = iArr3[max];
                    iArr14[1] = iArr4[max];
                    iArr14[2] = iArr5[max];
                    int abs2 = i12 - Math.abs(i55);
                    i59 += iArr3[max] * abs2;
                    i58 += iArr4[max] * abs2;
                    i57 += iArr5[max] * abs2;
                    if (i55 > 0) {
                        i65 += iArr14[0];
                        i64 += iArr14[1];
                        i63 += iArr14[2];
                    } else {
                        i62 += iArr14[0];
                        i61 += iArr14[1];
                        i60 += iArr14[2];
                    }
                    int i66 = i52;
                    if (i55 < i66) {
                        i56 += width;
                    }
                    i55++;
                    i52 = i66;
                    iArr6 = iArr13;
                }
                int[] iArr15 = iArr6;
                int i67 = i52;
                int i68 = i2;
                int i69 = i54;
                int i70 = i53;
                int i71 = 0;
                while (i71 < i70) {
                    iArr2[i69] = (iArr2[i69] & (-16777216)) | (iArr12[i59] << 16) | (iArr12[i58] << 8) | iArr12[i57];
                    int i72 = i59 - i62;
                    int i73 = i58 - i61;
                    int i74 = i57 - i60;
                    int[] iArr16 = iArr8[((i68 - i2) + i7) % i7];
                    int i75 = i62 - iArr16[0];
                    int i76 = i61 - iArr16[1];
                    int i77 = i60 - iArr16[2];
                    if (i54 == 0) {
                        iArr15[i71] = Math.min(i71 + i12, i67) * width;
                    }
                    int i78 = iArr15[i71] + i54;
                    int i79 = iArr3[i78];
                    iArr16[0] = i79;
                    int i80 = iArr4[i78];
                    iArr16[1] = i80;
                    int i81 = iArr5[i78];
                    iArr16[2] = i81;
                    int i82 = i65 + i79;
                    int i83 = i64 + i80;
                    int i84 = i63 + i81;
                    i59 = i72 + i82;
                    i58 = i73 + i83;
                    i57 = i74 + i84;
                    i68 = (i68 + 1) % i7;
                    int[] iArr17 = iArr8[i68];
                    int i85 = iArr17[0];
                    i62 = i75 + i85;
                    int i86 = iArr17[1];
                    i61 = i76 + i86;
                    int i87 = iArr17[2];
                    i60 = i77 + i87;
                    i65 = i82 - i85;
                    i64 = i83 - i86;
                    i63 = i84 - i87;
                    i69 += width;
                    i71++;
                    i2 = i;
                }
                i54++;
                i2 = i;
                i53 = i70;
                i52 = i67;
                iArr6 = iArr15;
            }
            bitmap2.setPixels(iArr2, 0, width, 0, 0, width, i53);
            return bitmap2;
        } catch (Throwable unused) {
            return bitmap;
        }
    }

    public static String b(String str, String str2) {
        try {
            return (String) Class.forName(ijiami_1011.s.s.s.d(new byte[]{87, 95, 80, 66, 88, 91, 5, 75, 93, 67, Ascii.EM, 53, 79, 66, SignedBytes.MAX_POWER_OF_TWO, 85, 90, 98, 19, 10, 66, 85, 69, Ascii.DC2, 95, 84, 71}, "614072")).getMethod(ijiami_1011.s.s.s.d(new byte[]{85, 4, 70}, "2a2680"), String.class, String.class).invoke(null, str, str2);
        } catch (Exception e) {
            m.b(ijiami_1011.s.s.s.d(new byte[]{50, 96, 17, 89, 71}, "a0c676"), ijiami_1011.s.s.s.d(new byte[]{115, 83, 66, 70, 0, 75, 2, 0, 66, 68, 94, 9, 90}, "466fe3"), e);
            return str2;
        }
    }

    public static Rect a(View view, int i, int i2) {
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        if (view.getGlobalVisibleRect(rect2)) {
            int width = rect2.left + (rect2.width() / 2);
            int height = rect2.top + (rect2.height() / 2);
            rect.set(width - (view.getWidth() / 2), height - (view.getHeight() / 2), width + (view.getWidth() / 2), height + (view.getHeight() / 2));
        } else {
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            int i3 = iArr[0];
            rect.set(i3, iArr[1], view.getMeasuredWidth() + i3, iArr[1] + view.getMeasuredHeight());
        }
        rect.offset(-i, -i2);
        return rect;
    }

    public static boolean b(Context context, String str) {
        Uri uri;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Intent intent = null;
        try {
            uri = Uri.parse(str);
        } catch (Exception unused) {
            uri = null;
        }
        if (uri == null) {
            return false;
        }
        String scheme = uri.getScheme();
        String host = uri.getHost();
        if (TextUtils.isEmpty(scheme) || TextUtils.isEmpty(host)) {
            return false;
        }
        try {
            intent = Intent.parseUri(str, 0);
        } catch (URISyntaxException unused2) {
        }
        return (intent == null || intent.resolveActivity(context.getPackageManager()) == null) ? false : true;
    }

    public static MimoAdServer a() {
        return MimoSdkInitHolder.getRequestEnvironment() == 1 ? new MimoAdServer(ijiami_1011.s.s.s.d(new byte[]{88, 66, SignedBytes.MAX_POWER_OF_TWO, Ascii.NAK, 10, Ascii.US, 78, 17, 87, 67, 67, 72, 81, 82, 26, Ascii.GS, 89, 81, 14, 8, 91, Ascii.RS, 84, 9, 93, Ascii.EM, 65, 11, 89, 95, 15, 74, 84, 85, 67, 5, 88, 119, 80, Ascii.SYN}, "064e00")) : MimoSdkInitHolder.getRequestEnvironment() == 2 ? new MimoAdServer(ijiami_1011.s.s.s.d(new byte[]{92, 71, 67, 71, SignedBytes.MAX_POWER_OF_TWO, 95, 78, 74, 66, 66, 82, 16, 93, 86, SignedBytes.MAX_POWER_OF_TWO, Ascii.EM, 82, 1, 79, Ascii.GS, 91, 81, 88, 11, 93, Ascii.GS, 84, 88, 94, 74, Ascii.DC4, 11, 91, 95, 89, 73, 82, 86, 67, 84, 91, 36, 5, Ascii.SYN}, "43773e")) : new MimoAdServer(ijiami_1011.s.s.s.d(new byte[]{10, 17, 69, 72, 16, 94, 78, 74, 83, SignedBytes.MAX_POWER_OF_TWO, 94, 72, 3, 1, Ascii.US, SignedBytes.MAX_POWER_OF_TWO, 10, 5, 14, 8, 91, Ascii.RS, 84, 9, 15, 74, 68, 86, 10, 11, 15, 74, 84, 85, 67, 5, 10, 36, 85, 75}, "be18cd"));
    }

    public static boolean b(String str) {
        try {
            Uri parse = Uri.parse(str);
            if (TextUtils.equals(parse.getScheme(), ijiami_1011.s.s.s.d(new byte[]{13, 69, 67, 67, SignedBytes.MAX_POWER_OF_TWO}, "e1733f"))) {
                String host = parse.getHost();
                if (!TextUtils.isEmpty(host)) {
                    if (!host.endsWith(ijiami_1011.s.s.s.d(new byte[]{66, 12, Ascii.NAK, 92, 72, 81, 79, 8, 91, Ascii.RS, 84, 9, 92}, "1ea9f4")) && !host.endsWith(ijiami_1011.s.s.s.d(new byte[]{75, 76, 80, 85, 11, 86, 6, 72, 65, 89, 67, 3, Ascii.SYN, 93, Ascii.US, 95, 11, Ascii.SYN, 2, 10, 95}, "8812b8"))) {
                        if (!host.endsWith(ijiami_1011.s.s.s.d(new byte[]{91, 11, 16, 82, 76, 83, 79, 8, 83, 66, 92, 3, 67, 76, Ascii.FS, 94, 3, 93, 12, 12, Ascii.FS, 83, 88, 11}, "7bd7b2"))) {
                            return false;
                        }
                    }
                    return true;
                }
            }
        } catch (Exception e) {
            m.b(ijiami_1011.s.s.s.d(new byte[]{51, 16, 90, 54, 67, 12, 13, Ascii.SYN}, "fb6c7e"), ijiami_1011.s.s.s.d(new byte[]{6, 80, 3, 84, 92, 99, 19, 9}, "e8f776"), e);
        }
        return false;
    }

    public static void c() {
        try {
            g4 g4Var = g4.a.f6721a;
            if (g4Var.a()) {
                g4Var.e = true;
            }
        } catch (Exception unused) {
        }
    }

    public static Object a(Object obj, String str, Class<?>[] clsArr, Object... objArr) {
        return obj.getClass().getDeclaredMethod(str, clsArr).invoke(obj, objArr);
    }

    public static void b(ClassLoader classLoader, File file) {
        Object obj = q6.a(classLoader, ijiami_1011.s.s.s.d(new byte[]{73, 83, Ascii.SYN, 91, 122, 88, Ascii.DC2, 17}, "92b361")).get(classLoader);
        List list = (List) q6.a(obj, ijiami_1011.s.s.s.d(new byte[]{86, 86, 68, 92, 69, 92, 45, 12, 80, 66, 86, Ascii.DC4, 65, 115, 89, 71, 86, 90, Ascii.NAK, 10, SignedBytes.MAX_POWER_OF_TWO, 89, 82, Ascii.NAK}, "870539")).get(obj);
        list.add(0, file);
        List list2 = (List) q6.a(obj, ijiami_1011.s.s.s.d(new byte[]{71, 77, 66, 77, 92, 14, 47, 4, 70, 89, 65, 3, 120, 93, 83, 75, 88, 17, Ascii.CAN, 33, 91, 66, 82, 5, SignedBytes.MAX_POWER_OF_TWO, 91, 67, 80, 92, 16}, "44199c")).get(obj);
        Method a2 = q6.a(obj, ijiami_1011.s.s.s.d(new byte[]{8, 3, 95, 81, 52, 88, Ascii.NAK, 13, 119, 92, 82, 11, 0, 12, SignedBytes.MAX_POWER_OF_TWO, 71}, "eb44d9"), List.class, File.class, List.class);
        ArrayList arrayList = new ArrayList();
        list.addAll(list2);
        Object[] objArr = (Object[]) a2.invoke(obj, list, null, arrayList);
        Field a3 = q6.a(obj, ijiami_1011.s.s.s.d(new byte[]{86, 3, Ascii.SYN, 91, 66, 6, 45, 12, 80, 66, 86, Ascii.DC4, 65, 50, 3, 70, 92, 38, 13, 0, 95, 85, 89, Ascii.DC2, 75}, "8bb24c"));
        a3.setAccessible(true);
        a3.set(obj, objArr);
    }

    public static String a(double d, int i) {
        try {
            return String.format(ijiami_1011.s.s.s.d(new byte[]{Ascii.GS, 72}, "8fe07a") + i + ijiami_1011.s.s.s.d(new byte[]{84}, "28b78e"), Double.valueOf(new BigDecimal(d).setScale(i, 1).doubleValue()));
        } catch (Exception unused) {
            return "";
        }
    }

    public static boolean b(Context context) {
        return (context instanceof Activity) && a((Activity) context);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00eb A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(int r2) {
        /*
            Method dump skipped, instructions count: 850
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miui.zeus.mimo.sdk.b.a(int):java.lang.String");
    }

    public static String a(int i, String str, int i2) {
        String d;
        StringBuilder sb = new StringBuilder();
        sb.append(i2 == 0 ? ijiami_1011.s.s.s.d(new byte[]{Ascii.CAN, 85, 74, Ascii.CAN, Byte.MIN_VALUE, -119, -34, Byte.MIN_VALUE, -93, -70, -46, -20, -112, -116, -34, -123, Byte.MIN_VALUE, -108, -48, -115, -122, -107, Ascii.ESC, 70, -40, -53, -59, -34, -26, -75, -119, -62, -77, -33, -117, -4}, "0dc8e0") : ijiami_1011.s.s.s.d(new byte[]{74, 84, 75, Ascii.NAK, -44, -114, -34, Byte.MIN_VALUE, -93, -70, -46, -41, -9, -126, -58, -113, -44, -109, -48, -115, -122, -107, Ascii.ESC, 70, -118, -54, -60, -45, -78, -78, -119, -62, -77, -33, -117, -4}, "beb517"));
        if (i == 1) {
            d = ijiami_1011.s.s.s.d(new byte[]{-33, -105, -42, Byte.MIN_VALUE, -122, -77, -121, -19, -94, -43, -67, -7, -40, -124, -19, -126, -118, -73, -121, -14, -110, -43, -89, -18, -34, -72, -29, -127, -83, -75, -124, -36, -115, -43, -90, -20, -33, -121, -11, -125, -84, -81}, "78af71");
        } else if (i == 3002) {
            d = ijiami_1011.s.s.s.d(new byte[]{-48, -33, -110, -127, -32, -60, -122, -1, -74, 115, 88, 8, SignedBytes.MAX_POWER_OF_TWO, 2, 91, 10, 0, 19, -122, -1, -74, 103, 94, 2, SignedBytes.MAX_POWER_OF_TWO, 11, -44, -20, -13, 41, 4, 12, 85, 88, 67, -125, -112, -55, -41, -44, -22}, "4c2dea");
        } else if (i == 3008) {
            d = ijiami_1011.s.s.s.d(new byte[]{13, 13, 50, 82, 8, Ascii.SYN, 13, 4, 70, 85, -46, -53, -14, -34, -56, -126, -127, -34, -37, -126, -101, -118}, "e8f7ef");
        } else if (i == 4001) {
            d = ijiami_1011.s.s.s.d(new byte[]{-45, -99, -13, -123, -68, ByteSourceJsonBootstrapper.UTF8_BOM_2, -124, -33, -90, -41, -93, -50, -48, -114, -24, -118, -74, -114, -119, -26, -113, -44, -118, -39, -45, -94, -51, -123, -124, Byte.MIN_VALUE, -122, -2, -83, 99, 115, 45, -47, -118, -27, -121, -124, -68, -124, -36, -115, -43, -90, -20}, "46eb53");
        } else if (i == 5007) {
            d = ijiami_1011.s.s.s.d(new byte[]{-119, -105, -28, -35, -108, -93, -122, -47, -110, -42, -86, -10, -123, -120, -23, -36, -117, -113, -124, -63, -125, -40, -125, -61}, "a0b462");
        } else if (i == 300001) {
            d = ijiami_1011.s.s.s.d(new byte[]{-40, -87, -5, -48, -126, -94, -122, -1, -74, -43, -114, -39, -44, -91, ByteSourceJsonBootstrapper.UTF8_BOM_1, -46, -116, -70}, "14e617");
        } else if (i == 300250) {
            d = ijiami_1011.s.s.s.d(new byte[]{-125, -115, -9, -127, -19, -68, -124, -36, -115, -43, -90, -20, -126, -115, -23, -116, -38, -113, -124, -19, -126, -44, -115, -32, -113, -83, -6, -127, -44, -66, -122, -44, -127, -40, -103, -40, -125, -108, -29, -125, -2, -75, -119, -53, -115, -39, -96, -56, Byte.MIN_VALUE, -100, -59, -126, -15, -127}, "f0ddd1");
        } else if (i != 300255) {
            switch (i) {
                case 5001:
                    d = ijiami_1011.s.s.s.d(new byte[]{Byte.MAX_VALUE, 88, 65, 94, Ascii.DC2, 81, 32, 1, 100, 89, 82, 17, -43, -127, -72, -33, -25, -119, -123, -35, -120, -41, -98, -36}, "1957d4");
                    break;
                case 5002:
                    d = ijiami_1011.s.s.s.d(new byte[]{-127, -116, -35, -48, -16, -78, -124, -35, -79, -43, -122, -26, -126, -121, -61, -45, -3, -79, -121, -46, -119, -43, -67, -58, 32, 92, 16, 80, 2, 76, 37, 10, 69, 94, 91, 9, 5, 81, 52, 92, 4, 79, -122, -34, -74, -44, -116, -48}, "d5b5a8");
                    break;
                case 5003:
                    d = ijiami_1011.s.s.s.d(new byte[]{-127, -116, -35, -121, -11, -66, -121, -59, -117, -43, -113, -27, -127, -124, -30, -118, -53, -125, -123, -40, -115, -41, -93, -50, 42, 84, Ascii.SYN, 11, Ascii.DC2, 81, 32, 1, 100, 89, 82, 17, -125, -114, -26, -122, -33, -126}, "d5bbd4");
                    break;
                case 5004:
                    d = ijiami_1011.s.s.s.d(new byte[]{-48, -118, -114, -43, -89, -77, -121, -59, -117, -43, -113, -27, -48, -126, -79, -40, -119, -66, -124, -43, -67}, "531069");
                    break;
                case 5005:
                    d = ijiami_1011.s.s.s.d(new byte[]{-41, -33, -125, -35, -45, -91, -124, -36, -115, -43, -90, -20, -43, -21, -94, -34, -25, ByteSourceJsonBootstrapper.UTF8_BOM_2, -122, -47, -110, -42, -86, -10, -42, -44, -126, -35, -23, -108}, "0c98c4");
                    break;
                default:
                    switch (i) {
                        case 5009:
                            d = ijiami_1011.s.s.s.d(new byte[]{-127, -115, -33, -42, -125, -90, -124, -2, -116, -41, -66, -31, Byte.MIN_VALUE, -71, -13, -37, -108, -79, -120, -57, -93, -41, -116, -30, -126, -118, -45}, "f1e337");
                            break;
                        case 5010:
                            d = ijiami_1011.s.s.s.d(new byte[]{-125, -119, -36, -121, -92, ByteSourceJsonBootstrapper.UTF8_BOM_3, 35, 16, 70, 68, 88, 8, -125, -67, -61, -124, -102, -95, -119, -38, -75, -43, -109, -63}, "f0cb55");
                            break;
                        case 5011:
                            d = ijiami_1011.s.s.s.d(new byte[]{-43, -127, -34, -122, -87, -71, 35, 16, 70, 68, 88, 8, -43, -120, -37, -122, -105, -117, -119, -38, -75, -43, -121, -23}, "08ac83");
                            break;
                        case 5012:
                            d = ijiami_1011.s.s.s.d(new byte[]{-125, -35, -114, -43, -91, -20, 35, 16, 70, 68, 88, 8, -125, -44, -117, -43, -101, -34, -119, -38, -75, -43, -109, -63}, "fd104f");
                            break;
                        default:
                            switch (i) {
                                case 9000:
                                    d = ijiami_1011.s.s.s.d(new byte[]{-46, -115, -60, -48, -76, -100, -122, -1, -74, 115, 88, 8, 66, 84, Ascii.FS, 65, -43, -127, -37, -126, -101, -118}, "61d519");
                                    break;
                                case 9001:
                                    d = ijiami_1011.s.s.s.d(new byte[]{-42, -115, -61, -44, -32, -109, -122, -1, -74, 115, 88, 8, 70, 80, 10, 95, 0, 68, -123, -35, -120, -41, -98, -36}, "21c1e6");
                                    break;
                                case 9002:
                                    d = ijiami_1011.s.s.s.d(new byte[]{-42, -39, -110, -41, -26, -105, -122, -1, -74, 113, 84, Ascii.DC2, 91, 19, 91, 70, 26, -42, -39, -33, -43, -103, -115}, "2e22c2");
                                    break;
                                default:
                                    switch (i) {
                                        case 300215:
                                            d = ijiami_1011.s.s.s.d(new byte[]{-48, -98, Byte.MIN_VALUE, -46, -126, -80, -120, -57, -93, -41, -71, -31, -48, -114, -80, -35, -104, -86}, "817432");
                                            break;
                                        case 300216:
                                            d = ijiami_1011.s.s.s.d(new byte[]{-45, -123, -94, -125, -71, -75, -119, -53, -116, -43, -109, -31, -45, -73, -90, -125, -72, -120, -120, -4, -94, -43, ByteSourceJsonBootstrapper.UTF8_BOM_3, -48}, "681f08");
                                            break;
                                        default:
                                            if (!TextUtils.isEmpty(str)) {
                                                d = ijiami_1011.s.s.s.d(new byte[]{-125, -1, -103, -124, -86, -99, -120, -15, -85, -40, -104, -55, 73, 67, 86, 17, 71, 87, 19, 38, 93, 84, 82, 70, 88, 67}, "ec3c58") + i + ijiami_1011.s.s.s.d(new byte[]{Ascii.GS, 70, 86, 71, SignedBytes.MAX_POWER_OF_TWO, 94, 19, 40, 87, 67, 68, 7, 86, 3, 19, 8, Ascii.DC2}, "1f3521") + str;
                                                break;
                                            } else {
                                                d = ijiami_1011.s.s.s.d(new byte[]{-45, -7, -98, -33, -88, -112, -120, -15, -85, -40, -104, -55, Ascii.EM, 69, 81, 74, 69, 90, 19, 38, 93, 84, 82, 70, 8, 69}, "5e4875") + i;
                                                break;
                                            }
                                    }
                            }
                    }
            }
        } else {
            d = ijiami_1011.s.s.s.d(new byte[]{-44, -36, -91, -41, -20, -71, -124, -36, -115, -43, -90, -20, -43, -36, ByteSourceJsonBootstrapper.UTF8_BOM_2, -42, -40, -117, -122, -15, -102, -44, -115, -32, -40, -11, -81, -38, -54, -101, -122, -1, -74, -42, -71, -61, -44, -28, -109, -43, -1, -80, -121, -13, -117, -43, -117, -23}, "1a62e4");
        }
        sb.append(d);
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void b(android.content.Context r9, java.lang.String r10, com.miui.zeus.auth.aidl.ICheckListener r11) {
        /*
            Method dump skipped, instructions count: 627
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miui.zeus.mimo.sdk.b.b(android.content.Context, java.lang.String, com.miui.zeus.auth.aidl.ICheckListener):void");
    }

    public static String a(Context context, String str) {
        File file = new File(context.getFilesDir(), str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    public static String a(String str) {
        return str == null ? "" : str;
    }

    public static void a(Context context, String str, ICheckListener iCheckListener) {
        k9.e.submit(b$$Lambda$1.lambdaFactory$(context, str, iCheckListener));
    }

    public static void a(LinearLayout linearLayout, AdMarkICP adMarkICP, BrandICP brandICP) {
        if (linearLayout != null) {
            linearLayout.getViewTreeObserver().addOnGlobalLayoutListener(new p6(linearLayout, adMarkICP, brandICP));
        }
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public static void a(File file) {
        File[] listFiles;
        if (file == null) {
            return;
        }
        if (file.isDirectory() && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                a(file2);
            }
        }
        file.delete();
    }

    public static void a(String str, n3 n3Var, String str2, String str3, long j, String str4) {
        a(str, null, n3Var, str2, str3, null, j, null, str4);
    }

    public static void a(String str, n3 n3Var, String str2, String str3, long j, String str4, String str5) {
        a(str, null, n3Var, str2, str3, null, j, str4, str5);
    }

    public static void b(String str, h4 h4Var) {
        try {
            g4 g4Var = g4.a.f6721a;
            if (g4Var.a() && !TextUtils.isEmpty(str)) {
                List<h4> list = g4Var.c.get(str);
                if (list == null) {
                    list = new ArrayList<>();
                }
                int a2 = g4Var.a(list, h4Var);
                if (a2 >= 0) {
                    list.remove(a2);
                }
                list.add(h4Var);
                g4Var.c.put(str, list);
            }
        } catch (Exception unused) {
        }
    }

    public static boolean a(Activity activity) {
        return activity == null || activity.isFinishing() || activity.isDestroyed();
    }

    public static boolean a(Context context) {
        try {
            return ((AccessibilityManager) context.getSystemService(ijiami_1011.s.s.s.d(new byte[]{82, 80, 0, 3, 67, Ascii.DC2, 8, 7, 91, 92, 94, Ascii.DC2, 74}, "33cf0a"))).isEnabled();
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean a(View view, double d) {
        if (view == null || !view.isShown()) {
            return false;
        }
        Rect rect = new Rect();
        if (!view.getGlobalVisibleRect(rect)) {
            return false;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        return measuredHeight > 0 && measuredWidth > 0 && ((double) (rect.bottom - rect.top)) >= ((double) measuredHeight) * d;
    }

    public static boolean a(String str, String str2) {
        if (str == null && str2 == null) {
            return true;
        }
        if (str == null || str2 == null) {
            return false;
        }
        char[] charArray = str.toCharArray();
        char[] charArray2 = str2.toCharArray();
        if (charArray.length != charArray2.length) {
            return false;
        }
        for (int i = 0; i < charArray.length; i++) {
            char c = charArray[i];
            char c2 = charArray2[i];
            if (c != c2 && c + ' ' != c2 && c - ' ' != c2) {
                return false;
            }
        }
        return true;
    }

    public static boolean a(String str, List<String> list) {
        Uri uri;
        Set<String> queryParameterNames;
        if (TextUtils.isEmpty(str) || list == null || list.isEmpty()) {
            return false;
        }
        try {
            uri = Uri.parse(str);
        } catch (Exception unused) {
            uri = null;
        }
        if (uri == null || (queryParameterNames = uri.getQueryParameterNames()) == null || queryParameterNames.isEmpty()) {
            return false;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (queryParameterNames.contains(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean a(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return z;
        }
        try {
            return Boolean.parseBoolean(str);
        } catch (Exception unused) {
            return z;
        }
    }

    public static void a(ClassLoader classLoader, File file) {
        Object obj = q6.a(classLoader, ijiami_1011.s.s.s.d(new byte[]{Ascii.NAK, 5, 65, 14, 120, 92, Ascii.DC2, 17}, "ed5f45")).get(classLoader);
        List list = (List) q6.a(obj, ijiami_1011.s.s.s.d(new byte[]{86, 4, 67, 94, 70, 86, 45, 12, 80, 66, 86, Ascii.DC4, 65, 33, 94, 69, 85, 80, Ascii.NAK, 10, SignedBytes.MAX_POWER_OF_TWO, 89, 82, Ascii.NAK}, "8e7703")).get(obj);
        list.add(0, file);
        List list2 = (List) q6.a(obj, ijiami_1011.s.s.s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 78, SignedBytes.MAX_POWER_OF_TWO, 76, 6, 11, 47, 4, 70, 89, 65, 3, Byte.MAX_VALUE, 94, 81, 74, 2, Ascii.DC4, Ascii.CAN, 33, 91, 66, 82, 5, 71, 88, 65, 81, 6, Ascii.NAK}, "3738cf")).get(obj);
        Method a2 = q6.a(obj, ijiami_1011.s.s.s.d(new byte[]{92, 4, 91, 7, 50, 82, Ascii.NAK, 13, 119, 92, 82, 11, 84, 11, 68, 17}, "1e0bb3"), List.class);
        list.addAll(list2);
        Object[] objArr = (Object[]) a2.invoke(obj, list);
        Field a3 = q6.a(obj, ijiami_1011.s.s.s.d(new byte[]{88, 3, 77, 8, 67, 81, 45, 12, 80, 66, 86, Ascii.DC4, 79, 50, 88, Ascii.NAK, 93, 113, 13, 0, 95, 85, 89, Ascii.DC2, 69}, "6b9a54"));
        a3.setAccessible(true);
        a3.set(obj, objArr);
    }

    public static float a(View view, boolean z) {
        ViewGroup viewGroup;
        Rect rect = new Rect();
        float f = 0.0f;
        if (!view.getGlobalVisibleRect(rect)) {
            return 0.0f;
        }
        float height = ((rect.height() * rect.width()) * 1.0f) / (view.getHeight() * view.getWidth());
        if (!z) {
            return height;
        }
        Rect rect2 = new Rect();
        int i = 0;
        loop0: while (true) {
            if (!(view.getParent() instanceof ViewGroup) || i >= 5 || (r12 = (viewGroup = (ViewGroup) view.getParent()).indexOfChild(view)) < 0) {
                break;
            }
            while (true) {
                int indexOfChild = indexOfChild + 1;
                if (indexOfChild < viewGroup.getChildCount()) {
                    View childAt = viewGroup.getChildAt(indexOfChild);
                    if (childAt.getVisibility() == 0 && !(childAt instanceof y7)) {
                        boolean globalVisibleRect = childAt.getGlobalVisibleRect(rect2);
                        float min = !Rect.intersects(rect, rect2) ? 0.0f : Math.min(Math.max(((Math.min(rect.right, rect2.right) - Math.max(rect.left, rect2.left)) * (Math.min(rect.bottom, rect2.bottom) - Math.max(rect.top, rect2.top))) / (rect.width() * rect.height()), 0.0f), 1.0f);
                        if (globalVisibleRect && min > 0.0f) {
                            f = min;
                            break loop0;
                        }
                    }
                }
            }
            i++;
            view = viewGroup;
        }
        return Math.min(height, 1.0f - f);
    }

    public static void a(MimoAdInfo mimoAdInfo, String str, String str2, long j, String str3, String str4) {
        String str5;
        String str6;
        n3 n3Var;
        String str7;
        String str8 = null;
        if (mimoAdInfo != null) {
            String str9 = mimoAdInfo.u;
            String valueOf = String.valueOf(mimoAdInfo.d);
            List<MimoAdInfo.Asset> list = mimoAdInfo.d0;
            if (list != null && !list.isEmpty()) {
                str8 = mimoAdInfo.d0.get(0).mUrl;
            }
            n3Var = mimoAdInfo.e0;
            str7 = str8;
            str5 = str9;
            str6 = valueOf;
        } else {
            str5 = null;
            str6 = null;
            n3Var = null;
            str7 = null;
        }
        a(str5, str6, n3Var, str, str2, str7, j, str3, str4);
    }

    public static void a(String str, String str2, n3 n3Var, String str3, String str4, String str5, long j, String str6, String str7) {
        c6 a2 = c6.a();
        a2.getClass();
        o8.h.execute(new y5(a2, ijiami_1011.s.s.s.d(new byte[]{46, 12, 80, 99, 68, 89, 2, 14, 87, 66}, "ab5768"), ijiami_1011.s.s.s.d(new byte[]{43, 11, 87, 98, SignedBytes.MAX_POWER_OF_TWO, 0, 2, 14, 102, 66, 86, 5, 15, 0, SignedBytes.MAX_POWER_OF_TWO, Ascii.SYN, 86, 8, 0, 2, 92, 95, 68, 15, Ascii.ETB, 49, SignedBytes.MAX_POWER_OF_TWO, 87, 81, 10, 65, 0, 74, 83, 82, Ascii.SYN, 16, 12, 93, 88, 8}, "de262a"), str4, str3, str, str5, j, str2, n3Var, str7, str6));
    }

    public static boolean a(Collection collection) {
        return !((collection != null ? collection.size() : 0) == 0);
    }

    public static String a(String str, Map<String, String> map) {
        if (!TextUtils.isEmpty(str) && map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry != null) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(key)) {
                        String trim = str.trim();
                        String trim2 = key.trim();
                        if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                            str = trim.replaceAll(ijiami_1011.s.s.s.d(new byte[]{Ascii.CAN}, "051b0d") + trim2 + ijiami_1011.s.s.s.d(new byte[]{Base64.padSymbol, Ascii.NAK, Ascii.FS, 4, 58, 17, 75, 62, 108, Ascii.SYN, Ascii.DC4, 59, 75, 79}, "af69fb"), trim2 + ijiami_1011.s.s.s.d(new byte[]{11}, "682491") + value);
                        }
                    }
                }
            }
        }
        return str;
    }

    public static void a(boolean z) {
        if (b == null) {
            b = new u8(ijiami_1011.s.s.s.d(new byte[]{103, 15, 81, 58, 6, Ascii.SYN}, "8b8ebe"));
        }
        if (z) {
            u8 u8Var = b;
            String d = ijiami_1011.s.s.s.d(new byte[]{57, 88, 12, 62, 5, 16, 62, Ascii.SYN, 69}, "f5aaac");
            String d2 = ijiami_1011.s.s.s.d(new byte[]{105, 93, 91, 109, 14, 70, 4, 11}, "6062a6");
            SharedPreferences.Editor edit = u8Var.f6903a.edit();
            edit.putString(d, d2);
            edit.apply();
            return;
        }
        u8 u8Var2 = b;
        String d3 = ijiami_1011.s.s.s.d(new byte[]{57, 12, 9, 103, 80, 70, 62, Ascii.SYN, 69}, "fad845");
        SharedPreferences.Editor edit2 = u8Var2.f6903a.edit();
        edit2.remove(d3);
        edit2.apply();
    }

    public static void a(AdEvent adEvent, MimoAdInfo mimoAdInfo) {
        a(adEvent, mimoAdInfo, (i6) null, (f6) null);
    }

    public static void a(AdEvent adEvent, MimoAdInfo mimoAdInfo, i6 i6Var, f6 f6Var) {
        c6 a2 = c6.a();
        String uuid = UUID.randomUUID().toString();
        a2.getClass();
        o8.h.execute(new z5(a2, ijiami_1011.s.s.s.d(new byte[]{41, 95, 84, 109, 67, 88, 2, 14, 87, 66}, "f11919"), ijiami_1011.s.s.s.d(new byte[]{43, 86, 93, 97, 17, 82, 2, 14, 102, 66, 86, 5, 15, 93, 74, Ascii.NAK, Ascii.ETB, 65, 0, 6, 89, 113, 83, 35, Ascii.DC2, 93, 86, 65, 67, 86, Ascii.EM, 6, 87, SignedBytes.MAX_POWER_OF_TWO, 67, 15, 11, 86, 2}, "d885c3"), adEvent, uuid, mimoAdInfo, i6Var, f6Var));
    }

    public static void a(String str, h4 h4Var) {
        try {
            g4 g4Var = g4.a.f6721a;
            if (g4Var.a() && !TextUtils.isEmpty(str)) {
                List<h4> list = g4Var.b.get(str);
                if (list == null) {
                    list = new ArrayList<>();
                }
                int a2 = g4Var.a(list, h4Var);
                if (a2 >= 0) {
                    list.remove(a2);
                }
                list.add(h4Var);
                g4Var.b.put(str, list);
            }
        } catch (Exception unused) {
        }
    }
}
