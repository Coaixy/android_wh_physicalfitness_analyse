package com.kwad.sdk.core.diskcache.a;

import com.huawei.openalliance.ad.views.PPSLabelView;
import com.kwad.sdk.utils.y;
import com.obs.services.internal.Constants;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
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
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a implements Closeable {
    static final Pattern aQD = Pattern.compile("[a-z0-9_-]{1,64}");
    private static final OutputStream aQR = new OutputStream() { // from class: com.kwad.sdk.core.diskcache.a.a.3
        @Override // java.io.OutputStream
        public final void write(int i) {
        }
    };
    private final File aQE;
    private final File aQF;
    private final File aQG;
    private final File aQH;
    private final int aQI;
    private int aQJ;
    private final int aQK;
    private Writer aQL;
    private int aQN;
    private long maxSize;
    private long size = 0;
    private int ahQ = 0;
    private final LinkedHashMap<String, b> aQM = new LinkedHashMap<>(0, 0.75f, true);
    private long aQO = 0;
    final ThreadPoolExecutor aQP = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.kwad.sdk.core.diskcache.a.a.1
        private final AtomicInteger poolNumber = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, "ksad-DiskLruCache-" + this.poolNumber.getAndIncrement());
        }
    });
    private final Callable<Void> aQQ = new Callable<Void>() { // from class: com.kwad.sdk.core.diskcache.a.a.2
        /* JADX INFO: Access modifiers changed from: private */
        @Override // java.util.concurrent.Callable
        /* renamed from: Lh, reason: merged with bridge method [inline-methods] */
        public Void call() {
            synchronized (a.this) {
                try {
                    if (a.this.aQL == null) {
                        return null;
                    }
                    a.this.trimToSize();
                    a.this.Ln();
                    if (a.this.Lm()) {
                        a.this.Lk();
                        a.a(a.this, 0);
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    };

    /* renamed from: com.kwad.sdk.core.diskcache.a.a$a, reason: collision with other inner class name */
    public final class C0782a {
        private final b aQT;
        private final boolean[] aQU;
        private boolean aQV;
        private boolean aQW;

        /* renamed from: com.kwad.sdk.core.diskcache.a.a$a$a, reason: collision with other inner class name */
        public class C0783a extends FilterOutputStream {
            public /* synthetic */ C0783a(C0782a c0782a, OutputStream outputStream, byte b) {
                this(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    C0782a.b(C0782a.this, true);
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public final void flush() {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    C0782a.b(C0782a.this, true);
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(int i) {
                try {
                    ((FilterOutputStream) this).out.write(i);
                } catch (IOException unused) {
                    C0782a.b(C0782a.this, true);
                }
            }

            private C0783a(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(byte[] bArr, int i, int i2) {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i, i2);
                } catch (IOException unused) {
                    C0782a.b(C0782a.this, true);
                }
            }
        }

        public /* synthetic */ C0782a(a aVar, b bVar, byte b) {
            this(bVar);
        }

        public static /* synthetic */ boolean b(C0782a c0782a, boolean z) {
            c0782a.aQV = true;
            return true;
        }

        public final void abort() {
            a.this.a(this, false);
        }

        public final void commit() {
            if (this.aQV) {
                a.this.a(this, false);
                a.this.remove(this.aQT.key);
            } else {
                a.this.a(this, true);
            }
            this.aQW = true;
        }

        public final OutputStream ei(int i) {
            FileOutputStream fileOutputStream;
            C0783a c0783a;
            synchronized (a.this) {
                try {
                    if (this.aQT.aRa != this) {
                        throw new IllegalStateException();
                    }
                    byte b = 0;
                    if (!this.aQT.aQZ) {
                        this.aQU[0] = true;
                    }
                    File ek = this.aQT.ek(0);
                    try {
                        fileOutputStream = new FileOutputStream(ek);
                    } catch (FileNotFoundException unused) {
                        a.this.aQE.mkdirs();
                        try {
                            fileOutputStream = new FileOutputStream(ek);
                        } catch (FileNotFoundException unused2) {
                            return a.aQR;
                        }
                    }
                    c0783a = new C0783a(this, fileOutputStream, b);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return c0783a;
        }

        private C0782a(b bVar) {
            this.aQT = bVar;
            this.aQU = bVar.aQZ ? null : new boolean[a.this.aQK];
        }
    }

    public final class b {
        private final long[] aQY;
        private boolean aQZ;
        private C0782a aRa;
        private long aRb;
        private final String key;

        public /* synthetic */ b(a aVar, String str, byte b) {
            this(str);
        }

        public final String Lp() {
            StringBuilder sb = new StringBuilder();
            for (long j : this.aQY) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        public final File ej(int i) {
            return new File(a.this.aQE, this.key + i);
        }

        public final File ek(int i) {
            return new File(a.this.aQE, this.key + i + ".tmp");
        }

        private b(String str) {
            this.key = str;
            this.aQY = new long[a.this.aQK];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(String[] strArr) {
            if (strArr.length != a.this.aQK) {
                throw c(strArr);
            }
            for (int i = 0; i < strArr.length; i++) {
                try {
                    this.aQY[i] = Long.parseLong(strArr[i]);
                } catch (NumberFormatException unused) {
                    throw c(strArr);
                }
            }
        }

        private static IOException c(String[] strArr) {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        public static /* synthetic */ boolean a(b bVar, boolean z) {
            bVar.aQZ = true;
            return true;
        }
    }

    public final class c implements Closeable {
        private final long[] aQY;
        private final long aRb;
        private File[] aRc;
        private final InputStream[] aRd;
        private final String key;

        public /* synthetic */ c(a aVar, String str, long j, File[] fileArr, InputStream[] inputStreamArr, long[] jArr, byte b) {
            this(str, j, fileArr, inputStreamArr, jArr);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            for (InputStream inputStream : this.aRd) {
                com.kwad.sdk.crash.utils.b.closeQuietly(inputStream);
            }
        }

        public final File el(int i) {
            return this.aRc[0];
        }

        private c(String str, long j, File[] fileArr, InputStream[] inputStreamArr, long[] jArr) {
            this.key = str;
            this.aRb = j;
            this.aRc = fileArr;
            this.aRd = inputStreamArr;
            this.aQY = jArr;
        }
    }

    private a(File file, int i, int i2, long j, int i3) {
        this.aQE = file;
        this.aQI = i;
        this.aQF = new File(file, "journal");
        this.aQG = new File(file, "journal.tmp");
        this.aQH = new File(file, "journal.bkp");
        this.aQK = i2;
        this.maxSize = j;
        this.aQJ = i3;
    }

    private void Li() {
        com.kwad.sdk.core.diskcache.a.b bVar = new com.kwad.sdk.core.diskcache.a.b(new FileInputStream(this.aQF), com.kwad.sdk.crash.utils.a.US_ASCII);
        try {
            String readLine = bVar.readLine();
            String readLine2 = bVar.readLine();
            String readLine3 = bVar.readLine();
            String readLine4 = bVar.readLine();
            String readLine5 = bVar.readLine();
            if (!"libcore.io.DiskLruCache".equals(readLine) || !"1".equals(readLine2) || !Integer.toString(this.aQI).equals(readLine3) || !Integer.toString(this.aQK).equals(readLine4) || !"".equals(readLine5)) {
                throw new IOException("unexpected journal header: [" + readLine + ", " + readLine2 + ", " + readLine4 + ", " + readLine5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    ek(bVar.readLine());
                    i++;
                } catch (EOFException unused) {
                    this.aQN = i - this.aQM.size();
                    com.kwad.sdk.crash.utils.b.closeQuietly(bVar);
                    return;
                }
            }
        } catch (Throwable th) {
            com.kwad.sdk.crash.utils.b.closeQuietly(bVar);
            throw th;
        }
    }

    private void Lj() {
        p(this.aQG);
        Iterator<b> it = this.aQM.values().iterator();
        while (it.hasNext()) {
            b next = it.next();
            int i = 0;
            if (next.aRa == null) {
                while (i < this.aQK) {
                    this.size += next.aQY[i];
                    this.ahQ++;
                    i++;
                }
            } else {
                next.aRa = null;
                while (i < this.aQK) {
                    p(next.ej(i));
                    p(next.ek(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void Lk() {
        try {
            Writer writer = this.aQL;
            if (writer != null) {
                com.kwad.sdk.crash.utils.b.closeQuietly(writer);
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.aQG), com.kwad.sdk.crash.utils.a.US_ASCII));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.aQI));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.aQK));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (b bVar : this.aQM.values()) {
                    if (bVar.aRa != null) {
                        bufferedWriter.write("DIRTY " + bVar.key + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + bVar.key + bVar.Lp() + '\n');
                    }
                }
                com.kwad.sdk.crash.utils.b.closeQuietly(bufferedWriter);
                if (this.aQF.exists()) {
                    a(this.aQF, this.aQH, true);
                }
                a(this.aQG, this.aQF, false);
                this.aQH.delete();
                this.aQL = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.aQF, true), com.kwad.sdk.crash.utils.a.US_ASCII));
            } catch (Throwable th) {
                com.kwad.sdk.crash.utils.b.closeQuietly(bufferedWriter);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Lm() {
        int i = this.aQN;
        return i >= 2000 && i >= this.aQM.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ln() {
        while (this.ahQ > this.aQJ) {
            remove(this.aQM.entrySet().iterator().next().getKey());
        }
    }

    public static /* synthetic */ int a(a aVar, int i) {
        aVar.aQN = 0;
        return 0;
    }

    private void checkNotClosed() {
        if (this.aQL == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    private void ek(String str) {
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
                this.aQM.remove(substring);
                return;
            }
        } else {
            substring = str.substring(i, indexOf2);
        }
        b bVar = this.aQM.get(substring);
        byte b2 = 0;
        if (bVar == null) {
            bVar = new b(this, substring, b2);
            this.aQM.put(substring, bVar);
        }
        if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
            String[] split = str.substring(indexOf2 + 1).split(PPSLabelView.Code);
            b.a(bVar, true);
            bVar.aRa = null;
            bVar.b(split);
            return;
        }
        if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
            bVar.aRa = new C0782a(this, bVar, b2);
        } else {
            if (indexOf2 == -1 && indexOf == 4 && str.startsWith(Constants.PERMISSION_READ)) {
                return;
            }
            throw new IOException("unexpected journal line: " + str);
        }
    }

    private static void en(String str) {
        if (aQD.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,64}: \"" + str + "\"");
    }

    private static void p(File file) {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trimToSize() {
        while (this.size > this.maxSize) {
            remove(this.aQM.entrySet().iterator().next().getKey());
        }
    }

    public final synchronized int Ll() {
        return this.aQJ;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.aQL == null) {
                return;
            }
            Iterator it = new ArrayList(this.aQM.values()).iterator();
            while (it.hasNext()) {
                b bVar = (b) it.next();
                if (bVar.aRa != null) {
                    bVar.aRa.abort();
                }
            }
            trimToSize();
            Ln();
            com.kwad.sdk.crash.utils.b.closeQuietly(this.aQL);
            this.aQL = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void delete() {
        close();
        y.deleteContents(this.aQE);
    }

    public final synchronized c el(String str) {
        InputStream inputStream;
        if (this.aQL == null) {
            return null;
        }
        en(str);
        b bVar = this.aQM.get(str);
        if (bVar == null) {
            return null;
        }
        if (!bVar.aQZ) {
            return null;
        }
        int i = this.aQK;
        File[] fileArr = new File[i];
        InputStream[] inputStreamArr = new InputStream[i];
        for (int i2 = 0; i2 < this.aQK; i2++) {
            try {
                File ej = bVar.ej(i2);
                fileArr[i2] = ej;
                inputStreamArr[i2] = new FileInputStream(ej);
            } catch (FileNotFoundException unused) {
                for (int i3 = 0; i3 < this.aQK && (inputStream = inputStreamArr[i3]) != null; i3++) {
                    com.kwad.sdk.crash.utils.b.closeQuietly(inputStream);
                }
                return null;
            }
        }
        this.aQN++;
        this.aQL.append((CharSequence) ("READ " + str + '\n'));
        if (Lm()) {
            this.aQP.submit(this.aQQ);
        }
        return new c(this, str, bVar.aRb, fileArr, inputStreamArr, bVar.aQY, (byte) 0);
    }

    public final C0782a em(String str) {
        return e(str, -1L);
    }

    public final synchronized void flush() {
        checkNotClosed();
        trimToSize();
        Ln();
        this.aQL.flush();
    }

    public final File getDirectory() {
        return this.aQE;
    }

    public final synchronized long getMaxSize() {
        return this.maxSize;
    }

    public final synchronized boolean remove(String str) {
        try {
            checkNotClosed();
            en(str);
            b bVar = this.aQM.get(str);
            if (bVar != null && bVar.aRa == null) {
                for (int i = 0; i < this.aQK; i++) {
                    File ej = bVar.ej(i);
                    if (ej.exists() && !ej.delete()) {
                        throw new IOException("failed to delete " + ej);
                    }
                    this.size -= bVar.aQY[i];
                    this.ahQ--;
                    bVar.aQY[i] = 0;
                }
                this.aQN++;
                this.aQL.append((CharSequence) ("REMOVE " + str + '\n'));
                this.aQM.remove(str);
                if (Lm()) {
                    this.aQP.submit(this.aQQ);
                }
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized C0782a e(String str, long j) {
        try {
            checkNotClosed();
            en(str);
            b bVar = this.aQM.get(str);
            byte b2 = 0;
            if (bVar == null) {
                bVar = new b(this, str, b2);
                this.aQM.put(str, bVar);
            } else if (bVar.aRa != null) {
                return null;
            }
            C0782a c0782a = new C0782a(this, bVar, b2);
            bVar.aRa = c0782a;
            this.aQL.write("DIRTY " + str + '\n');
            this.aQL.flush();
            return c0782a;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static a a(File file, int i, int i2, long j) {
        return a(file, 1, 1, 209715200L, Integer.MAX_VALUE);
    }

    public static a a(File file, int i, int i2, long j, int i3) {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i3 <= 0) {
            throw new IllegalArgumentException("maxFileCount <= 0");
        }
        if (i2 > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else {
                    a(file2, file3, false);
                }
            }
            a aVar = new a(file, i, i2, j, i3);
            if (aVar.aQF.exists()) {
                try {
                    aVar.Li();
                    aVar.Lj();
                    aVar.aQL = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(aVar.aQF, true), com.kwad.sdk.crash.utils.a.US_ASCII));
                    return aVar;
                } catch (IOException e) {
                    System.out.println("DiskLruCache " + file + " is corrupt: " + e.getMessage() + ", removing");
                    aVar.delete();
                }
            }
            file.mkdirs();
            a aVar2 = new a(file, i, i2, j, i3);
            aVar2.Lk();
            return aVar2;
        }
        throw new IllegalArgumentException("valueCount <= 0");
    }

    private static void a(File file, File file2, boolean z) {
        if (z) {
            p(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(C0782a c0782a, boolean z) {
        b bVar = c0782a.aQT;
        if (bVar.aRa == c0782a) {
            if (z && !bVar.aQZ) {
                for (int i = 0; i < this.aQK; i++) {
                    if (c0782a.aQU[i]) {
                        if (!bVar.ek(i).exists()) {
                            c0782a.abort();
                            return;
                        }
                    } else {
                        c0782a.abort();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                    }
                }
            }
            for (int i2 = 0; i2 < this.aQK; i2++) {
                File ek = bVar.ek(i2);
                if (z) {
                    if (ek.exists()) {
                        File ej = bVar.ej(i2);
                        ek.renameTo(ej);
                        long j = bVar.aQY[i2];
                        long length = ej.length();
                        bVar.aQY[i2] = length;
                        this.size = (this.size - j) + length;
                        this.ahQ++;
                    }
                } else {
                    p(ek);
                }
            }
            this.aQN++;
            bVar.aRa = null;
            if (!(bVar.aQZ | z)) {
                this.aQM.remove(bVar.key);
                this.aQL.write("REMOVE " + bVar.key + '\n');
            } else {
                b.a(bVar, true);
                this.aQL.write("CLEAN " + bVar.key + bVar.Lp() + '\n');
                if (z) {
                    long j2 = this.aQO;
                    this.aQO = 1 + j2;
                    bVar.aRb = j2;
                }
            }
            this.aQL.flush();
            if (this.size > this.maxSize || this.ahQ > this.aQJ || Lm()) {
                this.aQP.submit(this.aQQ);
            }
            return;
        }
        throw new IllegalStateException();
    }
}
