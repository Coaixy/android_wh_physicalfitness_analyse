package com.tianmu.e.p;

import android.annotation.TargetApi;
import android.os.StrictMode;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.obs.services.internal.Constants;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class a implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    private final File f10857a;
    private final File b;
    private final File c;
    private final File d;
    private final int e;
    private long f;
    private final int g;
    private Writer i;
    private int k;
    private long h = 0;
    private final LinkedHashMap<String, d> j = new LinkedHashMap<>(0, 0.75f, true);
    private long l = 0;
    final ThreadPoolExecutor m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b(null));
    private final Callable<Void> n = new CallableC1105a(this);

    /* renamed from: com.tianmu.e.p.a$a, reason: collision with other inner class name */
    public class CallableC1105a implements Callable<Void> {

        /* renamed from: a, reason: collision with root package name */
        final a f10858a;

        public CallableC1105a(a aVar) {
            this.f10858a = aVar;
        }

        @Override // java.util.concurrent.Callable
        public Void call() {
            synchronized (this.f10858a) {
                try {
                    if (this.f10858a.i != null) {
                        this.f10858a.g();
                        if (this.f10858a.c()) {
                            this.f10858a.f();
                            this.f10858a.k = 0;
                        }
                    }
                } finally {
                }
            }
            return null;
        }
    }

    public static final class b implements ThreadFactory {
        private b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread;
            synchronized (this) {
                thread = new Thread(runnable, "glide-disk-lru-cache-thread");
                thread.setPriority(1);
            }
            return thread;
        }

        public /* synthetic */ b(CallableC1105a callableC1105a) {
            this();
        }
    }

    public final class c {

        /* renamed from: a, reason: collision with root package name */
        private final d f10859a;
        private final boolean[] b;
        private boolean c;
        final a d;

        private c(a aVar, d dVar) {
            this.d = aVar;
            this.f10859a = dVar;
            this.b = dVar.e ? null : new boolean[aVar.g];
        }

        public void b() {
            if (this.c) {
                return;
            }
            try {
                a();
            } catch (IOException unused) {
            }
        }

        public void c() {
            this.d.a(this, true);
            this.c = true;
        }

        public /* synthetic */ c(a aVar, d dVar, CallableC1105a callableC1105a) {
            this(aVar, dVar);
        }

        public File a(int i) {
            File b;
            synchronized (this.d) {
                try {
                    if (this.f10859a.f != this) {
                        throw new IllegalStateException();
                    }
                    if (!this.f10859a.e) {
                        this.b[i] = true;
                    }
                    b = this.f10859a.b(i);
                    this.d.f10857a.mkdirs();
                } catch (Throwable th) {
                    throw th;
                }
            }
            return b;
        }

        public void a() {
            this.d.a(this, false);
        }
    }

    public final class d {

        /* renamed from: a, reason: collision with root package name */
        private final String f10860a;
        private final long[] b;
        File[] c;
        File[] d;
        private boolean e;
        private c f;
        private long g;
        final a h;

        private d(a aVar, String str) {
            this.h = aVar;
            this.f10860a = str;
            this.b = new long[aVar.g];
            this.c = new File[aVar.g];
            this.d = new File[aVar.g];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i = 0; i < aVar.g; i++) {
                sb.append(i);
                this.c[i] = new File(aVar.f10857a, sb.toString());
                sb.append(".tmp");
                this.d[i] = new File(aVar.f10857a, sb.toString());
                sb.setLength(length);
            }
        }

        public File b(int i) {
            return this.d[i];
        }

        public /* synthetic */ d(a aVar, String str, CallableC1105a callableC1105a) {
            this(aVar, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(String[] strArr) {
            if (strArr.length != this.h.g) {
                a(strArr);
                throw null;
            }
            for (int i = 0; i < strArr.length; i++) {
                try {
                    this.b[i] = Long.parseLong(strArr[i]);
                } catch (NumberFormatException unused) {
                    a(strArr);
                    throw null;
                }
            }
        }

        public File a(int i) {
            return this.c[i];
        }

        private IOException a(String[] strArr) {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        public String a() {
            StringBuilder sb = new StringBuilder();
            for (long j : this.b) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }
    }

    public final class e {

        /* renamed from: a, reason: collision with root package name */
        private final File[] f10861a;

        private e(a aVar, String str, long j, File[] fileArr, long[] jArr) {
            this.f10861a = fileArr;
        }

        public File a(int i) {
            return this.f10861a[i];
        }

        public /* synthetic */ e(a aVar, String str, long j, File[] fileArr, long[] jArr, CallableC1105a callableC1105a) {
            this(aVar, str, j, fileArr, jArr);
        }
    }

    private a(File file, int i, int i2, long j) {
        this.f10857a = file;
        this.e = i;
        this.b = new File(file, "journal");
        this.c = new File(file, "journal.tmp");
        this.d = new File(file, "journal.bkp");
        this.g = i2;
        this.f = j;
    }

    private void e() {
        com.tianmu.e.p.b bVar = new com.tianmu.e.p.b(new FileInputStream(this.b), com.tianmu.e.p.c.f10864a);
        try {
            String b2 = bVar.b();
            String b3 = bVar.b();
            String b4 = bVar.b();
            String b5 = bVar.b();
            String b6 = bVar.b();
            if (!"libcore.io.DiskLruCache".equals(b2) || !"1".equals(b3) || !Integer.toString(this.e).equals(b4) || !Integer.toString(this.g).equals(b5) || !"".equals(b6)) {
                throw new IOException("unexpected journal header: [" + b2 + ", " + b3 + ", " + b5 + ", " + b6 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    d(bVar.b());
                    i++;
                } catch (EOFException unused) {
                    this.k = i - this.j.size();
                    if (bVar.a()) {
                        f();
                    } else {
                        this.i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.b, true), com.tianmu.e.p.c.f10864a));
                    }
                    com.tianmu.e.p.c.a(bVar);
                    return;
                }
            }
        } catch (Throwable th) {
            com.tianmu.e.p.c.a(bVar);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        synchronized (this) {
            try {
                Writer writer = this.i;
                if (writer != null) {
                    a(writer);
                }
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.c), com.tianmu.e.p.c.f10864a));
                try {
                    bufferedWriter.write("libcore.io.DiskLruCache");
                    bufferedWriter.write("\n");
                    bufferedWriter.write("1");
                    bufferedWriter.write("\n");
                    bufferedWriter.write(Integer.toString(this.e));
                    bufferedWriter.write("\n");
                    bufferedWriter.write(Integer.toString(this.g));
                    bufferedWriter.write("\n");
                    bufferedWriter.write("\n");
                    for (d dVar : this.j.values()) {
                        bufferedWriter.write(dVar.f != null ? "DIRTY " + dVar.f10860a + '\n' : "CLEAN " + dVar.f10860a + dVar.a() + '\n');
                    }
                    a(bufferedWriter);
                    if (this.b.exists()) {
                        a(this.b, this.d, true);
                    }
                    a(this.c, this.b, false);
                    this.d.delete();
                    this.i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.b, true), com.tianmu.e.p.c.f10864a));
                } catch (Throwable th) {
                    a(bufferedWriter);
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        while (this.h > this.f) {
            c(this.j.entrySet().iterator().next().getKey());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            try {
                if (this.i != null) {
                    Iterator it = new ArrayList(this.j.values()).iterator();
                    while (it.hasNext()) {
                        d dVar = (d) it.next();
                        if (dVar.f != null) {
                            dVar.f.a();
                        }
                    }
                    g();
                    a(this.i);
                    this.i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c() {
        int i = this.k;
        return i >= 2000 && i >= this.j.size();
    }

    private void d() {
        a(this.c);
        Iterator<d> it = this.j.values().iterator();
        while (it.hasNext()) {
            d next = it.next();
            int i = 0;
            if (next.f == null) {
                while (i < this.g) {
                    this.h += next.b[i];
                    i++;
                }
            } else {
                next.f = null;
                while (i < this.g) {
                    a(next.a(i));
                    a(next.b(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    public c a(String str) {
        return a(str, -1L);
    }

    public e b(String str) {
        e eVar;
        synchronized (this) {
            try {
                b();
                d dVar = this.j.get(str);
                if (dVar != null && dVar.e) {
                    for (File file : dVar.c) {
                        if (file.exists()) {
                        }
                    }
                    this.k++;
                    this.i.append((CharSequence) Constants.PERMISSION_READ);
                    this.i.append(' ');
                    this.i.append((CharSequence) str);
                    this.i.append('\n');
                    if (c()) {
                        this.m.submit(this.n);
                    }
                    eVar = new e(this, str, dVar.g, dVar.c, dVar.b, null);
                }
                eVar = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.tianmu.e.p.a$a] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    private c a(String str, long j) {
        c cVar;
        synchronized (this) {
            try {
                b();
                d dVar = this.j.get(str);
                cVar = 0;
                cVar = 0;
                cVar = 0;
                if (j == -1 || (dVar != null && dVar.g == j)) {
                    if (dVar == null) {
                        dVar = new d(this, str, cVar);
                        this.j.put(str, dVar);
                    } else if (dVar.f != null) {
                    }
                    c cVar2 = new c(this, dVar, cVar);
                    dVar.f = cVar2;
                    this.i.append((CharSequence) "DIRTY");
                    this.i.append(' ');
                    this.i.append((CharSequence) str);
                    this.i.append('\n');
                    b(this.i);
                    cVar = cVar2;
                }
            } finally {
            }
        }
        return cVar;
    }

    private void b() {
        if (this.i == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    private void d(String str) {
        String substring;
        int indexOf = str.indexOf(32);
        if (indexOf == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i = indexOf + 1;
        int indexOf2 = str.indexOf(32, i);
        if (indexOf2 == -1) {
            substring = str.substring(i);
            if (indexOf == 6 && str.startsWith("REMOVE")) {
                this.j.remove(substring);
                return;
            }
        } else {
            substring = str.substring(i, indexOf2);
        }
        d dVar = this.j.get(substring);
        CallableC1105a callableC1105a = null;
        if (dVar == null) {
            dVar = new d(this, substring, callableC1105a);
            this.j.put(substring, dVar);
        }
        if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
            String[] split = str.substring(indexOf2 + 1).split(PPSLabelView.Code);
            dVar.e = true;
            dVar.f = null;
            dVar.b(split);
            return;
        }
        if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
            dVar.f = new c(this, dVar, callableC1105a);
            return;
        }
        if (indexOf2 == -1 && indexOf == 4 && str.startsWith(Constants.PERMISSION_READ)) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    public boolean c(String str) {
        boolean z;
        synchronized (this) {
            try {
                b();
                d dVar = this.j.get(str);
                z = false;
                z = false;
                if (dVar != null && dVar.f == null) {
                    for (int i = 0; i < this.g; i++) {
                        File a2 = dVar.a(i);
                        if (a2.exists() && !a2.delete()) {
                            throw new IOException("failed to delete " + a2);
                        }
                        this.h -= dVar.b[i];
                        dVar.b[i] = 0;
                    }
                    z = true;
                    z = true;
                    this.k++;
                    this.i.append((CharSequence) "REMOVE");
                    this.i.append(' ');
                    this.i.append((CharSequence) str);
                    this.i.append('\n');
                    this.j.remove(str);
                    if (c()) {
                        this.m.submit(this.n);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public static a a(File file, int i, int i2, long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i2 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                a(file2, file3, false);
            }
        }
        a aVar = new a(file, i, i2, j);
        if (aVar.b.exists()) {
            try {
                aVar.e();
                aVar.d();
                return aVar;
            } catch (IOException e2) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e2.getMessage() + ", removing");
                aVar.a();
            }
        }
        file.mkdirs();
        a aVar2 = new a(file, i, i2, j);
        aVar2.f();
        return aVar2;
    }

    @TargetApi(26)
    private static void b(Writer writer) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public void a() {
        close();
        com.tianmu.e.p.c.a(this.f10857a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(c cVar, boolean z) {
        synchronized (this) {
            try {
                d dVar = cVar.f10859a;
                if (dVar.f != cVar) {
                    throw new IllegalStateException();
                }
                if (z && !dVar.e) {
                    for (int i = 0; i < this.g; i++) {
                        if (!cVar.b[i]) {
                            cVar.a();
                            throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                        }
                        if (!dVar.b(i).exists()) {
                            cVar.a();
                            break;
                        }
                    }
                }
                for (int i2 = 0; i2 < this.g; i2++) {
                    File b2 = dVar.b(i2);
                    if (!z) {
                        a(b2);
                    } else if (b2.exists()) {
                        File a2 = dVar.a(i2);
                        b2.renameTo(a2);
                        long j = dVar.b[i2];
                        long length = a2.length();
                        dVar.b[i2] = length;
                        this.h = (this.h - j) + length;
                    }
                }
                this.k++;
                dVar.f = null;
                if (!(dVar.e | z)) {
                    this.j.remove(dVar.f10860a);
                    this.i.append((CharSequence) "REMOVE");
                    this.i.append(' ');
                    this.i.append((CharSequence) dVar.f10860a);
                    this.i.append('\n');
                } else {
                    dVar.e = true;
                    this.i.append((CharSequence) "CLEAN");
                    this.i.append(' ');
                    this.i.append((CharSequence) dVar.f10860a);
                    this.i.append((CharSequence) dVar.a());
                    this.i.append('\n');
                    if (z) {
                        long j2 = this.l;
                        this.l = 1 + j2;
                        dVar.g = j2;
                    }
                }
                b(this.i);
                if (this.h > this.f || c()) {
                    this.m.submit(this.n);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void a(File file) {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private static void a(File file, File file2, boolean z) {
        if (z) {
            a(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    @TargetApi(26)
    private static void a(Writer writer) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }
}
