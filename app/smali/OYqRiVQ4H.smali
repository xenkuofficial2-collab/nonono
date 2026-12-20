.class public final synthetic LOYqRiVQ4H;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHZG6iE9;


# instance fields
.field public final synthetic AAWjF6fH:Lk9aSAXlAz;

.field public final synthetic ADIKda:LPoseTrack_I5TUgJER;

.field public final synthetic ETXmI:J

.field public final synthetic LyrUgTu:F

.field public final synthetic QVd7WzeM:J

.field public final synthetic wZgCypW:LzFzmRRpJ;

.field public final synthetic yzolvGg:J


# direct methods
.method public synthetic constructor <init>(LPoseTrack_I5TUgJER;Lk9aSAXlAz;JJJFLzFzmRRpJ;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LOYqRiVQ4H;->ADIKda:LPoseTrack_I5TUgJER;

    iput-object p2, p0, LOYqRiVQ4H;->AAWjF6fH:Lk9aSAXlAz;

    iput-wide p3, p0, LOYqRiVQ4H;->QVd7WzeM:J

    iput-wide p5, p0, LOYqRiVQ4H;->ETXmI:J

    iput-wide p7, p0, LOYqRiVQ4H;->yzolvGg:J

    iput p9, p0, LOYqRiVQ4H;->LyrUgTu:F

    iput-object p10, p0, LOYqRiVQ4H;->wZgCypW:LzFzmRRpJ;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    move-object v10, p1

    check-cast v10, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p1, 0x1

    invoke-static {p1}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result v11

    iget-object v0, p0, LOYqRiVQ4H;->ADIKda:LPoseTrack_I5TUgJER;

    iget-object v1, p0, LOYqRiVQ4H;->AAWjF6fH:Lk9aSAXlAz;

    iget-wide v2, p0, LOYqRiVQ4H;->QVd7WzeM:J

    iget-wide v4, p0, LOYqRiVQ4H;->ETXmI:J

    iget-wide v6, p0, LOYqRiVQ4H;->yzolvGg:J

    iget v8, p0, LOYqRiVQ4H;->LyrUgTu:F

    iget-object v9, p0, LOYqRiVQ4H;->wZgCypW:LzFzmRRpJ;

    invoke-static/range {v0 .. v11}, LPoseTrack_H1c8nLXvv;->f6rOkeW(LPoseTrack_I5TUgJER;Lk9aSAXlAz;JJJFLzFzmRRpJ;LPoseTrack_A9wpCYS;I)V

    sget-object p0, LRHta768t;->f6rOkeW:LRHta768t;

    return-object p0
.end method
