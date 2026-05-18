package com.byazt.mp;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.byazt.gnl.eb;
import com.byazt.gnl.st;

@com.byazt.od.st(st = {0, 1, 77, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends com.byazt.lr.l<CycleCountDownView> {
    public String hu;
    public String nb;
    public String st;
    public String wd;

    public ix(@NonNull Context context) {
        super(context);
    }

    @Override // com.byazt.lr.l
    /* renamed from: mi, reason: merged with bridge method [inline-methods] */
    public CycleCountDownView st() {
        return new CycleCountDownView(this.ix);
    }

    @Override // com.byazt.lr.l
    public void ix() {
        super.ix();
    }

    @Override // com.byazt.lr.l
    public void st(String str, String str2) {
        super.st(str, str2);
        str.hashCode();
        switch (str) {
            case "boxImage":
                ((CycleCountDownView) this.eb).setBoxImage(null);
                eb.st().ix().st(this.lg, str2, new st.InterfaceC0162st() { // from class: com.byazt.mp.ix.1
                    @Override // com.byazt.gnl.st.InterfaceC0162st
                    public void st(Bitmap bitmap) {
                        ((CycleCountDownView) ix.this.eb).setBoxImage(bitmap);
                    }
                });
                break;
            case "before":
                this.st = str2;
                break;
            case "finish":
                this.nb = str2;
                break;
            case "text":
                this.hu = str2;
                break;
            case "after":
                this.wd = str2;
                break;
            case "boxFinishImage":
                eb.st().ix().st(this.lg, str2, new st.InterfaceC0162st() { // from class: com.byazt.mp.ix.2
                    @Override // com.byazt.gnl.st.InterfaceC0162st
                    public void st(Bitmap bitmap) {
                        ((CycleCountDownView) ix.this.eb).setBoxFinish(bitmap);
                    }
                });
                break;
        }
        ((CycleCountDownView) this.eb).st(this.st, this.wd, this.hu, this.nb);
    }

    public void st(int i, int i2, int i3, boolean z) {
        T t = this.eb;
        if (t != 0) {
            ((CycleCountDownView) t).st(i, i2, i3);
            ((CycleCountDownView) this.eb).setCanSkip(z);
            ((CycleCountDownView) this.eb).setClickable(z);
            ((CycleCountDownView) this.eb).setEnabled(z);
        }
    }
}
