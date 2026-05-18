package com.miui.zeus.mimo.sdk;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.huawei.openalliance.ad.views.PPSLabelView;
import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.Writer;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import okio.Utf8;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class p4 implements Closeable {
    public File c;
    public File d;
    public File e;
    public int f;
    public int g;
    public int h;
    public long i;
    public Writer l;

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap<String, c> f6832a = new LinkedHashMap<>(0, 0.75f, true);
    public final ExecutorService b = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());
    public long j = 0;
    public long k = 0;
    public final Callable<Void> m = new a();

    public class a implements Callable<Void> {
        public a() {
        }

        @Override // java.util.concurrent.Callable
        public Void call() {
            synchronized (p4.this) {
                try {
                    p4 p4Var = p4.this;
                    if (p4Var.l != null) {
                        p4Var.f();
                        if (p4.this.b()) {
                            p4.this.e();
                            p4.this.h = 0;
                        }
                    }
                } finally {
                }
            }
            return null;
        }
    }

    public final class b {

        /* renamed from: a, reason: collision with root package name */
        public c f6834a;

        public b(c cVar) {
            this.f6834a = cVar;
        }

        public void a() {
            p4.a(p4.this, this, false);
        }
    }

    public final class c {

        /* renamed from: a, reason: collision with root package name */
        public final String f6835a;
        public final long[] b;
        public boolean c;
        public b d;
        public long e;

        public c(String str) {
            this.f6835a = str;
            this.b = new long[p4.this.g];
        }

        public String a() {
            StringBuilder sb = new StringBuilder();
            for (long j : this.b) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        public File b(int i) {
            return new File(p4.this.c, this.f6835a + ijiami_1011.s.s.s.d(new byte[]{79}, "a665f8") + i + ijiami_1011.s.s.s.d(new byte[]{Ascii.ETB, Ascii.SYN, 88, 19}, "9b5c1f"));
        }

        public File a(int i) {
            return new File(p4.this.c, this.f6835a + ijiami_1011.s.s.s.d(new byte[]{77}, "c05eb6") + i);
        }
    }

    public final class d implements Closeable {

        /* renamed from: a, reason: collision with root package name */
        public final InputStream[] f6836a;
        public final String[] b;

        public d(p4 p4Var, String str, long j, InputStream[] inputStreamArr, String[] strArr) {
            this.f6836a = inputStreamArr;
            this.b = strArr;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (InputStream inputStream : this.f6836a) {
                p4.a((Closeable) inputStream);
            }
        }
    }

    static {
        Charset.forName(ijiami_1011.s.s.s.d(new byte[]{49, 97, 36, Ascii.US, 94}, "d5b2f1"));
    }

    public p4(File file, int i, int i2, long j) {
        this.c = file;
        this.f = i;
        this.d = new File(file, ijiami_1011.s.s.s.d(new byte[]{94, 10, 65, 68, 89, 7, 13}, "4e467f"));
        this.e = new File(file, ijiami_1011.s.s.s.d(new byte[]{9, 94, 69, 65, 87, 86, 13, 75, 70, 93, 71}, "c10397"));
        this.g = i2;
        this.i = j;
    }

    public static void b(File file) {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public final void c() {
        b(this.e);
        Iterator<c> it = this.f6832a.values().iterator();
        while (it.hasNext()) {
            c next = it.next();
            int i = 0;
            if (next.d == null) {
                while (i < this.g) {
                    this.j += next.b[i];
                    i++;
                }
            } else {
                next.d = null;
                while (i < this.g) {
                    b(next.a(i));
                    b(next.b(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            if (this.l == null) {
                return;
            }
            Iterator it = new ArrayList(this.f6832a.values()).iterator();
            while (it.hasNext()) {
                b bVar = ((c) it.next()).d;
                if (bVar != null) {
                    bVar.a();
                }
            }
            f();
            this.l.close();
            this.l = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void d() {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(this.d), 8192);
        try {
            String a2 = a((InputStream) bufferedInputStream);
            String a3 = a((InputStream) bufferedInputStream);
            String a4 = a((InputStream) bufferedInputStream);
            String a5 = a((InputStream) bufferedInputStream);
            String a6 = a((InputStream) bufferedInputStream);
            if (!ijiami_1011.s.s.s.d(new byte[]{13, 92, 87, 0, 13, 69, 4, 75, 91, 95, Ascii.EM, 34, 8, 70, 94, 47, 16, 66, 34, 4, 81, 88, 82}, "a55cb7").equals(a2) || !ijiami_1011.s.s.s.d(new byte[]{87}, "fbe678").equals(a3) || !Integer.toString(this.f).equals(a4) || !Integer.toString(this.g).equals(a5) || !"".equals(a6)) {
                throw new IOException(ijiami_1011.s.s.s.d(new byte[]{67, 92, 6, Ascii.FS, 66, 4, 2, 17, 87, 84, Ascii.ETB, 12, 89, 71, 17, 10, 83, 13, 65, 13, 87, 81, 83, 3, 68, 8, 67, Utf8.REPLACEMENT_BYTE}, "62cd2a") + a2 + ijiami_1011.s.s.s.d(new byte[]{Ascii.GS, 17}, "11bf5c") + a3 + ijiami_1011.s.s.s.d(new byte[]{73, 70}, "efcfc7") + a5 + ijiami_1011.s.s.s.d(new byte[]{74, 16}, "f0c09a") + a6 + ijiami_1011.s.s.s.d(new byte[]{100}, "9e2b2a"));
            }
            while (true) {
                try {
                    c(a((InputStream) bufferedInputStream));
                } catch (EOFException unused) {
                    return;
                }
            }
        } finally {
            a((Closeable) bufferedInputStream);
        }
    }

    public final void e(String str) {
        if (str.contains(PPSLabelView.Code) || str.contains("\n") || str.contains("\r")) {
            throw new IllegalArgumentException(ijiami_1011.s.s.s.d(new byte[]{91, 80, 75, Ascii.SYN, 17, 84, Ascii.DC4, Ascii.SYN, 70, 16, 89, 9, 68, Ascii.NAK, 81, 10, 95, 77, 0, 12, 92, 16, 68, Ascii.SYN, 81, 86, 87, Ascii.SYN, 17, 86, 19, 69, 92, 85, SignedBytes.MAX_POWER_OF_TWO, 10, 89, 91, 87, Ascii.SYN, 11, Ascii.EM, 67}, "052e19") + str + ijiami_1011.s.s.s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO}, "b2d4c9"));
        }
    }

    public final void f() {
        while (this.j > this.i) {
            d(this.f6832a.entrySet().iterator().next().getKey());
        }
    }

    public static String a(InputStream inputStream) {
        StringBuilder sb = new StringBuilder(80);
        while (true) {
            int read = inputStream.read();
            if (read == -1) {
                throw new EOFException();
            }
            if (read == 10) {
                int length = sb.length();
                if (length > 0) {
                    int i = length - 1;
                    if (sb.charAt(i) == '\r') {
                        sb.setLength(i);
                    }
                }
                return sb.toString();
            }
            sb.append((char) read);
        }
    }

    public final boolean b() {
        int i = this.h;
        return i >= 2000 && i >= this.f6832a.size();
    }

    public synchronized boolean d(String str) {
        try {
            a();
            e(str);
            c cVar = this.f6832a.get(str);
            if (cVar != null && cVar.d == null) {
                for (int i = 0; i < this.g; i++) {
                    File a2 = cVar.a(i);
                    if (!a2.delete()) {
                        throw new IOException(ijiami_1011.s.s.s.d(new byte[]{83, 82, 80, 84, 87, 6, 65, 17, 93, 16, 83, 3, 89, 86, 77, 93, Ascii.DC2}, "53982b") + a2);
                    }
                    long j = this.j;
                    long[] jArr = cVar.b;
                    this.j = j - jArr[i];
                    jArr[i] = 0;
                }
                this.h++;
                this.l.append((CharSequence) (ijiami_1011.s.s.s.d(new byte[]{107, 38, 123, 125, 98, 35, 65}, "9c624f") + str + '\n'));
                this.f6832a.remove(str);
                if (b()) {
                    this.b.submit(this.m);
                }
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void e() {
        try {
            Writer writer = this.l;
            if (writer != null) {
                writer.close();
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(this.e), 8192);
            bufferedWriter.write(ijiami_1011.s.s.s.d(new byte[]{94, 92, 87, 85, 90, 16, 4, 75, 91, 95, Ascii.EM, 34, 91, 70, 94, 122, 71, Ascii.ETB, 34, 4, 81, 88, 82}, "25565b"));
            bufferedWriter.write("\n");
            bufferedWriter.write(ijiami_1011.s.s.s.d(new byte[]{3}, "2d8708"));
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.f));
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.g));
            bufferedWriter.write("\n");
            bufferedWriter.write("\n");
            for (c cVar : this.f6832a.values()) {
                if (cVar.d != null) {
                    bufferedWriter.write(ijiami_1011.s.s.s.d(new byte[]{114, 40, 97, 96, 60, 67}, "6a34ec") + cVar.f6835a + '\n');
                } else {
                    bufferedWriter.write(ijiami_1011.s.s.s.d(new byte[]{118, 120, 39, 116, 126, 16}, "54b500") + cVar.f6835a + cVar.a() + '\n');
                }
            }
            bufferedWriter.close();
            this.e.renameTo(this.d);
            this.l = new BufferedWriter(new FileWriter(this.d, true), 8192);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void a() {
        if (this.l == null) {
            throw new IllegalStateException(ijiami_1011.s.s.s.d(new byte[]{86, 89, 1, 14, 82, 67, 8, Ascii.SYN, Ascii.DC2, 83, 91, 9, 70, 93, 6}, "58bf7c"));
        }
    }

    public synchronized d b(String str) {
        a();
        e(str);
        c cVar = this.f6832a.get(str);
        if (cVar != null && cVar.c) {
            int i = this.g;
            InputStream[] inputStreamArr = new InputStream[i];
            String[] strArr = new String[i];
            for (int i2 = 0; i2 < this.g; i2++) {
                try {
                    strArr[i2] = cVar.a(i2).getAbsolutePath();
                    inputStreamArr[i2] = new FileInputStream(cVar.a(i2));
                } catch (FileNotFoundException unused) {
                    return null;
                }
            }
            this.h++;
            this.l.append((CharSequence) (ijiami_1011.s.s.s.d(new byte[]{48, 118, 121, 33, Ascii.ETB}, "b38e74") + str + '\n'));
            if (b()) {
                this.b.submit(this.m);
            }
            return new d(this, str, cVar.e, inputStreamArr, strArr);
        }
        return null;
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    public static void a(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            throw new IllegalArgumentException(ijiami_1011.s.s.s.d(new byte[]{10, 11, 66, 19, 85, 17, 5, 12, SignedBytes.MAX_POWER_OF_TWO, 85, 84, Ascii.DC2, 11, Ascii.SYN, 79, 9, Ascii.DC4}, "dd6341") + file);
        }
        for (File file2 : listFiles) {
            if (file2.isDirectory()) {
                a(file2);
            }
            if (!file2.delete()) {
                throw new IOException(ijiami_1011.s.s.s.d(new byte[]{4, 89, 90, 15, 81, 87, 65, 17, 93, 16, 83, 3, 14, 93, 71, 6, Ascii.DC4, 85, 8, 9, 87, 10, Ascii.ETB}, "b83c43") + file2);
            }
        }
    }

    public static void a(p4 p4Var, b bVar, boolean z) {
        synchronized (p4Var) {
            try {
                c cVar = bVar.f6834a;
                if (cVar.d != bVar) {
                    throw new IllegalStateException();
                }
                if (z && !cVar.c) {
                    for (int i = 0; i < p4Var.g; i++) {
                        if (!cVar.b(i).exists()) {
                            bVar.a();
                            throw new IllegalStateException(ijiami_1011.s.s.s.d(new byte[]{81, 1, 92, Ascii.NAK, 67, 82, 8, 1, 92, Ascii.ETB, 67, 70, 87, Ascii.ETB, 80, 0, Ascii.ETB, 83, 65, 3, 91, 92, 82, 70}, "4e5ac6") + i);
                        }
                    }
                }
                for (int i2 = 0; i2 < p4Var.g; i2++) {
                    File b2 = cVar.b(i2);
                    if (!z) {
                        b(b2);
                    } else if (b2.exists()) {
                        File a2 = cVar.a(i2);
                        b2.renameTo(a2);
                        long j = cVar.b[i2];
                        long length = a2.length();
                        cVar.b[i2] = length;
                        p4Var.j = (p4Var.j - j) + length;
                    }
                }
                p4Var.h++;
                cVar.d = null;
                if (cVar.c | z) {
                    cVar.c = true;
                    p4Var.l.write(ijiami_1011.s.s.s.d(new byte[]{117, 116, 115, 39, 44, Ascii.NAK}, "686fb5") + cVar.f6835a + cVar.a() + '\n');
                    if (z) {
                        long j2 = p4Var.k;
                        p4Var.k = 1 + j2;
                        cVar.e = j2;
                    }
                } else {
                    p4Var.f6832a.remove(cVar.f6835a);
                    p4Var.l.write(ijiami_1011.s.s.s.d(new byte[]{98, 113, 41, 45, 51, 118, 65}, "04dbe3") + cVar.f6835a + '\n');
                }
                if (p4Var.j > p4Var.i || p4Var.b()) {
                    p4Var.b.submit(p4Var.m);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(String str) {
        String[] split = str.split(PPSLabelView.Code);
        if (split.length < 2) {
            throw new IOException(ijiami_1011.s.s.s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 86, 6, SignedBytes.MAX_POWER_OF_TWO, 17, 82, 2, 17, 87, 84, Ascii.ETB, 12, 90, 77, 17, 86, 0, 91, 65, 9, 91, 94, 82, 92, Ascii.NAK}, "58c8a7") + str);
        }
        String str2 = split[1];
        if (split[0].equals(ijiami_1011.s.s.s.d(new byte[]{100, 33, 41, 43, 111, 36}, "6ddd9a")) && split.length == 2) {
            this.f6832a.remove(str2);
            return;
        }
        c cVar = this.f6832a.get(str2);
        if (cVar == null) {
            cVar = new c(str2);
            this.f6832a.put(str2, cVar);
        }
        if (split[0].equals(ijiami_1011.s.s.s.d(new byte[]{113, 121, 39, 35, 42}, "25bbda")) && split.length == this.g + 2) {
            cVar.c = true;
            cVar.d = null;
            int length = split.length;
            int length2 = split.length;
            if (2 > length) {
                throw new IllegalArgumentException();
            }
            if (2 <= length2) {
                int i = length - 2;
                int min = Math.min(i, length2 - 2);
                Object[] objArr = (Object[]) Array.newInstance(split.getClass().getComponentType(), i);
                System.arraycopy(split, 2, objArr, 0, min);
                String[] strArr = (String[]) objArr;
                if (strArr.length != p4.this.g) {
                    throw new IOException(ijiami_1011.s.s.s.d(new byte[]{76, 89, 82, SignedBytes.MAX_POWER_OF_TWO, 70, 0, 2, 17, 87, 84, Ascii.ETB, 12, 86, 66, 69, 86, 87, 9, 65, 9, 91, 94, 82, 92, Ascii.EM}, "97786e") + Arrays.toString(strArr));
                }
                for (int i2 = 0; i2 < strArr.length; i2++) {
                    try {
                        cVar.b[i2] = Long.parseLong(strArr[i2]);
                    } catch (NumberFormatException unused) {
                        throw new IOException(ijiami_1011.s.s.s.d(new byte[]{Ascii.ETB, 89, 84, Ascii.ESC, 71, 3, 2, 17, 87, 84, Ascii.ETB, 12, 13, 66, 67, 13, 86, 10, 65, 9, 91, 94, 82, 92, 66}, "b71c7f") + Arrays.toString(strArr));
                    }
                }
                return;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
        if (split[0].equals(ijiami_1011.s.s.s.d(new byte[]{113, 40, 96, 101, 60}, "5a21e5")) && split.length == 2) {
            cVar.d = new b(cVar);
        } else {
            if (split[0].equals(ijiami_1011.s.s.s.d(new byte[]{51, 114, 116, 118}, "a7525d")) && split.length == 2) {
                return;
            }
            throw new IOException(ijiami_1011.s.s.s.d(new byte[]{68, 88, 81, Ascii.FS, 73, 81, 2, 17, 87, 84, Ascii.ETB, 12, 94, 67, 70, 10, 88, 88, 65, 9, 91, 94, 82, 92, 17}, "164d94") + str);
        }
    }

    public b a(String str) {
        synchronized (this) {
            try {
                a();
                e(str);
                c cVar = this.f6832a.get(str);
                if (cVar == null) {
                    cVar = new c(str);
                    this.f6832a.put(str, cVar);
                } else if (cVar.d != null) {
                    return null;
                }
                b bVar = new b(cVar);
                cVar.d = bVar;
                this.l.write(ijiami_1011.s.s.s.d(new byte[]{39, 125, 54, 96, 109, 65}, "c4d44a") + str + '\n');
                this.l.flush();
                return bVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static p4 a(File file, int i, int i2, long j) {
        if (j <= 0) {
            throw new IllegalArgumentException(ijiami_1011.s.s.s.d(new byte[]{12, 81, 76, 55, 13, Ascii.FS, 4, 69, 14, 13, Ascii.ETB, 86}, "a04ddf"));
        }
        if (i2 <= 0) {
            throw new IllegalArgumentException(ijiami_1011.s.s.s.d(new byte[]{Ascii.NAK, 84, 89, SignedBytes.MAX_POWER_OF_TWO, 86, 38, 14, 16, 92, 68, Ascii.ETB, 90, 94, Ascii.NAK, 5}, "c5553e"));
        }
        p4 p4Var = new p4(file, i, i2, j);
        if (p4Var.d.exists()) {
            try {
                try {
                    p4Var.d();
                    p4Var.c();
                    p4Var.l = new BufferedWriter(new FileWriter(p4Var.d, true), 8192);
                    return p4Var;
                } catch (IOException | IllegalArgumentException unused) {
                }
            } catch (Exception unused2) {
                p4Var.close();
                a(p4Var.c);
            }
        }
        file.mkdirs();
        p4 p4Var2 = new p4(file, i, i2, j);
        p4Var2.e();
        return p4Var2;
    }
}
