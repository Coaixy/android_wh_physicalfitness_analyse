package com.byazt.jk;

import com.byazt.iq.f;
import com.byazt.iq.q;
import com.byazt.iq.sl;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.obs.services.internal.Constants;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;

@com.byazt.od.st(st = {0, 1, 241, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class k implements Closeable, Flushable {
    public static final Pattern st = Pattern.compile("[a-z0-9_-]{1,120}");
    public static final /* synthetic */ boolean t = true;
    public final File ax;
    public boolean dm;
    public final File e;
    public com.byazt.iq.k eb;
    public final File ek;
    public long f;
    public long g;
    public final Runnable i;
    public final com.byazt.jq.st ix;
    public final int iy;
    public final Executor jf;
    public final int k;
    public final File l;
    public boolean lg;
    public boolean m;
    public int mi;
    public long q;
    public final LinkedHashMap<String, ix> re;
    public boolean sl;
    public boolean v;

    @com.byazt.od.st(st = {0, 1, 241, 242})
    public final class l implements Closeable {
        public final String ix;
        public final q[] k;
        public final long l;
        public final /* synthetic */ k st;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (q qVar : this.k) {
                com.byazt.jj.l.st(qVar);
            }
        }

        public st st() throws IOException {
            return this.st.st(this.ix, this.l);
        }
    }

    private void dm() throws IOException {
        this.ix.delete(this.ek);
        Iterator<ix> it = this.re.values().iterator();
        while (it.hasNext()) {
            ix next = it.next();
            int i = 0;
            if (next.re == null) {
                while (i < this.k) {
                    this.q += next.ix[i];
                    i++;
                }
            } else {
                next.re = null;
                while (i < this.k) {
                    this.ix.delete(next.l[i]);
                    this.ix.delete(next.k[i]);
                    i++;
                }
                it.remove();
            }
        }
    }

    private synchronized void lg() {
        if (k()) {
            throw new IllegalStateException("cache is closed");
        }
    }

    private com.byazt.iq.k mi() throws FileNotFoundException {
        return sl.st(new eb(this.ix.l(this.ax)) { // from class: com.byazt.jk.k.1
            public static final /* synthetic */ boolean st = true;

            @Override // com.byazt.jk.eb
            public void st(IOException iOException) {
                if (!st && !Thread.holdsLock(k.this)) {
                    throw new AssertionError();
                }
                k.this.dm = true;
            }
        });
    }

    private void re() throws IOException {
        com.byazt.iq.eb st2 = sl.st(this.ix.st(this.ax));
        try {
            String e = st2.e();
            String e2 = st2.e();
            String e3 = st2.e();
            String e4 = st2.e();
            String e5 = st2.e();
            if (!"libcore.io.DiskLruCache".equals(e) || !"1".equals(e2) || !Integer.toString(this.iy).equals(e3) || !Integer.toString(this.k).equals(e4) || !"".equals(e5)) {
                throw new IOException("unexpected journal header: [" + e + ", " + e2 + ", " + e4 + ", " + e5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    st(st2.e());
                    i++;
                } catch (EOFException unused) {
                    this.mi = i - this.re.size();
                    if (st2.eb()) {
                        this.eb = mi();
                    } else {
                        ix();
                    }
                    com.byazt.jj.l.st(st2);
                    return;
                }
            }
        } catch (Throwable th) {
            com.byazt.jj.l.st(st2);
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        try {
            if (this.lg && !this.m) {
                for (ix ixVar : (ix[]) this.re.values().toArray(new ix[this.re.size()])) {
                    st stVar = ixVar.re;
                    if (stVar != null) {
                        stVar.l();
                    }
                }
                eb();
                this.eb.close();
                this.eb = null;
                this.m = true;
                return;
            }
            this.m = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public void delete() throws IOException {
        close();
        this.ix.re(this.l);
    }

    public void eb() throws IOException {
        while (this.q > this.f) {
            st(this.re.values().iterator().next());
        }
        this.v = false;
    }

    @Override // java.io.Flushable
    public synchronized void flush() throws IOException {
        if (this.lg) {
            lg();
            eb();
            this.eb.flush();
        }
    }

    public synchronized void ix() throws IOException {
        try {
            com.byazt.iq.k kVar = this.eb;
            if (kVar != null) {
                kVar.close();
            }
            com.byazt.iq.k st2 = sl.st(this.ix.ix(this.ek));
            try {
                st2.ix("libcore.io.DiskLruCache").lg(10);
                st2.ix("1").lg(10);
                st2.sl(this.iy).lg(10);
                st2.sl(this.k).lg(10);
                st2.lg(10);
                for (ix ixVar : this.re.values()) {
                    if (ixVar.re != null) {
                        st2.ix("DIRTY").lg(32);
                        st2.ix(ixVar.st);
                        st2.lg(10);
                    } else {
                        st2.ix("CLEAN").lg(32);
                        st2.ix(ixVar.st);
                        ixVar.st(st2);
                        st2.lg(10);
                    }
                }
                st2.close();
                if (this.ix.k(this.ax)) {
                    this.ix.st(this.ax, this.e);
                }
                this.ix.st(this.ek, this.ax);
                this.ix.delete(this.e);
                this.eb = mi();
                this.dm = false;
                this.sl = false;
            } catch (Throwable th) {
                st2.close();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized boolean k() {
        return this.m;
    }

    public boolean l() {
        int i = this.mi;
        return i >= 2000 && i >= this.re.size();
    }

    public synchronized void st() throws IOException {
        try {
            if (!t && !Thread.holdsLock(this)) {
                throw new AssertionError();
            }
            if (this.lg) {
                return;
            }
            if (this.ix.k(this.e)) {
                if (this.ix.k(this.ax)) {
                    this.ix.delete(this.e);
                } else {
                    this.ix.st(this.e, this.ax);
                }
            }
            if (this.ix.k(this.ax)) {
                try {
                    re();
                    dm();
                    this.lg = true;
                    return;
                } catch (IOException e) {
                    com.byazt.wt.eb.ix().st(5, "DiskLruCache " + this.l + " is corrupt: " + e.getMessage() + ", removing", e);
                    try {
                        delete();
                        this.m = false;
                    } catch (Throwable th) {
                        this.m = false;
                        throw th;
                    }
                }
            }
            ix();
            this.lg = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @com.byazt.od.st(st = {0, 1, 241, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_SAVED_HOST_TIME})
    public final class st {
        public final boolean[] ix;
        public boolean k;
        public final ix st;

        public st(ix ixVar) {
            this.st = ixVar;
            this.ix = ixVar.eb ? null : new boolean[k.this.k];
        }

        public void ix() throws IOException {
            synchronized (k.this) {
                try {
                    if (this.k) {
                        throw new IllegalStateException();
                    }
                    if (this.st.re == this) {
                        k.this.st(this, true);
                    }
                    this.k = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void l() throws IOException {
            synchronized (k.this) {
                try {
                    if (this.k) {
                        throw new IllegalStateException();
                    }
                    if (this.st.re == this) {
                        k.this.st(this, false);
                    }
                    this.k = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void st() {
            if (this.st.re != this) {
                return;
            }
            int i = 0;
            while (true) {
                k kVar = k.this;
                if (i >= kVar.k) {
                    this.st.re = null;
                    return;
                } else {
                    try {
                        kVar.ix.delete(this.st.k[i]);
                    } catch (IOException unused) {
                    }
                    i++;
                }
            }
        }

        public f st(int i) {
            synchronized (k.this) {
                try {
                    if (!this.k) {
                        ix ixVar = this.st;
                        if (ixVar.re != this) {
                            return sl.st();
                        }
                        if (!ixVar.eb) {
                            this.ix[i] = true;
                        }
                        try {
                            return new eb(k.this.ix.ix(ixVar.k[i])) { // from class: com.byazt.jk.k.st.1
                                @Override // com.byazt.jk.eb
                                public void st(IOException iOException) {
                                    synchronized (k.this) {
                                        st.this.st();
                                    }
                                }
                            };
                        } catch (FileNotFoundException unused) {
                            return sl.st();
                        }
                    }
                    throw new IllegalStateException();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @com.byazt.od.st(st = {0, 1, 241, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RENDER_ERROR})
    public final class ix {
        public boolean eb;
        public final long[] ix;
        public final File[] k;
        public final File[] l;
        public long mi;
        public st re;
        public final String st;

        public ix(String str) {
            this.st = str;
            int i = k.this.k;
            this.ix = new long[i];
            this.l = new File[i];
            this.k = new File[i];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i2 = 0; i2 < k.this.k; i2++) {
                sb.append(i2);
                this.l[i2] = new File(k.this.l, sb.toString());
                sb.append(".tmp");
                this.k[i2] = new File(k.this.l, sb.toString());
                sb.setLength(length);
            }
        }

        private IOException ix(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        public void st(String[] strArr) throws IOException {
            if (strArr.length != k.this.k) {
                throw ix(strArr);
            }
            for (int i = 0; i < strArr.length; i++) {
                try {
                    this.ix[i] = Long.parseLong(strArr[i]);
                } catch (NumberFormatException unused) {
                    throw ix(strArr);
                }
            }
        }

        public void st(com.byazt.iq.k kVar) throws IOException {
            for (long j : this.ix) {
                kVar.lg(32).sl(j);
            }
        }
    }

    private void st(String str) throws IOException {
        String substring;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i = indexOf + 1;
            int indexOf2 = str.indexOf(32, i);
            if (indexOf2 == -1) {
                substring = str.substring(i);
                if (indexOf == 6 && str.startsWith("REMOVE")) {
                    this.re.remove(substring);
                    return;
                }
            } else {
                substring = str.substring(i, indexOf2);
            }
            ix ixVar = this.re.get(substring);
            if (ixVar == null) {
                ixVar = new ix(substring);
                this.re.put(substring, ixVar);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
                String[] split = str.substring(indexOf2 + 1).split(PPSLabelView.Code);
                ixVar.eb = true;
                ixVar.re = null;
                ixVar.st(split);
                return;
            }
            if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
                ixVar.re = new st(ixVar);
                return;
            } else {
                if (indexOf2 != -1 || indexOf != 4 || !str.startsWith(Constants.PERMISSION_READ)) {
                    throw new IOException("unexpected journal line: ".concat(str));
                }
                return;
            }
        }
        throw new IOException("unexpected journal line: ".concat(str));
    }

    private void ix(String str) {
        if (st.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
    }

    public synchronized st st(String str, long j) throws IOException {
        st();
        lg();
        ix(str);
        ix ixVar = this.re.get(str);
        if (j != -1 && (ixVar == null || ixVar.mi != j)) {
            return null;
        }
        if (ixVar != null && ixVar.re != null) {
            return null;
        }
        if (!this.v && !this.sl) {
            this.eb.ix("DIRTY").lg(32).ix(str).lg(10);
            this.eb.flush();
            if (this.dm) {
                return null;
            }
            if (ixVar == null) {
                ixVar = new ix(str);
                this.re.put(str, ixVar);
            }
            st stVar = new st(ixVar);
            ixVar.re = stVar;
            return stVar;
        }
        this.jf.execute(this.i);
        return null;
    }

    public synchronized void st(st stVar, boolean z) throws IOException {
        ix ixVar = stVar.st;
        if (ixVar.re == stVar) {
            if (z && !ixVar.eb) {
                for (int i = 0; i < this.k; i++) {
                    if (stVar.ix[i]) {
                        if (!this.ix.k(ixVar.k[i])) {
                            stVar.l();
                            return;
                        }
                    } else {
                        stVar.l();
                        throw new IllegalStateException("Newly created entry didn't create value for index ".concat(String.valueOf(i)));
                    }
                }
            }
            for (int i2 = 0; i2 < this.k; i2++) {
                File file = ixVar.k[i2];
                if (z) {
                    if (this.ix.k(file)) {
                        File file2 = ixVar.l[i2];
                        this.ix.st(file, file2);
                        long j = ixVar.ix[i2];
                        long eb = this.ix.eb(file2);
                        ixVar.ix[i2] = eb;
                        this.q = (this.q - j) + eb;
                    }
                } else {
                    this.ix.delete(file);
                }
            }
            this.mi++;
            ixVar.re = null;
            if (ixVar.eb | z) {
                ixVar.eb = true;
                this.eb.ix("CLEAN").lg(32);
                this.eb.ix(ixVar.st);
                ixVar.st(this.eb);
                this.eb.lg(10);
                if (z) {
                    long j2 = this.g;
                    this.g = 1 + j2;
                    ixVar.mi = j2;
                }
            } else {
                this.re.remove(ixVar.st);
                this.eb.ix("REMOVE").lg(32);
                this.eb.ix(ixVar.st);
                this.eb.lg(10);
            }
            this.eb.flush();
            if (this.q > this.f || l()) {
                this.jf.execute(this.i);
            }
            return;
        }
        throw new IllegalStateException();
    }

    public boolean st(ix ixVar) throws IOException {
        st stVar = ixVar.re;
        if (stVar != null) {
            stVar.st();
        }
        for (int i = 0; i < this.k; i++) {
            this.ix.delete(ixVar.l[i]);
            long j = this.q;
            long[] jArr = ixVar.ix;
            this.q = j - jArr[i];
            jArr[i] = 0;
        }
        this.mi++;
        this.eb.ix("REMOVE").lg(32).ix(ixVar.st).lg(10);
        this.re.remove(ixVar.st);
        if (l()) {
            this.jf.execute(this.i);
        }
        return true;
    }
}
