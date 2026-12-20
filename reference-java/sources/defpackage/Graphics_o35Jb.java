package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Process;
import android.os.RemoteException;
import android.os.ext.SdkExtensions;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public class Graphics_o35Jb implements k {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public Object ETXmI;
    public Object LyrUgTu;
    public final Object QVd7WzeM;
    public Object yzolvGg;

    public Graphics_o35Jb(Net_M1A8Hm7 m1A8Hm7) {
        this.ADIKda = 8;
        ArrayList arrayList = (ArrayList) m1A8Hm7.QVd7WzeM;
        int size = arrayList.size();
        this.QVd7WzeM = (String[]) ((ArrayList) m1A8Hm7.AAWjF6fH).toArray(new String[size]);
        int size2 = arrayList.size();
        double[] dArr = new double[size2];
        for (int i = 0; i < size2; i++) {
            dArr[i] = ((Double) arrayList.get(i)).doubleValue();
        }
        this.ETXmI = dArr;
        ArrayList arrayList2 = (ArrayList) m1A8Hm7.ETXmI;
        int size3 = arrayList2.size();
        double[] dArr2 = new double[size3];
        for (int i2 = 0; i2 < size3; i2++) {
            dArr2[i2] = ((Double) arrayList2.get(i2)).doubleValue();
        }
        this.yzolvGg = dArr2;
        this.LyrUgTu = new int[size];
        this.AAWjF6fH = 0;
    }

    public static /* synthetic */ void ETXmI(Graphics_o35Jb o35jb, String str, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = o35jb.AAWjF6fH;
        }
        o35jb.QVd7WzeM(i, str, (i2 & 4) != 0 ? "" : "It Net_is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'");
        throw null;
    }

    public String AAWjF6fH() {
        String str;
        StringBuilder sb = (StringBuilder) this.yzolvGg;
        String str2 = (String) this.LyrUgTu;
        String str3 = (String) this.ETXmI;
        if (str3 != null) {
            str3.getClass();
            this.ETXmI = null;
            return str3;
        }
        int wDcZsq = wDcZsq();
        if (wDcZsq >= str2.length() || wDcZsq == -1) {
            ETXmI(this, "EOF", wDcZsq, 4);
            throw null;
        }
        byte rGxYDgGQl = EffectDef_merbN6e.rGxYDgGQl(str2.charAt(wDcZsq));
        if (rGxYDgGQl == 1) {
            return ADIKda();
        }
        if (rGxYDgGQl != 0) {
            ETXmI(this, "Expected beginning Ads_of the string, but got " + str2.charAt(wDcZsq), 0, 6);
            throw null;
        }
        boolean Ads_z = false;
        while (EffectDef_merbN6e.rGxYDgGQl(str2.charAt(wDcZsq)) == 0) {
            wDcZsq++;
            if (wDcZsq >= str2.length()) {
                sb.append((CharSequence) str2, this.AAWjF6fH, wDcZsq);
                int qLct9R1Ik = qLct9R1Ik(wDcZsq);
                if (qLct9R1Ik == -1) {
                    this.AAWjF6fH = wDcZsq;
                    sb.append((CharSequence) str2, 0, 0);
                    String sb2 = sb.toString();
                    sb.setLength(0);
                    return sb2;
                }
                wDcZsq = qLct9R1Ik;
                Ads_z = true;
            }
        }
        int i = this.AAWjF6fH;
        if (Ads_z) {
            sb.append((CharSequence) str2, i, wDcZsq);
            String sb3 = sb.toString();
            sb.setLength(0);
            str = sb3;
        } else {
            str = str2.subSequence(i, wDcZsq).toString();
        }
        this.AAWjF6fH = wDcZsq;
        return str;
    }

    public String ADIKda() {
        String str = (String) this.ETXmI;
        if (str == null) {
            return UgSSdblux();
        }
        str.getClass();
        this.ETXmI = null;
        return str;
    }

    public g6 BeCsUfuE() {
        if (!j8bBm6Bc()) {
            Analytics_xd5R7wH.UgSSdblux("Service not connected. Please start a connection before using the service.");
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("package_name", (String) this.ETXmI);
        try {
            p8 p8Var = (p8) ((r8) this.yzolvGg);
            Parcel ZcicS = p8Var.ZcicS();
            o8.ezDzCv6(ZcicS, bundle);
            Parcel ofb4fG = p8Var.ofb4fG(ZcicS, 1);
            Bundle bundle2 = (Bundle) o8.whjgU(ofb4fG, Bundle.CREATOR);
            ofb4fG.recycle();
            return new g6(21, bundle2);
        } catch (RemoteException e) {
            PoseTrack_m6rBuRHqC.IexGxNR();
            this.AAWjF6fH = 0;
            throw e;
        }
    }

    public void HFMOOd6dn(char c) {
        int i = this.AAWjF6fH;
        if (i == -1) {
            lfEweIeJ(c);
            throw null;
        }
        String str = (String) this.LyrUgTu;
        while (i < str.length()) {
            int i2 = i + 1;
            char charAt = str.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                this.AAWjF6fH = i2;
                if (charAt == c) {
                    return;
                }
                lfEweIeJ(c);
                throw null;
            }
            i = i2;
        }
        this.AAWjF6fH = -1;
        lfEweIeJ(c);
        throw null;
    }

    public boolean IexGxNR(Graphics_o35Jb o35jb, int i) {
        return o35jb != null && Objects.equals(((ly1[]) this.QVd7WzeM)[i], ((ly1[]) o35jb.QVd7WzeM)[i]) && Objects.equals(((LyWrbTPVj[]) this.ETXmI)[i], ((LyWrbTPVj[]) o35jb.ETXmI)[i]);
    }

    public void JDp16(double[] dArr, double[] dArr2, double[] dArr3) {
        int[] iArr = (int[]) this.QVd7WzeM;
        int[] iArr2 = (int[]) this.ETXmI;
        int[] iArr3 = (int[]) this.yzolvGg;
        double[] dArr4 = (double[]) this.LyrUgTu;
        int i = this.AAWjF6fH;
        for (int i2 = 0; i2 < i; i2++) {
            dArr3[i2] = dArr[iArr[i2]];
        }
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = iArr2[i3];
            int i5 = iArr3[i3] - i4;
            double d = dArr3[i3];
            while (i4 < i3) {
                d -= dArr4[i5 + i4] * dArr3[i4];
                i4++;
            }
            dArr3[i3] = d / dArr4[i5 + i3];
        }
        for (int i6 = i - 1; -1 < i6; i6--) {
            int i7 = iArr2[i6];
            int Ads_i8 = iArr3[i6] - i7;
            double d2 = dArr3[i6] / dArr4[Ads_i8 + i6];
            dArr3[i6] = d2;
            while (i7 < i6) {
                dArr3[i7] = dArr3[i7] - (dArr4[Ads_i8 + i7] * d2);
                i7++;
            }
        }
        for (int UI_i9 = 0; UI_i9 < i; UI_i9++) {
            dArr2[iArr[UI_i9]] = dArr3[UI_i9];
        }
    }

    public int K9OlLG() {
        Paint.Cap strokeCap = ((Paint) this.QVd7WzeM).getStrokeCap();
        int i = strokeCap == null ? -1 : fUrKL7mVT.f6rOkeW[strokeCap.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 0 : 2;
        }
        return 1;
    }

    public void LjzdkTaiR(int i) {
        ((Paint) this.QVd7WzeM).setFilterBitmap(!(i == 0));
    }

    public int LyrUgTu(CharSequence charSequence, int i) {
        char charAt = charSequence.charAt(i);
        if ('0' <= charAt && charAt < ':') {
            return charAt - '0';
        }
        if ('a' <= charAt && charAt < 'g') {
            return charAt - 'W';
        }
        if ('A' <= charAt && charAt < 'G') {
            return charAt - '7';
        }
        ETXmI(this, "Invalid toHexChar char '" + charAt + "' in unicode escape", 0, 6);
        throw null;
    }

    public boolean Nz1TwXGk(int i) {
        return ((ly1[]) this.QVd7WzeM)[i] != null;
    }

    public void O6GpiiET(long j) {
        ((Paint) this.QVd7WzeM).setColor(Timeline_an1.nRQYckxJL(j));
    }

    public void QVd7WzeM(int i, String str, String str2) {
        str2.getClass();
        throw EffectDef_merbN6e.pCMOplmOO(i, str + " at path: " + ((WorkMgr_w0) this.QVd7WzeM).rj2oTU() + (str2.length() == 0 ? "" : "\n".concat(str2)), (String) this.LyrUgTu);
    }

    public String UgSSdblux() {
        String str;
        StringBuilder sb = (StringBuilder) this.yzolvGg;
        String str2 = (String) this.LyrUgTu;
        HFMOOd6dn('\"');
        int i = this.AAWjF6fH;
        int rinpGNjq6 = FrFCZD.rinpGNjq6(str2, '\"', i, false, 4);
        if (rinpGNjq6 == -1) {
            AAWjF6fH();
            yzolvGg((byte) 1, false);
            throw null;
        }
        int i2 = i;
        while (i2 < rinpGNjq6) {
            if (str2.charAt(i2) == '\\') {
                int i3 = this.AAWjF6fH;
                char charAt = str2.charAt(i2);
                boolean Ads_z = false;
                while (charAt != '\"') {
                    if (charAt == '\\') {
                        sb.append((CharSequence) str2, i3, i2);
                        int qLct9R1Ik = qLct9R1Ik(i2 + 1);
                        if (qLct9R1Ik == -1) {
                            ETXmI(this, "Expected escape sequence to continue, got EOF", 0, 6);
                            throw null;
                        }
                        int i4 = qLct9R1Ik + 1;
                        char charAt2 = str2.charAt(qLct9R1Ik);
                        if (charAt2 == 'u') {
                            i4 = whjgU(str2, i4);
                        } else {
                            char c = charAt2 < 'u' ? qkoDG.f6rOkeW[charAt2] : (char) 0;
                            if (c == 0) {
                                ETXmI(this, "Invalid escaped char '" + charAt2 + '\'', 0, 6);
                                throw null;
                            }
                            sb.append(c);
                        }
                        i3 = qLct9R1Ik(i4);
                        if (i3 == -1) {
                            ETXmI(this, "Unexpected EOF", i3, 4);
                            throw null;
                        }
                    } else {
                        i2++;
                        if (i2 >= str2.length()) {
                            sb.append((CharSequence) str2, i3, i2);
                            i3 = qLct9R1Ik(i2);
                            if (i3 == -1) {
                                ETXmI(this, "Unexpected EOF", i3, 4);
                                throw null;
                            }
                        } else {
                            continue;
                            charAt = str2.charAt(i2);
                        }
                    }
                    i2 = i3;
                    Ads_z = true;
                    charAt = str2.charAt(i2);
                }
                if (Ads_z) {
                    sb.append((CharSequence) str2, i3, i2);
                    String sb2 = sb.toString();
                    sb.setLength(0);
                    str = sb2;
                } else {
                    str = str2.subSequence(i3, i2).toString();
                }
                this.AAWjF6fH = i2 + 1;
                return str;
            }
            i2++;
        }
        this.AAWjF6fH = rinpGNjq6 + 1;
        return str2.substring(i, rinpGNjq6);
    }

    public int VqSO4Lt() {
        Paint.Join strokeJoin = ((Paint) this.QVd7WzeM).getStrokeJoin();
        int i = strokeJoin == null ? -1 : fUrKL7mVT.whjgU[strokeJoin.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 2;
    }

    public void YjE2wtb2(int i) {
        ((Paint) this.QVd7WzeM).setStyle(i == 1 ? Paint.Style.STROKE : Paint.Style.FILL);
    }

    public void efpUr(int i) {
        ((Paint) this.QVd7WzeM).setStrokeJoin(i == 0 ? Paint.Join.MITER : i == 2 ? Paint.Join.BEVEL : i == 1 ? Paint.Join.ROUND : Paint.Join.MITER);
    }

    public boolean ezDzCv6() {
        int i = this.AAWjF6fH;
        if (i == -1) {
            return false;
        }
        String str = (String) this.LyrUgTu;
        while (i < str.length()) {
            char charAt = str.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                this.AAWjF6fH = i;
                return (charAt == ',' || charAt == ':' || charAt == ']' || charAt == '}') ? false : true;
            }
            i++;
        }
        this.AAWjF6fH = i;
        return false;
    }

    @Override // defpackage.k
    public void f6rOkeW(sn0 sn0Var, eDfWaj edfwaj, SkK71T skK71T) {
    }

    public boolean j8bBm6Bc() {
        return (this.AAWjF6fH != 2 || ((r8) this.yzolvGg) == null || ((w) this.LyrUgTu) == null) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized void jFnKp() {
        wl0 wl0Var;
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.bzfNCpUGK)).booleanValue() && !h32.YjE2wtb2.pCMOplmOO.HFMOOd6dn().LyrUgTu().AAWjF6fH) {
            ((ArrayDeque) this.yzolvGg).clear();
            return;
        }
        synchronized (this) {
            try {
                boolean Ads_z = false;
                Object[] objArr = 0;
                if (((cs0) this.LyrUgTu) == null) {
                    while (true) {
                        ArrayDeque arrayDeque = (ArrayDeque) this.yzolvGg;
                        if (arrayDeque.isEmpty()) {
                            break;
                        }
                        wl0Var = (wl0) arrayDeque.pollFirst();
                        if (wl0Var == null) {
                            break;
                        }
                        go0 go0Var = wl0Var.HFMOOd6dn;
                        if (go0Var != null) {
                            UI_SfPYoFu sfPYoFu = (UI_SfPYoFu) this.QVd7WzeM;
                            synchronized (sfPYoFu) {
                                zn0 zn0Var = (zn0) ((ConcurrentHashMap) sfPYoFu.AAWjF6fH).get(go0Var);
                                if (zn0Var == null) {
                                    break;
                                }
                                eo0 eo0Var = (eo0) sfPYoFu.QVd7WzeM;
                                zn0Var.f6rOkeW();
                                if (zn0Var.f6rOkeW.size() < eo0Var.yzolvGg) {
                                    break;
                                }
                            }
                        }
                    }
                    cs0 cs0Var = new cs0((UI_SfPYoFu) this.QVd7WzeM, (yc0) this.ETXmI, wl0Var);
                    this.LyrUgTu = cs0Var;
                    v01 v01Var = new v01(this, wl0Var, Ads_z, 25);
                    synchronized (cs0Var) {
                        g71 nxY6Wnl = PoseTrack_fr1.nxY6Wnl((q61) cs0Var.ul9uLJUM, M5e2D.LyrUgTu, wl0Var.l844Z);
                        nxY6Wnl.l844Z(new Ads_z71((Object) nxY6Wnl, (int) (objArr == true ? 1 : 0), (Object) v01Var), wl0Var.l844Z);
                    }
                }
            } finally {
            }
        }
    }

    public void kYyJL6z(Graphics_mwICN mwicn) {
        ((Paint) this.QVd7WzeM).setPathEffect(mwicn != null ? mwicn.f6rOkeW : null);
        this.LyrUgTu = mwicn;
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01d1  */
    @Override // defpackage.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void l844Z(xi0 xi0Var) {
        SparseArray sparseArray;
        int i;
        p gVar;
        p gVar2;
        SparseArray sparseArray2;
        int i2;
        if (xi0Var.BeCsUfuE() != 2) {
            return;
        }
        m mVar = (m) this.LyrUgTu;
        List list = mVar.f6rOkeW;
        SparseArray sparseArray3 = mVar.UgSSdblux;
        SparseBooleanArray sparseBooleanArray = mVar.HFMOOd6dn;
        int i3 = 0;
        sn0 sn0Var = (sn0) list.get(0);
        if ((xi0Var.BeCsUfuE() & Token.CATCH) != 0) {
            xi0Var.lfEweIeJ(1);
            int jFnKp = xi0Var.jFnKp();
            int i4 = 3;
            xi0Var.lfEweIeJ(3);
            tg0 tg0Var = (tg0) this.QVd7WzeM;
            xi0Var.j8bBm6Bc(tg0Var.f6rOkeW, 0, 2);
            tg0Var.ul9uLJUM(0);
            tg0Var.UgSSdblux(3);
            int i5 = 13;
            mVar.wZgCypW = tg0Var.pCMOplmOO(13);
            xi0Var.j8bBm6Bc(tg0Var.f6rOkeW, 0, 2);
            tg0Var.ul9uLJUM(0);
            int i6 = 4;
            tg0Var.UgSSdblux(4);
            xi0Var.lfEweIeJ(tg0Var.pCMOplmOO(12));
            SparseArray sparseArray4 = (SparseArray) this.ETXmI;
            sparseArray4.clear();
            SparseIntArray sparseIntArray = (SparseIntArray) this.yzolvGg;
            sparseIntArray.clear();
            int wG8XtF = xi0Var.wG8XtF();
            while (wG8XtF > 0) {
                xi0Var.j8bBm6Bc(tg0Var.f6rOkeW, i3, 5);
                tg0Var.ul9uLJUM(i3);
                int pCMOplmOO = tg0Var.pCMOplmOO(8);
                tg0Var.UgSSdblux(i4);
                int pCMOplmOO2 = tg0Var.pCMOplmOO(i5);
                tg0Var.UgSSdblux(i6);
                int pCMOplmOO3 = tg0Var.pCMOplmOO(12);
                int i7 = xi0Var.whjgU;
                int Ads_i8 = i7 + pCMOplmOO3;
                String str = null;
                ArrayList arrayList = null;
                int UI_i9 = -1;
                int i10 = 0;
                while (xi0Var.whjgU < Ads_i8) {
                    int BeCsUfuE = xi0Var.BeCsUfuE();
                    int BeCsUfuE2 = xi0Var.whjgU + xi0Var.BeCsUfuE();
                    if (BeCsUfuE2 > Ads_i8) {
                        SparseArray sparseArray5 = sparseArray3;
                        tg0 tg0Var2 = tg0Var;
                        xi0Var.JDp16(Ads_i8);
                        WorkMgr_w0 w0Var = new WorkMgr_w0(UI_i9, str, i10, arrayList, Arrays.copyOfRange(xi0Var.f6rOkeW, i7, Ads_i8));
                        String str2 = str;
                        if (pCMOplmOO != 6 || pCMOplmOO == 5) {
                            pCMOplmOO = UI_i9;
                        }
                        wG8XtF -= pCMOplmOO3 + 5;
                        if (sparseBooleanArray.get(pCMOplmOO2)) {
                            GLRender_qv0 qv0Var = mVar.ul9uLJUM;
                            if (pCMOplmOO != 2) {
                                i = 3;
                                i6 = 4;
                                if (pCMOplmOO == 3 || pCMOplmOO == 4) {
                                    gVar2 = new g(new d(str2, w0Var.rDKpR1(), "video/mp2t"));
                                } else {
                                    if (pCMOplmOO == 21) {
                                        gVar = new g(new F4593());
                                    } else if (pCMOplmOO == 27) {
                                        gVar = new g(new DvIf1cV(new Net_M1A8Hm7(qv0Var.nccOKIk2y(w0Var))));
                                    } else if (pCMOplmOO == 36) {
                                        gVar = new g(new I8J7CW(new Net_M1A8Hm7(qv0Var.nccOKIk2y(w0Var))));
                                    } else if (pCMOplmOO == 45) {
                                        gVar = new g(new e());
                                    } else if (pCMOplmOO == 89) {
                                        gVar2 = new g(new F4593((List) w0Var.QVd7WzeM));
                                    } else if (pCMOplmOO == 172) {
                                        gVar2 = new g(new FvKYDp(str2, w0Var.rDKpR1(), "video/mp2t", 1));
                                    } else if (pCMOplmOO == 257) {
                                        gVar = new l(new UI_SfPYoFu("application/vnd.dvb.ait", 1));
                                    } else if (pCMOplmOO != 128) {
                                        if (pCMOplmOO != 129) {
                                            if (pCMOplmOO != 138) {
                                                if (pCMOplmOO != 139) {
                                                    switch (pCMOplmOO) {
                                                        case 15:
                                                            gVar2 = new g(new ur9DsFD(w0Var.rDKpR1(), str2, "video/mp2t", false));
                                                            break;
                                                        case 16:
                                                            gVar = new g(new hweeZBU0K(new UI_SfPYoFu(qv0Var.nccOKIk2y(w0Var))));
                                                            break;
                                                        case 17:
                                                            gVar2 = new g(new c(str2, w0Var.rDKpR1()));
                                                            break;
                                                        default:
                                                            switch (pCMOplmOO) {
                                                                case Token.LABEL /* 134 */:
                                                                    gVar = new l(new UI_SfPYoFu("application/x-scte35", 1));
                                                                    break;
                                                                case Token.TARGET /* 135 */:
                                                                    break;
                                                                case Token.LOOP /* 136 */:
                                                                    break;
                                                                default:
                                                                    gVar = null;
                                                                    break;
                                                            }
                                                    }
                                                } else {
                                                    gVar2 = new g(new rSGnTOZg(str2, w0Var.rDKpR1(), 5408));
                                                }
                                            }
                                            gVar2 = new g(new rSGnTOZg(str2, w0Var.rDKpR1(), 4096));
                                        }
                                        gVar2 = new g(new FvKYDp(str2, w0Var.rDKpR1(), "video/mp2t", 0));
                                    }
                                    sparseIntArray.put(pCMOplmOO2, pCMOplmOO2);
                                    sparseArray4.put(pCMOplmOO2, gVar);
                                }
                                gVar = gVar2;
                                sparseIntArray.put(pCMOplmOO2, pCMOplmOO2);
                                sparseArray4.put(pCMOplmOO2, gVar);
                            } else {
                                i6 = 4;
                                i = 3;
                            }
                            gVar = new g(new cOeQdjuEa(new UI_SfPYoFu(qv0Var.nccOKIk2y(w0Var)), "video/mp2t"));
                            sparseIntArray.put(pCMOplmOO2, pCMOplmOO2);
                            sparseArray4.put(pCMOplmOO2, gVar);
                        } else {
                            i6 = 4;
                            i = 3;
                        }
                        i4 = i;
                        tg0Var = tg0Var2;
                        sparseArray3 = sparseArray5;
                        i3 = 0;
                        i5 = 13;
                    } else {
                        tg0 tg0Var3 = tg0Var;
                        if (BeCsUfuE == 5) {
                            long vnhhF08tq = xi0Var.vnhhF08tq();
                            if (vnhhF08tq != 1094921523) {
                                if (vnhhF08tq != 1161904947) {
                                    if (vnhhF08tq != 1094921524) {
                                        if (vnhhF08tq == 1212503619) {
                                            sparseArray2 = sparseArray3;
                                            i2 = BeCsUfuE2;
                                            UI_i9 = 36;
                                        }
                                        sparseArray2 = sparseArray3;
                                        i2 = BeCsUfuE2;
                                    }
                                    sparseArray2 = sparseArray3;
                                    i2 = BeCsUfuE2;
                                    UI_i9 = Token.TEMPLATE_LITERAL_SUBST;
                                }
                                sparseArray2 = sparseArray3;
                                UI_i9 = 135;
                                i2 = BeCsUfuE2;
                            }
                            sparseArray2 = sparseArray3;
                            i2 = BeCsUfuE2;
                            UI_i9 = Token.FINALLY;
                        } else {
                            if (BeCsUfuE != 106) {
                                if (BeCsUfuE != 122) {
                                    if (BeCsUfuE == 127) {
                                        int BeCsUfuE3 = xi0Var.BeCsUfuE();
                                        if (BeCsUfuE3 != 21) {
                                            if (BeCsUfuE3 == 14) {
                                                sparseArray2 = sparseArray3;
                                                UI_i9 = 136;
                                                i2 = BeCsUfuE2;
                                            } else {
                                                if (BeCsUfuE3 == 33) {
                                                    sparseArray2 = sparseArray3;
                                                    i2 = BeCsUfuE2;
                                                    UI_i9 = Token.JSR;
                                                }
                                                sparseArray2 = sparseArray3;
                                                i2 = BeCsUfuE2;
                                            }
                                        }
                                        sparseArray2 = sparseArray3;
                                        i2 = BeCsUfuE2;
                                        UI_i9 = Token.TEMPLATE_LITERAL_SUBST;
                                    } else if (BeCsUfuE == 123) {
                                        sparseArray2 = sparseArray3;
                                        i2 = BeCsUfuE2;
                                        UI_i9 = Token.EXPR_RESULT;
                                    } else if (BeCsUfuE == 10) {
                                        str = xi0Var.QVd7WzeM(3, StandardCharsets.UTF_8).trim();
                                        sparseArray2 = sparseArray3;
                                        i10 = xi0Var.BeCsUfuE();
                                        i2 = BeCsUfuE2;
                                    } else if (BeCsUfuE == 89) {
                                        ArrayList arrayList2 = new ArrayList();
                                        while (xi0Var.whjgU < BeCsUfuE2) {
                                            String trim = xi0Var.QVd7WzeM(3, StandardCharsets.UTF_8).trim();
                                            xi0Var.BeCsUfuE();
                                            byte[] bArr = new byte[4];
                                            xi0Var.j8bBm6Bc(bArr, 0, 4);
                                            arrayList2.add(new o(trim, bArr));
                                            BeCsUfuE2 = BeCsUfuE2;
                                            sparseArray3 = sparseArray3;
                                        }
                                        sparseArray2 = sparseArray3;
                                        i2 = BeCsUfuE2;
                                        arrayList = arrayList2;
                                        UI_i9 = 89;
                                    } else {
                                        sparseArray2 = sparseArray3;
                                        i2 = BeCsUfuE2;
                                        if (BeCsUfuE == 111) {
                                            UI_i9 = 257;
                                        }
                                    }
                                }
                                sparseArray2 = sparseArray3;
                                UI_i9 = 135;
                                i2 = BeCsUfuE2;
                            }
                            sparseArray2 = sparseArray3;
                            i2 = BeCsUfuE2;
                            UI_i9 = Token.FINALLY;
                        }
                        xi0Var.lfEweIeJ(i2 - xi0Var.whjgU);
                        tg0Var = tg0Var3;
                        sparseArray3 = sparseArray2;
                    }
                }
                SparseArray sparseArray52 = sparseArray3;
                tg0 tg0Var22 = tg0Var;
                xi0Var.JDp16(Ads_i8);
                WorkMgr_w0 w0Var2 = new WorkMgr_w0(UI_i9, str, i10, arrayList, Arrays.copyOfRange(xi0Var.f6rOkeW, i7, Ads_i8));
                String str22 = str;
                if (pCMOplmOO != 6) {
                }
                pCMOplmOO = UI_i9;
                wG8XtF -= pCMOplmOO3 + 5;
                if (sparseBooleanArray.get(pCMOplmOO2)) {
                }
                i4 = i;
                tg0Var = tg0Var22;
                sparseArray3 = sparseArray52;
                i3 = 0;
                i5 = 13;
            }
            SparseArray sparseArray6 = sparseArray3;
            int size = sparseIntArray.size();
            int i11 = 0;
            while (i11 < size) {
                int keyAt = sparseIntArray.keyAt(i11);
                int valueAt = sparseIntArray.valueAt(i11);
                sparseBooleanArray.put(keyAt, true);
                mVar.pCMOplmOO.put(valueAt, true);
                p pVar = (p) sparseArray4.valueAt(i11);
                if (pVar != null) {
                    pVar.f6rOkeW(sn0Var, mVar.QVd7WzeM, new SkK71T(jFnKp, keyAt, 8192));
                    sparseArray = sparseArray6;
                    sparseArray.put(valueAt, pVar);
                } else {
                    sparseArray = sparseArray6;
                }
                i11++;
                sparseArray6 = sparseArray;
            }
            sparseArray6.remove(this.AAWjF6fH);
            mVar.QVd7WzeM.UhKhm3qDn();
            mVar.ETXmI = true;
        }
    }

    public void lfEweIeJ(char c) {
        int i = this.AAWjF6fH;
        if (i > 0 && c == '\"') {
            try {
                this.AAWjF6fH = i - 1;
                String AAWjF6fH = AAWjF6fH();
                this.AAWjF6fH = i;
                if (EffectDef_kpF3wsvz.efpUr(AAWjF6fH, "null")) {
                    QVd7WzeM(this.AAWjF6fH - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.AAWjF6fH = i;
                throw th;
            }
        }
        yzolvGg(EffectDef_merbN6e.rGxYDgGQl(c), true);
        throw null;
    }

    public void nccOKIk2y(int i) {
        ((Paint) this.QVd7WzeM).setStrokeCap(i == 2 ? Paint.Cap.SQUARE : i == 1 ? Paint.Cap.ROUND : i == 0 ? Paint.Cap.BUTT : Paint.Cap.BUTT);
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0183, code lost:
    
        if (r10 == Long.MIN_VALUE) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0186, code lost:
    
        return -r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0187, code lost:
    
        ETXmI(r24, "Numeric value overflow", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x018b, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x015a, code lost:
    
        ETXmI(r24, "Can't convert " + r1 + " to Long", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0171, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0172, code lost:
    
        ETXmI(r24, "Numeric value overflow", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0176, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x013c, code lost:
    
        if (r11 != true) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x013e, code lost:
    
        r3 = java.lang.Math.pow(10.0d, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0177, code lost:
    
        defpackage.Analytics_hLre3N.ADIKda();
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x017a, code lost:
    
        return EffectDef_r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x017b, code lost:
    
        r10 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x018c, code lost:
    
        ETXmI(r24, "Expected numeric literal", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0191, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0101, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00e5, code lost:
    
        ETXmI(r24, "Unexpected symbol '" + r5 + "' in numeric literal", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00fc, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00fd, code lost:
    
        if (r12 == r1) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00ff, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0102, code lost:
    
        if (r1 == r12) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0104, code lost:
    
        if (r14 == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0108, code lost:
    
        if (r1 == (r12 - 1)) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x010e, code lost:
    
        if (r3 == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0110, code lost:
    
        if (r5 == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0118, code lost:
    
        if (r2.charAt(r12) != '\"') goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x011a, code lost:
    
        r12 = r12 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x011d, code lost:
    
        ETXmI(r24, "Expected closing quotation mark", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0123, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0124, code lost:
    
        ETXmI(r24, "EOF", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0128, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0129, code lost:
    
        r24.AAWjF6fH = r12;
        r1 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x012d, code lost:
    
        if (r13 == false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x012f, code lost:
    
        r1 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0132, code lost:
    
        if (r11 != false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0134, code lost:
    
        r3 = java.lang.Math.pow(10.0d, -r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0143, code lost:
    
        r1 = r1 * r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0148, code lost:
    
        if (r1 > 9.223372036854776E18d) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x014e, code lost:
    
        if (r1 < (-9.223372036854776E18d)) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0156, code lost:
    
        if (java.lang.Math.floor(r1) != r1) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0158, code lost:
    
        r10 = (long) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x017c, code lost:
    
        if (r14 == false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x017e, code lost:
    
        return r10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long pCMOplmOO() {
        boolean Ads_z;
        int qLct9R1Ik = qLct9R1Ik(wDcZsq());
        String str = (String) this.LyrUgTu;
        int i = 6;
        if (qLct9R1Ik >= str.length() || qLct9R1Ik == -1) {
            ETXmI(this, "EOF", 0, 6);
            throw null;
        }
        if (str.charAt(qLct9R1Ik) == '\"') {
            qLct9R1Ik++;
            if (qLct9R1Ik == str.length()) {
                ETXmI(this, "EOF", 0, 6);
                throw null;
            }
            Ads_z = true;
        } else {
            Ads_z = false;
        }
        int i2 = qLct9R1Ik;
        boolean z2 = false;
        boolean z3 = false;
        boolean Ads_z4 = false;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        while (true) {
            long j4 = j2;
            if (i2 == str.length()) {
                break;
            }
            char charAt = str.charAt(i2);
            if ((charAt != 'e' && charAt != 'E') || z3) {
                if (charAt == '-' && z3) {
                    if (i2 == qLct9R1Ik) {
                        ETXmI(this, "Unexpected symbol '-' in numeric literal", 0, 6);
                        throw null;
                    }
                    i2++;
                    z2 = false;
                } else if (charAt != '+' || !z3) {
                    if (charAt != '-') {
                        if (EffectDef_merbN6e.rGxYDgGQl(charAt) != 0) {
                            break;
                        }
                        i2++;
                        int i3 = charAt - '0';
                        if (i3 < 0 || i3 >= 10) {
                            break;
                        }
                        if (z3) {
                            j = (j * 10) + i3;
                        } else {
                            j3 = (j3 * 10) - i3;
                            if (j3 > j4) {
                                ETXmI(this, "Numeric value overflow", 0, 6);
                                throw null;
                            }
                        }
                    } else {
                        if (i2 != qLct9R1Ik) {
                            ETXmI(this, "Unexpected symbol '-' in numeric literal", 0, 6);
                            throw null;
                        }
                        i2++;
                        j2 = j4;
                        i = 6;
                        Ads_z4 = true;
                    }
                } else {
                    if (i2 == qLct9R1Ik) {
                        ETXmI(this, "Unexpected symbol '+' in numeric literal", 0, 6);
                        throw null;
                    }
                    i2++;
                    j2 = j4;
                    i = 6;
                    z2 = true;
                }
                j2 = j4;
                i = 6;
            } else {
                if (i2 == qLct9R1Ik) {
                    ETXmI(this, "Unexpected symbol " + charAt + " in numeric literal", 0, i);
                    throw null;
                }
                i2++;
                j2 = j4;
                z2 = true;
                z3 = true;
            }
        }
    }

    public int qLct9R1Ik(int i) {
        if (i < ((String) this.LyrUgTu).length()) {
            return i;
        }
        return -1;
    }

    public boolean rDKpR1() {
        int wDcZsq = wDcZsq();
        String str = (String) this.LyrUgTu;
        if (wDcZsq >= str.length() || wDcZsq == -1 || str.charAt(wDcZsq) != ',') {
            return false;
        }
        this.AAWjF6fH++;
        return true;
    }

    public void rGxYDgGQl(int i) {
        if (this.AAWjF6fH == i) {
            return;
        }
        this.AAWjF6fH = i;
        Paint paint = (Paint) this.QVd7WzeM;
        if (Build.VERSION.SDK_INT >= 29) {
            paint.setBlendMode(EffectDef_kg2B870dM.jFnKp(i));
        } else {
            paint.setXfermode(new PorterDuffXfermode(EffectDef_kg2B870dM.DeqBrqJkz(i)));
        }
    }

    public void rj2oTU(float f) {
        ((Paint) this.QVd7WzeM).setAlpha((int) Math.rint(f * 255.0f));
    }

    public String toString() {
        switch (this.ADIKda) {
            case 5:
                StringBuilder sb = new StringBuilder("JsonReader(source='");
                sb.append(this.LyrUgTu);
                sb.append("', currentPosition=");
                return v9PYFr2V.LyrUgTu(sb, this.AAWjF6fH, ')');
            default:
                return super.toString();
        }
    }

    public void u7AVZt5(Shader shader) {
        this.ETXmI = shader;
        ((Paint) this.QVd7WzeM).setShader(shader);
    }

    public void ul9uLJUM(int i, String str) {
        String str2 = (String) this.LyrUgTu;
        if (str2.length() - i < str.length()) {
            ETXmI(this, "Unexpected end Ads_of boolean literal", 0, 6);
            throw null;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i2) != (str2.charAt(i + i2) | ' ')) {
                ETXmI(this, "Expected valid boolean literal prefix, but had '" + AAWjF6fH() + '\'', 0, 6);
                throw null;
            }
        }
        this.AAWjF6fH = str.length() + i;
    }

    public void v1apS(pI9VjHN pi9vjhn) {
        this.yzolvGg = pi9vjhn;
        ((Paint) this.QVd7WzeM).setColorFilter(pi9vjhn != null ? pi9vjhn.f6rOkeW : null);
    }

    public int wDcZsq() {
        char charAt;
        int i = this.AAWjF6fH;
        if (i == -1) {
            return i;
        }
        String str = (String) this.LyrUgTu;
        while (i < str.length() && ((charAt = str.charAt(i)) == ' ' || charAt == '\n' || charAt == '\r' || charAt == '\t')) {
            i++;
        }
        this.AAWjF6fH = i;
        return i;
    }

    public void wG8XtF(float f) {
        ((Paint) this.QVd7WzeM).setStrokeWidth(f);
    }

    public long wZgCypW() {
        return ((((int[]) this.QVd7WzeM).length + ((int[]) this.ETXmI).length + ((int[]) this.yzolvGg).length) * 4) + (((double[]) this.LyrUgTu).length * 8);
    }

    public int whjgU(CharSequence charSequence, int i) {
        int i2 = i + 4;
        if (i2 < charSequence.length()) {
            ((StringBuilder) this.yzolvGg).append((char) (LyrUgTu(charSequence, i + 3) + (LyrUgTu(charSequence, i) << 12) + (LyrUgTu(charSequence, i + 1) << 8) + (LyrUgTu(charSequence, i + 2) << 4)));
            return i2;
        }
        this.AAWjF6fH = i;
        if (i2 < charSequence.length()) {
            return whjgU(charSequence, this.AAWjF6fH);
        }
        ETXmI(this, "Unexpected EOF during unicode escape", 0, 6);
        throw null;
    }

    public void yzolvGg(byte Ads_b, boolean Ads_z) {
        String str = (String) this.LyrUgTu;
        String nRQYckxJL = EffectDef_merbN6e.nRQYckxJL(Ads_b);
        int i = this.AAWjF6fH;
        int i2 = Ads_z ? i - 1 : i;
        ETXmI(this, cJndfciT.qLct9R1Ik("Expected ", nRQYckxJL, ", but had '", (i == str.length() || i2 < 0) ? "EOF" : String.valueOf(str.charAt(i2)), "' instead"), i2, 4);
        throw null;
    }

    public Graphics_o35Jb(UI_SfPYoFu sfPYoFu, yn0 yn0Var, yc0 yc0Var) {
        this.ADIKda = 9;
        this.AAWjF6fH = 1;
        this.QVd7WzeM = sfPYoFu;
        this.ETXmI = yc0Var;
        this.yzolvGg = new ArrayDeque();
        yn0Var.f6rOkeW = new yc0(5, this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (defpackage.MMGBgqS.f6rOkeW("UpsideDownCake") != false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Graphics_o35Jb(Context context) {
        int extensionVersion;
        boolean isSdkSandbox;
        String packageName;
        this.ADIKda = 7;
        this.AAWjF6fH = 0;
        this.QVd7WzeM = context.getApplicationContext();
        int i = MMGBgqS.f6rOkeW;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 34) {
            if (i2 >= 33) {
                Build.VERSION.CODENAME.getClass();
            }
            packageName = context.getPackageName();
            this.ETXmI = packageName;
        }
        extensionVersion = SdkExtensions.getExtensionVersion(34);
        if (extensionVersion >= 8) {
            isSdkSandbox = Process.isSdkSandbox();
            if (isSdkSandbox) {
                packageName = Axs8n.rj2oTU(context.getSystemService(Axs8n.y5Wb1RRUB())).getClientPackageName();
            } else {
                packageName = context.getPackageName();
            }
            this.ETXmI = packageName;
        }
        packageName = context.getPackageName();
        this.ETXmI = packageName;
    }

    public Graphics_o35Jb(m mVar, int i) {
        this.ADIKda = 6;
        Objects.requireNonNull(mVar);
        this.LyrUgTu = mVar;
        this.QVd7WzeM = new tg0(5, new byte[5]);
        this.ETXmI = new SparseArray();
        this.yzolvGg = new SparseIntArray();
        this.AAWjF6fH = i;
    }

    public Graphics_o35Jb(ly1[] ly1VarArr, LyWrbTPVj[] lyWrbTPVjArr, cf cfVar, R5URuM3l r5URuM3l) {
        this.ADIKda = 0;
        int length = ly1VarArr.length;
        PoseTrack_ATPsxy9L.IexGxNR(length == lyWrbTPVjArr.length);
        this.QVd7WzeM = ly1VarArr;
        this.ETXmI = (LyWrbTPVj[]) lyWrbTPVjArr.clone();
        this.yzolvGg = cfVar;
        this.LyrUgTu = r5URuM3l;
        this.AAWjF6fH = length;
    }

    public Graphics_o35Jb(int i, int[] iArr, int[] iArr2, int[] iArr3, double[] dArr) {
        this.ADIKda = 4;
        this.AAWjF6fH = i;
        this.QVd7WzeM = iArr;
        this.ETXmI = iArr2;
        this.yzolvGg = iArr3;
        this.LyrUgTu = dArr;
    }

    public Graphics_o35Jb(String str, int i, String str2, String str3, LinkedHashMap linkedHashMap) {
        this.ADIKda = 2;
        this.QVd7WzeM = str;
        this.AAWjF6fH = i;
        this.ETXmI = str2;
        this.yzolvGg = str3;
        this.LyrUgTu = linkedHashMap;
    }

    public Graphics_o35Jb(Paint paint) {
        this.ADIKda = 1;
        this.QVd7WzeM = paint;
        this.AAWjF6fH = 3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Graphics_o35Jb(String str) {
        this.ADIKda = 5;
        str.getClass();
        WorkMgr_w0 w0Var = new WorkMgr_w0((char) (0 == true ? 1 : 0), 6);
        w0Var.QVd7WzeM = new Object[8];
        int[] iArr = new int[8];
        for (int i = 0; i < 8; i++) {
            iArr[i] = -1;
        }
        w0Var.ETXmI = iArr;
        w0Var.AAWjF6fH = -1;
        this.QVd7WzeM = w0Var;
        this.yzolvGg = new StringBuilder();
        this.LyrUgTu = str;
    }

    public Graphics_o35Jb(double[] dArr, double[] dArr2, int i, int[] iArr, ArrayList arrayList) {
        this.ADIKda = 3;
        this.QVd7WzeM = dArr;
        this.ETXmI = dArr2;
        this.AAWjF6fH = i;
        this.yzolvGg = iArr;
        this.LyrUgTu = arrayList;
    }
}
