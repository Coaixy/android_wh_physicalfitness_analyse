package com.zjwh.android_wh_physicalfitness.httpmanager.log;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.zjwh.android_wh_physicalfitness.httpmanager.log.LogRecorder;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.ExceptionsKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001:B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0004H\u0003J\b\u0010&\u001a\u00020\u0004H\u0007J\"\u0010'\u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020$2\b\u0010(\u001a\u0004\u0018\u00010\u0004H\u0002J*\u0010)\u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u00042\u0006\u0010*\u001a\u00020\u000bH\u0002J;\u0010+\u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u000b2\b\u0010/\u001a\u0004\u0018\u00010\u00042\b\u00100\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0002\u00101JD\u00102\u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00042\u0006\u00103\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u00042\u0018\u00105\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000407062\b\u00108\u001a\u0004\u0018\u00010\u0004H\u0007JD\u00109\u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u000b2\u0018\u00105\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000407062\b\u00108\u001a\u0004\u0018\u00010\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R$\u0010\u000f\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0011\u0010\u0002\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/httpmanager/log/LogRecorder;", "", "()V", "DELIMITER", "", "HEADER_DELIMITER", "", "KEY_PARTS_COUNT", "KEY_TAG", "KEY_VALUE", "LOG_LENGTH", "", "LOG_PREFIX", "SLOW_DOWN_PARTS_AFTER", "SPACE", "enabled", "", "getEnabled$annotations", "getEnabled", "()Z", "setEnabled", "(Z)V", IjkMediaMeta.IJKM_KEY_FORMAT, "Ljava/text/DateFormat;", "handler", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/log/LogRecorder$LogBodyHandler;", "getHandler", "()Lcom/zjwh/android_wh_physicalfitness/httpmanager/log/LogRecorder$LogBodyHandler;", "handler$delegate", "Lkotlin/Lazy;", "previousTime", "Ljava/util/concurrent/atomic/AtomicLong;", "fastLog", "", "id", "type", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/log/MessageType;", "message", "generateId", "largeLog", "content", "logWithHandler", "partsCount", "recordException", "requestMillis", "", "code", "response", "error", "(Ljava/lang/String;JLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "recordRequest", "url", "method", "headers", "", "", TtmlNode.TAG_BODY, "recordResponse", "LogBodyHandler", "httpManager_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class LogRecorder {

    @NotNull
    private static final String DELIMITER = "_";
    private static final char HEADER_DELIMITER = ':';

    @NotNull
    private static final String KEY_PARTS_COUNT = "PARTS_COUNT";

    @NotNull
    private static final String KEY_TAG = "TAG";

    @NotNull
    private static final String KEY_VALUE = "VALUE";
    private static final int LOG_LENGTH = 4000;

    @NotNull
    private static final String LOG_PREFIX = "OKPRFL";
    private static final int SLOW_DOWN_PARTS_AFTER = 20;
    private static final char SPACE = ' ';

    @NotNull
    public static final LogRecorder INSTANCE = new LogRecorder();
    private static boolean enabled = true;

    /* renamed from: handler$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy handler = LazyKt.lazy(new Function0<LogBodyHandler>() { // from class: com.zjwh.android_wh_physicalfitness.httpmanager.log.LogRecorder$handler$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final LogRecorder.LogBodyHandler invoke() {
            HandlerThread handlerThread = new HandlerThread("OkHttpProfiler", 10);
            handlerThread.start();
            Looper looper = handlerThread.getLooper();
            Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
            return new LogRecorder.LogBodyHandler(looper);
        }
    });

    @NotNull
    private static final DateFormat format = new SimpleDateFormat("ddhhmmssSSS", Locale.US);

    @NotNull
    private static final AtomicLong previousTime = new AtomicLong();

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/httpmanager/log/LogRecorder$LogBodyHandler;", "Landroid/os/Handler;", "looper", "Landroid/os/Looper;", "(Landroid/os/Looper;)V", "handleMessage", "", "msg", "Landroid/os/Message;", "httpManager_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLogRecorder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LogRecorder.kt\ncom/zjwh/android_wh_physicalfitness/httpmanager/log/LogRecorder$LogBodyHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,208:1\n1#2:209\n*E\n"})
    public static final class LogBodyHandler extends Handler {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LogBodyHandler(@NotNull Looper looper) {
            super(looper);
            Intrinsics.checkNotNullParameter(looper, "looper");
        }

        @Override // android.os.Handler
        public void handleMessage(@NotNull Message msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            Bundle data = msg.getData();
            if (data != null) {
                if (data.getInt(LogRecorder.KEY_PARTS_COUNT, 0) > 20) {
                    try {
                        Thread.sleep(5L);
                    } catch (InterruptedException e) {
                        Log.e(LogRecorder.LOG_PREFIX, ExceptionsKt.stackTraceToString(e));
                    }
                }
                data.getString(LogRecorder.KEY_VALUE);
                data.getString(LogRecorder.KEY_TAG);
            }
        }
    }

    private LogRecorder() {
    }

    @SuppressLint({"LogNotTimber"})
    private final void fastLog(String id, MessageType type, String message) {
        String type2 = type.getType();
        StringBuilder sb = new StringBuilder();
        sb.append("OKPRFL_");
        sb.append(id);
        sb.append("_");
        sb.append(type2);
    }

    @JvmStatic
    @NotNull
    public static final synchronized String generateId() {
        synchronized (LogRecorder.class) {
            if (!enabled) {
                return "";
            }
            String format2 = format.format(new Date());
            Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
            long parseLong = Long.parseLong(format2);
            AtomicLong atomicLong = previousTime;
            long j = atomicLong.get();
            if (parseLong <= j) {
                parseLong = 1 + j;
            }
            atomicLong.set(parseLong);
            String l = Long.toString(parseLong, CharsKt.checkRadix(36));
            Intrinsics.checkNotNullExpressionValue(l, "toString(...)");
            return l;
        }
    }

    public static final boolean getEnabled() {
        return enabled;
    }

    @JvmStatic
    public static /* synthetic */ void getEnabled$annotations() {
    }

    private final LogBodyHandler getHandler() {
        return (LogBodyHandler) handler.getValue();
    }

    private final void largeLog(String id, MessageType type, String content) {
        if (content == null) {
            return;
        }
        int length = content.length();
        int i = 0;
        if (length <= 4000) {
            logWithHandler(id, type, content, 0);
            return;
        }
        int i2 = length / 4000;
        if (i2 < 0) {
            return;
        }
        while (true) {
            int i3 = i * 4000;
            int i4 = i3 + 4000;
            if (i4 > length) {
                i4 = length;
            }
            String substring = content.substring(i3, i4);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            logWithHandler(id, type, substring, i2);
            if (i == i2) {
                return;
            } else {
                i++;
            }
        }
    }

    private final void logWithHandler(String id, MessageType type, String message, int partsCount) {
        if (message == null) {
            return;
        }
        Message obtainMessage = getHandler().obtainMessage();
        Intrinsics.checkNotNullExpressionValue(obtainMessage, "obtainMessage(...)");
        String str = "OKPRFL_" + id + "_" + type.getType();
        Bundle bundle = new Bundle();
        bundle.putString(KEY_TAG, str);
        bundle.putString(KEY_VALUE, message);
        bundle.putInt(KEY_PARTS_COUNT, partsCount);
        obtainMessage.setData(bundle);
        getHandler().sendMessage(obtainMessage);
    }

    @JvmStatic
    public static final void recordException(@NotNull String id, long requestMillis, @Nullable Integer code, @Nullable String response, @Nullable String error) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (enabled) {
            LogRecorder logRecorder = INSTANCE;
            logRecorder.largeLog(id, MessageType.RESPONSE_BODY, response);
            logRecorder.logWithHandler(id, MessageType.RESPONSE_STATUS, String.valueOf(code), 0);
            logRecorder.logWithHandler(id, MessageType.RESPONSE_ERROR, error, 0);
            logRecorder.logWithHandler(id, MessageType.RESPONSE_TIME, String.valueOf(System.currentTimeMillis() - requestMillis), 0);
            logRecorder.logWithHandler(id, MessageType.RESPONSE_END, "-->", 0);
        }
    }

    @JvmStatic
    public static final void recordRequest(@NotNull String id, @NotNull String url, @NotNull String method, @NotNull Map<String, ? extends List<String>> headers, @Nullable String body) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(headers, "headers");
        if (enabled) {
            LogRecorder logRecorder = INSTANCE;
            logRecorder.fastLog(id, MessageType.REQUEST_METHOD, method);
            logRecorder.fastLog(id, MessageType.REQUEST_URL, url);
            logRecorder.fastLog(id, MessageType.REQUEST_TIME, String.valueOf(System.currentTimeMillis()));
            for (Map.Entry<String, ? extends List<String>> entry : headers.entrySet()) {
                String key = entry.getKey();
                String obj = entry.getValue().toString();
                if (obj.length() > 2) {
                    obj = obj.substring(1, obj.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(obj, "substring(...)");
                }
                INSTANCE.fastLog(id, MessageType.REQUEST_HEADER, key + ": " + obj);
            }
            INSTANCE.largeLog(id, MessageType.REQUEST_BODY, body);
        }
    }

    @JvmStatic
    public static final void recordResponse(@NotNull String id, long requestMillis, int code, @NotNull Map<String, ? extends List<String>> headers, @Nullable String body) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(headers, "headers");
        if (enabled) {
            LogRecorder logRecorder = INSTANCE;
            logRecorder.largeLog(id, MessageType.RESPONSE_BODY, body);
            logRecorder.logWithHandler(id, MessageType.RESPONSE_STATUS, String.valueOf(code), 0);
            for (Map.Entry<String, ? extends List<String>> entry : headers.entrySet()) {
                String key = entry.getKey();
                String obj = entry.getValue().toString();
                if (obj.length() > 2) {
                    obj = obj.substring(1, obj.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(obj, "substring(...)");
                }
                INSTANCE.logWithHandler(id, MessageType.RESPONSE_HEADER, key + ":" + obj, 0);
            }
            LogRecorder logRecorder2 = INSTANCE;
            logRecorder2.logWithHandler(id, MessageType.RESPONSE_TIME, String.valueOf(System.currentTimeMillis() - requestMillis), 0);
            logRecorder2.logWithHandler(id, MessageType.RESPONSE_END, "-->", 0);
        }
    }

    public static final void setEnabled(boolean z) {
        enabled = z;
    }
}
