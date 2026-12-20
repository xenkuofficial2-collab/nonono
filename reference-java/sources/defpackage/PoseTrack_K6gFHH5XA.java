package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Parcel;
import android.text.Annotation;
import android.text.SpannableString;
import android.text.Spanned;
import android.util.Base64;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class PoseTrack_K6gFHH5XA implements eJq77r6rn {
    public final ClipboardManager f6rOkeW;

    public PoseTrack_K6gFHH5XA(Context context) {
        Object systemService = context.getSystemService("clipboard");
        systemService.getClass();
        this.f6rOkeW = (ClipboardManager) systemService;
    }

    public final Zmx3Uz2p f6rOkeW() {
        int i;
        Spanned spanned;
        ClipData primaryClip = this.f6rOkeW.getPrimaryClip();
        if (primaryClip == null || primaryClip.getItemCount() <= 0) {
            return null;
        }
        int i2 = 0;
        ClipData.Item itemAt = primaryClip.getItemAt(0);
        CharSequence text = itemAt != null ? itemAt.getText() : null;
        if (text == null) {
            return null;
        }
        if (!(text instanceof Spanned)) {
            return new Zmx3Uz2p(text.toString());
        }
        Spanned spanned2 = (Spanned) text;
        Annotation[] annotationArr = (Annotation[]) spanned2.getSpans(0, spanned2.length(), Annotation.class);
        ArrayList arrayList = new ArrayList();
        annotationArr.getClass();
        int length = annotationArr.length - 1;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                Annotation annotation = annotationArr[i3];
                if (EffectDef_kpF3wsvz.efpUr(annotation.getKey(), "androidx.compose.text.SpanStyle")) {
                    int spanStart = spanned2.getSpanStart(annotation);
                    int spanEnd = spanned2.getSpanEnd(annotation);
                    String value = annotation.getValue();
                    Parcel obtain = Parcel.obtain();
                    byte[] decode = Base64.decode(value, i2);
                    obtain.unmarshall(decode, i2, decode.length);
                    obtain.setDataPosition(i2);
                    long j = FLGa5.yzolvGg;
                    long j2 = j;
                    long j3 = zqRE0.ezDzCv6;
                    long j4 = j3;
                    ZSYDwg6 zSYDwg6 = null;
                    guTeYB guteyb = null;
                    WBBd5wyS wBBd5wyS = null;
                    String str = null;
                    eCyatNGFH ecyatngfh = null;
                    ecOudK ecoudk = null;
                    YTBtfvRE4 yTBtfvRE4 = null;
                    PjpjxCns pjpjxCns = null;
                    while (true) {
                        if (obtain.dataAvail() <= 1) {
                            i = i2;
                            spanned = spanned2;
                            break;
                        }
                        byte readByte = obtain.readByte();
                        if (readByte != 1) {
                            i = i2;
                            spanned = spanned2;
                            int i4 = 2;
                            if (readByte == 2) {
                                if (obtain.dataAvail() < 5) {
                                    break;
                                }
                                byte readByte2 = obtain.readByte();
                                long j5 = readByte2 == 1 ? 4294967296L : readByte2 == 2 ? 8589934592L : 0L;
                                j3 = w7oyHK.f6rOkeW(j5, 0L) ? zqRE0.ezDzCv6 : EffectDef_swMCD5Wa.efpUr(j5, obtain.readFloat());
                                i2 = i;
                                spanned2 = spanned;
                            } else if (readByte == 3) {
                                if (obtain.dataAvail() < 4) {
                                    break;
                                }
                                zSYDwg6 = new ZSYDwg6(obtain.readInt());
                                i2 = i;
                                spanned2 = spanned;
                            } else if (readByte == 4) {
                                if (obtain.dataAvail() < 1) {
                                    break;
                                }
                                byte readByte3 = obtain.readByte();
                                guteyb = new guTeYB((readByte3 != 0 && readByte3 == 1) ? 1 : i);
                                i2 = i;
                                spanned2 = spanned;
                            } else if (readByte != 5) {
                                if (readByte == 6) {
                                    str = obtain.readString();
                                } else if (readByte == 7) {
                                    if (obtain.dataAvail() < 5) {
                                        break;
                                    }
                                    byte readByte4 = obtain.readByte();
                                    long j6 = readByte4 == 1 ? 4294967296L : readByte4 == 2 ? 8589934592L : 0L;
                                    j4 = w7oyHK.f6rOkeW(j6, 0L) ? zqRE0.ezDzCv6 : EffectDef_swMCD5Wa.efpUr(j6, obtain.readFloat());
                                } else if (readByte == 8) {
                                    if (obtain.dataAvail() < 4) {
                                        break;
                                    }
                                    ecyatngfh = new eCyatNGFH(obtain.readFloat());
                                } else if (readByte == 9) {
                                    if (obtain.dataAvail() < 8) {
                                        break;
                                    }
                                    ecoudk = new ecOudK(obtain.readFloat(), obtain.readFloat());
                                } else if (readByte == 10) {
                                    if (obtain.dataAvail() < 8) {
                                        break;
                                    }
                                    int i5 = FLGa5.LyrUgTu;
                                    long readLong = obtain.readLong();
                                    long j7 = readLong & 63;
                                    if (j7 >= 16) {
                                        readLong = (readLong & (-64)) | (j7 + 1);
                                    }
                                    j2 = readLong;
                                } else if (readByte == 11) {
                                    if (obtain.dataAvail() < 4) {
                                        break;
                                    }
                                    int readInt = obtain.readInt();
                                    int i6 = (readInt & 2) != 0 ? 1 : i;
                                    int i7 = (readInt & 1) != 0 ? 1 : i;
                                    YTBtfvRE4 yTBtfvRE42 = YTBtfvRE4.ul9uLJUM;
                                    YTBtfvRE4 yTBtfvRE43 = YTBtfvRE4.ezDzCv6;
                                    if (i6 == 0 || i7 == 0) {
                                        yTBtfvRE4 = i6 != 0 ? yTBtfvRE42 : i7 != 0 ? yTBtfvRE43 : YTBtfvRE4.whjgU;
                                    } else {
                                        List w1oFEcp8 = oq9Xze3p.w1oFEcp8(yTBtfvRE42, yTBtfvRE43);
                                        Integer valueOf = Integer.valueOf(i);
                                        int size = w1oFEcp8.size();
                                        for (int Ads_i8 = i; Ads_i8 < size; Ads_i8++) {
                                            valueOf = Integer.valueOf(valueOf.intValue() | ((YTBtfvRE4) w1oFEcp8.get(Ads_i8)).f6rOkeW);
                                        }
                                        yTBtfvRE4 = new YTBtfvRE4(valueOf.intValue());
                                    }
                                } else if (readByte == 12) {
                                    if (obtain.dataAvail() < 20) {
                                        break;
                                    }
                                    int UI_i9 = FLGa5.LyrUgTu;
                                    long readLong2 = obtain.readLong();
                                    long j8 = readLong2 & 63;
                                    if (j8 >= 16) {
                                        readLong2 = (readLong2 & (-64)) | (j8 + 1);
                                    }
                                    i2 = i;
                                    spanned2 = spanned;
                                    pjpjxCns = new PjpjxCns(obtain.readFloat(), readLong2, (Float.floatToRawIntBits(obtain.readFloat()) << 32) | (Float.floatToRawIntBits(obtain.readFloat()) & 4294967295L));
                                }
                                i2 = i;
                                spanned2 = spanned;
                            } else {
                                if (obtain.dataAvail() < 1) {
                                    break;
                                }
                                byte readByte5 = obtain.readByte();
                                if (readByte5 != 0) {
                                    if (readByte5 == 1) {
                                        i4 = 65535;
                                    } else if (readByte5 != 3) {
                                        if (readByte5 == 2) {
                                            i4 = 1;
                                        }
                                    }
                                    wBBd5wyS = new WBBd5wyS(i4);
                                    i2 = i;
                                    spanned2 = spanned;
                                }
                                i4 = i;
                                wBBd5wyS = new WBBd5wyS(i4);
                                i2 = i;
                                spanned2 = spanned;
                            }
                        } else {
                            if (obtain.dataAvail() < 8) {
                                i = i2;
                                spanned = spanned2;
                                break;
                            }
                            int i10 = FLGa5.LyrUgTu;
                            long readLong3 = obtain.readLong();
                            long j9 = readLong3 & 63;
                            j = j9 < 16 ? readLong3 : (readLong3 & (-64)) | (j9 + 1);
                        }
                    }
                    arrayList.add(new EMVySC3(new lgwbZ1J(j, j3, zSYDwg6, guteyb, wBBd5wyS, (lCFmWy0v) null, str, j4, ecyatngfh, ecoudk, (A92Mc) null, j2, yTBtfvRE4, pjpjxCns, 49152), spanStart, spanEnd));
                } else {
                    i = i2;
                    spanned = spanned2;
                }
                if (i3 == length) {
                    break;
                }
                i3++;
                i2 = i;
                spanned2 = spanned;
            }
        }
        return new Zmx3Uz2p(text.toString(), arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void whjgU(Zmx3Uz2p zmx3Uz2p) {
        List list;
        char c;
        List list2 = zmx3Uz2p.QVd7WzeM;
        List list3 = iSrlW8ZYG.ADIKda;
        List list4 = list2 == null ? list3 : list2;
        String str = zmx3Uz2p.AAWjF6fH;
        if (!list4.isEmpty()) {
            SpannableString spannableString = new SpannableString(str);
            g6 g6Var = new g6(8, false);
            g6Var.AAWjF6fH = Parcel.obtain();
            if (list2 == null) {
                list2 = list3;
            }
            int size = list2.size();
            int i = 0;
            while (i < size) {
                EMVySC3 eMVySC3 = (EMVySC3) list2.get(i);
                lgwbZ1J lgwbz1j = (lgwbZ1J) eMVySC3.f6rOkeW;
                int i2 = eMVySC3.whjgU;
                int i3 = eMVySC3.ezDzCv6;
                ((Parcel) g6Var.AAWjF6fH).recycle();
                g6Var.AAWjF6fH = Parcel.obtain();
                IqrNW8 iqrNW8 = lgwbz1j.f6rOkeW;
                long j = lgwbz1j.ETXmI;
                long j2 = lgwbz1j.pCMOplmOO;
                int i4 = i;
                long j3 = lgwbz1j.whjgU;
                long f6rOkeW = iqrNW8.f6rOkeW();
                List list5 = list2;
                int i5 = size;
                long j4 = FLGa5.yzolvGg;
                if (FLGa5.ul9uLJUM(f6rOkeW, j4)) {
                    list = list5;
                } else {
                    g6Var.UgSSdblux((byte) 1);
                    list = list5;
                    g6Var.QVd7WzeM(lgwbz1j.f6rOkeW.f6rOkeW());
                }
                long j5 = zqRE0.ezDzCv6;
                byte Ads_b = 2;
                if (!zqRE0.f6rOkeW(j3, j5)) {
                    g6Var.UgSSdblux((byte) 2);
                    g6Var.AAWjF6fH(j3);
                }
                ZSYDwg6 zSYDwg6 = lgwbz1j.ezDzCv6;
                if (zSYDwg6 != null) {
                    g6Var.UgSSdblux((byte) 3);
                    ((Parcel) g6Var.AAWjF6fH).writeInt(zSYDwg6.ADIKda);
                }
                guTeYB guteyb = lgwbz1j.ul9uLJUM;
                if (guteyb != null) {
                    int i6 = guteyb.f6rOkeW;
                    g6Var.UgSSdblux((byte) 4);
                    g6Var.UgSSdblux((i6 != 0 && i6 == 1) ? (byte) 1 : (byte) 0);
                }
                WBBd5wyS wBBd5wyS = lgwbz1j.l844Z;
                if (wBBd5wyS != null) {
                    int i7 = wBBd5wyS.f6rOkeW;
                    g6Var.UgSSdblux((byte) 5);
                    if (i7 != 0) {
                        if (i7 == 65535) {
                            Ads_b = 1;
                        } else if (i7 != 1) {
                            if (i7 == 2) {
                                Ads_b = 3;
                            }
                        }
                        g6Var.UgSSdblux(Ads_b);
                    }
                    Ads_b = 0;
                    g6Var.UgSSdblux(Ads_b);
                }
                String str2 = lgwbz1j.HFMOOd6dn;
                if (str2 != null) {
                    g6Var.UgSSdblux((byte) 6);
                    ((Parcel) g6Var.AAWjF6fH).writeString(str2);
                }
                if (!zqRE0.f6rOkeW(j2, j5)) {
                    g6Var.UgSSdblux((byte) 7);
                    g6Var.AAWjF6fH(j2);
                }
                eCyatNGFH ecyatngfh = lgwbz1j.ADIKda;
                if (ecyatngfh != null) {
                    float f = ecyatngfh.f6rOkeW;
                    c = '\Ads_b';
                    g6Var.UgSSdblux((byte) 8);
                    g6Var.ADIKda(f);
                } else {
                    c = '\Ads_b';
                }
                ecOudK ecoudk = lgwbz1j.AAWjF6fH;
                if (ecoudk != null) {
                    g6Var.UgSSdblux((byte) 9);
                    g6Var.ADIKda(ecoudk.f6rOkeW);
                    g6Var.ADIKda(ecoudk.whjgU);
                }
                if (!FLGa5.ul9uLJUM(j, j4)) {
                    g6Var.UgSSdblux((byte) 10);
                    g6Var.QVd7WzeM(j);
                }
                YTBtfvRE4 yTBtfvRE4 = lgwbz1j.yzolvGg;
                if (yTBtfvRE4 != null) {
                    g6Var.UgSSdblux((byte) 11);
                    ((Parcel) g6Var.AAWjF6fH).writeInt(yTBtfvRE4.f6rOkeW);
                }
                PjpjxCns pjpjxCns = lgwbz1j.LyrUgTu;
                if (pjpjxCns != null) {
                    g6Var.UgSSdblux((byte) 12);
                    g6Var.QVd7WzeM(pjpjxCns.f6rOkeW);
                    long j6 = pjpjxCns.whjgU;
                    g6Var.ADIKda(Float.intBitsToFloat((int) (j6 >> 32)));
                    g6Var.ADIKda(Float.intBitsToFloat((int) (j6 & 4294967295L)));
                    g6Var.ADIKda(pjpjxCns.ezDzCv6);
                }
                spannableString.setSpan(new Annotation("androidx.compose.text.SpanStyle", Base64.encodeToString(((Parcel) g6Var.AAWjF6fH).marshall(), 0)), i2, i3, 33);
                i = i4 + 1;
                size = i5;
                list2 = list;
            }
            str = spannableString;
        }
        this.f6rOkeW.setPrimaryClip(ClipData.newPlainText("plain text", str));
    }
}
