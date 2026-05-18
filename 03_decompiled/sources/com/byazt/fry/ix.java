package com.byazt.fry;

import com.byazt.hd.ax;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

@com.byazt.od.st(st = {0, 1, 640, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix extends st {
    public int ix;
    public volatile boolean l;
    public int st;

    public ix(int i, int i2) {
        this.st = 15;
        this.ix = 3;
        if (i <= 0) {
            throw new IllegalArgumentException("Max count must be positive number!");
        }
        this.st = i;
        this.ix = i2;
    }

    private void k(List<File> list) {
        if (list != null) {
            try {
                if (list.size() == 0) {
                    return;
                }
                long ix = ix(list);
                int size = list.size();
                boolean st = st(ix, size);
                if (st) {
                    ax.st("splashLoadAd", "不满足删除条件，不执行删除操作(true)".concat(String.valueOf(st)));
                    return;
                }
                TreeMap treeMap = new TreeMap();
                for (File file : list) {
                    treeMap.put(Long.valueOf(file.lastModified()), file);
                }
                for (Map.Entry entry : treeMap.entrySet()) {
                    if (entry != null && !st) {
                        ax.k("splashLoadAd", "LRUDeleteFile deleting fileTime ".concat(String.valueOf(((Long) entry.getKey()).longValue())));
                        File file2 = (File) entry.getValue();
                        long length = file2.length();
                        if (file2.delete()) {
                            size--;
                            ix -= length;
                            ax.st("splashLoadAd", "删除 一个 Cache file 当前总个数：".concat(String.valueOf(size)));
                        } else {
                            ax.k("splashLoadAd", "Error deleting file " + file2 + " for trimming cache");
                        }
                        if (st(file2, ix, size)) {
                            ax.st("splashLoadAd", "停止删除 当前总个数 totalCount：" + size + " 最大值存储上限个数 maxCount " + this.st + " 最小个数 " + this.ix);
                            return;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    private void l(List<File> list) {
        long ix = ix(list);
        int size = list.size();
        if (st(ix, size)) {
            return;
        }
        for (File file : list) {
            long length = file.length();
            if (file.delete()) {
                size--;
                ix -= length;
                ax.st("TotalCountLruDiskFile", "Cache file " + file + " is deleted because it exceeds cache limit");
            } else {
                ax.st("TotalCountLruDiskFile", "Error deleting file " + file + " for trimming cache");
            }
            if (st(file, ix, size)) {
                return;
            }
        }
    }

    @Override // com.byazt.fry.st
    public boolean st(long j, int i) {
        return i <= this.st;
    }

    @Override // com.byazt.fry.st
    public boolean st(File file, long j, int i) {
        return i <= this.ix;
    }

    @Override // com.byazt.fry.st
    public void st(List<File> list) {
        if (this.l) {
            k(list);
            this.l = false;
        } else {
            l(list);
        }
    }
}
