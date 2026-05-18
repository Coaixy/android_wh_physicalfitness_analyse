package com.byazt.wuy;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.math.BigInteger;
import java.util.HashSet;
import java.util.logging.Logger;

@com.byazt.od.st(st = {0, 1, 56, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static final Logger re = Logger.getLogger(st.class.getName());
    public C0306st eb;
    public final dm ix;
    public final eb k;
    public final mi l;
    public final byte[] st;

    @com.byazt.od.st(st = {0, 1, 56, 230})
    /* renamed from: com.byazt.wuy.st$st, reason: collision with other inner class name */
    public static class C0306st {
        public final int eb;
        public final int ix;
        public final int k;
        public final int l;
        public final short st;

        public C0306st(short s, int i, int i2, int i3) {
            this.st = s;
            this.ix = i;
            this.l = i2;
            this.k = i3;
            this.eb = i3 + i2;
        }

        public static C0306st st(mi miVar, eb ebVar) throws IOException {
            int st = ebVar.st();
            try {
                return new C0306st(miVar.readShort(), miVar.readShort(), miVar.readInt(), st);
            } catch (EOFException unused) {
                return new C0306st((short) -1, 0, 0, ebVar.st());
            }
        }
    }

    public st(byte[] bArr, dm dmVar) {
        eb ebVar = new eb(new ByteArrayInputStream(bArr));
        this.k = ebVar;
        this.l = new mi(new lg(ebVar));
        this.st = bArr;
        this.ix = dmVar;
    }

    private void dm() throws IOException {
        int st = v.st(this.l);
        v.st(this.st, this.l.readInt(), st, this.ix);
        int readInt = this.l.readInt();
        for (int i = 0; i < readInt; i++) {
            int st2 = v.st(this.l);
            v.st(this.st, this.l.readInt(), st2, this.ix);
            lg();
        }
    }

    private void eb() throws IOException {
        ix(514);
        this.l.readUnsignedByte();
        this.l.skipBytes(3);
        this.l.skipBytes(this.l.readInt() * 4);
    }

    private void ix() throws IOException {
        ix(512);
        this.l.readInt();
        this.l.skipBytes(256);
        this.l.st();
        this.l.st();
        this.l.st();
        this.l.st();
        if (this.eb.ix == 288 && this.l.readInt() > 0) {
            throw new RuntimeException("don't support");
        }
        sl.st(this.l);
        sl.st(this.l);
        v();
        boolean z = true;
        while (z) {
            short s = this.eb.st;
            if (s == 514) {
                k();
            } else if (s != 515) {
                z = false;
            } else {
                l();
            }
        }
    }

    private void k() throws IOException {
        eb();
        short s = v().st;
        while (s == 514) {
            eb();
            s = v().st;
        }
        while (s == 513) {
            re();
            if (this.k.st() < this.eb.eb) {
                re.warning("Unknown data detected. Skipping: " + (this.eb.eb - this.k.st()) + " byte(s)");
                eb ebVar = this.k;
                ebVar.skip((long) (this.eb.eb - ebVar.st()));
            }
            s = v().st;
        }
    }

    private void l() throws IOException {
        ix(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_EXACT);
        int readInt = this.l.readInt();
        for (int i = 0; i < readInt; i++) {
            this.l.readInt();
            this.l.skipBytes(256);
        }
        while (v().st == 513) {
            k();
        }
    }

    private void lg() throws IOException {
        this.l.st((short) 8);
        this.l.st((byte) 0);
        byte readByte = this.l.readByte();
        int st = v.st(this.l);
        int readInt = this.l.readInt();
        if (readByte == 1) {
            v.st(this.st, readInt, st, this.ix);
        }
        if (readByte == 2) {
            v.st(this.st, readInt, st, this.ix);
        }
    }

    private void m() throws IOException {
        int readInt = this.l.readInt();
        int i = 28;
        if (readInt < 28) {
            throw new RuntimeException("Config size < 28");
        }
        this.l.readShort();
        this.l.readShort();
        this.l.readByte();
        this.l.readByte();
        this.l.readByte();
        this.l.readByte();
        this.l.readByte();
        this.l.readByte();
        this.l.readUnsignedShort();
        this.l.readByte();
        this.l.readByte();
        this.l.readByte();
        this.l.skipBytes(1);
        this.l.readShort();
        this.l.readShort();
        this.l.readShort();
        this.l.skipBytes(2);
        if (readInt >= 32) {
            this.l.readByte();
            this.l.readByte();
            this.l.readShort();
            i = 32;
        }
        if (readInt >= 36) {
            this.l.readShort();
            this.l.readShort();
            i = 36;
        }
        if (readInt >= 48) {
            st(4).toCharArray();
            st(8).toCharArray();
            i = 48;
        }
        if (readInt >= 52) {
            this.l.readByte();
            this.l.readByte();
            this.l.skipBytes(2);
            i = 52;
        }
        if (readInt >= 56) {
            this.l.skipBytes(4);
            i = 56;
        }
        int i2 = readInt - 56;
        if (i2 > 0) {
            byte[] bArr = new byte[i2];
            i += i2;
            this.l.readFully(bArr);
            BigInteger bigInteger = new BigInteger(1, bArr);
            if (bigInteger.equals(BigInteger.ZERO)) {
                re.fine(String.format("Config flags size > %d, but exceeding bytes are all zero, so it should be ok.", 56));
            } else {
                re.warning(String.format("Config flags size > %d. Size = %d. Exceeding bytes: 0x%X.", 56, Integer.valueOf(readInt), bigInteger));
            }
        }
        int i3 = readInt - i;
        if (i3 > 0) {
            this.l.skipBytes(i3);
        }
    }

    private void mi() throws IOException {
        if (this.l.readShort() < 0) {
            throw new RuntimeException("Entry size is under 0 bytes.");
        }
        short readShort = this.l.readShort();
        this.l.readInt();
        if ((readShort & 1) == 0) {
            lg();
        } else {
            dm();
        }
    }

    private void re() throws IOException {
        ix(513);
        this.l.readUnsignedByte();
        this.l.readByte();
        this.l.skipBytes(2);
        int readInt = this.l.readInt();
        int readInt2 = this.l.readInt();
        m();
        int i = (this.eb.k + readInt2) - (readInt * 4);
        if (i != this.k.st()) {
            re.warning("Invalid data detected. Skipping: " + (i - this.k.st()) + " byte(s)");
            this.l.skipBytes(i - this.k.st());
        }
        int[] st = this.l.st(readInt);
        HashSet hashSet = new HashSet();
        for (int i2 : st) {
            if (i2 != -1 && !hashSet.contains(Integer.valueOf(i2))) {
                mi();
                hashSet.add(Integer.valueOf(i2));
            }
        }
    }

    private C0306st v() throws IOException {
        C0306st st = C0306st.st(this.l, this.k);
        this.eb = st;
        return st;
    }

    public void st() throws IOException {
        l(2);
        int readInt = this.l.readInt();
        sl.st(this.l);
        v();
        for (int i = 0; i < readInt; i++) {
            ix();
        }
    }

    private String st(int i) throws IOException {
        int i2;
        short s;
        StringBuilder sb = new StringBuilder(16);
        while (true) {
            i2 = i - 1;
            if (i == 0 || this.l.readByte() == 0) {
                break;
            }
            sb.append((char) s);
            i = i2;
        }
        this.l.skipBytes(i2);
        return sb.toString();
    }

    private void l(int i) throws IOException {
        v();
        ix(i);
    }

    private void ix(int i) {
        if (this.eb.st != i) {
            throw new RuntimeException(String.format("Invalid chunk type: expected=0x%08x, got=0x%08x", Integer.valueOf(i), Short.valueOf(this.eb.st)));
        }
    }
}
