package net.sqlcipher;

import android.database.CharArrayBuffer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public abstract class AbstractWindowedCursor extends AbstractCursor {
    protected CursorWindow mWindow;

    @Override // net.sqlcipher.AbstractCursor
    public void checkPosition() {
        super.checkPosition();
        if (this.mWindow == null) {
            throw new StaleDataException("Access closed cursor");
        }
    }

    @Override // net.sqlcipher.AbstractCursor, android.database.Cursor
    public void copyStringToBuffer(int i, CharArrayBuffer charArrayBuffer) {
        checkPosition();
        synchronized (this.mUpdatedRows) {
            try {
                if (isFieldUpdated(i)) {
                    super.copyStringToBuffer(i, charArrayBuffer);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.mWindow.copyStringToBuffer(this.mPos, i, charArrayBuffer);
    }

    @Override // net.sqlcipher.AbstractCursor, android.database.Cursor
    public byte[] getBlob(int i) {
        checkPosition();
        synchronized (this.mUpdatedRows) {
            try {
                if (!isFieldUpdated(i)) {
                    return this.mWindow.getBlob(this.mPos, i);
                }
                return (byte[]) getUpdatedField(i);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // net.sqlcipher.AbstractCursor, android.database.Cursor
    public double getDouble(int i) {
        checkPosition();
        synchronized (this.mUpdatedRows) {
            try {
                if (!isFieldUpdated(i)) {
                    return this.mWindow.getDouble(this.mPos, i);
                }
                return ((Number) getUpdatedField(i)).doubleValue();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // net.sqlcipher.AbstractCursor, android.database.Cursor
    public float getFloat(int i) {
        checkPosition();
        synchronized (this.mUpdatedRows) {
            try {
                if (!isFieldUpdated(i)) {
                    return this.mWindow.getFloat(this.mPos, i);
                }
                return ((Number) getUpdatedField(i)).floatValue();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // net.sqlcipher.AbstractCursor, android.database.Cursor
    public int getInt(int i) {
        checkPosition();
        synchronized (this.mUpdatedRows) {
            try {
                if (!isFieldUpdated(i)) {
                    return this.mWindow.getInt(this.mPos, i);
                }
                return ((Number) getUpdatedField(i)).intValue();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // net.sqlcipher.AbstractCursor, android.database.Cursor
    public long getLong(int i) {
        checkPosition();
        synchronized (this.mUpdatedRows) {
            try {
                if (!isFieldUpdated(i)) {
                    return this.mWindow.getLong(this.mPos, i);
                }
                return ((Number) getUpdatedField(i)).longValue();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // net.sqlcipher.AbstractCursor, android.database.Cursor
    public short getShort(int i) {
        checkPosition();
        synchronized (this.mUpdatedRows) {
            try {
                if (!isFieldUpdated(i)) {
                    return this.mWindow.getShort(this.mPos, i);
                }
                return ((Number) getUpdatedField(i)).shortValue();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // net.sqlcipher.AbstractCursor, android.database.Cursor
    public String getString(int i) {
        checkPosition();
        synchronized (this.mUpdatedRows) {
            try {
                if (!isFieldUpdated(i)) {
                    return this.mWindow.getString(this.mPos, i);
                }
                return (String) getUpdatedField(i);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // net.sqlcipher.AbstractCursor, android.database.Cursor, net.sqlcipher.Cursor
    public int getType(int i) {
        checkPosition();
        return this.mWindow.getType(this.mPos, i);
    }

    public boolean hasWindow() {
        return this.mWindow != null;
    }

    public boolean isBlob(int i) {
        boolean z;
        checkPosition();
        synchronized (this.mUpdatedRows) {
            try {
                if (!isFieldUpdated(i)) {
                    return this.mWindow.isBlob(this.mPos, i);
                }
                Object updatedField = getUpdatedField(i);
                if (updatedField != null && !(updatedField instanceof byte[])) {
                    z = false;
                    return z;
                }
                z = true;
                return z;
            } finally {
            }
        }
    }

    public boolean isFloat(int i) {
        boolean z;
        checkPosition();
        synchronized (this.mUpdatedRows) {
            try {
                if (!isFieldUpdated(i)) {
                    return this.mWindow.isFloat(this.mPos, i);
                }
                Object updatedField = getUpdatedField(i);
                if (updatedField == null || (!(updatedField instanceof Float) && !(updatedField instanceof Double))) {
                    z = false;
                    return z;
                }
                z = true;
                return z;
            } finally {
            }
        }
    }

    public boolean isLong(int i) {
        boolean z;
        checkPosition();
        synchronized (this.mUpdatedRows) {
            try {
                if (!isFieldUpdated(i)) {
                    return this.mWindow.isLong(this.mPos, i);
                }
                Object updatedField = getUpdatedField(i);
                if (updatedField == null || (!(updatedField instanceof Integer) && !(updatedField instanceof Long))) {
                    z = false;
                    return z;
                }
                z = true;
                return z;
            } finally {
            }
        }
    }

    @Override // net.sqlcipher.AbstractCursor, android.database.Cursor
    public boolean isNull(int i) {
        checkPosition();
        synchronized (this.mUpdatedRows) {
            try {
                if (isFieldUpdated(i)) {
                    return getUpdatedField(i) == null;
                }
                return this.mWindow.isNull(this.mPos, i);
            } finally {
            }
        }
    }

    public boolean isString(int i) {
        boolean z;
        checkPosition();
        synchronized (this.mUpdatedRows) {
            try {
                if (!isFieldUpdated(i)) {
                    return this.mWindow.isString(this.mPos, i);
                }
                Object updatedField = getUpdatedField(i);
                if (updatedField != null && !(updatedField instanceof String)) {
                    z = false;
                    return z;
                }
                z = true;
                return z;
            } finally {
            }
        }
    }

    public void setWindow(CursorWindow cursorWindow) {
        CursorWindow cursorWindow2 = this.mWindow;
        if (cursorWindow2 != null) {
            cursorWindow2.close();
        }
        this.mWindow = cursorWindow;
    }

    @Override // net.sqlcipher.AbstractCursor, android.database.CrossProcessCursor
    public CursorWindow getWindow() {
        return this.mWindow;
    }
}
