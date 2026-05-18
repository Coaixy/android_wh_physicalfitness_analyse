package com.byazt.fj;

import java.io.IOException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

@com.byazt.od.st(st = {0, 1, 1728, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k implements ix {
    public final long ix;
    public final long l;
    public final FileChannel st;

    public k(FileChannel fileChannel, long j, long j2) {
        if (j < 0) {
            throw new IndexOutOfBoundsException("offset: ".concat(String.valueOf(j2)));
        }
        if (j2 < 0) {
            throw new IndexOutOfBoundsException("size: ".concat(String.valueOf(j2)));
        }
        this.st = fileChannel;
        this.ix = j;
        this.l = j2;
    }

    @Override // com.byazt.fj.ix
    /* renamed from: ix, reason: merged with bridge method [inline-methods] */
    public k st(long j, long j2) {
        long st = st();
        st(j, j2, st);
        return (j == 0 && j2 == st) ? this : new k(this.st, this.ix + j, j2);
    }

    @Override // com.byazt.fj.ix
    public long st() {
        long j = this.l;
        if (j != -1) {
            return j;
        }
        try {
            return this.st.size();
        } catch (IOException unused) {
            return 0L;
        }
    }

    public void st(long j, int i, ByteBuffer byteBuffer) throws IOException {
        int read;
        st(j, i, st());
        if (i == 0) {
            return;
        }
        if (i <= byteBuffer.remaining()) {
            long j2 = this.ix + j;
            int limit = byteBuffer.limit();
            try {
                byteBuffer.limit(byteBuffer.position() + i);
                while (i > 0) {
                    synchronized (this.st) {
                        this.st.position(j2);
                        read = this.st.read(byteBuffer);
                    }
                    j2 += read;
                    i -= read;
                }
                return;
            } finally {
                byteBuffer.limit(limit);
            }
        }
        throw new BufferOverflowException();
    }

    @Override // com.byazt.fj.ix
    public ByteBuffer st(long j, int i) throws IOException {
        if (i >= 0) {
            ByteBuffer allocate = ByteBuffer.allocate(i);
            st(j, i, allocate);
            allocate.flip();
            return allocate;
        }
        throw new IndexOutOfBoundsException("size: ".concat(String.valueOf(i)));
    }

    private static void st(long j, long j2, long j3) {
        if (j < 0) {
            throw new IndexOutOfBoundsException("offset: ".concat(String.valueOf(j)));
        }
        if (j2 < 0) {
            throw new IndexOutOfBoundsException("size: ".concat(String.valueOf(j2)));
        }
        if (j > j3) {
            throw new IndexOutOfBoundsException("offset (" + j + ") > source size (" + j3 + ")");
        }
        long j4 = j + j2;
        if (j4 < j) {
            throw new IndexOutOfBoundsException("offset (" + j + ") + size (" + j2 + ") overflow");
        }
        if (j4 <= j3) {
            return;
        }
        throw new IndexOutOfBoundsException("offset (" + j + ") + size (" + j2 + ") > source size (" + j3 + ")");
    }
}
