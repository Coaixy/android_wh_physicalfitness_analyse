package com.byazt.ki;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import java.io.File;

@com.byazt.od.st(st = {0, 1, 1705, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements com.byazt.mr.ix, Cloneable {
    public static volatile com.byazt.mr.ix mi;
    public boolean eb;
    public int ix;
    public boolean k;
    public int l;
    public File re;
    public long st;

    public st(int i, long j, File file) {
        this(i, 524288, j, i != 0, j != 0, file);
    }

    private static long ix() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return statFs.getAvailableBlocks() * statFs.getBlockSize();
    }

    public static void st(Context context, com.byazt.mr.ix ixVar) {
        if (ixVar != null) {
            mi = ixVar;
        } else {
            mi = st(new File(com.byazt.nt.ix.ix(context), "image"));
        }
    }

    @Override // com.byazt.mr.ix
    public File getCacheDir() {
        return this.re;
    }

    @Override // com.byazt.mr.ix
    public long getFileCacheSize() {
        return this.st;
    }

    @Override // com.byazt.mr.ix
    public int getMemoryCacheSize() {
        return this.ix;
    }

    @Override // com.byazt.mr.ix
    public int getRawMemoryCacheSize() {
        return this.l;
    }

    @Override // com.byazt.mr.ix
    public boolean isDiskCache() {
        return this.eb;
    }

    @Override // com.byazt.mr.ix
    public boolean isMemoryCache() {
        return this.k;
    }

    @Override // com.byazt.mr.ix
    public boolean isQueryAll() {
        return true;
    }

    @Override // com.byazt.mr.ix
    public boolean isRawMemoryCache() {
        return this.l > 0;
    }

    public st(int i, int i2, long j, boolean z, boolean z2, File file) {
        this.st = j;
        this.ix = i;
        this.l = i2;
        this.k = z;
        this.eb = z2;
        this.re = file;
    }

    public static com.byazt.mr.ix st(File file) {
        int min;
        long min2;
        file.mkdirs();
        if (mi == null) {
            min = Math.min(Long.valueOf(Runtime.getRuntime().maxMemory()).intValue() / 16, 10485760);
            min2 = Math.min(ix() / 16, 31457280L);
        } else {
            min = Math.min(mi.getMemoryCacheSize() / 2, 10485760);
            min2 = Math.min(mi.getFileCacheSize() / 2, 31457280L);
        }
        return new st(Math.max(min, 5242880), Math.max(min2, 10485760L), file);
    }

    public static com.byazt.mr.ix st() {
        return mi;
    }
}
