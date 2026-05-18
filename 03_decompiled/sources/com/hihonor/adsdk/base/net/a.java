package com.hihonor.adsdk.base.net;

import com.hihonor.adsdk.base.ErrorCode;
import com.hihonor.adsdk.base.c;
import com.hihonor.adsdk.base.net.d;
import com.hihonor.adsdk.common.f.z;
import retrofit2.Call;
import retrofit2.Response;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a<RESP> implements g<RESP> {
    private static final String hnadsb = "ApiCall";
    protected final Call<ApiResult<RESP>> hnadsa;

    public a(Call<ApiResult<RESP>> call) {
        this.hnadsa = call;
    }

    @Override // com.hihonor.adsdk.base.net.g
    public ApiResult<RESP> hnadsa() {
        ApiResult<RESP> apiResult = new ApiResult<>();
        try {
            ApiResult<RESP> body = this.hnadsa.execute().body();
            if (body == null) {
                apiResult.errorCode = d.a.hnadsc;
                apiResult.errorMessage = d.a.hnadsd;
                return apiResult;
            }
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsb, "origin ApiResult#execute#errorMessage = " + body.errorMessage + ", code=" + body.errorCode, new Object[0]);
            return body;
        } catch (Exception e) {
            apiResult.errorMessage = "Exception:" + e.getMessage();
            apiResult.errorCode = d.a.hnadsb;
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsb, "execute, Error in ApiResult execution, Exception: " + e.getMessage(), new Object[0]);
            return apiResult;
        }
    }

    @Override // com.hihonor.adsdk.base.net.g
    public void hnadsb() {
        this.hnadsa.cancel();
    }

    @Override // com.hihonor.adsdk.base.net.g
    public boolean hnadsc() {
        Call<ApiResult<RESP>> call = this.hnadsa;
        if (call != null) {
            return call.isExecuted();
        }
        return false;
    }

    @Override // com.hihonor.adsdk.base.net.g
    public boolean hnadsd() {
        Call<ApiResult<RESP>> call = this.hnadsa;
        if (call != null) {
            return call.isCanceled();
        }
        return false;
    }

    @Override // com.hihonor.adsdk.base.net.g
    public void hnadsa(f<RESP> fVar) {
        this.hnadsa.enqueue(new C0471a(fVar));
    }

    /* renamed from: com.hihonor.adsdk.base.net.a$a, reason: collision with other inner class name */
    public class C0471a extends c<ApiResult<RESP>> {
        final /* synthetic */ f hnadsa;

        public C0471a(f fVar) {
            this.hnadsa = fVar;
        }

        @Override // com.hihonor.adsdk.base.net.c
        public void hnadsa(Call<ApiResult<RESP>> call, Response<ApiResult<RESP>> response) {
            String header;
            ApiResult<RESP> body = response.body();
            com.hihonor.adsdk.common.b.b.hnadsc(a.hnadsb, "origin ApiResult#onResult#message = " + response.message() + ", code=" + response.code(), new Object[0]);
            if (call != null && (header = call.request().header(c.m0.hnadsg)) != null) {
                com.hihonor.adsdk.base.net.o.b.hnadsa().hnadsa(header, 3);
                com.hihonor.adsdk.base.net.o.b.hnadsa().hnadsa(header, 14);
            }
            f fVar = this.hnadsa;
            if (fVar == null) {
                return;
            }
            if (body != null) {
                fVar.hnadsa(body);
                return;
            }
            com.hihonor.adsdk.common.b.b.hnadsc(a.hnadsb, "Resp is null", new Object[0]);
            this.hnadsa.hnadsa(String.valueOf(30006), new Throwable(z.hnadsa(response.code(), d.a.hnadsd + response.message())));
        }

        @Override // com.hihonor.adsdk.base.net.c
        public void hnadsa(Call<ApiResult<RESP>> call, Throwable th) {
            f fVar = this.hnadsa;
            if (fVar != null) {
                fVar.hnadsa(String.valueOf(ErrorCode.c.hnadsd), th);
            }
        }
    }
}
