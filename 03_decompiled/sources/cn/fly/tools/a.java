package cn.fly.tools;

import android.text.TextUtils;
import android.util.Base64;
import cn.fly.FlySDK;
import cn.fly.commons.C1257r;
import cn.fly.commons.m;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.ResHelper;
import com.huawei.hms.framework.common.BundleUtil;
import com.igexin.push.g.s;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.FilenameFilter;
import java.util.HashSet;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static final Object f1354a = new Object();
    private static final Object b = new Object();
    private volatile HashSet<String> c = new HashSet<>();
    private File d;
    private int e;
    private String f;

    /* renamed from: cn.fly.tools.a$a, reason: collision with other inner class name */
    public interface InterfaceC0028a {
        void a(String str);

        boolean a(DH.DHResponse dHResponse);
    }

    public a(String str, String str2, int i) {
        this.e = i;
        if (str2 == null) {
            str2 = com.igexin.push.core.b.m;
        } else if (TextUtils.isDigitsOnly(str2)) {
            str2 = str + str2;
        }
        this.f = str2;
        File dataCacheFile = ResHelper.getDataCacheFile(FlySDK.getContextSafely(), str);
        this.d = dataCacheFile;
        if (dataCacheFile.isDirectory()) {
            return;
        }
        this.d.mkdirs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        synchronized (this.c) {
            this.c.remove(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(String str) {
        synchronized (this.c) {
            try {
                if (this.c.contains(str)) {
                    return true;
                }
                this.c.add(str);
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(String str) throws Throwable {
        a(str, false);
    }

    public void a(String str, boolean z) throws Throwable {
        FileWriter fileWriter;
        String name;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String encodeToString = Base64.encodeToString(str.getBytes(s.b), 2);
        if (TextUtils.isEmpty(encodeToString)) {
            return;
        }
        synchronized (f1354a) {
            File a2 = a(z);
            BufferedWriter bufferedWriter = null;
            try {
                fileWriter = new FileWriter(a2, true);
                try {
                    BufferedWriter bufferedWriter2 = new BufferedWriter(fileWriter);
                    try {
                        bufferedWriter2.newLine();
                        bufferedWriter2.write(encodeToString);
                        C1257r.a(bufferedWriter2, fileWriter);
                        name = a2.getName();
                    } catch (Throwable th) {
                        th = th;
                        bufferedWriter = bufferedWriter2;
                        try {
                            FlyLog.getInstance().d(th);
                            C1257r.a(bufferedWriter, fileWriter);
                            name = a2.getName();
                            c(name);
                        } catch (Throwable th2) {
                            C1257r.a(bufferedWriter, fileWriter);
                            c(a2.getName());
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                fileWriter = null;
            }
            c(name);
        }
    }

    private File a(boolean z) {
        File file;
        File[] listFiles = this.d.listFiles();
        if (listFiles != null && listFiles.length > 0) {
            int i = 1;
            for (File file2 : listFiles) {
                String name = file2.getName();
                if (name.startsWith(this.f)) {
                    String[] split = name.split(BundleUtil.UNDERLINE_TAG);
                    if (!z && split.length == 3) {
                        try {
                            int parseInt = Integer.parseInt(split[2]);
                            if (parseInt < this.e && !b(name)) {
                                File file3 = new File(this.d, a(this.f, BundleUtil.UNDERLINE_TAG, Integer.valueOf(i), BundleUtil.UNDERLINE_TAG, Integer.valueOf(parseInt + 1)));
                                return file2.renameTo(file3) ? file3 : file2;
                            }
                        } catch (Throwable th) {
                            FlyLog.getInstance().d(th);
                        }
                    }
                    if (split.length > 1) {
                        try {
                            if (Integer.parseInt(split[1]) == i) {
                                i++;
                            }
                        } catch (Throwable th2) {
                            FlyLog.getInstance().d(th2);
                        }
                    }
                }
            }
            file = new File(this.d, a(this.f, BundleUtil.UNDERLINE_TAG, Integer.valueOf(i), BundleUtil.UNDERLINE_TAG, 0));
        } else {
            file = new File(this.d, a(this.f, BundleUtil.UNDERLINE_TAG, 1, BundleUtil.UNDERLINE_TAG, 0));
        }
        try {
            file.createNewFile();
        } catch (Throwable unused) {
        }
        return file;
    }

    public void a(final InterfaceC0028a interfaceC0028a) {
        if (interfaceC0028a == null) {
            return;
        }
        synchronized (b) {
            try {
                final File[] listFiles = this.d.listFiles(new FilenameFilter() { // from class: cn.fly.tools.a.1
                    @Override // java.io.FilenameFilter
                    public boolean accept(File file, String str) {
                        return !TextUtils.isEmpty(str) && str.startsWith(a.this.f);
                    }
                });
                if (listFiles != null && listFiles.length > 0) {
                    DH.requester(FlySDK.getContext()).getDetailNetworkTypeForStatic().getAppName().getDeviceKey().getODH().request(new DH.DHResponder() { // from class: cn.fly.tools.a.2
                        @Override // cn.fly.tools.utils.DH.DHResponder
                        public void onResponse(DH.DHResponse dHResponse) {
                            BufferedReader bufferedReader;
                            if (m.a("004gNfm7gh").equals(dHResponse.getDetailNetworkTypeForStatic())) {
                                return;
                            }
                            for (File file : listFiles) {
                                String name = file.getName();
                                if (!a.this.b(name)) {
                                    FileReader fileReader = null;
                                    try {
                                        FileReader fileReader2 = new FileReader(file);
                                        try {
                                            bufferedReader = new BufferedReader(fileReader2);
                                            while (true) {
                                                try {
                                                    String readLine = bufferedReader.readLine();
                                                    if (readLine == null) {
                                                        break;
                                                    }
                                                    String str = new String(Base64.decode(readLine, 2), s.b);
                                                    if (!TextUtils.isEmpty(str)) {
                                                        interfaceC0028a.a(str);
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    fileReader = fileReader2;
                                                    try {
                                                        FlyLog.getInstance().d(th);
                                                        C1257r.a(bufferedReader, fileReader);
                                                        a.this.c(name);
                                                    } catch (Throwable th2) {
                                                        C1257r.a(bufferedReader, fileReader);
                                                        a.this.c(name);
                                                        throw th2;
                                                    }
                                                }
                                            }
                                            if (interfaceC0028a.a(dHResponse)) {
                                                FlyLog.getInstance().d("[LGSM] D l", new Object[0]);
                                                file.delete();
                                            }
                                            C1257r.a(bufferedReader, fileReader2);
                                        } catch (Throwable th3) {
                                            th = th3;
                                            bufferedReader = null;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        bufferedReader = null;
                                    }
                                    a.this.c(name);
                                }
                            }
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static String a(Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (Object obj : objArr) {
            sb.append(obj);
        }
        return sb.toString();
    }
}
