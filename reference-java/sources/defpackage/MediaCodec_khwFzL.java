package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Matrix;
import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.text.Spannable;
import android.text.SpannableString;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.Ads_io.File;
import java.Ads_io.IOException;
import java.Ads_io.RandomAccessFile;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.math.BigInteger;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class MediaCodec_khwFzL implements UI_EQaDQVJj4, F4MuqHD70, w3qLGIUo8, PvaL6uX, xN5HsWy5r, hNSQ3YVwM, F9alLhgA, k, dPByL, y71, r40, h30 {
    public Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public Object QVd7WzeM;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.util.ArrayList] */
    public MediaCodec_khwFzL(MLInfer_qojzka qojzkaVar, float f) {
        float f2;
        ?? LjzdkTaiR;
        nQ7HfUn nq7hfun;
        this.ADIKda = 11;
        List<nQ7HfUn> list = qojzkaVar.f6rOkeW;
        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(list, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv < 16 ? 16 : ABtCvv);
        for (Object obj : list) {
            linkedHashMap.put(((nQ7HfUn) obj).f6rOkeW, obj);
        }
        this.AAWjF6fH = linkedHashMap;
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        for (nQ7HfUn nq7hfun2 : list) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (EffectDef_kpF3wsvz.efpUr(((nQ7HfUn) obj2).ezDzCv6, nq7hfun2.f6rOkeW)) {
                    arrayList2.add(obj2);
                }
            }
            if (arrayList2.isEmpty()) {
                String str = nq7hfun2.ezDzCv6;
                H2ruV h2ruV = nq7hfun2.ul9uLJUM;
                H2ruV h2ruV2 = (str == null || (nq7hfun = (nQ7HfUn) P70L5.EdgpIq(str, (LinkedHashMap) this.AAWjF6fH)) == null) ? null : nq7hfun.ul9uLJUM;
                H2ruV ezDzCv6 = h2ruV2 != null ? h2ruV.ezDzCv6(h2ruV2) : null;
                if (ezDzCv6 != null) {
                    float f3 = ezDzCv6.f6rOkeW;
                    float f4 = ezDzCv6.whjgU;
                    float f5 = (f4 * f4) + (f3 * f3);
                    float f6 = ezDzCv6.ezDzCv6;
                    f2 = (float) Math.sqrt((f6 * f6) + f5);
                } else {
                    f2 = 0.1f * f;
                }
                LjzdkTaiR = Timeline_xc1.LjzdkTaiR(new GKECKGG(f2 * 0.25f, h2ruV, h2ruV));
            } else {
                LjzdkTaiR = new ArrayList(vughN.nRQYckxJL(arrayList2, 10));
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    LjzdkTaiR.add(new GKECKGG(TimelineKeyframeEngine.ezDzCv6, nq7hfun2.ul9uLJUM, ((nQ7HfUn) obj3).ul9uLJUM));
                }
            }
            arrayList.add(LjzdkTaiR);
        }
        this.QVd7WzeM = arrayList;
    }

    public static MediaCodec_khwFzL ETXmI(Context context) {
        FileChannel fileChannel;
        FileLock fileLock;
        try {
            fileChannel = new RandomAccessFile(new File(context.getFilesDir(), "generatefid.lock"), "rw").getChannel();
            try {
                fileLock = fileChannel.lock();
                try {
                    return new MediaCodec_khwFzL(fileChannel, 3, fileLock);
                } catch (IOException | Error | OverlappingFileLockException unused) {
                    if (fileLock != null) {
                        try {
                            fileLock.release();
                        } catch (IOException unused2) {
                        }
                    }
                    if (fileChannel != null) {
                        try {
                            fileChannel.close();
                        } catch (IOException unused3) {
                        }
                    }
                    return null;
                }
            } catch (IOException | Error | OverlappingFileLockException unused4) {
                fileLock = null;
            }
        } catch (IOException | Error | OverlappingFileLockException unused5) {
            fileChannel = null;
            fileLock = null;
        }
    }

    private final void kYyJL6z(Throwable th) {
    }

    public static final float qLct9R1Ik(GKECKGG gkeckgg, float f, float f2, float f3, float f4) {
        float min = Math.min(f, f2);
        float f5 = gkeckgg.ezDzCv6;
        return Math.max(TimelineKeyframeEngine.ezDzCv6, Math.max((min - f5) - f4, (f3 - Math.max(f, f2)) - f5));
    }

    @Override // defpackage.r40
    public void AAWjF6fH(boolean Ads_z, Context context, n10 n10Var) {
        on0 on0Var;
        try {
            vn0 vn0Var = (vn0) ((re0) this.AAWjF6fH).whjgU;
            vn0Var.whjgU(Ads_z);
            try {
                vn0Var.f6rOkeW.CaRhJh1();
            } finally {
            }
        } catch (on0 e) {
            int i = s90.whjgU;
            s90.AAWjF6fH(5);
            throw new q40(e.getCause());
        }
    }

    @Override // defpackage.F9alLhgA
    public void ADIKda(w42 w42Var) {
        ((Map) ((WorkMgr_UtE8I3HR0) this.QVd7WzeM).QVd7WzeM).remove((pvwaZB) this.AAWjF6fH);
    }

    @Override // defpackage.F4MuqHD70
    public Object HFMOOd6dn() {
        return (K9084hC) this.AAWjF6fH;
    }

    @Override // defpackage.PvaL6uX
    public List K9OlLG(Integer num) {
        List K9OlLG = ((PvaL6uX) this.AAWjF6fH).K9OlLG(null);
        yCstJF ycstjf = (yCstJF) this.QVd7WzeM;
        int i = ycstjf.v1apS;
        return i < 0 ? K9OlLG : BVWVeKmIb.UwABhz(K9OlLG, ModelVideoImportPipeline.wG8XtF(ycstjf, num, i, Integer.valueOf(ycstjf.wDcZsq(i, ycstjf.whjgU))));
    }

    public void LjzdkTaiR(int i) {
        LoudnessCodecController create;
        boolean addMediaCodec;
        LoudnessCodecController loudnessCodecController = (LoudnessCodecController) this.QVd7WzeM;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
            this.QVd7WzeM = null;
        }
        create = LoudnessCodecController.create(i, t71.ADIKda, new MediaCodec_q42());
        this.QVd7WzeM = create;
        Iterator it = ((HashSet) this.AAWjF6fH).iterator();
        while (it.hasNext()) {
            addMediaCodec = create.addMediaCodec((MediaCodec) it.next());
            if (!addMediaCodec) {
                it.remove();
            }
        }
    }

    public long LyrUgTu(long j) {
        long[] jArr = (long[]) this.AAWjF6fH;
        if (jArr.length == 0) {
            return -1L;
        }
        int length = jArr.length;
        int i = 0;
        while (i < length) {
            int i2 = (i + length) >>> 1;
            if (jArr[i2] < j) {
                i = i2 + 1;
            } else {
                length = i2;
            }
        }
        return i < jArr.length ? jArr[i] : jArr[jArr.length - 1];
    }

    public void O6GpiiET() {
        try {
            ((FileLock) this.QVd7WzeM).release();
            ((FileChannel) this.AAWjF6fH).close();
        } catch (IOException unused) {
        }
    }

    @Override // defpackage.F4MuqHD70
    public boolean QVd7WzeM(CharSequence charSequence, int i, int i2, KiIzc kiIzc) {
        if ((kiIzc.ezDzCv6 & 4) > 0) {
            return true;
        }
        if (((K9084hC) this.AAWjF6fH) == null) {
            this.AAWjF6fH = new K9084hC(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((ss1) this.QVd7WzeM).getClass();
        ((K9084hC) this.AAWjF6fH).setSpan(new Graphics_eneUEb2z9(kiIzc), i, i2, 33);
        return true;
    }

    @Override // defpackage.w3qLGIUo8
    public boolean UgSSdblux(Object obj, Object obj2) {
        Gq6OQX gq6OQX = (Gq6OQX) this.AAWjF6fH;
        return EffectDef_kpF3wsvz.efpUr(gq6OQX.whjgU(obj), gq6OQX.whjgU(obj2));
    }

    public InputMethodManager VqSO4Lt() {
        return (InputMethodManager) ((DAfRLw) this.QVd7WzeM).getValue();
    }

    @Override // defpackage.y71
    public void efpUr(Throwable th) {
        switch (this.ADIKda) {
            case 20:
                UI_hx hxVar = (UI_hx) this.QVd7WzeM;
                hxVar.K9OlLG.f6rOkeW(hxVar.wZgCypW.f6rOkeW(hxVar.yzolvGg, hxVar.LyrUgTu, false, (String) this.AAWjF6fH, null, hxVar.UgSSdblux(), hxVar.LjzdkTaiR, hxVar.efpUr), null);
                break;
        }
    }

    @Override // defpackage.hNSQ3YVwM
    public Object ezDzCv6() {
        nhEnV nhenv = (nhEnV) this.AAWjF6fH;
        Bundle bundle = (Bundle) this.QVd7WzeM;
        int i = bundle.getInt("session_id");
        if (i == 0) {
            return Boolean.FALSE;
        }
        HashMap hashMap = nhenv.ezDzCv6;
        VEpzW vEpzW = nhenv.l844Z;
        Integer valueOf = Integer.valueOf(i);
        boolean Ads_z = true;
        boolean z2 = false;
        if (hashMap.containsKey(valueOf)) {
            pfhQSRUnJ pfhqsrunj = nhenv.f6rOkeW(i).ezDzCv6;
            String str = (String) pfhqsrunj.ul9uLJUM;
            int i2 = bundle.getInt(EffectDef_kkE67MZZm.HFMOOd6dn("status", str));
            int i3 = pfhqsrunj.ezDzCv6;
            int i4 = 5;
            if (EffectDef_z3JbSK.l844Z(i3, i2)) {
                nhEnV.UgSSdblux.f6rOkeW("Found stale update for session %s with status %d.", valueOf, Integer.valueOf(i3));
                int i5 = pfhqsrunj.ezDzCv6;
                if (i5 == 4) {
                    ((MeRGqQgH) vEpzW.ezDzCv6()).ul9uLJUM(i, str);
                } else if (i5 == 5) {
                    ((MeRGqQgH) vEpzW.ezDzCv6()).ezDzCv6(i);
                } else if (i5 == 6) {
                    ((MeRGqQgH) vEpzW.ezDzCv6()).l844Z(Arrays.asList(str));
                }
            } else {
                pfhqsrunj.ezDzCv6 = i2;
                if (i2 == 5 || i2 == 6 || i2 == 4) {
                    nhenv.whjgU(new pv(nhenv, i, i4));
                    nhenv.whjgU.whjgU(str);
                } else {
                    ArrayList arrayList = (ArrayList) pfhqsrunj.UgSSdblux;
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        MhoA1pwO mhoA1pwO = (MhoA1pwO) obj;
                        ArrayList parcelableArrayList = bundle.getParcelableArrayList(EffectDef_kkE67MZZm.pCMOplmOO("chunk_intents", str, mhoA1pwO.f6rOkeW));
                        if (parcelableArrayList != null) {
                            for (int i7 = 0; i7 < parcelableArrayList.size(); i7++) {
                                if (parcelableArrayList.get(i7) != null && ((Intent) parcelableArrayList.get(i7)).getData() != null) {
                                    ((cwiX9) mhoA1pwO.ul9uLJUM.get(i7)).f6rOkeW = true;
                                }
                            }
                        }
                    }
                }
            }
        } else {
            ArrayList<String> stringArrayList = bundle.getStringArrayList("pack_names");
            if (stringArrayList == null || stringArrayList.isEmpty()) {
                throw new iBvBx("Session without pack received.");
            }
            String str2 = stringArrayList.get(0);
            long j = bundle.getLong(EffectDef_kkE67MZZm.HFMOOd6dn("pack_version", str2));
            String string = bundle.getString(EffectDef_kkE67MZZm.HFMOOd6dn("pack_version_tag", str2), "");
            int Ads_i8 = bundle.getInt(EffectDef_kkE67MZZm.HFMOOd6dn("status", str2));
            long j2 = bundle.getLong(EffectDef_kkE67MZZm.HFMOOd6dn("total_bytes_to_download", str2));
            List<String> stringArrayList2 = bundle.getStringArrayList(EffectDef_kkE67MZZm.HFMOOd6dn("slice_ids", str2));
            ArrayList arrayList2 = new ArrayList();
            if (stringArrayList2 == null) {
                stringArrayList2 = Collections.EMPTY_LIST;
            }
            for (String str3 : stringArrayList2) {
                List parcelableArrayList2 = bundle.getParcelableArrayList(EffectDef_kkE67MZZm.pCMOplmOO("chunk_intents", str2, str3));
                ArrayList arrayList3 = new ArrayList();
                if (parcelableArrayList2 == null) {
                    parcelableArrayList2 = Collections.EMPTY_LIST;
                }
                Iterator it = parcelableArrayList2.iterator();
                while (it.hasNext()) {
                    if (((Intent) it.next()) == null) {
                        Ads_z = z2;
                    }
                    cwiX9 cwix9 = new cwiX9();
                    cwix9.f6rOkeW = Ads_z;
                    arrayList3.add(cwix9);
                    Ads_z = true;
                    z2 = false;
                }
                String string2 = bundle.getString(EffectDef_kkE67MZZm.pCMOplmOO("uncompressed_hash_sha256", str2, str3));
                long j3 = bundle.getLong(EffectDef_kkE67MZZm.pCMOplmOO("uncompressed_size", str2, str3));
                int UI_i9 = bundle.getInt(EffectDef_kkE67MZZm.pCMOplmOO("patch_format", str2, str3), 0);
                arrayList2.add(UI_i9 != 0 ? new MhoA1pwO(str3, string2, j3, arrayList3, 0, UI_i9) : new MhoA1pwO(str3, string2, j3, arrayList3, bundle.getInt(EffectDef_kkE67MZZm.pCMOplmOO("compression_format", str2, str3), 0), 0));
                z2 = false;
                Ads_z = true;
            }
            nhenv.ezDzCv6.put(Integer.valueOf(i), new AydeUOdMD(i, bundle.getInt("app_version_code"), new pfhQSRUnJ(str2, j, Ads_i8, j2, arrayList2, string)));
        }
        return Boolean.TRUE;
    }

    @Override // defpackage.k
    public void f6rOkeW(sn0 sn0Var, eDfWaj edfwaj, SkK71T skK71T) {
    }

    @Override // defpackage.fEPHY8l
    public Object get() {
        return new bxnM0L6((Context) ((UGWua6aB9) this.AAWjF6fH).ADIKda, (uw7CYgKW) ((J64n9) this.QVd7WzeM).get());
    }

    @Override // defpackage.k
    public void l844Z(xi0 xi0Var) {
        m mVar = (m) this.QVd7WzeM;
        if (xi0Var.BeCsUfuE() == 0 && (xi0Var.BeCsUfuE() & Token.CATCH) != 0) {
            xi0Var.lfEweIeJ(6);
            int wG8XtF = xi0Var.wG8XtF() / 4;
            for (int i = 0; i < wG8XtF; i++) {
                tg0 tg0Var = (tg0) this.AAWjF6fH;
                xi0Var.j8bBm6Bc(tg0Var.f6rOkeW, 0, 4);
                tg0Var.ul9uLJUM(0);
                int pCMOplmOO = tg0Var.pCMOplmOO(16);
                tg0Var.UgSSdblux(3);
                if (pCMOplmOO == 0) {
                    tg0Var.UgSSdblux(13);
                } else {
                    int pCMOplmOO2 = tg0Var.pCMOplmOO(13);
                    if (mVar.UgSSdblux.get(pCMOplmOO2) == null) {
                        mVar.UgSSdblux.put(pCMOplmOO2, new l(new Graphics_o35Jb(mVar, pCMOplmOO2)));
                    }
                }
            }
            mVar.UgSSdblux.remove(0);
        }
    }

    public void nccOKIk2y(MediaCodec mediaCodec) {
        LoudnessCodecController loudnessCodecController;
        if (!((HashSet) this.AAWjF6fH).remove(mediaCodec) || (loudnessCodecController = (LoudnessCodecController) this.QVd7WzeM) == null) {
            return;
        }
        loudnessCodecController.removeMediaCodec(mediaCodec);
    }

    @Override // defpackage.UI_EQaDQVJj4
    public void pCMOplmOO(View view, float[] fArr) {
        NpRM5k.ul9uLJUM(fArr);
        v1apS(view, fArr);
    }

    @Override // defpackage.y71
    /* renamed from: rGxYDgGQl */
    public /* synthetic */ void mo311rGxYDgGQl(Object obj) {
        switch (this.ADIKda) {
            case 20:
                UI_hx hxVar = (UI_hx) this.QVd7WzeM;
                List UgSSdblux = hxVar.UgSSdblux();
                q00 q00Var = hxVar.LjzdkTaiR;
                C9ZOf8Kr8 c9ZOf8Kr8 = hxVar.efpUr;
                hxVar.K9OlLG.f6rOkeW(hxVar.wZgCypW.f6rOkeW(hxVar.yzolvGg, hxVar.LyrUgTu, false, (String) this.AAWjF6fH, (String) obj, UgSSdblux, q00Var, c9ZOf8Kr8), hxVar.v1apS);
                break;
            default:
                ((UI_zs) obj).f14kZkD((String) this.AAWjF6fH, (yg) this.QVd7WzeM);
                break;
        }
    }

    public long rj2oTU(long j) {
        long[] jArr = (long[]) this.AAWjF6fH;
        int length = jArr.length;
        int i = 0;
        while (i < length) {
            int i2 = (i + length) >>> 1;
            if (jArr[i2] < j) {
                i = i2 + 1;
            } else {
                length = i2;
            }
        }
        if (i == 0 || i >= jArr.length || jArr[i] != j) {
            return -1L;
        }
        return jArr[i - 1];
    }

    public bj1 u7AVZt5() {
        ECPoint eCPoint;
        cj1 cj1Var = (cj1) this.AAWjF6fH;
        if (cj1Var == null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot build without a ecdsa public key");
            return null;
        }
        UI_kt ktVar = (UI_kt) this.QVd7WzeM;
        if (ktVar == null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot build without a private value");
            return null;
        }
        BigInteger bigInteger = (BigInteger) ktVar.AAWjF6fH;
        ECPoint eCPoint2 = cj1Var.LyrUgTu;
        zi1 zi1Var = cj1Var.yzolvGg.whjgU;
        BigInteger order = zi1Var.whjgU.getOrder();
        if (bigInteger.signum() <= 0 || bigInteger.compareTo(order) >= 0) {
            Analytics_BvM6dqV.QVd7WzeM("Invalid private value");
            return null;
        }
        ECParameterSpec eCParameterSpec = zi1Var.whjgU;
        if (!kc1.whjgU(eCParameterSpec, kc1.f6rOkeW) && !kc1.whjgU(eCParameterSpec, kc1.whjgU) && !kc1.whjgU(eCParameterSpec, kc1.ezDzCv6)) {
            Analytics_BvM6dqV.QVd7WzeM("spec must be NIST P256, P384 or P521");
            return null;
        }
        if (bigInteger.signum() != 1) {
            Analytics_BvM6dqV.QVd7WzeM("k must be positive");
            return null;
        }
        if (bigInteger.compareTo(eCParameterSpec.getOrder()) >= 0) {
            Analytics_BvM6dqV.QVd7WzeM("k must be smaller than the order Ads_of the generator");
            return null;
        }
        EllipticCurve curve = eCParameterSpec.getCurve();
        ECPoint generator = eCParameterSpec.getGenerator();
        kc1.f6rOkeW(generator, curve);
        BigInteger a = eCParameterSpec.getCurve().getA();
        BigInteger ezDzCv6 = kc1.ezDzCv6(curve);
        jc1 ul9uLJUM = kc1.ul9uLJUM(ECPoint.POINT_INFINITY, ezDzCv6);
        jc1 ul9uLJUM2 = kc1.ul9uLJUM(generator, ezDzCv6);
        for (int bitLength = bigInteger.bitLength(); bitLength >= 0; bitLength--) {
            if (bigInteger.testBit(bitLength)) {
                ul9uLJUM = kc1.UgSSdblux(ul9uLJUM, ul9uLJUM2, a, ezDzCv6);
                ul9uLJUM2 = kc1.l844Z(ul9uLJUM2, a, ezDzCv6);
            } else {
                ul9uLJUM2 = kc1.UgSSdblux(ul9uLJUM, ul9uLJUM2, a, ezDzCv6);
                ul9uLJUM = kc1.l844Z(ul9uLJUM, a, ezDzCv6);
            }
        }
        if (ul9uLJUM.ezDzCv6.equals(BigInteger.ZERO)) {
            eCPoint = ECPoint.POINT_INFINITY;
        } else {
            BigInteger modInverse = ul9uLJUM.ezDzCv6.modInverse(ezDzCv6);
            BigInteger mod = modInverse.multiply(modInverse).mod(ezDzCv6);
            eCPoint = new ECPoint(ul9uLJUM.f6rOkeW.multiply(mod).mod(ezDzCv6), ul9uLJUM.whjgU.multiply(mod).mod(ezDzCv6).multiply(modInverse).mod(ezDzCv6));
        }
        kc1.f6rOkeW(eCPoint, curve);
        if (eCPoint.equals(eCPoint2)) {
            return new bj1((cj1) this.AAWjF6fH, (UI_kt) this.QVd7WzeM);
        }
        Analytics_BvM6dqV.QVd7WzeM("Invalid private value");
        return null;
    }

    @Override // defpackage.r40
    public zm0 ul9uLJUM() {
        return (zm0) this.QVd7WzeM;
    }

    public void v1apS(View view, float[] fArr) {
        float[] fArr2 = (float[]) this.AAWjF6fH;
        Object parent = view.getParent();
        if (parent instanceof View) {
            v1apS((View) parent, fArr);
            NpRM5k.ul9uLJUM(fArr2);
            NpRM5k.pCMOplmOO(-view.getScrollX(), -view.getScrollY(), fArr2);
            EffectDef_mkhcLAB.QsFrG(fArr, fArr2);
            float left = view.getLeft();
            float top = view.getTop();
            NpRM5k.ul9uLJUM(fArr2);
            NpRM5k.pCMOplmOO(left, top, fArr2);
            EffectDef_mkhcLAB.QsFrG(fArr, fArr2);
        } else {
            int[] iArr = (int[]) this.QVd7WzeM;
            view.getLocationInWindow(iArr);
            NpRM5k.ul9uLJUM(fArr2);
            NpRM5k.pCMOplmOO(-view.getScrollX(), -view.getScrollY(), fArr2);
            EffectDef_mkhcLAB.QsFrG(fArr, fArr2);
            float f = iArr[0];
            float f2 = iArr[1];
            NpRM5k.ul9uLJUM(fArr2);
            NpRM5k.pCMOplmOO(f, f2, fArr2);
            EffectDef_mkhcLAB.QsFrG(fArr, fArr2);
        }
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            return;
        }
        EffectDef_ZbzY8.lfEweIeJ(matrix, fArr2);
        EffectDef_mkhcLAB.QsFrG(fArr, fArr2);
    }

    @Override // defpackage.dPByL
    public void wDcZsq(kYvkGUN kyvkgun) {
        try {
            String canonicalName = ((Ads_ek) this.QVd7WzeM).ADIKda.getClass().getCanonicalName();
            int i = kyvkgun.AAWjF6fH;
            String str = (String) kyvkgun.QVd7WzeM;
            String str2 = (String) kyvkgun.ETXmI;
            StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 43 + String.valueOf(i).length() + 17 + String.valueOf(str).length() + 16 + String.valueOf(str2).length());
            sb.append(canonicalName);
            sb.append("failed to loaded mediation ad: ErrorCode = ");
            sb.append(i);
            sb.append(". ErrorMessage = ");
            sb.append(str);
            sb.append(". ErrorDomain = ");
            sb.append(str2);
            s90.ezDzCv6(sb.toString());
            uj ujVar = (uj) this.AAWjF6fH;
            ujVar.aAVitH(kyvkgun.UgSSdblux());
            ujVar.LhNpRwR(i, str);
            ujVar.JYycKj(i);
        } catch (RemoteException unused) {
            s90.l844Z();
        }
    }

    public void wG8XtF(zi ziVar) {
        Handler handler = (Handler) this.AAWjF6fH;
        if (handler != null) {
            handler.post(new Graphics_d10(this, 12, ziVar));
        }
    }

    @Override // defpackage.h30, defpackage.a70
    /* renamed from: wZgCypW */
    public void mo5wZgCypW(Object obj) {
        vo0 vo0Var = (vo0) this.AAWjF6fH;
        ((zo0) obj).rj2oTU((wo0) vo0Var.ADIKda, vo0Var.AAWjF6fH, (Throwable) this.QVd7WzeM);
    }

    @Override // defpackage.w3qLGIUo8
    public void whjgU(O4vlU o4vlU) {
        MnV6U717 mnV6U717 = (MnV6U717) this.QVd7WzeM;
        mnV6U717.f6rOkeW();
        Q7qeeeH2N q7qeeeH2N = (Q7qeeeH2N) o4vlU.AAWjF6fH;
        Object[] objArr = q7qeeeH2N.whjgU;
        long[] jArr = q7qeeeH2N.ezDzCv6;
        int i = q7qeeeH2N.l844Z;
        while (i != Integer.MAX_VALUE) {
            int i2 = (int) ((jArr[i] >> 31) & 2147483647L);
            Object obj = objArr[i];
            Object whjgU = ((Gq6OQX) this.AAWjF6fH).whjgU(obj);
            int ul9uLJUM = mnV6U717.ul9uLJUM(whjgU);
            int i3 = ul9uLJUM >= 0 ? mnV6U717.ezDzCv6[ul9uLJUM] : 0;
            if (i3 == 7) {
                o4vlU.remove(obj);
            } else {
                mnV6U717.pCMOplmOO(i3 + 1, whjgU);
            }
            i = i2;
        }
    }

    public float yzolvGg(int i, H2ruV h2ruV) {
        h2ruV.getClass();
        float f = Float.POSITIVE_INFINITY;
        for (GKECKGG gkeckgg : (List) ((ArrayList) this.QVd7WzeM).get(i)) {
            H2ruV h2ruV2 = gkeckgg.whjgU;
            float f2 = gkeckgg.ezDzCv6;
            float f3 = h2ruV2.f6rOkeW;
            H2ruV h2ruV3 = gkeckgg.f6rOkeW;
            float f4 = h2ruV3.f6rOkeW;
            float f5 = f3 - f4;
            float f6 = h2ruV2.whjgU;
            float UI_f7 = h2ruV3.whjgU;
            float f8 = f6 - UI_f7;
            float Ads_f9 = h2ruV2.ezDzCv6;
            float f10 = h2ruV3.ezDzCv6;
            float f11 = Ads_f9 - f10;
            float f12 = h2ruV.f6rOkeW - f4;
            float f13 = h2ruV.whjgU - UI_f7;
            float f14 = h2ruV.ezDzCv6 - f10;
            float f15 = (f11 * f11) + (f8 * f8) + (f5 * f5);
            float j8bBm6Bc = f15 == TimelineKeyframeEngine.ezDzCv6 ? 0.0f : EffectDef_p54LN8d.j8bBm6Bc(x81uH1X.efpUr(f14, f11, (f13 * f8) + (f12 * f5), f15), TimelineKeyframeEngine.ezDzCv6, 1.0f);
            float f16 = f12 - (f5 * j8bBm6Bc);
            float f17 = f13 - (f8 * j8bBm6Bc);
            float f18 = f14 - (j8bBm6Bc * f11);
            float f19 = (f18 * f18) + (f17 * f17) + (f16 * f16);
            if (f2 != TimelineKeyframeEngine.ezDzCv6) {
                float max = Math.max(TimelineKeyframeEngine.ezDzCv6, ((float) Math.sqrt(f19)) - f2);
                f19 = max * max;
            }
            f = Math.min(f, f19);
        }
        return f;
    }

    public /* synthetic */ MediaCodec_khwFzL(Object obj, int i, Object obj2) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
    }

    public /* synthetic */ MediaCodec_khwFzL(Object obj, Object obj2, boolean Ads_z, int i) {
        this.ADIKda = i;
        this.QVd7WzeM = obj;
        this.AAWjF6fH = obj2;
    }

    public MediaCodec_khwFzL(Net_M1A8Hm7 m1A8Hm7) {
        this.ADIKda = 25;
        this.QVd7WzeM = m1A8Hm7;
    }

    public MediaCodec_khwFzL(Handler handler, su1 su1Var) {
        this.ADIKda = 16;
        if (su1Var != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.AAWjF6fH = handler;
        this.QVd7WzeM = su1Var;
    }

    public MediaCodec_khwFzL(m mVar) {
        this.ADIKda = 17;
        this.QVd7WzeM = mVar;
        this.AAWjF6fH = new tg0(4, new byte[4]);
    }

    public MediaCodec_khwFzL(View view) {
        this.ADIKda = 0;
        this.AAWjF6fH = view;
        this.QVd7WzeM = EffectDef_t4.qLct9R1Ik(JLpte67F.QVd7WzeM, new GLRender_Bf9bOH(29, this));
    }

    public MediaCodec_khwFzL(Map map, Map map2) {
        this.ADIKda = 7;
        map.getClass();
        map2.getClass();
        this.AAWjF6fH = map;
        this.QVd7WzeM = map2;
    }

    public MediaCodec_khwFzL(Gq6OQX gq6OQX) {
        this.ADIKda = 6;
        this.AAWjF6fH = gq6OQX;
        MnV6U717 mnV6U717 = rtcsBH.f6rOkeW;
        this.QVd7WzeM = new MnV6U717();
    }

    public MediaCodec_khwFzL(int i) {
        this.ADIKda = i;
        switch (i) {
            case 12:
                this.AAWjF6fH = new float[32768];
                this.QVd7WzeM = new float[32768];
                break;
            case 13:
                this.AAWjF6fH = new vu2EyTO(new Reference[16]);
                this.QVd7WzeM = new ReferenceQueue();
                break;
            case 19:
                break;
            case 26:
                MediaCodec_khwFzL khwfzl = ModelVideoImportPipeline.LyrUgTu;
                this.AAWjF6fH = new Net_M1A8Hm7((Net_M1A8Hm7) khwfzl.AAWjF6fH);
                this.QVd7WzeM = Arrays.copyOf((long[]) khwfzl.QVd7WzeM, 10);
                break;
            case 27:
                this.AAWjF6fH = null;
                this.QVd7WzeM = null;
                break;
            case 28:
                this.AAWjF6fH = new HashSet();
                break;
            default:
                this.AAWjF6fH = new LinkedHashMap();
                this.QVd7WzeM = new LinkedHashMap();
                break;
        }
    }

    public /* synthetic */ MediaCodec_khwFzL(int i, Object obj, Object obj2, Object obj3) {
        this.ADIKda = i;
        this.AAWjF6fH = obj2;
        this.QVd7WzeM = obj3;
    }

    public MediaCodec_khwFzL(float[] fArr) {
        this.ADIKda = 2;
        this.AAWjF6fH = fArr;
        this.QVd7WzeM = new int[2];
    }
}
