package com.byazt.se;

import android.net.Uri;
import com.alibaba.idst.nui.FileUtil;
import com.byazt.se.i;
import com.byazt.se.jf;
import com.byazt.se.v;
import java.util.LinkedHashSet;
import java.util.Set;

@com.byazt.od.st(st = {0, 1, 512, 173})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class g {
    public v.ix eb;
    public final Set<String> ix;
    public final jf k;
    public final i l = iy.st;
    public final Set<String> st;

    public g(jf jfVar, Set<String> set, Set<String> set2) {
        this.k = jfVar;
        if (set == null || set.isEmpty()) {
            this.st = new LinkedHashSet();
        } else {
            this.st = new LinkedHashSet(set);
        }
        if (set2 == null || set2.isEmpty()) {
            this.ix = new LinkedHashSet();
        } else {
            this.ix = new LinkedHashSet(set2);
        }
    }

    public final synchronized p ix(String str, ix ixVar) {
        return st(str, ixVar, false);
    }

    public final synchronized p st(boolean z, String str, ix ixVar) throws jf.st {
        v.ix ixVar2;
        try {
            Uri parse = Uri.parse(str);
            String host = parse.getHost();
            if (host == null) {
                return null;
            }
            p pVar = this.ix.contains(ixVar.st()) ? p.PUBLIC : null;
            for (String str2 : this.st) {
                if (parse.getHost().equals(str2) || host.endsWith(FileUtil.FILE_EXTENSION_SEPARATOR.concat(String.valueOf(str2)))) {
                    pVar = p.PRIVATE;
                    break;
                }
            }
            if (pVar == null && (ixVar2 = this.eb) != null && ixVar2.st(str)) {
                if (this.eb.st(str, ixVar.st())) {
                    return null;
                }
                pVar = p.PRIVATE;
            }
            p st = z ? st(str, ixVar) : ix(str, ixVar);
            return st != null ? st : pVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    public void ix(i.st stVar) {
        i iVar = this.l;
        if (iVar != null) {
            iVar.ix(stVar);
        }
    }

    public final synchronized p st(String str, ix ixVar) throws jf.st {
        return st(str, ixVar, true);
    }

    public void st(v.ix ixVar) {
        this.eb = ixVar;
    }

    public void st(i.st stVar) {
        i iVar = this.l;
        if (iVar != null) {
            iVar.st(stVar);
        }
    }

    private p st(String str, ix ixVar, boolean z) {
        jf jfVar;
        if (!z || (jfVar = this.k) == null) {
            return null;
        }
        jf.l st = jfVar.st(str, this.st);
        if (st.l.contains(ixVar.st())) {
            return null;
        }
        if (st.ix.contains(ixVar.st())) {
            return p.PRIVATE;
        }
        if (st.st.compareTo(ixVar.ix()) < 0) {
            return null;
        }
        return st.st;
    }
}
