package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class UI_t70 extends n8 implements sf {
    public final UI_u50 AAWjF6fH;
    public final Context ADIKda;
    public UI_o50 ETXmI;
    public UI_d60 QVd7WzeM;

    public UI_t70(Context context, UI_u50 u50Var, UI_d60 d60Var, UI_o50 o50Var) {
        super("com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
        this.ADIKda = context;
        this.AAWjF6fH = u50Var;
        this.QVd7WzeM = d60Var;
        this.ETXmI = o50Var;
    }

    @Override // defpackage.sf
    public final boolean ABtCvv(PXDHu pXDHu) {
        UI_d60 d60Var;
        Object VyNX2 = Pb4JcqXq.VyNX2(pXDHu);
        if (!(VyNX2 instanceof ViewGroup) || (d60Var = this.QVd7WzeM) == null || !d60Var.ezDzCv6((ViewGroup) VyNX2, false)) {
            return false;
        }
        this.AAWjF6fH.ADIKda().RJNeFuOXC(new UI_c30(2, this));
        return true;
    }

    @Override // defpackage.sf
    public final String HFMOOd6dn() {
        return this.AAWjF6fH.HFMOOd6dn();
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        gf gfVar;
        String str;
        List<String> arrayList;
        ZFJHZ41h zFJHZ41h;
        ZFJHZ41h zFJHZ41h2;
        ZFJHZ41h zFJHZ41h3;
        ZFJHZ41h zFJHZ41h4;
        UI_o50 o50Var;
        gf gfVar2 = null;
        int i2 = 0;
        switch (i) {
            case 1:
                String readString = parcel.readString();
                o8.UgSSdblux(parcel);
                UI_u50 u50Var = this.AAWjF6fH;
                synchronized (u50Var) {
                    zFJHZ41h3 = u50Var.LjzdkTaiR;
                }
                String str2 = (String) zFJHZ41h3.get(readString);
                parcel2.writeNoException();
                parcel2.writeString(str2);
                return true;
            case 2:
                String readString2 = parcel.readString();
                o8.UgSSdblux(parcel);
                UI_u50 u50Var2 = this.AAWjF6fH;
                synchronized (u50Var2) {
                    zFJHZ41h4 = u50Var2.v1apS;
                }
                jf jfVar = (jf) zFJHZ41h4.get(readString2);
                parcel2.writeNoException();
                o8.l844Z(parcel2, jfVar);
                return true;
            case 3:
                try {
                    UI_u50 u50Var3 = this.AAWjF6fH;
                    synchronized (u50Var3) {
                        zFJHZ41h = u50Var3.v1apS;
                    }
                    synchronized (u50Var3) {
                        zFJHZ41h2 = u50Var3.LjzdkTaiR;
                    }
                    String[] strArr = new String[zFJHZ41h.QVd7WzeM + zFJHZ41h2.QVd7WzeM];
                    int i3 = 0;
                    for (int i4 = 0; i4 < zFJHZ41h.QVd7WzeM; i4++) {
                        strArr[i3] = (String) zFJHZ41h.UgSSdblux(i4);
                        i3++;
                    }
                    while (i2 < zFJHZ41h2.QVd7WzeM) {
                        strArr[i3] = (String) zFJHZ41h2.UgSSdblux(i2);
                        i3++;
                        i2++;
                    }
                    arrayList = Arrays.asList(strArr);
                } catch (NullPointerException e) {
                    h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("InternalNativeCustomTemplateAdShim.getAvailableAssetNames", e);
                    arrayList = new ArrayList<>();
                }
                parcel2.writeNoException();
                parcel2.writeStringList(arrayList);
                return true;
            case 4:
                String HFMOOd6dn = this.AAWjF6fH.HFMOOd6dn();
                parcel2.writeNoException();
                parcel2.writeString(HFMOOd6dn);
                return true;
            case 5:
                String readString3 = parcel.readString();
                o8.UgSSdblux(parcel);
                UI_o50 o50Var2 = this.ETXmI;
                if (o50Var2 != null) {
                    synchronized (o50Var2) {
                        o50Var2.LyrUgTu.lfEweIeJ(readString3);
                    }
                }
                parcel2.writeNoException();
                return true;
            case 6:
                UI_o50 o50Var3 = this.ETXmI;
                if (o50Var3 != null) {
                    synchronized (o50Var3) {
                        if (!o50Var3.u7AVZt5) {
                            o50Var3.LyrUgTu.K9OlLG();
                        }
                    }
                }
                parcel2.writeNoException();
                return true;
            case 7:
                x90 qLct9R1Ik = this.AAWjF6fH.qLct9R1Ik();
                parcel2.writeNoException();
                o8.l844Z(parcel2, qLct9R1Ik);
                return true;
            case 8:
                UI_o50 o50Var4 = this.ETXmI;
                if (o50Var4 != null) {
                    o50Var4.wZgCypW();
                }
                this.ETXmI = null;
                this.QVd7WzeM = null;
                parcel2.writeNoException();
                return true;
            case 9:
                PXDHu nRQYckxJL = nRQYckxJL();
                parcel2.writeNoException();
                o8.l844Z(parcel2, nRQYckxJL);
                return true;
            case 10:
                PXDHu MknLd6D = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                boolean tDwmhV29 = tDwmhV29(MknLd6D);
                parcel2.writeNoException();
                parcel2.writeInt(tDwmhV29 ? 1 : 0);
                return true;
            case 11:
                parcel2.writeNoException();
                ClassLoader classLoader = o8.f6rOkeW;
                parcel2.writeStrongBinder(null);
                return true;
            case 12:
                UI_o50 o50Var5 = this.ETXmI;
                if (o50Var5 == null || o50Var5.K9OlLG.ezDzCv6()) {
                    UI_u50 u50Var4 = this.AAWjF6fH;
                    if (u50Var4.AAWjF6fH() != null && u50Var4.pCMOplmOO() == null) {
                        i2 = 1;
                    }
                }
                parcel2.writeNoException();
                ClassLoader classLoader2 = o8.f6rOkeW;
                parcel2.writeInt(i2);
                return true;
            case 13:
                UI_u50 u50Var5 = this.AAWjF6fH;
                le0 QVd7WzeM = u50Var5.QVd7WzeM();
                if (QVd7WzeM != null) {
                    UI_ap apVar = h32.YjE2wtb2.kYyJL6z;
                    MLInfer_pr0 pr0Var = QVd7WzeM.f6rOkeW;
                    apVar.getClass();
                    UI_ap.pCMOplmOO(pr0Var);
                    if (u50Var5.AAWjF6fH() != null) {
                        u50Var5.AAWjF6fH().ezDzCv6("onSdkLoaded", new KSuEbfVb(0));
                    }
                    i2 = 1;
                } else {
                    int i5 = s90.whjgU;
                    s90.HFMOOd6dn("Trying to start OMID session before creation.");
                }
                parcel2.writeNoException();
                ClassLoader classLoader3 = o8.f6rOkeW;
                parcel2.writeInt(i2);
                return true;
            case 14:
                PXDHu MknLd6D2 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                Object VyNX2 = Pb4JcqXq.VyNX2(MknLd6D2);
                if ((VyNX2 instanceof View) && this.AAWjF6fH.QVd7WzeM() != null && (o50Var = this.ETXmI) != null) {
                    o50Var.UgSSdblux((View) VyNX2);
                }
                parcel2.writeNoException();
                return true;
            case 15:
                try {
                    UI_u50 u50Var6 = this.AAWjF6fH;
                    synchronized (u50Var6) {
                        str = u50Var6.u7AVZt5;
                    }
                    if (Objects.equals(str, "Google")) {
                        int i6 = s90.whjgU;
                        s90.HFMOOd6dn("Illegal argument specified for omid partner name.");
                    } else if (TextUtils.isEmpty(str)) {
                        int i7 = s90.whjgU;
                        s90.HFMOOd6dn("Not starting OMID session. OM partner name has not been configured.");
                    } else {
                        UI_o50 o50Var6 = this.ETXmI;
                        if (o50Var6 != null) {
                            o50Var6.l844Z(str, false);
                        }
                    }
                } catch (NullPointerException e2) {
                    h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("InternalNativeCustomTemplateAdShim.initializeDisplayOpenMeasurement", e2);
                }
                parcel2.writeNoException();
                return true;
            case 16:
                try {
                    s50 s50Var = this.ETXmI.rDKpR1;
                    synchronized (s50Var) {
                        gfVar = s50Var.f6rOkeW;
                    }
                    gfVar2 = gfVar;
                } catch (NullPointerException e3) {
                    h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("InternalNativeCustomTemplateAdShim.getMediaContent", e3);
                }
                parcel2.writeNoException();
                o8.l844Z(parcel2, gfVar2);
                return true;
            case 17:
                PXDHu MknLd6D3 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                boolean ABtCvv = ABtCvv(MknLd6D3);
                parcel2.writeNoException();
                parcel2.writeInt(ABtCvv ? 1 : 0);
                return true;
            default:
                return false;
        }
    }

    @Override // defpackage.sf
    public final PXDHu nRQYckxJL() {
        return new Pb4JcqXq(this.ADIKda);
    }

    @Override // defpackage.sf
    public final boolean tDwmhV29(PXDHu pXDHu) {
        UI_d60 d60Var;
        Object VyNX2 = Pb4JcqXq.VyNX2(pXDHu);
        if (!(VyNX2 instanceof ViewGroup) || (d60Var = this.QVd7WzeM) == null || !d60Var.ezDzCv6((ViewGroup) VyNX2, true)) {
            return false;
        }
        this.AAWjF6fH.pCMOplmOO().RJNeFuOXC(new UI_c30(2, this));
        return true;
    }
}
