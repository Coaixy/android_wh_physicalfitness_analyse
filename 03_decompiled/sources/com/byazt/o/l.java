package com.byazt.o;

@com.byazt.od.st(st = {0, 1, 179, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements com.byazt.us.eb {
    public int ix;
    public String l;
    public int st;

    public l(int i, int i2) {
        this.st = i;
        this.ix = i2;
    }

    @Override // com.byazt.us.eb
    public int getCode() {
        return this.st;
    }

    @Override // com.byazt.us.eb
    public int getExtraCode() {
        return this.ix;
    }

    @Override // com.byazt.us.eb
    public String getMsg() {
        return this.l;
    }

    @Override // com.byazt.us.eb
    public void setCode(int i) {
        this.st = i;
    }

    @Override // com.byazt.us.eb
    public void setExtraCode(int i) {
        this.ix = i;
    }

    @Override // com.byazt.us.eb
    public void setMsg(String str) {
        this.l = str;
    }

    public l(int i, int i2, String str) {
        this.st = i;
        this.ix = i2;
        this.l = str;
    }
}
