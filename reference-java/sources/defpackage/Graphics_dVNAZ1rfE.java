package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Spanned;
import java.Ads_io.ByteArrayOutputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public final class Graphics_dVNAZ1rfE implements a70, ga0 {
    public long AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public Object ETXmI;
    public int QVd7WzeM;

    public Graphics_dVNAZ1rfE(int i) {
        this.ADIKda = i;
        switch (i) {
            case 2:
                if (Graphics_gYOzq72AO.AAWjF6fH == null) {
                    Pattern pattern = vsGwyF.whjgU;
                    Graphics_gYOzq72AO.AAWjF6fH = new Graphics_gYOzq72AO(11);
                }
                Graphics_gYOzq72AO gyozq72ao = Graphics_gYOzq72AO.AAWjF6fH;
                if (vsGwyF.ezDzCv6 == null) {
                    vsGwyF.ezDzCv6 = new vsGwyF(gyozq72ao);
                }
                this.ETXmI = vsGwyF.ezDzCv6;
                break;
            case 5:
                break;
            default:
                this.AAWjF6fH = -1L;
                break;
        }
    }

    public synchronized void ezDzCv6(int i) {
        long min;
        if ((i >= 200 && i < 300) || i == 401 || i == 404) {
            synchronized (this) {
                this.QVd7WzeM = 0;
            }
            return;
        }
        this.QVd7WzeM++;
        synchronized (this) {
            if (i != 429 && (i < 500 || i >= 600)) {
                min = 86400000;
                ((vsGwyF) this.ETXmI).f6rOkeW.getClass();
                this.AAWjF6fH = System.currentTimeMillis() + min;
            }
            double pow = Math.pow(2.0d, this.QVd7WzeM);
            ((vsGwyF) this.ETXmI).getClass();
            min = (long) Math.min(pow + ((long) (Math.random() * 1000.0d)), 1800000.0d);
            ((vsGwyF) this.ETXmI).f6rOkeW.getClass();
            this.AAWjF6fH = System.currentTimeMillis() + min;
        }
        return;
    }

    public synchronized boolean f6rOkeW() {
        boolean Ads_z;
        if (this.QVd7WzeM != 0) {
            ((vsGwyF) this.ETXmI).f6rOkeW.getClass();
            Ads_z = System.currentTimeMillis() > this.AAWjF6fH;
        }
        return Ads_z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01cd  */
    @Override // defpackage.a70
    /* renamed from: wZgCypW */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo5wZgCypW(Object obj) {
        long j;
        int i;
        long j2;
        d41 d41Var;
        Bitmap bitmap;
        int i2;
        switch (this.ADIKda) {
            case 3:
                lhSkwg5 lhskwg5 = (lhSkwg5) this.ETXmI;
                long j3 = this.AAWjF6fH;
                int i3 = this.QVd7WzeM;
                jc66USgmO jc66usgmo = (jc66USgmO) obj;
                lhskwg5.pCMOplmOO.getClass();
                h41 h41Var = jc66usgmo.f6rOkeW;
                long j4 = jc66usgmo.ezDzCv6;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(h41Var.size());
                int i4 = 0;
                d41 listIterator = h41Var.listIterator(0);
                while (listIterator.hasNext()) {
                    Graphics_my myVar = (Graphics_my) listIterator.next();
                    myVar.getClass();
                    Bundle bundle = new Bundle();
                    CharSequence charSequence = myVar.f6rOkeW;
                    if (charSequence != null) {
                        bundle.putCharSequence(Graphics_my.VqSO4Lt, charSequence);
                        if (charSequence instanceof Spanned) {
                            Spanned spanned = (Spanned) charSequence;
                            String str = d00.f6rOkeW;
                            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                            s00[] s00VarArr = (s00[]) spanned.getSpans(i4, spanned.length(), s00.class);
                            int length = s00VarArr.length;
                            while (i4 < length) {
                                int i5 = i3;
                                s00 s00Var = s00VarArr[i4];
                                s00Var.getClass();
                                long j5 = j3;
                                Bundle bundle2 = new Bundle();
                                bundle2.putString(s00.ezDzCv6, s00Var.f6rOkeW);
                                bundle2.putInt(s00.ul9uLJUM, s00Var.whjgU);
                                arrayList2.add(d00.f6rOkeW(spanned, s00Var, 1, bundle2));
                                i4++;
                                i3 = i5;
                                j3 = j5;
                                listIterator = listIterator;
                            }
                            i = i3;
                            j2 = j3;
                            d41Var = listIterator;
                            for (s10 s10Var : (s10[]) spanned.getSpans(0, spanned.length(), s10.class)) {
                                s10Var.getClass();
                                Bundle bundle3 = new Bundle();
                                bundle3.putInt(s10.ul9uLJUM, s10Var.f6rOkeW);
                                bundle3.putInt(s10.l844Z, s10Var.whjgU);
                                bundle3.putInt(s10.UgSSdblux, s10Var.ezDzCv6);
                                arrayList2.add(d00.f6rOkeW(spanned, s10Var, 2, bundle3));
                            }
                            for (i00 i00Var : (i00[]) spanned.getSpans(0, spanned.length(), i00.class)) {
                                arrayList2.add(d00.f6rOkeW(spanned, i00Var, 3, null));
                            }
                            for (d20 d20Var : (d20[]) spanned.getSpans(0, spanned.length(), d20.class)) {
                                d20Var.getClass();
                                Bundle bundle4 = new Bundle();
                                bundle4.putString(d20.whjgU, d20Var.f6rOkeW);
                                arrayList2.add(d00.f6rOkeW(spanned, d20Var, 4, bundle4));
                            }
                            if (!arrayList2.isEmpty()) {
                                bundle.putParcelableArrayList(Graphics_my.qLct9R1Ik, arrayList2);
                            }
                            bundle.putSerializable(Graphics_my.rj2oTU, myVar.whjgU);
                            bundle.putSerializable(Graphics_my.rGxYDgGQl, myVar.ezDzCv6);
                            bundle.putFloat(Graphics_my.v1apS, myVar.l844Z);
                            bundle.putInt(Graphics_my.LjzdkTaiR, myVar.UgSSdblux);
                            bundle.putInt(Graphics_my.kYyJL6z, myVar.HFMOOd6dn);
                            bundle.putFloat(Graphics_my.u7AVZt5, myVar.pCMOplmOO);
                            bundle.putInt(Graphics_my.nccOKIk2y, myVar.ADIKda);
                            bundle.putInt(Graphics_my.efpUr, myVar.ETXmI);
                            bundle.putFloat(Graphics_my.wG8XtF, myVar.yzolvGg);
                            bundle.putFloat(Graphics_my.YjE2wtb2, myVar.AAWjF6fH);
                            bundle.putFloat(Graphics_my.wDcZsq, myVar.QVd7WzeM);
                            bundle.putBoolean(Graphics_my.rDKpR1, false);
                            bundle.putInt(Graphics_my.JDp16, -16777216);
                            bundle.putInt(Graphics_my.lfEweIeJ, myVar.LyrUgTu);
                            bundle.putFloat(Graphics_my.j8bBm6Bc, myVar.wZgCypW);
                            bundle.putInt(Graphics_my.Nz1TwXGk, myVar.K9OlLG);
                            bitmap = myVar.ul9uLJUM;
                            if (bitmap == null) {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                i2 = 0;
                                PoseTrack_ATPsxy9L.QsFrG(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                                bundle.putByteArray(Graphics_my.O6GpiiET, byteArrayOutputStream.toByteArray());
                            } else {
                                i2 = 0;
                            }
                            arrayList.add(bundle);
                            i4 = i2;
                            i3 = i;
                            j3 = j2;
                            listIterator = d41Var;
                        }
                    }
                    i = i3;
                    j2 = j3;
                    d41Var = listIterator;
                    bundle.putSerializable(Graphics_my.rj2oTU, myVar.whjgU);
                    bundle.putSerializable(Graphics_my.rGxYDgGQl, myVar.ezDzCv6);
                    bundle.putFloat(Graphics_my.v1apS, myVar.l844Z);
                    bundle.putInt(Graphics_my.LjzdkTaiR, myVar.UgSSdblux);
                    bundle.putInt(Graphics_my.kYyJL6z, myVar.HFMOOd6dn);
                    bundle.putFloat(Graphics_my.u7AVZt5, myVar.pCMOplmOO);
                    bundle.putInt(Graphics_my.nccOKIk2y, myVar.ADIKda);
                    bundle.putInt(Graphics_my.efpUr, myVar.ETXmI);
                    bundle.putFloat(Graphics_my.wG8XtF, myVar.yzolvGg);
                    bundle.putFloat(Graphics_my.YjE2wtb2, myVar.AAWjF6fH);
                    bundle.putFloat(Graphics_my.wDcZsq, myVar.QVd7WzeM);
                    bundle.putBoolean(Graphics_my.rDKpR1, false);
                    bundle.putInt(Graphics_my.JDp16, -16777216);
                    bundle.putInt(Graphics_my.lfEweIeJ, myVar.LyrUgTu);
                    bundle.putFloat(Graphics_my.j8bBm6Bc, myVar.wZgCypW);
                    bundle.putInt(Graphics_my.Nz1TwXGk, myVar.K9OlLG);
                    bitmap = myVar.ul9uLJUM;
                    if (bitmap == null) {
                    }
                    arrayList.add(bundle);
                    i4 = i2;
                    i3 = i;
                    j3 = j2;
                    listIterator = d41Var;
                }
                int i6 = i3;
                long j6 = j3;
                int i7 = i4;
                Bundle bundle5 = new Bundle();
                bundle5.putParcelableArrayList("c", arrayList);
                bundle5.putLong("d", j4);
                Parcel obtain = Parcel.obtain();
                obtain.writeBundle(bundle5);
                byte[] marshall = obtain.marshall();
                obtain.recycle();
                xi0 xi0Var = lhskwg5.ezDzCv6;
                int length2 = marshall.length;
                xi0Var.nccOKIk2y(length2, marshall);
                Y9v3dfF5 y9v3dfF5 = lhskwg5.f6rOkeW;
                y9v3dfF5.whjgU(length2, xi0Var);
                long j7 = jc66usgmo.whjgU;
                i42 i42Var = lhskwg5.pCMOplmOO;
                if (j7 == -9223372036854775807L) {
                    PoseTrack_ATPsxy9L.QsFrG(i42Var.rGxYDgGQl == Long.MAX_VALUE ? 1 : i7);
                    j = j6;
                } else {
                    long j8 = i42Var.rGxYDgGQl;
                    j = j8 == Long.MAX_VALUE ? j6 + j7 : j7 + j8;
                }
                y9v3dfF5.ul9uLJUM(j, i6 | 1, length2, 0, null);
                break;
            default:
                ((wy1) obj).pCMOplmOO((ty1) this.ETXmI, this.QVd7WzeM, this.AAWjF6fH);
                break;
        }
    }

    public Long whjgU(long j, Long l) {
        if (l == null) {
            this.AAWjF6fH = -1L;
            this.ETXmI = null;
            this.QVd7WzeM = 0;
            return null;
        }
        if (j > this.AAWjF6fH) {
            this.AAWjF6fH = j;
            Long l2 = (Long) this.ETXmI;
            int i = 1;
            if (l2 != null && Math.abs(l.longValue() - l2.longValue()) <= 30) {
                i = 1 + this.QVd7WzeM;
            }
            this.QVd7WzeM = i;
            this.ETXmI = l;
            if (i >= 3) {
                return l;
            }
        }
        return null;
    }

    public /* synthetic */ Graphics_dVNAZ1rfE(ty1 ty1Var, int i, long j, long j2) {
        this.ADIKda = 4;
        this.ETXmI = ty1Var;
        this.QVd7WzeM = i;
        this.AAWjF6fH = j;
    }

    public /* synthetic */ Graphics_dVNAZ1rfE(lhSkwg5 lhskwg5, long j, int i) {
        this.ADIKda = 3;
        this.ETXmI = lhskwg5;
        this.AAWjF6fH = j;
        this.QVd7WzeM = i;
    }

    public Graphics_dVNAZ1rfE(int i, URL url, long j) {
        this.ADIKda = 0;
        this.QVd7WzeM = i;
        this.ETXmI = url;
        this.AAWjF6fH = j;
    }
}
