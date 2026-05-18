package com.byazt.alo;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.DigestException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;

@com.byazt.od.st(st = {0, 1, 212, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class mi {
    public static final byte[] st = new byte[8];

    @com.byazt.od.st(st = {0, 1, 212, 875})
    public static class ix implements m {
        public final byte[] eb;
        public final ByteBuffer ix;
        public final byte[] k;
        public final MessageDigest l;
        public int st;

        /* JADX INFO: Access modifiers changed from: private */
        public void ix() {
            int position = this.ix.position() % 4096;
            if (position == 0) {
                return;
            }
            this.ix.put(ByteBuffer.allocate(4096 - position));
        }

        private ix(byte[] bArr, ByteBuffer byteBuffer) throws NoSuchAlgorithmException {
            this.k = new byte[32];
            this.eb = bArr;
            this.ix = byteBuffer.slice();
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            this.l = messageDigest;
            messageDigest.update(bArr);
            this.st = 0;
        }

        @Override // com.byazt.alo.m
        public void st(ByteBuffer byteBuffer) throws DigestException {
            byteBuffer.position();
            int remaining = byteBuffer.remaining();
            while (remaining > 0) {
                int min = Math.min(remaining, 4096 - this.st);
                byteBuffer.limit(byteBuffer.position() + min);
                this.l.update(byteBuffer);
                remaining -= min;
                int i = this.st + min;
                this.st = i;
                if (i == 4096) {
                    MessageDigest messageDigest = this.l;
                    byte[] bArr = this.k;
                    messageDigest.digest(bArr, 0, bArr.length);
                    this.ix.put(this.k);
                    this.l.update(this.eb);
                    this.st = 0;
                }
            }
        }

        public void st() throws DigestException {
            if (this.st == 0) {
                return;
            }
            throw new IllegalStateException("Buffer is not empty: " + this.st);
        }
    }

    @com.byazt.od.st(st = {0, 1, 212, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_UNRELIABLE})
    public static class st {
        public final byte[] ix;
        public final ByteBuffer st;

        public st(ByteBuffer byteBuffer, byte[] bArr) {
            this.st = byteBuffer;
            this.ix = bArr;
        }
    }

    private static int[] ix(long j) {
        ArrayList arrayList = new ArrayList();
        do {
            j = st(j, 4096L) * 32;
            arrayList.add(Long.valueOf(st(j, 4096L) * 4096));
        } while (j > 4096);
        int[] iArr = new int[arrayList.size() + 1];
        int i = 0;
        iArr[0] = 0;
        while (i < arrayList.size()) {
            int i2 = i + 1;
            iArr[i2] = iArr[i] + st(((Long) arrayList.get((arrayList.size() - i) - 1)).longValue());
            i = i2;
        }
        return iArr;
    }

    public static st st(RandomAccessFile randomAccessFile, t tVar, lg lgVar) throws IOException, SecurityException, NoSuchAlgorithmException, DigestException {
        int i = ix(randomAccessFile.length() - (tVar.l - tVar.ix))[r0.length - 1];
        int i2 = i + 4096;
        ByteBuffer st2 = lgVar.st(i2);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        st2.order(byteOrder);
        ByteBuffer st3 = st(st2, 0, i);
        int i3 = i + 64;
        ByteBuffer st4 = st(st2, i, i3);
        ByteBuffer st5 = st(st2, i3, i2);
        byte[] bArr = new byte[32];
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        wrap.order(byteOrder);
        st(randomAccessFile, tVar, st3, wrap, st4, st5);
        st2.position(i3 + st5.limit());
        st2.putInt(st5.limit() + 68);
        st2.flip();
        return new st(st2, bArr);
    }

    private static void st(RandomAccessFile randomAccessFile, t tVar, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, ByteBuffer byteBuffer4) throws IOException, NoSuchAlgorithmException, DigestException {
        st(tVar);
        long j = tVar.l - tVar.ix;
        int[] ix2 = ix(randomAccessFile.length() - j);
        if (byteBuffer != null) {
            byte[] st2 = st(randomAccessFile, tVar, st, ix2, byteBuffer);
            if (byteBuffer2 != null) {
                byteBuffer2.put(st2);
                byteBuffer2.flip();
            }
        }
        if (byteBuffer3 != null) {
            byteBuffer3.order(ByteOrder.LITTLE_ENDIAN);
            st(byteBuffer3, randomAccessFile.length(), ix2.length - 1, st);
        }
        if (byteBuffer4 != null) {
            byteBuffer4.order(ByteOrder.LITTLE_ENDIAN);
            st(byteBuffer4, tVar.ix, j, tVar.k);
        }
    }

    private static void st(m mVar, v vVar, int i) throws IOException, DigestException {
        long st2 = vVar.st();
        long j = 0;
        while (st2 > 0) {
            int min = (int) Math.min(st2, i);
            vVar.st(mVar, j, min);
            long j2 = min;
            j += j2;
            st2 -= j2;
        }
    }

    private static void st(RandomAccessFile randomAccessFile, t tVar, byte[] bArr, ByteBuffer byteBuffer) throws IOException, NoSuchAlgorithmException, DigestException {
        ix ixVar = new ix(bArr, byteBuffer);
        st(ixVar, new sl(randomAccessFile.getFD(), 0L, tVar.ix), 1048576);
        long j = tVar.k;
        FileDescriptor fd = randomAccessFile.getFD();
        long j2 = tVar.l;
        st(ixVar, new sl(fd, j2, (16 + j) - j2), 1048576);
        ByteBuffer order = ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN);
        order.putInt(st(tVar.ix));
        order.flip();
        ixVar.st(order);
        long j3 = j + 20;
        st(ixVar, new sl(randomAccessFile.getFD(), j3, randomAccessFile.length() - j3), 1048576);
        int length = (int) (randomAccessFile.length() % 4096);
        if (length != 0) {
            ixVar.st(ByteBuffer.allocate(4096 - length));
        }
        ixVar.st();
        ixVar.ix();
    }

    private static byte[] st(RandomAccessFile randomAccessFile, t tVar, byte[] bArr, int[] iArr, ByteBuffer byteBuffer) throws IOException, NoSuchAlgorithmException, DigestException {
        st(randomAccessFile, tVar, bArr, st(byteBuffer, iArr[iArr.length - 2], iArr[iArr.length - 1]));
        int length = iArr.length - 3;
        while (true) {
            if (length >= 0) {
                int i = length + 1;
                ByteBuffer st2 = st(byteBuffer, iArr[i], iArr[length + 2]);
                ByteBuffer st3 = st(byteBuffer, iArr[length], iArr[i]);
                dm dmVar = new dm(st2);
                ix ixVar = new ix(bArr, st3);
                st(ixVar, dmVar, 4096);
                ixVar.st();
                ixVar.ix();
                length--;
            } else {
                byte[] bArr2 = new byte[32];
                ix ixVar2 = new ix(bArr, ByteBuffer.wrap(bArr2));
                ixVar2.st(st(byteBuffer, 0, 4096));
                ixVar2.st();
                return bArr2;
            }
        }
    }

    private static ByteBuffer st(ByteBuffer byteBuffer, long j, int i, byte[] bArr) {
        if (bArr.length == 8) {
            byteBuffer.put("TrueBrew".getBytes());
            byteBuffer.put((byte) 1);
            byteBuffer.put((byte) 0);
            byteBuffer.put((byte) 12);
            byteBuffer.put((byte) 7);
            byteBuffer.putShort((short) 1);
            byteBuffer.putShort((short) 1);
            byteBuffer.putInt(0);
            byteBuffer.putInt(0);
            byteBuffer.putLong(j);
            byteBuffer.put((byte) 2);
            byteBuffer.put((byte) 0);
            byteBuffer.put(bArr);
            st(byteBuffer, 22);
            byteBuffer.flip();
            return byteBuffer;
        }
        throw new IllegalArgumentException("salt is not 8 bytes long");
    }

    private static ByteBuffer st(ByteBuffer byteBuffer, long j, long j2, long j3) {
        byteBuffer.putInt(24);
        byteBuffer.putShort((short) 1);
        st(byteBuffer, 2);
        byteBuffer.putLong(j);
        byteBuffer.putLong(j2);
        byteBuffer.putInt(20);
        byteBuffer.putShort((short) 2);
        st(byteBuffer, 2);
        byteBuffer.putLong(j3 + 16);
        byteBuffer.putInt(st(j));
        st(byteBuffer, 4);
        byteBuffer.flip();
        return byteBuffer;
    }

    private static void st(t tVar) {
        long j = tVar.ix;
        if (j % 4096 != 0) {
            throw new IllegalArgumentException("APK Signing Block does not start at the page  boundary: " + tVar.ix);
        }
        if ((tVar.l - j) % 4096 == 0) {
            return;
        }
        throw new IllegalArgumentException("Size of APK Signing Block is not a multiple of 4096: " + (tVar.l - tVar.ix));
    }

    private static ByteBuffer st(ByteBuffer byteBuffer, int i, int i2) {
        ByteBuffer duplicate = byteBuffer.duplicate();
        duplicate.position(0);
        duplicate.limit(i2);
        duplicate.position(i);
        return duplicate.slice();
    }

    private static void st(ByteBuffer byteBuffer, int i) {
        byteBuffer.position(byteBuffer.position() + i);
    }

    private static long st(long j, long j2) {
        return ((j + j2) - 1) / j2;
    }

    public static int st(long j) {
        int i = (int) j;
        if (i == j) {
            return i;
        }
        throw new ArithmeticException("integer overflow");
    }
}
