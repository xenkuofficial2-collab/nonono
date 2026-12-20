package com.google.ai.edge.litert;

import defpackage.A8MsDJ;
import defpackage.Skjdi;
import defpackage.ZoQjxgQI;
import org.mozilla.javascript.Token;

@A8MsDJ(c = "com.google.ai.edge.litert.ModelSelector", f = "ModelProvider.kt", l = {Token.ASSIGN_MUL, Token.ELSE, Token.LABEL}, m = "selectModel", v = 2)
/* loaded from: classes.dex */
public final class ModelSelector$selectModel$1 extends ZoQjxgQI {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ModelSelector this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModelSelector$selectModel$1(ModelSelector modelSelector, Skjdi skjdi) {
        super(skjdi);
        this.this$0 = modelSelector;
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.selectModel(null, this);
    }
}
