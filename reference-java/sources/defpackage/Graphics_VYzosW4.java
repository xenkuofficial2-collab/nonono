package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class Graphics_VYzosW4 extends Graphics_lYw1D {
    public final /* synthetic */ ArrayList ezDzCv6;
    public final /* synthetic */ Matrix ul9uLJUM;

    public Graphics_VYzosW4(ArrayList arrayList, Matrix matrix) {
        this.ezDzCv6 = arrayList;
        this.ul9uLJUM = matrix;
    }

    @Override // defpackage.Graphics_lYw1D
    public final void f6rOkeW(Matrix matrix, hYcqyvGd hycqyvgd, int i, Canvas canvas) {
        ArrayList arrayList = this.ezDzCv6;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((Graphics_lYw1D) obj).f6rOkeW(this.ul9uLJUM, hycqyvgd, i, canvas);
        }
    }
}
