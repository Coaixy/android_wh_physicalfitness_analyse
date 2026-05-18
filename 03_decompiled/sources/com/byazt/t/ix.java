package com.byazt.t;

import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.t.dm;
import com.byazt.t.eb;
import com.byazt.t.re;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 71, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends com.byazt.t.st {
    public final int ax;
    public final InterfaceC0279ix ek;
    public final Object sl;
    public final Object t;

    /* renamed from: com.byazt.t.ix$ix, reason: collision with other inner class name */
    public interface InterfaceC0279ix {
        void st(ix ixVar);
    }

    public ix(st stVar) {
        super(stVar.k, stVar.eb);
        this.ax = stVar.mi;
        this.ek = stVar.dm;
        this.sl = this;
        this.mi = stVar.st;
        this.dm = stVar.ix;
        this.re = stVar.re;
        this.lg = stVar.l;
        this.t = stVar.lg;
    }

    private boolean mi() throws com.byazt.l.st {
        while (this.lg.st()) {
            k();
            dm.st ix = this.lg.ix();
            try {
                st(ix);
                return true;
            } catch (com.byazt.l.l unused) {
                ix.st();
                re();
            } catch (eb.st unused2) {
                re();
                return false;
            } catch (IOException e) {
                if (e instanceof SocketTimeoutException) {
                    ix.ix();
                }
                if (!ix()) {
                    re();
                }
            } catch (Throwable unused3) {
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0163, code lost:
    
        r0 = com.byazt.t.k.eb;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0165, code lost:
    
        if (r0 == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0167, code lost:
    
        com.byazt.hd.ax.ix("TAG_PROXY_DownloadTask", "download, more data received, currentCacheFileSize: " + r10 + ", max: " + r16.ax);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0180, code lost:
    
        com.byazt.s.st.st(r11.k());
        r12.st();
        st();
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x018d, code lost:
    
        if (r0 == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x018f, code lost:
    
        com.byazt.hd.ax.ix("TAG_PROXY_DownloadTask", "cancel call");
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0192, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0197, code lost:
    
        l();
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x019c, code lost:
    
        if (com.byazt.t.k.eb == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x019e, code lost:
    
        com.byazt.hd.ax.st("TAG_PROXY_DownloadTask", "download succeed, no need to cancel call");
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01a8, code lost:
    
        com.byazt.s.st.st(r11.k());
        r12.st();
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01b2, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void st(com.byazt.t.dm.st r17) throws java.io.IOException, com.byazt.t.eb.st, com.byazt.l.st, com.byazt.l.ix {
        /*
            Method dump skipped, instructions count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.t.ix.st(com.byazt.t.dm$st):void");
    }

    @Override // java.lang.Runnable
    public void run() {
        this.st.st(this.dm);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            mi();
        } catch (Throwable unused) {
        }
        this.k.set(SystemClock.elapsedRealtime() - elapsedRealtime);
        this.st.ix(this.dm);
        InterfaceC0279ix interfaceC0279ix = this.ek;
        if (interfaceC0279ix != null) {
            interfaceC0279ix.st(this);
        }
    }

    @com.byazt.od.st(st = {0, 1, 71, 29})
    public static final class st {
        public InterfaceC0279ix dm;
        public com.byazt.f.l eb;
        public String ix;
        public com.byazt.v.st k;
        public dm l;
        public Object lg;
        public int mi;
        public List<re.ix> re;
        public String st;

        public st ix(String str) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("key == null");
            }
            this.ix = str;
            return this;
        }

        public st st(String str) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("rawKey == null");
            }
            this.st = str;
            return this;
        }

        public st st(dm dmVar) {
            if (dmVar != null) {
                this.l = dmVar;
                return this;
            }
            throw new IllegalArgumentException("urls is empty");
        }

        public st st(com.byazt.v.st stVar) {
            if (stVar != null) {
                this.k = stVar;
                return this;
            }
            throw new IllegalArgumentException("cache == null");
        }

        public st st(com.byazt.f.l lVar) {
            if (lVar != null) {
                this.eb = lVar;
                return this;
            }
            throw new IllegalArgumentException("db == null");
        }

        public st st(List<re.ix> list) {
            this.re = list;
            return this;
        }

        public st st(int i) {
            this.mi = i;
            return this;
        }

        public st st(InterfaceC0279ix interfaceC0279ix) {
            this.dm = interfaceC0279ix;
            return this;
        }

        public st st(Object obj) {
            this.lg = obj;
            return this;
        }

        public ix st() {
            if (this.k != null && this.eb != null && !TextUtils.isEmpty(this.st) && !TextUtils.isEmpty(this.ix) && this.l != null) {
                return new ix(this);
            }
            throw new IllegalArgumentException();
        }
    }
}
