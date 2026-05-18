package com.byazt.wuy;

import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.io.InputStream;

@com.byazt.od.st(st = {0, 1, 56, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb extends m {
    public long st;

    public eb(InputStream inputStream) {
        super(inputStream);
    }

    public synchronized long ix() {
        return this.st;
    }

    @Override // com.byazt.wuy.m, java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j) throws IOException {
        long skip;
        skip = super.skip(j);
        this.st += skip;
        return skip;
    }

    @Override // com.byazt.wuy.m
    public synchronized void st(int i) {
        if (i != -1) {
            this.st += i;
        }
    }

    public int st() {
        long ix = ix();
        if (ix <= 2147483647L) {
            return (int) ix;
        }
        throw new ArithmeticException("The byte count " + ix + " is too large to be converted to an int");
    }
}
