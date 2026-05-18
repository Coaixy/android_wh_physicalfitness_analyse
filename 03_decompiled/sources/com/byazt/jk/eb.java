package com.byazt.jk;

import com.byazt.iq.f;
import com.byazt.iq.mi;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, 241, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb extends mi {
    public boolean st;

    public eb(f fVar) {
        super(fVar);
    }

    @Override // com.byazt.iq.mi, com.byazt.iq.f
    public void a_(com.byazt.iq.l lVar, long j) throws IOException {
        if (this.st) {
            lVar.dm(j);
            return;
        }
        try {
            super.a_(lVar, j);
        } catch (IOException e) {
            this.st = true;
            st(e);
        }
    }

    @Override // com.byazt.iq.mi, com.byazt.iq.f, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.st) {
            return;
        }
        try {
            super.close();
        } catch (IOException e) {
            this.st = true;
            st(e);
        }
    }

    @Override // com.byazt.iq.mi, com.byazt.iq.f, java.io.Flushable
    public void flush() throws IOException {
        if (this.st) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e) {
            this.st = true;
            st(e);
        }
    }

    public void st(IOException iOException) {
    }
}
