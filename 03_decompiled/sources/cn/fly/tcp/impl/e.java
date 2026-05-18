package cn.fly.tcp.impl;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class e implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final int f1331a;
    public final int b;
    public long c;
    public String d;

    public e(int i) {
        this(i, null);
    }

    public static e b(ByteBuffer byteBuffer) {
        int i;
        e c = c(byteBuffer);
        if (c != null && (i = c.f1331a) > 0) {
            if (i > byteBuffer.remaining()) {
                return null;
            }
            byte[] bArr = new byte[c.f1331a];
            byteBuffer.get(bArr);
            c.d = new String(bArr);
        }
        return c;
    }

    public static e c(ByteBuffer byteBuffer) {
        if (byteBuffer.get() != 1) {
            return null;
        }
        int i = byteBuffer.getInt();
        int i2 = byteBuffer.getInt();
        if (i2 > 9999) {
            return null;
        }
        return new e(i, i2, byteBuffer.getLong(), null);
    }

    public byte[] a() {
        ByteBuffer allocate = ByteBuffer.allocate(b());
        allocate.put((byte) 1);
        allocate.putInt(this.f1331a);
        allocate.putInt(this.b);
        allocate.putLong(this.c);
        String str = this.d;
        if (str != null) {
            allocate.put(str.getBytes(Charset.forName("UTF-8")));
        }
        return allocate.array();
    }

    public e(int i, String str) {
        this(str != null ? str.length() : 0, i, 0L, str);
    }

    public e(int i, int i2, long j, String str) {
        this.f1331a = i;
        this.b = i2;
        this.c = j;
        this.d = str;
    }

    public int b() {
        return this.f1331a + 17;
    }

    public static List<e> a(ByteBuffer byteBuffer) {
        e b;
        ArrayList arrayList = new ArrayList();
        while (byteBuffer.remaining() >= 17 && (b = b(byteBuffer)) != null) {
            arrayList.add(b);
        }
        return arrayList;
    }
}
