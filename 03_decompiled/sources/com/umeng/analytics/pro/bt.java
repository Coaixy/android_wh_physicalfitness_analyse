package com.umeng.analytics.pro;

import com.huawei.openalliance.ad.views.PPSLabelView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class bt {

    /* renamed from: a, reason: collision with root package name */
    private short[] f11235a;
    private int b = -1;

    public bt(int i) {
        this.f11235a = new short[i];
    }

    private void d() {
        short[] sArr = this.f11235a;
        short[] sArr2 = new short[sArr.length * 2];
        System.arraycopy(sArr, 0, sArr2, 0, sArr.length);
        this.f11235a = sArr2;
    }

    public short a() {
        short[] sArr = this.f11235a;
        int i = this.b;
        this.b = i - 1;
        return sArr[i];
    }

    public short b() {
        return this.f11235a[this.b];
    }

    public void c() {
        this.b = -1;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("<ShortStack vector:[");
        for (int i = 0; i < this.f11235a.length; i++) {
            if (i != 0) {
                sb.append(PPSLabelView.Code);
            }
            if (i == this.b) {
                sb.append(">>");
            }
            sb.append((int) this.f11235a[i]);
            if (i == this.b) {
                sb.append("<<");
            }
        }
        sb.append("]>");
        return sb.toString();
    }

    public void a(short s) {
        if (this.f11235a.length == this.b + 1) {
            d();
        }
        short[] sArr = this.f11235a;
        int i = this.b + 1;
        this.b = i;
        sArr[i] = s;
    }
}
