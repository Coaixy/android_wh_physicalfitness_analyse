package com.byazt.j;

import com.byazt.hd.ax;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 172, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {

    @com.byazt.od.st(st = {0, 1, 172, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RENDER_ERROR})
    public static class ix extends com.byazt.yo.l {
        public long ix;
        public Process st;

        public ix(Process process, long j) {
            super("LogcatDump$TimerThread");
            this.st = process;
            this.ix = j;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                Thread.sleep(this.ix);
            } catch (InterruptedException e) {
                ax.st(e);
            }
            Process process = this.st;
            if (process != null) {
                process.destroy();
            }
        }
    }

    @com.byazt.od.st(st = {0, 1, 172, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_SAVED_HOST_TIME})
    public static class st extends com.byazt.yo.l {
        public List<String> ix;
        public InputStream st;

        public st(InputStream inputStream, List<String> list) {
            super("LogcatDump$LogDumperThread");
            this.st = inputStream;
            this.ix = list;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.st));
            int i = 32768;
            while (true) {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        if (!readLine.startsWith("---------")) {
                            i -= readLine.getBytes("UTF-8").length;
                            if (i < 0) {
                                break;
                            } else {
                                this.ix.add(readLine);
                            }
                        }
                    } else {
                        break;
                    }
                } catch (IOException unused) {
                    return;
                } finally {
                    com.byazt.xe.re.st(bufferedReader);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x004d, code lost:
    
        if (r4 == null) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List<java.lang.String> st(int r3, int r4) {
        /*
            java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList
            r0.<init>()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r4 = st(r4)
            java.lang.String r1 = "logcat"
            java.lang.String r2 = "-t"
            java.lang.String[] r3 = new java.lang.String[]{r1, r2, r3, r4}
            r4 = 0
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L49
            java.lang.Process r4 = r1.exec(r3)     // Catch: java.lang.Throwable -> L49
            com.byazt.j.k$st r3 = new com.byazt.j.k$st     // Catch: java.lang.Throwable -> L49
            java.io.InputStream r1 = r4.getInputStream()     // Catch: java.lang.Throwable -> L49
            r3.<init>(r1, r0)     // Catch: java.lang.Throwable -> L49
            r3.start()     // Catch: java.lang.Throwable -> L49
            com.byazt.j.k$st r3 = new com.byazt.j.k$st     // Catch: java.lang.Throwable -> L49
            java.io.InputStream r1 = r4.getErrorStream()     // Catch: java.lang.Throwable -> L49
            r3.<init>(r1, r0)     // Catch: java.lang.Throwable -> L49
            r3.start()     // Catch: java.lang.Throwable -> L49
            com.byazt.j.k$ix r3 = new com.byazt.j.k$ix     // Catch: java.lang.Throwable -> L49
            r1 = 3000(0xbb8, double:1.482E-320)
            r3.<init>(r4, r1)     // Catch: java.lang.Throwable -> L49
            r3.start()     // Catch: java.lang.Throwable -> L49
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L49
            r4.waitFor(r1, r3)     // Catch: java.lang.Throwable -> L49
        L45:
            r4.destroy()
            goto L50
        L49:
            r3 = move-exception
            com.byazt.hd.ax.st(r3)     // Catch: java.lang.Throwable -> L51
            if (r4 == 0) goto L50
            goto L45
        L50:
            return r0
        L51:
            r3 = move-exception
            if (r4 == 0) goto L57
            r4.destroy()
        L57:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.j.k.st(int, int):java.util.List");
    }

    private static String st(int i) {
        String[] strArr = {"*:V", "*:D", "*:I", "*:W", "*:E", "*:F"};
        if (i >= 0 && i < 6) {
            return strArr[i];
        }
        return "*:V";
    }
}
