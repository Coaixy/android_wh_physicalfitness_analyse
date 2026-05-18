package com.zjwh.android_wh_physicalfitness.httpmanager.entity;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0003\u0004\u0005\u0006B\u0007\b\u0004¢\u0006\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult;", ExifInterface.GPS_DIRECTION_TRUE, "", "()V", "Error", "Loading", "Success", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult$Error;", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult$Loading;", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult$Success;", "httpManager_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class HttpResult<T> {

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B#\u0012\n\u0010\u0003\u001a\u00060\u0004j\u0002`\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\r\u0010\u0011\u001a\u00060\u0004j\u0002`\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0013\u001a\u00020\tHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\f\b\u0002\u0010\u0003\u001a\u00060\u0004j\u0002`\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\tHÖ\u0001J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0003\u001a\u00060\u0004j\u0002`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult$Error;", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult;", "", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "date", "", "errorCode", "", "(Ljava/lang/Exception;Ljava/lang/String;I)V", "getDate", "()Ljava/lang/String;", "getErrorCode", "()I", "getException", "()Ljava/lang/Exception;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "httpManager_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Error extends HttpResult {

        @Nullable
        private final String date;
        private final int errorCode;

        @NotNull
        private final Exception exception;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(@NotNull Exception exception, @Nullable String str, int i) {
            super(null);
            Intrinsics.checkNotNullParameter(exception, "exception");
            this.exception = exception;
            this.date = str;
            this.errorCode = i;
        }

        public static /* synthetic */ Error copy$default(Error error, Exception exc, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                exc = error.exception;
            }
            if ((i2 & 2) != 0) {
                str = error.date;
            }
            if ((i2 & 4) != 0) {
                i = error.errorCode;
            }
            return error.copy(exc, str, i);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final Exception getException() {
            return this.exception;
        }

        @Nullable
        /* renamed from: component2, reason: from getter */
        public final String getDate() {
            return this.date;
        }

        /* renamed from: component3, reason: from getter */
        public final int getErrorCode() {
            return this.errorCode;
        }

        @NotNull
        public final Error copy(@NotNull Exception exception, @Nullable String date, int errorCode) {
            Intrinsics.checkNotNullParameter(exception, "exception");
            return new Error(exception, date, errorCode);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return Intrinsics.areEqual(this.exception, error.exception) && Intrinsics.areEqual(this.date, error.date) && this.errorCode == error.errorCode;
        }

        @Nullable
        public final String getDate() {
            return this.date;
        }

        public final int getErrorCode() {
            return this.errorCode;
        }

        @NotNull
        public final Exception getException() {
            return this.exception;
        }

        public int hashCode() {
            int hashCode = this.exception.hashCode() * 31;
            String str = this.date;
            return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.errorCode);
        }

        @NotNull
        public String toString() {
            return "Error(exception=" + this.exception + ", date=" + this.date + ", errorCode=" + this.errorCode + ")";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0004HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult$Loading;", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult;", "", "isLoading", "", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "httpManager_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Loading extends HttpResult {
        private final boolean isLoading;

        public Loading(boolean z) {
            super(null);
            this.isLoading = z;
        }

        public static /* synthetic */ Loading copy$default(Loading loading, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = loading.isLoading;
            }
            return loading.copy(z);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsLoading() {
            return this.isLoading;
        }

        @NotNull
        public final Loading copy(boolean isLoading) {
            return new Loading(isLoading);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Loading) && this.isLoading == ((Loading) other).isLoading;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isLoading);
        }

        public final boolean isLoading() {
            return this.isLoading;
        }

        @NotNull
        public String toString() {
            return "Loading(isLoading=" + this.isLoading + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001d\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\f\u001a\u00028\u0001HÆ\u0003¢\u0006\u0002\u0010\nJ\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0005HÆ\u0003J0\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0003\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult$Success;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult;", "result", "primitiveJson", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/BasicBean;", "(Ljava/lang/Object;Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/BasicBean;)V", "getPrimitiveJson", "()Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/BasicBean;", "getResult", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "copy", "(Ljava/lang/Object;Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/BasicBean;)Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult$Success;", "equals", "", "other", "", "hashCode", "", "toString", "", "httpManager_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Success<T> extends HttpResult<T> {

        @Nullable
        private final BasicBean<T> primitiveJson;
        private final T result;

        public Success(T t, @Nullable BasicBean<T> basicBean) {
            super(null);
            this.result = t;
            this.primitiveJson = basicBean;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, Object obj, BasicBean basicBean, int i, Object obj2) {
            if ((i & 1) != 0) {
                obj = success.result;
            }
            if ((i & 2) != 0) {
                basicBean = success.primitiveJson;
            }
            return success.copy(obj, basicBean);
        }

        public final T component1() {
            return this.result;
        }

        @Nullable
        public final BasicBean<T> component2() {
            return this.primitiveJson;
        }

        @NotNull
        public final Success<T> copy(T result, @Nullable BasicBean<T> primitiveJson) {
            return new Success<>(result, primitiveJson);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return Intrinsics.areEqual(this.result, success.result) && Intrinsics.areEqual(this.primitiveJson, success.primitiveJson);
        }

        @Nullable
        public final BasicBean<T> getPrimitiveJson() {
            return this.primitiveJson;
        }

        public final T getResult() {
            return this.result;
        }

        public int hashCode() {
            T t = this.result;
            int hashCode = (t == null ? 0 : t.hashCode()) * 31;
            BasicBean<T> basicBean = this.primitiveJson;
            return hashCode + (basicBean != null ? basicBean.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Success(result=" + this.result + ", primitiveJson=" + this.primitiveJson + ")";
        }
    }

    public /* synthetic */ HttpResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private HttpResult() {
    }
}
