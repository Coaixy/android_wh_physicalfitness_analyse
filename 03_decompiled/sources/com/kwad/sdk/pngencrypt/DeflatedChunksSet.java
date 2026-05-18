package com.kwad.sdk.pngencrypt;

import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class DeflatedChunksSet {
    protected final boolean biT;
    protected byte[] bjj;
    private int bjk;
    private int bjl;
    private int bjm;
    State bjn;
    private final boolean bjo;
    private d bjp;
    private long bjq;
    private long bjr;
    int bjs;
    int bjt;
    public final String bju;
    private Inflater inf;

    public enum State {
        WAITING_FOR_INPUT,
        ROW_READY,
        DONE,
        CLOSED;

        public final boolean isClosed() {
            return this == CLOSED;
        }

        public final boolean isDone() {
            return this == DONE || this == CLOSED;
        }
    }

    public DeflatedChunksSet(String str, boolean z, int i, int i2, Inflater inflater, byte[] bArr) {
        State state = State.WAITING_FOR_INPUT;
        this.bjn = state;
        this.bjq = 0L;
        this.bjr = 0L;
        this.bjs = -1;
        this.bjt = -1;
        this.bju = str;
        this.biT = z;
        this.bjl = i;
        if (i <= 0 || i2 < i) {
            throw new PngjException("bad inital row len " + i);
        }
        if (inflater != null) {
            this.inf = inflater;
            this.bjo = false;
        } else {
            this.inf = new Inflater();
            this.bjo = true;
        }
        this.bjj = (bArr == null || bArr.length < i) ? new byte[i2] : bArr;
        this.bjm = -1;
        this.bjn = state;
        try {
            fa(i);
        } catch (RuntimeException e) {
            close();
            throw e;
        }
    }

    private boolean SG() {
        int i;
        try {
            if (this.bjn == State.ROW_READY) {
                new PngjException("invalid state");
            }
            if (this.bjn.isDone()) {
                return false;
            }
            byte[] bArr = this.bjj;
            if (bArr == null || bArr.length < this.bjl) {
                this.bjj = new byte[this.bjl];
            }
            if (this.bjk < this.bjl && !this.inf.finished()) {
                try {
                    Inflater inflater = this.inf;
                    byte[] bArr2 = this.bjj;
                    int i2 = this.bjk;
                    i = inflater.inflate(bArr2, i2, this.bjl - i2);
                } catch (DataFormatException e) {
                    new PngjException("error decompressing zlib stream ", e);
                    i = 0;
                }
                this.bjk += i;
                this.bjr += i;
            }
            State state = this.bjk == this.bjl ? State.ROW_READY : !this.inf.finished() ? State.WAITING_FOR_INPUT : this.bjk > 0 ? State.ROW_READY : State.DONE;
            this.bjn = state;
            if (state != State.ROW_READY) {
                return false;
            }
            SH();
            return true;
        } catch (RuntimeException e2) {
            close();
            throw e2;
        }
    }

    public void SH() {
    }

    public int SI() {
        throw new PngjException("not implemented");
    }

    public final void SJ() {
        if (isDone()) {
            return;
        }
        this.bjn = State.DONE;
    }

    public final int SK() {
        return this.bjm;
    }

    public final void a(d dVar) {
        if (!this.bju.equals(dVar.St().id)) {
            new PngjException("Bad chunk inside IdatSet, id:" + dVar.St().id + ", expected:" + this.bju);
        }
        this.bjp = dVar;
        int i = this.bjs + 1;
        this.bjs = i;
        int i2 = this.bjt;
        if (i2 >= 0) {
            dVar.eZ(i + i2);
        }
    }

    public final void b(byte[] bArr, int i, int i2) {
        this.bjq += i2;
        if (i2 <= 0 || this.bjn.isDone()) {
            return;
        }
        if (this.bjn == State.ROW_READY) {
            new PngjException("this should only be called if waitingForMoreInput");
        }
        if (this.inf.needsDictionary() || !this.inf.needsInput()) {
            throw new RuntimeException("should not happen");
        }
        this.inf.setInput(bArr, i, i2);
        if (!this.biT) {
            SG();
            return;
        }
        while (SG()) {
            fa(SI());
            isDone();
        }
    }

    public void close() {
        Inflater inflater;
        try {
            if (!this.bjn.isClosed()) {
                this.bjn = State.CLOSED;
            }
            if (!this.bjo || (inflater = this.inf) == null) {
                return;
            }
            inflater.end();
            this.inf = null;
        } catch (Exception unused) {
        }
    }

    public final void fa(int i) {
        this.bjk = 0;
        this.bjm++;
        if (i <= 0) {
            this.bjl = 0;
            SJ();
        } else {
            if (this.inf.finished()) {
                this.bjl = 0;
                SJ();
                return;
            }
            this.bjn = State.WAITING_FOR_INPUT;
            this.bjl = i;
            if (this.biT) {
                return;
            }
            SG();
        }
    }

    public final boolean hm(String str) {
        if (this.bjn.isClosed()) {
            return false;
        }
        if (str.equals(this.bju)) {
            return true;
        }
        if (this.bjn.isDone()) {
            if (!this.bjn.isClosed()) {
                close();
            }
            return false;
        }
        throw new PngjException("Unexpected chunk " + str + " while " + this.bju + " set is not done");
    }

    public final boolean isClosed() {
        return this.bjn.isClosed();
    }

    public final boolean isDone() {
        return this.bjn.isDone();
    }

    public String toString() {
        return new StringBuilder("idatSet : " + this.bjp.St().id + " state=" + this.bjn + " rows=" + this.bjm + " bytes=" + this.bjq + "/" + this.bjr).toString();
    }
}
