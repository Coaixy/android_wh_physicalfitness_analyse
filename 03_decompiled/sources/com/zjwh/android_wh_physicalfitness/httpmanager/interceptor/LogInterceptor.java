package com.zjwh.android_wh_physicalfitness.httpmanager.interceptor;

import android.util.Log;
import com.baidu.mobads.sdk.internal.cb;
import com.huawei.hms.framework.common.ContainerUtils;
import com.igexin.push.g.s;
import java.io.IOException;
import java.net.URLDecoder;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.Connection;
import okhttp3.Interceptor;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u001e\u001fB\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J&\u0010\u000b\u001a\u00020\f2\n\u0010\r\u001a\u00060\u000ej\u0002`\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002J.\u0010\u0014\u001a\u00020\f2\n\u0010\r\u001a\u00060\u000ej\u0002`\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\"\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\bH\u0002J\u0010\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u001c\u0010\u001d\u001a\u00020\f2\n\u0010\r\u001a\u00060\u000ej\u0002`\u000f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/httpmanager/interceptor/LogInterceptor;", "Lokhttp3/Interceptor;", "()V", "logTag", "", "decodeUrlStr", "url", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "logBasic", "", "strb", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "request", "Lokhttp3/Request;", "connection", "Lokhttp3/Connection;", "logHeaders", "duration", "", "logRequest", "logResponse", "response", "logThat", "tempLevel", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/interceptor/LogInterceptor$ColorLevel;", "logTime", "ColorLevel", "LogLevel", "httpManager_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLogInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LogInterceptor.kt\ncom/zjwh/android_wh_physicalfitness/httpmanager/interceptor/LogInterceptor\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n215#2,2:146\n215#2,2:148\n1#3:150\n*S KotlinDebug\n*F\n+ 1 LogInterceptor.kt\ncom/zjwh/android_wh_physicalfitness/httpmanager/interceptor/LogInterceptor\n*L\n50#1:146,2\n94#1:148,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class LogInterceptor implements Interceptor {

    @NotNull
    private final String logTag = "Interceptor";

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0005\b\t\n\u000b\f¨\u0006\r"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/httpmanager/interceptor/LogInterceptor$ColorLevel;", "", "()V", "DEBUG", cb.l, "INFO", "VERBOSE", "WARN", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/interceptor/LogInterceptor$ColorLevel$DEBUG;", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/interceptor/LogInterceptor$ColorLevel$ERROR;", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/interceptor/LogInterceptor$ColorLevel$INFO;", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/interceptor/LogInterceptor$ColorLevel$VERBOSE;", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/interceptor/LogInterceptor$ColorLevel$WARN;", "httpManager_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static abstract class ColorLevel {

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/httpmanager/interceptor/LogInterceptor$ColorLevel$DEBUG;", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/interceptor/LogInterceptor$ColorLevel;", "logText", "", "(Ljava/lang/String;)V", "getLogText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "httpManager_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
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

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/httpmanager/interceptor/LogInterceptor$ColorLevel$ERROR;", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/interceptor/LogInterceptor$ColorLevel;", "logText", "", "(Ljava/lang/String;)V", "getLogText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "httpManager_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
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

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/httpmanager/interceptor/LogInterceptor$ColorLevel$INFO;", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/interceptor/LogInterceptor$ColorLevel;", "logText", "", "(Ljava/lang/String;)V", "getLogText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "httpManager_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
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

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/httpmanager/interceptor/LogInterceptor$ColorLevel$VERBOSE;", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/interceptor/LogInterceptor$ColorLevel;", "logText", "", "(Ljava/lang/String;)V", "getLogText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "httpManager_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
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

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/httpmanager/interceptor/LogInterceptor$ColorLevel$WARN;", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/interceptor/LogInterceptor$ColorLevel;", "logText", "", "(Ljava/lang/String;)V", "getLogText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "httpManager_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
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
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/httpmanager/interceptor/LogInterceptor$LogLevel;", "", "(Ljava/lang/String;I)V", "NONE", "BASIC", "HEADERS", "BODY", "httpManager_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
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
        Appendable append = stringBuffer.append((CharSequence) "\r\n");
        Intrinsics.checkNotNullExpressionValue(append, "append(...)");
        Intrinsics.checkNotNullExpressionValue(append.append('\n'), "append(...)");
        Appendable append2 = stringBuffer.append((CharSequence) "<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-");
        Intrinsics.checkNotNullExpressionValue(append2, "append(...)");
        Intrinsics.checkNotNullExpressionValue(append2.append('\n'), "append(...)");
        String str = "";
        for (Map.Entry<String, List<String>> entry : response.headers().toMultimap().entrySet()) {
            String key = entry.getKey();
            str = ((Object) str) + "请求 Header:{" + ((Object) key) + ContainerUtils.KEY_VALUE_DELIMITER + entry.getValue() + "}\n";
        }
        Appendable append3 = stringBuffer.append((CharSequence) str);
        Intrinsics.checkNotNullExpressionValue(append3, "append(...)");
        Intrinsics.checkNotNullExpressionValue(append3.append('\n'), "append(...)");
        try {
            Result.Companion companion = Result.INSTANCE;
            Appendable append4 = stringBuffer.append((CharSequence) response.peekBody(1048576L).string());
            Intrinsics.checkNotNullExpressionValue(append4, "append(...)");
            m863constructorimpl = Result.m863constructorimpl(StringsKt.appendln(append4));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m863constructorimpl = Result.m863constructorimpl(ResultKt.createFailure(th));
        }
        Result.m869isFailureimpl(m863constructorimpl);
        Appendable append5 = stringBuffer.append((CharSequence) "<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-<<-");
        Intrinsics.checkNotNullExpressionValue(append5, "append(...)");
        Intrinsics.checkNotNullExpressionValue(append5.append('\n'), "append(...)");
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
        long nanoTime = System.nanoTime();
        try {
            Result.Companion companion = Result.INSTANCE;
            obj = Result.m863constructorimpl(chain.proceed(request));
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
