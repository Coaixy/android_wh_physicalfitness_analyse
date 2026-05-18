package com.zjwh.android_wh_physicalfitness.net;

import com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\b\u0010\u0000\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/BasicBean;", "", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.net.DiscoveryApiManager$getUploadFile$1", f = "DiscoveryApiManager.kt", i = {}, l = {253}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nDiscoveryApiManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiscoveryApiManager.kt\ncom/zjwh/android_wh_physicalfitness/net/DiscoveryApiManager$getUploadFile$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,757:1\n1855#2,2:758\n*S KotlinDebug\n*F\n+ 1 DiscoveryApiManager.kt\ncom/zjwh/android_wh_physicalfitness/net/DiscoveryApiManager$getUploadFile$1\n*L\n243#1:758,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class DiscoveryApiManager$getUploadFile$1 extends SuspendLambda implements Function1<Continuation<? super BasicBean<List<? extends Integer>>>, Object> {
    final /* synthetic */ List<File> $fileList;
    final /* synthetic */ String $uploadBusinessType;
    final /* synthetic */ String $uploadFileType;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DiscoveryApiManager$getUploadFile$1(List<? extends File> list, String str, String str2, Continuation<? super DiscoveryApiManager$getUploadFile$1> continuation) {
        super(1, continuation);
        this.$fileList = list;
        this.$uploadBusinessType = str;
        this.$uploadFileType = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
        return new DiscoveryApiManager$getUploadFile$1(this.$fileList, this.$uploadBusinessType, this.$uploadFileType, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super BasicBean<List<? extends Integer>>> continuation) {
        return invoke2((Continuation<? super BasicBean<List<Integer>>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            for (File file : this.$fileList) {
                if (file != null) {
                    arrayList.add(MultipartBody.Part.INSTANCE.createFormData("uploadFiles", file.getName(), RequestBody.INSTANCE.create(file, MediaType.INSTANCE.get("multipart/form-data"))));
                }
            }
            RequestBody.Companion companion = RequestBody.INSTANCE;
            String str = this.$uploadBusinessType;
            MediaType.Companion companion2 = MediaType.INSTANCE;
            HashMap hashMapOf = MapsKt.hashMapOf(TuplesKt.to("uploadBusinessType", companion.create(str, companion2.get("application/json;charset=utf-8"))), TuplesKt.to("uploadFileType", companion.create(this.$uploadFileType, companion2.get("application/json;charset=utf-8"))));
            DiscoveryServer discoveryServer = CommonServerManager.INSTANCE.getDiscoveryServer();
            this.label = 1;
            obj = discoveryServer.getUploadFile(arrayList, hashMapOf, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }

    @Nullable
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@Nullable Continuation<? super BasicBean<List<Integer>>> continuation) {
        return ((DiscoveryApiManager$getUploadFile$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
