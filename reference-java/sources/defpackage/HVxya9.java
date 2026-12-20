package defpackage;

import org.mozilla.javascript.UintMap;

/* loaded from: classes2.dex */
public final class HVxya9 {
    public boolean HFMOOd6dn;
    public boolean UgSSdblux;
    public int ezDzCv6;
    public int f6rOkeW;
    public int[] l844Z;
    public int[] ul9uLJUM;
    public int whjgU;

    /* JADX WARN: Removed duplicated region for block: B:19:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ed A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean ezDzCv6(int[] iArr, int[] iArr2, int i, I6KXN4LPd i6KXN4LPd) {
        boolean Ads_z = false;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = iArr[i2];
            int i4 = iArr2[i2];
            if (i3 != i4) {
                int i5 = i3 & 255;
                int i6 = i4 & 255;
                boolean z2 = i5 == 7;
                boolean z3 = i6 == 7;
                if (!z2 || i4 != 5) {
                    if (i5 == 0 || i6 == 0) {
                        i4 = 0;
                    } else if (i3 != 5 || !z3) {
                        if (z2 && z3) {
                            String VqSO4Lt = PoseTrack_hIZMnwM.VqSO4Lt(i3, i6KXN4LPd);
                            UintMap uintMap = i6KXN4LPd.ADIKda;
                            String VqSO4Lt2 = PoseTrack_hIZMnwM.VqSO4Lt(i4, i6KXN4LPd);
                            String str = (String) uintMap.getObject(2);
                            String str2 = (String) uintMap.getObject(4);
                            if (VqSO4Lt.equals(str)) {
                                VqSO4Lt = str2;
                            }
                            if (VqSO4Lt2.equals(str)) {
                                VqSO4Lt2 = str2;
                            }
                            try {
                                Class<?> cls = Class.forName(VqSO4Lt.replace('/', '.'));
                                try {
                                    Class<?> cls2 = Class.forName(VqSO4Lt2.replace('/', '.'));
                                    if (!cls.isAssignableFrom(cls2)) {
                                        if (!cls2.isAssignableFrom(cls)) {
                                            if (cls2.isInterface() || cls.isInterface()) {
                                                i4 = PoseTrack_hIZMnwM.HFMOOd6dn(i6KXN4LPd.f6rOkeW("java/lang/Object"));
                                            } else {
                                                for (Class<? super Object> superclass = cls2.getSuperclass(); superclass != null; superclass = superclass.getSuperclass()) {
                                                    if (superclass.isAssignableFrom(cls)) {
                                                        String name = superclass.getName();
                                                        int i7 = TqnzqG.YjE2wtb2;
                                                        i4 = PoseTrack_hIZMnwM.HFMOOd6dn(i6KXN4LPd.f6rOkeW(name.replace('.', '/')));
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } catch (ClassNotFoundException e) {
                                    MLInfer_w0AmcI.wZgCypW(e);
                                    return false;
                                }
                            } catch (ClassNotFoundException e2) {
                                MLInfer_w0AmcI.wZgCypW(e2);
                                return false;
                            }
                        }
                        throw new IllegalArgumentException("bad merge attempt between " + PoseTrack_hIZMnwM.efpUr(i3, i6KXN4LPd) + " and " + PoseTrack_hIZMnwM.efpUr(i4, i6KXN4LPd));
                    }
                    iArr[i2] = i4;
                    if (i3 == i4) {
                        Ads_z = true;
                    }
                }
            }
            i4 = i3;
            iArr[i2] = i4;
            if (i3 == i4) {
            }
        }
        return Ads_z;
    }

    public final int[] f6rOkeW() {
        int[] iArr = this.ul9uLJUM;
        int length = iArr.length - 1;
        while (length >= 0 && iArr[length] == 0 && !PoseTrack_hIZMnwM.rj2oTU(iArr[length - 1])) {
            length--;
        }
        int i = length + 1;
        int i2 = 0;
        int i3 = i;
        for (int i4 = 0; i4 < i; i4++) {
            if (PoseTrack_hIZMnwM.rj2oTU(iArr[i4])) {
                i3--;
            }
        }
        int[] iArr2 = new int[i3];
        int i5 = 0;
        while (i2 < i3) {
            iArr2[i2] = iArr[i5];
            if (PoseTrack_hIZMnwM.rj2oTU(iArr[i5])) {
                i5++;
            }
            i2++;
            i5++;
        }
        return iArr2;
    }

    public final String toString() {
        return "sb " + this.f6rOkeW;
    }

    public final boolean whjgU(int[] iArr, int i, int[] iArr2, int i2, I6KXN4LPd i6KXN4LPd) {
        boolean Ads_z = this.UgSSdblux;
        int[] iArr3 = this.ul9uLJUM;
        if (Ads_z) {
            if (iArr3.length == i && this.l844Z.length == i2) {
                return ezDzCv6(iArr3, iArr, i, i6KXN4LPd) || ezDzCv6(this.l844Z, iArr2, i2, i6KXN4LPd);
            }
            Analytics_hLre3N.wZgCypW("bad merge attempt");
            return false;
        }
        System.arraycopy(iArr, 0, iArr3, 0, i);
        int[] iArr4 = new int[i2];
        this.l844Z = iArr4;
        System.arraycopy(iArr2, 0, iArr4, 0, i2);
        this.UgSSdblux = true;
        return true;
    }
}
