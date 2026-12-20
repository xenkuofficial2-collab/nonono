package defpackage;

import java.util.Iterator;

/* loaded from: classes2.dex */
public final class ViHxbYQi extends j4wwTTr6 implements Iterator, ySPXLQfd {
    public final /* synthetic */ int yzolvGg;

    public ViHxbYQi(CG2OL92Z7 cg2ol92z7, int i) {
        this.yzolvGg = i;
        cg2ol92z7.getClass();
        this.ETXmI = cg2ol92z7;
        this.AAWjF6fH = -1;
        this.QVd7WzeM = cg2ol92z7.K9OlLG;
        ezDzCv6();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.yzolvGg) {
            case 0:
                whjgU();
                int i = this.ADIKda;
                CG2OL92Z7 cg2ol92z7 = (CG2OL92Z7) this.ETXmI;
                if (i >= cg2ol92z7.LyrUgTu) {
                    Analytics_hLre3N.yzolvGg();
                    break;
                } else {
                    this.ADIKda = i + 1;
                    this.AAWjF6fH = i;
                    Q1Cn5pZW q1Cn5pZW = new Q1Cn5pZW(cg2ol92z7, i);
                    ezDzCv6();
                    break;
                }
            case 1:
                whjgU();
                int i2 = this.ADIKda;
                CG2OL92Z7 cg2ol92z72 = (CG2OL92Z7) this.ETXmI;
                if (i2 >= cg2ol92z72.LyrUgTu) {
                    Analytics_hLre3N.yzolvGg();
                    break;
                } else {
                    this.ADIKda = i2 + 1;
                    this.AAWjF6fH = i2;
                    Object obj = cg2ol92z72.ADIKda[i2];
                    ezDzCv6();
                    break;
                }
            default:
                whjgU();
                int i3 = this.ADIKda;
                CG2OL92Z7 cg2ol92z73 = (CG2OL92Z7) this.ETXmI;
                if (i3 >= cg2ol92z73.LyrUgTu) {
                    Analytics_hLre3N.yzolvGg();
                    break;
                } else {
                    this.ADIKda = i3 + 1;
                    this.AAWjF6fH = i3;
                    Object[] objArr = cg2ol92z73.AAWjF6fH;
                    objArr.getClass();
                    Object obj2 = objArr[this.AAWjF6fH];
                    ezDzCv6();
                    break;
                }
        }
        return null;
    }
}
