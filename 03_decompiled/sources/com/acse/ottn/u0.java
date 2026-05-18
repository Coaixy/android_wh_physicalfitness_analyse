package com.acse.ottn;

import okhttp3.RequestBody;
import retrofit2.http.Body;
import retrofit2.http.POST;
import rx.Observable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public interface u0 {
    @POST("mobile/googleapis/v2/new_api")
    Observable<String> a(@Body RequestBody requestBody);
}
