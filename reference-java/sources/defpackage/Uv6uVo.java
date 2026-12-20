package defpackage;

/* loaded from: classes.dex */
public final class Uv6uVo extends DRR6J {
    public static Uv6uVo UgSSdblux;
    public fREUByvd l844Z;
    public QM13DLl5f ul9uLJUM;
    public static final fu4co HFMOOd6dn = fu4co.AAWjF6fH;
    public static final fu4co pCMOplmOO = fu4co.ADIKda;

    @Override // defpackage.DRR6J
    public final int[] HFMOOd6dn(int i) {
        int i2;
        if (UgSSdblux().length() > 0 && i > 0) {
            try {
                fREUByvd freubyvd = this.l844Z;
                if (freubyvd == null) {
                    EffectDef_kpF3wsvz.IlzY9q("node");
                    throw null;
                }
                G47j96X HFMOOd6dn2 = freubyvd.HFMOOd6dn();
                int round = Math.round(HFMOOd6dn2.ul9uLJUM - HFMOOd6dn2.whjgU);
                int length = UgSSdblux().length();
                if (length <= i) {
                    i = length;
                }
                QM13DLl5f qM13DLl5f = this.ul9uLJUM;
                if (qM13DLl5f == null) {
                    EffectDef_kpF3wsvz.IlzY9q("layoutResult");
                    throw null;
                }
                int ul9uLJUM = qM13DLl5f.whjgU.ul9uLJUM(i);
                QM13DLl5f qM13DLl5f2 = this.ul9uLJUM;
                if (qM13DLl5f2 == null) {
                    EffectDef_kpF3wsvz.IlzY9q("layoutResult");
                    throw null;
                }
                float UgSSdblux2 = qM13DLl5f2.whjgU.UgSSdblux(ul9uLJUM) - round;
                if (UgSSdblux2 > TimelineKeyframeEngine.ezDzCv6) {
                    QM13DLl5f qM13DLl5f3 = this.ul9uLJUM;
                    if (qM13DLl5f3 == null) {
                        EffectDef_kpF3wsvz.IlzY9q("layoutResult");
                        throw null;
                    }
                    i2 = qM13DLl5f3.whjgU.l844Z(UgSSdblux2);
                } else {
                    i2 = 0;
                }
                if (i == UgSSdblux().length() && i2 < ul9uLJUM) {
                    i2++;
                }
                return ezDzCv6(VqSO4Lt(i2, HFMOOd6dn), i);
            } catch (IllegalStateException unused) {
            }
        }
        return null;
    }

    public final int VqSO4Lt(int i, fu4co fu4coVar) {
        QM13DLl5f qM13DLl5f = this.ul9uLJUM;
        if (qM13DLl5f == null) {
            EffectDef_kpF3wsvz.IlzY9q("layoutResult");
            throw null;
        }
        int HFMOOd6dn2 = qM13DLl5f.HFMOOd6dn(i);
        QM13DLl5f qM13DLl5f2 = this.ul9uLJUM;
        if (qM13DLl5f2 == null) {
            EffectDef_kpF3wsvz.IlzY9q("layoutResult");
            throw null;
        }
        fu4co pCMOplmOO2 = qM13DLl5f2.pCMOplmOO(HFMOOd6dn2);
        QM13DLl5f qM13DLl5f3 = this.ul9uLJUM;
        if (fu4coVar != pCMOplmOO2) {
            if (qM13DLl5f3 != null) {
                return qM13DLl5f3.HFMOOd6dn(i);
            }
            EffectDef_kpF3wsvz.IlzY9q("layoutResult");
            throw null;
        }
        if (qM13DLl5f3 != null) {
            return qM13DLl5f3.whjgU.ezDzCv6(i, false) - 1;
        }
        EffectDef_kpF3wsvz.IlzY9q("layoutResult");
        throw null;
    }

    @Override // defpackage.DRR6J
    public final int[] whjgU(int i) {
        int i2;
        if (UgSSdblux().length() > 0 && i < UgSSdblux().length()) {
            try {
                fREUByvd freubyvd = this.l844Z;
                if (freubyvd == null) {
                    EffectDef_kpF3wsvz.IlzY9q("node");
                    throw null;
                }
                G47j96X HFMOOd6dn2 = freubyvd.HFMOOd6dn();
                int round = Math.round(HFMOOd6dn2.ul9uLJUM - HFMOOd6dn2.whjgU);
                if (i <= 0) {
                    i = 0;
                }
                QM13DLl5f qM13DLl5f = this.ul9uLJUM;
                if (qM13DLl5f == null) {
                    EffectDef_kpF3wsvz.IlzY9q("layoutResult");
                    throw null;
                }
                int ul9uLJUM = qM13DLl5f.whjgU.ul9uLJUM(i);
                QM13DLl5f qM13DLl5f2 = this.ul9uLJUM;
                if (qM13DLl5f2 == null) {
                    EffectDef_kpF3wsvz.IlzY9q("layoutResult");
                    throw null;
                }
                float UgSSdblux2 = qM13DLl5f2.whjgU.UgSSdblux(ul9uLJUM) + round;
                QM13DLl5f qM13DLl5f3 = this.ul9uLJUM;
                if (qM13DLl5f3 == null) {
                    EffectDef_kpF3wsvz.IlzY9q("layoutResult");
                    throw null;
                }
                float UgSSdblux3 = qM13DLl5f3.whjgU.UgSSdblux(r0.UgSSdblux - 1);
                QM13DLl5f qM13DLl5f4 = this.ul9uLJUM;
                if (UgSSdblux2 < UgSSdblux3) {
                    if (qM13DLl5f4 == null) {
                        EffectDef_kpF3wsvz.IlzY9q("layoutResult");
                        throw null;
                    }
                    i2 = qM13DLl5f4.whjgU.l844Z(UgSSdblux2);
                } else {
                    if (qM13DLl5f4 == null) {
                        EffectDef_kpF3wsvz.IlzY9q("layoutResult");
                        throw null;
                    }
                    i2 = qM13DLl5f4.whjgU.UgSSdblux;
                }
                return ezDzCv6(i, VqSO4Lt(i2 - 1, pCMOplmOO) + 1);
            } catch (IllegalStateException unused) {
            }
        }
        return null;
    }
}
