package com.obs.services.internal.utils;

import com.obs.log.ILogger;
import com.obs.log.LoggerBuilder;
import com.obs.services.internal.ServiceException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class ReflectUtils {
    private static final ILogger ILOG = LoggerBuilder.getLogger((Class<?>) ReflectUtils.class);
    private static Class<?> androidBase64Class;
    private static Class<?> jdkBase64DecoderClass;
    private static Class<?> jdkBase64EncoderClass;
    private static Object jdkNewDecoder;
    private static Object jdkNewEncoder;

    static {
        try {
            androidBase64Class = Class.forName("android.util.Base64");
        } catch (ClassNotFoundException e) {
            ILogger iLogger = ILOG;
            if (iLogger.isTraceEnabled()) {
                iLogger.trace("class not found.", e);
            }
        }
        try {
            Class<?> cls = Class.forName("java.util.Base64");
            jdkNewEncoder = cls.getMethod("getEncoder", null).invoke(null, null);
            jdkNewDecoder = cls.getMethod("getDecoder", null).invoke(null, null);
        } catch (ClassNotFoundException e2) {
            ILogger iLogger2 = ILOG;
            if (iLogger2.isTraceEnabled()) {
                iLogger2.trace("class not found exception.", e2);
            }
        } catch (IllegalAccessException e3) {
            ILOG.warn("illegal access exception.", e3);
        } catch (IllegalArgumentException e4) {
            ILOG.warn("illegal argument exception.", e4);
        } catch (NoSuchMethodException e5) {
            ILOG.warn("nosuch method exception.", e5);
        } catch (SecurityException e6) {
            ILOG.warn("security exception.", e6);
        } catch (InvocationTargetException e7) {
            ILOG.warn("invocation target exception.", e7);
        }
        try {
            jdkBase64EncoderClass = Class.forName("sun.misc.BASE64Encoder");
        } catch (ClassNotFoundException e8) {
            ILogger iLogger3 = ILOG;
            if (iLogger3.isTraceEnabled()) {
                iLogger3.trace("class not found exception.", e8);
            }
        }
        try {
            jdkBase64DecoderClass = Class.forName("sun.misc.BASE64Decoder");
        } catch (ClassNotFoundException e9) {
            ILogger iLogger4 = ILOG;
            if (iLogger4.isTraceEnabled()) {
                iLogger4.trace("class not found exception.", e9);
            }
        }
    }

    public static byte[] fromBase64(String str) throws UnsupportedEncodingException {
        Class<?> cls = androidBase64Class;
        if (cls != null) {
            try {
                return (byte[]) cls.getMethod("decode", byte[].class, Integer.TYPE).invoke(null, str.getBytes(StandardCharsets.UTF_8), 2);
            } catch (Exception e) {
                throw new ServiceException(e);
            }
        }
        Object obj = jdkNewDecoder;
        if (obj != null) {
            try {
                return (byte[]) obj.getClass().getMethod("decode", byte[].class).invoke(jdkNewDecoder, str.getBytes(StandardCharsets.UTF_8));
            } catch (Exception e2) {
                throw new ServiceException(e2);
            }
        }
        Class<?> cls2 = jdkBase64DecoderClass;
        if (cls2 == null) {
            throw new ServiceException("Failed to find a base64 decoder");
        }
        try {
            return (byte[]) cls2.getMethod("decodeBuffer", String.class).invoke(jdkBase64DecoderClass.getConstructor(null).newInstance(null), str);
        } catch (Exception e3) {
            throw new ServiceException(e3);
        }
    }

    public static String toBase64(byte[] bArr) {
        Class<?> cls = androidBase64Class;
        if (cls != null) {
            try {
                return new String((byte[]) cls.getMethod("encode", byte[].class, Integer.TYPE).invoke(null, bArr, 2), Charset.defaultCharset());
            } catch (Exception e) {
                throw new ServiceException(e);
            }
        }
        Object obj = jdkNewEncoder;
        if (obj != null) {
            try {
                return new String((byte[]) obj.getClass().getMethod("encode", byte[].class).invoke(jdkNewEncoder, bArr), StandardCharsets.UTF_8).replaceAll("\\s", "");
            } catch (Exception e2) {
                throw new ServiceException(e2);
            }
        }
        Class<?> cls2 = jdkBase64EncoderClass;
        if (cls2 == null) {
            throw new ServiceException("Failed to find a base64 encoder");
        }
        try {
            return ((String) cls2.getMethod("encode", byte[].class).invoke(jdkBase64EncoderClass.getConstructor(null).newInstance(null), bArr)).replaceAll("\\s", "");
        } catch (Exception e3) {
            throw new ServiceException(e3);
        }
    }
}
