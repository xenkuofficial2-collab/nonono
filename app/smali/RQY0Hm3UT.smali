.class public final synthetic LRQY0Hm3UT;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHZG6iE9;


# instance fields
.field public final synthetic AAWjF6fH:Ljava/lang/String;

.field public final synthetic ADIKda:I

.field public final synthetic ETXmI:LPoseTrack_I5TUgJER;

.field public final synthetic QVd7WzeM:LOeH2scV0n;


# direct methods
.method public synthetic constructor <init>(LPoseTrack_I5TUgJER;Ljava/lang/String;LOeH2scV0n;I)V
    .locals 0

    const/4 p4, 0x0

    iput p4, p0, LRQY0Hm3UT;->ADIKda:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LRQY0Hm3UT;->ETXmI:LPoseTrack_I5TUgJER;

    iput-object p2, p0, LRQY0Hm3UT;->AAWjF6fH:Ljava/lang/String;

    iput-object p3, p0, LRQY0Hm3UT;->QVd7WzeM:LOeH2scV0n;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;LOeH2scV0n;LPoseTrack_I5TUgJER;I)V
    .locals 0

    .line 13
    const/4 p4, 0x1

    iput p4, p0, LRQY0Hm3UT;->ADIKda:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LRQY0Hm3UT;->AAWjF6fH:Ljava/lang/String;

    iput-object p2, p0, LRQY0Hm3UT;->QVd7WzeM:LOeH2scV0n;

    iput-object p3, p0, LRQY0Hm3UT;->ETXmI:LPoseTrack_I5TUgJER;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    iget v0, p0, LRQY0Hm3UT;->ADIKda:I

    sget-object v1, LRHta768t;->f6rOkeW:LRHta768t;

    iget-object v2, p0, LRQY0Hm3UT;->ETXmI:LPoseTrack_I5TUgJER;

    iget-object v3, p0, LRQY0Hm3UT;->QVd7WzeM:LOeH2scV0n;

    iget-object p0, p0, LRQY0Hm3UT;->AAWjF6fH:Ljava/lang/String;

    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    packed-switch v0, :pswitch_data_0

    const/16 p2, 0x181

    invoke-static {p2}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p2

    invoke-static {p2, v2, p1, v3, p0}, LEffectDef_L2rF0s4;->ezDzCv6(ILPoseTrack_I5TUgJER;LPoseTrack_A9wpCYS;LOeH2scV0n;Ljava/lang/String;)V

    return-object v1

    :pswitch_0
    const/4 p2, 0x7

    invoke-static {p2}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p2

    invoke-static {p2, v2, p1, v3, p0}, LPoseTrack_smRyB1C;->ul9uLJUM(ILPoseTrack_I5TUgJER;LPoseTrack_A9wpCYS;LOeH2scV0n;Ljava/lang/String;)V

    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
