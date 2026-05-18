package com.byazt.ahw;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.byazt.hd.ax;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.CRC32;

@com.byazt.od.st(st = {0, 1, 959, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l extends dm<com.byazt.hrl.st, com.byazt.hrl.ix> {
    public static final /* synthetic */ boolean re = true;
    public List<eb> eb;
    public final byte ix;
    public List<eb> k;
    public byte[] l;
    public final byte st;
    public static final byte[] ek = {-119, 80, 78, 71, 13, 10, 26, 10};
    public static final byte[] e = {0, 0, 0, 0, 73, 69, 78, 68, -82, 66, 96, -126};
    public static final ThreadLocal<CRC32> iy = new ThreadLocal<>();

    public l(com.byazt.hrl.st stVar, re reVar) {
        super(stVar);
        this.k = new ArrayList();
        this.eb = new ArrayList();
        this.st = reVar.ax;
        this.ix = reVar.t;
        int i = reVar.v * 1000;
        short s = reVar.sl;
        int i2 = i / (s == 0 ? (short) 100 : s);
        this.sl = i2;
        if (i2 < 10) {
            this.sl = 100;
        }
        this.dm = reVar.l;
        this.lg = reVar.dm;
        this.m = reVar.lg;
        this.v = reVar.m;
    }

    private CRC32 st() {
        ThreadLocal<CRC32> threadLocal = iy;
        CRC32 crc32 = threadLocal.get();
        if (crc32 != null) {
            return crc32;
        }
        CRC32 crc322 = new CRC32();
        threadLocal.set(crc322);
        return crc322;
    }

    private int st(com.byazt.hrl.ix ixVar) throws IOException {
        int i;
        Iterator<eb> it = this.eb.iterator();
        int i2 = 33;
        while (it.hasNext()) {
            i2 += it.next().k + 12;
        }
        for (eb ebVar : this.k) {
            if (ebVar instanceof m) {
                i = ebVar.k + 12;
            } else if (ebVar instanceof mi) {
                i = ebVar.k + 8;
            }
            i2 += i;
        }
        int length = i2 + e.length;
        ixVar.l(length);
        ixVar.st(ek);
        ixVar.ix(13);
        int st = ixVar.st();
        ixVar.st(sl.st);
        ixVar.ix(this.dm);
        ixVar.ix(this.lg);
        ixVar.st(this.l);
        CRC32 st2 = st();
        st2.reset();
        st2.update(ixVar.ix(), st, 17);
        ixVar.ix((int) st2.getValue());
        for (eb ebVar2 : this.eb) {
            if (!(ebVar2 instanceof v)) {
                ((com.byazt.hrl.st) this.mi).d_();
                ((com.byazt.hrl.st) this.mi).st(ebVar2.mi);
                ((com.byazt.hrl.st) this.mi).st(ixVar.ix(), ixVar.st(), ebVar2.k + 12);
                ixVar.k(ebVar2.k + 12);
            }
        }
        for (eb ebVar3 : this.k) {
            if (ebVar3 instanceof m) {
                ((com.byazt.hrl.st) this.mi).d_();
                ((com.byazt.hrl.st) this.mi).st(ebVar3.mi);
                ((com.byazt.hrl.st) this.mi).st(ixVar.ix(), ixVar.st(), ebVar3.k + 12);
                ixVar.k(ebVar3.k + 12);
            } else if (ebVar3 instanceof mi) {
                ixVar.ix(ebVar3.k - 4);
                int st3 = ixVar.st();
                ixVar.st(m.st);
                ((com.byazt.hrl.st) this.mi).d_();
                ((com.byazt.hrl.st) this.mi).st(ebVar3.mi + 12);
                ((com.byazt.hrl.st) this.mi).st(ixVar.ix(), ixVar.st(), ebVar3.k - 4);
                ixVar.k(ebVar3.k - 4);
                st2.reset();
                st2.update(ixVar.ix(), st3, ebVar3.k);
                ixVar.ix((int) st2.getValue());
            }
        }
        ixVar.st(e);
        return length;
    }

    @Override // com.byazt.ahw.dm
    public Bitmap st(Canvas canvas, Paint paint, int i, Bitmap bitmap, com.byazt.hrl.ix ixVar) {
        Bitmap decodeByteArray;
        try {
            int st = st(ixVar);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = false;
            options.inSampleSize = i;
            options.inMutable = true;
            options.inBitmap = bitmap;
            byte[] ix = ixVar.ix();
            try {
                decodeByteArray = BitmapFactory.decodeByteArray(ix, 0, st, options);
            } catch (IllegalArgumentException unused) {
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inJustDecodeBounds = false;
                options2.inSampleSize = i;
                options2.inMutable = true;
                decodeByteArray = BitmapFactory.decodeByteArray(ix, 0, st, options2);
            }
            if (!re && decodeByteArray == null) {
                throw new AssertionError();
            }
            Rect rect = this.t;
            rect.left = 0;
            rect.top = 0;
            rect.right = decodeByteArray.getWidth();
            this.t.bottom = decodeByteArray.getHeight();
            Rect rect2 = this.ax;
            int i2 = this.m;
            float f = i;
            rect2.left = (int) (i2 / f);
            rect2.top = (int) (this.v / f);
            rect2.right = (int) ((i2 / f) + decodeByteArray.getWidth());
            this.ax.bottom = (int) ((this.v / f) + decodeByteArray.getHeight());
            canvas.drawBitmap(decodeByteArray, this.t, this.ax, paint);
            return decodeByteArray;
        } catch (IOException e2) {
            ax.st(e2);
            return null;
        }
    }
}
