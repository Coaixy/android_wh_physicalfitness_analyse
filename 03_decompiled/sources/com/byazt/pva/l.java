package com.byazt.pva;

import android.graphics.Color;
import android.graphics.Paint;
import com.byazt.pva.st;

@com.byazt.od.st(st = {0, 1, 1302, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements st.InterfaceC0251st {
    public final st<Float, Float> eb;
    public final st<Integer, Integer> ix;
    public final st<Float, Float> k;
    public final st<Float, Float> l;
    public boolean mi = true;
    public final st<Float, Float> re;
    public final st.InterfaceC0251st st;

    public l(st.InterfaceC0251st interfaceC0251st, com.byazt.gj.l lVar, com.byazt.bgb.m mVar) {
        this.st = interfaceC0251st;
        st<Integer, Integer> st = mVar.st().st();
        this.ix = st;
        st.st(this);
        lVar.st(st);
        st<Float, Float> st2 = mVar.ix().st();
        this.l = st2;
        st2.st(this);
        lVar.st(st2);
        st<Float, Float> st3 = mVar.l().st();
        this.k = st3;
        st3.st(this);
        lVar.st(st3);
        st<Float, Float> st4 = mVar.k().st();
        this.eb = st4;
        st4.st(this);
        lVar.st(st4);
        st<Float, Float> st5 = mVar.eb().st();
        this.re = st5;
        st5.st(this);
        lVar.st(st5);
    }

    @Override // com.byazt.pva.st.InterfaceC0251st
    public void st() {
        this.mi = true;
        this.st.st();
    }

    public void st(Paint paint) {
        if (this.mi) {
            this.mi = false;
            double floatValue = this.k.mi().floatValue() * 0.017453292519943295d;
            float floatValue2 = this.eb.mi().floatValue();
            float sin = ((float) Math.sin(floatValue)) * floatValue2;
            float cos = ((float) Math.cos(floatValue + 3.141592653589793d)) * floatValue2;
            int intValue = this.ix.mi().intValue();
            paint.setShadowLayer(this.re.mi().floatValue(), sin, cos, Color.argb(Math.round(this.l.mi().floatValue()), Color.red(intValue), Color.green(intValue), Color.blue(intValue)));
        }
    }
}
