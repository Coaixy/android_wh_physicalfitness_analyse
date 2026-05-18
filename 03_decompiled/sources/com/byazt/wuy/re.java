package com.byazt.wuy;

import java.io.DataInput;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, 56, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class re implements DataInput {
    public final lg st;

    public re(lg lgVar) {
        this.st = lgVar;
    }

    @Override // java.io.DataInput
    public boolean readBoolean() throws IOException {
        return this.st.readBoolean();
    }

    @Override // java.io.DataInput
    public byte readByte() throws IOException {
        return this.st.readByte();
    }

    @Override // java.io.DataInput
    public char readChar() throws IOException {
        return this.st.readChar();
    }

    @Override // java.io.DataInput
    public double readDouble() throws IOException {
        return this.st.readDouble();
    }

    @Override // java.io.DataInput
    public float readFloat() throws IOException {
        return this.st.readFloat();
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr, int i, int i2) throws IOException {
        this.st.readFully(bArr, i, i2);
    }

    @Override // java.io.DataInput
    public int readInt() throws IOException {
        return this.st.readInt();
    }

    @Override // java.io.DataInput
    public String readLine() throws IOException {
        return this.st.readLine();
    }

    @Override // java.io.DataInput
    public long readLong() throws IOException {
        return this.st.readLong();
    }

    @Override // java.io.DataInput
    public short readShort() throws IOException {
        return this.st.readShort();
    }

    @Override // java.io.DataInput
    public String readUTF() throws IOException {
        return this.st.readUTF();
    }

    @Override // java.io.DataInput
    public int readUnsignedByte() throws IOException {
        return this.st.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public int readUnsignedShort() throws IOException {
        return this.st.readUnsignedShort();
    }

    @Override // java.io.DataInput
    public int skipBytes(int i) throws IOException {
        return this.st.skipBytes(i);
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr) throws IOException {
        this.st.readFully(bArr);
    }
}
