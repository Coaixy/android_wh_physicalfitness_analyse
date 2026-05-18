package com.kuaishou.weapon.p0.jni;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.idst.nui.FileUtil;
import com.amap.api.col.p0003nsl.nt;
import com.kuaishou.weapon.p0.bf;
import com.kuaishou.weapon.p0.bn;
import com.kuaishou.weapon.p0.bo;
import com.kuaishou.weapon.p0.ci;
import com.kuaishou.weapon.p0.dd;
import com.kuaishou.weapon.p0.h;
import java.lang.reflect.Member;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class Engine {
    private static volatile Engine instance = null;
    public static volatile int loadSoCount = 0;
    public static volatile boolean loadSuccess = false;
    public static volatile String soPath;
    public static volatile String soVersion;

    public static native String abc();

    public static native String bcd();

    public static synchronized Engine getInstance(Context context) {
        synchronized (Engine.class) {
            try {
                if (!TextUtils.isEmpty(soVersion) && !loadSuccess && instance == null) {
                    if (instance == null) {
                        instance = new Engine();
                    }
                    h a2 = h.a(context, "re_po_rt");
                    try {
                    } catch (Throwable th) {
                        loadSuccess = false;
                        try {
                            HashMap hashMap = new HashMap();
                            hashMap.put(nt.h, th.getMessage());
                            hashMap.put("v", soVersion);
                            hashMap.put("l", ci.k);
                            bf.a(context, ci.b, hashMap);
                        } catch (Exception unused) {
                        }
                    }
                    if (!bn.a(context, bo.d + soVersion.replace(FileUtil.FILE_EXTENSION_SEPARATOR, "") + ".so")) {
                        loadSuccess = false;
                        return instance;
                    }
                    String b = a2.b(dd.f, "");
                    if (TextUtils.isEmpty(b)) {
                        b = soVersion;
                        a2.c(dd.f, b, false);
                    }
                    loadSoCount = a2.c(dd.bg);
                    if (!TextUtils.equals(b, soVersion)) {
                        String str = soVersion;
                        loadSoCount = 0;
                        a2.c(dd.f, str, false);
                    }
                    if (loadSoCount + 1 < 10) {
                        loadSoCount++;
                        a2.d(dd.bg, loadSoCount);
                        System.loadLibrary(bo.d + soVersion.replace(FileUtil.FILE_EXTENSION_SEPARATOR, ""));
                        bcd();
                        loadSoCount = 0;
                        loadSuccess = true;
                    }
                    a2.d(dd.bg, loadSoCount);
                }
                return instance;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static native int mmo(Member member, int i, int i2);

    public static native int mqc(Member member, int i);

    public static native int off();

    public static native String tao(int i, long j, Object obj);

    public native byte[] ac(byte[] bArr, byte[] bArr2);

    public native byte[] ar(byte[] bArr, byte[] bArr2);

    public native String cde();

    public native byte[] dc(byte[] bArr, byte[] bArr2);

    public native String def();

    public native byte[] dr(byte[] bArr, byte[] bArr2);

    public native String efg();

    public native String eopq(int i, int i2, int i3, String str);

    public native String fgh();

    public native String ghi();

    public native String hij();

    public native String klm(int i, String str);

    public native String nop();

    public native String pqr(int i, int i2, int i3, String str);

    public native String qrs();

    public native String stu(int i, int i2, int i3, int i4, String str);
}
