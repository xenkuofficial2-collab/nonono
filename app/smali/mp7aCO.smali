.class public final synthetic Lmp7aCO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LdLG4I;


# instance fields
.field public final synthetic AAWjF6fH:LDataModel_fWKegs;

.field public final synthetic ADIKda:I

.field public final synthetic ETXmI:LDataModel_fWKegs;

.field public final synthetic K9OlLG:LbcOBOeMNL;

.field public final synthetic LjzdkTaiR:LbcOBOeMNL;

.field public final synthetic LyrUgTu:LDataModel_TXEfk3;

.field public final synthetic O6GpiiET:LDataModel_aPtHE;

.field public final synthetic QVd7WzeM:LbcOBOeMNL;

.field public final synthetic VqSO4Lt:LDataModel_EyVXRY;

.field public final synthetic efpUr:LbcOBOeMNL;

.field public final synthetic kYyJL6z:LbcOBOeMNL;

.field public final synthetic nccOKIk2y:LbcOBOeMNL;

.field public final synthetic qLct9R1Ik:LDataModel_fWKegs;

.field public final synthetic rGxYDgGQl:LDataModel_aPtHE;

.field public final synthetic rj2oTU:LDataModel_aPtHE;

.field public final synthetic u7AVZt5:LbcOBOeMNL;

.field public final synthetic v1apS:LDataModel_xFIPftT;

.field public final synthetic wG8XtF:LbcOBOeMNL;

.field public final synthetic wZgCypW:LMnRVUi;

.field public final synthetic yzolvGg:LDataModel_aPtHE;


# direct methods
.method public synthetic constructor <init>(ILDataModel_fWKegs;LbcOBOeMNL;LDataModel_fWKegs;LDataModel_aPtHE;LDataModel_TXEfk3;LMnRVUi;LbcOBOeMNL;LDataModel_EyVXRY;LDataModel_fWKegs;LDataModel_aPtHE;LDataModel_aPtHE;LDataModel_aPtHE;LDataModel_xFIPftT;LbcOBOeMNL;LbcOBOeMNL;LbcOBOeMNL;LbcOBOeMNL;LbcOBOeMNL;LbcOBOeMNL;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lmp7aCO;->ADIKda:I

    iput-object p2, p0, Lmp7aCO;->AAWjF6fH:LDataModel_fWKegs;

    iput-object p3, p0, Lmp7aCO;->QVd7WzeM:LbcOBOeMNL;

    iput-object p4, p0, Lmp7aCO;->ETXmI:LDataModel_fWKegs;

    iput-object p5, p0, Lmp7aCO;->yzolvGg:LDataModel_aPtHE;

    iput-object p6, p0, Lmp7aCO;->LyrUgTu:LDataModel_TXEfk3;

    iput-object p7, p0, Lmp7aCO;->wZgCypW:LMnRVUi;

    iput-object p8, p0, Lmp7aCO;->K9OlLG:LbcOBOeMNL;

    iput-object p9, p0, Lmp7aCO;->VqSO4Lt:LDataModel_EyVXRY;

    iput-object p10, p0, Lmp7aCO;->qLct9R1Ik:LDataModel_fWKegs;

    iput-object p11, p0, Lmp7aCO;->rj2oTU:LDataModel_aPtHE;

    iput-object p12, p0, Lmp7aCO;->rGxYDgGQl:LDataModel_aPtHE;

    iput-object p13, p0, Lmp7aCO;->O6GpiiET:LDataModel_aPtHE;

    iput-object p14, p0, Lmp7aCO;->v1apS:LDataModel_xFIPftT;

    iput-object p15, p0, Lmp7aCO;->LjzdkTaiR:LbcOBOeMNL;

    move-object/from16 p1, p16

    iput-object p1, p0, Lmp7aCO;->kYyJL6z:LbcOBOeMNL;

    move-object/from16 p1, p17

    iput-object p1, p0, Lmp7aCO;->u7AVZt5:LbcOBOeMNL;

    move-object/from16 p1, p18

    iput-object p1, p0, Lmp7aCO;->nccOKIk2y:LbcOBOeMNL;

    move-object/from16 p1, p19

    iput-object p1, p0, Lmp7aCO;->efpUr:LbcOBOeMNL;

    move-object/from16 p1, p20

    iput-object p1, p0, Lmp7aCO;->wG8XtF:LbcOBOeMNL;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    check-cast p1, LGXIrryl0;

    iget p1, p0, Lmp7aCO;->ADIKda:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    sget v0, LTimelineKeyframeEngine;->f6rOkeW:F

    iget-object v0, p0, Lmp7aCO;->LjzdkTaiR:LbcOBOeMNL;

    invoke-interface {v0, p1}, LbcOBOeMNL;->setValue(Ljava/lang/Object;)V

    iget-object p1, p0, Lmp7aCO;->QVd7WzeM:LbcOBOeMNL;

    invoke-interface {p1}, Lde0C1i;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    iget-object p1, p0, Lmp7aCO;->AAWjF6fH:LDataModel_fWKegs;

    iput-wide v0, p1, LDataModel_fWKegs;->ADIKda:J

    iget-object v2, p0, Lmp7aCO;->ETXmI:LDataModel_fWKegs;

    iput-wide v0, v2, LDataModel_fWKegs;->ADIKda:J

    iget-wide v0, p1, LDataModel_fWKegs;->ADIKda:J

    long-to-float v0, v0

    iget-object v1, p0, Lmp7aCO;->yzolvGg:LDataModel_aPtHE;

    iput v0, v1, LDataModel_aPtHE;->ADIKda:F

    iget-object v0, p0, Lmp7aCO;->kYyJL6z:LbcOBOeMNL;

    invoke-interface {v0}, Lde0C1i;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Set;

    iget-wide v1, p1, LDataModel_fWKegs;->ADIKda:J

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    iget-object v1, p0, Lmp7aCO;->u7AVZt5:LbcOBOeMNL;

    invoke-interface {v1}, Lde0C1i;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, Lmp7aCO;->wZgCypW:LMnRVUi;

    iget-object v2, v2, LMnRVUi;->f6rOkeW:Ljava/lang/String;

    invoke-static {v1, v2}, LEffectDef_kpF3wsvz;->efpUr(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    const/4 v3, 0x0

    if-eqz v1, :cond_1

    iget-object v1, p0, Lmp7aCO;->K9OlLG:LbcOBOeMNL;

    invoke-interface {v1}, Lde0C1i;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Set;

    iget-wide v4, p1, LDataModel_fWKegs;->ADIKda:J

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    invoke-interface {v1, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    if-eqz v0, :cond_1

    :cond_0
    const/4 p1, 0x1

    goto :goto_0

    :cond_1
    move p1, v3

    :goto_0
    iget-object v1, p0, Lmp7aCO;->LyrUgTu:LDataModel_TXEfk3;

    iput-boolean p1, v1, LDataModel_TXEfk3;->ADIKda:Z

    if-eqz v0, :cond_2

    iget-object p1, p0, Lmp7aCO;->nccOKIk2y:LbcOBOeMNL;

    invoke-interface {p1}, Lde0C1i;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    if-nez p1, :cond_3

    const-string p1, "Anim Strength"

    goto :goto_1

    :cond_2
    iget-object p1, p0, Lmp7aCO;->efpUr:LbcOBOeMNL;

    invoke-interface {p1}, Lde0C1i;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    if-nez p1, :cond_3

    const-string p1, "all"

    :cond_3
    :goto_1
    iget-object v0, p0, Lmp7aCO;->VqSO4Lt:LDataModel_EyVXRY;

    iput-object p1, v0, LDataModel_EyVXRY;->ADIKda:Ljava/lang/Object;

    iget-object p1, p0, Lmp7aCO;->wG8XtF:LbcOBOeMNL;

    invoke-interface {p1}, Lde0C1i;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, LMnRVUi;

    iget-object v1, v1, LMnRVUi;->f6rOkeW:Ljava/lang/String;

    invoke-static {v1, v2}, LEffectDef_kpF3wsvz;->efpUr(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    goto :goto_2

    :cond_5
    const/4 v0, 0x0

    :goto_2
    check-cast v0, LMnRVUi;

    if-eqz v0, :cond_6

    iget-wide v0, v0, LMnRVUi;->ul9uLJUM:J

    goto :goto_3

    :cond_6
    const-wide/16 v0, 0x0

    :goto_3
    iget-object p1, p0, Lmp7aCO;->qLct9R1Ik:LDataModel_fWKegs;

    iput-wide v0, p1, LDataModel_fWKegs;->ADIKda:J

    long-to-float p1, v0

    iget-object v0, p0, Lmp7aCO;->rj2oTU:LDataModel_aPtHE;

    iput p1, v0, LDataModel_aPtHE;->ADIKda:F

    iget-object p1, p0, Lmp7aCO;->rGxYDgGQl:LDataModel_aPtHE;

    const/4 v0, 0x0

    iput v0, p1, LDataModel_aPtHE;->ADIKda:F

    iget-object p1, p0, Lmp7aCO;->O6GpiiET:LDataModel_aPtHE;

    iput v0, p1, LDataModel_aPtHE;->ADIKda:F

    iget-object p0, p0, Lmp7aCO;->v1apS:LDataModel_xFIPftT;

    iput v3, p0, LDataModel_xFIPftT;->ADIKda:I

    sget-object p0, LRHta768t;->f6rOkeW:LRHta768t;

    return-object p0
.end method
