package defpackage;

import android.R;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;

/* loaded from: classes.dex */
public final class BOjgn implements InputConnection {
    public boolean ADIKda;
    public TYxuuP HFMOOd6dn;
    public int UgSSdblux;
    public final JA4Hu ezDzCv6;
    public final gUgBW1mY f6rOkeW;
    public final KDFtU l844Z;
    public int pCMOplmOO;
    public final FfwSpBk ul9uLJUM;
    public final boolean whjgU;
    public final ArrayList AAWjF6fH = new ArrayList();
    public boolean QVd7WzeM = true;

    public BOjgn(TYxuuP tYxuuP, gUgBW1mY gugbw1my, boolean Ads_z, JA4Hu jA4Hu, FfwSpBk ffwSpBk, KDFtU kDFtU) {
        this.f6rOkeW = gugbw1my;
        this.whjgU = Ads_z;
        this.ezDzCv6 = jA4Hu;
        this.ul9uLJUM = ffwSpBk;
        this.l844Z = kDFtU;
        this.HFMOOd6dn = tYxuuP;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        boolean Ads_z = this.QVd7WzeM;
        if (!Ads_z) {
            return Ads_z;
        }
        this.UgSSdblux++;
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i) {
        boolean Ads_z = this.QVd7WzeM;
        if (Ads_z) {
            return false;
        }
        return Ads_z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.AAWjF6fH.clear();
        this.UgSSdblux = 0;
        this.QVd7WzeM = false;
        ArrayList arrayList = ((UI_oObl24) this.f6rOkeW.AAWjF6fH).AAWjF6fH;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (EffectDef_kpF3wsvz.efpUr(((WeakReference) arrayList.get(i)).get(), this)) {
                arrayList.remove(i);
                return;
            }
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        boolean Ads_z = this.QVd7WzeM;
        if (Ads_z) {
            return false;
        }
        return Ads_z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        boolean Ads_z = this.QVd7WzeM;
        if (Ads_z) {
            return false;
        }
        return Ads_z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        boolean Ads_z = this.QVd7WzeM;
        return Ads_z ? this.whjgU : Ads_z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i) {
        boolean Ads_z = this.QVd7WzeM;
        if (Ads_z) {
            f6rOkeW(new ovfyZe(String.valueOf(charSequence), i));
        }
        return Ads_z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i, int i2) {
        boolean Ads_z = this.QVd7WzeM;
        if (!Ads_z) {
            return Ads_z;
        }
        f6rOkeW(new arVviDp(i, i2));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        boolean Ads_z = this.QVd7WzeM;
        if (!Ads_z) {
            return Ads_z;
        }
        f6rOkeW(new vg3Te(i, i2));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return whjgU();
    }

    public final void ezDzCv6(int i) {
        sendKeyEvent(new KeyEvent(0, i));
        sendKeyEvent(new KeyEvent(1, i));
    }

    public final void f6rOkeW(IMuYOR86 iMuYOR86) {
        this.UgSSdblux++;
        try {
            this.AAWjF6fH.add(iMuYOR86);
        } finally {
            whjgU();
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        boolean Ads_z = this.QVd7WzeM;
        if (!Ads_z) {
            return Ads_z;
        }
        f6rOkeW(new rXOYoBFek());
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i) {
        TYxuuP tYxuuP = this.HFMOOd6dn;
        return TextUtils.getCapsMode(tYxuuP.f6rOkeW.AAWjF6fH, daAp3zg.UgSSdblux(tYxuuP.whjgU), i);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i) {
        boolean Ads_z = (i & 1) != 0;
        this.ADIKda = Ads_z;
        if (Ads_z) {
            this.pCMOplmOO = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return PoseTrack_ATPsxy9L.ADIKda(this.HFMOOd6dn);
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i) {
        if (daAp3zg.ezDzCv6(this.HFMOOd6dn.whjgU)) {
            return null;
        }
        return PoseTrack_fr1.ul9uLJUM(this.HFMOOd6dn).AAWjF6fH;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i, int i2) {
        return PoseTrack_fr1.l844Z(this.HFMOOd6dn, i).AAWjF6fH;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i, int i2) {
        return PoseTrack_fr1.UgSSdblux(this.HFMOOd6dn, i).AAWjF6fH;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i) {
        boolean Ads_z = this.QVd7WzeM;
        if (Ads_z) {
            Ads_z = false;
            switch (i) {
                case R.id.selectAll:
                    f6rOkeW(new a3E89WuSW(0, this.HFMOOd6dn.f6rOkeW.AAWjF6fH.length()));
                    break;
                case R.id.cut:
                    ezDzCv6(277);
                    return false;
                case R.id.copy:
                    ezDzCv6(278);
                    return false;
                case R.id.paste:
                    ezDzCv6(279);
                    return false;
                default:
                    return false;
            }
        }
        return Ads_z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i) {
        int i2;
        boolean Ads_z = this.QVd7WzeM;
        if (Ads_z) {
            Ads_z = true;
            if (i != 0) {
                switch (i) {
                    case 2:
                        i2 = 2;
                        break;
                    case 3:
                        i2 = 3;
                        break;
                    case 4:
                        i2 = 4;
                        break;
                    case 5:
                        i2 = 6;
                        break;
                    case 6:
                        i2 = 7;
                        break;
                    case 7:
                        i2 = 5;
                        break;
                }
                ((UI_oObl24) this.f6rOkeW.AAWjF6fH).ul9uLJUM.invoke(new pxfPrzzND(i2));
            }
            i2 = 1;
            ((UI_oObl24) this.f6rOkeW.AAWjF6fH).ul9uLJUM.invoke(new pxfPrzzND(i2));
        }
        return Ads_z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02d9  */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2, types: [long] */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    @Override // android.view.inputmethod.InputConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void performHandwritingGesture(HandwritingGesture handwritingGesture, Executor executor, IntConsumer intConsumer) {
        Zmx3Uz2p zmx3Uz2p;
        PointF startPoint;
        PointF endPoint;
        ?? r16;
        long j;
        int i;
        PointF insertionPoint;
        Op8KtroR ul9uLJUM;
        String textToInsert;
        PointF joinOrSplitPoint;
        Op8KtroR ul9uLJUM2;
        int granularity;
        RectF deletionStartArea;
        RectF deletionEndArea;
        RectF selectionStartArea;
        RectF selectionEndArea;
        int granularity2;
        int granularity3;
        RectF deletionArea;
        RectF selectionArea;
        int granularity4;
        z3U0iR z3u0ir;
        if (Build.VERSION.SDK_INT >= 34) {
            PoseTrack_XWtVkYo xWtVkYo = new PoseTrack_XWtVkYo(8, this);
            JA4Hu jA4Hu = this.ezDzCv6;
            int i2 = 3;
            if (jA4Hu != null && (zmx3Uz2p = jA4Hu.AAWjF6fH) != null) {
                Op8KtroR ul9uLJUM3 = jA4Hu.ul9uLJUM();
                if (zmx3Uz2p.equals((ul9uLJUM3 == null || (z3u0ir = ul9uLJUM3.f6rOkeW.f6rOkeW) == null) ? null : z3u0ir.f6rOkeW)) {
                    boolean Kw4VCW3 = Axs8n.Kw4VCW3(handwritingGesture);
                    FfwSpBk ffwSpBk = this.ul9uLJUM;
                    if (Kw4VCW3) {
                        SelectGesture BeCsUfuE = Axs8n.BeCsUfuE(handwritingGesture);
                        selectionArea = BeCsUfuE.getSelectionArea();
                        G47j96X VqSO4Lt = PoseTrack_uoUWWh.VqSO4Lt(selectionArea);
                        granularity4 = BeCsUfuE.getGranularity();
                        long vnhhF08tq = EffectDef_IbZHUkiv.vnhhF08tq(jA4Hu, VqSO4Lt, granularity4 == 1 ? 1 : 0);
                        if (daAp3zg.ezDzCv6(vnhhF08tq)) {
                            i2 = EffectDef_gFtJR2g0.vnhhF08tq(Axs8n.lfEweIeJ(BeCsUfuE), xWtVkYo);
                        } else {
                            xWtVkYo.invoke(new a3E89WuSW((int) (vnhhF08tq >> 32), (int) (vnhhF08tq & 4294967295L)));
                            if (ffwSpBk != null) {
                                ffwSpBk.pCMOplmOO(true);
                            }
                            i2 = 1;
                        }
                    } else if (Axs8n.CaRhJh1(handwritingGesture)) {
                        DeleteGesture JDp16 = Axs8n.JDp16(handwritingGesture);
                        granularity3 = JDp16.getGranularity();
                        int i3 = granularity3 != 1 ? 0 : 1;
                        deletionArea = JDp16.getDeletionArea();
                        long vnhhF08tq2 = EffectDef_IbZHUkiv.vnhhF08tq(jA4Hu, PoseTrack_uoUWWh.VqSO4Lt(deletionArea), i3);
                        if (daAp3zg.ezDzCv6(vnhhF08tq2)) {
                            i2 = EffectDef_gFtJR2g0.vnhhF08tq(Axs8n.lfEweIeJ(JDp16), xWtVkYo);
                        } else {
                            EffectDef_gFtJR2g0.QsFrG(vnhhF08tq2, zmx3Uz2p, i3 == 1, xWtVkYo);
                            i2 = 1;
                        }
                    } else if (Axs8n.krCyMP(handwritingGesture)) {
                        SelectRangeGesture jFnKp = Axs8n.jFnKp(handwritingGesture);
                        selectionStartArea = jFnKp.getSelectionStartArea();
                        G47j96X VqSO4Lt2 = PoseTrack_uoUWWh.VqSO4Lt(selectionStartArea);
                        selectionEndArea = jFnKp.getSelectionEndArea();
                        G47j96X VqSO4Lt3 = PoseTrack_uoUWWh.VqSO4Lt(selectionEndArea);
                        granularity2 = jFnKp.getGranularity();
                        long O6GpiiET = EffectDef_IbZHUkiv.O6GpiiET(jA4Hu, VqSO4Lt2, VqSO4Lt3, granularity2 == 1 ? 1 : 0);
                        if (daAp3zg.ezDzCv6(O6GpiiET)) {
                            i2 = EffectDef_gFtJR2g0.vnhhF08tq(Axs8n.lfEweIeJ(jFnKp), xWtVkYo);
                        } else {
                            xWtVkYo.invoke(new a3E89WuSW((int) (O6GpiiET >> 32), (int) (O6GpiiET & 4294967295L)));
                            if (ffwSpBk != null) {
                                ffwSpBk.pCMOplmOO(true);
                            }
                            i2 = 1;
                        }
                    } else if (Axs8n.tbvUv(handwritingGesture)) {
                        DeleteRangeGesture rDKpR1 = Axs8n.rDKpR1(handwritingGesture);
                        granularity = rDKpR1.getGranularity();
                        int i4 = granularity != 1 ? 0 : 1;
                        deletionStartArea = rDKpR1.getDeletionStartArea();
                        G47j96X VqSO4Lt4 = PoseTrack_uoUWWh.VqSO4Lt(deletionStartArea);
                        deletionEndArea = rDKpR1.getDeletionEndArea();
                        long O6GpiiET2 = EffectDef_IbZHUkiv.O6GpiiET(jA4Hu, VqSO4Lt4, PoseTrack_uoUWWh.VqSO4Lt(deletionEndArea), i4);
                        if (daAp3zg.ezDzCv6(O6GpiiET2)) {
                            i2 = EffectDef_gFtJR2g0.vnhhF08tq(Axs8n.lfEweIeJ(rDKpR1), xWtVkYo);
                        } else {
                            EffectDef_gFtJR2g0.QsFrG(O6GpiiET2, zmx3Uz2p, i4 == 1, xWtVkYo);
                            i2 = 1;
                        }
                    } else {
                        boolean hnbcH = Axs8n.hnbcH(handwritingGesture);
                        KDFtU kDFtU = this.l844Z;
                        if (hnbcH) {
                            JoinOrSplitGesture Nz1TwXGk = Axs8n.Nz1TwXGk(handwritingGesture);
                            if (kDFtU == null) {
                                i2 = EffectDef_gFtJR2g0.vnhhF08tq(Axs8n.lfEweIeJ(Nz1TwXGk), xWtVkYo);
                            } else {
                                joinOrSplitPoint = Nz1TwXGk.getJoinOrSplitPoint();
                                int rGxYDgGQl = EffectDef_IbZHUkiv.rGxYDgGQl(jA4Hu, EffectDef_IbZHUkiv.kYyJL6z(joinOrSplitPoint), kDFtU);
                                if (rGxYDgGQl == -1 || ((ul9uLJUM2 = jA4Hu.ul9uLJUM()) != null && EffectDef_IbZHUkiv.v1apS(ul9uLJUM2.f6rOkeW, rGxYDgGQl))) {
                                    i2 = EffectDef_gFtJR2g0.vnhhF08tq(Axs8n.lfEweIeJ(Nz1TwXGk), xWtVkYo);
                                } else {
                                    int i5 = rGxYDgGQl;
                                    while (i5 > 0) {
                                        int codePointBefore = Character.codePointBefore(zmx3Uz2p, i5);
                                        if (!EffectDef_IbZHUkiv.w1oFEcp8(codePointBefore)) {
                                            break;
                                        } else {
                                            i5 -= Character.charCount(codePointBefore);
                                        }
                                    }
                                    while (rGxYDgGQl < zmx3Uz2p.AAWjF6fH.length()) {
                                        int codePointAt = Character.codePointAt(zmx3Uz2p, rGxYDgGQl);
                                        if (!EffectDef_IbZHUkiv.w1oFEcp8(codePointAt)) {
                                            break;
                                        } else {
                                            rGxYDgGQl += Character.charCount(codePointAt);
                                        }
                                    }
                                    long HFMOOd6dn = PoseTrack_ATPsxy9L.HFMOOd6dn(i5, rGxYDgGQl);
                                    if (daAp3zg.ezDzCv6(HFMOOd6dn)) {
                                        int i6 = (int) (HFMOOd6dn >> 32);
                                        xWtVkYo.invoke(new Gm9Y3Anoa(new IMuYOR86[]{new a3E89WuSW(i6, i6), new ovfyZe(" ", 1)}));
                                    } else {
                                        EffectDef_gFtJR2g0.QsFrG(HFMOOd6dn, zmx3Uz2p, false, xWtVkYo);
                                    }
                                    i2 = 1;
                                }
                            }
                        } else if (Axs8n.fOimT(handwritingGesture)) {
                            InsertGesture j8bBm6Bc = Axs8n.j8bBm6Bc(handwritingGesture);
                            if (kDFtU == null) {
                                i2 = EffectDef_gFtJR2g0.vnhhF08tq(Axs8n.lfEweIeJ(j8bBm6Bc), xWtVkYo);
                            } else {
                                insertionPoint = j8bBm6Bc.getInsertionPoint();
                                int rGxYDgGQl2 = EffectDef_IbZHUkiv.rGxYDgGQl(jA4Hu, EffectDef_IbZHUkiv.kYyJL6z(insertionPoint), kDFtU);
                                if (rGxYDgGQl2 == -1 || ((ul9uLJUM = jA4Hu.ul9uLJUM()) != null && EffectDef_IbZHUkiv.v1apS(ul9uLJUM.f6rOkeW, rGxYDgGQl2))) {
                                    i2 = EffectDef_gFtJR2g0.vnhhF08tq(Axs8n.lfEweIeJ(j8bBm6Bc), xWtVkYo);
                                } else {
                                    textToInsert = j8bBm6Bc.getTextToInsert();
                                    xWtVkYo.invoke(new Gm9Y3Anoa(new IMuYOR86[]{new a3E89WuSW(rGxYDgGQl2, rGxYDgGQl2), new ovfyZe(textToInsert, 1)}));
                                    i2 = 1;
                                }
                            }
                        } else if (Axs8n.rhcemTaC(handwritingGesture)) {
                            RemoveSpaceGesture IexGxNR = Axs8n.IexGxNR(handwritingGesture);
                            Op8KtroR ul9uLJUM4 = jA4Hu.ul9uLJUM();
                            QM13DLl5f qM13DLl5f = ul9uLJUM4 != null ? ul9uLJUM4.f6rOkeW : null;
                            startPoint = IexGxNR.getStartPoint();
                            long kYyJL6z = EffectDef_IbZHUkiv.kYyJL6z(startPoint);
                            endPoint = IexGxNR.getEndPoint();
                            long kYyJL6z2 = EffectDef_IbZHUkiv.kYyJL6z(endPoint);
                            HCC68jVF ezDzCv6 = jA4Hu.ezDzCv6();
                            if (qM13DLl5f != null) {
                                k7lr2I k7lr2i = qM13DLl5f.whjgU;
                                if (ezDzCv6 != null) {
                                    long udFZ2CUi = ezDzCv6.udFZ2CUi(kYyJL6z);
                                    long udFZ2CUi2 = ezDzCv6.udFZ2CUi(kYyJL6z2);
                                    int DeqBrqJkz = EffectDef_IbZHUkiv.DeqBrqJkz(k7lr2i, udFZ2CUi, kDFtU);
                                    int DeqBrqJkz2 = EffectDef_IbZHUkiv.DeqBrqJkz(k7lr2i, udFZ2CUi2, kDFtU);
                                    if (DeqBrqJkz != -1) {
                                        if (DeqBrqJkz2 != -1) {
                                            DeqBrqJkz = Math.min(DeqBrqJkz, DeqBrqJkz2);
                                        }
                                        DeqBrqJkz2 = DeqBrqJkz;
                                    } else if (DeqBrqJkz2 == -1) {
                                        j = daAp3zg.whjgU;
                                        r16 = ' ';
                                        if (daAp3zg.ezDzCv6(j)) {
                                            i2 = EffectDef_gFtJR2g0.vnhhF08tq(Axs8n.lfEweIeJ(IexGxNR), xWtVkYo);
                                        } else {
                                            DataModel_xFIPftT xfipftt = new DataModel_xFIPftT();
                                            xfipftt.ADIKda = -1;
                                            DataModel_xFIPftT xfipftt2 = new DataModel_xFIPftT();
                                            xfipftt2.ADIKda = -1;
                                            String l844Z = new DataModel_eQlr9C("\\s+").l844Z(zmx3Uz2p.subSequence(daAp3zg.UgSSdblux(j), daAp3zg.l844Z(j)).AAWjF6fH, new Graphics_LOUczobE(xfipftt, 23, xfipftt2));
                                            int i7 = xfipftt.ADIKda;
                                            if (i7 == -1 || (i = xfipftt2.ADIKda) == -1) {
                                                i2 = EffectDef_gFtJR2g0.vnhhF08tq(Axs8n.lfEweIeJ(IexGxNR), xWtVkYo);
                                            } else {
                                                int Ads_i8 = (int) (j >> r16);
                                                xWtVkYo.invoke(new Gm9Y3Anoa(new IMuYOR86[]{new a3E89WuSW(Ads_i8 + i7, Ads_i8 + i), new ovfyZe(l844Z.substring(i7, l844Z.length() - (daAp3zg.ul9uLJUM(j) - xfipftt2.ADIKda)), 1)}));
                                                i2 = 1;
                                            }
                                        }
                                    }
                                    float whjgU = (k7lr2i.whjgU(DeqBrqJkz2) + k7lr2i.UgSSdblux(DeqBrqJkz2)) / 2.0f;
                                    int UI_i9 = (int) (udFZ2CUi >> 32);
                                    int i10 = (int) (udFZ2CUi2 >> 32);
                                    r16 = ' ';
                                    j = k7lr2i.pCMOplmOO(new G47j96X(Math.min(Float.intBitsToFloat(UI_i9), Float.intBitsToFloat(i10)), whjgU - 0.1f, Math.max(Float.intBitsToFloat(UI_i9), Float.intBitsToFloat(i10)), whjgU + 0.1f), 0, Timeline_t78RT.v1apS);
                                    if (daAp3zg.ezDzCv6(j)) {
                                    }
                                }
                            }
                            r16 = ' ';
                            j = daAp3zg.whjgU;
                            if (daAp3zg.ezDzCv6(j)) {
                            }
                        } else {
                            i2 = 2;
                        }
                    }
                }
            }
            if (intConsumer == null) {
                return;
            }
            if (executor != null) {
                executor.execute(new QBrEF(intConsumer, i2, 2));
            } else {
                intConsumer.accept(i2);
            }
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        boolean Ads_z = this.QVd7WzeM;
        if (Ads_z) {
            return true;
        }
        return Ads_z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean previewHandwritingGesture(PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        JA4Hu jA4Hu;
        Zmx3Uz2p zmx3Uz2p;
        RectF deletionStartArea;
        RectF deletionEndArea;
        int granularity;
        RectF selectionStartArea;
        RectF selectionEndArea;
        int granularity2;
        RectF deletionArea;
        int granularity3;
        RectF selectionArea;
        int granularity4;
        z3U0iR z3u0ir;
        if (Build.VERSION.SDK_INT >= 34 && (jA4Hu = this.ezDzCv6) != null && (zmx3Uz2p = jA4Hu.AAWjF6fH) != null) {
            Op8KtroR ul9uLJUM = jA4Hu.ul9uLJUM();
            if (zmx3Uz2p.equals((ul9uLJUM == null || (z3u0ir = ul9uLJUM.f6rOkeW.f6rOkeW) == null) ? null : z3u0ir.f6rOkeW)) {
                boolean Kw4VCW3 = Axs8n.Kw4VCW3(previewableHandwritingGesture);
                int i = 1;
                g6ImBxL5 g6imbxl5 = g6ImBxL5.ADIKda;
                FfwSpBk ffwSpBk = this.ul9uLJUM;
                if (Kw4VCW3) {
                    SelectGesture BeCsUfuE = Axs8n.BeCsUfuE(previewableHandwritingGesture);
                    if (ffwSpBk != null) {
                        selectionArea = BeCsUfuE.getSelectionArea();
                        G47j96X VqSO4Lt = PoseTrack_uoUWWh.VqSO4Lt(selectionArea);
                        granularity4 = BeCsUfuE.getGranularity();
                        long vnhhF08tq = EffectDef_IbZHUkiv.vnhhF08tq(jA4Hu, VqSO4Lt, granularity4 != 1 ? 0 : 1);
                        JA4Hu jA4Hu2 = ffwSpBk.ul9uLJUM;
                        if (jA4Hu2 != null) {
                            jA4Hu2.UgSSdblux(vnhhF08tq);
                        }
                        JA4Hu jA4Hu3 = ffwSpBk.ul9uLJUM;
                        if (jA4Hu3 != null) {
                            jA4Hu3.l844Z(daAp3zg.whjgU);
                        }
                        if (!daAp3zg.ezDzCv6(vnhhF08tq)) {
                            ffwSpBk.rj2oTU(false);
                            ffwSpBk.K9OlLG(g6imbxl5);
                        }
                    }
                } else if (Axs8n.CaRhJh1(previewableHandwritingGesture)) {
                    DeleteGesture JDp16 = Axs8n.JDp16(previewableHandwritingGesture);
                    if (ffwSpBk != null) {
                        deletionArea = JDp16.getDeletionArea();
                        G47j96X VqSO4Lt2 = PoseTrack_uoUWWh.VqSO4Lt(deletionArea);
                        granularity3 = JDp16.getGranularity();
                        long vnhhF08tq2 = EffectDef_IbZHUkiv.vnhhF08tq(jA4Hu, VqSO4Lt2, granularity3 != 1 ? 0 : 1);
                        JA4Hu jA4Hu4 = ffwSpBk.ul9uLJUM;
                        if (jA4Hu4 != null) {
                            jA4Hu4.l844Z(vnhhF08tq2);
                        }
                        JA4Hu jA4Hu5 = ffwSpBk.ul9uLJUM;
                        if (jA4Hu5 != null) {
                            jA4Hu5.UgSSdblux(daAp3zg.whjgU);
                        }
                        if (!daAp3zg.ezDzCv6(vnhhF08tq2)) {
                            ffwSpBk.rj2oTU(false);
                            ffwSpBk.K9OlLG(g6imbxl5);
                        }
                    }
                } else if (Axs8n.krCyMP(previewableHandwritingGesture)) {
                    SelectRangeGesture jFnKp = Axs8n.jFnKp(previewableHandwritingGesture);
                    if (ffwSpBk != null) {
                        selectionStartArea = jFnKp.getSelectionStartArea();
                        G47j96X VqSO4Lt3 = PoseTrack_uoUWWh.VqSO4Lt(selectionStartArea);
                        selectionEndArea = jFnKp.getSelectionEndArea();
                        G47j96X VqSO4Lt4 = PoseTrack_uoUWWh.VqSO4Lt(selectionEndArea);
                        granularity2 = jFnKp.getGranularity();
                        long O6GpiiET = EffectDef_IbZHUkiv.O6GpiiET(jA4Hu, VqSO4Lt3, VqSO4Lt4, granularity2 != 1 ? 0 : 1);
                        JA4Hu jA4Hu6 = ffwSpBk.ul9uLJUM;
                        if (jA4Hu6 != null) {
                            jA4Hu6.UgSSdblux(O6GpiiET);
                        }
                        JA4Hu jA4Hu7 = ffwSpBk.ul9uLJUM;
                        if (jA4Hu7 != null) {
                            jA4Hu7.l844Z(daAp3zg.whjgU);
                        }
                        if (!daAp3zg.ezDzCv6(O6GpiiET)) {
                            ffwSpBk.rj2oTU(false);
                            ffwSpBk.K9OlLG(g6imbxl5);
                        }
                    }
                } else if (Axs8n.tbvUv(previewableHandwritingGesture)) {
                    DeleteRangeGesture rDKpR1 = Axs8n.rDKpR1(previewableHandwritingGesture);
                    if (ffwSpBk != null) {
                        deletionStartArea = rDKpR1.getDeletionStartArea();
                        G47j96X VqSO4Lt5 = PoseTrack_uoUWWh.VqSO4Lt(deletionStartArea);
                        deletionEndArea = rDKpR1.getDeletionEndArea();
                        G47j96X VqSO4Lt6 = PoseTrack_uoUWWh.VqSO4Lt(deletionEndArea);
                        granularity = rDKpR1.getGranularity();
                        long O6GpiiET2 = EffectDef_IbZHUkiv.O6GpiiET(jA4Hu, VqSO4Lt5, VqSO4Lt6, granularity != 1 ? 0 : 1);
                        JA4Hu jA4Hu8 = ffwSpBk.ul9uLJUM;
                        if (jA4Hu8 != null) {
                            jA4Hu8.l844Z(O6GpiiET2);
                        }
                        JA4Hu jA4Hu9 = ffwSpBk.ul9uLJUM;
                        if (jA4Hu9 != null) {
                            jA4Hu9.UgSSdblux(daAp3zg.whjgU);
                        }
                        if (!daAp3zg.ezDzCv6(O6GpiiET2)) {
                            ffwSpBk.rj2oTU(false);
                            ffwSpBk.K9OlLG(g6imbxl5);
                        }
                    }
                }
                if (cancellationSignal != null) {
                    cancellationSignal.setOnCancelListener(new wAO6mxyhJ(i, ffwSpBk));
                }
                return true;
            }
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean Ads_z) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.view.inputmethod.InputConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean requestCursorUpdates(int i) {
        boolean Ads_z;
        boolean z2;
        boolean z3;
        UI_cl28zKQ cl28zkq;
        boolean Ads_z4 = this.QVd7WzeM;
        if (!Ads_z4) {
            return Ads_z4;
        }
        boolean z5 = false;
        boolean z6 = (i & 1) != 0;
        boolean z7 = (i & 2) != 0;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            z2 = (i & 16) != 0;
            z3 = (i & 8) != 0;
            boolean z8 = (i & 4) != 0;
            if (i2 >= 34 && (i & 32) != 0) {
                z5 = true;
            }
            if (z2 || z3 || z8 || z5) {
                Ads_z = z5;
                z5 = z8;
                cl28zkq = ((UI_oObl24) this.f6rOkeW.AAWjF6fH).yzolvGg;
                synchronized (cl28zkq.ezDzCv6) {
                    try {
                        cl28zkq.UgSSdblux = z2;
                        cl28zkq.HFMOOd6dn = z3;
                        cl28zkq.pCMOplmOO = z5;
                        cl28zkq.ADIKda = Ads_z;
                        if (z6) {
                            cl28zkq.l844Z = true;
                            if (cl28zkq.AAWjF6fH != null) {
                                cl28zkq.f6rOkeW();
                            }
                        }
                        cl28zkq.ul9uLJUM = z7;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return true;
            }
            if (i2 >= 34) {
                Ads_z = true;
                z5 = true;
            } else {
                Ads_z = z5;
                z5 = true;
            }
            z2 = z5;
        } else {
            Ads_z = false;
            z2 = true;
        }
        z3 = z2;
        cl28zkq = ((UI_oObl24) this.f6rOkeW.AAWjF6fH).yzolvGg;
        synchronized (cl28zkq.ezDzCv6) {
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        boolean Ads_z = this.QVd7WzeM;
        if (!Ads_z) {
            return Ads_z;
        }
        ((BaseInputConnection) ((UI_oObl24) this.f6rOkeW.AAWjF6fH).QVd7WzeM.getValue()).sendKeyEvent(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i, int i2) {
        boolean Ads_z = this.QVd7WzeM;
        if (Ads_z) {
            f6rOkeW(new IrECbSdV(i, i2));
        }
        return Ads_z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i) {
        boolean Ads_z = this.QVd7WzeM;
        if (Ads_z) {
            f6rOkeW(new cldlIlB(String.valueOf(charSequence), i));
        }
        return Ads_z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i, int i2) {
        boolean Ads_z = this.QVd7WzeM;
        if (!Ads_z) {
            return Ads_z;
        }
        f6rOkeW(new a3E89WuSW(i, i2));
        return true;
    }

    public final boolean whjgU() {
        int i = this.UgSSdblux - 1;
        this.UgSSdblux = i;
        if (i == 0) {
            ArrayList arrayList = this.AAWjF6fH;
            if (!arrayList.isEmpty()) {
                ((UI_oObl24) this.f6rOkeW.AAWjF6fH).ezDzCv6.invoke(new ArrayList(arrayList));
                arrayList.clear();
            }
        }
        return this.UgSSdblux > 0;
    }
}
