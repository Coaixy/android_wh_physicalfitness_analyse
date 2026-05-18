package com.byazt.ahw;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import com.byazt.ahw.lg;
import com.byazt.hd.ax;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 959, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix extends lg<com.byazt.hrl.st, com.byazt.hrl.ix> {
    public int dm;
    public final Paint lg;
    public final st m;
    public com.byazt.hrl.ix mi;

    @com.byazt.od.st(st = {0, 1, 959, 29})
    public static class st {
        public Rect ix;
        public ByteBuffer l;
        public byte st;

        private st() {
            this.ix = new Rect();
        }
    }

    public ix(com.byazt.bos.ix ixVar, lg.st stVar) {
        super(ixVar, stVar);
        Paint paint = new Paint();
        this.lg = paint;
        this.m = new st();
        paint.setAntiAlias(true);
    }

    @Override // com.byazt.ahw.lg
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public com.byazt.hrl.ix k() {
        if (this.mi == null) {
            this.mi = new com.byazt.hrl.ix();
        }
        return this.mi;
    }

    @Override // com.byazt.ahw.lg
    public int ix() {
        return this.dm;
    }

    @Override // com.byazt.ahw.lg
    public void l() {
        this.m.l = null;
        this.mi = null;
    }

    @Override // com.byazt.ahw.lg
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public com.byazt.hrl.st l(com.byazt.hrl.re reVar) {
        return new com.byazt.hrl.st(reVar);
    }

    @Override // com.byazt.ahw.lg
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Rect ix(com.byazt.hrl.st stVar) throws IOException {
        List<eb> st2 = k.st(stVar);
        ArrayList arrayList = new ArrayList();
        byte[] bArr = new byte[0];
        Iterator<eb> it = st2.iterator();
        l lVar = null;
        boolean z = false;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            eb next = it.next();
            if (next instanceof com.byazt.ahw.st) {
                this.dm = ((com.byazt.ahw.st) next).l;
                z = true;
            } else if (next instanceof re) {
                lVar = new l(stVar, (re) next);
                lVar.eb = arrayList;
                lVar.l = bArr;
                this.st.add(lVar);
            } else if (next instanceof mi) {
                if (lVar != null) {
                    lVar.k.add(next);
                }
            } else if (next instanceof m) {
                if (!z) {
                    t tVar = new t(stVar);
                    tVar.dm = i;
                    tVar.lg = i2;
                    this.st.add(tVar);
                    this.dm = 1;
                    break;
                }
                if (lVar != null) {
                    lVar.k.add(next);
                }
            } else if (next instanceof sl) {
                sl slVar = (sl) next;
                i = slVar.ix;
                i2 = slVar.l;
                bArr = slVar.dm;
            } else if (!(next instanceof v)) {
                arrayList.add(next);
            }
        }
        int i3 = i * i2;
        int i4 = this.l;
        this.eb = ByteBuffer.allocate(((i3 / (i4 * i4)) + 1) * 4);
        st stVar2 = this.m;
        int i5 = this.l;
        stVar2.l = ByteBuffer.allocate(((i3 / (i5 * i5)) + 1) * 4);
        return new Rect(0, 0, i, i2);
    }

    @Override // com.byazt.ahw.lg
    public void st(dm<com.byazt.hrl.st, com.byazt.hrl.ix> dmVar) {
        if (dmVar == null || this.re == null) {
            return;
        }
        try {
            Bitmap st2 = st(this.re.width() / this.l, this.re.height() / this.l);
            Canvas canvas = this.k.get(st2);
            if (canvas == null) {
                canvas = new Canvas(st2);
                this.k.put(st2, canvas);
            }
            Canvas canvas2 = canvas;
            if (dmVar instanceof l) {
                this.eb.rewind();
                st2.copyPixelsFromBuffer(this.eb);
                if (this.ix == 0) {
                    canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                } else {
                    canvas2.save();
                    canvas2.clipRect(this.m.ix);
                    st stVar = this.m;
                    byte b = stVar.st;
                    if (b == 1) {
                        canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                    } else if (b == 2) {
                        stVar.l.rewind();
                        st2.copyPixelsFromBuffer(this.m.l);
                    }
                    canvas2.restore();
                }
                if (((l) dmVar).ix == 2) {
                    st stVar2 = this.m;
                    if (stVar2.st != 2) {
                        stVar2.l.rewind();
                        st2.copyPixelsToBuffer(this.m.l);
                    }
                }
                this.m.st = ((l) dmVar).ix;
                canvas2.save();
                if (((l) dmVar).st == 0) {
                    int i = dmVar.m;
                    int i2 = this.l;
                    int i3 = dmVar.v;
                    canvas2.clipRect(i / i2, i3 / i2, (i + dmVar.dm) / i2, (i3 + dmVar.lg) / i2);
                    canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                }
                Rect rect = this.m.ix;
                int i4 = dmVar.m;
                int i5 = this.l;
                int i6 = dmVar.v;
                rect.set(i4 / i5, i6 / i5, (i4 + dmVar.dm) / i5, (i6 + dmVar.lg) / i5);
                canvas2.restore();
            }
            Bitmap st3 = st(dmVar.dm, dmVar.lg);
            st(dmVar.st(canvas2, this.lg, this.l, st3, k()));
            st(st3);
            this.eb.rewind();
            st2.copyPixelsToBuffer(this.eb);
            st(st2);
        } catch (Exception e) {
            ax.st(e);
        }
    }
}
