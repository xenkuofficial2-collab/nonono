package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class USniSftpO implements Iterator {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object QVd7WzeM;

    public /* synthetic */ USniSftpO(jo1 jo1Var) {
        this.ADIKda = 2;
        Objects.requireNonNull(jo1Var);
        this.QVd7WzeM = jo1Var;
        this.AAWjF6fH = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.ADIKda;
        Object obj = this.QVd7WzeM;
        switch (i) {
            case 0:
                if (this.AAWjF6fH < ((t0GZeF) ((MT3WmX8) obj).AAWjF6fH).l844Z) {
                    break;
                }
                break;
            case 1:
                if (this.AAWjF6fH < ((aG0YXospu) obj).size()) {
                    break;
                }
                break;
            default:
                jo1 jo1Var = (jo1) obj;
                jo1Var.ezDzCv6();
                if (this.AAWjF6fH + 1 < jo1Var.AAWjF6fH) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.ADIKda;
        Object obj = this.QVd7WzeM;
        switch (i) {
            case 0:
                t0GZeF t0gzef = (t0GZeF) ((MT3WmX8) obj).AAWjF6fH;
                int[] iArr = t0gzef.ul9uLJUM;
                int i2 = this.AAWjF6fH;
                this.AAWjF6fH = i2 + 1;
                break;
            case 1:
                int i3 = this.AAWjF6fH;
                aG0YXospu ag0yxospu = (aG0YXospu) obj;
                if (i3 >= ag0yxospu.size()) {
                    Analytics_hLre3N.yzolvGg();
                    break;
                } else {
                    TOeSw2wX tOeSw2wX = ag0yxospu.AAWjF6fH;
                    Object[] objArr = tOeSw2wX.ADIKda;
                    int i4 = ag0yxospu.ADIKda;
                    Object obj2 = objArr[(i4 == -1 ? 0 : tOeSw2wX.AAWjF6fH[i4]) + i3];
                    this.AAWjF6fH = i3 + 1;
                    break;
                }
            default:
                jo1 jo1Var = (jo1) obj;
                jo1Var.ezDzCv6();
                if (!hasNext()) {
                    Analytics_hLre3N.yzolvGg();
                    break;
                } else {
                    int i5 = this.AAWjF6fH + 1;
                    this.AAWjF6fH = i5;
                    if (jo1Var.ADIKda[i5] != null) {
                        Analytics_hLre3N.K9OlLG();
                        break;
                    }
                }
                break;
        }
        return null;
    }

    public /* synthetic */ USniSftpO(AbstractSet abstractSet, int i) {
        this.ADIKda = i;
        this.QVd7WzeM = abstractSet;
        this.AAWjF6fH = 0;
    }
}
