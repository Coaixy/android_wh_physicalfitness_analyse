package com.byazt.d;

import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.o.re;
import com.byazt.us.ek;
import com.tencent.smtt.sdk.TbsListener;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st implements com.byazt.us.st {
    public String st = "video_reward_full";
    public String ix = "video_brand";
    public String l = "video_splash";
    public String k = "video_default";
    public String eb = null;
    public String re = null;
    public String mi = null;
    public String dm = null;
    public String lg = null;

    private Set<String> ix() {
        HashSet hashSet = new HashSet();
        for (com.byazt.z.st stVar : com.byazt.z.st.st.values()) {
            if (stVar != null && stVar.st() != null) {
                re st = stVar.st();
                hashSet.add(com.byazt.b.l.ix(st.getCacheParentDir(), st.getFileNameKey()).getAbsolutePath());
                hashSet.add(com.byazt.b.l.l(st.getCacheParentDir(), st.getFileNameKey()).getAbsolutePath());
            }
        }
        for (com.byazt.e.ix ixVar : com.byazt.e.l.st.values()) {
            if (ixVar != null && ixVar.st() != null) {
                ek st2 = ixVar.st();
                hashSet.add(com.byazt.b.l.ix(st2.getCacheParentDir(), st2.getFileNameKey()).getAbsolutePath());
                hashSet.add(com.byazt.b.l.l(st2.getCacheParentDir(), st2.getFileNameKey()).getAbsolutePath());
            }
        }
        return hashSet;
    }

    private static void st(File[] fileArr, int i, Set<String> set) {
        if (i >= 0 && fileArr != null) {
            try {
                if (fileArr.length > i) {
                    List asList = Arrays.asList(fileArr);
                    Collections.sort(asList, new Comparator<File>() { // from class: com.byazt.d.st.1
                        @Override // java.util.Comparator
                        /* renamed from: st, reason: merged with bridge method [inline-methods] */
                        public int compare(File file, File file2) {
                            long lastModified = file2.lastModified() - file.lastModified();
                            if (lastModified == 0) {
                                return 0;
                            }
                            return lastModified < 0 ? -1 : 1;
                        }
                    });
                    while (i < asList.size()) {
                        File file = (File) asList.get(i);
                        if (set != null && !set.contains(file.getAbsolutePath())) {
                            ((File) asList.get(i)).delete();
                        }
                        i++;
                    }
                }
            } catch (Throwable th) {
                ax.st(th);
            }
        }
    }

    @Override // com.byazt.us.st
    public synchronized void clearCache() {
        try {
            com.byazt.k.l.st("Exec clear video cache ");
            com.byazt.k.l.st(this.eb);
            Set<String> set = null;
            for (com.byazt.a.st stVar : st()) {
                File[] st = stVar.st();
                if (st != null && st.length >= stVar.ix()) {
                    if (set == null) {
                        set = ix();
                    }
                    int ix = stVar.ix() - 2;
                    if (ix < 0) {
                        ix = 0;
                    }
                    st(stVar.st(), ix, set);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.byazt.us.st
    public String getBrandCacheDir() {
        if (this.mi == null) {
            this.mi = this.eb + File.separator + this.ix;
            File file = new File(this.mi);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.mi;
    }

    @Override // com.byazt.us.st
    public long getCachedSize(ek ekVar) {
        if (TextUtils.isEmpty(ekVar.getCacheParentDir()) || TextUtils.isEmpty(ekVar.getFileNameKey())) {
            return 0L;
        }
        return com.byazt.b.l.st(ekVar.getCacheParentDir(), ekVar.getFileNameKey());
    }

    @Override // com.byazt.us.st
    public String getOtherCacheDir() {
        if (this.lg == null) {
            this.lg = this.eb + File.separator + this.k;
            File file = new File(this.lg);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.lg;
    }

    @Override // com.byazt.us.st
    public String getRewardFullCacheDir() {
        if (this.re == null) {
            this.re = this.eb + File.separator + this.st;
            File file = new File(this.re);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.re;
    }

    @Override // com.byazt.us.st
    public String getSplashCacheDir() {
        if (this.dm == null) {
            this.dm = this.eb + File.separator + this.l;
            File file = new File(this.dm);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.dm;
    }

    @Override // com.byazt.us.st
    public boolean isVideoCached(ek ekVar) {
        if (TextUtils.isEmpty(ekVar.getCacheParentDir()) || TextUtils.isEmpty(ekVar.getFileNameKey())) {
            return false;
        }
        return new File(ekVar.getCacheParentDir(), ekVar.getFileNameKey()).exists();
    }

    @Override // com.byazt.us.st
    public void setRootDir(String str) {
        this.eb = str;
    }

    private List<com.byazt.a.st> st() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.byazt.a.st(new File(getRewardFullCacheDir()).listFiles(), com.byazt.x.st.l()));
        arrayList.add(new com.byazt.a.st(new File(getSplashCacheDir()).listFiles(), com.byazt.x.st.ix()));
        arrayList.add(new com.byazt.a.st(new File(getBrandCacheDir()).listFiles(), com.byazt.x.st.k()));
        arrayList.add(new com.byazt.a.st(new File(getOtherCacheDir()).listFiles(), com.byazt.x.st.eb()));
        return arrayList;
    }
}
