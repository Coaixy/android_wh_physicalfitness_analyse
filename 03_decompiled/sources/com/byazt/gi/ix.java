package com.byazt.gi;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_PROCESSOR_ADDR, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class ix extends com.byazt.vv.st implements l {
    public final Context ix;
    public com.byazt.cu.st k;
    public com.byazt.ul.eb l;
    public final List<com.byazt.ul.ix> st = new ArrayList();
    public boolean eb = false;
    public final Runnable re = new Runnable() { // from class: com.byazt.gi.ix.1
        @Override // java.lang.Runnable
        public void run() {
            synchronized (ix.this) {
                try {
                    if (ix.this.st.isEmpty()) {
                        ix.this.eb = false;
                        return;
                    }
                    ArrayList arrayList = new ArrayList(ix.this.st);
                    ix.this.st.clear();
                    ix.this.eb = false;
                    ix.this.ix(arrayList);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    };

    public ix(Context context, com.byazt.ul.eb ebVar, com.byazt.cu.st stVar) {
        this.ix = context;
        this.l = ebVar;
        this.k = stVar;
    }

    private void ix() {
        if (this.eb) {
            return;
        }
        com.byazt.df.st.st(k()).st().postDelayed(this.re, r0.ix());
        this.eb = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
    
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0033, code lost:
    
        if (r0 != null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0027, code lost:
    
        if (r0 != null) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int eb() {
        /*
            r11 = this;
            r0 = 0
            r1 = 0
            android.content.Context r2 = r11.getContext()     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L33
            java.lang.String r3 = r11.st()     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L33
            java.lang.String r4 = "count(1)"
            java.lang.String[] r4 = new java.lang.String[]{r4}     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L33
            com.byazt.ul.eb r10 = r11.l     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L33
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            android.database.Cursor r0 = com.byazt.kk.ix.query(r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L33
            if (r0 == 0) goto L27
            r0.moveToFirst()     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L33
            int r1 = r0.getInt(r1)     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L33
            goto L27
        L25:
            r1 = move-exception
            goto L2d
        L27:
            if (r0 == 0) goto L36
        L29:
            r0.close()     // Catch: java.lang.Exception -> L36
            goto L36
        L2d:
            if (r0 == 0) goto L32
            r0.close()     // Catch: java.lang.Exception -> L32
        L32:
            throw r1
        L33:
            if (r0 == 0) goto L36
            goto L29
        L36:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.gi.ix.eb():int");
    }

    public Context getContext() {
        return this.ix;
    }

    public abstract com.byazt.ul.eb k();

    public abstract String st();

    public List<com.byazt.ul.ix> st(int i, int i2, com.byazt.ul.ix ixVar, boolean z) {
        int ix;
        if (this.k == null || ixVar == null || !com.byazt.bw.st.st(i) || !st(ixVar) || (ix = this.k.ix()) <= i2) {
            return null;
        }
        return st(ix - i2, "_id", i, z);
    }

    public synchronized void ix(com.byazt.ul.ix ixVar) {
        if (st(ixVar) && ixVar.mi() != null && !TextUtils.isEmpty(ixVar.l())) {
            this.st.add(ixVar);
            ix();
        }
    }

    public com.byazt.vv.ix st(int i, List<com.byazt.ul.ix> list) {
        com.byazt.vv.ix ixVar = new com.byazt.vv.ix();
        if (list != null && list.size() != 0 && list.get(0) != null && st(list.get(0))) {
            if (i != 200 && i != -1 && i != -3) {
                ixVar.st("code:".concat(String.valueOf(i)));
            } else {
                ixVar.st(delete(list));
            }
            ixVar.st(true);
            return ixVar;
        }
        ixVar.st(false);
        return ixVar;
    }

    public void ix(List<com.byazt.ul.ix> list) {
        com.byazt.kk.ix.insert(getContext(), st(), list, this.l);
        Iterator<com.byazt.ul.ix> it = list.iterator();
        while (it.hasNext()) {
            com.byazt.bw.st.st(it.next(), this.l, "_db");
        }
    }

    @Override // com.byazt.vv.st
    public List<com.byazt.ul.ix> ix(int i, com.byazt.ul.ix ixVar, boolean z, List<String> list, String str) {
        List<com.byazt.ul.ix> st = st("_id", i, z);
        if (!st(st, list)) {
            return null;
        }
        st();
        st.size();
        return st;
    }

    public void st(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            Iterator<com.byazt.ul.ix> it = this.st.iterator();
            while (it.hasNext()) {
                com.byazt.ul.ix next = it.next();
                if (next != null) {
                    String l = next.l();
                    if (!TextUtils.isEmpty(l) && list.contains(l)) {
                        it.remove();
                    }
                }
            }
        } catch (Throwable th) {
            com.byazt.bw.l.st("DBInsertMemRepo", st() + "deleteMemList: " + th.getMessage(), this.l.eb());
        }
    }

    @Override // com.byazt.vv.st
    public boolean ix(int i, String str, com.byazt.ul.ix ixVar) {
        if (this.k == null) {
            return false;
        }
        int eb = eb();
        int st = this.k.st();
        com.byazt.bw.l.st("check db " + st() + " count:" + eb + " MaxCacheCount:" + st + " message:" + com.byazt.bw.st.ix(i), this.l);
        return eb >= st;
    }

    @Override // com.byazt.vv.st
    public boolean st(String str) {
        if (this.k == null) {
            return false;
        }
        int eb = eb();
        com.byazt.bw.l.st("check flush db " + st() + " count:" + eb, this.l);
        return eb > 0;
    }

    private boolean st(List<com.byazt.ul.ix> list, List<String> list2) {
        if (list != null && !list.isEmpty() && list2 != null && !list2.isEmpty()) {
            try {
                Iterator<com.byazt.ul.ix> it = list.iterator();
                while (it.hasNext()) {
                    com.byazt.ul.ix next = it.next();
                    if (next != null) {
                        String l = next.l();
                        if (!TextUtils.isEmpty(l) && list2.contains(l)) {
                            it.remove();
                        }
                    }
                }
            } catch (Throwable th) {
                com.byazt.bw.l.st("DBInsertMemRepo", "deleteMemList: " + th.getMessage(), this.l);
            }
        }
        return (list == null || list.isEmpty()) ? false : true;
    }
}
