package defpackage;

import android.graphics.Insets;
import android.view.WindowInsets;

/* loaded from: classes.dex */
public class YDBFha4f extends bJVJC {
    public SZfC1kKe K9OlLG;
    public SZfC1kKe LyrUgTu;
    public SZfC1kKe wZgCypW;

    public YDBFha4f(UI_E9psu e9psu, WindowInsets windowInsets) {
        super(e9psu, windowInsets);
        this.LyrUgTu = null;
        this.wZgCypW = null;
        this.K9OlLG = null;
    }

    @Override // defpackage.UI_egEfn
    public SZfC1kKe ADIKda() {
        Insets mandatorySystemGestureInsets;
        if (this.wZgCypW == null) {
            mandatorySystemGestureInsets = this.ezDzCv6.getMandatorySystemGestureInsets();
            this.wZgCypW = SZfC1kKe.ezDzCv6(mandatorySystemGestureInsets);
        }
        return this.wZgCypW;
    }

    @Override // defpackage.UI_QhRbb7, defpackage.UI_egEfn
    public UI_E9psu LyrUgTu(int i, int i2, int i3, int i4) {
        WindowInsets inset;
        inset = this.ezDzCv6.inset(i, i2, i3, i4);
        return UI_E9psu.ezDzCv6(inset, null);
    }

    @Override // defpackage.k2Zk9MS, defpackage.UI_egEfn
    public void O6GpiiET(SZfC1kKe sZfC1kKe) {
    }

    @Override // defpackage.UI_egEfn
    public SZfC1kKe QVd7WzeM() {
        Insets systemGestureInsets;
        if (this.LyrUgTu == null) {
            systemGestureInsets = this.ezDzCv6.getSystemGestureInsets();
            this.LyrUgTu = SZfC1kKe.ezDzCv6(systemGestureInsets);
        }
        return this.LyrUgTu;
    }

    @Override // defpackage.UI_egEfn
    public SZfC1kKe yzolvGg() {
        Insets tappableElementInsets;
        if (this.K9OlLG == null) {
            tappableElementInsets = this.ezDzCv6.getTappableElementInsets();
            this.K9OlLG = SZfC1kKe.ezDzCv6(tappableElementInsets);
        }
        return this.K9OlLG;
    }

    public YDBFha4f(UI_E9psu e9psu, YDBFha4f yDBFha4f) {
        super(e9psu, yDBFha4f);
        this.LyrUgTu = null;
        this.wZgCypW = null;
        this.K9OlLG = null;
    }
}
