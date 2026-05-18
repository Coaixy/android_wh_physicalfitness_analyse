package com.obs.log;

import java.lang.reflect.Method;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class LoggerBuilder {
    private static final java.util.logging.Logger ILOG = java.util.logging.Logger.getLogger(LoggerBuilder.class.getName());

    public static class GetLoggerHolder {
        static Method getLoggerClass;
        static Class<?> logManagerClass;
        static Class<?> loggerClass;

        static {
            try {
                try {
                    try {
                        logManagerClass = Class.forName("org.apache.logging.log4j.LogManager");
                        loggerClass = Class.forName("org.apache.logging.log4j.Logger");
                        getLoggerClass = logManagerClass.getMethod("getLogger", String.class);
                    } catch (ClassNotFoundException | NoSuchMethodException | SecurityException unused) {
                        Class<?> cls = Class.forName("java.util.logging.Logger");
                        loggerClass = cls;
                        getLoggerClass = cls.getMethod("getLogger", String.class);
                    }
                } catch (ClassNotFoundException | NoSuchMethodException | SecurityException unused2) {
                    Class<?> cls2 = Class.forName("org.apache.log4j.Logger");
                    loggerClass = cls2;
                    getLoggerClass = cls2.getMethod("getLogger", String.class);
                }
            } catch (ClassNotFoundException | NoSuchMethodException | SecurityException e) {
                LoggerBuilder.ILOG.warning(e.getMessage());
            }
        }
    }

    public static ILogger getLogger(String str) {
        Method method = GetLoggerHolder.getLoggerClass;
        if (method != null) {
            try {
                return new Logger(method.invoke(null, str));
            } catch (Exception e) {
                ILOG.warning(e.getMessage());
            }
        }
        return new Logger(null);
    }

    public static ILogger getLogger(Class<?> cls) {
        return getLogger(cls.getName());
    }
}
