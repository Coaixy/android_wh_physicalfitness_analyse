package com.byazt.bh;

import android.graphics.Bitmap;
import com.byazt.mr.gi;

@com.byazt.od.st(st = {0, 1, 1553, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix implements gi {
    public int ix;
    public com.byazt.ki.l<String, Bitmap> l;
    public int st;

    public ix(int i, int i2) {
        this.ix = i;
        this.st = i2;
        this.l = new com.byazt.ki.l<String, Bitmap>(i) { // from class: com.byazt.bh.ix.1
            @Override // com.byazt.ki.l
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public int ix(String str, Bitmap bitmap) {
                if (bitmap == null) {
                    return 0;
                }
                return ix.st(bitmap);
            }
        };
    }

    @Override // com.byazt.mr.st
    public boolean ix(String str) {
        return this.l.st((com.byazt.ki.l<String, Bitmap>) str) != null;
    }

    @Override // com.byazt.mr.st
    public boolean st(String str, Bitmap bitmap) {
        if (str == null || bitmap == null) {
            return false;
        }
        this.l.st(str, bitmap);
        return true;
    }

    @Override // com.byazt.mr.st
    public Bitmap st(String str) {
        return this.l.st((com.byazt.ki.l<String, Bitmap>) str);
    }

    @Override // com.byazt.mr.st
    public void st(double d) {
        this.l.st((int) (this.ix * d));
    }

    public static int st(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }
}
