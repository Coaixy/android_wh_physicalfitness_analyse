package com.byazt.gq;

import com.tencent.smtt.sdk.TbsListener;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

@com.byazt.od.st(st = {0, 1, 277, TbsListener.ErrorCode.DECOUPLE_TPATCH_FAIL})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class ab implements Closeable {
    private Charset mi() {
        jf st = st();
        return st != null ? st.st(com.byazt.jj.l.eb) : com.byazt.jj.l.eb;
    }

    public static ab st(jf jfVar, byte[] bArr) {
        return st(jfVar, bArr.length, new com.byazt.iq.l().l(bArr));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        com.byazt.jj.l.st(l());
    }

    public final byte[] eb() throws IOException {
        long ix = ix();
        if (ix > 2147483647L) {
            throw new IOException("Cannot buffer entire body for content length: ".concat(String.valueOf(ix)));
        }
        com.byazt.iq.eb l = l();
        try {
            byte[] iy = l.iy();
            com.byazt.jj.l.st(l);
            if (ix == -1 || ix == iy.length) {
                return iy;
            }
            throw new IOException("Content-Length (" + ix + ") and stream length (" + iy.length + ") disagree");
        } catch (Throwable th) {
            com.byazt.jj.l.st(l);
            throw th;
        }
    }

    public abstract long ix();

    public final InputStream k() {
        return l().re();
    }

    public abstract com.byazt.iq.eb l();

    public final String re() throws IOException {
        com.byazt.iq.eb l = l();
        try {
            String st = l.st(com.byazt.jj.l.st(l, mi()));
            com.byazt.jj.l.st(l);
            return st;
        } catch (OutOfMemoryError unused) {
            com.byazt.jj.l.st(l);
            return null;
        } catch (Throwable th) {
            com.byazt.jj.l.st(l);
            throw th;
        }
    }

    public abstract jf st();

    public static ab st(final jf jfVar, final long j, final com.byazt.iq.eb ebVar) {
        if (ebVar != null) {
            return new ab() { // from class: com.byazt.gq.ab.1
                @Override // com.byazt.gq.ab
                public long ix() {
                    return j;
                }

                @Override // com.byazt.gq.ab
                public com.byazt.iq.eb l() {
                    return ebVar;
                }

                @Override // com.byazt.gq.ab
                public jf st() {
                    return jf.this;
                }
            };
        }
        throw new NullPointerException("source == null");
    }
}
