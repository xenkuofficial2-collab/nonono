.class Ldev/palettelab/PaletteLabPanel$34$1$1;
.super Ljava/lang/Object;
.source "PaletteLabPanel.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/palettelab/PaletteLabPanel$34$1;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$2:Ldev/palettelab/PaletteLabPanel$34$1;

.field final synthetic val$res:Ljava/util/List;


# direct methods
.method constructor <init>(Ldev/palettelab/PaletteLabPanel$34$1;Ljava/util/List;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 681
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel$34$1$1;->this$2:Ldev/palettelab/PaletteLabPanel$34$1;

    iput-object p2, p0, Ldev/palettelab/PaletteLabPanel$34$1$1;->val$res:Ljava/util/List;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 4

    .prologue
    .line 683
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$34$1$1;->this$2:Ldev/palettelab/PaletteLabPanel$34$1;

    iget-object v0, v0, Ldev/palettelab/PaletteLabPanel$34$1;->this$1:Ldev/palettelab/PaletteLabPanel$34;

    iget-object v0, v0, Ldev/palettelab/PaletteLabPanel$34;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->cache:Ljava/util/Map;
    invoke-static {v0}, Ldev/palettelab/PaletteLabPanel;->access$4300(Ldev/palettelab/PaletteLabPanel;)Ljava/util/Map;

    move-result-object v0

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel$34$1$1;->this$2:Ldev/palettelab/PaletteLabPanel$34$1;

    iget-object v1, v1, Ldev/palettelab/PaletteLabPanel$34$1;->this$1:Ldev/palettelab/PaletteLabPanel$34;

    iget-object v1, v1, Ldev/palettelab/PaletteLabPanel$34;->val$b:Ljava/lang/String;

    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel$34$1$1;->val$res:Ljava/util/List;

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 684
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$34$1$1;->this$2:Ldev/palettelab/PaletteLabPanel$34$1;

    iget-object v0, v0, Ldev/palettelab/PaletteLabPanel$34$1;->this$1:Ldev/palettelab/PaletteLabPanel$34;

    iget v0, v0, Ldev/palettelab/PaletteLabPanel$34;->val$seq:I

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel$34$1$1;->this$2:Ldev/palettelab/PaletteLabPanel$34$1;

    iget-object v1, v1, Ldev/palettelab/PaletteLabPanel$34$1;->this$1:Ldev/palettelab/PaletteLabPanel$34;

    iget-object v1, v1, Ldev/palettelab/PaletteLabPanel$34;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->genSeq:I
    invoke-static {v1}, Ldev/palettelab/PaletteLabPanel;->access$4200(Ldev/palettelab/PaletteLabPanel;)I

    move-result v1

    if-ne v0, v1, :cond_38

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$34$1$1;->this$2:Ldev/palettelab/PaletteLabPanel$34$1;

    iget-object v0, v0, Ldev/palettelab/PaletteLabPanel$34$1;->this$1:Ldev/palettelab/PaletteLabPanel$34;

    iget-object v0, v0, Ldev/palettelab/PaletteLabPanel$34;->this$0:Ldev/palettelab/PaletteLabPanel;

    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel$34$1$1;->val$res:Ljava/util/List;

    iget-object v2, p0, Ldev/palettelab/PaletteLabPanel$34$1$1;->this$2:Ldev/palettelab/PaletteLabPanel$34$1;

    iget-object v2, v2, Ldev/palettelab/PaletteLabPanel$34$1;->this$1:Ldev/palettelab/PaletteLabPanel$34;

    iget-boolean v2, v2, Ldev/palettelab/PaletteLabPanel$34;->val$resetCurrent:Z

    # invokes: Ldev/palettelab/PaletteLabPanel;->applyGen(Ljava/util/List;Z)V
    invoke-static {v0, v1, v2}, Ldev/palettelab/PaletteLabPanel;->access$4400(Ldev/palettelab/PaletteLabPanel;Ljava/util/List;Z)V

    .line 685
    :cond_38
    return-void
.end method
