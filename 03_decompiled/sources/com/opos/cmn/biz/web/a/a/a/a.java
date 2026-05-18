package com.opos.cmn.biz.web.a.a.a;

import android.content.Context;
import android.text.TextUtils;
import com.opos.cmn.an.b.c;
import com.opos.cmn.func.dl.base.DownloadConfig;
import com.opos.cmn.func.dl.base.DownloadRequest;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static volatile a f7361a = null;
    private static String b = "";
    private volatile com.opos.cmn.func.dl.a c;
    private long d;
    private Context e;
    private volatile long f;

    /* renamed from: com.opos.cmn.biz.web.a.a.a.a$a, reason: collision with other inner class name */
    public class RunnableC0855a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f7362a;

        public RunnableC0855a(List list) {
            this.f7362a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                a.this.c();
                int i = 0;
                for (com.opos.cmn.biz.web.a.b.a aVar : this.f7362a) {
                    if (aVar != null && !TextUtils.isEmpty(aVar.f7366a)) {
                        a aVar2 = a.this;
                        if (!aVar2.a(aVar2.e, aVar)) {
                            a.this.c.a(new DownloadRequest.a(aVar.f7366a).a(true).b(a.a(a.this.e)).c(a.b(aVar.f7366a)).b(false).c(false).a(aVar.b).a(a.this.e));
                            i++;
                        }
                    }
                    if (i >= 30) {
                        break;
                    }
                }
                a.this.b();
            } catch (Throwable th) {
                com.opos.cmn.an.f.a.c("MatMgr", "downloadResource", th);
            }
        }
    }

    public class b implements Comparator<File> {
        public b(a aVar) {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(File file, File file2) {
            return file.lastModified() - file2.lastModified() > 0 ? 1 : -1;
        }
    }

    private a() {
    }

    public static a a() {
        if (f7361a == null) {
            synchronized (a.class) {
                try {
                    if (f7361a == null) {
                        f7361a = new a();
                    }
                } finally {
                }
            }
        }
        return f7361a;
    }

    public static String a(Context context) {
        if (TextUtils.isEmpty(b)) {
            try {
                b = context.getExternalFilesDir("") + File.separator + ".opos_ad_webview_cache";
            } catch (Exception e) {
                com.opos.cmn.an.f.a.c("MatMgr", "getMatSaveFolder fail", e);
            }
        }
        return b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return c.a(str) + ".adweb";
            }
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("MatMgr", "getMatName fail", e);
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void c() {
        if (this.c == null) {
            this.c = new com.opos.cmn.func.dl.a(this.e);
            DownloadConfig downloadConfig = new DownloadConfig();
            downloadConfig.b(1);
            downloadConfig.a(1);
            downloadConfig.a(false);
            this.c.a(downloadConfig);
        }
    }

    public static String a(Context context, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return a(context) + File.separator + b(str);
            }
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("MatMgr", "getMatSavePath fail", e);
        }
        return "";
    }

    private static List<File> b(Context context) {
        File[] listFiles;
        ArrayList arrayList = new ArrayList();
        try {
            String a2 = a(context);
            if (com.opos.cmn.an.e.b.a.b(a2) && (listFiles = new File(a2).listFiles()) != null && listFiles.length > 0) {
                for (File file : listFiles) {
                    if (file != null && !TextUtils.isEmpty(file.getName())) {
                        arrayList.add(file);
                    }
                }
            }
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("MatMgr", "", e);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void b() {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.f > 600000) {
                com.opos.cmn.an.f.a.b("MatMgr", "tryRecycleCache");
                this.f = currentTimeMillis;
                List<File> b2 = b(this.e);
                if (b2 != null && b2.size() > 0) {
                    ArrayList<File> arrayList = new ArrayList();
                    long j = 0;
                    for (File file : b2) {
                        if (file.lastModified() <= System.currentTimeMillis() - 604800000) {
                            String name = file.getName();
                            if (com.opos.cmn.an.e.b.a.e(file)) {
                                com.opos.cmn.an.f.a.b("MatMgr", "delete mat file success.file path=" + name);
                            } else {
                                com.opos.cmn.an.f.a.c("MatMgr", "delete mat file  fail.file path=" + name);
                            }
                        } else {
                            arrayList.add(file);
                            j += file.length();
                        }
                    }
                    if (j > this.d) {
                        Collections.sort(arrayList, new b(this));
                        for (File file2 : arrayList) {
                            String name2 = file2.getName();
                            long length = file2.length();
                            if (com.opos.cmn.an.e.b.a.e(file2)) {
                                j -= length;
                                com.opos.cmn.an.f.a.b("MatMgr", "delete mat file success.file path=" + name2);
                            } else {
                                com.opos.cmn.an.f.a.c("MatMgr", "delete mat file  fail.file path=" + name2);
                            }
                            if (j <= this.d * 0.8d) {
                                break;
                            }
                        }
                    }
                    com.opos.cmn.an.f.a.b("MatMgr", "tryRecycleCache nowCachedSize:" + (j / 1048576.0f) + "M maxCacheSize:" + (this.d / 1048576.0f) + "M");
                }
            }
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("MatMgr", "tryRecycleCache", e);
        }
    }

    public void a(Context context, long j) {
        this.e = context;
        this.d = j;
        this.f = 0L;
    }

    public void a(List<com.opos.cmn.biz.web.a.b.a> list) {
        try {
            com.opos.cmn.an.j.b.d(new RunnableC0855a(list));
        } catch (Throwable th) {
            com.opos.cmn.an.f.a.c("MatMgr", "downloadResource", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(Context context, com.opos.cmn.biz.web.a.b.a aVar) {
        File file = new File(a(context, aVar.f7366a));
        boolean z = file.exists() && (TextUtils.isEmpty(aVar.b) || aVar.b.contentEquals(c.a(file)));
        if (z) {
            file.setLastModified(System.currentTimeMillis());
        }
        com.opos.cmn.an.f.a.b("MatMgr", "checkMatExitAndValid url:" + aVar.f7366a + " result:" + z);
        return z;
    }
}
