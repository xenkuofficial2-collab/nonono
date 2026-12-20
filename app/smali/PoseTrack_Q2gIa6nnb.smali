.class public final LPoseTrack_Q2gIa6nnb;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHZG6iE9;


# instance fields
.field public final synthetic AAWjF6fH:LOeH2scV0n;

.field public final synthetic ADIKda:J

.field public final synthetic ETXmI:LRqvhd1mq;

.field public final synthetic K9OlLG:LxxxBs8;

.field public final synthetic LjzdkTaiR:LHZG6iE9;

.field public final synthetic LyrUgTu:LumLoksz;

.field public final synthetic O6GpiiET:J

.field public final synthetic QVd7WzeM:LdBb5moj;

.field public final synthetic VqSO4Lt:F

.field public final synthetic kYyJL6z:LPoseTrack_I5TUgJER;

.field public final synthetic qLct9R1Ik:Z

.field public final synthetic rGxYDgGQl:J

.field public final synthetic rj2oTU:LQSmcwHoKz;

.field public final synthetic v1apS:LHZG6iE9;

.field public final synthetic wZgCypW:LdLG4I;

.field public final synthetic yzolvGg:LtrRDpaY;


# direct methods
.method public constructor <init>(JLOeH2scV0n;LdBb5moj;LRqvhd1mq;LtrRDpaY;LumLoksz;LdLG4I;LxxxBs8;FZLQSmcwHoKz;JJLHZG6iE9;LHZG6iE9;LPoseTrack_I5TUgJER;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, LPoseTrack_Q2gIa6nnb;->ADIKda:J

    iput-object p3, p0, LPoseTrack_Q2gIa6nnb;->AAWjF6fH:LOeH2scV0n;

    iput-object p4, p0, LPoseTrack_Q2gIa6nnb;->QVd7WzeM:LdBb5moj;

    iput-object p5, p0, LPoseTrack_Q2gIa6nnb;->ETXmI:LRqvhd1mq;

    iput-object p6, p0, LPoseTrack_Q2gIa6nnb;->yzolvGg:LtrRDpaY;

    iput-object p7, p0, LPoseTrack_Q2gIa6nnb;->LyrUgTu:LumLoksz;

    iput-object p8, p0, LPoseTrack_Q2gIa6nnb;->wZgCypW:LdLG4I;

    iput-object p9, p0, LPoseTrack_Q2gIa6nnb;->K9OlLG:LxxxBs8;

    iput p10, p0, LPoseTrack_Q2gIa6nnb;->VqSO4Lt:F

    iput-boolean p11, p0, LPoseTrack_Q2gIa6nnb;->qLct9R1Ik:Z

    iput-object p12, p0, LPoseTrack_Q2gIa6nnb;->rj2oTU:LQSmcwHoKz;

    iput-wide p13, p0, LPoseTrack_Q2gIa6nnb;->rGxYDgGQl:J

    move-wide p1, p15

    iput-wide p1, p0, LPoseTrack_Q2gIa6nnb;->O6GpiiET:J

    move-object/from16 p1, p17

    iput-object p1, p0, LPoseTrack_Q2gIa6nnb;->v1apS:LHZG6iE9;

    move-object/from16 p1, p18

    iput-object p1, p0, LPoseTrack_Q2gIa6nnb;->LjzdkTaiR:LHZG6iE9;

    move-object/from16 p1, p19

    iput-object p1, p0, LPoseTrack_Q2gIa6nnb;->kYyJL6z:LPoseTrack_I5TUgJER;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

    move-object/from16 v0, p0

    move-object/from16 v6, p1

    check-cast v6, LPoseTrack_A9wpCYS;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    and-int/lit8 v2, v1, 0x3

    const/4 v3, 0x2

    const/4 v4, 0x0

    const/4 v8, 0x1

    if-eq v2, v3, :cond_0

    move v2, v8

    goto :goto_0

    :cond_0
    move v2, v4

    :goto_0
    and-int/2addr v1, v8

    invoke-virtual {v6, v1, v2}, LPoseTrack_A9wpCYS;->EdgpIq(IZ)Z

    move-result v1

    if-eqz v1, :cond_6

    sget-object v1, Landroidx/compose/foundation/layout/K1RHrz;->ezDzCv6:Landroidx/compose/foundation/layout/FillElement;

    new-instance v2, LPoseTrack_Bzea5;

    const/16 v3, 0x9

    invoke-direct {v2, v3}, LPoseTrack_Bzea5;-><init>(I)V

    invoke-static {v1, v2}, LEffectDef_wMIEmhTEE;->JYycKj(LxxxBs8;LGDlMcAC;)LxxxBs8;

    move-result-object v1

    invoke-virtual {v6}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v2

    sget-object v3, LFIgRr;->f6rOkeW:Lss1;

    if-ne v2, v3, :cond_1

    new-instance v2, LqvLrDS;

    const/16 v3, 0xc

    invoke-direct {v2, v3}, LqvLrDS;-><init>(I)V

    invoke-virtual {v6, v2}, LPoseTrack_A9wpCYS;->IlzY9q(Ljava/lang/Object;)V

    :cond_1
    check-cast v2, LdLG4I;

    invoke-static {v1, v4, v2}, LPoseTrack_JJERC;->f6rOkeW(LxxxBs8;ZLdLG4I;)LxxxBs8;

    move-result-object v1

    sget-object v2, LDepthMeshTextureRenderer;->QVd7WzeM:LdJrprtRJ;

    invoke-static {v2, v4}, Lwu3fxQOM;->ul9uLJUM(LnLLrn971;Z)LBrWb7v;

    move-result-object v2

    invoke-static {v6}, LTimeline_lEaEuxc;->YjE2wtb2(LPoseTrack_A9wpCYS;)I

    move-result v3

    invoke-virtual {v6}, LPoseTrack_A9wpCYS;->yzolvGg()LSLvc5Mh;

    move-result-object v5

    invoke-static {v6, v1}, LEffectDef_wMIEmhTEE;->hnbcH(LPoseTrack_A9wpCYS;LxxxBs8;)LxxxBs8;

    move-result-object v1

    sget-object v7, LmsyZfDThs;->whjgU:LaeKBw8qF;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, LaeKBw8qF;->whjgU:LKJ6awnFR5;

    invoke-virtual {v6}, LPoseTrack_A9wpCYS;->WfEYtijf()V

    iget-boolean v9, v6, LPoseTrack_A9wpCYS;->w1oFEcp8:Z

    if-eqz v9, :cond_2

    invoke-virtual {v6, v7}, LPoseTrack_A9wpCYS;->ETXmI(LOeH2scV0n;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v6}, LPoseTrack_A9wpCYS;->tbvUv()V

    :goto_1
    sget-object v7, LaeKBw8qF;->UgSSdblux:LPoseTrack_B4nhmkOZi;

    invoke-static {v6, v7, v2}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    sget-object v2, LaeKBw8qF;->l844Z:LPoseTrack_B4nhmkOZi;

    invoke-static {v6, v2, v5}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    sget-object v2, LaeKBw8qF;->HFMOOd6dn:LPoseTrack_B4nhmkOZi;

    iget-boolean v5, v6, LPoseTrack_A9wpCYS;->w1oFEcp8:Z

    if-nez v5, :cond_3

    invoke-virtual {v6}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v5, v7}, LEffectDef_kpF3wsvz;->efpUr(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_4

    :cond_3
    invoke-static {v3, v6, v3, v2}, Lv9PYFr2V;->rGxYDgGQl(ILPoseTrack_A9wpCYS;ILPoseTrack_B4nhmkOZi;)V

    :cond_4
    sget-object v2, LaeKBw8qF;->ul9uLJUM:LPoseTrack_B4nhmkOZi;

    invoke-static {v6, v2, v1}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    iget-object v9, v0, LPoseTrack_Q2gIa6nnb;->QVd7WzeM:LdBb5moj;

    iget-object v1, v9, LdBb5moj;->ul9uLJUM:LWorkMgr_xPpWBp;

    iget-object v1, v1, LWorkMgr_xPpWBp;->pCMOplmOO:Ljava/lang/Object;

    check-cast v1, LRYpepIW;

    invoke-virtual {v1}, LRYpepIW;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LtCoDq;

    sget-object v2, LtCoDq;->ADIKda:LtCoDq;

    if-eq v1, v2, :cond_5

    move v4, v8

    :cond_5
    iget-object v1, v0, LPoseTrack_Q2gIa6nnb;->ETXmI:LRqvhd1mq;

    iget-boolean v5, v1, LRqvhd1mq;->ezDzCv6:Z

    const/4 v7, 0x0

    iget-wide v1, v0, LPoseTrack_Q2gIa6nnb;->ADIKda:J

    iget-object v3, v0, LPoseTrack_Q2gIa6nnb;->AAWjF6fH:LOeH2scV0n;

    invoke-static/range {v1 .. v7}, LPoseTrack_rfFmAGly;->ezDzCv6(JLOeH2scV0n;ZZLPoseTrack_A9wpCYS;I)V

    move-object v2, v3

    move-object/from16 v17, v6

    const/16 v18, 0x46

    iget-object v1, v0, LPoseTrack_Q2gIa6nnb;->yzolvGg:LtrRDpaY;

    move-object v3, v1

    iget-object v1, v0, LPoseTrack_Q2gIa6nnb;->LyrUgTu:LumLoksz;

    move-object v4, v3

    iget-object v3, v0, LPoseTrack_Q2gIa6nnb;->wZgCypW:LdLG4I;

    move-object v5, v4

    iget-object v4, v0, LPoseTrack_Q2gIa6nnb;->K9OlLG:LxxxBs8;

    iget v6, v0, LPoseTrack_Q2gIa6nnb;->VqSO4Lt:F

    iget-boolean v7, v0, LPoseTrack_Q2gIa6nnb;->qLct9R1Ik:Z

    move v10, v8

    iget-object v8, v0, LPoseTrack_Q2gIa6nnb;->rj2oTU:LQSmcwHoKz;

    move-object v12, v5

    move-object v5, v9

    move v11, v10

    iget-wide v9, v0, LPoseTrack_Q2gIa6nnb;->rGxYDgGQl:J

    move v13, v11

    move-object v14, v12

    iget-wide v11, v0, LPoseTrack_Q2gIa6nnb;->O6GpiiET:J

    move v15, v13

    const/4 v13, 0x0

    move-object/from16 v16, v14

    iget-object v14, v0, LPoseTrack_Q2gIa6nnb;->v1apS:LHZG6iE9;

    move/from16 v19, v15

    iget-object v15, v0, LPoseTrack_Q2gIa6nnb;->LjzdkTaiR:LHZG6iE9;

    iget-object v0, v0, LPoseTrack_Q2gIa6nnb;->kYyJL6z:LPoseTrack_I5TUgJER;

    move-object/from16 v20, v16

    move-object/from16 v16, v0

    move-object/from16 v0, v20

    invoke-static/range {v0 .. v18}, LPoseTrack_rfFmAGly;->whjgU(LtrRDpaY;LumLoksz;LOeH2scV0n;LdLG4I;LxxxBs8;LdBb5moj;FZLQSmcwHoKz;JJFLHZG6iE9;LHZG6iE9;LPoseTrack_I5TUgJER;LPoseTrack_A9wpCYS;I)V

    move-object/from16 v6, v17

    const/4 v13, 0x1

    invoke-virtual {v6, v13}, LPoseTrack_A9wpCYS;->VqSO4Lt(Z)V

    goto :goto_2

    :cond_6
    invoke-virtual {v6}, LPoseTrack_A9wpCYS;->VIhQS3()V

    :goto_2
    sget-object v0, LRHta768t;->f6rOkeW:LRHta768t;

    return-object v0
.end method
