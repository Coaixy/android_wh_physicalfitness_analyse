package ms.bz.bd.c.Pgl;

import android.content.Context;
import android.util.Log;
import com.alibaba.idst.nui.FileUtil;
import com.byazt.nf.re;
import com.byazt.nt.ix;
import java.io.File;
import java.util.HashSet;
import java.util.Locale;
import ms.bz.bd.c.Pgl.h1;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public final class j1 {
    protected final h1.pblb ix;
    protected final h1.pgla l;
    protected final HashSet st = new HashSet();

    public j1(h1.pblb pblbVar, pbld pbldVar) {
        this.ix = pblbVar;
        this.l = pbldVar;
    }

    public final void st(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("Given context is null");
        }
        String.format(Locale.US, "Beginning load of %s...", "Pglbizssdk_ml");
        st(context, "Pglbizssdk_ml", null);
    }

    private void st(Context context, String str, String str2) {
        File file;
        File file2;
        if (this.st.contains(str)) {
            String.format(Locale.US, "%s already loaded previously!", str);
            return;
        }
        try {
            ((x1) this.ix).getClass();
            re.st(str);
            this.st.add(str);
            String.format(Locale.US, "%s (%s) was loaded normally!", str, str2);
        } catch (UnsatisfiedLinkError e) {
            Object[] objArr = {Log.getStackTraceString(e)};
            Locale locale = Locale.US;
            String.format(locale, "Loading the library normally failed: %s", objArr);
            String.format(locale, "%s (%s) was not loaded normally, re-linking...", str, str2);
            ((x1) this.ix).getClass();
            String mapLibraryName = (str.startsWith("lib") && str.endsWith(".so")) ? str : System.mapLibraryName(str);
            if (str2 != null && str2.length() != 0) {
                file = new File(ix.st(context, "lib", 0), mapLibraryName + FileUtil.FILE_EXTENSION_SEPARATOR + str2);
            } else {
                file = new File(ix.st(context, "lib", 0), mapLibraryName);
            }
            File file3 = file;
            if (!file3.exists()) {
                File st = ix.st(context, "lib", 0);
                ((x1) this.ix).getClass();
                String mapLibraryName2 = (str.startsWith("lib") && str.endsWith(".so")) ? str : System.mapLibraryName(str);
                if (str2 != null && str2.length() != 0) {
                    file2 = new File(ix.st(context, "lib", 0), mapLibraryName2 + FileUtil.FILE_EXTENSION_SEPARATOR + str2);
                } else {
                    file2 = new File(ix.st(context, "lib", 0), mapLibraryName2);
                }
                ((x1) this.ix).getClass();
                File[] listFiles = st.listFiles(new i1((str.startsWith("lib") && str.endsWith(".so")) ? str : System.mapLibraryName(str)));
                if (listFiles != null) {
                    for (File file4 : listFiles) {
                        if (!file4.getAbsolutePath().equals(file2.getAbsolutePath())) {
                            file4.delete();
                        }
                    }
                }
                h1.pgla pglaVar = this.l;
                String[] st2 = ((x1) this.ix).st();
                ((x1) this.ix).getClass();
                ((pbld) pglaVar).st(context, st2, (str.startsWith("lib") && str.endsWith(".so")) ? str : System.mapLibraryName(str), file3, this);
            }
            h1.pblb pblbVar = this.ix;
            String absolutePath = file3.getAbsolutePath();
            ((x1) pblbVar).getClass();
            System.load(absolutePath);
            this.st.add(str);
            String.format(Locale.US, "%s (%s) was re-linked!", str, str2);
        }
    }
}
