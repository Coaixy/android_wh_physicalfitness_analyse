package com.getui.gs.e;

import com.getui.gtc.base.http.MediaType;
import com.getui.gtc.base.http.Request;
import com.getui.gtc.base.http.RequestBody;
import com.getui.gtc.base.http.Response;
import com.getui.gtc.server.ServerManager;
import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class b {
    public static void a(String str) throws Throwable {
        String server;
        do {
            server = ServerManager.getServer("ido.as");
            try {
                Response execute = d.f4583a.newCall(new Request.Builder().cryptInterceptor(d.a(com.getui.gs.c.a.a("sdk.ido.bind.encrypt.enable", true))).url(String.format("%s/sdk/v2/bd", server)).method("POST").body(RequestBody.create(MediaType.parse("application/json; charset=utf-8"), str)).tag("bind action").build()).execute();
                int code = execute.code();
                String message = execute.message();
                if (code == 200) {
                    String string = execute.body().string();
                    if (!d.a(string).a()) {
                        throw new RuntimeException("response body: ".concat(String.valueOf(string)));
                    }
                    com.getui.gs.g.c.a(true);
                    return;
                }
                throw new IOException("response code: " + code + ", message: " + message);
            } catch (Throwable th) {
                com.getui.gs.g.c.a(false);
                if (!(th instanceof IOException)) {
                    break;
                }
                throw th;
            }
        } while (ServerManager.switchServer("ido.as", server));
        throw th;
    }
}
