package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public abstract class ARhAvw {
    public final KSuEbfVb ezDzCv6;
    public final KSuEbfVb f6rOkeW;
    public final KSuEbfVb whjgU;

    public ARhAvw(KSuEbfVb kSuEbfVb, KSuEbfVb kSuEbfVb2, KSuEbfVb kSuEbfVb3) {
        this.f6rOkeW = kSuEbfVb;
        this.whjgU = kSuEbfVb2;
        this.ezDzCv6 = kSuEbfVb3;
    }

    public final void ADIKda(fDOicnaZ fdoicnaz) {
        if (fdoicnaz == null) {
            ((wMyfQ) this).l844Z.writeString(null);
            return;
        }
        try {
            ((wMyfQ) this).l844Z.writeString(whjgU(fdoicnaz.getClass()).getName());
            wMyfQ f6rOkeW = f6rOkeW();
            try {
                ul9uLJUM(fdoicnaz.getClass()).invoke(null, fdoicnaz, f6rOkeW);
                Parcel parcel = f6rOkeW.l844Z;
                int i = f6rOkeW.ADIKda;
                if (i >= 0) {
                    int i2 = f6rOkeW.ul9uLJUM.get(i);
                    int dataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i2);
                    parcel.writeInt(dataPosition - i2);
                    parcel.setDataPosition(dataPosition);
                }
            } catch (ClassNotFoundException e) {
                MLInfer_w0AmcI.yzolvGg("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                MLInfer_w0AmcI.yzolvGg("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                MLInfer_w0AmcI.yzolvGg("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (e4.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e4.getCause());
                }
                MLInfer_w0AmcI.yzolvGg("VersionedParcel encountered InvocationTargetException", e4);
            }
        } catch (ClassNotFoundException e5) {
            MLInfer_w0AmcI.yzolvGg(fdoicnaz.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }

    public final fDOicnaZ HFMOOd6dn() {
        String readString = ((wMyfQ) this).l844Z.readString();
        if (readString == null) {
            return null;
        }
        try {
            return (fDOicnaZ) ezDzCv6(readString).invoke(null, f6rOkeW());
        } catch (ClassNotFoundException e) {
            MLInfer_w0AmcI.yzolvGg("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            MLInfer_w0AmcI.yzolvGg("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            MLInfer_w0AmcI.yzolvGg("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            MLInfer_w0AmcI.yzolvGg("VersionedParcel encountered InvocationTargetException", e4);
            return null;
        }
    }

    public final Parcelable UgSSdblux(Parcelable parcelable, int i) {
        if (!l844Z(i)) {
            return parcelable;
        }
        return ((wMyfQ) this).l844Z.readParcelable(wMyfQ.class.getClassLoader());
    }

    public final Method ezDzCv6(String str) {
        KSuEbfVb kSuEbfVb = this.f6rOkeW;
        Method method = (Method) kSuEbfVb.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, ARhAvw.class.getClassLoader()).getDeclaredMethod("read", ARhAvw.class);
        kSuEbfVb.put(str, declaredMethod);
        return declaredMethod;
    }

    public abstract wMyfQ f6rOkeW();

    public abstract boolean l844Z(int i);

    public abstract void pCMOplmOO(int i);

    public final Method ul9uLJUM(Class cls) {
        String name = cls.getName();
        KSuEbfVb kSuEbfVb = this.whjgU;
        Method method = (Method) kSuEbfVb.get(name);
        if (method != null) {
            return method;
        }
        Class whjgU = whjgU(cls);
        System.currentTimeMillis();
        Method declaredMethod = whjgU.getDeclaredMethod("write", cls, ARhAvw.class);
        kSuEbfVb.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public final Class whjgU(Class cls) {
        String name = cls.getName();
        KSuEbfVb kSuEbfVb = this.ezDzCv6;
        Class cls2 = (Class) kSuEbfVb.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cJndfciT.VqSO4Lt(cls.getPackage().getName(), ".", cls.getSimpleName(), "Parcelizer"), false, cls.getClassLoader());
        kSuEbfVb.put(cls.getName(), cls3);
        return cls3;
    }
}
