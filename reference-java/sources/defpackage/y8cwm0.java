package defpackage;

import java.text.BreakIterator;

/* loaded from: classes.dex */
public final class y8cwm0 extends DRR6J {
    public static y8cwm0 HFMOOd6dn;
    public static y8cwm0 UgSSdblux;
    public static y8cwm0 pCMOplmOO;
    public Object l844Z;
    public final /* synthetic */ int ul9uLJUM;
    public static final fu4co ADIKda = fu4co.AAWjF6fH;
    public static final fu4co AAWjF6fH = fu4co.ADIKda;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ y8cwm0(int i) {
        super(0);
        this.ul9uLJUM = i;
    }

    @Override // defpackage.DRR6J
    public final int[] HFMOOd6dn(int i) {
        int i2;
        switch (this.ul9uLJUM) {
            case 0:
                int length = UgSSdblux().length();
                if (length <= 0 || i <= 0) {
                    return null;
                }
                if (i > length) {
                    i = length;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.l844Z;
                    if (breakIterator == null) {
                        EffectDef_kpF3wsvz.IlzY9q("impl");
                        throw null;
                    }
                    boolean isBoundary = breakIterator.isBoundary(i);
                    BreakIterator breakIterator2 = (BreakIterator) this.l844Z;
                    if (isBoundary) {
                        if (breakIterator2 == null) {
                            EffectDef_kpF3wsvz.IlzY9q("impl");
                            throw null;
                        }
                        int preceding = breakIterator2.preceding(i);
                        if (preceding == -1) {
                            return null;
                        }
                        return ezDzCv6(preceding, i);
                    }
                    if (breakIterator2 == null) {
                        EffectDef_kpF3wsvz.IlzY9q("impl");
                        throw null;
                    }
                    i = breakIterator2.preceding(i);
                } while (i != -1);
                return null;
            case 1:
                int length2 = UgSSdblux().length();
                if (length2 <= 0 || i <= 0) {
                    return null;
                }
                if (i > length2) {
                    i = length2;
                }
                while (i > 0 && !rGxYDgGQl(i - 1) && !rj2oTU(i)) {
                    BreakIterator breakIterator3 = (BreakIterator) this.l844Z;
                    if (breakIterator3 == null) {
                        EffectDef_kpF3wsvz.IlzY9q("impl");
                        throw null;
                    }
                    i = breakIterator3.preceding(i);
                    if (i == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator4 = (BreakIterator) this.l844Z;
                if (breakIterator4 == null) {
                    EffectDef_kpF3wsvz.IlzY9q("impl");
                    throw null;
                }
                int preceding2 = breakIterator4.preceding(i);
                if (preceding2 == -1 || !rGxYDgGQl(preceding2)) {
                    return null;
                }
                if (preceding2 == 0 || !rGxYDgGQl(preceding2 - 1)) {
                    return ezDzCv6(preceding2, i);
                }
                return null;
            default:
                if (UgSSdblux().length() <= 0 || i <= 0) {
                    return null;
                }
                int length3 = UgSSdblux().length();
                QM13DLl5f qM13DLl5f = (QM13DLl5f) this.l844Z;
                fu4co fu4coVar = AAWjF6fH;
                if (i > length3) {
                    if (qM13DLl5f == null) {
                        EffectDef_kpF3wsvz.IlzY9q("layoutResult");
                        throw null;
                    }
                    i2 = qM13DLl5f.whjgU.ul9uLJUM(UgSSdblux().length());
                } else {
                    if (qM13DLl5f == null) {
                        EffectDef_kpF3wsvz.IlzY9q("layoutResult");
                        throw null;
                    }
                    int ul9uLJUM = qM13DLl5f.whjgU.ul9uLJUM(i);
                    i2 = VqSO4Lt(ul9uLJUM, fu4coVar) + 1 == i ? ul9uLJUM : ul9uLJUM - 1;
                }
                if (i2 < 0) {
                    return null;
                }
                return ezDzCv6(VqSO4Lt(i2, ADIKda), VqSO4Lt(i2, fu4coVar) + 1);
        }
    }

    public int VqSO4Lt(int i, fu4co fu4coVar) {
        QM13DLl5f qM13DLl5f = (QM13DLl5f) this.l844Z;
        if (qM13DLl5f == null) {
            EffectDef_kpF3wsvz.IlzY9q("layoutResult");
            throw null;
        }
        int HFMOOd6dn2 = qM13DLl5f.HFMOOd6dn(i);
        QM13DLl5f qM13DLl5f2 = (QM13DLl5f) this.l844Z;
        if (qM13DLl5f2 == null) {
            EffectDef_kpF3wsvz.IlzY9q("layoutResult");
            throw null;
        }
        fu4co pCMOplmOO2 = qM13DLl5f2.pCMOplmOO(HFMOOd6dn2);
        QM13DLl5f qM13DLl5f3 = (QM13DLl5f) this.l844Z;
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

    public void qLct9R1Ik(String str) {
        switch (this.ul9uLJUM) {
            case 0:
                this.whjgU = str;
                BreakIterator breakIterator = (BreakIterator) this.l844Z;
                if (breakIterator != null) {
                    breakIterator.setText(str);
                    return;
                } else {
                    EffectDef_kpF3wsvz.IlzY9q("impl");
                    throw null;
                }
            default:
                this.whjgU = str;
                BreakIterator breakIterator2 = (BreakIterator) this.l844Z;
                if (breakIterator2 != null) {
                    breakIterator2.setText(str);
                    return;
                } else {
                    EffectDef_kpF3wsvz.IlzY9q("impl");
                    throw null;
                }
        }
    }

    public boolean rGxYDgGQl(int i) {
        if (i < 0 || i >= UgSSdblux().length()) {
            return false;
        }
        return Character.isLetterOrDigit(UgSSdblux().codePointAt(i));
    }

    public boolean rj2oTU(int i) {
        if (i <= 0 || !rGxYDgGQl(i - 1)) {
            return false;
        }
        return i == UgSSdblux().length() || !rGxYDgGQl(i);
    }

    @Override // defpackage.DRR6J
    public final int[] whjgU(int i) {
        int i2;
        switch (this.ul9uLJUM) {
            case 0:
                int length = UgSSdblux().length();
                if (length <= 0 || i >= length) {
                    return null;
                }
                if (i < 0) {
                    i = 0;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.l844Z;
                    if (breakIterator == null) {
                        EffectDef_kpF3wsvz.IlzY9q("impl");
                        throw null;
                    }
                    boolean isBoundary = breakIterator.isBoundary(i);
                    BreakIterator breakIterator2 = (BreakIterator) this.l844Z;
                    if (isBoundary) {
                        if (breakIterator2 == null) {
                            EffectDef_kpF3wsvz.IlzY9q("impl");
                            throw null;
                        }
                        int following = breakIterator2.following(i);
                        if (following == -1) {
                            return null;
                        }
                        return ezDzCv6(i, following);
                    }
                    if (breakIterator2 == null) {
                        EffectDef_kpF3wsvz.IlzY9q("impl");
                        throw null;
                    }
                    i = breakIterator2.following(i);
                } while (i != -1);
                return null;
            case 1:
                if (UgSSdblux().length() <= 0 || i >= UgSSdblux().length()) {
                    return null;
                }
                if (i < 0) {
                    i = 0;
                }
                while (!rGxYDgGQl(i) && (!rGxYDgGQl(i) || (i != 0 && rGxYDgGQl(i - 1)))) {
                    BreakIterator breakIterator3 = (BreakIterator) this.l844Z;
                    if (breakIterator3 == null) {
                        EffectDef_kpF3wsvz.IlzY9q("impl");
                        throw null;
                    }
                    i = breakIterator3.following(i);
                    if (i == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator4 = (BreakIterator) this.l844Z;
                if (breakIterator4 == null) {
                    EffectDef_kpF3wsvz.IlzY9q("impl");
                    throw null;
                }
                int following2 = breakIterator4.following(i);
                if (following2 == -1 || !rj2oTU(following2)) {
                    return null;
                }
                return ezDzCv6(i, following2);
            default:
                if (UgSSdblux().length() <= 0 || i >= UgSSdblux().length()) {
                    return null;
                }
                QM13DLl5f qM13DLl5f = (QM13DLl5f) this.l844Z;
                fu4co fu4coVar = ADIKda;
                if (i < 0) {
                    if (qM13DLl5f == null) {
                        EffectDef_kpF3wsvz.IlzY9q("layoutResult");
                        throw null;
                    }
                    i2 = qM13DLl5f.whjgU.ul9uLJUM(0);
                } else {
                    if (qM13DLl5f == null) {
                        EffectDef_kpF3wsvz.IlzY9q("layoutResult");
                        throw null;
                    }
                    int ul9uLJUM = qM13DLl5f.whjgU.ul9uLJUM(i);
                    i2 = VqSO4Lt(ul9uLJUM, fu4coVar) == i ? ul9uLJUM : ul9uLJUM + 1;
                }
                QM13DLl5f qM13DLl5f2 = (QM13DLl5f) this.l844Z;
                if (qM13DLl5f2 == null) {
                    EffectDef_kpF3wsvz.IlzY9q("layoutResult");
                    throw null;
                }
                if (i2 >= qM13DLl5f2.whjgU.UgSSdblux) {
                    return null;
                }
                return ezDzCv6(VqSO4Lt(i2, fu4coVar), VqSO4Lt(i2, AAWjF6fH) + 1);
        }
    }
}
