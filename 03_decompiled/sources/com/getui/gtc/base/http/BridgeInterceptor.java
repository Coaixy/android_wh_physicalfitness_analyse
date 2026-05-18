package com.getui.gtc.base.http;

import android.net.Network;
import com.efs.sdk.base.Constants;
import com.getui.gtc.base.http.Interceptor;
import com.getui.gtc.base.http.Request;
import com.getui.gtc.base.http.Response;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.zip.GZIPInputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class BridgeInterceptor implements Interceptor {
    @Override // com.getui.gtc.base.http.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        boolean z;
        Request request = chain.request();
        Request.Builder builder = new Request.Builder(request);
        Network network = request.network();
        HttpURLConnection httpURLConnection = (HttpURLConnection) (network != null ? network.openConnection(request.url()) : request.url().openConnection());
        RequestBody body = request.body();
        if (body != null) {
            MediaType contentType = body.contentType();
            if (contentType != null) {
                builder.addHeader("Content-Type", contentType.toString());
            }
            long contentLength = body.contentLength();
            if (contentLength != -1) {
                builder.addHeader("Content-Length", Long.toString(contentLength)).removeHeader(HttpHeaders.TRANSFER_ENCODING);
            } else {
                builder.addHeader(HttpHeaders.TRANSFER_ENCODING, "chunked").removeHeader("Content-Length");
            }
        }
        if (request.header("Host") == null) {
            builder.addHeader("Host", request.url().getHost());
        }
        if (request.header("Connection") == null) {
            builder.addHeader("Connection", HttpHeaders.KEEP_ALIVE);
        }
        if (request.header("Accept-Encoding") == null && request.header("Range") == null) {
            builder.addHeader("Accept-Encoding", Constants.CP_GZIP);
            z = true;
        } else {
            z = false;
        }
        Response proceed = ((RealInterceptorChain) chain).proceed(builder.build(), httpURLConnection);
        Response.Builder request2 = new Response.Builder(proceed).request(request);
        if (z && Constants.CP_GZIP.equalsIgnoreCase(proceed.header("Content-Encoding")) && proceed.body() != null) {
            request2.body(ResponseBody.create(proceed.body().contentType(), -1L, new GZIPInputStream(proceed.body().byteStream()))).removeHeader("Content-Encoding").removeHeader("Content-Length");
        }
        return request2.build();
    }
}
