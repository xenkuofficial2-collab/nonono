.class public final synthetic LenvckJ;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHZG6iE9;


# instance fields
.field public final synthetic AAWjF6fH:Ljava/lang/Object;

.field public final synthetic ADIKda:I

.field public final synthetic ETXmI:Ljava/lang/Object;

.field public final synthetic QVd7WzeM:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 15
    iput p1, p0, LenvckJ;->ADIKda:I

    iput-object p2, p0, LenvckJ;->AAWjF6fH:Ljava/lang/Object;

    iput-object p3, p0, LenvckJ;->QVd7WzeM:Ljava/lang/Object;

    iput-object p4, p0, LenvckJ;->ETXmI:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LOeH2scV0n;LOeH2scV0n;LxxxBs8;I)V
    .locals 0

    .line 14
    const/4 p4, 0x2

    iput p4, p0, LenvckJ;->ADIKda:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LenvckJ;->ETXmI:Ljava/lang/Object;

    iput-object p2, p0, LenvckJ;->AAWjF6fH:Ljava/lang/Object;

    iput-object p3, p0, LenvckJ;->QVd7WzeM:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(LOeH2scV0n;LhykPaUvU;LTimeline_DK9QFO;)V
    .locals 1

    const/16 v0, 0xa

    iput v0, p0, LenvckJ;->ADIKda:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LenvckJ;->ETXmI:Ljava/lang/Object;

    iput-object p2, p0, LenvckJ;->AAWjF6fH:Ljava/lang/Object;

    iput-object p3, p0, LenvckJ;->QVd7WzeM:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;II)V
    .locals 0

    .line 16
    iput p5, p0, LenvckJ;->ADIKda:I

    iput-object p1, p0, LenvckJ;->AAWjF6fH:Ljava/lang/Object;

    iput-object p2, p0, LenvckJ;->QVd7WzeM:Ljava/lang/Object;

    iput-object p3, p0, LenvckJ;->ETXmI:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;LOeH2scV0n;LGDlMcAC;I)V
    .locals 0

    .line 17
    const/4 p4, 0x3

    iput p4, p0, LenvckJ;->ADIKda:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LenvckJ;->AAWjF6fH:Ljava/lang/Object;

    iput-object p2, p0, LenvckJ;->ETXmI:Ljava/lang/Object;

    iput-object p3, p0, LenvckJ;->QVd7WzeM:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    move-object/from16 v0, p0

    iget v1, v0, LenvckJ;->ADIKda:I

    const/16 v2, 0x37

    const/4 v3, 0x7

    sget-object v4, LFIgRr;->f6rOkeW:Lss1;

    const/4 v5, 0x0

    const/4 v6, 0x2

    const/4 v7, 0x0

    const/4 v8, 0x1

    sget-object v9, LRHta768t;->f6rOkeW:LRHta768t;

    iget-object v10, v0, LenvckJ;->QVd7WzeM:Ljava/lang/Object;

    iget-object v11, v0, LenvckJ;->AAWjF6fH:Ljava/lang/Object;

    iget-object v0, v0, LenvckJ;->ETXmI:Ljava/lang/Object;

    packed-switch v1, :pswitch_data_0

    check-cast v0, LOeH2scV0n;

    move-object v2, v11

    check-cast v2, LhykPaUvU;

    move-object v6, v10

    check-cast v6, LTimeline_DK9QFO;

    move-object/from16 v3, p1

    check-cast v3, LwrznDVW;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Long;

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v3}, LEffectDef_VVuLd;->rDKpR1(LwrznDVW;)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v7, v3, LwrznDVW;->rj2oTU:LsV0X9q;

    sget-object v1, LEB0R1dRr;->f6rOkeW:LfHqyRIS;

    invoke-interface {v0}, LOeH2scV0n;->f6rOkeW()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, LQoGMi;

    invoke-static/range {v1 .. v6}, LEB0R1dRr;->f6rOkeW(LQoGMi;LhykPaUvU;LwrznDVW;JLTimeline_DK9QFO;)LfHqyRIS;

    move-result-object v0

    invoke-static {v7, v0}, LEffectDef_kkE67MZZm;->rj2oTU(LsV0X9q;LfHqyRIS;)La1eFj;

    move-result-object v7

    :goto_0
    return-object v7

    :pswitch_0
    check-cast v11, LdLG4I;

    check-cast v10, LbcOBOeMNL;

    check-cast v0, LclnTCv2M;

    move-object/from16 v1, p1

    check-cast v1, LPoseTrack_A9wpCYS;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    and-int/lit8 v3, v2, 0x3

    if-eq v3, v6, :cond_1

    move v5, v8

    :cond_1
    and-int/2addr v2, v8

    invoke-virtual {v1, v2, v5}, LPoseTrack_A9wpCYS;->EdgpIq(IZ)Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-virtual {v1, v11}, LPoseTrack_A9wpCYS;->HFMOOd6dn(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v1}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_2

    if-ne v3, v4, :cond_3

    :cond_2
    new-instance v3, LA2uxnk38l;

    const/4 v2, 0x5

    invoke-direct {v3, v11, v10, v2}, LA2uxnk38l;-><init>(LdLG4I;LbcOBOeMNL;I)V

    invoke-virtual {v1, v3}, LPoseTrack_A9wpCYS;->IlzY9q(Ljava/lang/Object;)V

    :cond_3
    move-object v12, v3

    check-cast v12, LOeH2scV0n;

    new-instance v2, LczPOJl7;

    const/4 v3, 0x4

    invoke-direct {v2, v3, v0}, LczPOJl7;-><init>(ILclnTCv2M;)V

    const v0, -0x4f330ab7

    invoke-static {v0, v2, v1}, LEffectDef_ahYTF0COw;->ABtCvv(ILEevsR;LPoseTrack_A9wpCYS;)LPoseTrack_I5TUgJER;

    move-result-object v18

    const/high16 v20, 0x30000000

    const/16 v21, 0x1fe

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    move-object/from16 v19, v1

    invoke-static/range {v12 .. v21}, LEffectDef_q6Jrxn;->yzolvGg(LOeH2scV0n;LxxxBs8;ZLQSmcwHoKz;LPoseTrack_ZG7Yauy;LzFzmRRpJ;LPoseTrack_I5TUgJER;LPoseTrack_A9wpCYS;II)V

    goto :goto_1

    :cond_4
    move-object/from16 v19, v1

    invoke-virtual/range {v19 .. v19}, LPoseTrack_A9wpCYS;->VIhQS3()V

    :goto_1
    return-object v9

    :pswitch_1
    check-cast v11, LyNf4kkN;

    check-cast v10, LdLG4I;

    check-cast v0, LbcOBOeMNL;

    move-object/from16 v1, p1

    check-cast v1, LPoseTrack_A9wpCYS;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    and-int/lit8 v3, v2, 0x3

    if-eq v3, v6, :cond_5

    move v5, v8

    :cond_5
    and-int/2addr v2, v8

    invoke-virtual {v1, v2, v5}, LPoseTrack_A9wpCYS;->EdgpIq(IZ)Z

    move-result v2

    if-eqz v2, :cond_a

    if-eqz v11, :cond_6

    iget-object v7, v11, LyNf4kkN;->qLct9R1Ik:LL5V0TO3;

    :cond_6
    invoke-virtual {v1, v10}, LPoseTrack_A9wpCYS;->HFMOOd6dn(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v1}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_7

    if-ne v3, v4, :cond_8

    :cond_7
    new-instance v3, Lkk20T;

    const/4 v2, 0x3

    invoke-direct {v3, v10, v2}, Lkk20T;-><init>(LdLG4I;I)V

    invoke-virtual {v1, v3}, LPoseTrack_A9wpCYS;->IlzY9q(Ljava/lang/Object;)V

    :cond_8
    check-cast v3, LdLG4I;

    invoke-virtual {v1}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v4, :cond_9

    new-instance v2, LQblxt;

    const/16 v4, 0x12

    invoke-direct {v2, v0, v4}, LQblxt;-><init>(LbcOBOeMNL;I)V

    invoke-virtual {v1, v2}, LPoseTrack_A9wpCYS;->IlzY9q(Ljava/lang/Object;)V

    :cond_9
    check-cast v2, LOeH2scV0n;

    const/16 v0, 0xc30

    invoke-static {v7, v3, v2, v1, v0}, LEffectDef_rLzOoo;->AAWjF6fH(LL5V0TO3;LdLG4I;LOeH2scV0n;LPoseTrack_A9wpCYS;I)V

    goto :goto_2

    :cond_a
    invoke-virtual {v1}, LPoseTrack_A9wpCYS;->VIhQS3()V

    :goto_2
    return-object v9

    :pswitch_2
    check-cast v11, LRbHtkTk;

    check-cast v10, LxxxBs8;

    check-cast v0, LGDlMcAC;

    move-object/from16 v1, p1

    check-cast v1, LPoseTrack_A9wpCYS;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v3}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result v2

    invoke-static {v11, v10, v0, v1, v2}, LEffectDef_L2rF0s4;->LyrUgTu(LRbHtkTk;LxxxBs8;LGDlMcAC;LPoseTrack_A9wpCYS;I)V

    return-object v9

    :pswitch_3
    check-cast v11, Ljava/lang/String;

    check-cast v10, LdLG4I;

    check-cast v0, LxxxBs8;

    move-object/from16 v1, p1

    check-cast v1, LPoseTrack_A9wpCYS;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v8}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result v2

    invoke-static {v11, v10, v0, v1, v2}, LPoseTrack_rd08e8Krg;->ezDzCv6(Ljava/lang/String;LdLG4I;LxxxBs8;LPoseTrack_A9wpCYS;I)V

    return-object v9

    :pswitch_4
    check-cast v11, LDataModel_aPtHE;

    check-cast v10, LPoseTrack_J2kBrMUc2;

    check-cast v0, LUI_bo0vakW6;

    move-object/from16 v1, p1

    check-cast v1, Ljava/lang/Float;

    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    move-result v1

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Float;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v2, v11, LDataModel_aPtHE;->ADIKda:F

    sub-float/2addr v1, v2

    invoke-virtual {v10, v1}, LPoseTrack_J2kBrMUc2;->ul9uLJUM(F)F

    move-result v1

    invoke-virtual {v10, v1}, LPoseTrack_J2kBrMUc2;->pCMOplmOO(F)J

    move-result-wide v1

    iget-object v0, v0, LUI_bo0vakW6;->f6rOkeW:LPoseTrack_J2kBrMUc2;

    iget-object v3, v0, LPoseTrack_J2kBrMUc2;->QVd7WzeM:LLFbKM;

    invoke-virtual {v0, v3, v1, v2, v8}, LPoseTrack_J2kBrMUc2;->ezDzCv6(LLFbKM;JI)J

    move-result-wide v0

    invoke-virtual {v10, v0, v1}, LPoseTrack_J2kBrMUc2;->HFMOOd6dn(J)F

    move-result v0

    invoke-virtual {v10, v0}, LPoseTrack_J2kBrMUc2;->ul9uLJUM(F)F

    move-result v0

    iget v1, v11, LDataModel_aPtHE;->ADIKda:F

    add-float/2addr v1, v0

    iput v1, v11, LDataModel_aPtHE;->ADIKda:F

    return-object v9

    :pswitch_5
    check-cast v11, Ljava/lang/String;

    check-cast v10, Ljava/lang/String;

    check-cast v0, Ljava/lang/String;

    move-object/from16 v1, p1

    check-cast v1, LPoseTrack_A9wpCYS;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v3}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result v2

    invoke-static {v11, v10, v0, v1, v2}, LPoseTrack_m6rBuRHqC;->f6rOkeW(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LPoseTrack_A9wpCYS;I)V

    return-object v9

    :pswitch_6
    check-cast v11, Ljava/lang/String;

    check-cast v0, LOeH2scV0n;

    check-cast v10, LGDlMcAC;

    move-object/from16 v1, p1

    check-cast v1, LPoseTrack_A9wpCYS;

    move-object/from16 v3, p2

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result v2

    invoke-static {v11, v0, v10, v1, v2}, LEffectDef_b7;->UgSSdblux(Ljava/lang/String;LOeH2scV0n;LGDlMcAC;LPoseTrack_A9wpCYS;I)V

    return-object v9

    :pswitch_7
    check-cast v0, LOeH2scV0n;

    check-cast v11, LOeH2scV0n;

    check-cast v10, LxxxBs8;

    move-object/from16 v1, p1

    check-cast v1, LPoseTrack_A9wpCYS;

    move-object/from16 v3, p2

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result v2

    invoke-static {v0, v11, v10, v1, v2}, LEffectDef_mkhcLAB;->kYyJL6z(LOeH2scV0n;LOeH2scV0n;LxxxBs8;LPoseTrack_A9wpCYS;I)V

    return-object v9

    :pswitch_8
    check-cast v11, LdLG4I;

    check-cast v10, LdLG4I;

    check-cast v0, LxxxBs8;

    move-object/from16 v1, p1

    check-cast v1, LPoseTrack_A9wpCYS;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v8}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result v2

    invoke-static {v11, v10, v0, v1, v2}, LEffectDef_yk;->rGxYDgGQl(LdLG4I;LdLG4I;LxxxBs8;LPoseTrack_A9wpCYS;I)V

    return-object v9

    :pswitch_9
    check-cast v11, Ljava/util/List;

    check-cast v10, Ljava/util/Set;

    check-cast v0, LOeH2scV0n;

    move-object/from16 v1, p1

    check-cast v1, LPoseTrack_A9wpCYS;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v2, 0x181

    invoke-static {v2}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result v2

    invoke-static {v11, v10, v0, v1, v2}, LEffectDef_t4;->ezDzCv6(Ljava/util/List;Ljava/util/Set;LOeH2scV0n;LPoseTrack_A9wpCYS;I)V

    return-object v9

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
