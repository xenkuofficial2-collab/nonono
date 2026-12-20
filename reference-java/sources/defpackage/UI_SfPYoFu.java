package defpackage;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import java.Ads_io.EOFException;
import java.Ads_io.File;
import java.Ads_io.FileInputStream;
import java.Ads_io.IOException;
import java.lang.ref.WeakReference;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public final /* synthetic */ class UI_SfPYoFu implements ZSskfUko, k, rq, e0gonnJC, MCtRct, WwPa3Zt, m32, zt, r40 {
    public Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public Object ETXmI;
    public Object QVd7WzeM;

    public UI_SfPYoFu(String str, int i) {
        this.ADIKda = i;
        switch (i) {
            case 4:
                MediaCodec_y40 y40Var = new MediaCodec_y40(16);
                this.AAWjF6fH = y40Var;
                this.ETXmI = y40Var;
                this.QVd7WzeM = str;
                break;
            case 20:
                v01 v01Var = new v01(27, false);
                this.AAWjF6fH = v01Var;
                this.ETXmI = v01Var;
                this.QVd7WzeM = str;
                break;
            default:
                f32 f32Var = new f32();
                f32Var.ul9uLJUM("video/mp2t");
                f32Var.l844Z(str);
                this.AAWjF6fH = new i42(f32Var);
                break;
        }
    }

    public static String qLct9R1Ik(Context context) {
        File file = new File(context.getPackageResourcePath());
        if (!file.exists() || !file.canRead()) {
            return "";
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[16384];
                MessageDigest messageDigest = MessageDigest.getInstance("SHA256");
                for (int read = fileInputStream.read(bArr); read != -1; read = fileInputStream.read(bArr)) {
                    messageDigest.update(bArr, 0, read);
                }
                d61 UgSSdblux = d61.UgSSdblux.UgSSdblux();
                byte[] digest = messageDigest.digest();
                String HFMOOd6dn = UgSSdblux.HFMOOd6dn(digest.length, digest);
                fileInputStream.close();
                return HFMOOd6dn;
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException | UnsupportedOperationException | NoSuchAlgorithmException unused) {
            return "";
        }
    }

    @Override // defpackage.r40
    public void AAWjF6fH(boolean Ads_z, Context context, n10 n10Var) {
        try {
            Ads_wa1 wa1Var = h32.YjE2wtb2.whjgU;
            Ads_wa1.pCMOplmOO(context, (AdOverlayInfoParcel) ((pq) this.AAWjF6fH).ADIKda.get(), true, (da0) ((UI_if0) this.ETXmI).UgSSdblux);
        } catch (Exception unused) {
        }
    }

    @Override // defpackage.ZSskfUko
    public l51 ADIKda(int i, b9 b9Var, int[] iArr) {
        d41 d41Var = h41.AAWjF6fH;
        PoseTrack_WFQv2VwP.rDKpR1(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i2 = 0;
        int i3 = 0;
        while (i2 < b9Var.f6rOkeW) {
            int i4 = i;
            b9 b9Var2 = b9Var;
            q66Ub9W q66ub9w = new q66Ub9W(i4, b9Var2, i2, (MLInfer_Ov0u16d9) this.AAWjF6fH, iArr[i2], (String) this.QVd7WzeM, (String) this.ETXmI);
            int length = objArr.length;
            int i5 = i3 + 1;
            int ul9uLJUM = a41.ul9uLJUM(length, i5);
            if (ul9uLJUM > length) {
                objArr = Arrays.copyOf(objArr, ul9uLJUM);
            }
            objArr[i3] = q66ub9w;
            i2++;
            i3 = i5;
            i = i4;
            b9Var = b9Var2;
        }
        return h41.LjzdkTaiR(i3, objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void ETXmI(bn0 bn0Var, zm0 zm0Var, int i, se0 se0Var, long j) {
        String str;
        Analytics_xm f6rOkeW = ((da0) this.ETXmI).f6rOkeW();
        f6rOkeW.kYyJL6z("gqi", bn0Var.whjgU);
        f6rOkeW.rj2oTU(zm0Var);
        f6rOkeW.kYyJL6z("action", "adapter_status");
        f6rOkeW.kYyJL6z("adapter_l", String.valueOf(j));
        f6rOkeW.kYyJL6z("Ads_sc", Integer.toString(i));
        z80 z80Var = null;
        if (se0Var != null) {
            f6rOkeW.kYyJL6z("arec", Integer.toString(se0Var.AAWjF6fH.ADIKda));
            tn0 tn0Var = (tn0) this.AAWjF6fH;
            String message = se0Var.getMessage();
            Pattern pattern = tn0Var.f6rOkeW;
            if (pattern != null && message != null) {
                Matcher matcher = pattern.matcher(message);
                if (matcher.find()) {
                    str = matcher.group();
                    if (str != null) {
                        f6rOkeW.kYyJL6z("areec", str);
                    }
                }
            }
            str = null;
            if (str != null) {
            }
        }
        a90 a90Var = (a90) this.QVd7WzeM;
        Iterator it = zm0Var.rGxYDgGQl.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            z80 whjgU = a90Var.whjgU((String) it.next());
            if (whjgU != null) {
                z80Var = whjgU;
                break;
            }
        }
        if (z80Var != null) {
            f6rOkeW.kYyJL6z("ancn", z80Var.f6rOkeW);
            bl blVar = z80Var.whjgU;
            if (blVar != null) {
                f6rOkeW.kYyJL6z("adapter_v", blVar.toString());
            }
            bl blVar2 = z80Var.ezDzCv6;
            if (blVar2 != null) {
                f6rOkeW.kYyJL6z("adapter_sv", blVar2.toString());
            }
        }
        f6rOkeW.nccOKIk2y();
    }

    public void HFMOOd6dn(kYvkGUN kyvkgun) {
        GLRender_Nah0nt.wZgCypW("#008 Must be called on the main UI thread.");
        int i = kyvkgun.AAWjF6fH;
        String str = (String) kyvkgun.QVd7WzeM;
        String str2 = (String) kyvkgun.ETXmI;
        int length = String.valueOf(i).length();
        StringBuilder sb = new StringBuilder(length + 71 + String.valueOf(str).length() + 15 + String.valueOf(str2).length());
        sb.append("Adapter called onAdFailedToLoad with error. ErrorCode: ");
        sb.append(i);
        sb.append(". ErrorMessage: ");
        sb.append(str);
        sb.append(". ErrorDomain: ");
        sb.append(str2);
        s90.ezDzCv6(sb.toString());
        try {
            ((uj) this.AAWjF6fH).aAVitH(kyvkgun.UgSSdblux());
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
    }

    public synchronized void K9OlLG(go0 go0Var, fo0 fo0Var) {
        try {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.AAWjF6fH;
            zn0 zn0Var = (zn0) concurrentHashMap.get(go0Var);
            h32.YjE2wtb2.QVd7WzeM.getClass();
            fo0Var.ul9uLJUM = System.currentTimeMillis();
            if (zn0Var == null) {
                eo0 eo0Var = (eo0) this.QVd7WzeM;
                zn0 zn0Var2 = new zn0(eo0Var.yzolvGg, eo0Var.LyrUgTu * 1000);
                if (concurrentHashMap.size() == eo0Var.ETXmI) {
                    int i = eo0Var.qLct9R1Ik;
                    int i2 = i - 1;
                    go0 go0Var2 = null;
                    if (i == 0) {
                        throw null;
                    }
                    long j = Long.MAX_VALUE;
                    if (i2 == 0) {
                        for (Map.Entry entry : concurrentHashMap.entrySet()) {
                            if (((zn0) entry.getValue()).ul9uLJUM.f6rOkeW < j) {
                                j = ((zn0) entry.getValue()).ul9uLJUM.f6rOkeW;
                                go0Var2 = (go0) entry.getKey();
                            }
                        }
                        if (go0Var2 != null) {
                            concurrentHashMap.remove(go0Var2);
                        }
                    } else if (i2 == 1) {
                        for (Map.Entry entry2 : concurrentHashMap.entrySet()) {
                            if (((zn0) entry2.getValue()).ul9uLJUM.ezDzCv6 < j) {
                                j = ((zn0) entry2.getValue()).ul9uLJUM.ezDzCv6;
                                go0Var2 = (go0) entry2.getKey();
                            }
                        }
                        if (go0Var2 != null) {
                            concurrentHashMap.remove(go0Var2);
                        }
                    } else if (i2 == 2) {
                        int i3 = Integer.MAX_VALUE;
                        for (Map.Entry entry3 : concurrentHashMap.entrySet()) {
                            if (((zn0) entry3.getValue()).ul9uLJUM.ul9uLJUM < i3) {
                                i3 = ((zn0) entry3.getValue()).ul9uLJUM.ul9uLJUM;
                                go0Var2 = (go0) entry3.getKey();
                            }
                        }
                        if (go0Var2 != null) {
                            concurrentHashMap.remove(go0Var2);
                        }
                    }
                    u uVar = (u) this.ETXmI;
                    uVar.whjgU++;
                    ((co0) uVar.UgSSdblux).AAWjF6fH = true;
                }
                concurrentHashMap.put(go0Var, zn0Var2);
                u uVar2 = (u) this.ETXmI;
                uVar2.f6rOkeW++;
                ((co0) uVar2.UgSSdblux).ADIKda = true;
                zn0Var = zn0Var2;
            }
            no0 no0Var = zn0Var.ul9uLJUM;
            no0Var.getClass();
            h32.YjE2wtb2.QVd7WzeM.getClass();
            no0Var.ezDzCv6 = System.currentTimeMillis();
            no0Var.ul9uLJUM++;
            zn0Var.f6rOkeW();
            LinkedList linkedList = zn0Var.f6rOkeW;
            if (linkedList.size() != zn0Var.whjgU) {
                linkedList.add(fo0Var);
            }
            u uVar3 = (u) this.ETXmI;
            uVar3.l844Z++;
            co0 co0Var = (co0) uVar3.UgSSdblux;
            co0 clone = co0Var.clone();
            co0Var.ADIKda = false;
            co0Var.AAWjF6fH = false;
            mo0 mo0Var = zn0Var.ul9uLJUM.whjgU;
            mo0 clone2 = mo0Var.clone();
            mo0Var.ADIKda = false;
            mo0Var.AAWjF6fH = 0;
            ib nccOKIk2y = nb.nccOKIk2y();
            gb efpUr = hb.efpUr();
            efpUr.whjgU();
            ((hb) efpUr.AAWjF6fH).wG8XtF();
            lb efpUr2 = mb.efpUr();
            boolean Ads_z = clone.ADIKda;
            efpUr2.whjgU();
            ((mb) efpUr2.AAWjF6fH).wG8XtF(Ads_z);
            boolean z2 = clone.AAWjF6fH;
            efpUr2.whjgU();
            ((mb) efpUr2.AAWjF6fH).YjE2wtb2(z2);
            int i4 = clone2.AAWjF6fH;
            efpUr2.whjgU();
            ((mb) efpUr2.AAWjF6fH).nccOKIk2y(i4);
            efpUr.whjgU();
            ((hb) efpUr.AAWjF6fH).nccOKIk2y((mb) efpUr2.ezDzCv6());
            nccOKIk2y.whjgU();
            ((nb) nccOKIk2y.AAWjF6fH).efpUr((hb) efpUr.ezDzCv6());
            fo0Var.f6rOkeW.f6rOkeW().UgSSdblux.krCyMP((nb) nccOKIk2y.ezDzCv6());
            wG8XtF();
        } catch (Throwable th) {
            throw th;
        }
    }

    public rj1 LjzdkTaiR() {
        ol1 f6rOkeW;
        if (((pj1) this.AAWjF6fH) == null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot build without parameters");
            return null;
        }
        BigInteger bigInteger = (BigInteger) this.QVd7WzeM;
        if (bigInteger == null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot build without modulus");
            return null;
        }
        int bitLength = bigInteger.bitLength();
        pj1 pj1Var = (pj1) this.AAWjF6fH;
        int i = pj1Var.f6rOkeW;
        if (bitLength != i) {
            throw new GeneralSecurityException(x81uH1X.pCMOplmOO(bitLength, i, "Got modulus size ", ", but parameters requires modulus size ", new StringBuilder(String.valueOf(bitLength).length() + 56 + String.valueOf(i).length())));
        }
        if (pj1Var.f6rOkeW() && ((Integer) this.ETXmI) == null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((pj1) this.AAWjF6fH).f6rOkeW() && ((Integer) this.ETXmI) != null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        x91 x91Var = ((pj1) this.AAWjF6fH).ezDzCv6;
        if (x91Var == x91.rj2oTU) {
            f6rOkeW = ed1.f6rOkeW;
        } else if (x91Var == x91.qLct9R1Ik || x91Var == x91.VqSO4Lt) {
            f6rOkeW = ed1.f6rOkeW(((Integer) this.ETXmI).intValue());
        } else {
            if (x91Var != x91.K9OlLG) {
                Analytics_xd5R7wH.UgSSdblux("Unknown RsaSsaPkcs1Parameters.Variant: ".concat(String.valueOf(x91Var)));
                return null;
            }
            f6rOkeW = ed1.whjgU(((Integer) this.ETXmI).intValue());
        }
        return new rj1((pj1) this.AAWjF6fH, (BigInteger) this.QVd7WzeM, f6rOkeW, (Integer) this.ETXmI);
    }

    public void LyrUgTu(long j, xi0 xi0Var) {
        if (xi0Var.wG8XtF() < 9) {
            return;
        }
        int whjgU = xi0Var.whjgU();
        int whjgU2 = xi0Var.whjgU();
        int BeCsUfuE = xi0Var.BeCsUfuE();
        if (whjgU == 434 && whjgU2 == 1195456820 && BeCsUfuE == 3) {
            ((Graphics_YAHK1u) this.ETXmI).lfEweIeJ(j, xi0Var);
        }
    }

    public wd1 O6GpiiET() {
        MediaCodec_q20 q20Var;
        ol1 f6rOkeW;
        yd1 yd1Var = (yd1) this.AAWjF6fH;
        if (yd1Var == null || (q20Var = (MediaCodec_q20) this.QVd7WzeM) == null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot build without parameters and/or key material");
            return null;
        }
        if (yd1Var.f6rOkeW != ((ol1) q20Var.AAWjF6fH).f6rOkeW.length) {
            Analytics_BvM6dqV.QVd7WzeM("Key size mismatch");
            return null;
        }
        if (yd1Var.f6rOkeW() && ((Integer) this.ETXmI) == null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((yd1) this.AAWjF6fH).f6rOkeW() && ((Integer) this.ETXmI) != null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        fa1 fa1Var = ((yd1) this.AAWjF6fH).ezDzCv6;
        if (fa1Var == fa1.VqSO4Lt) {
            f6rOkeW = ed1.f6rOkeW;
        } else if (fa1Var == fa1.K9OlLG || fa1Var == fa1.wZgCypW) {
            f6rOkeW = ed1.f6rOkeW(((Integer) this.ETXmI).intValue());
        } else {
            if (fa1Var != fa1.LyrUgTu) {
                Analytics_xd5R7wH.UgSSdblux("Unknown AesCmacParametersParameters.Variant: ".concat(String.valueOf(fa1Var)));
                return null;
            }
            f6rOkeW = ed1.whjgU(((Integer) this.ETXmI).intValue());
        }
        return new wd1((yd1) this.AAWjF6fH, (MediaCodec_q20) this.QVd7WzeM, f6rOkeW, (Integer) this.ETXmI);
    }

    public void QVd7WzeM(eDfWaj edfwaj, SkK71T skK71T) {
        int i = 0;
        while (true) {
            Y9v3dfF5[] y9v3dfF5Arr = (Y9v3dfF5[]) this.QVd7WzeM;
            if (i >= y9v3dfF5Arr.length) {
                return;
            }
            skK71T.f6rOkeW();
            skK71T.whjgU();
            Y9v3dfF5 l844Z = edfwaj.l844Z(skK71T.ezDzCv6, 3);
            i42 i42Var = (i42) ((List) this.AAWjF6fH).get(i);
            String str = i42Var.wZgCypW;
            boolean Ads_z = true;
            if (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) {
                Ads_z = false;
            }
            PoseTrack_ATPsxy9L.Je7HgT(Ads_z, "Invalid closed caption MIME type provided: %s", str);
            f32 f32Var = new f32();
            skK71T.whjgU();
            f32Var.f6rOkeW = (String) skK71T.l844Z;
            f32Var.ul9uLJUM("video/mp2t");
            f32Var.l844Z(str);
            f32Var.l844Z = i42Var.l844Z;
            f32Var.ul9uLJUM = i42Var.ul9uLJUM;
            f32Var.HyZdy = i42Var.DeqBrqJkz;
            f32Var.VqSO4Lt = i42Var.qLct9R1Ik;
            l844Z.l844Z(new i42(f32Var));
            y9v3dfF5Arr[i] = l844Z;
            i++;
        }
    }

    public void UgSSdblux(kYvkGUN kyvkgun) {
        GLRender_Nah0nt.wZgCypW("#008 Must be called on the main UI thread.");
        int i = kyvkgun.AAWjF6fH;
        String str = (String) kyvkgun.QVd7WzeM;
        String str2 = (String) kyvkgun.ETXmI;
        int length = String.valueOf(i).length();
        StringBuilder sb = new StringBuilder(length + 71 + String.valueOf(str).length() + 15 + String.valueOf(str2).length());
        sb.append("Adapter called onAdFailedToLoad with error. ErrorCode: ");
        sb.append(i);
        sb.append(". ErrorMessage: ");
        sb.append(str);
        sb.append(". ErrorDomain: ");
        sb.append(str2);
        s90.ezDzCv6(sb.toString());
        try {
            ((uj) this.AAWjF6fH).aAVitH(kyvkgun.UgSSdblux());
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
    }

    public long VqSO4Lt() {
        CRHHlzuh cRHHlzuh = (CRHHlzuh) this.ETXmI;
        if (cRHHlzuh != null) {
            return cRHHlzuh.ETXmI;
        }
        return -1L;
    }

    public v71 YjE2wtb2(pn pnVar, dd0 dd0Var, dd0 dd0Var2, o71 o71Var) {
        jq jqVar = (jq) this.AAWjF6fH;
        String str = pnVar.ETXmI;
        UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
        return PoseTrack_fr1.HyZdy(PoseTrack_fr1.nxY6Wnl(PoseTrack_fr1.nxY6Wnl(v71.rj2oTU(UI_d22.l844Z(str) ? PoseTrack_fr1.j8bBm6Bc(new bd0(1)) : PoseTrack_fr1.HyZdy(dd0Var.HFMOOd6dn(pnVar), ExecutionException.class, M5e2D.pCMOplmOO, jqVar)), M5e2D.UgSSdblux, jqVar), o71Var, jqVar), bd0.class, new UI_gj(this, dd0Var2, pnVar, o71Var, 4), jqVar);
    }

    public ArrayList efpUr() {
        ArrayList kYyJL6z = kYyJL6z();
        ArrayList arrayList = (ArrayList) this.ETXmI;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str = (String) g5.l844Z.ezDzCv6.f6rOkeW((qc) obj);
            if (!TextUtils.isEmpty(str)) {
                kYyJL6z.add(str);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        EffectDef_b7ZaW2Sr.rGxYDgGQl(arrayList2, GLRender_Nah0nt.pCMOplmOO);
        kYyJL6z.addAll(arrayList2);
        return kYyJL6z;
    }

    public void ezDzCv6(kYvkGUN kyvkgun) {
        GLRender_Nah0nt.wZgCypW("#008 Must be called on the main UI thread.");
        int i = kyvkgun.AAWjF6fH;
        String str = (String) kyvkgun.QVd7WzeM;
        String str2 = (String) kyvkgun.ETXmI;
        int length = String.valueOf(i).length();
        StringBuilder sb = new StringBuilder(length + 71 + String.valueOf(str).length() + 15 + String.valueOf(str2).length());
        sb.append("Adapter called onAdFailedToLoad with error. ErrorCode: ");
        sb.append(i);
        sb.append(". ErrorMessage: ");
        sb.append(str);
        sb.append(". ErrorDomain: ");
        sb.append(str2);
        s90.ezDzCv6(sb.toString());
        try {
            ((uj) this.AAWjF6fH).aAVitH(kyvkgun.UgSSdblux());
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
    }

    @Override // defpackage.k
    public void f6rOkeW(sn0 sn0Var, eDfWaj edfwaj, SkK71T skK71T) {
        this.QVd7WzeM = sn0Var;
        skK71T.f6rOkeW();
        skK71T.whjgU();
        Y9v3dfF5 l844Z = edfwaj.l844Z(skK71T.ezDzCv6, 5);
        this.ETXmI = l844Z;
        l844Z.l844Z((i42) this.AAWjF6fH);
    }

    public ArrayList kYyJL6z() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) this.QVd7WzeM;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            String str = (String) g5.l844Z.ezDzCv6.f6rOkeW((qc) obj);
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(str);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        EffectDef_b7ZaW2Sr.rGxYDgGQl(arrayList3, new WorkMgr_w0("gad:dynamite_module:experiment_id", "", 4, 20));
        EffectDef_b7ZaW2Sr.rGxYDgGQl(arrayList3, EffectDef_wMIEmhTEE.l844Z);
        EffectDef_b7ZaW2Sr.rGxYDgGQl(arrayList3, EffectDef_wMIEmhTEE.UgSSdblux);
        EffectDef_b7ZaW2Sr.rGxYDgGQl(arrayList3, EffectDef_wMIEmhTEE.HFMOOd6dn);
        EffectDef_b7ZaW2Sr.rGxYDgGQl(arrayList3, EffectDef_wMIEmhTEE.pCMOplmOO);
        EffectDef_b7ZaW2Sr.rGxYDgGQl(arrayList3, EffectDef_wMIEmhTEE.ADIKda);
        EffectDef_b7ZaW2Sr.rGxYDgGQl(arrayList3, EffectDef_wMIEmhTEE.u7AVZt5);
        EffectDef_b7ZaW2Sr.rGxYDgGQl(arrayList3, EffectDef_wMIEmhTEE.AAWjF6fH);
        EffectDef_b7ZaW2Sr.rGxYDgGQl(arrayList3, EffectDef_wMIEmhTEE.VqSO4Lt);
        EffectDef_b7ZaW2Sr.rGxYDgGQl(arrayList3, EffectDef_wMIEmhTEE.qLct9R1Ik);
        EffectDef_b7ZaW2Sr.rGxYDgGQl(arrayList3, EffectDef_wMIEmhTEE.rj2oTU);
        EffectDef_b7ZaW2Sr.rGxYDgGQl(arrayList3, EffectDef_wMIEmhTEE.rGxYDgGQl);
        EffectDef_b7ZaW2Sr.rGxYDgGQl(arrayList3, EffectDef_wMIEmhTEE.O6GpiiET);
        EffectDef_b7ZaW2Sr.rGxYDgGQl(arrayList3, EffectDef_wMIEmhTEE.v1apS);
        EffectDef_b7ZaW2Sr.rGxYDgGQl(arrayList3, EffectDef_wMIEmhTEE.LjzdkTaiR);
        EffectDef_b7ZaW2Sr.rGxYDgGQl(arrayList3, EffectDef_wMIEmhTEE.kYyJL6z);
        EffectDef_b7ZaW2Sr.rGxYDgGQl(arrayList3, EffectDef_wMIEmhTEE.QVd7WzeM);
        EffectDef_b7ZaW2Sr.rGxYDgGQl(arrayList3, EffectDef_wMIEmhTEE.ETXmI);
        EffectDef_b7ZaW2Sr.rGxYDgGQl(arrayList3, EffectDef_wMIEmhTEE.yzolvGg);
        EffectDef_b7ZaW2Sr.rGxYDgGQl(arrayList3, EffectDef_wMIEmhTEE.LyrUgTu);
        EffectDef_b7ZaW2Sr.rGxYDgGQl(arrayList3, EffectDef_wMIEmhTEE.wZgCypW);
        EffectDef_b7ZaW2Sr.rGxYDgGQl(arrayList3, EffectDef_wMIEmhTEE.K9OlLG);
        arrayList.addAll(arrayList3);
        return arrayList;
    }

    @Override // defpackage.k
    public void l844Z(xi0 xi0Var) {
        long f6rOkeW;
        long j;
        ((sn0) this.QVd7WzeM).getClass();
        String str = to0.f6rOkeW;
        sn0 sn0Var = (sn0) this.QVd7WzeM;
        synchronized (sn0Var) {
            try {
                long j2 = sn0Var.ezDzCv6;
                f6rOkeW = j2 != -9223372036854775807L ? j2 + sn0Var.whjgU : sn0Var.f6rOkeW();
            } finally {
            }
        }
        sn0 sn0Var2 = (sn0) this.QVd7WzeM;
        synchronized (sn0Var2) {
            j = sn0Var2.whjgU;
        }
        if (f6rOkeW == -9223372036854775807L || j == -9223372036854775807L) {
            return;
        }
        i42 i42Var = (i42) this.AAWjF6fH;
        if (j != i42Var.rGxYDgGQl) {
            f32 f32Var = new f32(i42Var);
            f32Var.rj2oTU = j;
            i42 i42Var2 = new i42(f32Var);
            this.AAWjF6fH = i42Var2;
            ((Y9v3dfF5) this.ETXmI).l844Z(i42Var2);
        }
        int wG8XtF = xi0Var.wG8XtF();
        ((Y9v3dfF5) this.ETXmI).whjgU(wG8XtF, xi0Var);
        ((Y9v3dfF5) this.ETXmI).ul9uLJUM(f6rOkeW, 1, wG8XtF, 0, null);
    }

    public void nccOKIk2y(View view) {
        if (((qr0) this.QVd7WzeM) == null) {
            this.QVd7WzeM = new qr0();
            view.getViewTreeObserver().addOnWindowFocusChangeListener((qr0) this.QVd7WzeM);
            if (view.hasWindowFocus()) {
                ks0.f6rOkeW();
                UI_ds0 ds0Var = UI_ds0.ETXmI;
                ds0Var.ul9uLJUM(ds0Var.f6rOkeW());
            }
        }
    }

    @Override // defpackage.zt
    public void pCMOplmOO(int i, String str, String str2, boolean Ads_z) {
        Ads_n70 n70Var = (Ads_n70) this.AAWjF6fH;
        UI_zs zsVar = (UI_zs) this.QVd7WzeM;
        fa faVar = (fa) this.ETXmI;
        if (Ads_z) {
            mr0 mr0Var = n70Var.f6rOkeW.f6rOkeW;
            if (mr0Var != null && zsVar.HFMOOd6dn() != null) {
                zsVar.HFMOOd6dn().RWmEqU2p(mr0Var);
            }
            faVar.ezDzCv6();
            return;
        }
        n70Var.getClass();
        int length = String.valueOf(i).length();
        StringBuilder sb = new StringBuilder(length + 63 + String.valueOf(str).length() + 15 + String.valueOf(str2).length());
        sb.append("Html video Web View failed to load. Error code: ");
        sb.append(i);
        sb.append(", Description: ");
        sb.append(str);
        faVar.whjgU(new dg0(1, H6OWkXZ5h.rGxYDgGQl(", Failing URL: ", str2, sb)));
    }

    public ha1 rGxYDgGQl() {
        MediaCodec_q20 q20Var;
        ol1 whjgU;
        la1 la1Var = (la1) this.AAWjF6fH;
        if (la1Var == null || (q20Var = (MediaCodec_q20) this.QVd7WzeM) == null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot build without parameters and/or key material");
            return null;
        }
        if (la1Var.f6rOkeW != ((ol1) q20Var.AAWjF6fH).f6rOkeW.length) {
            Analytics_BvM6dqV.QVd7WzeM("Key size mismatch");
            return null;
        }
        if (la1Var.f6rOkeW() && ((Integer) this.ETXmI) == null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((la1) this.AAWjF6fH).f6rOkeW() && ((Integer) this.ETXmI) != null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        ka1 ka1Var = ((la1) this.AAWjF6fH).whjgU;
        if (ka1Var == ka1.yzolvGg) {
            whjgU = ed1.f6rOkeW;
        } else if (ka1Var == ka1.ETXmI) {
            whjgU = ed1.f6rOkeW(((Integer) this.ETXmI).intValue());
        } else {
            if (ka1Var != ka1.QVd7WzeM) {
                Analytics_xd5R7wH.UgSSdblux("Unknown AesGcmSivParameters.Variant: ".concat(String.valueOf(ka1Var)));
                return null;
            }
            whjgU = ed1.whjgU(((Integer) this.ETXmI).intValue());
        }
        return new ha1((la1) this.AAWjF6fH, (MediaCodec_q20) this.QVd7WzeM, whjgU, (Integer) this.ETXmI);
    }

    public z91 rj2oTU() {
        MediaCodec_q20 q20Var;
        ol1 whjgU;
        ca1 ca1Var = (ca1) this.AAWjF6fH;
        if (ca1Var == null || (q20Var = (MediaCodec_q20) this.QVd7WzeM) == null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot build without parameters and/or key material");
            return null;
        }
        if (ca1Var.f6rOkeW != ((ol1) q20Var.AAWjF6fH).f6rOkeW.length) {
            Analytics_BvM6dqV.QVd7WzeM("Key size mismatch");
            return null;
        }
        if (ca1Var.f6rOkeW() && ((Integer) this.ETXmI) == null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((ca1) this.AAWjF6fH).f6rOkeW() && ((Integer) this.ETXmI) != null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        ba1 ba1Var = ((ca1) this.AAWjF6fH).ezDzCv6;
        if (ba1Var == ba1.yzolvGg) {
            whjgU = ed1.f6rOkeW;
        } else if (ba1Var == ba1.ETXmI) {
            whjgU = ed1.f6rOkeW(((Integer) this.ETXmI).intValue());
        } else {
            if (ba1Var != ba1.QVd7WzeM) {
                Analytics_xd5R7wH.UgSSdblux("Unknown AesEaxParameters.Variant: ".concat(String.valueOf(ba1Var)));
                return null;
            }
            whjgU = ed1.whjgU(((Integer) this.ETXmI).intValue());
        }
        return new z91((ca1) this.AAWjF6fH, (MediaCodec_q20) this.QVd7WzeM, whjgU, (Integer) this.ETXmI);
    }

    public String toString() {
        String str = "";
        switch (this.ADIKda) {
            case 4:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.QVd7WzeM);
                sb.append('{');
                MediaCodec_y40 y40Var = (MediaCodec_y40) ((MediaCodec_y40) this.AAWjF6fH).QVd7WzeM;
                while (y40Var != null) {
                    Object obj = y40Var.AAWjF6fH;
                    sb.append(str);
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        sb.append((CharSequence) Arrays.deepToString(new Object[]{obj}), 1, r4.length() - 1);
                    }
                    y40Var = (MediaCodec_y40) y40Var.QVd7WzeM;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            case 20:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.QVd7WzeM);
                sb2.append('{');
                v01 v01Var = (v01) ((v01) this.AAWjF6fH).QVd7WzeM;
                while (v01Var != null) {
                    Object obj2 = v01Var.AAWjF6fH;
                    sb2.append(str);
                    if (obj2 == null || !obj2.getClass().isArray()) {
                        sb2.append(obj2);
                    } else {
                        sb2.append((CharSequence) Arrays.deepToString(new Object[]{obj2}), 1, r4.length() - 1);
                    }
                    v01Var = (v01) v01Var.QVd7WzeM;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void u7AVZt5() {
        try {
            try {
                ((Ads_ld0) ((jr1) this.AAWjF6fH).ul9uLJUM()).fOimT(((vQk05GH) this.QVd7WzeM).ADIKda);
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.xOB9v)).booleanValue()) {
                    Analytics_xm f6rOkeW = ((da0) this.ETXmI).f6rOkeW();
                    f6rOkeW.kYyJL6z("action", "ptard");
                    f6rOkeW.kYyJL6z("ptard", "l");
                    f6rOkeW.nccOKIk2y();
                }
            } catch (RemoteException e) {
                e = e;
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.pmP4T3)).booleanValue()) {
                    return;
                }
                h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("Preconnect Local", e);
            }
        } catch (RemoteException | NullPointerException e2) {
            e = e2;
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.pmP4T3)).booleanValue()) {
            }
        }
    }

    @Override // defpackage.o32
    public Object ul9uLJUM() {
        Application application = (Application) ((MediaCodec_q20) this.QVd7WzeM).AAWjF6fH;
        oTeQW oteqw = yy.whjgU;
        PoseTrack_WFQv2VwP.wG8XtF(oteqw);
        return new Ads_nv(application, oteqw, (eu) ((l32) this.ETXmI).ul9uLJUM(), false);
    }

    public be1 v1apS() {
        MediaCodec_q20 q20Var;
        ol1 f6rOkeW;
        ee1 ee1Var = (ee1) this.AAWjF6fH;
        if (ee1Var == null || (q20Var = (MediaCodec_q20) this.QVd7WzeM) == null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot build without parameters and/or key material");
            return null;
        }
        if (ee1Var.f6rOkeW != ((ol1) q20Var.AAWjF6fH).f6rOkeW.length) {
            Analytics_BvM6dqV.QVd7WzeM("Key size mismatch");
            return null;
        }
        if (ee1Var.f6rOkeW() && ((Integer) this.ETXmI) == null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((ee1) this.AAWjF6fH).f6rOkeW() && ((Integer) this.ETXmI) != null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        ka1 ka1Var = ((ee1) this.AAWjF6fH).ezDzCv6;
        if (ka1Var == ka1.VqSO4Lt) {
            f6rOkeW = ed1.f6rOkeW;
        } else if (ka1Var == ka1.K9OlLG || ka1Var == ka1.wZgCypW) {
            f6rOkeW = ed1.f6rOkeW(((Integer) this.ETXmI).intValue());
        } else {
            if (ka1Var != ka1.LyrUgTu) {
                Analytics_xd5R7wH.UgSSdblux("Unknown HmacParameters.Variant: ".concat(String.valueOf(ka1Var)));
                return null;
            }
            f6rOkeW = ed1.whjgU(((Integer) this.ETXmI).intValue());
        }
        return new be1((ee1) this.AAWjF6fH, (MediaCodec_q20) this.QVd7WzeM, f6rOkeW, (Integer) this.ETXmI);
    }

    public void wG8XtF() {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.rg4iXDir)).booleanValue()) {
            StringBuilder sb = new StringBuilder();
            eo0 eo0Var = (eo0) this.QVd7WzeM;
            sb.append(eo0Var.QVd7WzeM);
            sb.append(" PoolCollection");
            u uVar = (u) this.ETXmI;
            sb.append("\n\tPool does not exist: " + uVar.ezDzCv6 + "\n\tNew pools created: " + uVar.f6rOkeW + "\n\tPools removed: " + uVar.whjgU + "\n\tEntries added: " + uVar.l844Z + "\n\tNo entries retrieved: " + uVar.ul9uLJUM + "\n");
            int i = 0;
            for (Map.Entry entry : ((ConcurrentHashMap) this.AAWjF6fH).entrySet()) {
                i++;
                sb.append(i);
                sb.append(". ");
                sb.append(entry.getValue());
                sb.append("#");
                sb.append(((go0) entry.getKey()).hashCode());
                sb.append("    ");
                int i2 = 0;
                while (true) {
                    zn0 zn0Var = (zn0) entry.getValue();
                    zn0Var.f6rOkeW();
                    if (i2 >= zn0Var.f6rOkeW.size()) {
                        break;
                    }
                    sb.append("[O]");
                    i2++;
                }
                zn0 zn0Var2 = (zn0) entry.getValue();
                zn0Var2.f6rOkeW();
                for (int size = zn0Var2.f6rOkeW.size(); size < eo0Var.yzolvGg; size++) {
                    sb.append("[ ]");
                }
                sb.append("\n");
                no0 no0Var = ((zn0) entry.getValue()).ul9uLJUM;
                sb.append("Created: " + no0Var.f6rOkeW + " Last accessed: " + no0Var.ezDzCv6 + " Accesses: " + no0Var.ul9uLJUM + "\nEntries retrieved: Valid: " + no0Var.l844Z + " Stale: " + no0Var.UgSSdblux);
                sb.append("\n");
            }
            while (i < eo0Var.ETXmI) {
                i++;
                sb.append(i);
                sb.append(".\n");
            }
            String sb2 = sb.toString();
            int i3 = s90.whjgU;
            s90.ezDzCv6(sb2);
        }
    }

    @Override // defpackage.rq
    /* renamed from: wZgCypW */
    public /* synthetic */ void mo303wZgCypW(Object obj) {
        lp0 lp0Var;
        s90.f6rOkeW("loadNewJavascriptEngine (success): Trying to acquire lock");
        HbE13TyMD hbE13TyMD = (HbE13TyMD) this.ETXmI;
        synchronized (hbE13TyMD.whjgU) {
            try {
                s90.f6rOkeW("loadNewJavascriptEngine (success): Lock acquired");
                hbE13TyMD.f6rOkeW = 0;
                wi wiVar = (wi) hbE13TyMD.HFMOOd6dn;
                if (wiVar != null && ((wi) this.AAWjF6fH) != wiVar) {
                    s90.f6rOkeW("New JS engine Net_is loaded, marking previous one as destroyable.");
                    ((wi) hbE13TyMD.HFMOOd6dn).rj2oTU();
                }
                hbE13TyMD.HFMOOd6dn = (wi) this.AAWjF6fH;
                if (((Boolean) vd.ul9uLJUM.udFZ2CUi()).booleanValue() && (lp0Var = (lp0) hbE13TyMD.UgSSdblux) != null) {
                    hp0 hp0Var = (hp0) this.QVd7WzeM;
                    hp0Var.whjgU(true);
                    lp0Var.whjgU(hp0Var.yzolvGg());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        s90.f6rOkeW("loadNewJavascriptEngine (success): Lock released");
    }

    public void whjgU() {
        GLRender_Nah0nt.wZgCypW("#008 Must be called on the main UI thread.");
        StringBuilder sb = new StringBuilder(String.valueOf(0).length() + 44);
        sb.append("Adapter called onAdFailedToLoad with error 0.");
        s90.ezDzCv6(sb.toString());
        try {
            ((uj) this.AAWjF6fH).JYycKj(0);
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0053, code lost:
    
        if (r1.ETXmI != r11) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0057, code lost:
    
        r14 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007c, code lost:
    
        if (r1.ETXmI != r11) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void yzolvGg(th1 th1Var, Uri uri, Map map, long j, long j2, p62 p62Var) {
        CRHHlzuh cRHHlzuh = new CRHHlzuh(th1Var, j, j2);
        this.ETXmI = cRHHlzuh;
        if (((A0HM74MYr) this.QVd7WzeM) != null) {
            return;
        }
        A0HM74MYr[] ADIKda = ((SyYIMECNS) this.AAWjF6fH).ADIKda(uri, map);
        int length = ADIKda.length;
        d41 d41Var = h41.AAWjF6fH;
        PoseTrack_WFQv2VwP.rDKpR1(length, "expectedSize");
        c41 c41Var = new c41(length);
        boolean Ads_z = true;
        if (length == 1) {
            this.QVd7WzeM = ADIKda[0];
        } else {
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                A0HM74MYr a0HM74MYr = ADIKda[i];
                try {
                } catch (EOFException unused) {
                    if (((A0HM74MYr) this.QVd7WzeM) == null) {
                    }
                } catch (Throwable th) {
                    if (((A0HM74MYr) this.QVd7WzeM) == null && cRHHlzuh.ETXmI != j) {
                        Ads_z = false;
                    }
                    PoseTrack_ATPsxy9L.QsFrG(Ads_z);
                    cRHHlzuh.LyrUgTu = 0;
                    throw th;
                }
                if (a0HM74MYr.l844Z(cRHHlzuh)) {
                    this.QVd7WzeM = a0HM74MYr;
                    cRHHlzuh.LyrUgTu = 0;
                    break;
                }
                c41Var.whjgU(a0HM74MYr.ul9uLJUM());
                if (((A0HM74MYr) this.QVd7WzeM) == null) {
                }
                boolean z2 = true;
                PoseTrack_ATPsxy9L.QsFrG(z2);
                cRHHlzuh.LyrUgTu = 0;
                i++;
            }
            if (((A0HM74MYr) this.QVd7WzeM) == null) {
                Iterator it = EffectDef_SzY3wFc.DeqBrqJkz(h41.v1apS(ADIKda), dz0.QVd7WzeM).iterator();
                StringBuilder sb = new StringBuilder();
                EffectDef_lpDEzQ097.QsFrG(sb, it, ", ");
                String sb2 = sb.toString();
                throw new c72(lwH0w.LyrUgTu("None Ads_of the available extractors (", sb2, ") could read the stream.", new StringBuilder(sb2.length() + 58)), c41Var.UgSSdblux());
            }
        }
        ((A0HM74MYr) this.QVd7WzeM).UgSSdblux(p62Var);
    }

    @Override // defpackage.o32
    public zm0 ul9uLJUM() {
        return (zm0) this.QVd7WzeM;
    }

    public /* synthetic */ UI_SfPYoFu(int i, Object obj, Object obj2, Object obj3) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
        this.ETXmI = obj3;
    }

    public /* synthetic */ UI_SfPYoFu(int i, Object obj, Object obj2, Object obj3, boolean Ads_z) {
        this.ADIKda = i;
        this.AAWjF6fH = obj2;
        this.QVd7WzeM = obj3;
        this.ETXmI = obj;
    }

    public /* synthetic */ UI_SfPYoFu(int i, boolean Ads_z) {
        this.ADIKda = i;
        this.AAWjF6fH = null;
        this.QVd7WzeM = null;
        this.ETXmI = null;
    }

    public UI_SfPYoFu(Context context, vQk05GH vqk05gh, ja jaVar, WorkMgr_UtE8I3HR0 utE8I3HR0) {
        this.ADIKda = 14;
        this.QVd7WzeM = context;
        this.ETXmI = vqk05gh;
        this.AAWjF6fH = jaVar;
    }

    public UI_SfPYoFu(Context context, jq jqVar, jq jqVar2, jr1 jr1Var, vQk05GH vqk05gh, UI_ld9AgrP2i ld9agrp2i, da0 da0Var) {
        this.ADIKda = 13;
        this.AAWjF6fH = jr1Var;
        this.QVd7WzeM = vqk05gh;
        this.ETXmI = da0Var;
    }

    public UI_SfPYoFu(xj xjVar, wj wjVar, zj zjVar) {
        this.ADIKda = 10;
        this.QVd7WzeM = xjVar;
        this.ETXmI = wjVar;
        this.AAWjF6fH = zjVar;
    }

    public UI_SfPYoFu(int i) {
        this.ADIKda = i;
        switch (i) {
            case 19:
                break;
            default:
                this.AAWjF6fH = new ArrayList();
                this.QVd7WzeM = new ArrayList();
                this.ETXmI = new ArrayList();
                break;
        }
    }

    public UI_SfPYoFu(Context context) {
        this.ADIKda = 28;
        this.AAWjF6fH = context != null ? context.getApplicationContext() : null;
        if (context == null) {
            this.QVd7WzeM = u02.UgSSdblux;
        }
    }

    public UI_SfPYoFu(Context context, Executor executor, l3 l3Var, g6 g6Var) {
        this.ADIKda = 3;
        this.QVd7WzeM = g6Var;
        this.ETXmI = l3Var;
        this.AAWjF6fH = PoseTrack_fr1.IexGxNR(new Billing_n5(this, 0, context), executor);
    }

    public /* synthetic */ UI_SfPYoFu(int i, Object obj) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
    }

    public UI_SfPYoFu(List list) {
        this.ADIKda = 2;
        this.AAWjF6fH = list;
        this.QVd7WzeM = new Y9v3dfF5[list.size()];
        Graphics_YAHK1u yAHK1u = new Graphics_YAHK1u(new WorkMgr_ODfsaj(24, this));
        this.ETXmI = yAHK1u;
        yAHK1u.rDKpR1(3);
    }

    public UI_SfPYoFu(y50 y50Var, da0 da0Var) {
        this.ADIKda = 17;
        this.AAWjF6fH = y50Var;
        hh0 hh0Var = new hh0(da0Var);
        this.QVd7WzeM = hh0Var;
        this.ETXmI = new lh0(hh0Var, y50Var.l844Z);
    }

    public UI_SfPYoFu(eo0 eo0Var) {
        this.ADIKda = 18;
        this.AAWjF6fH = new ConcurrentHashMap(eo0Var.yzolvGg);
        this.QVd7WzeM = eo0Var;
        this.ETXmI = new u();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [cw1, java.lang.Object] */
    public /* synthetic */ UI_SfPYoFu(MLInfer_gw1 gw1Var, Context context) {
        this.ADIKda = 27;
        this.ETXmI = gw1Var;
        this.AAWjF6fH = new WeakReference(context);
        ?? r0 = new IntConsumer() { // from class: cw1
            @Override // java.util.function.IntConsumer
            public final /* synthetic */ void accept(int i) {
                MLInfer_gw1 gw1Var2 = (MLInfer_gw1) UI_SfPYoFu.this.ETXmI;
                if (gw1Var2.CaRhJh1) {
                    return;
                }
                gw1Var2.aAVitH(1, 19, Integer.valueOf(i));
            }
        };
        this.QVd7WzeM = r0;
        context.registerDeviceIdChangeListener(new LyJpA2v7m(2, gw1Var.wG8XtF.nATouEU(gw1Var.nccOKIk2y, null)), r0);
    }
}
