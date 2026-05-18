package com.byazt.vv;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;

@com.byazt.od.st(st = {0, 1, 1274, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements eb {
    public com.byazt.hf.l eb;
    public final k ix;
    public com.byazt.ul.eb k;
    public final Queue<String> l;
    public final eb st;

    public l(com.byazt.ul.eb ebVar, com.byazt.hf.l lVar) {
        ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        this.l = concurrentLinkedQueue;
        this.k = ebVar;
        this.eb = lVar;
        this.st = new re(concurrentLinkedQueue, ebVar);
        this.ix = new k(this.k);
    }

    @Override // com.byazt.vv.eb
    public int ix() {
        return this.ix.ix();
    }

    @Override // com.byazt.vv.eb
    public List<com.byazt.ul.ix> st(int i, com.byazt.ul.ix ixVar, boolean z, List<String> list) {
        return null;
    }

    @Override // com.byazt.vv.eb
    public synchronized void st(com.byazt.ul.ix ixVar, int i, boolean z) {
        if (z) {
            try {
                if (com.byazt.bw.st.lg(ixVar, this.k)) {
                    if (!this.eb.k()) {
                    }
                }
                this.st.st(ixVar, i, z);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (ixVar != null) {
            this.ix.st(ixVar, i, z);
        }
    }

    @Override // com.byazt.vv.eb
    public synchronized ix st(int i, List<com.byazt.ul.ix> list, int i2) {
        ix ixVar;
        try {
            Iterator<com.byazt.ul.ix> it = list.iterator();
            while (it.hasNext()) {
                this.l.remove(it.next().l());
            }
        } catch (Throwable th) {
            ix ixVar2 = new ix();
            ixVar2.st(false);
            ixVar2.st("sending exception:" + th.getMessage());
            com.byazt.bw.l.l(th.getMessage(), this.k);
        }
        try {
            this.st.st(i, list, i2);
        } catch (Throwable th2) {
            ix ixVar3 = new ix();
            ixVar3.st(false);
            ixVar3.st("mem exception:" + th2.getMessage());
            com.byazt.bw.l.l(th2.getMessage(), this.k);
        }
        try {
            ixVar = this.ix.st(i, list, i2);
        } catch (Exception e) {
            ix ixVar4 = new ix();
            ixVar4.st(false);
            ixVar4.st("db exception:" + e.getMessage());
            com.byazt.bw.l.l(e.getMessage(), this.k);
            ixVar = ixVar4;
        }
        return ixVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.byazt.vv.eb
    public synchronized List<com.byazt.ul.ix> st(int i, com.byazt.ul.ix ixVar, boolean z, String str) {
        List<com.byazt.ul.ix> list;
        try {
            List<com.byazt.ul.ix> st = this.st.st(i, ixVar, z, (List<String>) null);
            if (st != 0 && st.size() != 0) {
                int size = st.size();
                list = st;
                if (com.byazt.bw.st.st(i)) {
                    List<com.byazt.ul.ix> st2 = this.ix.st((com.byazt.ul.ix) st.get(0), size, i, z);
                    list = st;
                    if (st2 != null) {
                        list = st;
                        if (st2.size() != 0) {
                            st2.size();
                            HashMap hashMap = new HashMap();
                            for (com.byazt.ul.ix ixVar2 : st2) {
                                hashMap.put(ixVar2.l(), ixVar2);
                            }
                            ArrayList arrayList = new ArrayList(this.l);
                            arrayList.size();
                            for (com.byazt.ul.ix ixVar3 : st2) {
                                Iterator it = arrayList.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (TextUtils.equals(ixVar3.l(), (String) it.next())) {
                                            hashMap.remove(ixVar3.l());
                                            break;
                                        }
                                    }
                                }
                            }
                            for (com.byazt.ul.ix ixVar4 : st) {
                                hashMap.put(ixVar4.l(), ixVar4);
                            }
                            st.clear();
                            Set keySet = hashMap.keySet();
                            hashMap.size();
                            Iterator it2 = keySet.iterator();
                            while (it2.hasNext()) {
                                st.add(hashMap.get((String) it2.next()));
                            }
                            st2.clear();
                            list = st;
                        }
                    }
                }
            } else {
                ArrayList<String> arrayList2 = new ArrayList(this.l);
                int size2 = arrayList2.size();
                List<com.byazt.ul.ix> st3 = this.ix.st(i, ixVar, z, arrayList2);
                if (st3 != 0 && st3.size() != 0) {
                    st3.size();
                    HashMap hashMap2 = new HashMap();
                    for (com.byazt.ul.ix ixVar5 : st3) {
                        hashMap2.put(ixVar5.l(), ixVar5);
                    }
                    if (size2 != 0) {
                        for (String str2 : arrayList2) {
                            if (hashMap2.get(str2) != null) {
                                hashMap2.remove(str2);
                            }
                        }
                    }
                    st3.clear();
                    Set keySet2 = hashMap2.keySet();
                    hashMap2.size();
                    Iterator it3 = keySet2.iterator();
                    while (it3.hasNext()) {
                        st3.add(hashMap2.get((String) it3.next()));
                    }
                }
                list = st3;
            }
            if (list != null && !list.isEmpty()) {
                list.size();
                Iterator<com.byazt.ul.ix> it4 = list.iterator();
                while (it4.hasNext()) {
                    this.l.offer(it4.next().l());
                }
                return list;
            }
            return new ArrayList();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.byazt.vv.eb
    public synchronized boolean st(int i, String str, com.byazt.ul.ix ixVar) {
        if (this.st.st(i, str, ixVar)) {
            com.byazt.bw.l.ix("_opt", "cacheManager check result : memory meet ".concat(String.valueOf(str)), this.k);
            return true;
        }
        if (!com.byazt.bw.st.st(i) || !this.ix.st(i, str, ixVar)) {
            return false;
        }
        com.byazt.bw.l.ix("_opt", "cacheManager check result : db meet ".concat(String.valueOf(str)), this.k);
        return true;
    }

    @Override // com.byazt.vv.eb
    public int st() {
        return this.st.st();
    }
}
