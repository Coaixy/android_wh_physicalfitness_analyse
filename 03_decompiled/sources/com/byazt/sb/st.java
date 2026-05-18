package com.byazt.sb;

import com.alibaba.idst.nui.FileUtil;
import com.byazt.hd.ax;
import com.huawei.openalliance.ad.views.PPSLabelView;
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
import java.util.concurrent.ExecutorService;
import java.util.regex.Pattern;

@com.byazt.od.st(st = {0, 1, 1435, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class st implements Closeable {
    public int ax;
    public final int dm;
    public final File eb;
    public final ExecutorService ix;
    public final File k;
    public long lg;
    public final int m;
    public final File mi;
    public final File re;
    public Writer sl;
    public static final Pattern st = Pattern.compile("[a-z0-9_-]{1,120}");
    public static final OutputStream l = new OutputStream() { // from class: com.byazt.sb.st.2
        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
        }
    };
    public long v = 0;
    public final LinkedHashMap<String, ix> t = new LinkedHashMap<>(0, 0.75f, true);
    public long ek = -1;
    public long e = 0;
    public final Callable<Void> iy = new Callable<Void>() { // from class: com.byazt.sb.st.1
        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            synchronized (st.this) {
                try {
                    if (st.this.sl == null) {
                        return null;
                    }
                    st.this.mi();
                    if (st.this.eb()) {
                        st.this.k();
                        st.this.ax = 0;
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    };

    @com.byazt.od.st(st = {0, 1, 1435, 100})
    public final class ix {
        public C0266st eb;
        public final String ix;
        public boolean k;
        public final long[] l;
        public long re;

        private ix(String str) {
            this.ix = str;
            this.l = new long[st.this.m];
        }

        private IOException ix(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        public File ix(int i) {
            return new File(st.this.k, this.ix + FileUtil.FILE_EXTENSION_SEPARATOR + i + ".tmp");
        }

        public String st() throws IOException {
            StringBuilder sb = new StringBuilder();
            for (long j : this.l) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void st(String[] strArr) throws IOException {
            if (strArr.length == st.this.m) {
                for (int i = 0; i < strArr.length; i++) {
                    try {
                        this.l[i] = Long.parseLong(strArr[i]);
                    } catch (NumberFormatException unused) {
                        throw ix(strArr);
                    }
                }
                return;
            }
            throw ix(strArr);
        }

        public File st(int i) {
            return new File(st.this.k, this.ix + FileUtil.FILE_EXTENSION_SEPARATOR + i);
        }
    }

    @com.byazt.od.st(st = {0, 1, 1435, 69})
    public final class l implements Closeable {
        public final long[] eb;
        public final String ix;
        public final InputStream[] k;
        public final long l;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (InputStream inputStream : this.k) {
                com.byazt.mo.ix.st(inputStream);
            }
        }

        public InputStream st(int i) {
            return this.k[i];
        }

        private l(String str, long j, InputStream[] inputStreamArr, long[] jArr) {
            this.ix = str;
            this.l = j;
            this.k = inputStreamArr;
            this.eb = jArr;
        }
    }

    @com.byazt.od.st(st = {0, 1, 1435, 230})
    /* renamed from: com.byazt.sb.st$st, reason: collision with other inner class name */
    public final class C0266st {
        public boolean eb;
        public final ix ix;
        public boolean k;
        public final boolean[] l;

        @com.byazt.od.st(st = {0, 1, 1435, 1270})
        /* renamed from: com.byazt.sb.st$st$st, reason: collision with other inner class name */
        public class C0267st extends FilterOutputStream {
            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    C0266st.this.k = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public void flush() {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    C0266st.this.k = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i) {
                try {
                    ((FilterOutputStream) this).out.write(i);
                } catch (IOException unused) {
                    C0266st.this.k = true;
                }
            }

            private C0267st(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i, i2);
                } catch (IOException unused) {
                    C0266st.this.k = true;
                }
            }
        }

        private C0266st(ix ixVar) {
            this.ix = ixVar;
            this.l = ixVar.k ? null : new boolean[st.this.m];
        }

        public void ix() throws IOException {
            st.this.st(this, false);
        }

        public OutputStream st(int i) throws IOException {
            FileOutputStream fileOutputStream;
            C0267st c0267st;
            if (i < 0 || i >= st.this.m) {
                throw new IllegalArgumentException("Expected index " + i + " to be greater than 0 and less than the maximum value count of " + st.this.m);
            }
            synchronized (st.this) {
                try {
                    if (this.ix.eb == this) {
                        if (!this.ix.k) {
                            this.l[i] = true;
                        }
                        File ix = this.ix.ix(i);
                        try {
                            fileOutputStream = new FileOutputStream(ix);
                        } catch (FileNotFoundException unused) {
                            st.this.k.mkdirs();
                            try {
                                fileOutputStream = new FileOutputStream(ix);
                            } catch (FileNotFoundException unused2) {
                                return st.l;
                            }
                        }
                        c0267st = new C0267st(fileOutputStream);
                    } else {
                        throw new IllegalStateException();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return c0267st;
        }

        public void st() throws IOException {
            if (this.k) {
                st.this.st(this, false);
                st.this.l(this.ix.ix);
            } else {
                st.this.st(this, true);
            }
            this.eb = true;
        }
    }

    private st(File file, int i, int i2, long j, ExecutorService executorService) {
        this.k = file;
        this.dm = i;
        this.eb = new File(file, "journal");
        this.re = new File(file, "journal.tmp");
        this.mi = new File(file, "journal.bkp");
        this.m = i2;
        this.lg = j;
        this.ix = executorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mi() throws IOException {
        long j = this.lg;
        long j2 = this.ek;
        if (j2 >= 0) {
            j = j2;
        }
        while (this.v > j) {
            l(this.t.entrySet().iterator().next().getKey());
        }
        this.ek = -1L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        try {
            if (this.sl == null) {
                return;
            }
            Iterator it = new ArrayList(this.t.values()).iterator();
            while (it.hasNext()) {
                ix ixVar = (ix) it.next();
                if (ixVar.eb != null) {
                    ixVar.eb.ix();
                }
            }
            mi();
            this.sl.close();
            this.sl = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public void delete() throws IOException {
        close();
        k.st(this.k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean eb() {
        int i = this.ax;
        return i >= 2000 && i >= this.t.size();
    }

    private void ix() throws IOException {
        com.byazt.sb.l lVar = new com.byazt.sb.l(new FileInputStream(this.eb), k.st);
        try {
            String st2 = lVar.st();
            String st3 = lVar.st();
            String st4 = lVar.st();
            String st5 = lVar.st();
            String st6 = lVar.st();
            if (!"libcore.io.DiskLruCache".equals(st2) || !"1".equals(st3) || !Integer.toString(this.dm).equals(st4) || !Integer.toString(this.m).equals(st5) || !"".equals(st6)) {
                throw new IOException("unexpected journal header: [" + st2 + ", " + st3 + ", " + st5 + ", " + st6 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    k(lVar.st());
                    i++;
                } catch (EOFException unused) {
                    this.ax = i - this.t.size();
                    if (lVar.ix()) {
                        k();
                    } else {
                        this.sl = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.eb, true), k.st));
                    }
                    com.byazt.mo.ix.st(lVar);
                    return;
                }
            }
        } catch (Throwable th) {
            com.byazt.mo.ix.st(lVar);
            throw th;
        }
    }

    private void k(String str) throws IOException {
        String substring;
        int indexOf = str.indexOf(32);
        if (indexOf == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i = indexOf + 1;
        int indexOf2 = str.indexOf(32, i);
        if (indexOf2 == -1) {
            substring = str.substring(i);
            if (indexOf == 6 && str.startsWith("REMOVE")) {
                this.t.remove(substring);
                return;
            }
        } else {
            substring = str.substring(i, indexOf2);
        }
        ix ixVar = this.t.get(substring);
        if (ixVar == null) {
            ixVar = new ix(substring);
            this.t.put(substring, ixVar);
        }
        if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
            String[] split = str.substring(indexOf2 + 1).split(PPSLabelView.Code);
            ixVar.k = true;
            ixVar.eb = null;
            ixVar.st(split);
            return;
        }
        if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
            ixVar.eb = new C0266st(ixVar);
        } else if (indexOf2 != -1 || indexOf != 4 || !str.startsWith(Constants.PERMISSION_READ)) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
    }

    private void l() throws IOException {
        st(this.re);
        Iterator<ix> it = this.t.values().iterator();
        while (it.hasNext()) {
            ix next = it.next();
            int i = 0;
            if (next.eb == null) {
                while (i < this.m) {
                    this.v += next.l[i];
                    i++;
                }
            } else {
                next.eb = null;
                while (i < this.m) {
                    st(next.st(i));
                    st(next.ix(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    private void re() {
        if (this.sl == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    private void eb(String str) {
        if (st.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
    }

    public static st st(File file, int i, int i2, long j, ExecutorService executorService) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i2 > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else {
                    st(file2, file3, false);
                }
            }
            st stVar = new st(file, i, i2, j, executorService);
            if (stVar.eb.exists()) {
                try {
                    stVar.ix();
                    stVar.l();
                    return stVar;
                } catch (IOException e) {
                    ax.ix("DiskLruCache ", file + " is corrupt: " + e.getMessage() + ", removing");
                    stVar.delete();
                }
            }
            file.mkdirs();
            st stVar2 = new st(file, i, i2, j, executorService);
            stVar2.k();
            return stVar2;
        }
        throw new IllegalArgumentException("valueCount <= 0");
    }

    public synchronized boolean l(String str) throws IOException {
        try {
            re();
            eb(str);
            ix ixVar = this.t.get(str);
            if (ixVar != null && ixVar.eb == null) {
                for (int i = 0; i < this.m; i++) {
                    File st2 = ixVar.st(i);
                    if (st2.exists() && !st2.delete()) {
                        throw new IOException("failed to delete ".concat(String.valueOf(st2)));
                    }
                    this.v -= ixVar.l[i];
                    ixVar.l[i] = 0;
                }
                this.ax++;
                this.sl.append((CharSequence) ("REMOVE " + str + '\n'));
                this.t.remove(str);
                if (eb()) {
                    this.ix.submit(this.iy);
                }
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public C0266st ix(String str) throws IOException {
        return st(str, -1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void k() throws IOException {
        try {
            Writer writer = this.sl;
            if (writer != null) {
                writer.close();
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.re), k.st));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.dm));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.m));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (ix ixVar : this.t.values()) {
                    if (ixVar.eb != null) {
                        bufferedWriter.write("DIRTY " + ixVar.ix + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + ixVar.ix + ixVar.st() + '\n');
                    }
                }
                bufferedWriter.close();
                if (this.eb.exists()) {
                    st(this.eb, this.mi, true);
                }
                st(this.re, this.eb, false);
                this.mi.delete();
                this.sl = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.eb, true), k.st));
            } catch (Throwable th) {
                bufferedWriter.close();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private static void st(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private static void st(File file, File file2, boolean z) throws IOException {
        if (z) {
            st(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    public synchronized l st(String str) throws IOException {
        InputStream inputStream;
        re();
        eb(str);
        ix ixVar = this.t.get(str);
        if (ixVar == null) {
            return null;
        }
        if (!ixVar.k) {
            return null;
        }
        InputStream[] inputStreamArr = new InputStream[this.m];
        for (int i = 0; i < this.m; i++) {
            try {
                inputStreamArr[i] = new FileInputStream(ixVar.st(i));
            } catch (FileNotFoundException unused) {
                for (int i2 = 0; i2 < this.m && (inputStream = inputStreamArr[i2]) != null; i2++) {
                    com.byazt.mo.ix.st(inputStream);
                }
                return null;
            }
        }
        this.ax++;
        this.sl.append((CharSequence) ("READ " + str + '\n'));
        if (eb()) {
            this.ix.submit(this.iy);
        }
        return new l(str, ixVar.re, inputStreamArr, ixVar.l);
    }

    private synchronized C0266st st(String str, long j) throws IOException {
        re();
        eb(str);
        ix ixVar = this.t.get(str);
        if (j != -1 && (ixVar == null || ixVar.re != j)) {
            return null;
        }
        if (ixVar != null) {
            if (ixVar.eb != null) {
                return null;
            }
        } else {
            ixVar = new ix(str);
            this.t.put(str, ixVar);
        }
        C0266st c0266st = new C0266st(ixVar);
        ixVar.eb = c0266st;
        this.sl.write("DIRTY " + str + '\n');
        this.sl.flush();
        return c0266st;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void st(C0266st c0266st, boolean z) throws IOException {
        ix ixVar = c0266st.ix;
        if (ixVar.eb == c0266st) {
            if (z && !ixVar.k) {
                for (int i = 0; i < this.m; i++) {
                    if (c0266st.l[i]) {
                        if (!ixVar.ix(i).exists()) {
                            c0266st.ix();
                            return;
                        }
                    } else {
                        c0266st.ix();
                        throw new IllegalStateException("Newly created entry didn't create value for index ".concat(String.valueOf(i)));
                    }
                }
            }
            for (int i2 = 0; i2 < this.m; i2++) {
                File ix2 = ixVar.ix(i2);
                if (z) {
                    if (ix2.exists()) {
                        File st2 = ixVar.st(i2);
                        ix2.renameTo(st2);
                        long j = ixVar.l[i2];
                        long length = st2.length();
                        ixVar.l[i2] = length;
                        this.v = (this.v - j) + length;
                    }
                } else {
                    st(ix2);
                }
            }
            this.ax++;
            ixVar.eb = null;
            if (ixVar.k | z) {
                ixVar.k = true;
                this.sl.write("CLEAN " + ixVar.ix + ixVar.st() + '\n');
                if (z) {
                    long j2 = this.e;
                    this.e = 1 + j2;
                    ixVar.re = j2;
                }
            } else {
                this.t.remove(ixVar.ix);
                this.sl.write("REMOVE " + ixVar.ix + '\n');
            }
            this.sl.flush();
            if (this.v > this.lg || eb()) {
                this.ix.submit(this.iy);
            }
            return;
        }
        throw new IllegalStateException();
    }

    public synchronized void st() throws IOException {
        re();
        mi();
        this.sl.flush();
    }

    public void st(long j) {
        this.ek = j;
        this.ix.submit(this.iy);
    }
}
