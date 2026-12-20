.class public final synthetic LurgkMuXX;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LdLG4I;


# instance fields
.field public final synthetic AAWjF6fH:F

.field public final synthetic ADIKda:LbcOBOeMNL;

.field public final synthetic ETXmI:LbcOBOeMNL;

.field public final synthetic K9OlLG:LbcOBOeMNL;

.field public final synthetic LyrUgTu:Ljava/lang/String;

.field public final synthetic QVd7WzeM:LMnRVUi;

.field public final synthetic VqSO4Lt:LRIs4oPKOG;

.field public final synthetic qLct9R1Ik:LbcOBOeMNL;

.field public final synthetic rj2oTU:LbcOBOeMNL;

.field public final synthetic wZgCypW:LXNqlM46;

.field public final synthetic yzolvGg:LDataModel_ku1nCC8J;


# direct methods
.method public synthetic constructor <init>(LbcOBOeMNL;FLMnRVUi;LbcOBOeMNL;LDataModel_ku1nCC8J;Ljava/lang/String;LXNqlM46;LbcOBOeMNL;LRIs4oPKOG;LbcOBOeMNL;LbcOBOeMNL;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LurgkMuXX;->ADIKda:LbcOBOeMNL;

    iput p2, p0, LurgkMuXX;->AAWjF6fH:F

    iput-object p3, p0, LurgkMuXX;->QVd7WzeM:LMnRVUi;

    iput-object p4, p0, LurgkMuXX;->ETXmI:LbcOBOeMNL;

    iput-object p5, p0, LurgkMuXX;->yzolvGg:LDataModel_ku1nCC8J;

    iput-object p6, p0, LurgkMuXX;->LyrUgTu:Ljava/lang/String;

    iput-object p7, p0, LurgkMuXX;->wZgCypW:LXNqlM46;

    iput-object p8, p0, LurgkMuXX;->K9OlLG:LbcOBOeMNL;

    iput-object p9, p0, LurgkMuXX;->VqSO4Lt:LRIs4oPKOG;

    iput-object p10, p0, LurgkMuXX;->qLct9R1Ik:LbcOBOeMNL;

    iput-object p11, p0, LurgkMuXX;->rj2oTU:LbcOBOeMNL;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    check-cast p1, LGXIrryl0;

    iget-object v0, p0, LurgkMuXX;->ADIKda:LbcOBOeMNL;

    invoke-interface {v0}, Lde0C1i;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    iget v3, p0, LurgkMuXX;->AAWjF6fH:F

    const/4 v9, 0x0

    const/16 v2, 0x20

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v4, v1

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->longValue()J

    move-result-wide v4

    invoke-static {v4, v5, v3}, LTimelineKeyframeEngine;->wZgCypW(JF)F

    move-result v4

    iget-wide v5, p1, LGXIrryl0;->f6rOkeW:J

    shr-long/2addr v5, v2

    long-to-int v5, v5

    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v5

    sub-float/2addr v4, v5

    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    move-result v4

    iget-object v5, p0, LurgkMuXX;->wZgCypW:LXNqlM46;

    check-cast v5, LPoseTrack_QktTpJUK;

    invoke-virtual {v5}, LPoseTrack_QktTpJUK;->f6rOkeW()F

    move-result v5

    const/high16 v6, 0x41600000    # 14.0f

    mul-float/2addr v5, v6

    cmpg-float v4, v4, v5

    if-gtz v4, :cond_0

    goto :goto_0

    :cond_1
    move-object v1, v9

    :goto_0
    check-cast v1, Ljava/lang/Long;

    const/4 v0, 0x0

    cmpl-float v4, v3, v0

    if-lez v4, :cond_2

    iget-wide v4, p1, LGXIrryl0;->f6rOkeW:J

    shr-long/2addr v4, v2

    long-to-int p1, v4

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    div-float/2addr p1, v3

    const/high16 v0, 0x447a0000    # 1000.0f

    mul-float/2addr v0, p1

    :cond_2
    move v8, v0

    iget-object p1, p0, LurgkMuXX;->QVd7WzeM:LMnRVUi;

    sget-object v0, LRHta768t;->f6rOkeW:LRHta768t;

    if-nez v1, :cond_3

    iget-object v6, p1, LMnRVUi;->f6rOkeW:Ljava/lang/String;

    iget-object v2, p0, LurgkMuXX;->ETXmI:LbcOBOeMNL;

    invoke-interface {v2}, Lde0C1i;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v7

    iget-object v2, p0, LurgkMuXX;->K9OlLG:LbcOBOeMNL;

    iget-object v4, p0, LurgkMuXX;->VqSO4Lt:LRIs4oPKOG;

    iget-object v5, p0, LurgkMuXX;->qLct9R1Ik:LbcOBOeMNL;

    invoke-static/range {v2 .. v8}, LTimelineKeyframeEngine;->LjzdkTaiR(LbcOBOeMNL;FLRIs4oPKOG;LbcOBOeMNL;Ljava/lang/String;IF)Z

    move-result v2

    if-eqz v2, :cond_3

    goto :goto_1

    :cond_3
    iget-object v2, p0, LurgkMuXX;->yzolvGg:LDataModel_ku1nCC8J;

    if-nez v1, :cond_4

    invoke-virtual {v2}, LDataModel_ku1nCC8J;->clear()V

    sget p1, LTimelineKeyframeEngine;->f6rOkeW:F

    iget-object p0, p0, LurgkMuXX;->rj2oTU:LbcOBOeMNL;

    invoke-interface {p0}, Lde0C1i;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LdLG4I;

    invoke-interface {p0, v9}, LdLG4I;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0

    :cond_4
    new-instance v3, LDataModel_ghIqyIBc;

    iget-object p1, p1, LMnRVUi;->f6rOkeW:Ljava/lang/String;

    iget-object p0, p0, LurgkMuXX;->LyrUgTu:Ljava/lang/String;

    invoke-direct {v3, p1, p0, v1}, LDataModel_ghIqyIBc;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v2, v3}, LDataModel_ku1nCC8J;->remove(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_5

    invoke-virtual {v2, v3}, LDataModel_ku1nCC8J;->add(Ljava/lang/Object;)Z

    :cond_5
    :goto_1
    return-object v0
.end method
