package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class VaAjn {
    public final Op8KtroR ADIKda;
    public final Zmx3Uz2p HFMOOd6dn;
    public long UgSSdblux;
    public final QM13DLl5f ezDzCv6;
    public final Zmx3Uz2p f6rOkeW;
    public final PegnbfUs l844Z;
    public final TYxuuP pCMOplmOO;
    public final fcjID4v ul9uLJUM;
    public final long whjgU;

    public VaAjn(TYxuuP tYxuuP, fcjID4v fcjid4v, Op8KtroR op8KtroR, PegnbfUs pegnbfUs) {
        Zmx3Uz2p zmx3Uz2p = tYxuuP.f6rOkeW;
        long j = tYxuuP.whjgU;
        QM13DLl5f qM13DLl5f = op8KtroR != null ? op8KtroR.f6rOkeW : null;
        this.f6rOkeW = zmx3Uz2p;
        this.whjgU = j;
        this.ezDzCv6 = qM13DLl5f;
        this.ul9uLJUM = fcjid4v;
        this.l844Z = pegnbfUs;
        this.UgSSdblux = j;
        this.HFMOOd6dn = zmx3Uz2p;
        this.pCMOplmOO = tYxuuP;
        this.ADIKda = op8KtroR;
    }

    public final void AAWjF6fH() {
        this.l844Z.f6rOkeW = null;
        Zmx3Uz2p zmx3Uz2p = this.HFMOOd6dn;
        String str = zmx3Uz2p.AAWjF6fH;
        String str2 = zmx3Uz2p.AAWjF6fH;
        if (str.length() > 0) {
            int ezDzCv6 = EffectShapeDefinitions.ezDzCv6(str2, daAp3zg.l844Z(this.UgSSdblux));
            if (ezDzCv6 == daAp3zg.l844Z(this.UgSSdblux) && ezDzCv6 != str2.length()) {
                ezDzCv6 = EffectShapeDefinitions.ezDzCv6(str2, ezDzCv6 + 1);
            }
            VqSO4Lt(ezDzCv6, ezDzCv6);
        }
    }

    public final void ADIKda() {
        PegnbfUs pegnbfUs = this.l844Z;
        pegnbfUs.f6rOkeW = null;
        Zmx3Uz2p zmx3Uz2p = this.HFMOOd6dn;
        if (zmx3Uz2p.AAWjF6fH.length() > 0) {
            if (UgSSdblux()) {
                QVd7WzeM();
                return;
            }
            pegnbfUs.f6rOkeW = null;
            if (zmx3Uz2p.AAWjF6fH.length() > 0) {
                String str = zmx3Uz2p.AAWjF6fH;
                long j = this.UgSSdblux;
                int i = daAp3zg.ezDzCv6;
                int rGxYDgGQl = EffectDef_b7.rGxYDgGQl((int) (j & 4294967295L), str);
                if (rGxYDgGQl != -1) {
                    VqSO4Lt(rGxYDgGQl, rGxYDgGQl);
                }
            }
        }
    }

    public final void ETXmI() {
        this.l844Z.f6rOkeW = null;
        Zmx3Uz2p zmx3Uz2p = this.HFMOOd6dn;
        String str = zmx3Uz2p.AAWjF6fH;
        String str2 = zmx3Uz2p.AAWjF6fH;
        if (str.length() > 0) {
            int ul9uLJUM = EffectShapeDefinitions.ul9uLJUM(str2, daAp3zg.UgSSdblux(this.UgSSdblux));
            if (ul9uLJUM == daAp3zg.UgSSdblux(this.UgSSdblux) && ul9uLJUM != 0) {
                ul9uLJUM = EffectShapeDefinitions.ul9uLJUM(str2, ul9uLJUM - 1);
            }
            VqSO4Lt(ul9uLJUM, ul9uLJUM);
        }
    }

    public final int HFMOOd6dn(QM13DLl5f qM13DLl5f, int i) {
        int qLct9R1Ik = qLct9R1Ik();
        PegnbfUs pegnbfUs = this.l844Z;
        if (pegnbfUs.f6rOkeW == null) {
            pegnbfUs.f6rOkeW = Float.valueOf(qM13DLl5f.ezDzCv6(qLct9R1Ik).f6rOkeW);
        }
        k7lr2I k7lr2i = qM13DLl5f.whjgU;
        int ul9uLJUM = k7lr2i.ul9uLJUM(qLct9R1Ik) + i;
        if (ul9uLJUM < 0) {
            return 0;
        }
        if (ul9uLJUM >= k7lr2i.UgSSdblux) {
            return this.HFMOOd6dn.AAWjF6fH.length();
        }
        float whjgU = k7lr2i.whjgU(ul9uLJUM) - 1.0f;
        Float f = pegnbfUs.f6rOkeW;
        f.getClass();
        float floatValue = f.floatValue();
        if ((UgSSdblux() && floatValue >= qM13DLl5f.UgSSdblux(ul9uLJUM)) || (!UgSSdblux() && floatValue <= qM13DLl5f.l844Z(ul9uLJUM))) {
            return k7lr2i.ezDzCv6(ul9uLJUM, true);
        }
        return this.ul9uLJUM.ETXmI(k7lr2i.HFMOOd6dn((Float.floatToRawIntBits(whjgU) & 4294967295L) | (Float.floatToRawIntBits(f.floatValue()) << 32)));
    }

    public final void K9OlLG() {
        if (this.HFMOOd6dn.AAWjF6fH.length() > 0) {
            int i = daAp3zg.ezDzCv6;
            this.UgSSdblux = PoseTrack_ATPsxy9L.HFMOOd6dn((int) (this.whjgU >> 32), (int) (this.UgSSdblux & 4294967295L));
        }
    }

    public final void LyrUgTu() {
        Integer whjgU;
        this.l844Z.f6rOkeW = null;
        if (this.HFMOOd6dn.AAWjF6fH.length() <= 0 || (whjgU = whjgU()) == null) {
            return;
        }
        int intValue = whjgU.intValue();
        VqSO4Lt(intValue, intValue);
    }

    public final void QVd7WzeM() {
        this.l844Z.f6rOkeW = null;
        Zmx3Uz2p zmx3Uz2p = this.HFMOOd6dn;
        if (zmx3Uz2p.AAWjF6fH.length() > 0) {
            String str = zmx3Uz2p.AAWjF6fH;
            long j = this.UgSSdblux;
            int i = daAp3zg.ezDzCv6;
            int O6GpiiET = EffectDef_b7.O6GpiiET((int) (j & 4294967295L), str);
            if (O6GpiiET != -1) {
                VqSO4Lt(O6GpiiET, O6GpiiET);
            }
        }
    }

    public final boolean UgSSdblux() {
        QM13DLl5f qM13DLl5f = this.ezDzCv6;
        return (qM13DLl5f != null ? qM13DLl5f.pCMOplmOO(qLct9R1Ik()) : null) != fu4co.AAWjF6fH;
    }

    public final void VqSO4Lt(int i, int i2) {
        this.UgSSdblux = PoseTrack_ATPsxy9L.HFMOOd6dn(i, i2);
    }

    public final Integer ezDzCv6() {
        QM13DLl5f qM13DLl5f = this.ezDzCv6;
        if (qM13DLl5f == null) {
            return null;
        }
        int UgSSdblux = daAp3zg.UgSSdblux(this.UgSSdblux);
        fcjID4v fcjid4v = this.ul9uLJUM;
        return Integer.valueOf(fcjid4v.ETXmI(qM13DLl5f.HFMOOd6dn(qM13DLl5f.whjgU.ul9uLJUM(fcjid4v.rGxYDgGQl(UgSSdblux)))));
    }

    public final List f6rOkeW(dLG4I dlg4i) {
        if (!daAp3zg.ezDzCv6(this.UgSSdblux)) {
            return oq9Xze3p.w1oFEcp8(new ovfyZe("", 0), new a3E89WuSW(daAp3zg.UgSSdblux(this.UgSSdblux), daAp3zg.UgSSdblux(this.UgSSdblux)));
        }
        IMuYOR86 iMuYOR86 = (IMuYOR86) dlg4i.invoke(this);
        if (iMuYOR86 != null) {
            return Timeline_xc1.LjzdkTaiR(iMuYOR86);
        }
        return null;
    }

    public final Integer l844Z() {
        int i;
        QM13DLl5f qM13DLl5f = this.ezDzCv6;
        if (qM13DLl5f == null) {
            return null;
        }
        int qLct9R1Ik = qLct9R1Ik();
        while (true) {
            if (qLct9R1Ik <= 0) {
                i = 0;
                break;
            }
            int length = this.HFMOOd6dn.AAWjF6fH.length() - 1;
            if (qLct9R1Ik <= length) {
                length = qLct9R1Ik;
            }
            long AAWjF6fH = qM13DLl5f.AAWjF6fH(length);
            int i2 = daAp3zg.ezDzCv6;
            int i3 = (int) (AAWjF6fH >> 32);
            if (i3 < qLct9R1Ik) {
                i = this.ul9uLJUM.ETXmI(i3);
                break;
            }
            qLct9R1Ik--;
        }
        return Integer.valueOf(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0011, code lost:
    
        if (r9 == null) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int pCMOplmOO(Op8KtroR op8KtroR, int i) {
        G47j96X g47j96X;
        HCC68jVF hCC68jVF = op8KtroR.whjgU;
        QM13DLl5f qM13DLl5f = op8KtroR.f6rOkeW;
        if (hCC68jVF != null) {
            HCC68jVF hCC68jVF2 = op8KtroR.ezDzCv6;
            g47j96X = hCC68jVF2 != null ? hCC68jVF2.NypfFTf(hCC68jVF, true) : null;
        }
        g47j96X = G47j96X.l844Z;
        long j = this.pCMOplmOO.whjgU;
        int i2 = daAp3zg.ezDzCv6;
        fcjID4v fcjid4v = this.ul9uLJUM;
        G47j96X ezDzCv6 = qM13DLl5f.ezDzCv6(fcjid4v.rGxYDgGQl((int) (j & 4294967295L)));
        float f = ezDzCv6.f6rOkeW;
        float intBitsToFloat = (Float.intBitsToFloat((int) (g47j96X.ezDzCv6() & 4294967295L)) * i) + ezDzCv6.whjgU;
        return fcjid4v.ETXmI(qM13DLl5f.whjgU.HFMOOd6dn((Float.floatToRawIntBits(intBitsToFloat) & 4294967295L) | (Float.floatToRawIntBits(f) << 32)));
    }

    public final int qLct9R1Ik() {
        long j = this.UgSSdblux;
        int i = daAp3zg.ezDzCv6;
        return this.ul9uLJUM.rGxYDgGQl((int) (j & 4294967295L));
    }

    public final Integer ul9uLJUM() {
        int length;
        QM13DLl5f qM13DLl5f = this.ezDzCv6;
        if (qM13DLl5f == null) {
            return null;
        }
        int qLct9R1Ik = qLct9R1Ik();
        while (true) {
            Zmx3Uz2p zmx3Uz2p = this.f6rOkeW;
            if (qLct9R1Ik < zmx3Uz2p.AAWjF6fH.length()) {
                int length2 = this.HFMOOd6dn.AAWjF6fH.length() - 1;
                if (qLct9R1Ik <= length2) {
                    length2 = qLct9R1Ik;
                }
                long AAWjF6fH = qM13DLl5f.AAWjF6fH(length2);
                int i = daAp3zg.ezDzCv6;
                int i2 = (int) (AAWjF6fH & 4294967295L);
                if (i2 > qLct9R1Ik) {
                    length = this.ul9uLJUM.ETXmI(i2);
                    break;
                }
                qLct9R1Ik++;
            } else {
                length = zmx3Uz2p.AAWjF6fH.length();
                break;
            }
        }
        return Integer.valueOf(length);
    }

    public final void wZgCypW() {
        Integer ezDzCv6;
        this.l844Z.f6rOkeW = null;
        if (this.HFMOOd6dn.AAWjF6fH.length() <= 0 || (ezDzCv6 = ezDzCv6()) == null) {
            return;
        }
        int intValue = ezDzCv6.intValue();
        VqSO4Lt(intValue, intValue);
    }

    public final Integer whjgU() {
        QM13DLl5f qM13DLl5f = this.ezDzCv6;
        if (qM13DLl5f == null) {
            return null;
        }
        k7lr2I k7lr2i = qM13DLl5f.whjgU;
        int l844Z = daAp3zg.l844Z(this.UgSSdblux);
        fcjID4v fcjid4v = this.ul9uLJUM;
        return Integer.valueOf(fcjid4v.ETXmI(k7lr2i.ezDzCv6(k7lr2i.ul9uLJUM(fcjid4v.rGxYDgGQl(l844Z)), true)));
    }

    public final void yzolvGg() {
        PegnbfUs pegnbfUs = this.l844Z;
        pegnbfUs.f6rOkeW = null;
        Zmx3Uz2p zmx3Uz2p = this.HFMOOd6dn;
        if (zmx3Uz2p.AAWjF6fH.length() > 0) {
            if (!UgSSdblux()) {
                QVd7WzeM();
                return;
            }
            pegnbfUs.f6rOkeW = null;
            if (zmx3Uz2p.AAWjF6fH.length() > 0) {
                String str = zmx3Uz2p.AAWjF6fH;
                long j = this.UgSSdblux;
                int i = daAp3zg.ezDzCv6;
                int rGxYDgGQl = EffectDef_b7.rGxYDgGQl((int) (j & 4294967295L), str);
                if (rGxYDgGQl != -1) {
                    VqSO4Lt(rGxYDgGQl, rGxYDgGQl);
                }
            }
        }
    }
}
