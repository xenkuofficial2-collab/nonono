package com.google.protobuf;

import defpackage.E0uO4B;
import defpackage.El542b1N;
import defpackage.Fjel5;
import defpackage.HRz2F9a;
import defpackage.KKRRdgraZ;
import defpackage.KZyfnzK;
import defpackage.MKhzAcm;
import defpackage.NVX7Z3;
import defpackage.OHcOk;
import defpackage.W9I6SzU;
import defpackage.ZsGXTw2sM;
import defpackage.c6VIEU;
import defpackage.fYtANAXOh;
import defpackage.iCCvwEy;
import defpackage.lEQ3MlMC;
import defpackage.ld9AgrP2i;
import defpackage.oEssMy;
import defpackage.tobfIrTQ;
import defpackage.xd5R7wH;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes2.dex */
public final class mnVpqW implements W9I6SzU {
    public final boolean ezDzCv6;
    public final fYtANAXOh f6rOkeW;
    public final El542b1N ul9uLJUM;
    public final SLua6ZE whjgU;

    public mnVpqW(SLua6ZE sLua6ZE, El542b1N el542b1N, fYtANAXOh fytanaxoh) {
        this.whjgU = sLua6ZE;
        el542b1N.getClass();
        this.ezDzCv6 = fytanaxoh instanceof K1RHrz;
        this.ul9uLJUM = el542b1N;
        this.f6rOkeW = fytanaxoh;
    }

    @Override // defpackage.W9I6SzU
    public final void AAWjF6fH(Object obj, ld9AgrP2i ld9agrp2i) {
        this.ul9uLJUM.getClass();
        Iterator QVd7WzeM = ((K1RHrz) obj).extensions.QVd7WzeM();
        while (QVd7WzeM.hasNext()) {
            Map.Entry entry = (Map.Entry) QVd7WzeM.next();
            tobfIrTQ tobfirtq = (tobfIrTQ) entry.getKey();
            if (tobfirtq.QVd7WzeM.ADIKda != lEQ3MlMC.MESSAGE || tobfirtq.ETXmI || tobfirtq.yzolvGg) {
                xd5R7wH.UgSSdblux("Found invalid MessageSet item.");
                return;
            }
            int i = tobfirtq.AAWjF6fH;
            Object value = entry.getValue();
            boolean z = value instanceof OHcOk;
            NVX7Z3 nvx7z3 = (NVX7Z3) ld9agrp2i.AAWjF6fH;
            if (z) {
                nvx7z3.v1apS(i, (OHcOk) value);
            } else {
                nvx7z3.O6GpiiET(i, (fYtANAXOh) value);
            }
        }
        this.whjgU.getClass();
        oEssMy oessmy = ((V1u4irID) obj).unknownFields;
        oessmy.getClass();
        ld9agrp2i.getClass();
        for (int i2 = 0; i2 < oessmy.f6rOkeW; i2++) {
            int i3 = oessmy.whjgU[i2] >>> 3;
            Object obj2 = oessmy.ezDzCv6[i2];
            boolean z2 = obj2 instanceof OHcOk;
            NVX7Z3 nvx7z32 = (NVX7Z3) ld9agrp2i.AAWjF6fH;
            if (z2) {
                nvx7z32.v1apS(i3, (OHcOk) obj2);
            } else {
                nvx7z32.O6GpiiET(i3, (fYtANAXOh) obj2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c5 A[EDGE_INSN: B:37:0x00c5->B:38:0x00c5 BREAK  A[LOOP:1: B:20:0x006f->B:28:0x009a], SYNTHETIC] */
    @Override // defpackage.W9I6SzU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ADIKda(Object obj, byte[] bArr, int i, int i2, HRz2F9a hRz2F9a) {
        mnVpqW mnvpqw = this;
        V1u4irID v1u4irID = (V1u4irID) obj;
        oEssMy oessmy = v1u4irID.unknownFields;
        if (oessmy == oEssMy.UgSSdblux) {
            oessmy = new oEssMy();
            v1u4irID.unknownFields = oessmy;
        }
        oEssMy oessmy2 = oessmy;
        E0uO4B ensureExtensionsAreMutable = ((K1RHrz) obj).ensureExtensionsAreMutable();
        int i3 = i;
        c6VIEU c6vieu = null;
        while (i3 < i2) {
            c6VIEU c6vieu2 = c6vieu;
            int qLct9R1Ik = X5PRUel.qLct9R1Ik(bArr, i3, hRz2F9a);
            int i4 = hRz2F9a.ADIKda;
            MKhzAcm mKhzAcm = (MKhzAcm) hRz2F9a.ETXmI;
            fYtANAXOh fytanaxoh = mnvpqw.f6rOkeW;
            El542b1N el542b1N = mnvpqw.ul9uLJUM;
            int i5 = 2;
            if (i4 == 11) {
                int i6 = 0;
                OHcOk oHcOk = null;
                while (qLct9R1Ik < i2) {
                    qLct9R1Ik = X5PRUel.qLct9R1Ik(bArr, qLct9R1Ik, hRz2F9a);
                    int i7 = hRz2F9a.ADIKda;
                    int i8 = i7 >>> 3;
                    int i9 = i7 & 7;
                    if (i8 != i5) {
                        if (i8 == 3) {
                            if (c6vieu2 != null) {
                                qLct9R1Ik = X5PRUel.l844Z(KKRRdgraZ.ezDzCv6.f6rOkeW(c6vieu2.ezDzCv6.getClass()), bArr, qLct9R1Ik, i2, hRz2F9a);
                                ensureExtensionsAreMutable.wZgCypW(c6vieu2.ul9uLJUM, hRz2F9a.QVd7WzeM);
                            } else if (i9 == 2) {
                                qLct9R1Ik = X5PRUel.f6rOkeW(bArr, qLct9R1Ik, hRz2F9a);
                                oHcOk = (OHcOk) hRz2F9a.QVd7WzeM;
                            }
                            i5 = 2;
                        }
                        if (i7 != 12) {
                            break;
                        }
                        qLct9R1Ik = X5PRUel.LjzdkTaiR(i7, bArr, qLct9R1Ik, i2, hRz2F9a);
                        i5 = 2;
                    } else {
                        if (i9 == 0) {
                            qLct9R1Ik = X5PRUel.qLct9R1Ik(bArr, qLct9R1Ik, hRz2F9a);
                            i6 = hRz2F9a.ADIKda;
                            el542b1N.getClass();
                            c6vieu2 = mKhzAcm.whjgU(i6, fytanaxoh);
                            i5 = 2;
                        }
                        if (i7 != 12) {
                        }
                    }
                }
                if (oHcOk != null) {
                    oessmy2.UgSSdblux((i6 << 3) | 2, oHcOk);
                }
                mnvpqw = this;
                i3 = qLct9R1Ik;
            } else if ((i4 & 7) == 2) {
                el542b1N.getClass();
                c6vieu2 = mKhzAcm.whjgU(i4 >>> 3, fytanaxoh);
                if (c6vieu2 != null) {
                    i3 = X5PRUel.l844Z(KKRRdgraZ.ezDzCv6.f6rOkeW(c6vieu2.ezDzCv6.getClass()), bArr, qLct9R1Ik, i2, hRz2F9a);
                    ensureExtensionsAreMutable.wZgCypW(c6vieu2.ul9uLJUM, hRz2F9a.QVd7WzeM);
                } else {
                    i3 = X5PRUel.K9OlLG(i4, bArr, qLct9R1Ik, i2, oessmy2, hRz2F9a);
                }
            } else {
                i3 = X5PRUel.LjzdkTaiR(i4, bArr, qLct9R1Ik, i2, hRz2F9a);
            }
            c6vieu = c6vieu2;
        }
        if (i3 != i2) {
            throw Fjel5.UgSSdblux();
        }
    }

    @Override // defpackage.W9I6SzU
    public final boolean HFMOOd6dn(V1u4irID v1u4irID, V1u4irID v1u4irID2) {
        this.whjgU.getClass();
        if (!v1u4irID.unknownFields.equals(v1u4irID2.unknownFields)) {
            return false;
        }
        if (!this.ezDzCv6) {
            return true;
        }
        this.ul9uLJUM.getClass();
        return ((K1RHrz) v1u4irID).extensions.equals(((K1RHrz) v1u4irID2).extensions);
    }

    public final boolean QVd7WzeM(ZsGXTw2sM zsGXTw2sM, MKhzAcm mKhzAcm, El542b1N el542b1N, E0uO4B e0uO4B, SLua6ZE sLua6ZE, oEssMy oessmy) {
        int i = zsGXTw2sM.AAWjF6fH;
        fYtANAXOh fytanaxoh = this.f6rOkeW;
        if (i != 11) {
            if ((i & 7) != 2) {
                return zsGXTw2sM.vm8bbaTX();
            }
            el542b1N.getClass();
            c6VIEU whjgU = mKhzAcm.whjgU(i >>> 3, fytanaxoh);
            if (whjgU == null) {
                sLua6ZE.getClass();
                return SLua6ZE.whjgU(oessmy, zsGXTw2sM);
            }
            e0uO4B.wZgCypW(whjgU.ul9uLJUM, zsGXTw2sM.IexGxNR(whjgU.ezDzCv6.getClass(), mKhzAcm));
            return true;
        }
        c6VIEU c6vieu = null;
        OHcOk oHcOk = null;
        int i2 = 0;
        while (zsGXTw2sM.ul9uLJUM() != Integer.MAX_VALUE) {
            int i3 = zsGXTw2sM.AAWjF6fH;
            if (i3 == 16) {
                zsGXTw2sM.nRQYckxJL(0);
                i2 = ((KZyfnzK) zsGXTw2sM.yzolvGg).rDKpR1();
                el542b1N.getClass();
                c6vieu = mKhzAcm.whjgU(i2, fytanaxoh);
            } else if (i3 == 26) {
                if (c6vieu != null) {
                    el542b1N.getClass();
                    e0uO4B.wZgCypW(c6vieu.ul9uLJUM, zsGXTw2sM.IexGxNR(c6vieu.ezDzCv6.getClass(), mKhzAcm));
                } else {
                    oHcOk = zsGXTw2sM.VqSO4Lt();
                }
            } else if (!zsGXTw2sM.vm8bbaTX()) {
                break;
            }
        }
        if (zsGXTw2sM.AAWjF6fH != 12) {
            throw new Fjel5("Protocol message end-group tag did not match expected tag.");
        }
        if (oHcOk != null) {
            if (c6vieu != null) {
                el542b1N.getClass();
                iCCvwEy newBuilderForType = c6vieu.ezDzCv6.newBuilderForType();
                KZyfnzK K9OlLG = oHcOk.K9OlLG();
                newBuilderForType.mergeFrom(K9OlLG, mKhzAcm);
                e0uO4B.wZgCypW(c6vieu.ul9uLJUM, newBuilderForType.buildPartial());
                K9OlLG.f6rOkeW(0);
                return true;
            }
            sLua6ZE.getClass();
            oessmy.UgSSdblux((i2 << 3) | 2, oHcOk);
        }
        return true;
    }

    @Override // defpackage.W9I6SzU
    public final int UgSSdblux(V1u4irID v1u4irID) {
        this.whjgU.getClass();
        oEssMy oessmy = v1u4irID.unknownFields;
        int i = oessmy.ul9uLJUM;
        if (i == -1) {
            int i2 = 0;
            for (int i3 = 0; i3 < oessmy.f6rOkeW; i3++) {
                int i4 = oessmy.whjgU[i3] >>> 3;
                i2 += NVX7Z3.f6rOkeW(3, (OHcOk) oessmy.ezDzCv6[i3]) + NVX7Z3.ul9uLJUM(i4) + NVX7Z3.ezDzCv6(2) + (NVX7Z3.ezDzCv6(1) * 2);
            }
            oessmy.ul9uLJUM = i2;
            i = i2;
        }
        if (!this.ezDzCv6) {
            return i;
        }
        this.ul9uLJUM.getClass();
        return ((K1RHrz) v1u4irID).extensions.UgSSdblux() + i;
    }

    @Override // defpackage.W9I6SzU
    public final boolean ezDzCv6(Object obj) {
        this.ul9uLJUM.getClass();
        return ((K1RHrz) obj).extensions.ADIKda();
    }

    @Override // defpackage.W9I6SzU
    public final void f6rOkeW(Object obj, Object obj2) {
        YxwFqnhGZ.ETXmI(this.whjgU, obj, obj2);
        if (this.ezDzCv6) {
            this.ul9uLJUM.getClass();
            E0uO4B e0uO4B = ((K1RHrz) obj2).extensions;
            if (e0uO4B.f6rOkeW.isEmpty()) {
                return;
            }
            ((K1RHrz) obj).ensureExtensionsAreMutable().yzolvGg(e0uO4B);
        }
    }

    @Override // defpackage.W9I6SzU
    public final int l844Z(V1u4irID v1u4irID) {
        this.whjgU.getClass();
        int hashCode = v1u4irID.unknownFields.hashCode();
        if (!this.ezDzCv6) {
            return hashCode;
        }
        this.ul9uLJUM.getClass();
        return ((K1RHrz) v1u4irID).extensions.f6rOkeW.hashCode() + (hashCode * 53);
    }

    @Override // defpackage.W9I6SzU
    public final void pCMOplmOO(Object obj, ZsGXTw2sM zsGXTw2sM, MKhzAcm mKhzAcm) {
        SLua6ZE sLua6ZE = this.whjgU;
        sLua6ZE.getClass();
        oEssMy f6rOkeW = SLua6ZE.f6rOkeW(obj);
        El542b1N el542b1N = this.ul9uLJUM;
        el542b1N.getClass();
        E0uO4B ensureExtensionsAreMutable = ((K1RHrz) obj).ensureExtensionsAreMutable();
        while (zsGXTw2sM.ul9uLJUM() != Integer.MAX_VALUE) {
            try {
                mnVpqW mnvpqw = this;
                ZsGXTw2sM zsGXTw2sM2 = zsGXTw2sM;
                MKhzAcm mKhzAcm2 = mKhzAcm;
                if (!mnvpqw.QVd7WzeM(zsGXTw2sM2, mKhzAcm2, el542b1N, ensureExtensionsAreMutable, sLua6ZE, f6rOkeW)) {
                    break;
                }
                this = mnvpqw;
                zsGXTw2sM = zsGXTw2sM2;
                mKhzAcm = mKhzAcm2;
            } finally {
                ((V1u4irID) obj).unknownFields = f6rOkeW;
            }
        }
    }

    @Override // defpackage.W9I6SzU
    public final Object ul9uLJUM() {
        fYtANAXOh fytanaxoh = this.f6rOkeW;
        return fytanaxoh instanceof V1u4irID ? ((V1u4irID) fytanaxoh).newMutableInstance() : fytanaxoh.newBuilderForType().buildPartial();
    }

    @Override // defpackage.W9I6SzU
    public final void whjgU(Object obj) {
        this.whjgU.getClass();
        oEssMy oessmy = ((V1u4irID) obj).unknownFields;
        if (oessmy.l844Z) {
            oessmy.l844Z = false;
        }
        this.ul9uLJUM.getClass();
        ((K1RHrz) obj).extensions.ETXmI();
    }
}
