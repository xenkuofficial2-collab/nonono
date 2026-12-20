package defpackage;

import java.util.Comparator;

/* loaded from: classes.dex */
public final class XeQ1CJr implements Comparator {
    public final /* synthetic */ WorkMgr_w0 AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ XeQ1CJr(WorkMgr_w0 w0Var, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = w0Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = this.ADIKda;
        WorkMgr_w0 w0Var = this.AAWjF6fH;
        switch (i) {
        }
        return Timeline_vOY1MgJ.yzolvGg(Integer.valueOf(w0Var.VqSO4Lt(((djDXJgNn) obj2).getKey())), Integer.valueOf(w0Var.VqSO4Lt(((djDXJgNn) obj).getKey())));
    }
}
