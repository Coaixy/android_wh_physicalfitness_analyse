package com.byazt.qh;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_VIDEO_FIRSTSEG_CONNECT_TIME, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007e A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0083 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0088 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008d A[DONT_GENERATE] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.renderscript.BaseObj] */
    /* JADX WARN: Type inference failed for: r2v5, types: [android.renderscript.BaseObj, android.renderscript.ScriptIntrinsicBlur] */
    @com.bytedance.component.sdk.annotation.RequiresApi(api = 17)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap st(android.content.Context r4, android.graphics.Bitmap r5, int r6) {
        /*
            r0 = 0
            com.byazt.xf.k.st()     // Catch: java.lang.Throwable -> L74
            if (r5 == 0) goto L78
            boolean r1 = r5.isRecycled()     // Catch: java.lang.Throwable -> L74
            if (r1 == 0) goto Le
            goto L78
        Le:
            int r1 = r5.getWidth()     // Catch: java.lang.Throwable -> L74
            float r1 = (float) r1     // Catch: java.lang.Throwable -> L74
            r2 = 1045220557(0x3e4ccccd, float:0.2)
            float r1 = r1 * r2
            int r1 = java.lang.Math.round(r1)     // Catch: java.lang.Throwable -> L74
            int r3 = r5.getHeight()     // Catch: java.lang.Throwable -> L74
            float r3 = (float) r3     // Catch: java.lang.Throwable -> L74
            float r3 = r3 * r2
            int r2 = java.lang.Math.round(r3)     // Catch: java.lang.Throwable -> L74
            r3 = 0
            android.graphics.Bitmap r5 = android.graphics.Bitmap.createScaledBitmap(r5, r1, r2, r3)     // Catch: java.lang.Throwable -> L74
            android.graphics.Bitmap r1 = android.graphics.Bitmap.createBitmap(r5)     // Catch: java.lang.Throwable -> L74
            android.renderscript.RenderScript r4 = android.renderscript.RenderScript.create(r4)     // Catch: java.lang.Throwable -> L74
            if (r4 != 0) goto L3a
            if (r4 == 0) goto L39
            r4.destroy()
        L39:
            return r0
        L3a:
            android.renderscript.Element r2 = android.renderscript.Element.U8_4(r4)     // Catch: java.lang.Throwable -> L6f
            android.renderscript.ScriptIntrinsicBlur r2 = android.renderscript.ScriptIntrinsicBlur.create(r4, r2)     // Catch: java.lang.Throwable -> L6f
            android.renderscript.Allocation r5 = android.renderscript.Allocation.createFromBitmap(r4, r5)     // Catch: java.lang.Throwable -> L6b
            android.renderscript.Allocation r3 = android.renderscript.Allocation.createFromBitmap(r4, r1)     // Catch: java.lang.Throwable -> L68
            float r6 = (float) r6
            r2.setRadius(r6)     // Catch: java.lang.Throwable -> L66
            r2.setInput(r5)     // Catch: java.lang.Throwable -> L66
            r2.forEach(r3)     // Catch: java.lang.Throwable -> L66
            r3.copyTo(r1)     // Catch: java.lang.Throwable -> L66
            if (r5 == 0) goto L5c
            r5.destroy()
        L5c:
            r3.destroy()
            r2.destroy()
            r4.destroy()
            return r1
        L66:
            r6 = move-exception
            goto L79
        L68:
            r6 = move-exception
            r3 = r0
            goto L79
        L6b:
            r6 = move-exception
            r5 = r0
            r3 = r5
            goto L79
        L6f:
            r6 = move-exception
            r5 = r0
        L71:
            r2 = r5
            r3 = r2
            goto L79
        L74:
            r6 = move-exception
            r4 = r0
            r5 = r4
            goto L71
        L78:
            return r0
        L79:
            com.byazt.hd.ax.st(r6)     // Catch: java.lang.Throwable -> L91
            if (r5 == 0) goto L81
            r5.destroy()
        L81:
            if (r3 == 0) goto L86
            r3.destroy()
        L86:
            if (r2 == 0) goto L8b
            r2.destroy()
        L8b:
            if (r4 == 0) goto L90
            r4.destroy()
        L90:
            return r0
        L91:
            r6 = move-exception
            if (r5 == 0) goto L97
            r5.destroy()
        L97:
            if (r3 == 0) goto L9c
            r3.destroy()
        L9c:
            if (r2 == 0) goto La1
            r2.destroy()
        La1:
            if (r4 == 0) goto La6
            r4.destroy()
        La6:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.qh.ix.st(android.content.Context, android.graphics.Bitmap, int):android.graphics.Bitmap");
    }
}
