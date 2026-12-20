package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class QP2v47NP8 {
    public static final QP2v47NP8 l844Z = new QP2v47NP8(0, 0, new Object[0], null);
    public final QU1NFV ezDzCv6;
    public int f6rOkeW;
    public Object[] ul9uLJUM;
    public int whjgU;

    public QP2v47NP8(int i, int i2, Object[] objArr, QU1NFV qu1nfv) {
        this.f6rOkeW = i;
        this.whjgU = i2;
        this.ezDzCv6 = qu1nfv;
        this.ul9uLJUM = objArr;
    }

    public static QP2v47NP8 AAWjF6fH(int i, Object obj, Object obj2, int i2, Object obj3, Object obj4, int i3, QU1NFV qu1nfv) {
        if (i3 > 30) {
            return new QP2v47NP8(0, 0, new Object[]{obj, obj2, obj3, obj4}, qu1nfv);
        }
        int u7AVZt5 = EffectDef_swMCD5Wa.u7AVZt5(i, i3);
        int u7AVZt52 = EffectDef_swMCD5Wa.u7AVZt5(i2, i3);
        if (u7AVZt5 != u7AVZt52) {
            return new QP2v47NP8((1 << u7AVZt5) | (1 << u7AVZt52), 0, u7AVZt5 < u7AVZt52 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, qu1nfv);
        }
        return new QP2v47NP8(0, 1 << u7AVZt5, new Object[]{AAWjF6fH(i, obj, obj2, i2, obj3, obj4, i3 + 5, qu1nfv)}, qu1nfv);
    }

    public final boolean ADIKda(int i) {
        return (this.whjgU & i) != 0;
    }

    public final QP2v47NP8 ETXmI(int i, Object obj, Object obj2, int i2, dfMed dfmed) {
        dfMed dfmed2;
        QP2v47NP8 ETXmI;
        int u7AVZt5 = 1 << EffectDef_swMCD5Wa.u7AVZt5(i, i2);
        boolean pCMOplmOO = pCMOplmOO(u7AVZt5);
        QU1NFV qu1nfv = this.ezDzCv6;
        if (pCMOplmOO) {
            int UgSSdblux = UgSSdblux(u7AVZt5);
            if (!EffectDef_kpF3wsvz.efpUr(obj, this.ul9uLJUM[UgSSdblux])) {
                dfmed.ezDzCv6(dfmed.LyrUgTu + 1);
                QU1NFV qu1nfv2 = dfmed.AAWjF6fH;
                if (qu1nfv != qu1nfv2) {
                    return new QP2v47NP8(this.f6rOkeW ^ u7AVZt5, this.whjgU | u7AVZt5, f6rOkeW(UgSSdblux, u7AVZt5, i, obj, obj2, i2, qu1nfv2), qu1nfv2);
                }
                this.ul9uLJUM = f6rOkeW(UgSSdblux, u7AVZt5, i, obj, obj2, i2, qu1nfv2);
                this.f6rOkeW ^= u7AVZt5;
                this.whjgU |= u7AVZt5;
                return this;
            }
            dfmed.ETXmI = kYyJL6z(UgSSdblux);
            if (kYyJL6z(UgSSdblux) == obj2) {
                return this;
            }
            if (qu1nfv == dfmed.AAWjF6fH) {
                this.ul9uLJUM[UgSSdblux + 1] = obj2;
                return this;
            }
            dfmed.yzolvGg++;
            Object[] objArr = this.ul9uLJUM;
            Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
            copyOf[UgSSdblux + 1] = obj2;
            return new QP2v47NP8(this.f6rOkeW, this.whjgU, copyOf, dfmed.AAWjF6fH);
        }
        if (!ADIKda(u7AVZt5)) {
            dfmed.ezDzCv6(dfmed.LyrUgTu + 1);
            QU1NFV qu1nfv3 = dfmed.AAWjF6fH;
            int UgSSdblux2 = UgSSdblux(u7AVZt5);
            Object[] objArr2 = this.ul9uLJUM;
            if (qu1nfv != qu1nfv3) {
                return new QP2v47NP8(this.f6rOkeW | u7AVZt5, this.whjgU, EffectDef_swMCD5Wa.wZgCypW(objArr2, UgSSdblux2, obj, obj2), qu1nfv3);
            }
            this.ul9uLJUM = EffectDef_swMCD5Wa.wZgCypW(objArr2, UgSSdblux2, obj, obj2);
            this.f6rOkeW |= u7AVZt5;
            return this;
        }
        int rGxYDgGQl = rGxYDgGQl(u7AVZt5);
        QP2v47NP8 rj2oTU = rj2oTU(rGxYDgGQl);
        if (i2 == 30) {
            Aksdoe QsFrG = EffectDef_p54LN8d.QsFrG(EffectDef_p54LN8d.rinpGNjq6(0, rj2oTU.ul9uLJUM.length), 2);
            int i3 = QsFrG.ADIKda;
            int i4 = QsFrG.AAWjF6fH;
            int i5 = QsFrG.QVd7WzeM;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (!EffectDef_kpF3wsvz.efpUr(obj, rj2oTU.ul9uLJUM[i3])) {
                    if (i3 != i4) {
                        i3 += i5;
                    }
                }
                dfmed.ETXmI = rj2oTU.kYyJL6z(i3);
                if (rj2oTU.ezDzCv6 == dfmed.AAWjF6fH) {
                    rj2oTU.ul9uLJUM[i3 + 1] = obj2;
                    ETXmI = rj2oTU;
                } else {
                    dfmed.yzolvGg++;
                    Object[] objArr3 = rj2oTU.ul9uLJUM;
                    Object[] copyOf2 = Arrays.copyOf(objArr3, objArr3.length);
                    copyOf2[i3 + 1] = obj2;
                    ETXmI = new QP2v47NP8(0, 0, copyOf2, dfmed.AAWjF6fH);
                }
                dfmed2 = dfmed;
            }
            dfmed.ezDzCv6(dfmed.LyrUgTu + 1);
            ETXmI = new QP2v47NP8(0, 0, EffectDef_swMCD5Wa.wZgCypW(rj2oTU.ul9uLJUM, 0, obj, obj2), dfmed.AAWjF6fH);
            dfmed2 = dfmed;
        } else {
            dfmed2 = dfmed;
            ETXmI = rj2oTU.ETXmI(i, obj, obj2, i2 + 5, dfmed2);
        }
        return rj2oTU == ETXmI ? this : qLct9R1Ik(rGxYDgGQl, ETXmI, dfmed2.AAWjF6fH);
    }

    public final Object HFMOOd6dn(int i, int i2, Object obj) {
        int u7AVZt5 = 1 << EffectDef_swMCD5Wa.u7AVZt5(i, i2);
        if (pCMOplmOO(u7AVZt5)) {
            int UgSSdblux = UgSSdblux(u7AVZt5);
            if (EffectDef_kpF3wsvz.efpUr(obj, this.ul9uLJUM[UgSSdblux])) {
                return kYyJL6z(UgSSdblux);
            }
            return null;
        }
        if (!ADIKda(u7AVZt5)) {
            return null;
        }
        QP2v47NP8 rj2oTU = rj2oTU(rGxYDgGQl(u7AVZt5));
        if (i2 != 30) {
            return rj2oTU.HFMOOd6dn(i, i2 + 5, obj);
        }
        Aksdoe QsFrG = EffectDef_p54LN8d.QsFrG(EffectDef_p54LN8d.rinpGNjq6(0, rj2oTU.ul9uLJUM.length), 2);
        int i3 = QsFrG.ADIKda;
        int i4 = QsFrG.AAWjF6fH;
        int i5 = QsFrG.QVd7WzeM;
        if ((i5 <= 0 || i3 > i4) && (i5 >= 0 || i4 > i3)) {
            return null;
        }
        while (!EffectDef_kpF3wsvz.efpUr(obj, rj2oTU.ul9uLJUM[i3])) {
            if (i3 == i4) {
                return null;
            }
            i3 += i5;
        }
        return rj2oTU.kYyJL6z(i3);
    }

    public final QP2v47NP8 K9OlLG(int i, int i2, dfMed dfmed) {
        dfmed.ezDzCv6(dfmed.LyrUgTu - 1);
        dfmed.ETXmI = kYyJL6z(i);
        Object[] objArr = this.ul9uLJUM;
        if (objArr.length == 2) {
            return null;
        }
        if (this.ezDzCv6 != dfmed.AAWjF6fH) {
            return new QP2v47NP8(i2 ^ this.f6rOkeW, this.whjgU, EffectDef_swMCD5Wa.K9OlLG(i, objArr), dfmed.AAWjF6fH);
        }
        this.ul9uLJUM = EffectDef_swMCD5Wa.K9OlLG(i, objArr);
        this.f6rOkeW ^= i2;
        return this;
    }

    public final QP2v47NP8 LjzdkTaiR(int i, int i2, QP2v47NP8 qP2v47NP8) {
        Object[] objArr = qP2v47NP8.ul9uLJUM;
        if (objArr.length != 2 || qP2v47NP8.whjgU != 0) {
            Object[] objArr2 = this.ul9uLJUM;
            Object[] copyOf = Arrays.copyOf(objArr2, objArr2.length);
            copyOf[i] = qP2v47NP8;
            return new QP2v47NP8(this.f6rOkeW, this.whjgU, copyOf, null);
        }
        if (this.ul9uLJUM.length == 1) {
            qP2v47NP8.f6rOkeW = this.whjgU;
            return qP2v47NP8;
        }
        int UgSSdblux = UgSSdblux(i2);
        Object[] objArr3 = this.ul9uLJUM;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] copyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        vgE25n5N.ABtCvv(i + 2, i + 1, objArr3.length, copyOf2, copyOf2);
        vgE25n5N.ABtCvv(UgSSdblux + 2, UgSSdblux, i, copyOf2, copyOf2);
        copyOf2[UgSSdblux] = obj;
        copyOf2[UgSSdblux + 1] = obj2;
        return new QP2v47NP8(this.f6rOkeW ^ i2, this.whjgU ^ i2, copyOf2, null);
    }

    public final QP2v47NP8 LyrUgTu(int i, Object obj, int i2, dfMed dfmed) {
        QP2v47NP8 LyrUgTu;
        int u7AVZt5 = 1 << EffectDef_swMCD5Wa.u7AVZt5(i, i2);
        if (pCMOplmOO(u7AVZt5)) {
            int UgSSdblux = UgSSdblux(u7AVZt5);
            if (EffectDef_kpF3wsvz.efpUr(obj, this.ul9uLJUM[UgSSdblux])) {
                return K9OlLG(UgSSdblux, u7AVZt5, dfmed);
            }
        } else if (ADIKda(u7AVZt5)) {
            int rGxYDgGQl = rGxYDgGQl(u7AVZt5);
            QP2v47NP8 rj2oTU = rj2oTU(rGxYDgGQl);
            if (i2 == 30) {
                Aksdoe QsFrG = EffectDef_p54LN8d.QsFrG(EffectDef_p54LN8d.rinpGNjq6(0, rj2oTU.ul9uLJUM.length), 2);
                int i3 = QsFrG.ADIKda;
                int i4 = QsFrG.AAWjF6fH;
                int i5 = QsFrG.QVd7WzeM;
                if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                    while (!EffectDef_kpF3wsvz.efpUr(obj, rj2oTU.ul9uLJUM[i3])) {
                        if (i3 != i4) {
                            i3 += i5;
                        }
                    }
                    LyrUgTu = rj2oTU.QVd7WzeM(i3, dfmed);
                }
                LyrUgTu = rj2oTU;
                break;
            }
            LyrUgTu = rj2oTU.LyrUgTu(i, obj, i2 + 5, dfmed);
            return VqSO4Lt(rj2oTU, LyrUgTu, rGxYDgGQl, u7AVZt5, dfmed.AAWjF6fH);
        }
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00c4, code lost:
    
        if (r14 != null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00d0, code lost:
    
        r14.QVd7WzeM = LjzdkTaiR(r7, r2, (defpackage.QP2v47NP8) r14.QVd7WzeM);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00da, code lost:
    
        return r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00cd, code lost:
    
        if (r14 == null) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final pv O6GpiiET(int i, Object obj, Object obj2, int i2) {
        pv O6GpiiET;
        int i3 = 1;
        int u7AVZt5 = 1 << EffectDef_swMCD5Wa.u7AVZt5(i, i2);
        int i4 = 4;
        int i5 = 0;
        if (pCMOplmOO(u7AVZt5)) {
            int UgSSdblux = UgSSdblux(u7AVZt5);
            if (!EffectDef_kpF3wsvz.efpUr(obj, this.ul9uLJUM[UgSSdblux])) {
                return new pv(new QP2v47NP8(this.f6rOkeW ^ u7AVZt5, this.whjgU | u7AVZt5, f6rOkeW(UgSSdblux, u7AVZt5, i, obj, obj2, i2, null), null), i3, i4);
            }
            if (kYyJL6z(UgSSdblux) != obj2) {
                Object[] objArr = this.ul9uLJUM;
                Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
                copyOf[UgSSdblux + 1] = obj2;
                return new pv(new QP2v47NP8(this.f6rOkeW, this.whjgU, copyOf, null), i5, i4);
            }
        } else {
            if (!ADIKda(u7AVZt5)) {
                return new pv(new QP2v47NP8(u7AVZt5 | this.f6rOkeW, this.whjgU, EffectDef_swMCD5Wa.wZgCypW(this.ul9uLJUM, UgSSdblux(u7AVZt5), obj, obj2), null), i3, i4);
            }
            int rGxYDgGQl = rGxYDgGQl(u7AVZt5);
            QP2v47NP8 rj2oTU = rj2oTU(rGxYDgGQl);
            if (i2 == 30) {
                Aksdoe QsFrG = EffectDef_p54LN8d.QsFrG(EffectDef_p54LN8d.rinpGNjq6(0, rj2oTU.ul9uLJUM.length), 2);
                int i6 = QsFrG.ADIKda;
                int i7 = QsFrG.AAWjF6fH;
                int Ads_i8 = QsFrG.QVd7WzeM;
                if ((Ads_i8 > 0 && i6 <= i7) || (Ads_i8 < 0 && i7 <= i6)) {
                    while (!EffectDef_kpF3wsvz.efpUr(obj, rj2oTU.ul9uLJUM[i6])) {
                        if (i6 != i7) {
                            i6 += Ads_i8;
                        }
                    }
                    if (obj2 == rj2oTU.kYyJL6z(i6)) {
                        O6GpiiET = null;
                    } else {
                        Object[] objArr2 = rj2oTU.ul9uLJUM;
                        Object[] copyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                        copyOf2[i6 + 1] = obj2;
                        O6GpiiET = new pv(new QP2v47NP8(0, 0, copyOf2, null), i5, i4);
                    }
                }
                O6GpiiET = new pv(new QP2v47NP8(0, 0, EffectDef_swMCD5Wa.wZgCypW(rj2oTU.ul9uLJUM, 0, obj, obj2), null), i3, i4);
                break;
            }
            O6GpiiET = rj2oTU.O6GpiiET(i, obj, obj2, i2 + 5);
        }
        return null;
    }

    public final QP2v47NP8 QVd7WzeM(int i, dfMed dfmed) {
        dfmed.ezDzCv6(dfmed.LyrUgTu - 1);
        dfmed.ETXmI = kYyJL6z(i);
        Object[] objArr = this.ul9uLJUM;
        if (objArr.length == 2) {
            return null;
        }
        if (this.ezDzCv6 != dfmed.AAWjF6fH) {
            return new QP2v47NP8(0, 0, EffectDef_swMCD5Wa.K9OlLG(i, objArr), dfmed.AAWjF6fH);
        }
        this.ul9uLJUM = EffectDef_swMCD5Wa.K9OlLG(i, objArr);
        return this;
    }

    public final int UgSSdblux(int i) {
        return Integer.bitCount(this.f6rOkeW & (i - 1)) * 2;
    }

    public final QP2v47NP8 VqSO4Lt(QP2v47NP8 qP2v47NP8, QP2v47NP8 qP2v47NP82, int i, int i2, QU1NFV qu1nfv) {
        QU1NFV qu1nfv2 = this.ezDzCv6;
        if (qP2v47NP82 != null) {
            return (qu1nfv2 == qu1nfv || qP2v47NP8 != qP2v47NP82) ? qLct9R1Ik(i, qP2v47NP82, qu1nfv) : this;
        }
        Object[] objArr = this.ul9uLJUM;
        if (objArr.length == 1) {
            return null;
        }
        if (qu1nfv2 != qu1nfv) {
            return new QP2v47NP8(this.f6rOkeW, this.whjgU ^ i2, EffectDef_swMCD5Wa.VqSO4Lt(i, objArr), qu1nfv);
        }
        this.ul9uLJUM = EffectDef_swMCD5Wa.VqSO4Lt(i, objArr);
        this.whjgU ^= i2;
        return this;
    }

    public final boolean ezDzCv6(Object obj) {
        Aksdoe QsFrG = EffectDef_p54LN8d.QsFrG(EffectDef_p54LN8d.rinpGNjq6(0, this.ul9uLJUM.length), 2);
        int i = QsFrG.ADIKda;
        int i2 = QsFrG.AAWjF6fH;
        int i3 = QsFrG.QVd7WzeM;
        if ((i3 > 0 && i <= i2) || (i3 < 0 && i2 <= i)) {
            while (!EffectDef_kpF3wsvz.efpUr(obj, this.ul9uLJUM[i])) {
                if (i != i2) {
                    i += i3;
                }
            }
            return true;
        }
        return false;
    }

    public final Object[] f6rOkeW(int i, int i2, int i3, Object obj, Object obj2, int i4, QU1NFV qu1nfv) {
        Object obj3 = this.ul9uLJUM[i];
        QP2v47NP8 AAWjF6fH = AAWjF6fH(obj3 != null ? obj3.hashCode() : 0, obj3, kYyJL6z(i), i3, obj, obj2, i4 + 5, qu1nfv);
        int rGxYDgGQl = rGxYDgGQl(i2);
        int i5 = rGxYDgGQl + 1;
        Object[] objArr = this.ul9uLJUM;
        Object[] objArr2 = new Object[objArr.length - 1];
        vgE25n5N.nRQYckxJL(0, i, 6, objArr, objArr2);
        vgE25n5N.ABtCvv(i, i + 2, i5, objArr, objArr2);
        objArr2[rGxYDgGQl - 1] = AAWjF6fH;
        vgE25n5N.ABtCvv(rGxYDgGQl, i5, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public final Object kYyJL6z(int i) {
        return this.ul9uLJUM[i + 1];
    }

    public final boolean l844Z(QP2v47NP8 qP2v47NP8) {
        if (this == qP2v47NP8) {
            return true;
        }
        if (this.whjgU == qP2v47NP8.whjgU && this.f6rOkeW == qP2v47NP8.f6rOkeW) {
            int length = this.ul9uLJUM.length;
            for (int i = 0; i < length; i++) {
                if (this.ul9uLJUM[i] == qP2v47NP8.ul9uLJUM[i]) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean pCMOplmOO(int i) {
        return (this.f6rOkeW & i) != 0;
    }

    public final QP2v47NP8 qLct9R1Ik(int i, QP2v47NP8 qP2v47NP8, QU1NFV qu1nfv) {
        Object[] objArr = this.ul9uLJUM;
        if (objArr.length == 1 && qP2v47NP8.ul9uLJUM.length == 2 && qP2v47NP8.whjgU == 0) {
            qP2v47NP8.f6rOkeW = this.whjgU;
            return qP2v47NP8;
        }
        if (this.ezDzCv6 == qu1nfv) {
            objArr[i] = qP2v47NP8;
            return this;
        }
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        copyOf[i] = qP2v47NP8;
        return new QP2v47NP8(this.f6rOkeW, this.whjgU, copyOf, qu1nfv);
    }

    public final int rGxYDgGQl(int i) {
        return (this.ul9uLJUM.length - 1) - Integer.bitCount(this.whjgU & (i - 1));
    }

    public final QP2v47NP8 rj2oTU(int i) {
        Object obj = this.ul9uLJUM[i];
        obj.getClass();
        return (QP2v47NP8) obj;
    }

    public final boolean ul9uLJUM(int i, int i2, Object obj) {
        int u7AVZt5 = 1 << EffectDef_swMCD5Wa.u7AVZt5(i, i2);
        if (pCMOplmOO(u7AVZt5)) {
            return EffectDef_kpF3wsvz.efpUr(obj, this.ul9uLJUM[UgSSdblux(u7AVZt5)]);
        }
        if (!ADIKda(u7AVZt5)) {
            return false;
        }
        QP2v47NP8 rj2oTU = rj2oTU(rGxYDgGQl(u7AVZt5));
        return i2 == 30 ? rj2oTU.ezDzCv6(obj) : rj2oTU.ul9uLJUM(i, i2 + 5, obj);
    }

    public final QP2v47NP8 v1apS(int i, int i2, Object obj) {
        QP2v47NP8 v1apS;
        int u7AVZt5 = 1 << EffectDef_swMCD5Wa.u7AVZt5(i, i2);
        if (pCMOplmOO(u7AVZt5)) {
            int UgSSdblux = UgSSdblux(u7AVZt5);
            if (!EffectDef_kpF3wsvz.efpUr(obj, this.ul9uLJUM[UgSSdblux])) {
                return this;
            }
            Object[] objArr = this.ul9uLJUM;
            if (objArr.length != 2) {
                return new QP2v47NP8(this.f6rOkeW ^ u7AVZt5, this.whjgU, EffectDef_swMCD5Wa.K9OlLG(UgSSdblux, objArr), null);
            }
        } else {
            if (!ADIKda(u7AVZt5)) {
                return this;
            }
            int rGxYDgGQl = rGxYDgGQl(u7AVZt5);
            QP2v47NP8 rj2oTU = rj2oTU(rGxYDgGQl);
            if (i2 == 30) {
                Aksdoe QsFrG = EffectDef_p54LN8d.QsFrG(EffectDef_p54LN8d.rinpGNjq6(0, rj2oTU.ul9uLJUM.length), 2);
                int i3 = QsFrG.ADIKda;
                int i4 = QsFrG.AAWjF6fH;
                int i5 = QsFrG.QVd7WzeM;
                if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                    while (!EffectDef_kpF3wsvz.efpUr(obj, rj2oTU.ul9uLJUM[i3])) {
                        if (i3 != i4) {
                            i3 += i5;
                        }
                    }
                    Object[] objArr2 = rj2oTU.ul9uLJUM;
                    v1apS = objArr2.length == 2 ? null : new QP2v47NP8(0, 0, EffectDef_swMCD5Wa.K9OlLG(i3, objArr2), null);
                }
                v1apS = rj2oTU;
                break;
            }
            v1apS = rj2oTU.v1apS(i, i2 + 5, obj);
            if (v1apS != null) {
                return rj2oTU != v1apS ? LjzdkTaiR(rGxYDgGQl, u7AVZt5, v1apS) : this;
            }
            Object[] objArr3 = this.ul9uLJUM;
            if (objArr3.length != 1) {
                return new QP2v47NP8(this.f6rOkeW, this.whjgU ^ u7AVZt5, EffectDef_swMCD5Wa.VqSO4Lt(rGxYDgGQl, objArr3), null);
            }
        }
        return null;
    }

    public final QP2v47NP8 wZgCypW(int i, Object obj, Object obj2, int i2, dfMed dfmed) {
        dfMed dfmed2;
        QP2v47NP8 wZgCypW;
        int u7AVZt5 = 1 << EffectDef_swMCD5Wa.u7AVZt5(i, i2);
        if (pCMOplmOO(u7AVZt5)) {
            int UgSSdblux = UgSSdblux(u7AVZt5);
            return (EffectDef_kpF3wsvz.efpUr(obj, this.ul9uLJUM[UgSSdblux]) && EffectDef_kpF3wsvz.efpUr(obj2, kYyJL6z(UgSSdblux))) ? K9OlLG(UgSSdblux, u7AVZt5, dfmed) : this;
        }
        if (!ADIKda(u7AVZt5)) {
            return this;
        }
        int rGxYDgGQl = rGxYDgGQl(u7AVZt5);
        QP2v47NP8 rj2oTU = rj2oTU(rGxYDgGQl);
        if (i2 == 30) {
            Aksdoe QsFrG = EffectDef_p54LN8d.QsFrG(EffectDef_p54LN8d.rinpGNjq6(0, rj2oTU.ul9uLJUM.length), 2);
            int i3 = QsFrG.ADIKda;
            int i4 = QsFrG.AAWjF6fH;
            int i5 = QsFrG.QVd7WzeM;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (true) {
                    if (!EffectDef_kpF3wsvz.efpUr(obj, rj2oTU.ul9uLJUM[i3]) || !EffectDef_kpF3wsvz.efpUr(obj2, rj2oTU.kYyJL6z(i3))) {
                        if (i3 == i4) {
                            break;
                        }
                        i3 += i5;
                    } else {
                        wZgCypW = rj2oTU.QVd7WzeM(i3, dfmed);
                        break;
                    }
                }
                dfmed2 = dfmed;
            }
            wZgCypW = rj2oTU;
            dfmed2 = dfmed;
        } else {
            dfmed2 = dfmed;
            wZgCypW = rj2oTU.wZgCypW(i, obj, obj2, i2 + 5, dfmed2);
        }
        return VqSO4Lt(rj2oTU, wZgCypW, rGxYDgGQl, u7AVZt5, dfmed2.AAWjF6fH);
    }

    public final int whjgU() {
        if (this.whjgU == 0) {
            return this.ul9uLJUM.length / 2;
        }
        int bitCount = Integer.bitCount(this.f6rOkeW);
        int length = this.ul9uLJUM.length;
        for (int i = bitCount * 2; i < length; i++) {
            bitCount += rj2oTU(i).whjgU();
        }
        return bitCount;
    }

    public final QP2v47NP8 yzolvGg(QP2v47NP8 qP2v47NP8, int i, CF1gB cF1gB, dfMed dfmed) {
        Object[] objArr;
        QP2v47NP8 AAWjF6fH;
        if (this == qP2v47NP8) {
            cF1gB.f6rOkeW += whjgU();
            return this;
        }
        int i2 = 0;
        if (i > 30) {
            QU1NFV qu1nfv = dfmed.AAWjF6fH;
            int i3 = qP2v47NP8.whjgU;
            Object[] objArr2 = this.ul9uLJUM;
            Object[] copyOf = Arrays.copyOf(objArr2, objArr2.length + qP2v47NP8.ul9uLJUM.length);
            int length = this.ul9uLJUM.length;
            Aksdoe QsFrG = EffectDef_p54LN8d.QsFrG(EffectDef_p54LN8d.rinpGNjq6(0, qP2v47NP8.ul9uLJUM.length), 2);
            int i4 = QsFrG.ADIKda;
            int i5 = QsFrG.AAWjF6fH;
            int i6 = QsFrG.QVd7WzeM;
            if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                while (true) {
                    if (ezDzCv6(qP2v47NP8.ul9uLJUM[i4])) {
                        cF1gB.f6rOkeW++;
                    } else {
                        Object[] objArr3 = qP2v47NP8.ul9uLJUM;
                        copyOf[length] = objArr3[i4];
                        copyOf[length + 1] = objArr3[i4 + 1];
                        length += 2;
                    }
                    if (i4 == i5) {
                        break;
                    }
                    i4 += i6;
                }
            }
            if (length != this.ul9uLJUM.length) {
                return length == qP2v47NP8.ul9uLJUM.length ? qP2v47NP8 : length == copyOf.length ? new QP2v47NP8(0, 0, copyOf, qu1nfv) : new QP2v47NP8(0, 0, Arrays.copyOf(copyOf, length), qu1nfv);
            }
        } else {
            int i7 = this.whjgU | qP2v47NP8.whjgU;
            int Ads_i8 = this.f6rOkeW;
            int UI_i9 = qP2v47NP8.f6rOkeW;
            int i10 = (Ads_i8 ^ UI_i9) & (~i7);
            int i11 = Ads_i8 & UI_i9;
            int i12 = i10;
            while (i11 != 0) {
                int lowestOneBit = Integer.lowestOneBit(i11);
                if (EffectDef_kpF3wsvz.efpUr(this.ul9uLJUM[UgSSdblux(lowestOneBit)], qP2v47NP8.ul9uLJUM[qP2v47NP8.UgSSdblux(lowestOneBit)])) {
                    i12 |= lowestOneBit;
                } else {
                    i7 |= lowestOneBit;
                }
                i11 ^= lowestOneBit;
            }
            if ((i7 & i12) != 0) {
                brlA9J.whjgU("Check failed.");
            }
            QP2v47NP8 qP2v47NP82 = (EffectDef_kpF3wsvz.efpUr(this.ezDzCv6, dfmed.AAWjF6fH) && this.f6rOkeW == i12 && this.whjgU == i7) ? this : new QP2v47NP8(i12, i7, new Object[Integer.bitCount(i7) + (Integer.bitCount(i12) * 2)], null);
            int i13 = i7;
            int i14 = 0;
            while (i13 != 0) {
                int lowestOneBit2 = Integer.lowestOneBit(i13);
                Object[] objArr4 = qP2v47NP82.ul9uLJUM;
                int length2 = (objArr4.length - 1) - i14;
                if (ADIKda(lowestOneBit2)) {
                    AAWjF6fH = rj2oTU(rGxYDgGQl(lowestOneBit2));
                    if (qP2v47NP8.ADIKda(lowestOneBit2)) {
                        AAWjF6fH = AAWjF6fH.yzolvGg(qP2v47NP8.rj2oTU(qP2v47NP8.rGxYDgGQl(lowestOneBit2)), i + 5, cF1gB, dfmed);
                        objArr = objArr4;
                    } else if (qP2v47NP8.pCMOplmOO(lowestOneBit2)) {
                        int UgSSdblux = qP2v47NP8.UgSSdblux(lowestOneBit2);
                        Object obj = qP2v47NP8.ul9uLJUM[UgSSdblux];
                        Object kYyJL6z = qP2v47NP8.kYyJL6z(UgSSdblux);
                        int i15 = dfmed.LyrUgTu;
                        objArr = objArr4;
                        AAWjF6fH = AAWjF6fH.ETXmI(obj != null ? obj.hashCode() : i2, obj, kYyJL6z, i + 5, dfmed);
                        if (dfmed.LyrUgTu == i15) {
                            cF1gB.f6rOkeW++;
                        }
                    } else {
                        objArr = objArr4;
                    }
                } else {
                    objArr = objArr4;
                    if (qP2v47NP8.ADIKda(lowestOneBit2)) {
                        QP2v47NP8 rj2oTU = qP2v47NP8.rj2oTU(qP2v47NP8.rGxYDgGQl(lowestOneBit2));
                        if (pCMOplmOO(lowestOneBit2)) {
                            int UgSSdblux2 = UgSSdblux(lowestOneBit2);
                            Object obj2 = this.ul9uLJUM[UgSSdblux2];
                            int i16 = i + 5;
                            if (rj2oTU.ul9uLJUM(obj2 != null ? obj2.hashCode() : 0, i16, obj2)) {
                                cF1gB.f6rOkeW++;
                            } else {
                                AAWjF6fH = rj2oTU.ETXmI(obj2 != null ? obj2.hashCode() : 0, obj2, kYyJL6z(UgSSdblux2), i16, dfmed);
                            }
                        }
                        AAWjF6fH = rj2oTU;
                    } else {
                        int UgSSdblux3 = UgSSdblux(lowestOneBit2);
                        Object obj3 = this.ul9uLJUM[UgSSdblux3];
                        Object kYyJL6z2 = kYyJL6z(UgSSdblux3);
                        int UgSSdblux4 = qP2v47NP8.UgSSdblux(lowestOneBit2);
                        Object obj4 = qP2v47NP8.ul9uLJUM[UgSSdblux4];
                        AAWjF6fH = AAWjF6fH(obj3 != null ? obj3.hashCode() : 0, obj3, kYyJL6z2, obj4 != null ? obj4.hashCode() : 0, obj4, qP2v47NP8.kYyJL6z(UgSSdblux4), i + 5, dfmed.AAWjF6fH);
                    }
                }
                objArr[length2] = AAWjF6fH;
                i14++;
                i13 ^= lowestOneBit2;
                i2 = 0;
            }
            int i17 = 0;
            while (i12 != 0) {
                int lowestOneBit3 = Integer.lowestOneBit(i12);
                int i18 = i17 * 2;
                if (qP2v47NP8.pCMOplmOO(lowestOneBit3)) {
                    int UgSSdblux5 = qP2v47NP8.UgSSdblux(lowestOneBit3);
                    Object[] objArr5 = qP2v47NP82.ul9uLJUM;
                    objArr5[i18] = qP2v47NP8.ul9uLJUM[UgSSdblux5];
                    objArr5[i18 + 1] = qP2v47NP8.kYyJL6z(UgSSdblux5);
                    if (pCMOplmOO(lowestOneBit3)) {
                        cF1gB.f6rOkeW++;
                    }
                } else {
                    int UgSSdblux6 = UgSSdblux(lowestOneBit3);
                    Object[] objArr6 = qP2v47NP82.ul9uLJUM;
                    objArr6[i18] = this.ul9uLJUM[UgSSdblux6];
                    objArr6[i18 + 1] = kYyJL6z(UgSSdblux6);
                }
                i17++;
                i12 ^= lowestOneBit3;
            }
            if (!l844Z(qP2v47NP82)) {
                return qP2v47NP8.l844Z(qP2v47NP82) ? qP2v47NP8 : qP2v47NP82;
            }
        }
        return this;
    }
}
