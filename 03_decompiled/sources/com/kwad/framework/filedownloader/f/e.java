package com.kwad.framework.filedownloader.f;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class e {
    public final int aCN;
    public final long aCO;
    public final boolean aCP;
    public final boolean aCQ;
    public final int aCR;
    public final boolean aCS;
    public final boolean aCT;

    public static class a {
        private static final e aCU = new e(0);
    }

    public /* synthetic */ e(byte b) {
        this();
    }

    public static e Dy() {
        return a.aCU;
    }

    public static int cT(int i) {
        if (i > 12) {
            d.d(e.class, "require the count of network thread  is %d, what is more than the max valid count(%d), so adjust to %d auto", Integer.valueOf(i), 12, 12);
            return 12;
        }
        if (i > 0) {
            return i;
        }
        d.d(e.class, "require the count of network thread  is %d, what is less than the min valid count(%d), so adjust to %d auto", Integer.valueOf(i), 1, 1);
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x007b A[Catch: all -> 0x0051, TryCatch #2 {all -> 0x0051, blocks: (B:54:0x002d, B:57:0x0034, B:60:0x003a, B:62:0x0040, B:65:0x0046, B:68:0x004a, B:72:0x0077, B:74:0x007b, B:76:0x007f, B:78:0x0087), top: B:53:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0087 A[Catch: all -> 0x0051, TRY_LEAVE, TryCatch #2 {all -> 0x0051, blocks: (B:54:0x002d, B:57:0x0034, B:60:0x003a, B:62:0x0040, B:65:0x0046, B:68:0x004a, B:72:0x0077, B:74:0x007b, B:76:0x007f, B:78:0x0087), top: B:53:0x002d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private e() {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwad.framework.filedownloader.f.e.<init>():void");
    }
}
