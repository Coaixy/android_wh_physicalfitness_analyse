package com.byazt.to;

import android.text.TextUtils;
import android.util.Pair;
import com.byazt.hd.ax;
import com.byazt.hd.mp;
import com.byazt.oq.st;
import com.igexin.push.g.s;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 669, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class l {
    public List<st.C0243st> ix(com.byazt.oq.st stVar, com.byazt.oq.st stVar2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (stVar2 == null || stVar2.getResources().isEmpty()) {
            arrayList2.addAll(stVar.getResources());
        } else if (stVar.getResources().isEmpty()) {
            arrayList.addAll(stVar2.getResources());
        } else {
            for (st.C0243st c0243st : stVar.getResources()) {
                if (!stVar2.getResources().contains(c0243st) && c0243st != null && c0243st.st() != null && c0243st.ix() != null) {
                    arrayList2.add(c0243st);
                }
            }
            for (st.C0243st c0243st2 : stVar2.getResources()) {
                if (!stVar.getResources().contains(c0243st2)) {
                    arrayList.add(c0243st2);
                }
            }
        }
        if (st(arrayList2, arrayList3)) {
            return arrayList;
        }
        return null;
    }

    public void l(List<st.C0243st> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<st.C0243st> it = list.iterator();
        while (it.hasNext()) {
            File file = new File(st(), com.byazt.hd.re.ix(it.next().st()));
            File file2 = new File(file + ".tmp");
            if (file.exists()) {
                try {
                    file.delete();
                } catch (Throwable unused) {
                }
            }
            if (file2.exists()) {
                try {
                    file2.delete();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public abstract File st();

    public boolean st(Map<String, com.byazt.oq.st> map) {
        if (map == null || map.size() == 0) {
            return false;
        }
        Iterator<String> it = map.keySet().iterator();
        while (it.hasNext()) {
            com.byazt.oq.st stVar = map.get(it.next());
            if (stVar != null && !st(stVar.getResources())) {
                return false;
            }
        }
        return true;
    }

    public boolean st(List<st.C0243st> list) {
        if (list == null || list.size() <= 0 || st() == null) {
            return false;
        }
        for (st.C0243st c0243st : list) {
            String ix = com.byazt.hd.re.ix(c0243st.st());
            if (TextUtils.isEmpty(ix)) {
                return false;
            }
            File file = new File(st(), ix);
            String st = com.byazt.hd.re.st(file);
            if (!file.exists() || !file.isFile() || c0243st.ix() == null || !c0243st.ix().equals(st)) {
                return false;
            }
        }
        return true;
    }

    public static boolean l(com.byazt.oq.st stVar, com.byazt.oq.st stVar2) {
        if (stVar != null) {
            try {
                if (!TextUtils.isEmpty(stVar.l())) {
                    if (stVar2 == null) {
                        return false;
                    }
                    if (st(stVar.l(), stVar2.l())) {
                        return true;
                    }
                    Map<String, com.byazt.oq.st> st = stVar.st();
                    Map<String, com.byazt.oq.st> st2 = stVar2.st();
                    if (st.isEmpty()) {
                        return !st2.isEmpty();
                    }
                    if (st2.isEmpty()) {
                        return false;
                    }
                    return st(st, st2);
                }
            } catch (Throwable th) {
                th.getMessage();
                return false;
            }
        }
        return true;
    }

    public boolean st(st.ix ixVar) {
        if (ixVar == null || st() == null) {
            return false;
        }
        List<Pair<String, String>> ix = ixVar.ix();
        if (ix == null || ix.size() <= 0) {
            return true;
        }
        Iterator<Pair<String, String>> it = ix.iterator();
        while (it.hasNext()) {
            File file = new File(st(), (String) it.next().first);
            if (!file.exists() || !file.isFile()) {
                return false;
            }
        }
        return true;
    }

    public void ix(List<st.C0243st> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<st.C0243st> it = list.iterator();
        while (it.hasNext()) {
            File file = new File(st(), com.byazt.hd.re.ix(it.next().st()));
            File file2 = new File(file + ".tmp");
            if (file.exists()) {
                try {
                    file.delete();
                } catch (Throwable unused) {
                }
            }
            if (file2.exists()) {
                try {
                    file2.delete();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public List<st.C0243st> st(com.byazt.oq.st stVar, com.byazt.oq.st stVar2) {
        Map<String, com.byazt.oq.st> st = stVar.st();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (st.size() == 0) {
            if (stVar2 != null && stVar2.st().size() != 0) {
                Map<String, com.byazt.oq.st> st2 = stVar2.st();
                Iterator<String> it = st2.keySet().iterator();
                while (it.hasNext()) {
                    com.byazt.oq.st stVar3 = st2.get(it.next());
                    if (stVar3 != null) {
                        arrayList.addAll(stVar3.getResources());
                    }
                }
            }
        } else if (stVar2 != null && stVar2.st().size() != 0) {
            Map<String, com.byazt.oq.st> st3 = stVar2.st();
            for (String str : st.keySet()) {
                com.byazt.oq.st stVar4 = st.get(str);
                com.byazt.oq.st stVar5 = st3.get(str);
                if (stVar5 == null && stVar4 != null) {
                    arrayList2.addAll(stVar4.getResources());
                } else if (stVar4 == null && stVar5 != null) {
                    arrayList.addAll(stVar5.getResources());
                } else if (stVar4 != null) {
                    for (st.C0243st c0243st : stVar4.getResources()) {
                        if (c0243st != null && !stVar5.getResources().contains(c0243st) && c0243st.ix() != null && c0243st.st() != null) {
                            arrayList2.add(c0243st);
                        }
                    }
                    for (st.C0243st c0243st2 : stVar5.getResources()) {
                        if (c0243st2 != null && !stVar4.getResources().contains(c0243st2)) {
                            arrayList.add(c0243st2);
                        }
                    }
                }
            }
        } else if (st.size() != 0) {
            Iterator<String> it2 = st.keySet().iterator();
            while (it2.hasNext()) {
                com.byazt.oq.st stVar6 = st.get(it2.next());
                if (stVar6 != null) {
                    arrayList2.addAll(stVar6.getResources());
                }
            }
        }
        if (st(arrayList2, arrayList3)) {
            return arrayList;
        }
        return null;
    }

    public static void ix(File file, com.byazt.oq.st stVar, String str) {
        if (stVar == null || file == null) {
            return;
        }
        try {
            new File(file, str).delete();
        } catch (Throwable unused) {
        }
        if (stVar.getResources() != null) {
            Iterator<st.C0243st> it = stVar.getResources().iterator();
            while (it.hasNext()) {
                try {
                    new File(file, com.byazt.hd.re.ix(it.next().st())).delete();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    private boolean st(List<st.C0243st> list, List<st.C0243st> list2) {
        for (st.C0243st c0243st : list) {
            String st = c0243st.st();
            String ix = com.byazt.hd.re.ix(st);
            File file = new File(st(), ix);
            File file2 = new File(file + ".tmp");
            if (file.exists()) {
                try {
                    file.delete();
                } catch (Throwable unused) {
                }
            }
            if (file2.exists()) {
                try {
                    file2.delete();
                } catch (Throwable unused2) {
                }
            }
            com.byazt.rf.ix k = com.byazt.cb.st.st().l().k();
            k.st(st);
            k.st(st().getAbsolutePath(), ix);
            com.byazt.kf.ix st2 = k.st();
            list2.add(c0243st);
            if (st2 == null || !st2.lg() || st2.dm() == null || !st2.dm().exists()) {
                l(list2);
                return false;
            }
        }
        return true;
    }

    public boolean st(String str) {
        String ix = com.byazt.hd.re.ix(str);
        File file = new File(st().getAbsoluteFile(), ix + ".zip");
        com.byazt.rf.ix k = com.byazt.cb.st.st().l().k();
        k.st(str);
        k.st(file.getParent(), file.getName());
        com.byazt.kf.ix st = k.st();
        if (st.lg() && st.dm() != null && st.dm().exists()) {
            File dm = st.dm();
            try {
                mp.st(dm.getAbsolutePath(), file.getParent());
                if (!dm.exists()) {
                    return true;
                }
                dm.delete();
                return true;
            } catch (Exception e) {
                ax.st(e);
            }
        }
        return false;
    }

    public void st(int i) {
        if (com.byazt.cb.st.st().k() != null) {
            com.byazt.cb.st.st().k().st(i);
        }
    }

    public static void st(File file, com.byazt.oq.st stVar, String str) {
        FileOutputStream fileOutputStream;
        if (stVar == null) {
            return;
        }
        String dm = stVar.dm();
        if (TextUtils.isEmpty(dm)) {
            return;
        }
        File file2 = new File(file, str);
        File file3 = new File(file2 + ".tmp");
        if (file3.exists()) {
            file3.delete();
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            fileOutputStream = new FileOutputStream(file3);
        } catch (Throwable th) {
            th = th;
        }
        try {
            fileOutputStream.write(dm.getBytes(s.b));
            if (file2.exists()) {
                file2.delete();
            }
            file3.renameTo(file2);
            try {
                fileOutputStream.close();
            } catch (IOException unused) {
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            try {
                ax.l("PlayComponentEngineCacheManager", "version save error3", th);
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException unused2) {
                    }
                }
            } catch (Throwable th3) {
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th3;
            }
        }
    }

    private static boolean st(Map<String, com.byazt.oq.st> map, Map<String, com.byazt.oq.st> map2) {
        if (map.size() != map2.size()) {
            return true;
        }
        for (String str : map2.keySet()) {
            com.byazt.oq.st stVar = map.get(str);
            if (stVar == null) {
                return true;
            }
            com.byazt.oq.st stVar2 = map2.get(str);
            if (stVar2 == null) {
                return false;
            }
            if (st(stVar.l(), stVar2.l())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0042, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean st(java.lang.String r6, java.lang.String r7) {
        /*
            java.lang.String r0 = "\\."
            java.lang.String[] r7 = r7.split(r0)
            java.lang.String[] r6 = r6.split(r0)
            int r0 = r7.length
            int r1 = r6.length
            int r0 = java.lang.Math.min(r0, r1)
            r1 = 0
            r2 = r1
        L12:
            if (r2 >= r0) goto L42
            r3 = r7[r2]
            int r3 = r3.length()
            r4 = r6[r2]
            int r4 = r4.length()
            int r3 = r3 - r4
            r4 = 1
            if (r3 != 0) goto L3f
            r3 = r7[r2]
            r5 = r6[r2]
            int r3 = r3.compareTo(r5)
            if (r3 <= 0) goto L2f
            return r4
        L2f:
            if (r3 >= 0) goto L32
            return r1
        L32:
            int r3 = r0 + (-1)
            if (r2 != r3) goto L3c
            int r7 = r7.length
            int r6 = r6.length
            if (r7 <= r6) goto L3b
            return r4
        L3b:
            return r1
        L3c:
            int r2 = r2 + 1
            goto L12
        L3f:
            if (r3 <= 0) goto L42
            return r4
        L42:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.to.l.st(java.lang.String, java.lang.String):boolean");
    }

    @Deprecated
    public static boolean st(com.byazt.oq.st stVar, String str) {
        if (stVar == null) {
            return true;
        }
        try {
            if (TextUtils.isEmpty(stVar.l())) {
                return true;
            }
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return st(stVar.l(), str);
        } catch (Throwable unused) {
            return false;
        }
    }
}
