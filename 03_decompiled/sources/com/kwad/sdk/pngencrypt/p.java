package com.kwad.sdk.pngencrypt;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class p {
    public final e biQ;
    int bjA;
    int bjB;
    int bjC;
    public final k bjM;
    int bjw;
    int bjz;
    public final boolean bko;
    int bkp;
    int bkq;
    int bkr;
    int bks;
    int bkt;
    int bku;
    int bkv;
    byte[] buf;

    public p(k kVar, e eVar) {
        this.bjM = kVar;
        this.biQ = eVar;
        this.bko = eVar != null;
    }

    public final void h(byte[] bArr, int i) {
        this.buf = bArr;
        this.bkv = i;
    }

    public final void update(int i) {
        this.bkp = i;
        if (!this.bko) {
            this.bjw = 1;
            this.bjz = 1;
            this.bjA = 1;
            this.bjB = 0;
            this.bjC = 0;
            this.bkr = i;
            this.bkq = i;
            k kVar = this.bjM;
            this.bks = kVar.bjx;
            this.bkt = kVar.bjy;
            this.bku = kVar.bjY;
            return;
        }
        this.bjw = this.biQ.SO();
        e eVar = this.biQ;
        this.bjA = eVar.bjA;
        this.bjz = eVar.bjz;
        this.bjC = eVar.bjC;
        this.bjB = eVar.bjB;
        this.bkq = eVar.SN();
        this.bkr = this.biQ.SM();
        this.bks = this.biQ.SP();
        int SQ = this.biQ.SQ();
        this.bkt = SQ;
        this.bku = ((this.bjM.bjW * SQ) + 7) / 8;
    }
}
