package com.zjwh.android_wh_physicalfitness.utils.geetst;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean;
import com.zjwh.android_wh_physicalfitness.net.CommonServerManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/geetst/DefaultGeeTestApi;", "Lcom/zjwh/android_wh_physicalfitness/utils/geetst/GeeTestApi;", "()V", "verifyGeeTest4", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/BasicBean;", "", TtmlNode.TAG_BODY, "Lokhttp3/RequestBody;", "(Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class DefaultGeeTestApi implements GeeTestApi {
    @Override // com.zjwh.android_wh_physicalfitness.utils.geetst.GeeTestApi
    @Nullable
    public Object verifyGeeTest4(@NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation) {
        return CommonServerManager.INSTANCE.getCommonServer().verifyGeeTest4(requestBody, continuation);
    }
}
