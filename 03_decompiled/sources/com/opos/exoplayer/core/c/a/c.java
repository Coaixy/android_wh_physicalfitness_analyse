package com.opos.exoplayer.core.c.a;

import android.util.Pair;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.google.android.exoplayer2.util.MimeTypes;
import com.opos.exoplayer.core.Format;
import com.opos.exoplayer.core.c.a.b;
import com.opos.exoplayer.core.c.n;
import com.opos.exoplayer.core.drm.DrmInitData;
import com.opos.exoplayer.core.i.f;
import com.opos.exoplayer.core.i.p;
import java.util.Collections;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class c extends b {
    private static final int[] b = {AVMDLDataLoader.KeyIsIsMaxTlsVersion, 11025, 22050, 44100};
    private boolean c;
    private boolean d;
    private int e;

    public c(n nVar) {
        super(nVar);
    }

    @Override // com.opos.exoplayer.core.c.a.b
    public boolean a(p pVar) {
        Format a2;
        if (this.c) {
            pVar.d(1);
        } else {
            int g = pVar.g();
            int i = (g >> 4) & 15;
            this.e = i;
            if (i == 2) {
                a2 = Format.a(null, "audio/mpeg", null, -1, -1, 1, b[(g >> 2) & 3], null, null, 0, null);
            } else if (i == 7 || i == 8) {
                a2 = Format.a((String) null, i == 7 ? MimeTypes.AUDIO_ALAW : MimeTypes.AUDIO_MLAW, (String) null, -1, -1, 1, 8000, (g & 1) == 1 ? 2 : 3, (List<byte[]>) null, (DrmInitData) null, 0, (String) null);
            } else {
                if (i != 10) {
                    throw new b.a("Audio format not supported: " + this.e);
                }
                this.c = true;
            }
            this.f7611a.a(a2);
            this.d = true;
            this.c = true;
        }
        return true;
    }

    @Override // com.opos.exoplayer.core.c.a.b
    public void b(p pVar, long j) {
        if (this.e == 2) {
            int b2 = pVar.b();
            this.f7611a.a(pVar, b2);
            this.f7611a.a(j, 1, b2, 0, null);
            return;
        }
        int g = pVar.g();
        if (g != 0 || this.d) {
            if (this.e != 10 || g == 1) {
                int b3 = pVar.b();
                this.f7611a.a(pVar, b3);
                this.f7611a.a(j, 1, b3, 0, null);
                return;
            }
            return;
        }
        int b4 = pVar.b();
        byte[] bArr = new byte[b4];
        pVar.a(bArr, 0, b4);
        Pair<Integer, Integer> a2 = f.a(bArr);
        this.f7611a.a(Format.a(null, MimeTypes.AUDIO_AAC, null, -1, -1, ((Integer) a2.second).intValue(), ((Integer) a2.first).intValue(), Collections.singletonList(bArr), null, 0, null));
        this.d = true;
    }
}
