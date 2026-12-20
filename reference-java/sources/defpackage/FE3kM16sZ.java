package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class FE3kM16sZ extends MLInfer_YEM40JkT {
    public static List UycxZ1sk(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return ezV7IS3tL.VjuiSz15;
        }
        if (length == 1) {
            return MLInfer_YEM40JkT.be1UVu8(Integer.valueOf(iArr[0]));
        }
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList;
    }
}
