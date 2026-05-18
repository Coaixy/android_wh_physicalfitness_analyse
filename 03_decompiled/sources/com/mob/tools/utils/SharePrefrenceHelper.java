package com.mob.tools.utils;

import android.content.Context;
import android.os.Parcelable;
import cn.fly.tools.utils.FlyPersistence;
import com.mob.tools.proguard.PublicMemberKeeper;
import com.mob.tools.utils.MobPersistence;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class SharePrefrenceHelper implements PublicMemberKeeper {

    /* renamed from: a, reason: collision with root package name */
    private final cn.fly.tools.utils.SharePrefrenceHelper f7083a;

    public SharePrefrenceHelper(Context context) {
        this.f7083a = new cn.fly.tools.utils.SharePrefrenceHelper(context);
    }

    public static boolean isMobSpFileExist(Context context, String str, int i) {
        return cn.fly.tools.utils.SharePrefrenceHelper.isMbSpFileExist(context, str, i);
    }

    public static boolean isMpfFileExist(Context context, String str, int i) {
        return cn.fly.tools.utils.SharePrefrenceHelper.isMpfFileExist(context, str, i);
    }

    public void clear() {
        this.f7083a.clear();
    }

    public Object get(String str) {
        return get(str, null);
    }

    @Deprecated
    public HashMap<String, Object> getAll() {
        return this.f7083a.getAll();
    }

    public boolean getBoolean(String str) {
        return getBoolean(str, false);
    }

    public boolean getBooleanThrowable(String str) throws MobPersistence.NoValidDataException {
        return getBooleanThrowable(str, false);
    }

    public double getDouble(String str) {
        return getDouble(str, 0.0d);
    }

    public double getDoubleThrowable(String str) throws MobPersistence.NoValidDataException {
        return getDoubleThrowable(str, 0.0d);
    }

    public int getInt(String str) {
        return getInt(str, 0);
    }

    public int getIntThrowable(String str) throws MobPersistence.NoValidDataException {
        return getIntThrowable(str, 0);
    }

    public long getLong(String str) {
        return getLong(str, 0L);
    }

    public long getLongThrowable(String str) throws MobPersistence.NoValidDataException {
        return getLongThrowable(str, 0L);
    }

    @Deprecated
    public Object getObj(String str, Object obj) {
        return this.f7083a.getObj(str, obj);
    }

    public <T extends Parcelable> T getParcel(String str, Class<T> cls) {
        return (T) getParcel(str, cls, null);
    }

    public <T extends Parcelable> T[] getParcelArray(String str, Class<T> cls) {
        return (T[]) getParcelArray(str, cls, null);
    }

    public <T extends Parcelable> T[] getParcelArrayThrowable(String str, Class<T> cls) throws MobPersistence.NoValidDataException {
        return (T[]) getParcelArrayThrowable(str, cls, null);
    }

    public <T extends Parcelable> List<T> getParcelList(String str, Class<T> cls) {
        return getParcelList(str, cls, null);
    }

    public <T extends Parcelable> List<T> getParcelListThrowable(String str, Class<T> cls) throws MobPersistence.NoValidDataException {
        return getParcelListThrowable(str, cls, null);
    }

    public <T extends Parcelable> Map<String, T> getParcelMap(String str, Class<T> cls) {
        return getParcelMap(str, cls, null);
    }

    public <T extends Parcelable> Map<String, T> getParcelMapThrowable(String str, Class<T> cls) throws MobPersistence.NoValidDataException {
        return getParcelMapThrowable(str, cls, null);
    }

    public <T extends Parcelable> T getParcelThrowable(String str, Class<T> cls) throws MobPersistence.NoValidDataException {
        return (T) getParcelThrowable(str, cls, null);
    }

    public String getString(String str) {
        return getString(str, "");
    }

    public String getStringThrowable(String str) throws MobPersistence.NoValidDataException {
        try {
            return this.f7083a.getStringThrowable(str, "");
        } catch (FlyPersistence.NoValidDataException unused) {
            throw new MobPersistence.NoValidDataException();
        }
    }

    public Object getThrowable(String str) throws MobPersistence.NoValidDataException {
        return getThrowable(str, null);
    }

    public void open(String str) {
        open(str, 0);
    }

    public void put(String str, Object obj) {
        put(str, obj, 0L);
    }

    @Deprecated
    public void putAll(HashMap<String, Object> hashMap) {
        this.f7083a.putAll(hashMap);
    }

    public void putBoolean(String str, Boolean bool) {
        putBoolean(str, bool, 0L);
    }

    public void putDouble(String str, Double d) {
        putDouble(str, d, 0L);
    }

    public void putInt(String str, Integer num) {
        putInt(str, num, 0L);
    }

    public void putLong(String str, Long l) {
        putLong(str, l, 0L);
    }

    @Deprecated
    public void putObj(String str, Object obj) {
        this.f7083a.putObj(str, obj);
    }

    public void putParcel(String str, Parcelable parcelable) {
        putParcel(str, parcelable, 0L);
    }

    public <T extends Parcelable> void putParcelArray(String str, T[] tArr) {
        putParcelArray(str, tArr, 0L);
    }

    public <T extends Parcelable> void putParcelList(String str, List<T> list) {
        putParcelList(str, list, 0L);
    }

    public <T extends Parcelable> void putParcelMap(String str, Map<String, T> map) {
        putParcelMap(str, map, 0L);
    }

    public void putString(String str, String str2) {
        putString(str, str2, 0L);
    }

    public void remove(String str) {
        this.f7083a.remove(str);
    }

    public Object get(String str, Object obj) {
        try {
            return getThrowable(str, obj);
        } catch (MobPersistence.NoValidDataException unused) {
            return obj;
        }
    }

    public boolean getBoolean(String str, boolean z) {
        return this.f7083a.getBoolean(str, z);
    }

    public boolean getBooleanThrowable(String str, boolean z) throws MobPersistence.NoValidDataException {
        try {
            return this.f7083a.getBooleanThrowable(str, z);
        } catch (FlyPersistence.NoValidDataException unused) {
            throw new MobPersistence.NoValidDataException();
        }
    }

    public double getDouble(String str, double d) {
        return this.f7083a.getDouble(str, d);
    }

    public double getDoubleThrowable(String str, double d) throws MobPersistence.NoValidDataException {
        try {
            return this.f7083a.getDoubleThrowable(str, d);
        } catch (FlyPersistence.NoValidDataException unused) {
            throw new MobPersistence.NoValidDataException();
        }
    }

    public int getInt(String str, int i) {
        return this.f7083a.getInt(str, i);
    }

    public int getIntThrowable(String str, int i) throws MobPersistence.NoValidDataException {
        try {
            return this.f7083a.getIntThrowable(str, i);
        } catch (FlyPersistence.NoValidDataException unused) {
            throw new MobPersistence.NoValidDataException();
        }
    }

    public long getLong(String str, long j) {
        return this.f7083a.getLong(str, j);
    }

    public long getLongThrowable(String str, long j) throws MobPersistence.NoValidDataException {
        try {
            return this.f7083a.getLongThrowable(str, j);
        } catch (FlyPersistence.NoValidDataException unused) {
            throw new MobPersistence.NoValidDataException();
        }
    }

    public <T extends Parcelable> T getParcel(String str, Class<T> cls, T t) {
        return (T) this.f7083a.getParcel(str, cls, t);
    }

    public <T extends Parcelable> T[] getParcelArray(String str, Class<T> cls, T[] tArr) {
        return (T[]) this.f7083a.getParcelArray(str, cls, tArr);
    }

    public <T extends Parcelable> T[] getParcelArrayThrowable(String str, Class<T> cls, T[] tArr) throws MobPersistence.NoValidDataException {
        try {
            return (T[]) this.f7083a.getParcelArrayThrowable(str, cls, tArr);
        } catch (FlyPersistence.NoValidDataException unused) {
            throw new MobPersistence.NoValidDataException();
        }
    }

    public <T extends Parcelable> List<T> getParcelList(String str, Class<T> cls, List<T> list) {
        return this.f7083a.getParcelList(str, cls, list);
    }

    public <T extends Parcelable> List<T> getParcelListThrowable(String str, Class<T> cls, List<T> list) throws MobPersistence.NoValidDataException {
        try {
            return this.f7083a.getParcelListThrowable(str, cls, list);
        } catch (FlyPersistence.NoValidDataException unused) {
            throw new MobPersistence.NoValidDataException();
        }
    }

    public <T extends Parcelable> Map<String, T> getParcelMap(String str, Class<T> cls, Map<String, T> map) {
        try {
            return getParcelMapThrowable(str, cls, map);
        } catch (MobPersistence.NoValidDataException unused) {
            return map;
        }
    }

    public <T extends Parcelable> Map<String, T> getParcelMapThrowable(String str, Class<T> cls, Map<String, T> map) throws MobPersistence.NoValidDataException {
        try {
            return this.f7083a.getParcelMapThrowable(str, cls, map);
        } catch (FlyPersistence.NoValidDataException unused) {
            throw new MobPersistence.NoValidDataException();
        }
    }

    public <T> T getParcelThrowable(String str, Class<T> cls, T t) throws MobPersistence.NoValidDataException {
        try {
            return (T) this.f7083a.getParcelThrowable(str, cls, t);
        } catch (FlyPersistence.NoValidDataException unused) {
            throw new MobPersistence.NoValidDataException();
        }
    }

    public String getString(String str, String str2) {
        return this.f7083a.getString(str, str2);
    }

    public Object getThrowable(String str, Object obj) throws MobPersistence.NoValidDataException {
        try {
            return this.f7083a.getThrowable(str, obj);
        } catch (FlyPersistence.NoValidDataException unused) {
            throw new MobPersistence.NoValidDataException();
        }
    }

    public void open(String str, int i) {
        open(str, i, null);
    }

    public void put(String str, Object obj, long j) {
        this.f7083a.put(str, obj, j);
    }

    public void putBoolean(String str, Boolean bool, long j) {
        this.f7083a.putBoolean(str, bool, j);
    }

    public void putDouble(String str, Double d, long j) {
        this.f7083a.putDouble(str, d, j);
    }

    public void putInt(String str, Integer num, long j) {
        this.f7083a.putInt(str, num, j);
    }

    public void putLong(String str, Long l, long j) {
        this.f7083a.putLong(str, l, j);
    }

    public void putParcel(String str, Parcelable parcelable, long j) {
        this.f7083a.putParcel(str, parcelable, j);
    }

    public <T extends Parcelable> void putParcelArray(String str, T[] tArr, long j) {
        this.f7083a.putParcelArray(str, tArr, j);
    }

    public <T extends Parcelable> void putParcelList(String str, List<T> list, long j) {
        this.f7083a.putParcelList(str, list, j);
    }

    public <T extends Parcelable> void putParcelMap(String str, Map<String, T> map, long j) {
        this.f7083a.putParcelMap(str, map, j);
    }

    public void putString(String str, String str2, long j) {
        this.f7083a.putString(str, str2, j);
    }

    public String getStringThrowable(String str, String str2) throws MobPersistence.NoValidDataException {
        try {
            return this.f7083a.getStringThrowable(str, str2);
        } catch (FlyPersistence.NoValidDataException unused) {
            throw new MobPersistence.NoValidDataException();
        }
    }

    public void open(String str, int i, String str2) {
        this.f7083a.open(str, i, str2);
    }
}
