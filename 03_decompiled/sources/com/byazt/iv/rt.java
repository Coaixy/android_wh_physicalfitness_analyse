package com.byazt.iv;

import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import com.byazt.tmb.ab;
import com.igexin.push.g.s;
import com.obs.services.internal.utils.Mimetypes;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URL;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

@com.byazt.od.st(st = {0, 1, 111, 1389})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class rt {
    public static volatile rt st;
    public String ix;
    public final Set<String> l = Collections.synchronizedSet(new HashSet());

    @com.byazt.od.st(st = {0, 1, 111, 2085})
    public static class st {
        public final AtomicInteger ix = new AtomicInteger(0);
        public final AtomicInteger l = new AtomicInteger(0);
        public final String st;

        public st(String str) {
            this.st = str;
        }

        public int eb() {
            return this.l.get();
        }

        public void ix() {
            this.l.incrementAndGet();
        }

        public int k() {
            return this.ix.get();
        }

        public String l() {
            return this.st;
        }

        public void st() {
            this.ix.incrementAndGet();
        }
    }

    private void ix(File file) {
        try {
            if (file.exists()) {
                long currentTimeMillis = System.currentTimeMillis();
                if (file.setLastModified(currentTimeMillis)) {
                    return;
                }
                file.renameTo(file);
                if (file.lastModified() < currentTimeMillis) {
                    com.byazt.hd.ax.ix("WebCacheResourceManager", "Last modified date " + new Date(file.lastModified()) + " is not set for file " + file.getAbsolutePath());
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String l(String str) {
        File file = new File(ix(), str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    public static rt st() {
        if (st == null) {
            synchronized (rt.class) {
                try {
                    if (st == null) {
                        st = new rt();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    private String ix() {
        if (TextUtils.isEmpty(this.ix)) {
            try {
                File file = new File(com.byazt.nt.ix.ix(com.byazt.hv.jf.getContext()), "tt_web_resource");
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.ix = file.getAbsolutePath();
            } catch (Throwable th) {
                com.byazt.hd.ax.k("WebCacheResourceManager", "init root path error: ".concat(String.valueOf(th)));
            }
        }
        return this.ix;
    }

    public void st(Set<ab.l> set, ab.st stVar) {
        ix(set, stVar);
        Iterator<ab.l> it = set.iterator();
        while (it.hasNext()) {
            st(it.next(), stVar);
        }
    }

    private void st(final ab.l lVar, final ab.st stVar) {
        File[] listFiles;
        ab.l ix;
        ab.k l = lVar.l();
        if (l == null) {
            return;
        }
        final String st2 = l.st();
        if (this.l.contains(st2)) {
            return;
        }
        File file = new File(ix());
        if (file.exists() && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    String name = file2.getName();
                    String substring = name.substring(0, name.indexOf("$"));
                    String substring2 = name.substring(name.indexOf("$") + 1);
                    if (!substring.equals(lVar.st())) {
                        continue;
                    } else {
                        if (substring2.equals(com.byazt.hd.re.ix(l.ix()))) {
                            return;
                        }
                        com.byazt.hd.mi.l(file2);
                        if (stVar != null && (ix = ix(lVar.st())) != null) {
                            stVar.ix(ix);
                        }
                    }
                }
            }
        }
        this.l.add(st2);
        File file3 = new File(ix(), com.byazt.hd.re.ix(st2));
        com.byazt.rf.ix k = com.byazt.xn.eb.st().ix().k();
        k.st(st2);
        k.st(file3.getParent(), file3.getName());
        k.st(new com.byazt.ng.st() { // from class: com.byazt.iv.rt.1
            @Override // com.byazt.ng.st
            public void st(com.byazt.rf.k kVar, final com.byazt.kf.ix ixVar) {
                rt.this.l.remove(st2);
                if (ixVar.lg() && ixVar.dm() != null && ixVar.dm().exists()) {
                    com.byazt.id.mi.st(new com.byazt.id.lg("downloadZip") { // from class: com.byazt.iv.rt.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                String absolutePath = ixVar.dm().getAbsolutePath();
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                com.byazt.hd.mp.st(absolutePath, rt.this.l(lVar.k()));
                                AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                                ab.st stVar2 = stVar;
                                if (stVar2 != null) {
                                    stVar2.st(lVar);
                                }
                            } catch (Throwable th) {
                                StringBuilder sb = new StringBuilder("unzip web resources failed：");
                                AnonymousClass1 anonymousClass13 = AnonymousClass1.this;
                                sb.append(rt.this.l(lVar.k()));
                                com.byazt.hd.ax.l("WebCacheResourceManager", sb.toString(), th);
                            }
                            try {
                                ixVar.dm().delete();
                            } catch (Throwable unused) {
                            }
                        }
                    }, 5);
                    return;
                }
                com.byazt.hd.ax.k("WebCacheResourceManager", "download resources failed 1：" + st2);
            }

            @Override // com.byazt.ng.st
            public void st(com.byazt.rf.k kVar, IOException iOException) {
                rt.this.l.remove(st2);
                com.byazt.hd.ax.k("WebCacheResourceManager", "download resources failed 2：" + st2);
            }
        });
    }

    public void ix(Set<ab.l> set, ab.st stVar) {
        File[] listFiles;
        ab.l ix;
        File file = new File(ix());
        if (file.exists() && (listFiles = file.listFiles(new FileFilter() { // from class: com.byazt.iv.rt.2
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                return file2.isDirectory();
            }
        })) != null) {
            for (File file2 : listFiles) {
                String substring = file2.getName().substring(0, file2.getName().indexOf("$"));
                Iterator<ab.l> it = set.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (it.next().st().equals(substring)) {
                            break;
                        }
                    } else {
                        com.byazt.hd.mi.l(file2);
                        if (stVar != null && (ix = ix(substring)) != null) {
                            stVar.ix(ix);
                        }
                    }
                }
            }
        }
    }

    public static ab.l ix(String str) {
        if (com.byazt.tmb.ab.st().isEmpty()) {
            return null;
        }
        for (ab.l lVar : com.byazt.tmb.ab.st()) {
            if (lVar.st().equals(str)) {
                return lVar;
            }
        }
        return null;
    }

    private void st(File file) {
        ix(file);
        try {
            com.byazt.hv.dm.iy().yq().st(file);
        } catch (Throwable unused) {
        }
    }

    public Set<ab.l> st(String str) {
        if (!com.byazt.tmb.ab.st || com.byazt.tmb.ab.st().isEmpty()) {
            return null;
        }
        HashSet hashSet = new HashSet();
        try {
            String path = new URL(str).getPath();
            if (path != null && !path.isEmpty()) {
                for (ab.l lVar : com.byazt.tmb.ab.st()) {
                    if (path.contains(lVar.ix())) {
                        hashSet.add(lVar);
                    }
                }
                return hashSet;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public WebResourceResponse st(WebResourceResponse webResourceResponse, String str, Set<ab.l> set, Map<String, st> map) {
        st stVar;
        ab.k l;
        try {
            String path = new URL(str).getPath();
            if (map != null) {
                stVar = map.get(path);
                if (stVar == null) {
                    stVar = new st(path);
                    map.put(path, stVar);
                }
            } else {
                stVar = new st(path);
            }
            String str2 = Mimetypes.MIMETYPE_HTML;
            for (ab.l lVar : set) {
                File file = new File(l(lVar.k()), path.substring(path.indexOf(lVar.ix())).replace(lVar.ix(), ""));
                if (file.exists()) {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    if (webResourceResponse == null && (l = lVar.l()) != null) {
                        Iterator<ab.ix> it = l.l().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            ab.ix next = it.next();
                            if (TextUtils.equals(next.ix(), file.getName())) {
                                str2 = next.st();
                                break;
                            }
                        }
                        WebResourceResponse webResourceResponse2 = new WebResourceResponse(str2, s.b, fileInputStream);
                        try {
                            stVar.st();
                            webResourceResponse = webResourceResponse2;
                        } catch (Exception unused) {
                            return webResourceResponse2;
                        }
                    }
                    webResourceResponse.setData(fileInputStream);
                    st(new File(l(lVar.k())));
                    return webResourceResponse;
                }
            }
            stVar.ix();
            return webResourceResponse;
        } catch (Exception unused2) {
            return webResourceResponse;
        }
    }

    public void st(ab.st stVar) {
        try {
            for (File file : new File(ix()).listFiles()) {
                if (System.currentTimeMillis() - file.lastModified() >= 604800000) {
                    try {
                        com.byazt.hd.mi.l(file);
                        String name = file.getName();
                        String substring = name.substring(0, name.indexOf("$"));
                        if (stVar != null) {
                            stVar.ix(ix(substring));
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        } catch (Throwable unused2) {
        }
    }
}
