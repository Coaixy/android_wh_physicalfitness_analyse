package com.byazt.pva;

import android.graphics.Path;
import com.byazt.tj.q;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 1302, 71})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class t extends st<com.byazt.kx.ax, Path> {
    public final Path eb;
    public final com.byazt.kx.ax k;
    public List<q> re;

    public t(List<com.byazt.zja.st<com.byazt.kx.ax>> list) {
        super(list);
        this.k = new com.byazt.kx.ax();
        this.eb = new Path();
    }

    @Override // com.byazt.pva.st
    /* renamed from: ix, reason: merged with bridge method [inline-methods] */
    public Path st(com.byazt.zja.st<com.byazt.kx.ax> stVar, float f) {
        this.k.st(stVar.st, stVar.ix, f);
        com.byazt.kx.ax axVar = this.k;
        List<q> list = this.re;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                axVar = this.re.get(size).st(axVar);
            }
        }
        com.byazt.fn.dm.st(axVar, this.eb);
        return this.eb;
    }

    public void st(List<q> list) {
        this.re = list;
    }
}
