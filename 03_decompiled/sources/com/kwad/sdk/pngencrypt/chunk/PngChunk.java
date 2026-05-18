package com.kwad.sdk.pngencrypt.chunk;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class PngChunk {
    protected final com.kwad.sdk.pngencrypt.k bjM;
    public final boolean bkM;
    public final boolean bkN;
    public final boolean bkO;
    protected d bkP;
    private boolean bkQ = false;
    protected int bkR = -1;
    public final String id;

    public enum ChunkOrderingConstraint {
        NONE,
        BEFORE_PLTE_AND_IDAT,
        AFTER_PLTE_BEFORE_IDAT,
        AFTER_PLTE_BEFORE_IDAT_PLTE_REQUIRED,
        BEFORE_IDAT,
        AFTER_IDAT,
        NA;

        public final boolean isOk(int i, boolean z) {
            if (this == NONE) {
                return true;
            }
            return this == BEFORE_IDAT ? i < 4 : this == BEFORE_PLTE_AND_IDAT ? i < 2 : this == AFTER_PLTE_BEFORE_IDAT ? z ? i < 4 : i < 4 && i > 2 : this == AFTER_IDAT && i > 4;
        }

        public final boolean mustGoAfterIDAT() {
            return this == AFTER_IDAT;
        }

        public final boolean mustGoAfterPLTE() {
            return this == AFTER_PLTE_BEFORE_IDAT || this == AFTER_PLTE_BEFORE_IDAT_PLTE_REQUIRED;
        }

        public final boolean mustGoBeforeIDAT() {
            return this == BEFORE_IDAT || this == BEFORE_PLTE_AND_IDAT || this == AFTER_PLTE_BEFORE_IDAT;
        }

        public final boolean mustGoBeforePLTE() {
            return this == BEFORE_PLTE_AND_IDAT;
        }
    }

    public PngChunk(String str, com.kwad.sdk.pngencrypt.k kVar) {
        this.id = str;
        this.bjM = kVar;
        this.bkM = b.ho(str);
        this.bkN = b.hp(str);
        this.bkO = b.hq(str);
    }

    private long Tg() {
        d dVar = this.bkP;
        if (dVar != null) {
            return dVar.Tg();
        }
        return -1L;
    }

    private int Ti() {
        d dVar = this.bkP;
        if (dVar != null) {
            return dVar.len;
        }
        return -1;
    }

    public abstract void a(d dVar);

    public final void b(d dVar) {
        this.bkP = dVar;
    }

    public final void fk(int i) {
        this.bkR = i;
    }

    public String toString() {
        return "chunk id= " + this.id + " (len=" + Ti() + " offset=" + Tg() + ")";
    }
}
