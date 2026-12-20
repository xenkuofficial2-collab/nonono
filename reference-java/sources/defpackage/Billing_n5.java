package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.webkit.WebSettings;
import dalvik.system.DexClassLoader;
import java.Ads_io.ByteArrayInputStream;
import java.Ads_io.File;
import java.Ads_io.FileOutputStream;
import java.Ads_io.IOException;
import java.nio.charset.Charset;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final /* synthetic */ class Billing_n5 implements Callable {
    public final Object ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final Object whjgU;

    public Billing_n5(Billing_rcvRrKq rcvrrkq, QnsCEK qnsCEK) {
        this.f6rOkeW = 3;
        this.whjgU = qnsCEK;
        Objects.requireNonNull(rcvrrkq);
        this.ezDzCv6 = rcvrrkq;
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x0500  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x05d9  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x05dd  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04fa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0684 A[Catch: InterruptedException | ExecutionException -> 0x06f4, TRY_ENTER, TRY_LEAVE, TryCatch #14 {InterruptedException | ExecutionException -> 0x06f4, blocks: (B:301:0x0684, B:302:0x06e6, B:302:0x06e6, B:314:0x06e2, B:314:0x06e2), top: B:299:0x0682 }] */
    /* JADX WARN: Removed duplicated region for block: B:305:0x06f3  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0689 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() {
        String str;
        int i;
        Future YjE2wtb2;
        String str2;
        g4 g4Var;
        Exception exc;
        MediaCodec_khwFzL qLct9R1Ik;
        List list;
        lrnaTp lrnatp;
        Bundle njk9p;
        BemFWjc f6rOkeW;
        int i2;
        int i3;
        sn f6rOkeW2;
        SharedPreferences sharedPreferences;
        pq pqVar;
        int i4 = 0;
        Exception exc2 = null;
        int i5 = 1;
        switch (this.f6rOkeW) {
            case 0:
                UI_SfPYoFu sfPYoFu = (UI_SfPYoFu) this.whjgU;
                Context context = (Context) this.ezDzCv6;
                l3 l3Var = (l3) sfPYoFu.ETXmI;
                o81 o81Var = (o81) ((g6) sfPYoFu.QVd7WzeM).AAWjF6fH;
                if (!l3Var.wG8XtF() && o81Var != null && (Build.VERSION.SDK_INT < 31 || o81Var.isDone())) {
                    try {
                        g4Var = (g4) o81Var.get(l3Var.efpUr(), TimeUnit.MILLISECONDS);
                    } catch (InterruptedException | ExecutionException | TimeoutException unused) {
                    }
                    if (g4Var != null && g4Var.RB9Whqf()) {
                        str = g4Var.Kw4VCW3();
                        if (str.equals("E") && (i = Build.VERSION.SDK_INT) >= 31) {
                            try {
                                if (i >= 31) {
                                    YjE2wtb2 = PoseTrack_fr1.YjE2wtb2("");
                                } else {
                                    try {
                                        String packageName = context.getPackageName();
                                        CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                                        a61 a61Var = d61.UgSSdblux;
                                        byte[] pCMOplmOO = a61Var.UgSSdblux().pCMOplmOO("308204433082032ba003020102020900c2e08746644a308d300d06092a864886f70d01010405003074310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e205669657731143012060355040a130b476f6f676c6520496e632e3110300e060355040b1307416e64726f69643110300e06035504031307416e64726f6964301e170d3038303832313233313333345a170d3336303130373233313333345a3074310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e205669657731143012060355040a130b476f6f676c6520496e632e3110300e060355040b1307416e64726f69643110300e06035504031307416e64726f696430820120300d06092a864886f70d01010105000382010d00308201080282010100ab562e00d83ba208ae0a966f124e29da11f2ab56d08f58e2cca91303e9b754d372f640a71b1dcb130967624e4656a7776a92193db2e5bfb724a91e77188b0e6a47a43b33d9609b77183145ccdf7b2e586674c9e1565b1f4c6a5955bff251a63dabf9c55c27222252e875e4f8154a645f897168c0b1bfc612eabf785769bb34aa7984dc7e2ea2764cae8307d8c17154d7ee5f64a51a44a602c249054157dc02cd5f5c0e55fbef8519fbe327f0b1511692c5a06f19d18385f5c4dbc2d6b93f68cc2979c70e18ab93866b3bd5db8999552a0e3b4c99df58fb918bedc182ba35e003c1b4b10dd244a8ee24fffd333872ab5221985edab0fc0d0b145b6aa192858e79020103a381d93081d6301d0603551d0e04160414c77d8cc2211756259a7fd382df6be398e4d786a53081a60603551d2304819e30819b8014c77d8cc2211756259a7fd382df6be398e4d786a5a178a4763074310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e205669657731143012060355040a130b476f6f676c6520496e632e3110300e060355040b1307416e64726f69643110300e06035504031307416e64726f6964820900c2e08746644a308d300c0603551d13040530030101ff300d06092a864886f70d010104050003820101006dd252ceef85302c360aaace939bcff2cca904bb5d7a1661f8ae46b2994204d0ff4a68c7ed1a531ec4595a623ce60763b167297a7ae35712c407f208f0cb109429124d7b106219c084ca3eb3f9ad5fb871ef92269a8be28bf16d44c8d9a08e6cb2f005bb3fe2cb96447e868e731076ad45b33f6009ea19c161e62641aa99271dfd5228c5c587875ddb7f452758d661f6cc0cccb7352e424cc4365c523532f7325137593c4ae341f4db41edda0d0b1071a7c440f0fe9ea01cb627ca674369d084bd2fd911ff06cdbf2cfa10dc0f893ae35762919048c7efc64c7144178342f70581c9de573af55b390dd7fdb9418631895d5f759f30112687ff621410c069308a");
                                        ArrayList arrayList = new ArrayList();
                                        arrayList.add(certificateFactory.generateCertificate(new ByteArrayInputStream(pCMOplmOO)));
                                        if (!Build.TYPE.equals("user")) {
                                            arrayList.add(certificateFactory.generateCertificate(new ByteArrayInputStream(a61Var.UgSSdblux().pCMOplmOO("308204a830820390a003020102020900d585b86c7dd34ef5300d06092a864886f70d0101040500308194310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e20566965773110300e060355040a1307416e64726f69643110300e060355040b1307416e64726f69643110300e06035504031307416e64726f69643122302006092a864886f70d0109011613616e64726f696440616e64726f69642e636f6d301e170d3038303431353233333635365a170d3335303930313233333635365a308194310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e20566965773110300e060355040a1307416e64726f69643110300e060355040b1307416e64726f69643110300e06035504031307416e64726f69643122302006092a864886f70d0109011613616e64726f696440616e64726f69642e636f6d30820120300d06092a864886f70d01010105000382010d00308201080282010100d6ce2e080abfe2314dd18db3cfd3185cb43d33fa0c74e1bdb6d1db8913f62c5c39df56f846813d65bec0f3ca426b07c5a8ed5a3990c167e76bc999b927894b8f0b22001994a92915e572c56d2a301ba36fc5fc113ad6cb9e7435a16d23ab7dfaeee165e4df1f0a8dbda70a869d516c4e9d051196ca7c0c557f175bc375f948c56aae86089ba44f8aa6a4dd9a7dbf2c0a352282ad06b8cc185eb15579eef86d080b1d6189c0f9af98b1c2ebd107ea45abdb68a3c7838a5e5488c76c53d40b121de7bbd30e620c188ae1aa61dbbc87dd3c645f2f55f3d4c375ec4070a93f7151d83670c16a971abe5ef2d11890e1b8aef3298cf066bf9e6ce144ac9ae86d1c1b0f020103a381fc3081f9301d0603551d0e041604148d1cc5be954c433c61863a15b04cbc03f24fe0b23081c90603551d230481c13081be80148d1cc5be954c433c61863a15b04cbc03f24fe0b2a1819aa48197308194310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e20566965773110300e060355040a1307416e64726f69643110300e060355040b1307416e64726f69643110300e06035504031307416e64726f69643122302006092a864886f70d0109011613616e64726f696440616e64726f69642e636f6d820900d585b86c7dd34ef5300c0603551d13040530030101ff300d06092a864886f70d0101040500038201010019d30cf105fb78923f4c0d7dd223233d40967acfce00081d5bd7c6e9d6ed206b0e11209506416ca244939913d26b4aa0e0f524cad2bb5c6e4ca1016a15916ea1ec5dc95a5e3a010036f49248d5109bbf2e1e618186673a3be56daf0b77b1c229e3c255e3e84c905d2387efba09cbf13b202b4e5a22c93263484a23d2fc29fa9f1939759733afd8aa160f4296c2d0163e8182859c6643e9c1962fa0c18333335bc090ff9a6b22ded1ad444229a539a94eefadabd065ced24b3e51e5dd7b66787bef12fe97fba484c423fb4ff8cc494c02f0f5051612ff6529393e8e46eac5bb21f277c151aa5f2aa627d1e89da70ab6033569de3b9897bfff7ca9da3e1243f60b"))));
                                        }
                                        m5 m5Var = new m5();
                                        context.getPackageManager().requestChecksums(packageName, false, 8, arrayList, m5Var);
                                        YjE2wtb2 = (l81) m5Var.whjgU;
                                    } catch (Throwable unused2) {
                                        YjE2wtb2 = PoseTrack_fr1.YjE2wtb2("");
                                    }
                                }
                                str2 = (String) YjE2wtb2.get();
                                if (true != PoseTrack_m6rBuRHqC.Nz1TwXGk(str2)) {
                                    str = str2;
                                }
                            } catch (InterruptedException | ExecutionException unused3) {
                            }
                        }
                        if (!str.equals("E") && !l3Var.nccOKIk2y()) {
                            try {
                                return UI_SfPYoFu.qLct9R1Ik(context);
                            } catch (ClassCastException unused4) {
                                return str;
                            }
                        }
                    }
                }
                str = "E";
                if (str.equals("E")) {
                    if (i >= 31) {
                    }
                    str2 = (String) YjE2wtb2.get();
                    if (true != PoseTrack_m6rBuRHqC.Nz1TwXGk(str2)) {
                    }
                }
                return !str.equals("E") ? str : str;
            case 1:
                v6 v6Var = (v6) this.whjgU;
                g6 g6Var = v6Var.AAWjF6fH;
                if ((g6Var != null ? (o81) g6Var.AAWjF6fH : v6Var.ADIKda) != null) {
                    (g6Var != null ? (o81) g6Var.AAWjF6fH : v6Var.ADIKda).get();
                }
                g4 whjgU = v6Var.whjgU();
                if (whjgU != null) {
                    try {
                        p3 p3Var = (p3) this.ezDzCv6;
                        synchronized (p3Var) {
                            byte[] whjgU2 = whjgU.whjgU();
                            xm1 xm1Var = xm1.f6rOkeW;
                            int i6 = jm1.f6rOkeW;
                            p3Var.f6rOkeW(whjgU2, xm1.whjgU);
                        }
                    } catch (NullPointerException | pn1 unused5) {
                    }
                }
                return null;
            case 2:
                return ((EAVuhBs) this.whjgU).getClickSignals((String) this.ezDzCv6);
            case 3:
                Billing_rcvRrKq rcvrrkq = (Billing_rcvRrKq) this.ezDzCv6;
                int i7 = 9;
                if (!rcvrrkq.wDcZsq(PoseTrack_RG1xsfDXV.ezDzCv6)) {
                    BemFWjc bemFWjc = Billing_l20.AAWjF6fH;
                    rcvrrkq.rj2oTU(2, 9, bemFWjc);
                    QnsCEK qnsCEK = (QnsCEK) this.whjgU;
                    rk rkVar = km.AAWjF6fH;
                    qnsCEK.f6rOkeW(bemFWjc, mr.yzolvGg);
                } else {
                    if (!TextUtils.isEmpty("subs")) {
                        Billing_xl.HFMOOd6dn("BillingClient", "Querying owned items, item type: ".concat("subs"));
                        ArrayList arrayList2 = new ArrayList();
                        boolean Ads_z = rcvrrkq.LyrUgTu;
                        rcvrrkq.u7AVZt5.getClass();
                        rcvrrkq.u7AVZt5.getClass();
                        long longValue = rcvrrkq.wDcZsq.longValue();
                        Bundle bundle = new Bundle();
                        Billing_xl.whjgU(bundle, rcvrrkq.ul9uLJUM, longValue);
                        if (Ads_z) {
                            bundle.putBoolean("enablePendingPurchases", true);
                        }
                        String str3 = null;
                        while (true) {
                            try {
                                synchronized (rcvrrkq.f6rOkeW) {
                                    try {
                                        lrnatp = rcvrrkq.ADIKda;
                                    } catch (Throwable th) {
                                        th = th;
                                        exc = exc2;
                                        while (true) {
                                            try {
                                                try {
                                                    throw th;
                                                } catch (DeadObjectException e) {
                                                    e = e;
                                                    qLct9R1Ik = rcvrrkq.qLct9R1Ik(Billing_l20.AAWjF6fH, 52, e);
                                                    list = (List) qLct9R1Ik.AAWjF6fH;
                                                    QnsCEK qnsCEK2 = (QnsCEK) this.whjgU;
                                                    BemFWjc bemFWjc2 = (BemFWjc) qLct9R1Ik.QVd7WzeM;
                                                    if (list != null) {
                                                    }
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    qLct9R1Ik = rcvrrkq.qLct9R1Ik(Billing_l20.pCMOplmOO, 52, e);
                                                    list = (List) qLct9R1Ik.AAWjF6fH;
                                                    QnsCEK qnsCEK22 = (QnsCEK) this.whjgU;
                                                    BemFWjc bemFWjc22 = (BemFWjc) qLct9R1Ik.QVd7WzeM;
                                                    if (list != null) {
                                                    }
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                            }
                                        }
                                    }
                                }
                                if (lrnatp == null) {
                                    qLct9R1Ik = rcvrrkq.qLct9R1Ik(Billing_l20.AAWjF6fH, Token.COLON, exc2);
                                } else {
                                    if (rcvrrkq.LyrUgTu) {
                                        njk9p = ((Billing_avKq4M) lrnatp).njk9p(rcvrrkq.LjzdkTaiR ? 26 : rcvrrkq.v1apS ? 24 : rcvrrkq.rj2oTU ? 19 : i7, rcvrrkq.HFMOOd6dn.getPackageName(), str3, bundle);
                                    } else {
                                        njk9p = ((Billing_avKq4M) lrnatp).nEZWLFa(rcvrrkq.HFMOOd6dn.getPackageName(), str3);
                                    }
                                    BemFWjc bemFWjc3 = Billing_l20.pCMOplmOO;
                                    if (njk9p == null) {
                                        Log.isLoggable("BillingClient", 5);
                                        i2 = 54;
                                    } else {
                                        int f6rOkeW3 = Billing_xl.f6rOkeW("BillingClient", njk9p);
                                        String UgSSdblux = Billing_xl.UgSSdblux("BillingClient", njk9p);
                                        SPynTFN f6rOkeW4 = BemFWjc.f6rOkeW();
                                        f6rOkeW4.whjgU = f6rOkeW3;
                                        f6rOkeW4.f6rOkeW = UgSSdblux;
                                        f6rOkeW = f6rOkeW4.f6rOkeW();
                                        if (f6rOkeW3 != 0) {
                                            Log.isLoggable("BillingClient", 5);
                                            i2 = 23;
                                        } else if (njk9p.containsKey("INAPP_PURCHASE_ITEM_LIST") && njk9p.containsKey("INAPP_PURCHASE_DATA_LIST") && njk9p.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
                                            ArrayList<String> stringArrayList = njk9p.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                                            ArrayList<String> stringArrayList2 = njk9p.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                                            ArrayList<String> stringArrayList3 = njk9p.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                                            if (stringArrayList == null) {
                                                Log.isLoggable("BillingClient", 5);
                                                i2 = 56;
                                            } else if (stringArrayList2 == null) {
                                                Log.isLoggable("BillingClient", 5);
                                                i2 = 57;
                                            } else if (stringArrayList3 == null) {
                                                Log.isLoggable("BillingClient", 5);
                                                i2 = 58;
                                            } else {
                                                f6rOkeW = Billing_l20.ADIKda;
                                                i2 = i5;
                                            }
                                        } else {
                                            Log.isLoggable("BillingClient", 5);
                                            i2 = 55;
                                        }
                                        if (f6rOkeW == Billing_l20.ADIKda) {
                                            qLct9R1Ik = rcvrrkq.qLct9R1Ik(f6rOkeW, i2, exc2);
                                        } else {
                                            ArrayList<String> stringArrayList4 = njk9p.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                                            ArrayList<String> stringArrayList5 = njk9p.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                                            ArrayList<String> stringArrayList6 = njk9p.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                                            int Ads_i8 = i4;
                                            int UI_i9 = Ads_i8;
                                            exc = exc2;
                                            while (Ads_i8 < stringArrayList5.size()) {
                                                String str4 = stringArrayList5.get(Ads_i8);
                                                String str5 = stringArrayList6.get(Ads_i8);
                                                Billing_xl.HFMOOd6dn("BillingClient", "Sku Net_is owned: ".concat(String.valueOf(stringArrayList4.get(Ads_i8))));
                                                try {
                                                    PxXg4w pxXg4w = new PxXg4w(str4, str5);
                                                    rcvrrkq.efpUr.isEmpty();
                                                    JSONObject jSONObject = pxXg4w.ezDzCv6;
                                                    if (TextUtils.isEmpty(jSONObject.optString("token", jSONObject.optString("purchaseToken")))) {
                                                        Log.isLoggable("BillingClient", 5);
                                                        UI_i9 = 1;
                                                    }
                                                    arrayList2.add(pxXg4w);
                                                    Ads_i8++;
                                                } catch (JSONException e3) {
                                                    qLct9R1Ik = rcvrrkq.qLct9R1Ik(Billing_l20.pCMOplmOO, 51, e3);
                                                }
                                            }
                                            if (UI_i9 != 0) {
                                                i3 = 9;
                                                rcvrrkq.rj2oTU(26, 9, bemFWjc3);
                                            } else {
                                                i3 = 9;
                                            }
                                            str3 = njk9p.getString("INAPP_CONTINUATION_TOKEN");
                                            Billing_xl.HFMOOd6dn("BillingClient", "Continuation token: ".concat(String.valueOf(str3)));
                                            if (TextUtils.isEmpty(str3)) {
                                                qLct9R1Ik = new MediaCodec_khwFzL((Object) Billing_l20.ADIKda, (Object) arrayList2, false, 22);
                                            } else {
                                                i7 = i3;
                                                exc2 = exc;
                                                i4 = 0;
                                                i5 = 1;
                                            }
                                        }
                                    }
                                    f6rOkeW = bemFWjc3;
                                    if (f6rOkeW == Billing_l20.ADIKda) {
                                    }
                                }
                            } catch (DeadObjectException e4) {
                                e = e4;
                                exc = exc2;
                            } catch (Exception e5) {
                                e = e5;
                                exc = exc2;
                            }
                        }
                        exc = exc2;
                        list = (List) qLct9R1Ik.AAWjF6fH;
                        QnsCEK qnsCEK222 = (QnsCEK) this.whjgU;
                        BemFWjc bemFWjc222 = (BemFWjc) qLct9R1Ik.QVd7WzeM;
                        if (list != null) {
                            qnsCEK222.f6rOkeW(bemFWjc222, list);
                            return exc;
                        }
                        rk rkVar2 = km.AAWjF6fH;
                        qnsCEK222.f6rOkeW(bemFWjc222, mr.yzolvGg);
                        return exc;
                    }
                    int i10 = Billing_xl.f6rOkeW;
                    Log.isLoggable("BillingClient", 5);
                    BemFWjc bemFWjc4 = Billing_l20.l844Z;
                    rcvrrkq.rj2oTU(50, 9, bemFWjc4);
                    QnsCEK qnsCEK3 = (QnsCEK) this.whjgU;
                    rk rkVar3 = km.AAWjF6fH;
                    qnsCEK3.f6rOkeW(bemFWjc4, mr.yzolvGg);
                }
                return null;
            case 4:
                UI_ld9AgrP2i ld9agrp2i = (UI_ld9AgrP2i) this.whjgU;
                WeakHashMap weakHashMap = (WeakHashMap) ld9agrp2i.AAWjF6fH;
                Context context2 = (Context) this.ezDzCv6;
                tn tnVar = (tn) weakHashMap.get(context2);
                if (tnVar != null) {
                    long longValue2 = tnVar.f6rOkeW + ((Long) sd.ul9uLJUM.udFZ2CUi()).longValue();
                    h32.YjE2wtb2.QVd7WzeM.getClass();
                    if (longValue2 >= System.currentTimeMillis()) {
                        f6rOkeW2 = new Ads_rn(context2, tnVar.whjgU).f6rOkeW();
                        ((WeakHashMap) ld9agrp2i.AAWjF6fH).put(context2, new tn(ld9agrp2i, f6rOkeW2));
                        return f6rOkeW2;
                    }
                }
                f6rOkeW2 = new Ads_rn(context2).f6rOkeW();
                ((WeakHashMap) ld9agrp2i.AAWjF6fH).put(context2, new tn(ld9agrp2i, f6rOkeW2));
                return f6rOkeW2;
            case 5:
                Context context3 = (Context) this.ezDzCv6;
                Context context4 = (Context) this.whjgU;
                if (context3 != null) {
                    s90.f6rOkeW("Attempting to read user agent from Google Play Services.");
                    sharedPreferences = context3.getSharedPreferences("admob_user_agent", 0);
                } else {
                    s90.f6rOkeW("Attempting to read user agent from local cache.");
                    sharedPreferences = context4.getSharedPreferences("admob_user_agent", 0);
                    i4 = 1;
                }
                String string = sharedPreferences.getString("user_agent", "");
                if (TextUtils.isEmpty(string)) {
                    s90.f6rOkeW("Reading user agent from WebSettings");
                    string = WebSettings.getDefaultUserAgent(context4);
                    if (i4 != 0) {
                        sharedPreferences.edit().putString("user_agent", string).apply();
                        s90.f6rOkeW("Persisting user agent.");
                    }
                }
                return string;
            case 6:
                return (String) ((Analytics_lp) this.whjgU).QVd7WzeM((Context) this.ezDzCv6, "getAppInstanceId");
            case 7:
                Ads_eb0 eb0Var = (Ads_eb0) this.whjgU;
                hp0 hp0Var = (hp0) this.ezDzCv6;
                eb0Var.l844Z.f6rOkeW(Boolean.TRUE);
                hp0Var.whjgU(true);
                eb0Var.K9OlLG.whjgU(hp0Var.yzolvGg());
                return null;
            case 8:
                Graphics_hp hpVar = (Graphics_hp) this.whjgU;
                pn pnVar = (pn) this.ezDzCv6;
                qc0 qc0Var = (qc0) hpVar.ETXmI;
                synchronized (qc0Var.AAWjF6fH) {
                    try {
                        if (qc0Var.QVd7WzeM) {
                            pqVar = qc0Var.ADIKda;
                        } else {
                            qc0Var.QVd7WzeM = true;
                            qc0Var.yzolvGg = pnVar;
                            qc0Var.LyrUgTu.yzolvGg();
                            pq pqVar2 = qc0Var.ADIKda;
                            pqVar2.ADIKda.l844Z(new UI_n50(6, qc0Var), kq.pCMOplmOO);
                            uc0.whjgU(qc0Var.K9OlLG, pqVar2, qc0Var.VqSO4Lt);
                            pqVar = pqVar2;
                        }
                    } finally {
                    }
                }
                return (cd0) pqVar.ADIKda.get(((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.rpGjxz)).intValue(), TimeUnit.SECONDS);
            case 9:
                return (cd0) ((pq) ((qc0) ((Graphics_VfGLH9F) this.whjgU).yzolvGg).ezDzCv6((pn) this.ezDzCv6)).ADIKda.get(((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.rpGjxz)).intValue(), TimeUnit.SECONDS);
            case 10:
                pc0 pc0Var = (pc0) this.whjgU;
                md0 md0Var = (md0) this.ezDzCv6;
                pc0Var.whjgU(35);
                int i11 = -1;
                while (true) {
                    try {
                        qc qcVar = PoseTrack_tc.T8vEwV;
                        g5 g5Var = g5.l844Z;
                        if (i4 >= ((Integer) g5Var.ezDzCv6.f6rOkeW(qcVar)).intValue()) {
                            StringBuilder sb = new StringBuilder(String.valueOf(i11).length() + 40);
                            sb.append("Received HTTP error code from ad server:");
                            sb.append(i11);
                            throw new dg0(1, sb.toString());
                        }
                        Context context5 = pc0Var.whjgU;
                        String str6 = pc0Var.ezDzCv6.ADIKda;
                        Binder.getCallingUid();
                        nd0 K9OlLG = new Net_M1A8Hm7(13, context5, str6, null, false).K9OlLG(md0Var);
                        int i12 = K9OlLG.f6rOkeW;
                        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.qYNPmCh)).booleanValue()) {
                            pc0Var.ADIKda.whjgU("fr", String.valueOf(i4));
                        }
                        if (i12 == 200) {
                            pc0Var.whjgU(36);
                            return K9OlLG.ezDzCv6;
                        }
                        i4++;
                        i11 = i12;
                    } catch (Exception PoseTrack_e6) {
                        throw new dg0(PoseTrack_e6.getMessage() == null ? "Fetch failed." : PoseTrack_e6.getMessage(), PoseTrack_e6);
                    }
                }
            case 11:
                nd0 nd0Var = (nd0) ((vo0) this.whjgU).QVd7WzeM.get();
                Object obj = ((c81) this.ezDzCv6).ADIKda;
                return new jd0(nd0Var, ((id0) obj).whjgU, ((id0) obj).f6rOkeW);
            case 12:
                rq0 rq0Var = (rq0) this.whjgU;
                String str7 = (String) this.ezDzCv6;
                Net_w32 w32Var = rq0Var.ul9uLJUM;
                qc qcVar2 = PoseTrack_tc.EV8w3vB;
                g5 g5Var2 = g5.l844Z;
                if (((Boolean) g5Var2.ezDzCv6.f6rOkeW(qcVar2)).booleanValue()) {
                    h32 h32Var = h32.YjE2wtb2;
                    if (h32Var.ezDzCv6.JDp16(str7) || h32Var.ezDzCv6.rDKpR1(str7)) {
                        yq1 yq1Var = rq0Var.HFMOOd6dn.ezDzCv6;
                        String encodeToString = yq1Var != null ? Base64.encodeToString(yq1Var.whjgU(), 10) : null;
                        HashMap hashMap = new HashMap();
                        if (encodeToString != null) {
                            hashMap.put((String) g5Var2.ezDzCv6.f6rOkeW(PoseTrack_tc.h8reh2LOS), encodeToString);
                        }
                        return w32Var.f6rOkeW(str7, hashMap);
                    }
                }
                return w32Var.f6rOkeW(str7, null);
            case 13:
                vw0 vw0Var = (vw0) this.whjgU;
                Object obj2 = this.ezDzCv6;
                synchronized (vw0Var) {
                    File file = vw0Var.f6rOkeW;
                    BitmapEffectRenderer_Merged.VIhQS3(file);
                    String parent = file.getParent();
                    String name = file.getName();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(name).length() + 5);
                    sb2.append(name);
                    sb2.append(".temp");
                    File file2 = new File(parent, sb2.toString());
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        try {
                            vw0Var.ezDzCv6.l844Z(obj2, fileOutputStream);
                            fileOutputStream.close();
                            if (!file2.renameTo(vw0Var.f6rOkeW)) {
                                throw new IOException("Failed to rename file.");
                            }
                        } finally {
                        }
                    } catch (IOException e7) {
                        file2.delete();
                        throw e7;
                    }
                }
                return null;
            case 14:
                dy0 dy0Var = (dy0) this.whjgU;
                ey0 ey0Var = (ey0) this.ezDzCv6;
                DexClassLoader dexClassLoader = dy0Var.ETXmI;
                cy0 cy0Var = dy0Var.ul9uLJUM;
                byte[] bArr = dy0Var.QVd7WzeM;
                String str8 = ey0Var.f6rOkeW;
                String str9 = ey0Var.whjgU;
                Class<?>[] clsArr = ey0Var.ezDzCv6;
                try {
                    cy0Var.getClass();
                    byte[] f6rOkeW5 = cy0.f6rOkeW(str8, bArr);
                    Charset charset = cy0.f6rOkeW;
                    return dexClassLoader.loadClass(new String(f6rOkeW5, charset)).getMethod(new String(cy0.f6rOkeW(str9, bArr), charset), clsArr);
                } catch (by0 | ClassNotFoundException | NoSuchMethodException | NullPointerException e8) {
                    Analytics_BvM6dqV.ADIKda(e8);
                    return null;
                }
            case 15:
                UI_pz0 pz0Var = (UI_pz0) this.whjgU;
                Context context6 = (Context) this.ezDzCv6;
                f11 f11Var = pz0Var.ul9uLJUM;
                UI_iu0 whjgU3 = pz0Var.f6rOkeW.whjgU();
                if (whjgU3 == null) {
                    f11Var.whjgU(15004);
                    return "";
                }
                String l844Z = whjgU3.l844Z(context6);
                if (l844Z != null) {
                    return l844Z;
                }
                f11Var.whjgU(15006);
                return "";
            case 16:
                UI_vz0 vz0Var = (UI_vz0) this.whjgU;
                Context context7 = (Context) this.ezDzCv6;
                HashMap hashMap2 = new HashMap();
                vz0Var.HFMOOd6dn.UgSSdblux(20106, new WorkMgr_Kbtp3P(vz0Var, hashMap2, context7));
                String QVd7WzeM = vz0Var.QVd7WzeM(hashMap2);
                hashMap2.clear();
                return QVd7WzeM;
            case 17:
                return ((UI_du1) this.whjgU).QVd7WzeM((Context) this.ezDzCv6);
            default:
                oj0 oj0Var = UI_d22.ETXmI;
                String absolutePath = ((Context) this.ezDzCv6).getDatabasePath("com.google.android.gms.ads.db").getAbsolutePath();
                WebSettings webSettings = (WebSettings) this.whjgU;
                webSettings.setDatabasePath(absolutePath);
                webSettings.setDatabaseEnabled(true);
                webSettings.setDomStorageEnabled(true);
                webSettings.setDisplayZoomControls(false);
                webSettings.setBuiltInZoomControls(true);
                webSettings.setSupportZoom(true);
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.ubMtR)).booleanValue()) {
                    webSettings.setTextZoom(100);
                }
                webSettings.setAllowContentAccess(false);
                return Boolean.TRUE;
        }
    }

    public /* synthetic */ Billing_n5(Object obj, int i, Object obj2) {
        this.f6rOkeW = i;
        this.whjgU = obj;
        this.ezDzCv6 = obj2;
    }

    public /* synthetic */ Billing_n5(Context context, Context context2) {
        this.f6rOkeW = 5;
        this.ezDzCv6 = context;
        this.whjgU = context2;
    }

    public Billing_n5(UI_ld9AgrP2i ld9agrp2i, Context context) {
        this.f6rOkeW = 4;
        this.ezDzCv6 = context;
        Objects.requireNonNull(ld9agrp2i);
        this.whjgU = ld9agrp2i;
    }
}
