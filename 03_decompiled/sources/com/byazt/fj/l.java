package com.byazt.fj;

import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;

@com.byazt.od.st(st = {0, 1, 1728, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class l {
    public static ix st(RandomAccessFile randomAccessFile, long j, long j2) {
        return st(randomAccessFile.getChannel(), j, j2);
    }

    public static ix st(FileChannel fileChannel, long j, long j2) {
        fileChannel.getClass();
        return new k(fileChannel, j, j2);
    }
}
