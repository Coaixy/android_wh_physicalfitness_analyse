package com.byazt.stf;

import java.io.IOException;
import java.util.List;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

@com.byazt.od.st(st = {0, 1, 314, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re implements com.byazt.bk.dm {
    @Override // com.byazt.bk.dm
    public com.byazt.bk.mi st(String str, List<com.byazt.yon.l> list) throws IOException {
        OkHttpClient q = com.byazt.juy.l.q();
        if (q == null) {
            throw new IOException("can't get httpClient");
        }
        Request.Builder head = new Request.Builder().url(str).head();
        if (list != null && list.size() > 0) {
            for (com.byazt.yon.l lVar : list) {
                head.addHeader(lVar.st(), com.byazt.eox.re.mi(lVar.ix()));
            }
        }
        final Call newCall = q.newCall(head.build());
        final Response execute = newCall.execute();
        if (execute == null) {
            throw new IOException("can't get response");
        }
        if (com.byazt.eox.st.st(2097152)) {
            execute.close();
        }
        return new com.byazt.bk.mi() { // from class: com.byazt.stf.re.1
            @Override // com.byazt.bk.mi
            public int ix() throws IOException {
                return execute.code();
            }

            @Override // com.byazt.bk.mi
            public void l() {
                Call call = newCall;
                if (call == null || call.getCanceled()) {
                    return;
                }
                newCall.cancel();
            }

            @Override // com.byazt.bk.mi
            public String st(String str2) {
                return execute.header(str2);
            }
        };
    }
}
