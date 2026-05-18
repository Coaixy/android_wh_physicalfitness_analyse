package androidx.work;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public abstract class Logger {
    private static final int MAX_PREFIXED_TAG_LENGTH = 20;
    private static final int MAX_TAG_LENGTH = 23;
    private static final String TAG_PREFIX = "WM-";
    private static final Object sLock = new Object();
    private static volatile Logger sLogger;

    public static class LogcatLogger extends Logger {
        private final int mLoggingLevel;

        public LogcatLogger(int loggingLevel) {
            super(loggingLevel);
            this.mLoggingLevel = loggingLevel;
        }

        @Override // androidx.work.Logger
        public void debug(@NonNull String tag, @NonNull String message) {
        }

        @Override // androidx.work.Logger
        public void error(@NonNull String tag, @NonNull String message) {
            if (this.mLoggingLevel <= 6) {
                Log.e(tag, message);
            }
        }

        @Override // androidx.work.Logger
        public void info(@NonNull String tag, @NonNull String message) {
        }

        @Override // androidx.work.Logger
        public void verbose(@NonNull String tag, @NonNull String message) {
        }

        @Override // androidx.work.Logger
        public void warning(@NonNull String tag, @NonNull String message) {
        }

        @Override // androidx.work.Logger
        public void debug(@NonNull String tag, @NonNull String message, @NonNull Throwable throwable) {
        }

        @Override // androidx.work.Logger
        public void info(@NonNull String tag, @NonNull String message, @NonNull Throwable throwable) {
        }

        @Override // androidx.work.Logger
        public void verbose(@NonNull String tag, @NonNull String message, @NonNull Throwable throwable) {
        }

        @Override // androidx.work.Logger
        public void warning(@NonNull String tag, @NonNull String message, @NonNull Throwable throwable) {
        }

        @Override // androidx.work.Logger
        public void error(@NonNull String tag, @NonNull String message, @NonNull Throwable throwable) {
            if (this.mLoggingLevel <= 6) {
                Log.e(tag, message, throwable);
            }
        }
    }

    public Logger(int loggingLevel) {
    }

    @NonNull
    public static Logger get() {
        Logger logger;
        synchronized (sLock) {
            try {
                if (sLogger == null) {
                    sLogger = new LogcatLogger(3);
                }
                logger = sLogger;
            } catch (Throwable th) {
                throw th;
            }
        }
        return logger;
    }

    public static void setLogger(@NonNull Logger logger) {
        synchronized (sLock) {
            sLogger = logger;
        }
    }

    @NonNull
    public static String tagWithPrefix(@NonNull String tag) {
        int length = tag.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append(TAG_PREFIX);
        int i = MAX_PREFIXED_TAG_LENGTH;
        if (length >= i) {
            sb.append(tag.substring(0, i));
        } else {
            sb.append(tag);
        }
        return sb.toString();
    }

    public abstract void debug(@NonNull String tag, @NonNull String message);

    public abstract void debug(@NonNull String tag, @NonNull String message, @NonNull Throwable throwable);

    public abstract void error(@NonNull String tag, @NonNull String message);

    public abstract void error(@NonNull String tag, @NonNull String message, @NonNull Throwable throwable);

    public abstract void info(@NonNull String tag, @NonNull String message);

    public abstract void info(@NonNull String tag, @NonNull String message, @NonNull Throwable throwable);

    public abstract void verbose(@NonNull String tag, @NonNull String message);

    public abstract void verbose(@NonNull String tag, @NonNull String message, @NonNull Throwable throwable);

    public abstract void warning(@NonNull String tag, @NonNull String message);

    public abstract void warning(@NonNull String tag, @NonNull String message, @NonNull Throwable throwable);
}
