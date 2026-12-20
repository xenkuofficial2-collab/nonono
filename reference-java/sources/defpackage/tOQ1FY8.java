package defpackage;

/* loaded from: classes2.dex */
public final class tOQ1FY8 extends EffectDef_merbN6e {
    public int udFZ2CUi;
    public Object[] vnhhF08tq;

    @Override // defpackage.EffectDef_merbN6e
    public final N1Z5V JDp16(int i) {
        if (i < this.udFZ2CUi) {
            return (N1Z5V) this.vnhhF08tq[i * 2];
        }
        throw new IndexOutOfBoundsException();
    }

    public final int QsFrG(N1Z5V n1z5v) {
        for (int i = 0; i < this.udFZ2CUi; i++) {
            if (this.vnhhF08tq[i * 2].equals(n1z5v)) {
                return i;
            }
        }
        return -1;
    }

    @Override // defpackage.EffectDef_merbN6e
    public final int VIhQS3() {
        return this.udFZ2CUi;
    }

    @Override // defpackage.EffectDef_merbN6e
    public final Object efpUr(N1Z5V n1z5v) {
        int QsFrG = QsFrG(n1z5v);
        if (QsFrG == -1) {
            return null;
        }
        return n1z5v.whjgU.cast(this.vnhhF08tq[(QsFrG * 2) + 1]);
    }

    @Override // defpackage.EffectDef_merbN6e
    public final Object j8bBm6Bc(int i) {
        if (i < this.udFZ2CUi) {
            return this.vnhhF08tq[(i * 2) + 1];
        }
        throw new IndexOutOfBoundsException();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Metadata{");
        for (int i = 0; i < this.udFZ2CUi; i++) {
            sb.append(" '");
            sb.append(JDp16(i));
            sb.append("': ");
            sb.append(j8bBm6Bc(i));
        }
        sb.append(" }");
        return sb.toString();
    }
}
