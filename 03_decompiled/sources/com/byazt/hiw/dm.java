package com.byazt.hiw;

import com.tencent.smtt.sdk.TbsListener;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 465, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class dm implements Closeable {
    public final Map<String, l> eb = new HashMap();
    public st ix;
    public l[] k;
    public ix[] l;
    public final FileInputStream st;

    @com.byazt.od.st(st = {0, 1, 465, 889})
    public static class ix {
        public final long dm;
        public final long eb;
        public final int ix;
        public final long k;
        public final long l;
        public final long mi;
        public final long re;
        public final int st;

        private ix(ByteBuffer byteBuffer, int i) throws IOException {
            if (i == 1) {
                this.st = byteBuffer.getInt();
                this.l = byteBuffer.getInt();
                this.k = byteBuffer.getInt();
                this.eb = byteBuffer.getInt();
                this.re = byteBuffer.getInt();
                this.mi = byteBuffer.getInt();
                this.ix = byteBuffer.getInt();
                this.dm = byteBuffer.getInt();
                return;
            }
            if (i != 2) {
                throw new IOException("Unexpected elf class: ".concat(String.valueOf(i)));
            }
            this.st = byteBuffer.getInt();
            this.ix = byteBuffer.getInt();
            this.l = byteBuffer.getLong();
            this.k = byteBuffer.getLong();
            this.eb = byteBuffer.getLong();
            this.re = byteBuffer.getLong();
            this.mi = byteBuffer.getLong();
            this.dm = byteBuffer.getLong();
        }
    }

    @com.byazt.od.st(st = {0, 1, 465, 1766})
    public static class l {
        public final int dm;
        public final long eb;
        public final int ix;
        public final long k;
        public final long l;
        public final long lg;
        public final long m;
        public final int mi;
        public final long re;
        public final int st;
        public String v;

        private l(ByteBuffer byteBuffer, int i) throws IOException {
            if (i == 1) {
                this.st = byteBuffer.getInt();
                this.ix = byteBuffer.getInt();
                this.l = byteBuffer.getInt();
                this.k = byteBuffer.getInt();
                this.eb = byteBuffer.getInt();
                this.re = byteBuffer.getInt();
                this.mi = byteBuffer.getInt();
                this.dm = byteBuffer.getInt();
                this.lg = byteBuffer.getInt();
                this.m = byteBuffer.getInt();
            } else {
                if (i != 2) {
                    throw new IOException("Unexpected elf class: ".concat(String.valueOf(i)));
                }
                this.st = byteBuffer.getInt();
                this.ix = byteBuffer.getInt();
                this.l = byteBuffer.getLong();
                this.k = byteBuffer.getLong();
                this.eb = byteBuffer.getLong();
                this.re = byteBuffer.getLong();
                this.mi = byteBuffer.getInt();
                this.dm = byteBuffer.getInt();
                this.lg = byteBuffer.getLong();
                this.m = byteBuffer.getLong();
            }
            this.v = null;
        }
    }

    @com.byazt.od.st(st = {0, 1, 465, 109})
    public static class st {
        public final short ax;
        public final int dm;
        public final long eb;
        public final short ix;
        public final int k;
        public final short l;
        public final short lg;
        public final short m;
        public final long mi;
        public final long re;
        public final short sl;
        public final byte[] st;
        public final short t;
        public final short v;

        private st(FileChannel fileChannel) throws IOException {
            byte[] bArr = new byte[16];
            this.st = bArr;
            fileChannel.position(0L);
            fileChannel.read(ByteBuffer.wrap(bArr));
            if (bArr[0] != Byte.MAX_VALUE || bArr[1] != 69 || bArr[2] != 76 || bArr[3] != 70) {
                throw new IOException(String.format("bad elf magic: %x %x %x %x.", Byte.valueOf(bArr[0]), Byte.valueOf(bArr[1]), Byte.valueOf(bArr[2]), Byte.valueOf(bArr[3])));
            }
            dm.ix(bArr[4], 1, 2, "bad elf class: " + ((int) bArr[4]));
            dm.ix(bArr[5], 1, 2, "bad elf data encoding: " + ((int) bArr[5]));
            ByteBuffer allocate = ByteBuffer.allocate(bArr[4] == 1 ? 36 : 48);
            allocate.order(bArr[5] == 1 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN);
            dm.ix(fileChannel, allocate, "failed to read rest part of ehdr.");
            this.ix = allocate.getShort();
            this.l = allocate.getShort();
            int i = allocate.getInt();
            this.k = i;
            dm.ix(i, 1, 1, "bad elf version: " + i);
            byte b = bArr[4];
            if (b == 1) {
                this.eb = allocate.getInt();
                this.re = allocate.getInt();
                this.mi = allocate.getInt();
            } else {
                if (b != 2) {
                    throw new IOException("Unexpected elf class: " + ((int) bArr[4]));
                }
                this.eb = allocate.getLong();
                this.re = allocate.getLong();
                this.mi = allocate.getLong();
            }
            this.dm = allocate.getInt();
            this.lg = allocate.getShort();
            this.m = allocate.getShort();
            this.v = allocate.getShort();
            this.sl = allocate.getShort();
            this.t = allocate.getShort();
            this.ax = allocate.getShort();
        }
    }

    private dm(File file) throws IOException {
        l[] lVarArr;
        this.ix = null;
        this.l = null;
        this.k = null;
        FileInputStream fileInputStream = new FileInputStream(file);
        this.st = fileInputStream;
        FileChannel channel = fileInputStream.getChannel();
        this.ix = new st(channel);
        ByteBuffer allocate = ByteBuffer.allocate(128);
        allocate.limit(this.ix.m);
        allocate.order(this.ix.st[5] == 1 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN);
        channel.position(this.ix.re);
        this.l = new ix[this.ix.v];
        for (int i = 0; i < this.l.length; i++) {
            ix(channel, allocate, "failed to read phdr.");
            this.l[i] = new ix(allocate, this.ix.st[4]);
        }
        channel.position(this.ix.mi);
        allocate.limit(this.ix.sl);
        this.k = new l[this.ix.t];
        int i2 = 0;
        while (true) {
            lVarArr = this.k;
            if (i2 >= lVarArr.length) {
                break;
            }
            ix(channel, allocate, "failed to read shdr.");
            this.k[i2] = new l(allocate, this.ix.st[4]);
            i2++;
        }
        short s = this.ix.ax;
        if (s > 0) {
            ByteBuffer st2 = st(lVarArr[s]);
            for (l lVar : this.k) {
                st2.position(lVar.st);
                String st3 = st(st2);
                lVar.v = st3;
                this.eb.put(st3, lVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(FileChannel fileChannel, ByteBuffer byteBuffer, String str) throws IOException {
        byteBuffer.rewind();
        int read = fileChannel.read(byteBuffer);
        if (read == byteBuffer.limit()) {
            byteBuffer.flip();
            return;
        }
        throw new IOException(str + " Rest bytes insufficient, expect to read " + byteBuffer.limit() + " bytes but only " + read + " bytes were read.");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.st.close();
        this.eb.clear();
        this.l = null;
        this.k = null;
    }

    public static boolean st(File file) {
        try {
            com.byazt.qi.mi.st(new dm(file));
            return true;
        } catch (IOException unused) {
            com.byazt.qi.mi.st((Closeable) null);
            return false;
        } catch (Throwable th) {
            com.byazt.qi.mi.st((Closeable) null);
            throw th;
        }
    }

    private static String st(ByteBuffer byteBuffer) {
        byte[] array = byteBuffer.array();
        int position = byteBuffer.position();
        while (byteBuffer.hasRemaining() && array[byteBuffer.position()] != 0) {
            byteBuffer.position(byteBuffer.position() + 1);
        }
        byteBuffer.position(byteBuffer.position() + 1);
        return new String(array, position, (byteBuffer.position() - position) - 1, Charset.forName("ASCII"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(int i, int i2, int i3, String str) throws IOException {
        if (i < i2 || i > i3) {
            throw new IOException(str);
        }
    }

    private ByteBuffer st(l lVar) throws IOException {
        ByteBuffer allocate = ByteBuffer.allocate((int) lVar.re);
        this.st.getChannel().position(lVar.eb);
        ix(this.st.getChannel(), allocate, "failed to read section: " + lVar.v);
        return allocate;
    }
}
