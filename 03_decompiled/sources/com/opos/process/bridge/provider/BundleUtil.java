package com.opos.process.bridge.provider;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PersistableBundle;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import com.gtups.sdk.core.ErrorCode;
import com.opos.process.bridge.annotation.IBridgeTargetIdentify;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class BundleUtil {
    public static boolean checkParam(Object obj) {
        if (obj == null || (obj instanceof PersistableBundle) || (obj instanceof Size) || (obj instanceof SizeF) || (obj instanceof Integer) || (obj instanceof Map) || (obj instanceof Parcelable) || (obj instanceof Short) || (obj instanceof Long) || (obj instanceof Float) || (obj instanceof Double) || (obj instanceof Boolean) || (obj instanceof CharSequence) || (obj instanceof List) || (obj instanceof SparseArray) || (obj instanceof boolean[]) || (obj instanceof byte[]) || (obj instanceof CharSequence[]) || (obj instanceof IBinder) || (obj instanceof Parcelable[]) || (obj instanceof int[]) || (obj instanceof long[]) || (obj instanceof Byte) || (obj instanceof double[])) {
            return true;
        }
        Class<?> cls = obj.getClass();
        return (cls.isArray() && cls.getComponentType() == Object.class) || (obj instanceof Serializable);
    }

    public static boolean checkParams(Object... objArr) {
        if (objArr == null) {
            return true;
        }
        for (Object obj : objArr) {
            if (!checkParam(obj)) {
                return false;
            }
        }
        return true;
    }

    public static Object[] decodeParamsGetArgs(Bundle bundle) throws Exception {
        if (bundle.containsKey("paramsCount")) {
            return decodeParamsGetArgsV2(bundle);
        }
        if (bundle.containsKey("args")) {
            return decodeParamsGetArgsV1(bundle);
        }
        throw new Exception("invalid bundle data");
    }

    private static Object[] decodeParamsGetArgsV1(Bundle bundle) throws Exception {
        byte[] byteArray = bundle.getByteArray("args");
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(byteArray, 0, byteArray.length);
        obtain.setDataPosition(0);
        Object[] readArray = obtain.readArray(BundleUtil.class.getClassLoader());
        obtain.recycle();
        if (readArray.length % 3 != 0) {
            throw new Exception("args length error");
        }
        Object[] objArr = new Object[readArray.length / 3];
        for (int i = 0; i < readArray.length; i += 3) {
            int i2 = i / 3;
            if (((Integer) readArray[i]).intValue() != i2) {
                throw new Exception("args index error");
            }
            if (((Integer) readArray[i + 1]).intValue() == 1) {
                objArr[i2] = bundle.getBinder((String) readArray[i + 2]);
            } else {
                objArr[i2] = readArray[i + 2];
            }
        }
        return objArr;
    }

    private static Object[] decodeParamsGetArgsV2(Bundle bundle) throws Exception {
        int i = bundle.getInt("paramsCount");
        if (i <= 0) {
            return new Object[0];
        }
        Object[] objArr = new Object[i];
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = bundle.get("params" + i2);
        }
        return objArr;
    }

    public static IBridgeTargetIdentify decodeParamsGetIdentify(Bundle bundle) {
        if (bundle.containsKey("targetIdentifyV2")) {
            return (IBridgeTargetIdentify) bundle.getParcelable("targetIdentifyV2");
        }
        if (bundle.containsKey("targetIdentify")) {
            return decodeParamsGetIdentifyV1(bundle);
        }
        return null;
    }

    private static IBridgeTargetIdentify decodeParamsGetIdentifyV1(Bundle bundle) {
        byte[] byteArray = bundle.getByteArray("targetIdentify");
        if (byteArray == null || byteArray.length <= 0) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(byteArray, 0, byteArray.length);
        obtain.setDataPosition(0);
        IBridgeTargetIdentify iBridgeTargetIdentify = (IBridgeTargetIdentify) obtain.readParcelable(BundleUtil.class.getClassLoader());
        obtain.recycle();
        return iBridgeTargetIdentify;
    }

    public static int decodeParamsGetMethodId(Bundle bundle) {
        return bundle.getInt("methodId");
    }

    public static String decodeParamsGetTargetClass(Bundle bundle) {
        return bundle.getString("targetClass");
    }

    public static Bundle encodeParams(String str, IBridgeTargetIdentify iBridgeTargetIdentify, int i, Object... objArr) {
        Bundle encodeParamsV1 = encodeParamsV1(str, iBridgeTargetIdentify, i, objArr);
        Bundle encodeParamsV2 = encodeParamsV2(str, iBridgeTargetIdentify, i, objArr);
        encodeParamsV2.putAll(encodeParamsV1);
        return encodeParamsV2;
    }

    private static Bundle encodeParamsV1(String str, IBridgeTargetIdentify iBridgeTargetIdentify, int i, Object... objArr) {
        Bundle bundle = new Bundle();
        bundle.setClassLoader(BundleUtil.class.getClassLoader());
        bundle.putString("targetClass", str);
        if (iBridgeTargetIdentify != null) {
            Parcel obtain = Parcel.obtain();
            obtain.writeParcelable(iBridgeTargetIdentify, 0);
            bundle.putByteArray("targetIdentify", obtain.marshall());
            obtain.recycle();
        }
        bundle.putInt("methodId", i);
        if (objArr != null) {
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            for (int i3 = 0; i3 < objArr.length; i3++) {
                if (objArr[i3] instanceof IBinder) {
                    arrayList.add(Integer.valueOf(i3));
                    arrayList.add(1);
                    String str2 = "args_i_binder" + i2;
                    arrayList.add(str2);
                    bundle.putBinder(str2, (IBinder) objArr[i3]);
                    i2++;
                } else {
                    arrayList.add(Integer.valueOf(i3));
                    arrayList.add(0);
                    arrayList.add(objArr[i3]);
                }
            }
            Parcel obtain2 = Parcel.obtain();
            obtain2.writeArray(arrayList.toArray());
            bundle.putByteArray("args", obtain2.marshall());
            obtain2.recycle();
        }
        return bundle;
    }

    private static Bundle encodeParamsV2(String str, IBridgeTargetIdentify iBridgeTargetIdentify, int i, Object... objArr) {
        String str2;
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        bundle2.setClassLoader(BundleUtil.class.getClassLoader());
        bundle2.putString("targetClass", str);
        if (iBridgeTargetIdentify != null) {
            bundle2.putParcelable("targetIdentifyV2", iBridgeTargetIdentify);
        }
        bundle2.putInt("methodId", i);
        if (objArr != null) {
            bundle2.putInt("paramsCount", objArr.length);
            for (int i2 = 0; i2 < objArr.length; i2++) {
                Object obj = objArr[i2];
                if (obj == null) {
                    str2 = "params" + i2;
                    bundle = null;
                } else if (obj instanceof Bundle) {
                    str2 = "params" + i2;
                    bundle = (Bundle) objArr[i2];
                } else {
                    if (obj instanceof IBinder) {
                        bundle2.putBinder("params" + i2, (IBinder) objArr[i2]);
                    } else if (obj instanceof Boolean) {
                        bundle2.putBoolean("params" + i2, ((Boolean) objArr[i2]).booleanValue());
                    } else if (obj instanceof boolean[]) {
                        bundle2.putBooleanArray("params" + i2, (boolean[]) objArr[i2]);
                    } else if (obj instanceof Byte) {
                        bundle2.putByte("params" + i2, ((Byte) objArr[i2]).byteValue());
                    } else if (obj instanceof byte[]) {
                        bundle2.putByteArray("params" + i2, (byte[]) objArr[i2]);
                    } else if (obj instanceof Character) {
                        bundle2.putChar("params" + i2, ((Character) objArr[i2]).charValue());
                    } else if (obj instanceof char[]) {
                        bundle2.putCharArray("params" + i2, (char[]) objArr[i2]);
                    } else if (obj instanceof CharSequence) {
                        bundle2.putCharSequence("params" + i2, (CharSequence) objArr[i2]);
                    } else if (obj instanceof CharSequence[]) {
                        bundle2.putCharSequenceArray("params" + i2, (CharSequence[]) objArr[i2]);
                    } else if ((obj instanceof ArrayList) && (((ArrayList) obj).get(0) instanceof CharSequence)) {
                        bundle2.putCharSequenceArrayList("params" + i2, (ArrayList) objArr[i2]);
                    } else {
                        Object obj2 = objArr[i2];
                        if (obj2 instanceof Double) {
                            bundle2.putDouble("params" + i2, ((Double) objArr[i2]).doubleValue());
                        } else if (obj2 instanceof double[]) {
                            bundle2.putDoubleArray("params" + i2, (double[]) objArr[i2]);
                        } else if (obj2 instanceof Float) {
                            bundle2.putFloat("params" + i2, ((Float) objArr[i2]).floatValue());
                        } else if (obj2 instanceof float[]) {
                            bundle2.putFloatArray("params" + i2, (float[]) objArr[i2]);
                        } else if (obj2 instanceof Integer) {
                            bundle2.putInt("params" + i2, ((Integer) objArr[i2]).intValue());
                        } else if (obj2 instanceof int[]) {
                            bundle2.putIntArray("params" + i2, (int[]) objArr[i2]);
                        } else if ((obj2 instanceof ArrayList) && (((ArrayList) obj2).get(0) instanceof Integer)) {
                            bundle2.putIntegerArrayList("params" + i2, (ArrayList) objArr[i2]);
                        } else {
                            Object obj3 = objArr[i2];
                            if (obj3 instanceof Long) {
                                bundle2.putLong("params" + i2, ((Long) objArr[i2]).longValue());
                            } else if (obj3 instanceof long[]) {
                                bundle2.putLongArray("params" + i2, (long[]) objArr[i2]);
                            } else if (obj3 instanceof Short) {
                                bundle2.putShort("params" + i2, ((Short) objArr[i2]).shortValue());
                            } else if (obj3 instanceof short[]) {
                                bundle2.putShortArray("params" + i2, (short[]) objArr[i2]);
                            } else if (obj3 instanceof String) {
                                bundle2.putString("params" + i2, (String) objArr[i2]);
                            } else if (obj3 instanceof String[]) {
                                bundle2.putStringArray("params" + i2, (String[]) objArr[i2]);
                            } else if ((obj3 instanceof ArrayList) && (((ArrayList) obj3).get(0) instanceof String)) {
                                bundle2.putStringArrayList("params" + i2, (ArrayList) objArr[i2]);
                            } else {
                                Object obj4 = objArr[i2];
                                if (obj4 instanceof Size) {
                                    bundle2.putSize("params" + i2, (Size) objArr[i2]);
                                } else if (obj4 instanceof SizeF) {
                                    bundle2.putSizeF("params" + i2, (SizeF) objArr[i2]);
                                } else if (obj4 instanceof Parcelable) {
                                    bundle2.putParcelable("params" + i2, (Parcelable) objArr[i2]);
                                } else if (obj4 instanceof Parcelable[]) {
                                    bundle2.putParcelableArray("params" + i2, (Parcelable[]) objArr[i2]);
                                } else if ((obj4 instanceof ArrayList) && (((ArrayList) obj4).get(0) instanceof Parcelable)) {
                                    bundle2.putParcelableArrayList("params" + i2, (ArrayList) objArr[i2]);
                                } else {
                                    Object obj5 = objArr[i2];
                                    if ((obj5 instanceof SparseArray) && (((SparseArray) obj5).get(0) instanceof Parcelable)) {
                                        bundle2.putSparseParcelableArray("params" + i2, (SparseArray) objArr[i2]);
                                    } else if (objArr[i2] instanceof Serializable) {
                                        bundle2.putSerializable("params" + i2, (Serializable) objArr[i2]);
                                    } else {
                                        ProcessBridgeLog.e("EncodeParams", "Encode error:" + objArr[i2]);
                                    }
                                }
                            }
                        }
                    }
                }
                bundle2.putBundle(str2, bundle);
            }
        }
        return bundle2;
    }

    public static Bundle makeBundle(int i, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt(ErrorCode.RESULT_CODE, i);
        bundle.putString("resultMsg", str);
        return bundle;
    }

    public static Bundle makeExceptionBundle(Exception exc) {
        Bundle bundle = new Bundle();
        bundle.putInt(ErrorCode.RESULT_CODE, 101008);
        bundle.putSerializable("resultException", exc);
        return bundle;
    }

    public static Bundle makeInterceptorResultBundle(int i, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt(ErrorCode.RESULT_CODE, 103000);
        bundle.putInt("interceptorCode", i);
        bundle.putString("interceptorMsg", str);
        return bundle;
    }

    private static boolean packageArray(Bundle bundle, Object obj, Class<?> cls) {
        Class<?> componentType = cls.getComponentType();
        if (componentType == null) {
            return false;
        }
        if (componentType.equals(Boolean.TYPE)) {
            bundle.putBooleanArray("resultData", (boolean[]) obj);
            return true;
        }
        if (componentType.equals(Character.class)) {
            bundle.putCharArray("resultData", (char[]) obj);
            return true;
        }
        if (componentType.equals(Integer.TYPE)) {
            bundle.putIntArray("resultData", (int[]) obj);
            return true;
        }
        if (componentType.equals(Short.TYPE)) {
            bundle.putShortArray("resultData", (short[]) obj);
            return true;
        }
        if (componentType.equals(Long.TYPE)) {
            bundle.putLongArray("resultData", (long[]) obj);
            return true;
        }
        if (componentType.equals(Float.TYPE)) {
            bundle.putFloatArray("resultData", (float[]) obj);
            return true;
        }
        if (componentType.equals(Double.TYPE)) {
            bundle.putDoubleArray("resultData", (double[]) obj);
            return true;
        }
        if (componentType.equals(Byte.TYPE)) {
            bundle.putByteArray("resultData", (byte[]) obj);
            return true;
        }
        if (componentType.equals(String.class)) {
            bundle.putStringArray("resultData", (String[]) obj);
            return true;
        }
        if (CharSequence.class.isAssignableFrom(componentType)) {
            bundle.putCharSequenceArray("resultData", (CharSequence[]) obj);
            return true;
        }
        if (!Parcelable.class.isAssignableFrom(componentType)) {
            return false;
        }
        bundle.putParcelableArray("resultData", (Parcelable[]) obj);
        return true;
    }

    public static Bundle packageBundle(Object obj, Class<?> cls) {
        String str;
        Bundle bundle = new Bundle();
        try {
            bundle.putInt(ErrorCode.RESULT_CODE, 0);
            if (cls.equals(Void.TYPE)) {
                return bundle;
            }
            if (cls.equals(Boolean.TYPE)) {
                bundle.putBoolean("resultData", ((Boolean) obj).booleanValue());
                return bundle;
            }
            if (cls.equals(Character.TYPE)) {
                bundle.putChar("resultData", ((Character) obj).charValue());
                return bundle;
            }
            if (cls.equals(Byte.TYPE)) {
                bundle.putByte("resultData", ((Byte) obj).byteValue());
                return bundle;
            }
            if (cls.equals(Short.TYPE)) {
                bundle.putShort("resultData", ((Short) obj).shortValue());
                return bundle;
            }
            if (cls.equals(Integer.TYPE)) {
                bundle.putInt("resultData", ((Integer) obj).intValue());
                return bundle;
            }
            if (cls.equals(Float.TYPE)) {
                bundle.putFloat("resultData", ((Float) obj).floatValue());
                return bundle;
            }
            if (cls.equals(Long.TYPE)) {
                bundle.putLong("resultData", ((Long) obj).longValue());
                return bundle;
            }
            if (cls.equals(Double.TYPE)) {
                bundle.putDouble("resultData", ((Double) obj).doubleValue());
                return bundle;
            }
            if (cls.equals(String.class)) {
                bundle.putString("resultData", (String) obj);
                return bundle;
            }
            if (cls.equals(Bundle.class)) {
                bundle.putBundle("resultData", (Bundle) obj);
                return bundle;
            }
            if (CharSequence.class.isAssignableFrom(cls)) {
                bundle.putCharSequence("resultData", (CharSequence) obj);
                return bundle;
            }
            if (Array.class.isAssignableFrom(cls)) {
                if (packageArray(bundle, obj, cls)) {
                    return bundle;
                }
                str = "unsupported Array component type";
            } else if (SparseArray.class.isAssignableFrom(cls)) {
                if (cls.getComponentType() != null && Parcelable.class.isAssignableFrom(cls.getComponentType())) {
                    bundle.putSparseParcelableArray("resultData", (SparseArray) obj);
                    return bundle;
                }
                str = "unsupported SparseArray type";
            } else {
                if (Serializable.class.isAssignableFrom(cls)) {
                    bundle.putSerializable("resultData", (Serializable) obj);
                    return bundle;
                }
                if (Parcelable.class.isAssignableFrom(cls)) {
                    bundle.putParcelable("resultData", (Parcelable) obj);
                    return bundle;
                }
                if (IBinder.class.isAssignableFrom(cls)) {
                    bundle.putBinder("resultData", (IBinder) obj);
                    return bundle;
                }
                if (cls.equals(Size.class)) {
                    bundle.putSize("resultData", (Size) obj);
                    return bundle;
                }
                if (cls.equals(SizeF.class)) {
                    bundle.putSizeF("resultData", (SizeF) obj);
                    return bundle;
                }
                str = "unsupported type";
            }
            return makeBundle(101009, str);
        } catch (Exception e) {
            return makeBundle(101009, e.getMessage());
        }
    }
}
