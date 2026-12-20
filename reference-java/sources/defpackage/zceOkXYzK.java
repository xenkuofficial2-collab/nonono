package defpackage;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class zceOkXYzK {
    public static final /* synthetic */ zceOkXYzK[] AAWjF6fH;
    public static final zceOkXYzK ADIKda;

    /* JADX INFO: Fake field, exist only in values array */
    zceOkXYzK EF0;

    static {
        zceOkXYzK zceokxyzk = new zceOkXYzK("NOT_SET", 0);
        zceOkXYzK zceokxyzk2 = new zceOkXYzK("EVENT_OVERRIDE", 1);
        ADIKda = zceokxyzk2;
        AAWjF6fH = new zceOkXYzK[]{zceokxyzk, zceokxyzk2};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, zceokxyzk);
        sparseArray.put(5, zceokxyzk2);
    }

    public static zceOkXYzK valueOf(String str) {
        return (zceOkXYzK) Enum.valueOf(zceOkXYzK.class, str);
    }

    public static zceOkXYzK[] values() {
        return (zceOkXYzK[]) AAWjF6fH.clone();
    }
}
