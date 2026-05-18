package com.byazt.kb;

import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hv.dm;
import com.byazt.hv.jf;
import com.byazt.hv.z;
import java.io.File;
import java.io.FileFilter;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@com.byazt.od.st(st = {0, 1, 267, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static AtomicBoolean st;

    public static boolean eb() {
        return z.l;
    }

    public static boolean ix() {
        return eb() && !com.byazt.eb.l.st().dm() && st();
    }

    public static int k() {
        return z.l ? 1 : 0;
    }

    public static boolean l() {
        boolean z = z.l;
        return false;
    }

    public static boolean mi() {
        return com.byazt.eb.l.st().lg();
    }

    public static boolean re() {
        return eb() && dm.iy().wy();
    }

    public static boolean st() {
        boolean z;
        try {
            AtomicBoolean atomicBoolean = st;
            if (atomicBoolean != null) {
                return atomicBoolean.get();
            }
            File file = new File(com.byazt.nt.ix.st(jf.getContext()).getParent(), "/pangle_p/com.byted.pangle");
            file.getAbsolutePath();
            if (file.exists()) {
                final StringBuilder sb = new StringBuilder("^version-(\\d+)$");
                file.listFiles();
                File[] listFiles = file.listFiles(new FileFilter() { // from class: com.byazt.kb.st.1
                    @Override // java.io.FileFilter
                    public boolean accept(File file2) {
                        if (file2 == null) {
                            return false;
                        }
                        try {
                            int i = z.k;
                            Matcher matcher = Pattern.compile(sb.toString()).matcher(file2.getName());
                            String group = matcher.find() ? matcher.group() : "";
                            return (TextUtils.isEmpty(group) ? 0 : Integer.parseInt(group.substring(8))) > i;
                        } catch (Exception e) {
                            ax.st(e);
                            return file2.getName().matches(sb.toString());
                        }
                    }
                });
                if (listFiles != null && listFiles.length != 0) {
                    z = true;
                    st(z);
                    return z;
                }
            }
            z = false;
            st(z);
            return z;
        } catch (Throwable th) {
            ax.st(th);
            return false;
        }
    }

    public static void st(boolean z) {
        if (st == null) {
            st = new AtomicBoolean();
        }
        st.set(z);
        dm.iy().e();
    }
}
