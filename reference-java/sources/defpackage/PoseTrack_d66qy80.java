package defpackage;

import android.content.ClipData;
import android.os.Parcel;
import android.text.Annotation;
import android.text.Spanned;
import android.util.Base64;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class PoseTrack_d66qy80 extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ FfwSpBk QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ PoseTrack_d66qy80(FfwSpBk ffwSpBk, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.QVd7WzeM = ffwSpBk;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        FfwSpBk ffwSpBk = this.QVd7WzeM;
        switch (i) {
            case 0:
                return new PoseTrack_d66qy80(ffwSpBk, skjdi, 0);
            default:
                return new PoseTrack_d66qy80(ffwSpBk, skjdi, 1);
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        umLoksz umloksz = (umLoksz) obj;
        Skjdi skjdi = (Skjdi) obj2;
        switch (i) {
        }
        return ((PoseTrack_d66qy80) create(umloksz, skjdi)).invokeSuspend(rHta768t);
    }

    /* JADX WARN: Code restructure failed: missing block: B:140:0x0172, code lost:
    
        r51 = r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0217  */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object hlw7qcz;
        g6ImBxL5 g6imbxl5;
        Object obj2;
        CharSequence text;
        int i;
        Spanned spanned;
        Annotation[] annotationArr;
        Parcel parcel;
        long j;
        int i2;
        long j2;
        long j3;
        Zmx3Uz2p zmx3Uz2p;
        int i3 = this.ADIKda;
        g6ImBxL5 g6imbxl52 = g6ImBxL5.ADIKda;
        cHVQD chvqd = cHVQD.ADIKda;
        FfwSpBk ffwSpBk = this.QVd7WzeM;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i3) {
            case 0:
                int i4 = this.AAWjF6fH;
                if (i4 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    if (!daAp3zg.ezDzCv6(ffwSpBk.yzolvGg().whjgU)) {
                        MIeAzqgv mIeAzqgv = ffwSpBk.HFMOOd6dn;
                        if (mIeAzqgv != null) {
                            hLW7qcz NypfFTf = EffectDef_uz.NypfFTf(PoseTrack_fr1.ul9uLJUM(ffwSpBk.yzolvGg()));
                            this.AAWjF6fH = 1;
                            ((lxCMWw) mIeAzqgv).f6rOkeW(NypfFTf);
                            if (rHta768t == chvqd) {
                                return chvqd;
                            }
                        }
                    }
                    return rHta768t;
                }
                if (i4 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                Zmx3Uz2p UgSSdblux = PoseTrack_fr1.UgSSdblux(ffwSpBk.yzolvGg(), ffwSpBk.yzolvGg().f6rOkeW.AAWjF6fH.length());
                Zmx3Uz2p l844Z = PoseTrack_fr1.l844Z(ffwSpBk.yzolvGg(), ffwSpBk.yzolvGg().f6rOkeW.AAWjF6fH.length());
                bRz34 brz34 = new bRz34(UgSSdblux);
                brz34.f6rOkeW(l844Z);
                Zmx3Uz2p l844Z2 = brz34.l844Z();
                int UgSSdblux2 = daAp3zg.UgSSdblux(ffwSpBk.yzolvGg().whjgU);
                TYxuuP l844Z3 = FfwSpBk.l844Z(l844Z2, PoseTrack_ATPsxy9L.HFMOOd6dn(UgSSdblux2, UgSSdblux2));
                ffwSpBk.ezDzCv6.invoke(l844Z3);
                ffwSpBk.v1apS = new daAp3zg(l844Z3.whjgU);
                ffwSpBk.K9OlLG(g6imbxl52);
                ffwSpBk.f6rOkeW.l844Z = true;
                return rHta768t;
            default:
                int i5 = this.AAWjF6fH;
                if (i5 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    MIeAzqgv mIeAzqgv2 = ffwSpBk.HFMOOd6dn;
                    if (mIeAzqgv2 != null) {
                        this.AAWjF6fH = 1;
                        ClipData primaryClip = ((lxCMWw) mIeAzqgv2).f6rOkeW.f6rOkeW.getPrimaryClip();
                        hlw7qcz = primaryClip != null ? new hLW7qcz(primaryClip) : null;
                        if (hlw7qcz == chvqd) {
                            return chvqd;
                        }
                    }
                    return rHta768t;
                }
                if (i5 != 1) {
                    if (i5 != 2) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    obj2 = obj;
                    g6imbxl5 = g6imbxl52;
                    zmx3Uz2p = (Zmx3Uz2p) obj2;
                    if (zmx3Uz2p != null) {
                        bRz34 brz342 = new bRz34(PoseTrack_fr1.UgSSdblux(ffwSpBk.yzolvGg(), ffwSpBk.yzolvGg().f6rOkeW.AAWjF6fH.length()));
                        brz342.f6rOkeW(zmx3Uz2p);
                        Zmx3Uz2p l844Z4 = brz342.l844Z();
                        Zmx3Uz2p l844Z5 = PoseTrack_fr1.l844Z(ffwSpBk.yzolvGg(), ffwSpBk.yzolvGg().f6rOkeW.AAWjF6fH.length());
                        bRz34 brz343 = new bRz34(l844Z4);
                        brz343.f6rOkeW(l844Z5);
                        Zmx3Uz2p l844Z6 = brz343.l844Z();
                        int length = zmx3Uz2p.AAWjF6fH.length() + daAp3zg.UgSSdblux(ffwSpBk.yzolvGg().whjgU);
                        TYxuuP l844Z7 = FfwSpBk.l844Z(l844Z6, PoseTrack_ATPsxy9L.HFMOOd6dn(length, length));
                        ffwSpBk.ezDzCv6.invoke(l844Z7);
                        ffwSpBk.v1apS = new daAp3zg(l844Z7.whjgU);
                        ffwSpBk.K9OlLG(g6imbxl5);
                        ffwSpBk.f6rOkeW.l844Z = true;
                    }
                    return rHta768t;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                hlw7qcz = obj;
                hLW7qcz hlw7qcz2 = (hLW7qcz) hlw7qcz;
                if (hlw7qcz2 != null) {
                    this.AAWjF6fH = 2;
                    int i6 = 0;
                    ClipData.Item itemAt = hlw7qcz2.f6rOkeW.getItemAt(0);
                    if (itemAt == null || (text = itemAt.getText()) == null) {
                        g6imbxl5 = g6imbxl52;
                        obj2 = null;
                    } else if (text instanceof Spanned) {
                        Spanned spanned2 = (Spanned) text;
                        Annotation[] annotationArr2 = (Annotation[]) spanned2.getSpans(0, spanned2.length(), Annotation.class);
                        ArrayList arrayList = new ArrayList();
                        annotationArr2.getClass();
                        int length2 = annotationArr2.length - 1;
                        if (length2 >= 0) {
                            int i7 = 0;
                            while (true) {
                                Annotation annotation = annotationArr2[i7];
                                if (EffectDef_kpF3wsvz.efpUr(annotation.getKey(), "androidx.compose.text.SpanStyle")) {
                                    int spanStart = spanned2.getSpanStart(annotation);
                                    int spanEnd = spanned2.getSpanEnd(annotation);
                                    String value = annotation.getValue();
                                    Parcel obtain = Parcel.obtain();
                                    byte[] decode = Base64.decode(value, i6);
                                    obtain.unmarshall(decode, i6, decode.length);
                                    obtain.setDataPosition(i6);
                                    long j4 = FLGa5.yzolvGg;
                                    long j5 = j4;
                                    long j6 = zqRE0.ezDzCv6;
                                    long j7 = j6;
                                    ZSYDwg6 zSYDwg6 = null;
                                    guTeYB guteyb = null;
                                    WBBd5wyS wBBd5wyS = null;
                                    String str = null;
                                    eCyatNGFH ecyatngfh = null;
                                    ecOudK ecoudk = null;
                                    YTBtfvRE4 yTBtfvRE4 = null;
                                    PjpjxCns pjpjxCns = null;
                                    while (true) {
                                        if (obtain.dataAvail() > 1) {
                                            byte readByte = obtain.readByte();
                                            i = i6;
                                            if (readByte != 1) {
                                                g6imbxl5 = g6imbxl52;
                                                if (readByte != 2) {
                                                    parcel = obtain;
                                                    annotationArr = annotationArr2;
                                                    if (readByte == 3) {
                                                        if (parcel.dataAvail() < 4) {
                                                            break;
                                                        } else {
                                                            zSYDwg6 = new ZSYDwg6(parcel.readInt());
                                                            g6imbxl52 = g6imbxl5;
                                                            obtain = parcel;
                                                            annotationArr2 = annotationArr;
                                                        }
                                                    } else if (readByte == 4) {
                                                        if (parcel.dataAvail() < 1) {
                                                            break;
                                                        } else {
                                                            byte readByte2 = parcel.readByte();
                                                            guTeYB guteyb2 = new guTeYB((readByte2 != 0 && readByte2 == 1) ? 1 : i);
                                                            i6 = i;
                                                            guteyb = guteyb2;
                                                            g6imbxl52 = g6imbxl5;
                                                            obtain = parcel;
                                                            annotationArr2 = annotationArr;
                                                        }
                                                    } else if (readByte == 5) {
                                                        if (parcel.dataAvail() < 1) {
                                                            break;
                                                        } else {
                                                            byte readByte3 = parcel.readByte();
                                                            if (readByte3 != 0) {
                                                                if (readByte3 == 1) {
                                                                    i2 = 65535;
                                                                } else if (readByte3 == 3) {
                                                                    i2 = 2;
                                                                } else if (readByte3 == 2) {
                                                                    i2 = 1;
                                                                }
                                                                WBBd5wyS wBBd5wyS2 = new WBBd5wyS(i2);
                                                                i6 = i;
                                                                wBBd5wyS = wBBd5wyS2;
                                                                g6imbxl52 = g6imbxl5;
                                                                obtain = parcel;
                                                                annotationArr2 = annotationArr;
                                                            }
                                                            i2 = i;
                                                            WBBd5wyS wBBd5wyS22 = new WBBd5wyS(i2);
                                                            i6 = i;
                                                            wBBd5wyS = wBBd5wyS22;
                                                            g6imbxl52 = g6imbxl5;
                                                            obtain = parcel;
                                                            annotationArr2 = annotationArr;
                                                        }
                                                    } else if (readByte == 6) {
                                                        str = parcel.readString();
                                                        i6 = i;
                                                        g6imbxl52 = g6imbxl5;
                                                        obtain = parcel;
                                                        annotationArr2 = annotationArr;
                                                    } else {
                                                        if (readByte != 7) {
                                                            spanned = spanned2;
                                                            if (readByte == 8) {
                                                                if (parcel.dataAvail() >= 4) {
                                                                    i6 = i;
                                                                    spanned2 = spanned;
                                                                    ecyatngfh = new eCyatNGFH(parcel.readFloat());
                                                                    g6imbxl52 = g6imbxl5;
                                                                    obtain = parcel;
                                                                    annotationArr2 = annotationArr;
                                                                }
                                                            } else if (readByte != 9) {
                                                                if (readByte == 10) {
                                                                    if (parcel.dataAvail() >= 8) {
                                                                        int Ads_i8 = FLGa5.LyrUgTu;
                                                                        long readLong = parcel.readLong();
                                                                        long j8 = readLong & 63;
                                                                        if (j8 >= 16) {
                                                                            readLong = (readLong & (-64)) | (j8 + 1);
                                                                        }
                                                                        j5 = readLong;
                                                                    }
                                                                } else if (readByte == 11) {
                                                                    if (parcel.dataAvail() >= 4) {
                                                                        int readInt = parcel.readInt();
                                                                        int UI_i9 = (readInt & 2) != 0 ? 1 : i;
                                                                        int i10 = (readInt & 1) != 0 ? 1 : i;
                                                                        YTBtfvRE4 yTBtfvRE42 = YTBtfvRE4.ul9uLJUM;
                                                                        YTBtfvRE4 yTBtfvRE43 = YTBtfvRE4.ezDzCv6;
                                                                        if (UI_i9 == 0 || i10 == 0) {
                                                                            yTBtfvRE4 = UI_i9 != 0 ? yTBtfvRE42 : i10 != 0 ? yTBtfvRE43 : YTBtfvRE4.whjgU;
                                                                        } else {
                                                                            List w1oFEcp8 = oq9Xze3p.w1oFEcp8(yTBtfvRE42, yTBtfvRE43);
                                                                            Integer valueOf = Integer.valueOf(i);
                                                                            int size = w1oFEcp8.size();
                                                                            for (int i11 = i; i11 < size; i11++) {
                                                                                valueOf = Integer.valueOf(valueOf.intValue() | ((YTBtfvRE4) w1oFEcp8.get(i11)).f6rOkeW);
                                                                            }
                                                                            yTBtfvRE4 = new YTBtfvRE4(valueOf.intValue());
                                                                        }
                                                                    }
                                                                } else if (readByte == 12) {
                                                                    if (parcel.dataAvail() >= 20) {
                                                                        int i12 = FLGa5.LyrUgTu;
                                                                        long readLong2 = parcel.readLong();
                                                                        long j9 = readLong2 & 63;
                                                                        if (j9 >= 16) {
                                                                            readLong2 = (readLong2 & (-64)) | (j9 + 1);
                                                                        }
                                                                        long j10 = readLong2;
                                                                        i6 = i;
                                                                        spanned2 = spanned;
                                                                        g6imbxl52 = g6imbxl5;
                                                                        obtain = parcel;
                                                                        pjpjxCns = new PjpjxCns(parcel.readFloat(), j10, (Float.floatToRawIntBits(parcel.readFloat()) << 32) | (Float.floatToRawIntBits(parcel.readFloat()) & 4294967295L));
                                                                        annotationArr2 = annotationArr;
                                                                    }
                                                                }
                                                                zmx3Uz2p = (Zmx3Uz2p) obj2;
                                                                if (zmx3Uz2p != null) {
                                                                }
                                                            } else if (parcel.dataAvail() >= 8) {
                                                                spanned2 = spanned;
                                                                ecoudk = new ecOudK(parcel.readFloat(), parcel.readFloat());
                                                                g6imbxl52 = g6imbxl5;
                                                                obtain = parcel;
                                                                annotationArr2 = annotationArr;
                                                            }
                                                        } else if (parcel.dataAvail() < 5) {
                                                            break;
                                                        } else {
                                                            byte readByte4 = parcel.readByte();
                                                            if (readByte4 == 1) {
                                                                spanned = spanned2;
                                                                j3 = 4294967296L;
                                                            } else if (readByte4 == 2) {
                                                                spanned = spanned2;
                                                                j3 = 8589934592L;
                                                            } else {
                                                                spanned = spanned2;
                                                                j2 = 0;
                                                                j3 = 0;
                                                                j7 = !w7oyHK.f6rOkeW(j3, j2) ? zqRE0.ezDzCv6 : EffectDef_swMCD5Wa.efpUr(j3, parcel.readFloat());
                                                            }
                                                            j2 = 0;
                                                            j7 = !w7oyHK.f6rOkeW(j3, j2) ? zqRE0.ezDzCv6 : EffectDef_swMCD5Wa.efpUr(j3, parcel.readFloat());
                                                        }
                                                        i6 = i;
                                                        spanned2 = spanned;
                                                        g6imbxl52 = g6imbxl5;
                                                        obtain = parcel;
                                                        annotationArr2 = annotationArr;
                                                    }
                                                } else if (obtain.dataAvail() < 5) {
                                                    annotationArr = annotationArr2;
                                                    break;
                                                } else {
                                                    byte readByte5 = obtain.readByte();
                                                    if (readByte5 == 1) {
                                                        parcel = obtain;
                                                        annotationArr = annotationArr2;
                                                        j = 4294967296L;
                                                    } else if (readByte5 == 2) {
                                                        parcel = obtain;
                                                        annotationArr = annotationArr2;
                                                        j = 8589934592L;
                                                    } else {
                                                        parcel = obtain;
                                                        annotationArr = annotationArr2;
                                                        j = 0;
                                                    }
                                                    j6 = w7oyHK.f6rOkeW(j, 0L) ? zqRE0.ezDzCv6 : EffectDef_swMCD5Wa.efpUr(j, parcel.readFloat());
                                                    i6 = i;
                                                    g6imbxl52 = g6imbxl5;
                                                    obtain = parcel;
                                                    annotationArr2 = annotationArr;
                                                }
                                            } else if (obtain.dataAvail() >= 8) {
                                                int i13 = FLGa5.LyrUgTu;
                                                long readLong3 = obtain.readLong();
                                                long j11 = readLong3 & 63;
                                                j4 = j11 < 16 ? readLong3 : (readLong3 & (-64)) | (j11 + 1);
                                            }
                                            i6 = i;
                                        } else {
                                            i = i6;
                                        }
                                    }
                                    g6imbxl5 = g6imbxl52;
                                    spanned = spanned2;
                                    annotationArr = annotationArr2;
                                    arrayList.add(new EMVySC3(new lgwbZ1J(j4, j6, zSYDwg6, guteyb, wBBd5wyS, (lCFmWy0v) null, str, j7, ecyatngfh, ecoudk, (A92Mc) null, j5, yTBtfvRE4, pjpjxCns, 49152), spanStart, spanEnd));
                                } else {
                                    i = i6;
                                    g6imbxl5 = g6imbxl52;
                                    spanned = spanned2;
                                    annotationArr = annotationArr2;
                                }
                                if (i7 != length2) {
                                    i7++;
                                    i6 = i;
                                    spanned2 = spanned;
                                    g6imbxl52 = g6imbxl5;
                                    annotationArr2 = annotationArr;
                                }
                            }
                        } else {
                            g6imbxl5 = g6imbxl52;
                        }
                        obj2 = new Zmx3Uz2p(text.toString(), arrayList);
                    } else {
                        obj2 = new Zmx3Uz2p(text.toString());
                        g6imbxl5 = g6imbxl52;
                    }
                    if (obj2 == chvqd) {
                        return chvqd;
                    }
                    zmx3Uz2p = (Zmx3Uz2p) obj2;
                    if (zmx3Uz2p != null) {
                    }
                }
                return rHta768t;
        }
    }
}
