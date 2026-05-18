package com.yfanads.android.libs.utils;

import com.alibaba.idst.nui.FileUtil;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class ReflectUtils {

    public static class ReflectException extends Exception {
        private static final long serialVersionUID = -2504804697196582566L;

        public ReflectException() {
        }

        public ReflectException(String str) {
            super(str);
        }

        public ReflectException(String str, String str2) {
            super(str + "错误位置：" + str2);
        }

        public ReflectException(String str, String str2, Throwable th) {
            super(str + "错误位置：" + str2, th);
        }

        public ReflectException(String str, Throwable th) {
            super(str, th);
        }

        public ReflectException(Throwable th) {
            super(th);
        }
    }

    private static String getMethodName(String str) {
        return str.substring(0, str.indexOf(40));
    }

    private static boolean isMethod(String str) {
        return str.contains("(") && str.endsWith(")");
    }

    public static Object reflect(Object obj, String str) {
        return reflect(obj, str, (Object[]) null);
    }

    private static Field reflectField(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Class<? super Object> superclass = cls.getSuperclass();
            if (superclass != null) {
                return reflectField(superclass, str);
            }
            throw e;
        }
    }

    private static Method reflectMethod(Class<?> cls, String str, Class<?>... clsArr) {
        try {
            return cls.getDeclaredMethod(str, clsArr);
        } catch (NoSuchMethodException e) {
            Class<? super Object> superclass = cls.getSuperclass();
            if (superclass != null) {
                return reflectMethod(superclass, str, new Class[0]);
            }
            throw e;
        }
    }

    private static Object reflect(Object obj, String str, Object obj2) {
        str.substring(str.lastIndexOf(46));
        return str.contains("%") ? reflect(obj, str, new Object[]{obj2}) : reflect(obj, str, null, null, obj2);
    }

    private static Object reflect(Object obj, String str, Object[] objArr) {
        Class[] clsArr;
        if (objArr != null) {
            int length = objArr.length;
            clsArr = new Class[length];
            for (int i = 0; i < length; i++) {
                clsArr[i] = objArr[i].getClass();
            }
        } else {
            clsArr = null;
        }
        return reflect(obj, str, objArr, clsArr);
    }

    private static Object reflect(Object obj, String str, Object[] objArr, Object obj2) {
        Class[] clsArr;
        String trim = str.trim();
        if (objArr != null) {
            int length = objArr.length;
            Class[] clsArr2 = new Class[length];
            for (int i = 0; i < length; i++) {
                clsArr2[i] = objArr[i].getClass();
            }
            clsArr = clsArr2;
        } else {
            clsArr = null;
        }
        return reflect(obj, trim, objArr, clsArr, obj2, true);
    }

    private static Object reflect(Object obj, String str, Object[] objArr, Class[] clsArr) {
        return reflect(obj, str, objArr, clsArr, null, false);
    }

    private static Object reflect(Object obj, String str, Object[] objArr, Class[] clsArr, Object obj2) {
        return reflect(obj, str, objArr, clsArr, obj2, true);
    }

    private static Object reflect(Object obj, String str, Object[] objArr, Class[] clsArr, Object obj2, boolean z) {
        int indexOf;
        Class<?> cls;
        Object[] objArr2;
        String str2;
        String str3;
        String str4;
        Class[] clsArr2;
        StringBuilder sb;
        String str5;
        String str6 = str;
        if (str6.startsWith(FileUtil.FILE_EXTENSION_SEPARATOR)) {
            str6 = str6.substring(1, str.length());
        }
        if (obj == null) {
            int indexOf2 = str6.indexOf(35);
            if (indexOf2 == -1) {
                indexOf2 = str6.indexOf(46, str6.lastIndexOf("$"));
            }
            if (indexOf2 == -1) {
                throw new ReflectException("处理静态类必须用#符号分割目标类，例如：android.app.ActivityThread#currentApplication()，或者使用$表示静态内部类，例如：com.abc$def.ghi。", str6);
            }
            String substring = str6.substring(0, indexOf2);
            try {
                cls = Class.forName(substring);
                str6 = str6.substring(indexOf2 + 1, str6.length());
                indexOf = str6.indexOf(46);
            } catch (ClassNotFoundException e) {
                throw new ReflectException("无法找到类：" + substring + "。", str6, e);
            }
        } else {
            indexOf = str6.indexOf(46);
            cls = obj.getClass();
        }
        String str7 = str6;
        String substring2 = str6.substring(indexOf + 1, str6.length());
        String substring3 = indexOf == -1 ? str7 : str7.substring(0, indexOf);
        String str8 = "无法在类：";
        if (isMethod(substring3)) {
            String methodName = getMethodName(substring3);
            int indexOf3 = substring3.indexOf(40) + 1;
            int indexOf4 = substring3.indexOf(41);
            if (indexOf3 == indexOf4) {
                clsArr2 = null;
                str3 = substring2;
                objArr2 = null;
                str2 = "类：";
                str4 = "无法在类：";
            } else {
                String[] split = substring3.substring(indexOf3, indexOf4).split(",");
                Class[] clsArr3 = new Class[split.length];
                objArr2 = new Object[split.length];
                if (objArr == null) {
                    throw new ReflectException("检测到方法：" + methodName + "包含参数，但实际指定的参数为null。", str7);
                }
                str2 = "类：";
                if (objArr.length < split.length) {
                    throw new ReflectException("检测到方法：" + methodName + "包含" + split.length + "个参数，但实际指定的参数长度不够：" + objArr.length + "。", str7);
                }
                if (clsArr == null) {
                    throw new ReflectException("检测到方法：" + methodName + "包含参数，但实际指定的参数类型为null。", str7);
                }
                if (clsArr.length < split.length) {
                    throw new ReflectException("检测到方法：" + methodName + "包含" + split.length + "个参数，但实际指定的参数类型长度不够：" + objArr.length + "。", str7);
                }
                int i = 0;
                while (i < split.length) {
                    int indexOf5 = split[i].indexOf(37);
                    String str9 = "(";
                    String str10 = substring2;
                    String str11 = str8;
                    for (int i2 = 0; i2 < split.length; i2++) {
                        if (i2 != 0) {
                            sb = new StringBuilder();
                            sb.append(str9);
                            str5 = ",%";
                        } else {
                            sb = new StringBuilder();
                            sb.append(str9);
                            str5 = "%";
                        }
                        sb.append(str5);
                        sb.append(i2 + 1);
                        str9 = sb.toString();
                    }
                    String str12 = str9 + ")";
                    if (indexOf5 == -1) {
                        throw new ReflectException("参数必须用%定义，参考写法：" + methodName + str12 + "。", str7);
                    }
                    String str13 = split[i];
                    String substring4 = str13.substring(indexOf5 + 1, str13.length());
                    try {
                        int parseInt = Integer.parseInt(substring4);
                        clsArr3[i] = clsArr[parseInt];
                        objArr2[i] = objArr[parseInt];
                        i++;
                        str8 = str11;
                        substring2 = str10;
                    } catch (NumberFormatException unused) {
                        throw new ReflectException("参数解析错误，" + substring4 + "无法转换为数字，参考写法：" + methodName + str12 + "。", str7);
                    }
                }
                str3 = substring2;
                str4 = str8;
                clsArr2 = clsArr3;
            }
            try {
                Method reflectMethod = reflectMethod(cls, methodName, clsArr2);
                if (!reflectMethod.isAccessible()) {
                    reflectMethod.setAccessible(true);
                }
                Object invoke = reflectMethod.invoke(obj, objArr2);
                return indexOf == -1 ? invoke : reflect(invoke, str3, objArr, clsArr, obj2, z);
            } catch (IllegalAccessException e2) {
                throw new ReflectException(str2 + cls + "参数类型为" + Arrays.toString(clsArr2) + "的方法：" + methodName + "，调用异常的方法，", str7, e2);
            } catch (NoSuchMethodException unused2) {
                throw new ReflectException(str4 + cls + "及其父类，找到方法：" + methodName + "。", str7);
            } catch (InvocationTargetException unused3) {
                throw new ReflectException("在类：" + cls + "执行方法：" + methodName + "发生异常。", str7);
            }
        }
        try {
            Field reflectField = reflectField(cls, substring3);
            if (!reflectField.isAccessible()) {
                reflectField.setAccessible(true);
            }
            try {
                Object obj3 = reflectField.get(obj);
                if (indexOf != -1) {
                    return reflect(obj3, substring2, objArr, clsArr, obj2, z);
                }
                if (z) {
                    reflectField.set(obj, obj2);
                }
                return obj3;
            } catch (IllegalAccessException e3) {
                throw new ReflectException("类：" + cls + "的属性：" + substring3 + "反射异常。", str7, e3);
            }
        } catch (NoSuchFieldException unused4) {
            throw new ReflectException("无法在类：" + cls + "及其父类，找到属性：" + substring3, str7);
        }
    }
}
