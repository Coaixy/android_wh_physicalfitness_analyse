package com.byazt.sl;

import android.content.Context;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg extends st {
    public String eb;
    public String k;

    public lg(Context context, com.byazt.ytr.st stVar, String str, String str2, String str3) {
        super(context, stVar, str);
        this.k = str2;
        this.eb = str3;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00a2  */
    @Override // com.byazt.sl.eb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.content.Intent ix() {
        /*
            r10 = this;
            com.byazt.ytr.st r0 = r10.ix
            java.lang.String r1 = "s"
            java.lang.String r0 = r0.l(r1)
            com.byazt.ytr.st r1 = r10.ix
            java.lang.String r2 = "ak"
            java.lang.String r1 = r1.l(r2)
            java.lang.String r1 = com.byazt.ho.l.st(r1, r0)
            com.byazt.ytr.st r2 = r10.ix
            java.lang.String r3 = "am"
            java.lang.String r2 = r2.l(r3)
            java.lang.String r2 = com.byazt.ho.l.st(r2, r0)
            com.byazt.ytr.st r3 = r10.ix
            java.lang.String r4 = "an"
            java.lang.String r3 = r3.l(r4)
            java.lang.String r3 = com.byazt.ho.l.st(r3, r0)
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            r5 = 0
            if (r4 != 0) goto Ld3
            java.lang.String r4 = ","
            java.lang.String[] r6 = r3.split(r4)
            int r6 = r6.length
            r7 = 2
            if (r6 == r7) goto L3f
            goto Ld3
        L3f:
            java.lang.String[] r3 = r3.split(r4)
            com.byazt.ytr.st r6 = r10.ix
            java.lang.String r8 = "al"
            java.lang.String r6 = r6.l(r8)
            java.lang.String r6 = com.byazt.ho.l.st(r6, r0)
            com.byazt.ytr.st r8 = r10.ix
            java.lang.String r9 = "ao"
            java.lang.String r8 = r8.l(r9)
            java.lang.String r0 = com.byazt.ho.l.st(r8, r0)
            boolean r8 = android.text.TextUtils.isEmpty(r0)
            if (r8 != 0) goto Ld3
            java.lang.String[] r8 = r0.split(r4)
            int r8 = r8.length
            if (r8 == r7) goto L69
            goto Ld3
        L69:
            java.lang.String[] r0 = r0.split(r4)
            com.byazt.ytr.st r4 = r10.ix
            java.lang.String r7 = "download_dir"
            org.json.JSONObject r4 = r4.k(r7)
            if (r4 == 0) goto Lab
            java.lang.String r5 = "dir_name"
            java.lang.String r4 = r4.optString(r5)
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            if (r5 != 0) goto L97
            java.lang.String r5 = "%s"
            boolean r5 = r4.contains(r5)
            if (r5 == 0) goto L97
            java.lang.String r5 = r10.eb     // Catch: java.lang.Throwable -> L97
            java.lang.Object[] r5 = new java.lang.Object[]{r5}     // Catch: java.lang.Throwable -> L97
            java.lang.String r4 = java.lang.String.format(r4, r5)     // Catch: java.lang.Throwable -> L97
        L95:
            r5 = r4
            goto L9a
        L97:
            java.lang.String r4 = r10.eb
            goto L95
        L9a:
            int r4 = r5.length()
            r7 = 255(0xff, float:3.57E-43)
            if (r4 <= r7) goto Lab
            int r4 = r5.length()
            int r4 = r4 - r7
            java.lang.String r5 = r6.substring(r4)
        Lab:
            android.content.Intent r4 = new android.content.Intent
            r4.<init>(r1)
            r1 = 0
            r7 = r0[r1]
            r8 = 1
            r0 = r0[r8]
            r4.putExtra(r7, r0)
            java.lang.String r0 = r10.k
            r4.putExtra(r2, r0)
            r4.putExtra(r6, r5)
            r0 = r3[r1]
            r1 = r3[r8]
            int r1 = java.lang.Integer.parseInt(r1)
            r4.putExtra(r0, r1)
            r0 = 268468224(0x10008000, float:2.5342157E-29)
            r4.addFlags(r0)
            return r4
        Ld3:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.sl.lg.ix():android.content.Intent");
    }
}
