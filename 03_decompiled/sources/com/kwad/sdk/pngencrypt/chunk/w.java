package com.kwad.sdk.pngencrypt.chunk;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class w {
    private final e bls;
    private final boolean blt;

    public w(e eVar) {
        this.bls = eVar;
        if (eVar instanceof f) {
            this.blt = false;
        } else {
            this.blt = true;
        }
    }

    private List<? extends t> hr(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.bls.ao("tEXt", str));
        arrayList.addAll(this.bls.ao("zTXt", str));
        arrayList.addAll(this.bls.ao("iTXt", str));
        return arrayList;
    }

    public final String hs(String str) {
        List<? extends t> hr = hr(str);
        if (hr.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Iterator<? extends t> it = hr.iterator();
        while (it.hasNext()) {
            sb.append(it.next().Tr());
            sb.append("\n");
        }
        return sb.toString().trim();
    }
}
