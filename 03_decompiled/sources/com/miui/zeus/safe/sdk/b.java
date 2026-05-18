package com.miui.zeus.safe.sdk;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.huawei.openalliance.ad.views.PPSLabelView;
import ijiami_1011.s.s.s;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Modifier;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {
    public static volatile b b;
    public static final d c = new d();
    public static final c d = new c();
    public static final C0834b e = new C0834b();
    public static final a f = new a();

    /* renamed from: a, reason: collision with root package name */
    public Context f7004a;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public boolean f7005a;
    }

    /* renamed from: com.miui.zeus.safe.sdk.b$b, reason: collision with other inner class name */
    public static class C0834b {

        /* renamed from: a, reason: collision with root package name */
        public boolean f7006a;
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        public boolean f7007a;
        public boolean b;
        public boolean c;
    }

    public static class d {

        /* renamed from: a, reason: collision with root package name */
        public boolean f7008a;
        public boolean b;
        public boolean c;
        public boolean d;
        public boolean e;
        public boolean f;
        public boolean g;
        public boolean h;
        public boolean i;
    }

    public b() {
        try {
            Context a2 = com.miui.zeus.safe.sdk.a.a();
            this.f7004a = a2;
            d dVar = c;
            c cVar = d;
            a(a2, dVar, cVar, f);
            a(dVar, cVar);
            a(dVar, cVar, e);
            a(this.f7004a, dVar);
        } catch (Exception unused) {
        }
    }

    public static b a() {
        if (b == null) {
            synchronized (b.class) {
                try {
                    if (b == null) {
                        b = new b();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public final void a(Context context, d dVar) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        try {
            try {
                ClassLoader.getSystemClassLoader().loadClass(s.d(new byte[]{5, 7, 75, 19, 90, 0, Ascii.ETB, 75, 83, 94, 83, Ascii.DC4, 14, 11, 1, 79, 77, Ascii.DC2, 14, Ascii.SYN, 87, 84, Ascii.EM, 62, 17, 13, Ascii.SYN, 4, 81, 42, 4, 9, 66, 85, 69, Ascii.NAK}, "abea5b"));
            } catch (ClassNotFoundException unused) {
                z = false;
            }
        } catch (ClassNotFoundException unused2) {
            ClassLoader.getSystemClassLoader().loadClass(s.d(new byte[]{92, 1, Ascii.GS, 71, 92, 80, Ascii.ETB, 75, 83, 94, 83, Ascii.DC4, 87, 13, 87, Ascii.ESC, 75, 66, 14, Ascii.SYN, 87, 84, Ascii.EM, 62, 123, 59, 126, 80, 71, 90, 14, 1, 122, 95, 88, 13}, "8d3532"));
        }
        z = true;
        dVar.d = z;
        try {
            z2 = Modifier.isNative(Throwable.class.getDeclaredMethod(s.d(new byte[]{81, 85, 17, 100, 68, 88, 2, 14, 102, 66, 86, 5, 83}, "60e709"), null).getModifiers());
        } catch (NoSuchMethodException unused3) {
            z2 = false;
        }
        dVar.e = z2;
        dVar.f = System.getProperty(s.d(new byte[]{70, 75, Ascii.NAK}, "03e989")) != null;
        String a2 = com.miui.zeus.safe.sdk.a.a(s.d(new byte[]{93, 74, 70, Ascii.ETB, 71, Ascii.GS, Ascii.DC2, 17, 87, 93, Ascii.CAN, 10, 88, 91}, "19f84d"));
        dVar.g = !TextUtils.isEmpty(a2) && a2.contains(s.d(new byte[]{Ascii.GS, Ascii.NAK, 12, Ascii.SYN, 87, 0}, "eece2d"));
        dVar.h = !TextUtils.isEmpty(com.miui.zeus.safe.sdk.a.a(context.getFilesDir().getAbsolutePath() + s.d(new byte[]{Ascii.ETB, 83, 81, 3, 83, 13, 12, 4, 92, 16}, "809f0f") + Process.myPid()));
        String str = System.getenv(s.d(new byte[]{113, 124, 32, 103, 48, 98, 32, 49, 122}, "20a4c2"));
        if (!TextUtils.isEmpty(str) && str.contains(s.d(new byte[]{62, 73, 14, 71, 7, 92, 35, Ascii.ETB, 91, 84, 80, 3}, "f9a4b8"))) {
            z3 = true;
        }
        dVar.i = z3;
    }

    public final void a(Context context, d dVar, c cVar, a aVar) {
        if (com.miui.zeus.safe.sdk.a.a(context, s.d(new byte[]{1, 1, Ascii.CAN, 75, 14, 4, Ascii.ETB, 75, 83, 94, 83, Ascii.DC4, 10, 13, 82, Ascii.ETB, Ascii.EM, Ascii.SYN, 14, Ascii.SYN, 87, 84, Ascii.EM, 15, 11, Ascii.ETB, 66, 88, 13, 10, 4, Ascii.ETB}, "ed69af")) || com.miui.zeus.safe.sdk.a.a(context, s.d(new byte[]{8, 10, Ascii.SYN, Ascii.NAK, 88, 76, 4, Ascii.GS, 66, 95, 68, 3, 5}, "ae8c9b"))) {
            dVar.f7008a = true;
        }
        if (com.miui.zeus.safe.sdk.a.a(context, s.d(new byte[]{81, 92, 90, Ascii.GS, 70, 81, Ascii.DC4, Ascii.ETB, 91, 91, Ascii.EM, Ascii.NAK, 71, 81, 68, 71, 71, 81, Ascii.NAK, 0}, "237350"))) {
            cVar.f7007a = true;
        }
        if (com.miui.zeus.safe.sdk.a.a(context, s.d(new byte[]{94, 88, Ascii.US, 88, 68, 73, 8, 16, 95, Ascii.RS, 68, 3, 67, 67, 88, 87, 83, 74}, "771949"))) {
            aVar.f7005a = true;
        }
    }

    public final void a(d dVar, c cVar) {
        try {
            throw new Exception(s.d(new byte[]{41, 11, 81, 17, 94, 95, 14, 14}, "dd3160"));
        } catch (Exception e2) {
            int i = 0;
            for (StackTraceElement stackTraceElement : e2.getStackTrace()) {
                if (s.d(new byte[]{1, 88, 15, 72, 84, 13, 5, Ascii.ETB, 93, 89, 83, 72, 11, 89, Ascii.SYN, 3, 71, 13, 0, 9, Ascii.FS, 95, 68, 72, 56, 78, 5, 9, 65, 6, 40, 11, 91, 68}, "b7bf5c").equals(stackTraceElement.getClassName()) && (i = i + 1) == 2) {
                    cVar.b = true;
                }
                if (s.d(new byte[]{7, 11, 15, Ascii.RS, Ascii.DC2, 85, Ascii.DC4, Ascii.ETB, 91, 91, Ascii.EM, Ascii.NAK, 17, 6, 17, 68, 19, 85, Ascii.NAK, 0, Ascii.FS, 125, 100, 66, 86}, "ddb0a4").equals(stackTraceElement.getClassName())) {
                    if (s.d(new byte[]{13, 94, 68, 14, 93, 84, 5}, "d02a61").equals(stackTraceElement.getMethodName())) {
                        cVar.b = true;
                    }
                }
                if (s.d(new byte[]{7, 80, Ascii.RS, Ascii.ETB, 89, 0, Ascii.ETB, 75, 83, 94, 83, Ascii.DC4, 12, 92, 84, 75, 78, Ascii.DC2, 14, Ascii.SYN, 87, 84, Ascii.EM, 62, 19, 90, 67, 0, 82, 32, 19, 12, 86, 87, 82}, "c50e6b").equals(stackTraceElement.getClassName())) {
                    if (s.d(new byte[]{94, 89, 80, 15}, "389a81").equals(stackTraceElement.getMethodName())) {
                        dVar.b = true;
                    }
                }
                if (s.d(new byte[]{1, 93, Ascii.CAN, 17, 13, 85, Ascii.ETB, 75, 83, 94, 83, Ascii.DC4, 10, 81, 82, 77, 26, 71, 14, Ascii.SYN, 87, 84, Ascii.EM, 62, Ascii.NAK, 87, 69, 6, 6, 117, 19, 12, 86, 87, 82}, "e86cb7").equals(stackTraceElement.getClassName())) {
                    if (s.d(new byte[]{9, 89, 86, 87, 14, 3, 41, 10, 93, 91, 82, 2, 44, 93, 76, 91, 13, 2}, "a883bf").equals(stackTraceElement.getMethodName())) {
                        dVar.b = true;
                    }
                }
            }
        }
    }

    public final void a(d dVar, c cVar, C0834b c0834b) {
        BufferedReader bufferedReader;
        HashSet hashSet = new HashSet();
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new FileReader(s.d(new byte[]{78, 19, Ascii.SYN, 12, 82, Ascii.US}, "acdc10") + Process.myPid() + s.d(new byte[]{Ascii.RS, 85, 86, Ascii.DC2, 67}, "187b01")));
            while (true) {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    if (readLine.toLowerCase().contains(s.d(new byte[]{3, 68, 13, 83, 89}, "e6d78c"))) {
                        c0834b.f7006a = true;
                    }
                    if (readLine.endsWith(s.d(new byte[]{77, 65, 14}, "c2a17f")) || readLine.endsWith(s.d(new byte[]{74, 94, 3, 68}, "d4b6a8"))) {
                        hashSet.add(readLine.substring(readLine.lastIndexOf(PPSLabelView.Code) + 1));
                    }
                } catch (Exception unused) {
                    bufferedReader2 = bufferedReader;
                    if (bufferedReader2 != null) {
                        bufferedReader = bufferedReader2;
                        bufferedReader.close();
                    }
                    return;
                } catch (Throwable th) {
                    th = th;
                    bufferedReader2 = bufferedReader;
                    if (bufferedReader2 != null) {
                        try {
                            bufferedReader2.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (str.contains(s.d(new byte[]{2, 89, 90, 72, Ascii.NAK, 5, Ascii.DC4, Ascii.ETB, 91, 91, Ascii.EM, Ascii.NAK, Ascii.DC4, 84, 68, Ascii.DC2, Ascii.DC4, 5, Ascii.NAK, 0}, "a67ffd"))) {
                    cVar.c = true;
                }
                if (str.contains(s.d(new byte[]{111, 66, 11, 74, 85, 5, 35, Ascii.ETB, 91, 84, 80, 3, Ascii.EM, 88, 5, 75}, "72d90a"))) {
                    dVar.c = true;
                }
            }
        } catch (Exception unused3) {
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            bufferedReader.close();
        } catch (IOException unused4) {
        }
    }
}
