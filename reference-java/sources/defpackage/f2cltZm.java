package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class f2cltZm implements dLG4I {
    public final /* synthetic */ float[] AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ f2cltZm(int i, float[] fArr) {
        this.ADIKda = i;
        this.AAWjF6fH = fArr;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        float[] fArr = this.AAWjF6fH;
        switch (i) {
            case 0:
                PiPCnBQ piPCnBQ = (PiPCnBQ) obj;
                piPCnBQ.getClass();
                break;
            case 1:
                wrznDVW wrzndvw = (wrznDVW) obj;
                wrzndvw.getClass();
                break;
        }
        return Float.valueOf(fArr[((Integer) obj).intValue()]);
    }
}
