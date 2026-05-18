package com.byazt.hv;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface m extends IInterface {
    IBinder st(int i) throws RemoteException;

    @com.byazt.od.st(st = {0, 1, 26, MediaPlayer.MEDIA_PLAYER_OPTION_COLOR_SPACE})
    public static abstract class st extends Binder implements m {

        @com.byazt.od.st(st = {0, 1, 26, 976})
        /* renamed from: com.byazt.hv.m$st$st, reason: collision with other inner class name */
        public static class C0180st implements m {
            public static m st;
            public IBinder ix;

            public C0180st(IBinder iBinder) {
                this.ix = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.ix;
            }

            @Override // com.byazt.hv.m
            public IBinder st(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.bytedance.sdk.openadsdk.core.IBinderPool");
                    obtain.writeInt(i);
                    if (!this.ix.transact(1, obtain, obtain2, 0) && st.st() != null) {
                        return st.st().st(i);
                    }
                    obtain2.readException();
                    return obtain2.readStrongBinder();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public st() {
            attachInterface(this, "com.bytedance.sdk.openadsdk.core.IBinderPool");
        }

        public static m st(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.bytedance.sdk.openadsdk.core.IBinderPool");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof m)) ? new C0180st(iBinder) : (m) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.bytedance.sdk.openadsdk.core.IBinderPool");
                return true;
            }
            parcel.enforceInterface("com.bytedance.sdk.openadsdk.core.IBinderPool");
            IBinder st = st(parcel.readInt());
            parcel2.writeNoException();
            parcel2.writeStrongBinder(st);
            return true;
        }

        public static m st() {
            return C0180st.st;
        }
    }
}
