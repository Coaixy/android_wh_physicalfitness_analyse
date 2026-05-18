package com.hihonor.adsdk.base.g.k.e;

import androidx.annotation.NonNull;
import com.hihonor.adsdk.base.ErrorCode;
import com.hihonor.adsdk.base.bean.c;
import com.hihonor.adsdk.base.dp.entity.AdTrack;
import com.hihonor.adsdk.base.g.d;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a extends d {

    /* renamed from: com.hihonor.adsdk.base.g.k.e.a$a, reason: collision with other inner class name */
    public class C0465a implements Callback<ResponseBody> {
        final /* synthetic */ AdTrack hnadsa;
        final /* synthetic */ c hnadsb;

        public C0465a(AdTrack adTrack, c cVar) {
            this.hnadsa = adTrack;
            this.hnadsb = cVar;
        }

        @Override // retrofit2.Callback
        public void onFailure(@NonNull Call<ResponseBody> call, @NonNull Throwable th) {
            a.this.hnadsa(this.hnadsa, String.valueOf(30006), th.getMessage(), this.hnadsb);
        }

        @Override // retrofit2.Callback
        public void onResponse(@NonNull Call<ResponseBody> call, @NonNull Response<ResponseBody> response) {
            a.this.hnadsa(this.hnadsa, response.isSuccessful(), String.valueOf(response.code()), response.message(), (c<AdTrack>) this.hnadsb);
        }
    }

    @Override // com.hihonor.adsdk.base.g.d
    public String hnadsa() {
        return "AdTrackingReport";
    }

    @Override // com.hihonor.adsdk.base.g.d
    public void hnadsa(AdTrack adTrack, com.hihonor.adsdk.base.api.a aVar, c<AdTrack> cVar) {
        try {
            aVar.hnadsa(adTrack.getTrackUrl()).enqueue(new C0465a(adTrack, cVar));
        } catch (Exception e) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa(), "reportTrackerUrl, start report track url error " + e.getMessage(), new Object[0]);
            hnadsa(adTrack, ErrorCode.d.hnadsc, ErrorCode.d.hnadsd + e.getMessage());
            hnadsa(adTrack, cVar);
        }
    }
}
