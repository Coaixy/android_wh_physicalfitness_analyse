package com.miui.zeus.mimo.sdk.bean;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import androidx.annotation.NonNull;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.miui.zeus.jni.NativeUtils;
import com.miui.zeus.mimo.sdk.a2;
import com.miui.zeus.mimo.sdk.b;
import com.miui.zeus.mimo.sdk.b2;
import com.miui.zeus.mimo.sdk.c2;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.click.ClickEventType;
import com.miui.zeus.mimo.sdk.n3;
import com.miui.zeus.mimo.sdk.p8;
import com.miui.zeus.mimo.sdk.r3;
import com.miui.zeus.mimo.sdk.r6;
import com.miui.zeus.mimo.sdk.w5;
import com.miui.zeus.mimo.sdk.w8;
import ijiami_1011.s.s.s;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.io.encoding.Base64;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class MimoAdInfo {
    public static final String s1 = s.d(new byte[]{123, 90, 84, 89, 118, 86, 40, 11, 84, 95}, "639672");
    public String A;
    public String A0;
    public String B;
    public String B0;
    public String C;
    public int C0;
    public String D;
    public String D0;
    public int E;
    public int E0;
    public String F;
    public boolean F0;
    public int G;
    public boolean G0;
    public int H;
    public int H0;
    public int I0;
    public List<String> J;
    public int J0;
    public List<String> K;
    public String K0;
    public List<String> L;
    public List<String> L0;
    public List<String> M;
    public int M0;
    public List<String> N;
    public int N0;
    public String O;
    public boolean O0;
    public String P;
    public boolean P0;
    public String Q;
    public boolean Q0;
    public long R0;
    public boolean S;
    public boolean S0;
    public boolean T;
    public boolean T0;
    public String U;
    public float U0;
    public boolean V0;
    public String W;
    public boolean W0;
    public int X0;
    public String Y;
    public int Y0;
    public String Z;
    public int Z0;

    /* renamed from: a, reason: collision with root package name */
    public long f6649a;
    public String a0;
    public boolean a1;
    public int b;
    public String b0;
    public String b1;
    public String c;
    public String c0;
    public List<Asset> d0;
    public String e;
    public n3 e0;
    public String f;
    public String f1;
    public String g;
    public JSONObject g0;
    public String g1;
    public String h;
    public String h0;
    public String h1;
    public String i;
    public String i0;
    public String i1;
    public String j;
    public String k;
    public String k0;
    public long k1;
    public String l;
    public String l0;
    public long l1;
    public String m;
    public String m1;
    public String n;
    public JSONArray n0;
    public int n1;
    public float o;
    public String o0;
    public String o1;
    public String p;
    public String p0;
    public List<String> q;
    public String q0;
    public String q1;
    public List<String> r;
    public String r0;
    public String r1;
    public int s;
    public String s0;
    public int t;
    public String u;
    public String v;
    public String v0;
    public String w;
    public int w0;
    public String x;
    public String x0;
    public String y;
    public String y0;
    public String z;
    public int z0;
    public long d = 0;
    public String I = s.d(new byte[]{Ascii.NAK, 82, 67, Ascii.ETB, 13, 82, 0, 9}, "c71cd1");
    public final List<String> R = new ArrayList();
    public boolean V = false;
    public String X = s.d(new byte[]{95, 2, 93, Ascii.ETB, 82}, "9c1d71");
    public int f0 = -1;
    public final Map<String, Object> j0 = new HashMap();
    public long m0 = 0;
    public long t0 = 0;
    public int u0 = 0;
    public float c1 = 0.12f;
    public int d1 = 5;
    public boolean e1 = true;
    public int j1 = 200;
    public int p1 = 30;

    public static class Asset implements Serializable {
        public String mDigest;
        public int mMaterialType;
        public String mUrl;
    }

    public String A() {
        try {
            n3 n3Var = this.e0;
            if (n3Var != null) {
                this.g0.put(s.d(new byte[]{0, 84, 119, 11, 90, 2, 8, 2}, "a04d4d"), n3Var.a());
            }
            this.g0.put(s.d(new byte[]{17, 69, 93, Byte.MAX_VALUE, 82, Ascii.SYN, Ascii.NAK, 40, 93, 84, 82, 48, 13, 82, 93, 86}, "d6893e"), this.X);
            this.g0.put(s.d(new byte[]{3, 1, 37, 9, 93, Ascii.ETB, 0, 12, 92, 85, 69, 49, 11, 1, Ascii.DC2, 14}, "beff3c"), this.h0);
            this.g0.put(s.d(new byte[]{86, 93, 118, 12, 11, Ascii.NAK, 0, 12, 92, 85, 69, 46, 82, 80, 82, 11, 17}, "795cea"), this.i0);
            this.g0.put(s.d(new byte[]{16, 72, 94, Byte.MAX_VALUE, 3, 12, 4}, "b851ba"), this.q1);
            this.g0.put(s.d(new byte[]{75, SignedBytes.MAX_POWER_OF_TWO, 10, 121, 80, 9, 15}, "90a03f"), this.r1);
        } catch (Exception unused) {
        }
        return this.g0.toString();
    }

    public List<String> a(r3 r3Var) {
        if (this.R.isEmpty()) {
            Iterator<String> it = c().iterator();
            while (it.hasNext()) {
                String cachedResource = r3Var.getCachedResource(it.next(), false);
                if (b.h(cachedResource)) {
                    this.R.add(cachedResource);
                }
            }
        }
        return new ArrayList(this.R);
    }

    public String b() {
        if (TextUtils.isEmpty(this.p)) {
            return s.d(new byte[]{2, -124, -88, -107, -119, -51, -27, Byte.MIN_VALUE, -70, -74}, "2b54ab");
        }
        if (this.p.endsWith(s.d(new byte[]{-43, -4, -106, -115, -99, -32, -124, -19, -76}, "3a7e2d"))) {
            return this.p;
        }
        return this.p + s.d(new byte[]{-126, -82, -111, -118, -54, -73, -124, -19, -76}, "d30be3");
    }

    public String c(r3 r3Var) {
        if (b.g(this.O) && r3Var != null) {
            this.O = r3Var.getCachedResource(f(), false);
        }
        return this.O;
    }

    public List<String> d() {
        List<String> list = this.q;
        return list == null ? new ArrayList() : list;
    }

    public String e() {
        if (TextUtils.isEmpty(this.j)) {
            return null;
        }
        String d = s.d(new byte[]{-123, -80, -23, -41, -3, -104, 65}, "b9a1a4");
        if (this.j.contains(d)) {
            return this.j;
        }
        return d + this.j;
    }

    public String f() {
        List<Asset> list = this.d0;
        if (list == null || list.isEmpty()) {
            return null;
        }
        for (Asset asset : this.d0) {
            int i = asset.mMaterialType;
            if (i == 1 || i == 2) {
                return asset.mUrl;
            }
        }
        return null;
    }

    public String g() {
        return o() ? r6.a(p8.f6839a, this) ? this.r0 : this.q0 : this.s0;
    }

    public List<String> h() {
        ArrayList arrayList = new ArrayList();
        List<Asset> list = this.d0;
        if (list != null && !list.isEmpty()) {
            for (Asset asset : this.d0) {
                int i = asset.mMaterialType;
                if (i == 1 || i == 2) {
                    arrayList.add(asset.mUrl);
                }
            }
        }
        return arrayList;
    }

    public a2 i() {
        int i = this.z0;
        if (i == 0) {
            return null;
        }
        return i == 3 ? new c2() : new b2();
    }

    public int j() {
        return this.I0 * 1000;
    }

    public int k() {
        long j = this.t0;
        if (j >= 0 || j == -1) {
            return this.u0;
        }
        return 0;
    }

    public String l() {
        return !TextUtils.isEmpty(this.e) ? this.e : !TextUtils.isEmpty(this.f) ? this.f : !TextUtils.isEmpty(this.i) ? this.i : "";
    }

    public String m() {
        return o() ? r6.a(p8.f6839a, this) ? this.x0 : this.y0 : this.v0;
    }

    public String n() {
        return !TextUtils.isEmpty(this.i) ? this.i : this.g;
    }

    public boolean o() {
        return this.t == 2;
    }

    public boolean p() {
        return b.a(this.X, false);
    }

    public boolean q() {
        return this.P0 || this.G0;
    }

    public boolean r() {
        return this.p0.trim().startsWith(s.d(new byte[]{91, 10, 91, 7, 89, 70, 8, 19, 87, 121, 90, 1, 100, 1, 74, Base64.padSymbol, 103, 3}, "2d8b72")) || this.p0.trim().startsWith(s.d(new byte[]{10, 86, 82, 93, 94, SignedBytes.MAX_POWER_OF_TWO, 8, 19, 87, 121, 90, 1, 43, 87, 67, 103, 96, 5}, "c81804"));
    }

    public boolean s() {
        return this.p0.startsWith(s.d(new byte[]{95, 87, 84, 93, 12, 17, 8, 19, 87, 96, 91, 7, 79, 88, 85, 84, 7, 53, 0, 2, 87}, "6978be"));
    }

    public boolean t() {
        if (!s.d(new byte[]{14, 35, 70, 72}, "fb681d").equals(this.i1)) {
            if (!s.d(new byte[]{Ascii.ETB, 94, 92, 72, 116, 84, 12, 0}, "c72135").equals(this.i1)) {
                if (!s.d(new byte[]{71, 15, 2, 74, 121, 83}, "7cc387").equals(this.i1)) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean u() {
        if (this.p0.trim() == null) {
            return false;
        }
        return this.p0.trim().startsWith(s.d(new byte[]{12, 86, 85, 85, 91, 68, 8, 19, 87, 98, 82, 2, 53, 89, 85, 91, 80, 68}, "e86050")) || this.p0.trim().startsWith(s.d(new byte[]{81, 87, 2, 85, 92, 68, 8, 19, 87, 116, 69, 7, 79, 92, 19}, "89a020")) || this.p0.trim().startsWith(s.d(new byte[]{91, 12, 82, 4, 88, Ascii.NAK, 8, 19, 87, 118, 66, 10, 94, 49, 82, 19, 83, 4, 15}, "2b1a6a"));
    }

    public boolean v() {
        return this.w0 == 1;
    }

    public boolean w() {
        if (!s.d(new byte[]{76, 88, 91, 65, 35, 87, 12, 0}, "8158d6").equals(this.i1)) {
            if (!s.d(new byte[]{66, 95, 84, SignedBytes.MAX_POWER_OF_TWO, 116, 80}, "235954").equals(this.i1)) {
                return false;
            }
        }
        return true;
    }

    public boolean x() {
        if (TextUtils.isEmpty(this.i) && TextUtils.isEmpty(e()) && TextUtils.isEmpty(this.k) && TextUtils.isEmpty(this.l) && TextUtils.isEmpty(this.m) && TextUtils.isEmpty(this.n)) {
            return false;
        }
        return o();
    }

    public boolean y() {
        return this.E == 3;
    }

    public boolean z() {
        return this.O0 && y() && b.h(this.B);
    }

    public List<String> a(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            String key = it.next().getKey();
            if (!TextUtils.isEmpty(key)) {
                arrayList.add(key);
            }
        }
        return arrayList;
    }

    public String b(r3 r3Var) {
        if (b.g(this.P) && r3Var != null) {
            this.P = r3Var.getCachedResource(this.A, false);
        }
        return this.P;
    }

    public List<String> c() {
        List<String> list = this.r;
        return list == null ? new ArrayList() : list;
    }

    public File d(r3 r3Var) {
        if (b.g(this.Q)) {
            this.Q = r3Var.getCachedResource(this.B, false);
        }
        String str = this.Q;
        if (TextUtils.isEmpty(str)) {
            str = r3Var.getCachedResource(this.B, false);
        }
        if (TextUtils.isEmpty(str) ? false : new File(str).exists()) {
            return new File(str);
        }
        return null;
    }

    public final List<String> a(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(jSONArray.optString(i));
        }
        return arrayList;
    }

    public boolean a(long j, long j2) {
        if (j >= 30000) {
            return true;
        }
        long j3 = this.t0;
        if (j3 == -1) {
            return false;
        }
        if (j3 == 0 || j3 <= 0) {
            return true;
        }
        long j4 = j3 * 1000;
        return j4 <= j2 && j >= j4;
    }

    public final boolean a(@NonNull String str, @NonNull String str2) {
        String a2 = NativeUtils.a(str);
        if (TextUtils.isEmpty(a2)) {
            return false;
        }
        String replaceAll = a2.replaceAll(PPSLabelView.Code, "");
        if (TextUtils.isEmpty(replaceAll)) {
            return false;
        }
        for (String str3 : replaceAll.split(s.d(new byte[]{77}, "a2d844"))) {
            if (TextUtils.equals(str2, str3)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:35|(12:53|54|38|39|40|41|(1:43)|44|45|46|47|48)|37|38|39|40|41|(0)|44|45|46|47|48) */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0846, code lost:
    
        r4 = 0.12f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0785, code lost:
    
        r4 = 0.1f;
     */
    /* JADX WARN: Removed duplicated region for block: B:43:0x07c2 A[LOOP:1: B:42:0x07c0->B:43:0x07c2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0a54  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(org.json.JSONObject r26) {
        /*
            Method dump skipped, instructions count: 4206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miui.zeus.mimo.sdk.bean.MimoAdInfo.a(org.json.JSONObject):void");
    }

    public SpannableStringBuilder a() {
        String str = this.h;
        if (TextUtils.isEmpty(str)) {
            str = s.d(new byte[]{-7, -63, -44, -115, -117, -47, -16, ByteSourceJsonBootstrapper.UTF8_BOM_1}, "7b1444");
        }
        String replaceAll = str.replaceAll(PPSLabelView.Code, "");
        if (TextUtils.isEmpty(replaceAll)) {
            replaceAll = s.d(new byte[]{-1, -111, -45, -119, -118, -48, -16, ByteSourceJsonBootstrapper.UTF8_BOM_1}, "126055");
        }
        if (!replaceAll.endsWith(s.d(new byte[]{Byte.MIN_VALUE, -35, -122, -125, -87, -71}, "ed9f83"))) {
            return new SpannableStringBuilder(str);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(replaceAll);
        try {
            int indexOf = replaceAll.indexOf(s.d(new byte[]{-35, -117, -115, -125, -95, -78}, "822f08"));
            for (int i = 0; i < replaceAll.length(); i++) {
                if (i < indexOf) {
                    spannableStringBuilder.setSpan(new w5(w8.a(p8.f6839a, 9.45f)), i, i + 1, 33);
                } else {
                    spannableStringBuilder.setSpan(new AbsoluteSizeSpan(w8.a(p8.f6839a, 8.73f)), i, i + 1, 33);
                }
            }
        } catch (Exception unused) {
        }
        return spannableStringBuilder;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.miui.zeus.mimo.sdk.click.ClickEventType r14) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miui.zeus.mimo.sdk.bean.MimoAdInfo.a(com.miui.zeus.mimo.sdk.click.ClickEventType):void");
    }

    @NonNull
    public ClickEventType a(ClickAreaType clickAreaType) {
        ArrayList arrayList;
        if (clickAreaType != null && !TextUtils.isEmpty(NativeUtils.a(this.Y))) {
            if (!o()) {
                return !a(this.Y, clickAreaType.getTag()) ? ClickEventType.CLICK_DISABLE : ClickEventType.DEFAULT;
            }
            String a2 = NativeUtils.a(this.Z);
            String a3 = NativeUtils.a(this.a0);
            String a4 = NativeUtils.a(this.b0);
            if (TextUtils.isEmpty(a2) || TextUtils.isEmpty(a3) || TextUtils.isEmpty(a4)) {
                return ClickEventType.CLICK_DISABLE;
            }
            if (!a(this.Y, clickAreaType.getTag())) {
                return ClickEventType.CLICK_DISABLE;
            }
            String tag = clickAreaType.getTag();
            String a5 = NativeUtils.a(this.Z);
            if (TextUtils.isEmpty(a5)) {
                arrayList = new ArrayList();
            } else {
                String replaceAll = a5.replaceAll(PPSLabelView.Code, "");
                if (TextUtils.isEmpty(replaceAll)) {
                    arrayList = new ArrayList();
                } else {
                    String[] split = replaceAll.split(s.d(new byte[]{Ascii.ESC}, "7fa1d4"));
                    if (split.length == 0) {
                        arrayList = new ArrayList();
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : split) {
                            if (!TextUtils.isEmpty(str)) {
                                arrayList2.add(str);
                            }
                        }
                        arrayList = arrayList2;
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(tag, (String) it.next())) {
                    return ClickEventType.CLICK_NO_AUTO_DOWNLOAD;
                }
            }
            return ClickEventType.CLICK_AUTO_DOWNLOAD;
        }
        return ClickEventType.CLICK_DISABLE;
    }
}
