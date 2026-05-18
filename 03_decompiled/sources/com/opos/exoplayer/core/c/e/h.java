package com.opos.exoplayer.core.c.e;

import com.google.android.exoplayer2.audio.OpusUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import com.opos.exoplayer.core.Format;
import com.opos.exoplayer.core.c.e.i;
import com.opos.exoplayer.core.i.p;
import com.opos.exoplayer.core.i.y;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import okio.Utf8;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class h extends i {

    /* renamed from: a, reason: collision with root package name */
    private static final int f7658a = y.f("Opus");
    private static final byte[] b = {79, 112, 117, 115, 72, 101, 97, 100};
    private boolean c;

    private long a(byte[] bArr) {
        int i;
        byte b2 = bArr[0];
        int i2 = b2 & 255;
        int i3 = b2 & 3;
        if (i3 != 0) {
            i = 2;
            if (i3 != 1 && i3 != 2) {
                i = bArr[1] & Utf8.REPLACEMENT_BYTE;
            }
        } else {
            i = 1;
        }
        int i4 = i2 >> 3;
        return i * (i4 >= 16 ? 2500 << r0 : i4 >= 12 ? 10000 << (i4 & 1) : (i4 & 3) == 3 ? 60000 : 10000 << r0);
    }

    @Override // com.opos.exoplayer.core.c.e.i
    public long b(p pVar) {
        return b(a(pVar.f7840a));
    }

    private void a(List<byte[]> list, int i) {
        list.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong((i * 1000000000) / 48000).array());
    }

    @Override // com.opos.exoplayer.core.c.e.i
    public void a(boolean z) {
        super.a(z);
        if (z) {
            this.c = false;
        }
    }

    public static boolean a(p pVar) {
        int b2 = pVar.b();
        byte[] bArr = b;
        if (b2 < bArr.length) {
            return false;
        }
        byte[] bArr2 = new byte[bArr.length];
        pVar.a(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // com.opos.exoplayer.core.c.e.i
    public boolean a(p pVar, long j, i.b bVar) {
        if (this.c) {
            boolean z = pVar.o() == f7658a;
            pVar.c(0);
            return z;
        }
        byte[] copyOf = Arrays.copyOf(pVar.f7840a, pVar.c());
        int i = copyOf[9] & 255;
        int i2 = ((copyOf[11] & 255) << 8) | (copyOf[10] & 255);
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(copyOf);
        a(arrayList, i2);
        a(arrayList, 3840);
        bVar.f7660a = Format.a(null, MimeTypes.AUDIO_OPUS, null, -1, -1, i, OpusUtil.SAMPLE_RATE, arrayList, null, 0, null);
        this.c = true;
        return true;
    }
}
