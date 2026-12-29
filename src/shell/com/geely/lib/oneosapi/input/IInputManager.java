package com.geely.lib.oneosapi.input;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface IInputManager extends IInterface {
    public static final String DESCRIPTOR = "com.geely.lib.oneosapi.input.IInputManager";

    public static class Default implements IInputManager {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.geely.lib.oneosapi.input.IInputManager
        public int getControlIndex() throws RemoteException {
            return 0;
        }

        @Override // com.geely.lib.oneosapi.input.IInputManager
        public boolean interceptKeyCode(int i, String str) throws RemoteException {
            return false;
        }

        @Override // com.geely.lib.oneosapi.input.IInputManager
        public void registerListener(IInputListener iInputListener, String str, int[] iArr) throws RemoteException {
        }

        @Override // com.geely.lib.oneosapi.input.IInputManager
        public boolean releaseKeyCode(int i, String str) throws RemoteException {
            return false;
        }

        @Override // com.geely.lib.oneosapi.input.IInputManager
        public void unregisterListener(IInputListener iInputListener, String str) throws RemoteException {
        }
    }

    int getControlIndex() throws RemoteException;

    boolean interceptKeyCode(int i, String str) throws RemoteException;

    void registerListener(IInputListener iInputListener, String str, int[] iArr) throws RemoteException;

    boolean releaseKeyCode(int i, String str) throws RemoteException;

    void unregisterListener(IInputListener iInputListener, String str) throws RemoteException;

    public static abstract class Stub extends Binder implements IInputManager {
        static final int TRANSACTION_getControlIndex = 5;
        static final int TRANSACTION_interceptKeyCode = 1;
        static final int TRANSACTION_registerListener = 3;
        static final int TRANSACTION_releaseKeyCode = 2;
        static final int TRANSACTION_unregisterListener = 4;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IInputManager.DESCRIPTOR);
        }

        public static IInputManager asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IInputManager.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IInputManager)) {
                return (IInputManager) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IInputManager.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IInputManager.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                boolean zInterceptKeyCode = interceptKeyCode(parcel.readInt(), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(zInterceptKeyCode ? 1 : 0);
            } else if (i == 2) {
                boolean zReleaseKeyCode = releaseKeyCode(parcel.readInt(), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(zReleaseKeyCode ? 1 : 0);
            } else if (i == 3) {
                registerListener(IInputListener.Stub.asInterface(parcel.readStrongBinder()), parcel.readString(), parcel.createIntArray());
                parcel2.writeNoException();
            } else if (i == 4) {
                unregisterListener(IInputListener.Stub.asInterface(parcel.readStrongBinder()), parcel.readString());
                parcel2.writeNoException();
            } else if (i == 5) {
                int controlIndex = getControlIndex();
                parcel2.writeNoException();
                parcel2.writeInt(controlIndex);
            } else {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            return true;
        }

        private static class Proxy implements IInputManager {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IInputManager.DESCRIPTOR;
            }

            @Override // com.geely.lib.oneosapi.input.IInputManager
            public boolean interceptKeyCode(int i, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IInputManager.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.geely.lib.oneosapi.input.IInputManager
            public boolean releaseKeyCode(int i, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IInputManager.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.geely.lib.oneosapi.input.IInputManager
            public void registerListener(IInputListener iInputListener, String str, int[] iArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IInputManager.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iInputListener);
                    parcelObtain.writeString(str);
                    parcelObtain.writeIntArray(iArr);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.geely.lib.oneosapi.input.IInputManager
            public void unregisterListener(IInputListener iInputListener, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IInputManager.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iInputListener);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.geely.lib.oneosapi.input.IInputManager
            public int getControlIndex() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IInputManager.DESCRIPTOR);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
