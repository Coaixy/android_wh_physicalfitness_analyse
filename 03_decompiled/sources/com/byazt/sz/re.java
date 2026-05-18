package com.byazt.sz;

import com.byazt.tmb.zw;

@com.byazt.od.st(st = {0, 1, 766, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re<T> implements eb<T> {
    public final eb<T> st;

    public re(eb<T> ebVar) {
        this.st = ebVar;
    }

    @Override // com.byazt.sz.eb
    public void st(final T t, final boolean z, final zw zwVar) {
        com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.sz.re.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                if (re.this.st != null) {
                    re.this.st.st(t, z, zwVar);
                }
            }
        });
    }

    @Override // com.byazt.sz.eb
    public void st(final T t) {
        com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.sz.re.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                if (re.this.st != null) {
                    re.this.st.st(t);
                }
            }
        });
    }

    @Override // com.byazt.sz.eb
    public void st(final int i, final String str) {
        com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.sz.re.3
            @Override // java.lang.Runnable
            public void run() {
                if (re.this.st != null) {
                    re.this.st.st(i, str);
                }
            }
        });
    }
}
