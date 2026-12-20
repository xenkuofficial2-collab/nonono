package defpackage;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import org.mozilla.javascript.Parser;

/* loaded from: classes2.dex */
public final class ZsGXTw2sM implements mbcmDHmU {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public int ETXmI;
    public int QVd7WzeM;
    public Object yzolvGg;

    public ZsGXTw2sM(int i) {
        this.ADIKda = i;
        switch (i) {
            case 5:
                this.ETXmI = 0;
                this.yzolvGg = new uvAWn[100];
                break;
            case 6:
                this.ETXmI = 7;
                this.yzolvGg = new int[8];
                break;
        }
    }

    public static void CaRhJh1(int i) {
        if ((i & 7) != 0) {
            throw Fjel5.UgSSdblux();
        }
    }

    public static void QsFrG(int i) {
        if ((i & 3) != 0) {
            throw Fjel5.UgSSdblux();
        }
    }

    public static final void RB9Whqf(int i) {
        if ((i & 7) == 0) {
            return;
        }
        Analytics_BvM6dqV.yzolvGg("Failed to parse the message.");
    }

    public static final void hnbcH(int i) {
        if ((i & 3) == 0) {
            return;
        }
        Analytics_BvM6dqV.yzolvGg("Failed to parse the message.");
    }

    public void A05T2PMh(yNnLs ynnls) {
        int efpUr;
        IkXwYNXjC ikXwYNXjC = (IkXwYNXjC) this.yzolvGg;
        int i = this.AAWjF6fH & 7;
        if (i == 0) {
            do {
                ((sql4C0wYA) ynnls).add(Long.valueOf(ikXwYNXjC.YjE2wtb2()));
                if (ikXwYNXjC.ul9uLJUM()) {
                    return;
                } else {
                    efpUr = ikXwYNXjC.efpUr();
                }
            } while (efpUr == this.AAWjF6fH);
            this.ETXmI = efpUr;
            return;
        }
        if (i != 2) {
            throw aQyFXlK.whjgU();
        }
        int ezDzCv6 = ikXwYNXjC.ezDzCv6() + ikXwYNXjC.wG8XtF();
        do {
            ((sql4C0wYA) ynnls).add(Long.valueOf(ikXwYNXjC.YjE2wtb2()));
        } while (ikXwYNXjC.ezDzCv6() < ezDzCv6);
        Je7HgT(ezDzCv6);
    }

    public void AAWjF6fH(Object obj, XLjnt xLjnt, fYN1hXXHC fyn1hxxhc) {
        IkXwYNXjC ikXwYNXjC = (IkXwYNXjC) this.yzolvGg;
        int wG8XtF = ikXwYNXjC.wG8XtF();
        if (ikXwYNXjC.ADIKda >= 100) {
            throw new aQyFXlK("Protocol message had too many levels Ads_of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int QVd7WzeM = ikXwYNXjC.QVd7WzeM(wG8XtF);
        ikXwYNXjC.ADIKda++;
        xLjnt.l844Z(obj, this, fyn1hxxhc);
        ikXwYNXjC.whjgU(0);
        ikXwYNXjC.ADIKda--;
        ikXwYNXjC.AAWjF6fH(QVd7WzeM);
    }

    public void ABtCvv(List list) {
        int JDp16;
        int JDp162;
        KZyfnzK kZyfnzK = (KZyfnzK) this.yzolvGg;
        boolean Ads_z = list instanceof cfsmx7;
        int i = this.AAWjF6fH;
        if (!Ads_z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(kZyfnzK.rDKpR1()));
                    if (kZyfnzK.HFMOOd6dn()) {
                        return;
                    } else {
                        JDp16 = kZyfnzK.JDp16();
                    }
                } while (JDp16 == this.AAWjF6fH);
                this.ETXmI = JDp16;
                return;
            }
            if (i2 != 2) {
                throw Fjel5.ezDzCv6();
            }
            int UgSSdblux = kZyfnzK.UgSSdblux() + kZyfnzK.rDKpR1();
            do {
                list.add(Integer.valueOf(kZyfnzK.rDKpR1()));
            } while (kZyfnzK.UgSSdblux() < UgSSdblux);
            Je7HgT(UgSSdblux);
            return;
        }
        cfsmx7 cfsmx7Var = (cfsmx7) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                cfsmx7Var.UgSSdblux(kZyfnzK.rDKpR1());
                if (kZyfnzK.HFMOOd6dn()) {
                    return;
                } else {
                    JDp162 = kZyfnzK.JDp16();
                }
            } while (JDp162 == this.AAWjF6fH);
            this.ETXmI = JDp162;
            return;
        }
        if (i3 != 2) {
            throw Fjel5.ezDzCv6();
        }
        int UgSSdblux2 = kZyfnzK.UgSSdblux() + kZyfnzK.rDKpR1();
        do {
            cfsmx7Var.UgSSdblux(kZyfnzK.rDKpR1());
        } while (kZyfnzK.UgSSdblux() < UgSSdblux2);
        Je7HgT(UgSSdblux2);
    }

    public void ADIKda(Object obj, W9I6SzU w9I6SzU, MKhzAcm mKhzAcm) {
        KZyfnzK kZyfnzK = (KZyfnzK) this.yzolvGg;
        int rDKpR1 = kZyfnzK.rDKpR1();
        if (kZyfnzK.f6rOkeW >= 100) {
            throw new Fjel5("Protocol message had too many levels Ads_of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int QVd7WzeM = kZyfnzK.QVd7WzeM(rDKpR1);
        kZyfnzK.f6rOkeW++;
        w9I6SzU.pCMOplmOO(obj, this, mKhzAcm);
        kZyfnzK.f6rOkeW(0);
        kZyfnzK.f6rOkeW--;
        kZyfnzK.AAWjF6fH(QVd7WzeM);
    }

    public void BeCsUfuE(yNnLs ynnls) {
        int efpUr;
        IkXwYNXjC ikXwYNXjC = (IkXwYNXjC) this.yzolvGg;
        int i = this.AAWjF6fH & 7;
        if (i == 2) {
            int wG8XtF = ikXwYNXjC.wG8XtF();
            if ((wG8XtF & 3) != 0) {
                throw new aQyFXlK("Failed to parse the message.");
            }
            int ezDzCv6 = ikXwYNXjC.ezDzCv6() + wG8XtF;
            do {
                ((sql4C0wYA) ynnls).add(Integer.valueOf(ikXwYNXjC.O6GpiiET()));
            } while (ikXwYNXjC.ezDzCv6() < ezDzCv6);
            return;
        }
        if (i != 5) {
            throw aQyFXlK.whjgU();
        }
        do {
            ((sql4C0wYA) ynnls).add(Integer.valueOf(ikXwYNXjC.O6GpiiET()));
            if (ikXwYNXjC.ul9uLJUM()) {
                return;
            } else {
                efpUr = ikXwYNXjC.efpUr();
            }
        } while (efpUr == this.AAWjF6fH);
        this.ETXmI = efpUr;
    }

    public int DVehOvVpO() {
        int i = this.ETXmI;
        if (i != 0) {
            this.AAWjF6fH = i;
            this.ETXmI = 0;
        } else {
            i = ((tm1) this.yzolvGg).ADIKda();
            this.AAWjF6fH = i;
        }
        if (i == 0 || i == this.QVd7WzeM) {
            return Integer.MAX_VALUE;
        }
        return i >>> 3;
    }

    public void DeqBrqJkz(List list) {
        int JDp16;
        int JDp162;
        KZyfnzK kZyfnzK = (KZyfnzK) this.yzolvGg;
        boolean Ads_z = list instanceof HR4BK;
        int i = this.AAWjF6fH;
        if (!Ads_z) {
            int i2 = i & 7;
            if (i2 == 1) {
                do {
                    list.add(Long.valueOf(kZyfnzK.nccOKIk2y()));
                    if (kZyfnzK.HFMOOd6dn()) {
                        return;
                    } else {
                        JDp16 = kZyfnzK.JDp16();
                    }
                } while (JDp16 == this.AAWjF6fH);
                this.ETXmI = JDp16;
                return;
            }
            if (i2 != 2) {
                throw Fjel5.ezDzCv6();
            }
            int rDKpR1 = kZyfnzK.rDKpR1();
            CaRhJh1(rDKpR1);
            int UgSSdblux = kZyfnzK.UgSSdblux() + rDKpR1;
            do {
                list.add(Long.valueOf(kZyfnzK.nccOKIk2y()));
            } while (kZyfnzK.UgSSdblux() < UgSSdblux);
            return;
        }
        HR4BK hr4bk = (HR4BK) list;
        int i3 = i & 7;
        if (i3 == 1) {
            do {
                hr4bk.UgSSdblux(kZyfnzK.nccOKIk2y());
                if (kZyfnzK.HFMOOd6dn()) {
                    return;
                } else {
                    JDp162 = kZyfnzK.JDp16();
                }
            } while (JDp162 == this.AAWjF6fH);
            this.ETXmI = JDp162;
            return;
        }
        if (i3 != 2) {
            throw Fjel5.ezDzCv6();
        }
        int rDKpR12 = kZyfnzK.rDKpR1();
        CaRhJh1(rDKpR12);
        int UgSSdblux2 = kZyfnzK.UgSSdblux() + rDKpR12;
        do {
            hr4bk.UgSSdblux(kZyfnzK.nccOKIk2y());
        } while (kZyfnzK.UgSSdblux() < UgSSdblux2);
    }

    @Override // defpackage.mbcmDHmU
    /* renamed from: ETXmI */
    public synchronized void mo2ETXmI() {
        int i = this.AAWjF6fH;
        String str = to0.f6rOkeW;
        int max = Math.max(0, ((i + 65535) / Parser.ARGC_LIMIT) - this.QVd7WzeM);
        int i2 = this.ETXmI;
        if (max >= i2) {
            return;
        }
        Arrays.fill((uvAWn[]) this.yzolvGg, max, i2, (Object) null);
        this.ETXmI = max;
    }

    public void EdgpIq(yNnLs ynnls) {
        int efpUr;
        IkXwYNXjC ikXwYNXjC = (IkXwYNXjC) this.yzolvGg;
        int i = this.AAWjF6fH & 7;
        if (i == 0) {
            do {
                ((sql4C0wYA) ynnls).add(Integer.valueOf(ikXwYNXjC.wG8XtF()));
                if (ikXwYNXjC.ul9uLJUM()) {
                    return;
                } else {
                    efpUr = ikXwYNXjC.efpUr();
                }
            } while (efpUr == this.AAWjF6fH);
            this.ETXmI = efpUr;
            return;
        }
        if (i != 2) {
            throw aQyFXlK.whjgU();
        }
        int ezDzCv6 = ikXwYNXjC.ezDzCv6() + ikXwYNXjC.wG8XtF();
        do {
            ((sql4C0wYA) ynnls).add(Integer.valueOf(ikXwYNXjC.wG8XtF()));
        } while (ikXwYNXjC.ezDzCv6() < ezDzCv6);
        Je7HgT(ezDzCv6);
    }

    public void HFMOOd6dn(Object obj, W9I6SzU w9I6SzU, MKhzAcm mKhzAcm) {
        int i = this.QVd7WzeM;
        this.QVd7WzeM = ((this.AAWjF6fH >>> 3) << 3) | 4;
        try {
            w9I6SzU.pCMOplmOO(obj, this, mKhzAcm);
            if (this.AAWjF6fH == this.QVd7WzeM) {
            } else {
                throw Fjel5.UgSSdblux();
            }
        } finally {
            this.QVd7WzeM = i;
        }
    }

    public void HyZdy(yNnLs ynnls) {
        int efpUr;
        IkXwYNXjC ikXwYNXjC = (IkXwYNXjC) this.yzolvGg;
        int i = this.AAWjF6fH & 7;
        if (i == 1) {
            do {
                ((sql4C0wYA) ynnls).add(Long.valueOf(ikXwYNXjC.v1apS()));
                if (ikXwYNXjC.ul9uLJUM()) {
                    return;
                } else {
                    efpUr = ikXwYNXjC.efpUr();
                }
            } while (efpUr == this.AAWjF6fH);
            this.ETXmI = efpUr;
            return;
        }
        if (i != 2) {
            throw aQyFXlK.whjgU();
        }
        int wG8XtF = ikXwYNXjC.wG8XtF();
        if ((wG8XtF & 7) != 0) {
            throw new aQyFXlK("Failed to parse the message.");
        }
        int ezDzCv6 = ikXwYNXjC.ezDzCv6() + wG8XtF;
        do {
            ((sql4C0wYA) ynnls).add(Long.valueOf(ikXwYNXjC.v1apS()));
        } while (ikXwYNXjC.ezDzCv6() < ezDzCv6);
    }

    public void ICM9sxe(ln1 ln1Var) {
        int ADIKda;
        int i;
        tm1 tm1Var = (tm1) this.yzolvGg;
        boolean Ads_z = ln1Var instanceof un1;
        int i2 = this.AAWjF6fH;
        if (Ads_z) {
            un1 un1Var = (un1) ln1Var;
            int i3 = i2 & 7;
            if (i3 != 1) {
                if (i3 != 2) {
                    Analytics_BvM6dqV.AAWjF6fH();
                    return;
                }
                int LjzdkTaiR = tm1Var.LjzdkTaiR();
                RB9Whqf(LjzdkTaiR);
                int l844Z = tm1Var.l844Z() + LjzdkTaiR;
                do {
                    un1Var.pCMOplmOO(tm1Var.nccOKIk2y());
                } while (tm1Var.l844Z() < l844Z);
                return;
            }
            do {
                un1Var.pCMOplmOO(tm1Var.nccOKIk2y());
                if (tm1Var.ul9uLJUM()) {
                    return;
                } else {
                    i = tm1Var.ADIKda();
                }
            } while (i == this.AAWjF6fH);
        } else {
            int i4 = i2 & 7;
            if (i4 != 1) {
                if (i4 != 2) {
                    Analytics_BvM6dqV.AAWjF6fH();
                    return;
                }
                int LjzdkTaiR2 = tm1Var.LjzdkTaiR();
                RB9Whqf(LjzdkTaiR2);
                int l844Z2 = tm1Var.l844Z() + LjzdkTaiR2;
                do {
                    ln1Var.add(Long.valueOf(tm1Var.nccOKIk2y()));
                } while (tm1Var.l844Z() < l844Z2);
                return;
            }
            do {
                ln1Var.add(Long.valueOf(tm1Var.nccOKIk2y()));
                if (tm1Var.ul9uLJUM()) {
                    return;
                } else {
                    ADIKda = tm1Var.ADIKda();
                }
            } while (ADIKda == this.AAWjF6fH);
            i = ADIKda;
        }
        this.ETXmI = i;
    }

    public Object IexGxNR(Class cls, MKhzAcm mKhzAcm) {
        nRQYckxJL(2);
        W9I6SzU f6rOkeW = KKRRdgraZ.ezDzCv6.f6rOkeW(cls);
        Object ul9uLJUM = f6rOkeW.ul9uLJUM();
        ADIKda(ul9uLJUM, f6rOkeW, mKhzAcm);
        f6rOkeW.whjgU(ul9uLJUM);
        return ul9uLJUM;
    }

    public void IlzY9q(ln1 ln1Var) {
        int ADIKda;
        int i;
        tm1 tm1Var = (tm1) this.yzolvGg;
        boolean Ads_z = ln1Var instanceof fn1;
        int i2 = this.AAWjF6fH;
        if (Ads_z) {
            fn1 fn1Var = (fn1) ln1Var;
            int i3 = i2 & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    Analytics_BvM6dqV.AAWjF6fH();
                    return;
                }
                int l844Z = tm1Var.l844Z() + tm1Var.LjzdkTaiR();
                do {
                    fn1Var.ETXmI(tm1Var.kYyJL6z());
                } while (tm1Var.l844Z() < l844Z);
                qKXwb9(l844Z);
                return;
            }
            do {
                fn1Var.ETXmI(tm1Var.kYyJL6z());
                if (tm1Var.ul9uLJUM()) {
                    return;
                } else {
                    i = tm1Var.ADIKda();
                }
            } while (i == this.AAWjF6fH);
        } else {
            int i4 = i2 & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    Analytics_BvM6dqV.AAWjF6fH();
                    return;
                }
                int l844Z2 = tm1Var.l844Z() + tm1Var.LjzdkTaiR();
                do {
                    ln1Var.add(Integer.valueOf(tm1Var.kYyJL6z()));
                } while (tm1Var.l844Z() < l844Z2);
                qKXwb9(l844Z2);
                return;
            }
            do {
                ln1Var.add(Integer.valueOf(tm1Var.kYyJL6z()));
                if (tm1Var.ul9uLJUM()) {
                    return;
                } else {
                    ADIKda = tm1Var.ADIKda();
                }
            } while (ADIKda == this.AAWjF6fH);
            i = ADIKda;
        }
        this.ETXmI = i;
    }

    public void JDp16(List list) {
        int JDp16;
        int JDp162;
        KZyfnzK kZyfnzK = (KZyfnzK) this.yzolvGg;
        boolean Ads_z = list instanceof qV83AYDN7;
        int i = this.AAWjF6fH;
        if (!Ads_z) {
            int i2 = i & 7;
            if (i2 == 2) {
                int rDKpR1 = kZyfnzK.rDKpR1();
                QsFrG(rDKpR1);
                int UgSSdblux = kZyfnzK.UgSSdblux() + rDKpR1;
                do {
                    list.add(Float.valueOf(kZyfnzK.qLct9R1Ik()));
                } while (kZyfnzK.UgSSdblux() < UgSSdblux);
                return;
            }
            if (i2 != 5) {
                throw Fjel5.ezDzCv6();
            }
            do {
                list.add(Float.valueOf(kZyfnzK.qLct9R1Ik()));
                if (kZyfnzK.HFMOOd6dn()) {
                    return;
                } else {
                    JDp16 = kZyfnzK.JDp16();
                }
            } while (JDp16 == this.AAWjF6fH);
            this.ETXmI = JDp16;
            return;
        }
        qV83AYDN7 qv83aydn7 = (qV83AYDN7) list;
        int i3 = i & 7;
        if (i3 == 2) {
            int rDKpR12 = kZyfnzK.rDKpR1();
            QsFrG(rDKpR12);
            int UgSSdblux2 = kZyfnzK.UgSSdblux() + rDKpR12;
            do {
                qv83aydn7.UgSSdblux(kZyfnzK.qLct9R1Ik());
            } while (kZyfnzK.UgSSdblux() < UgSSdblux2);
            return;
        }
        if (i3 != 5) {
            throw Fjel5.ezDzCv6();
        }
        do {
            qv83aydn7.UgSSdblux(kZyfnzK.qLct9R1Ik());
            if (kZyfnzK.HFMOOd6dn()) {
                return;
            } else {
                JDp162 = kZyfnzK.JDp16();
            }
        } while (JDp162 == this.AAWjF6fH);
        this.ETXmI = JDp162;
    }

    public void JYycKj(ln1 ln1Var, ho1 ho1Var, xm1 xm1Var) {
        int ADIKda;
        int i = this.AAWjF6fH;
        if ((i & 7) != 3) {
            Analytics_BvM6dqV.AAWjF6fH();
            return;
        }
        do {
            en1 f6rOkeW = ho1Var.f6rOkeW();
            Jtx7w0m(f6rOkeW, ho1Var, xm1Var);
            ho1Var.ezDzCv6(f6rOkeW);
            ln1Var.add(f6rOkeW);
            tm1 tm1Var = (tm1) this.yzolvGg;
            if (tm1Var.ul9uLJUM() || this.ETXmI != 0) {
                return;
            } else {
                ADIKda = tm1Var.ADIKda();
            }
        } while (ADIKda == i);
        this.ETXmI = ADIKda;
    }

    public void Je7HgT(int i) {
        switch (this.ADIKda) {
            case 0:
                if (((KZyfnzK) this.yzolvGg).UgSSdblux() != i) {
                    throw Fjel5.HFMOOd6dn();
                }
                return;
            default:
                if (((IkXwYNXjC) this.yzolvGg).ezDzCv6() != i) {
                    throw aQyFXlK.l844Z();
                }
                return;
        }
    }

    public void Jtx7w0m(Object obj, ho1 ho1Var, xm1 xm1Var) {
        tm1 tm1Var = (tm1) this.yzolvGg;
        tm1Var.HFMOOd6dn();
        int i = this.QVd7WzeM;
        this.QVd7WzeM = ((this.AAWjF6fH >>> 3) << 3) | 4;
        tm1Var.whjgU++;
        try {
            ho1Var.ADIKda(obj, this, xm1Var);
            if (this.AAWjF6fH == this.QVd7WzeM) {
            } else {
                throw new pn1("Failed to parse the message.");
            }
        } finally {
            tm1Var.whjgU--;
            this.QVd7WzeM = i;
        }
    }

    public void K54fJgGL(int i) {
        if ((this.AAWjF6fH & 7) == i) {
            return;
        }
        Analytics_BvM6dqV.AAWjF6fH();
    }

    public T7GWHzI K9OlLG() {
        nRQYckxJL(2);
        return ((IkXwYNXjC) this.yzolvGg).yzolvGg();
    }

    public int KGq6Kc274(int i) {
        int i2 = this.QVd7WzeM;
        int i3 = 8 - this.ETXmI;
        int i4 = i2 + 1;
        byte[] bArr = (byte[]) this.yzolvGg;
        int min = Math.min(i, i3);
        int i5 = ((bArr[i2] & 255) >> this.ETXmI) & (255 >> (8 - min));
        while (min < i) {
            i5 |= (bArr[i4] & 255) << min;
            min += 8;
            i4++;
        }
        int i6 = i5 & ((-1) >>> (32 - i));
        hRCPsn(i);
        return i6;
    }

    public void Kw4VCW3(int i) {
        int[] iArr = (int[]) this.yzolvGg;
        int i2 = this.QVd7WzeM;
        iArr[i2] = i;
        int i3 = this.ETXmI & (i2 + 1);
        this.QVd7WzeM = i3;
        int i4 = this.AAWjF6fH;
        if (i3 == i4) {
            int length = iArr.length;
            int i5 = length - i4;
            int i6 = length + length;
            int[] iArr2 = new int[i6];
            System.arraycopy(iArr, i4, iArr2, 0, i5);
            System.arraycopy((int[]) this.yzolvGg, 0, iArr2, i5, this.AAWjF6fH);
            this.yzolvGg = iArr2;
            this.AAWjF6fH = 0;
            this.QVd7WzeM = length;
            this.ETXmI = i6 - 1;
        }
    }

    public void LjzdkTaiR(List list) {
        int JDp16;
        int JDp162;
        KZyfnzK kZyfnzK = (KZyfnzK) this.yzolvGg;
        boolean Ads_z = list instanceof cfsmx7;
        int i = this.AAWjF6fH;
        if (!Ads_z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(kZyfnzK.wZgCypW()));
                    if (kZyfnzK.HFMOOd6dn()) {
                        return;
                    } else {
                        JDp16 = kZyfnzK.JDp16();
                    }
                } while (JDp16 == this.AAWjF6fH);
                this.ETXmI = JDp16;
                return;
            }
            if (i2 != 2) {
                throw Fjel5.ezDzCv6();
            }
            int UgSSdblux = kZyfnzK.UgSSdblux() + kZyfnzK.rDKpR1();
            do {
                list.add(Integer.valueOf(kZyfnzK.wZgCypW()));
            } while (kZyfnzK.UgSSdblux() < UgSSdblux);
            Je7HgT(UgSSdblux);
            return;
        }
        cfsmx7 cfsmx7Var = (cfsmx7) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                cfsmx7Var.UgSSdblux(kZyfnzK.wZgCypW());
                if (kZyfnzK.HFMOOd6dn()) {
                    return;
                } else {
                    JDp162 = kZyfnzK.JDp16();
                }
            } while (JDp162 == this.AAWjF6fH);
            this.ETXmI = JDp162;
            return;
        }
        if (i3 != 2) {
            throw Fjel5.ezDzCv6();
        }
        int UgSSdblux2 = kZyfnzK.UgSSdblux() + kZyfnzK.rDKpR1();
        do {
            cfsmx7Var.UgSSdblux(kZyfnzK.wZgCypW());
        } while (kZyfnzK.UgSSdblux() < UgSSdblux2);
        Je7HgT(UgSSdblux2);
    }

    @Override // defpackage.mbcmDHmU
    public synchronized void LyrUgTu(uJBfz2bD ujbfz2bd) {
        while (ujbfz2bd != null) {
            uvAWn[] uvawnArr = (uvAWn[]) this.yzolvGg;
            int i = this.ETXmI;
            this.ETXmI = i + 1;
            uvAWn uvawn = (uvAWn) ujbfz2bd.QVd7WzeM;
            uvawn.getClass();
            uvawnArr[i] = uvawn;
            this.QVd7WzeM--;
            ujbfz2bd = (uJBfz2bD) ujbfz2bd.ETXmI;
            if (ujbfz2bd == null || ((uvAWn) ujbfz2bd.QVd7WzeM) == null) {
                ujbfz2bd = null;
            }
        }
    }

    public void M2b6zB(ln1 ln1Var) {
        int ADIKda;
        int i;
        tm1 tm1Var = (tm1) this.yzolvGg;
        boolean Ads_z = ln1Var instanceof fn1;
        int i2 = this.AAWjF6fH;
        if (Ads_z) {
            fn1 fn1Var = (fn1) ln1Var;
            int i3 = i2 & 7;
            if (i3 == 2) {
                int LjzdkTaiR = tm1Var.LjzdkTaiR();
                hnbcH(LjzdkTaiR);
                int l844Z = tm1Var.l844Z() + LjzdkTaiR;
                do {
                    fn1Var.ETXmI(tm1Var.qLct9R1Ik());
                } while (tm1Var.l844Z() < l844Z);
                return;
            }
            if (i3 != 5) {
                Analytics_BvM6dqV.AAWjF6fH();
                return;
            }
            do {
                fn1Var.ETXmI(tm1Var.qLct9R1Ik());
                if (tm1Var.ul9uLJUM()) {
                    return;
                } else {
                    i = tm1Var.ADIKda();
                }
            } while (i == this.AAWjF6fH);
        } else {
            int i4 = i2 & 7;
            if (i4 == 2) {
                int LjzdkTaiR2 = tm1Var.LjzdkTaiR();
                hnbcH(LjzdkTaiR2);
                int l844Z2 = tm1Var.l844Z() + LjzdkTaiR2;
                do {
                    ln1Var.add(Integer.valueOf(tm1Var.qLct9R1Ik()));
                } while (tm1Var.l844Z() < l844Z2);
                return;
            }
            if (i4 != 5) {
                Analytics_BvM6dqV.AAWjF6fH();
                return;
            }
            do {
                ln1Var.add(Integer.valueOf(tm1Var.qLct9R1Ik()));
                if (tm1Var.ul9uLJUM()) {
                    return;
                } else {
                    ADIKda = tm1Var.ADIKda();
                }
            } while (ADIKda == this.AAWjF6fH);
            i = ADIKda;
        }
        this.ETXmI = i;
    }

    public boolean NrZbcH() {
        int i = (((byte[]) this.yzolvGg)[this.QVd7WzeM] & 255) >> this.ETXmI;
        hRCPsn(1);
        return 1 == (i & 1);
    }

    public void NypfFTf(List list) {
        int JDp16;
        int JDp162;
        KZyfnzK kZyfnzK = (KZyfnzK) this.yzolvGg;
        boolean Ads_z = list instanceof HR4BK;
        int i = this.AAWjF6fH;
        if (!Ads_z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Long.valueOf(kZyfnzK.wG8XtF()));
                    if (kZyfnzK.HFMOOd6dn()) {
                        return;
                    } else {
                        JDp16 = kZyfnzK.JDp16();
                    }
                } while (JDp16 == this.AAWjF6fH);
                this.ETXmI = JDp16;
                return;
            }
            if (i2 != 2) {
                throw Fjel5.ezDzCv6();
            }
            int UgSSdblux = kZyfnzK.UgSSdblux() + kZyfnzK.rDKpR1();
            do {
                list.add(Long.valueOf(kZyfnzK.wG8XtF()));
            } while (kZyfnzK.UgSSdblux() < UgSSdblux);
            Je7HgT(UgSSdblux);
            return;
        }
        HR4BK hr4bk = (HR4BK) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                hr4bk.UgSSdblux(kZyfnzK.wG8XtF());
                if (kZyfnzK.HFMOOd6dn()) {
                    return;
                } else {
                    JDp162 = kZyfnzK.JDp16();
                }
            } while (JDp162 == this.AAWjF6fH);
            this.ETXmI = JDp162;
            return;
        }
        if (i3 != 2) {
            throw Fjel5.ezDzCv6();
        }
        int UgSSdblux2 = kZyfnzK.UgSSdblux() + kZyfnzK.rDKpR1();
        do {
            hr4bk.UgSSdblux(kZyfnzK.wG8XtF());
        } while (kZyfnzK.UgSSdblux() < UgSSdblux2);
        Je7HgT(UgSSdblux2);
    }

    public void Nz1TwXGk(List list) {
        int JDp16;
        int JDp162;
        KZyfnzK kZyfnzK = (KZyfnzK) this.yzolvGg;
        boolean Ads_z = list instanceof HR4BK;
        int i = this.AAWjF6fH;
        if (!Ads_z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Long.valueOf(kZyfnzK.O6GpiiET()));
                    if (kZyfnzK.HFMOOd6dn()) {
                        return;
                    } else {
                        JDp16 = kZyfnzK.JDp16();
                    }
                } while (JDp16 == this.AAWjF6fH);
                this.ETXmI = JDp16;
                return;
            }
            if (i2 != 2) {
                throw Fjel5.ezDzCv6();
            }
            int UgSSdblux = kZyfnzK.UgSSdblux() + kZyfnzK.rDKpR1();
            do {
                list.add(Long.valueOf(kZyfnzK.O6GpiiET()));
            } while (kZyfnzK.UgSSdblux() < UgSSdblux);
            Je7HgT(UgSSdblux);
            return;
        }
        HR4BK hr4bk = (HR4BK) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                hr4bk.UgSSdblux(kZyfnzK.O6GpiiET());
                if (kZyfnzK.HFMOOd6dn()) {
                    return;
                } else {
                    JDp162 = kZyfnzK.JDp16();
                }
            } while (JDp162 == this.AAWjF6fH);
            this.ETXmI = JDp162;
            return;
        }
        if (i3 != 2) {
            throw Fjel5.ezDzCv6();
        }
        int UgSSdblux2 = kZyfnzK.UgSSdblux() + kZyfnzK.rDKpR1();
        do {
            hr4bk.UgSSdblux(kZyfnzK.O6GpiiET());
        } while (kZyfnzK.UgSSdblux() < UgSSdblux2);
        Je7HgT(UgSSdblux2);
    }

    public void O6GpiiET(List list) {
        int JDp16;
        int JDp162;
        KZyfnzK kZyfnzK = (KZyfnzK) this.yzolvGg;
        boolean Ads_z = list instanceof ZHhoZw;
        int i = this.AAWjF6fH;
        if (!Ads_z) {
            int i2 = i & 7;
            if (i2 == 1) {
                do {
                    list.add(Double.valueOf(kZyfnzK.LyrUgTu()));
                    if (kZyfnzK.HFMOOd6dn()) {
                        return;
                    } else {
                        JDp16 = kZyfnzK.JDp16();
                    }
                } while (JDp16 == this.AAWjF6fH);
                this.ETXmI = JDp16;
                return;
            }
            if (i2 != 2) {
                throw Fjel5.ezDzCv6();
            }
            int rDKpR1 = kZyfnzK.rDKpR1();
            CaRhJh1(rDKpR1);
            int UgSSdblux = kZyfnzK.UgSSdblux() + rDKpR1;
            do {
                list.add(Double.valueOf(kZyfnzK.LyrUgTu()));
            } while (kZyfnzK.UgSSdblux() < UgSSdblux);
            return;
        }
        ZHhoZw zHhoZw = (ZHhoZw) list;
        int i3 = i & 7;
        if (i3 == 1) {
            do {
                zHhoZw.UgSSdblux(kZyfnzK.LyrUgTu());
                if (kZyfnzK.HFMOOd6dn()) {
                    return;
                } else {
                    JDp162 = kZyfnzK.JDp16();
                }
            } while (JDp162 == this.AAWjF6fH);
            this.ETXmI = JDp162;
            return;
        }
        if (i3 != 2) {
            throw Fjel5.ezDzCv6();
        }
        int rDKpR12 = kZyfnzK.rDKpR1();
        CaRhJh1(rDKpR12);
        int UgSSdblux2 = kZyfnzK.UgSSdblux() + rDKpR12;
        do {
            zHhoZw.UgSSdblux(kZyfnzK.LyrUgTu());
        } while (kZyfnzK.UgSSdblux() < UgSSdblux2);
    }

    public void OOSfM96gc(ln1 ln1Var) {
        int ADIKda;
        tm1 tm1Var = (tm1) this.yzolvGg;
        int i = this.AAWjF6fH & 7;
        if (i == 1) {
            do {
                ln1Var.add(Double.valueOf(tm1Var.ETXmI()));
                if (tm1Var.ul9uLJUM()) {
                    return;
                } else {
                    ADIKda = tm1Var.ADIKda();
                }
            } while (ADIKda == this.AAWjF6fH);
            this.ETXmI = ADIKda;
            return;
        }
        if (i != 2) {
            Analytics_BvM6dqV.AAWjF6fH();
            return;
        }
        int LjzdkTaiR = tm1Var.LjzdkTaiR();
        RB9Whqf(LjzdkTaiR);
        int l844Z = tm1Var.l844Z() + LjzdkTaiR;
        do {
            ln1Var.add(Double.valueOf(tm1Var.ETXmI()));
        } while (tm1Var.l844Z() < l844Z);
    }

    public void OR3ZV9Ue(ln1 ln1Var, ho1 ho1Var, xm1 xm1Var) {
        int ADIKda;
        int i = this.AAWjF6fH;
        if ((i & 7) != 2) {
            Analytics_BvM6dqV.AAWjF6fH();
            return;
        }
        do {
            en1 f6rOkeW = ho1Var.f6rOkeW();
            fOimT(f6rOkeW, ho1Var, xm1Var);
            ho1Var.ezDzCv6(f6rOkeW);
            ln1Var.add(f6rOkeW);
            tm1 tm1Var = (tm1) this.yzolvGg;
            if (tm1Var.ul9uLJUM() || this.ETXmI != 0) {
                return;
            } else {
                ADIKda = tm1Var.ADIKda();
            }
        } while (ADIKda == i);
        this.ETXmI = ADIKda;
    }

    public void QVd7WzeM(yNnLs ynnls) {
        int efpUr;
        IkXwYNXjC ikXwYNXjC = (IkXwYNXjC) this.yzolvGg;
        int i = this.AAWjF6fH & 7;
        if (i == 0) {
            do {
                ((sql4C0wYA) ynnls).add(Boolean.valueOf(ikXwYNXjC.ETXmI()));
                if (ikXwYNXjC.ul9uLJUM()) {
                    return;
                } else {
                    efpUr = ikXwYNXjC.efpUr();
                }
            } while (efpUr == this.AAWjF6fH);
            this.ETXmI = efpUr;
            return;
        }
        if (i != 2) {
            throw aQyFXlK.whjgU();
        }
        int ezDzCv6 = ikXwYNXjC.ezDzCv6() + ikXwYNXjC.wG8XtF();
        do {
            ((sql4C0wYA) ynnls).add(Boolean.valueOf(ikXwYNXjC.ETXmI()));
        } while (ikXwYNXjC.ezDzCv6() < ezDzCv6);
        Je7HgT(ezDzCv6);
    }

    public void RJNeFuOXC(ln1 ln1Var) {
        int ADIKda;
        if ((this.AAWjF6fH & 7) != 2) {
            Analytics_BvM6dqV.AAWjF6fH();
            return;
        }
        do {
            ln1Var.add(vw9q9qHLp());
            tm1 tm1Var = (tm1) this.yzolvGg;
            if (tm1Var.ul9uLJUM()) {
                return;
            } else {
                ADIKda = tm1Var.ADIKda();
            }
        } while (ADIKda == this.AAWjF6fH);
        this.ETXmI = ADIKda;
    }

    public Object UgSSdblux(int i) {
        return ((GtD5mWqR) this.yzolvGg).kYyJL6z[this.ETXmI + i];
    }

    public void UhKhm3qDn(List list, boolean Ads_z) {
        String YjE2wtb2;
        int JDp16;
        int JDp162;
        KZyfnzK kZyfnzK = (KZyfnzK) this.yzolvGg;
        if ((this.AAWjF6fH & 7) != 2) {
            throw Fjel5.ezDzCv6();
        }
        if ((list instanceof n6fEPxr) && !Ads_z) {
            n6fEPxr n6fepxr = (n6fEPxr) list;
            do {
                n6fepxr.ADIKda(VqSO4Lt());
                if (kZyfnzK.HFMOOd6dn()) {
                    return;
                } else {
                    JDp162 = kZyfnzK.JDp16();
                }
            } while (JDp162 == this.AAWjF6fH);
            this.ETXmI = JDp162;
            return;
        }
        do {
            if (Ads_z) {
                nRQYckxJL(2);
                YjE2wtb2 = kZyfnzK.wDcZsq();
            } else {
                nRQYckxJL(2);
                YjE2wtb2 = kZyfnzK.YjE2wtb2();
            }
            list.add(YjE2wtb2);
            if (kZyfnzK.HFMOOd6dn()) {
                return;
            } else {
                JDp16 = kZyfnzK.JDp16();
            }
        } while (JDp16 == this.AAWjF6fH);
        this.ETXmI = JDp16;
    }

    public void VIhQS3(List list) {
        int JDp16;
        int JDp162;
        KZyfnzK kZyfnzK = (KZyfnzK) this.yzolvGg;
        boolean Ads_z = list instanceof HR4BK;
        int i = this.AAWjF6fH;
        if (!Ads_z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Long.valueOf(kZyfnzK.lfEweIeJ()));
                    if (kZyfnzK.HFMOOd6dn()) {
                        return;
                    } else {
                        JDp16 = kZyfnzK.JDp16();
                    }
                } while (JDp16 == this.AAWjF6fH);
                this.ETXmI = JDp16;
                return;
            }
            if (i2 != 2) {
                throw Fjel5.ezDzCv6();
            }
            int UgSSdblux = kZyfnzK.UgSSdblux() + kZyfnzK.rDKpR1();
            do {
                list.add(Long.valueOf(kZyfnzK.lfEweIeJ()));
            } while (kZyfnzK.UgSSdblux() < UgSSdblux);
            Je7HgT(UgSSdblux);
            return;
        }
        HR4BK hr4bk = (HR4BK) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                hr4bk.UgSSdblux(kZyfnzK.lfEweIeJ());
                if (kZyfnzK.HFMOOd6dn()) {
                    return;
                } else {
                    JDp162 = kZyfnzK.JDp16();
                }
            } while (JDp162 == this.AAWjF6fH);
            this.ETXmI = JDp162;
            return;
        }
        if (i3 != 2) {
            throw Fjel5.ezDzCv6();
        }
        int UgSSdblux2 = kZyfnzK.UgSSdblux() + kZyfnzK.rDKpR1();
        do {
            hr4bk.UgSSdblux(kZyfnzK.lfEweIeJ());
        } while (kZyfnzK.UgSSdblux() < UgSSdblux2);
        Je7HgT(UgSSdblux2);
    }

    public OHcOk VqSO4Lt() {
        nRQYckxJL(2);
        return ((KZyfnzK) this.yzolvGg).yzolvGg();
    }

    public void WfEYtijf(ln1 ln1Var) {
        int ADIKda;
        tm1 tm1Var = (tm1) this.yzolvGg;
        int i = this.AAWjF6fH & 7;
        if (i == 0) {
            do {
                ln1Var.add(Boolean.valueOf(tm1Var.rj2oTU()));
                if (tm1Var.ul9uLJUM()) {
                    return;
                } else {
                    ADIKda = tm1Var.ADIKda();
                }
            } while (ADIKda == this.AAWjF6fH);
            this.ETXmI = ADIKda;
            return;
        }
        if (i != 2) {
            Analytics_BvM6dqV.AAWjF6fH();
            return;
        }
        int l844Z = tm1Var.l844Z() + tm1Var.LjzdkTaiR();
        do {
            ln1Var.add(Boolean.valueOf(tm1Var.rj2oTU()));
        } while (tm1Var.l844Z() < l844Z);
        qKXwb9(l844Z);
    }

    public void Wfzx5PyIL(ln1 ln1Var) {
        int ADIKda;
        int i;
        tm1 tm1Var = (tm1) this.yzolvGg;
        boolean Ads_z = ln1Var instanceof un1;
        int i2 = this.AAWjF6fH;
        if (Ads_z) {
            un1 un1Var = (un1) ln1Var;
            int i3 = i2 & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    Analytics_BvM6dqV.AAWjF6fH();
                    return;
                }
                int l844Z = tm1Var.l844Z() + tm1Var.LjzdkTaiR();
                do {
                    un1Var.pCMOplmOO(tm1Var.LyrUgTu());
                } while (tm1Var.l844Z() < l844Z);
                qKXwb9(l844Z);
                return;
            }
            do {
                un1Var.pCMOplmOO(tm1Var.LyrUgTu());
                if (tm1Var.ul9uLJUM()) {
                    return;
                } else {
                    i = tm1Var.ADIKda();
                }
            } while (i == this.AAWjF6fH);
        } else {
            int i4 = i2 & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    Analytics_BvM6dqV.AAWjF6fH();
                    return;
                }
                int l844Z2 = tm1Var.l844Z() + tm1Var.LjzdkTaiR();
                do {
                    ln1Var.add(Long.valueOf(tm1Var.LyrUgTu()));
                } while (tm1Var.l844Z() < l844Z2);
                qKXwb9(l844Z2);
                return;
            }
            do {
                ln1Var.add(Long.valueOf(tm1Var.LyrUgTu()));
                if (tm1Var.ul9uLJUM()) {
                    return;
                } else {
                    ADIKda = tm1Var.ADIKda();
                }
            } while (ADIKda == this.AAWjF6fH);
            i = ADIKda;
        }
        this.ETXmI = i;
    }

    public void YjE2wtb2(List list) {
        int JDp16;
        int JDp162;
        KZyfnzK kZyfnzK = (KZyfnzK) this.yzolvGg;
        boolean Ads_z = list instanceof HR4BK;
        int i = this.AAWjF6fH;
        if (!Ads_z) {
            int i2 = i & 7;
            if (i2 == 1) {
                do {
                    list.add(Long.valueOf(kZyfnzK.VqSO4Lt()));
                    if (kZyfnzK.HFMOOd6dn()) {
                        return;
                    } else {
                        JDp16 = kZyfnzK.JDp16();
                    }
                } while (JDp16 == this.AAWjF6fH);
                this.ETXmI = JDp16;
                return;
            }
            if (i2 != 2) {
                throw Fjel5.ezDzCv6();
            }
            int rDKpR1 = kZyfnzK.rDKpR1();
            CaRhJh1(rDKpR1);
            int UgSSdblux = kZyfnzK.UgSSdblux() + rDKpR1;
            do {
                list.add(Long.valueOf(kZyfnzK.VqSO4Lt()));
            } while (kZyfnzK.UgSSdblux() < UgSSdblux);
            return;
        }
        HR4BK hr4bk = (HR4BK) list;
        int i3 = i & 7;
        if (i3 == 1) {
            do {
                hr4bk.UgSSdblux(kZyfnzK.VqSO4Lt());
                if (kZyfnzK.HFMOOd6dn()) {
                    return;
                } else {
                    JDp162 = kZyfnzK.JDp16();
                }
            } while (JDp162 == this.AAWjF6fH);
            this.ETXmI = JDp162;
            return;
        }
        if (i3 != 2) {
            throw Fjel5.ezDzCv6();
        }
        int rDKpR12 = kZyfnzK.rDKpR1();
        CaRhJh1(rDKpR12);
        int UgSSdblux2 = kZyfnzK.UgSSdblux() + rDKpR12;
        do {
            hr4bk.UgSSdblux(kZyfnzK.VqSO4Lt());
        } while (kZyfnzK.UgSSdblux() < UgSSdblux2);
    }

    public synchronized void ZcicS(int i) {
        int i2 = this.AAWjF6fH;
        this.AAWjF6fH = i;
        if (i < i2) {
            mo2ETXmI();
        }
    }

    public void bZnQgG(ln1 ln1Var) {
        int ADIKda;
        int i;
        tm1 tm1Var = (tm1) this.yzolvGg;
        boolean Ads_z = ln1Var instanceof fn1;
        int i2 = this.AAWjF6fH;
        if (Ads_z) {
            fn1 fn1Var = (fn1) ln1Var;
            int i3 = i2 & 7;
            if (i3 == 2) {
                int LjzdkTaiR = tm1Var.LjzdkTaiR();
                hnbcH(LjzdkTaiR);
                int l844Z = tm1Var.l844Z() + LjzdkTaiR;
                do {
                    fn1Var.ETXmI(tm1Var.u7AVZt5());
                } while (tm1Var.l844Z() < l844Z);
                return;
            }
            if (i3 != 5) {
                Analytics_BvM6dqV.AAWjF6fH();
                return;
            }
            do {
                fn1Var.ETXmI(tm1Var.u7AVZt5());
                if (tm1Var.ul9uLJUM()) {
                    return;
                } else {
                    i = tm1Var.ADIKda();
                }
            } while (i == this.AAWjF6fH);
        } else {
            int i4 = i2 & 7;
            if (i4 == 2) {
                int LjzdkTaiR2 = tm1Var.LjzdkTaiR();
                hnbcH(LjzdkTaiR2);
                int l844Z2 = tm1Var.l844Z() + LjzdkTaiR2;
                do {
                    ln1Var.add(Integer.valueOf(tm1Var.u7AVZt5()));
                } while (tm1Var.l844Z() < l844Z2);
                return;
            }
            if (i4 != 5) {
                Analytics_BvM6dqV.AAWjF6fH();
                return;
            }
            do {
                ln1Var.add(Integer.valueOf(tm1Var.u7AVZt5()));
                if (tm1Var.ul9uLJUM()) {
                    return;
                } else {
                    ADIKda = tm1Var.ADIKda();
                }
            } while (ADIKda == this.AAWjF6fH);
            i = ADIKda;
        }
        this.ETXmI = i;
    }

    public void efpUr(List list) {
        int JDp16;
        int JDp162;
        KZyfnzK kZyfnzK = (KZyfnzK) this.yzolvGg;
        boolean Ads_z = list instanceof cfsmx7;
        int i = this.AAWjF6fH;
        if (!Ads_z) {
            int i2 = i & 7;
            if (i2 == 2) {
                int rDKpR1 = kZyfnzK.rDKpR1();
                QsFrG(rDKpR1);
                int UgSSdblux = kZyfnzK.UgSSdblux() + rDKpR1;
                do {
                    list.add(Integer.valueOf(kZyfnzK.K9OlLG()));
                } while (kZyfnzK.UgSSdblux() < UgSSdblux);
                return;
            }
            if (i2 != 5) {
                throw Fjel5.ezDzCv6();
            }
            do {
                list.add(Integer.valueOf(kZyfnzK.K9OlLG()));
                if (kZyfnzK.HFMOOd6dn()) {
                    return;
                } else {
                    JDp16 = kZyfnzK.JDp16();
                }
            } while (JDp16 == this.AAWjF6fH);
            this.ETXmI = JDp16;
            return;
        }
        cfsmx7 cfsmx7Var = (cfsmx7) list;
        int i3 = i & 7;
        if (i3 == 2) {
            int rDKpR12 = kZyfnzK.rDKpR1();
            QsFrG(rDKpR12);
            int UgSSdblux2 = kZyfnzK.UgSSdblux() + rDKpR12;
            do {
                cfsmx7Var.UgSSdblux(kZyfnzK.K9OlLG());
            } while (kZyfnzK.UgSSdblux() < UgSSdblux2);
            return;
        }
        if (i3 != 5) {
            throw Fjel5.ezDzCv6();
        }
        do {
            cfsmx7Var.UgSSdblux(kZyfnzK.K9OlLG());
            if (kZyfnzK.HFMOOd6dn()) {
                return;
            } else {
                JDp162 = kZyfnzK.JDp16();
            }
        } while (JDp162 == this.AAWjF6fH);
        this.ETXmI = JDp162;
    }

    public int ezDzCv6() {
        return this.ETXmI - this.QVd7WzeM;
    }

    @Override // defpackage.mbcmDHmU
    /* renamed from: f6rOkeW */
    public synchronized uvAWn mo3f6rOkeW() {
        uvAWn uvawn;
        try {
            int i = this.QVd7WzeM + 1;
            this.QVd7WzeM = i;
            int i2 = this.ETXmI;
            if (i2 > 0) {
                uvAWn[] uvawnArr = (uvAWn[]) this.yzolvGg;
                int i3 = i2 - 1;
                this.ETXmI = i3;
                uvawn = uvawnArr[i3];
                if (uvawn == null) {
                    throw null;
                }
                uvawnArr[i3] = null;
            } else {
                uvawn = new uvAWn(new byte[Parser.ARGC_LIMIT]);
                uvAWn[] uvawnArr2 = (uvAWn[]) this.yzolvGg;
                int length = uvawnArr2.length;
                if (i > length) {
                    this.yzolvGg = (uvAWn[]) Arrays.copyOf(uvawnArr2, length + length);
                    return uvawn;
                }
            }
            return uvawn;
        } catch (Throwable th) {
            throw th;
        }
    }

    public void fOimT(Object obj, ho1 ho1Var, xm1 xm1Var) {
        tm1 tm1Var = (tm1) this.yzolvGg;
        int YjE2wtb2 = tm1Var.YjE2wtb2();
        tm1Var.HFMOOd6dn();
        int f6rOkeW = tm1Var.f6rOkeW(YjE2wtb2);
        tm1Var.f6rOkeW++;
        ho1Var.ADIKda(obj, this, xm1Var);
        tm1Var.AAWjF6fH(0);
        tm1Var.f6rOkeW--;
        if (tm1Var.ezDzCv6() == 0) {
            tm1Var.whjgU(f6rOkeW);
        } else {
            Analytics_BvM6dqV.yzolvGg("While parsing a protocol message, the input ended unexpectedly in the middle Ads_of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public void hRCPsn(int i) {
        int i2;
        int i3 = i / 8;
        int i4 = this.QVd7WzeM + i3;
        this.QVd7WzeM = i4;
        int i5 = (i - (i3 * 8)) + this.ETXmI;
        this.ETXmI = i5;
        if (i5 > 7) {
            i4++;
            this.QVd7WzeM = i4;
            i5 -= 8;
            this.ETXmI = i5;
        }
        boolean Ads_z = false;
        if (i4 >= 0 && (i4 < (i2 = this.AAWjF6fH) || (i4 == i2 && i5 == 0))) {
            Ads_z = true;
        }
        PoseTrack_ATPsxy9L.QsFrG(Ads_z);
    }

    public void j8bBm6Bc(yNnLs ynnls) {
        int efpUr;
        IkXwYNXjC ikXwYNXjC = (IkXwYNXjC) this.yzolvGg;
        int i = this.AAWjF6fH & 7;
        if (i == 0) {
            do {
                ((sql4C0wYA) ynnls).add(Long.valueOf(ikXwYNXjC.rGxYDgGQl()));
                if (ikXwYNXjC.ul9uLJUM()) {
                    return;
                } else {
                    efpUr = ikXwYNXjC.efpUr();
                }
            } while (efpUr == this.AAWjF6fH);
            this.ETXmI = efpUr;
            return;
        }
        if (i != 2) {
            throw aQyFXlK.whjgU();
        }
        int ezDzCv6 = ikXwYNXjC.ezDzCv6() + ikXwYNXjC.wG8XtF();
        do {
            ((sql4C0wYA) ynnls).add(Long.valueOf(ikXwYNXjC.rGxYDgGQl()));
        } while (ikXwYNXjC.ezDzCv6() < ezDzCv6);
        Je7HgT(ezDzCv6);
    }

    public void jFnKp(List list) {
        int JDp16;
        int JDp162;
        KZyfnzK kZyfnzK = (KZyfnzK) this.yzolvGg;
        boolean Ads_z = list instanceof cfsmx7;
        int i = this.AAWjF6fH;
        if (!Ads_z) {
            int i2 = i & 7;
            if (i2 == 2) {
                int rDKpR1 = kZyfnzK.rDKpR1();
                QsFrG(rDKpR1);
                int UgSSdblux = kZyfnzK.UgSSdblux() + rDKpR1;
                do {
                    list.add(Integer.valueOf(kZyfnzK.u7AVZt5()));
                } while (kZyfnzK.UgSSdblux() < UgSSdblux);
                return;
            }
            if (i2 != 5) {
                throw Fjel5.ezDzCv6();
            }
            do {
                list.add(Integer.valueOf(kZyfnzK.u7AVZt5()));
                if (kZyfnzK.HFMOOd6dn()) {
                    return;
                } else {
                    JDp16 = kZyfnzK.JDp16();
                }
            } while (JDp16 == this.AAWjF6fH);
            this.ETXmI = JDp16;
            return;
        }
        cfsmx7 cfsmx7Var = (cfsmx7) list;
        int i3 = i & 7;
        if (i3 == 2) {
            int rDKpR12 = kZyfnzK.rDKpR1();
            QsFrG(rDKpR12);
            int UgSSdblux2 = kZyfnzK.UgSSdblux() + rDKpR12;
            do {
                cfsmx7Var.UgSSdblux(kZyfnzK.u7AVZt5());
            } while (kZyfnzK.UgSSdblux() < UgSSdblux2);
            return;
        }
        if (i3 != 5) {
            throw Fjel5.ezDzCv6();
        }
        do {
            cfsmx7Var.UgSSdblux(kZyfnzK.u7AVZt5());
            if (kZyfnzK.HFMOOd6dn()) {
                return;
            } else {
                JDp162 = kZyfnzK.JDp16();
            }
        } while (JDp162 == this.AAWjF6fH);
        this.ETXmI = JDp162;
    }

    public Object kYyJL6z(Hbh8MYh hbh8MYh, Class cls, MKhzAcm mKhzAcm) {
        KZyfnzK kZyfnzK = (KZyfnzK) this.yzolvGg;
        switch (hbh8MYh.ordinal()) {
            case 0:
                nRQYckxJL(1);
                return Double.valueOf(kZyfnzK.LyrUgTu());
            case 1:
                nRQYckxJL(5);
                return Float.valueOf(kZyfnzK.qLct9R1Ik());
            case 2:
                nRQYckxJL(0);
                return Long.valueOf(kZyfnzK.O6GpiiET());
            case 3:
                nRQYckxJL(0);
                return Long.valueOf(kZyfnzK.lfEweIeJ());
            case 4:
                nRQYckxJL(0);
                return Integer.valueOf(kZyfnzK.rGxYDgGQl());
            case 5:
                nRQYckxJL(1);
                return Long.valueOf(kZyfnzK.VqSO4Lt());
            case 6:
                nRQYckxJL(5);
                return Integer.valueOf(kZyfnzK.K9OlLG());
            case 7:
                nRQYckxJL(0);
                return Boolean.valueOf(kZyfnzK.ETXmI());
            case 8:
                nRQYckxJL(2);
                return kZyfnzK.wDcZsq();
            case 9:
            default:
                Analytics_hLre3N.wZgCypW("unsupported field type.");
                return null;
            case 10:
                return IexGxNR(cls, mKhzAcm);
            case 11:
                return VqSO4Lt();
            case 12:
                nRQYckxJL(0);
                return Integer.valueOf(kZyfnzK.rDKpR1());
            case 13:
                nRQYckxJL(0);
                return Integer.valueOf(kZyfnzK.wZgCypW());
            case 14:
                nRQYckxJL(5);
                return Integer.valueOf(kZyfnzK.u7AVZt5());
            case 15:
                nRQYckxJL(1);
                return Long.valueOf(kZyfnzK.nccOKIk2y());
            case 16:
                nRQYckxJL(0);
                return Integer.valueOf(kZyfnzK.efpUr());
            case 17:
                nRQYckxJL(0);
                return Long.valueOf(kZyfnzK.wG8XtF());
        }
    }

    public void krCyMP(ln1 ln1Var) {
        int ADIKda;
        int i;
        tm1 tm1Var = (tm1) this.yzolvGg;
        boolean Ads_z = ln1Var instanceof fn1;
        int i2 = this.AAWjF6fH;
        if (Ads_z) {
            fn1 fn1Var = (fn1) ln1Var;
            int i3 = i2 & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    Analytics_BvM6dqV.AAWjF6fH();
                    return;
                }
                int l844Z = tm1Var.l844Z() + tm1Var.LjzdkTaiR();
                do {
                    fn1Var.ETXmI(tm1Var.LjzdkTaiR());
                } while (tm1Var.l844Z() < l844Z);
                qKXwb9(l844Z);
                return;
            }
            do {
                fn1Var.ETXmI(tm1Var.LjzdkTaiR());
                if (tm1Var.ul9uLJUM()) {
                    return;
                } else {
                    i = tm1Var.ADIKda();
                }
            } while (i == this.AAWjF6fH);
        } else {
            int i4 = i2 & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    Analytics_BvM6dqV.AAWjF6fH();
                    return;
                }
                int l844Z2 = tm1Var.l844Z() + tm1Var.LjzdkTaiR();
                do {
                    ln1Var.add(Integer.valueOf(tm1Var.LjzdkTaiR()));
                } while (tm1Var.l844Z() < l844Z2);
                qKXwb9(l844Z2);
                return;
            }
            do {
                ln1Var.add(Integer.valueOf(tm1Var.LjzdkTaiR()));
                if (tm1Var.ul9uLJUM()) {
                    return;
                } else {
                    ADIKda = tm1Var.ADIKda();
                }
            } while (ADIKda == this.AAWjF6fH);
            i = ADIKda;
        }
        this.ETXmI = i;
    }

    public int l844Z(int i) {
        return ((GtD5mWqR) this.yzolvGg).v1apS[this.QVd7WzeM + i];
    }

    public void lfEweIeJ(List list) {
        int JDp16;
        int JDp162;
        KZyfnzK kZyfnzK = (KZyfnzK) this.yzolvGg;
        boolean Ads_z = list instanceof cfsmx7;
        int i = this.AAWjF6fH;
        if (!Ads_z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(kZyfnzK.rGxYDgGQl()));
                    if (kZyfnzK.HFMOOd6dn()) {
                        return;
                    } else {
                        JDp16 = kZyfnzK.JDp16();
                    }
                } while (JDp16 == this.AAWjF6fH);
                this.ETXmI = JDp16;
                return;
            }
            if (i2 != 2) {
                throw Fjel5.ezDzCv6();
            }
            int UgSSdblux = kZyfnzK.UgSSdblux() + kZyfnzK.rDKpR1();
            do {
                list.add(Integer.valueOf(kZyfnzK.rGxYDgGQl()));
            } while (kZyfnzK.UgSSdblux() < UgSSdblux);
            Je7HgT(UgSSdblux);
            return;
        }
        cfsmx7 cfsmx7Var = (cfsmx7) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                cfsmx7Var.UgSSdblux(kZyfnzK.rGxYDgGQl());
                if (kZyfnzK.HFMOOd6dn()) {
                    return;
                } else {
                    JDp162 = kZyfnzK.JDp16();
                }
            } while (JDp162 == this.AAWjF6fH);
            this.ETXmI = JDp162;
            return;
        }
        if (i3 != 2) {
            throw Fjel5.ezDzCv6();
        }
        int UgSSdblux2 = kZyfnzK.UgSSdblux() + kZyfnzK.rDKpR1();
        do {
            cfsmx7Var.UgSSdblux(kZyfnzK.rGxYDgGQl());
        } while (kZyfnzK.UgSSdblux() < UgSSdblux2);
        Je7HgT(UgSSdblux2);
    }

    public void nATouEU(ln1 ln1Var, boolean Ads_z) {
        String rGxYDgGQl;
        int ADIKda;
        tm1 tm1Var = (tm1) this.yzolvGg;
        if ((this.AAWjF6fH & 7) != 2) {
            Analytics_BvM6dqV.AAWjF6fH();
            return;
        }
        do {
            if (Ads_z) {
                K54fJgGL(2);
                rGxYDgGQl = tm1Var.O6GpiiET();
            } else {
                K54fJgGL(2);
                rGxYDgGQl = tm1Var.rGxYDgGQl();
            }
            ln1Var.add(rGxYDgGQl);
            if (tm1Var.ul9uLJUM()) {
                return;
            } else {
                ADIKda = tm1Var.ADIKda();
            }
        } while (ADIKda == this.AAWjF6fH);
        this.ETXmI = ADIKda;
    }

    public void nRQYckxJL(int i) {
        switch (this.ADIKda) {
            case 0:
                if ((this.AAWjF6fH & 7) != i) {
                    throw Fjel5.ezDzCv6();
                }
                return;
            default:
                if ((this.AAWjF6fH & 7) != i) {
                    throw aQyFXlK.whjgU();
                }
                return;
        }
    }

    public void nccOKIk2y(yNnLs ynnls) {
        int efpUr;
        IkXwYNXjC ikXwYNXjC = (IkXwYNXjC) this.yzolvGg;
        int i = this.AAWjF6fH & 7;
        if (i == 2) {
            int wG8XtF = ikXwYNXjC.wG8XtF();
            if ((wG8XtF & 3) != 0) {
                throw new aQyFXlK("Failed to parse the message.");
            }
            int ezDzCv6 = ikXwYNXjC.ezDzCv6() + wG8XtF;
            do {
                ((sql4C0wYA) ynnls).add(Integer.valueOf(ikXwYNXjC.K9OlLG()));
            } while (ikXwYNXjC.ezDzCv6() < ezDzCv6);
            return;
        }
        if (i != 5) {
            throw aQyFXlK.whjgU();
        }
        do {
            ((sql4C0wYA) ynnls).add(Integer.valueOf(ikXwYNXjC.K9OlLG()));
            if (ikXwYNXjC.ul9uLJUM()) {
                return;
            } else {
                efpUr = ikXwYNXjC.efpUr();
            }
        } while (efpUr == this.AAWjF6fH);
        this.ETXmI = efpUr;
    }

    public void nxY6Wnl(yNnLs ynnls) {
        int efpUr;
        IkXwYNXjC ikXwYNXjC = (IkXwYNXjC) this.yzolvGg;
        int i = this.AAWjF6fH & 7;
        if (i == 0) {
            do {
                ((sql4C0wYA) ynnls).add(Integer.valueOf(ikXwYNXjC.LjzdkTaiR()));
                if (ikXwYNXjC.ul9uLJUM()) {
                    return;
                } else {
                    efpUr = ikXwYNXjC.efpUr();
                }
            } while (efpUr == this.AAWjF6fH);
            this.ETXmI = efpUr;
            return;
        }
        if (i != 2) {
            throw aQyFXlK.whjgU();
        }
        int ezDzCv6 = ikXwYNXjC.ezDzCv6() + ikXwYNXjC.wG8XtF();
        do {
            ((sql4C0wYA) ynnls).add(Integer.valueOf(ikXwYNXjC.LjzdkTaiR()));
        } while (ikXwYNXjC.ezDzCv6() < ezDzCv6);
        Je7HgT(ezDzCv6);
    }

    public void ofb4fG(ln1 ln1Var) {
        int ADIKda;
        tm1 tm1Var = (tm1) this.yzolvGg;
        int i = this.AAWjF6fH & 7;
        if (i == 2) {
            int LjzdkTaiR = tm1Var.LjzdkTaiR();
            hnbcH(LjzdkTaiR);
            int l844Z = tm1Var.l844Z() + LjzdkTaiR;
            do {
                ln1Var.add(Float.valueOf(tm1Var.yzolvGg()));
            } while (tm1Var.l844Z() < l844Z);
            return;
        }
        if (i != 5) {
            Analytics_BvM6dqV.AAWjF6fH();
            return;
        }
        do {
            ln1Var.add(Float.valueOf(tm1Var.yzolvGg()));
            if (tm1Var.ul9uLJUM()) {
                return;
            } else {
                ADIKda = tm1Var.ADIKda();
            }
        } while (ADIKda == this.AAWjF6fH);
        this.ETXmI = ADIKda;
    }

    public void oi1me3gJ(ln1 ln1Var) {
        int ADIKda;
        int i;
        tm1 tm1Var = (tm1) this.yzolvGg;
        boolean Ads_z = ln1Var instanceof fn1;
        int i2 = this.AAWjF6fH;
        if (Ads_z) {
            fn1 fn1Var = (fn1) ln1Var;
            int i3 = i2 & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    Analytics_BvM6dqV.AAWjF6fH();
                    return;
                }
                int l844Z = tm1Var.l844Z() + tm1Var.LjzdkTaiR();
                do {
                    fn1Var.ETXmI(tm1Var.K9OlLG());
                } while (tm1Var.l844Z() < l844Z);
                qKXwb9(l844Z);
                return;
            }
            do {
                fn1Var.ETXmI(tm1Var.K9OlLG());
                if (tm1Var.ul9uLJUM()) {
                    return;
                } else {
                    i = tm1Var.ADIKda();
                }
            } while (i == this.AAWjF6fH);
        } else {
            int i4 = i2 & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    Analytics_BvM6dqV.AAWjF6fH();
                    return;
                }
                int l844Z2 = tm1Var.l844Z() + tm1Var.LjzdkTaiR();
                do {
                    ln1Var.add(Integer.valueOf(tm1Var.K9OlLG()));
                } while (tm1Var.l844Z() < l844Z2);
                qKXwb9(l844Z2);
                return;
            }
            do {
                ln1Var.add(Integer.valueOf(tm1Var.K9OlLG()));
                if (tm1Var.ul9uLJUM()) {
                    return;
                } else {
                    ADIKda = tm1Var.ADIKda();
                }
            } while (ADIKda == this.AAWjF6fH);
            i = ADIKda;
        }
        this.ETXmI = i;
    }

    public void pCMOplmOO(Object obj, XLjnt xLjnt, fYN1hXXHC fyn1hxxhc) {
        int i = this.QVd7WzeM;
        this.QVd7WzeM = ((this.AAWjF6fH >>> 3) << 3) | 4;
        try {
            xLjnt.l844Z(obj, this, fyn1hxxhc);
            if (this.AAWjF6fH == this.QVd7WzeM) {
            } else {
                throw new aQyFXlK("Failed to parse the message.");
            }
        } finally {
            this.QVd7WzeM = i;
        }
    }

    public void qKXwb9(int i) {
        if (((tm1) this.yzolvGg).l844Z() == i) {
            return;
        }
        Analytics_BvM6dqV.yzolvGg("While parsing a protocol message, the input ended unexpectedly in the middle Ads_of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public void qLct9R1Ik(yNnLs ynnls) {
        int efpUr;
        IkXwYNXjC ikXwYNXjC = (IkXwYNXjC) this.yzolvGg;
        if ((this.AAWjF6fH & 7) != 2) {
            throw aQyFXlK.whjgU();
        }
        do {
            ((sql4C0wYA) ynnls).add(K9OlLG());
            if (ikXwYNXjC.ul9uLJUM()) {
                return;
            } else {
                efpUr = ikXwYNXjC.efpUr();
            }
        } while (efpUr == this.AAWjF6fH);
        this.ETXmI = efpUr;
    }

    public void rDKpR1(yNnLs ynnls) {
        int efpUr;
        IkXwYNXjC ikXwYNXjC = (IkXwYNXjC) this.yzolvGg;
        int i = this.AAWjF6fH & 7;
        if (i == 0) {
            do {
                ((sql4C0wYA) ynnls).add(Integer.valueOf(ikXwYNXjC.rj2oTU()));
                if (ikXwYNXjC.ul9uLJUM()) {
                    return;
                } else {
                    efpUr = ikXwYNXjC.efpUr();
                }
            } while (efpUr == this.AAWjF6fH);
            this.ETXmI = efpUr;
            return;
        }
        if (i != 2) {
            throw aQyFXlK.whjgU();
        }
        int ezDzCv6 = ikXwYNXjC.ezDzCv6() + ikXwYNXjC.wG8XtF();
        do {
            ((sql4C0wYA) ynnls).add(Integer.valueOf(ikXwYNXjC.rj2oTU()));
        } while (ikXwYNXjC.ezDzCv6() < ezDzCv6);
        Je7HgT(ezDzCv6);
    }

    public void rGxYDgGQl(yNnLs ynnls) {
        int efpUr;
        IkXwYNXjC ikXwYNXjC = (IkXwYNXjC) this.yzolvGg;
        int i = this.AAWjF6fH & 7;
        if (i == 1) {
            do {
                ((sql4C0wYA) ynnls).add(Double.valueOf(ikXwYNXjC.LyrUgTu()));
                if (ikXwYNXjC.ul9uLJUM()) {
                    return;
                } else {
                    efpUr = ikXwYNXjC.efpUr();
                }
            } while (efpUr == this.AAWjF6fH);
            this.ETXmI = efpUr;
            return;
        }
        if (i != 2) {
            throw aQyFXlK.whjgU();
        }
        int wG8XtF = ikXwYNXjC.wG8XtF();
        if ((wG8XtF & 7) != 0) {
            throw new aQyFXlK("Failed to parse the message.");
        }
        int ezDzCv6 = ikXwYNXjC.ezDzCv6() + wG8XtF;
        do {
            ((sql4C0wYA) ynnls).add(Double.valueOf(ikXwYNXjC.LyrUgTu()));
        } while (ikXwYNXjC.ezDzCv6() < ezDzCv6);
    }

    public Object rhcemTaC(vo1 vo1Var, Class cls, xm1 xm1Var) {
        tm1 tm1Var = (tm1) this.yzolvGg;
        vo1 vo1Var2 = vo1.QVd7WzeM;
        switch (vo1Var.ordinal()) {
            case 0:
                K54fJgGL(1);
                return Double.valueOf(tm1Var.ETXmI());
            case 1:
                K54fJgGL(5);
                return Float.valueOf(tm1Var.yzolvGg());
            case 2:
                K54fJgGL(0);
                return Long.valueOf(tm1Var.wZgCypW());
            case 3:
                K54fJgGL(0);
                return Long.valueOf(tm1Var.LyrUgTu());
            case 4:
                K54fJgGL(0);
                return Integer.valueOf(tm1Var.K9OlLG());
            case 5:
                K54fJgGL(1);
                return Long.valueOf(tm1Var.VqSO4Lt());
            case 6:
                K54fJgGL(5);
                return Integer.valueOf(tm1Var.qLct9R1Ik());
            case 7:
                K54fJgGL(0);
                return Boolean.valueOf(tm1Var.rj2oTU());
            case 8:
                K54fJgGL(2);
                return tm1Var.O6GpiiET();
            case 9:
            default:
                Analytics_hLre3N.wZgCypW("unsupported field type.");
                return null;
            case 10:
                K54fJgGL(2);
                ho1 f6rOkeW = bo1.whjgU.f6rOkeW(cls);
                en1 f6rOkeW2 = f6rOkeW.f6rOkeW();
                fOimT(f6rOkeW2, f6rOkeW, xm1Var);
                f6rOkeW.ezDzCv6(f6rOkeW2);
                return f6rOkeW2;
            case 11:
                return vw9q9qHLp();
            case 12:
                K54fJgGL(0);
                return Integer.valueOf(tm1Var.LjzdkTaiR());
            case 13:
                K54fJgGL(0);
                return Integer.valueOf(tm1Var.kYyJL6z());
            case 14:
                K54fJgGL(5);
                return Integer.valueOf(tm1Var.u7AVZt5());
            case 15:
                K54fJgGL(1);
                return Long.valueOf(tm1Var.nccOKIk2y());
            case 16:
                K54fJgGL(0);
                return Integer.valueOf(tm1Var.efpUr());
            case 17:
                K54fJgGL(0);
                return Long.valueOf(tm1Var.wG8XtF());
        }
    }

    public void rinpGNjq6(ln1 ln1Var) {
        int ADIKda;
        int i;
        tm1 tm1Var = (tm1) this.yzolvGg;
        boolean Ads_z = ln1Var instanceof un1;
        int i2 = this.AAWjF6fH;
        if (Ads_z) {
            un1 un1Var = (un1) ln1Var;
            int i3 = i2 & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    Analytics_BvM6dqV.AAWjF6fH();
                    return;
                }
                int l844Z = tm1Var.l844Z() + tm1Var.LjzdkTaiR();
                do {
                    un1Var.pCMOplmOO(tm1Var.wZgCypW());
                } while (tm1Var.l844Z() < l844Z);
                qKXwb9(l844Z);
                return;
            }
            do {
                un1Var.pCMOplmOO(tm1Var.wZgCypW());
                if (tm1Var.ul9uLJUM()) {
                    return;
                } else {
                    i = tm1Var.ADIKda();
                }
            } while (i == this.AAWjF6fH);
        } else {
            int i4 = i2 & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    Analytics_BvM6dqV.AAWjF6fH();
                    return;
                }
                int l844Z2 = tm1Var.l844Z() + tm1Var.LjzdkTaiR();
                do {
                    ln1Var.add(Long.valueOf(tm1Var.wZgCypW()));
                } while (tm1Var.l844Z() < l844Z2);
                qKXwb9(l844Z2);
                return;
            }
            do {
                ln1Var.add(Long.valueOf(tm1Var.wZgCypW()));
                if (tm1Var.ul9uLJUM()) {
                    return;
                } else {
                    ADIKda = tm1Var.ADIKda();
                }
            } while (ADIKda == this.AAWjF6fH);
            i = ADIKda;
        }
        this.ETXmI = i;
    }

    public void rj2oTU(List list) {
        int JDp16;
        KZyfnzK kZyfnzK = (KZyfnzK) this.yzolvGg;
        if ((this.AAWjF6fH & 7) != 2) {
            throw Fjel5.ezDzCv6();
        }
        do {
            list.add(VqSO4Lt());
            if (kZyfnzK.HFMOOd6dn()) {
                return;
            } else {
                JDp16 = kZyfnzK.JDp16();
            }
        } while (JDp16 == this.AAWjF6fH);
        this.ETXmI = JDp16;
    }

    public void tGbU5au(ln1 ln1Var) {
        int ADIKda;
        int i;
        tm1 tm1Var = (tm1) this.yzolvGg;
        boolean Ads_z = ln1Var instanceof un1;
        int i2 = this.AAWjF6fH;
        if (Ads_z) {
            un1 un1Var = (un1) ln1Var;
            int i3 = i2 & 7;
            if (i3 != 1) {
                if (i3 != 2) {
                    Analytics_BvM6dqV.AAWjF6fH();
                    return;
                }
                int LjzdkTaiR = tm1Var.LjzdkTaiR();
                RB9Whqf(LjzdkTaiR);
                int l844Z = tm1Var.l844Z() + LjzdkTaiR;
                do {
                    un1Var.pCMOplmOO(tm1Var.VqSO4Lt());
                } while (tm1Var.l844Z() < l844Z);
                return;
            }
            do {
                un1Var.pCMOplmOO(tm1Var.VqSO4Lt());
                if (tm1Var.ul9uLJUM()) {
                    return;
                } else {
                    i = tm1Var.ADIKda();
                }
            } while (i == this.AAWjF6fH);
        } else {
            int i4 = i2 & 7;
            if (i4 != 1) {
                if (i4 != 2) {
                    Analytics_BvM6dqV.AAWjF6fH();
                    return;
                }
                int LjzdkTaiR2 = tm1Var.LjzdkTaiR();
                RB9Whqf(LjzdkTaiR2);
                int l844Z2 = tm1Var.l844Z() + LjzdkTaiR2;
                do {
                    ln1Var.add(Long.valueOf(tm1Var.VqSO4Lt()));
                } while (tm1Var.l844Z() < l844Z2);
                return;
            }
            do {
                ln1Var.add(Long.valueOf(tm1Var.VqSO4Lt()));
                if (tm1Var.ul9uLJUM()) {
                    return;
                } else {
                    ADIKda = tm1Var.ADIKda();
                }
            } while (ADIKda == this.AAWjF6fH);
            i = ADIKda;
        }
        this.ETXmI = i;
    }

    public void tbvUv(ln1 ln1Var) {
        int ADIKda;
        int i;
        tm1 tm1Var = (tm1) this.yzolvGg;
        boolean Ads_z = ln1Var instanceof fn1;
        int i2 = this.AAWjF6fH;
        if (Ads_z) {
            fn1 fn1Var = (fn1) ln1Var;
            int i3 = i2 & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    Analytics_BvM6dqV.AAWjF6fH();
                    return;
                }
                int l844Z = tm1Var.l844Z() + tm1Var.LjzdkTaiR();
                do {
                    fn1Var.ETXmI(tm1Var.efpUr());
                } while (tm1Var.l844Z() < l844Z);
                qKXwb9(l844Z);
                return;
            }
            do {
                fn1Var.ETXmI(tm1Var.efpUr());
                if (tm1Var.ul9uLJUM()) {
                    return;
                } else {
                    i = tm1Var.ADIKda();
                }
            } while (i == this.AAWjF6fH);
        } else {
            int i4 = i2 & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    Analytics_BvM6dqV.AAWjF6fH();
                    return;
                }
                int l844Z2 = tm1Var.l844Z() + tm1Var.LjzdkTaiR();
                do {
                    ln1Var.add(Integer.valueOf(tm1Var.efpUr()));
                } while (tm1Var.l844Z() < l844Z2);
                qKXwb9(l844Z2);
                return;
            }
            do {
                ln1Var.add(Integer.valueOf(tm1Var.efpUr()));
                if (tm1Var.ul9uLJUM()) {
                    return;
                } else {
                    ADIKda = tm1Var.ADIKda();
                }
            } while (ADIKda == this.AAWjF6fH);
            i = ADIKda;
        }
        this.ETXmI = i;
    }

    public String toString() {
        switch (this.ADIKda) {
            case 2:
                return "";
            case 3:
            default:
                return super.toString();
            case 4:
                StringBuilder sb = new StringBuilder("SelectionInfo(id=1, range=(");
                int i = this.AAWjF6fH;
                sb.append(i);
                sb.append('-');
                QM13DLl5f qM13DLl5f = (QM13DLl5f) this.yzolvGg;
                sb.append(EffectDef_lpDEzQ097.nccOKIk2y(qM13DLl5f, i));
                sb.append(',');
                int i2 = this.QVd7WzeM;
                sb.append(i2);
                sb.append('-');
                sb.append(EffectDef_lpDEzQ097.nccOKIk2y(qM13DLl5f, i2));
                sb.append("), prevOffset=");
                return v9PYFr2V.LyrUgTu(sb, this.ETXmI, ')');
        }
    }

    public Object u7AVZt5(z7RU7NG z7ru7ng, Class cls, fYN1hXXHC fyn1hxxhc) {
        IkXwYNXjC ikXwYNXjC = (IkXwYNXjC) this.yzolvGg;
        switch (z7ru7ng.ordinal()) {
            case 0:
                nRQYckxJL(1);
                return Double.valueOf(ikXwYNXjC.LyrUgTu());
            case 1:
                nRQYckxJL(5);
                return Float.valueOf(ikXwYNXjC.qLct9R1Ik());
            case 2:
                nRQYckxJL(0);
                return Long.valueOf(ikXwYNXjC.rGxYDgGQl());
            case 3:
                nRQYckxJL(0);
                return Long.valueOf(ikXwYNXjC.YjE2wtb2());
            case 4:
                nRQYckxJL(0);
                return Integer.valueOf(ikXwYNXjC.rj2oTU());
            case 5:
                nRQYckxJL(1);
                return Long.valueOf(ikXwYNXjC.VqSO4Lt());
            case 6:
                nRQYckxJL(5);
                return Integer.valueOf(ikXwYNXjC.K9OlLG());
            case 7:
                nRQYckxJL(0);
                return Boolean.valueOf(ikXwYNXjC.ETXmI());
            case 8:
                nRQYckxJL(2);
                return ikXwYNXjC.nccOKIk2y();
            case 9:
            default:
                Analytics_hLre3N.wZgCypW("unsupported field type.");
                return null;
            case 10:
                nRQYckxJL(2);
                XLjnt f6rOkeW = wBmN8tg1.ezDzCv6.f6rOkeW(cls);
                b8G2emmL ul9uLJUM = f6rOkeW.ul9uLJUM();
                AAWjF6fH(ul9uLJUM, f6rOkeW, fyn1hxxhc);
                f6rOkeW.whjgU(ul9uLJUM);
                return ul9uLJUM;
            case 11:
                return K9OlLG();
            case 12:
                nRQYckxJL(0);
                return Integer.valueOf(ikXwYNXjC.wG8XtF());
            case 13:
                nRQYckxJL(0);
                return Integer.valueOf(ikXwYNXjC.wZgCypW());
            case 14:
                nRQYckxJL(5);
                return Integer.valueOf(ikXwYNXjC.O6GpiiET());
            case 15:
                nRQYckxJL(1);
                return Long.valueOf(ikXwYNXjC.v1apS());
            case 16:
                nRQYckxJL(0);
                return Integer.valueOf(ikXwYNXjC.LjzdkTaiR());
            case 17:
                nRQYckxJL(0);
                return Long.valueOf(ikXwYNXjC.kYyJL6z());
        }
    }

    public void udFZ2CUi(yNnLs ynnls) {
        int efpUr;
        IkXwYNXjC ikXwYNXjC = (IkXwYNXjC) this.yzolvGg;
        int i = this.AAWjF6fH & 7;
        if (i == 0) {
            do {
                ((sql4C0wYA) ynnls).add(Long.valueOf(ikXwYNXjC.kYyJL6z()));
                if (ikXwYNXjC.ul9uLJUM()) {
                    return;
                } else {
                    efpUr = ikXwYNXjC.efpUr();
                }
            } while (efpUr == this.AAWjF6fH);
            this.ETXmI = efpUr;
            return;
        }
        if (i != 2) {
            throw aQyFXlK.whjgU();
        }
        int ezDzCv6 = ikXwYNXjC.ezDzCv6() + ikXwYNXjC.wG8XtF();
        do {
            ((sql4C0wYA) ynnls).add(Long.valueOf(ikXwYNXjC.kYyJL6z()));
        } while (ikXwYNXjC.ezDzCv6() < ezDzCv6);
        Je7HgT(ezDzCv6);
    }

    public int ul9uLJUM() {
        switch (this.ADIKda) {
            case 0:
                int i = this.ETXmI;
                if (i != 0) {
                    this.AAWjF6fH = i;
                    this.ETXmI = 0;
                } else {
                    this.AAWjF6fH = ((KZyfnzK) this.yzolvGg).JDp16();
                }
                int i2 = this.AAWjF6fH;
                if (i2 == 0 || i2 == this.QVd7WzeM) {
                    return Integer.MAX_VALUE;
                }
                return i2 >>> 3;
            default:
                int i3 = this.ETXmI;
                if (i3 != 0) {
                    this.AAWjF6fH = i3;
                    this.ETXmI = 0;
                } else {
                    this.AAWjF6fH = ((IkXwYNXjC) this.yzolvGg).efpUr();
                }
                int i4 = this.AAWjF6fH;
                if (i4 == 0 || i4 == this.QVd7WzeM) {
                    return Integer.MAX_VALUE;
                }
                return i4 >>> 3;
        }
    }

    public void v1apS(yNnLs ynnls) {
        int efpUr;
        IkXwYNXjC ikXwYNXjC = (IkXwYNXjC) this.yzolvGg;
        int i = this.AAWjF6fH & 7;
        if (i == 0) {
            do {
                ((sql4C0wYA) ynnls).add(Integer.valueOf(ikXwYNXjC.wZgCypW()));
                if (ikXwYNXjC.ul9uLJUM()) {
                    return;
                } else {
                    efpUr = ikXwYNXjC.efpUr();
                }
            } while (efpUr == this.AAWjF6fH);
            this.ETXmI = efpUr;
            return;
        }
        if (i != 2) {
            throw aQyFXlK.whjgU();
        }
        int ezDzCv6 = ikXwYNXjC.ezDzCv6() + ikXwYNXjC.wG8XtF();
        do {
            ((sql4C0wYA) ynnls).add(Integer.valueOf(ikXwYNXjC.wZgCypW()));
        } while (ikXwYNXjC.ezDzCv6() < ezDzCv6);
        Je7HgT(ezDzCv6);
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0081, code lost:
    
        r12.put(r4, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0088, code lost:
    
        if (r1.ezDzCv6() != 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x008a, code lost:
    
        r1.whjgU(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x008d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0095, code lost:
    
        throw new defpackage.pn1("While parsing a protocol message, the input ended unexpectedly in the middle Ads_of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0045 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void vMWSEP5G(wn1 wn1Var, UI_SfPYoFu sfPYoFu, xm1 xm1Var) {
        int i;
        boolean Ads_z;
        int i2;
        K54fJgGL(2);
        tm1 tm1Var = (tm1) this.yzolvGg;
        int f6rOkeW = tm1Var.f6rOkeW(tm1Var.LjzdkTaiR());
        sfPYoFu.getClass();
        Object obj = sfPYoFu.ETXmI;
        Object obj2 = "";
        Object obj3 = obj;
        while (true) {
            try {
                int DVehOvVpO = DVehOvVpO();
                if (DVehOvVpO == Integer.MAX_VALUE || tm1Var.ul9uLJUM()) {
                    break;
                }
                boolean z2 = false;
                if (DVehOvVpO == 1) {
                    obj2 = rhcemTaC((vo1) sfPYoFu.AAWjF6fH, null, null);
                } else if (DVehOvVpO != 2) {
                    try {
                        if (!tm1Var.ul9uLJUM() && (i2 = this.AAWjF6fH) != this.QVd7WzeM) {
                            Ads_z = tm1Var.QVd7WzeM(i2);
                            if (Ads_z) {
                                throw new pn1("Unable to parse map entry.");
                            }
                        }
                        Ads_z = false;
                        if (Ads_z) {
                        }
                    } catch (on1 e) {
                        if (!tm1Var.ul9uLJUM() && (i = this.AAWjF6fH) != this.QVd7WzeM) {
                            z2 = tm1Var.QVd7WzeM(i);
                        }
                        throw new pn1("Unable to parse map entry.", e);
                    }
                } else {
                    obj3 = rhcemTaC((vo1) sfPYoFu.QVd7WzeM, obj.getClass(), xm1Var);
                }
            } catch (Throwable th) {
                tm1Var.whjgU(f6rOkeW);
                throw th;
            }
        }
    }

    public boolean vm8bbaTX() {
        int i;
        int i2;
        switch (this.ADIKda) {
            case 0:
                KZyfnzK kZyfnzK = (KZyfnzK) this.yzolvGg;
                if (kZyfnzK.HFMOOd6dn() || (i = this.AAWjF6fH) == this.QVd7WzeM) {
                    return false;
                }
                return kZyfnzK.j8bBm6Bc(i);
            default:
                IkXwYNXjC ikXwYNXjC = (IkXwYNXjC) this.yzolvGg;
                if (ikXwYNXjC.ul9uLJUM() || (i2 = this.AAWjF6fH) == this.QVd7WzeM) {
                    return false;
                }
                return ikXwYNXjC.wDcZsq(i2);
        }
    }

    public void vnhhF08tq(List list) {
        int JDp16;
        int JDp162;
        KZyfnzK kZyfnzK = (KZyfnzK) this.yzolvGg;
        boolean Ads_z = list instanceof cfsmx7;
        int i = this.AAWjF6fH;
        if (!Ads_z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(kZyfnzK.efpUr()));
                    if (kZyfnzK.HFMOOd6dn()) {
                        return;
                    } else {
                        JDp16 = kZyfnzK.JDp16();
                    }
                } while (JDp16 == this.AAWjF6fH);
                this.ETXmI = JDp16;
                return;
            }
            if (i2 != 2) {
                throw Fjel5.ezDzCv6();
            }
            int UgSSdblux = kZyfnzK.UgSSdblux() + kZyfnzK.rDKpR1();
            do {
                list.add(Integer.valueOf(kZyfnzK.efpUr()));
            } while (kZyfnzK.UgSSdblux() < UgSSdblux);
            Je7HgT(UgSSdblux);
            return;
        }
        cfsmx7 cfsmx7Var = (cfsmx7) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                cfsmx7Var.UgSSdblux(kZyfnzK.efpUr());
                if (kZyfnzK.HFMOOd6dn()) {
                    return;
                } else {
                    JDp162 = kZyfnzK.JDp16();
                }
            } while (JDp162 == this.AAWjF6fH);
            this.ETXmI = JDp162;
            return;
        }
        if (i3 != 2) {
            throw Fjel5.ezDzCv6();
        }
        int UgSSdblux2 = kZyfnzK.UgSSdblux() + kZyfnzK.rDKpR1();
        do {
            cfsmx7Var.UgSSdblux(kZyfnzK.efpUr());
        } while (kZyfnzK.UgSSdblux() < UgSSdblux2);
        Je7HgT(UgSSdblux2);
    }

    public pm1 vw9q9qHLp() {
        K54fJgGL(2);
        return ((tm1) this.yzolvGg).v1apS();
    }

    public void w1oFEcp8(yNnLs ynnls, boolean Ads_z) {
        String u7AVZt5;
        int efpUr;
        IkXwYNXjC ikXwYNXjC = (IkXwYNXjC) this.yzolvGg;
        if ((this.AAWjF6fH & 7) != 2) {
            throw aQyFXlK.whjgU();
        }
        do {
            if (Ads_z) {
                nRQYckxJL(2);
                u7AVZt5 = ikXwYNXjC.nccOKIk2y();
            } else {
                nRQYckxJL(2);
                u7AVZt5 = ikXwYNXjC.u7AVZt5();
            }
            ((sql4C0wYA) ynnls).add(u7AVZt5);
            if (ikXwYNXjC.ul9uLJUM()) {
                return;
            } else {
                efpUr = ikXwYNXjC.efpUr();
            }
        } while (efpUr == this.AAWjF6fH);
        this.ETXmI = efpUr;
    }

    public void wDcZsq(yNnLs ynnls) {
        int efpUr;
        IkXwYNXjC ikXwYNXjC = (IkXwYNXjC) this.yzolvGg;
        int i = this.AAWjF6fH & 7;
        if (i == 2) {
            int wG8XtF = ikXwYNXjC.wG8XtF();
            if ((wG8XtF & 3) != 0) {
                throw new aQyFXlK("Failed to parse the message.");
            }
            int ezDzCv6 = ikXwYNXjC.ezDzCv6() + wG8XtF;
            do {
                ((sql4C0wYA) ynnls).add(Float.valueOf(ikXwYNXjC.qLct9R1Ik()));
            } while (ikXwYNXjC.ezDzCv6() < ezDzCv6);
            return;
        }
        if (i != 5) {
            throw aQyFXlK.whjgU();
        }
        do {
            ((sql4C0wYA) ynnls).add(Float.valueOf(ikXwYNXjC.qLct9R1Ik()));
            if (ikXwYNXjC.ul9uLJUM()) {
                return;
            } else {
                efpUr = ikXwYNXjC.efpUr();
            }
        } while (efpUr == this.AAWjF6fH);
        this.ETXmI = efpUr;
    }

    public void wG8XtF(yNnLs ynnls) {
        int efpUr;
        IkXwYNXjC ikXwYNXjC = (IkXwYNXjC) this.yzolvGg;
        int i = this.AAWjF6fH & 7;
        if (i == 1) {
            do {
                ((sql4C0wYA) ynnls).add(Long.valueOf(ikXwYNXjC.VqSO4Lt()));
                if (ikXwYNXjC.ul9uLJUM()) {
                    return;
                } else {
                    efpUr = ikXwYNXjC.efpUr();
                }
            } while (efpUr == this.AAWjF6fH);
            this.ETXmI = efpUr;
            return;
        }
        if (i != 2) {
            throw aQyFXlK.whjgU();
        }
        int wG8XtF = ikXwYNXjC.wG8XtF();
        if ((wG8XtF & 7) != 0) {
            throw new aQyFXlK("Failed to parse the message.");
        }
        int ezDzCv6 = ikXwYNXjC.ezDzCv6() + wG8XtF;
        do {
            ((sql4C0wYA) ynnls).add(Long.valueOf(ikXwYNXjC.VqSO4Lt()));
        } while (ikXwYNXjC.ezDzCv6() < ezDzCv6);
    }

    public void wZgCypW(List list) {
        int JDp16;
        int JDp162;
        KZyfnzK kZyfnzK = (KZyfnzK) this.yzolvGg;
        boolean Ads_z = list instanceof DF2obX7;
        int i = this.AAWjF6fH;
        if (!Ads_z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Boolean.valueOf(kZyfnzK.ETXmI()));
                    if (kZyfnzK.HFMOOd6dn()) {
                        return;
                    } else {
                        JDp16 = kZyfnzK.JDp16();
                    }
                } while (JDp16 == this.AAWjF6fH);
                this.ETXmI = JDp16;
                return;
            }
            if (i2 != 2) {
                throw Fjel5.ezDzCv6();
            }
            int UgSSdblux = kZyfnzK.UgSSdblux() + kZyfnzK.rDKpR1();
            do {
                list.add(Boolean.valueOf(kZyfnzK.ETXmI()));
            } while (kZyfnzK.UgSSdblux() < UgSSdblux);
            Je7HgT(UgSSdblux);
            return;
        }
        DF2obX7 dF2obX7 = (DF2obX7) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                dF2obX7.UgSSdblux(kZyfnzK.ETXmI());
                if (kZyfnzK.HFMOOd6dn()) {
                    return;
                } else {
                    JDp162 = kZyfnzK.JDp16();
                }
            } while (JDp162 == this.AAWjF6fH);
            this.ETXmI = JDp162;
            return;
        }
        if (i3 != 2) {
            throw Fjel5.ezDzCv6();
        }
        int UgSSdblux2 = kZyfnzK.UgSSdblux() + kZyfnzK.rDKpR1();
        do {
            dF2obX7.UgSSdblux(kZyfnzK.ETXmI());
        } while (kZyfnzK.UgSSdblux() < UgSSdblux2);
        Je7HgT(UgSSdblux2);
    }

    public ztup5343z whjgU(int i) {
        return new ztup5343z(EffectDef_lpDEzQ097.nccOKIk2y((QM13DLl5f) this.yzolvGg, i), i, 1L);
    }

    public void y5Wb1RRUB(ln1 ln1Var) {
        int ADIKda;
        int i;
        tm1 tm1Var = (tm1) this.yzolvGg;
        boolean Ads_z = ln1Var instanceof un1;
        int i2 = this.AAWjF6fH;
        if (Ads_z) {
            un1 un1Var = (un1) ln1Var;
            int i3 = i2 & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    Analytics_BvM6dqV.AAWjF6fH();
                    return;
                }
                int l844Z = tm1Var.l844Z() + tm1Var.LjzdkTaiR();
                do {
                    un1Var.pCMOplmOO(tm1Var.wG8XtF());
                } while (tm1Var.l844Z() < l844Z);
                qKXwb9(l844Z);
                return;
            }
            do {
                un1Var.pCMOplmOO(tm1Var.wG8XtF());
                if (tm1Var.ul9uLJUM()) {
                    return;
                } else {
                    i = tm1Var.ADIKda();
                }
            } while (i == this.AAWjF6fH);
        } else {
            int i4 = i2 & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    Analytics_BvM6dqV.AAWjF6fH();
                    return;
                }
                int l844Z2 = tm1Var.l844Z() + tm1Var.LjzdkTaiR();
                do {
                    ln1Var.add(Long.valueOf(tm1Var.wG8XtF()));
                } while (tm1Var.l844Z() < l844Z2);
                qKXwb9(l844Z2);
                return;
            }
            do {
                ln1Var.add(Long.valueOf(tm1Var.wG8XtF()));
                if (tm1Var.ul9uLJUM()) {
                    return;
                } else {
                    ADIKda = tm1Var.ADIKda();
                }
            } while (ADIKda == this.AAWjF6fH);
            i = ADIKda;
        }
        this.ETXmI = i;
    }

    @Override // defpackage.mbcmDHmU
    public synchronized void yzolvGg(uvAWn uvawn) {
        uvAWn[] uvawnArr = (uvAWn[]) this.yzolvGg;
        int i = this.ETXmI;
        this.ETXmI = i + 1;
        uvawnArr[i] = uvawn;
        this.QVd7WzeM--;
    }

    public ZsGXTw2sM(tm1 tm1Var) {
        this.ADIKda = 8;
        this.ETXmI = 0;
        tm1Var.getClass();
        this.yzolvGg = tm1Var;
        tm1Var.ezDzCv6 = this;
    }

    public ZsGXTw2sM(byte[] bArr) {
        this.ADIKda = 7;
        this.yzolvGg = bArr;
        this.AAWjF6fH = bArr.length;
    }

    public ZsGXTw2sM(KZyfnzK kZyfnzK) {
        this.ADIKda = 0;
        this.ETXmI = 0;
        piv5era.f6rOkeW(kZyfnzK, "input");
        this.yzolvGg = kZyfnzK;
        kZyfnzK.whjgU = this;
    }

    public ZsGXTw2sM(IkXwYNXjC ikXwYNXjC) {
        this.ADIKda = 1;
        this.ETXmI = 0;
        Charset charset = rrq6Us.f6rOkeW;
        this.yzolvGg = ikXwYNXjC;
        ikXwYNXjC.AAWjF6fH = this;
    }

    public ZsGXTw2sM(GtD5mWqR gtD5mWqR) {
        this.ADIKda = 3;
        this.yzolvGg = gtD5mWqR;
    }

    public ZsGXTw2sM(int i, int i2, int i3, QM13DLl5f qM13DLl5f) {
        this.ADIKda = 4;
        this.AAWjF6fH = i;
        this.QVd7WzeM = i2;
        this.ETXmI = i3;
        this.yzolvGg = qM13DLl5f;
    }
}
