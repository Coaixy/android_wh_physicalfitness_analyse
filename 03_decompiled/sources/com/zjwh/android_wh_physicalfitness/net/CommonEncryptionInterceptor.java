package com.zjwh.android_wh_physicalfitness.net;

import android.util.Log;
import com.baidu.mobads.sdk.internal.cb;
import com.google.gson.Gson;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.igexin.push.g.s;
import com.zjwh.android_wh_physicalfitness.secruity.SecretUtils;
import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.Connection;
import okhttp3.FormBody;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002+,B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0014\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0002J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0002J\u0010\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J&\u0010\u001b\u001a\u00020\u001c2\n\u0010\u001d\u001a\u00060\u001ej\u0002`\u001f2\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010 \u001a\u0004\u0018\u00010!H\u0002J.\u0010\"\u001a\u00020\u001c2\n\u0010\u001d\u001a\u00060\u001ej\u0002`\u001f2\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010#\u001a\u00020$H\u0002J\"\u0010%\u001a\u00020\u001c2\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010#\u001a\u00020$H\u0002J\u0010\u0010&\u001a\u00020\u001c2\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010'\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020)H\u0002J\u001c\u0010*\u001a\u00020\u001c2\n\u0010\u001d\u001a\u00060\u001ej\u0002`\u001f2\u0006\u0010#\u001a\u00020$H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/net/CommonEncryptionInterceptor;", "Lokhttp3/Interceptor;", "()V", "logTag", "", "decodeUrlStr", "url", "decryptResponse", "Lokhttp3/Response;", "response", "isNormal", "", "decryptResponseBody", "Lokhttp3/ResponseBody;", "responseBody", "decryptString", "input", "encryptRequest", "Lokhttp3/Request$Builder;", "request", "Lokhttp3/Request;", "encryptRequestBody", "Lokhttp3/RequestBody;", "encryptString", "intercept", "chain", "Lokhttp3/Interceptor$Chain;", "logBasic", "", "strb", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "connection", "Lokhttp3/Connection;", "logHeaders", "duration", "", "logRequest", "logResponse", "logThat", "tempLevel", "Lcom/zjwh/android_wh_physicalfitness/net/CommonEncryptionInterceptor$ColorLevel;", "logTime", "ColorLevel", "LogLevel", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCommonEncryptionInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonEncryptionInterceptor.kt\ncom/zjwh/android_wh_physicalfitness/net/CommonEncryptionInterceptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,276:1\n1855#2,2:277\n1855#2,2:279\n1#3:281\n215#4,2:282\n*S KotlinDebug\n*F\n+ 1 CommonEncryptionInterceptor.kt\ncom/zjwh/android_wh_physicalfitness/net/CommonEncryptionInterceptor\n*L\n43#1:277,2\n51#1:279,2\n227#1:282,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CommonEncryptionInterceptor implements Interceptor {

    @NotNull
    private final String logTag = "Interceptor";

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0005\b\t\n\u000b\f¨\u0006\r"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/net/CommonEncryptionInterceptor$ColorLevel;", "", "()V", "DEBUG", cb.l, "INFO", "VERBOSE", "WARN", "Lcom/zjwh/android_wh_physicalfitness/net/CommonEncryptionInterceptor$ColorLevel$DEBUG;", "Lcom/zjwh/android_wh_physicalfitness/net/CommonEncryptionInterceptor$ColorLevel$ERROR;", "Lcom/zjwh/android_wh_physicalfitness/net/CommonEncryptionInterceptor$ColorLevel$INFO;", "Lcom/zjwh/android_wh_physicalfitness/net/CommonEncryptionInterceptor$ColorLevel$VERBOSE;", "Lcom/zjwh/android_wh_physicalfitness/net/CommonEncryptionInterceptor$ColorLevel$WARN;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static abstract class ColorLevel {

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/net/CommonEncryptionInterceptor$ColorLevel$DEBUG;", "Lcom/zjwh/android_wh_physicalfitness/net/CommonEncryptionInterceptor$ColorLevel;", "logText", "", "(Ljava/lang/String;)V", "getLogText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final /* data */ class DEBUG extends ColorLevel {

            @NotNull
            private final String logText;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DEBUG(@NotNull String logText) {
                super(null);
                Intrinsics.checkNotNullParameter(logText, "logText");
                this.logText = logText;
            }

            public static /* synthetic */ DEBUG copy$default(DEBUG debug, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = debug.logText;
                }
                return debug.copy(str);
            }

            @NotNull
            /* renamed from: component1, reason: from getter */
            public final String getLogText() {
                return this.logText;
            }

            @NotNull
            public final DEBUG copy(@NotNull String logText) {
                Intrinsics.checkNotNullParameter(logText, "logText");
                return new DEBUG(logText);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof DEBUG) && Intrinsics.areEqual(this.logText, ((DEBUG) other).logText);
            }

            @NotNull
            public final String getLogText() {
                return this.logText;
            }

            public int hashCode() {
                return this.logText.hashCode();
            }

            @NotNull
            public String toString() {
                return "DEBUG(logText=" + this.logText + ")";
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/net/CommonEncryptionInterceptor$ColorLevel$ERROR;", "Lcom/zjwh/android_wh_physicalfitness/net/CommonEncryptionInterceptor$ColorLevel;", "logText", "", "(Ljava/lang/String;)V", "getLogText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final /* data */ class ERROR extends ColorLevel {

            @NotNull
            private final String logText;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ERROR(@NotNull String logText) {
                super(null);
                Intrinsics.checkNotNullParameter(logText, "logText");
                this.logText = logText;
            }

            public static /* synthetic */ ERROR copy$default(ERROR error, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = error.logText;
                }
                return error.copy(str);
            }

            @NotNull
            /* renamed from: component1, reason: from getter */
            public final String getLogText() {
                return this.logText;
            }

            @NotNull
            public final ERROR copy(@NotNull String logText) {
                Intrinsics.checkNotNullParameter(logText, "logText");
                return new ERROR(logText);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ERROR) && Intrinsics.areEqual(this.logText, ((ERROR) other).logText);
            }

            @NotNull
            public final String getLogText() {
                return this.logText;
            }

            public int hashCode() {
                return this.logText.hashCode();
            }

            @NotNull
            public String toString() {
                return "ERROR(logText=" + this.logText + ")";
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/net/CommonEncryptionInterceptor$ColorLevel$INFO;", "Lcom/zjwh/android_wh_physicalfitness/net/CommonEncryptionInterceptor$ColorLevel;", "logText", "", "(Ljava/lang/String;)V", "getLogText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final /* data */ class INFO extends ColorLevel {

            @NotNull
            private final String logText;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public INFO(@NotNull String logText) {
                super(null);
                Intrinsics.checkNotNullParameter(logText, "logText");
                this.logText = logText;
            }

            public static /* synthetic */ INFO copy$default(INFO info, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = info.logText;
                }
                return info.copy(str);
            }

            @NotNull
            /* renamed from: component1, reason: from getter */
            public final String getLogText() {
                return this.logText;
            }

            @NotNull
            public final INFO copy(@NotNull String logText) {
                Intrinsics.checkNotNullParameter(logText, "logText");
                return new INFO(logText);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof INFO) && Intrinsics.areEqual(this.logText, ((INFO) other).logText);
            }

            @NotNull
            public final String getLogText() {
                return this.logText;
            }

            public int hashCode() {
                return this.logText.hashCode();
            }

            @NotNull
            public String toString() {
                return "INFO(logText=" + this.logText + ")";
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/net/CommonEncryptionInterceptor$ColorLevel$VERBOSE;", "Lcom/zjwh/android_wh_physicalfitness/net/CommonEncryptionInterceptor$ColorLevel;", "logText", "", "(Ljava/lang/String;)V", "getLogText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final /* data */ class VERBOSE extends ColorLevel {

            @NotNull
            private final String logText;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public VERBOSE(@NotNull String logText) {
                super(null);
                Intrinsics.checkNotNullParameter(logText, "logText");
                this.logText = logText;
            }

            public static /* synthetic */ VERBOSE copy$default(VERBOSE verbose, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = verbose.logText;
                }
                return verbose.copy(str);
            }

            @NotNull
            /* renamed from: component1, reason: from getter */
            public final String getLogText() {
                return this.logText;
            }

            @NotNull
            public final VERBOSE copy(@NotNull String logText) {
                Intrinsics.checkNotNullParameter(logText, "logText");
                return new VERBOSE(logText);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof VERBOSE) && Intrinsics.areEqual(this.logText, ((VERBOSE) other).logText);
            }

            @NotNull
            public final String getLogText() {
                return this.logText;
            }

            public int hashCode() {
                return this.logText.hashCode();
            }

            @NotNull
            public String toString() {
                return "VERBOSE(logText=" + this.logText + ")";
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/net/CommonEncryptionInterceptor$ColorLevel$WARN;", "Lcom/zjwh/android_wh_physicalfitness/net/CommonEncryptionInterceptor$ColorLevel;", "logText", "", "(Ljava/lang/String;)V", "getLogText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final /* data */ class WARN extends ColorLevel {

            @NotNull
            private final String logText;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public WARN(@NotNull String logText) {
                super(null);
                Intrinsics.checkNotNullParameter(logText, "logText");
                this.logText = logText;
            }

            public static /* synthetic */ WARN copy$default(WARN warn, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = warn.logText;
                }
                return warn.copy(str);
            }

            @NotNull
            /* renamed from: component1, reason: from getter */
            public final String getLogText() {
                return this.logText;
            }

            @NotNull
            public final WARN copy(@NotNull String logText) {
                Intrinsics.checkNotNullParameter(logText, "logText");
                return new WARN(logText);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof WARN) && Intrinsics.areEqual(this.logText, ((WARN) other).logText);
            }

            @NotNull
            public final String getLogText() {
                return this.logText;
            }

            public int hashCode() {
                return this.logText.hashCode();
            }

            @NotNull
            public String toString() {
                return "WARN(logText=" + this.logText + ")";
            }
        }

        public /* synthetic */ ColorLevel(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private ColorLevel() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/net/CommonEncryptionInterceptor$LogLevel;", "", "(Ljava/lang/String;I)V", "NONE", "BASIC", "HEADERS", "BODY", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class LogLevel {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ LogLevel[] $VALUES;
        public static final LogLevel NONE = new LogLevel("NONE", 0);
        public static final LogLevel BASIC = new LogLevel("BASIC", 1);
        public static final LogLevel HEADERS = new LogLevel("HEADERS", 2);
        public static final LogLevel BODY = new LogLevel("BODY", 3);

        private static final /* synthetic */ LogLevel[] $values() {
            return new LogLevel[]{NONE, BASIC, HEADERS, BODY};
        }

        static {
            LogLevel[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private LogLevel(String str, int i) {
        }

        @NotNull
        public static EnumEntries<LogLevel> getEntries() {
            return $ENTRIES;
        }

        public static LogLevel valueOf(String str) {
            return (LogLevel) Enum.valueOf(LogLevel.class, str);
        }

        public static LogLevel[] values() {
            return (LogLevel[]) $VALUES.clone();
        }
    }

    private final String decodeUrlStr(String url) {
        Object m863constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            m863constructorimpl = Result.m863constructorimpl(URLDecoder.decode(url, s.b));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m863constructorimpl = Result.m863constructorimpl(ResultKt.createFailure(th));
        }
        Throwable m866exceptionOrNullimpl = Result.m866exceptionOrNullimpl(m863constructorimpl);
        if (m866exceptionOrNullimpl != null) {
            m866exceptionOrNullimpl.printStackTrace();
        }
        if (Result.m869isFailureimpl(m863constructorimpl)) {
            m863constructorimpl = null;
        }
        return (String) m863constructorimpl;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final okhttp3.Response decryptResponse(okhttp3.Response r6, boolean r7) {
        /*
            r5 = this;
            okhttp3.ResponseBody r0 = r6.body()
            if (r0 == 0) goto L2e
            okio.BufferedSource r0 = r0.getSource()
            if (r0 == 0) goto L2e
            r1 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r0.request(r1)
            okio.Buffer r0 = r0.getBuffer()
            if (r0 == 0) goto L2e
            okio.Buffer r0 = r0.clone()
            if (r0 == 0) goto L2e
            java.nio.charset.Charset r1 = java.nio.charset.Charset.defaultCharset()
            java.lang.String r2 = "defaultCharset(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.String r0 = r0.readString(r1)
            goto L2f
        L2e:
            r0 = 0
        L2f:
            okhttp3.ResponseBody r1 = r6.body()
            com.zjwh.android_wh_physicalfitness.net.CommonEncryptionInterceptor$ColorLevel$INFO r2 = new com.zjwh.android_wh_physicalfitness.net.CommonEncryptionInterceptor$ColorLevel$INFO
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "----->>>返回的数据 "
            r3.append(r4)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r2.<init>(r0)
            r5.logThat(r2)
            if (r7 == 0) goto L4f
            goto L53
        L4f:
            okhttp3.ResponseBody r1 = r5.decryptResponseBody(r1)
        L53:
            okhttp3.Response$Builder r6 = r6.newBuilder()
            okhttp3.Response$Builder r6 = r6.body(r1)
            okhttp3.Response r6 = r6.build()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.net.CommonEncryptionInterceptor.decryptResponse(okhttp3.Response, boolean):okhttp3.Response");
    }

    private final ResponseBody decryptResponseBody(ResponseBody responseBody) {
        String str;
        String str2;
        if (responseBody == null || (str = responseBody.string()) == null) {
            str = "";
        }
        try {
            str2 = decryptString(str);
        } catch (Exception unused) {
            str2 = str;
        }
        logThat(new ColorLevel.INFO("----->>>解密返回数据 " + str2));
        return str2.length() == 0 ? ResponseBody.Companion.create$default(ResponseBody.INSTANCE, str, (MediaType) null, 1, (Object) null) : ResponseBody.Companion.create$default(ResponseBody.INSTANCE, str2, (MediaType) null, 1, (Object) null);
    }

    private final String decryptString(String input) {
        String decryptStringFromServer = SecretUtils.getSecretManager().decryptStringFromServer(StringsKt.trim((CharSequence) input).toString());
        Intrinsics.checkNotNullExpressionValue(decryptStringFromServer, "decryptStringFromServer(...)");
        return decryptStringFromServer;
    }

    private final Request.Builder encryptRequest(Request request, boolean isNormal) {
        Request.Builder post;
        String str;
        RequestBody body;
        RequestBody body2 = request.body();
        Request.Builder newBuilder = request.newBuilder();
        RequestBody requestBody = null;
        if (body2 != null) {
            MediaType contentType = body2.getContentType();
            if (contentType == null || (str = contentType.getMediaType()) == null) {
                str = "";
            }
            if (Intrinsics.areEqual(str, "application/json;charset=utf-8")) {
                Buffer buffer = new Buffer();
                body2.writeTo(buffer);
                Charset defaultCharset = Charset.defaultCharset();
                Intrinsics.checkNotNullExpressionValue(defaultCharset, "defaultCharset(...)");
                String readString = buffer.readString(defaultCharset);
                logThat(new ColorLevel.INFO("----->>>加密前body " + readString));
                body = encryptRequestBody(readString, isNormal);
                logThat(new ColorLevel.INFO("----->>>加密后body " + body));
            } else if (request.body() instanceof FormBody) {
                RequestBody body3 = request.body();
                Intrinsics.checkNotNull(body3, "null cannot be cast to non-null type okhttp3.FormBody");
                requestBody = new FormBody.Builder(null, 1, null).build();
                Buffer buffer2 = new Buffer();
                body2.writeTo(buffer2);
                Charset defaultCharset2 = Charset.defaultCharset();
                Intrinsics.checkNotNullExpressionValue(defaultCharset2, "defaultCharset(...)");
                String readString2 = buffer2.readString(defaultCharset2);
                logThat(new ColorLevel.INFO("----->>>加密前body " + readString2));
                logThat(new ColorLevel.INFO("----->>>加密后body " + encryptRequestBody(readString2, isNormal)));
                logThat(new ColorLevel.INFO("----->>>加密后body " + requestBody));
            } else {
                Buffer buffer3 = new Buffer();
                body2.writeTo(buffer3);
                Charset defaultCharset3 = Charset.defaultCharset();
                Intrinsics.checkNotNullExpressionValue(defaultCharset3, "defaultCharset(...)");
                logThat(new ColorLevel.INFO("----->>>加密前body " + buffer3.readString(defaultCharset3)));
                body = request.body();
            }
            requestBody = body;
        }
        if (!Intrinsics.areEqual(request.method(), "POST")) {
            return newBuilder;
        }
        if (!(request.body() instanceof FormBody)) {
            return (requestBody == null || (post = newBuilder.post(requestBody)) == null) ? newBuilder : post;
        }
        RequestBody body4 = request.body();
        Intrinsics.checkNotNull(body4, "null cannot be cast to non-null type okhttp3.FormBody");
        return newBuilder.post((FormBody) body4);
    }

    private final RequestBody encryptRequestBody(String responseBody, boolean isNormal) {
        if (!isNormal) {
            responseBody = encryptString(responseBody);
        }
        return RequestBody.Companion.create$default(RequestBody.INSTANCE, responseBody, (MediaType) null, 1, (Object) null);
    }

    private final String encryptString(String input) {
        String encryptStringToServer = SecretUtils.getSecretManager().encryptStringToServer(StringsKt.trim((CharSequence) input).toString());
        Intrinsics.checkNotNullExpressionValue(encryptStringToServer, "encryptStringToServer(...)");
        return encryptStringToServer;
    }

    private final void logBasic(StringBuilder strb, Request request, Connection connection) {
        Protocol protocol;
        String method = request.method();
        String decodeUrlStr = decodeUrlStr(request.url().getUrl());
        Object tag = request.tag();
        if (connection == null || (protocol = connection.protocol()) == null) {
            protocol = Protocol.HTTP_1_1;
        }
        strb.append("请求 method：" + method + " url:" + decodeUrlStr + " tag:" + tag + " protocol:" + protocol);
        Intrinsics.checkNotNullExpressionValue(strb, "append(...)");
        strb.append('\n');
        Intrinsics.checkNotNullExpressionValue(strb, "append(...)");
    }

    private final void logHeaders(StringBuilder strb, Request request, Connection connection, double duration) {
        logBasic(strb, request, connection);
        String str = "";
        for (Map.Entry<String, List<String>> entry : request.headers().toMultimap().entrySet()) {
            String key = entry.getKey();
            str = ((Object) str) + "请求 Header:{" + ((Object) key) + ContainerUtils.KEY_VALUE_DELIMITER + entry.getValue() + "}\n";
        }
        strb.append(str);
        Intrinsics.checkNotNullExpressionValue(strb, "append(...)");
        strb.append('\n');
        Intrinsics.checkNotNullExpressionValue(strb, "append(...)");
        logTime(strb, duration);
    }

    private final void logRequest(Request request, Connection connection, double duration) {
        StringBuilder sb = new StringBuilder();
        sb.append("->->->->->->->->->->->->->->->->->->->->->->->->->->->->->->->->->");
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        sb.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        logHeaders(sb, request, connection, duration);
        sb.append("RequestBody:" + request.body());
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        sb.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        logThat(new ColorLevel.VERBOSE(sb2));
    }

    private final void logResponse(Response response) {
        Object m863constructorimpl;
        StringBuffer stringBuffer = new StringBuffer();
        Appendable append = stringBuffer.append((CharSequence) "<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-");
        Intrinsics.checkNotNullExpressionValue(append, "append(...)");
        Intrinsics.checkNotNullExpressionValue(append.append('\n'), "append(...)");
        try {
            Result.Companion companion = Result.INSTANCE;
            Appendable append2 = stringBuffer.append((CharSequence) new Gson().toJson(response.peekBody(1048576L).string()));
            Intrinsics.checkNotNullExpressionValue(append2, "append(...)");
            m863constructorimpl = Result.m863constructorimpl(StringsKt.appendln(append2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m863constructorimpl = Result.m863constructorimpl(ResultKt.createFailure(th));
        }
        Result.m869isFailureimpl(m863constructorimpl);
        Appendable append3 = stringBuffer.append((CharSequence) "<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-");
        Intrinsics.checkNotNullExpressionValue(append3, "append(...)");
        Intrinsics.checkNotNullExpressionValue(append3.append('\n'), "append(...)");
        String stringBuffer2 = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(stringBuffer2, "toString(...)");
        logThat(new ColorLevel.INFO(stringBuffer2));
    }

    private final void logThat(ColorLevel tempLevel) {
        if (tempLevel instanceof ColorLevel.VERBOSE) {
            ((ColorLevel.VERBOSE) tempLevel).getLogText();
            return;
        }
        if (tempLevel instanceof ColorLevel.DEBUG) {
            ((ColorLevel.DEBUG) tempLevel).getLogText();
            return;
        }
        if (tempLevel instanceof ColorLevel.INFO) {
            ((ColorLevel.INFO) tempLevel).getLogText();
        } else if (tempLevel instanceof ColorLevel.WARN) {
            ((ColorLevel.WARN) tempLevel).getLogText();
        } else if (tempLevel instanceof ColorLevel.ERROR) {
            Log.e(this.logTag, ((ColorLevel.ERROR) tempLevel).getLogText());
        }
    }

    private final void logTime(StringBuilder strb, double duration) {
        strb.append("请求 响应时间：" + duration + " 毫秒");
        Intrinsics.checkNotNullExpressionValue(strb, "append(...)");
        strb.append('\n');
        Intrinsics.checkNotNullExpressionValue(strb, "append(...)");
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) throws IOException {
        Object obj;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        Iterator<T> it = CommonServerManager.INSTANCE.getNORMAL_URL().iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (StringsKt.contains$default((CharSequence) request.url().getUrl(), (CharSequence) it.next(), false, 2, (Object) null)) {
                z = true;
            }
        }
        HashMap hashMap = new HashMap();
        for (Pair<? extends String, ? extends String> pair : request.headers()) {
            hashMap.put(pair.getFirst(), pair.getSecond());
        }
        String json = new Gson().toJson(hashMap);
        logThat(new ColorLevel.INFO("---->>原head " + json));
        Intrinsics.checkNotNull(json);
        String encryptString = encryptString(json);
        logThat(new ColorLevel.INFO("---- > > 加密后head" + z + PPSLabelView.Code + encryptString));
        Request build = encryptRequest(request, z).addHeader("headerSign", encryptString).build();
        long nanoTime = System.nanoTime();
        Response proceed = chain.proceed(build);
        try {
            Result.Companion companion = Result.INSTANCE;
            obj = Result.m863constructorimpl(decryptResponse(proceed, z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            obj = Result.m863constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m870isSuccessimpl(obj)) {
            Response response = (Response) obj;
            logRequest(request, chain.connection(), (System.nanoTime() - nanoTime) / 1000000.0d);
            if (response.isSuccessful()) {
                logResponse(response);
            } else {
                String message = response.message();
                if (message == null) {
                    message = "未知异常";
                }
                logThat(new ColorLevel.WARN(message));
            }
        }
        Throwable m866exceptionOrNullimpl = Result.m866exceptionOrNullimpl(obj);
        if (m866exceptionOrNullimpl != null) {
            String message2 = m866exceptionOrNullimpl.getMessage();
            logThat(new ColorLevel.ERROR(message2 != null ? message2 : "未知异常"));
        }
        ResultKt.throwOnFailure(obj);
        return (Response) obj;
    }
}
